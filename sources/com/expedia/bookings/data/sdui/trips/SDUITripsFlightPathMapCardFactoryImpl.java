package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.Coords;
import com.expedia.bookings.data.sdui.Path;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalyticsFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.ClientSideImpressionAnalytics;
import s30.TripsActionOrActionContainerAction;
import s30.TripsFlightPathMapCard;

/* compiled from: SDUITripsFlightPathMapCardFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsFlightPathMapCardFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsFlightPathMapCardFactory;", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalyticsFactory;", "impressionAnalyticsFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionOrActionContainerFactory;", "actionFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalyticsFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionOrActionContainerFactory;)V", "Ls30/ka;", "flightPathMapCard", "Lcom/expedia/bookings/data/sdui/trips/SDUIFlightPathMapCard;", "create", "(Ls30/ka;)Lcom/expedia/bookings/data/sdui/trips/SDUIFlightPathMapCard;", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalyticsFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionOrActionContainerFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsFlightPathMapCardFactoryImpl implements SDUITripsFlightPathMapCardFactory {

    @NotNull
    private final SDUITripsActionOrActionContainerFactory actionFactory;

    @NotNull
    private final SDUIImpressionAnalyticsFactory impressionAnalyticsFactory;

    public SDUITripsFlightPathMapCardFactoryImpl(@NotNull SDUIImpressionAnalyticsFactory impressionAnalyticsFactory, @NotNull SDUITripsActionOrActionContainerFactory actionFactory) {
        Intrinsics.checkNotNullParameter(impressionAnalyticsFactory, "impressionAnalyticsFactory");
        Intrinsics.checkNotNullParameter(actionFactory, "actionFactory");
        this.impressionAnalyticsFactory = impressionAnalyticsFactory;
        this.actionFactory = actionFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsFlightPathMapCardFactory
    @NotNull
    public SDUIFlightPathMapCard create(@NotNull TripsFlightPathMapCard flightPathMapCard) {
        TripsActionOrActionContainerAction tripsActionOrActionContainerAction;
        ClientSideImpressionAnalytics clientSideImpressionAnalytics;
        Intrinsics.checkNotNullParameter(flightPathMapCard, "flightPathMapCard");
        TripsFlightPathMapCard.ImpressionTracking impressionTracking = flightPathMapCard.getImpressionTracking();
        SDUITripsAction sDUITripsActionCreate = null;
        SDUIImpressionAnalytics sDUIImpressionAnalyticsCreate = (impressionTracking == null || (clientSideImpressionAnalytics = impressionTracking.getClientSideImpressionAnalytics()) == null) ? null : this.impressionAnalyticsFactory.create(clientSideImpressionAnalytics);
        List<TripsFlightPathMapCard.Path> listM211677a = flightPathMapCard.getData().m211677a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM211677a, 10));
        Iterator<T> it = listM211677a.iterator();
        while (it.hasNext()) {
            List<TripsFlightPathMapCard.Coordinate> listM211680a = ((TripsFlightPathMapCard.Path) it.next()).m211680a();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM211680a, 10));
            for (TripsFlightPathMapCard.Coordinate coordinate : listM211680a) {
                arrayList2.add(new Coords(coordinate.getLatitude(), coordinate.getLongitude()));
            }
            arrayList.add(new Path(arrayList2));
        }
        TripsFlightPathMapCard.Action action = flightPathMapCard.getAction();
        if (action != null && (tripsActionOrActionContainerAction = action.getTripsActionOrActionContainerAction()) != null) {
            sDUITripsActionCreate = this.actionFactory.create(tripsActionOrActionContainerAction);
        }
        return new SDUIFlightPathMapCard(sDUIImpressionAnalyticsCreate, arrayList, sDUITripsActionCreate);
    }
}
