package com.expedia.bookings.dagger;

import com.expedia.hotels.searchresults.sortfilter.tracking.FilterTracker;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PackageModuleV2_Companion_ProvideFilterTrackingFactory implements InterfaceC86007c<FilterTracker> {

    public static final class InstanceHolder {
        private static final PackageModuleV2_Companion_ProvideFilterTrackingFactory INSTANCE = new PackageModuleV2_Companion_ProvideFilterTrackingFactory();

        private InstanceHolder() {
        }
    }

    public static PackageModuleV2_Companion_ProvideFilterTrackingFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FilterTracker provideFilterTracking() {
        return (FilterTracker) C86010f.m270122e(PackageModuleV2.INSTANCE.provideFilterTracking());
    }

    @Override // xt3.InterfaceC83974a
    public FilterTracker get() {
        return provideFilterTracking();
    }
}
