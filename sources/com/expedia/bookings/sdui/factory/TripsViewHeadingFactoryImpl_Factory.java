package com.expedia.bookings.sdui.factory;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsViewHeadingFactoryImpl_Factory implements InterfaceC86007c<TripsViewHeadingFactoryImpl> {
    private final InterfaceC83974a<TripsTopNavRightActionItemFactory> rightActionItemFactoryProvider;

    public TripsViewHeadingFactoryImpl_Factory(InterfaceC83974a<TripsTopNavRightActionItemFactory> interfaceC83974a) {
        this.rightActionItemFactoryProvider = interfaceC83974a;
    }

    public static TripsViewHeadingFactoryImpl_Factory create(InterfaceC83974a<TripsTopNavRightActionItemFactory> interfaceC83974a) {
        return new TripsViewHeadingFactoryImpl_Factory(interfaceC83974a);
    }

    public static TripsViewHeadingFactoryImpl newInstance(TripsTopNavRightActionItemFactory tripsTopNavRightActionItemFactory) {
        return new TripsViewHeadingFactoryImpl(tripsTopNavRightActionItemFactory);
    }

    @Override // xt3.InterfaceC83974a
    public TripsViewHeadingFactoryImpl get() {
        return newInstance(this.rightActionItemFactoryProvider.get());
    }
}
