package com.expedia.bookings.dagger;

import com.expedia.bookings.services.ISuggestionV4Services;
import com.expedia.packages.search.PackagesSuggestionV4ServicesImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.PackageModuleV2_Companion_ProvidePackageSuggestionV4ServicesFactory */
/* loaded from: classes4.dex */
public final class C11007x64abea01 implements InterfaceC86007c<ISuggestionV4Services> {
    private final InterfaceC83974a<PackagesSuggestionV4ServicesImpl> implProvider;

    public C11007x64abea01(InterfaceC83974a<PackagesSuggestionV4ServicesImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static C11007x64abea01 create(InterfaceC83974a<PackagesSuggestionV4ServicesImpl> interfaceC83974a) {
        return new C11007x64abea01(interfaceC83974a);
    }

    public static ISuggestionV4Services providePackageSuggestionV4Services(PackagesSuggestionV4ServicesImpl packagesSuggestionV4ServicesImpl) {
        return (ISuggestionV4Services) C86010f.m270122e(PackageModuleV2.INSTANCE.providePackageSuggestionV4Services(packagesSuggestionV4ServicesImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ISuggestionV4Services get() {
        return providePackageSuggestionV4Services(this.implProvider.get());
    }
}
