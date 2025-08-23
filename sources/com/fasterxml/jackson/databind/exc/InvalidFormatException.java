package com.fasterxml.jackson.databind.exc;

import bj3.AbstractC6657h;

/* loaded from: classes10.dex */
public class InvalidFormatException extends MismatchedInputException {
    private static final long serialVersionUID = 1;

    /* renamed from: h */
    public final Object f61067h;

    public InvalidFormatException(AbstractC6657h abstractC6657h, String str, Object obj, Class<?> cls) {
        super(abstractC6657h, str, cls);
        this.f61067h = obj;
    }

    /* renamed from: x */
    public static InvalidFormatException m49496x(AbstractC6657h abstractC6657h, String str, Object obj, Class<?> cls) {
        return new InvalidFormatException(abstractC6657h, str, obj, cls);
    }
}
