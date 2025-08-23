package com.expedia.bookings.itin.common.tripassist;

import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.services.TripAssistanceConsentService;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripAssistanceContentSeenRepo_Factory implements InterfaceC86007c<TripAssistanceContentSeenRepo> {
    private final InterfaceC83974a<IFetchResources> resourcesProvider;
    private final InterfaceC83974a<TripAssistanceConsentService> serviceProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;

    public TripAssistanceContentSeenRepo_Factory(InterfaceC83974a<TripAssistanceConsentService> interfaceC83974a, InterfaceC83974a<IFetchResources> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3) {
        this.serviceProvider = interfaceC83974a;
        this.resourcesProvider = interfaceC83974a2;
        this.systemEventLoggerProvider = interfaceC83974a3;
    }

    public static TripAssistanceContentSeenRepo_Factory create(InterfaceC83974a<TripAssistanceConsentService> interfaceC83974a, InterfaceC83974a<IFetchResources> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3) {
        return new TripAssistanceContentSeenRepo_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TripAssistanceContentSeenRepo newInstance(TripAssistanceConsentService tripAssistanceConsentService, IFetchResources iFetchResources, SystemEventLogger systemEventLogger) {
        return new TripAssistanceContentSeenRepo(tripAssistanceConsentService, iFetchResources, systemEventLogger);
    }

    @Override // xt3.InterfaceC83974a
    public TripAssistanceContentSeenRepo get() {
        return newInstance(this.serviceProvider.get(), this.resourcesProvider.get(), this.systemEventLoggerProvider.get());
    }
}
