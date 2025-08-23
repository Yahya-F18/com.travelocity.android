package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentRefreshHelper;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideDeviceUserAgentRefreshHelperFactory implements InterfaceC86007c<DeviceUserAgentRefreshHelper> {
    private final InterfaceC83974a<PersistenceProvider> persistenceProvider;

    public AppModule_ProvideDeviceUserAgentRefreshHelperFactory(InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        this.persistenceProvider = interfaceC83974a;
    }

    public static AppModule_ProvideDeviceUserAgentRefreshHelperFactory create(InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        return new AppModule_ProvideDeviceUserAgentRefreshHelperFactory(interfaceC83974a);
    }

    public static DeviceUserAgentRefreshHelper provideDeviceUserAgentRefreshHelper(PersistenceProvider persistenceProvider) {
        return (DeviceUserAgentRefreshHelper) C86010f.m270122e(AppModule.INSTANCE.provideDeviceUserAgentRefreshHelper(persistenceProvider));
    }

    @Override // xt3.InterfaceC83974a
    public DeviceUserAgentRefreshHelper get() {
        return provideDeviceUserAgentRefreshHelper(this.persistenceProvider.get());
    }
}
