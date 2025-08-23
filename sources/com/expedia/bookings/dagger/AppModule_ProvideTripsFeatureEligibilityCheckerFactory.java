package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker;
import com.expedia.bookings.itin.tripstore.utils.TripsFeatureEligibilityCheckerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideTripsFeatureEligibilityCheckerFactory implements InterfaceC86007c<TripsFeatureEligibilityChecker> {
    private final InterfaceC83974a<TripsFeatureEligibilityCheckerImpl> implProvider;

    public AppModule_ProvideTripsFeatureEligibilityCheckerFactory(InterfaceC83974a<TripsFeatureEligibilityCheckerImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideTripsFeatureEligibilityCheckerFactory create(InterfaceC83974a<TripsFeatureEligibilityCheckerImpl> interfaceC83974a) {
        return new AppModule_ProvideTripsFeatureEligibilityCheckerFactory(interfaceC83974a);
    }

    public static TripsFeatureEligibilityChecker provideTripsFeatureEligibilityChecker(TripsFeatureEligibilityCheckerImpl tripsFeatureEligibilityCheckerImpl) {
        return (TripsFeatureEligibilityChecker) C86010f.m270122e(AppModule.INSTANCE.provideTripsFeatureEligibilityChecker(tripsFeatureEligibilityCheckerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public TripsFeatureEligibilityChecker get() {
        return provideTripsFeatureEligibilityChecker(this.implProvider.get());
    }
}
