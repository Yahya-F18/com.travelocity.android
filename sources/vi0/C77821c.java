package vi0;

import com.expedia.p125lx.common.MapConstants;
import java.math.BigDecimal;
import java.math.BigInteger;
import zi0.C87432b;
import zi0.C87436f;

/* compiled from: DeterministicSampler.java */
/* renamed from: vi0.c */
/* loaded from: classes17.dex */
public class C77821c implements InterfaceC77824f {

    /* renamed from: c */
    public static final BigInteger f318817c = new BigInteger("1111111111111111111");

    /* renamed from: d */
    public static final BigDecimal f318818d = new BigDecimal(C87436f.f362039t);

    /* renamed from: e */
    public static final BigInteger f318819e = new BigInteger("2").pow(64);

    /* renamed from: a */
    public final BigInteger f318820a;

    /* renamed from: b */
    public final double f318821b;

    public C77821c(double d14) {
        this.f318821b = d14;
        this.f318820a = new BigDecimal(d14).multiply(f318818d).toBigInteger();
    }

    @Override // vi0.InterfaceC77824f
    /* renamed from: a */
    public double mo244701a() {
        return this.f318821b;
    }

    @Override // vi0.InterfaceC77825g
    /* renamed from: c */
    public boolean mo244700c(C87432b c87432b) {
        double d14 = this.f318821b;
        if (d14 == 1.0d) {
            return true;
        }
        return d14 != MapConstants.DEFAULT_COORDINATE && c87432b.m274664v().multiply(f318817c).mod(f318819e).compareTo(this.f318820a) < 0;
    }
}
