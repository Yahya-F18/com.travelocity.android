package com.expedia.hotels.searchresults;

import ae2.C0709j1;
import ae2.C0712k1;
import ae2.InterfaceC0701h;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd2.AbstractC7918j1;
import com.expedia.android.maps.api.Bounds;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.extensions.HotelSearchParamsGraphQLExtensionsKt;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import le2.C43724m;
import ma.AbstractC46506w0;
import md0.PropertySearchCriteriaInput;
import md0.ShoppingSearchCriteriaInput;
import md0.xx1;

/* compiled from: HotelResultsPresenter.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelResultsPresenter$PlaybackComponentContent$1$1 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ HotelResultsPresenter this$0;

    public HotelResultsPresenter$PlaybackComponentContent$1$1(HotelResultsPresenter hotelResultsPresenter) {
        this.this$0 = hotelResultsPresenter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(AbstractC7918j1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(HotelResultsPresenter hotelResultsPresenter, InterfaceC0701h it) throws IllegalArgumentException {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof InterfaceC0701h.QuickFilterApplied) {
            InterfaceC0701h.QuickFilterApplied quickFilterApplied = (InterfaceC0701h.QuickFilterApplied) it;
            HotelResultsViewModel.runFilteredSearch$default(hotelResultsPresenter.getViewModel(), quickFilterApplied.m2187c(), quickFilterApplied.getMapCenter(), quickFilterApplied.getMapBounds(), null, 8, null);
        } else if (it instanceof InterfaceC0701h.AllFiltersClicked) {
            InterfaceC0701h.AllFiltersClicked allFiltersClicked = (InterfaceC0701h.AllFiltersClicked) it;
            EGLatLng mapCenter = allFiltersClicked.getMapCenter();
            Bounds mapBounds = allFiltersClicked.getMapBounds();
            if (mapCenter != null && mapBounds != null) {
                hotelResultsPresenter.getViewModel().setPendingFilterSearchMapData(TuplesKt.m122991a(mapCenter, mapBounds));
            }
            hotelResultsPresenter.startHotelFilterActivity$hotels_release();
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
        invoke(interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
        AbstractC46506w0 criteria$default;
        AbstractC46506w0<ShoppingSearchCriteriaInput> secondaryCriteria;
        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
            interfaceC3048a.mo12256p();
            return;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(657856008, i14, -1, "com.expedia.hotels.searchresults.HotelResultsPresenter.PlaybackComponentContent.<anonymous>.<anonymous> (HotelResultsPresenter.kt:615)");
        }
        HotelSearchParams cachedParams = this.this$0.getViewModel().getCachedParams();
        PropertySearchCriteriaInput propertySearchCriteriaInput = null;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a = (cachedParams == null || (secondaryCriteria = HotelSearchParamsGraphQLExtensionsKt.toSecondaryCriteria(cachedParams, this.this$0.getViewModel().getListPaginationInput())) == null) ? null : secondaryCriteria.m146515a();
        C0709j1 c0709j1M2290a = C0712k1.m2290a(xx1.f206408l, null, null, null, interfaceC3048a, 6, 14);
        HotelSearchParams cachedParams2 = this.this$0.getViewModel().getCachedParams();
        if (cachedParams2 != null && (criteria$default = HotelSearchParamsGraphQLExtensionsKt.toCriteria$default(cachedParams2, this.this$0.getViewModel().getListPaginationInput(), false, 2, null)) != null) {
            propertySearchCriteriaInput = (PropertySearchCriteriaInput) criteria$default.m146515a();
        }
        PropertySearchCriteriaInput propertySearchCriteriaInput2 = propertySearchCriteriaInput;
        interfaceC3048a.mo12271u(801204999);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = new Function1() { // from class: com.expedia.hotels.searchresults.b1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HotelResultsPresenter$PlaybackComponentContent$1$1.invoke$lambda$1$lambda$0((AbstractC7918j1) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function1 function1 = (Function1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(801207524);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
        final HotelResultsPresenter hotelResultsPresenter = this.this$0;
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new Function1() { // from class: com.expedia.hotels.searchresults.c1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HotelResultsPresenter$PlaybackComponentContent$1$1.invoke$lambda$3$lambda$2(hotelResultsPresenter, (InterfaceC0701h) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C43724m.m137249o(shoppingSearchCriteriaInputM146515a, null, function1, c0709j1M2290a, (Function1) objMo12199O2, false, false, null, propertySearchCriteriaInput2, null, interfaceC3048a, 384, 738);
        C2049t1.m7612a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 7, null), interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
