package com.bank.account.util;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import java.util.regex.Pattern;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class StringUtil {
    public static final String EMAIL_REGEX = "^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$";
    public static boolean  isEmpty(final String string) {
        return string == null || string.trim().isEmpty();
    }

    public static boolean isAnEmail(final String string) {
        if (isEmpty(string)) return false;

        return Pattern.compile(EMAIL_REGEX)
                .matcher(string)
                .matches();
    }
}
