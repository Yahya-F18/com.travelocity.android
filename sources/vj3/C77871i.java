package vj3;

import bj3.AbstractC6655f;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import ej3.C24968i;
import ij3.AbstractC34812a0;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* compiled from: FloatNode.java */
/* renamed from: vj3.i */
/* loaded from: classes10.dex */
public class C77871i extends AbstractC77880r {

    /* renamed from: d */
    public final float f318998d;

    public C77871i(float f14) {
        this.f318998d = f14;
    }

    /* renamed from: K */
    public static C77871i m244818K(float f14) {
        return new C77871i(f14);
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: C */
    public Number mo104065C() {
        return Float.valueOf(this.f318998d);
    }

    @Override // vj3.AbstractC77880r
    /* renamed from: E */
    public boolean mo244807E() {
        float f14 = this.f318998d;
        return f14 >= -2.14748365E9f && f14 <= 2.14748365E9f;
    }

    @Override // vj3.AbstractC77880r
    /* renamed from: F */
    public boolean mo244808F() {
        float f14 = this.f318998d;
        return f14 >= -9.223372E18f && f14 <= 9.223372E18f;
    }

    @Override // vj3.AbstractC77880r
    /* renamed from: G */
    public int mo244809G() {
        return (int) this.f318998d;
    }

    @Override // vj3.AbstractC77880r
    /* renamed from: H */
    public boolean mo244817H() {
        return Float.isNaN(this.f318998d) || Float.isInfinite(this.f318998d);
    }

    @Override // vj3.AbstractC77880r
    /* renamed from: J */
    public long mo244810J() {
        return (long) this.f318998d;
    }

    @Override // vj3.AbstractC77864b, bj3.InterfaceC6667r
    /* renamed from: b */
    public AbstractC6657h.b mo28982b() {
        return AbstractC6657h.b.FLOAT;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof C77871i)) {
            if (Float.compare(this.f318998d, ((C77871i) obj).f318998d) == 0) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f318998d);
    }

    @Override // vj3.AbstractC77885w, bj3.InterfaceC6667r
    /* renamed from: i */
    public EnumC6659j mo28983i() {
        return EnumC6659j.VALUE_NUMBER_FLOAT;
    }

    @Override // vj3.AbstractC77864b, ij3.InterfaceC34824m
    /* renamed from: l */
    public final void mo3995l(AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        abstractC6655f.mo4053J0(this.f318998d);
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: n */
    public String mo104067n() {
        return C24968i.m74229v(this.f318998d);
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: o */
    public BigInteger mo104068o() {
        return mo104070q().toBigInteger();
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: q */
    public BigDecimal mo104070q() {
        return BigDecimal.valueOf(this.f318998d);
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: s */
    public double mo104071s() {
        return this.f318998d;
    }
}
