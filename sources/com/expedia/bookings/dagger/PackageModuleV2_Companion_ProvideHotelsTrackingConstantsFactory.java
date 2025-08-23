package com.expedia.bookings.dagger;

import com.expedia.hotels.constants.HotelsSharedTrackingConstants;
import com.expedia.packages.shared.PackagesSharedViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PackageModuleV2_Companion_ProvideHotelsTrackingConstantsFactory implements InterfaceC86007c<HotelsSharedTrackingConstants> {
    private final InterfaceC83974a<PackagesSharedViewModel> implProvider;

    public PackageModuleV2_Companion_ProvideHotelsTrackingConstantsFactory(InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static PackageModuleV2_Companion_ProvideHotelsTrackingConstantsFactory create(InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a) {
        return new PackageModuleV2_Companion_ProvideHotelsTrackingConstantsFactory(interfaceC83974a);
    }

    public static HotelsSharedTrackingConstants provideHotelsTrackingConstants(PackagesSharedViewModel packagesSharedViewModel) {
        return (HotelsSharedTrackingConstants) C86010f.m270122e(PackageModuleV2.INSTANCE.provideHotelsTrackingConstants(packagesSharedViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public HotelsSharedTrackingConstants get() {
        return provideHotelsTrackingConstants(this.implProvider.get());
    }
}
