package xj3;

import bj3.AbstractC6655f;
import bj3.EnumC6659j;
import com.fasterxml.jackson.core.type.C18756c;
import ij3.AbstractC34812a0;
import ij3.AbstractC34825n;
import ij3.EnumC34837z;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.util.List;
import jj3.InterfaceC37005a;
import sj3.AbstractC68912h;
import yj3.AbstractC85611c0;

/* compiled from: IndexedStringListSerializer.java */
@InterfaceC37005a
/* renamed from: xj3.f */
/* loaded from: classes10.dex */
public final class C83052f extends AbstractC85611c0<List<String>> {

    /* renamed from: g */
    public static final C83052f f342728g = new C83052f();
    private static final long serialVersionUID = 1;

    public C83052f() {
        super(List.class);
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public void mo74331g(List<String> list, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException {
        C18756c c18756cMo215325g = abstractC68912h.mo215325g(abstractC6655f, abstractC68912h.m215322d(list, EnumC6659j.START_ARRAY));
        abstractC6655f.mo28906z(list);
        m262223z(list, abstractC6655f, abstractC34812a0, list.size());
        abstractC68912h.mo215326h(abstractC6655f, c18756cMo215325g);
    }

    @Override // yj3.AbstractC85611c0
    /* renamed from: w */
    public AbstractC34825n<?> mo262221w(InterfaceC34815d interfaceC34815d, Boolean bool) {
        return new C83052f(this, bool);
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo74322f(List<String> list, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        int size = list.size();
        if (size == 1 && ((this.f353175f == null && abstractC34812a0.m103767o0(EnumC34837z.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) || this.f353175f == Boolean.TRUE)) {
            m262223z(list, abstractC6655f, abstractC34812a0, 1);
            return;
        }
        abstractC6655f.mo4086n1(list, size);
        m262223z(list, abstractC6655f, abstractC34812a0, size);
        abstractC6655f.mo4090q0();
    }

    /* renamed from: z */
    public final void m262223z(List<String> list, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, int i14) throws IOException {
        for (int i15 = 0; i15 < i14; i15++) {
            try {
                String str = list.get(i15);
                if (str == null) {
                    abstractC34812a0.m103730G(abstractC6655f);
                } else {
                    abstractC6655f.mo4094s1(str);
                }
            } catch (Exception e14) {
                m268994u(abstractC34812a0, e14, list, i15);
                return;
            }
        }
    }

    public C83052f(C83052f c83052f, Boolean bool) {
        super(c83052f, bool);
    }
}
