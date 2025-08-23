package com.expedia.bookings.itin.flight.pricingRewards.subtotal;

import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: ItinPricingRewardsSubtotalWidgetViewModel.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\bg\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0005R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0005R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0005R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0005R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0005R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0005¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/itin/flight/pricingRewards/subtotal/ItinPricingRewardsSubtotalWidgetViewModel;", "", "Lvt3/b;", "", "getWidgetVisibilitySubject", "()Lvt3/b;", "widgetVisibilitySubject", "", "getPointsUsedTextSubject", "pointsUsedTextSubject", "getSubtotalPriceTextSubject", "subtotalPriceTextSubject", "getTaxesAndFeesPriceTextSubject", "taxesAndFeesPriceTextSubject", "getTaxesAndFeesLabelVisibilitySubject", "taxesAndFeesLabelVisibilitySubject", "getTaxesAndFeesLabelTextSubject", "taxesAndFeesLabelTextSubject", "getSubtotalDeductionTextSubject", "subtotalDeductionTextSubject", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ItinPricingRewardsSubtotalWidgetViewModel {
    @NotNull
    C78332b<String> getPointsUsedTextSubject();

    @NotNull
    C78332b<String> getSubtotalDeductionTextSubject();

    @NotNull
    C78332b<String> getSubtotalPriceTextSubject();

    @NotNull
    C78332b<String> getTaxesAndFeesLabelTextSubject();

    @NotNull
    C78332b<Boolean> getTaxesAndFeesLabelVisibilitySubject();

    @NotNull
    C78332b<String> getTaxesAndFeesPriceTextSubject();

    @NotNull
    C78332b<Boolean> getWidgetVisibilitySubject();
}
