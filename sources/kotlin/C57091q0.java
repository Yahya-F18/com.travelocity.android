package kotlin;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.tokens.C18518c;
import ke.Image;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lt.BookingDetailFragment;
import org.jetbrains.annotations.NotNull;
import p358jt.HelpCenterBookingViewQuery;
import p396l2.C42759h;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;

/* compiled from: HelpCenterTripBookingImageAndDetails.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Ljt/i$f;", "tripBookingData", "", "b", "(Ljt/i$f;Landroidx/compose/runtime/a;I)V", "help-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: o72.q0 */
/* loaded from: classes19.dex */
public final class C57091q0 {
    /* renamed from: b */
    public static final void m177967b(@NotNull final HelpCenterBookingViewQuery.TripBooking tripBookingData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        BookingDetailFragment.Image image;
        Image image2;
        Intrinsics.checkNotNullParameter(tripBookingData, "tripBookingData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-123898640);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripBookingData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-123898640, i15, -1, "com.eg.shareduicomponents.helpcenter.tripview.HelpCenterTripBookingImageAndDetails (HelpCenterTripBookingImageAndDetails.kt:19)");
            }
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12809l = companion.m12809l();
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2008g.e eVarM7435p = c2008g.m7435p(c18518c.m48517z5(interfaceC3048aMo12172C, i16), companion.m12808k());
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7352o = C1998d1.m7352o(companion2, 0.0f, 0.0f, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 7, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7435p, cVarM12809l, interfaceC3048aMo12172C, 48);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(-2018239436);
            BookingDetailFragment bookingDetailFragment = tripBookingData.getBookingDetailFragment();
            String strM120543g = (bookingDetailFragment == null || (image = bookingDetailFragment.getImage()) == null || (image2 = image.getImage()) == null) ? null : image2.m120543g();
            C18399a0.m45666b((strM120543g == null || strM120543g.length() == 0) ? new AbstractC62206h.Local(C18376R.drawable.image__missing__fill, false, 2, null) : new AbstractC62206h.Remote(strM120543g, false, null, false, 14, null), C2043r1.m7574i(C2043r1.m7557A(companion2, c18518c.m48508y4(interfaceC3048aMo12172C, i16)), C42759h.m134762p(c18518c.m48215N4(interfaceC3048aMo12172C, i16) * 7)), null, null, EnumC62199a.f247576m, null, EnumC62201c.f247587e, 0, false, null, null, null, null, interfaceC3048aMo12172C, 1597440, 0, 8108);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12262r();
            C57096s.m177972d(companion2, C41062e.m123518e(tripBookingData), interfaceC3048aMo12172C, 6);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o72.p0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C57091q0.m177968c(tripBookingData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m177968c(HelpCenterBookingViewQuery.TripBooking tripBooking, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m177967b(tripBooking, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
