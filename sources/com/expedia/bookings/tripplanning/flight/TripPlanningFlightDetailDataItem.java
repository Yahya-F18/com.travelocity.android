package com.expedia.bookings.tripplanning.flight;

import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.androidcommon.utils.LaunchDataItem;
import com.expedia.bookings.tripplanning.TripPlanningFoldersDataKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripPlanningFlightDetailDataItem.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\f¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/flight/TripPlanningFlightDetailDataItem;", "Lcom/expedia/bookings/androidcommon/utils/LaunchDataItem;", "Lcom/expedia/bookings/tripplanning/flight/TripPlanningFlightDetailViewModel;", "tripPlanningFlightDetailViewModel", "<init>", "(Lcom/expedia/bookings/tripplanning/flight/TripPlanningFlightDetailViewModel;)V", "Landroidx/recyclerview/widget/RecyclerView$e0;", "viewHolder", "", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$e0;)V", "component1", "()Lcom/expedia/bookings/tripplanning/flight/TripPlanningFlightDetailViewModel;", "copy", "(Lcom/expedia/bookings/tripplanning/flight/TripPlanningFlightDetailViewModel;)Lcom/expedia/bookings/tripplanning/flight/TripPlanningFlightDetailDataItem;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/tripplanning/flight/TripPlanningFlightDetailViewModel;", "getTripPlanningFlightDetailViewModel", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class TripPlanningFlightDetailDataItem extends LaunchDataItem {
    public static final int $stable = 8;

    @NotNull
    private final TripPlanningFlightDetailViewModel tripPlanningFlightDetailViewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TripPlanningFlightDetailDataItem(@NotNull TripPlanningFlightDetailViewModel tripPlanningFlightDetailViewModel) {
        super(TripPlanningFoldersDataKeys.FLIGHT_SEARCH_DETAIL_CARD.getKey());
        Intrinsics.checkNotNullParameter(tripPlanningFlightDetailViewModel, "tripPlanningFlightDetailViewModel");
        this.tripPlanningFlightDetailViewModel = tripPlanningFlightDetailViewModel;
    }

    public static /* synthetic */ TripPlanningFlightDetailDataItem copy$default(TripPlanningFlightDetailDataItem tripPlanningFlightDetailDataItem, TripPlanningFlightDetailViewModel tripPlanningFlightDetailViewModel, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            tripPlanningFlightDetailViewModel = tripPlanningFlightDetailDataItem.tripPlanningFlightDetailViewModel;
        }
        return tripPlanningFlightDetailDataItem.copy(tripPlanningFlightDetailViewModel);
    }

    @Override // com.expedia.bookings.androidcommon.utils.LaunchDataItem
    public void bindData(@NotNull RecyclerView.AbstractC4667e0 viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder instanceof TripPlanningFlightDetailViewHolder) {
            ((TripPlanningFlightDetailViewHolder) viewHolder).bind(this.tripPlanningFlightDetailViewModel);
        }
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final TripPlanningFlightDetailViewModel getTripPlanningFlightDetailViewModel() {
        return this.tripPlanningFlightDetailViewModel;
    }

    @NotNull
    public final TripPlanningFlightDetailDataItem copy(@NotNull TripPlanningFlightDetailViewModel tripPlanningFlightDetailViewModel) {
        Intrinsics.checkNotNullParameter(tripPlanningFlightDetailViewModel, "tripPlanningFlightDetailViewModel");
        return new TripPlanningFlightDetailDataItem(tripPlanningFlightDetailViewModel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TripPlanningFlightDetailDataItem) && Intrinsics.m123810e(this.tripPlanningFlightDetailViewModel, ((TripPlanningFlightDetailDataItem) other).tripPlanningFlightDetailViewModel);
    }

    @NotNull
    public final TripPlanningFlightDetailViewModel getTripPlanningFlightDetailViewModel() {
        return this.tripPlanningFlightDetailViewModel;
    }

    public int hashCode() {
        return this.tripPlanningFlightDetailViewModel.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripPlanningFlightDetailDataItem(tripPlanningFlightDetailViewModel=" + this.tripPlanningFlightDetailViewModel + ")";
    }
}
