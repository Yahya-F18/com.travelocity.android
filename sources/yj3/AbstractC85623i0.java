package yj3;

import bj3.AbstractC6655f;
import bj3.EnumC6659j;
import com.fasterxml.jackson.core.type.C18756c;
import ij3.AbstractC34812a0;
import java.io.IOException;
import sj3.AbstractC68912h;

/* compiled from: StdScalarSerializer.java */
/* renamed from: yj3.i0 */
/* loaded from: classes10.dex */
public abstract class AbstractC85623i0<T> extends AbstractC85625j0<T> {
    public AbstractC85623i0(Class<T> cls) {
        super(cls);
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: g */
    public void mo74331g(T t14, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException {
        C18756c c18756cMo215325g = abstractC68912h.mo215325g(abstractC6655f, abstractC68912h.m215322d(t14, EnumC6659j.VALUE_STRING));
        mo74322f(t14, abstractC6655f, abstractC34812a0);
        abstractC68912h.mo215326h(abstractC6655f, c18756cMo215325g);
    }

    public AbstractC85623i0(Class<?> cls, boolean z14) {
        super(cls);
    }
}
