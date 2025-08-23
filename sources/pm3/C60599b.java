package pm3;

import mm3.C52609q;

/* compiled from: DoubleUtils.java */
/* renamed from: pm3.b */
/* loaded from: classes10.dex */
public final class C60599b {
    /* renamed from: a */
    public static long m189235a(double d14) {
        C52609q.m165284e(m189236b(d14), "not a normal value");
        int exponent = Math.getExponent(d14);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d14) & 4503599627370495L;
        return exponent == -1023 ? jDoubleToRawLongBits << 1 : jDoubleToRawLongBits | 4503599627370496L;
    }

    /* renamed from: b */
    public static boolean m189236b(double d14) {
        return Math.getExponent(d14) <= 1023;
    }
}
