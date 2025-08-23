package com.expedia.bookings.itin.hotel.pricingRewards;

import com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsPriceLineItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: IHotelItinPricingSummaryViewModel.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b\u0011\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0005R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0005R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0005R \u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000e0\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0005R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0005R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0005R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0005R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0005R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0005R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0005R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0005R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00070\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0005R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u0005R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020#0\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u0005R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\u0005R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u0005R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\u0005R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\u0005R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u0005R \u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000e0\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u0005R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020#0\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u0005¨\u00064"}, m122960d2 = {"Lcom/expedia/bookings/itin/hotel/pricingRewards/IHotelItinPricingSummaryViewModel;", "", "Lvt3/b;", "", "getPriceBreakdownResetSubject", "()Lvt3/b;", "priceBreakdownResetSubject", "Lcom/expedia/bookings/itin/common/pricing/rewards/ItinPricingRewardsPriceLineItem;", "getPriceBreakdownItemSubject", "priceBreakdownItemSubject", "getMultipleGuestItemSubject", "multipleGuestItemSubject", "getTaxesItemSubject", "taxesItemSubject", "", "getFeeItemsSubject", "feeItemsSubject", "getCouponsItemSubject", "couponsItemSubject", "getPointsItemSubject", "pointsItemSubject", "getInsurancePayNowItemSubject", "insurancePayNowItemSubject", "getInsurancePayLaterItemSubject", "insurancePayLaterItemSubject", "getTotalPaidToBrandSubject", "totalPaidToBrandSubject", "getTotalPaidToHotelSubject", "totalPaidToHotelSubject", "getSubTotalItemSubject", "subTotalItemSubject", "getTotalPriceItemSubject", "totalPriceItemSubject", "getTotalPriceInPosCurrencyItemSubject", "totalPriceInPosCurrencyItemSubject", "", "getCurrencyDisclaimerSubject", "currencyDisclaimerSubject", "getShowFeePayNowContainer", "showFeePayNowContainer", "getAdditionalPricingInfoSubject", "additionalPricingInfoSubject", "getNowtotalDueToHotelItemSubject", "nowtotalDueToHotelItemSubject", "getNowTotalPaidToBrandItemItemSubject", "nowTotalPaidToBrandItemItemSubject", "getNowSubTotalItemItemSubject", "nowSubTotalItemItemSubject", "getNowFeeItemsSubject", "nowFeeItemsSubject", "getAgencyDisclaimerSubject", "agencyDisclaimerSubject", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface IHotelItinPricingSummaryViewModel {
    @NotNull
    C78332b<Unit> getAdditionalPricingInfoSubject();

    @NotNull
    C78332b<String> getAgencyDisclaimerSubject();

    @NotNull
    C78332b<ItinPricingRewardsPriceLineItem> getCouponsItemSubject();

    @NotNull
    C78332b<String> getCurrencyDisclaimerSubject();

    @NotNull
    C78332b<List<ItinPricingRewardsPriceLineItem>> getFeeItemsSubject();

    @NotNull
    C78332b<ItinPricingRewardsPriceLineItem> getInsurancePayLaterItemSubject();

    @NotNull
    C78332b<ItinPricingRewardsPriceLineItem> getInsurancePayNowItemSubject();

    @NotNull
    C78332b<ItinPricingRewardsPriceLineItem> getMultipleGuestItemSubject();

    @NotNull
    C78332b<List<ItinPricingRewardsPriceLineItem>> getNowFeeItemsSubject();

    @NotNull
    C78332b<ItinPricingRewardsPriceLineItem> getNowSubTotalItemItemSubject();

    @NotNull
    C78332b<ItinPricingRewardsPriceLineItem> getNowTotalPaidToBrandItemItemSubject();

    @NotNull
    C78332b<ItinPricingRewardsPriceLineItem> getNowtotalDueToHotelItemSubject();

    @NotNull
    C78332b<ItinPricingRewardsPriceLineItem> getPointsItemSubject();

    @NotNull
    C78332b<ItinPricingRewardsPriceLineItem> getPriceBreakdownItemSubject();

    @NotNull
    C78332b<Unit> getPriceBreakdownResetSubject();

    @NotNull
    C78332b<Unit> getShowFeePayNowContainer();

    @NotNull
    C78332b<ItinPricingRewardsPriceLineItem> getSubTotalItemSubject();

    @NotNull
    C78332b<ItinPricingRewardsPriceLineItem> getTaxesItemSubject();

    @NotNull
    C78332b<ItinPricingRewardsPriceLineItem> getTotalPaidToBrandSubject();

    @NotNull
    C78332b<ItinPricingRewardsPriceLineItem> getTotalPaidToHotelSubject();

    @NotNull
    C78332b<ItinPricingRewardsPriceLineItem> getTotalPriceInPosCurrencyItemSubject();

    @NotNull
    C78332b<ItinPricingRewardsPriceLineItem> getTotalPriceItemSubject();
}
