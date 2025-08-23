package com.expedia.bookings.http;

import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.utils.CurrentDomainSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeviceUserAgentIdInterceptor_Factory implements InterfaceC86007c<DeviceUserAgentIdInterceptor> {
    private final InterfaceC83974a<CurrentDomainSource> currentDomainSourceProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> duaidProvider;

    public DeviceUserAgentIdInterceptor_Factory(InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a, InterfaceC83974a<CurrentDomainSource> interfaceC83974a2) {
        this.duaidProvider = interfaceC83974a;
        this.currentDomainSourceProvider = interfaceC83974a2;
    }

    public static DeviceUserAgentIdInterceptor_Factory create(InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a, InterfaceC83974a<CurrentDomainSource> interfaceC83974a2) {
        return new DeviceUserAgentIdInterceptor_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static DeviceUserAgentIdInterceptor newInstance(DeviceUserAgentIdProvider deviceUserAgentIdProvider, CurrentDomainSource currentDomainSource) {
        return new DeviceUserAgentIdInterceptor(deviceUserAgentIdProvider, currentDomainSource);
    }

    @Override // xt3.InterfaceC83974a
    public DeviceUserAgentIdInterceptor get() {
        return newInstance(this.duaidProvider.get(), this.currentDomainSourceProvider.get());
    }
}
