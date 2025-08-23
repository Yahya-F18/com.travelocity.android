package androidx.compose.animation;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C76883b0;
import kotlin.InterfaceC76970z;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p396l2.InterfaceC42755d;

/* compiled from: SplineBasedDecay.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"", "splinePositions", "splineTimes", "", "nbSamples", "", "b", "([F[FI)V", "T", "Ll2/d;", "density", "Lv/z;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ll2/d;)Lv/z;", "animation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.animation.x0 */
/* loaded from: classes.dex */
public final class C1847x0 {
    /* renamed from: b */
    public static final void m6620b(float[] fArr, float[] fArr2, int i14) {
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        float f24;
        float f25;
        float f26;
        float f27 = 0.0f;
        int i15 = 0;
        float f28 = 0.0f;
        while (true) {
            float f29 = 1.0f;
            if (i15 >= i14) {
                fArr2[i14] = 1.0f;
                fArr[i14] = 1.0f;
                return;
            }
            float f34 = i15 / i14;
            float f35 = 1.0f;
            while (true) {
                f14 = ((f35 - f27) / 2.0f) + f27;
                f15 = f29 - f14;
                f16 = f14 * 3.0f * f15;
                f17 = f14 * f14 * f14;
                float f36 = (((f15 * 0.175f) + (f14 * 0.35000002f)) * f16) + f17;
                f18 = f29;
                if (Math.abs(f36 - f34) < 1.0E-5d) {
                    break;
                }
                if (f36 > f34) {
                    f35 = f14;
                } else {
                    f27 = f14;
                }
                f29 = f18;
            }
            float f37 = 0.5f;
            fArr[i15] = (f16 * ((f15 * 0.5f) + f14)) + f17;
            float f38 = f18;
            while (true) {
                f19 = ((f38 - f28) / 2.0f) + f28;
                f24 = f18 - f19;
                f25 = f19 * 3.0f * f24;
                f26 = f19 * f19 * f19;
                float f39 = (((f24 * f37) + f19) * f25) + f26;
                float f44 = f34;
                if (Math.abs(f39 - f34) >= 1.0E-5d) {
                    if (f39 > f44) {
                        f38 = f19;
                    } else {
                        f28 = f19;
                    }
                    f34 = f44;
                    f37 = 0.5f;
                }
            }
            fArr2[i15] = (f25 * ((f24 * 0.175f) + (f19 * 0.35000002f))) + f26;
            i15++;
        }
    }

    @NotNull
    /* renamed from: c */
    public static final <T> InterfaceC76970z<T> m6621c(@NotNull InterfaceC42755d interfaceC42755d) {
        return C76883b0.m240854d(new C1849y0(interfaceC42755d));
    }
}
