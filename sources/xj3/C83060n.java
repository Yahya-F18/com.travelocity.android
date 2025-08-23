package xj3;

import bj3.AbstractC6655f;
import bj3.EnumC6659j;
import com.fasterxml.jackson.core.type.C18756c;
import ij3.AbstractC34812a0;
import ij3.AbstractC34825n;
import ij3.EnumC34837z;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.util.Collection;
import jj3.InterfaceC37005a;
import sj3.AbstractC68912h;
import yj3.AbstractC85611c0;

/* compiled from: StringCollectionSerializer.java */
@InterfaceC37005a
/* renamed from: xj3.n */
/* loaded from: classes10.dex */
public class C83060n extends AbstractC85611c0<Collection<String>> {

    /* renamed from: g */
    public static final C83060n f342773g = new C83060n();

    public C83060n() {
        super(Collection.class);
    }

    /* renamed from: z */
    private final void m262267z(Collection<String> collection, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        int i14 = 0;
        try {
            for (String str : collection) {
                if (str == null) {
                    abstractC34812a0.m103730G(abstractC6655f);
                } else {
                    abstractC6655f.mo4094s1(str);
                }
                i14++;
            }
        } catch (Exception e14) {
            m268994u(abstractC34812a0, e14, collection, i14);
        }
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public void mo74331g(Collection<String> collection, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException {
        C18756c c18756cMo215325g = abstractC68912h.mo215325g(abstractC6655f, abstractC68912h.m215322d(collection, EnumC6659j.START_ARRAY));
        abstractC6655f.mo28906z(collection);
        m262267z(collection, abstractC6655f, abstractC34812a0);
        abstractC68912h.mo215326h(abstractC6655f, c18756cMo215325g);
    }

    @Override // yj3.AbstractC85611c0
    /* renamed from: w */
    public AbstractC34825n<?> mo262221w(InterfaceC34815d interfaceC34815d, Boolean bool) {
        return new C83060n(this, bool);
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo74322f(Collection<String> collection, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        int size = collection.size();
        if (size == 1 && ((this.f353175f == null && abstractC34812a0.m103767o0(EnumC34837z.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) || this.f353175f == Boolean.TRUE)) {
            m262267z(collection, abstractC6655f, abstractC34812a0);
            return;
        }
        abstractC6655f.mo4086n1(collection, size);
        m262267z(collection, abstractC6655f, abstractC34812a0);
        abstractC6655f.mo4090q0();
    }

    public C83060n(C83060n c83060n, Boolean bool) {
        super(c83060n, bool);
    }
}
