package su2;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C66039j;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import w70.TripCustomerSupportFailureResponse;

/* compiled from: TripCustomerSupportErrorComponent.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a)\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lw70/e;", "tripCustomerSupportErrorResponse", "Lkotlin/Function0;", "", "onRefreshButtonClick", "b", "(Lw70/e;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: su2.b */
/* loaded from: classes2.dex */
public final class C69814b {
    /* renamed from: b */
    public static final void m217928b(final TripCustomerSupportFailureResponse tripCustomerSupportFailureResponse, @NotNull Function0<Unit> onRefreshButtonClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Function0<Unit> function0;
        TripCustomerSupportFailureResponse.ImpressionAnalytics impressionAnalytics;
        TripCustomerSupportFailureResponse.RefreshButton refreshButton;
        Intrinsics.checkNotNullParameter(onRefreshButtonClick, "onRefreshButtonClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1536572217);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(tripCustomerSupportFailureResponse) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onRefreshButtonClick) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function0 = onRefreshButtonClick;
        } else {
            if (i17 != 0) {
                tripCustomerSupportFailureResponse = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1536572217, i16, -1, "com.eg.shareduicomponents.trips.itemdetails.customersupport.TripCustomerSupportErrorComponent (TripCustomerSupportErrorComponent.kt:20)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            function0 = onRefreshButtonClick;
            C66039j.m207178m(tripCustomerSupportFailureResponse != null ? tripCustomerSupportFailureResponse.getText() : null, tripCustomerSupportFailureResponse != null ? tripCustomerSupportFailureResponse.getCustomerSupportAccessibility() : null, (tripCustomerSupportFailureResponse == null || (refreshButton = tripCustomerSupportFailureResponse.getRefreshButton()) == null) ? null : refreshButton.getTripsUIRefreshAction(), (tripCustomerSupportFailureResponse == null || (impressionAnalytics = tripCustomerSupportFailureResponse.getImpressionAnalytics()) == null) ? null : impressionAnalytics.getClientSideImpressionEventAnalytics(), function0, interfaceC3048aMo12172C, (i16 << 9) & 57344, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: su2.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69814b.m217929c(tripCustomerSupportFailureResponse, function0, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m217929c(TripCustomerSupportFailureResponse tripCustomerSupportFailureResponse, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m217928b(tripCustomerSupportFailureResponse, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
