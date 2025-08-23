package cl2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.material.C2809s0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18515R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ni2.C55186f;
import ni2.C55212s;
import ni2.LodgingEnrichedMessageData;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingEnrichedMessage;
import p607t1.C71327f;
import sy.Offer;
import sy.PriceSummary;
import sy.PriceSummaryLineItem;

/* compiled from: PriceBreakdownSummary.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lsy/ca$q;", "priceBreakDownSummary", "", "d", "(Lsy/ca$q;Landroidx/compose/runtime/a;I)V", "Lsy/pd$g;", "section", "h", "(Lsy/pd$g;Landroidx/compose/runtime/a;I)V", "Lsy/pd$e;", "item", PhoneLaunchActivity.TAG, "(Lsy/pd$e;Landroidx/compose/runtime/a;I)V", "pricing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cl2.d */
/* loaded from: classes2.dex */
public final class C8376d {
    /* renamed from: d */
    public static final void m34253d(final Offer.PriceBreakDownSummary priceBreakDownSummary, InterfaceC3048a interfaceC3048a, final int i14) {
        PriceSummary priceSummary;
        PriceSummary priceSummary2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-18467988);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(priceBreakDownSummary) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-18467988, i15, -1, "com.eg.shareduicomponents.pricebreakdown.PriceBreakDownSummary (PriceBreakdownSummary.kt:21)");
            }
            Modifier modifierM7349l = C1998d1.m7349l(Modifier.INSTANCE, C71327f.m223050a(C18515R.dimen.dialog__full_screen__spacing_inner_horiz, interfaceC3048aMo12172C, 0), C71327f.m223050a(C18515R.dimen.dialog__full_screen__spacing_inner_vert, interfaceC3048aMo12172C, 0));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C71327f.m223050a(C18515R.dimen.spacing__four, interfaceC3048aMo12172C, 0)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7349l);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            List<PriceSummary.Disclaimer> listM221453a = null;
            List<PriceSummary.Section> listM221457e = (priceBreakDownSummary == null || (priceSummary2 = priceBreakDownSummary.getPriceSummary()) == null) ? null : priceSummary2.m221457e();
            interfaceC3048aMo12172C.mo12271u(-1855623607);
            if (listM221457e != null) {
                List<PriceSummary.Section> list = listM221457e;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                int i16 = 0;
                for (Object obj : list) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        C41063f.m123537x();
                    }
                    m34257h((PriceSummary.Section) obj, interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12271u(-1855620734);
                    if (i16 < priceBreakDownSummary.getPriceSummary().m221457e().size() - 1) {
                        C2809s0.m11172a(null, 0L, 0.0f, 0.0f, interfaceC3048aMo12172C, 0, 15);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    arrayList.add(Unit.f159932a);
                    i16 = i17;
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            if (priceBreakDownSummary != null && (priceSummary = priceBreakDownSummary.getPriceSummary()) != null) {
                listM221453a = priceSummary.m221453a();
            }
            interfaceC3048aMo12172C.mo12271u(-1855615097);
            if (listM221453a != null) {
                List<PriceSummary.Disclaimer> list2 = listM221453a;
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                    C55212s.m171806o(C55186f.m171760d(((PriceSummary.Disclaimer) it.next()).getLodgingEnrichedMessage(), null, null, 0, null, 15, null), null, null, 0.0f, null, false, interfaceC3048a2, LodgingEnrichedMessageData.f218456h, 62);
                    interfaceC3048aMo12172C = interfaceC3048a2;
                    arrayList2.add(Unit.f159932a);
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cl2.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C8376d.m34254e(priceBreakDownSummary, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m34254e(Offer.PriceBreakDownSummary priceBreakDownSummary, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m34253d(priceBreakDownSummary, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m34255f(@NotNull final PriceSummary.Item item, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(item, "item");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1778394202);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(item) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1778394202, i15, -1, "com.eg.shareduicomponents.pricebreakdown.PriceBreakDownSummaryLineItem (PriceBreakdownSummary.kt:60)");
            }
            PriceSummaryLineItem priceSummaryLineItem = item.getPriceSummaryLineItem();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(C2038p1.f10238a, companion, 1.0f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7538e);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(859186204);
            C55212s.m171806o(C55186f.m171760d(priceSummaryLineItem.getName().getPrimaryMessage().getLodgingEnrichedMessage(), null, null, 0, null, 15, null), null, null, 0.0f, null, false, interfaceC3048aMo12172C, LodgingEnrichedMessageData.f218456h, 62);
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12262r();
            List<PriceSummaryLineItem.SecondaryMessage> listM219192d = priceSummaryLineItem.getName().m219192d();
            interfaceC3048aMo12172C.mo12271u(859191900);
            if (listM219192d != null) {
                List<PriceSummaryLineItem.SecondaryMessage> list = listM219192d;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    C55212s.m171806o(C55186f.m171760d(((PriceSummaryLineItem.SecondaryMessage) it.next()).getLodgingEnrichedMessage(), null, null, 0, null, 15, null), null, null, 0.0f, null, false, interfaceC3048aMo12172C, LodgingEnrichedMessageData.f218456h, 62);
                    arrayList.add(Unit.f159932a);
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            Modifier.Companion companion4 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, companion4);
            InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a3 = companion5.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a3);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion5.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion5.m14362f());
            C2044s c2044s2 = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(859198620);
            C55212s.m171806o(C55186f.m171760d(priceSummaryLineItem.getValue().getPrimaryMessage().getLodgingEnrichedMessage(), null, null, 0, null, 15, null), null, null, 0.0f, null, false, interfaceC3048aMo12172C, LodgingEnrichedMessageData.f218456h, 62);
            Unit unit2 = Unit.f159932a;
            interfaceC3048aMo12172C.mo12262r();
            List<PriceSummaryLineItem.SecondaryMessage1> listM219204d = priceSummaryLineItem.getValue().m219204d();
            interfaceC3048aMo12172C.mo12271u(859204348);
            if (listM219204d != null) {
                List<PriceSummaryLineItem.SecondaryMessage1> list2 = listM219204d;
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
                Iterator<T> it4 = list2.iterator();
                while (it4.hasNext()) {
                    C55212s.m171806o(C55186f.m171760d(((PriceSummaryLineItem.SecondaryMessage1) it4.next()).getLodgingEnrichedMessage(), null, null, 0, null, 15, null), null, null, 0.0f, null, false, interfaceC3048aMo12172C, LodgingEnrichedMessageData.f218456h, 62);
                    arrayList2.add(Unit.f159932a);
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            Unit unit3 = Unit.f159932a;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cl2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C8376d.m34256g(item, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m34256g(PriceSummary.Item item, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m34255f(item, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m34257h(@NotNull final PriceSummary.Section section, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(section, "section");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-541608632);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(section) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-541608632, i15, -1, "com.eg.shareduicomponents.pricebreakdown.PriceBreakDownSummarySection (PriceBreakdownSummary.kt:42)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C71327f.m223050a(C18515R.dimen.spacing__four, interfaceC3048aMo12172C, 0));
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            PriceSummary.SectionHeading sectionHeading = section.getSectionHeading();
            LodgingEnrichedMessage lodgingEnrichedMessage = sectionHeading != null ? sectionHeading.getLodgingEnrichedMessage() : null;
            interfaceC3048aMo12172C.mo12271u(465692549);
            if (lodgingEnrichedMessage != null) {
                C55212s.m171806o(C55186f.m171760d(lodgingEnrichedMessage, null, null, 0, null, 15, null), null, null, 0.0f, null, false, interfaceC3048aMo12172C, LodgingEnrichedMessageData.f218456h, 62);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(465696112);
            List<PriceSummary.Item> listM221472c = section.m221472c();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM221472c, 10));
            Iterator<T> it = listM221472c.iterator();
            while (it.hasNext()) {
                m34255f((PriceSummary.Item) it.next(), interfaceC3048aMo12172C, 0);
                arrayList.add(Unit.f159932a);
            }
            interfaceC3048aMo12172C.mo12262r();
            PriceSummary.SectionFooter sectionFooter = section.getSectionFooter();
            List<PriceSummary.FooterMessage> listM221475a = sectionFooter != null ? sectionFooter.m221475a() : null;
            interfaceC3048aMo12172C.mo12271u(465699868);
            if (listM221475a != null) {
                List<PriceSummary.FooterMessage> list = listM221475a;
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it4 = list.iterator();
                while (it4.hasNext()) {
                    C55212s.m171806o(C55186f.m171760d(((PriceSummary.FooterMessage) it4.next()).getLodgingEnrichedMessage(), null, null, 0, null, 15, null), null, null, 0.0f, null, false, interfaceC3048aMo12172C, LodgingEnrichedMessageData.f218456h, 62);
                    arrayList2.add(Unit.f159932a);
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cl2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C8376d.m34258i(section, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m34258i(PriceSummary.Section section, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m34257h(section, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
