package com.expedia.bookings.reviews.dagger.modules;

import com.expedia.bookings.androidcommon.filters.adapter.CompositeFilterAdapter;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterSearchSuggestionViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.NoOpFilterSearchSuggestionViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.NoOpSortAndFilterSharedUIViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel;
import com.expedia.bookings.data.hotels.SortAndFilter;
import com.expedia.bookings.reviews.dagger.scopes.ReviewsScope;
import com.expedia.bookings.reviews.recycler.adapter.ReviewRowViewModel;
import com.expedia.bookings.reviews.recycler.adapter.ReviewsHeaderViewModel;
import com.expedia.bookings.reviews.recycler.adapter.item.ReviewsFactory;
import com.expedia.bookings.reviews.recycler.adapter.item.ReviewsRecyclerAdapter;
import com.expedia.bookings.reviews.recycler.adapter.item.filter.ReviewsCompositeFilterAdapter;
import com.expedia.bookings.reviews.recycler.adapter.item.filter.ReviewsFilterMapper;
import com.expedia.bookings.reviews.recycler.adapter.item.filter.ReviewsFilterMapperImpl;
import com.expedia.bookings.reviews.recycler.adapter.item.filter.ReviewsFilterViewModel;
import com.expedia.bookings.utils.inflater.EGLayoutInflater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewsModule.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J \u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\b\u0010\u0013\u001a\u00020\u0014H\u0007J\b\u0010\u0015\u001a\u00020\u0016H\u0007J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0007J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u0019\u001a\u00020\u001eH\u0007¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/reviews/dagger/modules/ReviewsModule;", "", "<init>", "()V", "provideReviewAdapter", "Lcom/expedia/bookings/reviews/recycler/adapter/item/ReviewsRecyclerAdapter;", "factory", "Lcom/expedia/bookings/reviews/recycler/adapter/item/ReviewsFactory;", "provideReviewFactory", "inflaterSource", "Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;", "reviewRowViewModel", "Lcom/expedia/bookings/reviews/recycler/adapter/ReviewRowViewModel;", "headerViewModel", "Lcom/expedia/bookings/reviews/recycler/adapter/ReviewsHeaderViewModel;", "provideReviewsFilterViewModel", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterViewModel;", "lxFilterViewModel", "Lcom/expedia/bookings/reviews/recycler/adapter/item/filter/ReviewsFilterViewModel;", "provideFilterSearchSuggestionViewModel", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterSearchSuggestionViewModel;", "provideSortAndFilterSharedUIViewModel", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterSharedUIViewModel;", "provideReviewsFilterMapper", "Lcom/expedia/bookings/reviews/recycler/adapter/item/filter/ReviewsFilterMapper;", "lxFilterAdapter", "Lcom/expedia/bookings/reviews/recycler/adapter/item/filter/ReviewsFilterMapperImpl;", "provideReviewsFilterAdapter", "Lcom/expedia/bookings/androidcommon/filters/adapter/CompositeFilterAdapter;", "Lcom/expedia/bookings/data/hotels/SortAndFilter;", "Lcom/expedia/bookings/reviews/recycler/adapter/item/filter/ReviewsCompositeFilterAdapter;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final class ReviewsModule {
    public static final int $stable = 0;

    @ReviewsScope
    @NotNull
    public final FilterSearchSuggestionViewModel provideFilterSearchSuggestionViewModel() {
        return new NoOpFilterSearchSuggestionViewModel();
    }

    @ReviewsScope
    @NotNull
    public final ReviewsRecyclerAdapter provideReviewAdapter(@NotNull ReviewsFactory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return new ReviewsRecyclerAdapter(factory);
    }

    @ReviewsScope
    @NotNull
    public final ReviewsFactory provideReviewFactory(@NotNull EGLayoutInflater inflaterSource, @NotNull ReviewRowViewModel reviewRowViewModel, @NotNull ReviewsHeaderViewModel headerViewModel) {
        Intrinsics.checkNotNullParameter(inflaterSource, "inflaterSource");
        Intrinsics.checkNotNullParameter(reviewRowViewModel, "reviewRowViewModel");
        Intrinsics.checkNotNullParameter(headerViewModel, "headerViewModel");
        return new ReviewsFactory(inflaterSource, reviewRowViewModel, headerViewModel);
    }

    @ReviewsScope
    @NotNull
    public final CompositeFilterAdapter<SortAndFilter> provideReviewsFilterAdapter(@NotNull ReviewsCompositeFilterAdapter lxFilterAdapter) {
        Intrinsics.checkNotNullParameter(lxFilterAdapter, "lxFilterAdapter");
        return lxFilterAdapter;
    }

    @ReviewsScope
    @NotNull
    public final ReviewsFilterMapper provideReviewsFilterMapper(@NotNull ReviewsFilterMapperImpl lxFilterAdapter) {
        Intrinsics.checkNotNullParameter(lxFilterAdapter, "lxFilterAdapter");
        return lxFilterAdapter;
    }

    @ReviewsScope
    @NotNull
    public final FilterViewModel provideReviewsFilterViewModel(@NotNull ReviewsFilterViewModel lxFilterViewModel) {
        Intrinsics.checkNotNullParameter(lxFilterViewModel, "lxFilterViewModel");
        return lxFilterViewModel;
    }

    @ReviewsScope
    @NotNull
    public final SortAndFilterSharedUIViewModel provideSortAndFilterSharedUIViewModel() {
        return new NoOpSortAndFilterSharedUIViewModel();
    }
}
