package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsFlexContainerItemFactoryImpl_Factory implements InterfaceC86007c<SDUITripsFlexContainerItemFactoryImpl> {
    private final InterfaceC83974a<SDUITripsAvatarGroupFactory> avatarGroupFactoryProvider;
    private final InterfaceC83974a<SDUITripsButtonFactory> tripsButtonFactoryProvider;
    private final InterfaceC83974a<SDUITripsEmbeddedContentCardFactory> tripsEmbeddedContentCardFactoryProvider;

    public SDUITripsFlexContainerItemFactoryImpl_Factory(InterfaceC83974a<SDUITripsButtonFactory> interfaceC83974a, InterfaceC83974a<SDUITripsAvatarGroupFactory> interfaceC83974a2, InterfaceC83974a<SDUITripsEmbeddedContentCardFactory> interfaceC83974a3) {
        this.tripsButtonFactoryProvider = interfaceC83974a;
        this.avatarGroupFactoryProvider = interfaceC83974a2;
        this.tripsEmbeddedContentCardFactoryProvider = interfaceC83974a3;
    }

    public static SDUITripsFlexContainerItemFactoryImpl_Factory create(InterfaceC83974a<SDUITripsButtonFactory> interfaceC83974a, InterfaceC83974a<SDUITripsAvatarGroupFactory> interfaceC83974a2, InterfaceC83974a<SDUITripsEmbeddedContentCardFactory> interfaceC83974a3) {
        return new SDUITripsFlexContainerItemFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static SDUITripsFlexContainerItemFactoryImpl newInstance(SDUITripsButtonFactory sDUITripsButtonFactory, SDUITripsAvatarGroupFactory sDUITripsAvatarGroupFactory, SDUITripsEmbeddedContentCardFactory sDUITripsEmbeddedContentCardFactory) {
        return new SDUITripsFlexContainerItemFactoryImpl(sDUITripsButtonFactory, sDUITripsAvatarGroupFactory, sDUITripsEmbeddedContentCardFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsFlexContainerItemFactoryImpl get() {
        return newInstance(this.tripsButtonFactoryProvider.get(), this.avatarGroupFactoryProvider.get(), this.tripsEmbeddedContentCardFactoryProvider.get());
    }
}
