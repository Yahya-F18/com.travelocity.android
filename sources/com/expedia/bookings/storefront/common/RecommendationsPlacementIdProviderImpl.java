package com.expedia.bookings.storefront.common;

import com.expedia.bookings.utils.BrandNameProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p197e2.C23846d;
import p724x1.C81407g0;

/* compiled from: RecommendationsPlacementIdProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/storefront/common/RecommendationsPlacementIdProviderImpl;", "Lcom/expedia/bookings/storefront/common/RecommendationsPlacementIdProvider;", "brandNameProvider", "Lcom/expedia/bookings/utils/BrandNameProvider;", "<init>", "(Lcom/expedia/bookings/utils/BrandNameProvider;)V", "retrieveDestinationRecsPlacementId", "", "retrieveActivityRecsPlacementId", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class RecommendationsPlacementIdProviderImpl implements RecommendationsPlacementIdProvider {
    public static final int $stable = 8;

    @NotNull
    private final BrandNameProvider brandNameProvider;

    public RecommendationsPlacementIdProviderImpl(@NotNull BrandNameProvider brandNameProvider) {
        Intrinsics.checkNotNullParameter(brandNameProvider, "brandNameProvider");
        this.brandNameProvider = brandNameProvider;
    }

    @Override // com.expedia.bookings.storefront.common.RecommendationsPlacementIdProvider
    @NotNull
    public String retrieveActivityRecsPlacementId() {
        String brandConfigFlavor = this.brandNameProvider.getBrandConfigFlavor();
        C23846d.Companion companion = C23846d.INSTANCE;
        String strM257590a = C81407g0.m257590a(brandConfigFlavor, companion.m70119a());
        return Intrinsics.m123810e(strM257590a, C81407g0.m257590a("EXPEDIA", companion.m70119a())) ? ActivityRecsPlacementIdByBrand.EXPEDIA.getPlacementId() : Intrinsics.m123810e(strM257590a, C81407g0.m257590a("CHEAPTICKETS", companion.m70119a())) ? ActivityRecsPlacementIdByBrand.CHEAPTICKETS.getPlacementId() : Intrinsics.m123810e(strM257590a, C81407g0.m257590a("EBOOKERS", companion.m70119a())) ? ActivityRecsPlacementIdByBrand.EBOOKERS.getPlacementId() : Intrinsics.m123810e(strM257590a, C81407g0.m257590a("ORBITZ", companion.m70119a())) ? ActivityRecsPlacementIdByBrand.ORBITZ.getPlacementId() : Intrinsics.m123810e(strM257590a, C81407g0.m257590a("TRAVELOCITY", companion.m70119a())) ? ActivityRecsPlacementIdByBrand.TRAVELOCITY.getPlacementId() : Intrinsics.m123810e(strM257590a, C81407g0.m257590a("WOTIF", companion.m70119a())) ? ActivityRecsPlacementIdByBrand.WOTIF.getPlacementId() : DestinationRecsPlacementIdByBrand.DEFAULT.getPlacementId();
    }

    @Override // com.expedia.bookings.storefront.common.RecommendationsPlacementIdProvider
    @NotNull
    public String retrieveDestinationRecsPlacementId() {
        String brandConfigFlavor = this.brandNameProvider.getBrandConfigFlavor();
        C23846d.Companion companion = C23846d.INSTANCE;
        String strM257590a = C81407g0.m257590a(brandConfigFlavor, companion.m70119a());
        return Intrinsics.m123810e(strM257590a, C81407g0.m257590a("EXPEDIA", companion.m70119a())) ? DestinationRecsPlacementIdByBrand.EXPEDIA.getPlacementId() : Intrinsics.m123810e(strM257590a, C81407g0.m257590a("CHEAPTICKETS", companion.m70119a())) ? DestinationRecsPlacementIdByBrand.CHEAPTICKETS.getPlacementId() : Intrinsics.m123810e(strM257590a, C81407g0.m257590a("EBOOKERS", companion.m70119a())) ? DestinationRecsPlacementIdByBrand.EBOOKERS.getPlacementId() : Intrinsics.m123810e(strM257590a, C81407g0.m257590a("ORBITZ", companion.m70119a())) ? DestinationRecsPlacementIdByBrand.ORBITZ.getPlacementId() : Intrinsics.m123810e(strM257590a, C81407g0.m257590a("TRAVELOCITY", companion.m70119a())) ? DestinationRecsPlacementIdByBrand.TRAVELOCITY.getPlacementId() : Intrinsics.m123810e(strM257590a, C81407g0.m257590a("WOTIF", companion.m70119a())) ? DestinationRecsPlacementIdByBrand.WOTIF.getPlacementId() : Intrinsics.m123810e(strM257590a, C81407g0.m257590a("HCOM", companion.m70119a())) ? DestinationRecsPlacementIdByBrand.HCOM.getPlacementId() : DestinationRecsPlacementIdByBrand.DEFAULT.getPlacementId();
    }
}
