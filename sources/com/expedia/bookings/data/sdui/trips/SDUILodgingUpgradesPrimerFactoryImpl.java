package com.expedia.bookings.data.sdui.trips;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s30.LodgingUpgradesPrimer;

/* compiled from: SDUILodgingUpgradesPrimerFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUILodgingUpgradesPrimerFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUILodgingUpgradesPrimerFactory;", "<init>", "()V", "Ls30/g0;", "primer", "Lcom/expedia/bookings/data/sdui/trips/SDUILodgingUpgradesPrimer;", "create", "(Ls30/g0;)Lcom/expedia/bookings/data/sdui/trips/SDUILodgingUpgradesPrimer;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUILodgingUpgradesPrimerFactoryImpl implements SDUILodgingUpgradesPrimerFactory {
    @Override // com.expedia.bookings.data.sdui.trips.SDUILodgingUpgradesPrimerFactory
    @NotNull
    public SDUILodgingUpgradesPrimer create(@NotNull LodgingUpgradesPrimer primer) {
        Intrinsics.checkNotNullParameter(primer, "primer");
        return new SDUILodgingUpgradesPrimer(primer.getItineraryNumber(), null);
    }
}
