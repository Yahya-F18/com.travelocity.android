package com.expedia.bookings.utils.networklogging;

import com.expedia.bookings.utils.Constants;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.EventListener;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* compiled from: NetworkCallLoggingInterceptor.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/utils/networklogging/NetworkCallLoggingInterceptor;", "Lokhttp3/Interceptor;", "networkCallLoggingUtils", "Lcom/expedia/bookings/utils/networklogging/NetworkCallLoggingUtils;", "<init>", "(Lcom/expedia/bookings/utils/networklogging/NetworkCallLoggingUtils;)V", "intercept", "Lokhttp3/Response;", Constants.HOTEL_FILTER_CHAIN, "Lokhttp3/Interceptor$Chain;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class NetworkCallLoggingInterceptor implements Interceptor {
    public static final int $stable = 8;

    @NotNull
    private final NetworkCallLoggingUtils networkCallLoggingUtils;

    public NetworkCallLoggingInterceptor(@NotNull NetworkCallLoggingUtils networkCallLoggingUtils) {
        Intrinsics.checkNotNullParameter(networkCallLoggingUtils, "networkCallLoggingUtils");
        this.networkCallLoggingUtils = networkCallLoggingUtils;
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        if (!this.networkCallLoggingUtils.isLoggingRequired(request.headers())) {
            return chain.proceed(request);
        }
        Pair<Headers, JSONObject> pairSeparateExtrasFromHeaders = this.networkCallLoggingUtils.separateExtrasFromHeaders(request.headers());
        try {
            Response responseProceed = chain.proceed(request.newBuilder().headers(pairSeparateExtrasFromHeaders.m122970e()).build());
            ResponseBody responseBodyBody = responseProceed.body();
            BufferedSource bodySource = responseBodyBody != null ? responseBodyBody.getBodySource() : null;
            if (bodySource != null) {
                bodySource.request(Long.MAX_VALUE);
            }
            Buffer buffer = bodySource != null ? bodySource.getBuffer() : null;
            long size = buffer != null ? buffer.size() : 0L;
            EventListener eventListenerForCall = this.networkCallLoggingUtils.getEventListenerForCall(chain.call());
            NetworkCallLoggingEventListener networkCallLoggingEventListener = eventListenerForCall instanceof NetworkCallLoggingEventListener ? (NetworkCallLoggingEventListener) eventListenerForCall : null;
            if (networkCallLoggingEventListener != null) {
                networkCallLoggingEventListener.setLogMetaData(pairSeparateExtrasFromHeaders.m122971f(), size);
            }
            return responseProceed;
        } catch (IOException e14) {
            EventListener eventListenerForCall2 = this.networkCallLoggingUtils.getEventListenerForCall(chain.call());
            NetworkCallLoggingEventListener networkCallLoggingEventListener2 = eventListenerForCall2 instanceof NetworkCallLoggingEventListener ? (NetworkCallLoggingEventListener) eventListenerForCall2 : null;
            if (networkCallLoggingEventListener2 != null) {
                networkCallLoggingEventListener2.setLogMetaData(pairSeparateExtrasFromHeaders.m122971f(), 0L);
            }
            throw e14;
        }
    }
}
