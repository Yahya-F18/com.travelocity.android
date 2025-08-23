package com.expedia.packages.hotels.details;

import uz2.C76874o;
import uz2.InterfaceC76873n;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesHotelDetailFragmentModule_ProvideSharedUIRepoFactory implements InterfaceC86007c<InterfaceC76873n> {
    private final PackagesHotelDetailFragmentModule module;
    private final InterfaceC83974a<C76874o> repoProvider;

    public PackagesHotelDetailFragmentModule_ProvideSharedUIRepoFactory(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, InterfaceC83974a<C76874o> interfaceC83974a) {
        this.module = packagesHotelDetailFragmentModule;
        this.repoProvider = interfaceC83974a;
    }

    public static PackagesHotelDetailFragmentModule_ProvideSharedUIRepoFactory create(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, InterfaceC83974a<C76874o> interfaceC83974a) {
        return new PackagesHotelDetailFragmentModule_ProvideSharedUIRepoFactory(packagesHotelDetailFragmentModule, interfaceC83974a);
    }

    public static InterfaceC76873n provideSharedUIRepo(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, C76874o c76874o) {
        return (InterfaceC76873n) C86010f.m270122e(packagesHotelDetailFragmentModule.provideSharedUIRepo(c76874o));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC76873n get() {
        return provideSharedUIRepo(this.module, this.repoProvider.get());
    }
}
