package com.rahuldharmkar.bankregistration.presentation.viewmodel

data class BankRegistrationUiState(
    val panNumber: String = "",
    val day: String = "",
    val month: String = "",
    val year: String = "",
    val isPanValid: Boolean = false,
    val isBirthDateValid: Boolean = false
) {
    val isNextEnabled: Boolean
        get() = isPanValid && isBirthDateValid
}