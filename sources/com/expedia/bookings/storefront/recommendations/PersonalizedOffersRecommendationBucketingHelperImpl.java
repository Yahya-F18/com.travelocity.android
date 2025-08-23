package com.expedia.bookings.storefront.recommendations;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.storefront.common.Brand;
import com.expedia.bookings.tnl.EvaluationDataExtensionsKt;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.BrandNameProvider;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import mr3.InterfaceC53109a;
import org.jetbrains.annotations.NotNull;

/* compiled from: PersonalizedOffersRecommendationBucketingHelper.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\rR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/storefront/recommendations/PersonalizedOffersRecommendationBucketingHelperImpl;", "Lcom/expedia/bookings/storefront/recommendations/PersonalizedOffersRecommendationBucketingHelper;", "Lcom/expedia/bookings/utils/BrandNameProvider;", "brandNameProvider", "Lmr3/a;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/bookings/utils/BrandNameProvider;Lmr3/a;)V", "", "logAndCheckActiveExperiments", "()Z", "showPersonalizedOffersRecommendationCarousel", "Lmr3/a;", "Lcom/expedia/bookings/storefront/common/Brand;", "currentBrand", "Lcom/expedia/bookings/storefront/common/Brand;", "", "enabledBrands", "Ljava/util/List;", "isBrandRolledOut", "Z", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PersonalizedOffersRecommendationBucketingHelperImpl implements PersonalizedOffersRecommendationBucketingHelper {
    public static final int $stable = 8;
    private final Brand currentBrand;

    @NotNull
    private final List<Brand> enabledBrands;
    private final boolean isBrandRolledOut;

    @NotNull
    private final InterfaceC53109a<TnLEvaluator> tnLEvaluator;

    /* compiled from: PersonalizedOffersRecommendationBucketingHelper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Brand.values().length];
            try {
                iArr[Brand.VRBO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Brand.HOMEAWAYBRANDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PersonalizedOffersRecommendationBucketingHelperImpl(@NotNull BrandNameProvider brandNameProvider, @NotNull InterfaceC53109a<TnLEvaluator> tnLEvaluator) {
        Intrinsics.checkNotNullParameter(brandNameProvider, "brandNameProvider");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.tnLEvaluator = tnLEvaluator;
        Brand.Companion companion = Brand.INSTANCE;
        Brand currentBrandFromName = companion.getCurrentBrandFromName(brandNameProvider.getBrandConfigFlavor());
        this.currentBrand = currentBrandFromName;
        List<Brand> listV0 = CollectionsKt.m123319V0(C41063f.m123530q(Brand.EXPEDIA, Brand.HCOM, Brand.VRBO, Brand.HOMEAWAYBRANDS), companion.getComet());
        this.enabledBrands = listV0;
        this.isBrandRolledOut = CollectionsKt.m123339k0(listV0, currentBrandFromName);
    }

    private final boolean logAndCheckActiveExperiments() {
        return EvaluationDataExtensionsKt.isVariant(this.tnLEvaluator.get().getEvaluationData(TnLMVTValue.TEST_RECS_ON_HOME_VRBEX, true));
    }

    @Override // com.expedia.bookings.storefront.recommendations.PersonalizedOffersRecommendationBucketingHelper
    public boolean showPersonalizedOffersRecommendationCarousel() {
        Brand brand = this.currentBrand;
        int i14 = brand == null ? -1 : WhenMappings.$EnumSwitchMapping$0[brand.ordinal()];
        return (i14 == 1 || i14 == 2) ? logAndCheckActiveExperiments() : this.isBrandRolledOut;
    }
}
