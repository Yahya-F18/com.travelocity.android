package com.expedia.analytics.legacy.uisprime;

import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class UISPrimeAbacusDataMapperImpl_Factory implements InterfaceC86007c<UISPrimeAbacusDataMapperImpl> {
    private final InterfaceC83974a<DeviceUserAgentIdProvider> duaidProvider;

    public UISPrimeAbacusDataMapperImpl_Factory(InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a) {
        this.duaidProvider = interfaceC83974a;
    }

    public static UISPrimeAbacusDataMapperImpl_Factory create(InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a) {
        return new UISPrimeAbacusDataMapperImpl_Factory(interfaceC83974a);
    }

    public static UISPrimeAbacusDataMapperImpl newInstance(DeviceUserAgentIdProvider deviceUserAgentIdProvider) {
        return new UISPrimeAbacusDataMapperImpl(deviceUserAgentIdProvider);
    }

    @Override // xt3.InterfaceC83974a
    public UISPrimeAbacusDataMapperImpl get() {
        return newInstance(this.duaidProvider.get());
    }
}
