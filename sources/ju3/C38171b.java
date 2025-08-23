package ju3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.SinceKotlin;

/* compiled from: MathJVM.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0010\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\r\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0001*\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0004*\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\"\u001e\u0010\u0010\u001a\u00020\u0001*\u00020\u00018FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r\"\u001e\u0010\u0010\u001a\u00020\u0001*\u00020\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000e\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(D)I", "", "e", "(D)J", "", "d", "(F)I", PhoneLaunchActivity.TAG, "(F)J", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)I", "getSign$annotations", "(I)V", "sign", "b", "(J)I", "(J)V", "kotlin-stdlib"}, m122961k = 5, m122962mv = {1, 9, 0}, m122964xi = 49, m122965xs = "kotlin/math/MathKt")
/* renamed from: ju3.b */
/* loaded from: classes11.dex */
public class C38171b extends C38170a {
    /* renamed from: a */
    public static int m114352a(int i14) {
        return Integer.signum(i14);
    }

    /* renamed from: b */
    public static int m114353b(long j14) {
        return Long.signum(j14);
    }

    @SinceKotlin
    /* renamed from: c */
    public static int m114354c(double d14) {
        if (Double.isNaN(d14)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        if (d14 > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        if (d14 < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d14);
    }

    @SinceKotlin
    /* renamed from: d */
    public static int m114355d(float f14) {
        if (Float.isNaN(f14)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(f14);
    }

    @SinceKotlin
    /* renamed from: e */
    public static long m114356e(double d14) {
        if (Double.isNaN(d14)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(d14);
    }

    @SinceKotlin
    /* renamed from: f */
    public static long m114357f(float f14) {
        return m114356e(f14);
    }
}
