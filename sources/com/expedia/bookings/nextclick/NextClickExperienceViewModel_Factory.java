package com.expedia.bookings.nextclick;

import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.androidcommon.action.handler.DeepLinkEGActionHandler;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NextClickExperienceViewModel_Factory implements InterfaceC86007c<NextClickExperienceViewModel> {
    private final InterfaceC83974a<AnalyticsLogger> analyticsLoggerProvider;
    private final InterfaceC83974a<AbstractC84087k0> coroutineDispatcherProvider;
    private final InterfaceC83974a<DeepLinkEGActionHandler> deepLinkActionHandlerProvider;
    private final InterfaceC83974a<PropertyTypesOffersRepo> repoProvider;

    public NextClickExperienceViewModel_Factory(InterfaceC83974a<PropertyTypesOffersRepo> interfaceC83974a, InterfaceC83974a<DeepLinkEGActionHandler> interfaceC83974a2, InterfaceC83974a<AnalyticsLogger> interfaceC83974a3, InterfaceC83974a<AbstractC84087k0> interfaceC83974a4) {
        this.repoProvider = interfaceC83974a;
        this.deepLinkActionHandlerProvider = interfaceC83974a2;
        this.analyticsLoggerProvider = interfaceC83974a3;
        this.coroutineDispatcherProvider = interfaceC83974a4;
    }

    public static NextClickExperienceViewModel_Factory create(InterfaceC83974a<PropertyTypesOffersRepo> interfaceC83974a, InterfaceC83974a<DeepLinkEGActionHandler> interfaceC83974a2, InterfaceC83974a<AnalyticsLogger> interfaceC83974a3, InterfaceC83974a<AbstractC84087k0> interfaceC83974a4) {
        return new NextClickExperienceViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static NextClickExperienceViewModel newInstance(PropertyTypesOffersRepo propertyTypesOffersRepo, DeepLinkEGActionHandler deepLinkEGActionHandler, AnalyticsLogger analyticsLogger, AbstractC84087k0 abstractC84087k0) {
        return new NextClickExperienceViewModel(propertyTypesOffersRepo, deepLinkEGActionHandler, analyticsLogger, abstractC84087k0);
    }

    @Override // xt3.InterfaceC83974a
    public NextClickExperienceViewModel get() {
        return newInstance(this.repoProvider.get(), this.deepLinkActionHandlerProvider.get(), this.analyticsLoggerProvider.get(), this.coroutineDispatcherProvider.get());
    }
}
