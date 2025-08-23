package com.expedia.bookings.storefront.destinationrecommendation;

import com.expedia.bookings.androidcommon.uilistitem.DestinationRecommendationItem;
import com.expedia.bookings.storefront.common.Brand;
import com.expedia.bookings.storefront.common.RecommendationsPlacementIdProvider;
import com.expedia.bookings.utils.BrandNameProvider;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import md0.DiscoveryPersonalizedModuleListContextInput;
import md0.nh0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DestinationRecommendationItemFactory.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\n\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0010\u001a\u00020\rH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/storefront/destinationrecommendation/DestinationRecommendationItemFactoryImpl;", "Lcom/expedia/bookings/storefront/destinationrecommendation/DestinationRecommendationItemFactory;", "brandNameProvider", "Lcom/expedia/bookings/utils/BrandNameProvider;", "placementIdProvider", "Lcom/expedia/bookings/storefront/common/RecommendationsPlacementIdProvider;", "<init>", "(Lcom/expedia/bookings/utils/BrandNameProvider;Lcom/expedia/bookings/storefront/common/RecommendationsPlacementIdProvider;)V", "currentBrand", "Lcom/expedia/bookings/storefront/common/Brand;", "enabledBrands", "", "isBrandRolledOut", "", "createDestinationRecommendationItem", "Lcom/expedia/bookings/androidcommon/uilistitem/DestinationRecommendationItem;", "showDestinationRecommendationsCarousel", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DestinationRecommendationItemFactoryImpl implements DestinationRecommendationItemFactory {
    public static final int $stable = 8;
    private final Brand currentBrand;

    @NotNull
    private final List<Brand> enabledBrands;
    private final boolean isBrandRolledOut;

    @NotNull
    private final RecommendationsPlacementIdProvider placementIdProvider;

    public DestinationRecommendationItemFactoryImpl(@NotNull BrandNameProvider brandNameProvider, @NotNull RecommendationsPlacementIdProvider placementIdProvider) {
        Intrinsics.checkNotNullParameter(brandNameProvider, "brandNameProvider");
        Intrinsics.checkNotNullParameter(placementIdProvider, "placementIdProvider");
        this.placementIdProvider = placementIdProvider;
        Brand currentBrandFromName = Brand.INSTANCE.getCurrentBrandFromName(brandNameProvider.getBrandConfigFlavor());
        this.currentBrand = currentBrandFromName;
        List<Brand> listM123530q = C41063f.m123530q(Brand.EXPEDIA, Brand.HCOM, Brand.CHEAPTICKETS, Brand.EBOOKERS, Brand.ORBITZ, Brand.TRAVELOCITY, Brand.WOTIF);
        this.enabledBrands = listM123530q;
        this.isBrandRolledOut = CollectionsKt.m123339k0(listM123530q, currentBrandFromName);
    }

    @Override // com.expedia.bookings.storefront.destinationrecommendation.DestinationRecommendationItemFactory
    public DestinationRecommendationItem createDestinationRecommendationItem() {
        return new DestinationRecommendationItem(nh0.f196374h, new DiscoveryPersonalizedModuleListContextInput(null, this.placementIdProvider.retrieveDestinationRecsPlacementId(), 1, null), null, null, null, false, 60, null);
    }

    @Override // com.expedia.bookings.storefront.destinationrecommendation.DestinationRecommendationItemFactory
    /* renamed from: showDestinationRecommendationsCarousel, reason: from getter */
    public boolean getIsBrandRolledOut() {
        return this.isBrandRolledOut;
    }
}
