package mw2;

import android.content.Context;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import e60.TripsUIItemCardPriceAlertsToggle;
import java.util.Map;
import kb2.C39066g;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import rz2.C66903q;
import s72.C68036l;
import s72.C68042r;
import tz2.C74592x;
import tz2.InterfaceC74591w;
import vj0.InterfaceC77835d;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: TripsUIItemCardPriceAlertsToggle.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ah\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002+\u0010\t\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00022\"\b\u0002\u0010\r\u001a\u001c\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b0\u0002H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a%\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0010H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\"\u0018\u0010\u0018\u001a\u00020\u0015*\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\"\u0018\u0010\u001b\u001a\u00020\f*\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\"\u0018\u0010\u001f\u001a\u00020\u001c*\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Le60/u2;", "item", "Lkotlin/Function1;", "", "Ltv2/l0;", "Lkotlin/ParameterName;", "name", "signals", "", "onResult", "", "", "", "getLoadingDurationData", "g", "(Le60/u2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lkotlin/Function0;", "onClick", "e", "(Le60/u2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Le60/u2$c;", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "m", "(Le60/u2$c;)Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "k", "(Le60/u2$c;)Ljava/lang/String;", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lke/l;", "l", "(Le60/u2$c;)Lke/l;", "analytics", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mw2.e */
/* loaded from: classes2.dex */
public final class C53323e {
    /* renamed from: e */
    public static final void m167145e(final TripsUIItemCardPriceAlertsToggle tripsUIItemCardPriceAlertsToggle, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1763007821);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIItemCardPriceAlertsToggle) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1763007821, i15, -1, "com.eg.shareduicomponents.trips.tripItems.priceAlertsToggle.TogglePriceAlerts (TripsUIItemCardPriceAlertsToggle.kt:63)");
            }
            C68042r.m213549l(C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())), m167152l(tripsUIItemCardPriceAlertsToggle.getToggle()));
            EGDSButtonKt.m45617f(new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340256j, null, 2, null), new AbstractC82436f.IconOnly(C68036l.m213517a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), m167153m(tripsUIItemCardPriceAlertsToggle.getToggle()).getToken()), m167151k(tripsUIItemCardPriceAlertsToggle.getToggle())), null, false, false, false, null, 124, null), function0, C3519q2.m15206a(Modifier.INSTANCE, "TogglePriceAlertsBellIcon_" + m167153m(tripsUIItemCardPriceAlertsToggle.getToggle()).getToken()), null, interfaceC3048aMo12172C, i15 & 112, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mw2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53323e.m167146f(tripsUIItemCardPriceAlertsToggle, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m167146f(TripsUIItemCardPriceAlertsToggle tripsUIItemCardPriceAlertsToggle, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m167145e(tripsUIItemCardPriceAlertsToggle, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m167147g(@org.jetbrains.annotations.NotNull final e60.TripsUIItemCardPriceAlertsToggle r13, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.util.List<? extends tv2.AbstractC74249l0<?>>, kotlin.Unit> r14, kotlin.jvm.functions.Function1<? super java.lang.Long, ? extends java.util.Map<java.lang.String, java.lang.String>> r15, androidx.compose.runtime.InterfaceC3048a r16, final int r17, final int r18) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: mw2.C53323e.m167147g(e60.u2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Map m167148h(Long l14) {
        return C41077t.m123590j();
    }

    /* renamed from: i */
    public static final Unit m167149i(TripsUIItemCardPriceAlertsToggle tripsUIItemCardPriceAlertsToggle, Context context, Function0 function0, InterfaceC77835d interfaceC77835d) {
        if (tripsUIItemCardPriceAlertsToggle.getPrimer().getTripsUIUpdateItemPriceAlertsStatePrimer().getAlertEnabled()) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            C39066g.m116653c(applicationContext, function0, interfaceC77835d, null, 8, null);
        } else {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m167150j(TripsUIItemCardPriceAlertsToggle tripsUIItemCardPriceAlertsToggle, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m167147g(tripsUIItemCardPriceAlertsToggle, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final String m167151k(TripsUIItemCardPriceAlertsToggle.Toggle toggle) {
        return toggle.getTripsUIPriceAlertsIconToggle().getAccessibilityLabel();
    }

    /* renamed from: l */
    public static final ClientSideAnalytics m167152l(TripsUIItemCardPriceAlertsToggle.Toggle toggle) {
        return toggle.getTripsUIPriceAlertsIconToggle().getAnalytics().getClientSideAnalytics();
    }

    /* renamed from: m */
    public static final Icon m167153m(TripsUIItemCardPriceAlertsToggle.Toggle toggle) {
        return toggle.getTripsUIPriceAlertsIconToggle().getIcon().getIcon();
    }
}
