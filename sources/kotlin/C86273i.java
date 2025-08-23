package kotlin;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bb0.SharedUIAndroid_ScheduleItineraryItemQuery;
import com.p063eg.shareduicomponents.trips.C9483R;
import db0.TripsUIScheduleItemContent;
import db0.TripsUIScheduleItemEmptyStateResponse;
import db0.TripsUIScheduleItemErrorStateResponse;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import uz2.AbstractC76863d;

/* compiled from: ScheduleItineraryItem.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lbb0/a$b;", "state", "", "b", "(Ln0/d3;Landroidx/compose/runtime/a;I)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yw2.i */
/* loaded from: classes2.dex */
public final class C86273i {
    /* renamed from: b */
    public static final void m270792b(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<SharedUIAndroid_ScheduleItineraryItemQuery.Data>> state, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1421631312);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1421631312, i15, -1, "com.eg.shareduicomponents.trips.tripScheduling.ScheduleItineraryItem (ScheduleItineraryItem.kt:14)");
            }
            AbstractC76863d<SharedUIAndroid_ScheduleItineraryItemQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(1225443901);
                C86300r.m270886j(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(1225548433);
                AbstractC76863d.Success success = (AbstractC76863d.Success) value;
                TripsUIScheduleItemContent tripsUIScheduleItemContent = ((SharedUIAndroid_ScheduleItineraryItemQuery.Data) success.mo240752a()).getTripScheduleItem().getScheduleItineraryItem().getTripsUITripScheduleItemResponse().getTripsUIScheduleItemContent();
                interfaceC3048aMo12172C.mo12271u(732274332);
                if (tripsUIScheduleItemContent != null) {
                    C86269g1.m270776p(tripsUIScheduleItemContent, interfaceC3048aMo12172C, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                TripsUIScheduleItemEmptyStateResponse tripsUIScheduleItemEmptyStateResponse = ((SharedUIAndroid_ScheduleItineraryItemQuery.Data) success.mo240752a()).getTripScheduleItem().getScheduleItineraryItem().getTripsUITripScheduleItemResponse().getTripsUIScheduleItemEmptyStateResponse();
                interfaceC3048aMo12172C.mo12271u(732281529);
                if (tripsUIScheduleItemEmptyStateResponse != null) {
                    C86300r.m270882f(tripsUIScheduleItemEmptyStateResponse, interfaceC3048aMo12172C, 0);
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                TripsUIScheduleItemErrorStateResponse tripsUIScheduleItemErrorStateResponse = ((SharedUIAndroid_ScheduleItineraryItemQuery.Data) success.mo240752a()).getTripScheduleItem().getScheduleItineraryItem().getTripsUITripScheduleItemResponse().getTripsUIScheduleItemErrorStateResponse();
                if (tripsUIScheduleItemErrorStateResponse != null) {
                    C86300r.m270888l(tripsUIScheduleItemErrorStateResponse.getPrimary(), interfaceC3048aMo12172C, 0);
                    Unit unit3 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Error)) {
                    interfaceC3048aMo12172C.mo12271u(732266116);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(1226291286);
                C86300r.m270888l(C71330i.m223057b(C9483R.string.error_message_try_again, interfaceC3048aMo12172C, 0), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yw2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86273i.m270793c(state, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m270793c(InterfaceC53426d3 interfaceC53426d3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m270792b(interfaceC53426d3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
