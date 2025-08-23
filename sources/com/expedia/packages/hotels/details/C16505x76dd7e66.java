package com.expedia.packages.hotels.details;

import com.expedia.analytics.tracking.stepIndicator.StepIndicatorTracking;
import com.expedia.analytics.tracking.stepIndicator.StepIndicatorTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.hotels.details.PackagesHotelDetailFragmentModule_ProvideStepIndicatorTrackingFactory */
/* loaded from: classes6.dex */
public final class C16505x76dd7e66 implements InterfaceC86007c<StepIndicatorTracking> {
    private final InterfaceC83974a<StepIndicatorTrackingImpl> implProvider;
    private final PackagesHotelDetailFragmentModule module;

    public C16505x76dd7e66(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, InterfaceC83974a<StepIndicatorTrackingImpl> interfaceC83974a) {
        this.module = packagesHotelDetailFragmentModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16505x76dd7e66 create(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, InterfaceC83974a<StepIndicatorTrackingImpl> interfaceC83974a) {
        return new C16505x76dd7e66(packagesHotelDetailFragmentModule, interfaceC83974a);
    }

    public static StepIndicatorTracking provideStepIndicatorTracking(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, StepIndicatorTrackingImpl stepIndicatorTrackingImpl) {
        return (StepIndicatorTracking) C86010f.m270122e(packagesHotelDetailFragmentModule.provideStepIndicatorTracking(stepIndicatorTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public StepIndicatorTracking get() {
        return provideStepIndicatorTracking(this.module, this.implProvider.get());
    }
}
