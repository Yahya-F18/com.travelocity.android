package com.expedia.packages.udp.dagger;

import com.expedia.analytics.tracking.stepIndicator.StepIndicatorTracking;
import com.expedia.analytics.tracking.stepIndicator.StepIndicatorTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPModule_ProvideStepIndicatorTrackingFactory implements InterfaceC86007c<StepIndicatorTracking> {
    private final InterfaceC83974a<StepIndicatorTrackingImpl> implProvider;
    private final PackagesUDPModule module;

    public PackagesUDPModule_ProvideStepIndicatorTrackingFactory(PackagesUDPModule packagesUDPModule, InterfaceC83974a<StepIndicatorTrackingImpl> interfaceC83974a) {
        this.module = packagesUDPModule;
        this.implProvider = interfaceC83974a;
    }

    public static PackagesUDPModule_ProvideStepIndicatorTrackingFactory create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<StepIndicatorTrackingImpl> interfaceC83974a) {
        return new PackagesUDPModule_ProvideStepIndicatorTrackingFactory(packagesUDPModule, interfaceC83974a);
    }

    public static StepIndicatorTracking provideStepIndicatorTracking(PackagesUDPModule packagesUDPModule, StepIndicatorTrackingImpl stepIndicatorTrackingImpl) {
        return (StepIndicatorTracking) C86010f.m270122e(packagesUDPModule.provideStepIndicatorTracking(stepIndicatorTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public StepIndicatorTracking get() {
        return provideStepIndicatorTracking(this.module, this.implProvider.get());
    }
}
