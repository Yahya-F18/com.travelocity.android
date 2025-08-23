package com.fasterxml.jackson.databind.exc;

import ak3.C1263h;
import bj3.AbstractC6657h;
import bj3.C6656g;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34821j;

/* loaded from: classes10.dex */
public class MismatchedInputException extends JsonMappingException {

    /* renamed from: g */
    public Class<?> f61071g;

    public MismatchedInputException(AbstractC6657h abstractC6657h, String str) {
        this(abstractC6657h, str, (AbstractC34821j) null);
    }

    /* renamed from: u */
    public static MismatchedInputException m49499u(AbstractC6657h abstractC6657h, AbstractC34821j abstractC34821j, String str) {
        return new MismatchedInputException(abstractC6657h, str, abstractC34821j);
    }

    /* renamed from: v */
    public static MismatchedInputException m49500v(AbstractC6657h abstractC6657h, Class<?> cls, String str) {
        return new MismatchedInputException(abstractC6657h, str, cls);
    }

    /* renamed from: w */
    public MismatchedInputException m49501w(AbstractC34821j abstractC34821j) {
        this.f61071g = abstractC34821j.m104054r();
        return this;
    }

    public MismatchedInputException(AbstractC6657h abstractC6657h, String str, C6656g c6656g) {
        super(abstractC6657h, str, c6656g);
    }

    public MismatchedInputException(AbstractC6657h abstractC6657h, String str, Class<?> cls) {
        super(abstractC6657h, str);
        this.f61071g = cls;
    }

    public MismatchedInputException(AbstractC6657h abstractC6657h, String str, AbstractC34821j abstractC34821j) {
        super(abstractC6657h, str);
        this.f61071g = C1263h.m3887d0(abstractC34821j);
    }
}
