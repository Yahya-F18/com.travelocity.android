package com.expedia.cars.search.recentSearch;

import com.expedia.bookings.data.cars.RecentSearchInfo;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80858z;

/* compiled from: RecentCarSearchRepository.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\b0\u0007H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/cars/search/recentSearch/RecentCarSearchRepository;", "", "Lcom/expedia/bookings/data/cars/RecentSearchInfo;", "recentSearchInfo", "", "saveRecentSearch", "(Lcom/expedia/bookings/data/cars/RecentSearchInfo;)V", "Lws3/z;", "", "loadRecentSearches", "()Lws3/z;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface RecentCarSearchRepository {
    @NotNull
    AbstractC80858z<List<RecentSearchInfo>> loadRecentSearches();

    void saveRecentSearch(@NotNull RecentSearchInfo recentSearchInfo);
}
