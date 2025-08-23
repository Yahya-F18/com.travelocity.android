package com.expedia.bookings.itin.car.pricingRewards;

import com.expedia.bookings.itin.common.pricing.bundle.ItinPricingBundleDescriptionViewModel;
import com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsPriceLineItem;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: CarItinPricingSummaryViewModel.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0005R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0005R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0005R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0005R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0005R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0005R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0005R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00190\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0005R\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00190\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u0005R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u0005R\u0014\u0010(\u001a\u00020%8&X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/itin/car/pricingRewards/CarItinPricingSummaryViewModel;", "", "Lvt3/b;", "Lcom/expedia/bookings/itin/common/pricing/rewards/ItinPricingRewardsPriceLineItem;", "getTotalPaidToExpediaSubject", "()Lvt3/b;", "totalPaidToExpediaSubject", "getExpediaCollectBreakdownSubject", "expediaCollectBreakdownSubject", "getCollisionDamagePlanSubject", "collisionDamagePlanSubject", "getEstimatedTotalDueAtCounterSubject", "estimatedTotalDueAtCounterSubject", "getBasePriceCounterSubject", "basePriceCounterSubject", "getTaxesAndFeesCounterSubject", "taxesAndFeesCounterSubject", "getEquipmentBreakdownSubject", "equipmentBreakdownSubject", "getSubTotalSubject", "subTotalSubject", "getTaxesAndFeesSubTotalSubject", "taxesAndFeesSubTotalSubject", "getPointsSubject", "pointsSubject", "", "getPointsContDescSubject", "pointsContDescSubject", "getTotalPriceSubject", "totalPriceSubject", "getLocalCurrencyDisclaimerSubject", "localCurrencyDisclaimerSubject", "getCurrencyDisclaimerSubject", "currencyDisclaimerSubject", "", "getAdditionalPricingInfoSubject", "additionalPricingInfoSubject", "Lcom/expedia/bookings/itin/common/pricing/bundle/ItinPricingBundleDescriptionViewModel;", "getItinPricingBundleDescriptionViewModel", "()Lcom/expedia/bookings/itin/common/pricing/bundle/ItinPricingBundleDescriptionViewModel;", "itinPricingBundleDescriptionViewModel", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface CarItinPricingSummaryViewModel {
    @NotNull
    C78332b<Unit> getAdditionalPricingInfoSubject();

    @NotNull
    C78332b<ItinPricingRewardsPriceLineItem> getBasePriceCounterSubject();

    @NotNull
    C78332b<ItinPricingRewardsPriceLineItem> getCollisionDamagePlanSubject();

    @NotNull
    C78332b<String> getCurrencyDisclaimerSubject();

    @NotNull
    C78332b<ItinPricingRewardsPriceLineItem> getEquipmentBreakdownSubject();

    @NotNull
    C78332b<ItinPricingRewardsPriceLineItem> getEstimatedTotalDueAtCounterSubject();

    @NotNull
    C78332b<ItinPricingRewardsPriceLineItem> getExpediaCollectBreakdownSubject();

    @NotNull
    ItinPricingBundleDescriptionViewModel getItinPricingBundleDescriptionViewModel();

    @NotNull
    C78332b<String> getLocalCurrencyDisclaimerSubject();

    @NotNull
    C78332b<String> getPointsContDescSubject();

    @NotNull
    C78332b<ItinPricingRewardsPriceLineItem> getPointsSubject();

    @NotNull
    C78332b<ItinPricingRewardsPriceLineItem> getSubTotalSubject();

    @NotNull
    C78332b<ItinPricingRewardsPriceLineItem> getTaxesAndFeesCounterSubject();

    @NotNull
    C78332b<ItinPricingRewardsPriceLineItem> getTaxesAndFeesSubTotalSubject();

    @NotNull
    C78332b<ItinPricingRewardsPriceLineItem> getTotalPaidToExpediaSubject();

    @NotNull
    C78332b<ItinPricingRewardsPriceLineItem> getTotalPriceSubject();
}
