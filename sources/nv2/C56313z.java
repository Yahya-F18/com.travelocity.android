package nv2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import iz2.InterfaceC35841c;
import java.util.Iterator;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import t80.SharedUIAndroid_TripItemRideShareOffersQuery;
import tt2.C74133a;
import uz2.AbstractC76863d;
import v80.TripItemRideShareOffersSuccess;
import v80.TripsUITripItemRideShareOffersErrorResponse;

/* compiled from: RideShareOfferCardsComponent.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a7\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004H\u0007¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Liz2/c;", "forceRefresh", "Ln0/d3;", "Luz2/d;", "Lt80/b$b;", "state", "", "i", "(Landroidx/compose/ui/Modifier;Liz2/c;Ln0/d3;Landroidx/compose/runtime/a;II)V", "Lv80/a;", "tripItemRideShareOffersSuccess", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Lv80/a;Landroidx/compose/runtime/a;II)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nv2.z */
/* loaded from: classes2.dex */
public final class C56313z {
    /* renamed from: f */
    public static final void m175464f(Modifier modifier, @NotNull final TripItemRideShareOffersSuccess tripItemRideShareOffersSuccess, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(tripItemRideShareOffersSuccess, "tripItemRideShareOffersSuccess");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(538053801);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(tripItemRideShareOffersSuccess) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(538053801, i16, -1, "com.eg.shareduicomponents.trips.rideshare.RideShareOfferCardsComponent (RideShareOfferCardsComponent.kt:72)");
            }
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i18)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier3);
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
            String heading = tripItemRideShareOffersSuccess.getHeading();
            AbstractC52073a.b bVar = new AbstractC52073a.b(EnumC52076d.f208150g, null, 0, null, 14, null);
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, c18518c.m48111A4(interfaceC3048aMo12172C, i18), 7, null), "heading");
            interfaceC3048aMo12172C.mo12271u(-875070696);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: nv2.x
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C56313z.m175465g((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(heading, bVar, C77028m.m241497e(modifierM15206a, true, (Function1) objMo12199O), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
            interfaceC3048aMo12172C.mo12271u(-875068545);
            Iterator<T> it = tripItemRideShareOffersSuccess.m242694c().iterator();
            while (it.hasNext()) {
                C56307t.m175443l((TripItemRideShareOffersSuccess.OfferCard) it.next(), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nv2.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56313z.m175466h(modifier3, tripItemRideShareOffersSuccess, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m175465g(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m175466h(Modifier modifier, TripItemRideShareOffersSuccess tripItemRideShareOffersSuccess, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m175464f(modifier, tripItemRideShareOffersSuccess, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m175467i(Modifier modifier, final InterfaceC35841c interfaceC35841c, @NotNull final InterfaceC53426d3<? extends AbstractC76863d<SharedUIAndroid_TripItemRideShareOffersQuery.Data>> state, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        SharedUIAndroid_TripItemRideShareOffersQuery.TripItemRideShare tripItemRideShare;
        SharedUIAndroid_TripItemRideShareOffersQuery.Offers offers;
        SharedUIAndroid_TripItemRideShareOffersQuery.TripItemRideShare tripItemRideShare2;
        SharedUIAndroid_TripItemRideShareOffersQuery.Offers offers2;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1884385560);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i18 = i15 & 2;
        if (i18 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interfaceC35841c) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(state) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i18 != 0) {
                interfaceC35841c = C74133a.f299580a;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1884385560, i16, -1, "com.eg.shareduicomponents.trips.rideshare.RideShareOffersComponent (RideShareOfferCardsComponent.kt:43)");
            }
            AbstractC76863d<SharedUIAndroid_TripItemRideShareOffersQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(-1854957576);
                C56283b0.m175405b(modifier, interfaceC3048aMo12172C, i16 & 14, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(-1854846410);
                SharedUIAndroid_TripItemRideShareOffersQuery.Data dataMo240752a = state.getValue().mo240752a();
                TripsUITripItemRideShareOffersErrorResponse tripsUITripItemRideShareOffersErrorResponse = null;
                TripItemRideShareOffersSuccess tripItemRideShareOffersSuccess = (dataMo240752a == null || (tripItemRideShare2 = dataMo240752a.getTripItemRideShare()) == null || (offers2 = tripItemRideShare2.getOffers()) == null) ? null : offers2.getTripItemRideShareOffersSuccess();
                interfaceC3048aMo12172C.mo12271u(-891115180);
                if (tripItemRideShareOffersSuccess != null) {
                    m175464f(modifier, tripItemRideShareOffersSuccess, interfaceC3048aMo12172C, i16 & 14, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                SharedUIAndroid_TripItemRideShareOffersQuery.Data dataMo240752a2 = state.getValue().mo240752a();
                if (dataMo240752a2 != null && (tripItemRideShare = dataMo240752a2.getTripItemRideShare()) != null && (offers = tripItemRideShare.getOffers()) != null) {
                    tripsUITripItemRideShareOffersErrorResponse = offers.getTripsUITripItemRideShareOffersErrorResponse();
                }
                TripsUITripItemRideShareOffersErrorResponse tripsUITripItemRideShareOffersErrorResponse2 = tripsUITripItemRideShareOffersErrorResponse;
                if (tripsUITripItemRideShareOffersErrorResponse2 != null) {
                    interfaceC3048aMo12172C.mo12271u(-1862164005);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC35841c);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: nv2.u
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C56313z.m175468j(interfaceC35841c);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C56294h.m175414f(modifier, tripsUITripItemRideShareOffersErrorResponse2, (Function0) objMo12199O, interfaceC3048aMo12172C, i16 & 14, 0);
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Error)) {
                    interfaceC3048aMo12172C.mo12271u(-891122348);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(-1854406830);
                interfaceC3048aMo12172C.mo12271u(-891102028);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC35841c);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: nv2.v
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C56313z.m175469k(interfaceC35841c);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C56295h0.m175424e(null, false, (Function0) objMo12199O2, interfaceC3048aMo12172C, 0, 3);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        final InterfaceC35841c interfaceC35841c2 = interfaceC35841c;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nv2.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56313z.m175470l(modifier2, interfaceC35841c2, state, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m175468j(InterfaceC35841c interfaceC35841c) {
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m175469k(InterfaceC35841c interfaceC35841c) {
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m175470l(Modifier modifier, InterfaceC35841c interfaceC35841c, InterfaceC53426d3 interfaceC53426d3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m175467i(modifier, interfaceC35841c, interfaceC53426d3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
