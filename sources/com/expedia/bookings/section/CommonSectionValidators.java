package com.expedia.bookings.section;

import android.text.TextUtils;
import com.expedia.bookings.androidcommon.validation.PatternValidator;
import com.expedia.bookings.androidcommon.validation.Validator;
import java.util.Locale;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public class CommonSectionValidators {
    public static final Validator<String> EMAIL_STRING_VALIDATIOR_STRICT = new Validator<String>() { // from class: com.expedia.bookings.section.CommonSectionValidators.1
        private static final String STRICT_EMAIL_VALIDATION_REGEX = "(?:[a-zA-Z0-9!#$%\\&'*+/=?\\^_`{|}~-]+(?:\\.[a-zA-Z0-9!#$%\\&'*+/=?\\^_`{|}~-]+)*|\\\"(?:[\\x01-\\x08\\x0b\\x0c\\x0e-\\x1f\\x21\\x23-\\x5b\\x5d-\\x7f]|\\\\[\\x01-\\x09\\x0b\\x0c\\x0e-\\x7f])*\\\")@(?:(?:[a-z0-9](?:[a-z0-9-]*[a-z0-9])?\\.)+[a-z0-9](?:[a-z0-9-]*[a-z0-9])?|\\[(?:(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.){3}(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?|[a-z0-9-]*[a-z0-9]:(?:[\\x01-\\x08\\x0b\\x0c\\x0e-\\x1f\\x21-\\x5a\\x53-\\x7f]|\\\\[\\x01-\\x09\\x0b\\x0c\\x0e-\\x7f])+)\\])";
        PatternValidator mValidator = new PatternValidator(Pattern.compile(STRICT_EMAIL_VALIDATION_REGEX));

        @Override // com.expedia.bookings.androidcommon.validation.Validator
        public int validate(String str) {
            if (TextUtils.isEmpty(str)) {
                return 1;
            }
            if (str.length() >= 132) {
                return 2;
            }
            return this.mValidator.validate((CharSequence) str.toLowerCase(Locale.ENGLISH));
        }
    };
}
