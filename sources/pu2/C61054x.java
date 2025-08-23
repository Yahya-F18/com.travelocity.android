package pu2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53512x1;
import kotlin.C66039j;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import m70.TripsUIBookingSummaryFailureResponse;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsBookingSummaryErrorComponent.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a)\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lm70/a0;", "tripsUIBookingSummaryFailureResponse", "Lkotlin/Function0;", "", "onRefreshButtonClick", "b", "(Lm70/a0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pu2.x */
/* loaded from: classes2.dex */
public final class C61054x {
    /* renamed from: b */
    public static final void m190709b(final TripsUIBookingSummaryFailureResponse tripsUIBookingSummaryFailureResponse, @NotNull Function0<Unit> onRefreshButtonClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Function0<Unit> function0;
        TripsUIBookingSummaryFailureResponse.ImpressionAnalytics impressionAnalytics;
        TripsUIBookingSummaryFailureResponse.RefreshButton refreshButton;
        Intrinsics.checkNotNullParameter(onRefreshButtonClick, "onRefreshButtonClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1474088570);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(tripsUIBookingSummaryFailureResponse) ? 4 : 2) | i14;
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
                tripsUIBookingSummaryFailureResponse = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1474088570, i16, -1, "com.eg.shareduicomponents.trips.itemdetails.bookingsummary.TripsBookingSummaryErrorComponent (TripsBookingSummaryErrorComponent.kt:19)");
            }
            function0 = onRefreshButtonClick;
            C66039j.m207178m(tripsUIBookingSummaryFailureResponse != null ? tripsUIBookingSummaryFailureResponse.getText() : null, tripsUIBookingSummaryFailureResponse != null ? tripsUIBookingSummaryFailureResponse.getAccessibility() : null, (tripsUIBookingSummaryFailureResponse == null || (refreshButton = tripsUIBookingSummaryFailureResponse.getRefreshButton()) == null) ? null : refreshButton.getTripsUIRefreshAction(), (tripsUIBookingSummaryFailureResponse == null || (impressionAnalytics = tripsUIBookingSummaryFailureResponse.getImpressionAnalytics()) == null) ? null : impressionAnalytics.getClientSideImpressionEventAnalytics(), function0, interfaceC3048aMo12172C, (i16 << 9) & 57344, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pu2.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61054x.m190710c(tripsUIBookingSummaryFailureResponse, function0, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m190710c(TripsUIBookingSummaryFailureResponse tripsUIBookingSummaryFailureResponse, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m190709b(tripsUIBookingSummaryFailureResponse, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
