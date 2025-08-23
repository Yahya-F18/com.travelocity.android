package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.data.sdui.trips.SDUITripsEducationCard;
import com.expedia.bookings.sdui.TripsEducationCardViewModel;
import com.expedia.bookings.sdui.triplist.TripsActionHandler;
import com.expedia.trips.common.navigation.TripsNavigator;
import j23.AbstractC36062d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsEducationCardFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsEducationCardFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsEducationCardFactory;", "Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;", "tripsActionHandler", "Lcom/expedia/trips/common/navigation/TripsNavigator;", "tripsNavigator", "<init>", "(Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;Lcom/expedia/trips/common/navigation/TripsNavigator;)V", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEducationCard;", "card", "Lj23/d$e1;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsEducationCard;)Lj23/d$e1;", "Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;", "Lcom/expedia/trips/common/navigation/TripsNavigator;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsEducationCardFactoryImpl implements TripsEducationCardFactory {
    public static final int $stable = 0;

    @NotNull
    private final TripsActionHandler tripsActionHandler;

    @NotNull
    private final TripsNavigator tripsNavigator;

    public TripsEducationCardFactoryImpl(@NotNull TripsActionHandler tripsActionHandler, @NotNull TripsNavigator tripsNavigator) {
        Intrinsics.checkNotNullParameter(tripsActionHandler, "tripsActionHandler");
        Intrinsics.checkNotNullParameter(tripsNavigator, "tripsNavigator");
        this.tripsActionHandler = tripsActionHandler;
        this.tripsNavigator = tripsNavigator;
    }

    @Override // com.expedia.bookings.sdui.factory.TripsEducationCardFactory
    @NotNull
    public AbstractC36062d.TripsEducationCard create(@NotNull SDUITripsEducationCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        return new AbstractC36062d.TripsEducationCard(new TripsEducationCardViewModel(this.tripsActionHandler, this.tripsNavigator));
    }
}
