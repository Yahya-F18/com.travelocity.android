package androidx.compose.p019ui.graphics;

import androidx.collection.C1753g;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.p125lx.common.MapConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Bezier.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a7\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\b\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\t\u001a/\u0010\n\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a9\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001aA\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a'\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"", "p0", "p1", "p2", "p3", "t", "d", "(FFFFF)F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(FFF)F", "e", "(FFFF)F", "", "roots", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, PhoneLaunchActivity.TAG, "(FFF[FI)I", "p0y", "p1y", "p2y", "p3y", "Landroidx/collection/g;", "b", "(FFFF[FI)J", "r", "g", "(F[FI)I", "ui-graphics_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.graphics.v */
/* loaded from: classes.dex */
public final class C3227v {
    /* renamed from: b */
    public static final long m13603b(float f14, float f15, float f16, float f17, @NotNull float[] fArr, int i14) {
        float f18 = (f15 - f14) * 3.0f;
        float f19 = (f16 - f15) * 3.0f;
        float f24 = (f17 - f16) * 3.0f;
        int iM13607f = m13607f(f18, f19, f24, fArr, i14);
        float f25 = (f19 - f18) * 2.0f;
        int iM13608g = iM13607f + m13608g((-f25) / (((f24 - f19) * 2.0f) - f25), fArr, i14 + iM13607f);
        float fMin = Math.min(f14, f17);
        float fMax = Math.max(f14, f17);
        for (int i15 = 0; i15 < iM13608g; i15++) {
            float fM13605d = m13605d(f14, f15, f16, f17, fArr[i15]);
            fMin = Math.min(fMin, fM13605d);
            fMax = Math.max(fMax, fM13605d);
        }
        return C1753g.m6066a(fMin, fMax);
    }

    /* renamed from: c */
    public static final float m13604c(float f14, float f15, float f16) {
        return ((((((f14 - f15) + 0.33333334f) * f16) + (f15 - (2.0f * f14))) * f16) + f14) * 3.0f * f16;
    }

    /* renamed from: d */
    public static final float m13605d(float f14, float f15, float f16, float f17, float f18) {
        float f19 = (f17 + ((f15 - f16) * 3.0f)) - f14;
        return (((((f19 * f18) + (((f16 - (2.0f * f15)) + f14) * 3.0f)) * f18) + ((f15 - f14) * 3.0f)) * f18) + f14;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x013d  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final float m13606e(float r22, float r23, float r24, float r25) {
        /*
            Method dump skipped, instructions count: 479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.graphics.C3227v.m13606e(float, float, float, float):float");
    }

    /* renamed from: f */
    public static final int m13607f(float f14, float f15, float f16, float[] fArr, int i14) {
        double d14 = f14;
        double d15 = f15;
        double d16 = f16;
        double d17 = d15 * 2.0d;
        double d18 = (d14 - d17) + d16;
        if (d18 == MapConstants.DEFAULT_COORDINATE) {
            if (d15 == d16) {
                return 0;
            }
            return m13608g((float) ((d17 - d16) / (d17 - (d16 * 2.0d))), fArr, i14);
        }
        double d19 = -Math.sqrt((d15 * d15) - (d16 * d14));
        double d24 = (-d14) + d15;
        int iM13608g = m13608g((float) ((-(d19 + d24)) / d18), fArr, i14);
        int iM13608g2 = iM13608g + m13608g((float) ((d19 - d24) / d18), fArr, i14 + iM13608g);
        if (iM13608g2 <= 1) {
            return iM13608g2;
        }
        float f17 = fArr[i14];
        int i15 = i14 + 1;
        float f18 = fArr[i15];
        if (f17 <= f18) {
            return f17 == f18 ? iM13608g2 - 1 : iM13608g2;
        }
        fArr[i14] = f18;
        fArr[i15] = f17;
        return iM13608g2;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000d A[PHI: r0
  0x000d: PHI (r0v2 float) = (r0v1 float), (r0v0 float) binds: [B:11:0x001c, B:5:0x000b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000f  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int m13608g(float r3, float[] r4, int r5) {
        /*
            r0 = 0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            r2 = 2143289344(0x7fc00000, float:NaN)
            if (r1 >= 0) goto L11
            r1 = -1251999744(0xffffffffb5600000, float:-8.34465E-7)
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 < 0) goto Lf
        Ld:
            r3 = r0
            goto L1f
        Lf:
            r3 = r2
            goto L1f
        L11:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 <= 0) goto L1f
            r1 = 1065353223(0x3f800007, float:1.0000008)
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 > 0) goto Lf
            goto Ld
        L1f:
            r4[r5] = r3
            boolean r3 = java.lang.Float.isNaN(r3)
            r3 = r3 ^ 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.graphics.C3227v.m13608g(float, float[], int):int");
    }
}
