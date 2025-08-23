package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.data.sdui.trips.SDUITripsContent;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsContentListFactory.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J+\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsContentListFactory;", "", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsContentList;", "tripsContentList", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "impressionAnalytics", "", "Lj23/d;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsContentList;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;)Ljava/util/List;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TripsContentListFactory {
    @NotNull
    List<AbstractC36062d<?>> create(@NotNull SDUITripsContent.TripsContentList tripsContentList, SDUIImpressionAnalytics impressionAnalytics);
}
