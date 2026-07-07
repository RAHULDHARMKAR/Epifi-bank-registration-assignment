package com.rahuldharmkar.bankregistration.domain

import java.time.DateTimeException
import java.time.LocalDate

object BankRegistrationValidator {

    // PAN format: 5 letters + 4 digits + 1 letter. Example: ABCDE1234F
    private val panRegex = Regex("^[A-Z]{5}[0-9]{4}[A-Z]$")

    fun isValidPan(pan: String): Boolean {
        return pan.trim()
            .uppercase()
            .matches(panRegex)
    }

    fun isValidBirthDate(
        day: String,
        month: String,
        year: String
    ): Boolean {
        val birthDay = day.toIntOrNull() ?: return false
        val birthMonth = month.toIntOrNull() ?: return false
        val birthYear = year.toIntOrNull() ?: return false

        if (year.length != YEAR_LENGTH) return false

        return try {
            // LocalDate catches invalid dates like 31/02/2000 and leap-year mistakes.
            val birthDate = LocalDate.of(birthYear, birthMonth, birthDay)
            val today = LocalDate.now()

            !birthDate.isAfter(today)
        } catch (_: DateTimeException) {
            false
        }
    }

    private const val YEAR_LENGTH = 4
}