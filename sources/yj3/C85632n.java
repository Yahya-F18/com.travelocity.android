package yj3;

import bj3.AbstractC6655f;
import ij3.AbstractC34812a0;
import ij3.AbstractC34821j;
import ij3.AbstractC34825n;
import ij3.EnumC34837z;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.util.EnumSet;
import java.util.Iterator;
import sj3.AbstractC68912h;

/* compiled from: EnumSetSerializer.java */
/* renamed from: yj3.n */
/* loaded from: classes10.dex */
public class C85632n extends AbstractC85608b<EnumSet<? extends Enum<?>>> {
    public C85632n(AbstractC34821j abstractC34821j) {
        super((Class<?>) EnumSet.class, abstractC34821j, true, (AbstractC68912h) null, (AbstractC34825n<Object>) null);
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public boolean mo104079d(AbstractC34812a0 abstractC34812a0, EnumSet<? extends Enum<?>> enumSet) {
        return enumSet.isEmpty();
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public final void mo74322f(EnumSet<? extends Enum<?>> enumSet, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        int size = enumSet.size();
        if (size == 1 && ((this.f353170i == null && abstractC34812a0.m103767o0(EnumC34837z.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) || this.f353170i == Boolean.TRUE)) {
            mo262212A(enumSet, abstractC6655f, abstractC34812a0);
            return;
        }
        abstractC6655f.mo4086n1(enumSet, size);
        mo262212A(enumSet, abstractC6655f, abstractC34812a0);
        abstractC6655f.mo4090q0();
    }

    @Override // yj3.AbstractC85608b
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public void mo262212A(EnumSet<? extends Enum<?>> enumSet, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        AbstractC34825n<Object> abstractC34825nM103733J = this.f353172k;
        Iterator<? extends Enum<?>> it = enumSet.iterator();
        while (it.hasNext()) {
            Enum<?> next = it.next();
            if (abstractC34825nM103733J == null) {
                abstractC34825nM103733J = abstractC34812a0.m103733J(next.getDeclaringClass(), this.f353168g);
            }
            abstractC34825nM103733J.mo74322f(next, abstractC6655f, abstractC34812a0);
        }
    }

    @Override // yj3.AbstractC85608b
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public C85632n mo262213B(InterfaceC34815d interfaceC34815d, AbstractC68912h abstractC68912h, AbstractC34825n<?> abstractC34825n, Boolean bool) {
        return new C85632n(this, interfaceC34815d, abstractC68912h, abstractC34825n, bool);
    }

    public C85632n(C85632n c85632n, InterfaceC34815d interfaceC34815d, AbstractC68912h abstractC68912h, AbstractC34825n<?> abstractC34825n, Boolean bool) {
        super(c85632n, interfaceC34815d, abstractC68912h, abstractC34825n, bool);
    }

    @Override // wj3.AbstractC79580h
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public C85632n mo250869w(AbstractC68912h abstractC68912h) {
        return this;
    }
}
