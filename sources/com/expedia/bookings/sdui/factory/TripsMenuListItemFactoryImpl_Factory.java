package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.data.DrawableResIdHolderFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsMenuListItemFactoryImpl_Factory implements InterfaceC86007c<TripsMenuListItemFactoryImpl> {
    private final InterfaceC83974a<EGClickListenerFactory> clickListenerFactoryProvider;
    private final InterfaceC83974a<DrawableResIdHolderFactory> iconFactoryProvider;

    public TripsMenuListItemFactoryImpl_Factory(InterfaceC83974a<EGClickListenerFactory> interfaceC83974a, InterfaceC83974a<DrawableResIdHolderFactory> interfaceC83974a2) {
        this.clickListenerFactoryProvider = interfaceC83974a;
        this.iconFactoryProvider = interfaceC83974a2;
    }

    public static TripsMenuListItemFactoryImpl_Factory create(InterfaceC83974a<EGClickListenerFactory> interfaceC83974a, InterfaceC83974a<DrawableResIdHolderFactory> interfaceC83974a2) {
        return new TripsMenuListItemFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TripsMenuListItemFactoryImpl newInstance(EGClickListenerFactory eGClickListenerFactory, DrawableResIdHolderFactory drawableResIdHolderFactory) {
        return new TripsMenuListItemFactoryImpl(eGClickListenerFactory, drawableResIdHolderFactory);
    }

    @Override // xt3.InterfaceC83974a
    public TripsMenuListItemFactoryImpl get() {
        return newInstance(this.clickListenerFactoryProvider.get(), this.iconFactoryProvider.get());
    }
}
