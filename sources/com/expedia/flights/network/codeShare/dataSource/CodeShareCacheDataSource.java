package com.expedia.flights.network.codeShare.dataSource;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import to.AndroidFlightsSearchCodeShareResultsQuery;
import uz2.AbstractC76863d;

/* compiled from: CodeShareCacheDataSource.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/flights/network/codeShare/dataSource/CodeShareCacheDataSource;", "", "", Element.JSON_PROPERTY_KEY, "Luz2/d;", "Lto/a$b;", "getFromCache", "(Ljava/lang/String;)Luz2/d;", "data", "", "saveToCache", "(Ljava/lang/String;Luz2/d;)V", "Lto/a;", "query", "pageHeaderValue", "generateCacheKey", "(Lto/a;Ljava/lang/String;)Ljava/lang/String;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CodeShareCacheDataSource {
    @NotNull
    String generateCacheKey(@NotNull AndroidFlightsSearchCodeShareResultsQuery query, @NotNull String pageHeaderValue);

    AbstractC76863d<AndroidFlightsSearchCodeShareResultsQuery.Data> getFromCache(@NotNull String key);

    void saveToCache(@NotNull String key, @NotNull AbstractC76863d<AndroidFlightsSearchCodeShareResultsQuery.Data> data);
}
