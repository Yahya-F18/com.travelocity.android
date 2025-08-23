package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.utils.BrandConfigProvider;
import com.expedia.bookings.itin.utils.BrandConfigProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideBrandConfigProvider$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10907xa7db58a9 implements InterfaceC86007c<BrandConfigProvider> {
    private final ItinScreenModule module;
    private final InterfaceC83974a<BrandConfigProviderImpl> providerProvider;

    public C10907xa7db58a9(ItinScreenModule itinScreenModule, InterfaceC83974a<BrandConfigProviderImpl> interfaceC83974a) {
        this.module = itinScreenModule;
        this.providerProvider = interfaceC83974a;
    }

    public static C10907xa7db58a9 create(ItinScreenModule itinScreenModule, InterfaceC83974a<BrandConfigProviderImpl> interfaceC83974a) {
        return new C10907xa7db58a9(itinScreenModule, interfaceC83974a);
    }

    public static BrandConfigProvider provideBrandConfigProvider$project_travelocityRelease(ItinScreenModule itinScreenModule, BrandConfigProviderImpl brandConfigProviderImpl) {
        return (BrandConfigProvider) C86010f.m270122e(itinScreenModule.provideBrandConfigProvider$project_travelocityRelease(brandConfigProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public BrandConfigProvider get() {
        return provideBrandConfigProvider$project_travelocityRelease(this.module, this.providerProvider.get());
    }
}
