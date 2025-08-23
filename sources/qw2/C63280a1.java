package qw2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ba0.SharedUIAndroid_TripNoteQuery;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import vv2.C78447g;

/* compiled from: TripsUINotesSheetView.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lba0/a$b;", "state", "", "b", "(Ln0/d3;Landroidx/compose/runtime/a;I)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qw2.a1 */
/* loaded from: classes2.dex */
public final class C63280a1 {
    /* renamed from: b */
    public static final void m196776b(@NotNull InterfaceC53426d3<? extends AbstractC76863d<SharedUIAndroid_TripNoteQuery.Data>> state, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final InterfaceC53426d3<? extends AbstractC76863d<SharedUIAndroid_TripNoteQuery.Data>> interfaceC53426d3;
        SharedUIAndroid_TripNoteQuery.TripNote tripNote;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-439111286);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC53426d3 = state;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-439111286, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.notes.TripsUINotesSheetView (TripsUINotesSheetView.kt:13)");
            }
            interfaceC53426d3 = state;
            C78447g.m246320g(interfaceC53426d3, "SharedUIAndroid_TripNoteQuery", null, interfaceC3048aMo12172C, (i15 & 14) | 48, 4);
            AbstractC76863d<SharedUIAndroid_TripNoteQuery.Data> value = interfaceC53426d3.getValue();
            if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(341072120);
                C63328y0.m196921b(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Error) {
                interfaceC3048aMo12172C.mo12271u(341163942);
                AbstractC76863d<SharedUIAndroid_TripNoteQuery.Data> value2 = interfaceC53426d3.getValue();
                Intrinsics.m123813h(value2, "null cannot be cast to non-null type com.eg.shareduicore.services.EGResult.Error<com.bex.graphqlmodels.trips.tripItinerary.notes.SharedUIAndroid_TripNoteQuery.Data>");
                SharedUIAndroid_TripNoteQuery.Data data = (SharedUIAndroid_TripNoteQuery.Data) ((AbstractC76863d.Error) value2).mo240752a();
                C63308o0.m196864b((data == null || (tripNote = data.getTripNote()) == null) ? null : tripNote.getTripsUINoteSheetFailureResponse(), interfaceC3048aMo12172C, 0, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Success)) {
                    interfaceC3048aMo12172C.mo12271u(-404640535);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(341377625);
                AbstractC76863d<SharedUIAndroid_TripNoteQuery.Data> value3 = interfaceC53426d3.getValue();
                Intrinsics.m123813h(value3, "null cannot be cast to non-null type com.eg.shareduicore.services.EGResult.Success<com.bex.graphqlmodels.trips.tripItinerary.notes.SharedUIAndroid_TripNoteQuery.Data>");
                SharedUIAndroid_TripNoteQuery.Data data2 = (SharedUIAndroid_TripNoteQuery.Data) ((AbstractC76863d.Success) value3).mo240752a();
                if (data2.getTripNote().getTripsUINoteSheetContent() != null) {
                    interfaceC3048aMo12172C.mo12271u(341513374);
                    C63304m0.m196851z(data2.getTripNote().getTripsUINoteSheetContent(), interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else if (data2.getTripNote().getTripsUINoteSheetFailureResponse() != null) {
                    interfaceC3048aMo12172C.mo12271u(341733412);
                    C63308o0.m196864b(data2.getTripNote().getTripsUINoteSheetFailureResponse(), interfaceC3048aMo12172C, 0, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(341853010);
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qw2.z0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63280a1.m196777c(interfaceC53426d3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m196777c(InterfaceC53426d3 interfaceC53426d3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m196776b(interfaceC53426d3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
