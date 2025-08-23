package com.expedia.bookings.tnl;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.DeviceTypeProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class EvaluationContextProvider_Factory implements InterfaceC86007c<EvaluationContextProvider> {
    private final InterfaceC83974a<String> appVersionProvider;
    private final InterfaceC83974a<DeviceTypeProvider> deviceTypeProvider;
    private final InterfaceC83974a<PointOfSaleSource> posSourceProvider;

    public EvaluationContextProvider_Factory(InterfaceC83974a<PointOfSaleSource> interfaceC83974a, InterfaceC83974a<String> interfaceC83974a2, InterfaceC83974a<DeviceTypeProvider> interfaceC83974a3) {
        this.posSourceProvider = interfaceC83974a;
        this.appVersionProvider = interfaceC83974a2;
        this.deviceTypeProvider = interfaceC83974a3;
    }

    public static EvaluationContextProvider_Factory create(InterfaceC83974a<PointOfSaleSource> interfaceC83974a, InterfaceC83974a<String> interfaceC83974a2, InterfaceC83974a<DeviceTypeProvider> interfaceC83974a3) {
        return new EvaluationContextProvider_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static EvaluationContextProvider newInstance(PointOfSaleSource pointOfSaleSource, String str, DeviceTypeProvider deviceTypeProvider) {
        return new EvaluationContextProvider(pointOfSaleSource, str, deviceTypeProvider);
    }

    @Override // xt3.InterfaceC83974a
    public EvaluationContextProvider get() {
        return newInstance(this.posSourceProvider.get(), this.appVersionProvider.get(), this.deviceTypeProvider.get());
    }
}
