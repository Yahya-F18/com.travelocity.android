package com.expedia.flights.results.flexSearch.domain;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import kotlin.Metadata;
import l32.Date;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsFlexSearchUseCase.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J-\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/flights/results/flexSearch/domain/FlightsFlexSearchUseCase;", "", "Ll32/a;", "departureDate", "returnDate", "", "Lcom/expedia/flights/results/LegNumber;", FlightsConstants.LEG_NUMBER, "", "invokeFlexSearchForSelectedDate", "(Ll32/a;Ll32/a;I)V", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "navigationSource", "setNavigationSource", "(Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;)V", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightsFlexSearchUseCase {
    void invokeFlexSearchForSelectedDate(@NotNull Date departureDate, Date returnDate, int legNumber);

    void setNavigationSource(@NotNull FlightsNavigationSource navigationSource);
}
