package com.expedia.packages.search.dagger;

import com.expedia.bookings.services.ISuggestionV4Services;
import com.expedia.packages.search.PackagesSuggestionV4ServicesImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesSearchModule_ProvidePackageSuggestionV4ServicesFactory implements InterfaceC86007c<ISuggestionV4Services> {
    private final InterfaceC83974a<PackagesSuggestionV4ServicesImpl> implProvider;
    private final PackagesSearchModule module;

    public PackagesSearchModule_ProvidePackageSuggestionV4ServicesFactory(PackagesSearchModule packagesSearchModule, InterfaceC83974a<PackagesSuggestionV4ServicesImpl> interfaceC83974a) {
        this.module = packagesSearchModule;
        this.implProvider = interfaceC83974a;
    }

    public static PackagesSearchModule_ProvidePackageSuggestionV4ServicesFactory create(PackagesSearchModule packagesSearchModule, InterfaceC83974a<PackagesSuggestionV4ServicesImpl> interfaceC83974a) {
        return new PackagesSearchModule_ProvidePackageSuggestionV4ServicesFactory(packagesSearchModule, interfaceC83974a);
    }

    public static ISuggestionV4Services providePackageSuggestionV4Services(PackagesSearchModule packagesSearchModule, PackagesSuggestionV4ServicesImpl packagesSuggestionV4ServicesImpl) {
        return (ISuggestionV4Services) C86010f.m270122e(packagesSearchModule.providePackageSuggestionV4Services(packagesSuggestionV4ServicesImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ISuggestionV4Services get() {
        return providePackageSuggestionV4Services(this.module, this.implProvider.get());
    }
}
