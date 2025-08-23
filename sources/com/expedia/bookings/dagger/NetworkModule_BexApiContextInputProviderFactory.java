package com.expedia.bookings.dagger;

import com.expedia.bookings.graphql.BexApiContextInputProviderImpl;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkModule_BexApiContextInputProviderFactory implements InterfaceC86007c<BexApiContextInputProvider> {
    private final InterfaceC83974a<BexApiContextInputProviderImpl> implProvider;

    public NetworkModule_BexApiContextInputProviderFactory(InterfaceC83974a<BexApiContextInputProviderImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static BexApiContextInputProvider bexApiContextInputProvider(BexApiContextInputProviderImpl bexApiContextInputProviderImpl) {
        return (BexApiContextInputProvider) C86010f.m270122e(NetworkModule.INSTANCE.bexApiContextInputProvider(bexApiContextInputProviderImpl));
    }

    public static NetworkModule_BexApiContextInputProviderFactory create(InterfaceC83974a<BexApiContextInputProviderImpl> interfaceC83974a) {
        return new NetworkModule_BexApiContextInputProviderFactory(interfaceC83974a);
    }

    @Override // xt3.InterfaceC83974a
    public BexApiContextInputProvider get() {
        return bexApiContextInputProvider(this.implProvider.get());
    }
}
