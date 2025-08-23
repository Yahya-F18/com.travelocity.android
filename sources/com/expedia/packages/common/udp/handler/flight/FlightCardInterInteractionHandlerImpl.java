package com.expedia.packages.common.udp.handler.flight;

import android.content.Context;
import hk2.AbstractC32327f;
import kotlin.C20520z;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: FlightCardInteractionHandler.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJC\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/packages/common/udp/handler/flight/FlightCardInterInteractionHandlerImpl;", "Lcom/expedia/packages/common/udp/handler/flight/FlightCardInterInteractionHandler;", "Lcom/expedia/packages/common/udp/handler/flight/ChangeFlightInteractionHandler;", "changeFlightInteractionHandler", "Lcom/expedia/packages/common/udp/handler/flight/ChangeFareInteractionHandler;", "changeFareInteractionHandler", "Lcom/expedia/packages/common/udp/handler/flight/FlightDetailInteractionHandler;", "flightDetailInteractionHandler", "<init>", "(Lcom/expedia/packages/common/udp/handler/flight/ChangeFlightInteractionHandler;Lcom/expedia/packages/common/udp/handler/flight/ChangeFareInteractionHandler;Lcom/expedia/packages/common/udp/handler/flight/FlightDetailInteractionHandler;)V", "Lhk2/f;", "interaction", "Landroid/content/Context;", "context", "Ltz2/v;", "tracking", "Lcq1/z;", "dialogHelper", "Lkotlin/Function1;", "Lcom/expedia/packages/common/udp/handler/flight/FlightCardCallbackEvents;", "", "actionCallback", "handleFlightCardInteraction", "(Lhk2/f;Landroid/content/Context;Ltz2/v;Lcq1/z;Lkotlin/jvm/functions/Function1;)V", "Lcom/expedia/packages/common/udp/handler/flight/ChangeFlightInteractionHandler;", "Lcom/expedia/packages/common/udp/handler/flight/ChangeFareInteractionHandler;", "Lcom/expedia/packages/common/udp/handler/flight/FlightDetailInteractionHandler;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class FlightCardInterInteractionHandlerImpl implements FlightCardInterInteractionHandler {
    public static final int $stable = 0;

    @NotNull
    private final ChangeFareInteractionHandler changeFareInteractionHandler;

    @NotNull
    private final ChangeFlightInteractionHandler changeFlightInteractionHandler;

    @NotNull
    private final FlightDetailInteractionHandler flightDetailInteractionHandler;

    public FlightCardInterInteractionHandlerImpl(@NotNull ChangeFlightInteractionHandler changeFlightInteractionHandler, @NotNull ChangeFareInteractionHandler changeFareInteractionHandler, @NotNull FlightDetailInteractionHandler flightDetailInteractionHandler) {
        Intrinsics.checkNotNullParameter(changeFlightInteractionHandler, "changeFlightInteractionHandler");
        Intrinsics.checkNotNullParameter(changeFareInteractionHandler, "changeFareInteractionHandler");
        Intrinsics.checkNotNullParameter(flightDetailInteractionHandler, "flightDetailInteractionHandler");
        this.changeFlightInteractionHandler = changeFlightInteractionHandler;
        this.changeFareInteractionHandler = changeFareInteractionHandler;
        this.flightDetailInteractionHandler = flightDetailInteractionHandler;
    }

    @Override // com.expedia.packages.common.udp.handler.flight.FlightCardInterInteractionHandler
    public void handleFlightCardInteraction(@NotNull AbstractC32327f interaction, @NotNull Context context, @NotNull InterfaceC74590v tracking, @NotNull C20520z dialogHelper, @NotNull Function1<? super FlightCardCallbackEvents, Unit> actionCallback) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(dialogHelper, "dialogHelper");
        Intrinsics.checkNotNullParameter(actionCallback, "actionCallback");
        if (interaction instanceof AbstractC32327f.ChangeFlightInteraction) {
            this.changeFlightInteractionHandler.handleInteraction((AbstractC32327f.ChangeFlightInteraction) interaction, actionCallback);
        } else if (interaction instanceof AbstractC32327f.ChangeFareInteraction) {
            this.changeFareInteractionHandler.handleInteraction((AbstractC32327f.ChangeFareInteraction) interaction, context, dialogHelper, tracking, actionCallback);
        } else if (interaction instanceof AbstractC32327f.FlightDetailsInteraction) {
            this.flightDetailInteractionHandler.handleInteraction((AbstractC32327f.FlightDetailsInteraction) interaction, actionCallback);
        }
    }
}
