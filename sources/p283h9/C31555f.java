package p283h9;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p509p9.EnumC59715h;

/* compiled from: DecodeUtils.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u000b\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u00042\b\b\u0001\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u000e\u001a\u00020\r2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u00042\b\b\u0001\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ?\u0010\u0011\u001a\u00020\u00102\b\b\u0001\u0010\u0005\u001a\u00020\u00102\b\b\u0001\u0010\u0006\u001a\u00020\u00102\b\b\u0001\u0010\u0007\u001a\u00020\u00102\b\b\u0001\u0010\b\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J?\u0010\u0013\u001a\u00020\r2\b\b\u0001\u0010\u0005\u001a\u00020\r2\b\b\u0001\u0010\u0006\u001a\u00020\r2\b\b\u0001\u0010\u0007\u001a\u00020\r2\b\b\u0001\u0010\b\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lh9/f;", "", "<init>", "()V", "", "srcWidth", "srcHeight", "dstWidth", "dstHeight", "Lp9/h;", "scale", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IIIILp9/h;)I", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(IIIILp9/h;)D", "", "d", "(FFFFLp9/h;)F", "b", "(DDDDLp9/h;)D", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: h9.f */
/* loaded from: classes12.dex */
public final class C31555f {

    /* renamed from: a */
    @NotNull
    public static final C31555f f118528a = new C31555f();

    /* compiled from: DecodeUtils.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: h9.f$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f118529a;

        static {
            int[] iArr = new int[EnumC59715h.values().length];
            try {
                iArr[EnumC59715h.FILL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC59715h.FIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f118529a = iArr;
        }
    }

    @JvmStatic
    /* renamed from: a */
    public static final int m93748a(int srcWidth, int srcHeight, int dstWidth, int dstHeight, @NotNull EnumC59715h scale) {
        int iMin;
        int iHighestOneBit = Integer.highestOneBit(srcWidth / dstWidth);
        int iHighestOneBit2 = Integer.highestOneBit(srcHeight / dstHeight);
        int i14 = a.f118529a[scale.ordinal()];
        if (i14 == 1) {
            iMin = Math.min(iHighestOneBit, iHighestOneBit2);
        } else {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            iMin = Math.max(iHighestOneBit, iHighestOneBit2);
        }
        return C41123b.m123969g(iMin, 1);
    }

    @JvmStatic
    /* renamed from: b */
    public static final double m93749b(double srcWidth, double srcHeight, double dstWidth, double dstHeight, @NotNull EnumC59715h scale) {
        double d14 = dstWidth / srcWidth;
        double d15 = dstHeight / srcHeight;
        int i14 = a.f118529a[scale.ordinal()];
        if (i14 == 1) {
            return Math.max(d14, d15);
        }
        if (i14 == 2) {
            return Math.min(d14, d15);
        }
        throw new NoWhenBranchMatchedException();
    }

    @JvmStatic
    /* renamed from: c */
    public static final double m93750c(int srcWidth, int srcHeight, int dstWidth, int dstHeight, @NotNull EnumC59715h scale) {
        double d14 = dstWidth / srcWidth;
        double d15 = dstHeight / srcHeight;
        int i14 = a.f118529a[scale.ordinal()];
        if (i14 == 1) {
            return Math.max(d14, d15);
        }
        if (i14 == 2) {
            return Math.min(d14, d15);
        }
        throw new NoWhenBranchMatchedException();
    }

    @JvmStatic
    /* renamed from: d */
    public static final float m93751d(float srcWidth, float srcHeight, float dstWidth, float dstHeight, @NotNull EnumC59715h scale) {
        float f14 = dstWidth / srcWidth;
        float f15 = dstHeight / srcHeight;
        int i14 = a.f118529a[scale.ordinal()];
        if (i14 == 1) {
            return Math.max(f14, f15);
        }
        if (i14 == 2) {
            return Math.min(f14, f15);
        }
        throw new NoWhenBranchMatchedException();
    }
}
