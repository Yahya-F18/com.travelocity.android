package vj3;

import bj3.AbstractC6655f;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import ej3.C24968i;
import ij3.AbstractC34812a0;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* compiled from: DoubleNode.java */
/* renamed from: vj3.h */
/* loaded from: classes10.dex */
public class C77870h extends AbstractC77880r {

    /* renamed from: d */
    public final double f318997d;

    public C77870h(double d14) {
        this.f318997d = d14;
    }

    /* renamed from: K */
    public static C77870h m244816K(double d14) {
        return new C77870h(d14);
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: C */
    public Number mo104065C() {
        return Double.valueOf(this.f318997d);
    }

    @Override // vj3.AbstractC77880r
    /* renamed from: E */
    public boolean mo244807E() {
        double d14 = this.f318997d;
        return d14 >= -2.147483648E9d && d14 <= 2.147483647E9d;
    }

    @Override // vj3.AbstractC77880r
    /* renamed from: F */
    public boolean mo244808F() {
        double d14 = this.f318997d;
        return d14 >= -9.223372036854776E18d && d14 <= 9.223372036854776E18d;
    }

    @Override // vj3.AbstractC77880r
    /* renamed from: G */
    public int mo244809G() {
        return (int) this.f318997d;
    }

    @Override // vj3.AbstractC77880r
    /* renamed from: H */
    public boolean mo244817H() {
        return Double.isNaN(this.f318997d) || Double.isInfinite(this.f318997d);
    }

    @Override // vj3.AbstractC77880r
    /* renamed from: J */
    public long mo244810J() {
        return (long) this.f318997d;
    }

    @Override // vj3.AbstractC77864b, bj3.InterfaceC6667r
    /* renamed from: b */
    public AbstractC6657h.b mo28982b() {
        return AbstractC6657h.b.DOUBLE;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof C77870h)) {
            if (Double.compare(this.f318997d, ((C77870h) obj).f318997d) == 0) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f318997d);
        return ((int) jDoubleToLongBits) ^ ((int) (jDoubleToLongBits >> 32));
    }

    @Override // vj3.AbstractC77885w, bj3.InterfaceC6667r
    /* renamed from: i */
    public EnumC6659j mo28983i() {
        return EnumC6659j.VALUE_NUMBER_FLOAT;
    }

    @Override // vj3.AbstractC77864b, ij3.InterfaceC34824m
    /* renamed from: l */
    public final void mo3995l(AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        abstractC6655f.mo4047E0(this.f318997d);
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: n */
    public String mo104067n() {
        return C24968i.m74228u(this.f318997d);
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: o */
    public BigInteger mo104068o() {
        return mo104070q().toBigInteger();
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: q */
    public BigDecimal mo104070q() {
        return BigDecimal.valueOf(this.f318997d);
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: s */
    public double mo104071s() {
        return this.f318997d;
    }
}
