package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIMarkFactory;
import com.expedia.bookings.data.sdui.SDUITripsEmblem;
import ke.Mark;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s30.TripsBadge;
import s30.TripsEgdsBadge;
import s30.TripsEmblemsInlineContent;

/* compiled from: SDUITripsEmblemsInlineContentFactory.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmblemsInlineContentFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmblemsInlineContentFactory;", "Lcom/expedia/bookings/data/sdui/SDUIMarkFactory;", "markFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsBadgeFactory;", "tripsBadgeFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEGDSBadgeFactory;", "egdsBadgeFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIMarkFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsBadgeFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsEGDSBadgeFactory;)V", "Ls30/u9$a;", "emblem", "Lcom/expedia/bookings/data/sdui/SDUITripsEmblem;", "create", "(Ls30/u9$a;)Lcom/expedia/bookings/data/sdui/SDUITripsEmblem;", "Lcom/expedia/bookings/data/sdui/SDUIMarkFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsBadgeFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEGDSBadgeFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUITripsEmblemsInlineContentFactoryImpl implements SDUITripsEmblemsInlineContentFactory {

    @NotNull
    private final SDUITripsEGDSBadgeFactory egdsBadgeFactory;

    @NotNull
    private final SDUIMarkFactory markFactory;

    @NotNull
    private final SDUITripsBadgeFactory tripsBadgeFactory;

    public SDUITripsEmblemsInlineContentFactoryImpl(@NotNull SDUIMarkFactory markFactory, @NotNull SDUITripsBadgeFactory tripsBadgeFactory, @NotNull SDUITripsEGDSBadgeFactory egdsBadgeFactory) {
        Intrinsics.checkNotNullParameter(markFactory, "markFactory");
        Intrinsics.checkNotNullParameter(tripsBadgeFactory, "tripsBadgeFactory");
        Intrinsics.checkNotNullParameter(egdsBadgeFactory, "egdsBadgeFactory");
        this.markFactory = markFactory;
        this.tripsBadgeFactory = tripsBadgeFactory;
        this.egdsBadgeFactory = egdsBadgeFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsEmblemsInlineContentFactory
    public SDUITripsEmblem create(@NotNull TripsEmblemsInlineContent.Emblem emblem) {
        Intrinsics.checkNotNullParameter(emblem, "emblem");
        Mark mark = emblem.getMark();
        TripsBadge tripsBadge = emblem.getTripsBadge();
        TripsEgdsBadge tripsEgdsBadge = emblem.getTripsEgdsBadge();
        if (mark != null) {
            return this.markFactory.create(mark);
        }
        if (tripsBadge != null) {
            return this.tripsBadgeFactory.create(tripsBadge);
        }
        if (tripsEgdsBadge != null) {
            return this.egdsBadgeFactory.create(tripsEgdsBadge);
        }
        return null;
    }
}
