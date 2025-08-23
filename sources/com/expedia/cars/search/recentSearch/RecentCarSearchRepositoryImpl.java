package com.expedia.cars.search.recentSearch;

import com.expedia.bookings.data.cars.RecentSearchInfo;
import com.expedia.bookings.scheduler.RxScheduler;
import com.expedia.bookings.scheduler.RxSchedulers;
import com.expedia.cars.search.recentSearch.RecentCarSearchRepositoryImpl;
import com.expedia.cars.utils.RecentSearchUtils;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80857y;
import ws3.AbstractC80858z;

/* compiled from: RecentCarSearchRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000e0\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/cars/search/recentSearch/RecentCarSearchRepositoryImpl;", "Lcom/expedia/cars/search/recentSearch/RecentCarSearchRepository;", "Lcom/expedia/cars/utils/RecentSearchUtils;", "recentSearchUtils", "Lws3/y;", "subscribeOn", "<init>", "(Lcom/expedia/cars/utils/RecentSearchUtils;Lws3/y;)V", "Lcom/expedia/bookings/data/cars/RecentSearchInfo;", "recentSearchInfo", "", "saveRecentSearch", "(Lcom/expedia/bookings/data/cars/RecentSearchInfo;)V", "Lws3/z;", "", "loadRecentSearches", "()Lws3/z;", "Lcom/expedia/cars/utils/RecentSearchUtils;", "getRecentSearchUtils", "()Lcom/expedia/cars/utils/RecentSearchUtils;", "Lws3/y;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class RecentCarSearchRepositoryImpl implements RecentCarSearchRepository {
    public static final int $stable = 8;

    @NotNull
    private final RecentSearchUtils recentSearchUtils;

    @NotNull
    private final AbstractC80857y subscribeOn;

    public RecentCarSearchRepositoryImpl(@NotNull RecentSearchUtils recentSearchUtils, @RxScheduler(RxSchedulers.f48984IO) @NotNull AbstractC80857y subscribeOn) {
        Intrinsics.checkNotNullParameter(recentSearchUtils, "recentSearchUtils");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        this.recentSearchUtils = recentSearchUtils;
        this.subscribeOn = subscribeOn;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List loadRecentSearches$lambda$0(RecentCarSearchRepositoryImpl recentCarSearchRepositoryImpl) {
        return recentCarSearchRepositoryImpl.recentSearchUtils.loadRecentSearches();
    }

    @NotNull
    public final RecentSearchUtils getRecentSearchUtils() {
        return this.recentSearchUtils;
    }

    @Override // com.expedia.cars.search.recentSearch.RecentCarSearchRepository
    @NotNull
    public AbstractC80858z<List<RecentSearchInfo>> loadRecentSearches() {
        AbstractC80858z<List<RecentSearchInfo>> abstractC80858zM255848s = AbstractC80858z.m255834k(new Callable() { // from class: d73.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return RecentCarSearchRepositoryImpl.loadRecentSearches$lambda$0(this.f73624d);
            }
        }).m255848s(this.subscribeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80858zM255848s, "subscribeOn(...)");
        return abstractC80858zM255848s;
    }

    @Override // com.expedia.cars.search.recentSearch.RecentCarSearchRepository
    public void saveRecentSearch(@NotNull RecentSearchInfo recentSearchInfo) {
        Intrinsics.checkNotNullParameter(recentSearchInfo, "recentSearchInfo");
        this.recentSearchUtils.saveRecentSearch(recentSearchInfo);
    }
}
