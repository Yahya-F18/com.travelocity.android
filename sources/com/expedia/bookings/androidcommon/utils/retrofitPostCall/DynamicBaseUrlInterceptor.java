package com.expedia.bookings.androidcommon.utils.retrofitPostCall;

import com.expedia.bookings.utils.Constants;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* compiled from: DynamicBaseUrlInterceptor.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/retrofitPostCall/DynamicBaseUrlInterceptor;", "Lokhttp3/Interceptor;", "<init>", "()V", "baseUrl", "Ljava/util/concurrent/atomic/AtomicReference;", "Lokhttp3/HttpUrl;", "updateBaseUrl", "", "newBaseUrl", "", "intercept", "Lokhttp3/Response;", Constants.HOTEL_FILTER_CHAIN, "Lokhttp3/Interceptor$Chain;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class DynamicBaseUrlInterceptor implements Interceptor {
    public static final int $stable = 8;

    @NotNull
    private final AtomicReference<HttpUrl> baseUrl = new AtomicReference<>();

    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        HttpUrl httpUrl = this.baseUrl.get();
        if (httpUrl != null) {
            request = request.newBuilder().url(httpUrl.newBuilder().encodedPath(request.url().encodedPath()).encodedQuery(request.url().encodedQuery()).build()).build();
        }
        return chain.proceed(request);
    }

    public final void updateBaseUrl(@NotNull String newBaseUrl) {
        Intrinsics.checkNotNullParameter(newBaseUrl, "newBaseUrl");
        this.baseUrl.set(HttpUrl.INSTANCE.parse(newBaseUrl));
    }
}
