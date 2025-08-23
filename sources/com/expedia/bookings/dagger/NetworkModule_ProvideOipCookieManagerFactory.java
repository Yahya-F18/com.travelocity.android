package com.expedia.bookings.dagger;

import com.expedia.bookings.server.OipCookieManager;
import com.expedia.bookings.server.OipCookieManagerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkModule_ProvideOipCookieManagerFactory implements InterfaceC86007c<OipCookieManager> {
    private final InterfaceC83974a<OipCookieManagerImpl> oipCookieManagerImplProvider;

    public NetworkModule_ProvideOipCookieManagerFactory(InterfaceC83974a<OipCookieManagerImpl> interfaceC83974a) {
        this.oipCookieManagerImplProvider = interfaceC83974a;
    }

    public static NetworkModule_ProvideOipCookieManagerFactory create(InterfaceC83974a<OipCookieManagerImpl> interfaceC83974a) {
        return new NetworkModule_ProvideOipCookieManagerFactory(interfaceC83974a);
    }

    public static OipCookieManager provideOipCookieManager(OipCookieManagerImpl oipCookieManagerImpl) {
        return (OipCookieManager) C86010f.m270122e(NetworkModule.INSTANCE.provideOipCookieManager(oipCookieManagerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public OipCookieManager get() {
        return provideOipCookieManager(this.oipCookieManagerImplProvider.get());
    }
}
