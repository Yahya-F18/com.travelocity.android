package com.expedia.insurtech.presentation.composables.viewModel;

import com.expedia.insurtech.presentation.composables.viewModel.InsurtechPostPurchaseActivityViewModel_HiltModules;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.insurtech.presentation.composables.viewModel.InsurtechPostPurchaseActivityViewModel_HiltModules_KeyModule_ProvideFactory */
/* loaded from: classes5.dex */
public final class C15876x251b4c8a implements InterfaceC86007c<Boolean> {

    /* renamed from: com.expedia.insurtech.presentation.composables.viewModel.InsurtechPostPurchaseActivityViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C15876x251b4c8a INSTANCE = new C15876x251b4c8a();

        private InstanceHolder() {
        }
    }

    public static C15876x251b4c8a create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return InsurtechPostPurchaseActivityViewModel_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
