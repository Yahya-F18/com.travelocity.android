package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIExtensionsKt;
import com.expedia.bookings.data.sdui.SDUIImage;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalyticsFactory;
import java.util.List;
import ke.Image;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.ClientSideImpressionAnalytics;
import s30.TripsActionOrActionContainerAction;
import s30.TripsImageTopCard;

/* compiled from: SDUITripsImageTopCardFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsImageTopCardFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsImageTopCardFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionOrActionContainerFactory;", "actionFactory", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalyticsFactory;", "impressionAnalyticsFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionOrActionContainerFactory;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalyticsFactory;)V", "Ls30/bd;", "card", "Lcom/expedia/bookings/data/sdui/trips/SDUIImageTopCard;", "create", "(Ls30/bd;)Lcom/expedia/bookings/data/sdui/trips/SDUIImageTopCard;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionOrActionContainerFactory;", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalyticsFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsImageTopCardFactoryImpl implements SDUITripsImageTopCardFactory {

    @NotNull
    private final SDUITripsActionOrActionContainerFactory actionFactory;

    @NotNull
    private final SDUIImpressionAnalyticsFactory impressionAnalyticsFactory;

    public SDUITripsImageTopCardFactoryImpl(@NotNull SDUITripsActionOrActionContainerFactory actionFactory, @NotNull SDUIImpressionAnalyticsFactory impressionAnalyticsFactory) {
        Intrinsics.checkNotNullParameter(actionFactory, "actionFactory");
        Intrinsics.checkNotNullParameter(impressionAnalyticsFactory, "impressionAnalyticsFactory");
        this.actionFactory = actionFactory;
        this.impressionAnalyticsFactory = impressionAnalyticsFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsImageTopCardFactory
    @NotNull
    public SDUIImageTopCard create(@NotNull TripsImageTopCard card) {
        ClientSideImpressionAnalytics clientSideImpressionAnalytics;
        TripsActionOrActionContainerAction tripsActionOrActionContainerAction;
        Image image;
        Intrinsics.checkNotNullParameter(card, "card");
        TripsImageTopCard.Action action = card.getAction();
        TripsImageTopCard.Background background = card.getBackground();
        SDUIImage sDUIImage = (background == null || (image = background.getImage()) == null) ? null : SDUIExtensionsKt.toSDUIImage(image);
        String primary = card.getPrimary();
        List<String> listM210707f = card.m210707f();
        if (listM210707f == null) {
            listM210707f = C41063f.m123527n();
        }
        List<String> list = listM210707f;
        SDUITripsAction sDUITripsActionCreate = (action == null || (tripsActionOrActionContainerAction = action.getTripsActionOrActionContainerAction()) == null) ? null : this.actionFactory.create(tripsActionOrActionContainerAction);
        TripsImageTopCard.ImpressionTracking impressionTracking = card.getImpressionTracking();
        SDUIImpressionAnalytics sDUIImpressionAnalyticsCreate = (impressionTracking == null || (clientSideImpressionAnalytics = impressionTracking.getClientSideImpressionAnalytics()) == null) ? null : this.impressionAnalyticsFactory.create(clientSideImpressionAnalytics);
        TripsImageTopCard.Accessibility accessibility = card.getAccessibility();
        return new SDUIImageTopCard(sDUIImage, primary, list, sDUITripsActionCreate, sDUIImpressionAnalyticsCreate, accessibility != null ? accessibility.getLabel() : null);
    }
}
