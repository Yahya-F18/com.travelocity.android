package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.AndroidCookieManager;
import com.expedia.bookings.utils.ICookieManager;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkModule_ProvideCookieManagerFactory implements InterfaceC86007c<ICookieManager> {
    private final InterfaceC83974a<AndroidCookieManager> cookieManagerProvider;

    public NetworkModule_ProvideCookieManagerFactory(InterfaceC83974a<AndroidCookieManager> interfaceC83974a) {
        this.cookieManagerProvider = interfaceC83974a;
    }

    public static NetworkModule_ProvideCookieManagerFactory create(InterfaceC83974a<AndroidCookieManager> interfaceC83974a) {
        return new NetworkModule_ProvideCookieManagerFactory(interfaceC83974a);
    }

    public static ICookieManager provideCookieManager(AndroidCookieManager androidCookieManager) {
        return (ICookieManager) C86010f.m270122e(NetworkModule.INSTANCE.provideCookieManager(androidCookieManager));
    }

    @Override // xt3.InterfaceC83974a
    public ICookieManager get() {
        return provideCookieManager(this.cookieManagerProvider.get());
    }
}
