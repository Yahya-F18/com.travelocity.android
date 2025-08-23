package com.expedia.flights.network.codeShare.dataSource;

import aw3.InterfaceC5604i;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import to.AndroidFlightsSearchCodeShareResultsQuery;
import uz2.AbstractC76863d;

/* compiled from: CodeShareNetworkDataSource.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J-\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/flights/network/codeShare/dataSource/CodeShareNetworkDataSource;", "", "Lto/a;", "query", "", "pageHeaderValue", "Law3/i;", "Luz2/d;", "Lto/a$b;", "fetchCodeShareFlights", "(Lto/a;Ljava/lang/String;)Law3/i;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CodeShareNetworkDataSource {
    @NotNull
    InterfaceC5604i<AbstractC76863d<AndroidFlightsSearchCodeShareResultsQuery.Data>> fetchCodeShareFlights(@NotNull AndroidFlightsSearchCodeShareResultsQuery query, @NotNull String pageHeaderValue);
}
