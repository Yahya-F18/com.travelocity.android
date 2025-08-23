package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.pricepresentation.PricePresentationFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p587rx.PricePresentation;
import s30.TripsPricePresentation;

/* compiled from: SDUITripsPricePresentationFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsPricePresentationFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsPricePresentationFactory;", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationFactory;", "pricePresentationFactory", "<init>", "(Lcom/expedia/bookings/data/pricepresentation/PricePresentationFactory;)V", "Ls30/aj;", "pricePresentation", "Lcom/expedia/bookings/data/sdui/trips/SDUIPricePresentationCard;", "create", "(Ls30/aj;)Lcom/expedia/bookings/data/sdui/trips/SDUIPricePresentationCard;", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUITripsPricePresentationFactoryImpl implements SDUITripsPricePresentationFactory {

    @NotNull
    private final PricePresentationFactory pricePresentationFactory;

    public SDUITripsPricePresentationFactoryImpl(@NotNull PricePresentationFactory pricePresentationFactory) {
        Intrinsics.checkNotNullParameter(pricePresentationFactory, "pricePresentationFactory");
        this.pricePresentationFactory = pricePresentationFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsPricePresentationFactory
    public SDUIPricePresentationCard create(@NotNull TripsPricePresentation pricePresentation) {
        PricePresentation pricePresentation2;
        Intrinsics.checkNotNullParameter(pricePresentation, "pricePresentation");
        TripsPricePresentation.PricePresentation pricePresentation3 = pricePresentation.getPricePresentation();
        if (pricePresentation3 == null || (pricePresentation2 = pricePresentation3.getPricePresentation()) == null) {
            return null;
        }
        return new SDUIPricePresentationCard(this.pricePresentationFactory.create(pricePresentation2));
    }
}
