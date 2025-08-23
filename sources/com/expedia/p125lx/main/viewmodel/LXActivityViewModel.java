package com.expedia.p125lx.main.viewmodel;

import com.expedia.bookings.data.p075lx.LxSearchParams;
import com.expedia.p125lx.common.LXUtils;
import com.expedia.p125lx.common.SearchParamsInfo;
import com.expedia.p125lx.dependency.LXDependencySource;
import com.expedia.search.utils.SearchFormHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXActivityViewModel.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/lx/main/viewmodel/LXActivityViewModel;", "", "lxDependencySource", "Lcom/expedia/lx/dependency/LXDependencySource;", "searchFormHelper", "Lcom/expedia/search/utils/SearchFormHelper;", "lxUtils", "Lcom/expedia/lx/common/LXUtils;", "<init>", "(Lcom/expedia/lx/dependency/LXDependencySource;Lcom/expedia/search/utils/SearchFormHelper;Lcom/expedia/lx/common/LXUtils;)V", "getLxDependencySource", "()Lcom/expedia/lx/dependency/LXDependencySource;", "getSearchFormHelper", "()Lcom/expedia/search/utils/SearchFormHelper;", "lxPresenterViewModel", "Lcom/expedia/lx/main/viewmodel/LXPresenterViewModel;", "getLxPresenterViewModel", "()Lcom/expedia/lx/main/viewmodel/LXPresenterViewModel;", "getLXSearchParams", "Lcom/expedia/bookings/data/lx/LxSearchParams;", "searchParamsInfo", "Lcom/expedia/lx/common/SearchParamsInfo;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LXActivityViewModel {
    public static final int $stable = 8;

    @NotNull
    private final LXDependencySource lxDependencySource;

    @NotNull
    private final LXPresenterViewModel lxPresenterViewModel;

    @NotNull
    private final LXUtils lxUtils;

    @NotNull
    private final SearchFormHelper searchFormHelper;

    /* JADX WARN: Multi-variable type inference failed */
    public LXActivityViewModel(@NotNull LXDependencySource lxDependencySource, @NotNull SearchFormHelper searchFormHelper, @NotNull LXUtils lxUtils) {
        Intrinsics.checkNotNullParameter(lxDependencySource, "lxDependencySource");
        Intrinsics.checkNotNullParameter(searchFormHelper, "searchFormHelper");
        Intrinsics.checkNotNullParameter(lxUtils, "lxUtils");
        this.lxDependencySource = lxDependencySource;
        this.searchFormHelper = searchFormHelper;
        this.lxUtils = lxUtils;
        this.lxPresenterViewModel = new LXPresenterViewModel(lxDependencySource, null, 2, 0 == true ? 1 : 0);
    }

    @NotNull
    public final LxSearchParams getLXSearchParams(@NotNull SearchParamsInfo searchParamsInfo) {
        Intrinsics.checkNotNullParameter(searchParamsInfo, "searchParamsInfo");
        return this.lxUtils.getLXSearchParams(searchParamsInfo, this.lxDependencySource.getDestinationInputHelper());
    }

    @NotNull
    public final LXDependencySource getLxDependencySource() {
        return this.lxDependencySource;
    }

    @NotNull
    public final LXPresenterViewModel getLxPresenterViewModel() {
        return this.lxPresenterViewModel;
    }

    @NotNull
    public final SearchFormHelper getSearchFormHelper() {
        return this.searchFormHelper;
    }

    public /* synthetic */ LXActivityViewModel(LXDependencySource lXDependencySource, SearchFormHelper searchFormHelper, LXUtils lXUtils, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(lXDependencySource, searchFormHelper, (i14 & 4) != 0 ? LXUtils.INSTANCE : lXUtils);
    }
}
