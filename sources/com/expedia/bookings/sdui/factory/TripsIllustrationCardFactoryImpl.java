package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.utils.ResourceFinder;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.trips.SDUIIllustrationCard;
import com.expedia.bookings.sdui.TripsIllustrationCardViewModel;
import j23.AbstractC36062d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsIllustrationCardFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsIllustrationCardFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsIllustrationCardFactory;", "Lcom/expedia/bookings/androidcommon/utils/ResourceFinder;", "resourceFinder", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/ResourceFinder;)V", "Lcom/expedia/bookings/data/sdui/trips/SDUIIllustrationCard;", "card", "Lj23/d$h0;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUIIllustrationCard;)Lj23/d$h0;", "Lcom/expedia/bookings/androidcommon/utils/ResourceFinder;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsIllustrationCardFactoryImpl implements TripsIllustrationCardFactory {
    public static final int $stable = 8;

    @NotNull
    private final ResourceFinder resourceFinder;

    public TripsIllustrationCardFactoryImpl(@NotNull ResourceFinder resourceFinder) {
        Intrinsics.checkNotNullParameter(resourceFinder, "resourceFinder");
        this.resourceFinder = resourceFinder;
    }

    @Override // com.expedia.bookings.sdui.factory.TripsIllustrationCardFactory
    @NotNull
    public AbstractC36062d.IllustrationCard create(@NotNull SDUIIllustrationCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        Integer drawableResId = this.resourceFinder.getDrawableResId("illustration__" + card.getId());
        return new AbstractC36062d.IllustrationCard(new TripsIllustrationCardViewModel(drawableResId != null ? new DrawableResource.ResIdHolder(drawableResId.intValue(), card.getDescription(), true) : new DrawableResource.UrlHolder(card.getUrl(), card.getDescription(), false, 4, null), card.getImpressionAnalytics()));
    }
}
