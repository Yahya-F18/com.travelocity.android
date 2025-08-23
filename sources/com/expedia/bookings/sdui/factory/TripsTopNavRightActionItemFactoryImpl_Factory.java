package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.data.DrawableResIdHolderFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsTopNavRightActionItemFactoryImpl_Factory implements InterfaceC86007c<TripsTopNavRightActionItemFactoryImpl> {
    private final InterfaceC83974a<EGClickListenerFactory> clickListenerFactoryProvider;
    private final InterfaceC83974a<DrawableResIdHolderFactory> drawableResIdHolderFactoryProvider;

    public TripsTopNavRightActionItemFactoryImpl_Factory(InterfaceC83974a<EGClickListenerFactory> interfaceC83974a, InterfaceC83974a<DrawableResIdHolderFactory> interfaceC83974a2) {
        this.clickListenerFactoryProvider = interfaceC83974a;
        this.drawableResIdHolderFactoryProvider = interfaceC83974a2;
    }

    public static TripsTopNavRightActionItemFactoryImpl_Factory create(InterfaceC83974a<EGClickListenerFactory> interfaceC83974a, InterfaceC83974a<DrawableResIdHolderFactory> interfaceC83974a2) {
        return new TripsTopNavRightActionItemFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TripsTopNavRightActionItemFactoryImpl newInstance(EGClickListenerFactory eGClickListenerFactory, DrawableResIdHolderFactory drawableResIdHolderFactory) {
        return new TripsTopNavRightActionItemFactoryImpl(eGClickListenerFactory, drawableResIdHolderFactory);
    }

    @Override // xt3.InterfaceC83974a
    public TripsTopNavRightActionItemFactoryImpl get() {
        return newInstance(this.clickListenerFactoryProvider.get(), this.drawableResIdHolderFactoryProvider.get());
    }
}
