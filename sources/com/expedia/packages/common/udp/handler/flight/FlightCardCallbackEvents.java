package com.expedia.packages.common.udp.handler.flight;

import c52.FlightDetailsSheetData;
import e52.AbstractC24049c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAction;

/* compiled from: FlightCardInteractionHandler.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/packages/common/udp/handler/flight/FlightCardCallbackEvents;", "", "<init>", "()V", "ChangeFlightButtonClick", "ChangeFareSheetAction", "FlightDetailClick", "Lcom/expedia/packages/common/udp/handler/flight/FlightCardCallbackEvents$ChangeFareSheetAction;", "Lcom/expedia/packages/common/udp/handler/flight/FlightCardCallbackEvents$ChangeFlightButtonClick;", "Lcom/expedia/packages/common/udp/handler/flight/FlightCardCallbackEvents$FlightDetailClick;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class FlightCardCallbackEvents {
    public static final int $stable = 0;

    /* compiled from: FlightCardInteractionHandler.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/packages/common/udp/handler/flight/FlightCardCallbackEvents$ChangeFareSheetAction;", "Lcom/expedia/packages/common/udp/handler/flight/FlightCardCallbackEvents;", "Le52/c$o;", "flightsAction", "<init>", "(Le52/c$o;)V", "Le52/c$o;", "getFlightsAction", "()Le52/c$o;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ChangeFareSheetAction extends FlightCardCallbackEvents {
        public static final int $stable = AbstractC24049c.FlightsSelectionAction.f84853h;

        @NotNull
        private final AbstractC24049c.FlightsSelectionAction flightsAction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChangeFareSheetAction(@NotNull AbstractC24049c.FlightsSelectionAction flightsAction) {
            super(null);
            Intrinsics.checkNotNullParameter(flightsAction, "flightsAction");
            this.flightsAction = flightsAction;
        }

        @NotNull
        public final AbstractC24049c.FlightsSelectionAction getFlightsAction() {
            return this.flightsAction;
        }
    }

    /* compiled from: FlightCardInteractionHandler.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u0005\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/packages/common/udp/handler/flight/FlightCardCallbackEvents$ChangeFlightButtonClick;", "Lcom/expedia/packages/common/udp/handler/flight/FlightCardCallbackEvents;", "Llq/p1;", "flightAction", "", "isInbound", "<init>", "(Llq/p1;Z)V", "Llq/p1;", "getFlightAction", "()Llq/p1;", "Z", "()Z", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ChangeFlightButtonClick extends FlightCardCallbackEvents {
        public static final int $stable = 8;

        @NotNull
        private final FlightsAction flightAction;
        private final boolean isInbound;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChangeFlightButtonClick(@NotNull FlightsAction flightAction, boolean z14) {
            super(null);
            Intrinsics.checkNotNullParameter(flightAction, "flightAction");
            this.flightAction = flightAction;
            this.isInbound = z14;
        }

        @NotNull
        public final FlightsAction getFlightAction() {
            return this.flightAction;
        }

        /* renamed from: isInbound, reason: from getter */
        public final boolean getIsInbound() {
            return this.isInbound;
        }
    }

    /* compiled from: FlightCardInteractionHandler.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/packages/common/udp/handler/flight/FlightCardCallbackEvents$FlightDetailClick;", "Lcom/expedia/packages/common/udp/handler/flight/FlightCardCallbackEvents;", "Lc52/b;", "flightDetailsSheetData", "<init>", "(Lc52/b;)V", "Lc52/b;", "getFlightDetailsSheetData", "()Lc52/b;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class FlightDetailClick extends FlightCardCallbackEvents {
        public static final int $stable = FlightDetailsSheetData.f38806d;

        @NotNull
        private final FlightDetailsSheetData flightDetailsSheetData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FlightDetailClick(@NotNull FlightDetailsSheetData flightDetailsSheetData) {
            super(null);
            Intrinsics.checkNotNullParameter(flightDetailsSheetData, "flightDetailsSheetData");
            this.flightDetailsSheetData = flightDetailsSheetData;
        }

        @NotNull
        public final FlightDetailsSheetData getFlightDetailsSheetData() {
            return this.flightDetailsSheetData;
        }
    }

    public /* synthetic */ FlightCardCallbackEvents(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private FlightCardCallbackEvents() {
    }
}
