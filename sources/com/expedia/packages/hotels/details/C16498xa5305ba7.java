package com.expedia.packages.hotels.details;

import com.expedia.hotels.constants.HotelsSharedTrackingConstants;
import com.expedia.packages.shared.PackagesSharedViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.hotels.details.PackagesHotelDetailFragmentModule_ProvideHotelsTrackingConstantsFactory */
/* loaded from: classes6.dex */
public final class C16498xa5305ba7 implements InterfaceC86007c<HotelsSharedTrackingConstants> {
    private final InterfaceC83974a<PackagesSharedViewModel> implProvider;
    private final PackagesHotelDetailFragmentModule module;

    public C16498xa5305ba7(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a) {
        this.module = packagesHotelDetailFragmentModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16498xa5305ba7 create(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a) {
        return new C16498xa5305ba7(packagesHotelDetailFragmentModule, interfaceC83974a);
    }

    public static HotelsSharedTrackingConstants provideHotelsTrackingConstants(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, PackagesSharedViewModel packagesSharedViewModel) {
        return (HotelsSharedTrackingConstants) C86010f.m270122e(packagesHotelDetailFragmentModule.provideHotelsTrackingConstants(packagesSharedViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public HotelsSharedTrackingConstants get() {
        return provideHotelsTrackingConstants(this.module, this.implProvider.get());
    }
}
