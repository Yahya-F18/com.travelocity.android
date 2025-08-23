package com.expedia.packages.udp.dagger;

import com.expedia.packages.udp.data.BottomPriceSummaryData;
import vt3.C78332b;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPModule_ProvideBottomPriceSummarySubjectFactory implements InterfaceC86007c<C78332b<BottomPriceSummaryData>> {
    private final PackagesUDPModule module;

    public PackagesUDPModule_ProvideBottomPriceSummarySubjectFactory(PackagesUDPModule packagesUDPModule) {
        this.module = packagesUDPModule;
    }

    public static PackagesUDPModule_ProvideBottomPriceSummarySubjectFactory create(PackagesUDPModule packagesUDPModule) {
        return new PackagesUDPModule_ProvideBottomPriceSummarySubjectFactory(packagesUDPModule);
    }

    public static C78332b<BottomPriceSummaryData> provideBottomPriceSummarySubject(PackagesUDPModule packagesUDPModule) {
        return (C78332b) C86010f.m270122e(packagesUDPModule.provideBottomPriceSummarySubject());
    }

    @Override // xt3.InterfaceC83974a
    public C78332b<BottomPriceSummaryData> get() {
        return provideBottomPriceSummarySubject(this.module);
    }
}
