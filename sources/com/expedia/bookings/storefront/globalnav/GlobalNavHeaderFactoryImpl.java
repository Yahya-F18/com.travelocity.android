package com.expedia.bookings.storefront.globalnav;

import com.expedia.bookings.BuildConfig;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.globalnav.GlobalNavHeaderFactory;
import com.expedia.bookings.androidcommon.searchentry.GlobalNavLobProvider;
import com.expedia.bookings.androidcommon.uilistitem.GlobalNavHeaderItem;
import com.expedia.bookings.androidcommon.uilistitem.GlobalNavHeaderV1Item;
import com.expedia.bookings.androidcommon.uilistitem.GlobalNavHeaderV2Item;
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

/* compiled from: GlobalNavHeaderFactoryImpl.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0002\u0010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/storefront/globalnav/GlobalNavHeaderFactoryImpl;", "Lcom/expedia/bookings/androidcommon/globalnav/GlobalNavHeaderFactory;", "lobProvider", "Lcom/expedia/bookings/androidcommon/searchentry/GlobalNavLobProvider;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "productFlavourFeatureConfig", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "<init>", "(Lcom/expedia/bookings/androidcommon/searchentry/GlobalNavLobProvider;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;)V", "globalNavHeader", "Lcom/expedia/bookings/androidcommon/uilistitem/GlobalNavHeaderItem;", "tripCardShown", "", "warmStartNameItem", "Lcom/expedia/bookings/androidcommon/uilistitem/WarmStartNameItem;", "locationInfoItem", "Lcom/expedia/bookings/androidcommon/uilistitem/LocationInfoItem;", "isFnFVersion", "(ZLcom/expedia/bookings/androidcommon/uilistitem/WarmStartNameItem;Lcom/expedia/bookings/androidcommon/uilistitem/LocationInfoItem;Ljava/lang/Boolean;)Lcom/expedia/bookings/androidcommon/uilistitem/GlobalNavHeaderItem;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class GlobalNavHeaderFactoryImpl implements GlobalNavHeaderFactory {
    public static final int $stable = 8;

    @NotNull
    private final GlobalNavLobProvider lobProvider;

    @NotNull
    private final ProductFlavourFeatureConfig productFlavourFeatureConfig;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public GlobalNavHeaderFactoryImpl(@NotNull GlobalNavLobProvider lobProvider, @NotNull TnLEvaluator tnLEvaluator, @NotNull StringSource stringSource, @NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        Intrinsics.checkNotNullParameter(lobProvider, "lobProvider");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        this.lobProvider = lobProvider;
        this.tnLEvaluator = tnLEvaluator;
        this.stringSource = stringSource;
        this.productFlavourFeatureConfig = productFlavourFeatureConfig;
    }

    @Override // com.expedia.bookings.androidcommon.globalnav.GlobalNavHeaderFactory
    @NotNull
    public GlobalNavHeaderItem globalNavHeader(boolean tripCardShown, WarmStartNameItem warmStartNameItem, LocationInfoItem locationInfoItem, Boolean isFnFVersion) {
        int i14;
        int i15;
        if (this.tnLEvaluator.isVariant(TnLMVTValue.HCOM_RELAUNCH_LOGO_UPDATE_ON_HOME, true)) {
            i14 = C9869R.drawable.app_logo_small_variant;
            i15 = C9869R.drawable.app_logo_large_variant;
        } else {
            i14 = C9869R.drawable.app_logo_small;
            i15 = C9869R.drawable.app_logo_large;
        }
        int i16 = i14;
        String strFetchWithPhrase = this.stringSource.fetchWithPhrase(C9869R.string.product_selector_logo_content_description, C41076s.m123584f(TuplesKt.m122991a("brand", BuildConfig.BRAND_NAME)));
        boolean z14 = this.lobProvider.lobs().size() > 2 && tripCardShown;
        EnumC77319b enumC77319b = ((warmStartNameItem != null ? warmStartNameItem.getLoyaltyAccountSummary() : null) == null && this.tnLEvaluator.isVariant(TnLMVTValue.SIGN_IN_TOP_SECTION_HOMEPAGE, true)) ? EnumC77319b.f314167f : this.productFlavourFeatureConfig.isLoyaltyInfoEnabled() ? EnumC77319b.f314165d : EnumC77319b.f314166e;
        if (z14 && this.productFlavourFeatureConfig.isExpediaBrand()) {
            return new GlobalNavHeaderV2Item(i16, null, warmStartNameItem, locationInfoItem, enumC77319b, strFetchWithPhrase, isFnFVersion != null ? isFnFVersion.booleanValue() : false, 2, null);
        }
        if (this.productFlavourFeatureConfig.isVrBrand() || this.productFlavourFeatureConfig.isHomeAwayBrand()) {
            i16 = i15;
        }
        return new GlobalNavHeaderV1Item(null, i16, warmStartNameItem, locationInfoItem, enumC77319b, strFetchWithPhrase, 1, null);
    }
}
