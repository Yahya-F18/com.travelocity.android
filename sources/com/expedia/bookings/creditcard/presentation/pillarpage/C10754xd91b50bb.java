package com.expedia.bookings.creditcard.presentation.pillarpage;

import com.expedia.bookings.creditcard.presentation.pillarpage.CreditCardPillarPageViewModel_HiltModules;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.creditcard.presentation.pillarpage.CreditCardPillarPageViewModel_HiltModules_KeyModule_ProvideFactory */
/* loaded from: classes4.dex */
public final class C10754xd91b50bb implements InterfaceC86007c<Boolean> {

    /* renamed from: com.expedia.bookings.creditcard.presentation.pillarpage.CreditCardPillarPageViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C10754xd91b50bb INSTANCE = new C10754xd91b50bb();

        private InstanceHolder() {
        }
    }

    public static C10754xd91b50bb create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return CreditCardPillarPageViewModel_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
