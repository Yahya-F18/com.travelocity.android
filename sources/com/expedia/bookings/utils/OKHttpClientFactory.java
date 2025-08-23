package com.expedia.bookings.utils;

import android.content.Context;
import com.expedia.bookings.http.CaptchaRedirectInterceptor;
import com.expedia.bookings.server.EndpointProviderInterface;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Cache;
import okhttp3.CookieJar;
import okhttp3.EventListener;
import okhttp3.Interceptor;
import org.jetbrains.annotations.NotNull;

/* compiled from: OKHttpClientFactory.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0014BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/utils/OKHttpClientFactory;", "Lcom/expedia/bookings/utils/SecureOKHttpClientFactory;", "context", "Landroid/content/Context;", "cookieJar", "Lokhttp3/CookieJar;", "cache", "Lokhttp3/Cache;", "endpointProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "captchaRedirectInterceptor", "Lcom/expedia/bookings/http/CaptchaRedirectInterceptor;", "listOfInterceptor", "", "Lokhttp3/Interceptor;", "listOfNetworkInterceptor", "eventListenerFactory", "Lokhttp3/EventListener$Factory;", "<init>", "(Landroid/content/Context;Lokhttp3/CookieJar;Lokhttp3/Cache;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/http/CaptchaRedirectInterceptor;Ljava/util/List;Ljava/util/List;Lokhttp3/EventListener$Factory;)V", "Builder", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class OKHttpClientFactory extends SecureOKHttpClientFactory {
    public static final int $stable = 0;

    /* compiled from: OKHttpClientFactory.kt */
    @Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\rJ\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0012J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0012J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u000fJ\u0006\u0010\u0019\u001a\u00020\u001aR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/utils/OKHttpClientFactory$Builder;", "", "<init>", "()V", "cookieJar", "Lokhttp3/CookieJar;", "context", "Landroid/content/Context;", "cache", "Lokhttp3/Cache;", "endpointProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "captchaRedirectInterceptor", "Lcom/expedia/bookings/http/CaptchaRedirectInterceptor;", "eventListenerFactory", "Lokhttp3/EventListener$Factory;", "listOfInterceptor", "", "Lokhttp3/Interceptor;", "listOfNetworkInterceptor", "interceptor", "addInterceptor", "addNetworkInterceptor", "setEventListenerFactory", "eventFactory", "build", "Lcom/expedia/bookings/utils/OKHttpClientFactory;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Builder {
        public static final int $stable = 8;
        private Cache cache;
        private CaptchaRedirectInterceptor captchaRedirectInterceptor;
        private Context context;
        private CookieJar cookieJar;
        private EndpointProviderInterface endpointProvider;
        private EventListener.Factory eventListenerFactory;

        @NotNull
        private List<Interceptor> listOfInterceptor = new ArrayList();

        @NotNull
        private List<Interceptor> listOfNetworkInterceptor = new ArrayList();

        @NotNull
        public final Builder addInterceptor(@NotNull Interceptor interceptor) {
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            this.listOfInterceptor.add(interceptor);
            return this;
        }

        @NotNull
        public final Builder addNetworkInterceptor(@NotNull Interceptor interceptor) {
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            this.listOfNetworkInterceptor.add(interceptor);
            return this;
        }

        @NotNull
        public final OKHttpClientFactory build() {
            Context context = this.context;
            CaptchaRedirectInterceptor captchaRedirectInterceptor = null;
            if (context == null) {
                Intrinsics.m123828w("context");
                context = null;
            }
            CookieJar cookieJar = this.cookieJar;
            if (cookieJar == null) {
                Intrinsics.m123828w("cookieJar");
                cookieJar = null;
            }
            Cache cache = this.cache;
            if (cache == null) {
                Intrinsics.m123828w("cache");
                cache = null;
            }
            EndpointProviderInterface endpointProviderInterface = this.endpointProvider;
            if (endpointProviderInterface == null) {
                Intrinsics.m123828w("endpointProvider");
                endpointProviderInterface = null;
            }
            CaptchaRedirectInterceptor captchaRedirectInterceptor2 = this.captchaRedirectInterceptor;
            if (captchaRedirectInterceptor2 == null) {
                Intrinsics.m123828w("captchaRedirectInterceptor");
            } else {
                captchaRedirectInterceptor = captchaRedirectInterceptor2;
            }
            return new OKHttpClientFactory(context, cookieJar, cache, endpointProviderInterface, captchaRedirectInterceptor, this.listOfInterceptor, this.listOfNetworkInterceptor, this.eventListenerFactory);
        }

        @NotNull
        public final Builder cache(@NotNull Cache cache) {
            Intrinsics.checkNotNullParameter(cache, "cache");
            this.cache = cache;
            return this;
        }

        @NotNull
        public final Builder captchaRedirectInterceptor(@NotNull CaptchaRedirectInterceptor interceptor) {
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            this.captchaRedirectInterceptor = interceptor;
            return this;
        }

        @NotNull
        public final Builder context(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.context = context;
            return this;
        }

        @NotNull
        public final Builder cookieJar(@NotNull CookieJar cookieJar) {
            Intrinsics.checkNotNullParameter(cookieJar, "cookieJar");
            this.cookieJar = cookieJar;
            return this;
        }

        @NotNull
        public final Builder endpointProvider(@NotNull EndpointProviderInterface endpointProvider) {
            Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
            this.endpointProvider = endpointProvider;
            return this;
        }

        @NotNull
        public final Builder setEventListenerFactory(@NotNull EventListener.Factory eventFactory) {
            Intrinsics.checkNotNullParameter(eventFactory, "eventFactory");
            this.eventListenerFactory = eventFactory;
            return this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OKHttpClientFactory(@NotNull Context context, @NotNull CookieJar cookieJar, @NotNull Cache cache, @NotNull EndpointProviderInterface endpointProvider, @NotNull CaptchaRedirectInterceptor captchaRedirectInterceptor, @NotNull List<Interceptor> listOfInterceptor, @NotNull List<Interceptor> listOfNetworkInterceptor, EventListener.Factory factory) {
        super(context, cookieJar, cache, endpointProvider, captchaRedirectInterceptor, listOfInterceptor, listOfNetworkInterceptor, factory);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cookieJar, "cookieJar");
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(captchaRedirectInterceptor, "captchaRedirectInterceptor");
        Intrinsics.checkNotNullParameter(listOfInterceptor, "listOfInterceptor");
        Intrinsics.checkNotNullParameter(listOfNetworkInterceptor, "listOfNetworkInterceptor");
    }
}
