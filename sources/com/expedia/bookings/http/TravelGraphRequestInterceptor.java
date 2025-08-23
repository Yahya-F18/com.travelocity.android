package com.expedia.bookings.http;

import android.content.Context;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.ServicesUtil;
import com.expedia.bookings.utils.Strings;
import io.ably.lib.realtime.Presence;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelGraphRequestInterceptor.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/http/TravelGraphRequestInterceptor;", "Lokhttp3/Interceptor;", "context", "Landroid/content/Context;", "endpointProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "<init>", "(Landroid/content/Context;Lcom/expedia/bookings/server/EndpointProviderInterface;)V", "intercept", "Lokhttp3/Response;", Constants.HOTEL_FILTER_CHAIN, "Lokhttp3/Interceptor$Chain;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TravelGraphRequestInterceptor implements Interceptor {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final EndpointProviderInterface endpointProvider;

    public TravelGraphRequestInterceptor(@NotNull Context context, @NotNull EndpointProviderInterface endpointProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        this.context = context;
        this.endpointProvider = endpointProvider;
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        HttpUrl.Builder builderNewBuilder = chain.request().url().newBuilder();
        Request.Builder builderNewBuilder2 = chain.request().newBuilder();
        builderNewBuilder.setEncodedQueryParameter(Presence.GET_CLIENTID, ServicesUtil.getTravelGraphClientId(this.context));
        String strGenerateLangId = ServicesUtil.generateLangId(this.context);
        if (Strings.isNotEmpty(strGenerateLangId)) {
            builderNewBuilder.addEncodedQueryParameter("langId", strGenerateLangId);
        }
        builderNewBuilder2.url(builderNewBuilder.build());
        String travelGraphToken = ServicesUtil.getTravelGraphToken(this.context, this.endpointProvider.getEndPoint());
        Intrinsics.checkNotNullExpressionValue(travelGraphToken, "getTravelGraphToken(...)");
        builderNewBuilder2.addHeader("client-token", travelGraphToken);
        return chain.proceed(builderNewBuilder2.build());
    }
}
