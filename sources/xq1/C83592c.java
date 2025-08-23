package xq1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p165d1.C21062h;
import p165d1.C21067m;
import p226f1.InterfaceC26244f;

/* compiled from: TimeLineIndicator.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a7\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "stops", "Landroidx/compose/ui/graphics/Color;", "color", "Ll2/h;", "dotRadiusDp", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;IJFLandroidx/compose/runtime/a;II)V", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xq1.c */
/* loaded from: classes18.dex */
public final class C83592c {
    /* JADX WARN: Removed duplicated region for block: B:100:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0178  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m263500c(androidx.compose.p019ui.Modifier r22, int r23, long r24, float r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xq1.C83592c.m263500c(androidx.compose.ui.Modifier, int, long, float, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m263501d(float f14, float f15, int i14, long j14, float f16, InterfaceC26244f drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        float f17 = 2;
        float f18 = f17 * (f14 + f15);
        float fM61968i = (C21067m.m61968i(drawBehind.mo77893d()) - (i14 * f18)) / (i14 + 1);
        float fM61966g = C21067m.m61966g(drawBehind.mo77893d()) / f17;
        long jM61909a = C21062h.m61909a(0.0f, fM61966g);
        long jM61909a2 = C21062h.m61909a(fM61968i, fM61966g);
        float f19 = fM61966g;
        InterfaceC26244f.m77890q0(drawBehind, j14, jM61909a, jM61909a2, f16, 0, null, 0.0f, null, 0, 496, null);
        if (1 <= i14) {
            int i15 = 1;
            while (true) {
                float f24 = (i15 * fM61968i) + ((i15 - 1) * f18);
                InterfaceC26244f.m77887a1(drawBehind, j14, f15, C21062h.m61909a((f18 / f17) + f24, f19), 0.0f, null, null, 0, Constants.SWIPE_MIN_DISTANCE, null);
                float f25 = f24 + f18;
                int i16 = i15;
                float f26 = f19;
                InterfaceC26244f.m77890q0(drawBehind, j14, C21062h.m61909a(f25, f19), C21062h.m61909a(f25 + fM61968i, f19), f16, 0, null, 0.0f, null, 0, 496, null);
                if (i16 == i14) {
                    break;
                }
                i15 = i16 + 1;
                f19 = f26;
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m263502e(Modifier modifier, int i14, long j14, float f14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m263500c(modifier, i14, j14, f14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }
}
