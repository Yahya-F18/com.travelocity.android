package com.expedia.packages.details;

import com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler;
import com.expedia.packages.shared.data.SelectedProducts;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesDetailsDataHandler.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005H&¨\u0006\t"}, m122960d2 = {"Lcom/expedia/packages/details/PackagesDetailsDataHandler;", "Lcom/expedia/flights/rateDetails/FlightsRateDetailsDataHandler;", "getSelectedProducts", "Lcom/expedia/packages/shared/data/SelectedProducts;", "getFlightsPriceToken", "", "setSelectedFare", "", "multiItemPriceToken", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PackagesDetailsDataHandler extends FlightsRateDetailsDataHandler {
    @NotNull
    String getFlightsPriceToken();

    SelectedProducts getSelectedProducts();

    void setSelectedFare(String multiItemPriceToken);
}
