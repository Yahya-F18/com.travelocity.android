package com.expedia.bookings.tnl;

import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ExperimentsProvider_Factory implements InterfaceC86007c<ExperimentsProvider> {
    private final InterfaceC83974a<DeviceUserAgentIdProvider> uuidProvider;

    public ExperimentsProvider_Factory(InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a) {
        this.uuidProvider = interfaceC83974a;
    }

    public static ExperimentsProvider_Factory create(InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a) {
        return new ExperimentsProvider_Factory(interfaceC83974a);
    }

    public static ExperimentsProvider newInstance(DeviceUserAgentIdProvider deviceUserAgentIdProvider) {
        return new ExperimentsProvider(deviceUserAgentIdProvider);
    }

    @Override // xt3.InterfaceC83974a
    public ExperimentsProvider get() {
        return newInstance(this.uuidProvider.get());
    }
}
