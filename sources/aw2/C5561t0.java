package aw2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import e60.TripsPlannedItemCard;
import e60.TripsUIBookedItemCard;
import e60.TripsUICanceledItemCard;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import nw2.C56333d;
import org.jetbrains.annotations.NotNull;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import ub0.TripsItemsSection;

/* compiled from: TripsItemsSection.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lub0/g;", "tripsItemsSection", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lub0/g;Landroidx/compose/runtime/a;I)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: aw2.t0 */
/* loaded from: classes2.dex */
public final class C5561t0 {
    /* renamed from: c */
    public static final void m25545c(@NotNull final TripsItemsSection tripsItemsSection, InterfaceC3048a interfaceC3048a, final int i14) {
        String str;
        Unit unit;
        Intrinsics.checkNotNullParameter(tripsItemsSection, "tripsItemsSection");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(984395598);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(tripsItemsSection) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(984395598, i15, -1, "com.eg.shareduicomponents.trips.tripItems.TripsItemsSection (TripsItemsSection.kt:18)");
            }
            Iterator<T> it = tripsItemsSection.m236436b().iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = null;
                    break;
                }
                TripsItemsSection.Card card = (TripsItemsSection.Card) it.next();
                str = card.getTripsPlannedItemCard() != null ? "TripsPlannedItemGroup-" : card.getTripsUIBookedItemCard() != null ? "TripsBookedItemGroup-" : card.getTripsUICanceledItemCard() != null ? "TripsCanceledItemGroup-" : null;
                if (str != null) {
                    break;
                }
            }
            if (str == null) {
                str = "";
            }
            String heading = tripsItemsSection.getHeading();
            interfaceC3048aMo12172C.mo12271u(409998950);
            if (heading != null) {
                interfaceC3048aMo12172C.mo12271u(409999719);
                if (!StringsKt.m130339n0(heading)) {
                    Modifier.Companion companion = Modifier.INSTANCE;
                    C18518c c18518c = C18518c.f60317a;
                    int i16 = C18518c.f60318b;
                    Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48183J4(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48516z4(interfaceC3048aMo12172C, i16), 5, null), str + heading);
                    interfaceC3048aMo12172C.mo12271u(442945912);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: aw2.r0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C5561t0.m25546d((InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C18465v0.m46468a(heading, new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null), C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                }
                interfaceC3048aMo12172C.mo12262r();
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            TripsItemsSection.ActionArea actionArea = tripsItemsSection.getActionArea();
            interfaceC3048aMo12172C.mo12271u(410017238);
            if (actionArea != null) {
                C56333d.m175521d(actionArea, interfaceC3048aMo12172C, 0);
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            List<TripsItemsSection.Card> listM236436b = tripsItemsSection.m236436b();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM236436b, 10));
            for (TripsItemsSection.Card card2 : listM236436b) {
                TripsPlannedItemCard tripsPlannedItemCard = card2.getTripsPlannedItemCard();
                interfaceC3048aMo12172C.mo12271u(410022528);
                if (tripsPlannedItemCard != null) {
                    C5500e3.m25347q0(tripsPlannedItemCard, null, interfaceC3048aMo12172C, 0, 2);
                }
                interfaceC3048aMo12172C.mo12262r();
                TripsUIBookedItemCard tripsUIBookedItemCard = card2.getTripsUIBookedItemCard();
                interfaceC3048aMo12172C.mo12271u(410026810);
                if (tripsUIBookedItemCard != null) {
                    C5508g1.m25387C(tripsUIBookedItemCard, interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                TripsUICanceledItemCard tripsUICanceledItemCard = card2.getTripsUICanceledItemCard();
                interfaceC3048aMo12172C.mo12271u(410031970);
                if (tripsUICanceledItemCard == null) {
                    unit = null;
                } else {
                    C5554r1.m25498o(tripsUICanceledItemCard, null, interfaceC3048aMo12172C, 0, 2);
                    unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                arrayList.add(unit);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: aw2.s0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5561t0.m25547e(tripsItemsSection, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m25546d(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m25547e(TripsItemsSection tripsItemsSection, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m25545c(tripsItemsSection, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
