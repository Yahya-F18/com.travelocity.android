package com.expedia.bookings.services.trips;

import com.expedia.bookings.services.repo.GraphDataParser;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import o30.SavedUpcomingTripCarouselQuery;
import org.jetbrains.annotations.NotNull;

/* compiled from: SavedUpComingTripDataParser.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/services/trips/SavedUpcomingTripDataParser;", "Lcom/expedia/bookings/services/repo/GraphDataParser;", "Lo30/f$e;", "Lo30/f$h;", "<init>", "()V", "data", "parse", "(Lo30/f$e;)Lo30/f$h;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class SavedUpcomingTripDataParser implements GraphDataParser<SavedUpcomingTripCarouselQuery.Data, SavedUpcomingTripCarouselQuery.TripsCollection> {
    @Override // com.expedia.bookings.services.repo.GraphDataParser
    @NotNull
    public SavedUpcomingTripCarouselQuery.TripsCollection parse(@NotNull SavedUpcomingTripCarouselQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return data.getTripsCollection();
    }
}
