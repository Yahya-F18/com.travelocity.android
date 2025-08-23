package kotlin;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import db0.TripsUIScheduleItemEmptyStateResponse;
import dd3.AbstractC21641d;
import dd3.AbstractC21644g;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import ot2.C58349o;
import p307i2.C33519j;
import p415lq.UIGraphicFragment;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pq1.C60875j;
import rt2.C65974h;
import t50.TripsUIButton;
import wt2.C80871f;
import wt2.InterfaceC80867b;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: SchedulingCommonView.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0017\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"", "j", "(Landroidx/compose/runtime/a;I)V", "Ldb0/u0;", ReqResponseLog.KEY_RESPONSE, PhoneLaunchActivity.TAG, "(Ldb0/u0;Landroidx/compose/runtime/a;I)V", "", "primary", "l", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yw2.r */
/* loaded from: classes2.dex */
public final class C86300r {
    /* renamed from: f */
    public static final void m270882f(@NotNull final TripsUIScheduleItemEmptyStateResponse response, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(response, "response");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1420868801);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(response) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1420868801, i15, -1, "com.eg.shareduicomponents.trips.tripScheduling.TripSchedulingEmptyView (SchedulingCommonView.kt:57)");
            }
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48120B5(interfaceC3048aMo12172C, i16));
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7348k(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16)), "TripSchedulingEmptyView");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, bVarM12804g, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            final InterfaceC80867b interfaceC80867b = (InterfaceC80867b) interfaceC3048aMo12172C.mo12231e(C80871f.m255875f());
            UIGraphicFragment uIGraphicFragment = response.getGraphic().getUIGraphicFragment();
            interfaceC3048aMo12172C.mo12271u(-233369475);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion3.m12453a()) {
                objMo12199O = new Function1() { // from class: yw2.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C86300r.m270883g((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C58349o.m182600k(C77028m.m241497e(companion, true, (Function1) objMo12199O), true, uIGraphicFragment, interfaceC3048aMo12172C, 48, 0);
            String primary = response.getPrimary();
            EnumC52076d enumC52076d = EnumC52076d.f208149f;
            C33519j.Companion companion4 = C33519j.INSTANCE;
            C18465v0.m46468a(primary, new AbstractC52073a.d(enumC52076d, null, companion4.m99525a(), null, 10, null), C3519q2.m15206a(companion, "TripSchedulingEmptyViewPrimaryText"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.d.f208128f << 3) | 384, 56);
            C18465v0.m46468a(CollectionsKt.m123302E0(response.m63196d(), " ", null, null, 0, null, null, 62, null), new AbstractC52073a.c(null, null, companion4.m99525a(), null, 11, null), C3519q2.m15206a(companion, "TripSchedulingEmptyViewSecondaryText"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
            interfaceC3048aMo12172C.mo12271u(-233347491);
            TripsUIButton tripsUIButton = response.getAction().getTripsUILinkActionButton().getButton().getTripsUIButton();
            AbstractC82441k.Primary primary2 = new AbstractC82441k.Primary(EnumC82438h.f340253g);
            Modifier modifierM15206a2 = C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), "TripSchedulingEmptyViewActionButton");
            interfaceC3048aMo12172C.mo12271u(1208205956);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC80867b) | interfaceC3048aMo12172C.mo12203Q(response);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = new Function1() { // from class: yw2.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C86300r.m270884h(interfaceC80867b, response, (UisPrimeClientSideAnalytics) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C65974h.m207033p(tripsUIButton, primary2, modifierM15206a2, null, (Function1) objMo12199O2, interfaceC3048aMo12172C, 48, 4);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yw2.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86300r.m270885i(response, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m270883g(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m270884h(InterfaceC80867b interfaceC80867b, TripsUIScheduleItemEmptyStateResponse tripsUIScheduleItemEmptyStateResponse, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        interfaceC80867b.navigate(C80871f.m255878i(tripsUIScheduleItemEmptyStateResponse.getAction().getTripsUILinkActionButton().getLinkAction().getTripsUiLinkAction()));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m270885i(TripsUIScheduleItemEmptyStateResponse tripsUIScheduleItemEmptyStateResponse, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m270882f(tripsUIScheduleItemEmptyStateResponse, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m270886j(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(417584007);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(417584007, i14, -1, "com.eg.shareduicomponents.trips.tripScheduling.TripSchedulingLoadingView (SchedulingCommonView.kt:31)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7348k(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i15)), "TripSchedulingLoadingView");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18449p0.m46232b(false, new AbstractC21644g.b.Secondary(new AbstractC21641d.FromText(new AbstractC52073a.c(null, null, 0, null, 15, null))), null, 0, false, null, null, null, C86255c.f356027a.m270739a(), interfaceC3048a2, (AbstractC21644g.b.Secondary.f74857d << 3) | 100663302, 252);
            C2049t1.m7612a(C2043r1.m7587v(companion, c18518c.m48215N4(interfaceC3048a2, i15)), interfaceC3048a2, 0);
            interfaceC3048a2.mo12271u(-1806459566);
            for (int i16 = 0; i16 < 3; i16++) {
                C18518c c18518c2 = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                C60875j.m190233i(null, null, 0.0f, c18518c2.m48151F4(interfaceC3048a2, i17), 0.0f, Float.valueOf(1.0f), false, null, interfaceC3048a3, 196608, 215);
                interfaceC3048a2 = interfaceC3048a3;
                C2049t1.m7612a(C2043r1.m7587v(Modifier.INSTANCE, c18518c2.m48215N4(interfaceC3048a2, i17)), interfaceC3048a2, 0);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yw2.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86300r.m270887k(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m270887k(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m270886j(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m270888l(@NotNull final String primary, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(primary, "primary");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2032437579);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(primary) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2032437579, i15, -1, "com.eg.shareduicomponents.trips.tripScheduling.TripsSchedulingErrorView (SchedulingCommonView.kt:107)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b)), "TripsSchedulingErrorView");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18465v0.m46468a(primary, new AbstractC52073a.c(null, null, C33519j.INSTANCE.m99525a(), null, 11, null), null, 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.c.f208127f << 3), 60);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yw2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86300r.m270889m(primary, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m270889m(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m270888l(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
