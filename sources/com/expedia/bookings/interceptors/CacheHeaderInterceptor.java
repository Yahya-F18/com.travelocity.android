package com.expedia.bookings.interceptors;

import com.expedia.bookings.utils.Constants;
import com.expedia.offline.purge.TripsCachePurgeHandler;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* compiled from: CacheHeaderInterceptor.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/interceptors/CacheHeaderInterceptor;", "Lokhttp3/Interceptor;", "tripsCachePurgeHandler", "Lcom/expedia/offline/purge/TripsCachePurgeHandler;", "<init>", "(Lcom/expedia/offline/purge/TripsCachePurgeHandler;)V", "intercept", "Lokhttp3/Response;", Constants.HOTEL_FILTER_CHAIN, "Lokhttp3/Interceptor$Chain;", "purgeCache", "", "headers", "Lokhttp3/Headers;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CacheHeaderInterceptor implements Interceptor {
    public static final int $stable = 8;

    @NotNull
    private final TripsCachePurgeHandler tripsCachePurgeHandler;

    public CacheHeaderInterceptor(@NotNull TripsCachePurgeHandler tripsCachePurgeHandler) {
        Intrinsics.checkNotNullParameter(tripsCachePurgeHandler, "tripsCachePurgeHandler");
        this.tripsCachePurgeHandler = tripsCachePurgeHandler;
    }

    private final void purgeCache(Headers headers) {
        String str = headers.get(com.expedia.util.Constants.TRIPS_CACHE_VERSION_HEADER);
        if (str != null) {
            this.tripsCachePurgeHandler.purgeDataAndApolloCache(str);
        }
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Response responseProceed = chain.proceed(chain.request());
        purgeCache(responseProceed.headers());
        return responseProceed;
    }
}
