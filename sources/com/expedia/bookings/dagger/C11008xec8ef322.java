package com.expedia.bookings.dagger;

import com.expedia.packages.details.PackagesDetailsDataHandler;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.PackageModuleV2_Companion_ProvidePackagesDetailsDataHandlerFactory */
/* loaded from: classes4.dex */
public final class C11008xec8ef322 implements InterfaceC86007c<PackagesDetailsDataHandler> {

    /* renamed from: com.expedia.bookings.dagger.PackageModuleV2_Companion_ProvidePackagesDetailsDataHandlerFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C11008xec8ef322 INSTANCE = new C11008xec8ef322();

        private InstanceHolder() {
        }
    }

    public static C11008xec8ef322 create() {
        return InstanceHolder.INSTANCE;
    }

    public static PackagesDetailsDataHandler providePackagesDetailsDataHandler() {
        return (PackagesDetailsDataHandler) C86010f.m270122e(PackageModuleV2.INSTANCE.providePackagesDetailsDataHandler());
    }

    @Override // xt3.InterfaceC83974a
    public PackagesDetailsDataHandler get() {
        return providePackagesDetailsDataHandler();
    }
}
