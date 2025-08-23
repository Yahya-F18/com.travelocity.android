package com.expedia.search.recentsearches;

import com.expedia.bookings.data.sdui.trips.SDUITripsActionList;
import com.expedia.search.p141vo.RecentSearchSubsection;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecentSearchSubsectionFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/search/recentsearches/RecentSearchSubsectionFactory;", "", "createSubsection", "Lcom/expedia/search/vo/RecentSearchSubsection;", "actionList", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionList;", "id", "", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface RecentSearchSubsectionFactory {
    @NotNull
    RecentSearchSubsection createSubsection(@NotNull SDUITripsActionList actionList, @NotNull String id4);
}
