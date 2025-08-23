package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.DeviceInfoProvider;
import com.expedia.bookings.androidcommon.utils.DeviceInfoProviderImpl;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripModule_ProvideDeviceInfoFactory implements InterfaceC86007c<DeviceInfoProvider> {
    private final InterfaceC83974a<DeviceInfoProviderImpl> implProvider;
    private final TripModule module;
    private final InterfaceC83974a<TnLEvaluator> tnlEvaluatorProvider;

    public TripModule_ProvideDeviceInfoFactory(TripModule tripModule, InterfaceC83974a<DeviceInfoProviderImpl> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        this.module = tripModule;
        this.implProvider = interfaceC83974a;
        this.tnlEvaluatorProvider = interfaceC83974a2;
    }

    public static TripModule_ProvideDeviceInfoFactory create(TripModule tripModule, InterfaceC83974a<DeviceInfoProviderImpl> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        return new TripModule_ProvideDeviceInfoFactory(tripModule, interfaceC83974a, interfaceC83974a2);
    }

    public static DeviceInfoProvider provideDeviceInfo(TripModule tripModule, DeviceInfoProviderImpl deviceInfoProviderImpl, TnLEvaluator tnLEvaluator) {
        return (DeviceInfoProvider) C86010f.m270122e(tripModule.provideDeviceInfo(deviceInfoProviderImpl, tnLEvaluator));
    }

    @Override // xt3.InterfaceC83974a
    public DeviceInfoProvider get() {
        return provideDeviceInfo(this.module, this.implProvider.get(), this.tnlEvaluatorProvider.get());
    }
}
