package vj3;

import ak3.C1276u;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;

/* compiled from: JsonNodeFactory.java */
/* renamed from: vj3.l */
/* loaded from: classes10.dex */
public class C77874l implements Serializable {

    /* renamed from: e */
    public static final C77874l f319005e;

    /* renamed from: f */
    public static final C77874l f319006f;

    /* renamed from: g */
    public static final C77874l f319007g;
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final boolean f319008d;

    static {
        C77874l c77874l = new C77874l(false);
        f319005e = c77874l;
        f319006f = new C77874l(true);
        f319007g = c77874l;
    }

    public C77874l(boolean z14) {
        this.f319008d = z14;
    }

    /* renamed from: a */
    public C77863a m244823a() {
        return new C77863a(this);
    }

    /* renamed from: b */
    public C77866d m244824b(byte[] bArr) {
        return C77866d.m244811E(bArr);
    }

    /* renamed from: c */
    public C77867e m244825c(boolean z14) {
        return z14 ? C77867e.m244813F() : C77867e.m244812E();
    }

    /* renamed from: d */
    public C77879q m244826d() {
        return C77879q.m244845E();
    }

    /* renamed from: e */
    public AbstractC77880r m244827e(double d14) {
        return C77870h.m244816K(d14);
    }

    /* renamed from: f */
    public AbstractC77880r m244828f(float f14) {
        return C77871i.m244818K(f14);
    }

    /* renamed from: g */
    public AbstractC77880r m244829g(int i14) {
        return C77872j.m244819K(i14);
    }

    /* renamed from: h */
    public AbstractC77880r m244830h(long j14) {
        return C77876n.m244837K(j14);
    }

    /* renamed from: i */
    public AbstractC77885w m244831i(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            return m244826d();
        }
        if (this.f319008d) {
            return C77869g.m244815K(bigDecimal);
        }
        if (bigDecimal.signum() == 0) {
            return C77869g.f318991e;
        }
        try {
            bigDecimal = bigDecimal.stripTrailingZeros();
        } catch (ArithmeticException unused) {
        }
        return C77869g.m244815K(bigDecimal);
    }

    /* renamed from: j */
    public AbstractC77885w m244832j(BigInteger bigInteger) {
        return bigInteger == null ? m244826d() : C77865c.m244806K(bigInteger);
    }

    /* renamed from: l */
    public C77881s m244833l() {
        return new C77881s(this);
    }

    /* renamed from: m */
    public AbstractC77885w m244834m(Object obj) {
        return new C77882t(obj);
    }

    /* renamed from: n */
    public AbstractC77885w m244835n(C1276u c1276u) {
        return new C77882t(c1276u);
    }

    /* renamed from: o */
    public C77883u m244836o(String str) {
        return C77883u.m244852F(str);
    }
}
