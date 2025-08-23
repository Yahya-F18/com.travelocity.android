package com.expedia.hotels.searchresults;

import hq2.InterfaceC32732k;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HotelResultsPresenter.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public /* synthetic */ class HotelResultsPresenter$LodgingPlaybackComponent$5$1 extends FunctionReferenceImpl implements Function1<InterfaceC32732k, Unit> {
    public HotelResultsPresenter$LodgingPlaybackComponent$5$1(Object obj) {
        super(1, obj, HotelResultsPresenter.class, "onPlaybackAction", "onPlaybackAction$hotels_release(Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/LodgingSearchFormAction;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC32732k interfaceC32732k) {
        invoke2(interfaceC32732k);
        return Unit.f159932a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC32732k p04) {
        Intrinsics.checkNotNullParameter(p04, "p0");
        ((HotelResultsPresenter) this.receiver).onPlaybackAction$hotels_release(p04);
    }
}
