package com.expedia.bookings.analyticsServiceUtils;

import com.expedia.bookings.androidcommon.cookiemanagement.CookieManagementRefactorFeatureController;
import com.expedia.bookings.androidcommon.cookiemanagement.EGCookieHandler;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.tracking.SimpleEventLogger;
import com.expedia.bookings.utils.PersistentCookieManager;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AnalyticsServiceUtils_Factory implements InterfaceC86007c<AnalyticsServiceUtils> {
    private final InterfaceC83974a<AnalyticsTrackingUtils> analyticsUtilsProvider;
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<CookieManagementRefactorFeatureController> cookieManagementRefactorFeatureControllerProvider;
    private final InterfaceC83974a<PersistentCookieManager> cookieManagerProvider;
    private final InterfaceC83974a<EGCookieHandler> egCookieHandlerProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<InterfaceC84103o0> ioScopeProvider;
    private final InterfaceC83974a<SimpleEventLogger> simpleEventLoggerProvider;

    public AnalyticsServiceUtils_Factory(InterfaceC83974a<PersistentCookieManager> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<AnalyticsTrackingUtils> interfaceC83974a3, InterfaceC83974a<SimpleEventLogger> interfaceC83974a4, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a5, InterfaceC83974a<BuildConfigProvider> interfaceC83974a6, InterfaceC83974a<EGCookieHandler> interfaceC83974a7, InterfaceC83974a<CookieManagementRefactorFeatureController> interfaceC83974a8) {
        this.cookieManagerProvider = interfaceC83974a;
        this.endpointProvider = interfaceC83974a2;
        this.analyticsUtilsProvider = interfaceC83974a3;
        this.simpleEventLoggerProvider = interfaceC83974a4;
        this.ioScopeProvider = interfaceC83974a5;
        this.buildConfigProvider = interfaceC83974a6;
        this.egCookieHandlerProvider = interfaceC83974a7;
        this.cookieManagementRefactorFeatureControllerProvider = interfaceC83974a8;
    }

    public static AnalyticsServiceUtils_Factory create(InterfaceC83974a<PersistentCookieManager> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<AnalyticsTrackingUtils> interfaceC83974a3, InterfaceC83974a<SimpleEventLogger> interfaceC83974a4, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a5, InterfaceC83974a<BuildConfigProvider> interfaceC83974a6, InterfaceC83974a<EGCookieHandler> interfaceC83974a7, InterfaceC83974a<CookieManagementRefactorFeatureController> interfaceC83974a8) {
        return new AnalyticsServiceUtils_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static AnalyticsServiceUtils newInstance(PersistentCookieManager persistentCookieManager, EndpointProviderInterface endpointProviderInterface, AnalyticsTrackingUtils analyticsTrackingUtils, SimpleEventLogger simpleEventLogger, InterfaceC84103o0 interfaceC84103o0, BuildConfigProvider buildConfigProvider, EGCookieHandler eGCookieHandler, CookieManagementRefactorFeatureController cookieManagementRefactorFeatureController) {
        return new AnalyticsServiceUtils(persistentCookieManager, endpointProviderInterface, analyticsTrackingUtils, simpleEventLogger, interfaceC84103o0, buildConfigProvider, eGCookieHandler, cookieManagementRefactorFeatureController);
    }

    @Override // xt3.InterfaceC83974a
    public AnalyticsServiceUtils get() {
        return newInstance(this.cookieManagerProvider.get(), this.endpointProvider.get(), this.analyticsUtilsProvider.get(), this.simpleEventLoggerProvider.get(), this.ioScopeProvider.get(), this.buildConfigProvider.get(), this.egCookieHandlerProvider.get(), this.cookieManagementRefactorFeatureControllerProvider.get());
    }
}
