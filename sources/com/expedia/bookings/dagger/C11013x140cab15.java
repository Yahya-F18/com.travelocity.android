package com.expedia.bookings.dagger;

import com.expedia.packages.shared.PackagesSharedSessionInfoHandler;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.PackageModuleV2_Companion_ProvidePackagesSharedSessionInfoHandlerFactory */
/* loaded from: classes4.dex */
public final class C11013x140cab15 implements InterfaceC86007c<PackagesSharedSessionInfoHandler> {

    /* renamed from: com.expedia.bookings.dagger.PackageModuleV2_Companion_ProvidePackagesSharedSessionInfoHandlerFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C11013x140cab15 INSTANCE = new C11013x140cab15();

        private InstanceHolder() {
        }
    }

    public static C11013x140cab15 create() {
        return InstanceHolder.INSTANCE;
    }

    public static PackagesSharedSessionInfoHandler providePackagesSharedSessionInfoHandler() {
        return (PackagesSharedSessionInfoHandler) C86010f.m270122e(PackageModuleV2.INSTANCE.providePackagesSharedSessionInfoHandler());
    }

    @Override // xt3.InterfaceC83974a
    public PackagesSharedSessionInfoHandler get() {
        return providePackagesSharedSessionInfoHandler();
    }
}
