package com.expedia.appstatus;

import androidx.work.AbstractC4905h0;
import com.expedia.bookings.androidcommon.app.ObserveAppState;
import com.expedia.bookings.androidcommon.utils.network.NetworkUtil;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AppStatusProviderImpl_Factory implements InterfaceC86007c<AppStatusProviderImpl> {
    private final InterfaceC83974a<NetworkUtil> networkUtilProvider;
    private final InterfaceC83974a<ObserveAppState> observeAppStateProvider;
    private final InterfaceC83974a<AbstractC4905h0> workManagerProvider;

    public AppStatusProviderImpl_Factory(InterfaceC83974a<AbstractC4905h0> interfaceC83974a, InterfaceC83974a<NetworkUtil> interfaceC83974a2, InterfaceC83974a<ObserveAppState> interfaceC83974a3) {
        this.workManagerProvider = interfaceC83974a;
        this.networkUtilProvider = interfaceC83974a2;
        this.observeAppStateProvider = interfaceC83974a3;
    }

    public static AppStatusProviderImpl_Factory create(InterfaceC83974a<AbstractC4905h0> interfaceC83974a, InterfaceC83974a<NetworkUtil> interfaceC83974a2, InterfaceC83974a<ObserveAppState> interfaceC83974a3) {
        return new AppStatusProviderImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static AppStatusProviderImpl newInstance(AbstractC4905h0 abstractC4905h0, NetworkUtil networkUtil, ObserveAppState observeAppState) {
        return new AppStatusProviderImpl(abstractC4905h0, networkUtil, observeAppState);
    }

    @Override // xt3.InterfaceC83974a
    public AppStatusProviderImpl get() {
        return newInstance(this.workManagerProvider.get(), this.networkUtilProvider.get(), this.observeAppStateProvider.get());
    }
}
