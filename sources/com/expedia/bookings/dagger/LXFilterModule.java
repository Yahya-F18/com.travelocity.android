package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.filters.adapter.CompositeFilterAdapter;
import com.expedia.bookings.androidcommon.filters.adapter.ShoppingCompositeFilterAdapter;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterSearchSuggestionViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.NoOpFilterSearchSuggestionViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel;
import com.expedia.p125lx.dependency.scope.LXScope;
import com.expedia.p125lx.searchresults.sortfilter.sharedui.LXSortAndFilterSharedUIViewModel;
import com.expedia.p125lx.searchresults.sortfilter.viewmodel.LXFilterViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingSortAndFilters;

/* compiled from: LXFilterModule.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/dagger/LXFilterModule;", "", "<init>", "()V", "Lcom/expedia/lx/searchresults/sortfilter/viewmodel/LXFilterViewModel;", "lxFilterViewModel", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterViewModel;", "provideLXFilterActivityViewModel", "(Lcom/expedia/lx/searchresults/sortfilter/viewmodel/LXFilterViewModel;)Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterViewModel;", "Lcom/expedia/bookings/androidcommon/filters/adapter/ShoppingCompositeFilterAdapter;", "impl", "Lcom/expedia/bookings/androidcommon/filters/adapter/CompositeFilterAdapter;", "Lzj/cb;", "provideShoppingCompositeFilterAdapter", "(Lcom/expedia/bookings/androidcommon/filters/adapter/ShoppingCompositeFilterAdapter;)Lcom/expedia/bookings/androidcommon/filters/adapter/CompositeFilterAdapter;", "Lcom/expedia/lx/searchresults/sortfilter/sharedui/LXSortAndFilterSharedUIViewModel;", "viewModel", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterSharedUIViewModel;", "provideLXSortAndFilterSharedUIViewModel", "(Lcom/expedia/lx/searchresults/sortfilter/sharedui/LXSortAndFilterSharedUIViewModel;)Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterSharedUIViewModel;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterSearchSuggestionViewModel;", "provideFilterSearchSuggestionViewModel", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterSearchSuggestionViewModel;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LXFilterModule {
    public static final int $stable = 0;

    @NotNull
    public static final LXFilterModule INSTANCE = new LXFilterModule();

    private LXFilterModule() {
    }

    @LXScope
    @NotNull
    public final FilterSearchSuggestionViewModel provideFilterSearchSuggestionViewModel() {
        return new NoOpFilterSearchSuggestionViewModel();
    }

    @LXScope
    @NotNull
    public final FilterViewModel provideLXFilterActivityViewModel(@NotNull LXFilterViewModel lxFilterViewModel) {
        Intrinsics.checkNotNullParameter(lxFilterViewModel, "lxFilterViewModel");
        return lxFilterViewModel;
    }

    @LXScope
    @NotNull
    public final SortAndFilterSharedUIViewModel provideLXSortAndFilterSharedUIViewModel(@NotNull LXSortAndFilterSharedUIViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return viewModel;
    }

    @LXScope
    @NotNull
    public final CompositeFilterAdapter<ShoppingSortAndFilters> provideShoppingCompositeFilterAdapter(@NotNull ShoppingCompositeFilterAdapter impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
