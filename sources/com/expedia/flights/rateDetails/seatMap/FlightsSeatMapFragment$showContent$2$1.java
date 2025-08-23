package com.expedia.flights.rateDetails.seatMap;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import p786yr.FlightsAncillarySeatsUpdateMutation;
import uz2.AbstractC76863d;

/* compiled from: FlightsSeatMapFragment.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public /* synthetic */ class FlightsSeatMapFragment$showContent$2$1 extends FunctionReferenceImpl implements Function1<AbstractC76863d<? extends FlightsAncillarySeatsUpdateMutation.Data>, Unit> {
    public FlightsSeatMapFragment$showContent$2$1(Object obj) {
        super(1, obj, FlightsSeatMapFragment.class, "onBookingResult", "onBookingResult(Lcom/eg/shareduicore/services/EGResult;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AbstractC76863d<? extends FlightsAncillarySeatsUpdateMutation.Data> abstractC76863d) {
        invoke2((AbstractC76863d<FlightsAncillarySeatsUpdateMutation.Data>) abstractC76863d);
        return Unit.f159932a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AbstractC76863d<FlightsAncillarySeatsUpdateMutation.Data> p04) {
        Intrinsics.checkNotNullParameter(p04, "p0");
        ((FlightsSeatMapFragment) this.receiver).onBookingResult(p04);
    }
}
