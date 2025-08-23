package com.expedia.bookings.storefront.searchentry;

import com.expedia.bookings.BuildConfig;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.uilistitem.GlobalNavHeaderWithFocusedSearchEntryItem;
import com.expedia.bookings.androidcommon.uilistitem.LocationInfoItem;
import com.expedia.bookings.androidcommon.uilistitem.WarmStartNameItem;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import v62.EnumC77319b;

/* compiled from: GlobalNavHeaderWithFocusedSearchEntryFactory.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/storefront/searchentry/GlobalNavHeaderWithFocusedSearchEntryFactoryImpl;", "Lcom/expedia/bookings/storefront/searchentry/GlobalNavHeaderWithFocusedSearchEntryFactory;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "productFlavourFeatureConfig", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;)V", "globalNavHeader", "Lcom/expedia/bookings/androidcommon/uilistitem/GlobalNavHeaderWithFocusedSearchEntryItem;", "warmStartNameItem", "Lcom/expedia/bookings/androidcommon/uilistitem/WarmStartNameItem;", "locationInfoItem", "Lcom/expedia/bookings/androidcommon/uilistitem/LocationInfoItem;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class GlobalNavHeaderWithFocusedSearchEntryFactoryImpl implements GlobalNavHeaderWithFocusedSearchEntryFactory {
    public static final int $stable = 8;

    @NotNull
    private final ProductFlavourFeatureConfig productFlavourFeatureConfig;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public GlobalNavHeaderWithFocusedSearchEntryFactoryImpl(@NotNull TnLEvaluator tnLEvaluator, @NotNull StringSource stringSource, @NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        this.tnLEvaluator = tnLEvaluator;
        this.stringSource = stringSource;
        this.productFlavourFeatureConfig = productFlavourFeatureConfig;
    }

    @Override // com.expedia.bookings.storefront.searchentry.GlobalNavHeaderWithFocusedSearchEntryFactory
    public GlobalNavHeaderWithFocusedSearchEntryItem globalNavHeader(WarmStartNameItem warmStartNameItem, LocationInfoItem locationInfoItem) {
        EnumC77319b enumC77319b = ((warmStartNameItem != null ? warmStartNameItem.getLoyaltyAccountSummary() : null) == null && this.tnLEvaluator.isVariant(TnLMVTValue.SIGN_IN_TOP_SECTION_HOMEPAGE, true)) ? EnumC77319b.f314167f : this.productFlavourFeatureConfig.isLoyaltyInfoEnabled() ? EnumC77319b.f314165d : EnumC77319b.f314166e;
        int i14 = this.tnLEvaluator.isVariant(TnLMVTValue.HCOM_RELAUNCH_LOGO_UPDATE_ON_HOME, true) ? C9869R.drawable.app_logo_small_variant : C9869R.drawable.app_logo_small;
        if (this.productFlavourFeatureConfig.isHcomBrand() || this.productFlavourFeatureConfig.isVrBrand() || this.productFlavourFeatureConfig.isHomeAwayBrand()) {
            return new GlobalNavHeaderWithFocusedSearchEntryItem(Integer.valueOf(i14), null, null, warmStartNameItem, locationInfoItem, null, this.stringSource.fetchWithPhrase(C9869R.string.product_selector_logo_content_description, C41076s.m123584f(TuplesKt.m122991a("brand", BuildConfig.BRAND_NAME))), enumC77319b, 38, null);
        }
        return null;
    }
}
