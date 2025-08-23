package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIImpressionAnalyticsFactory;
import com.expedia.bookings.utils.StringExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.ClientSideImpressionAnalytics;
import s30.TripsEmbeddedContentCard;

/* compiled from: SDUITripsEmbeddedContentCardFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmbeddedContentCardFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmbeddedContentCardFactory;", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalyticsFactory;", "impressionAnalyticsFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmbeddedContentListFactory;", "tripsEmbeddedContentListFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalyticsFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmbeddedContentListFactory;)V", "Ls30/g9;", "embeddedContentCard", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmbeddedContentCard;", "create", "(Ls30/g9;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmbeddedContentCard;", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalyticsFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmbeddedContentListFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsEmbeddedContentCardFactoryImpl implements SDUITripsEmbeddedContentCardFactory {

    @NotNull
    private final SDUIImpressionAnalyticsFactory impressionAnalyticsFactory;

    @NotNull
    private final SDUITripsEmbeddedContentListFactory tripsEmbeddedContentListFactory;

    public SDUITripsEmbeddedContentCardFactoryImpl(@NotNull SDUIImpressionAnalyticsFactory impressionAnalyticsFactory, @NotNull SDUITripsEmbeddedContentListFactory tripsEmbeddedContentListFactory) {
        Intrinsics.checkNotNullParameter(impressionAnalyticsFactory, "impressionAnalyticsFactory");
        Intrinsics.checkNotNullParameter(tripsEmbeddedContentListFactory, "tripsEmbeddedContentListFactory");
        this.impressionAnalyticsFactory = impressionAnalyticsFactory;
        this.tripsEmbeddedContentListFactory = tripsEmbeddedContentListFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsEmbeddedContentCardFactory
    @NotNull
    public SDUITripsEmbeddedContentCard create(@NotNull TripsEmbeddedContentCard embeddedContentCard) {
        ClientSideImpressionAnalytics clientSideImpressionAnalytics;
        Intrinsics.checkNotNullParameter(embeddedContentCard, "embeddedContentCard");
        String strNullIfBlank = StringExtKt.nullIfBlank(embeddedContentCard.getPrimary());
        List<TripsEmbeddedContentCard.Item> listM211271b = embeddedContentCard.m211271b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM211271b, 10));
        Iterator<T> it = listM211271b.iterator();
        while (it.hasNext()) {
            arrayList.add(this.tripsEmbeddedContentListFactory.create(((TripsEmbeddedContentCard.Item) it.next()).getTripsEmbeddedContentList()));
        }
        TripsEmbeddedContentCard.ImpressionTracking impressionTracking = embeddedContentCard.getImpressionTracking();
        return new SDUITripsEmbeddedContentCard(strNullIfBlank, arrayList, (impressionTracking == null || (clientSideImpressionAnalytics = impressionTracking.getClientSideImpressionAnalytics()) == null) ? null : this.impressionAnalyticsFactory.create(clientSideImpressionAnalytics), (Double) null, 8, (DefaultConstructorMarker) null);
    }
}
