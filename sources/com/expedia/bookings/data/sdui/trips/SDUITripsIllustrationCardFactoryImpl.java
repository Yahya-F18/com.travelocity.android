package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalyticsFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.ClientSideImpressionAnalytics;
import s30.TripsIllustrationCard;

/* compiled from: SDUITripsIllustrationCardFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsIllustrationCardFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsIllustrationCardFactory;", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalyticsFactory;", "impressionAnalyticsFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalyticsFactory;)V", "Ls30/lc;", "card", "Lcom/expedia/bookings/data/sdui/trips/SDUIIllustrationCard;", "create", "(Ls30/lc;)Lcom/expedia/bookings/data/sdui/trips/SDUIIllustrationCard;", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalyticsFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsIllustrationCardFactoryImpl implements SDUITripsIllustrationCardFactory {

    @NotNull
    private final SDUIImpressionAnalyticsFactory impressionAnalyticsFactory;

    public SDUITripsIllustrationCardFactoryImpl(@NotNull SDUIImpressionAnalyticsFactory impressionAnalyticsFactory) {
        Intrinsics.checkNotNullParameter(impressionAnalyticsFactory, "impressionAnalyticsFactory");
        this.impressionAnalyticsFactory = impressionAnalyticsFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsIllustrationCardFactory
    public SDUIIllustrationCard create(@NotNull TripsIllustrationCard card) {
        ClientSideImpressionAnalytics clientSideImpressionAnalytics;
        Intrinsics.checkNotNullParameter(card, "card");
        TripsIllustrationCard.Illustration illustration = card.getIllustration();
        SDUIImpressionAnalytics sDUIImpressionAnalyticsCreate = null;
        if (illustration == null) {
            return null;
        }
        String url = illustration.getUrl();
        String description = illustration.getDescription();
        TripsIllustrationCard.ImpressionTracking impressionTracking = card.getImpressionTracking();
        if (impressionTracking != null && (clientSideImpressionAnalytics = impressionTracking.getClientSideImpressionAnalytics()) != null) {
            sDUIImpressionAnalyticsCreate = this.impressionAnalyticsFactory.create(clientSideImpressionAnalytics);
        }
        return new SDUIIllustrationCard(url, description, sDUIImpressionAnalyticsCreate, illustration.getId());
    }
}
