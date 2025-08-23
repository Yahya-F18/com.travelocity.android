package com.expedia.bookings.launch.pullrefresh;

import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.androidcommon.utils.LaunchDataItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PullRefreshMessageDataItem.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/launch/pullrefresh/PullRefreshMessageDataItem;", "Lcom/expedia/bookings/androidcommon/utils/LaunchDataItem;", "Lcom/expedia/bookings/launch/pullrefresh/PullRefreshMessageViewModel;", "pullRefreshMessageViewModel", "<init>", "(Lcom/expedia/bookings/launch/pullrefresh/PullRefreshMessageViewModel;)V", "component1", "()Lcom/expedia/bookings/launch/pullrefresh/PullRefreshMessageViewModel;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "viewHolder", "", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$e0;)V", "copy", "(Lcom/expedia/bookings/launch/pullrefresh/PullRefreshMessageViewModel;)Lcom/expedia/bookings/launch/pullrefresh/PullRefreshMessageDataItem;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/launch/pullrefresh/PullRefreshMessageViewModel;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PullRefreshMessageDataItem extends LaunchDataItem {
    public static final int $stable = 8;

    @NotNull
    private final PullRefreshMessageViewModel pullRefreshMessageViewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PullRefreshMessageDataItem(@NotNull PullRefreshMessageViewModel pullRefreshMessageViewModel) {
        super(LaunchDataItem.PULL_REFRESH_MESSAGE);
        Intrinsics.checkNotNullParameter(pullRefreshMessageViewModel, "pullRefreshMessageViewModel");
        this.pullRefreshMessageViewModel = pullRefreshMessageViewModel;
    }

    /* renamed from: component1, reason: from getter */
    private final PullRefreshMessageViewModel getPullRefreshMessageViewModel() {
        return this.pullRefreshMessageViewModel;
    }

    public static /* synthetic */ PullRefreshMessageDataItem copy$default(PullRefreshMessageDataItem pullRefreshMessageDataItem, PullRefreshMessageViewModel pullRefreshMessageViewModel, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            pullRefreshMessageViewModel = pullRefreshMessageDataItem.pullRefreshMessageViewModel;
        }
        return pullRefreshMessageDataItem.copy(pullRefreshMessageViewModel);
    }

    @Override // com.expedia.bookings.androidcommon.utils.LaunchDataItem
    public void bindData(@NotNull RecyclerView.AbstractC4667e0 viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder instanceof PullRefreshMessageViewHolder) {
            ((PullRefreshMessageViewHolder) viewHolder).bind(this.pullRefreshMessageViewModel);
        }
    }

    @NotNull
    public final PullRefreshMessageDataItem copy(@NotNull PullRefreshMessageViewModel pullRefreshMessageViewModel) {
        Intrinsics.checkNotNullParameter(pullRefreshMessageViewModel, "pullRefreshMessageViewModel");
        return new PullRefreshMessageDataItem(pullRefreshMessageViewModel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PullRefreshMessageDataItem) && Intrinsics.m123810e(this.pullRefreshMessageViewModel, ((PullRefreshMessageDataItem) other).pullRefreshMessageViewModel);
    }

    public int hashCode() {
        return this.pullRefreshMessageViewModel.hashCode();
    }

    @NotNull
    public String toString() {
        return "PullRefreshMessageDataItem(pullRefreshMessageViewModel=" + this.pullRefreshMessageViewModel + ")";
    }
}
