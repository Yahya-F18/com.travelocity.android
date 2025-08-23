package ko2;

import android.content.res.Configuration;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.util.ScreenDimensionProvider;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: WindowSizes.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0003\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0002¨\u0006\u0004"}, m122960d2 = {"Lko2/i;", "b", "(Landroidx/compose/runtime/a;I)Lko2/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ko2.j */
/* loaded from: classes2.dex */
public final class C41029j {
    @NotNull
    /* renamed from: a */
    public static final EnumC41028i m122900a(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-2016591262);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2016591262, i14, -1, "com.eg.shareduicomponents.rowonboarding.common.getWindowSizeHeightClass (WindowSizes.kt:29)");
        }
        Configuration configuration = (Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f());
        interfaceC3048a.mo12271u(-1616493951);
        boolean zMo12268t = interfaceC3048a.mo12268t(configuration);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C42759h.m134760k(C42759h.m134762p(configuration.screenHeightDp));
            interfaceC3048a.mo12187I(objMo12199O);
        }
        float fM134769v = ((C42759h) objMo12199O).m134769v();
        interfaceC3048a.mo12262r();
        float f14 = 480;
        EnumC41028i enumC41028i = C42759h.m134761m(fM134769v, C42759h.m134762p(f14)) < 0 ? EnumC41028i.f159832d : (C42759h.m134761m(fM134769v, C42759h.m134762p(f14)) < 0 || C42759h.m134761m(fM134769v, C42759h.m134762p((float) 900)) > 0) ? EnumC41028i.f159834f : EnumC41028i.f159833e;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return enumC41028i;
    }

    @NotNull
    /* renamed from: b */
    public static final EnumC41028i m122901b(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-592451403);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-592451403, i14, -1, "com.eg.shareduicomponents.rowonboarding.common.getWindowSizeWidthClass (WindowSizes.kt:18)");
        }
        Configuration configuration = (Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f());
        interfaceC3048a.mo12271u(656144635);
        boolean zMo12268t = interfaceC3048a.mo12268t(configuration);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C42759h.m134760k(C42759h.m134762p(configuration.screenWidthDp));
            interfaceC3048a.mo12187I(objMo12199O);
        }
        float fM134769v = ((C42759h) objMo12199O).m134769v();
        interfaceC3048a.mo12262r();
        float f14 = 600;
        EnumC41028i enumC41028i = C42759h.m134761m(fM134769v, C42759h.m134762p(f14)) < 0 ? EnumC41028i.f159832d : (C42759h.m134761m(fM134769v, C42759h.m134762p(f14)) < 0 || C42759h.m134761m(fM134769v, C42759h.m134762p((float) ScreenDimensionProvider.APP_SHELL_EXPANDED_WIDTH_BREAKPOINT)) > 0) ? EnumC41028i.f159834f : EnumC41028i.f159833e;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return enumC41028i;
    }
}
