package com.expedia.flights.results.flexSearch.repository;

import com.expedia.bookings.utils.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import la.C43325c;
import ma.C46469e;
import na.HttpHeader;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import p026ap.FlightsFlexibleDiscoverySearchQuery;

/* compiled from: FlightsFlexSearchV2NetworkDataSource.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\r\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/flights/results/flexSearch/repository/FlightsFlexSearchV2NetworkDataSource;", "", "Lla/c;", "apolloClient", "<init>", "(Lla/c;)V", "", "queryName", "", "Lna/f;", "getHeadersForFlexGrid", "(Ljava/lang/String;)Ljava/util/List;", "Lap/a;", "query", "Lma/e;", "Lap/a$c;", "fetchFlexGridData", "(Lap/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lla/c;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsFlexSearchV2NetworkDataSource {
    public static final int $stable = 8;

    @NotNull
    private final C43325c apolloClient;

    public FlightsFlexSearchV2NetworkDataSource(@NotNull C43325c apolloClient) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        this.apolloClient = apolloClient;
    }

    private final List<HttpHeader> getHeadersForFlexGrid(String queryName) throws JSONException {
        HttpHeader httpHeader = new HttpHeader(Constants.SERVICE_HEADER_NAME, "flights");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("requestQueryName", queryName);
        Unit unit = Unit.f159932a;
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return C41063f.m123533t(httpHeader, new HttpHeader("X-EXTRAS", string));
    }

    public final Object fetchFlexGridData(@NotNull FlightsFlexibleDiscoverySearchQuery flightsFlexibleDiscoverySearchQuery, @NotNull Continuation<? super C46469e<FlightsFlexibleDiscoverySearchQuery.Data>> continuation) throws JSONException {
        return this.apolloClient.m136657x(flightsFlexibleDiscoverySearchQuery).m136640i(getHeadersForFlexGrid(flightsFlexibleDiscoverySearchQuery.name())).m136638g(continuation);
    }
}
