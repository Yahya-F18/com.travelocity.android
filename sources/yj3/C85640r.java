package yj3;

import bj3.AbstractC6655f;
import ij3.AbstractC34812a0;
import ij3.AbstractC34821j;
import ij3.AbstractC34825n;
import ij3.EnumC34837z;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.util.Iterator;
import jj3.InterfaceC37005a;
import sj3.AbstractC68912h;
import wj3.AbstractC79580h;

/* compiled from: IterableSerializer.java */
@InterfaceC37005a
/* renamed from: yj3.r */
/* loaded from: classes10.dex */
public class C85640r extends AbstractC85608b<Iterable<?>> {
    public C85640r(AbstractC34821j abstractC34821j, boolean z14, AbstractC68912h abstractC68912h) {
        super((Class<?>) Iterable.class, abstractC34821j, z14, abstractC68912h, (AbstractC34825n<Object>) null);
    }

    /* renamed from: C */
    public boolean m269026C(Iterable<?> iterable) {
        if (iterable == null) {
            return false;
        }
        Iterator<?> it = iterable.iterator();
        if (!it.hasNext()) {
            return false;
        }
        it.next();
        return !it.hasNext();
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public boolean mo104079d(AbstractC34812a0 abstractC34812a0, Iterable<?> iterable) {
        return !iterable.iterator().hasNext();
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public final void mo74322f(Iterable<?> iterable, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        if (((this.f353170i == null && abstractC34812a0.m103767o0(EnumC34837z.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) || this.f353170i == Boolean.TRUE) && m269026C(iterable)) {
            mo262212A(iterable, abstractC6655f, abstractC34812a0);
            return;
        }
        abstractC6655f.mo4084m1(iterable);
        mo262212A(iterable, abstractC6655f, abstractC34812a0);
        abstractC6655f.mo4090q0();
    }

    @Override // yj3.AbstractC85608b
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public void mo262212A(Iterable<?> iterable, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        AbstractC34825n<Object> abstractC34825n;
        Iterator<?> it = iterable.iterator();
        if (it.hasNext()) {
            AbstractC68912h abstractC68912h = this.f353171j;
            Class<?> cls = null;
            AbstractC34825n<Object> abstractC34825nM103746W = null;
            do {
                Object next = it.next();
                if (next == null) {
                    abstractC34812a0.m103730G(abstractC6655f);
                } else {
                    AbstractC34825n<Object> abstractC34825n2 = this.f353172k;
                    if (abstractC34825n2 == null) {
                        Class<?> cls2 = next.getClass();
                        if (cls2 != cls) {
                            abstractC34825nM103746W = abstractC34812a0.m103746W(cls2, this.f353168g);
                            cls = cls2;
                        }
                        abstractC34825n = abstractC34825nM103746W;
                    } else {
                        abstractC34825n = abstractC34825nM103746W;
                        abstractC34825nM103746W = abstractC34825n2;
                    }
                    if (abstractC68912h == null) {
                        abstractC34825nM103746W.mo74322f(next, abstractC6655f, abstractC34812a0);
                    } else {
                        abstractC34825nM103746W.mo74331g(next, abstractC6655f, abstractC34812a0, abstractC68912h);
                    }
                    abstractC34825nM103746W = abstractC34825n;
                }
            } while (it.hasNext());
        }
    }

    @Override // yj3.AbstractC85608b
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public C85640r mo262213B(InterfaceC34815d interfaceC34815d, AbstractC68912h abstractC68912h, AbstractC34825n<?> abstractC34825n, Boolean bool) {
        return new C85640r(this, interfaceC34815d, abstractC68912h, abstractC34825n, bool);
    }

    @Override // wj3.AbstractC79580h
    /* renamed from: w */
    public AbstractC79580h<?> mo250869w(AbstractC68912h abstractC68912h) {
        return new C85640r(this, this.f353168g, abstractC68912h, this.f353172k, this.f353170i);
    }

    public C85640r(C85640r c85640r, InterfaceC34815d interfaceC34815d, AbstractC68912h abstractC68912h, AbstractC34825n<?> abstractC34825n, Boolean bool) {
        super(c85640r, interfaceC34815d, abstractC68912h, abstractC34825n, bool);
    }
}
