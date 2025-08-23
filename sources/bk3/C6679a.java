package bk3;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.function.BiFunction;

/* compiled from: DecimalUtils.java */
/* renamed from: bk3.a */
/* loaded from: classes10.dex */
public final class C6679a {

    /* renamed from: a */
    public static final BigDecimal f35043a = new BigDecimal(1000000000L);

    /* renamed from: a */
    public static <T> T m29005a(BigDecimal bigDecimal, BiFunction<Long, Integer, T> biFunction) {
        long j14;
        BigDecimal bigDecimalScaleByPowerOfTen = bigDecimal.scaleByPowerOfTen(9);
        int i14 = 0;
        if (bigDecimalScaleByPowerOfTen.precision() - bigDecimalScaleByPowerOfTen.scale() > 0 && bigDecimal.scale() >= -63) {
            long jLongValue = bigDecimal.longValue();
            int iIntValue = bigDecimalScaleByPowerOfTen.subtract(new BigDecimal(jLongValue).scaleByPowerOfTen(9)).intValue();
            if (jLongValue < 0 && jLongValue > Instant.MIN.getEpochSecond()) {
                iIntValue = Math.abs(iIntValue);
            }
            j14 = jLongValue;
            i14 = iIntValue;
        } else {
            j14 = 0;
        }
        return biFunction.apply(Long.valueOf(j14), Integer.valueOf(i14));
    }

    /* renamed from: b */
    public static BigDecimal m29006b(long j14, int i14) {
        return ((long) i14) == 0 ? j14 == 0 ? BigDecimal.ZERO.setScale(1) : BigDecimal.valueOf(j14).setScale(9) : new BigDecimal(m29007c(j14, i14));
    }

    /* renamed from: c */
    public static String m29007c(long j14, int i14) {
        StringBuilder sb4 = new StringBuilder(20);
        sb4.append(j14);
        sb4.append('.');
        if (i14 != 0) {
            StringBuilder sb5 = new StringBuilder(9);
            sb5.append(i14);
            int length = 9 - sb5.length();
            while (length > 0) {
                length--;
                sb4.append('0');
            }
            sb4.append((CharSequence) sb5);
        } else {
            if (j14 == 0) {
                return "0.0";
            }
            sb4.append("000000000");
        }
        return sb4.toString();
    }
}
