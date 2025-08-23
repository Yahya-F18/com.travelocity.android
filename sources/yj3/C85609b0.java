package yj3;

import bj3.AbstractC6655f;
import ij3.AbstractC34812a0;
import ij3.InterfaceC34824m;
import java.io.IOException;
import jj3.InterfaceC37005a;
import sj3.AbstractC68912h;

/* compiled from: SerializableSerializer.java */
@InterfaceC37005a
/* renamed from: yj3.b0 */
/* loaded from: classes10.dex */
public class C85609b0 extends AbstractC85625j0<InterfaceC34824m> {

    /* renamed from: f */
    public static final C85609b0 f353174f = new C85609b0();

    public C85609b0() {
        super(InterfaceC34824m.class);
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public boolean mo104079d(AbstractC34812a0 abstractC34812a0, InterfaceC34824m interfaceC34824m) {
        if (interfaceC34824m instanceof InterfaceC34824m.a) {
            return ((InterfaceC34824m.a) interfaceC34824m).mo104077m(abstractC34812a0);
        }
        return false;
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo74322f(InterfaceC34824m interfaceC34824m, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        interfaceC34824m.mo3995l(abstractC6655f, abstractC34812a0);
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final void mo74331g(InterfaceC34824m interfaceC34824m, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException {
        interfaceC34824m.mo3994j(abstractC6655f, abstractC34812a0, abstractC68912h);
    }
}
