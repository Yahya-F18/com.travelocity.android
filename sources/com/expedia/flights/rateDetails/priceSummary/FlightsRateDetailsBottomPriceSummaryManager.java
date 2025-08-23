package com.expedia.flights.rateDetails.priceSummary;

import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsPriceSummary;
import vt3.C78332b;

/* compiled from: FlightsRateDetailsBottomPriceSummaryManager.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H&¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\u0007H&¢\u0006\u0004\b\f\u0010\tJ\u000f\u0010\r\u001a\u00020\u0007H&¢\u0006\u0004\b\r\u0010\tJ\u000f\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H&¢\u0006\u0004\b\u0011\u0010\tJ\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/priceSummary/FlightsRateDetailsBottomPriceSummaryManager;", "", "Llq/hd;", "priceSummary", "", "getAndUpdatePrice", "(Llq/hd;)V", "", "getPriceSummaryLabel", "()Ljava/lang/String;", "getTripTotalLabel", "getTotalPrice", "getCheckoutButtonText", "getButtonActionUri", "Llq/hd$q;", "getFlightsLoadedPriceSummary", "()Llq/hd$q;", "getPreLoadedTripTotalLabel", "Llq/hd$z;", "getPriceDisplayLabel", "()Llq/hd$z;", "Lvt3/b;", "getPriceSummaryAvailable", "()Lvt3/b;", "priceSummaryAvailable", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightsRateDetailsBottomPriceSummaryManager {
    void getAndUpdatePrice(FlightsPriceSummary priceSummary);

    @NotNull
    String getButtonActionUri();

    @NotNull
    String getCheckoutButtonText();

    @NotNull
    FlightsPriceSummary.OnFlightsLoadedPriceSummary getFlightsLoadedPriceSummary();

    @NotNull
    String getPreLoadedTripTotalLabel();

    FlightsPriceSummary.TripTotalPriceDisplay getPriceDisplayLabel();

    @NotNull
    C78332b<Unit> getPriceSummaryAvailable();

    @NotNull
    String getPriceSummaryLabel();

    @NotNull
    String getTotalPrice();

    @NotNull
    String getTripTotalLabel();
}
