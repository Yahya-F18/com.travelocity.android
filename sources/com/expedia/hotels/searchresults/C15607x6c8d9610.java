package com.expedia.hotels.searchresults;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd2.AbstractC7918j1;
import com.expedia.bookings.utils.Constants;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.DestinationInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.PropertySearchCriteriaInput;
import md0.SelectedValueInput;
import ze2.C87169l;

/* compiled from: HotelResultsPresenter.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expedia.hotels.searchresults.HotelResultsPresenter$LodgingStayOptionsSegmentedControlsComponent$1$1$1$1 */
/* loaded from: classes5.dex */
public final class C15607x6c8d9610 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ HotelResultsPresenter this$0;

    public C15607x6c8d9610(HotelResultsPresenter hotelResultsPresenter) {
        this.this$0 = hotelResultsPresenter;
    }

    private static final PropertySearchCriteriaInput invoke$lambda$1(InterfaceC53449i1<PropertySearchCriteriaInput> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    private static final DestinationInput invoke$lambda$4(InterfaceC53449i1<DestinationInput> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$8$lambda$7(HotelResultsPresenter hotelResultsPresenter, AbstractC7918j1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC7918j1.SegmentedControlsOptionClick) {
            hotelResultsPresenter.getViewModel().runThematicSearch(new SelectedValueInput(Constants.HOTEL_FILTER_THEMATIC_SEARCH, ((AbstractC7918j1.SegmentedControlsOptionClick) it).getId()));
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
        invoke(interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
        DestinationInput destinationInput;
        PrimaryPropertyCriteriaInput primary;
        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
            interfaceC3048a.mo12256p();
            return;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(653765492, i14, -1, "com.expedia.hotels.searchresults.HotelResultsPresenter.LodgingStayOptionsSegmentedControlsComponent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HotelResultsPresenter.kt:665)");
        }
        interfaceC3048a.mo12271u(513790412);
        HotelResultsPresenter hotelResultsPresenter = this.this$0;
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(hotelResultsPresenter.getViewModel().getPropertySearchCriteriaInput(), null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(513794028);
        HotelResultsPresenter hotelResultsPresenter2 = this.this$0;
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (objMo12199O2 == companion.m12453a()) {
            PropertySearchCriteriaInput propertySearchCriteriaInput = hotelResultsPresenter2.getViewModel().getPropertySearchCriteriaInput();
            if (propertySearchCriteriaInput == null || (primary = propertySearchCriteriaInput.getPrimary()) == null || (destinationInput = primary.getDestination()) == null) {
                destinationInput = new DestinationInput(null, null, null, null, null, null, null, 127, null);
            }
            objMo12199O2 = C53513x2.m167685f(destinationInput, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
        interfaceC3048a.mo12262r();
        Unit unit = Unit.f159932a;
        interfaceC3048a.mo12271u(513800761);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
        HotelResultsPresenter hotelResultsPresenter3 = this.this$0;
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
            objMo12199O3 = new C15608xa0c527ea(hotelResultsPresenter3, interfaceC53449i1, interfaceC53449i12, null);
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167427g(unit, (Function2) objMo12199O3, interfaceC3048a, 6);
        PropertySearchCriteriaInput propertySearchCriteriaInputInvoke$lambda$1 = invoke$lambda$1(interfaceC53449i1);
        DestinationInput destinationInputInvoke$lambda$4 = invoke$lambda$4(interfaceC53449i12);
        interfaceC3048a.mo12271u(513816054);
        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.this$0);
        final HotelResultsPresenter hotelResultsPresenter4 = this.this$0;
        Object objMo12199O4 = interfaceC3048a.mo12199O();
        if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
            objMo12199O4 = new Function1() { // from class: com.expedia.hotels.searchresults.a1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C15607x6c8d9610.invoke$lambda$8$lambda$7(hotelResultsPresenter4, (AbstractC7918j1) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O4);
        }
        interfaceC3048a.mo12262r();
        C87169l.m273874s(propertySearchCriteriaInputInvoke$lambda$1, destinationInputInvoke$lambda$4, (Function1) objMo12199O4, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
