package com.expedia.bookings.androidcommon.dagger;

import android.content.Context;
import android.net.ConnectivityManager;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SystemServicesModule_ProvideNetworkConnectivityFactory implements InterfaceC86007c<ConnectivityManager> {
    private final InterfaceC83974a<Context> contextProvider;

    public SystemServicesModule_ProvideNetworkConnectivityFactory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static SystemServicesModule_ProvideNetworkConnectivityFactory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new SystemServicesModule_ProvideNetworkConnectivityFactory(interfaceC83974a);
    }

    public static ConnectivityManager provideNetworkConnectivity(Context context) {
        return (ConnectivityManager) C86010f.m270122e(SystemServicesModule.INSTANCE.provideNetworkConnectivity(context));
    }

    @Override // xt3.InterfaceC83974a
    public ConnectivityManager get() {
        return provideNetworkConnectivity(this.contextProvider.get());
    }
}
