package com.expedia.bookings.repo;

import com.expedia.bookings.apollographql.HideSearchHistoryMutation;
import com.expedia.bookings.p090vo.SearchHistoryFilter;
import com.expedia.bookings.p090vo.SearchHistoryItem;
import com.expedia.bookings.p090vo.SearchHistoryLobItems;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.tripplanning.searchhistory.SearchHistoryType;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;

/* compiled from: SearchHistoryRepo.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001JO\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00040\r0\f2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\r0\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H&¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/repo/SearchHistoryRepo;", "", "Lcom/expedia/bookings/vo/SearchHistoryFilter;", "searchHistoryFilter", "", "Lcom/expedia/bookings/tripplanning/searchhistory/SearchHistoryType;", "types", "", "maxResults", "maxFlightResults", "", "includeBookedSearches", "Lws3/q;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/vo/SearchHistoryLobItems;", "searchHistoryTripDetails", "(Lcom/expedia/bookings/vo/SearchHistoryFilter;Ljava/util/List;IIZ)Lws3/q;", "Lcom/expedia/bookings/vo/SearchHistoryItem;", "searchHistoryItem", "", HideSearchHistoryMutation.OPERATION_NAME, "(Lcom/expedia/bookings/vo/SearchHistoryItem;Lcom/expedia/bookings/vo/SearchHistoryFilter;)Lws3/q;", "getCachedSearchHistoryTripDetails", "(Lcom/expedia/bookings/vo/SearchHistoryFilter;II)Ljava/util/List;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface SearchHistoryRepo {
    List<SearchHistoryLobItems> getCachedSearchHistoryTripDetails(@NotNull SearchHistoryFilter searchHistoryFilter, int maxResults, int maxFlightResults);

    @NotNull
    AbstractC80849q<EGResult<String>> hideSearchHistory(@NotNull SearchHistoryItem searchHistoryItem, @NotNull SearchHistoryFilter searchHistoryFilter);

    @NotNull
    AbstractC80849q<EGResult<List<SearchHistoryLobItems>>> searchHistoryTripDetails(@NotNull SearchHistoryFilter searchHistoryFilter, @NotNull List<? extends SearchHistoryType> types, int maxResults, int maxFlightResults, boolean includeBookedSearches);
}
