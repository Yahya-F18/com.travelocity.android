package com.expedia.flights.rateDetails.bag;

import cr.FlightsAncillaryBagUpdateMutation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import uz2.AbstractC76863d;

/* compiled from: FlightsBagsSelectionFragment.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.expedia.flights.rateDetails.bag.FlightsBagsSelectionFragment$ShowBaggageSelection$ancillaryBaggageSelectionDataModel$2$1 */
/* loaded from: classes5.dex */
public /* synthetic */ class C14685xa2ae1b1e extends FunctionReferenceImpl implements Function1<AbstractC76863d<? extends FlightsAncillaryBagUpdateMutation.Data>, Unit> {
    public C14685xa2ae1b1e(Object obj) {
        super(1, obj, FlightsBagsSelectionFragment.class, "onBookingResult", "onBookingResult(Lcom/eg/shareduicore/services/EGResult;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AbstractC76863d<? extends FlightsAncillaryBagUpdateMutation.Data> abstractC76863d) {
        invoke2((AbstractC76863d<FlightsAncillaryBagUpdateMutation.Data>) abstractC76863d);
        return Unit.f159932a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AbstractC76863d<FlightsAncillaryBagUpdateMutation.Data> p04) {
        Intrinsics.checkNotNullParameter(p04, "p0");
        ((FlightsBagsSelectionFragment) this.receiver).onBookingResult(p04);
    }
}
