package yj3;

import bj3.AbstractC6655f;
import bj3.EnumC6659j;
import ij3.AbstractC34812a0;
import ij3.AbstractC34821j;
import java.io.IOException;
import jj3.InterfaceC37005a;
import sj3.AbstractC68912h;

/* compiled from: ToEmptyObjectSerializer.java */
@InterfaceC37005a
/* renamed from: yj3.m0 */
/* loaded from: classes10.dex */
public class C85631m0 extends AbstractC85625j0<Object> {
    public C85631m0(Class<?> cls) {
        super(cls, false);
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: d */
    public boolean mo104079d(AbstractC34812a0 abstractC34812a0, Object obj) {
        return true;
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: f */
    public void mo74322f(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        abstractC6655f.mo4091q1(obj, 0);
        abstractC6655f.mo4095t0();
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: g */
    public void mo74331g(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException {
        abstractC68912h.mo215326h(abstractC6655f, abstractC68912h.mo215325g(abstractC6655f, abstractC68912h.m215322d(obj, EnumC6659j.START_OBJECT)));
    }

    public C85631m0(AbstractC34821j abstractC34821j) {
        super(abstractC34821j);
    }
}
