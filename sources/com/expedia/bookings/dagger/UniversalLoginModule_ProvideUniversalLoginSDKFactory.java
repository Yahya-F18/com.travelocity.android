package com.expedia.bookings.dagger;

import android.content.Context;
import b03.InterfaceC5835a;
import com.expedia.bookings.universallogin.ExperienceApiConfigurationSource;
import com.expedia.bookings.universallogin.UniversalLoginAnalyticsProvider;
import com.expedia.bookings.universallogin.UniversalLoginClickStreamProvider;
import com.expedia.bookings.universallogin.UniversalLoginConfigurationSource;
import com.expedia.bookings.universallogin.UniversalLoginTelemetryProvider;
import com.expedia.bookings.universallogin.UniversalLoginTrustWidgetProvider;
import com.expedia.bookings.utils.OKHttpClientFactory;
import d23.InterfaceC21200b;
import d23.InterfaceC21201c;
import d23.InterfaceC21207i;
import t03.ULSocialLoginCredentials;
import v03.InterfaceC77010p;
import v03.InterfaceC77015u;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UniversalLoginModule_ProvideUniversalLoginSDKFactory implements InterfaceC86007c<InterfaceC5835a> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<ExperienceApiConfigurationSource> experienceApiConfigurationSourceProvider;
    private final InterfaceC83974a<InterfaceC77015u> experimentProvider;
    private final InterfaceC83974a<InterfaceC21200b> migrationProvider;
    private final UniversalLoginModule module;
    private final InterfaceC83974a<OKHttpClientFactory> okHttpClientFactoryProvider;
    private final InterfaceC83974a<InterfaceC77010p> pageLocationProvider;
    private final InterfaceC83974a<InterfaceC21201c> sharedUIProvider;
    private final InterfaceC83974a<ULSocialLoginCredentials> socialLoginCredentialsProvider;
    private final InterfaceC83974a<UniversalLoginConfigurationSource> ulConfigurationProvider;
    private final InterfaceC83974a<InterfaceC21207i> ulPerformanceTrackerProvider;
    private final InterfaceC83974a<UniversalLoginAnalyticsProvider> universalLoginAnalyticsProvider;
    private final InterfaceC83974a<UniversalLoginClickStreamProvider> universalLoginClickStreamAnalyticsProvider;
    private final InterfaceC83974a<UniversalLoginTelemetryProvider> universalLoginTelemetryProvider;
    private final InterfaceC83974a<UniversalLoginTrustWidgetProvider> universalLoginTrustWidgetProvider;

    public UniversalLoginModule_ProvideUniversalLoginSDKFactory(UniversalLoginModule universalLoginModule, InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<UniversalLoginAnalyticsProvider> interfaceC83974a2, InterfaceC83974a<UniversalLoginClickStreamProvider> interfaceC83974a3, InterfaceC83974a<UniversalLoginTelemetryProvider> interfaceC83974a4, InterfaceC83974a<UniversalLoginConfigurationSource> interfaceC83974a5, InterfaceC83974a<ExperienceApiConfigurationSource> interfaceC83974a6, InterfaceC83974a<OKHttpClientFactory> interfaceC83974a7, InterfaceC83974a<UniversalLoginTrustWidgetProvider> interfaceC83974a8, InterfaceC83974a<InterfaceC77010p> interfaceC83974a9, InterfaceC83974a<InterfaceC21207i> interfaceC83974a10, InterfaceC83974a<InterfaceC77015u> interfaceC83974a11, InterfaceC83974a<InterfaceC21201c> interfaceC83974a12, InterfaceC83974a<ULSocialLoginCredentials> interfaceC83974a13, InterfaceC83974a<InterfaceC21200b> interfaceC83974a14) {
        this.module = universalLoginModule;
        this.contextProvider = interfaceC83974a;
        this.universalLoginAnalyticsProvider = interfaceC83974a2;
        this.universalLoginClickStreamAnalyticsProvider = interfaceC83974a3;
        this.universalLoginTelemetryProvider = interfaceC83974a4;
        this.ulConfigurationProvider = interfaceC83974a5;
        this.experienceApiConfigurationSourceProvider = interfaceC83974a6;
        this.okHttpClientFactoryProvider = interfaceC83974a7;
        this.universalLoginTrustWidgetProvider = interfaceC83974a8;
        this.pageLocationProvider = interfaceC83974a9;
        this.ulPerformanceTrackerProvider = interfaceC83974a10;
        this.experimentProvider = interfaceC83974a11;
        this.sharedUIProvider = interfaceC83974a12;
        this.socialLoginCredentialsProvider = interfaceC83974a13;
        this.migrationProvider = interfaceC83974a14;
    }

    public static UniversalLoginModule_ProvideUniversalLoginSDKFactory create(UniversalLoginModule universalLoginModule, InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<UniversalLoginAnalyticsProvider> interfaceC83974a2, InterfaceC83974a<UniversalLoginClickStreamProvider> interfaceC83974a3, InterfaceC83974a<UniversalLoginTelemetryProvider> interfaceC83974a4, InterfaceC83974a<UniversalLoginConfigurationSource> interfaceC83974a5, InterfaceC83974a<ExperienceApiConfigurationSource> interfaceC83974a6, InterfaceC83974a<OKHttpClientFactory> interfaceC83974a7, InterfaceC83974a<UniversalLoginTrustWidgetProvider> interfaceC83974a8, InterfaceC83974a<InterfaceC77010p> interfaceC83974a9, InterfaceC83974a<InterfaceC21207i> interfaceC83974a10, InterfaceC83974a<InterfaceC77015u> interfaceC83974a11, InterfaceC83974a<InterfaceC21201c> interfaceC83974a12, InterfaceC83974a<ULSocialLoginCredentials> interfaceC83974a13, InterfaceC83974a<InterfaceC21200b> interfaceC83974a14) {
        return new UniversalLoginModule_ProvideUniversalLoginSDKFactory(universalLoginModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14);
    }

    public static InterfaceC5835a provideUniversalLoginSDK(UniversalLoginModule universalLoginModule, Context context, UniversalLoginAnalyticsProvider universalLoginAnalyticsProvider, UniversalLoginClickStreamProvider universalLoginClickStreamProvider, UniversalLoginTelemetryProvider universalLoginTelemetryProvider, UniversalLoginConfigurationSource universalLoginConfigurationSource, ExperienceApiConfigurationSource experienceApiConfigurationSource, OKHttpClientFactory oKHttpClientFactory, UniversalLoginTrustWidgetProvider universalLoginTrustWidgetProvider, InterfaceC77010p interfaceC77010p, InterfaceC21207i interfaceC21207i, InterfaceC77015u interfaceC77015u, InterfaceC21201c interfaceC21201c, ULSocialLoginCredentials uLSocialLoginCredentials, InterfaceC21200b interfaceC21200b) {
        return (InterfaceC5835a) C86010f.m270122e(universalLoginModule.provideUniversalLoginSDK(context, universalLoginAnalyticsProvider, universalLoginClickStreamProvider, universalLoginTelemetryProvider, universalLoginConfigurationSource, experienceApiConfigurationSource, oKHttpClientFactory, universalLoginTrustWidgetProvider, interfaceC77010p, interfaceC21207i, interfaceC77015u, interfaceC21201c, uLSocialLoginCredentials, interfaceC21200b));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC5835a get() {
        return provideUniversalLoginSDK(this.module, this.contextProvider.get(), this.universalLoginAnalyticsProvider.get(), this.universalLoginClickStreamAnalyticsProvider.get(), this.universalLoginTelemetryProvider.get(), this.ulConfigurationProvider.get(), this.experienceApiConfigurationSourceProvider.get(), this.okHttpClientFactoryProvider.get(), this.universalLoginTrustWidgetProvider.get(), this.pageLocationProvider.get(), this.ulPerformanceTrackerProvider.get(), this.experimentProvider.get(), this.sharedUIProvider.get(), this.socialLoginCredentialsProvider.get(), this.migrationProvider.get());
    }
}
