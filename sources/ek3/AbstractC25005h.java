package ek3;

import bj3.AbstractC6655f;
import bj3.EnumC6659j;
import com.fasterxml.jackson.core.type.C18756c;
import ij3.AbstractC34812a0;
import java.io.IOException;
import sj3.AbstractC68912h;
import yj3.AbstractC85625j0;

/* compiled from: JSR310SerializerBase.java */
/* renamed from: ek3.h */
/* loaded from: classes10.dex */
public abstract class AbstractC25005h<T> extends AbstractC85625j0<T> {
    private static final long serialVersionUID = 1;

    public AbstractC25005h(Class<?> cls) {
        super(cls, false);
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: g */
    public void mo74331g(T t14, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException {
        C18756c c18756cMo215325g = abstractC68912h.mo215325g(abstractC6655f, abstractC68912h.m215322d(t14, mo74323w(abstractC34812a0)));
        mo74322f(t14, abstractC6655f, abstractC34812a0);
        abstractC68912h.mo215326h(abstractC6655f, c18756cMo215325g);
    }

    /* renamed from: w */
    public abstract EnumC6659j mo74323w(AbstractC34812a0 abstractC34812a0);
}
