package com.fasterxml.jackson.databind.exc;

import bj3.AbstractC6657h;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34821j;

/* loaded from: classes10.dex */
public class ValueInstantiationException extends JsonMappingException {

    /* renamed from: g */
    public final AbstractC34821j f61076g;

    public ValueInstantiationException(AbstractC6657h abstractC6657h, String str, AbstractC34821j abstractC34821j, Throwable th4) {
        super(abstractC6657h, str, th4);
        this.f61076g = abstractC34821j;
    }

    /* renamed from: u */
    public static ValueInstantiationException m49503u(AbstractC6657h abstractC6657h, String str, AbstractC34821j abstractC34821j, Throwable th4) {
        return new ValueInstantiationException(abstractC6657h, str, abstractC34821j, th4);
    }
}
