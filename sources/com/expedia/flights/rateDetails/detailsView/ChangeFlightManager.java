package com.expedia.flights.rateDetails.detailsView;

import com.expedia.flights.shared.FlightsConstants;
import kotlin.Metadata;

/* compiled from: ChangeFlightManager.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H&J\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H&J\u0016\u0010\b\u001a\u0004\u0018\u00010\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H&J\u0014\u0010\t\u001a\u00020\n2\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H&J\u0014\u0010\u000b\u001a\u00020\n2\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H&J\u0014\u0010\f\u001a\u00020\n2\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H&¨\u0006\r"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/detailsView/ChangeFlightManager;", "", "getBodyText", "", FlightsConstants.LEG_NUMBER, "", "Lcom/expedia/flights/results/LegNumber;", "getPrimaryButtonText", "getSecondaryButtonText", "handlePrimaryButtonClick", "", "handleSecondaryButtonClick", "trackChangeFlightDisplay", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface ChangeFlightManager {
    String getBodyText(int legNumber);

    String getPrimaryButtonText(int legNumber);

    String getSecondaryButtonText(int legNumber);

    void handlePrimaryButtonClick(int legNumber);

    void handleSecondaryButtonClick(int legNumber);

    void trackChangeFlightDisplay(int legNumber);
}
