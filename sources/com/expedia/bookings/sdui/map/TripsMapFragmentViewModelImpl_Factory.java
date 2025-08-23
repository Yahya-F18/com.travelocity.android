package com.expedia.bookings.sdui.map;

import com.expedia.bookings.androidcommon.map.MapPinFactory;
import com.expedia.bookings.itin.common.map.CameraUpdateGenerator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsMapFragmentViewModelImpl_Factory implements InterfaceC86007c<TripsMapFragmentViewModelImpl> {
    private final InterfaceC83974a<CameraUpdateGenerator> cameraUpdateGeneratorProvider;
    private final InterfaceC83974a<MapPinFactory> mapPinFactoryProvider;

    public TripsMapFragmentViewModelImpl_Factory(InterfaceC83974a<CameraUpdateGenerator> interfaceC83974a, InterfaceC83974a<MapPinFactory> interfaceC83974a2) {
        this.cameraUpdateGeneratorProvider = interfaceC83974a;
        this.mapPinFactoryProvider = interfaceC83974a2;
    }

    public static TripsMapFragmentViewModelImpl_Factory create(InterfaceC83974a<CameraUpdateGenerator> interfaceC83974a, InterfaceC83974a<MapPinFactory> interfaceC83974a2) {
        return new TripsMapFragmentViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TripsMapFragmentViewModelImpl newInstance(CameraUpdateGenerator cameraUpdateGenerator, MapPinFactory mapPinFactory) {
        return new TripsMapFragmentViewModelImpl(cameraUpdateGenerator, mapPinFactory);
    }

    @Override // xt3.InterfaceC83974a
    public TripsMapFragmentViewModelImpl get() {
        return newInstance(this.cameraUpdateGeneratorProvider.get(), this.mapPinFactoryProvider.get());
    }
}
