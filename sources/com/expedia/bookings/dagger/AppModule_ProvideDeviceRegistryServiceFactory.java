package com.expedia.bookings.dagger;

import com.expedia.bookings.deviceRegistry.DeviceRegistryService;
import com.expedia.bookings.deviceRegistry.DeviceRegistryServiceImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideDeviceRegistryServiceFactory implements InterfaceC86007c<DeviceRegistryService> {
    private final InterfaceC83974a<DeviceRegistryServiceImpl> deviceRegistryServiceImplProvider;

    public AppModule_ProvideDeviceRegistryServiceFactory(InterfaceC83974a<DeviceRegistryServiceImpl> interfaceC83974a) {
        this.deviceRegistryServiceImplProvider = interfaceC83974a;
    }

    public static AppModule_ProvideDeviceRegistryServiceFactory create(InterfaceC83974a<DeviceRegistryServiceImpl> interfaceC83974a) {
        return new AppModule_ProvideDeviceRegistryServiceFactory(interfaceC83974a);
    }

    public static DeviceRegistryService provideDeviceRegistryService(DeviceRegistryServiceImpl deviceRegistryServiceImpl) {
        return (DeviceRegistryService) C86010f.m270122e(AppModule.INSTANCE.provideDeviceRegistryService(deviceRegistryServiceImpl));
    }

    @Override // xt3.InterfaceC83974a
    public DeviceRegistryService get() {
        return provideDeviceRegistryService(this.deviceRegistryServiceImplProvider.get());
    }
}
