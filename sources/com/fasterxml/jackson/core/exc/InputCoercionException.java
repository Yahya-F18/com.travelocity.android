package com.fasterxml.jackson.core.exc;

import bj3.AbstractC6657h;
import bj3.EnumC6659j;

/* loaded from: classes9.dex */
public class InputCoercionException extends StreamReadException {
    private static final long serialVersionUID = 1;

    /* renamed from: f */
    public final EnumC6659j f61038f;

    /* renamed from: g */
    public final Class<?> f61039g;

    public InputCoercionException(AbstractC6657h abstractC6657h, String str, EnumC6659j enumC6659j, Class<?> cls) {
        super(abstractC6657h, str);
        this.f61038f = enumC6659j;
        this.f61039g = cls;
    }
}
