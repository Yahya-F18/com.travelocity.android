package vj3;

import bj3.AbstractC6655f;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import ij3.AbstractC34812a0;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* compiled from: DecimalNode.java */
/* renamed from: vj3.g */
/* loaded from: classes10.dex */
public class C77869g extends AbstractC77880r {

    /* renamed from: e */
    public static final C77869g f318991e = new C77869g(BigDecimal.ZERO);

    /* renamed from: f */
    public static final BigDecimal f318992f = BigDecimal.valueOf(-2147483648L);

    /* renamed from: g */
    public static final BigDecimal f318993g = BigDecimal.valueOf(2147483647L);

    /* renamed from: h */
    public static final BigDecimal f318994h = BigDecimal.valueOf(Long.MIN_VALUE);

    /* renamed from: i */
    public static final BigDecimal f318995i = BigDecimal.valueOf(Long.MAX_VALUE);

    /* renamed from: d */
    public final BigDecimal f318996d;

    public C77869g(BigDecimal bigDecimal) {
        this.f318996d = bigDecimal;
    }

    /* renamed from: K */
    public static C77869g m244815K(BigDecimal bigDecimal) {
        return new C77869g(bigDecimal);
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: C */
    public Number mo104065C() {
        return this.f318996d;
    }

    @Override // vj3.AbstractC77880r
    /* renamed from: E */
    public boolean mo244807E() {
        return this.f318996d.compareTo(f318992f) >= 0 && this.f318996d.compareTo(f318993g) <= 0;
    }

    @Override // vj3.AbstractC77880r
    /* renamed from: F */
    public boolean mo244808F() {
        return this.f318996d.compareTo(f318994h) >= 0 && this.f318996d.compareTo(f318995i) <= 0;
    }

    @Override // vj3.AbstractC77880r
    /* renamed from: G */
    public int mo244809G() {
        return this.f318996d.intValue();
    }

    @Override // vj3.AbstractC77880r
    /* renamed from: J */
    public long mo244810J() {
        return this.f318996d.longValue();
    }

    @Override // vj3.AbstractC77864b, bj3.InterfaceC6667r
    /* renamed from: b */
    public AbstractC6657h.b mo28982b() {
        return AbstractC6657h.b.BIG_DECIMAL;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj != null && (obj instanceof C77869g) && ((C77869g) obj).f318996d.compareTo(this.f318996d) == 0;
    }

    public int hashCode() {
        return Double.valueOf(mo104071s()).hashCode();
    }

    @Override // vj3.AbstractC77885w, bj3.InterfaceC6667r
    /* renamed from: i */
    public EnumC6659j mo28983i() {
        return EnumC6659j.VALUE_NUMBER_FLOAT;
    }

    @Override // vj3.AbstractC77864b, ij3.InterfaceC34824m
    /* renamed from: l */
    public final void mo3995l(AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        abstractC6655f.mo4067V0(this.f318996d);
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: n */
    public String mo104067n() {
        return this.f318996d.toString();
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: o */
    public BigInteger mo104068o() {
        return this.f318996d.toBigInteger();
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: q */
    public BigDecimal mo104070q() {
        return this.f318996d;
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: s */
    public double mo104071s() {
        return this.f318996d.doubleValue();
    }
}
