package com.expedia.bookings.sdui.factory;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsFlexContainerFactoryImpl_Factory implements InterfaceC86007c<TripsFlexContainerFactoryImpl> {
    private final InterfaceC83974a<TripsAvatarGroupFactory> tripsAvatarGroupFactoryProvider;
    private final InterfaceC83974a<TripsButtonFactory> tripsButtonFactoryProvider;
    private final InterfaceC83974a<TripsEmbeddedContentCardFactory> tripsEmbeddedContentCardFactoryProvider;

    public TripsFlexContainerFactoryImpl_Factory(InterfaceC83974a<TripsButtonFactory> interfaceC83974a, InterfaceC83974a<TripsAvatarGroupFactory> interfaceC83974a2, InterfaceC83974a<TripsEmbeddedContentCardFactory> interfaceC83974a3) {
        this.tripsButtonFactoryProvider = interfaceC83974a;
        this.tripsAvatarGroupFactoryProvider = interfaceC83974a2;
        this.tripsEmbeddedContentCardFactoryProvider = interfaceC83974a3;
    }

    public static TripsFlexContainerFactoryImpl_Factory create(InterfaceC83974a<TripsButtonFactory> interfaceC83974a, InterfaceC83974a<TripsAvatarGroupFactory> interfaceC83974a2, InterfaceC83974a<TripsEmbeddedContentCardFactory> interfaceC83974a3) {
        return new TripsFlexContainerFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TripsFlexContainerFactoryImpl newInstance(TripsButtonFactory tripsButtonFactory, TripsAvatarGroupFactory tripsAvatarGroupFactory, TripsEmbeddedContentCardFactory tripsEmbeddedContentCardFactory) {
        return new TripsFlexContainerFactoryImpl(tripsButtonFactory, tripsAvatarGroupFactory, tripsEmbeddedContentCardFactory);
    }

    @Override // xt3.InterfaceC83974a
    public TripsFlexContainerFactoryImpl get() {
        return newInstance(this.tripsButtonFactoryProvider.get(), this.tripsAvatarGroupFactoryProvider.get(), this.tripsEmbeddedContentCardFactoryProvider.get());
    }
}
