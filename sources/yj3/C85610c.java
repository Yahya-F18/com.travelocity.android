package yj3;

import ak3.AbstractC1272q;
import ij3.AbstractC34825n;
import ij3.InterfaceC34815d;
import java.util.concurrent.atomic.AtomicReference;
import sj3.AbstractC68912h;
import zj3.C87923j;

/* compiled from: AtomicReferenceSerializer.java */
/* renamed from: yj3.c */
/* loaded from: classes10.dex */
public class C85610c extends AbstractC85607a0<AtomicReference<?>> {
    private static final long serialVersionUID = 1;

    public C85610c(C87923j c87923j, boolean z14, AbstractC68912h abstractC68912h, AbstractC34825n<Object> abstractC34825n) {
        super(c87923j, z14, abstractC68912h, abstractC34825n);
    }

    @Override // yj3.AbstractC85607a0
    /* renamed from: C */
    public AbstractC85607a0<AtomicReference<?>> mo268913C(Object obj, boolean z14) {
        return new C85610c(this, this.f353159g, this.f353160h, this.f353161i, this.f353162j, obj, z14);
    }

    @Override // yj3.AbstractC85607a0
    /* renamed from: D */
    public AbstractC85607a0<AtomicReference<?>> mo268914D(InterfaceC34815d interfaceC34815d, AbstractC68912h abstractC68912h, AbstractC34825n<?> abstractC34825n, AbstractC1272q abstractC1272q) {
        return new C85610c(this, interfaceC34815d, abstractC68912h, abstractC34825n, abstractC1272q, this.f353164l, this.f353165m);
    }

    @Override // yj3.AbstractC85607a0
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public Object mo268917y(AtomicReference<?> atomicReference) {
        return atomicReference.get();
    }

    @Override // yj3.AbstractC85607a0
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public Object mo268918z(AtomicReference<?> atomicReference) {
        return atomicReference.get();
    }

    @Override // yj3.AbstractC85607a0
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public boolean mo268911A(AtomicReference<?> atomicReference) {
        return atomicReference.get() != null;
    }

    public C85610c(C85610c c85610c, InterfaceC34815d interfaceC34815d, AbstractC68912h abstractC68912h, AbstractC34825n<?> abstractC34825n, AbstractC1272q abstractC1272q, Object obj, boolean z14) {
        super(c85610c, interfaceC34815d, abstractC68912h, abstractC34825n, abstractC1272q, obj, z14);
    }
}
