package com.expedia.bookings.commerce.search.recentSearch.data;

import com.expedia.bookings.data.flights.FlightRecentSearch;
import com.expedia.cars.utils.Navigation;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80838f;

/* compiled from: FlightsRecentSearchDAO.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H'¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\r\u001a\u00020\fH'¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00100\u000fH'¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H'¢\u0006\u0004\b\u0013\u0010\u0003¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/commerce/search/recentSearch/data/FlightsRecentSearchDAO;", "", "<init>", "()V", "Lcom/expedia/bookings/data/flights/FlightRecentSearch;", Navigation.NAV_RECENT_SEARCH_KEY, "", "insert", "(Lcom/expedia/bookings/data/flights/FlightRecentSearch;)V", "getOldestRecentSearch", "()Lcom/expedia/bookings/data/flights/FlightRecentSearch;", "delete", "", "count", "()I", "Lws3/f;", "", "loadAll", "()Lws3/f;", "clear", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class FlightsRecentSearchDAO {
    public static final int $stable = 0;

    public abstract void clear();

    public abstract int count();

    public abstract void delete(@NotNull FlightRecentSearch recentSearch);

    @NotNull
    public abstract FlightRecentSearch getOldestRecentSearch();

    public abstract void insert(@NotNull FlightRecentSearch recentSearch);

    @NotNull
    public abstract AbstractC80838f<List<FlightRecentSearch>> loadAll();
}
