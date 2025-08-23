package vj3;

import bj3.AbstractC6655f;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import ej3.C24968i;
import ij3.AbstractC34812a0;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* compiled from: IntNode.java */
/* renamed from: vj3.j */
/* loaded from: classes10.dex */
public class C77872j extends AbstractC77880r {

    /* renamed from: e */
    public static final C77872j[] f318999e = new C77872j[12];

    /* renamed from: d */
    public final int f319000d;

    static {
        for (int i14 = 0; i14 < 12; i14++) {
            f318999e[i14] = new C77872j(i14 - 1);
        }
    }

    public C77872j(int i14) {
        this.f319000d = i14;
    }

    /* renamed from: K */
    public static C77872j m244819K(int i14) {
        return (i14 > 10 || i14 < -1) ? new C77872j(i14) : f318999e[i14 - (-1)];
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: C */
    public Number mo104065C() {
        return Integer.valueOf(this.f319000d);
    }

    @Override // vj3.AbstractC77880r
    /* renamed from: E */
    public boolean mo244807E() {
        return true;
    }

    @Override // vj3.AbstractC77880r
    /* renamed from: F */
    public boolean mo244808F() {
        return true;
    }

    @Override // vj3.AbstractC77880r
    /* renamed from: G */
    public int mo244809G() {
        return this.f319000d;
    }

    @Override // vj3.AbstractC77880r
    /* renamed from: J */
    public long mo244810J() {
        return this.f319000d;
    }

    @Override // vj3.AbstractC77864b, bj3.InterfaceC6667r
    /* renamed from: b */
    public AbstractC6657h.b mo28982b() {
        return AbstractC6657h.b.INT;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj != null && (obj instanceof C77872j) && ((C77872j) obj).f319000d == this.f319000d;
    }

    public int hashCode() {
        return this.f319000d;
    }

    @Override // vj3.AbstractC77885w, bj3.InterfaceC6667r
    /* renamed from: i */
    public EnumC6659j mo28983i() {
        return EnumC6659j.VALUE_NUMBER_INT;
    }

    @Override // vj3.AbstractC77864b, ij3.InterfaceC34824m
    /* renamed from: l */
    public final void mo3995l(AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        abstractC6655f.mo4055K0(this.f319000d);
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: n */
    public String mo104067n() {
        return C24968i.m74230w(this.f319000d);
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: o */
    public BigInteger mo104068o() {
        return BigInteger.valueOf(this.f319000d);
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: q */
    public BigDecimal mo104070q() {
        return BigDecimal.valueOf(this.f319000d);
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: s */
    public double mo104071s() {
        return this.f319000d;
    }
}
