package com.expedia.bookings.dagger;

import com.expedia.analytics.tracking.helpers.AnalyticsFactory;
import com.expedia.analytics.tracking.helpers.TrackingProviders;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.PackageModuleV2_Companion_ProvideTrackingBuilder$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C11020x563c6840 implements InterfaceC86007c<TrackingProviders> {
    private final InterfaceC83974a<AnalyticsFactory> analyticsFactoryProvider;

    public C11020x563c6840(InterfaceC83974a<AnalyticsFactory> interfaceC83974a) {
        this.analyticsFactoryProvider = interfaceC83974a;
    }

    public static C11020x563c6840 create(InterfaceC83974a<AnalyticsFactory> interfaceC83974a) {
        return new C11020x563c6840(interfaceC83974a);
    }

    public static TrackingProviders provideTrackingBuilder$project_travelocityRelease(AnalyticsFactory analyticsFactory) {
        return (TrackingProviders) C86010f.m270122e(PackageModuleV2.INSTANCE.provideTrackingBuilder$project_travelocityRelease(analyticsFactory));
    }

    @Override // xt3.InterfaceC83974a
    public TrackingProviders get() {
        return provideTrackingBuilder$project_travelocityRelease(this.analyticsFactoryProvider.get());
    }
}
