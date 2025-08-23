package com.expedia.bookings.interceptors;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchGroup;
import kotlin.text.MatchGroupCollection;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import okhttp3.CacheControl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* compiled from: CacheControlStaleIfErrorInterceptor.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0014\u0010\u0010\u001a\u00020\t*\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u001e\u0010\u0013\u001a\u0004\u0018\u00010\t*\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\f\u001a\u0004\u0018\u00010\r*\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/interceptors/CacheControlStaleIfErrorInterceptor;", "Lokhttp3/Interceptor;", "persistenceProvider", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;)V", "getPersistenceProvider", "()Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "intercept", "Lokhttp3/Response;", Constants.HOTEL_FILTER_CHAIN, "Lokhttp3/Interceptor$Chain;", "staleIfError", "", "getStaleIfError", "(Lokhttp3/Response;)Ljava/lang/Integer;", "updateStaleIfErrorTime", "cacheKey", "", "proceedWithStaleOnError", ReqResponseLog.KEY_REQUEST, "Lokhttp3/Request;", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class CacheControlStaleIfErrorInterceptor implements Interceptor {

    @NotNull
    private static final String STALE_IF_ERROR_CACHE_KEY_PREFIX = "CacheControlStaleIfError";

    @NotNull
    private final PersistenceProvider persistenceProvider;
    public static final int $stable = 8;

    @NotNull
    private static final Regex STALE_IF_ERROR = new Regex("^.*\\s*[Ss]tale-[Ii]f-[Ee]rror\\s*=\\s*(\\d*)\\s*");

    public CacheControlStaleIfErrorInterceptor(@NotNull PersistenceProvider persistenceProvider) {
        Intrinsics.checkNotNullParameter(persistenceProvider, "persistenceProvider");
        this.persistenceProvider = persistenceProvider;
    }

    private final Integer getStaleIfError(Response response) {
        MatchGroupCollection matchGroupCollectionMo130232b;
        MatchGroup matchGroup;
        String value;
        Regex regex = STALE_IF_ERROR;
        String str = response.headers().get("cache-control");
        if (str == null) {
            str = "";
        }
        MatchResult matchResultM130247d = Regex.m130247d(regex, str, 0, 2, null);
        if (matchResultM130247d == null || (matchGroupCollectionMo130232b = matchResultM130247d.mo130232b()) == null || (matchGroup = (MatchGroup) CollectionsKt.m123303F0(matchGroupCollectionMo130232b)) == null || (value = matchGroup.getValue()) == null) {
            return null;
        }
        return Integer.valueOf(Integer.parseInt(value));
    }

    private final Response proceedWithStaleOnError(Interceptor.Chain chain, Request request, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jMax = Math.max(-1L, this.persistenceProvider.getLong(str, jCurrentTimeMillis) - jCurrentTimeMillis);
        if (jMax > 0) {
            return chain.proceed(request.newBuilder().cacheControl(new CacheControl.Builder().onlyIfCached().maxStale((int) jMax, TimeUnit.MILLISECONDS).build()).build());
        }
        this.persistenceProvider.removeKey(str);
        return null;
    }

    private final Response updateStaleIfErrorTime(Response response, String str) {
        Integer staleIfError;
        Response response2 = (!response.isSuccessful() || response.networkResponse() == null) ? null : response;
        if (response2 != null && (staleIfError = getStaleIfError(response2)) != null) {
            this.persistenceProvider.putLong(str, System.currentTimeMillis() + (staleIfError.intValue() * 1000));
        }
        return response;
    }

    @NotNull
    public final PersistenceProvider getPersistenceProvider() {
        return this.persistenceProvider;
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        if (!Intrinsics.m123810e(request.method(), "GET")) {
            return chain.proceed(chain.request());
        }
        String str = STALE_IF_ERROR_CACHE_KEY_PREFIX + request.url();
        try {
            return updateStaleIfErrorTime(chain.proceed(request), str);
        } catch (Exception unused) {
            Response responseProceedWithStaleOnError = this.proceedWithStaleOnError(chain, request, str);
            return responseProceedWithStaleOnError == null ? chain.proceed(chain.request()) : responseProceedWithStaleOnError;
        }
    }
}
