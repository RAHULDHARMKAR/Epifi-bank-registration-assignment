package com.rahuldharmkar.bankregistration.domain

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BankRegistrationValidatorTest {

    @Test
    fun `valid PAN returns true`() {
        val result = BankRegistrationValidator.isValidPan("ABCDE1234F")

        assertTrue(result)
    }

    @Test
    fun `PAN with lowercase letters returns true`() {
        val result = BankRegistrationValidator.isValidPan("abcde1234f")

        assertTrue(result)
    }

    @Test
    fun `PAN with invalid format returns false`() {
        val result = BankRegistrationValidator.isValidPan("ABC1234567")

        assertFalse(result)
    }

    @Test
    fun `PAN shorter than ten characters returns false`() {
        val result = BankRegistrationValidator.isValidPan("ABCDE1234")

        assertFalse(result)
    }

    @Test
    fun `valid birthdate returns true`() {
        val result = BankRegistrationValidator.isValidBirthDate(
            day = "15",
            month = "08",
            year = "1998"
        )

        assertTrue(result)
    }

    @Test
    fun `invalid calendar date returns false`() {
        val result = BankRegistrationValidator.isValidBirthDate(
            day = "31",
            month = "02",
            year = "2000"
        )

        assertFalse(result)
    }

    @Test
    fun `future birthdate returns false`() {
        val result = BankRegistrationValidator.isValidBirthDate(
            day = "01",
            month = "01",
            year = "2999"
        )

        assertFalse(result)
    }

    @Test
    fun `non leap year february twenty nine returns false`() {
        val result = BankRegistrationValidator.isValidBirthDate(
            day = "29",
            month = "02",
            year = "2023"
        )

        assertFalse(result)
    }

    @Test
    fun `leap year february twenty nine returns true`() {
        val result = BankRegistrationValidator.isValidBirthDate(
            day = "29",
            month = "02",
            year = "2024"
        )

        assertTrue(result)
    }

    @Test
    fun `year with less than four digits returns false`() {
        val result = BankRegistrationValidator.isValidBirthDate(
            day = "01",
            month = "01",
            year = "99"
        )

        assertFalse(result)
    }
}