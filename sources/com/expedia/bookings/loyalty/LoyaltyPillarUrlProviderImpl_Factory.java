package com.expedia.bookings.loyalty;

import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.server.EndpointProviderInterface;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LoyaltyPillarUrlProviderImpl_Factory implements InterfaceC86007c<LoyaltyPillarUrlProviderImpl> {
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<UserState> userStateSourceProvider;

    public LoyaltyPillarUrlProviderImpl_Factory(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2, InterfaceC83974a<BuildConfigProvider> interfaceC83974a3) {
        this.endpointProvider = interfaceC83974a;
        this.userStateSourceProvider = interfaceC83974a2;
        this.buildConfigProvider = interfaceC83974a3;
    }

    public static LoyaltyPillarUrlProviderImpl_Factory create(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2, InterfaceC83974a<BuildConfigProvider> interfaceC83974a3) {
        return new LoyaltyPillarUrlProviderImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static LoyaltyPillarUrlProviderImpl newInstance(EndpointProviderInterface endpointProviderInterface, UserState userState, BuildConfigProvider buildConfigProvider) {
        return new LoyaltyPillarUrlProviderImpl(endpointProviderInterface, userState, buildConfigProvider);
    }

    @Override // xt3.InterfaceC83974a
    public LoyaltyPillarUrlProviderImpl get() {
        return newInstance(this.endpointProvider.get(), this.userStateSourceProvider.get(), this.buildConfigProvider.get());
    }
}
