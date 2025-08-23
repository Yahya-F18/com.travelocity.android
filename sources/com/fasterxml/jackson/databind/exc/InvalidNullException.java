package com.fasterxml.jackson.databind.exc;

import ak3.C1263h;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.C34834w;

/* loaded from: classes10.dex */
public class InvalidNullException extends MismatchedInputException {
    private static final long serialVersionUID = 1;

    /* renamed from: h */
    public final C34834w f61068h;

    public InvalidNullException(AbstractC34818g abstractC34818g, String str, C34834w c34834w) {
        super(abstractC34818g.m103980Y(), str);
        this.f61068h = c34834w;
    }

    /* renamed from: x */
    public static InvalidNullException m49497x(AbstractC34818g abstractC34818g, C34834w c34834w, AbstractC34821j abstractC34821j) {
        InvalidNullException invalidNullException = new InvalidNullException(abstractC34818g, String.format("Invalid `null` value encountered for property %s", C1263h.m3885c0(c34834w, "<UNKNOWN>")), c34834w);
        if (abstractC34821j != null) {
            invalidNullException.m49501w(abstractC34821j);
        }
        return invalidNullException;
    }
}
