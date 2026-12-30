package com.example.jameai;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

import org.junit.Test;
public class AuthValidatorTest {
    @Test
    public void fullNameIsRequired() {
        // ARRANGE
        String emptyName = "   ";

        // ACT
        String error = AuthValidator.fullNameError(emptyName);

        // ASSERT
        assertEquals("Full name is required", error);
    }

    @Test
    public void validFullNameHasNoError() {
        assertNull(AuthValidator.fullNameError("Eman Emad Alnajjar"));
    }

    @Test
    public void universityIdIsRequired() {
        assertEquals("University ID is required", AuthValidator.universityIdError(""));
    }

    @Test
    public void universityIdRejectsLetters() {
        assertNotNull(AuthValidator.universityIdError("22023A866"));
    }

    @Test
    public void universityIdRejectsFiveDigits() {
        assertNotNull(AuthValidator.universityIdError("12345"));
    }

    @Test
    public void universityIdAcceptsNineDigits() {
        assertNull(AuthValidator.universityIdError("220234866"));
    }

    @Test
    public void passwordRejectsSevenCharacters() {
        assertNotNull(AuthValidator.passwordError("Passw1d"));
    }

    @Test
    public void passwordRequiresNumber() {
        assertNotNull(AuthValidator.passwordError("Password"));
    }

    @Test
    public void passwordRequiresUppercase() {
        assertNotNull(AuthValidator.passwordError("password1"));
    }

    @Test
    public void strongPasswordHasNoError() {
        assertNull(AuthValidator.passwordError("Password1"));
    }

    @Test
    public void universityIsRequired() {
        assertEquals("Please select your university", AuthValidator.universityError(null));
    }

    @Test
    public void emailIsBuiltFromUniversityId() {
        assertEquals("220234866@jame3i.example.com", AuthValidator.toEmail(" 220234866 "));
    }

    @Test
    public void loginPasswordIsRequired() {
        assertEquals("Password is required", AuthValidator.loginPasswordError(""));
    }

    @Test
    public void loginDoesNotCheckPasswordStrength() {
        assertNull(AuthValidator.loginPasswordError("abc"));
    }
}
