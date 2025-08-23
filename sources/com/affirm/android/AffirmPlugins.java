package com.affirm.android;

import android.webkit.CookieManager;
import androidx.annotation.NonNull;
import com.affirm.android.Affirm;
import com.affirm.android.model.AffirmAdapterFactory;
import com.affirm.android.model.CardDetailsInner;
import com.expedia.bookings.utils.Constants;
import com.google.gson.C19427e;
import com.google.gson.C19428f;
import io.ably.lib.http.HttpConstants;
import java.util.concurrent.TimeUnit;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes12.dex */
public class AffirmPlugins {
    private static final Object LOCK = new Object();
    private static AffirmPlugins instance;
    private CardDetailsInner cardDetailsInner;
    private Affirm.Configuration configuration;
    private C19427e gson;
    private AffirmHttpClient restClient;

    public AffirmPlugins(@NonNull Affirm.Configuration configuration) {
        this.configuration = configuration;
    }

    /* renamed from: a */
    public static /* synthetic */ Response m34700a(AffirmPlugins affirmPlugins, Interceptor.Chain chain) {
        affirmPlugins.getClass();
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        builderNewBuilder.addHeader(HttpConstants.Headers.ACCEPT, HttpConstants.ContentTypes.JSON);
        builderNewBuilder.addHeader(HttpConstants.Headers.CONTENT_TYPE, HttpConstants.ContentTypes.JSON);
        builderNewBuilder.addHeader("Affirm-User-Agent", "Affirm-Android-SDK");
        builderNewBuilder.addHeader("Affirm-User-Agent-Version", BuildConfig.VERSION_NAME);
        String cookie = CookieManager.getInstance().getCookie(Constants.HTTPS_PREFIX + affirmPlugins.promoUrl());
        if (cookie != null) {
            builderNewBuilder.addHeader("Cookie", cookie);
        }
        return chain.proceed(builderNewBuilder.build());
    }

    public static AffirmPlugins get() {
        AffirmPlugins affirmPlugins;
        synchronized (LOCK) {
            affirmPlugins = instance;
        }
        return affirmPlugins;
    }

    public static void initialize(@NonNull Affirm.Configuration configuration) {
        set(new AffirmPlugins(configuration));
    }

    public static void reset() {
        synchronized (LOCK) {
            instance = null;
        }
    }

    private static void set(@NonNull AffirmPlugins affirmPlugins) {
        synchronized (LOCK) {
            try {
                if (instance != null) {
                    throw new IllegalStateException("AffirmPlugins is already initialized");
                }
                instance = affirmPlugins;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public String cardTip() {
        return this.configuration.cardTip;
    }

    public String checkoutUrl() {
        return this.configuration.environment.checkoutUrl();
    }

    public String countryCode() {
        return this.configuration.countryCode;
    }

    public Affirm.Environment environment() {
        return this.configuration.environment;
    }

    public String environmentName() {
        return this.configuration.environment.name();
    }

    public CardDetailsInner getCachedCardDetails() {
        return this.cardDetailsInner;
    }

    public Affirm.Configuration getConfiguration() {
        return this.configuration;
    }

    public synchronized C19427e gson() {
        try {
            if (this.gson == null) {
                this.gson = new C19428f().m53938f(AffirmAdapterFactory.create()).m53935c();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return this.gson;
    }

    public String invalidCheckoutRedirectUrl() {
        return this.configuration.environment.invalidCheckoutRedirectUrl();
    }

    public String jsUrl() {
        return this.configuration.environment.jsUrl();
    }

    public String locale() {
        return this.configuration.locale;
    }

    public String merchantName() {
        return this.configuration.merchantName;
    }

    public String promoUrl() {
        return this.configuration.environment.promoUrl(countryCode());
    }

    public String publicKey() {
        return this.configuration.publicKey;
    }

    public synchronized AffirmHttpClient restClient() {
        try {
            if (this.restClient == null) {
                OkHttpClient.Builder builder = new OkHttpClient.Builder();
                builder.interceptors().add(0, new Interceptor() { // from class: com.affirm.android.f
                    @Override // okhttp3.Interceptor
                    public final Response intercept(Interceptor.Chain chain) {
                        return AffirmPlugins.m34700a(this.f43510a, chain);
                    }
                });
                TimeUnit timeUnit = TimeUnit.SECONDS;
                builder.connectTimeout(5L, timeUnit);
                builder.readTimeout(30L, timeUnit);
                builder.followRedirects(false);
                this.restClient = AffirmHttpClient.createClient(builder);
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return this.restClient;
    }

    public void setCacheCardDetails(CardDetailsInner cardDetailsInner) {
        this.cardDetailsInner = cardDetailsInner;
    }

    public void setConfiguration(Affirm.Configuration configuration) {
        this.configuration = configuration;
    }

    public String trackerUrl() {
        return this.configuration.environment.trackerUrl(countryCode());
    }
}
