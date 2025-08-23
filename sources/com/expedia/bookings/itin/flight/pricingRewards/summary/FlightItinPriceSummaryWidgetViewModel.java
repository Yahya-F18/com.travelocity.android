package com.expedia.bookings.itin.flight.pricingRewards.summary;

import com.expedia.bookings.itin.flight.pricingRewards.summary.container.FlightItinPricingContainerViewModel;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: FlightItinPriceSummaryWidgetViewModel.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0005R\"\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/itin/flight/pricingRewards/summary/FlightItinPriceSummaryWidgetViewModel;", "", "Lvt3/b;", "Lcom/expedia/bookings/itin/flight/pricingRewards/summary/container/FlightItinPricingContainerViewModel;", "getCreateFlightPricingContainerSubject", "()Lvt3/b;", "createFlightPricingContainerSubject", "", "getPriceSummaryWidgetVisibilitySubject", "priceSummaryWidgetVisibilitySubject", "Lkotlin/Function0;", "", "getClearFlightPricingContainerCompletion", "()Lkotlin/jvm/functions/Function0;", "setClearFlightPricingContainerCompletion", "(Lkotlin/jvm/functions/Function0;)V", "clearFlightPricingContainerCompletion", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface FlightItinPriceSummaryWidgetViewModel {
    @NotNull
    Function0<Unit> getClearFlightPricingContainerCompletion();

    @NotNull
    C78332b<FlightItinPricingContainerViewModel> getCreateFlightPricingContainerSubject();

    @NotNull
    C78332b<Boolean> getPriceSummaryWidgetVisibilitySubject();

    void setClearFlightPricingContainerCompletion(@NotNull Function0<Unit> function0);
}
