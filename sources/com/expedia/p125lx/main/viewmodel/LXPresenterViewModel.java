package com.expedia.p125lx.main.viewmodel;

import com.expedia.bookings.data.p075lx.SearchType;
import com.expedia.p125lx.common.SearchParamsInfo;
import com.expedia.p125lx.dependency.LXDependencySource;
import com.expedia.p125lx.search.LXSearchData;
import com.expedia.p125lx.search.LXSearchDataSource;
import com.expedia.p125lx.search.suggestion.LXSearchDataProvider;
import com.expedia.util.Optional;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: LXPresenterViewModel.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR1\u0010\u0012\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\t \u0011*\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\b0\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R1\u0010\u0016\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\t \u0011*\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\b0\u00108\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R%\u0010\u0019\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00180\u00180\u00108\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/lx/main/viewmodel/LXPresenterViewModel;", "", "Lcom/expedia/lx/dependency/LXDependencySource;", "lxDependencySource", "Lcom/expedia/lx/search/LXSearchDataSource;", "lxSearchDataManager", "<init>", "(Lcom/expedia/lx/dependency/LXDependencySource;Lcom/expedia/lx/search/LXSearchDataSource;)V", "Lcom/expedia/util/Optional;", "Lcom/expedia/lx/common/SearchParamsInfo;", "getDefaultSearchData", "()Lcom/expedia/util/Optional;", "Lcom/expedia/lx/dependency/LXDependencySource;", "getLxDependencySource", "()Lcom/expedia/lx/dependency/LXDependencySource;", "Lcom/expedia/lx/search/LXSearchDataSource;", "Lvt3/b;", "kotlin.jvm.PlatformType", "goToSearchResultsStream", "Lvt3/b;", "getGoToSearchResultsStream", "()Lvt3/b;", "externalSearchParamStream", "getExternalSearchParamStream", "", "closeActivityStream", "getCloseActivityStream", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LXPresenterViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Unit> closeActivityStream;

    @NotNull
    private final C78332b<Optional<SearchParamsInfo>> externalSearchParamStream;

    @NotNull
    private final C78332b<Optional<SearchParamsInfo>> goToSearchResultsStream;

    @NotNull
    private final LXDependencySource lxDependencySource;

    @NotNull
    private final LXSearchDataSource lxSearchDataManager;

    public LXPresenterViewModel(@NotNull LXDependencySource lxDependencySource, @NotNull LXSearchDataSource lxSearchDataManager) {
        Intrinsics.checkNotNullParameter(lxDependencySource, "lxDependencySource");
        Intrinsics.checkNotNullParameter(lxSearchDataManager, "lxSearchDataManager");
        this.lxDependencySource = lxDependencySource;
        this.lxSearchDataManager = lxSearchDataManager;
        C78332b<Optional<SearchParamsInfo>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.goToSearchResultsStream = c78332bM246056c;
        C78332b<Optional<SearchParamsInfo>> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.externalSearchParamStream = c78332bM246056c2;
        C78332b<Unit> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.closeActivityStream = c78332bM246056c3;
        c78332bM246056c2.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.main.viewmodel.LXPresenterViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Optional<SearchParamsInfo> optional) {
                if (optional.getValue() == null) {
                    optional = LXPresenterViewModel.this.getDefaultSearchData();
                }
                LXPresenterViewModel.this.getGoToSearchResultsStream().onNext(optional);
                if (optional.getValue() != null) {
                    LXPresenterViewModel.this.getCloseActivityStream().onNext(Unit.f159932a);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Optional<SearchParamsInfo> getDefaultSearchData() {
        LXSearchData searchData = this.lxSearchDataManager.getSearchData();
        return searchData != null ? new Optional<>(new SearchParamsInfo(searchData.getRegionId(), searchData.getLocation(), searchData.getStartDate(), searchData.getEndDate(), true, SearchType.EXPLICIT_SEARCH, true, null, null, null, 896, null)) : new Optional<>(null);
    }

    @NotNull
    public final C78332b<Unit> getCloseActivityStream() {
        return this.closeActivityStream;
    }

    @NotNull
    public final C78332b<Optional<SearchParamsInfo>> getExternalSearchParamStream() {
        return this.externalSearchParamStream;
    }

    @NotNull
    public final C78332b<Optional<SearchParamsInfo>> getGoToSearchResultsStream() {
        return this.goToSearchResultsStream;
    }

    @NotNull
    public final LXDependencySource getLxDependencySource() {
        return this.lxDependencySource;
    }

    public /* synthetic */ LXPresenterViewModel(LXDependencySource lXDependencySource, LXSearchDataSource lXSearchDataSource, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i14 & 2) != 0) {
            lXSearchDataSource = new LXSearchDataProvider(lXDependencySource.getFetchResources(), lXDependencySource.getJsonUtilProvider(), lXDependencySource.getStringSource(), lXDependencySource.getItinFilters(), lXDependencySource.getDateTimeSource(), null, 32, null);
        }
        this(lXDependencySource, lXSearchDataSource);
    }
}
