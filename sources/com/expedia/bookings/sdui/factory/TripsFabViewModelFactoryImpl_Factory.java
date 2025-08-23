package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.data.DrawableResIdHolderFactory;
import com.expedia.bookings.androidcommon.navigation.TripsActionFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsFabViewModelFactoryImpl_Factory implements InterfaceC86007c<TripsFabViewModelFactoryImpl> {
    private final InterfaceC83974a<EGClickListenerFactory> clicklistenerFactoryProvider;
    private final InterfaceC83974a<DrawableResIdHolderFactory> iconFactoryProvider;
    private final InterfaceC83974a<TripsActionFactory> tripsActionFactoryProvider;

    public TripsFabViewModelFactoryImpl_Factory(InterfaceC83974a<EGClickListenerFactory> interfaceC83974a, InterfaceC83974a<DrawableResIdHolderFactory> interfaceC83974a2, InterfaceC83974a<TripsActionFactory> interfaceC83974a3) {
        this.clicklistenerFactoryProvider = interfaceC83974a;
        this.iconFactoryProvider = interfaceC83974a2;
        this.tripsActionFactoryProvider = interfaceC83974a3;
    }

    public static TripsFabViewModelFactoryImpl_Factory create(InterfaceC83974a<EGClickListenerFactory> interfaceC83974a, InterfaceC83974a<DrawableResIdHolderFactory> interfaceC83974a2, InterfaceC83974a<TripsActionFactory> interfaceC83974a3) {
        return new TripsFabViewModelFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TripsFabViewModelFactoryImpl newInstance(EGClickListenerFactory eGClickListenerFactory, DrawableResIdHolderFactory drawableResIdHolderFactory, TripsActionFactory tripsActionFactory) {
        return new TripsFabViewModelFactoryImpl(eGClickListenerFactory, drawableResIdHolderFactory, tripsActionFactory);
    }

    @Override // xt3.InterfaceC83974a
    public TripsFabViewModelFactoryImpl get() {
        return newInstance(this.clicklistenerFactoryProvider.get(), this.iconFactoryProvider.get(), this.tripsActionFactoryProvider.get());
    }
}
