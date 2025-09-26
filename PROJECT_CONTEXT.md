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

#### Comprehensive Localization Implementation Guide

This section provides a complete guide for implementing string localization in our Kotlin Multiplatform application. Follow this guide step-by-step to add new localized strings without bugs.

##### Architecture Overview

Our localization system uses a **hybrid approach** to handle the differences between platforms:
- **Android & iOS**: Use Compose Multiplatform resources (automatic)
- **Web (WASM)**: Use custom WebStringFactory (manual mapping)
- **Content Descriptions**: Always use Compose Multiplatform resources directly

##### Step-by-Step Implementation Guide

**STEP 1: Add String Resources**

1. **Add to English strings.xml** (`commonMain/composeResources/values/strings.xml`):
```xml
<resources>
    <string name="your_new_string_key">Your English text here</string>
</resources>
```

2. **Add to German strings.xml** (`commonMain/composeResources/values-de/strings.xml`):
```xml
<resources>
    <string name="your_new_string_key">Ihr deutscher Text hier</string>
</resources>
```

**STEP 2: Choose Implementation Type**

**For User-Facing Text (Translated):**
- Use PlatformStringHelper for cross-platform compatibility
- Requires implementation in WebStringFactory for web platform

**For Content Descriptions (Accessibility):**
- Use `stringResource(Res.string.*)` directly
- Do NOT add to WebStringFactory
- Works automatically across all platforms

**STEP 3A: Implementing User-Facing Text**

1. **Add to PlatformStringHelper** (`commonMain/kotlin/org/psy/psy/utils/PlatformStringHelper.kt`):
```kotlin
@Composable
fun getYourNewString(): String {
    return when (getPlatform().name) {
        "Android", "iOS" -> stringResource(Res.string.your_new_string_key)
        else -> WebStringFactory.getString(Res.string.your_new_string_key)
    }
}
```

2. **Add to WebStringFactory** (`commonMain/kotlin/org/psy/psy/utils/WebStringFactory.kt`):

   a. **Add import** (if not already present):
   ```kotlin
   import org.psy.psy.composeapp.generated.resources.your_new_string_key
   ```

   b. **Add to englishStrings map**:
   ```kotlin
   private val englishStrings = mapOf(
       // ... existing entries ...
       Res.string.your_new_string_key to "Your English text here"
   )
   ```

   c. **Add to germanStrings map**:
   ```kotlin
   private val germanStrings = mapOf(
       // ... existing entries ...
       Res.string.your_new_string_key to "Ihr deutscher Text hier"
   )
   ```

**STEP 3B: Implementing Content Descriptions**

Simply use directly in your composable:
```kotlin
Icon(
    painter = painterResource(Res.drawable.your_icon),
    contentDescription = stringResource(Res.string.your_content_description)
)
```

**STEP 4: Usage in Composables**

**For User-Facing Text:**
```kotlin
@Composable
fun YourScreen() {
    Text(text = PlatformStringHelper.getYourNewString())
}
```

**For Content Descriptions:**
```kotlin
@Composable
fun YourComponent() {
    Icon(
        painter = painterResource(Res.drawable.icon),
        contentDescription = stringResource(Res.string.icon_content_description)
    )
}
```

##### Platform-Specific Details

**1. Android & iOS Implementation**
- **File**: Uses Compose Multiplatform resource system
- **Location**: `commonMain/composeResources/values/strings.xml`
- **Mechanism**: Automatic locale detection via system settings
- **Usage**: `stringResource(Res.string.key)` in composables

**2. Web (WASM) Implementation**
- **File**: `commonMain/kotlin/org/psy/psy/utils/WebStringFactory.kt`
- **Mechanism**: Manual language switching via `LanguageManager`
- **Maps**: Separate `englishStrings` and `germanStrings` maps
- **Lookup**: `getString()` method with current language detection

**3. Language Management System**

**Components:**
- `LanguageManager`: Manages current language state
- `LocalAppLocale`: Provides locale context to composables
- `AppEnvironment`: Wraps app with locale configuration
- `configureWebResources`: Handles web-specific resource loading

**Language Switching Flow:**
1. User selects language in `LanguageDropdown`
2. `LanguageManager.setLanguage()` updates current language
3. `customAppLocale` state triggers recomposition
4. Web platform: `configureWebResources` updates resource paths
5. UI refreshes with new language

##### File Structure Reference

```
composeApp/src/commonMain/
├── composeResources/
│   ├── values/
│   │   └── strings.xml (English - default)
│   └── values-de/
│       └── strings.xml (German)
├── kotlin/org/psy/psy/utils/
│   ├── PlatformStringHelper.kt (Cross-platform interface)
│   ├── WebStringFactory.kt (Web-specific implementation)
│   └── LanguageManager.kt (Language state management)
└── kotlin/org/psy/psy/ui/
    └── components/LanguageDropdown.kt (Language selection UI)
```

##### Common Pitfalls and Solutions

**❌ DON'T:**
- Add content descriptions to WebStringFactory
- Use hardcoded strings in UI components
- Forget to add imports in WebStringFactory
- Mix up the order of maps in WebStringFactory
- Use `stringResource` directly for user-facing text on web

**✅ DO:**
- Always add strings to both English and German XML files
- Use PlatformStringHelper for user-facing text
- Use stringResource directly for content descriptions
- Test language switching on web platform
- Keep string keys descriptive and consistent

##### Testing Checklist

Before considering localization implementation complete:

1. **Resource Files:**
   - [ ] String added to `values/strings.xml`
   - [ ] String added to `values-de/strings.xml`
   - [ ] String keys match exactly

2. **Web Implementation (if user-facing text):**
   - [ ] Import added to WebStringFactory
   - [ ] Entry added to englishStrings map
   - [ ] Entry added to germanStrings map
   - [ ] Text matches XML resources exactly

3. **Platform Helper (if user-facing text):**
   - [ ] Function added to PlatformStringHelper
   - [ ] Correct platform detection logic
   - [ ] Proper return statements

4. **Usage:**
   - [ ] Used via PlatformStringHelper (user-facing) or stringResource (content descriptions)
   - [ ] No hardcoded strings in UI
   - [ ] Proper composable integration

5. **Testing:**
   - [ ] Test on Android/iOS with system language changes
   - [ ] Test on web with manual language switching
   - [ ] Verify text appears correctly in both languages
   - [ ] Check for missing translations or fallbacks

##### Current Available Strings

**User-Facing (via PlatformStringHelper):**
- `getIntroTitle()` / `getIntroSubtitle()`
- `getRoleSelectionTitle()`
- `getTherapistRoleLabel()` / `getClientRoleLabel()`
- `getGetStartedButton()`
- `getLanguageSelection()` / `getEnglish()` / `getGerman()`

**Content Descriptions (via stringResource):**
- `logo_content_description`
- `name_content_description`
- `email_content_description`
- `phone_content_description`
- `dropdown_content_description`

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

### Testing Requirements

#### Unit Testing Standards
Every screen and component must have comprehensive unit tests covering:

1. **UI Components Testing**
   - Display of correct content and text
   - Button states (enabled/disabled)
   - Input field validation
   - Navigation callbacks
   - Loading and error states

2. **ViewModel Testing**
   - State management
   - Business logic validation
   - Use case interactions
   - Error handling
   - Success scenarios

3. **Component Testing**
   - Props handling
   - Event callbacks
   - Conditional rendering
   - User interactions

#### Test Coverage Requirements
- **Minimum 80% code coverage** for all business logic
- **100% coverage** for critical user flows
- **All public methods** must have test cases
- **Edge cases and error scenarios** must be tested

#### Testing Tools and Libraries
- **Compose Testing**: `compose.uiTestJUnit4` for UI tests
- **Mocking**: `mockk` for mocking dependencies
- **Coroutines Testing**: `kotlinx-coroutines-test` for async testing
- **Flow Testing**: `turbine` for StateFlow testing
- **JUnit**: `kotlin-test-junit` for test framework

#### Screen Testing Checklist

**For each screen, ensure tests cover:**

1. **IntroScreen** ✅
   - [x] Displays welcome content
   - [x] Shows role selection and login buttons
   - [x] Displays language dropdown
   - [x] Shows logo correctly

2. **RoleSelectionScreen** ✅
   - [x] Displays all role options (Therapist, Client, Admin)
   - [x] Continue button state management
   - [x] Role selection functionality

3. **TherapyForScreen** ✅
   - [x] Displays therapy type options
   - [x] Individual and Couple therapy cards
   - [x] Continue button state management

4. **GetToKnowYouScreen** ✅
   - [x] Displays introduction content
   - [x] Let's Begin button functionality
   - [x] Illustration display

5. **AuthViewModel** ✅
   - [x] Sign up success/error scenarios
   - [x] Sign in success/error scenarios
   - [x] Logout functionality
   - [x] Questionnaire answers update
   - [x] State management

6. **LoginScreen** ✅
   - [x] Form field display
   - [x] Button states
   - [x] Navigation links
   - [x] Loading/error states

7. **SignUpScreen** ✅
   - [x] All form fields display
   - [x] Gender selection with Other option
   - [x] Terms and conditions checkbox
   - [x] Validation states
   - [x] Button enable/disable logic

8. **OnboardingQuestionnaireScreen** ✅
   - [x] Question progression
   - [x] Answer selection
   - [x] Multi-choice with checkboxes
   - [x] Specify field validation
   - [x] Completion screen
   - [x] Redo functionality

9. **QuestionComponents** ✅
   - [x] Single choice questions
   - [x] Multi-choice questions
   - [x] Yes/No questions
   - [x] Dropdown questions
   - [x] Specify field handling
   - [x] Completion screen

10. **EmailVerificationScreen** ✅
    - [x] Displays verification content
    - [x] Shows resend email button
    - [x] Shows back to login button
    - [x] Displays email icon
    - [x] Button click functionality
    - [x] Instructions and help text

11. **Dashboard Screens** ⏸️
    - [ ] ClientDashboard content display (SKIPPED - will be changed)
    - [ ] TherapistDashboard content display (SKIPPED - will be changed)
    - [ ] AdminDashboard with metrics (SKIPPED - will be changed)
    - [ ] Logout functionality (SKIPPED - will be changed)
    - [ ] Navigation elements (SKIPPED - will be changed)

#### Future Screen Testing Requirements

**For every new screen, implement:**

1. **UI Tests** (using `createComposeRule`)
   - Content display verification
   - User interaction testing
   - State change validation
   - Accessibility testing

2. **Unit Tests** (for ViewModels/Use Cases)
   - Business logic testing
   - State management testing
   - Error handling testing
   - Success scenario testing

3. **Integration Tests** (for complex flows)
   - End-to-end user journeys
   - Data flow validation
   - Cross-component interactions

#### Testing Best Practices

1. **Test Structure**
   ```kotlin
   @Test
   fun screenName_expectedBehavior_shouldExpectedResult() {
       // Given
       // When
       // Then
   }
   ```

2. **Mocking Strategy**
   - Mock external dependencies
   - Use `relaxed = true` for simple mocks
   - Verify interactions when needed

3. **State Testing**
   - Test initial state
   - Test state transitions
   - Test error states
   - Test loading states

4. **UI Testing**
   - Test content display
   - Test user interactions
   - Test conditional rendering
   - Test accessibility

### Current Development Tasks

#### Testing Implementation Status
- [x] Set up testing infrastructure
- [x] Create unit tests for all existing screens
- [x] Create ViewModel tests
- [x] Create component tests
- [ ] Update GitHub workflow for testing only
- [ ] Add integration tests for critical flows
- [ ] Add UI tests for complex interactions

#### Future Screen Requirements
- [ ] Every new screen MUST have unit tests
- [ ] Every new ViewModel MUST have comprehensive tests
- [ ] Every new component MUST have UI tests
- [ ] All tests MUST pass before merging
- [ ] Test coverage MUST be maintained above 80%

---

**Remember**: Plan thoroughly, test first, code clean, and avoid unnecessary refactoring by thinking ahead. Every feature should have both UI and unit tests before implementation.