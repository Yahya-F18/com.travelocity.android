package com.expedia.productsearchresults.presentation.components.lodging;

import cd2.InterfaceC7947q;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.utils.DeviceTypeProvider;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingListConfigProvider.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\fJ\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\fJ\u000f\u0010\u0012\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\fJ\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\fJ\u000f\u0010\u0017\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0017\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/components/lodging/LodgingListConfigProvider;", "Lcd2/q;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "productFlavourFeatureConfig", "Lcom/expedia/bookings/androidcommon/utils/DeviceTypeProvider;", "deviceTypeProvider", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;Lcom/expedia/bookings/androidcommon/utils/DeviceTypeProvider;)V", "", "isQuickFilterEnabled", "()Z", "fromPackages", "isInstallmentPlanEnabled", "isOneKeyEnabled", "isPreBundleBannerActive", "isPlaybackEnabled", "shouldShowNewPackageLoading", "", "fullPageSize", "()I", "isPrefetchingEnabled", "isFromVrboBrand", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "Lcom/expedia/bookings/androidcommon/utils/DeviceTypeProvider;", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class LodgingListConfigProvider implements InterfaceC7947q {
    public static final int $stable = 8;

    @NotNull
    private final DeviceTypeProvider deviceTypeProvider;

    @NotNull
    private final ProductFlavourFeatureConfig productFlavourFeatureConfig;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public LodgingListConfigProvider(@NotNull TnLEvaluator tnLEvaluator, @NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig, @NotNull DeviceTypeProvider deviceTypeProvider) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        Intrinsics.checkNotNullParameter(deviceTypeProvider, "deviceTypeProvider");
        this.tnLEvaluator = tnLEvaluator;
        this.productFlavourFeatureConfig = productFlavourFeatureConfig;
        this.deviceTypeProvider = deviceTypeProvider;
    }

    @Override // cd2.InterfaceC7947q
    public boolean fromPackages() {
        return false;
    }

    @Override // cd2.InterfaceC7947q
    public int fullPageSize() {
        return this.productFlavourFeatureConfig.hotelSettingsProvider(this.tnLEvaluator, this.deviceTypeProvider).getPrefetchPageSizeConfig().getTotalPageSize();
    }

    @Override // cd2.InterfaceC7947q
    public String getLegacyScreenId() {
        return InterfaceC7947q.a.m32672b(this);
    }

    @Override // cd2.InterfaceC7947q
    public boolean isFromVrboBrand() {
        return this.productFlavourFeatureConfig.isVrBrand();
    }

    @Override // cd2.InterfaceC7947q
    public boolean isInstallmentPlanEnabled() {
        return true;
    }

    @Override // cd2.InterfaceC7947q
    /* renamed from: isOneKeyEnabled */
    public boolean get$isOneKeyActive() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null);
    }

    public boolean isPlaybackEnabled() {
        return true;
    }

    @Override // cd2.InterfaceC7947q
    public boolean isPreBundleBannerActive() {
        return false;
    }

    @Override // cd2.InterfaceC7947q
    public boolean isPrefetchingEnabled() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.LODGING_SRP_PRE_FETCHING, true) || this.tnLEvaluator.isVariant(TnLMVTValue.LODGING_SRP_PRE_FETCHING_VRBO, true);
    }

    @Override // cd2.InterfaceC7947q
    public boolean isQuickFilterEnabled() {
        return true;
    }

    @Override // cd2.InterfaceC7947q
    public boolean shouldShowNewPackageLoading() {
        return false;
    }
}
