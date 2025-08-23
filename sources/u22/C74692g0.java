package u22;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cr.BaggageAncillaryDetailsLoadedQuery;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.FlightsAncillaryCriteriaInput;
import md0.ShoppingContextInput;
import md0.i91;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;

/* compiled from: FlightAncillaryBaggagePage.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lmd0/b01;", "ancillaryCriteria", "Lmd0/db3;", "shoppingContextInput", "Lu22/b;", "loadingData", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lmd0/b01;Lmd0/db3;Lu22/b;Landroidx/compose/runtime/a;I)V", "e", "(Lmd0/b01;Lu22/b;Landroidx/compose/runtime/a;I)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u22.g0 */
/* loaded from: classes19.dex */
public final class C74692g0 {
    /* renamed from: c */
    public static final void m234881c(@NotNull final FlightsAncillaryCriteriaInput ancillaryCriteria, ShoppingContextInput shoppingContextInput, @NotNull AncillaryBaggageSelectionDataModel ancillaryBaggageSelectionDataModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final ShoppingContextInput shoppingContextInput2 = shoppingContextInput;
        final AncillaryBaggageSelectionDataModel loadingData = ancillaryBaggageSelectionDataModel;
        Intrinsics.checkNotNullParameter(ancillaryCriteria, "ancillaryCriteria");
        Intrinsics.checkNotNullParameter(loadingData, "loadingData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(665570174);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(ancillaryCriteria) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(shoppingContextInput2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(loadingData) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(665570174, i16, -1, "com.eg.shareduicomponents.flights.ancillary.paidbags.FlightAncillaryBaggageSelection (FlightAncillaryBaggagePage.kt:21)");
            }
            AbstractC76863d<BaggageAncillaryDetailsLoadedQuery.Data> abstractC76863dM234870k = loadingData.m234870k();
            Unit unit = null;
            BaggageAncillaryDetailsLoadedQuery.Data dataMo240752a = abstractC76863dM234870k != null ? abstractC76863dM234870k.mo240752a() : null;
            interfaceC3048aMo12172C.mo12271u(1353384737);
            if (dataMo240752a != null) {
                C74723y.m234992e(C53513x2.m167685f(new AbstractC76863d.Success(dataMo240752a, false, null, null, 14, null), null, 2, null), null, AncillaryBaggageSelectionDataModel.m234862d(loadingData, null, null, null, null, null, null, ancillaryCriteria.m147539d().m146515a(), ancillaryCriteria.m147542g().m146515a(), shoppingContextInput2, 63, null), interfaceC3048aMo12172C, 0, 2);
                unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (unit == null) {
                shoppingContextInput2 = shoppingContextInput;
                loadingData = ancillaryBaggageSelectionDataModel;
                m234883e(ancillaryCriteria, AncillaryBaggageSelectionDataModel.m234862d(loadingData, null, null, null, null, null, null, ancillaryCriteria.m147539d().m146515a(), ancillaryCriteria.m147542g().m146515a(), shoppingContextInput2, 63, null), interfaceC3048aMo12172C, i16 & 14);
            } else {
                shoppingContextInput2 = shoppingContextInput;
                loadingData = ancillaryBaggageSelectionDataModel;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: u22.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74692g0.m234882d(ancillaryCriteria, shoppingContextInput2, loadingData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m234882d(FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput, ShoppingContextInput shoppingContextInput, AncillaryBaggageSelectionDataModel ancillaryBaggageSelectionDataModel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m234881c(flightsAncillaryCriteriaInput, shoppingContextInput, ancillaryBaggageSelectionDataModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final void m234883e(final FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput, final AncillaryBaggageSelectionDataModel ancillaryBaggageSelectionDataModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-223169027);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12203Q(flightsAncillaryCriteriaInput) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(ancillaryBaggageSelectionDataModel) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-223169027, i16, -1, "com.eg.shareduicomponents.flights.ancillary.paidbags.FlightAncillaryBaggageSelectionLoad (FlightAncillaryBaggagePage.kt:51)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C74718t0.m234985b(null, flightsAncillaryCriteriaInput, AbstractC46506w0.INSTANCE.m146519c(i91.f192828g), null, null, null, null, false, null, null, null, Modifier.INSTANCE, AncillaryBaggageSelectionDataModel.m234862d(ancillaryBaggageSelectionDataModel, flightsAncillaryCriteriaInput.getJourneyContinuationId(), null, null, null, null, null, null, null, null, 510, null), interfaceC3048a2, (i16 << 3) & 112, 48, 2041);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: u22.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74692g0.m234884f(flightsAncillaryCriteriaInput, ancillaryBaggageSelectionDataModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m234884f(FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput, AncillaryBaggageSelectionDataModel ancillaryBaggageSelectionDataModel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m234883e(flightsAncillaryCriteriaInput, ancillaryBaggageSelectionDataModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
