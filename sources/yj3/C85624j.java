package yj3;

import bj3.AbstractC6655f;
import ij3.AbstractC34812a0;
import ij3.AbstractC34821j;
import ij3.AbstractC34825n;
import ij3.EnumC34837z;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import sj3.AbstractC68912h;
import wj3.AbstractC79580h;
import xj3.AbstractC83057k;

/* compiled from: CollectionSerializer.java */
/* renamed from: yj3.j */
/* loaded from: classes10.dex */
public class C85624j extends AbstractC85608b<Collection<?>> {
    private static final long serialVersionUID = 1;

    public C85624j(AbstractC34821j abstractC34821j, boolean z14, AbstractC68912h abstractC68912h, AbstractC34825n<Object> abstractC34825n) {
        super((Class<?>) Collection.class, abstractC34821j, z14, abstractC68912h, abstractC34825n);
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public boolean mo104079d(AbstractC34812a0 abstractC34812a0, Collection<?> collection) {
        return collection.isEmpty();
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public final void mo74322f(Collection<?> collection, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        int size = collection.size();
        if (size == 1 && ((this.f353170i == null && abstractC34812a0.m103767o0(EnumC34837z.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) || this.f353170i == Boolean.TRUE)) {
            mo262212A(collection, abstractC6655f, abstractC34812a0);
            return;
        }
        abstractC6655f.mo4086n1(collection, size);
        mo262212A(collection, abstractC6655f, abstractC34812a0);
        abstractC6655f.mo4090q0();
    }

    @Override // yj3.AbstractC85608b
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public void mo262212A(Collection<?> collection, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        abstractC6655f.mo28906z(collection);
        AbstractC34825n<Object> abstractC34825n = this.f353172k;
        if (abstractC34825n != null) {
            m268982F(collection, abstractC6655f, abstractC34812a0, abstractC34825n);
            return;
        }
        Iterator<?> it = collection.iterator();
        if (it.hasNext()) {
            AbstractC83057k abstractC83057k = this.f353173l;
            AbstractC68912h abstractC68912h = this.f353171j;
            int i14 = 0;
            do {
                try {
                    Object next = it.next();
                    if (next == null) {
                        abstractC34812a0.m103730G(abstractC6655f);
                    } else {
                        Class<?> cls = next.getClass();
                        AbstractC34825n<Object> abstractC34825nMo262250j = abstractC83057k.mo262250j(cls);
                        if (abstractC34825nMo262250j == null) {
                            abstractC34825nMo262250j = this.f353167f.mo104060x() ? m268919y(abstractC83057k, abstractC34812a0.m103726C(this.f353167f, cls), abstractC34812a0) : m268920z(abstractC83057k, cls, abstractC34812a0);
                            abstractC83057k = this.f353173l;
                        }
                        if (abstractC68912h == null) {
                            abstractC34825nMo262250j.mo74322f(next, abstractC6655f, abstractC34812a0);
                        } else {
                            abstractC34825nMo262250j.mo74331g(next, abstractC6655f, abstractC34812a0, abstractC68912h);
                        }
                    }
                    i14++;
                } catch (Exception e14) {
                    m268994u(abstractC34812a0, e14, collection, i14);
                    return;
                }
            } while (it.hasNext());
        }
    }

    /* renamed from: F */
    public void m268982F(Collection<?> collection, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC34825n<Object> abstractC34825n) throws IOException {
        Iterator<?> it = collection.iterator();
        if (it.hasNext()) {
            AbstractC68912h abstractC68912h = this.f353171j;
            int i14 = 0;
            do {
                Object next = it.next();
                if (next == null) {
                    try {
                        abstractC34812a0.m103730G(abstractC6655f);
                    } catch (Exception e14) {
                        m268994u(abstractC34812a0, e14, collection, i14);
                    }
                } else if (abstractC68912h == null) {
                    abstractC34825n.mo74322f(next, abstractC6655f, abstractC34812a0);
                } else {
                    abstractC34825n.mo74331g(next, abstractC6655f, abstractC34812a0, abstractC68912h);
                }
                i14++;
            } while (it.hasNext());
        }
    }

    @Override // yj3.AbstractC85608b
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public C85624j mo262213B(InterfaceC34815d interfaceC34815d, AbstractC68912h abstractC68912h, AbstractC34825n<?> abstractC34825n, Boolean bool) {
        return new C85624j(this, interfaceC34815d, abstractC68912h, abstractC34825n, bool);
    }

    @Override // wj3.AbstractC79580h
    /* renamed from: w */
    public AbstractC79580h<?> mo250869w(AbstractC68912h abstractC68912h) {
        return new C85624j(this, this.f353168g, abstractC68912h, this.f353172k, this.f353170i);
    }

    public C85624j(C85624j c85624j, InterfaceC34815d interfaceC34815d, AbstractC68912h abstractC68912h, AbstractC34825n<?> abstractC34825n, Boolean bool) {
        super(c85624j, interfaceC34815d, abstractC68912h, abstractC34825n, bool);
    }
}
