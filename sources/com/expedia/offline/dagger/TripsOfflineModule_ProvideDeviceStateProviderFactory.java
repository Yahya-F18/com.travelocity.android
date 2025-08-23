package com.expedia.offline.dagger;

import android.os.PowerManager;
import com.expedia.offline.util.DeviceStateProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TripsOfflineModule_ProvideDeviceStateProviderFactory implements InterfaceC86007c<DeviceStateProvider> {
    private final TripsOfflineModule module;
    private final InterfaceC83974a<PowerManager> powerManagerProvider;

    public TripsOfflineModule_ProvideDeviceStateProviderFactory(TripsOfflineModule tripsOfflineModule, InterfaceC83974a<PowerManager> interfaceC83974a) {
        this.module = tripsOfflineModule;
        this.powerManagerProvider = interfaceC83974a;
    }

    public static TripsOfflineModule_ProvideDeviceStateProviderFactory create(TripsOfflineModule tripsOfflineModule, InterfaceC83974a<PowerManager> interfaceC83974a) {
        return new TripsOfflineModule_ProvideDeviceStateProviderFactory(tripsOfflineModule, interfaceC83974a);
    }

    public static DeviceStateProvider provideDeviceStateProvider(TripsOfflineModule tripsOfflineModule, PowerManager powerManager) {
        return (DeviceStateProvider) C86010f.m270122e(tripsOfflineModule.provideDeviceStateProvider(powerManager));
    }

    @Override // xt3.InterfaceC83974a
    public DeviceStateProvider get() {
        return provideDeviceStateProvider(this.module, this.powerManagerProvider.get());
    }
}
