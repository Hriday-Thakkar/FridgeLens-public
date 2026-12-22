package com.cs407.fridgelens.data.auth

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class AuthValidationTest {

    @Test
    fun isValidEmail_acceptsNormalAddresses() {
        assertTrue(AuthValidation.isValidEmail("student@wisc.edu"))
        assertTrue(AuthValidation.isValidEmail("  first.last@example.com  "))
    }

    @Test
    fun isValidEmail_rejectsMalformedAddresses() {
        listOf("", "student", "student@", "@wisc.edu", "student@wisc", "a b@wisc.edu").forEach {
            assertFalse(it, AuthValidation.isValidEmail(it))
        }
    }

    @Test
    fun signIn_validForm_hasNoError() {
        assertNull(AuthValidation.validate(AuthMode.SignIn, "", "student@wisc.edu", "x"))
    }

    @Test
    fun signIn_ignoresNameAndPasswordLength() {
        // Existing accounts may predate the length rule, so sign-in only needs a password.
        assertNull(AuthValidation.validate(AuthMode.SignIn, "", "student@wisc.edu", "123"))
    }

    @Test
    fun signIn_blankPassword_isRejected() {
        assertEquals(
            AuthError.BlankPassword,
            AuthValidation.validate(AuthMode.SignIn, "", "student@wisc.edu", "")
        )
    }

    @Test
    fun createAccount_blankName_isRejectedFirst() {
        assertEquals(
            AuthError.BlankName,
            AuthValidation.validate(AuthMode.CreateAccount, "   ", "bad", "")
        )
    }

    @Test
    fun createAccount_shortPassword_isRejected() {
        assertEquals(
            AuthError.ShortPassword,
            AuthValidation.validate(AuthMode.CreateAccount, "Arnav", "student@wisc.edu", "12345")
        )
    }

    @Test
    fun createAccount_validForm_hasNoError() {
        assertNull(AuthValidation.validate(AuthMode.CreateAccount, "Arnav", "student@wisc.edu", "123456"))
    }

    @Test
    fun errorGroups_coverEveryErrorExactlyOnce() {
        AuthError.entries.forEach { error ->
            val groups = listOf(error.isNameError, error.isEmailError, error.isPasswordError, error.isFormError)
            assertEquals(error.name, 1, groups.count { it })
        }
    }
}
