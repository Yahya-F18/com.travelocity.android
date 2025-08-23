package com.expedia.bookings.launch;

import com.expedia.bookings.androidcommon.uilistitem.DiscoveryCollectionCarouselItem;
import com.expedia.bookings.androidcommon.uilistitem.UIListItemIds;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.services.collections.CollectionsQueryParams;
import com.expedia.bookings.storefront.collections.CollectionsBucketingHelper;
import com.expedia.bookings.storefront.common.Brand;
import com.expedia.bookings.tnl.EvaluationDataExtensionsKt;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.BrandNameProvider;
import com.expedia.mobile.egtnl.bucket.EvaluationData;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;
import p02.DiscoveryHeroCarouselProperties;

/* compiled from: CollectionsCarouselItemFactory.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\"\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\n\u0010\u0011\u001a\u0004\u0018\u00010\u000bH\u0016J\n\u0010\u0012\u001a\u0004\u0018\u00010\u000bH\u0002J\n\u0010\u0013\u001a\u0004\u0018\u00010\u000bH\u0002J\u001a\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0002J\n\u0010\u0015\u001a\u0004\u0018\u00010\u000bH\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\u001a\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u0017H\u0002J\u001c\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/launch/CollectionsCarouselItemFactoryImpl;", "Lcom/expedia/bookings/launch/CollectionsCarouselItemFactory;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "collectionsBucketingHelper", "Lcom/expedia/bookings/storefront/collections/CollectionsBucketingHelper;", "brandNameProvider", "Lcom/expedia/bookings/utils/BrandNameProvider;", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/storefront/collections/CollectionsBucketingHelper;Lcom/expedia/bookings/utils/BrandNameProvider;)V", "createOneDLCollectionsCarouselItem", "Lcom/expedia/bookings/androidcommon/uilistitem/DiscoveryCollectionCarouselItem;", "oneDLSupportedFeature", "Lcom/expedia/bookings/launch/OneDLSupportedFeature;", "isContextualised", "", "isFnFVersion", "createCollectionsCarouselItem", "createBlackFridayLTOCarouselItem", "createHotelOfTheYearCarouselItem", "createLastMinuteWeekendInCarouselItem", "getHcomTrueLastMinuteDealsCollectionId", "getHcomCarouselItemStyle", "Lcom/expedia/bookings/androidcommon/uilistitem/DiscoveryCollectionCarouselItem$CollectionCarouselItemStyle;", "buildCarouselItem", "collectionId", "", "style", "getHeroStyle", "Lcom/expedia/bookings/androidcommon/uilistitem/DiscoveryCollectionCarouselItem$CollectionCarouselItemStyle$Hero;", "scrimAlpha", "", "scrimColor", "", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CollectionsCarouselItemFactoryImpl implements CollectionsCarouselItemFactory {

    @Deprecated
    @NotNull
    public static final String ONEDL_CAROUSEL_LTO_COLLECTION_ID_BEX = "ZckS4cJ";

    @Deprecated
    @NotNull
    public static final String ONEDL_CAROUSEL_LTO_COLLECTION_ID_HCOM = "l8P8al2";

    @Deprecated
    @NotNull
    public static final String ONEDL_CONTEXTUALISED_DEALS_COLLECTION_ID = "p13n-mobile";

    @Deprecated
    @NotNull
    public static final String ONEDL_HOTEL_OF_THE_YEAR = "6ieVaH3";

    @Deprecated
    @NotNull
    public static final String ONEDL_LAST_MINUTE_TRUE_DEALS_COLLECTION_ID_HCOM = "qRvKdMx";

    @Deprecated
    @NotNull
    public static final String ONEDL_LAST_MINUTE_WEEKEND_DEALS_COLLECTION_ID = "XtvM6jr";

    @NotNull
    private final BrandNameProvider brandNameProvider;

    @NotNull
    private final CollectionsBucketingHelper collectionsBucketingHelper;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: CollectionsCarouselItemFactory.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/launch/CollectionsCarouselItemFactoryImpl$Companion;", "", "<init>", "()V", "ONEDL_LAST_MINUTE_WEEKEND_DEALS_COLLECTION_ID", "", "ONEDL_CONTEXTUALISED_DEALS_COLLECTION_ID", "ONEDL_LAST_MINUTE_TRUE_DEALS_COLLECTION_ID_HCOM", "ONEDL_HOTEL_OF_THE_YEAR", "ONEDL_CAROUSEL_LTO_COLLECTION_ID_BEX", "ONEDL_CAROUSEL_LTO_COLLECTION_ID_HCOM", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: CollectionsCarouselItemFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[OneDLSupportedFeature.values().length];
            try {
                iArr[OneDLSupportedFeature.HOTEL_OF_THE_YEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OneDLSupportedFeature.LAST_MINUTE_WEEKEND_IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OneDLSupportedFeature.BLACK_FRIDAY_LTO_HOME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Brand.values().length];
            try {
                iArr2[Brand.EXPEDIA.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[Brand.HCOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public CollectionsCarouselItemFactoryImpl(@NotNull TnLEvaluator tnLEvaluator, @NotNull CollectionsBucketingHelper collectionsBucketingHelper, @NotNull BrandNameProvider brandNameProvider) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(collectionsBucketingHelper, "collectionsBucketingHelper");
        Intrinsics.checkNotNullParameter(brandNameProvider, "brandNameProvider");
        this.tnLEvaluator = tnLEvaluator;
        this.collectionsBucketingHelper = collectionsBucketingHelper;
        this.brandNameProvider = brandNameProvider;
    }

    private final DiscoveryCollectionCarouselItem buildCarouselItem(String collectionId, DiscoveryCollectionCarouselItem.CollectionCarouselItemStyle style) {
        return new DiscoveryCollectionCarouselItem(collectionId, style, UIListItemIds.COLLECTIONS_CAROUSEL, null, null, false, false, null, 248, null);
    }

    public static /* synthetic */ DiscoveryCollectionCarouselItem buildCarouselItem$default(CollectionsCarouselItemFactoryImpl collectionsCarouselItemFactoryImpl, String str, DiscoveryCollectionCarouselItem.CollectionCarouselItemStyle collectionCarouselItemStyle, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            collectionCarouselItemStyle = getHeroStyle$default(collectionsCarouselItemFactoryImpl, 0.0f, null, 3, null);
        }
        return collectionsCarouselItemFactoryImpl.buildCarouselItem(str, collectionCarouselItemStyle);
    }

    private final DiscoveryCollectionCarouselItem createBlackFridayLTOCarouselItem() {
        if (!this.tnLEvaluator.isVariant(TnLMVTValue.ONEDL_BLACK_FRIDAY_LTO_CAROUSEL, true) && !this.tnLEvaluator.isVariant(TnLMVTValue.BEX_SUMMER_SALE_ADD_1DL_LTO_DEALS_COLLECTION, true)) {
            return null;
        }
        Brand currentBrandFromName = Brand.INSTANCE.getCurrentBrandFromName(this.brandNameProvider.getBrandConfigFlavor());
        int i14 = currentBrandFromName == null ? -1 : WhenMappings.$EnumSwitchMapping$1[currentBrandFromName.ordinal()];
        if (i14 == 1) {
            return buildCarouselItem(ONEDL_CAROUSEL_LTO_COLLECTION_ID_BEX, new DiscoveryCollectionCarouselItem.CollectionCarouselItemStyle.Discovery(null, null, null, null, null, null, null, 127, null));
        }
        if (i14 != 2) {
            return null;
        }
        return buildCarouselItem(ONEDL_CAROUSEL_LTO_COLLECTION_ID_HCOM, new DiscoveryCollectionCarouselItem.CollectionCarouselItemStyle.Discovery(null, null, null, null, null, null, null, 127, null));
    }

    private final DiscoveryCollectionCarouselItem createHotelOfTheYearCarouselItem() {
        EvaluationData evaluationData = this.tnLEvaluator.getEvaluationData(TnLMVTValue.ONEDL_HOTELS_OF_THE_YEAR_CAROUSEL, true);
        if (EvaluationDataExtensionsKt.isVariantOne(evaluationData) || EvaluationDataExtensionsKt.isVariantTwo(evaluationData)) {
            return buildCarouselItem$default(this, ONEDL_HOTEL_OF_THE_YEAR, null, 2, null);
        }
        return null;
    }

    private final DiscoveryCollectionCarouselItem createLastMinuteWeekendInCarouselItem(boolean isContextualised, boolean isFnFVersion) {
        DiscoveryCollectionCarouselItem hcomTrueLastMinuteDealsCollectionId = getHcomTrueLastMinuteDealsCollectionId();
        if (hcomTrueLastMinuteDealsCollectionId == null) {
            return buildCarouselItem(isContextualised ? ONEDL_CONTEXTUALISED_DEALS_COLLECTION_ID : "XtvM6jr", isFnFVersion ? new DiscoveryCollectionCarouselItem.CollectionCarouselItemStyle.Discovery(null, null, null, null, null, null, null, 127, null) : getHeroStyle$default(this, 0.0f, null, 3, null));
        }
        return hcomTrueLastMinuteDealsCollectionId;
    }

    public static /* synthetic */ DiscoveryCollectionCarouselItem createLastMinuteWeekendInCarouselItem$default(CollectionsCarouselItemFactoryImpl collectionsCarouselItemFactoryImpl, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z15 = false;
        }
        return collectionsCarouselItemFactoryImpl.createLastMinuteWeekendInCarouselItem(z14, z15);
    }

    private final DiscoveryCollectionCarouselItem.CollectionCarouselItemStyle getHcomCarouselItemStyle() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.HCOM_RELAUNCH_LAST_MINUTE_CLASSIC_CAROUSEL_ON_HOME_FEATURE_GATE, false, 2, null) ? new DiscoveryCollectionCarouselItem.CollectionCarouselItemStyle.Discovery(null, null, null, null, null, null, null, 127, null) : getHeroStyle(0.6f, new float[]{25.0f, 0.36f, 0.21f});
    }

    private final DiscoveryCollectionCarouselItem getHcomTrueLastMinuteDealsCollectionId() {
        if (Intrinsics.m123810e(this.brandNameProvider.getBrandConfigFlavor(), "hcom")) {
            return buildCarouselItem(ONEDL_LAST_MINUTE_TRUE_DEALS_COLLECTION_ID_HCOM, getHcomCarouselItemStyle());
        }
        return null;
    }

    private final DiscoveryCollectionCarouselItem.CollectionCarouselItemStyle.Hero getHeroStyle(float scrimAlpha, float[] scrimColor) {
        return new DiscoveryCollectionCarouselItem.CollectionCarouselItemStyle.Hero(new DiscoveryHeroCarouselProperties(scrimColor, scrimAlpha), null, null, null, null, null, null, null, 254, null);
    }

    public static /* synthetic */ DiscoveryCollectionCarouselItem.CollectionCarouselItemStyle.Hero getHeroStyle$default(CollectionsCarouselItemFactoryImpl collectionsCarouselItemFactoryImpl, float f14, float[] fArr, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = 0.8f;
        }
        if ((i14 & 2) != 0) {
            fArr = new float[]{212.0f, 0.37f, 0.14f};
        }
        return collectionsCarouselItemFactoryImpl.getHeroStyle(f14, fArr);
    }

    @Override // com.expedia.bookings.launch.CollectionsCarouselItemFactory
    public DiscoveryCollectionCarouselItem createCollectionsCarouselItem() {
        if (!this.collectionsBucketingHelper.showCollectionsCarousel()) {
            return null;
        }
        CollectionsQueryParams collectionsQueryParamsBuildCollectionsQueryParams = this.collectionsBucketingHelper.buildCollectionsQueryParams();
        String collectionId = collectionsQueryParamsBuildCollectionsQueryParams.getCollectionId();
        AbstractC46506w0<Boolean> hideSummary = collectionsQueryParamsBuildCollectionsQueryParams.getHideSummary();
        AbstractC46506w0<Boolean> hideHeaderDescription = collectionsQueryParamsBuildCollectionsQueryParams.getHideHeaderDescription();
        return new DiscoveryCollectionCarouselItem(collectionId, new DiscoveryCollectionCarouselItem.CollectionCarouselItemStyle.Discovery(collectionsQueryParamsBuildCollectionsQueryParams.getHideHeaderTitle(), collectionsQueryParamsBuildCollectionsQueryParams.getHideHeaderSubtitle(), hideHeaderDescription, hideSummary, collectionsQueryParamsBuildCollectionsQueryParams.getHideTermsAndConditions(), collectionsQueryParamsBuildCollectionsQueryParams.getPaginationContext(), collectionsQueryParamsBuildCollectionsQueryParams.getPageContext()), UIListItemIds.DEALS_COLLECTION_CAROUSEL, null, null, false, false, null, 248, null);
    }

    @Override // com.expedia.bookings.launch.CollectionsCarouselItemFactory
    public DiscoveryCollectionCarouselItem createOneDLCollectionsCarouselItem(@NotNull OneDLSupportedFeature oneDLSupportedFeature, boolean isContextualised, boolean isFnFVersion) {
        Intrinsics.checkNotNullParameter(oneDLSupportedFeature, "oneDLSupportedFeature");
        int i14 = WhenMappings.$EnumSwitchMapping$0[oneDLSupportedFeature.ordinal()];
        if (i14 == 1) {
            return createHotelOfTheYearCarouselItem();
        }
        if (i14 == 2) {
            return createLastMinuteWeekendInCarouselItem(isContextualised, isFnFVersion);
        }
        if (i14 == 3) {
            return createBlackFridayLTOCarouselItem();
        }
        throw new NoWhenBranchMatchedException();
    }
}
