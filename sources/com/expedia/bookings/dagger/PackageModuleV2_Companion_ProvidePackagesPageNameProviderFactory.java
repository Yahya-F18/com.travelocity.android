package com.expedia.bookings.dagger;

import com.expedia.packages.shared.PackagesPageNameProvider;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PackageModuleV2_Companion_ProvidePackagesPageNameProviderFactory implements InterfaceC86007c<PackagesPageNameProvider> {

    public static final class InstanceHolder {
        private static final PackageModuleV2_Companion_ProvidePackagesPageNameProviderFactory INSTANCE = new PackageModuleV2_Companion_ProvidePackagesPageNameProviderFactory();

        private InstanceHolder() {
        }
    }

    public static PackageModuleV2_Companion_ProvidePackagesPageNameProviderFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PackagesPageNameProvider providePackagesPageNameProvider() {
        return (PackagesPageNameProvider) C86010f.m270122e(PackageModuleV2.INSTANCE.providePackagesPageNameProvider());
    }

    @Override // xt3.InterfaceC83974a
    public PackagesPageNameProvider get() {
        return providePackagesPageNameProvider();
    }
}
