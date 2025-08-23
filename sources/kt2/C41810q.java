package kt2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import i90.SharedUIAndroid_TripItemCommentsAndVotesQuery;
import iz2.InterfaceC35841c;
import k90.TripsUIComments;
import k90.TripsUICommentsAndVotesFailureResponse;
import k90.TripsUICommentsAndVotesTabs;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lt2.C45284a0;
import org.jetbrains.annotations.NotNull;
import tt2.C74133a;
import uz2.AbstractC76863d;
import vv2.C78447g;

/* compiled from: TripsCommentsAndVotesView.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a5\u0010\t\u001a\u00020\b2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Li90/a$b;", "state", "Liz2/c;", "forceRefresh", "Lk90/o;", "fallback", "", "b", "(Ln0/d3;Liz2/c;Lk90/o;Landroidx/compose/runtime/a;II)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kt2.q */
/* loaded from: classes2.dex */
public final class C41810q {
    /* renamed from: b */
    public static final void m131664b(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<SharedUIAndroid_TripItemCommentsAndVotesQuery.Data>> state, InterfaceC35841c interfaceC35841c, @NotNull final TripsUICommentsAndVotesFailureResponse fallback, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Unit unit;
        TripsUICommentsAndVotesFailureResponse tripsUICommentsAndVotesFailureResponse;
        TripsUICommentsAndVotesFailureResponse tripsUICommentsAndVotesFailureResponse2;
        SharedUIAndroid_TripItemCommentsAndVotesQuery.TripItemCommentsAndVotes tripItemCommentsAndVotes;
        final InterfaceC35841c interfaceC35841c2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1399999819);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interfaceC35841c) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(fallback) ? 256 : 128;
        }
        int i18 = i16;
        if ((i18 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC35841c2 = interfaceC35841c;
        } else {
            InterfaceC35841c interfaceC35841c3 = i17 != 0 ? C74133a.f299580a : interfaceC35841c;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1399999819, i18, -1, "com.eg.shareduicomponents.trips.commentsAndVotes.TripsCommentsAndVotesView (TripsCommentsAndVotesView.kt:20)");
            }
            C78447g.m246320g(state, "SharedUIAndroid_TripItemCommentsAndVotesQuery", null, interfaceC3048aMo12172C, (i18 & 14) | 48, 4);
            AbstractC76863d<SharedUIAndroid_TripItemCommentsAndVotesQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(1594301722);
                C41799f.m131633e(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Error) {
                interfaceC3048aMo12172C.mo12271u(1594394164);
                AbstractC76863d<SharedUIAndroid_TripItemCommentsAndVotesQuery.Data> value2 = state.getValue();
                Intrinsics.m123813h(value2, "null cannot be cast to non-null type com.eg.shareduicore.services.EGResult.Error<com.bex.graphqlmodels.trips.tripItemCommentsAndVotes.SharedUIAndroid_TripItemCommentsAndVotesQuery.Data>");
                SharedUIAndroid_TripItemCommentsAndVotesQuery.Data data = (SharedUIAndroid_TripItemCommentsAndVotesQuery.Data) ((AbstractC76863d.Error) value2).mo240752a();
                if (data == null || (tripItemCommentsAndVotes = data.getTripItemCommentsAndVotes()) == null || (tripsUICommentsAndVotesFailureResponse2 = tripItemCommentsAndVotes.getTripsUICommentsAndVotesFailureResponse()) == null) {
                    tripsUICommentsAndVotesFailureResponse2 = fallback;
                }
                C41796c.m131625c(tripsUICommentsAndVotesFailureResponse2, interfaceC35841c3, interfaceC3048aMo12172C, i18 & 112);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Success)) {
                    interfaceC3048aMo12172C.mo12271u(328522978);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(1594715758);
                AbstractC76863d<SharedUIAndroid_TripItemCommentsAndVotesQuery.Data> value3 = state.getValue();
                Intrinsics.m123813h(value3, "null cannot be cast to non-null type com.eg.shareduicore.services.EGResult.Success<com.bex.graphqlmodels.trips.tripItemCommentsAndVotes.SharedUIAndroid_TripItemCommentsAndVotesQuery.Data>");
                SharedUIAndroid_TripItemCommentsAndVotesQuery.TripItemCommentsAndVotes tripItemCommentsAndVotes2 = ((SharedUIAndroid_TripItemCommentsAndVotesQuery.Data) ((AbstractC76863d.Success) value3).mo240752a()).getTripItemCommentsAndVotes();
                TripsUIComments tripsUIComments = tripItemCommentsAndVotes2.getTripsUIComments();
                interfaceC3048aMo12172C.mo12271u(328541394);
                Unit unit2 = null;
                if (tripsUIComments == null) {
                    unit = null;
                } else {
                    C45284a0.m143012G(tripsUIComments, interfaceC3048aMo12172C, 0);
                    unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(328540983);
                if (unit == null) {
                    TripsUICommentsAndVotesTabs tripsUICommentsAndVotesTabs = tripItemCommentsAndVotes2.getTripsUICommentsAndVotesTabs();
                    if (tripsUICommentsAndVotesTabs != null) {
                        C41808o.m131650g(tripsUICommentsAndVotesTabs, interfaceC35841c3, interfaceC3048aMo12172C, i18 & 112);
                        unit2 = Unit.f159932a;
                    }
                    unit = unit2;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(328541114);
                if (unit == null && (tripsUICommentsAndVotesFailureResponse = tripItemCommentsAndVotes2.getTripsUICommentsAndVotesFailureResponse()) != null) {
                    C41796c.m131625c(tripsUICommentsAndVotesFailureResponse, interfaceC35841c3, interfaceC3048aMo12172C, i18 & 112);
                    Unit unit3 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC35841c2 = interfaceC35841c3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kt2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41810q.m131665c(state, interfaceC35841c2, fallback, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m131665c(InterfaceC53426d3 interfaceC53426d3, InterfaceC35841c interfaceC35841c, TripsUICommentsAndVotesFailureResponse tripsUICommentsAndVotesFailureResponse, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m131664b(interfaceC53426d3, interfaceC35841c, tripsUICommentsAndVotesFailureResponse, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
