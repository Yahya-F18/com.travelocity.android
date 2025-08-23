package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.Coords;
import com.expedia.bookings.data.sdui.SDUIExtensionsKt;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalyticsFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.ClientSideImpressionAnalytics;
import s30.TripsActionOrActionContainerAction;
import s30.TripsMapCard;
import s30.TripsMapData;

/* compiled from: SDUITripsMapCardFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsMapCardFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMapCardFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionOrActionContainerFactory;", "actionFactory", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalyticsFactory;", "impressionAnalyticsFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionOrActionContainerFactory;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalyticsFactory;)V", "Ls30/ae;", "card", "Lcom/expedia/bookings/data/sdui/trips/SDUIMapCard;", "create", "(Ls30/ae;)Lcom/expedia/bookings/data/sdui/trips/SDUIMapCard;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionOrActionContainerFactory;", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalyticsFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsMapCardFactoryImpl implements SDUITripsMapCardFactory {

    @NotNull
    private final SDUITripsActionOrActionContainerFactory actionFactory;

    @NotNull
    private final SDUIImpressionAnalyticsFactory impressionAnalyticsFactory;

    public SDUITripsMapCardFactoryImpl(@NotNull SDUITripsActionOrActionContainerFactory actionFactory, @NotNull SDUIImpressionAnalyticsFactory impressionAnalyticsFactory) {
        Intrinsics.checkNotNullParameter(actionFactory, "actionFactory");
        Intrinsics.checkNotNullParameter(impressionAnalyticsFactory, "impressionAnalyticsFactory");
        this.actionFactory = actionFactory;
        this.impressionAnalyticsFactory = impressionAnalyticsFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsMapCardFactory
    @NotNull
    public SDUIMapCard create(@NotNull TripsMapCard card) {
        ClientSideImpressionAnalytics clientSideImpressionAnalytics;
        TripsActionOrActionContainerAction tripsActionOrActionContainerAction;
        Intrinsics.checkNotNullParameter(card, "card");
        TripsMapData tripsMapData = card.getData().getTripsMapData();
        Coords coordsCoordinates = SDUIExtensionsKt.coordinates(tripsMapData);
        TripsMapCard.Action action = card.getAction();
        double lat = coordsCoordinates.getLat();
        double lng = coordsCoordinates.getLng();
        int zoom = tripsMapData.getZoom();
        SDUIImpressionAnalytics sDUIImpressionAnalyticsCreate = null;
        SDUITripsAction sDUITripsActionCreate = (action == null || (tripsActionOrActionContainerAction = action.getTripsActionOrActionContainerAction()) == null) ? null : this.actionFactory.create(tripsActionOrActionContainerAction);
        TripsMapCard.ImpressionTracking impressionTracking = card.getImpressionTracking();
        if (impressionTracking != null && (clientSideImpressionAnalytics = impressionTracking.getClientSideImpressionAnalytics()) != null) {
            sDUIImpressionAnalyticsCreate = this.impressionAnalyticsFactory.create(clientSideImpressionAnalytics);
        }
        return new SDUIMapCard(lat, lng, zoom, sDUITripsActionCreate, sDUIImpressionAnalyticsCreate);
    }
}
