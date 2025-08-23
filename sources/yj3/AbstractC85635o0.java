package yj3;

import bj3.AbstractC6655f;
import bj3.EnumC6659j;
import com.fasterxml.jackson.core.type.C18756c;
import ij3.AbstractC34812a0;
import java.io.IOException;
import sj3.AbstractC68912h;

/* compiled from: ToStringSerializerBase.java */
/* renamed from: yj3.o0 */
/* loaded from: classes10.dex */
public abstract class AbstractC85635o0 extends AbstractC85625j0<Object> {
    public AbstractC85635o0(Class<?> cls) {
        super(cls, false);
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: d */
    public boolean mo104079d(AbstractC34812a0 abstractC34812a0, Object obj) {
        return mo74359w(obj).isEmpty();
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: f */
    public void mo74322f(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        abstractC6655f.mo4094s1(mo74359w(obj));
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: g */
    public void mo74331g(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException {
        C18756c c18756cMo215325g = abstractC68912h.mo215325g(abstractC6655f, abstractC68912h.m215322d(obj, EnumC6659j.VALUE_STRING));
        mo74322f(obj, abstractC6655f, abstractC34812a0);
        abstractC68912h.mo215326h(abstractC6655f, c18756cMo215325g);
    }

    /* renamed from: w */
    public abstract String mo74359w(Object obj);
}
