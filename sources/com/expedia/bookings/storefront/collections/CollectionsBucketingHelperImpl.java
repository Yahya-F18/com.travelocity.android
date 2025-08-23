package com.expedia.bookings.storefront.collections;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.services.collections.CollectionsQueryParams;
import com.expedia.bookings.storefront.common.Brand;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.BrandNameProvider;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.CollectionPaginationContextInput;
import md0.DestinationInput;
import md0.PageContextInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.PropertySearchCriteriaInput;
import md0.RoomInput;
import mr3.InterfaceC53109a;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollectionsBucketingHelper.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u001f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u000bJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/storefront/collections/CollectionsBucketingHelperImpl;", "Lcom/expedia/bookings/storefront/collections/CollectionsBucketingHelper;", "Lcom/expedia/bookings/utils/BrandNameProvider;", "brandNameProvider", "Lmr3/a;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/bookings/utils/BrandNameProvider;Lmr3/a;)V", "", "checkActiveExperiments", "()Z", "", "retrieveCollectionId", "()Ljava/lang/String;", "showCollectionsCarousel", "Lcom/expedia/bookings/services/collections/CollectionsQueryParams;", "buildCollectionsQueryParams", "()Lcom/expedia/bookings/services/collections/CollectionsQueryParams;", "show1DLLastMinuteDeals", "Lcom/expedia/bookings/utils/BrandNameProvider;", "Lmr3/a;", "Lcom/expedia/bookings/storefront/common/Brand;", "currentBrand", "Lcom/expedia/bookings/storefront/common/Brand;", "", "enabledBrands", "Ljava/util/List;", "isBrandRolledOut", "Z", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CollectionsBucketingHelperImpl implements CollectionsBucketingHelper {

    @Deprecated
    @NotNull
    public static final String LAST_MINUTE_WEEKEND_DEALS_COLLECTION_ID = "XtvM6jr";

    @Deprecated
    @NotNull
    public static final String LAST_MINUTE_WEEKEND_DEALS_COLLECTION_ID_VRBO = "nlAoxr2";

    @NotNull
    private final BrandNameProvider brandNameProvider;
    private final Brand currentBrand;

    @NotNull
    private final List<Brand> enabledBrands;
    private final boolean isBrandRolledOut;

    @NotNull
    private final InterfaceC53109a<TnLEvaluator> tnLEvaluator;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: CollectionsBucketingHelper.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/storefront/collections/CollectionsBucketingHelperImpl$Companion;", "", "<init>", "()V", "LAST_MINUTE_WEEKEND_DEALS_COLLECTION_ID", "", "LAST_MINUTE_WEEKEND_DEALS_COLLECTION_ID_VRBO", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: CollectionsBucketingHelper.kt */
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

    public CollectionsBucketingHelperImpl(@NotNull BrandNameProvider brandNameProvider, @NotNull InterfaceC53109a<TnLEvaluator> tnLEvaluator) {
        Intrinsics.checkNotNullParameter(brandNameProvider, "brandNameProvider");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.brandNameProvider = brandNameProvider;
        this.tnLEvaluator = tnLEvaluator;
        Brand currentBrandFromName = Brand.INSTANCE.getCurrentBrandFromName(brandNameProvider.getBrandConfigFlavor());
        this.currentBrand = currentBrandFromName;
        List<Brand> listM123530q = C41063f.m123530q(Brand.EXPEDIA, Brand.HCOM, Brand.VRBO, Brand.HOMEAWAYBRANDS);
        this.enabledBrands = listM123530q;
        this.isBrandRolledOut = CollectionsKt.m123339k0(listM123530q, currentBrandFromName);
    }

    private final boolean checkActiveExperiments() {
        Brand brand = this.currentBrand;
        if (brand == Brand.VRBO || brand == Brand.HOMEAWAYBRANDS) {
            return this.tnLEvaluator.get().isVariant(TnLMVTValue.ENABLE_WEEKEND_GETAWAYS_COLLECTION_ON_VRBO_HOME, true);
        }
        return true;
    }

    private final String retrieveCollectionId() {
        Brand brand = this.currentBrand;
        int i14 = brand == null ? -1 : WhenMappings.$EnumSwitchMapping$0[brand.ordinal()];
        return (i14 == 1 || i14 == 2) ? LAST_MINUTE_WEEKEND_DEALS_COLLECTION_ID_VRBO : "XtvM6jr";
    }

    @Override // com.expedia.bookings.storefront.collections.CollectionsBucketingHelper
    @NotNull
    public CollectionsQueryParams buildCollectionsQueryParams() {
        String strRetrieveCollectionId = retrieveCollectionId();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        Boolean bool = Boolean.FALSE;
        return new CollectionsQueryParams(strRetrieveCollectionId, companion.m146518b(bool), companion.m146518b(Boolean.TRUE), companion.m146518b(bool), companion.m146518b(bool), companion.m146518b(bool), companion.m146518b(new PageContextInput(null, null, companion.m146518b(new PropertySearchCriteriaInput(new PrimaryPropertyCriteriaInput(companion.m146517a(), new DestinationInput(companion.m146517a(), companion.m146517a(), companion.m146517a(), companion.m146517a(), companion.m146517a(), companion.m146517a(), companion.m146517a()), companion.m146517a(), C41062e.m123518e(new RoomInput(2, companion.m146517a()))), companion.m146517a())), 3, null)), new CollectionPaginationContextInput(companion.m146518b(25), companion.m146517a(), companion.m146517a()));
    }

    @Override // com.expedia.bookings.storefront.collections.CollectionsBucketingHelper
    public boolean show1DLLastMinuteDeals() {
        Brand brand = this.currentBrand;
        return brand == Brand.EXPEDIA || brand == Brand.HCOM;
    }

    @Override // com.expedia.bookings.storefront.collections.CollectionsBucketingHelper
    public boolean showCollectionsCarousel() {
        if (this.currentBrand != null && this.isBrandRolledOut) {
            return checkActiveExperiments();
        }
        return false;
    }
}
