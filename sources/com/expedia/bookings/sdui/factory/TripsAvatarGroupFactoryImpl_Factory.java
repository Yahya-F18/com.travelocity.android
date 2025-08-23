package com.expedia.bookings.sdui.factory;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsAvatarGroupFactoryImpl_Factory implements InterfaceC86007c<TripsAvatarGroupFactoryImpl> {
    private final InterfaceC83974a<EGClickListenerFactory> clickListenerFactoryProvider;

    public TripsAvatarGroupFactoryImpl_Factory(InterfaceC83974a<EGClickListenerFactory> interfaceC83974a) {
        this.clickListenerFactoryProvider = interfaceC83974a;
    }

    public static TripsAvatarGroupFactoryImpl_Factory create(InterfaceC83974a<EGClickListenerFactory> interfaceC83974a) {
        return new TripsAvatarGroupFactoryImpl_Factory(interfaceC83974a);
    }

    public static TripsAvatarGroupFactoryImpl newInstance(EGClickListenerFactory eGClickListenerFactory) {
        return new TripsAvatarGroupFactoryImpl(eGClickListenerFactory);
    }

    @Override // xt3.InterfaceC83974a
    public TripsAvatarGroupFactoryImpl get() {
        return newInstance(this.clickListenerFactoryProvider.get());
    }
}
