package com.expedia.bookings.reviews.recycler.adapter.item.filter;

import android.annotation.SuppressLint;
import androidx.view.AbstractC4086d1;
import com.expedia.bookings.androidcommon.filters.adapter.CompositeFilterAdapter;
import com.expedia.bookings.androidcommon.filters.viewmodel.CompositeFilterOptions;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterAnalytics;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.OptionValue;
import com.expedia.bookings.androidcommon.filters.viewmodel.SelectedOptionDetails;
import com.expedia.bookings.data.hotels.SortAndFilter;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.reviews.tracking.ReviewsTracking;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: ReviewsFilterViewModel.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0019\u0010\u0013\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0014J\u001d\u0010\u0019\u001a\u00020\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001cR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001dR(\u0010!\u001a\u0010\u0012\f\u0012\n  *\u0004\u0018\u00010\u001f0\u001f0\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R4\u0010&\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020%  *\n\u0012\u0004\u0012\u00020%\u0018\u00010\u00180\u00180\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b'\u0010$R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u0006/"}, m122960d2 = {"Lcom/expedia/bookings/reviews/recycler/adapter/item/filter/ReviewsFilterViewModel;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/androidcommon/filters/adapter/CompositeFilterAdapter;", "Lcom/expedia/bookings/data/hotels/SortAndFilter;", "adapter", "Lcom/expedia/bookings/reviews/recycler/adapter/item/filter/ReviewsFilterMapper;", "reviewsFilterMapper", "Lcom/expedia/bookings/reviews/tracking/ReviewsTracking;", "reviewsTracking", "<init>", "(Lcom/expedia/bookings/androidcommon/filters/adapter/CompositeFilterAdapter;Lcom/expedia/bookings/reviews/recycler/adapter/item/filter/ReviewsFilterMapper;Lcom/expedia/bookings/reviews/tracking/ReviewsTracking;)V", "", "initializeFilters", "()V", "destroy", "trackFilterPageLoad", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAnalytics;", "analytics", "trackFilterClearButtonClick", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAnalytics;)V", "trackFilterCancelButtonClick", "trackFilterApplyButtonClick", "trackFiltersStateChange", "", "trackOnFiltersApplied", "(Ljava/util/List;)V", "Lcom/expedia/bookings/androidcommon/filters/adapter/CompositeFilterAdapter;", "Lcom/expedia/bookings/reviews/recycler/adapter/item/filter/ReviewsFilterMapper;", "Lcom/expedia/bookings/reviews/tracking/ReviewsTracking;", "Lvt3/b;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/CompositeFilterOptions;", "kotlin.jvm.PlatformType", "compositeFilterOptions", "Lvt3/b;", "getCompositeFilterOptions", "()Lvt3/b;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/SelectedOptionDetails;", "filtersApplied", "getFiltersApplied", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "setCompositeDisposable", "(Lxs3/b;)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SuppressLint({"LintError"})
/* loaded from: classes2.dex */
public final class ReviewsFilterViewModel extends AbstractC4086d1 implements FilterViewModel {
    public static final int $stable = 8;

    @NotNull
    private final CompositeFilterAdapter<SortAndFilter> adapter;
    public C83961b compositeDisposable;

    @NotNull
    private final C78332b<CompositeFilterOptions> compositeFilterOptions;

    @NotNull
    private final C78332b<List<SelectedOptionDetails>> filtersApplied;

    @NotNull
    private final ReviewsFilterMapper reviewsFilterMapper;

    @NotNull
    private final ReviewsTracking reviewsTracking;

    public ReviewsFilterViewModel(@NotNull CompositeFilterAdapter<SortAndFilter> adapter, @NotNull ReviewsFilterMapper reviewsFilterMapper, @NotNull ReviewsTracking reviewsTracking) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(reviewsFilterMapper, "reviewsFilterMapper");
        Intrinsics.checkNotNullParameter(reviewsTracking, "reviewsTracking");
        this.adapter = adapter;
        this.reviewsFilterMapper = reviewsFilterMapper;
        this.reviewsTracking = reviewsTracking;
        C78332b<CompositeFilterOptions> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.compositeFilterOptions = c78332bM246056c;
        C78332b<List<SelectedOptionDetails>> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.filtersApplied = c78332bM246056c2;
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel
    public void destroy() {
        getCompositeDisposable().dispose();
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        C83961b c83961b = this.compositeDisposable;
        if (c83961b != null) {
            return c83961b;
        }
        Intrinsics.m123828w("compositeDisposable");
        return null;
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel
    @NotNull
    public C78332b<CompositeFilterOptions> getCompositeFilterOptions() {
        return this.compositeFilterOptions;
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel
    @NotNull
    public C78332b<List<SelectedOptionDetails>> getFiltersApplied() {
        return this.filtersApplied;
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel
    public void initializeFilters() {
        setCompositeDisposable(new C83961b());
        SortAndFilter response = this.reviewsFilterMapper.getResponse();
        if (response != null) {
            getCompositeFilterOptions().onNext(this.adapter.adapt(response));
        }
        InterfaceC83962c interfaceC83962cSubscribe = getFiltersApplied().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.reviews.recycler.adapter.item.filter.ReviewsFilterViewModel.initializeFilters.2
            @Override // zs3.InterfaceC88517g
            public final void accept(List<SelectedOptionDetails> list) {
                Intrinsics.m123812g(list);
                List<SelectedOptionDetails> list2 = list;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    OptionValue value = ((SelectedOptionDetails) it.next()).getValue();
                    Intrinsics.m123813h(value, "null cannot be cast to non-null type com.expedia.bookings.reviews.recycler.adapter.item.filter.ReviewOptionValue");
                    arrayList.add(((ReviewOptionValue) value).getValue());
                }
                ReviewsFilterViewModel.this.reviewsFilterMapper.setNewFiltersApplied(arrayList);
                if (ReviewsFilterViewModel.this.reviewsFilterMapper.areNewFiltersApplied()) {
                    ReviewsFilterViewModel.this.reviewsFilterMapper.getMakeFiltersCall().onNext(ReviewsFilterViewModel.this.reviewsFilterMapper.getNewFiltersApplied());
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
    }

    public final void setCompositeDisposable(@NotNull C83961b c83961b) {
        Intrinsics.checkNotNullParameter(c83961b, "<set-?>");
        this.compositeDisposable = c83961b;
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel
    public void trackFilterApplyButtonClick(FilterAnalytics analytics) {
        SortAndFilter response = this.reviewsFilterMapper.getResponse();
        if (response != null) {
            this.reviewsTracking.trackFilterApplyButtonClick(response.getName());
        }
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel
    public void trackFilterCancelButtonClick(FilterAnalytics analytics) {
        SortAndFilter response = this.reviewsFilterMapper.getResponse();
        if (response != null) {
            this.reviewsTracking.trackFilterCancelButtonClick(response.getName());
        }
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel
    public void trackFilterClearButtonClick(FilterAnalytics analytics) {
        SortAndFilter response = this.reviewsFilterMapper.getResponse();
        if (response != null) {
            this.reviewsTracking.trackFilterClearButtonClick(response.getName());
        }
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel
    public void trackFilterPageLoad() {
        SortAndFilter response = this.reviewsFilterMapper.getResponse();
        if (response != null) {
            this.reviewsTracking.trackFilterSelectClick(response.getName());
        }
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel
    public void trackFiltersStateChange(@NotNull FilterAnalytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel
    public void trackOnFiltersApplied(@NotNull List<FilterAnalytics> analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
    }
}
