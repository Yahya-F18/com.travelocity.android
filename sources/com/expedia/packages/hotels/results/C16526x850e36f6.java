package com.expedia.packages.hotels.results;

import com.expedia.hotels.constants.HotelsSharedTrackingConstants;
import com.expedia.packages.shared.PackagesSharedViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.hotels.results.PackagesHotelFragmentModule_ProvideHotelsTrackingConstantsFactory */
/* loaded from: classes6.dex */
public final class C16526x850e36f6 implements InterfaceC86007c<HotelsSharedTrackingConstants> {
    private final InterfaceC83974a<PackagesSharedViewModel> implProvider;
    private final PackagesHotelFragmentModule module;

    public C16526x850e36f6(PackagesHotelFragmentModule packagesHotelFragmentModule, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a) {
        this.module = packagesHotelFragmentModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16526x850e36f6 create(PackagesHotelFragmentModule packagesHotelFragmentModule, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a) {
        return new C16526x850e36f6(packagesHotelFragmentModule, interfaceC83974a);
    }

    public static HotelsSharedTrackingConstants provideHotelsTrackingConstants(PackagesHotelFragmentModule packagesHotelFragmentModule, PackagesSharedViewModel packagesSharedViewModel) {
        return (HotelsSharedTrackingConstants) C86010f.m270122e(packagesHotelFragmentModule.provideHotelsTrackingConstants(packagesSharedViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public HotelsSharedTrackingConstants get() {
        return provideHotelsTrackingConstants(this.module, this.implProvider.get());
    }
}
