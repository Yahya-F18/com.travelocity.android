package com.expedia.packages.hotels.results;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.hotels.searchresults.helpers.HotelResultsFunctionalityBehaviour;
import com.expedia.packages.statemanagers.PackagesErrorDetails;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.hotels.results.PackagesHotelFragmentModule_ProvideHotelResultsFunctionalityBehaviourFactory */
/* loaded from: classes6.dex */
public final class C16523x4a63ccd1 implements InterfaceC86007c<HotelResultsFunctionalityBehaviour> {
    private final PackagesHotelFragmentModule module;
    private final InterfaceC83974a<PackagesErrorDetails> packagesErrorDetailsProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public C16523x4a63ccd1(PackagesHotelFragmentModule packagesHotelFragmentModule, InterfaceC83974a<PackagesErrorDetails> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2) {
        this.module = packagesHotelFragmentModule;
        this.packagesErrorDetailsProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
    }

    public static C16523x4a63ccd1 create(PackagesHotelFragmentModule packagesHotelFragmentModule, InterfaceC83974a<PackagesErrorDetails> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2) {
        return new C16523x4a63ccd1(packagesHotelFragmentModule, interfaceC83974a, interfaceC83974a2);
    }

    public static HotelResultsFunctionalityBehaviour provideHotelResultsFunctionalityBehaviour(PackagesHotelFragmentModule packagesHotelFragmentModule, PackagesErrorDetails packagesErrorDetails, StringSource stringSource) {
        return (HotelResultsFunctionalityBehaviour) C86010f.m270122e(packagesHotelFragmentModule.provideHotelResultsFunctionalityBehaviour(packagesErrorDetails, stringSource));
    }

    @Override // xt3.InterfaceC83974a
    public HotelResultsFunctionalityBehaviour get() {
        return provideHotelResultsFunctionalityBehaviour(this.module, this.packagesErrorDetailsProvider.get(), this.stringSourceProvider.get());
    }
}
