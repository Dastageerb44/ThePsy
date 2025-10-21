package org.psy.psy.presentation.screens.therapist.complete_profile_form

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import org.psy.psy.data.local.LocalStorageService
import org.psy.psy.domain.repository.TherapistProfileRepository
import org.psy.psy.domain.usecase.auth.GetCurrentUserUseCase
import org.psy.psy.domain.model.TherapistDetails


// Data class to hold the entire state of the form screen
data class TherapistApplicationState(
    val fullName: String = "",
    val email: String = "",
    val contactNumber: String = "",
    val specialization: String = "",
    val country: String = "",
    val cvLink: String = "",
    val message: String = "",
    val agreedToTerms: Boolean = false,
    val countrySearchQuery: String = "",
    val isCountryDropdownOpen: Boolean = false,
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val error: String? = null,
    val specializations: List<String> = listOf(
        "Cognitive Behavioral Therapy (CBT)",
        "Psychodynamic Therapy",
        "Humanistic Therapy",
        "Family Therapy",
        "Child Psychology",
        "Addiction Counseling",
        "Trauma Therapy",
        "Couples Counseling"
    ),
    val countries: List<String> = listOf(
      "Afghanistan", "Albania", "Algeria", "Andorra", "Angola", "Antigua and Barbuda", "Argentina", "Armenia", "Australia", "Austria", "Azerbaijan",
      "Bahamas", "Bahrain", "Bangladesh", "Barbados", "Belarus", "Belgium", "Belize", "Benin", "Bhutan", "Bolivia", "Bosnia and Herzegovina", "Botswana", "Brazil", "Brunei", "Bulgaria", "Burkina Faso", "Burundi",
      "Cabo Verde", "Cambodia", "Cameroon", "Canada", "Central African Republic", "Chad", "Chile", "China", "Colombia", "Comoros", "Congo, Democratic Republic of the", "Congo, Republic of the", "Costa Rica", "Cote d'Ivoire", "Croatia", "Cuba", "Cyprus", "Czech Republic",
      "Denmark", "Djibouti", "Dominica", "Dominican Republic",
      "Ecuador", "Egypt", "El Salvador", "Equatorial Guinea", "Eritrea", "Estonia", "Eswatini", "Ethiopia",
      "Fiji", "Finland", "France",
      "Gabon", "Gambia", "Georgia", "Germany", "Ghana", "Greece", "Grenada", "Guatemala", "Guinea", "Guinea-Bissau", "Guyana",
      "Haiti", "Honduras", "Hungary",
      "Iceland", "India", "Indonesia", "Iran", "Iraq", "Ireland", "Israel", "Italy",
      "Jamaica", "Japan", "Jordan",
      "Kazakhstan", "Kenya", "Kiribati", "Kosovo", "Kuwait", "Kyrgyzstan",
      "Laos", "Latvia", "Lebanon", "Lesotho", "Liberia", "Libya", "Liechtenstein", "Lithuania", "Luxembourg",
      "Madagascar", "Malawi", "Malaysia", "Maldives", "Mali", "Malta", "Marshall Islands", "Mauritania", "Mauritius", "Mexico", "Micronesia", "Moldova", "Monaco", "Mongolia", "Montenegro", "Morocco", "Mozambique", "Myanmar",
      "Namibia", "Nauru", "Nepal", "Netherlands", "New Zealand", "Nicaragua", "Niger", "Nigeria", "North Korea", "North Macedonia", "Norway",
      "Oman",
      "Pakistan", "Palau", "Palestine", "Panama", "Papua New Guinea", "Paraguay", "Peru", "Philippines", "Poland", "Portugal",
      "Qatar",
      "Romania", "Russia", "Rwanda",
      "Saint Kitts and Nevis", "Saint Lucia", "Saint Vincent and the Grenadines", "Samoa", "San Marino", "Sao Tome and Principe", "Saudi Arabia", "Senegal", "Serbia", "Seychelles", "Sierra Leone", "Singapore", "Slovakia", "Slovenia", "Solomon Islands", "Somalia", "South Africa", "South Korea", "South Sudan", "Spain", "Sri Lanka", "Sudan", "Suriname", "Sweden", "Switzerland", "Syria",
      "Taiwan", "Tajikistan", "Tanzania", "Thailand", "Timor-Leste", "Togo", "Tonga", "Trinidad and Tobago", "Tunisia", "Turkey", "Turkmenistan", "Tuvalu",
      "Uganda", "Ukraine", "United Arab Emirates", "United Kingdom", "United States", "Uruguay", "Uzbekistan",
      "Vanuatu", "Vatican City", "Venezuela", "Vietnam",
      "Yemen",
      "Zambia", "Zimbabwe"
    ),
    val paginatedCountries: List<String> = countries.take(20),
    val currentPage: Int = 1
) {
    val filteredCountries: List<String>
        get() = if (countrySearchQuery.isBlank()) {
            paginatedCountries
        } else {
            countries.filter { it.contains(countrySearchQuery, ignoreCase = true) }
        }
}



class TherapistApplicationViewModel(
    private val therapistProfileRepository: TherapistProfileRepository,
    private val getCurrentUserUseCase: GetCurrentUserUseCase,
    private val localStorageService: LocalStorageService
) : ViewModel() {

    private val _uiState = MutableStateFlow(TherapistApplicationState())
    val uiState: StateFlow<TherapistApplicationState> = _uiState.asStateFlow()

    fun onSpecializationChange(specialization: String) {
        _uiState.update { it.copy(specialization = specialization) }
    }

    fun onCountryChange(country: String) {
        _uiState.update { it.copy(country = country, isCountryDropdownOpen = false, countrySearchQuery = "") }
    }
    
    fun onCountrySearchQueryChange(query: String) {
        _uiState.update { 
            it.copy(
                countrySearchQuery = query,
                currentPage = 1, // Reset page number on new search
                paginatedCountries = it.countries.filter { country ->
                    country.contains(query, ignoreCase = true)
                }.take(20)
            )
        }
    }
    
    fun onCountryDropdownDismiss() {
         _uiState.update { it.copy(isCountryDropdownOpen = false, countrySearchQuery = "") }
    }
    
    fun onCountryDropdownClick() {
        _uiState.update { it.copy(isCountryDropdownOpen = !it.isCountryDropdownOpen) }
    }

    fun onCvLinkChange(link: String) {
        _uiState.update { it.copy(cvLink = link) }
    }

    fun onMessageChange(message: String) {
        _uiState.update { it.copy(message = message) }
    }

    fun onAgreeToTermsChange(agreed: Boolean) {
        _uiState.update { it.copy(agreedToTerms = agreed) }
    }

    fun loadMoreCountries() {
        if (_uiState.value.countrySearchQuery.isNotBlank()) return // Don't paginate search results for now

        val nextPage = _uiState.value.currentPage + 1
        val newCountries = _uiState.value.countries.take(nextPage * 20)
        _uiState.update {
            it.copy(
                currentPage = nextPage,
                paginatedCountries = newCountries
            )
        }
    }

    fun submitApplication() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            val currentUser = getCurrentUserUseCase()
            if (currentUser != null) {
                val therapistDetails  = TherapistDetails(
                    specialization = uiState.value.specialization,
                    country = uiState.value.country,
                    cvLink = uiState.value.cvLink,
                    message = uiState.value.message,
                )
                val updatedUser = currentUser.copy(therapistDetails = therapistDetails
                )
                val result = therapistProfileRepository.updateTherapistProfile(updatedUser)
                if (result.isSuccess) {
                    localStorageService.saveUserData(updatedUser)
                    _uiState.update { it.copy(isLoading = false, isSuccess = true) }
                } else {
                    _uiState.update { it.copy(isLoading = false, error = "Submission failed") }
                }
            } else {
                _uiState.update { it.copy(isLoading = false, error = "User not found") }
            }
        }
    }
}