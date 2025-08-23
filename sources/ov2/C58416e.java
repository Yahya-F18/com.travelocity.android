package ov2;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3091s;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import et2.C25634h0;
import k50.TripsUIClickstreamAnalytics;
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
import org.jetbrains.annotations.NotNull;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qr1.C62963h;
import rz2.C66903q;
import t50.TripsUIButton;
import t80.SharedUIAndroid_TripItemRideShareFooterQuery;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import v80.TripsUITripItemRideShareFooterResponse;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: RideShareFooterComponent.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Luz2/d;", "Lt80/a$b;", "state", "", "e", "(Landroidx/compose/ui/Modifier;Ln0/d3;Landroidx/compose/runtime/a;II)V", "Lv80/v;", "tripsUITripItemRideShareFooterResponse", "g", "(Landroidx/compose/ui/Modifier;Lv80/v;Landroidx/compose/runtime/a;I)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ov2.e */
/* loaded from: classes2.dex */
public final class C58416e {
    /* renamed from: e */
    public static final void m182691e(final Modifier modifier, @NotNull final InterfaceC53426d3<? extends AbstractC76863d<SharedUIAndroid_TripItemRideShareFooterQuery.Data>> state, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        SharedUIAndroid_TripItemRideShareFooterQuery.TripItemRideShare tripItemRideShare;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-816750278);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(state) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-816750278, i16, -1, "com.eg.shareduicomponents.trips.rideshare.footer.RideShareFooterComponent (RideShareFooterComponent.kt:53)");
            }
            AbstractC76863d<SharedUIAndroid_TripItemRideShareFooterQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                SharedUIAndroid_TripItemRideShareFooterQuery.Data dataMo240752a = state.getValue().mo240752a();
                SharedUIAndroid_TripItemRideShareFooterQuery.Footer footer = (dataMo240752a == null || (tripItemRideShare = dataMo240752a.getTripItemRideShare()) == null) ? null : tripItemRideShare.getFooter();
                if (footer != null) {
                    m182693g(modifier, footer.getTripsUITripItemRideShareFooterResponse(), interfaceC3048aMo12172C, i16 & 14);
                }
            } else if (!(value instanceof AbstractC76863d.Loading) && !(value instanceof AbstractC76863d.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ov2.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C58416e.m182692f(modifier, state, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m182692f(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m182691e(modifier, interfaceC53426d3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m182693g(@NotNull final Modifier modifier, @NotNull final TripsUITripItemRideShareFooterResponse tripsUITripItemRideShareFooterResponse, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Icon icon;
        Icon icon2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(tripsUITripItemRideShareFooterResponse, "tripsUITripItemRideShareFooterResponse");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-579249851);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tripsUITripItemRideShareFooterResponse) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-579249851, i15, -1, "com.eg.shareduicomponents.trips.rideshare.footer.RideShareFooterComponentSuccess (RideShareFooterComponent.kt:76)");
            }
            TripsUIButton.ClickstreamAnalytics clickstreamAnalytics = tripsUITripItemRideShareFooterResponse.getButton().getTripsUIButton().getClickstreamAnalytics();
            final TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics = clickstreamAnalytics != null ? clickstreamAnalytics.getTripsUIClickstreamAnalytics() : null;
            final TripsUIButton tripsUIButton = tripsUITripItemRideShareFooterResponse.getButton().getTripsUIButton();
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            TripsUIButton.Icon icon3 = tripsUIButton.getIcon();
            String token = (icon3 == null || (icon2 = icon3.getIcon()) == null) ? null : icon2.getToken();
            interfaceC3048aMo12172C.mo12271u(199018058);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12262r();
            int iIntValue = numM195972m != null ? numM195972m.intValue() : C18515R.drawable.icon__open_in_new;
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM6778d = C1882e.m6778d(C3091s.m12877b(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i16), null, false, 0L, 0L, 30, null), C18516a.f60310a.m47433am(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6778d);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(C1998d1.m7349l(modifier, c18518c.m48128C5(interfaceC3048aMo12172C, i16), c18518c.m48279V4(interfaceC3048aMo12172C, i16)), "RideShareFooterButton"), 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(1656199225);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsUIButton);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ov2.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C58416e.m182694h(tripsUIButton, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            String description = null;
            Modifier modifierM241498f = C77028m.m241498f(modifierM7573h, false, (Function1) objMo12199O, 1, null);
            AbstractC82441k.Primary primary = new AbstractC82441k.Primary(EnumC82438h.f340253g);
            String primary2 = tripsUIButton.getPrimary();
            TripsUIButton.Icon icon4 = tripsUIButton.getIcon();
            if (icon4 != null && (icon = icon4.getIcon()) != null) {
                description = icon.getDescription();
            }
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(primary, new AbstractC82436f.Trailing(iIntValue, description), primary2, false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null);
            interfaceC3048aMo12172C.mo12271u(1656215927);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(tripsUIClickstreamAnalytics) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: ov2.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C58416e.m182695i(tripsUIClickstreamAnalytics, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O2, modifierM241498f, null, interfaceC3048aMo12172C, 0, 8);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ov2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C58416e.m182696j(modifier, tripsUITripItemRideShareFooterResponse, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m182694h(TripsUIButton tripsUIButton, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = tripsUIButton.getAccessibility();
        if (accessibility != null) {
            C77035t.m241632d0(semantics, accessibility);
        } else {
            tripsUIButton.getPrimary();
        }
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m182695i(TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics, InterfaceC74590v interfaceC74590v) {
        TripsUIClickstreamAnalytics.ClickstreamEvent clickstreamEvent;
        if (tripsUIClickstreamAnalytics != null && (clickstreamEvent = tripsUIClickstreamAnalytics.getClickstreamEvent()) != null) {
            interfaceC74590v.track(C25634h0.m76221g(clickstreamEvent.getTripsUIEGClickstreamEvent()), tripsUIClickstreamAnalytics.getPayload());
        }
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m182696j(Modifier modifier, TripsUITripItemRideShareFooterResponse tripsUITripItemRideShareFooterResponse, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m182693g(modifier, tripsUITripItemRideShareFooterResponse, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
