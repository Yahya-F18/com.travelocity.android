package com.expedia.packages.hotels.details;

import com.expedia.packages.shared.PackagesNavigationSource;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.hotels.details.PackagesHotelDetailFragmentModule_PackagesNavigationSourceFactory */
/* loaded from: classes6.dex */
public final class C16493x506af583 implements InterfaceC86007c<PackagesNavigationSource> {
    private final PackagesHotelDetailFragmentModule module;

    public C16493x506af583(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule) {
        this.module = packagesHotelDetailFragmentModule;
    }

    public static C16493x506af583 create(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule) {
        return new C16493x506af583(packagesHotelDetailFragmentModule);
    }

    public static PackagesNavigationSource packagesNavigationSource(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule) {
        return (PackagesNavigationSource) C86010f.m270122e(packagesHotelDetailFragmentModule.packagesNavigationSource());
    }

    @Override // xt3.InterfaceC83974a
    public PackagesNavigationSource get() {
        return packagesNavigationSource(this.module);
    }
}
