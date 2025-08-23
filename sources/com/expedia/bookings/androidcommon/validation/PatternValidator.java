package com.expedia.bookings.androidcommon.validation;

import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public class PatternValidator implements Validator<CharSequence> {
    private Pattern mPattern;

    public PatternValidator(Pattern pattern) {
        this.mPattern = pattern;
    }

    @Override // com.expedia.bookings.androidcommon.validation.Validator
    public int validate(CharSequence charSequence) {
        int iValidate = RequiredValidator.getInstance().validate(charSequence);
        return iValidate != 0 ? iValidate : !this.mPattern.matcher(charSequence).matches() ? 2 : 0;
    }
}
