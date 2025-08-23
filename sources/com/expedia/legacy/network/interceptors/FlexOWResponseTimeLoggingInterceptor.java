package com.expedia.legacy.network.interceptors;

import com.expedia.bookings.utils.Constants;
import com.expedia.legacy.results.flexSearch.tracking.FlightsFlexTracking;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlexOWResponseTimeLoggingInterceptor.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, m122960d2 = {"Lcom/expedia/legacy/network/interceptors/FlexOWResponseTimeLoggingInterceptor;", "Lokhttp3/Interceptor;", "flightsFlexTracking", "Lcom/expedia/legacy/results/flexSearch/tracking/FlightsFlexTracking;", "<init>", "(Lcom/expedia/legacy/results/flexSearch/tracking/FlightsFlexTracking;)V", "getFlightsFlexTracking", "()Lcom/expedia/legacy/results/flexSearch/tracking/FlightsFlexTracking;", "intercept", "Lokhttp3/Response;", Constants.HOTEL_FILTER_CHAIN, "Lokhttp3/Interceptor$Chain;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlexOWResponseTimeLoggingInterceptor implements Interceptor {
    public static final int $stable = 8;

    @NotNull
    private final FlightsFlexTracking flightsFlexTracking;

    public FlexOWResponseTimeLoggingInterceptor(@NotNull FlightsFlexTracking flightsFlexTracking) {
        Intrinsics.checkNotNullParameter(flightsFlexTracking, "flightsFlexTracking");
        this.flightsFlexTracking = flightsFlexTracking;
    }

    @NotNull
    public final FlightsFlexTracking getFlightsFlexTracking() {
        return this.flightsFlexTracking;
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Response responseProceed = chain.proceed(chain.request());
        this.flightsFlexTracking.trackFlexSearchResponseTime(responseProceed.receivedResponseAtMillis() - responseProceed.sentRequestAtMillis());
        return responseProceed;
    }
}
