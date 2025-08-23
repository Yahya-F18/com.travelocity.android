package com.expedia.bookings.dagger;

import com.expedia.bookings.packages.tracking.PackageTrackingInterface;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.PackageModuleV2_Companion_ProvidePackagesTrackingInterfaceFactory */
/* loaded from: classes4.dex */
public final class C11014xaeede712 implements InterfaceC86007c<PackageTrackingInterface> {

    /* renamed from: com.expedia.bookings.dagger.PackageModuleV2_Companion_ProvidePackagesTrackingInterfaceFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C11014xaeede712 INSTANCE = new C11014xaeede712();

        private InstanceHolder() {
        }
    }

    public static C11014xaeede712 create() {
        return InstanceHolder.INSTANCE;
    }

    public static PackageTrackingInterface providePackagesTrackingInterface() {
        return (PackageTrackingInterface) C86010f.m270122e(PackageModuleV2.INSTANCE.providePackagesTrackingInterface());
    }

    @Override // xt3.InterfaceC83974a
    public PackageTrackingInterface get() {
        return providePackagesTrackingInterface();
    }
}
