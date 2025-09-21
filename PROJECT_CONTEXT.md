# Mental Health Appointment Booking Application - Project Context

## Project Overview
We are building a comprehensive mental health appointment booking application using Kotlin Multiplatform (KMP) that will run on Android, iOS, and Web platforms.

## Development Philosophy

### Core Principles
1. **Test-Driven Development (TDD)**: Write tests before implementation
2. **Clean Architecture**: Proper separation of concerns
3. **No Spaghetti Code**: Well-structured, readable, and maintainable code
4. **Plan Before Code**: Think through architecture to avoid unnecessary refactoring
5. **Best Practices**: Follow industry standards and conventions

### Architecture Guidelines

#### Layer Structure
```
Presentation Layer (UI)
├── Compose UI Components
├── ViewModels/Presenters
└── UI State Management

Domain Layer (Business Logic)
├── Use Cases/Interactors
├── Domain Models
└── Repository Interfaces

Data Layer
├── Repository Implementations
├── Data Sources (Remote/Local)
├── DTOs/Data Models
└── Database/Network
```

#### Module Organization
- **app**: Main application module
- **domain**: Business logic and use cases
- **data**: Data management and repositories
- **presentation**: UI components and view models
- **shared**: Common utilities and extensions

### Testing Strategy

#### Test Types
1. **Unit Tests**: For business logic, use cases, and utilities
2. **UI Tests**: For Compose components and user interactions
3. **Integration Tests**: For repository and data layer interactions
4. **End-to-End Tests**: For complete user workflows

#### TDD Workflow
1. Write failing test
2. Write minimal code to pass test
3. Refactor if needed
4. Repeat

### Code Quality Standards

#### Naming Conventions
- **Classes**: PascalCase (e.g., `AppointmentBookingUseCase`)
- **Functions**: camelCase (e.g., `bookAppointment()`)
- **Variables**: camelCase (e.g., `appointmentDate`)
- **Constants**: UPPER_SNAKE_CASE (e.g., `MAX_APPOINTMENTS_PER_DAY`)

#### Internationalization (i18n) Standards
- **No Static Strings**: All user-facing text must be stored in resource files
- **String Resources**: Use `stringResource()` for all UI text
- **Translation Files**: Provide translations for all supported languages
- **Supported Languages**: English (default), German
- **Resource Naming**: Use descriptive keys (e.g., `role_selection_title`, `therapist_card_label`)
- **Pluralization**: Use proper plural forms for different languages
- **Context**: Provide context comments for translators when needed

#### Localization Architecture

##### Platform-Specific Implementation
The application uses a multi-layered localization system that works across Android, iOS, and Web platforms:

**1. PlatformStringHelper (Common Interface)**
- Located: `commonMain/kotlin/org/psy/psy/utils/PlatformStringHelper.kt`
- Provides unified `@Composable` functions for all platforms
- Example: `PlatformStringHelper.getIntroTitle()` returns localized intro title
- Routes to appropriate platform implementation based on `getPlatform()`

**2. Platform-Specific Implementations**

**Android & iOS:**
- Uses Compose Multiplatform resources via `stringResource(Res.string.key)`
- String resources stored in `commonMain/composeResources/values/strings.xml`
- German translations in `commonMain/composeResources/values-de/strings.xml`
- Automatic locale detection and resource switching

**Web (WASM):**
- Uses `PlatformStringFactory.wasmJs.kt` with hardcoded string maps
- English and German strings stored in separate maps
- Language switching via `LanguageManager.currentLanguage`
- Manual string lookup based on current locale

**3. Locale Management**

**LocaleManager Implementation:**
- `LocalAppLocale` object provides current locale across platforms
- `AppEnvironment` composable wraps app content with locale context
- `customAppLocale` global variable tracks current language

**Web-Specific Locale Handling:**
- `configureWebResources` called immediately (not in LaunchedEffect)
- Resource path mapping: `Res/values` → `Res/values-{locale}`
- Synchronous locale updates prevent missing text on initial load

**4. String Resource Structure**
```
composeResources/
├── values/strings.xml (English - default)
├── values-de/strings.xml (German)
└── [future language folders]
```

**5. Usage Pattern**
```kotlin
// In Composable functions
Text(text = PlatformStringHelper.getIntroTitle())

// Available localized strings:
- getIntroTitle() / getIntroSubtitle()
- getRoleSelectionTitle()
- getTherapistRoleLabel() / getClientRoleLabel()
- getGetStartedButton()
- getLanguageSelection() / getEnglish() / getGerman()
```

**6. Language Switching**
- `LanguageDropdown` component in intro screen
- `LanguageManager.setLanguage()` updates current language
- Automatic UI refresh via `collectAsState()` and `key(customAppLocale)`
- Immediate resource reconfiguration on web platform

#### File Organization
- One class per file
- Meaningful package names
- Group related functionality

#### Documentation
- KDoc for public APIs
- Inline comments for complex logic
- README files for modules

### Feature Development Process

#### For Each Feature:
1. **Design Phase**
   - Define requirements
   - Design UI mockups
   - Plan data models
   - Identify use cases

2. **Test Phase**
   - Write unit tests for domain logic
   - Write UI tests for components
   - Write integration tests

3. **Implementation Phase**
   - Implement domain models
   - Implement use cases
   - Implement repository
   - Implement UI components
   - Implement view models

4. **Validation Phase**
   - Run all tests
   - Manual testing
   - Code review

### Technology Stack

#### Core Technologies
- **Kotlin Multiplatform**: Cross-platform development
- **Compose Multiplatform**: UI framework
- **Ktor**: Networking
- **SQLDelight**: Database
- **Koin**: Dependency injection

#### Testing Libraries
- **Kotlin Test**: Unit testing
- **MockK**: Mocking
- **Compose Testing**: UI testing
- **Turbine**: Flow testing

### Application Features

#### Core Features
1. **User Authentication**
   - Patient registration/login
   - Therapist registration/login
   - Profile management

2. **Appointment Management**
   - Browse available therapists
   - Book appointments
   - Reschedule/cancel appointments
   - Appointment reminders

3. **Therapist Management**
   - Therapist profiles
   - Availability management
   - Specialization filtering

4. **Communication**
   - In-app messaging
   - Video call integration
   - Session notes

5. **Payment Integration**
   - Payment processing
   - Insurance handling
   - Billing history

### Development Rules

#### Do's
- ✅ Write tests first
- ✅ Use meaningful variable names
- ✅ Keep functions small and focused
- ✅ Follow SOLID principles
- ✅ Use dependency injection
- ✅ Handle errors gracefully
- ✅ Document public APIs

#### Don'ts
- ❌ Skip writing tests
- ❌ Create god classes/functions
- ❌ Use magic numbers/strings
- ❌ Ignore error handling
- ❌ Mix business logic with UI
- ❌ Create circular dependencies
- ❌ Premature optimization

### Git Workflow

#### Branch Strategy
- `main`: Production-ready code
- `develop`: Integration branch
- `feature/*`: Feature development
- `bugfix/*`: Bug fixes
- `hotfix/*`: Critical fixes

#### Commit Messages
```
type(scope): description

Types: feat, fix, docs, style, refactor, test, chore
Example: feat(auth): add user login functionality
```

### Performance Guidelines

#### UI Performance
- Minimize recompositions
- Use LazyColumn for large lists
- Optimize image loading
- Handle state efficiently

#### Data Performance
- Cache frequently accessed data
- Use pagination for large datasets
- Optimize database queries
- Handle offline scenarios

### Security Considerations

#### Data Protection
- Encrypt sensitive data
- Secure API communications (HTTPS)
- Implement proper authentication
- Follow HIPAA compliance for health data

#### Privacy
- Minimal data collection
- Clear privacy policies
- User consent management
- Data anonymization where possible

### Current Development Tasks

#### TherapyForScreen Implementation
- [ ] Create TherapyFor enum with Individual and Couple options
- [ ] Add Screen navigation enum following MVVM structure  
- [ ] Create TherapyForScreen composable based on role selection screen
- [ ] Review and implement localization for intro screen as default for all screens
- [ ] Update navigation flow to include TherapyForScreen before questionnaire
- [ ] Add therapy for individual and couple drawable resources

---

**Remember**: Plan thoroughly, test first, code clean, and avoid unnecessary refactoring by thinking ahead. Every feature should have both UI and unit tests before implementation.