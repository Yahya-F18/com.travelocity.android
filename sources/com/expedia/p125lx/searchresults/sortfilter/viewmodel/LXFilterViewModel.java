package com.expedia.p125lx.searchresults.sortfilter.viewmodel;

import android.annotation.SuppressLint;
import com.expedia.bookings.androidcommon.filters.adapter.CompositeFilterAdapter;
import com.expedia.bookings.androidcommon.filters.viewmodel.CompositeFilterOptions;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterAnalytics;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.OptionValue;
import com.expedia.bookings.androidcommon.filters.viewmodel.SelectedOptionDetails;
import com.expedia.bookings.androidcommon.filters.viewmodel.ShoppingSortAndFilterValue;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.p125lx.common.LXFilterSelection;
import com.expedia.p125lx.mapper.LXResultsMapper;
import com.expedia.p125lx.tracking.LXFilterTrackingSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingSortAndFilters;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: LXFilterViewModel.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0012J\u000f\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0019\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001cR(\u0010 \u001a\u0010\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u001e0\u001e0\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R4\u0010%\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020$ \u001f*\n\u0012\u0004\u0012\u00020$\u0018\u00010\u00150\u00150\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010#R\"\u0010(\u001a\u00020'8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006."}, m122960d2 = {"Lcom/expedia/lx/searchresults/sortfilter/viewmodel/LXFilterViewModel;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterViewModel;", "Lcom/expedia/lx/mapper/LXResultsMapper;", "resultsMapper", "Lcom/expedia/lx/tracking/LXFilterTrackingSource;", "filterTracking", "Lcom/expedia/bookings/androidcommon/filters/adapter/CompositeFilterAdapter;", "Lzj/cb;", "shoppingCompositeFilterAdapter", "<init>", "(Lcom/expedia/lx/mapper/LXResultsMapper;Lcom/expedia/lx/tracking/LXFilterTrackingSource;Lcom/expedia/bookings/androidcommon/filters/adapter/CompositeFilterAdapter;)V", "", "initializeFilters", "()V", "trackFilterPageLoad", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAnalytics;", "analytics", "trackFilterClearButtonClick", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAnalytics;)V", "trackFilterCancelButtonClick", "trackFilterApplyButtonClick", "", "trackOnFiltersApplied", "(Ljava/util/List;)V", "trackFiltersStateChange", "destroy", "Lcom/expedia/lx/mapper/LXResultsMapper;", "Lcom/expedia/lx/tracking/LXFilterTrackingSource;", "Lcom/expedia/bookings/androidcommon/filters/adapter/CompositeFilterAdapter;", "Lvt3/b;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/CompositeFilterOptions;", "kotlin.jvm.PlatformType", "compositeFilterOptions", "Lvt3/b;", "getCompositeFilterOptions", "()Lvt3/b;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/SelectedOptionDetails;", "filtersApplied", "getFiltersApplied", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "setCompositeDisposable", "(Lxs3/b;)V", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SuppressLint({"LintError"})
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LXFilterViewModel implements FilterViewModel {
    public static final int $stable = 8;
    public C83961b compositeDisposable;

    @NotNull
    private final C78332b<CompositeFilterOptions> compositeFilterOptions;

    @NotNull
    private final LXFilterTrackingSource filterTracking;

    @NotNull
    private final C78332b<List<SelectedOptionDetails>> filtersApplied;

    @NotNull
    private final LXResultsMapper resultsMapper;

    @NotNull
    private final CompositeFilterAdapter<ShoppingSortAndFilters> shoppingCompositeFilterAdapter;

    public LXFilterViewModel(@NotNull LXResultsMapper resultsMapper, @NotNull LXFilterTrackingSource filterTracking, @NotNull CompositeFilterAdapter<ShoppingSortAndFilters> shoppingCompositeFilterAdapter) {
        Intrinsics.checkNotNullParameter(resultsMapper, "resultsMapper");
        Intrinsics.checkNotNullParameter(filterTracking, "filterTracking");
        Intrinsics.checkNotNullParameter(shoppingCompositeFilterAdapter, "shoppingCompositeFilterAdapter");
        this.resultsMapper = resultsMapper;
        this.filterTracking = filterTracking;
        this.shoppingCompositeFilterAdapter = shoppingCompositeFilterAdapter;
        C78332b<CompositeFilterOptions> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.compositeFilterOptions = c78332bM246056c;
        C78332b<List<SelectedOptionDetails>> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.filtersApplied = c78332bM246056c2;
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
        ShoppingSortAndFilters universalFilters = this.resultsMapper.getUniversalFilters();
        if (universalFilters != null) {
            getCompositeFilterOptions().onNext(this.shoppingCompositeFilterAdapter.adapt(universalFilters));
        }
        InterfaceC83962c interfaceC83962cSubscribe = getFiltersApplied().subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.sortfilter.viewmodel.LXFilterViewModel.initializeFilters.2
            @Override // zs3.InterfaceC88517g
            public final void accept(List<SelectedOptionDetails> list) {
                ArrayList arrayList = new ArrayList();
                Intrinsics.m123812g(list);
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    OptionValue value = ((SelectedOptionDetails) it.next()).getValue();
                    if (value instanceof ShoppingSortAndFilterValue) {
                        ShoppingSortAndFilterValue shoppingSortAndFilterValue = (ShoppingSortAndFilterValue) value;
                        arrayList.add(new LXFilterSelection(shoppingSortAndFilterValue.getId(), shoppingSortAndFilterValue.getValue()));
                    }
                }
                LXFilterViewModel.this.resultsMapper.setNewFiltersApplied(arrayList);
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
            this.filterTracking.trackClick(analytics);
        }
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel
    public void trackFilterCancelButtonClick(FilterAnalytics analytics) {
        if (analytics != null) {
            this.filterTracking.trackClick(analytics);
        } else {
            this.filterTracking.trackLinkLXSortAndFilterCanceled();
        }
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel
    public void trackFilterClearButtonClick(FilterAnalytics analytics) {
        if (analytics != null) {
            this.filterTracking.trackClick(analytics);
        } else {
            this.filterTracking.trackLinkLXSortAndFilterCleared();
        }
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel
    public void trackFilterPageLoad() {
        this.filterTracking.trackAppLXSortAndFilterOpen();
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel
    public void trackFiltersStateChange(@NotNull FilterAnalytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.filterTracking.trackClick(analytics);
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel
    public void trackOnFiltersApplied(@NotNull List<FilterAnalytics> analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Iterator<T> it = analytics.iterator();
        while (it.hasNext()) {
            this.filterTracking.trackClick((FilterAnalytics) it.next());
        }
    }
}
