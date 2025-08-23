package com.expedia.productdetails.presentation.components;

import com.expedia.bookings.androidcommon.utils.DeviceTypeProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class LocationComponent_Factory implements InterfaceC86007c<LocationComponent> {
    private final InterfaceC83974a<DeviceTypeProvider> deviceTypeProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public LocationComponent_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<DeviceTypeProvider> interfaceC83974a2) {
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.deviceTypeProvider = interfaceC83974a2;
    }

    public static LocationComponent_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<DeviceTypeProvider> interfaceC83974a2) {
        return new LocationComponent_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static LocationComponent newInstance(TnLEvaluator tnLEvaluator, DeviceTypeProvider deviceTypeProvider) {
        return new LocationComponent(tnLEvaluator, deviceTypeProvider);
    }

    @Override // xt3.InterfaceC83974a
    public LocationComponent get() {
        return newInstance(this.tnLEvaluatorProvider.get(), this.deviceTypeProvider.get());
    }
}
