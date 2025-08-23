package rw2;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import au2.C5425f;
import aw2.C5500e3;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import db0.TripsUITripScheduleItemPrimer;
import fv2.C28088b;
import fv2.InterfaceC28089c;
import ge.EgdsGraphicText;
import ge.EgdsHeading;
import ge.EgdsPlainText;
import hw2.C33220i0;
import iu2.C35636x0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kb3.EnumC39133a;
import ke.Image;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C86269g1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.um0;
import md0.uq4;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pt2.C60974d;
import pt2.InterfaceC60972b;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qq1.C62928j;
import qq1.C62931l;
import qr1.C62963h;
import s72.C68042r;
import t50.TripsTruncatedText;
import t50.TripsUIButton;
import t50.TripsUISheetToolbar;
import tz2.InterfaceC74590v;
import u90.TripsUIItinerarySavedItem;
import u90.TripsUIItinerarySavedItemSecondary;
import u90.TripsUIItinerarySavedItemTrigger;
import u90.TripsUIRatingText;
import u90.TripsUIScheduleItemTrigger;
import wt2.InterfaceC80867b;
import wt2.InterfaceC80868c;
import x60.TripsUIUnsaveTrigger;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import y40.TripsPlannedItemCardAction;

/* compiled from: TripsUIItineraryCarouselSavedItemCard.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a-\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0018\u0010\n\u001a\u001f\u0010\u001c\u001a\u00020\u00062\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001e\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u001f\u0010 \"\u001a\u0010$\u001a\u0004\u0018\u00010!*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006'²\u0006\u000e\u0010&\u001a\u00020%8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lu90/l5;", "tripsUIItinerarySavedItem", "Lwt2/b;", "navigator", "Lfv2/c;", "selectPackageViewModel", "", "R", "(Lu90/l5;Lwt2/b;Lfv2/c;Landroidx/compose/runtime/a;II)V", "X", "(Lu90/l5;Landroidx/compose/runtime/a;I)V", "Lu90/v5;", "trigger", "Landroidx/compose/ui/Modifier;", "modifier", "z", "(Lu90/v5;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Lu90/p6;", "B", "(Landroidx/compose/ui/Modifier;Lu90/p6;Landroidx/compose/runtime/a;I)V", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "f0", "(Lke/c2;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "c0", "", "Lu90/l5$d;", "secondaries", "I", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "card", "i0", "(Lu90/l5;Landroidx/compose/runtime/a;I)Lfv2/c;", "Lpt2/b;", "j0", "(Lu90/l5;)Lpt2/b;", "tripsSavedCardAction", "", "showSelectDateTimeDialog", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rw2.h0 */
/* loaded from: classes2.dex */
public final class C66161h0 {

    /* compiled from: TripsUIItineraryCarouselSavedItemCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rw2.h0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUIItinerarySavedItem f265645d;

        public a(TripsUIItinerarySavedItem tripsUIItinerarySavedItem) {
            this.f265645d = tripsUIItinerarySavedItem;
        }

        /* renamed from: a */
        public final void m207516a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(604168019, i14, -1, "com.eg.shareduicomponents.trips.tripItinerary.savedItemSection.TripsUIItineraryCarouselSavedItemCard.<anonymous> (TripsUIItineraryCarouselSavedItemCard.kt:121)");
            }
            C66161h0.m207477X(this.f265645d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m207516a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m207454A(TripsUIItinerarySavedItemTrigger tripsUIItinerarySavedItemTrigger, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m207515z(tripsUIItinerarySavedItemTrigger, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m207455B(final Modifier modifier, final TripsUIScheduleItemTrigger tripsUIScheduleItemTrigger, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Icon icon;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1503955655);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tripsUIScheduleItemTrigger) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1503955655, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.savedItemSection.ScheduleItemTrigger (TripsUIItineraryCarouselSavedItemCard.kt:214)");
            }
            interfaceC3048aMo12172C.mo12271u(667499653);
            C20475j c20475j = new C20475j();
            int i16 = C20475j.f70343e;
            c20475j.m59707d(interfaceC3048aMo12172C, i16);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(667501717);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            AbstractC82441k.Secondary secondary = new AbstractC82441k.Secondary(EnumC82438h.f340252f);
            TripsUIButton.Icon icon2 = tripsUIScheduleItemTrigger.getButton().getTripsUIButton().getIcon();
            String token = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getToken();
            interfaceC3048aMo12172C.mo12271u(667511361);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(secondary, new AbstractC82436f.IconOnly(numM195972m != null ? numM195972m.intValue() : C18515R.drawable.icon__add, null, 2, null), null, false, false, false, null, 124, null);
            interfaceC3048aMo12172C.mo12271u(667515626);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: rw2.f0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C66161h0.m207458E(interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function0 function0 = (Function0) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(667519205);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsUIScheduleItemTrigger);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: rw2.g0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C66161h0.m207459F(tripsUIScheduleItemTrigger, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifier, false, (Function1) objMo12199O3, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            EGDSButtonKt.m45617f(eGDSButtonAttributes, function0, C3519q2.m15206a(C1998d1.m7352o(modifierM241498f, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i17), c18518c.m48112A5(interfaceC3048aMo12172C, i17), 0.0f, 9, null), "ItinerarySavedItemTrigger_Schedule"), null, interfaceC3048aMo12172C, 48, 8);
            if (m207456C(interfaceC53449i1)) {
                TripsUISheetToolbar tripsUISheetToolbar = tripsUIScheduleItemTrigger.getSheet().getTripsUIScheduleItemSheet().getToolbar().getTripsUISheetToolbar();
                TripsUITripScheduleItemPrimer tripsUITripScheduleItemPrimer = tripsUIScheduleItemTrigger.getSheet().getTripsUIScheduleItemSheet().getPrimer().getTripsUITripScheduleItemPrimer();
                interfaceC3048aMo12172C.mo12271u(667542967);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: rw2.j
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C66161h0.m207460G(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                C86269g1.m270778r(tripsUISheetToolbar, null, tripsUITripScheduleItemPrimer, c20475j, (Function0) objMo12199O4, interfaceC3048aMo12172C, (i16 << 9) | 24624);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rw2.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C66161h0.m207461H(modifier, tripsUIScheduleItemTrigger, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final boolean m207456C(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: D */
    public static final void m207457D(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: E */
    public static final Unit m207458E(InterfaceC53449i1 interfaceC53449i1) {
        m207457D(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m207459F(TripsUIScheduleItemTrigger tripsUIScheduleItemTrigger, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        String accessibility = tripsUIScheduleItemTrigger.getButton().getTripsUIButton().getAccessibility();
        if (accessibility != null) {
            C77035t.m241632d0(semantics, accessibility);
        }
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m207460G(InterfaceC53449i1 interfaceC53449i1) {
        m207457D(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m207461H(Modifier modifier, TripsUIScheduleItemTrigger tripsUIScheduleItemTrigger, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m207455B(modifier, tripsUIScheduleItemTrigger, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m207462I(final List<TripsUIItinerarySavedItem.Secondary> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ArrayList arrayList;
        Iterator it;
        int i16;
        boolean z14;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1777245616);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1777245616, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.savedItemSection.Secondaries (TripsUIItineraryCarouselSavedItemCard.kt:314)");
            }
            if (list != null) {
                List<TripsUIItinerarySavedItem.Secondary> list2 = list;
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
                Iterator it4 = list2.iterator();
                while (it4.hasNext()) {
                    TripsUIItinerarySavedItemSecondary tripsUIItinerarySavedItemSecondary = ((TripsUIItinerarySavedItem.Secondary) it4.next()).getTripsUIItinerarySavedItemSecondary();
                    final Image image = tripsUIItinerarySavedItemSecondary.getImage();
                    interfaceC3048aMo12172C.mo12271u(-668814963);
                    if (image == null) {
                        it = it4;
                        arrayList = arrayList2;
                        i16 = 0;
                    } else {
                        AbstractC62206h.Remote remote = new AbstractC62206h.Remote(image.m120543g(), false, null, false, 12, null);
                        EnumC62201c enumC62201c = EnumC62201c.f247586d;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM15206a = C3519q2.m15206a(companion, "logo");
                        interfaceC3048aMo12172C.mo12271u(-62388341);
                        boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(image);
                        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function1() { // from class: rw2.l
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C66161h0.m207463J(image, (InterfaceC77038w) obj);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        Modifier modifierM241497e = C77028m.m241497e(modifierM15206a, true, (Function1) objMo12199O);
                        EnumC62199a enumC62199a = EnumC62199a.f247576m;
                        C18518c c18518c = C18518c.f60317a;
                        int i17 = C18518c.f60318b;
                        InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                        arrayList = arrayList2;
                        it = it4;
                        C18399a0.m45666b(remote, modifierM241497e, null, new AbstractC62205g.SizeValue(c18518c.m48191K4(interfaceC3048aMo12172C, i17), c18518c.m48295X4(interfaceC3048aMo12172C, i17), null), enumC62199a, null, enumC62201c, 0, false, null, null, null, null, interfaceC3048a2, 1597440, 0, 8100);
                        interfaceC3048aMo12172C = interfaceC3048a2;
                        i16 = 0;
                        C2049t1.m7612a(C2043r1.m7587v(companion, c18518c.m48517z5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
                        Unit unit = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    EgdsGraphicText egdsGraphicText = tripsUIItinerarySavedItemSecondary.getEgdsGraphicText();
                    interfaceC3048aMo12172C.mo12271u(-668789012);
                    if (egdsGraphicText == null) {
                        z14 = true;
                    } else {
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        interfaceC3048aMo12172C.mo12271u(-62369705);
                        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                        if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new Function1() { // from class: rw2.m
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C66161h0.m207464K((InterfaceC77038w) obj);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        z14 = true;
                        InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
                        C62928j.m195884k(C3519q2.m15206a(C77028m.m241497e(companion2, true, (Function1) objMo12199O2), "SavedCardGraphicSecondary"), 0.0f, egdsGraphicText, null, null, interfaceC3048a3, 0, 26);
                        interfaceC3048aMo12172C = interfaceC3048a3;
                        Unit unit2 = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    EgdsPlainText egdsPlainText = tripsUIItinerarySavedItemSecondary.getEgdsPlainText();
                    interfaceC3048aMo12172C.mo12271u(-668779000);
                    if (egdsPlainText != null) {
                        Modifier.Companion companion3 = Modifier.INSTANCE;
                        interfaceC3048aMo12172C.mo12271u(-62359945);
                        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                        if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O3 = new Function1() { // from class: rw2.n
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C66161h0.m207465L((InterfaceC77038w) obj);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C18465v0.m46468a(egdsPlainText.getText(), new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(C77028m.m241497e(companion3, z14, (Function1) objMo12199O3), "SavedCardPlainSecondary"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                        Unit unit3 = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    final TripsUIRatingText tripsUIRatingText = tripsUIItinerarySavedItemSecondary.getTripsUIRatingText();
                    interfaceC3048aMo12172C.mo12271u(-668767061);
                    if (tripsUIRatingText != null) {
                        C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48469t5(interfaceC3048aMo12172C, C18518c.f60318b));
                        Modifier.Companion companion4 = Modifier.INSTANCE;
                        interfaceC3048aMo12172C.mo12271u(-62346682);
                        boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(tripsUIRatingText);
                        Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12268t || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O4 = new Function1() { // from class: rw2.o
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C66161h0.m207466M(tripsUIRatingText, (InterfaceC77038w) obj);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        Modifier modifierM241497e2 = C77028m.m241497e(companion4, z14, (Function1) objMo12199O4);
                        InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, i16);
                        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, i16);
                        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241497e2);
                        InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
                        Function0<InterfaceC3377c> function0M14357a = companion5.m14357a();
                        if (interfaceC3048aMo12172C.mo12178E() == null) {
                            C53447i.m167447c();
                        }
                        interfaceC3048aMo12172C.mo12250n();
                        if (interfaceC3048aMo12172C.getInserting()) {
                            interfaceC3048aMo12172C.mo12213V(function0M14357a);
                        } else {
                            interfaceC3048aMo12172C.mo12241j();
                        }
                        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
                        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion5.m14361e());
                        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion5.m14363g());
                        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion5.m14358b();
                        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                        }
                        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion5.m14362f());
                        C2038p1 c2038p1 = C2038p1.f10238a;
                        interfaceC3048aMo12172C.mo12271u(-1589004163);
                        Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                        InterfaceC3048a.Companion companion6 = InterfaceC3048a.INSTANCE;
                        if (objMo12199O5 == companion6.m12453a()) {
                            objMo12199O5 = new Function1() { // from class: rw2.p
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C66161h0.m207467N((InterfaceC77038w) obj);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C18465v0.m46468a(tripsUIRatingText.getPrimary(), new AbstractC52073a.c(EnumC52076d.f208150g, null, 0, null, 14, null), C3519q2.m15206a(C77028m.m241497e(companion4, z14, (Function1) objMo12199O5), "SavedCardRatingPrimary"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                        interfaceC3048aMo12172C.mo12271u(-1588989699);
                        Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                        if (objMo12199O6 == companion6.m12453a()) {
                            objMo12199O6 = new Function1() { // from class: rw2.q
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C66161h0.m207468O((InterfaceC77038w) obj);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C18465v0.m46468a(tripsUIRatingText.getSecondary(), new AbstractC52073a.b(null, null, 0, null, 15, null), C3519q2.m15206a(C77028m.m241497e(companion4, z14, (Function1) objMo12199O6), "SavedCardRatingSecondary"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
                        interfaceC3048aMo12172C.mo12244l();
                        Unit unit4 = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    TripsTruncatedText tripsTruncatedText = tripsUIItinerarySavedItemSecondary.getTripsTruncatedText();
                    interfaceC3048aMo12172C.mo12271u(-668727103);
                    if (tripsTruncatedText != null) {
                        Modifier modifierM15206a2 = C3519q2.m15206a(Modifier.INSTANCE, "SavedCardTruncatedTextSecondary");
                        interfaceC3048aMo12172C.mo12271u(-62305513);
                        Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
                        if (objMo12199O7 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O7 = new Function1() { // from class: rw2.r
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C66161h0.m207469P((InterfaceC77038w) obj);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O7);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C5425f.m25145k(C77028m.m241497e(modifierM15206a2, z14, (Function1) objMo12199O7), tripsTruncatedText, 1, interfaceC3048aMo12172C, 384, 0);
                        Unit unit5 = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C2049t1.m7612a(C2043r1.m7587v(Modifier.INSTANCE, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, i16);
                    ArrayList arrayList3 = arrayList;
                    arrayList3.add(Unit.f159932a);
                    arrayList2 = arrayList3;
                    it4 = it;
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rw2.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C66161h0.m207470Q(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m207463J(Image image, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, image.m120541e());
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m207464K(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m207465L(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m207466M(TripsUIRatingText tripsUIRatingText, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = tripsUIRatingText.getAccessibility();
        if (accessibility == null) {
            accessibility = tripsUIRatingText.getPrimary();
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m207467N(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m207468O(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m207469P(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m207470Q(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m207462I(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0175  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* renamed from: R */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m207471R(@org.jetbrains.annotations.NotNull final u90.TripsUIItinerarySavedItem r28, wt2.InterfaceC80867b r29, fv2.InterfaceC28089c r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rw2.C66161h0.m207471R(u90.l5, wt2.b, fv2.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: S */
    public static final Unit m207472S(TripsUIItinerarySavedItem tripsUIItinerarySavedItem, InterfaceC74590v interfaceC74590v, InterfaceC80867b interfaceC80867b, InterfaceC28089c interfaceC28089c) {
        InterfaceC60972b interfaceC60972bM207499j0 = m207499j0(tripsUIItinerarySavedItem);
        if (interfaceC60972bM207499j0 != null) {
            if (interfaceC60972bM207499j0 instanceof InterfaceC60972b.Link) {
                InterfaceC60972b.Link link = (InterfaceC60972b.Link) interfaceC60972bM207499j0;
                C68042r.m213549l(interfaceC74590v, link.getAnalytics());
                interfaceC80867b.navigate(new InterfaceC80868c.e(C35636x0.m106411g0(link), link.getTarget() == uq4.f202406g, false, false, false, 28, null));
            } else {
                if (!(interfaceC60972bM207499j0 instanceof InterfaceC60972b.TripsViewPackage)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (interfaceC28089c != null) {
                    interfaceC28089c.execute();
                }
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final Unit m207473T(TripsUIItinerarySavedItem tripsUIItinerarySavedItem, InterfaceC80867b interfaceC80867b, InterfaceC28089c interfaceC28089c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m207471R(tripsUIItinerarySavedItem, interfaceC80867b, interfaceC28089c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m207474U() {
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m207475V(InterfaceC28089c interfaceC28089c) {
        interfaceC28089c.resetState();
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m207476W(TripsUIItinerarySavedItem tripsUIItinerarySavedItem, InterfaceC77038w semantics) {
        String accessibility;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        InterfaceC60972b interfaceC60972bM207499j0 = m207499j0(tripsUIItinerarySavedItem);
        if (interfaceC60972bM207499j0 != null && (accessibility = interfaceC60972bM207499j0.getAccessibility()) != null) {
            C77035t.m241632d0(semantics, accessibility);
        }
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final void m207477X(final TripsUIItinerarySavedItem tripsUIItinerarySavedItem, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1354535453);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIItinerarySavedItem) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1354535453, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.savedItemSection.TripsUIItineraryCarouselSavedItemCardContent (TripsUIItineraryCarouselSavedItemCard.kt:149)");
            }
            TripsUIItinerarySavedItem.Image image = tripsUIItinerarySavedItem.getImage();
            final Image image2 = image != null ? image.getImage() : null;
            TripsUIItinerarySavedItem.Trigger trigger = tripsUIItinerarySavedItem.getTrigger();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion2.m12804g(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-1376909107);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion4.m12453a()) {
                objMo12199O = new Function1() { // from class: rw2.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C66161h0.m207478Y((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048aMo12172C.mo12271u(2098407709);
            if (image2 != null) {
                Modifier modifierM7573h2 = C2043r1.m7573h(C2043r1.m7574i(companion, C18518c.f60317a.m48135D4(interfaceC3048aMo12172C, C18518c.f60318b)), 0.0f, 1, null);
                interfaceC3048aMo12172C.mo12271u(-1815421794);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(image2);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion4.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: rw2.t
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C66161h0.m207479Z(image2, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                m207491f0(image2, C3519q2.m15206a(C77028m.m241497e(modifierM7573h2, true, (Function1) objMo12199O2), "SavedCardContentImage"), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            TripsUIItinerarySavedItemTrigger tripsUIItinerarySavedItemTrigger = trigger.getTripsUIItinerarySavedItemTrigger();
            Modifier modifierMo7508d = c2024l.mo7508d(companion, companion2.m12811n());
            interfaceC3048aMo12172C.mo12271u(2098431892);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion4.m12453a()) {
                objMo12199O3 = new Function1() { // from class: rw2.z
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C66161h0.m207481a0((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            m207515z(tripsUIItinerarySavedItemTrigger, C77028m.m241497e(modifierMo7508d, true, (Function1) objMo12199O3), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            m207485c0(tripsUIItinerarySavedItem, interfaceC3048aMo12172C, i15 & 14);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rw2.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C66161h0.m207483b0(tripsUIItinerarySavedItem, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Y */
    public static final Unit m207478Y(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final Unit m207479Z(Image image, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, image.m120541e());
        C77035t.m241600E0(semantics, 2.0f);
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m207481a0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 1.0f);
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m207483b0(TripsUIItinerarySavedItem tripsUIItinerarySavedItem, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m207477X(tripsUIItinerarySavedItem, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final void m207485c0(final TripsUIItinerarySavedItem tripsUIItinerarySavedItem, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1941438870);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIItinerarySavedItem) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1941438870, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.savedItemSection.TripsUIItineraryCarouselSavedItemCardContentText (TripsUIItineraryCarouselSavedItemCard.kt:274)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "SavedCardContentText");
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(modifierM15206a, c18518c.m48112A5(interfaceC3048aMo12172C, i16));
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            EgdsHeading egdsHeading = new EgdsHeading(tripsUIItinerarySavedItem.getPrimary(), um0.f202306m);
            EnumC39133a enumC39133a = EnumC39133a.f151750h;
            Modifier modifierM15206a2 = C3519q2.m15206a(companion, "SavedCardContentTextHeading");
            interfaceC3048aMo12172C.mo12271u(-1039999651);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsUIItinerarySavedItem);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: rw2.d0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C66161h0.m207487d0(tripsUIItinerarySavedItem, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C62931l.m195906b(C77028m.m241497e(modifierM15206a2, true, (Function1) objMo12199O), egdsHeading, enumC39133a, null, 0, interfaceC3048aMo12172C, 384, 24);
            C2049t1.m7612a(C2043r1.m7587v(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            m207462I(tripsUIItinerarySavedItem.m235700f(), interfaceC3048aMo12172C, 0);
            C2049t1.m7612a(C2043r1.m7587v(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            TripsUIItinerarySavedItem.PricePrimer pricePrimer = tripsUIItinerarySavedItem.getPricePrimer();
            interfaceC3048aMo12172C.mo12271u(-1039988630);
            if (pricePrimer != null) {
                InterfaceC3070c.b bVarM12807j = companion2.m12807j();
                Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), bVarM12807j, interfaceC3048aMo12172C, 48);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
                Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                C5500e3.m25343o0(pricePrimer.getTripItemPricePrimer(), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12244l();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rw2.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C66161h0.m207489e0(tripsUIItinerarySavedItem, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d0 */
    public static final Unit m207487d0(TripsUIItinerarySavedItem tripsUIItinerarySavedItem, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, tripsUIItinerarySavedItem.getPrimary());
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final Unit m207489e0(TripsUIItinerarySavedItem tripsUIItinerarySavedItem, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m207485c0(tripsUIItinerarySavedItem, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final void m207491f0(final Image image, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1285040406);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12203Q(image) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1285040406, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.savedItemSection.TripsUIItineraryCarouselSavedItemCardImage (TripsUIItineraryCarouselSavedItemCard.kt:258)");
            }
            C18399a0.m45666b(new AbstractC62206h.Remote(image.m120543g(), true, null, false, 12, null), modifier, image.m120541e(), null, EnumC62199a.f247576m, null, EnumC62201c.f247587e, 0, false, null, null, null, null, interfaceC3048aMo12172C, (i15 & 112) | 1597440, 0, 8104);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rw2.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C66161h0.m207493g0(image, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g0 */
    public static final Unit m207493g0(Image image, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m207491f0(image, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final InterfaceC28089c m207497i0(TripsUIItinerarySavedItem tripsUIItinerarySavedItem, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048a2;
        interfaceC3048a.mo12271u(-1993970708);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1993970708, i14, -1, "com.eg.shareduicomponents.trips.tripItinerary.savedItemSection.getSelectPackageViewModel (TripsUIItineraryCarouselSavedItemCard.kt:403)");
        }
        InterfaceC60972b interfaceC60972bM207499j0 = m207499j0(tripsUIItinerarySavedItem);
        InterfaceC28089c interfaceC28089cM83631d = null;
        InterfaceC60972b.TripsViewPackage tripsViewPackage = interfaceC60972bM207499j0 instanceof InterfaceC60972b.TripsViewPackage ? (InterfaceC60972b.TripsViewPackage) interfaceC60972bM207499j0 : null;
        if (tripsViewPackage == null) {
            interfaceC3048a2 = interfaceC3048a;
        } else {
            interfaceC3048a2 = interfaceC3048a;
            interfaceC28089cM83631d = C28088b.m83631d(tripsViewPackage.getPrimer(), null, null, null, interfaceC3048a2, 0, 14);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a2.mo12262r();
        return interfaceC28089cM83631d;
    }

    /* renamed from: j0 */
    public static final InterfaceC60972b m207499j0(TripsUIItinerarySavedItem tripsUIItinerarySavedItem) {
        TripsPlannedItemCardAction tripsPlannedItemCardAction = tripsUIItinerarySavedItem.getCardAction().getTripsPlannedItemCardAction();
        return C60974d.m190422a(tripsPlannedItemCardAction.getUiLinkAction(), tripsPlannedItemCardAction.getTripsViewPackageAction());
    }

    /* renamed from: z */
    public static final void m207515z(final TripsUIItinerarySavedItemTrigger tripsUIItinerarySavedItemTrigger, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1897085667);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIItinerarySavedItemTrigger) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1897085667, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.savedItemSection.ItinerarySavedItemTrigger (TripsUIItineraryCarouselSavedItemCard.kt:194)");
            }
            TripsUIUnsaveTrigger tripsUIUnsaveTrigger = tripsUIItinerarySavedItemTrigger.getTripsUIUnsaveTrigger();
            interfaceC3048aMo12172C.mo12271u(427639720);
            if (tripsUIUnsaveTrigger != null) {
                C33220i0.m98373m(tripsUIUnsaveTrigger, C3519q2.m15206a(modifier, "ItinerarySavedItemTrigger_Unsave"), null, null, interfaceC3048aMo12172C, 0, 12);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            TripsUIScheduleItemTrigger tripsUIScheduleItemTrigger = tripsUIItinerarySavedItemTrigger.getTripsUIScheduleItemTrigger();
            if (tripsUIScheduleItemTrigger != null) {
                m207455B(modifier, tripsUIScheduleItemTrigger, interfaceC3048aMo12172C, (i15 >> 3) & 14);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rw2.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C66161h0.m207454A(tripsUIItinerarySavedItemTrigger, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
