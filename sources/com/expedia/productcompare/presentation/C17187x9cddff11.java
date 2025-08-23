package com.expedia.productcompare.presentation;

import com.expedia.productcompare.presentation.ProductCompareTableViewModel_HiltModules;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.productcompare.presentation.ProductCompareTableViewModel_HiltModules_KeyModule_ProvideFactory */
/* loaded from: classes6.dex */
public final class C17187x9cddff11 implements InterfaceC86007c<Boolean> {

    /* renamed from: com.expedia.productcompare.presentation.ProductCompareTableViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C17187x9cddff11 INSTANCE = new C17187x9cddff11();

        private InstanceHolder() {
        }
    }

    public static C17187x9cddff11 create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return ProductCompareTableViewModel_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
