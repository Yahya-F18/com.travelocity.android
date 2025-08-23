package com.expedia.bookings.tracking;

import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.p063eg.clickstream.Tracker;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TripsTrackingImpl_Factory implements InterfaceC86007c<TripsTrackingImpl> {
    private final InterfaceC83974a<Tracker> clickStreamTrackerProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> duidProvider;
    private final InterfaceC83974a<SystemEventLogger> eventLoggerProvider;

    public TripsTrackingImpl_Factory(InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a, InterfaceC83974a<Tracker> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3) {
        this.duidProvider = interfaceC83974a;
        this.clickStreamTrackerProvider = interfaceC83974a2;
        this.eventLoggerProvider = interfaceC83974a3;
    }

    public static TripsTrackingImpl_Factory create(InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a, InterfaceC83974a<Tracker> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3) {
        return new TripsTrackingImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TripsTrackingImpl newInstance(DeviceUserAgentIdProvider deviceUserAgentIdProvider, Tracker tracker, SystemEventLogger systemEventLogger) {
        return new TripsTrackingImpl(deviceUserAgentIdProvider, tracker, systemEventLogger);
    }

    @Override // xt3.InterfaceC83974a
    public TripsTrackingImpl get() {
        return newInstance(this.duidProvider.get(), this.clickStreamTrackerProvider.get(), this.eventLoggerProvider.get());
    }
}
