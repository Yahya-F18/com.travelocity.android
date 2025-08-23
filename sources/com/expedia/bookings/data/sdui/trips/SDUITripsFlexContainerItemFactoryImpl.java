package com.expedia.bookings.data.sdui.trips;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s30.TripsAvatarGroup;
import s30.TripsButton;
import s30.TripsEmbeddedContentCard;
import s30.TripsFlexContainerItem;

/* compiled from: SDUITripsFlexContainerItemFactory.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsFlexContainerItemFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsFlexContainerItemFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsButtonFactory;", "tripsButtonFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAvatarGroupFactory;", "avatarGroupFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmbeddedContentCardFactory;", "tripsEmbeddedContentCardFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsButtonFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsAvatarGroupFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmbeddedContentCardFactory;)V", "Ls30/ia;", "item", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsFlexContainerItem;", "create", "(Ls30/ia;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsFlexContainerItem;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsButtonFactory;", "getTripsButtonFactory", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsButtonFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAvatarGroupFactory;", "getAvatarGroupFactory", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsAvatarGroupFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmbeddedContentCardFactory;", "getTripsEmbeddedContentCardFactory", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmbeddedContentCardFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUITripsFlexContainerItemFactoryImpl implements SDUITripsFlexContainerItemFactory {

    @NotNull
    private final SDUITripsAvatarGroupFactory avatarGroupFactory;

    @NotNull
    private final SDUITripsButtonFactory tripsButtonFactory;

    @NotNull
    private final SDUITripsEmbeddedContentCardFactory tripsEmbeddedContentCardFactory;

    public SDUITripsFlexContainerItemFactoryImpl(@NotNull SDUITripsButtonFactory tripsButtonFactory, @NotNull SDUITripsAvatarGroupFactory avatarGroupFactory, @NotNull SDUITripsEmbeddedContentCardFactory tripsEmbeddedContentCardFactory) {
        Intrinsics.checkNotNullParameter(tripsButtonFactory, "tripsButtonFactory");
        Intrinsics.checkNotNullParameter(avatarGroupFactory, "avatarGroupFactory");
        Intrinsics.checkNotNullParameter(tripsEmbeddedContentCardFactory, "tripsEmbeddedContentCardFactory");
        this.tripsButtonFactory = tripsButtonFactory;
        this.avatarGroupFactory = avatarGroupFactory;
        this.tripsEmbeddedContentCardFactory = tripsEmbeddedContentCardFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsFlexContainerItemFactory
    public SDUITripsFlexContainerItem create(@NotNull TripsFlexContainerItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        TripsButton tripsButton = item.getTripsButton();
        TripsAvatarGroup tripsAvatarGroup = item.getTripsAvatarGroup();
        TripsEmbeddedContentCard tripsEmbeddedContentCard = item.getTripsEmbeddedContentCard();
        if (tripsButton != null) {
            return SDUIButton.copy$default(this.tripsButtonFactory.create(tripsButton), null, null, item.getGrow(), 3, null);
        }
        if (tripsAvatarGroup != null) {
            return SDUITripsAvatarGroup.copy$default(this.avatarGroupFactory.create(tripsAvatarGroup), null, null, false, null, null, item.getGrow(), 31, null);
        }
        if (tripsEmbeddedContentCard != null) {
            return SDUITripsEmbeddedContentCard.copy$default(this.tripsEmbeddedContentCardFactory.create(tripsEmbeddedContentCard), null, null, null, item.getGrow(), 7, null);
        }
        return null;
    }

    @NotNull
    public final SDUITripsAvatarGroupFactory getAvatarGroupFactory() {
        return this.avatarGroupFactory;
    }

    @NotNull
    public final SDUITripsButtonFactory getTripsButtonFactory() {
        return this.tripsButtonFactory;
    }

    @NotNull
    public final SDUITripsEmbeddedContentCardFactory getTripsEmbeddedContentCardFactory() {
        return this.tripsEmbeddedContentCardFactory;
    }
}
