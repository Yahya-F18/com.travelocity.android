package com.expedia.bookings.dagger;

import com.expedia.util.migration.BrandMigration;
import com.expedia.util.migration.VrboHomeAwayBrandMigration;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.AppModule_ProvideBrandMigration$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10773x432925cf implements InterfaceC86007c<BrandMigration> {
    private final InterfaceC83974a<VrboHomeAwayBrandMigration> vrboHomeAwayBrandMigrationProvider;

    public C10773x432925cf(InterfaceC83974a<VrboHomeAwayBrandMigration> interfaceC83974a) {
        this.vrboHomeAwayBrandMigrationProvider = interfaceC83974a;
    }

    public static C10773x432925cf create(InterfaceC83974a<VrboHomeAwayBrandMigration> interfaceC83974a) {
        return new C10773x432925cf(interfaceC83974a);
    }

    public static BrandMigration provideBrandMigration$project_travelocityRelease(VrboHomeAwayBrandMigration vrboHomeAwayBrandMigration) {
        return (BrandMigration) C86010f.m270122e(AppModule.INSTANCE.provideBrandMigration$project_travelocityRelease(vrboHomeAwayBrandMigration));
    }

    @Override // xt3.InterfaceC83974a
    public BrandMigration get() {
        return provideBrandMigration$project_travelocityRelease(this.vrboHomeAwayBrandMigrationProvider.get());
    }
}
