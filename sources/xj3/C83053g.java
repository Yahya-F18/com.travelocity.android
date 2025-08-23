package xj3;

import bj3.AbstractC6655f;
import ij3.AbstractC34812a0;
import ij3.AbstractC34821j;
import ij3.AbstractC34825n;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.util.Iterator;
import jj3.InterfaceC37005a;
import sj3.AbstractC68912h;
import wj3.AbstractC79580h;
import yj3.AbstractC85608b;

/* compiled from: IteratorSerializer.java */
@InterfaceC37005a
/* renamed from: xj3.g */
/* loaded from: classes10.dex */
public class C83053g extends AbstractC85608b<Iterator<?>> {
    public C83053g(AbstractC34821j abstractC34821j, boolean z14, AbstractC68912h abstractC68912h) {
        super((Class<?>) Iterator.class, abstractC34821j, z14, abstractC68912h, (AbstractC34825n<Object>) null);
    }

    /* renamed from: C */
    public void m262224C(Iterator<?> it, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        AbstractC68912h abstractC68912h = this.f353171j;
        AbstractC83057k abstractC83057k = this.f353173l;
        do {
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
        } while (it.hasNext());
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public boolean mo104079d(AbstractC34812a0 abstractC34812a0, Iterator<?> it) {
        return !it.hasNext();
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public final void mo74322f(Iterator<?> it, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        abstractC6655f.mo4084m1(it);
        mo262212A(it, abstractC6655f, abstractC34812a0);
        abstractC6655f.mo4090q0();
    }

    @Override // yj3.AbstractC85608b
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public void mo262212A(Iterator<?> it, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        if (it.hasNext()) {
            AbstractC34825n<Object> abstractC34825n = this.f353172k;
            if (abstractC34825n == null) {
                m262224C(it, abstractC6655f, abstractC34812a0);
                return;
            }
            AbstractC68912h abstractC68912h = this.f353171j;
            do {
                Object next = it.next();
                if (next == null) {
                    abstractC34812a0.m103730G(abstractC6655f);
                } else if (abstractC68912h == null) {
                    abstractC34825n.mo74322f(next, abstractC6655f, abstractC34812a0);
                } else {
                    abstractC34825n.mo74331g(next, abstractC6655f, abstractC34812a0, abstractC68912h);
                }
            } while (it.hasNext());
        }
    }

    @Override // yj3.AbstractC85608b
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public C83053g mo262213B(InterfaceC34815d interfaceC34815d, AbstractC68912h abstractC68912h, AbstractC34825n<?> abstractC34825n, Boolean bool) {
        return new C83053g(this, interfaceC34815d, abstractC68912h, abstractC34825n, bool);
    }

    @Override // wj3.AbstractC79580h
    /* renamed from: w */
    public AbstractC79580h<?> mo250869w(AbstractC68912h abstractC68912h) {
        return new C83053g(this, this.f353168g, abstractC68912h, this.f353172k, this.f353170i);
    }

    public C83053g(C83053g c83053g, InterfaceC34815d interfaceC34815d, AbstractC68912h abstractC68912h, AbstractC34825n<?> abstractC34825n, Boolean bool) {
        super(c83053g, interfaceC34815d, abstractC68912h, abstractC34825n, bool);
    }
}
