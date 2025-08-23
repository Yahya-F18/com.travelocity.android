package com.p063eg.clickstream;

import com.expedia.bookings.utils.Constants;
import com.qualtrics.digital.RequestInterceptor;
import io.ably.lib.http.HttpConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* compiled from: DefaultHeaderInterceptor.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, m122960d2 = {"Lcom/eg/clickstream/DefaultHeaderInterceptor;", "Lokhttp3/Interceptor;", "()V", "intercept", "Lokhttp3/Response;", Constants.HOTEL_FILTER_CHAIN, "Lokhttp3/Interceptor$Chain;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class DefaultHeaderInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    public Response intercept(@NotNull Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        Intrinsics.checkNotNullExpressionValue(request, "request(...)");
        Request requestBuild = request.newBuilder().header(RequestInterceptor.CONTENT_TYPE, HttpConstants.ContentTypes.JSON).header("accept", "*/*").header("user-agent", "EG Clickstream SDK Android/0.0.1").method(request.method(), request.body()).build();
        Intrinsics.checkNotNullExpressionValue(requestBuild, "build(...)");
        return chain.proceed(requestBuild);
    }
}
