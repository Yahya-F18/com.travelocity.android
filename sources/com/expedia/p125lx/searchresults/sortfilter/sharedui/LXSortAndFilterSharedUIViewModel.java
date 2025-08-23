package com.expedia.p125lx.searchresults.sortfilter.sharedui;

import br2.InterfaceC6925j;
import com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel;
import com.expedia.bookings.androidcommon.navigation.NavigationSource;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.p125lx.common.LXFilterSelection;
import com.expedia.p125lx.common.ShoppingSearchCriteriaMapper;
import com.expedia.p125lx.mapper.LXResultsMapper;
import com.expedia.p125lx.tracking.LXFilterTrackingSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import md0.ProductShoppingCriteriaInput;
import md0.PropertySearchCriteriaInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingSortAndFilters;
import tz2.InterfaceC74591w;
import vt3.C78332b;

/* compiled from: LXSortAndFilterSharedUIViewModel.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010$R \u0010&\u001a\b\u0012\u0004\u0012\u00020\u000e0%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\"\u0010*\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b+\u0010)¨\u0006,"}, m122960d2 = {"Lcom/expedia/lx/searchresults/sortfilter/sharedui/LXSortAndFilterSharedUIViewModel;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterSharedUIViewModel;", "Lcom/expedia/lx/mapper/LXResultsMapper;", "resultsMapper", "Lcom/expedia/lx/tracking/LXFilterTrackingSource;", "filterTracking", "Ltz2/w;", "trackingProvider", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnlEvaluator", "<init>", "(Lcom/expedia/lx/mapper/LXResultsMapper;Lcom/expedia/lx/tracking/LXFilterTrackingSource;Ltz2/w;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lmd0/ge3;", "newSearchCriteria", "", "filtersApplied", "(Lmd0/ge3;)V", "Lzj/cb;", "getSortAndFilters", "()Lzj/cb;", "getSearchCriteria", "()Lmd0/ge3;", "trackFilterPageLoad", "()V", "navigateBack", "", "isSortAndFilterSharedUIEnabled", "()Z", "", "getDynamicFooterProvider", "()Ljava/lang/Void;", "Lcom/expedia/lx/mapper/LXResultsMapper;", "Lcom/expedia/lx/tracking/LXFilterTrackingSource;", "Ltz2/w;", "getTrackingProvider", "()Ltz2/w;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lvt3/b;", "navigationBackPressed", "Lvt3/b;", "getNavigationBackPressed", "()Lvt3/b;", "doneClicked", "getDoneClicked", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class LXSortAndFilterSharedUIViewModel implements SortAndFilterSharedUIViewModel {
    public static final int $stable = 8;
    private final C78332b<Unit> doneClicked;

    @NotNull
    private final LXFilterTrackingSource filterTracking;

    @NotNull
    private final C78332b<Unit> navigationBackPressed;

    @NotNull
    private final LXResultsMapper resultsMapper;

    @NotNull
    private final TnLEvaluator tnlEvaluator;

    @NotNull
    private final InterfaceC74591w trackingProvider;

    public LXSortAndFilterSharedUIViewModel(@NotNull LXResultsMapper resultsMapper, @NotNull LXFilterTrackingSource filterTracking, @NotNull InterfaceC74591w trackingProvider, @NotNull TnLEvaluator tnlEvaluator) {
        Intrinsics.checkNotNullParameter(resultsMapper, "resultsMapper");
        Intrinsics.checkNotNullParameter(filterTracking, "filterTracking");
        Intrinsics.checkNotNullParameter(trackingProvider, "trackingProvider");
        Intrinsics.checkNotNullParameter(tnlEvaluator, "tnlEvaluator");
        this.resultsMapper = resultsMapper;
        this.filterTracking = filterTracking;
        this.trackingProvider = trackingProvider;
        this.tnlEvaluator = tnlEvaluator;
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.navigationBackPressed = c78332bM246056c;
        this.doneClicked = C78332b.m246056c();
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public void filtersApplied(ShoppingSearchCriteriaInput newSearchCriteria) {
        List<LXFilterSelection> lXFilterSelection;
        if (!Intrinsics.m123810e(getSearchCriteria(), newSearchCriteria) && newSearchCriteria != null && (lXFilterSelection = ShoppingSearchCriteriaMapper.INSTANCE.toLXFilterSelection(newSearchCriteria)) != null) {
            this.resultsMapper.setNewFiltersApplied(lXFilterSelection);
            C78332b<Unit> doneClicked = getDoneClicked();
            if (doneClicked != null) {
                doneClicked.onNext(Unit.f159932a);
            }
        }
        navigateBack();
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public C78332b<Unit> getDoneClicked() {
        return this.doneClicked;
    }

    /* renamed from: getDynamicFooterProvider, reason: collision with other method in class */
    public Void m280016getDynamicFooterProvider() {
        return null;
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
        return SortAndFilterSharedUIViewModel.DefaultImpls.getPropertySearchCriteriaInput(this);
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    @NotNull
    public ShoppingSearchCriteriaInput getSearchCriteria() {
        List<LXFilterSelection> newFiltersApplied = this.resultsMapper.getNewFiltersApplied();
        return newFiltersApplied.isEmpty() ? new ShoppingSearchCriteriaInput(null, null, null, null, null, 31, null) : ShoppingSearchCriteriaMapper.INSTANCE.toShoppingSearchCriteriaInput(newFiltersApplied);
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public ShoppingSortAndFilters getSortAndFilters() {
        return this.resultsMapper.getUniversalFilters();
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    @NotNull
    public InterfaceC74591w getTrackingProvider() {
        return this.trackingProvider;
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public boolean isSortAndFilterSharedUIEnabled() {
        return this.tnlEvaluator.isVariant(TnLMVTValue.LX_UNIVERSAL_SORT_AND_FILTER, true);
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public void navigateBack() {
        getNavigationBackPressed().onNext(Unit.f159932a);
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public void setNavigationSource(@NotNull NavigationSource navigationSource) {
        SortAndFilterSharedUIViewModel.DefaultImpls.setNavigationSource(this, navigationSource);
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public void trackFilterPageLoad() {
        this.filterTracking.trackSharedUILXSortAndFilterOpen();
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public /* bridge */ /* synthetic */ InterfaceC6925j getDynamicFooterProvider() {
        return (InterfaceC6925j) m280016getDynamicFooterProvider();
    }
}
