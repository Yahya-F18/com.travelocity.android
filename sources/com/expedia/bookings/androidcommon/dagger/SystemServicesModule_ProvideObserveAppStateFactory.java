package com.expedia.bookings.androidcommon.dagger;

import com.expedia.bookings.androidcommon.app.ObserveAppState;
import com.expedia.bookings.androidcommon.utils.AppStateManager;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SystemServicesModule_ProvideObserveAppStateFactory implements InterfaceC86007c<ObserveAppState> {
    private final InterfaceC83974a<AppStateManager> appStateManagerProvider;

    public SystemServicesModule_ProvideObserveAppStateFactory(InterfaceC83974a<AppStateManager> interfaceC83974a) {
        this.appStateManagerProvider = interfaceC83974a;
    }

    public static SystemServicesModule_ProvideObserveAppStateFactory create(InterfaceC83974a<AppStateManager> interfaceC83974a) {
        return new SystemServicesModule_ProvideObserveAppStateFactory(interfaceC83974a);
    }

    public static ObserveAppState provideObserveAppState(AppStateManager appStateManager) {
        return (ObserveAppState) C86010f.m270122e(SystemServicesModule.INSTANCE.provideObserveAppState(appStateManager));
    }

    @Override // xt3.InterfaceC83974a
    public ObserveAppState get() {
        return provideObserveAppState(this.appStateManagerProvider.get());
    }
}
