package com.expedia.bookings.dagger;

import android.content.SharedPreferences;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentRefreshHelper;
import com.expedia.bookings.utils.SystemPropertyReader;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideDeviceUserAgentIdProviderFactory implements InterfaceC86007c<DeviceUserAgentIdProvider> {
    private final InterfaceC83974a<DeviceUserAgentRefreshHelper> deviceUserAgentIdRefreshHelperProvider;
    private final InterfaceC83974a<InterfaceC84103o0> ioScopeProvider;
    private final InterfaceC83974a<SharedPreferences> sharedPrefsProvider;
    private final InterfaceC83974a<SystemPropertyReader> systemPropertyReaderProvider;

    public AppModule_ProvideDeviceUserAgentIdProviderFactory(InterfaceC83974a<SystemPropertyReader> interfaceC83974a, InterfaceC83974a<DeviceUserAgentRefreshHelper> interfaceC83974a2, InterfaceC83974a<SharedPreferences> interfaceC83974a3, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a4) {
        this.systemPropertyReaderProvider = interfaceC83974a;
        this.deviceUserAgentIdRefreshHelperProvider = interfaceC83974a2;
        this.sharedPrefsProvider = interfaceC83974a3;
        this.ioScopeProvider = interfaceC83974a4;
    }

    public static AppModule_ProvideDeviceUserAgentIdProviderFactory create(InterfaceC83974a<SystemPropertyReader> interfaceC83974a, InterfaceC83974a<DeviceUserAgentRefreshHelper> interfaceC83974a2, InterfaceC83974a<SharedPreferences> interfaceC83974a3, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a4) {
        return new AppModule_ProvideDeviceUserAgentIdProviderFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static DeviceUserAgentIdProvider provideDeviceUserAgentIdProvider(SystemPropertyReader systemPropertyReader, DeviceUserAgentRefreshHelper deviceUserAgentRefreshHelper, SharedPreferences sharedPreferences, InterfaceC84103o0 interfaceC84103o0) {
        return (DeviceUserAgentIdProvider) C86010f.m270122e(AppModule.INSTANCE.provideDeviceUserAgentIdProvider(systemPropertyReader, deviceUserAgentRefreshHelper, sharedPreferences, interfaceC84103o0));
    }

    @Override // xt3.InterfaceC83974a
    public DeviceUserAgentIdProvider get() {
        return provideDeviceUserAgentIdProvider(this.systemPropertyReaderProvider.get(), this.deviceUserAgentIdRefreshHelperProvider.get(), this.sharedPrefsProvider.get(), this.ioScopeProvider.get());
    }
}
