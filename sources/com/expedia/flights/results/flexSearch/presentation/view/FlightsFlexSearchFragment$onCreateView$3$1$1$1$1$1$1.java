package com.expedia.flights.results.flexSearch.presentation.view;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import m32.FlightsDepartureDate;

/* compiled from: FlightsFlexSearchFragment.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public /* synthetic */ class FlightsFlexSearchFragment$onCreateView$3$1$1$1$1$1$1 extends FunctionReferenceImpl implements Function1<FlightsDepartureDate, Unit> {
    public FlightsFlexSearchFragment$onCreateView$3$1$1$1$1$1$1(Object obj) {
        super(1, obj, FlightsFlexSearchFragment.class, "onItemSelected", "onItemSelected(Lcom/eg/shareduicomponents/flights/flexsearch/FlightsDepartureDate;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(FlightsDepartureDate flightsDepartureDate) {
        invoke2(flightsDepartureDate);
        return Unit.f159932a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(FlightsDepartureDate p04) {
        Intrinsics.checkNotNullParameter(p04, "p0");
        ((FlightsFlexSearchFragment) this.receiver).onItemSelected(p04);
    }
}
