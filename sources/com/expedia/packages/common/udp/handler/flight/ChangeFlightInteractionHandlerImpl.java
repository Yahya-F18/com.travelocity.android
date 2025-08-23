package com.expedia.packages.common.udp.handler.flight;

import com.expedia.packages.common.udp.handler.flight.FlightCardCallbackEvents;
import hk2.AbstractC32327f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ChangeFlightInteractionHandler.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/packages/common/udp/handler/flight/ChangeFlightInteractionHandlerImpl;", "Lcom/expedia/packages/common/udp/handler/flight/ChangeFlightInteractionHandler;", "<init>", "()V", "Lhk2/f$b;", "interaction", "Lkotlin/Function1;", "Lcom/expedia/packages/common/udp/handler/flight/FlightCardCallbackEvents;", "", "actionCallback", "handleInteraction", "(Lhk2/f$b;Lkotlin/jvm/functions/Function1;)V", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ChangeFlightInteractionHandlerImpl implements ChangeFlightInteractionHandler {
    public static final int $stable = 0;

    @Override // com.expedia.packages.common.udp.handler.flight.ChangeFlightInteractionHandler
    public void handleInteraction(@NotNull AbstractC32327f.ChangeFlightInteraction interaction, @NotNull Function1<? super FlightCardCallbackEvents, Unit> actionCallback) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(actionCallback, "actionCallback");
        actionCallback.invoke(new FlightCardCallbackEvents.ChangeFlightButtonClick(interaction.getAction(), interaction.getIsInbound()));
    }
}
