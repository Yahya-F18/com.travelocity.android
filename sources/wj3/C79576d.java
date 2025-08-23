package wj3;

import ak3.AbstractC1272q;
import bj3.AbstractC6655f;
import ij3.AbstractC34812a0;
import ij3.AbstractC34821j;
import ij3.AbstractC34825n;
import java.io.IOException;
import java.util.Set;
import xj3.C83048b;
import xj3.C83055i;
import xj3.C83065s;
import yj3.AbstractC85612d;

/* compiled from: BeanSerializer.java */
/* renamed from: wj3.d */
/* loaded from: classes10.dex */
public class C79576d extends AbstractC85612d {
    private static final long serialVersionUID = 29;

    public C79576d(AbstractC34821j abstractC34821j, C79577e c79577e, C79575c[] c79575cArr, C79575c[] c79575cArr2) {
        super(abstractC34821j, c79577e, c79575cArr, c79575cArr2);
    }

    /* renamed from: J */
    public static C79576d m250816J(AbstractC34821j abstractC34821j, C79577e c79577e) {
        return new C79576d(abstractC34821j, c79577e, AbstractC85612d.f353177o, null);
    }

    @Override // yj3.AbstractC85612d
    /* renamed from: A */
    public AbstractC85612d mo250817A() {
        return (this.f353184l == null && this.f353181i == null && this.f353182j == null) ? new C83048b(this) : this;
    }

    @Override // yj3.AbstractC85612d
    /* renamed from: F */
    public AbstractC85612d mo250818F(Set<String> set, Set<String> set2) {
        return new C79576d(this, set, set2);
    }

    @Override // yj3.AbstractC85612d
    /* renamed from: G */
    public AbstractC85612d mo250819G(Object obj) {
        return new C79576d(this, this.f353184l, obj);
    }

    @Override // yj3.AbstractC85612d
    /* renamed from: H */
    public AbstractC85612d mo250820H(C83055i c83055i) {
        return new C79576d(this, c83055i, this.f353182j);
    }

    @Override // yj3.AbstractC85612d
    /* renamed from: I */
    public AbstractC85612d mo250821I(C79575c[] c79575cArr, C79575c[] c79575cArr2) {
        return new C79576d(this, c79575cArr, c79575cArr2);
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: f */
    public final void mo74322f(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        if (this.f353184l != null) {
            abstractC6655f.mo28906z(obj);
            m268934y(obj, abstractC6655f, abstractC34812a0, true);
            return;
        }
        abstractC6655f.mo4089p1(obj);
        if (this.f353182j != null) {
            m268931E(obj, abstractC6655f, abstractC34812a0);
        } else {
            m268930D(obj, abstractC6655f, abstractC34812a0);
        }
        abstractC6655f.mo4095t0();
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: h */
    public AbstractC34825n<Object> mo104081h(AbstractC1272q abstractC1272q) {
        return new C83065s(this, abstractC1272q);
    }

    public String toString() {
        return "BeanSerializer for " + mo104078c().getName();
    }

    public C79576d(AbstractC85612d abstractC85612d, C83055i c83055i, Object obj) {
        super(abstractC85612d, c83055i, obj);
    }

    public C79576d(AbstractC85612d abstractC85612d, Set<String> set, Set<String> set2) {
        super(abstractC85612d, set, set2);
    }

    public C79576d(AbstractC85612d abstractC85612d, C79575c[] c79575cArr, C79575c[] c79575cArr2) {
        super(abstractC85612d, c79575cArr, c79575cArr2);
    }
}
