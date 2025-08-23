package com.expedia.bookings.sharedui;

import com.expedia.bookings.androidcommon.cookiemanagement.EGReadWriteCookieJar;
import com.expedia.bookings.server.BexInterceptor;
import com.expedia.bookings.server.BexInterceptors;
import com.expedia.bookings.utils.OKHttpClientFactory;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74584p;

/* compiled from: ExpediaHttpClientProvider.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B7\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/sharedui/ExpediaHttpClientProvider;", "Ltz2/p;", "Lcom/expedia/bookings/utils/OKHttpClientFactory;", "clientFactory", "Lokhttp3/Interceptor;", "interceptor", "uISPrimeMergeTraceIdInterceptorProvider", "packagesMergeTraceIdInterceptorProvider", "Lcom/expedia/bookings/androidcommon/cookiemanagement/EGReadWriteCookieJar;", "egReadWriteCookieJar", "<init>", "(Lcom/expedia/bookings/utils/OKHttpClientFactory;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Lcom/expedia/bookings/androidcommon/cookiemanagement/EGReadWriteCookieJar;)V", "", "", "headers", "Lokhttp3/OkHttpClient;", "getHttpClient", "(Ljava/util/Map;)Lokhttp3/OkHttpClient;", "Lcom/expedia/bookings/utils/OKHttpClientFactory;", "Lokhttp3/Interceptor;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/EGReadWriteCookieJar;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ExpediaHttpClientProvider implements InterfaceC74584p {
    public static final int $stable = 8;

    @NotNull
    private final OKHttpClientFactory clientFactory;

    @NotNull
    private final EGReadWriteCookieJar egReadWriteCookieJar;

    @NotNull
    private final Interceptor interceptor;

    @NotNull
    private final Interceptor packagesMergeTraceIdInterceptorProvider;

    @NotNull
    private final Interceptor uISPrimeMergeTraceIdInterceptorProvider;

    public ExpediaHttpClientProvider(@NotNull OKHttpClientFactory clientFactory, @BexInterceptor(BexInterceptors.GQL_INFO) @NotNull Interceptor interceptor, @BexInterceptor(BexInterceptors.UIS_PRIME_MERGE) @NotNull Interceptor uISPrimeMergeTraceIdInterceptorProvider, @BexInterceptor(BexInterceptors.PACKAGE_UIS_PRIME_MERGE) @NotNull Interceptor packagesMergeTraceIdInterceptorProvider, @NotNull EGReadWriteCookieJar egReadWriteCookieJar) {
        Intrinsics.checkNotNullParameter(clientFactory, "clientFactory");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(uISPrimeMergeTraceIdInterceptorProvider, "uISPrimeMergeTraceIdInterceptorProvider");
        Intrinsics.checkNotNullParameter(packagesMergeTraceIdInterceptorProvider, "packagesMergeTraceIdInterceptorProvider");
        Intrinsics.checkNotNullParameter(egReadWriteCookieJar, "egReadWriteCookieJar");
        this.clientFactory = clientFactory;
        this.interceptor = interceptor;
        this.uISPrimeMergeTraceIdInterceptorProvider = uISPrimeMergeTraceIdInterceptorProvider;
        this.packagesMergeTraceIdInterceptorProvider = packagesMergeTraceIdInterceptorProvider;
        this.egReadWriteCookieJar = egReadWriteCookieJar;
    }

    @Override // tz2.InterfaceC74584p
    @NotNull
    public OkHttpClient getHttpClient(@NotNull Map<String, String> headers) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        return this.clientFactory.getOkHttpClient(this.egReadWriteCookieJar).newBuilder().addInterceptor(this.interceptor).addInterceptor(this.uISPrimeMergeTraceIdInterceptorProvider).addInterceptor(this.packagesMergeTraceIdInterceptorProvider).build();
    }
}
