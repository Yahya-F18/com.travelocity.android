package com.expedia.cars.components.mockData;

import com.expedia.cars.data.details.Mark;
import com.expedia.cars.data.details.OfferBadge;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: MockOfferBadge.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/cars/components/mockData/MockOfferBadge;", "", "<init>", "()V", "offerBadge", "Lcom/expedia/cars/data/details/OfferBadge;", "offerBadgeWithMarkIcon", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class MockOfferBadge {
    public static final int $stable = 0;

    @NotNull
    public static final MockOfferBadge INSTANCE = new MockOfferBadge();

    private MockOfferBadge() {
    }

    @NotNull
    public final OfferBadge offerBadge() {
        return new OfferBadge(null, new Mark("onekey__platinum", "https://a.travel-assets.com/egds/marks/onekey__platinum.svg"), "You'll earn $1.37 in OneKeyCash™ on this car rental", "");
    }

    @NotNull
    public final OfferBadge offerBadgeWithMarkIcon() {
        return new OfferBadge(null, new Mark("mark__onekey__platinum", "https://a.travel-assets.com/egds/marks/onekey__platinum.svg"), "You'll earn $1.37 in OneKeyCash™ on this car rental", "");
    }
}
