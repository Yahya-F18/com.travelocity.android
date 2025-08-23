package com.expedia.flights.rateDetails.messagingcard;

import com.expedia.flights.rateDetails.FlightsRateDetailsResponseListener;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAction;
import p415lq.FlightsPlacard;

/* compiled from: FlightsRateDetailsMessagingCardsVM.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/messagingcard/FlightsRateDetailsMessagingCardsVM;", "Lcom/expedia/flights/rateDetails/FlightsRateDetailsResponseListener;", "", "Llq/pc;", "getMessagingCards", "()Ljava/util/List;", "Llq/p1;", "flightsAction", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "navigationSource", "", "handleMessagingCardClicks", "(Llq/p1;Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;)V", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightsRateDetailsMessagingCardsVM extends FlightsRateDetailsResponseListener {
    List<FlightsPlacard> getMessagingCards();

    void handleMessagingCardClicks(FlightsAction flightsAction, @NotNull FlightsNavigationSource navigationSource);
}
