package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.data.DrawableResIdHolderFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsMenuItemToggleFactoryImpl_Factory implements InterfaceC86007c<TripsMenuItemToggleFactoryImpl> {
    private final InterfaceC83974a<EGClickListenerFactory> clickListenerFactoryProvider;
    private final InterfaceC83974a<DrawableResIdHolderFactory> iconFactoryProvider;

    public TripsMenuItemToggleFactoryImpl_Factory(InterfaceC83974a<EGClickListenerFactory> interfaceC83974a, InterfaceC83974a<DrawableResIdHolderFactory> interfaceC83974a2) {
        this.clickListenerFactoryProvider = interfaceC83974a;
        this.iconFactoryProvider = interfaceC83974a2;
    }

    public static TripsMenuItemToggleFactoryImpl_Factory create(InterfaceC83974a<EGClickListenerFactory> interfaceC83974a, InterfaceC83974a<DrawableResIdHolderFactory> interfaceC83974a2) {
        return new TripsMenuItemToggleFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TripsMenuItemToggleFactoryImpl newInstance(EGClickListenerFactory eGClickListenerFactory, DrawableResIdHolderFactory drawableResIdHolderFactory) {
        return new TripsMenuItemToggleFactoryImpl(eGClickListenerFactory, drawableResIdHolderFactory);
    }

    @Override // xt3.InterfaceC83974a
    public TripsMenuItemToggleFactoryImpl get() {
        return newInstance(this.clickListenerFactoryProvider.get(), this.iconFactoryProvider.get());
    }
}
