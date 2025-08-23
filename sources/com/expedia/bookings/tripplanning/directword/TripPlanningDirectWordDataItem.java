package com.expedia.bookings.tripplanning.directword;

import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.androidcommon.utils.LaunchDataItem;
import com.expedia.bookings.tripplanning.TripPlanningFoldersDataKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripPlanningDirectWordDataItem.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/directword/TripPlanningDirectWordDataItem;", "Lcom/expedia/bookings/androidcommon/utils/LaunchDataItem;", "Lcom/expedia/bookings/tripplanning/directword/TripPlanningDirectWordViewModel;", "viewModel", "<init>", "(Lcom/expedia/bookings/tripplanning/directword/TripPlanningDirectWordViewModel;)V", "Landroidx/recyclerview/widget/RecyclerView$e0;", "viewHolder", "", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$e0;)V", "Lcom/expedia/bookings/tripplanning/directword/TripPlanningDirectWordViewModel;", "getViewModel", "()Lcom/expedia/bookings/tripplanning/directword/TripPlanningDirectWordViewModel;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TripPlanningDirectWordDataItem extends LaunchDataItem {
    public static final int $stable = 8;

    @NotNull
    private final TripPlanningDirectWordViewModel viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TripPlanningDirectWordDataItem(@NotNull TripPlanningDirectWordViewModel viewModel) {
        super(TripPlanningFoldersDataKeys.DIRECT_WORD.getKey());
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
    }

    @Override // com.expedia.bookings.androidcommon.utils.LaunchDataItem
    public void bindData(@NotNull RecyclerView.AbstractC4667e0 viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder instanceof TripPlanningDirectWordViewHolder) {
            ((TripPlanningDirectWordViewHolder) viewHolder).bind(this.viewModel);
        }
    }

    @NotNull
    public final TripPlanningDirectWordViewModel getViewModel() {
        return this.viewModel;
    }
}
