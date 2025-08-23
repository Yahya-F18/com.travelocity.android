package su2;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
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
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsHeading;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kb3.EnumC39133a;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.C20520z;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C66040k;
import kotlin.C90423g0;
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
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import ou2.C58399d;
import ou2.C58400e;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import q30.UILinkActionFragment;
import qq1.C62931l;
import qr1.C62963h;
import rz2.C66903q;
import t50.TripsUIButton;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import w70.TripCustomerSupportContent;
import w70.TripCustomerSupportSuccessResponse;
import wt2.InterfaceC80868c;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import xv2.C84037a;
import y40.TripsVAInitAction;

/* compiled from: TripsCustomerSupportSuccessComponent.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a5\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a3\u0010\r\u001a\u00020\u00062\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u001f\u0010\u0011\u001a\u00020\u00062\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\nH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0015\u001a\u00020\u00062\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\nH\u0007¢\u0006\u0004\b\u0015\u0010\u0012\u001a5\u0010\u001b\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lw70/j;", "tripCustomerSupportSuccessResponse", "Lkotlin/Function1;", "Lwt2/c;", "", "navAction", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/ui/Modifier;Lw70/j;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "Lw70/a$b;", "customerSupportCTAs", "m", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lw70/a$a;", "bookingInformation", "k", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Lw70/j$d;", "secondaryInfo", "q", "", "primary", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lmd3/a$c;", "egdsTextStyle", "s", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Lmd3/a$c;Landroidx/compose/runtime/a;II)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: su2.w */
/* loaded from: classes2.dex */
public final class C69835w {
    /* renamed from: k */
    public static final void m217962k(final List<TripCustomerSupportContent.BookingInformation> list, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-834032245);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-834032245, i15, -1, "com.eg.shareduicomponents.trips.itemdetails.customersupport.BookingInfoComponent (TripsCustomerSupportSuccessComponent.kt:181)");
            }
            if (list != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), "TripsCustomerSupportBookingInfo");
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(c18518c.m48128C5(interfaceC3048aMo12172C, i16)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
                interfaceC3048aMo12172C.mo12271u(495525556);
                for (TripCustomerSupportContent.BookingInformation bookingInformation : list) {
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7434o(C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
                    int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                    InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
                    InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
                    if (interfaceC3048aMo12172C.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048aMo12172C.mo12250n();
                    if (interfaceC3048aMo12172C.getInserting()) {
                        interfaceC3048aMo12172C.mo12213V(function0M14357a2);
                    } else {
                        interfaceC3048aMo12172C.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion4.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                    if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                        interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                        interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                    C2038p1 c2038p1 = C2038p1.f10238a;
                    String bookingInfoLabel = bookingInformation.getTripsBookingInformation().getBookingInfoLabel();
                    String value = bookingInformation.getTripsBookingInformation().getValue();
                    m217970s(companion3, bookingInfoLabel, null, new AbstractC52073a.c(EnumC52076d.f208150g, null, 0, null, 14, null), interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 9) | 390, 0);
                    m217970s(companion3, value, null, null, interfaceC3048aMo12172C, 390, 8);
                    interfaceC3048aMo12172C.mo12244l();
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: su2.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69835w.m217963l(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m217963l(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m217962k(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [com.expediagroup.egds.tokens.c] */
    /* JADX WARN: Type inference failed for: r3v2, types: [cq1.z, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0, types: [androidx.compose.runtime.a] */
    /* JADX WARN: Type inference failed for: r9v1, types: [androidx.compose.runtime.a] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* renamed from: m */
    public static final void m217964m(final List<TripCustomerSupportContent.SupportCTA> list, @NotNull final Function1<? super InterfaceC80868c, Unit> navAction, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(navAction, "navAction");
        ?? Mo12172C = interfaceC3048a.mo12172C(-1011280126);
        int i15 = (i14 & 6) == 0 ? (Mo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= Mo12172C.mo12203Q(navAction) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && Mo12172C.mo12229d()) {
            Mo12172C.mo12256p();
            interfaceC3048a2 = Mo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1011280126, i16, -1, "com.eg.shareduicomponents.trips.itemdetails.customersupport.CustomerSupportActions (TripsCustomerSupportSuccessComponent.kt:123)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) Mo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Mo12172C.mo12271u(1859444538);
            final ?? c20520z = new C20520z();
            c20520z.m59846d(Mo12172C, C20520z.f70476c);
            Mo12172C.mo12262r();
            Modifier.Companion companion = Modifier.INSTANCE;
            ?? r14 = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, r14.m48144E5(Mo12172C, i17), 0.0f, 0.0f, 13, null);
            int i18 = 0;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(r14.m48517z5(Mo12172C, i17)), InterfaceC3070c.INSTANCE.m12808k(), Mo12172C, 0);
            int iM167445a = C53447i.m167445a(Mo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = Mo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(Mo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (Mo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            Mo12172C.mo12250n();
            if (Mo12172C.getInserting()) {
                Mo12172C.mo12213V(function0M14357a);
            } else {
                Mo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(Mo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Mo12172C.mo12271u(-732633405);
            if (list != null) {
                Mo12172C = Mo12172C;
                for (TripCustomerSupportContent.SupportCTA supportCTA : list) {
                    String primary = supportCTA.getTripsSupportCTA().getButton().getTripsUISecondaryButton().getTripsUIButton().getPrimary();
                    final TripsVAInitAction tripsVAInitAction = supportCTA.getTripsSupportCTA().getAction().getTripsCustomerSupportActionFragment().getTripsVAInitAction();
                    final UILinkActionFragment uILinkActionFragment = supportCTA.getTripsSupportCTA().getAction().getTripsCustomerSupportActionFragment().getUILinkActionFragment();
                    TripsUIButton.Icon icon = supportCTA.getTripsSupportCTA().getButton().getTripsUISecondaryButton().getTripsUIButton().getIcon();
                    Icon icon2 = icon != null ? icon.getIcon() : null;
                    String id4 = icon2 != null ? icon2.getId() : null;
                    Mo12172C.mo12271u(-732615616);
                    Integer numM195972m = id4 == null ? null : C62963h.m195972m(id4, "icon__", Mo12172C, 48, i18);
                    Mo12172C.mo12262r();
                    AbstractC82436f leading = numM195972m != null ? new AbstractC82436f.Leading(numM195972m.intValue(), icon2.getDescription()) : AbstractC82436f.d.f340245d;
                    final AbstractC74583o abstractC74583o = (AbstractC74583o) Mo12172C.mo12231e(C66903q.m209714M());
                    Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "TripsCustomerSupportCTAButton");
                    AbstractC82441k.Secondary secondary = new AbstractC82441k.Secondary(EnumC82438h.f340253g);
                    Mo12172C.mo12271u(-1129750385);
                    boolean zMo12203Q = Mo12172C.mo12203Q(tripsVAInitAction) | Mo12172C.mo12203Q(c20520z) | Mo12172C.mo12203Q(tracking) | Mo12172C.mo12203Q(abstractC74583o) | ((i16 & 112) == 32) | Mo12172C.mo12203Q(uILinkActionFragment);
                    Object objMo12199O = Mo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        Function0 function0 = new Function0() { // from class: su2.r
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C69835w.m217965n(tripsVAInitAction, c20520z, tracking, abstractC74583o, navAction, uILinkActionFragment);
                            }
                        };
                        Mo12172C.mo12187I(function0);
                        objMo12199O = function0;
                    }
                    Mo12172C.mo12262r();
                    InterfaceC3048a interfaceC3048a3 = Mo12172C;
                    EGDSButtonKt.m45618g(secondary, (Function0) objMo12199O, modifierM15206a, leading, primary, null, false, false, false, null, interfaceC3048a3, 390, 992);
                    i18 = 0;
                    i16 = i16;
                    Mo12172C = interfaceC3048a3;
                }
            }
            interfaceC3048a2 = Mo12172C;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: su2.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69835w.m217967p(list, navAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m217965n(TripsVAInitAction tripsVAInitAction, C20520z c20520z, InterfaceC74590v interfaceC74590v, AbstractC74583o abstractC74583o, Function1 function1, UILinkActionFragment uILinkActionFragment) {
        InterfaceC74590v interfaceC74590v2;
        Function1 function12;
        if (tripsVAInitAction != null) {
            interfaceC74590v2 = interfaceC74590v;
            function12 = function1;
            C58399d.m182674i(tripsVAInitAction, c20520z, interfaceC74590v2, abstractC74583o, new Function0() { // from class: su2.t
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C69835w.m217966o();
                }
            }, function12);
        } else {
            interfaceC74590v2 = interfaceC74590v;
            function12 = function1;
        }
        if (uILinkActionFragment != null) {
            C58400e.m182680b(uILinkActionFragment, interfaceC74590v2, function12);
        }
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m217966o() {
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m217967p(List list, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m217964m(list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m217968q(final List<TripCustomerSupportSuccessResponse.Secondary> list, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(698931121);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(698931121, i15, -1, "com.eg.shareduicomponents.trips.itemdetails.customersupport.CustomerSupportSecondaryInfoComponent (TripsCustomerSupportSuccessComponent.kt:210)");
            }
            if (list != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), "TripsCustomerSupportSecondaries");
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(c18518c.m48128C5(interfaceC3048aMo12172C, i16)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
                interfaceC3048aMo12172C.mo12271u(-1688242917);
                for (TripCustomerSupportSuccessResponse.Secondary secondary : list) {
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                    int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                    InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
                    InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
                    if (interfaceC3048aMo12172C.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048aMo12172C.mo12250n();
                    if (interfaceC3048aMo12172C.getInserting()) {
                        interfaceC3048aMo12172C.mo12213V(function0M14357a2);
                    } else {
                        interfaceC3048aMo12172C.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion4.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                    if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                        interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                        interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                    C2024l c2024l = C2024l.f10204a;
                    String text = secondary.getEgdsPlainTextFragment().getText();
                    String accessibility = secondary.getAccessibility();
                    m217970s(companion3, text, accessibility == null ? text : accessibility, null, interfaceC3048aMo12172C, 6, 8);
                    interfaceC3048aMo12172C.mo12244l();
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: su2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69835w.m217969r(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m217969r(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m217968q(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x007e  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m217970s(androidx.compose.p019ui.Modifier r20, @org.jetbrains.annotations.NotNull final java.lang.String r21, final java.lang.String r22, md3.AbstractC52073a.c r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: su2.C69835w.m217970s(androidx.compose.ui.Modifier, java.lang.String, java.lang.String, md3.a$c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m217971t(String str, String str2, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, C66040k.f265250a.m207186a(str, str2));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m217972u(Modifier modifier, String str, String str2, AbstractC52073a.c cVar, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m217970s(modifier, str, str2, cVar, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m217973v(@NotNull final Modifier modifier, final TripCustomerSupportSuccessResponse tripCustomerSupportSuccessResponse, @NotNull final Function1<? super InterfaceC80868c, Unit> navAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        List<TripCustomerSupportContent.SupportCTA> list;
        int i16;
        int i17;
        TripCustomerSupportSuccessResponse.Content content;
        TripCustomerSupportContent tripCustomerSupportContent;
        TripCustomerSupportSuccessResponse.Content content2;
        TripCustomerSupportContent tripCustomerSupportContent2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(navAction, "navAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1872848666);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tripCustomerSupportSuccessResponse) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(navAction) ? 256 : 128;
        }
        int i18 = i15;
        if ((i18 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1872848666, i18, -1, "com.eg.shareduicomponents.trips.itemdetails.customersupport.TripsCustomerSupportSuccessComponent (TripsCustomerSupportSuccessComponent.kt:63)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(1695937492);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripCustomerSupportSuccessResponse) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: su2.m
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C69835w.m217974w(tripCustomerSupportSuccessResponse, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167429i((Function0) objMo12199O, interfaceC3048aMo12172C, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(C2043r1.m7561E(modifier, null, false, 3, null), 0.0f, 1, null), "TripsCustomerSupportSuccessComponent");
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            Modifier modifierMo7508d = C2024l.f10204a.mo7508d(C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48493w5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), companion2.m12812o());
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierMo7508d);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a3);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            final String heading = tripCustomerSupportSuccessResponse != null ? tripCustomerSupportSuccessResponse.getHeading() : null;
            final String customerSupportAccessibility = tripCustomerSupportSuccessResponse != null ? tripCustomerSupportSuccessResponse.getCustomerSupportAccessibility() : null;
            List<TripCustomerSupportContent.BookingInformation> listM247846a = (tripCustomerSupportSuccessResponse == null || (content2 = tripCustomerSupportSuccessResponse.getContent()) == null || (tripCustomerSupportContent2 = content2.getTripCustomerSupportContent()) == null) ? null : tripCustomerSupportContent2.m247846a();
            List<TripCustomerSupportSuccessResponse.Secondary> listM247882f = tripCustomerSupportSuccessResponse != null ? tripCustomerSupportSuccessResponse.m247882f() : null;
            List<TripCustomerSupportContent.SupportCTA> listM247847b = (tripCustomerSupportSuccessResponse == null || (content = tripCustomerSupportSuccessResponse.getContent()) == null || (tripCustomerSupportContent = content.getTripCustomerSupportContent()) == null) ? null : tripCustomerSupportContent.m247847b();
            interfaceC3048aMo12172C.mo12271u(204483046);
            if (heading == null) {
                list = listM247847b;
                i16 = i18;
                i17 = 0;
            } else {
                EgdsHeading egdsHeading = new EgdsHeading(heading, um0.f202304k);
                List<TripCustomerSupportContent.SupportCTA> list2 = listM247847b;
                EnumC39133a enumC39133a = EnumC39133a.f151749g;
                interfaceC3048aMo12172C.mo12271u(675062571);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(customerSupportAccessibility) | interfaceC3048aMo12172C.mo12268t(heading);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: su2.n
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C69835w.m217975x(customerSupportAccessibility, heading, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM15206a2 = C3519q2.m15206a(C77028m.m241498f(modifier, false, (Function1) objMo12199O2, 1, null), "TripsCustomerSupportHeading");
                list = list2;
                i16 = i18;
                i17 = 0;
                C62931l.m195906b(modifierM15206a2, egdsHeading, enumC39133a, null, 0, interfaceC3048aMo12172C, 384, 24);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            m217968q(listM247882f, interfaceC3048aMo12172C, i17);
            m217962k(listM247846a, interfaceC3048aMo12172C, i17);
            m217964m(list, navAction, interfaceC3048aMo12172C, (i16 >> 3) & 112);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: su2.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69835w.m217976y(modifier, tripCustomerSupportSuccessResponse, navAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m217974w(TripCustomerSupportSuccessResponse tripCustomerSupportSuccessResponse, InterfaceC74590v interfaceC74590v) {
        TripCustomerSupportSuccessResponse.ImpressionAnalytics impressionAnalytics;
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics;
        if (tripCustomerSupportSuccessResponse != null && (impressionAnalytics = tripCustomerSupportSuccessResponse.getImpressionAnalytics()) != null && (clientSideImpressionEventAnalytics = impressionAnalytics.getClientSideImpressionEventAnalytics()) != null) {
            C84037a.m264406c(interfaceC74590v, clientSideImpressionEventAnalytics, null, 2, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m217975x(String str, String str2, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, C66040k.f265250a.m207186a(str, str2));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m217976y(Modifier modifier, TripCustomerSupportSuccessResponse tripCustomerSupportSuccessResponse, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m217973v(modifier, tripCustomerSupportSuccessResponse, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
