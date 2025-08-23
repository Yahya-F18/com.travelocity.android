package com.expedia.trips.template.block.catalog;

import com.expedia.trips.template.block.catalog.TripShareBannerBlock_TripShareBannerBlockVM_HiltModules;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.trips.template.block.catalog.TripShareBannerBlock_TripShareBannerBlockVM_HiltModules_KeyModule_ProvideFactory */
/* loaded from: classes6.dex */
public final class C18146x47a3cf27 implements InterfaceC86007c<Boolean> {

    /* renamed from: com.expedia.trips.template.block.catalog.TripShareBannerBlock_TripShareBannerBlockVM_HiltModules_KeyModule_ProvideFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C18146x47a3cf27 INSTANCE = new C18146x47a3cf27();

        private InstanceHolder() {
        }
    }

    public static C18146x47a3cf27 create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return TripShareBannerBlock_TripShareBannerBlockVM_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
