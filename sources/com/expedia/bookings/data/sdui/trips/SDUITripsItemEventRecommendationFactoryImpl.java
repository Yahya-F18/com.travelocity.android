package com.expedia.bookings.data.sdui.trips;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s30.EventRecommendationPrimer;

/* compiled from: SDUITripsItemEventRecommendationFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsItemEventRecommendationFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsItemEventRecommendationFactory;", "<init>", "()V", "Ls30/u;", "card", "Lcom/expedia/bookings/data/sdui/trips/SDUITripItemEventRecommendation;", "create", "(Ls30/u;)Lcom/expedia/bookings/data/sdui/trips/SDUITripItemEventRecommendation;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUITripsItemEventRecommendationFactoryImpl implements SDUITripsItemEventRecommendationFactory {
    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsItemEventRecommendationFactory
    @NotNull
    public SDUITripItemEventRecommendation create(@NotNull EventRecommendationPrimer card) {
        Intrinsics.checkNotNullParameter(card, "card");
        return new SDUITripItemEventRecommendation(card.getErTripItemId(), card.getErTripViewId());
    }
}
