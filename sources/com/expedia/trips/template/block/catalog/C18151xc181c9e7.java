package com.expedia.trips.template.block.catalog;

import com.expedia.trips.template.block.catalog.C18150x9e4395;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.trips.template.block.catalog.TripTakeOverBottomSheetBlock_TripTakeOverBottomSheetBlockVM_HiltModules_KeyModule_ProvideFactory */
/* loaded from: classes6.dex */
public final class C18151xc181c9e7 implements InterfaceC86007c<Boolean> {

    /* renamed from: com.expedia.trips.template.block.catalog.TripTakeOverBottomSheetBlock_TripTakeOverBottomSheetBlockVM_HiltModules_KeyModule_ProvideFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C18151xc181c9e7 INSTANCE = new C18151xc181c9e7();

        private InstanceHolder() {
        }
    }

    public static C18151xc181c9e7 create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return C18150x9e4395.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
