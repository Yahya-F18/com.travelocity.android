package com.expedia.insurtech.presentation.composables.viewModel;

import com.expedia.insurtech.presentation.composables.viewModel.InsurtechConfirmationViewModel_HiltModules;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.insurtech.presentation.composables.viewModel.InsurtechConfirmationViewModel_HiltModules_KeyModule_ProvideFactory */
/* loaded from: classes5.dex */
public final class C15875x7f1f310f implements InterfaceC86007c<Boolean> {

    /* renamed from: com.expedia.insurtech.presentation.composables.viewModel.InsurtechConfirmationViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C15875x7f1f310f INSTANCE = new C15875x7f1f310f();

        private InstanceHolder() {
        }
    }

    public static C15875x7f1f310f create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return InsurtechConfirmationViewModel_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
