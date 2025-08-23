package com.fasterxml.jackson.databind.exc;

import bj3.AbstractC6657h;
import ij3.AbstractC34821j;

/* loaded from: classes10.dex */
public class InvalidTypeIdException extends MismatchedInputException {
    private static final long serialVersionUID = 1;

    /* renamed from: h */
    public final AbstractC34821j f61069h;

    /* renamed from: i */
    public final String f61070i;

    public InvalidTypeIdException(AbstractC6657h abstractC6657h, String str, AbstractC34821j abstractC34821j, String str2) {
        super(abstractC6657h, str);
        this.f61069h = abstractC34821j;
        this.f61070i = str2;
    }

    /* renamed from: x */
    public static InvalidTypeIdException m49498x(AbstractC6657h abstractC6657h, String str, AbstractC34821j abstractC34821j, String str2) {
        return new InvalidTypeIdException(abstractC6657h, str, abstractC34821j, str2);
    }
}
