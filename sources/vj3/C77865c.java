package vj3;

import bj3.AbstractC6655f;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import ij3.AbstractC34812a0;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* compiled from: BigIntegerNode.java */
/* renamed from: vj3.c */
/* loaded from: classes10.dex */
public class C77865c extends AbstractC77880r {

    /* renamed from: e */
    public static final BigInteger f318980e = BigInteger.valueOf(-2147483648L);

    /* renamed from: f */
    public static final BigInteger f318981f = BigInteger.valueOf(2147483647L);

    /* renamed from: g */
    public static final BigInteger f318982g = BigInteger.valueOf(Long.MIN_VALUE);

    /* renamed from: h */
    public static final BigInteger f318983h = BigInteger.valueOf(Long.MAX_VALUE);

    /* renamed from: d */
    public final BigInteger f318984d;

    public C77865c(BigInteger bigInteger) {
        this.f318984d = bigInteger;
    }

    /* renamed from: K */
    public static C77865c m244806K(BigInteger bigInteger) {
        return new C77865c(bigInteger);
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: C */
    public Number mo104065C() {
        return this.f318984d;
    }

    @Override // vj3.AbstractC77880r
    /* renamed from: E */
    public boolean mo244807E() {
        return this.f318984d.compareTo(f318980e) >= 0 && this.f318984d.compareTo(f318981f) <= 0;
    }

    @Override // vj3.AbstractC77880r
    /* renamed from: F */
    public boolean mo244808F() {
        return this.f318984d.compareTo(f318982g) >= 0 && this.f318984d.compareTo(f318983h) <= 0;
    }

    @Override // vj3.AbstractC77880r
    /* renamed from: G */
    public int mo244809G() {
        return this.f318984d.intValue();
    }

    @Override // vj3.AbstractC77880r
    /* renamed from: J */
    public long mo244810J() {
        return this.f318984d.longValue();
    }

    @Override // vj3.AbstractC77864b, bj3.InterfaceC6667r
    /* renamed from: b */
    public AbstractC6657h.b mo28982b() {
        return AbstractC6657h.b.BIG_INTEGER;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof C77865c)) {
            return ((C77865c) obj).f318984d.equals(this.f318984d);
        }
        return false;
    }

    public int hashCode() {
        return this.f318984d.hashCode();
    }

    @Override // vj3.AbstractC77885w, bj3.InterfaceC6667r
    /* renamed from: i */
    public EnumC6659j mo28983i() {
        return EnumC6659j.VALUE_NUMBER_INT;
    }

    @Override // vj3.AbstractC77864b, ij3.InterfaceC34824m
    /* renamed from: l */
    public final void mo3995l(AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        abstractC6655f.mo4068W0(this.f318984d);
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: n */
    public String mo104067n() {
        return this.f318984d.toString();
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: o */
    public BigInteger mo104068o() {
        return this.f318984d;
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: q */
    public BigDecimal mo104070q() {
        return new BigDecimal(this.f318984d);
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: s */
    public double mo104071s() {
        return this.f318984d.doubleValue();
    }
}
