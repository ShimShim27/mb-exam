package com.bank.account.unit.util;

import com.bank.account.util.StringUtil;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class StringUtilTest {

    @Test
    @DisplayName("String empty validation related tests")
    public void testIsEmpty() {
        assertTrue(StringUtil.isEmpty(null), "Null string should return true");
        assertTrue(StringUtil.isEmpty(""), "Empty string should return true");
        assertTrue(StringUtil.isEmpty("  "), "Empty spaces string should return true");
        assertFalse(StringUtil.isEmpty("dsad"), "Non empty string should return false");
    }

    @Test
    @DisplayName("Email string related test")
    public void testEmail() {
        assertFalse(StringUtil.isAnEmail(null), "Null string should return false");
        assertFalse(StringUtil.isAnEmail(""), "Empty string should return false");
        assertFalse(StringUtil.isAnEmail("@@@"), "Invalid email should return false");
        assertFalse(StringUtil.isAnEmail("test@gmail.comtest@gmail.com"), "Invalid email should return false");
        assertTrue(StringUtil.isAnEmail("test@gmail.come"), "Valid email should return true");
        assertTrue(StringUtil.isAnEmail("aaaadsadsadsadsadsad.212@gmail.com"), "Valid email should return true");
    }
}
