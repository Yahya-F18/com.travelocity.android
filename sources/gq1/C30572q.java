package gq1;

import androidx.compose.foundation.gestures.InterfaceC1936r0;
import androidx.compose.foundation.pager.C2285j;
import androidx.compose.foundation.pager.InterfaceC2300y;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: SharedUiCarousel.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u001aÉ\u0001\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u000b2#\b\u0002\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\r2\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00120\r2\u001b\b\u0002\u0010\u0018\u001a\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\r¢\u0006\u0002\b\u00172\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00120\rH\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0017\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\"\u0014\u0010!\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, m122960d2 = {"Landroidx/compose/foundation/pager/PagerState;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/f2;", "clipShape", "", "dotsVisible", "persistButtons", "userScrollEnabled", "offsetButtonsInExpandedWindow", "Landroidx/compose/foundation/gestures/r0;", "flingBehavior", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "pageIndex", "", "onPageChanged", "Ll2/h;", "onCarouselWidthChange", "Landroidx/compose/foundation/layout/k;", "Lkotlin/ExtensionFunctionType;", "overlay", "content", "d", "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/f2;ZZZZLandroidx/compose/foundation/gestures/r0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", "pagerState", "h", "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/gestures/r0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "defaultSnapVelocityThreshold", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gq1.q */
/* loaded from: classes18.dex */
public final class C30572q {

    /* renamed from: a */
    public static final int f114239a = 5;

    /* JADX WARN: Removed duplicated region for block: B:101:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:216:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0107  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m91250d(@org.jetbrains.annotations.NotNull final androidx.compose.foundation.pager.PagerState r30, androidx.compose.p019ui.Modifier r31, androidx.compose.p019ui.graphics.InterfaceC3172f2 r32, boolean r33, boolean r34, boolean r35, boolean r36, androidx.compose.foundation.gestures.InterfaceC1936r0 r37, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r38, kotlin.jvm.functions.Function1<? super p396l2.C42759h, kotlin.Unit> r39, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2021k, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r40, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r41, androidx.compose.runtime.InterfaceC3048a r42, final int r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 940
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gq1.C30572q.m91250d(androidx.compose.foundation.pager.PagerState, androidx.compose.ui.Modifier, androidx.compose.ui.graphics.f2, boolean, boolean, boolean, boolean, androidx.compose.foundation.gestures.r0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m91251e(int i14) {
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m91252f(C42759h c42759h) {
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m91253g(PagerState pagerState, Modifier modifier, InterfaceC3172f2 interfaceC3172f2, boolean z14, boolean z15, boolean z16, boolean z17, InterfaceC1936r0 interfaceC1936r0, Function1 function1, Function1 function12, Function3 function3, Function3 function32, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m91250d(pagerState, modifier, interfaceC3172f2, z14, z15, z16, z17, interfaceC1936r0, function1, function12, function3, function32, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: h */
    public static final InterfaceC1936r0 m91254h(@NotNull PagerState pagerState, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(pagerState, "pagerState");
        interfaceC3048a.mo12271u(1701175134);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1701175134, i14, -1, "com.eg.shareduicomponents.common.composable.carousel.defaultCarouselFlingBehavior (SharedUiCarousel.kt:52)");
        }
        InterfaceC1936r0 interfaceC1936r0M8562a = C2285j.f11490a.m8562a(pagerState, InterfaceC2300y.INSTANCE.m8617a(f114239a), null, null, 0.0f, interfaceC3048a, (i14 & 14) | (C2285j.f11491b << 15), 28);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC1936r0M8562a;
    }
}
