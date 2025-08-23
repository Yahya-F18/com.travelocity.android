package com.expedia.hotels.utils;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface;
import com.expedia.bookings.utils.LoyaltyUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoyaltyUtilImpl.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u0003H\u0016J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/hotels/utils/LoyaltyUtilImpl;", "Lcom/expedia/bookings/utils/LoyaltyUtil;", "isPackage", "", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "productFlavourFeatureConfig", "Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;", "<init>", "(ZLcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;)V", "isEarnMessageEnabled", "shouldShowEarnMessage", "earnMessage", "", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LoyaltyUtilImpl implements LoyaltyUtil {
    public static final int $stable = 8;
    private final boolean isPackage;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final BaseFeatureConfigurationInterface productFlavourFeatureConfig;

    public LoyaltyUtilImpl(boolean z14, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull BaseFeatureConfigurationInterface productFlavourFeatureConfig) {
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        this.isPackage = z14;
        this.pointOfSaleSource = pointOfSaleSource;
        this.productFlavourFeatureConfig = productFlavourFeatureConfig;
    }

    @Override // com.expedia.bookings.utils.LoyaltyUtil
    public boolean isEarnMessageEnabled() {
        boolean zShowHotelLoyaltyEarnMessage = this.productFlavourFeatureConfig.showHotelLoyaltyEarnMessage();
        boolean zIsEarnMessageEnabledForPackages = this.pointOfSaleSource.getPointOfSale().isEarnMessageEnabledForPackages();
        if (!this.isPackage) {
            zIsEarnMessageEnabledForPackages = this.pointOfSaleSource.getPointOfSale().isEarnMessageEnabledForHotels();
        }
        return zShowHotelLoyaltyEarnMessage && zIsEarnMessageEnabledForPackages;
    }

    @Override // com.expedia.bookings.utils.LoyaltyUtil
    public boolean shouldShowEarnMessage(String earnMessage) {
        return isEarnMessageEnabled() && !(earnMessage == null || StringsKt.m130339n0(earnMessage));
    }
}
