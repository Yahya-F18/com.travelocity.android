package com.expedia.bookings.services.travelgraph;

import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.user.UserState;
import ws3.AbstractC80857y;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TravelGraphServices_Factory implements InterfaceC86007c<TravelGraphServices> {
    private final InterfaceC83974a<DeviceUserAgentIdProvider> duaidProvider;
    private final InterfaceC83974a<AbstractC80857y> observeOnProvider;
    private final InterfaceC83974a<AbstractC80857y> subscribeOnProvider;
    private final InterfaceC83974a<TravelGraphApi> travelGraphApiProvider;
    private final InterfaceC83974a<UserState> userStateProvider;

    public TravelGraphServices_Factory(InterfaceC83974a<TravelGraphApi> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a3, InterfaceC83974a<AbstractC80857y> interfaceC83974a4, InterfaceC83974a<AbstractC80857y> interfaceC83974a5) {
        this.travelGraphApiProvider = interfaceC83974a;
        this.userStateProvider = interfaceC83974a2;
        this.duaidProvider = interfaceC83974a3;
        this.observeOnProvider = interfaceC83974a4;
        this.subscribeOnProvider = interfaceC83974a5;
    }

    public static TravelGraphServices_Factory create(InterfaceC83974a<TravelGraphApi> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a3, InterfaceC83974a<AbstractC80857y> interfaceC83974a4, InterfaceC83974a<AbstractC80857y> interfaceC83974a5) {
        return new TravelGraphServices_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static TravelGraphServices newInstance(TravelGraphApi travelGraphApi, UserState userState, DeviceUserAgentIdProvider deviceUserAgentIdProvider, AbstractC80857y abstractC80857y, AbstractC80857y abstractC80857y2) {
        return new TravelGraphServices(travelGraphApi, userState, deviceUserAgentIdProvider, abstractC80857y, abstractC80857y2);
    }

    @Override // xt3.InterfaceC83974a
    public TravelGraphServices get() {
        return newInstance(this.travelGraphApiProvider.get(), this.userStateProvider.get(), this.duaidProvider.get(), this.observeOnProvider.get(), this.subscribeOnProvider.get());
    }
}
