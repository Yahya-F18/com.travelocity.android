package com.expedia.hotels.search.sortAndFilter.sharedui;

import br2.InterfaceC6925j;
import com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel;
import com.expedia.bookings.androidcommon.navigation.NavigationSource;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.extensions.HotelGraphQLSearchExtensionsKt;
import com.expedia.bookings.extensions.HotelSearchParamsGraphQLExtensionsKt;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.reviews.tracking.IHotelTracking;
import com.expedia.hotels.search.sortAndFilter.HotelSearchHandler;
import com.expedia.hotels.utils.HotelSortAndFilterManager;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import ma.InterfaceC46510y0;
import md0.ProductShoppingCriteriaInput;
import md0.PropertySearchCriteriaInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p254fz.PropertySearchResultCountQuery;
import p813zj.ShoppingSortAndFilterFooter;
import p813zj.ShoppingSortAndFilters;
import tz2.InterfaceC74591w;
import vt3.C78332b;

/* compiled from: HotelSortAndFilterSharedUIViewModel.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001d\u0010\u0019J\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0011\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010&R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010)R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010*R \u0010,\u001a\b\u0012\u0004\u0012\u00020\u00100+8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\"\u00100\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010+8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u0010-\u001a\u0004\b1\u0010/R$\u00103\u001a\u0004\u0018\u0001028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R*\u0010;\u001a\u0002092\u0006\u0010:\u001a\u0002098\u0006@GX\u0086.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@¨\u0006A"}, m122960d2 = {"Lcom/expedia/hotels/search/sortAndFilter/sharedui/HotelSortAndFilterSharedUIViewModel;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterSharedUIViewModel;", "Lcom/expedia/hotels/search/sortAndFilter/HotelSearchHandler;", "hotelSearchHandler", "Lcom/expedia/hotels/reviews/tracking/IHotelTracking;", "hotelTracking", "Lcom/expedia/hotels/utils/HotelSortAndFilterManager;", "sortAndFilterManager", "Ltz2/w;", "trackingProvider", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "<init>", "(Lcom/expedia/hotels/search/sortAndFilter/HotelSearchHandler;Lcom/expedia/hotels/reviews/tracking/IHotelTracking;Lcom/expedia/hotels/utils/HotelSortAndFilterManager;Ltz2/w;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "Lmd0/ge3;", "newSearchCriteria", "", "filtersApplied", "(Lmd0/ge3;)V", "Lzj/cb;", "getSortAndFilters", "()Lzj/cb;", "getSearchCriteria", "()Lmd0/ge3;", "trackFilterPageLoad", "()V", "", "isSortAndFilterSharedUIEnabled", "()Z", "navigateBack", "Lbr2/j;", "getDynamicFooterProvider", "()Lbr2/j;", "Lmd0/w23;", "getPropertySearchCriteriaInput", "()Lmd0/w23;", "Lcom/expedia/hotels/search/sortAndFilter/HotelSearchHandler;", "Lcom/expedia/hotels/reviews/tracking/IHotelTracking;", "Lcom/expedia/hotels/utils/HotelSortAndFilterManager;", "Ltz2/w;", "getTrackingProvider", "()Ltz2/w;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lvt3/b;", "navigationBackPressed", "Lvt3/b;", "getNavigationBackPressed", "()Lvt3/b;", "doneClicked", "getDoneClicked", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "searchParams", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "getSearchParams", "()Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "setSearchParams", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "value", "tnlEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnlEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "setTnlEvaluator", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelSortAndFilterSharedUIViewModel implements SortAndFilterSharedUIViewModel {
    public static final int $stable = 8;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;
    private final C78332b<Unit> doneClicked;

    @NotNull
    private final HotelSearchHandler hotelSearchHandler;

    @NotNull
    private final IHotelTracking hotelTracking;

    @NotNull
    private final C78332b<Unit> navigationBackPressed;
    private HotelSearchParams searchParams;

    @NotNull
    private final HotelSortAndFilterManager sortAndFilterManager;
    public TnLEvaluator tnlEvaluator;

    @NotNull
    private final InterfaceC74591w trackingProvider;

    public HotelSortAndFilterSharedUIViewModel(@NotNull HotelSearchHandler hotelSearchHandler, @NotNull IHotelTracking hotelTracking, @NotNull HotelSortAndFilterManager sortAndFilterManager, @NotNull InterfaceC74591w trackingProvider, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(hotelSearchHandler, "hotelSearchHandler");
        Intrinsics.checkNotNullParameter(hotelTracking, "hotelTracking");
        Intrinsics.checkNotNullParameter(sortAndFilterManager, "sortAndFilterManager");
        Intrinsics.checkNotNullParameter(trackingProvider, "trackingProvider");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        this.hotelSearchHandler = hotelSearchHandler;
        this.hotelTracking = hotelTracking;
        this.sortAndFilterManager = sortAndFilterManager;
        this.trackingProvider = trackingProvider;
        this.contextInputProvider = contextInputProvider;
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.navigationBackPressed = c78332bM246056c;
        this.searchParams = sortAndFilterManager.getHotelSearchParams();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getSearchCriteria$lambda$1(SelectedValueInput it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.m123810e(it.getId(), Constants.HOTEL_FILTER_EXPLORE_REGION_ID);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getSearchCriteria$lambda$2(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getSearchCriteria$lambda$5$lambda$3(SelectedValueInput it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.m123810e(it.getId(), "searchId");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getSearchCriteria$lambda$5$lambda$4(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public void filtersApplied(ShoppingSearchCriteriaInput newSearchCriteria) {
        if (!Intrinsics.m123810e(getSearchCriteria(), newSearchCriteria)) {
            C78332b<ShoppingSearchCriteriaInput> universalFiltersAppliedSubject = this.sortAndFilterManager.getUniversalFiltersAppliedSubject();
            if (newSearchCriteria == null) {
                newSearchCriteria = new ShoppingSearchCriteriaInput(null, null, null, null, null, 31, null);
            }
            universalFiltersAppliedSubject.onNext(newSearchCriteria);
        }
        navigateBack();
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public C78332b<Unit> getDoneClicked() {
        return this.doneClicked;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [T, fz.b] */
    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public InterfaceC6925j getDynamicFooterProvider() {
        HotelSearchParams hotelSearchParams = this.searchParams;
        if (hotelSearchParams == null) {
            return null;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f160328d = new PropertySearchResultCountQuery(this.contextInputProvider.getContextInput(), HotelSearchParamsGraphQLExtensionsKt.toCriteria$default(hotelSearchParams, null, false, 3, null), AbstractC46506w0.INSTANCE.m146517a(), HotelGraphQLSearchExtensionsKt.toDestinationInput$default(hotelSearchParams.getSuggestion(), false, 1, null), null, null, 48, null);
        return new InterfaceC6925j() { // from class: com.expedia.hotels.search.sortAndFilter.sharedui.HotelSortAndFilterSharedUIViewModel.getDynamicFooterProvider.1
            @Override // br2.InterfaceC6925j
            public <D extends InterfaceC46510y0.a> PropertySearchResultCountQuery.Data extractSortAndFilter(D data) {
                if (data instanceof PropertySearchResultCountQuery.Data) {
                    return (PropertySearchResultCountQuery.Data) data;
                }
                return null;
            }

            @Override // br2.InterfaceC6925j
            public <D extends InterfaceC46510y0.a> ShoppingSortAndFilterFooter extractSortAndFilterFooter(D data) {
                PropertySearchResultCountQuery.PropertySearch propertySearch;
                PropertySearchResultCountQuery.UniversalSortAndFilter universalSortAndFilter;
                PropertySearchResultCountQuery.Data data2 = data instanceof PropertySearchResultCountQuery.Data ? (PropertySearchResultCountQuery.Data) data : null;
                if (data2 == null || (propertySearch = data2.getPropertySearch()) == null || (universalSortAndFilter = propertySearch.getUniversalSortAndFilter()) == null) {
                    return null;
                }
                return universalSortAndFilter.getShoppingSortAndFilterFooter();
            }

            /* JADX WARN: Type inference failed for: r12v4, types: [T, fz.b] */
            @Override // br2.InterfaceC6925j
            public <D extends InterfaceC46510y0.a> InterfaceC46510y0<D> updateQuery(ShoppingSearchCriteriaInput shoppingSearchCriteriaInput) {
                Intrinsics.checkNotNullParameter(shoppingSearchCriteriaInput, "shoppingSearchCriteriaInput");
                Ref.ObjectRef<PropertySearchResultCountQuery> objectRef2 = objectRef;
                PropertySearchResultCountQuery propertySearchResultCountQuery = objectRef2.f160328d;
                PropertySearchResultCountQuery propertySearchResultCountQuery2 = propertySearchResultCountQuery;
                AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                PropertySearchCriteriaInput propertySearchCriteriaInputM146515a = propertySearchResultCountQuery.m84997d().m146515a();
                objectRef2.f160328d = PropertySearchResultCountQuery.m84994b(propertySearchResultCountQuery2, null, companion.m146519c(propertySearchCriteriaInputM146515a != null ? PropertySearchCriteriaInput.m161534b(propertySearchCriteriaInputM146515a, null, companion.m146519c(shoppingSearchCriteriaInput), 1, null) : null), null, null, companion.m146519c(Boolean.valueOf(TnLEvaluator.DefaultImpls.isVariant$default(this.getTnlEvaluator(), TnLMVTValue.SORT_AND_FILTER_FACET_COUNT, false, 2, null))), null, 45, null);
                PropertySearchResultCountQuery propertySearchResultCountQuery3 = objectRef.f160328d;
                Intrinsics.m123813h(propertySearchResultCountQuery3, "null cannot be cast to non-null type com.apollographql.apollo.api.Query<D of com.expedia.hotels.search.sortAndFilter.sharedui.HotelSortAndFilterSharedUIViewModel.getDynamicFooterProvider.<no name provided>.updateQuery>");
                return propertySearchResultCountQuery3;
            }
        };
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    @NotNull
    public C78332b<Unit> getNavigationBackPressed() {
        return this.navigationBackPressed;
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public ProductShoppingCriteriaInput getProductShoppingSearchCriteriaInput() {
        return SortAndFilterSharedUIViewModel.DefaultImpls.getProductShoppingSearchCriteriaInput(this);
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public PropertySearchCriteriaInput getPropertySearchCriteriaInput() {
        AbstractC46506w0 criteria$default;
        HotelSearchParams hotelSearchParams = this.searchParams;
        if (hotelSearchParams == null || (criteria$default = HotelSearchParamsGraphQLExtensionsKt.toCriteria$default(hotelSearchParams, null, false, 3, null)) == null) {
            return null;
        }
        return (PropertySearchCriteriaInput) criteria$default.m146515a();
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    @NotNull
    public ShoppingSearchCriteriaInput getSearchCriteria() {
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM150476b;
        String searchId;
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
        List<SelectedValueInput> listM146515a;
        ShoppingSearchCriteriaInput sortAndFilterSearchCriteria = this.hotelSearchHandler.getSortAndFilterSearchCriteria();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (sortAndFilterSearchCriteria != null && (abstractC46506w0M150482g = sortAndFilterSearchCriteria.m150482g()) != null && (listM146515a = abstractC46506w0M150482g.m146515a()) != null) {
            for (SelectedValueInput selectedValueInput : listM146515a) {
                linkedHashSet.add(new SelectedValueInput(selectedValueInput.getId(), selectedValueInput.getValue()));
            }
        }
        final Function1 function1 = new Function1() { // from class: com.expedia.hotels.search.sortAndFilter.sharedui.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(HotelSortAndFilterSharedUIViewModel.getSearchCriteria$lambda$1((SelectedValueInput) obj));
            }
        };
        linkedHashSet.removeIf(new Predicate() { // from class: com.expedia.hotels.search.sortAndFilter.sharedui.b
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return HotelSortAndFilterSharedUIViewModel.getSearchCriteria$lambda$2(function1, obj);
            }
        });
        HotelSearchParams hotelSearchParams = this.searchParams;
        if (hotelSearchParams != null && (searchId = hotelSearchParams.getSearchId()) != null) {
            final Function1 function12 = new Function1() { // from class: com.expedia.hotels.search.sortAndFilter.sharedui.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(HotelSortAndFilterSharedUIViewModel.getSearchCriteria$lambda$5$lambda$3((SelectedValueInput) obj));
                }
            };
            linkedHashSet.removeIf(new Predicate() { // from class: com.expedia.hotels.search.sortAndFilter.sharedui.d
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return HotelSortAndFilterSharedUIViewModel.getSearchCriteria$lambda$5$lambda$4(function12, obj);
                }
            });
            linkedHashSet.add(new SelectedValueInput("searchId", searchId));
        }
        return (sortAndFilterSearchCriteria == null || (shoppingSearchCriteriaInputM150476b = ShoppingSearchCriteriaInput.m150476b(sortAndFilterSearchCriteria, null, null, null, null, AbstractC46506w0.INSTANCE.m146519c(CollectionsKt.m123352q1(linkedHashSet)), 15, null)) == null) ? new ShoppingSearchCriteriaInput(null, null, null, null, AbstractC46506w0.INSTANCE.m146519c(CollectionsKt.m123352q1(linkedHashSet)), 15, null) : shoppingSearchCriteriaInputM150476b;
    }

    public final HotelSearchParams getSearchParams() {
        return this.searchParams;
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public ShoppingSortAndFilters getSortAndFilters() {
        this.searchParams = this.sortAndFilterManager.getHotelSearchParams();
        return this.hotelSearchHandler.getUniversalSortAndFilterData();
    }

    @NotNull
    public final TnLEvaluator getTnlEvaluator() {
        TnLEvaluator tnLEvaluator = this.tnlEvaluator;
        if (tnLEvaluator != null) {
            return tnLEvaluator;
        }
        Intrinsics.m123828w("tnlEvaluator");
        return null;
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    @NotNull
    public InterfaceC74591w getTrackingProvider() {
        return this.trackingProvider;
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public boolean isSortAndFilterSharedUIEnabled() {
        return true;
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public void navigateBack() {
        getNavigationBackPressed().onNext(Unit.f159932a);
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public void setNavigationSource(@NotNull NavigationSource navigationSource) {
        SortAndFilterSharedUIViewModel.DefaultImpls.setNavigationSource(this, navigationSource);
    }

    public final void setSearchParams(HotelSearchParams hotelSearchParams) {
        this.searchParams = hotelSearchParams;
    }

    public final void setTnlEvaluator(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "<set-?>");
        this.tnlEvaluator = tnLEvaluator;
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public void trackFilterPageLoad() {
        this.hotelTracking.trackHotelSharedUIFilter();
    }
}
