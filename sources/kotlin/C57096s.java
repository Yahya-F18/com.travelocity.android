package kotlin;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ca3.C7810a;
import com.expediagroup.egds.tokens.C18518c;
import iq1.C35325f;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lt.BookingDetailFragment;
import org.jetbrains.annotations.NotNull;
import p358jt.HelpCenterBookingViewQuery;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;

/* compiled from: HelpCenterTripBookingActivityDetailsView.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "Ljt/i$f;", "data", "", "d", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Landroidx/compose/runtime/a;I)V", "help-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: o72.s */
/* loaded from: classes19.dex */
public final class C57096s {
    /* renamed from: d */
    public static final void m177972d(@NotNull Modifier modifier, final List<HelpCenterBookingViewQuery.TripBooking> list, InterfaceC3048a interfaceC3048a, final int i14) {
        final Modifier modifier2 = modifier;
        Intrinsics.checkNotNullParameter(modifier2, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1080406481);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1080406481, i15, -1, "com.eg.shareduicomponents.helpcenter.tripview.HelpCenterTripBookingActivityDetailsView (HelpCenterTripBookingActivityDetailsView.kt:25)");
            }
            if (list != null) {
                for (HelpCenterBookingViewQuery.TripBooking tripBooking : list) {
                    BookingDetailFragment bookingDetailFragment = tripBooking.getBookingDetailFragment();
                    if (bookingDetailFragment != null) {
                        int i16 = i15;
                        String title = bookingDetailFragment.getTitle();
                        if (title != null) {
                            String timePeriod = bookingDetailFragment.getTimePeriod();
                            String itineraryNumberText = bookingDetailFragment.getItineraryNumberText();
                            if (itineraryNumberText == null) {
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                                if (interfaceC53450i2Mo12181F != null) {
                                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o72.q
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return C57096s.m177974f(modifier2, list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            C2008g c2008g = C2008g.f10113a;
                            C18518c c18518c = C18518c.f60317a;
                            int i17 = C18518c.f60318b;
                            float fM48517z5 = c18518c.m48517z5(interfaceC3048aMo12172C, i17);
                            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
                            C2008g.m mVarM7436q = c2008g.m7436q(fM48517z5, companion.m12809l());
                            InterfaceC3070c.b bVarM12808k = companion.m12808k();
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7574i(C2043r1.m7557A(companion2, c18518c.m48255S4(interfaceC3048aMo12172C, i17)), c18518c.m48151F4(interfaceC3048aMo12172C, i17)), c18518c.m48120B5(interfaceC3048aMo12172C, i17), c18518c.m48120B5(interfaceC3048aMo12172C, i17), c18518c.m48120B5(interfaceC3048aMo12172C, i17), 0.0f, 8, null);
                            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7436q, bVarM12808k, interfaceC3048aMo12172C, 48);
                            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
                            List<BookingDetailFragment.BookingBadge> listM142783b = tripBooking.getBookingDetailFragment().m142783b();
                            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7434o(c18518c.m48517z5(interfaceC3048aMo12172C, i17)), companion.m12806i(), interfaceC3048aMo12172C, 48);
                            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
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
                            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
                            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                            }
                            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                            C2038p1 c2038p1 = C2038p1.f10238a;
                            interfaceC3048aMo12172C.mo12271u(346955346);
                            if (listM142783b != null) {
                                for (BookingDetailFragment.BookingBadge bookingBadge : listM142783b) {
                                    C7810a.m32195a(new AbstractC77610d.Standard(C35325f.m105609g(bookingBadge.getEgdsStandardBadge()), EnumC77608b.f316457k), C2043r1.m7565I(C3080h.m12843a(Modifier.INSTANCE, C2329e.m8720d(C18518c.f60317a.m48407m(interfaceC3048aMo12172C, C18518c.f60318b))), InterfaceC3070c.INSTANCE.m12808k(), false, 2, null), bookingBadge.getEgdsStandardBadge().getText(), null, null, interfaceC3048aMo12172C, AbstractC77610d.Standard.f316509e, 24);
                                }
                            }
                            interfaceC3048aMo12172C.mo12262r();
                            interfaceC3048aMo12172C.mo12244l();
                            modifier2 = modifier;
                            C57084o.m177963c(modifier2, bookingDetailFragment.getProduct(), title, timePeriod, itineraryNumberText, interfaceC3048aMo12172C, i16 & 14);
                            interfaceC3048aMo12172C.mo12244l();
                            i15 = i16;
                        }
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                    InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
                    if (interfaceC53450i2Mo12181F2 != null) {
                        interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: o72.p
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return C57096s.m177973e(modifier2, list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F3 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F3 != null) {
            interfaceC53450i2Mo12181F3.mo12535a(new Function2() { // from class: o72.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C57096s.m177975g(modifier2, list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m177973e(Modifier modifier, List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m177972d(modifier, list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m177974f(Modifier modifier, List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m177972d(modifier, list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m177975g(Modifier modifier, List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m177972d(modifier, list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
