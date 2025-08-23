package com.expedia.hotels.search.sortAndFilter;

import com.expedia.bookings.androidcommon.filters.adapter.ShoppingCompositeFilterAdapter;
import com.expedia.bookings.androidcommon.filters.utils.ShoppingFilterUtil;
import com.expedia.bookings.androidcommon.filters.viewmodel.CompositeFilterOptions;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterAnalytics;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.OptionValue;
import com.expedia.bookings.androidcommon.filters.viewmodel.SelectedOptionDetails;
import com.expedia.bookings.androidcommon.filters.viewmodel.ShoppingRangeFilterValue;
import com.expedia.bookings.androidcommon.filters.viewmodel.ShoppingSortAndFilterValue;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.reviews.tracking.IHotelTracking;
import com.expedia.hotels.search.suggestion.HotelNameSuggestionAdapterViewModel;
import com.expedia.hotels.utils.HotelSortAndFilterManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingSortAndFilters;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: HotelUniversalSortAndFilterVM.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0014\u001a\u00020\u00132\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u0019\u0010\u001c\u001a\u00020\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u0019\u0010\u001f\u001a\u00020\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ\u001d\u0010 \u001a\u00020\u00162\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\"\u0010\u001dJ\u000f\u0010#\u001a\u00020\u0016H\u0016¢\u0006\u0004\b#\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010&R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010'R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010(R(\u0010,\u001a\u0010\u0012\f\u0012\n +*\u0004\u0018\u00010*0*0)8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R4\u00101\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u000200 +*\n\u0012\u0004\u0012\u000200\u0018\u00010\u000e0\u000e0)8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u0010-\u001a\u0004\b2\u0010/R\"\u00104\u001a\u0002038\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006:"}, m122960d2 = {"Lcom/expedia/hotels/search/sortAndFilter/HotelUniversalSortAndFilterVM;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterViewModel;", "Lcom/expedia/bookings/androidcommon/filters/adapter/ShoppingCompositeFilterAdapter;", "adapter", "Lcom/expedia/hotels/utils/HotelSortAndFilterManager;", "sortAndFilterManager", "Lcom/expedia/hotels/search/suggestion/HotelNameSuggestionAdapterViewModel;", "hotelNameSuggestionAdapterViewModel", "Lcom/expedia/hotels/reviews/tracking/IHotelTracking;", "hotelTracking", "Lcom/expedia/hotels/search/sortAndFilter/HotelSearchHandler;", "hotelSearchHandler", "<init>", "(Lcom/expedia/bookings/androidcommon/filters/adapter/ShoppingCompositeFilterAdapter;Lcom/expedia/hotels/utils/HotelSortAndFilterManager;Lcom/expedia/hotels/search/suggestion/HotelNameSuggestionAdapterViewModel;Lcom/expedia/hotels/reviews/tracking/IHotelTracking;Lcom/expedia/hotels/search/sortAndFilter/HotelSearchHandler;)V", "", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/ShoppingSortAndFilterValue;", UrlParamsAndKeys.optionsParam, "Lcom/expedia/bookings/androidcommon/filters/viewmodel/ShoppingRangeFilterValue;", "rangeOptions", "", "shouldMakeNewCall", "(Ljava/util/List;Ljava/util/List;)Z", "", "initializeFilters", "()V", "trackFilterPageLoad", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAnalytics;", "analytics", "trackFilterClearButtonClick", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAnalytics;)V", "trackFilterCancelButtonClick", "trackFilterApplyButtonClick", "trackOnFiltersApplied", "(Ljava/util/List;)V", "trackFiltersStateChange", "destroy", "Lcom/expedia/bookings/androidcommon/filters/adapter/ShoppingCompositeFilterAdapter;", "Lcom/expedia/hotels/utils/HotelSortAndFilterManager;", "Lcom/expedia/hotels/search/suggestion/HotelNameSuggestionAdapterViewModel;", "Lcom/expedia/hotels/reviews/tracking/IHotelTracking;", "Lcom/expedia/hotels/search/sortAndFilter/HotelSearchHandler;", "Lvt3/b;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/CompositeFilterOptions;", "kotlin.jvm.PlatformType", "compositeFilterOptions", "Lvt3/b;", "getCompositeFilterOptions", "()Lvt3/b;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/SelectedOptionDetails;", "filtersApplied", "getFiltersApplied", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "setCompositeDisposable", "(Lxs3/b;)V", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelUniversalSortAndFilterVM implements FilterViewModel {
    public static final int $stable = 8;

    @NotNull
    private final ShoppingCompositeFilterAdapter adapter;
    public C83961b compositeDisposable;

    @NotNull
    private final C78332b<CompositeFilterOptions> compositeFilterOptions;

    @NotNull
    private final C78332b<List<SelectedOptionDetails>> filtersApplied;

    @NotNull
    private final HotelNameSuggestionAdapterViewModel hotelNameSuggestionAdapterViewModel;

    @NotNull
    private final HotelSearchHandler hotelSearchHandler;

    @NotNull
    private final IHotelTracking hotelTracking;

    @NotNull
    private final HotelSortAndFilterManager sortAndFilterManager;

    public HotelUniversalSortAndFilterVM(@NotNull ShoppingCompositeFilterAdapter adapter, @NotNull HotelSortAndFilterManager sortAndFilterManager, @NotNull HotelNameSuggestionAdapterViewModel hotelNameSuggestionAdapterViewModel, @NotNull IHotelTracking hotelTracking, @NotNull HotelSearchHandler hotelSearchHandler) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(sortAndFilterManager, "sortAndFilterManager");
        Intrinsics.checkNotNullParameter(hotelNameSuggestionAdapterViewModel, "hotelNameSuggestionAdapterViewModel");
        Intrinsics.checkNotNullParameter(hotelTracking, "hotelTracking");
        Intrinsics.checkNotNullParameter(hotelSearchHandler, "hotelSearchHandler");
        this.adapter = adapter;
        this.sortAndFilterManager = sortAndFilterManager;
        this.hotelNameSuggestionAdapterViewModel = hotelNameSuggestionAdapterViewModel;
        this.hotelTracking = hotelTracking;
        this.hotelSearchHandler = hotelSearchHandler;
        C78332b<CompositeFilterOptions> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.compositeFilterOptions = c78332bM246056c;
        C78332b<List<SelectedOptionDetails>> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.filtersApplied = c78332bM246056c2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldMakeNewCall(List<ShoppingSortAndFilterValue> options, List<ShoppingRangeFilterValue> rangeOptions) {
        ShoppingSortAndFilters sortAndFilter = this.sortAndFilterManager.sortAndFilterData().getSortAndFilter();
        ShoppingFilterUtil shoppingFilterUtil = ShoppingFilterUtil.INSTANCE;
        if (shoppingFilterUtil.areNewSortAndFiltersApplied(options, shoppingFilterUtil.getAppliedSortAndFiltersFromResponse(sortAndFilter))) {
            return true;
        }
        ShoppingRangeFilterValue shoppingRangeFilterValue = (ShoppingRangeFilterValue) CollectionsKt.firstOrNull(rangeOptions);
        return shoppingFilterUtil.areNewRangeFiltersApplied(shoppingRangeFilterValue != null ? shoppingRangeFilterValue.getOption() : null, sortAndFilter);
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel
    public void destroy() {
        if (this.compositeDisposable != null) {
            getCompositeDisposable().dispose();
        }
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
        ShoppingSortAndFilters universalSortAndFilterData = this.hotelSearchHandler.getUniversalSortAndFilterData();
        if (universalSortAndFilterData != null) {
            getCompositeFilterOptions().onNext(this.adapter.adapt(universalSortAndFilterData));
        }
        this.hotelNameSuggestionAdapterViewModel.setRegionId(this.sortAndFilterManager.sortAndFilterData().getRegionId());
        InterfaceC83962c interfaceC83962cSubscribe = getFiltersApplied().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.search.sortAndFilter.HotelUniversalSortAndFilterVM.initializeFilters.1
            @Override // zs3.InterfaceC88517g
            public final void accept(List<SelectedOptionDetails> list) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                Intrinsics.m123812g(list);
                for (SelectedOptionDetails selectedOptionDetails : list) {
                    OptionValue value = selectedOptionDetails.getValue();
                    if (value instanceof ShoppingSortAndFilterValue) {
                        OptionValue value2 = selectedOptionDetails.getValue();
                        Intrinsics.m123813h(value2, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.filters.viewmodel.ShoppingSortAndFilterValue");
                        arrayList.add((ShoppingSortAndFilterValue) value2);
                    } else if (value instanceof ShoppingRangeFilterValue) {
                        OptionValue value3 = selectedOptionDetails.getValue();
                        Intrinsics.m123813h(value3, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.filters.viewmodel.ShoppingRangeFilterValue");
                        arrayList2.add((ShoppingRangeFilterValue) value3);
                    }
                }
                ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = HotelUniversalSortAndFilterVM.this.hotelSearchHandler.getShoppingSearchCriteriaInput(arrayList, arrayList2);
                if (HotelUniversalSortAndFilterVM.this.shouldMakeNewCall(arrayList, arrayList2)) {
                    HotelUniversalSortAndFilterVM.this.sortAndFilterManager.getUniversalFiltersAppliedSubject().onNext(shoppingSearchCriteriaInput);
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
        if (analytics != null) {
            IHotelTracking.DefaultImpls.trackLink$default(this.hotelTracking, analytics.getReferrerId(), analytics.getLinkName(), null, 4, null);
        }
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel
    public void trackFilterCancelButtonClick(FilterAnalytics analytics) {
        if (analytics != null) {
            IHotelTracking.DefaultImpls.trackLink$default(this.hotelTracking, analytics.getReferrerId(), analytics.getLinkName(), null, 4, null);
        }
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel
    public void trackFilterClearButtonClick(FilterAnalytics analytics) {
        if (analytics != null) {
            IHotelTracking.DefaultImpls.trackLink$default(this.hotelTracking, analytics.getReferrerId(), analytics.getLinkName(), null, 4, null);
        }
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel
    public void trackFilterPageLoad() {
        this.hotelTracking.trackHotelFilter();
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel
    public void trackFiltersStateChange(@NotNull FilterAnalytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        IHotelTracking.DefaultImpls.trackLink$default(this.hotelTracking, analytics.getReferrerId(), analytics.getLinkName(), null, 4, null);
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel
    public void trackOnFiltersApplied(@NotNull List<FilterAnalytics> analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
    }
}
