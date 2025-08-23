package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideWalletButtonViewDelegate$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10899x6850a3a4 implements InterfaceC86007c<IViewAdapterDelegate> {
    private final ItinConfirmationScreenModule module;
    private final InterfaceC83974a<TripsFeatureEligibilityChecker> tripsFeatureEligibilityCheckerProvider;

    public C10899x6850a3a4(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<TripsFeatureEligibilityChecker> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.tripsFeatureEligibilityCheckerProvider = interfaceC83974a;
    }

    public static C10899x6850a3a4 create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<TripsFeatureEligibilityChecker> interfaceC83974a) {
        return new C10899x6850a3a4(itinConfirmationScreenModule, interfaceC83974a);
    }

    public static IViewAdapterDelegate provideWalletButtonViewDelegate$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, TripsFeatureEligibilityChecker tripsFeatureEligibilityChecker) {
        return (IViewAdapterDelegate) C86010f.m270122e(itinConfirmationScreenModule.provideWalletButtonViewDelegate$trips_release(tripsFeatureEligibilityChecker));
    }

    @Override // xt3.InterfaceC83974a
    public IViewAdapterDelegate get() {
        return provideWalletButtonViewDelegate$trips_release(this.module, this.tripsFeatureEligibilityCheckerProvider.get());
    }
}
