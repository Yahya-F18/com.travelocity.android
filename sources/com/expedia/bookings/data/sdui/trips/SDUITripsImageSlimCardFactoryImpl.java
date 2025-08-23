package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIImpressionAnalyticsFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUITripsImageSlimCardFactory.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsImageSlimCardFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsImageSlimCardFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionOrActionContainerFactory;", "actionFactory", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalyticsFactory;", "impressionAnalyticsFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEGDSBadgeFactory;", "egdsBadgeFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCardIconFactory;", "cardIconFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalFactory;", "signalFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionOrActionContainerFactory;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalyticsFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsEGDSBadgeFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsCardIconFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalFactory;)V", "Ls30/pc;", "card", "Lmd0/ox1;", "containerTheme", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsImageSlimCard;", "create", "(Ls30/pc;Lmd0/ox1;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsImageSlimCard;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionOrActionContainerFactory;", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalyticsFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEGDSBadgeFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCardIconFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsImageSlimCardFactoryImpl implements SDUITripsImageSlimCardFactory {

    @NotNull
    private final SDUITripsActionOrActionContainerFactory actionFactory;

    @NotNull
    private final SDUITripsCardIconFactory cardIconFactory;

    @NotNull
    private final SDUITripsEGDSBadgeFactory egdsBadgeFactory;

    @NotNull
    private final SDUIImpressionAnalyticsFactory impressionAnalyticsFactory;

    @NotNull
    private final SDUITripsSignalFactory signalFactory;

    public SDUITripsImageSlimCardFactoryImpl(@NotNull SDUITripsActionOrActionContainerFactory actionFactory, @NotNull SDUIImpressionAnalyticsFactory impressionAnalyticsFactory, @NotNull SDUITripsEGDSBadgeFactory egdsBadgeFactory, @NotNull SDUITripsCardIconFactory cardIconFactory, @NotNull SDUITripsSignalFactory signalFactory) {
        Intrinsics.checkNotNullParameter(actionFactory, "actionFactory");
        Intrinsics.checkNotNullParameter(impressionAnalyticsFactory, "impressionAnalyticsFactory");
        Intrinsics.checkNotNullParameter(egdsBadgeFactory, "egdsBadgeFactory");
        Intrinsics.checkNotNullParameter(cardIconFactory, "cardIconFactory");
        Intrinsics.checkNotNullParameter(signalFactory, "signalFactory");
        this.actionFactory = actionFactory;
        this.impressionAnalyticsFactory = impressionAnalyticsFactory;
        this.egdsBadgeFactory = egdsBadgeFactory;
        this.cardIconFactory = cardIconFactory;
        this.signalFactory = signalFactory;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003f  */
    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsImageSlimCardFactory
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.expedia.bookings.data.sdui.trips.SDUITripsImageSlimCard create(@org.jetbrains.annotations.NotNull s30.TripsImageSlimCard r25, md0.ox1 r26) {
        /*
            Method dump skipped, instructions count: 510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.data.sdui.trips.SDUITripsImageSlimCardFactoryImpl.create(s30.pc, md0.ox1):com.expedia.bookings.data.sdui.trips.SDUITripsImageSlimCard");
    }
}
