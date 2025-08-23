package com.expedia.bookings.reviews.viewmodel;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.expedia.bookings.reviews.recycler.adapter.item.ReviewsRecyclerAdapter;
import kotlin.AbstractC7552q;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: ReviewsActivityViewModel.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/reviews/viewmodel/ReviewsActivityViewModel;", "", "", "hotelId", "", "fetchHotelReviewsScreenData", "(Ljava/lang/String;)V", "activityId", "fetchLXReviewsScreenData", "Landroidx/recyclerview/widget/LinearLayoutManager;", "linearLayoutManager", "Lc53/q;", "getScrollListener", "(Landroidx/recyclerview/widget/LinearLayoutManager;)Lc53/q;", "Lcom/expedia/bookings/reviews/recycler/adapter/item/ReviewsRecyclerAdapter;", "getAdapter", "()Lcom/expedia/bookings/reviews/recycler/adapter/item/ReviewsRecyclerAdapter;", "adapter", "Lvt3/b;", "getShowLoaderObservable", "()Lvt3/b;", "showLoaderObservable", "getHideLoaderObservable", "hideLoaderObservable", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public interface ReviewsActivityViewModel {
    void fetchHotelReviewsScreenData(String hotelId);

    void fetchLXReviewsScreenData(String activityId);

    @NotNull
    ReviewsRecyclerAdapter getAdapter();

    @NotNull
    C78332b<Unit> getHideLoaderObservable();

    @NotNull
    AbstractC7552q getScrollListener(@NotNull LinearLayoutManager linearLayoutManager);

    @NotNull
    C78332b<Unit> getShowLoaderObservable();
}
