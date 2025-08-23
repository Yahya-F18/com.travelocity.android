package com.expedia.bookings.dagger;

import com.expedia.bookings.analytics.AnalyticsLogger;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideEGTripsAnalyticsLoggerFactory implements InterfaceC86007c<AnalyticsLogger> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideEGTripsAnalyticsLoggerFactory INSTANCE = new AppModule_ProvideEGTripsAnalyticsLoggerFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideEGTripsAnalyticsLoggerFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AnalyticsLogger provideEGTripsAnalyticsLogger() {
        return (AnalyticsLogger) C86010f.m270122e(AppModule.INSTANCE.provideEGTripsAnalyticsLogger());
    }

    @Override // xt3.InterfaceC83974a
    public AnalyticsLogger get() {
        return provideEGTripsAnalyticsLogger();
    }
}
