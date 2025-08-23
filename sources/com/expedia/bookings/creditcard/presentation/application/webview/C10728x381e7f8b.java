package com.expedia.bookings.creditcard.presentation.application.webview;

import com.expedia.bookings.creditcard.presentation.application.webview.CreditCardApplicationWebViewViewModel_HiltModules;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.creditcard.presentation.application.webview.CreditCardApplicationWebViewViewModel_HiltModules_KeyModule_ProvideFactory */
/* loaded from: classes4.dex */
public final class C10728x381e7f8b implements InterfaceC86007c<Boolean> {

    /* renamed from: com.expedia.bookings.creditcard.presentation.application.webview.CreditCardApplicationWebViewViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C10728x381e7f8b INSTANCE = new C10728x381e7f8b();

        private InstanceHolder() {
        }
    }

    public static C10728x381e7f8b create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return CreditCardApplicationWebViewViewModel_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
