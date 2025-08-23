package com.expedia.bookings.creditcard.presentation.digitalwallet;

import com.expedia.bookings.creditcard.presentation.digitalwallet.CreditCardDigitalWalletViewModel_HiltModules;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.creditcard.presentation.digitalwallet.CreditCardDigitalWalletViewModel_HiltModules_KeyModule_ProvideFactory */
/* loaded from: classes4.dex */
public final class C10747xf2dc3ba1 implements InterfaceC86007c<Boolean> {

    /* renamed from: com.expedia.bookings.creditcard.presentation.digitalwallet.CreditCardDigitalWalletViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C10747xf2dc3ba1 INSTANCE = new C10747xf2dc3ba1();

        private InstanceHolder() {
        }
    }

    public static C10747xf2dc3ba1 create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return CreditCardDigitalWalletViewModel_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
