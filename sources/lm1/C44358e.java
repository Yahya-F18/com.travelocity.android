package lm1;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.checkout.C9031R;
import com.p063eg.shareduicomponents.checkout.common.ConfirmationPageButtonClickEvent;
import ge.EgdsHeading;
import jm1.C37256n;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.um0;
import md0.xx1;
import mm1.C52581b;
import mm1.EnumC52582c;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import qq1.C62931l;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: ConfirmationSummaryFallback.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001ai\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a[\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"", "checkoutSessionId", "orderId", "Landroidx/compose/ui/Modifier;", "modifier", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "", "isLargeScreenSize", "Lkotlin/Function1;", "", "onCtaClick", "Ltz2/v;", "tracking", "Ltz2/u;", "telemetryProvider", "isHcom", "g", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lmd0/xx1;ZLkotlin/jvm/functions/Function1;Ltz2/v;Ltz2/u;ZLandroidx/compose/runtime/a;II)V", "d", "(Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;Lkotlin/jvm/functions/Function1;ZLtz2/v;Ltz2/u;ZLandroidx/compose/runtime/a;I)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lm1.e */
/* loaded from: classes18.dex */
public final class C44358e {
    /* renamed from: d */
    public static final void m139675d(@NotNull final String checkoutSessionId, @NotNull final String orderId, @NotNull final xx1 lineOfBusiness, @NotNull final Function1<? super String, Unit> onCtaClick, final boolean z14, @NotNull final InterfaceC74590v tracking, @NotNull final InterfaceC74589u telemetryProvider, final boolean z15, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        int i17;
        int i18;
        boolean z16;
        InterfaceC3048a interfaceC3048a3;
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(onCtaClick, "onCtaClick");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(561933019);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(checkoutSessionId) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(orderId) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(lineOfBusiness) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCtaClick) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(telemetryProvider) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 8388608 : 4194304;
        }
        if ((4793491 & i15) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a3 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(561933019, i15, -1, "com.eg.shareduicomponents.checkout.confirmation.ConfirmationFallbackScreenContent (ConfirmationSummaryFallback.kt:83)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = z14 ? C3519q2.m15206a(companion, "RedirectToTripsButton") : C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "RedirectToTripsButton");
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a2 = C3519q2.m15206a(companion2, "ConfirmationSummaryFallbackContent");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a2);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-464013171);
            if (z15) {
                i16 = i15;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                i17 = 256;
                i18 = 4;
                z16 = true;
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                i16 = i15;
                i18 = 4;
                z16 = true;
                i17 = 256;
                C62931l.m195906b(C3519q2.m15206a(companion2, "ConfirmationSummaryFallbackSectionHeading"), new EgdsHeading(C71330i.m223057b(C9031R.string.confirmation_screen_fallback_heading, interfaceC3048aMo12172C, 0), null), null, um0.f202302i, 0, interfaceC3048a2, 3078, 20);
            }
            interfaceC3048a2.mo12262r();
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340254h), null, C71330i.m223057b(C9031R.string.confirmation_screen_button_label, interfaceC3048a2, 0), false, false, false, null, 122, null);
            interfaceC3048a2.mo12271u(-463989999);
            boolean zMo12203Q = ((i16 & 896) == i17 ? z16 : false) | ((i16 & 14) == i18 ? z16 : false) | interfaceC3048a2.mo12203Q(telemetryProvider) | ((i16 & 112) == 32 ? z16 : false) | interfaceC3048a2.mo12203Q(tracking) | ((i16 & 7168) == 2048 ? z16 : false);
            Object objMo12199O = interfaceC3048a2.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Function0 function0 = new Function0() { // from class: lm1.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C44358e.m139676e(telemetryProvider, checkoutSessionId, lineOfBusiness, orderId, tracking, onCtaClick);
                    }
                };
                interfaceC3048a2.mo12187I(function0);
                objMo12199O = function0;
            }
            interfaceC3048a2.mo12262r();
            InterfaceC3048a interfaceC3048a4 = interfaceC3048a2;
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048a4, 0, 8);
            interfaceC3048a3 = interfaceC3048a4;
            interfaceC3048a3.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a3.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lm1.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44358e.m139677f(checkoutSessionId, orderId, lineOfBusiness, onCtaClick, z14, tracking, telemetryProvider, z15, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m139676e(InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, String str2, InterfaceC74590v interfaceC74590v, Function1 function1) {
        C37256n.f143137a.m111428d(interfaceC74589u, new ConfirmationPageButtonClickEvent("confirmation_page_fallback", null, null, str, xx1Var, "/trips", 6, null));
        InterfaceC74590v.a.m234671e(interfaceC74590v, C52581b.m165186b(str, str2, EnumC52582c.f210548g, xx1Var), xx1Var.name(), null, 4, null);
        function1.invoke("/trips");
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m139677f(String str, String str2, xx1 xx1Var, Function1 function1, boolean z14, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, boolean z15, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m139675d(str, str2, xx1Var, function1, z14, interfaceC74590v, interfaceC74589u, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0125  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m139678g(@org.jetbrains.annotations.NotNull final java.lang.String r25, @org.jetbrains.annotations.NotNull final java.lang.String r26, androidx.compose.p019ui.Modifier r27, @org.jetbrains.annotations.NotNull final md0.xx1 r28, boolean r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r30, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r31, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74589u r32, boolean r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 685
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lm1.C44358e.m139678g(java.lang.String, java.lang.String, androidx.compose.ui.Modifier, md0.xx1, boolean, kotlin.jvm.functions.Function1, tz2.v, tz2.u, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m139679h(String str, String str2, Modifier modifier, xx1 xx1Var, boolean z14, Function1 function1, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m139678g(str, str2, modifier, xx1Var, z14, function1, interfaceC74590v, interfaceC74589u, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
