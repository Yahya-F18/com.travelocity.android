package com.expedia.bookings.androidcommon.validation;

/* loaded from: classes3.dex */
public class RequiredValidator implements Validator<CharSequence> {
    private static final RequiredValidator INSTANCE = new RequiredValidator();

    private RequiredValidator() {
    }

    public static RequiredValidator getInstance() {
        return INSTANCE;
    }

    @Override // com.expedia.bookings.androidcommon.validation.Validator
    public int validate(CharSequence charSequence) {
        return (charSequence == null || charSequence.length() == 0) ? 1 : 0;
    }
}
