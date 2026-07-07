package com.rahuldharmkar.bankregistration.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.rahuldharmkar.bankregistration.domain.BankRegistrationValidator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class BankRegistrationViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(BankRegistrationUiState())
    val uiState: StateFlow<BankRegistrationUiState> = _uiState.asStateFlow()

    fun onPanChanged(value: String) {
        updateInput(
            panNumber = value
                .uppercase()
                .filter { it.isLetterOrDigit() }
                .take(PAN_MAX_LENGTH)
        )
    }

    fun onDayChanged(value: String) {
        updateInput(day = value.onlyDigits(DAY_MONTH_MAX_LENGTH))
    }

    fun onMonthChanged(value: String) {
        updateInput(month = value.onlyDigits(DAY_MONTH_MAX_LENGTH))
    }

    fun onYearChanged(value: String) {
        updateInput(year = value.onlyDigits(YEAR_MAX_LENGTH))
    }

    private fun updateInput(
        panNumber: String? = null,
        day: String? = null,
        month: String? = null,
        year: String? = null
    ) {
        _uiState.update { currentState ->
            val updatedPan = panNumber ?: currentState.panNumber
            val updatedDay = day ?: currentState.day
            val updatedMonth = month ?: currentState.month
            val updatedYear = year ?: currentState.year

            currentState.copy(
                panNumber = updatedPan,
                day = updatedDay,
                month = updatedMonth,
                year = updatedYear,
                isPanValid = BankRegistrationValidator.isValidPan(updatedPan),
                isBirthDateValid = BankRegistrationValidator.isValidBirthDate(
                    day = updatedDay,
                    month = updatedMonth,
                    year = updatedYear
                )
            )
        }
    }

    private fun String.onlyDigits(maxLength: Int): String {
        return filter { it.isDigit() }.take(maxLength)
    }

    private companion object {
        const val PAN_MAX_LENGTH = 10
        const val DAY_MONTH_MAX_LENGTH = 2
        const val YEAR_MAX_LENGTH = 4
    }
}