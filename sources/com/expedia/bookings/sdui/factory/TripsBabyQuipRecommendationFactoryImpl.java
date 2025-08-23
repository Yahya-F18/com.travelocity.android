package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.data.sdui.trips.SDUITripsBabyQuipRecommendation;
import com.expedia.bookings.sdui.TripsBabyQuipRecommendationViewModel;
import j23.AbstractC36062d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsBabyQuipRecommendationFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsBabyQuipRecommendationFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsBabyQuipRecommendationFactory;", "<init>", "()V", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsBabyQuipRecommendation;", "card", "Lj23/d$d1;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsBabyQuipRecommendation;)Lj23/d$d1;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsBabyQuipRecommendationFactoryImpl implements TripsBabyQuipRecommendationFactory {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.sdui.factory.TripsBabyQuipRecommendationFactory
    @NotNull
    public AbstractC36062d.TripsBabyQuipRecommendation create(@NotNull SDUITripsBabyQuipRecommendation card) {
        Intrinsics.checkNotNullParameter(card, "card");
        return new AbstractC36062d.TripsBabyQuipRecommendation(new TripsBabyQuipRecommendationViewModel(card.getTripEncodedItemId(), card.getTripViewId(), card.getTripsScreen()));
    }
}
