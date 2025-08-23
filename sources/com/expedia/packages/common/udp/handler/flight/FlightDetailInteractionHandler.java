package com.expedia.packages.common.udp.handler.flight;

import com.expedia.packages.common.udp.handler.flight.FlightCardCallbackEvents;
import hk2.AbstractC32327f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightDetailInteractionHandler.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J+\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/packages/common/udp/handler/flight/FlightDetailInteractionHandler;", "", "Lhk2/f$c;", "interaction", "Lkotlin/Function1;", "Lcom/expedia/packages/common/udp/handler/flight/FlightCardCallbackEvents$FlightDetailClick;", "", "actionCallback", "handleInteraction", "(Lhk2/f$c;Lkotlin/jvm/functions/Function1;)V", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface FlightDetailInteractionHandler {
    void handleInteraction(@NotNull AbstractC32327f.FlightDetailsInteraction interaction, @NotNull Function1<? super FlightCardCallbackEvents.FlightDetailClick, Unit> actionCallback);
}
