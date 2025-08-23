package com.expedia.packages.shared.dagger;

import com.expedia.android.design.component.datepicker.CustomDateTitleProvider;
import com.expedia.legacy.search.calendar.PackageCustomDateTitleProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.shared.dagger.PackagesSharedLibModule_ProvideHotelCustomDateTitleProviderFactory */
/* loaded from: classes6.dex */
public final class C16880xd64404f3 implements InterfaceC86007c<CustomDateTitleProvider> {
    private final PackagesSharedLibModule module;
    private final InterfaceC83974a<PackageCustomDateTitleProvider> packageCustomDateTitleProvider;

    public C16880xd64404f3(PackagesSharedLibModule packagesSharedLibModule, InterfaceC83974a<PackageCustomDateTitleProvider> interfaceC83974a) {
        this.module = packagesSharedLibModule;
        this.packageCustomDateTitleProvider = interfaceC83974a;
    }

    public static C16880xd64404f3 create(PackagesSharedLibModule packagesSharedLibModule, InterfaceC83974a<PackageCustomDateTitleProvider> interfaceC83974a) {
        return new C16880xd64404f3(packagesSharedLibModule, interfaceC83974a);
    }

    public static CustomDateTitleProvider provideHotelCustomDateTitleProvider(PackagesSharedLibModule packagesSharedLibModule, PackageCustomDateTitleProvider packageCustomDateTitleProvider) {
        return (CustomDateTitleProvider) C86010f.m270122e(packagesSharedLibModule.provideHotelCustomDateTitleProvider(packageCustomDateTitleProvider));
    }

    @Override // xt3.InterfaceC83974a
    public CustomDateTitleProvider get() {
        return provideHotelCustomDateTitleProvider(this.module, this.packageCustomDateTitleProvider.get());
    }
}
