package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.data.sdui.trips.SDUITripItemCustomerSupport;
import com.expedia.bookings.sdui.TripItemCustomerSupportViewModel;
import com.expedia.bookings.sdui.triplist.TripsActionHandler;
import j23.AbstractC36062d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripItemCustomerSupportFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripItemCustomerSupportFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripItemCustomerSupportFactory;", "Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;", "tripsActionHandler", "<init>", "(Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;)V", "Lcom/expedia/bookings/data/sdui/trips/SDUITripItemCustomerSupport;", "card", "Lj23/d$f1;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripItemCustomerSupport;)Lj23/d$f1;", "Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripItemCustomerSupportFactoryImpl implements TripItemCustomerSupportFactory {
    public static final int $stable = 8;

    @NotNull
    private final TripsActionHandler tripsActionHandler;

    public TripItemCustomerSupportFactoryImpl(@NotNull TripsActionHandler tripsActionHandler) {
        Intrinsics.checkNotNullParameter(tripsActionHandler, "tripsActionHandler");
        this.tripsActionHandler = tripsActionHandler;
    }

    @Override // com.expedia.bookings.sdui.factory.TripItemCustomerSupportFactory
    @NotNull
    public AbstractC36062d.TripsItemCustomerSupport create(@NotNull SDUITripItemCustomerSupport card) {
        Intrinsics.checkNotNullParameter(card, "card");
        return new AbstractC36062d.TripsItemCustomerSupport(new TripItemCustomerSupportViewModel(this.tripsActionHandler, card.getTripItemId(), card.getTripViewId()));
    }
}
