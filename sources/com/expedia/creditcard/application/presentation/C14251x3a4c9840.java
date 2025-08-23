package com.expedia.creditcard.application.presentation;

import com.expedia.creditcard.application.presentation.CreditCardApplicationViewModel_HiltModules;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.creditcard.application.presentation.CreditCardApplicationViewModel_HiltModules_KeyModule_ProvideFactory */
/* loaded from: classes5.dex */
public final class C14251x3a4c9840 implements InterfaceC86007c<Boolean> {

    /* renamed from: com.expedia.creditcard.application.presentation.CreditCardApplicationViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C14251x3a4c9840 INSTANCE = new C14251x3a4c9840();

        private InstanceHolder() {
        }
    }

    public static C14251x3a4c9840 create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return CreditCardApplicationViewModel_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
