package com.expedia.bookings.cookiemanagement;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CookieManagementRefactorFeatureControllerImpl_Factory implements InterfaceC86007c<CookieManagementRefactorFeatureControllerImpl> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public CookieManagementRefactorFeatureControllerImpl_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static CookieManagementRefactorFeatureControllerImpl_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new CookieManagementRefactorFeatureControllerImpl_Factory(interfaceC83974a);
    }

    public static CookieManagementRefactorFeatureControllerImpl newInstance(TnLEvaluator tnLEvaluator) {
        return new CookieManagementRefactorFeatureControllerImpl(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public CookieManagementRefactorFeatureControllerImpl get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
