package xj3;

import ak3.AbstractC1272q;
import bj3.AbstractC6655f;
import ij3.AbstractC34812a0;
import ij3.AbstractC34825n;
import ij3.EnumC34837z;
import java.io.IOException;
import java.io.Serializable;
import java.util.Set;
import sj3.AbstractC68912h;
import wj3.C79575c;
import yj3.AbstractC85612d;

/* compiled from: UnwrappingBeanSerializer.java */
/* renamed from: xj3.s */
/* loaded from: classes10.dex */
public class C83065s extends AbstractC85612d implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: p */
    public final AbstractC1272q f342779p;

    public C83065s(AbstractC85612d abstractC85612d, AbstractC1272q abstractC1272q) {
        super(abstractC85612d, abstractC1272q);
        this.f342779p = abstractC1272q;
    }

    @Override // yj3.AbstractC85612d
    /* renamed from: F */
    public AbstractC85612d mo250818F(Set<String> set, Set<String> set2) {
        return new C83065s(this, set, set2);
    }

    @Override // yj3.AbstractC85612d
    /* renamed from: G */
    public AbstractC85612d mo250819G(Object obj) {
        return new C83065s(this, this.f353184l, obj);
    }

    @Override // yj3.AbstractC85612d
    /* renamed from: H */
    public AbstractC85612d mo250820H(C83055i c83055i) {
        return new C83065s(this, c83055i);
    }

    @Override // yj3.AbstractC85612d
    /* renamed from: I */
    public AbstractC85612d mo250821I(C79575c[] c79575cArr, C79575c[] c79575cArr2) {
        return new C83065s(this, c79575cArr, c79575cArr2);
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: e */
    public boolean mo104080e() {
        return true;
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: f */
    public final void mo74322f(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        abstractC6655f.mo28906z(obj);
        if (this.f353184l != null) {
            m268934y(obj, abstractC6655f, abstractC34812a0, false);
        } else if (this.f353182j != null) {
            m268931E(obj, abstractC6655f, abstractC34812a0);
        } else {
            m268930D(obj, abstractC6655f, abstractC34812a0);
        }
    }

    @Override // yj3.AbstractC85612d, ij3.AbstractC34825n
    /* renamed from: g */
    public void mo74331g(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws UnsupportedOperationException, IOException, IllegalArgumentException {
        if (abstractC34812a0.m103767o0(EnumC34837z.FAIL_ON_UNWRAPPED_TYPE_IDENTIFIERS)) {
            abstractC34812a0.m103910r(mo104078c(), "Unwrapped property requires use of type information: cannot serialize without disabling `SerializationFeature.FAIL_ON_UNWRAPPED_TYPE_IDENTIFIERS`");
        }
        abstractC6655f.mo28906z(obj);
        if (this.f353184l != null) {
            m268933x(obj, abstractC6655f, abstractC34812a0, abstractC68912h);
        } else if (this.f353182j != null) {
            m268931E(obj, abstractC6655f, abstractC34812a0);
        } else {
            m268930D(obj, abstractC6655f, abstractC34812a0);
        }
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: h */
    public AbstractC34825n<Object> mo104081h(AbstractC1272q abstractC1272q) {
        return new C83065s(this, abstractC1272q);
    }

    public String toString() {
        return "UnwrappingBeanSerializer for " + mo104078c().getName();
    }

    public C83065s(C83065s c83065s, C83055i c83055i) {
        super(c83065s, c83055i);
        this.f342779p = c83065s.f342779p;
    }

    public C83065s(C83065s c83065s, C83055i c83055i, Object obj) {
        super(c83065s, c83055i, obj);
        this.f342779p = c83065s.f342779p;
    }

    public C83065s(C83065s c83065s, Set<String> set, Set<String> set2) {
        super(c83065s, set, set2);
        this.f342779p = c83065s.f342779p;
    }

    public C83065s(C83065s c83065s, C79575c[] c79575cArr, C79575c[] c79575cArr2) {
        super(c83065s, c79575cArr, c79575cArr2);
        this.f342779p = c83065s.f342779p;
    }

    @Override // yj3.AbstractC85612d
    /* renamed from: A */
    public AbstractC85612d mo250817A() {
        return this;
    }
}
