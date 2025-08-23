package com.expedia.bookings.http;

import com.expedia.bookings.extensions.RequestExtensionsKt;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.CurrentDomainSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeviceUserAgentIdInterceptor.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/http/DeviceUserAgentIdInterceptor;", "Lokhttp3/Interceptor;", "duaidProvider", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "currentDomainSource", "Lcom/expedia/bookings/utils/CurrentDomainSource;", "<init>", "(Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Lcom/expedia/bookings/utils/CurrentDomainSource;)V", "intercept", "Lokhttp3/Response;", Constants.HOTEL_FILTER_CHAIN, "Lokhttp3/Interceptor$Chain;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class DeviceUserAgentIdInterceptor implements Interceptor {
    public static final int $stable = 8;

    @NotNull
    private final CurrentDomainSource currentDomainSource;

    @NotNull
    private final DeviceUserAgentIdProvider duaidProvider;

    public DeviceUserAgentIdInterceptor(@NotNull DeviceUserAgentIdProvider duaidProvider, @NotNull CurrentDomainSource currentDomainSource) {
        Intrinsics.checkNotNullParameter(duaidProvider, "duaidProvider");
        Intrinsics.checkNotNullParameter(currentDomainSource, "currentDomainSource");
        this.duaidProvider = duaidProvider;
        this.currentDomainSource = currentDomainSource;
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        if (RequestExtensionsKt.destinedForExpediaDomain(request, this.currentDomainSource)) {
            request = request.newBuilder().addHeader("Device-User-Agent-ID", this.duaidProvider.getDuaid()).build();
        }
        return chain.proceed(request);
    }
}
