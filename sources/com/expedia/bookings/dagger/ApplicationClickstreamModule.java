package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.analytics.clickstream.ClickstreamAppContextProvider;
import com.expedia.bookings.androidcommon.cookiemanagement.EGReadOnlyCookieJar;
import com.expedia.bookings.interceptors.OfflineRequestHeaderInterceptor;
import com.expedia.bookings.server.BexInterceptor;
import com.expedia.bookings.server.BexInterceptors;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.cars.utils.CarsTestingTags;
import com.p063eg.clickstream.Clickstream;
import com.p063eg.clickstream.ClickstreamApplicationDataProvider;
import com.p063eg.clickstream.DataCaptureTracker;
import com.p063eg.clickstream.Tracker;
import com.p063eg.clickstream.dagger.components.ClickstreamComponent;
import com.p063eg.clickstream.dagger.components.DaggerClickstreamComponent;
import com.p063eg.clickstream.debugger.EventValidator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

/* compiled from: ApplicationClickstreamModule.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0007J*\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0001\u0010\u0016\u001a\u00020\u0017H\u0007J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0007H\u0007J,\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0001\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020 2\b\b\u0001\u0010\u0011\u001a\u00020\u0010H\u0007J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0007H\u0007J\u0010\u0010$\u001a\u00020%2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006&"}, m122960d2 = {"Lcom/expedia/bookings/dagger/ApplicationClickstreamModule;", "", "<init>", "()V", "provideEventValidator", "Lcom/eg/clickstream/debugger/EventValidator;", "clickstreamComponent", "Lcom/eg/clickstream/dagger/components/ClickstreamComponent;", "provideSubdomain", "", "endpointProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "provideApplicationDataProvider", "Lcom/eg/clickstream/ClickstreamApplicationDataProvider;", "impl", "provideOkHttpClient", "Lokhttp3/OkHttpClient;", "okHttpClient", "interceptor", "Lokhttp3/Interceptor;", "cookieJar", "Lcom/expedia/bookings/androidcommon/cookiemanagement/EGReadOnlyCookieJar;", "offlineRequestHeaderInterceptor", "Lcom/expedia/bookings/interceptors/OfflineRequestHeaderInterceptor;", "provideDataCaptureTracker", "Lcom/eg/clickstream/DataCaptureTracker;", "clickStream", "provideClickstreamComponent", "clickstreamAppContextProvider", "Lcom/expedia/analytics/clickstream/ClickstreamAppContextProvider;", "subdomain", "context", "Landroid/content/Context;", "providesClickStream", "Lcom/eg/clickstream/Clickstream;", CarsTestingTags.CHECKBOX_COMPONENT, "provideClickstreamTracker", "Lcom/eg/clickstream/Tracker;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ApplicationClickstreamModule {
    public static final int $stable = 0;

    @NotNull
    public final ClickstreamApplicationDataProvider provideApplicationDataProvider(@NotNull ClickstreamApplicationDataProvider impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final ClickstreamComponent provideClickstreamComponent(@NotNull ClickstreamAppContextProvider clickstreamAppContextProvider, @NotNull String subdomain, @NotNull Context context, @NotNull OkHttpClient okHttpClient) {
        Intrinsics.checkNotNullParameter(clickstreamAppContextProvider, "clickstreamAppContextProvider");
        Intrinsics.checkNotNullParameter(subdomain, "subdomain");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        return DaggerClickstreamComponent.factory().create(clickstreamAppContextProvider, clickstreamAppContextProvider, subdomain, context, okHttpClient);
    }

    @NotNull
    public final Tracker provideClickstreamTracker(@NotNull ClickstreamComponent clickstreamComponent) {
        Intrinsics.checkNotNullParameter(clickstreamComponent, "clickstreamComponent");
        return clickstreamComponent.clickstreamTracker();
    }

    @NotNull
    public final DataCaptureTracker provideDataCaptureTracker(@NotNull ClickstreamComponent clickStream) {
        Intrinsics.checkNotNullParameter(clickStream, "clickStream");
        return clickStream.dataCaptureTracker();
    }

    @NotNull
    public final EventValidator provideEventValidator(@NotNull ClickstreamComponent clickstreamComponent) {
        Intrinsics.checkNotNullParameter(clickstreamComponent, "clickstreamComponent");
        return clickstreamComponent.eventValidator();
    }

    @NotNull
    public final OkHttpClient provideOkHttpClient(@NotNull OkHttpClient okHttpClient, @NotNull Interceptor interceptor, @NotNull EGReadOnlyCookieJar cookieJar, @BexInterceptor(BexInterceptors.OFFLINE_REQUEST_HEADER) @NotNull OfflineRequestHeaderInterceptor offlineRequestHeaderInterceptor) {
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(cookieJar, "cookieJar");
        Intrinsics.checkNotNullParameter(offlineRequestHeaderInterceptor, "offlineRequestHeaderInterceptor");
        return okHttpClient.newBuilder().cookieJar(cookieJar).addInterceptor(interceptor).addInterceptor(offlineRequestHeaderInterceptor).build();
    }

    @NotNull
    public final String provideSubdomain(@NotNull EndpointProviderInterface endpointProvider) {
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        return endpointProvider.getE3EndpointUrl();
    }

    @NotNull
    public final Clickstream providesClickStream(@NotNull ClickstreamComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        return component.clickstream();
    }
}
