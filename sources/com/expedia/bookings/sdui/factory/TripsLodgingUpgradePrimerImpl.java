package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.data.sdui.trips.SDUILodgingUpgradesPrimer;
import com.expedia.bookings.sdui.lodgingupgrades.LodgingUpgradesActionProducer;
import com.expedia.bookings.sdui.lodgingupgrades.LodgingUpgradesViewModelImpl;
import j23.AbstractC36062d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import o33.InterfaceC56960g;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsLodgingUpgradePrimerFactory.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsLodgingUpgradePrimerImpl;", "Lcom/expedia/bookings/sdui/factory/TripsLodgingUpgradePrimerFactory;", "Lo33/g;", "", "lodgingTripUpgradesCacheImpl", "Lcom/expedia/bookings/sdui/lodgingupgrades/LodgingUpgradesActionProducer;", "actionProducer", "<init>", "(Lo33/g;Lcom/expedia/bookings/sdui/lodgingupgrades/LodgingUpgradesActionProducer;)V", "Lcom/expedia/bookings/data/sdui/trips/SDUILodgingUpgradesPrimer;", "primer", "Lj23/d$n;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUILodgingUpgradesPrimer;)Lj23/d$n;", "Lo33/g;", "Lcom/expedia/bookings/sdui/lodgingupgrades/LodgingUpgradesActionProducer;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsLodgingUpgradePrimerImpl implements TripsLodgingUpgradePrimerFactory {
    public static final int $stable = 8;

    @NotNull
    private final LodgingUpgradesActionProducer actionProducer;

    @NotNull
    private final InterfaceC56960g<String> lodgingTripUpgradesCacheImpl;

    public TripsLodgingUpgradePrimerImpl(@NotNull InterfaceC56960g<String> lodgingTripUpgradesCacheImpl, @NotNull LodgingUpgradesActionProducer actionProducer) {
        Intrinsics.checkNotNullParameter(lodgingTripUpgradesCacheImpl, "lodgingTripUpgradesCacheImpl");
        Intrinsics.checkNotNullParameter(actionProducer, "actionProducer");
        this.lodgingTripUpgradesCacheImpl = lodgingTripUpgradesCacheImpl;
        this.actionProducer = actionProducer;
    }

    @Override // com.expedia.bookings.sdui.factory.TripsLodgingUpgradePrimerFactory
    @NotNull
    public AbstractC36062d.EGLodgingUpgrade create(@NotNull SDUILodgingUpgradesPrimer primer) {
        Intrinsics.checkNotNullParameter(primer, "primer");
        return new AbstractC36062d.EGLodgingUpgrade(new LodgingUpgradesViewModelImpl(primer.getItineraryNumber(), null, this.lodgingTripUpgradesCacheImpl, this.actionProducer, 2, null));
    }
}
