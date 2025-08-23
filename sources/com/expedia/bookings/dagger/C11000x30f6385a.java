package com.expedia.bookings.dagger;

import com.expedia.analytics.tracking.helpers.AnalyticsFactory;
import com.expedia.analytics.tracking.uisPrime.UISPrimeService;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.PackageModuleV2_Companion_ProvideAnalyticsFactory$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C11000x30f6385a implements InterfaceC86007c<AnalyticsFactory> {
    private final InterfaceC83974a<UISPrimeService> uisPrimeServiceProvider;

    public C11000x30f6385a(InterfaceC83974a<UISPrimeService> interfaceC83974a) {
        this.uisPrimeServiceProvider = interfaceC83974a;
    }

    public static C11000x30f6385a create(InterfaceC83974a<UISPrimeService> interfaceC83974a) {
        return new C11000x30f6385a(interfaceC83974a);
    }

    public static AnalyticsFactory provideAnalyticsFactory$project_travelocityRelease(UISPrimeService uISPrimeService) {
        return (AnalyticsFactory) C86010f.m270122e(PackageModuleV2.INSTANCE.provideAnalyticsFactory$project_travelocityRelease(uISPrimeService));
    }

    @Override // xt3.InterfaceC83974a
    public AnalyticsFactory get() {
        return provideAnalyticsFactory$project_travelocityRelease(this.uisPrimeServiceProvider.get());
    }
}
