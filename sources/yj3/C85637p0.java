package yj3;

import ak3.C1280y;
import bj3.AbstractC6655f;
import bj3.EnumC6659j;
import com.fasterxml.jackson.core.type.C18756c;
import ij3.AbstractC34812a0;
import java.io.IOException;
import jj3.InterfaceC37005a;
import sj3.AbstractC68912h;

/* compiled from: TokenBufferSerializer.java */
@InterfaceC37005a
/* renamed from: yj3.p0 */
/* loaded from: classes10.dex */
public class C85637p0 extends AbstractC85625j0<C1280y> {
    public C85637p0() {
        super(C1280y.class);
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo74322f(C1280y c1280y, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        c1280y.m4066S1(abstractC6655f);
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public final void mo74331g(C1280y c1280y, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException {
        C18756c c18756cMo215325g = abstractC68912h.mo215325g(abstractC6655f, abstractC68912h.m215322d(c1280y, EnumC6659j.VALUE_EMBEDDED_OBJECT));
        mo74322f(c1280y, abstractC6655f, abstractC34812a0);
        abstractC68912h.mo215326h(abstractC6655f, c18756cMo215325g);
    }
}
