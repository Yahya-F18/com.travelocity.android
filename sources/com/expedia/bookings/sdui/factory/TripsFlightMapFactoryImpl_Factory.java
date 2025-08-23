package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.map.EGCameraUpdateFactory;
import com.expedia.bookings.androidcommon.map.MapStyleProvider;
import com.expedia.bookings.androidcommon.utils.VectorToBitmapDescriptorSource;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsFlightMapFactoryImpl_Factory implements InterfaceC86007c<TripsFlightMapFactoryImpl> {
    private final InterfaceC83974a<VectorToBitmapDescriptorSource> bitmapDescriptorSourceProvider;
    private final InterfaceC83974a<EGCameraUpdateFactory> cameraUpdateFactoryProvider;
    private final InterfaceC83974a<EGClickListenerFactory> egClickListenerFactoryProvider;
    private final InterfaceC83974a<IFetchResources> fetchResourcesProvider;
    private final InterfaceC83974a<MapStyleProvider> mapStyleProvider;

    public TripsFlightMapFactoryImpl_Factory(InterfaceC83974a<EGClickListenerFactory> interfaceC83974a, InterfaceC83974a<MapStyleProvider> interfaceC83974a2, InterfaceC83974a<EGCameraUpdateFactory> interfaceC83974a3, InterfaceC83974a<VectorToBitmapDescriptorSource> interfaceC83974a4, InterfaceC83974a<IFetchResources> interfaceC83974a5) {
        this.egClickListenerFactoryProvider = interfaceC83974a;
        this.mapStyleProvider = interfaceC83974a2;
        this.cameraUpdateFactoryProvider = interfaceC83974a3;
        this.bitmapDescriptorSourceProvider = interfaceC83974a4;
        this.fetchResourcesProvider = interfaceC83974a5;
    }

    public static TripsFlightMapFactoryImpl_Factory create(InterfaceC83974a<EGClickListenerFactory> interfaceC83974a, InterfaceC83974a<MapStyleProvider> interfaceC83974a2, InterfaceC83974a<EGCameraUpdateFactory> interfaceC83974a3, InterfaceC83974a<VectorToBitmapDescriptorSource> interfaceC83974a4, InterfaceC83974a<IFetchResources> interfaceC83974a5) {
        return new TripsFlightMapFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static TripsFlightMapFactoryImpl newInstance(EGClickListenerFactory eGClickListenerFactory, MapStyleProvider mapStyleProvider, EGCameraUpdateFactory eGCameraUpdateFactory, VectorToBitmapDescriptorSource vectorToBitmapDescriptorSource, IFetchResources iFetchResources) {
        return new TripsFlightMapFactoryImpl(eGClickListenerFactory, mapStyleProvider, eGCameraUpdateFactory, vectorToBitmapDescriptorSource, iFetchResources);
    }

    @Override // xt3.InterfaceC83974a
    public TripsFlightMapFactoryImpl get() {
        return newInstance(this.egClickListenerFactoryProvider.get(), this.mapStyleProvider.get(), this.cameraUpdateFactoryProvider.get(), this.bitmapDescriptorSourceProvider.get(), this.fetchResourcesProvider.get());
    }
}
