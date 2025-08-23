package yj3;

import bj3.AbstractC6655f;
import ij3.AbstractC34812a0;
import java.io.IOException;
import jj3.InterfaceC37005a;
import sj3.AbstractC68912h;

/* compiled from: StringSerializer.java */
@InterfaceC37005a
/* renamed from: yj3.k0 */
/* loaded from: classes10.dex */
public final class C85627k0 extends AbstractC85623i0<Object> {
    private static final long serialVersionUID = 1;

    public C85627k0() {
        super(String.class, false);
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: d */
    public boolean mo104079d(AbstractC34812a0 abstractC34812a0, Object obj) {
        return ((String) obj).isEmpty();
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: f */
    public void mo74322f(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        abstractC6655f.mo4094s1((String) obj);
    }

    @Override // yj3.AbstractC85623i0, ij3.AbstractC34825n
    /* renamed from: g */
    public final void mo74331g(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException {
        abstractC6655f.mo4094s1((String) obj);
    }
}
