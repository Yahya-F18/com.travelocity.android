package com.expedia.hotels.searchresults;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.InterfaceC53429e1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: HotelResultsPresenter.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelResultsPresenter$SplitViewContent$4$1 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ boolean $isAlreadyAttached;
    final /* synthetic */ InterfaceC53429e1 $mapFloatingButtonYOffset$delegate;
    final /* synthetic */ HotelResultsPresenter this$0;

    public HotelResultsPresenter$SplitViewContent$4$1(HotelResultsPresenter hotelResultsPresenter, boolean z14, InterfaceC53429e1 interfaceC53429e1) {
        this.this$0 = hotelResultsPresenter;
        this.$isAlreadyAttached = z14;
        this.$mapFloatingButtonYOffset$delegate = interfaceC53429e1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(InterfaceC53429e1 interfaceC53429e1, float f14) {
        interfaceC53429e1.mo12772k(f14);
        return Unit.f159932a;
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
            C3049b.m12472S(-1291803590, i14, -1, "com.expedia.hotels.searchresults.HotelResultsPresenter.SplitViewContent.<anonymous>.<anonymous> (HotelResultsPresenter.kt:522)");
        }
        HotelResultsPresenter hotelResultsPresenter = this.this$0;
        boolean z14 = this.$isAlreadyAttached;
        interfaceC3048a.mo12271u(1434193397);
        final InterfaceC53429e1 interfaceC53429e1 = this.$mapFloatingButtonYOffset$delegate;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: com.expedia.hotels.searchresults.u1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HotelResultsPresenter$SplitViewContent$4$1.invoke$lambda$1$lambda$0(interfaceC53429e1, ((Float) obj).floatValue());
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        hotelResultsPresenter.ListContent(z14, (Function1) objMo12199O, interfaceC3048a, 48, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
