package com.expedia.flights.results.sponsoredContent;

import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5605i0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsSponsoredFlowProvider.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR%\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n0\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\tR(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R0\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n0\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/flights/results/sponsoredContent/FlightsSponsoredFlowProvider;", "", "<init>", "()V", "Law3/d0;", "", "flightsBrlCardClickSharedFlow", "Law3/d0;", "getFlightsBrlCardClickSharedFlow", "()Law3/d0;", "", "flightsFslViewSharedFlow", "getFlightsFslViewSharedFlow", "Law3/i0;", "flightsBrlCardClickFlow", "Law3/i0;", "getFlightsBrlCardClickFlow", "()Law3/i0;", "setFlightsBrlCardClickFlow", "(Law3/i0;)V", "flightsFslViewFlow", "getFlightsFslViewFlow", "setFlightsFslViewFlow", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsSponsoredFlowProvider {
    public static final int $stable = 8;

    @NotNull
    private InterfaceC5605i0<String> flightsBrlCardClickFlow;

    @NotNull
    private final InterfaceC5595d0<String> flightsBrlCardClickSharedFlow;

    @NotNull
    private InterfaceC5605i0<? extends List<String>> flightsFslViewFlow;

    @NotNull
    private final InterfaceC5595d0<List<String>> flightsFslViewSharedFlow;

    public FlightsSponsoredFlowProvider() {
        InterfaceC5595d0<String> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 7, null);
        this.flightsBrlCardClickSharedFlow = interfaceC5595d0M25715b;
        InterfaceC5595d0<List<String>> interfaceC5595d0M25715b2 = C5609k0.m25715b(0, 0, null, 7, null);
        this.flightsFslViewSharedFlow = interfaceC5595d0M25715b2;
        this.flightsBrlCardClickFlow = interfaceC5595d0M25715b;
        this.flightsFslViewFlow = interfaceC5595d0M25715b2;
    }

    @NotNull
    public final InterfaceC5605i0<String> getFlightsBrlCardClickFlow() {
        return this.flightsBrlCardClickFlow;
    }

    @NotNull
    public final InterfaceC5595d0<String> getFlightsBrlCardClickSharedFlow() {
        return this.flightsBrlCardClickSharedFlow;
    }

    @NotNull
    public final InterfaceC5605i0<List<String>> getFlightsFslViewFlow() {
        return this.flightsFslViewFlow;
    }

    @NotNull
    public final InterfaceC5595d0<List<String>> getFlightsFslViewSharedFlow() {
        return this.flightsFslViewSharedFlow;
    }

    public final void setFlightsBrlCardClickFlow(@NotNull InterfaceC5605i0<String> interfaceC5605i0) {
        Intrinsics.checkNotNullParameter(interfaceC5605i0, "<set-?>");
        this.flightsBrlCardClickFlow = interfaceC5605i0;
    }

    public final void setFlightsFslViewFlow(@NotNull InterfaceC5605i0<? extends List<String>> interfaceC5605i0) {
        Intrinsics.checkNotNullParameter(interfaceC5605i0, "<set-?>");
        this.flightsFslViewFlow = interfaceC5605i0;
    }
}
