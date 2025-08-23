package vj3;

import bj3.AbstractC6655f;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import ej3.C24968i;
import ij3.AbstractC34812a0;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* compiled from: LongNode.java */
/* renamed from: vj3.n */
/* loaded from: classes10.dex */
public class C77876n extends AbstractC77880r {

    /* renamed from: d */
    public final long f319019d;

    public C77876n(long j14) {
        this.f319019d = j14;
    }

    /* renamed from: K */
    public static C77876n m244837K(long j14) {
        return new C77876n(j14);
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: C */
    public Number mo104065C() {
        return Long.valueOf(this.f319019d);
    }

    @Override // vj3.AbstractC77880r
    /* renamed from: E */
    public boolean mo244807E() {
        long j14 = this.f319019d;
        return j14 >= -2147483648L && j14 <= 2147483647L;
    }

    @Override // vj3.AbstractC77880r
    /* renamed from: F */
    public boolean mo244808F() {
        return true;
    }

    @Override // vj3.AbstractC77880r
    /* renamed from: G */
    public int mo244809G() {
        return (int) this.f319019d;
    }

    @Override // vj3.AbstractC77880r
    /* renamed from: J */
    public long mo244810J() {
        return this.f319019d;
    }

    @Override // vj3.AbstractC77864b, bj3.InterfaceC6667r
    /* renamed from: b */
    public AbstractC6657h.b mo28982b() {
        return AbstractC6657h.b.LONG;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj != null && (obj instanceof C77876n) && ((C77876n) obj).f319019d == this.f319019d;
    }

    public int hashCode() {
        long j14 = this.f319019d;
        return ((int) j14) ^ ((int) (j14 >> 32));
    }

    @Override // vj3.AbstractC77885w, bj3.InterfaceC6667r
    /* renamed from: i */
    public EnumC6659j mo28983i() {
        return EnumC6659j.VALUE_NUMBER_INT;
    }

    @Override // vj3.AbstractC77864b, ij3.InterfaceC34824m
    /* renamed from: l */
    public final void mo3995l(AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        abstractC6655f.mo4057L0(this.f319019d);
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: n */
    public String mo104067n() {
        return C24968i.m74231x(this.f319019d);
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: o */
    public BigInteger mo104068o() {
        return BigInteger.valueOf(this.f319019d);
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: q */
    public BigDecimal mo104070q() {
        return BigDecimal.valueOf(this.f319019d);
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: s */
    public double mo104071s() {
        return this.f319019d;
    }
}
