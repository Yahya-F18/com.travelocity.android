package com.expedia.bookings.sdui;

import aw3.C5608k;
import com.expedia.bookings.data.sdui.trips.SDUITripsPrefetchOperation;
import com.expedia.bookings.data.sdui.trips.SDUITripsPrefetchTripItemDetails;
import com.expedia.bookings.data.sdui.trips.SDUITripsPrefetchTripOverview;
import com.expedia.bookings.sdui.repo.SDUITripsViewRepo;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsPrefetchItem.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsPrefetchItemImpl;", "Lcom/expedia/bookings/sdui/TripsPrefetchItem;", "tripsViewRepo", "Lcom/expedia/bookings/sdui/repo/SDUITripsViewRepo;", "<init>", "(Lcom/expedia/bookings/sdui/repo/SDUITripsViewRepo;)V", "prefetch", "", "item", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsPrefetchOperation;", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsPrefetchOperation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsPrefetchItemImpl implements TripsPrefetchItem {
    public static final int $stable = 8;

    @NotNull
    private final SDUITripsViewRepo tripsViewRepo;

    public TripsPrefetchItemImpl(@NotNull SDUITripsViewRepo tripsViewRepo) {
        Intrinsics.checkNotNullParameter(tripsViewRepo, "tripsViewRepo");
        this.tripsViewRepo = tripsViewRepo;
    }

    @Override // com.expedia.bookings.sdui.TripsPrefetchItem
    public Object prefetch(@NotNull SDUITripsPrefetchOperation sDUITripsPrefetchOperation, @NotNull Continuation<? super Unit> continuation) {
        if (sDUITripsPrefetchOperation instanceof SDUITripsPrefetchTripOverview) {
            SDUITripsPrefetchTripOverview sDUITripsPrefetchTripOverview = (SDUITripsPrefetchTripOverview) sDUITripsPrefetchOperation;
            Object objM25694j = C5608k.m25694j(this.tripsViewRepo.tripOverview(sDUITripsPrefetchTripOverview.getOverview().getTripViewId(), sDUITripsPrefetchTripOverview.getOverview().getInviteId(), sDUITripsPrefetchTripOverview.getOverview().getSegments()), continuation);
            return objM25694j == C23268a.m68194g() ? objM25694j : Unit.f159932a;
        }
        if (!(sDUITripsPrefetchOperation instanceof SDUITripsPrefetchTripItemDetails)) {
            throw new NoWhenBranchMatchedException();
        }
        SDUITripsPrefetchTripItemDetails sDUITripsPrefetchTripItemDetails = (SDUITripsPrefetchTripItemDetails) sDUITripsPrefetchOperation;
        Object objM25694j2 = C5608k.m25694j(this.tripsViewRepo.tripDetails(sDUITripsPrefetchTripItemDetails.getItem().getViewId(), sDUITripsPrefetchTripItemDetails.getItem().getItemId(), sDUITripsPrefetchTripItemDetails.getItem().getSegments()), continuation);
        return objM25694j2 == C23268a.m68194g() ? objM25694j2 : Unit.f159932a;
    }
}
