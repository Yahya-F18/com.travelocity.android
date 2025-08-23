package com.expedia.bookings.storefront.lxactivityrecommendations;

import c02.EnumC7319t;
import com.expedia.bookings.services.lxactivityrecommendations.LxActivityRecommendationsQueryParams;
import com.expedia.bookings.storefront.common.Brand;
import com.expedia.bookings.storefront.common.RecommendationsPlacementIdProvider;
import com.expedia.bookings.utils.BrandNameProvider;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.DiscoveryRecommendationContextInput;
import md0.ki0;
import md0.nh0;
import md0.si0;
import md0.ti0;
import md0.xx1;
import org.jetbrains.annotations.NotNull;

/* compiled from: LxActivityRecommendationsBucketingHelper.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/storefront/lxactivityrecommendations/LxActivityRecommendationsBucketingHelperImpl;", "Lcom/expedia/bookings/storefront/lxactivityrecommendations/LxActivityRecommendationsBucketingHelper;", "brandNameProvider", "Lcom/expedia/bookings/utils/BrandNameProvider;", "placementIdProvider", "Lcom/expedia/bookings/storefront/common/RecommendationsPlacementIdProvider;", "<init>", "(Lcom/expedia/bookings/utils/BrandNameProvider;Lcom/expedia/bookings/storefront/common/RecommendationsPlacementIdProvider;)V", "homePageId", "", "currentBrand", "Lcom/expedia/bookings/storefront/common/Brand;", "enabledBrands", "", "isBrandRolledOut", "", "showLxActivityRecommendationsCarousel", "buildQueryParams", "Lcom/expedia/bookings/services/lxactivityrecommendations/LxActivityRecommendationsQueryParams;", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LxActivityRecommendationsBucketingHelperImpl implements LxActivityRecommendationsBucketingHelper {

    @NotNull
    public static final String CONFIGURATION_IDENTIFIER = "21db0a1d-6127-41d2-915b-0ab912c9a0f2";
    private final Brand currentBrand;

    @NotNull
    private final List<Brand> enabledBrands;

    @NotNull
    private final String homePageId;
    private final boolean isBrandRolledOut;

    @NotNull
    private final RecommendationsPlacementIdProvider placementIdProvider;
    public static final int $stable = 8;

    public LxActivityRecommendationsBucketingHelperImpl(@NotNull BrandNameProvider brandNameProvider, @NotNull RecommendationsPlacementIdProvider placementIdProvider) {
        Intrinsics.checkNotNullParameter(brandNameProvider, "brandNameProvider");
        Intrinsics.checkNotNullParameter(placementIdProvider, "placementIdProvider");
        this.placementIdProvider = placementIdProvider;
        this.homePageId = EnumC7319t.f38004o.getValue();
        Brand currentBrandFromName = Brand.INSTANCE.getCurrentBrandFromName(brandNameProvider.getBrandConfigFlavor());
        this.currentBrand = currentBrandFromName;
        List<Brand> listM123530q = C41063f.m123530q(Brand.EXPEDIA, Brand.CHEAPTICKETS, Brand.EBOOKERS, Brand.ORBITZ, Brand.TRAVELOCITY, Brand.WOTIF);
        this.enabledBrands = listM123530q;
        this.isBrandRolledOut = CollectionsKt.m123339k0(listM123530q, currentBrandFromName);
    }

    @Override // com.expedia.bookings.storefront.lxactivityrecommendations.LxActivityRecommendationsBucketingHelper
    @NotNull
    public LxActivityRecommendationsQueryParams buildQueryParams() {
        return new LxActivityRecommendationsQueryParams(nh0.f196373g, C41062e.m123518e(si0.f200814j), ki0.f194350h, this.placementIdProvider.retrieveActivityRecsPlacementId(), new DiscoveryRecommendationContextInput(null, null, null, null, null, AbstractC46506w0.INSTANCE.m146518b(xx1.f206403g), null, null, 223, null), ti0.f201538o, this.homePageId, CONFIGURATION_IDENTIFIER);
    }

    @Override // com.expedia.bookings.storefront.lxactivityrecommendations.LxActivityRecommendationsBucketingHelper
    public boolean showLxActivityRecommendationsCarousel() {
        if (this.currentBrand == null) {
            return false;
        }
        return this.isBrandRolledOut;
    }
}
