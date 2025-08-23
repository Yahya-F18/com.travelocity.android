package com.expedia.bookings.androidcommon.cookiemanagement;

import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class CookieMismatchCheckerImpl_Factory implements InterfaceC86007c<CookieMismatchCheckerImpl> {
    private final InterfaceC83974a<CookieFactory> cookieFactoryProvider;
    private final InterfaceC83974a<CookieManagementRefactorFeatureController> cookieManagementRefactorFeatureControllerProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> deviceUserAgentIdProvider;

    public CookieMismatchCheckerImpl_Factory(InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a, InterfaceC83974a<CookieFactory> interfaceC83974a2, InterfaceC83974a<CookieManagementRefactorFeatureController> interfaceC83974a3) {
        this.deviceUserAgentIdProvider = interfaceC83974a;
        this.cookieFactoryProvider = interfaceC83974a2;
        this.cookieManagementRefactorFeatureControllerProvider = interfaceC83974a3;
    }

    public static CookieMismatchCheckerImpl_Factory create(InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a, InterfaceC83974a<CookieFactory> interfaceC83974a2, InterfaceC83974a<CookieManagementRefactorFeatureController> interfaceC83974a3) {
        return new CookieMismatchCheckerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static CookieMismatchCheckerImpl newInstance(DeviceUserAgentIdProvider deviceUserAgentIdProvider, CookieFactory cookieFactory, CookieManagementRefactorFeatureController cookieManagementRefactorFeatureController) {
        return new CookieMismatchCheckerImpl(deviceUserAgentIdProvider, cookieFactory, cookieManagementRefactorFeatureController);
    }

    @Override // xt3.InterfaceC83974a
    public CookieMismatchCheckerImpl get() {
        return newInstance(this.deviceUserAgentIdProvider.get(), this.cookieFactoryProvider.get(), this.cookieManagementRefactorFeatureControllerProvider.get());
    }
}
