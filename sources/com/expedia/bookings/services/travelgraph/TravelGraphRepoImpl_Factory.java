package com.expedia.bookings.services.travelgraph;

import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.platformfeatures.user.UserState;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TravelGraphRepoImpl_Factory implements InterfaceC86007c<TravelGraphRepoImpl> {
    private final InterfaceC83974a<AbstractC84087k0> dispatcherProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> duaidProvider;
    private final InterfaceC83974a<IPOSInfoProvider> posProvider;
    private final InterfaceC83974a<TravelGraphApi> remoteDataSourceProvider;
    private final InterfaceC83974a<UserState> userStateProvider;

    public TravelGraphRepoImpl_Factory(InterfaceC83974a<TravelGraphApi> interfaceC83974a, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a2, InterfaceC83974a<UserState> interfaceC83974a3, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a4, InterfaceC83974a<AbstractC84087k0> interfaceC83974a5) {
        this.remoteDataSourceProvider = interfaceC83974a;
        this.posProvider = interfaceC83974a2;
        this.userStateProvider = interfaceC83974a3;
        this.duaidProvider = interfaceC83974a4;
        this.dispatcherProvider = interfaceC83974a5;
    }

    public static TravelGraphRepoImpl_Factory create(InterfaceC83974a<TravelGraphApi> interfaceC83974a, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a2, InterfaceC83974a<UserState> interfaceC83974a3, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a4, InterfaceC83974a<AbstractC84087k0> interfaceC83974a5) {
        return new TravelGraphRepoImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static TravelGraphRepoImpl newInstance(TravelGraphApi travelGraphApi, IPOSInfoProvider iPOSInfoProvider, UserState userState, DeviceUserAgentIdProvider deviceUserAgentIdProvider, AbstractC84087k0 abstractC84087k0) {
        return new TravelGraphRepoImpl(travelGraphApi, iPOSInfoProvider, userState, deviceUserAgentIdProvider, abstractC84087k0);
    }

    @Override // xt3.InterfaceC83974a
    public TravelGraphRepoImpl get() {
        return newInstance(this.remoteDataSourceProvider.get(), this.posProvider.get(), this.userStateProvider.get(), this.duaidProvider.get(), this.dispatcherProvider.get());
    }
}
