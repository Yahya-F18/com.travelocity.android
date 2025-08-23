package com.expedia.bookings.storefront.uniquestays;

import com.expedia.bookings.androidcommon.uilistitem.DiscoveryCollectionCarouselItem;
import com.expedia.bookings.androidcommon.uilistitem.UIListItemIds;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniqueStaysCarouseIItemFactory.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\n\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/storefront/uniquestays/UniqueStaysCarouselItemFactoryImpl;", "Lcom/expedia/bookings/storefront/uniquestays/UniqueStaysCarouselItemFactory;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "uniqueStaysIdVariant1", "", "uniqueStaysIdVariant2", "createUniqueStaysCarouselItem", "Lcom/expedia/bookings/androidcommon/uilistitem/DiscoveryCollectionCarouselItem;", "getCollectionId", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class UniqueStaysCarouselItemFactoryImpl implements UniqueStaysCarouselItemFactory {
    public static final int $stable = 8;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final String uniqueStaysIdVariant1;

    @NotNull
    private final String uniqueStaysIdVariant2;

    public UniqueStaysCarouselItemFactoryImpl(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.tnLEvaluator = tnLEvaluator;
        this.uniqueStaysIdVariant1 = "0aanQN7";
        this.uniqueStaysIdVariant2 = "AWtdEFB";
    }

    private final String getCollectionId() {
        TnLEvaluator tnLEvaluator = this.tnLEvaluator;
        TnLMVTValue tnLMVTValue = TnLMVTValue.UNIQUE_STAYS_CAROUSEL_FEATURE_FLAG;
        if (TnLEvaluator.DefaultImpls.isVariantOne$default(tnLEvaluator, tnLMVTValue, false, 2, null)) {
            return this.uniqueStaysIdVariant1;
        }
        if (TnLEvaluator.DefaultImpls.isVariantTwo$default(this.tnLEvaluator, tnLMVTValue, false, 2, null)) {
            return this.uniqueStaysIdVariant2;
        }
        return null;
    }

    @Override // com.expedia.bookings.storefront.uniquestays.UniqueStaysCarouselItemFactory
    public DiscoveryCollectionCarouselItem createUniqueStaysCarouselItem() {
        String collectionId = getCollectionId();
        if (collectionId == null) {
            return null;
        }
        return new DiscoveryCollectionCarouselItem(collectionId, new DiscoveryCollectionCarouselItem.CollectionCarouselItemStyle.Discovery(null, null, null, null, null, null, null, 127, null), UIListItemIds.UNIQUE_STAYS_CAROUSEL, null, null, false, false, null, 248, null);
    }
}
