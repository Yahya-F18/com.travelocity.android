package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.map.EGCameraUpdateFactory;
import com.expedia.bookings.androidcommon.map.MapPinFactory;
import com.expedia.bookings.androidcommon.map.MapStyleProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsMapCardFactoryImpl_Factory implements InterfaceC86007c<TripsMapCardFactoryImpl> {
    private final InterfaceC83974a<EGCameraUpdateFactory> cameraUpdateFactoryProvider;
    private final InterfaceC83974a<EGClickListenerFactory> clickListenerFactoryProvider;
    private final InterfaceC83974a<MapPinFactory> mapPinFactoryProvider;
    private final InterfaceC83974a<MapStyleProvider> mapStyleProvider;

    public TripsMapCardFactoryImpl_Factory(InterfaceC83974a<EGClickListenerFactory> interfaceC83974a, InterfaceC83974a<MapStyleProvider> interfaceC83974a2, InterfaceC83974a<EGCameraUpdateFactory> interfaceC83974a3, InterfaceC83974a<MapPinFactory> interfaceC83974a4) {
        this.clickListenerFactoryProvider = interfaceC83974a;
        this.mapStyleProvider = interfaceC83974a2;
        this.cameraUpdateFactoryProvider = interfaceC83974a3;
        this.mapPinFactoryProvider = interfaceC83974a4;
    }

    public static TripsMapCardFactoryImpl_Factory create(InterfaceC83974a<EGClickListenerFactory> interfaceC83974a, InterfaceC83974a<MapStyleProvider> interfaceC83974a2, InterfaceC83974a<EGCameraUpdateFactory> interfaceC83974a3, InterfaceC83974a<MapPinFactory> interfaceC83974a4) {
        return new TripsMapCardFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static TripsMapCardFactoryImpl newInstance(EGClickListenerFactory eGClickListenerFactory, MapStyleProvider mapStyleProvider, EGCameraUpdateFactory eGCameraUpdateFactory, MapPinFactory mapPinFactory) {
        return new TripsMapCardFactoryImpl(eGClickListenerFactory, mapStyleProvider, eGCameraUpdateFactory, mapPinFactory);
    }

    @Override // xt3.InterfaceC83974a
    public TripsMapCardFactoryImpl get() {
        return newInstance(this.clickListenerFactoryProvider.get(), this.mapStyleProvider.get(), this.cameraUpdateFactoryProvider.get(), this.mapPinFactoryProvider.get());
    }
}
