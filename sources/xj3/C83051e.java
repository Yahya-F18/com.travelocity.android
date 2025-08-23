package xj3;

import bj3.AbstractC6655f;
import ij3.AbstractC34812a0;
import ij3.AbstractC34821j;
import ij3.AbstractC34825n;
import ij3.EnumC34837z;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.util.List;
import jj3.InterfaceC37005a;
import sj3.AbstractC68912h;
import wj3.AbstractC79580h;
import yj3.AbstractC85608b;

/* compiled from: IndexedListSerializer.java */
@InterfaceC37005a
/* renamed from: xj3.e */
/* loaded from: classes10.dex */
public final class C83051e extends AbstractC85608b<List<?>> {
    private static final long serialVersionUID = 1;

    public C83051e(AbstractC34821j abstractC34821j, boolean z14, AbstractC68912h abstractC68912h, AbstractC34825n<Object> abstractC34825n) {
        super((Class<?>) List.class, abstractC34821j, z14, abstractC68912h, abstractC34825n);
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public boolean mo104079d(AbstractC34812a0 abstractC34812a0, List<?> list) {
        return list.isEmpty();
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public final void mo74322f(List<?> list, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        int size = list.size();
        if (size == 1 && ((this.f353170i == null && abstractC34812a0.m103767o0(EnumC34837z.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) || this.f353170i == Boolean.TRUE)) {
            mo262212A(list, abstractC6655f, abstractC34812a0);
            return;
        }
        abstractC6655f.mo4086n1(list, size);
        mo262212A(list, abstractC6655f, abstractC34812a0);
        abstractC6655f.mo4090q0();
    }

    @Override // yj3.AbstractC85608b
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public void mo262212A(List<?> list, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        AbstractC34825n<Object> abstractC34825n = this.f353172k;
        if (abstractC34825n != null) {
            m262217F(list, abstractC6655f, abstractC34812a0, abstractC34825n);
            return;
        }
        if (this.f353171j != null) {
            m262218G(list, abstractC6655f, abstractC34812a0);
            return;
        }
        int size = list.size();
        if (size == 0) {
            return;
        }
        int i14 = 0;
        try {
            AbstractC83057k abstractC83057k = this.f353173l;
            while (i14 < size) {
                Object obj = list.get(i14);
                if (obj == null) {
                    abstractC34812a0.m103730G(abstractC6655f);
                } else {
                    Class<?> cls = obj.getClass();
                    AbstractC34825n<Object> abstractC34825nMo262250j = abstractC83057k.mo262250j(cls);
                    if (abstractC34825nMo262250j == null) {
                        abstractC34825nMo262250j = this.f353167f.mo104060x() ? m268919y(abstractC83057k, abstractC34812a0.m103726C(this.f353167f, cls), abstractC34812a0) : m268920z(abstractC83057k, cls, abstractC34812a0);
                        abstractC83057k = this.f353173l;
                    }
                    abstractC34825nMo262250j.mo74322f(obj, abstractC6655f, abstractC34812a0);
                }
                i14++;
            }
        } catch (Exception e14) {
            m268994u(abstractC34812a0, e14, list, i14);
        }
    }

    /* renamed from: F */
    public void m262217F(List<?> list, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC34825n<Object> abstractC34825n) throws IOException {
        int size = list.size();
        if (size == 0) {
            return;
        }
        AbstractC68912h abstractC68912h = this.f353171j;
        for (int i14 = 0; i14 < size; i14++) {
            Object obj = list.get(i14);
            if (obj == null) {
                try {
                    abstractC34812a0.m103730G(abstractC6655f);
                } catch (Exception e14) {
                    m268994u(abstractC34812a0, e14, list, i14);
                }
            } else if (abstractC68912h == null) {
                abstractC34825n.mo74322f(obj, abstractC6655f, abstractC34812a0);
            } else {
                abstractC34825n.mo74331g(obj, abstractC6655f, abstractC34812a0, abstractC68912h);
            }
        }
    }

    /* renamed from: G */
    public void m262218G(List<?> list, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        int size = list.size();
        if (size == 0) {
            return;
        }
        int i14 = 0;
        try {
            AbstractC68912h abstractC68912h = this.f353171j;
            AbstractC83057k abstractC83057k = this.f353173l;
            while (i14 < size) {
                Object obj = list.get(i14);
                if (obj == null) {
                    abstractC34812a0.m103730G(abstractC6655f);
                } else {
                    Class<?> cls = obj.getClass();
                    AbstractC34825n<Object> abstractC34825nMo262250j = abstractC83057k.mo262250j(cls);
                    if (abstractC34825nMo262250j == null) {
                        abstractC34825nMo262250j = this.f353167f.mo104060x() ? m268919y(abstractC83057k, abstractC34812a0.m103726C(this.f353167f, cls), abstractC34812a0) : m268920z(abstractC83057k, cls, abstractC34812a0);
                        abstractC83057k = this.f353173l;
                    }
                    abstractC34825nMo262250j.mo74331g(obj, abstractC6655f, abstractC34812a0, abstractC68912h);
                }
                i14++;
            }
        } catch (Exception e14) {
            m268994u(abstractC34812a0, e14, list, i14);
        }
    }

    @Override // yj3.AbstractC85608b
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public C83051e mo262213B(InterfaceC34815d interfaceC34815d, AbstractC68912h abstractC68912h, AbstractC34825n<?> abstractC34825n, Boolean bool) {
        return new C83051e(this, interfaceC34815d, abstractC68912h, abstractC34825n, bool);
    }

    @Override // wj3.AbstractC79580h
    /* renamed from: w */
    public AbstractC79580h<?> mo250869w(AbstractC68912h abstractC68912h) {
        return new C83051e(this, this.f353168g, abstractC68912h, this.f353172k, this.f353170i);
    }

    public C83051e(C83051e c83051e, InterfaceC34815d interfaceC34815d, AbstractC68912h abstractC68912h, AbstractC34825n<?> abstractC34825n, Boolean bool) {
        super(c83051e, interfaceC34815d, abstractC68912h, abstractC34825n, bool);
    }
}
