package com.expedia.hotels.searchresults;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: HotelResultsPresenter.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelResultsPresenter$initViews$4$1 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ boolean $isAlreadyAttached;
    final /* synthetic */ HotelResultsPresenter this$0;

    public HotelResultsPresenter$initViews$4$1(HotelResultsPresenter hotelResultsPresenter, boolean z14) {
        this.this$0 = hotelResultsPresenter;
        this.$isAlreadyAttached = z14;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
        invoke(interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
            interfaceC3048a.mo12256p();
            return;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1149796123, i14, -1, "com.expedia.hotels.searchresults.HotelResultsPresenter.initViews.<anonymous>.<anonymous> (HotelResultsPresenter.kt:390)");
        }
        this.this$0.SplitViewContent$hotels_release(this.$isAlreadyAttached, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
