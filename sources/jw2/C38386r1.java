package jw2;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import fv2.InterfaceC28089c;
import fv2.InterfaceC28092f;
import g60.TripsUIItemCardMenuViewPackage;
import io.ably.lib.transport.Defaults;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p659v1.C77024i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import re.IconFragment;
import re.UiGraphicFragment;
import wt2.C80871f;
import wt2.InterfaceC80867b;
import wt2.InterfaceC80868c;
import x50.TripsUIMenuItem;
import y40.TripsSelectPackagePrimer;

/* compiled from: ViewAndBookPackage.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a9\u0010\t\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001aA\u0010\u000f\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\"\u0018\u0010\u0018\u001a\u00020\u0015*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\"\u0018\u0010\u001c\u001a\u00020\u0019*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\"\u001a\u0010 \u001a\u0004\u0018\u00010\u001d*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f\"\u0018\u0010\"\u001a\u00020\u001d*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u001f\"\u001a\u0010&\u001a\u0004\u0018\u00010#*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, m122960d2 = {"Lg60/y0;", "item", "Lwt2/b;", "navigator", "Lkotlin/Function0;", "", "dismissMenu", "Lfv2/c;", "viewModel", "i", "(Lg60/y0;Lwt2/b;Lkotlin/jvm/functions/Function0;Lfv2/c;Landroidx/compose/runtime/a;II)V", "Lfv2/f;", "uiState", "trackEvent", "dismiss", "o", "(Lfv2/f;Lwt2/b;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lfv2/f$d;", "state", "x", "(Lfv2/f$d;Lwt2/b;)V", "Lke/l;", "t", "(Lg60/y0;)Lke/l;", "clientSideAnalytics", "Ly40/k;", Defaults.ABLY_VERSION_PARAM, "(Lg60/y0;)Ly40/k;", "selectPackagePrimer", "", "s", "(Lg60/y0;)Ljava/lang/String;", Constants.HOTEL_FILTER_ACCESSIBILITY, "w", "title", "Lre/kx;", "u", "(Lg60/y0;)Lre/kx;", IconElement.JSON_PROPERTY_ICON, "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jw2.r1 */
/* loaded from: classes2.dex */
public final class C38386r1 {
    /* JADX WARN: Removed duplicated region for block: B:100:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x014a  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m114814i(@org.jetbrains.annotations.NotNull final g60.TripsUIItemCardMenuViewPackage r26, wt2.InterfaceC80867b r27, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r28, fv2.InterfaceC28089c r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 827
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jw2.C38386r1.m114814i(g60.y0, wt2.b, kotlin.jvm.functions.Function0, fv2.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m114815j(InterfaceC28089c interfaceC28089c, TripsUIItemCardMenuViewPackage tripsUIItemCardMenuViewPackage) {
        interfaceC28089c.mo83636a(m114825t(tripsUIItemCardMenuViewPackage));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m114816k(TripsUIItemCardMenuViewPackage tripsUIItemCardMenuViewPackage, InterfaceC80867b interfaceC80867b, Function0 function0, InterfaceC28089c interfaceC28089c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m114814i(tripsUIItemCardMenuViewPackage, interfaceC80867b, function0, interfaceC28089c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m114817l(Function0 function0, InterfaceC28089c interfaceC28089c) {
        function0.invoke();
        interfaceC28089c.resetState();
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m114818m(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m114819n(InterfaceC28089c interfaceC28089c) {
        interfaceC28089c.execute();
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0145  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m114820o(@org.jetbrains.annotations.NotNull final fv2.InterfaceC28092f r12, wt2.InterfaceC80867b r13, kotlin.jvm.functions.Function0<kotlin.Unit> r14, kotlin.jvm.functions.Function0<kotlin.Unit> r15, androidx.compose.runtime.InterfaceC3048a r16, final int r17, final int r18) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jw2.C38386r1.m114820o(fv2.f, wt2.b, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m114821p() {
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m114822q() {
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m114823r(InterfaceC28092f interfaceC28092f, InterfaceC80867b interfaceC80867b, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m114820o(interfaceC28092f, interfaceC80867b, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final String m114824s(TripsUIItemCardMenuViewPackage tripsUIItemCardMenuViewPackage) {
        return tripsUIItemCardMenuViewPackage.getItem().getTripsUIMenuItem().getAccessibility();
    }

    /* renamed from: t */
    public static final ClientSideAnalytics m114825t(TripsUIItemCardMenuViewPackage tripsUIItemCardMenuViewPackage) {
        return tripsUIItemCardMenuViewPackage.getAnalytics().getClientSideAnalytics();
    }

    /* renamed from: u */
    public static final IconFragment m114826u(TripsUIItemCardMenuViewPackage tripsUIItemCardMenuViewPackage) {
        UiGraphicFragment uiGraphicFragment;
        UiGraphicFragment.OnIcon onIcon;
        TripsUIMenuItem.Graphic graphic = tripsUIItemCardMenuViewPackage.getItem().getTripsUIMenuItem().getGraphic();
        if (graphic == null || (uiGraphicFragment = graphic.getUiGraphicFragment()) == null || (onIcon = uiGraphicFragment.getOnIcon()) == null) {
            return null;
        }
        return onIcon.getIconFragment();
    }

    /* renamed from: v */
    public static final TripsSelectPackagePrimer m114827v(TripsUIItemCardMenuViewPackage tripsUIItemCardMenuViewPackage) {
        return tripsUIItemCardMenuViewPackage.getPrimer().getTripsSelectPackagePrimer();
    }

    /* renamed from: w */
    public static final String m114828w(TripsUIItemCardMenuViewPackage tripsUIItemCardMenuViewPackage) {
        return tripsUIItemCardMenuViewPackage.getItem().getTripsUIMenuItem().getTitle();
    }

    /* renamed from: x */
    public static final void m114829x(InterfaceC28092f.Success success, InterfaceC80867b interfaceC80867b) {
        interfaceC80867b.navigate(new InterfaceC80868c.e(success.getRedirectUrl(), C80871f.m255876g(success.getUILinkTarget()), false, false, false, 28, null));
    }
}
