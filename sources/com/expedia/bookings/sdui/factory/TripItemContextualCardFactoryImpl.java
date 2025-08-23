package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.SDUIImage;
import com.expedia.bookings.data.sdui.trips.SDUITripItemContextualCards;
import com.expedia.bookings.sdui.TripItemContextualCardViewModel;
import com.expedia.bookings.sdui.triplist.TripsActionHandler;
import j23.AbstractC36062d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripItemContextualCardFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripItemContextualCardFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripItemContextualCardFactory;", "Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;", "tripsActionHandler", "<init>", "(Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;)V", "Lcom/expedia/bookings/data/sdui/trips/SDUITripItemContextualCards;", "card", "Lj23/d$w;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripItemContextualCards;)Lj23/d$w;", "Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripItemContextualCardFactoryImpl implements TripItemContextualCardFactory {
    public static final int $stable = 8;

    @NotNull
    private final TripsActionHandler tripsActionHandler;

    public TripItemContextualCardFactoryImpl(@NotNull TripsActionHandler tripsActionHandler) {
        Intrinsics.checkNotNullParameter(tripsActionHandler, "tripsActionHandler");
        this.tripsActionHandler = tripsActionHandler;
    }

    @Override // com.expedia.bookings.sdui.factory.TripItemContextualCardFactory
    @NotNull
    public AbstractC36062d.EGTripItemContextualCard create(@NotNull SDUITripItemContextualCards card) {
        String url;
        Intrinsics.checkNotNullParameter(card, "card");
        String tripItemId = card.getTripItemId();
        String tripViewId = card.getTripViewId();
        SDUIImage placeHolder = card.getPlaceHolder();
        DrawableResource.UrlHolder urlHolder = null;
        urlHolder = null;
        if (placeHolder != null && (url = placeHolder.getUrl()) != null) {
            SDUIImage placeHolder2 = card.getPlaceHolder();
            urlHolder = new DrawableResource.UrlHolder(url, placeHolder2 != null ? placeHolder2.getDescription() : null, true);
        }
        return new AbstractC36062d.EGTripItemContextualCard(new TripItemContextualCardViewModel(this.tripsActionHandler, tripItemId, tripViewId, urlHolder));
    }
}
