package com.expedia.bookings.interceptors;

import com.expedia.appstatus.AppStatusProvider;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* compiled from: OfflineRequestHeaderInterceptor.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/interceptors/OfflineRequestHeaderInterceptor;", "Lokhttp3/Interceptor;", "appStatusProvider", "Lcom/expedia/appstatus/AppStatusProvider;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/appstatus/AppStatusProvider;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "intercept", "Lokhttp3/Response;", Constants.HOTEL_FILTER_CHAIN, "Lokhttp3/Interceptor$Chain;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class OfflineRequestHeaderInterceptor implements Interceptor {
    public static final int $stable = 8;

    @NotNull
    private final AppStatusProvider appStatusProvider;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public OfflineRequestHeaderInterceptor(@NotNull AppStatusProvider appStatusProvider, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(appStatusProvider, "appStatusProvider");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.appStatusProvider = appStatusProvider;
        this.tnLEvaluator = tnLEvaluator;
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        String str = null;
        if (TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.ANALYTICS_HEADER_REQUEST_MODE, false, 2, null)) {
            if (this.appStatusProvider.isOffline()) {
                str = "offline";
            } else if (this.appStatusProvider.isAppInBackground()) {
                str = "background";
            }
            if (str != null) {
                builderNewBuilder.addHeader("x-request-mode", str);
            }
        }
        return chain.proceed(builderNewBuilder.build());
    }
}
