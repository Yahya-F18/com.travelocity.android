package com.expedia.shopping.flights.search.view;

import com.expedia.shopping.flights.search.p146vm.FlightSearchViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import qo2.AbstractC62778b;

/* compiled from: FlightSearchFragment.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public /* synthetic */ class FlightSearchFragment$createComposeFlightSearchForm$1$1$2$1$1$1 extends FunctionReferenceImpl implements Function1<AbstractC62778b, Unit> {
    public FlightSearchFragment$createComposeFlightSearchForm$1$1$2$1$1$1(Object obj) {
        super(1, obj, FlightSearchViewModel.class, "flightSearchFormAction", "flightSearchFormAction(Lcom/eg/shareduicomponents/searchtools/forms/flights/FlightSearchFormAction;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AbstractC62778b abstractC62778b) {
        invoke2(abstractC62778b);
        return Unit.f159932a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AbstractC62778b p04) {
        Intrinsics.checkNotNullParameter(p04, "p0");
        ((FlightSearchViewModel) this.receiver).flightSearchFormAction(p04);
    }
}
