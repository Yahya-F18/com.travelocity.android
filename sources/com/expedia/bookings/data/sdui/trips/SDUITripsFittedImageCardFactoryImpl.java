package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIExtensionsKt;
import com.expedia.bookings.data.sdui.SDUIImage;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalyticsFactory;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.ClientSideImpressionAnalytics;
import s30.TripsFittedImageCard;

/* compiled from: SDUITripsFittedImageCardFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsFittedImageCardFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsFittedImageCardFactory;", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalyticsFactory;", "impressionAnalyticsFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalyticsFactory;)V", "Ls30/ba;", "card", "Lcom/expedia/bookings/data/sdui/trips/SDUIFittedImageCard;", "create", "(Ls30/ba;)Lcom/expedia/bookings/data/sdui/trips/SDUIFittedImageCard;", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalyticsFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsFittedImageCardFactoryImpl implements SDUITripsFittedImageCardFactory {

    @NotNull
    private final SDUIImpressionAnalyticsFactory impressionAnalyticsFactory;

    public SDUITripsFittedImageCardFactoryImpl(@NotNull SDUIImpressionAnalyticsFactory impressionAnalyticsFactory) {
        Intrinsics.checkNotNullParameter(impressionAnalyticsFactory, "impressionAnalyticsFactory");
        this.impressionAnalyticsFactory = impressionAnalyticsFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsFittedImageCardFactory
    @NotNull
    public SDUIFittedImageCard create(@NotNull TripsFittedImageCard card) {
        ClientSideImpressionAnalytics clientSideImpressionAnalytics;
        Intrinsics.checkNotNullParameter(card, "card");
        SDUIImage sDUIImage = SDUIExtensionsKt.toSDUIImage(card.getImage().getImage());
        String primary = card.getPrimary();
        List<String> listM210681d = card.m210681d();
        if (listM210681d == null) {
            listM210681d = C41063f.m123527n();
        }
        TripsFittedImageCard.ImpressionTracking impressionTracking = card.getImpressionTracking();
        return new SDUIFittedImageCard(sDUIImage, primary, listM210681d, (impressionTracking == null || (clientSideImpressionAnalytics = impressionTracking.getClientSideImpressionAnalytics()) == null) ? null : this.impressionAnalyticsFactory.create(clientSideImpressionAnalytics));
    }
}
