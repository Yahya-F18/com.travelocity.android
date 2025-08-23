package com.expedia.bookings.tripplanning.searchcard;

import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.androidcommon.utils.LaunchDataItem;
import com.expedia.bookings.shared.data.SearchCardId;
import com.expedia.bookings.tripplanning.TripPlanningFoldersDataKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripPlanningSearchCardDataItem.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J$\u0010\u0011\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000eJ\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u0010¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/searchcard/TripPlanningSearchCardDataItem;", "Lcom/expedia/bookings/androidcommon/utils/LaunchDataItem;", "", "id", "Lcom/expedia/bookings/tripplanning/searchcard/TripPlanningSearchCardViewModel;", "viewModel", "<init>", "(ILcom/expedia/bookings/tripplanning/searchcard/TripPlanningSearchCardViewModel;)V", "Landroidx/recyclerview/widget/RecyclerView$e0;", "viewHolder", "", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$e0;)V", "component1", "()I", "component2", "()Lcom/expedia/bookings/tripplanning/searchcard/TripPlanningSearchCardViewModel;", "copy", "(ILcom/expedia/bookings/tripplanning/searchcard/TripPlanningSearchCardViewModel;)Lcom/expedia/bookings/tripplanning/searchcard/TripPlanningSearchCardDataItem;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getId", "Lcom/expedia/bookings/tripplanning/searchcard/TripPlanningSearchCardViewModel;", "getViewModel", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class TripPlanningSearchCardDataItem extends LaunchDataItem {
    public static final int $stable = 8;
    private final int id;

    @NotNull
    private final TripPlanningSearchCardViewModel viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TripPlanningSearchCardDataItem(@SearchCardId int i14, @NotNull TripPlanningSearchCardViewModel viewModel) {
        super(TripPlanningFoldersDataKeys.SEARCH_CARD.getKey());
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.id = i14;
        this.viewModel = viewModel;
    }

    public static /* synthetic */ TripPlanningSearchCardDataItem copy$default(TripPlanningSearchCardDataItem tripPlanningSearchCardDataItem, int i14, TripPlanningSearchCardViewModel tripPlanningSearchCardViewModel, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = tripPlanningSearchCardDataItem.id;
        }
        if ((i15 & 2) != 0) {
            tripPlanningSearchCardViewModel = tripPlanningSearchCardDataItem.viewModel;
        }
        return tripPlanningSearchCardDataItem.copy(i14, tripPlanningSearchCardViewModel);
    }

    @Override // com.expedia.bookings.androidcommon.utils.LaunchDataItem
    public void bindData(@NotNull RecyclerView.AbstractC4667e0 viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder instanceof TripPlanningSearchCardViewHolder) {
            ((TripPlanningSearchCardViewHolder) viewHolder).bind(this.viewModel);
        }
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final TripPlanningSearchCardViewModel getViewModel() {
        return this.viewModel;
    }

    @NotNull
    public final TripPlanningSearchCardDataItem copy(@SearchCardId int id4, @NotNull TripPlanningSearchCardViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return new TripPlanningSearchCardDataItem(id4, viewModel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripPlanningSearchCardDataItem)) {
            return false;
        }
        TripPlanningSearchCardDataItem tripPlanningSearchCardDataItem = (TripPlanningSearchCardDataItem) other;
        return this.id == tripPlanningSearchCardDataItem.id && Intrinsics.m123810e(this.viewModel, tripPlanningSearchCardDataItem.viewModel);
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final TripPlanningSearchCardViewModel getViewModel() {
        return this.viewModel;
    }

    public int hashCode() {
        return (Integer.hashCode(this.id) * 31) + this.viewModel.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripPlanningSearchCardDataItem(id=" + this.id + ", viewModel=" + this.viewModel + ")";
    }
}
