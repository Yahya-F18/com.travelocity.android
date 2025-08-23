package com.expedia.bookings.dagger;

import com.expedia.packages.statemanagers.PackagesErrorDetails;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.PackageModuleV2_Companion_ProvideErrorHandler$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C11001xe79588d8 implements InterfaceC86007c<PackagesErrorDetails> {

    /* compiled from: PackageModuleV2_Companion_ProvideErrorHandler$project_travelocityReleaseFactory.java */
    /* renamed from: com.expedia.bookings.dagger.PackageModuleV2_Companion_ProvideErrorHandler$project_travelocityReleaseFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C11001xe79588d8 INSTANCE = new C11001xe79588d8();

        private InstanceHolder() {
        }
    }

    public static C11001xe79588d8 create() {
        return InstanceHolder.INSTANCE;
    }

    public static PackagesErrorDetails provideErrorHandler$project_travelocityRelease() {
        return (PackagesErrorDetails) C86010f.m270122e(PackageModuleV2.INSTANCE.provideErrorHandler$project_travelocityRelease());
    }

    @Override // xt3.InterfaceC83974a
    public PackagesErrorDetails get() {
        return provideErrorHandler$project_travelocityRelease();
    }
}
