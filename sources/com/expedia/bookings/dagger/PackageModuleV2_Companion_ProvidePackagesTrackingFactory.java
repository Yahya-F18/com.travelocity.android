package com.expedia.bookings.dagger;

import com.expedia.legacy.tracking.PackagesSearchTracking;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PackageModuleV2_Companion_ProvidePackagesTrackingFactory implements InterfaceC86007c<PackagesSearchTracking> {

    public static final class InstanceHolder {
        private static final PackageModuleV2_Companion_ProvidePackagesTrackingFactory INSTANCE = new PackageModuleV2_Companion_ProvidePackagesTrackingFactory();

        private InstanceHolder() {
        }
    }

    public static PackageModuleV2_Companion_ProvidePackagesTrackingFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PackagesSearchTracking providePackagesTracking() {
        return (PackagesSearchTracking) C86010f.m270122e(PackageModuleV2.INSTANCE.providePackagesTracking());
    }

    @Override // xt3.InterfaceC83974a
    public PackagesSearchTracking get() {
        return providePackagesTracking();
    }
}
