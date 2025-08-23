package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIImpressionAnalyticsFactory;
import com.expedia.bookings.utils.StringExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.ClientSideImpressionAnalytics;
import s30.TripsContentCard;

/* compiled from: SDUITripsContentCardFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsContentCardFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContentCardFactory;", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalyticsFactory;", "impressionAnalyticsFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContentFactory;", "tripsContentFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalyticsFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsContentFactory;)V", "Ls30/n5;", "card", "Lcom/expedia/bookings/data/sdui/trips/SDUIContentCard;", "create", "(Ls30/n5;)Lcom/expedia/bookings/data/sdui/trips/SDUIContentCard;", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalyticsFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContentFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsContentCardFactoryImpl implements SDUITripsContentCardFactory {

    @NotNull
    private final SDUIImpressionAnalyticsFactory impressionAnalyticsFactory;

    @NotNull
    private final SDUITripsContentFactory tripsContentFactory;

    public SDUITripsContentCardFactoryImpl(@NotNull SDUIImpressionAnalyticsFactory impressionAnalyticsFactory, @NotNull SDUITripsContentFactory tripsContentFactory) {
        Intrinsics.checkNotNullParameter(impressionAnalyticsFactory, "impressionAnalyticsFactory");
        Intrinsics.checkNotNullParameter(tripsContentFactory, "tripsContentFactory");
        this.impressionAnalyticsFactory = impressionAnalyticsFactory;
        this.tripsContentFactory = tripsContentFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsContentCardFactory
    @NotNull
    public SDUIContentCard create(@NotNull TripsContentCard card) {
        ClientSideImpressionAnalytics clientSideImpressionAnalytics;
        Intrinsics.checkNotNullParameter(card, "card");
        String strNullIfBlank = StringExtKt.nullIfBlank(card.getPrimary());
        List<TripsContentCard.Row> listM211892c = card.m211892c();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM211892c.iterator();
        while (it.hasNext()) {
            SDUITripsContent sDUITripsContentCreate = this.tripsContentFactory.create(((TripsContentCard.Row) it.next()).getTripsContent());
            if (sDUITripsContentCreate != null) {
                arrayList.add(sDUITripsContentCreate);
            }
        }
        TripsContentCard.ImpressionTracking impressionTracking = card.getImpressionTracking();
        return new SDUIContentCard(strNullIfBlank, arrayList, (impressionTracking == null || (clientSideImpressionAnalytics = impressionTracking.getClientSideImpressionAnalytics()) == null) ? null : this.impressionAnalyticsFactory.create(clientSideImpressionAnalytics));
    }
}
