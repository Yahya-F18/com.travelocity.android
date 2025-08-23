package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIExtensionsKt;
import ke.Image;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s30.TripItemContextualCardsPrimer;

/* compiled from: SDUITripsItemContextualCardFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsItemContextualCardFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsItemContextualCardFactory;", "<init>", "()V", "Ls30/x1;", "card", "Lcom/expedia/bookings/data/sdui/trips/SDUITripItemContextualCards;", "create", "(Ls30/x1;)Lcom/expedia/bookings/data/sdui/trips/SDUITripItemContextualCards;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUITripsItemContextualCardFactoryImpl implements SDUITripsItemContextualCardFactory {
    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsItemContextualCardFactory
    @NotNull
    public SDUITripItemContextualCards create(@NotNull TripItemContextualCardsPrimer card) {
        Image image;
        Intrinsics.checkNotNullParameter(card, "card");
        String tripItemId = card.getTripItemId();
        String tripViewId = card.getTripViewId();
        TripItemContextualCardsPrimer.PlaceHolder placeHolder = card.getPlaceHolder();
        return new SDUITripItemContextualCards(tripItemId, tripViewId, (placeHolder == null || (image = placeHolder.getImage()) == null) ? null : SDUIExtensionsKt.toSDUIImage(image));
    }
}
