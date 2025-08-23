package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.sdui.lodgingupgrades.LodgingUpgradesActionProducer;
import o33.InterfaceC56960g;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsLodgingUpgradePrimerImpl_Factory implements InterfaceC86007c<TripsLodgingUpgradePrimerImpl> {
    private final InterfaceC83974a<LodgingUpgradesActionProducer> actionProducerProvider;
    private final InterfaceC83974a<InterfaceC56960g<String>> lodgingTripUpgradesCacheImplProvider;

    public TripsLodgingUpgradePrimerImpl_Factory(InterfaceC83974a<InterfaceC56960g<String>> interfaceC83974a, InterfaceC83974a<LodgingUpgradesActionProducer> interfaceC83974a2) {
        this.lodgingTripUpgradesCacheImplProvider = interfaceC83974a;
        this.actionProducerProvider = interfaceC83974a2;
    }

    public static TripsLodgingUpgradePrimerImpl_Factory create(InterfaceC83974a<InterfaceC56960g<String>> interfaceC83974a, InterfaceC83974a<LodgingUpgradesActionProducer> interfaceC83974a2) {
        return new TripsLodgingUpgradePrimerImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TripsLodgingUpgradePrimerImpl newInstance(InterfaceC56960g<String> interfaceC56960g, LodgingUpgradesActionProducer lodgingUpgradesActionProducer) {
        return new TripsLodgingUpgradePrimerImpl(interfaceC56960g, lodgingUpgradesActionProducer);
    }

    @Override // xt3.InterfaceC83974a
    public TripsLodgingUpgradePrimerImpl get() {
        return newInstance(this.lodgingTripUpgradesCacheImplProvider.get(), this.actionProducerProvider.get());
    }
}
