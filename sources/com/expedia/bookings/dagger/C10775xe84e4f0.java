package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.cookiemanagement.CookieManagementRefactorFeatureController;
import com.expedia.bookings.cookiemanagement.CookieManagementRefactorFeatureControllerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.AppModule_ProvideCookieManagementRefactorFeatureControllerFactory */
/* loaded from: classes4.dex */
public final class C10775xe84e4f0 implements InterfaceC86007c<CookieManagementRefactorFeatureController> {
    private final InterfaceC83974a<CookieManagementRefactorFeatureControllerImpl> implProvider;

    public C10775xe84e4f0(InterfaceC83974a<CookieManagementRefactorFeatureControllerImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static C10775xe84e4f0 create(InterfaceC83974a<CookieManagementRefactorFeatureControllerImpl> interfaceC83974a) {
        return new C10775xe84e4f0(interfaceC83974a);
    }

    public static CookieManagementRefactorFeatureController provideCookieManagementRefactorFeatureController(CookieManagementRefactorFeatureControllerImpl cookieManagementRefactorFeatureControllerImpl) {
        return (CookieManagementRefactorFeatureController) C86010f.m270122e(AppModule.INSTANCE.provideCookieManagementRefactorFeatureController(cookieManagementRefactorFeatureControllerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public CookieManagementRefactorFeatureController get() {
        return provideCookieManagementRefactorFeatureController(this.implProvider.get());
    }
}
