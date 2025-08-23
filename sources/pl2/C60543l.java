package pl2;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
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
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import hl2.C32368f;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p307i2.C33520k;
import p307i2.C33529t;
import p497oy.LodgingEnrichedMessage;
import p587rx.DisplayPrice;
import p587rx.PriceDisplayMessage;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import rz2.C66903q;
import tz2.AbstractC74583o;
import x12.C81455a;

/* compiled from: RedesignShortPriceSummary.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001a!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0001¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\u000e\u0010\r\u001a\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\u000f\u0010\r¨\u0006\u0010"}, m122960d2 = {"", "A", "(Landroidx/compose/runtime/a;I)Z", "Lrx/ha;", "displayMessage", "Loy/n7;", "confidencePriceQualifier", "", "s", "(Lrx/ha;Loy/n7;Landroidx/compose/runtime/a;I)V", "Lrx/b8;", "displayPrice", "p", "(Lrx/b8;Landroidx/compose/runtime/a;I)V", "w", "l", "pricing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pl2.l */
/* loaded from: classes2.dex */
public final class C60543l {
    /* renamed from: A */
    public static final boolean m189084A(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1851045377);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1851045377, i14, -1, "com.eg.shareduicomponents.priceshort.isRedesignPriceBlockEnabled (RedesignShortPriceSummary.kt:36)");
        }
        boolean zM257919b = C81455a.m257919b((AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M()));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return zM257919b;
    }

    /* renamed from: l */
    public static final void m189096l(final DisplayPrice displayPrice, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final InterfaceC53449i1 interfaceC53449i1;
        List<String> listM207980a;
        String string;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2131334779);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(displayPrice) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2131334779, i15, -1, "com.eg.shareduicomponents.priceshort.InformativePrice (RedesignShortPriceSummary.kt:155)");
            }
            interfaceC3048aMo12172C.mo12271u(2081094442);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            DisplayPrice.Disclaimer disclaimer = displayPrice.getDisclaimer();
            final String strU1 = (disclaimer == null || (listM207980a = disclaimer.m207980a()) == null || (string = listM207980a.toString()) == null) ? null : StringsKt.m130354u1(string, '[', ']');
            interfaceC3048aMo12172C.mo12271u(2081098596);
            if (((Boolean) interfaceC53449i12.getValue()).booleanValue()) {
                interfaceC53449i1 = interfaceC53449i12;
                C32368f.m95822c(strU1, interfaceC53449i1, true, interfaceC3048aMo12172C, 432, 0);
            } else {
                interfaceC53449i1 = interfaceC53449i12;
            }
            interfaceC3048aMo12172C.mo12262r();
            String formatted = displayPrice.getPrice().getFormatted();
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null);
            interfaceC3048aMo12172C.mo12271u(2081109746);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(displayPrice);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: pl2.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C60543l.m189097m(displayPrice, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O2, 1, null);
            interfaceC3048aMo12172C.mo12271u(2081114837);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(strU1);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: pl2.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C60543l.m189098n(interfaceC53449i1, strU1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(formatted, new AbstractC52073a.c(null, null, C33519j.INSTANCE.m99525a(), strU1 != null ? C33520k.INSTANCE.m99541d() : C33520k.INSTANCE.m99540c(), 3, null), C3519q2.m15206a(C2258n.m8471d(modifierM241498f, false, null, null, (Function0) objMo12199O3, 7, null), "Informative Price formatted"), C33529t.INSTANCE.m99604b(), 1, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 27648, 32);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pl2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60543l.m189099o(displayPrice, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m189097m(DisplayPrice displayPrice, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibilityLabel = displayPrice.getPrice().getAccessibilityLabel();
        if (accessibilityLabel != null) {
            C77035t.m241632d0(semantics, accessibilityLabel);
        }
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m189098n(InterfaceC53449i1 interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(Boolean.valueOf(str != null));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m189099o(DisplayPrice displayPrice, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m189096l(displayPrice, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m189100p(final DisplayPrice displayPrice, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1874960393);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(displayPrice) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1874960393, i15, -1, "com.eg.shareduicomponents.priceshort.LeadPrice (RedesignShortPriceSummary.kt:103)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(182982780);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(displayPrice);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: pl2.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C60543l.m189101q(displayPrice, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(displayPrice.getPrice().getFormatted(), new AbstractC52073a.e(EnumC52076d.f208149f, EnumC52075c.f208135f, 0, null, 12, null), C3519q2.m15206a(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), "Short Lead Price"), C33529t.INSTANCE.m99604b(), 1, null, interfaceC3048aMo12172C, (AbstractC52073a.e.f208129f << 3) | 27648, 32);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pl2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60543l.m189102r(displayPrice, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m189101q(DisplayPrice displayPrice, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibilityLabel = displayPrice.getPrice().getAccessibilityLabel();
        if (accessibilityLabel != null) {
            C77035t.m241632d0(semantics, accessibilityLabel);
        }
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m189102r(DisplayPrice displayPrice, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m189100p(displayPrice, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m189103s(@NotNull final PriceDisplayMessage displayMessage, final LodgingEnrichedMessage lodgingEnrichedMessage, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(displayMessage, "displayMessage");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1467020344);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(displayMessage) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(lodgingEnrichedMessage) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1467020344, i15, -1, "com.eg.shareduicomponents.priceshort.RedesignPriceSummary (RedesignShortPriceSummary.kt:45)");
            }
            List<PriceDisplayMessage.LineItem> listM208341b = displayMessage.m208341b();
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-602085053);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: pl2.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C60543l.m189104t((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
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
            Modifier modifierM15206a = C3519q2.m15206a(companion, "Redesign Price Summary");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(1830268185);
            List<PriceDisplayMessage.LineItem> list = listM208341b;
            for (PriceDisplayMessage.LineItem lineItem : list) {
                DisplayPrice displayPrice = lineItem.getDisplayPrice();
                String role = displayPrice != null ? displayPrice.getRole() : null;
                if (role != null) {
                    int iHashCode = role.hashCode();
                    if (iHashCode != -1700468164) {
                        if (iHashCode != -173405732) {
                            if (iHashCode == 2332508 && role.equals("LEAD")) {
                                interfaceC3048aMo12172C.mo12271u(1823261608);
                                DisplayPrice displayPrice2 = lineItem.getDisplayPrice();
                                if (displayPrice2 != null) {
                                    m189100p(displayPrice2, interfaceC3048aMo12172C, 0);
                                    Unit unit = Unit.f159932a;
                                }
                                interfaceC3048aMo12172C.mo12262r();
                                Unit unit2 = Unit.f159932a;
                            }
                        } else if (role.equals("INFORMATIVE")) {
                            interfaceC3048aMo12172C.mo12271u(1823272015);
                            DisplayPrice displayPrice3 = lineItem.getDisplayPrice();
                            if (displayPrice3 != null) {
                                m189096l(displayPrice3, interfaceC3048aMo12172C, 0);
                                Unit unit3 = Unit.f159932a;
                            }
                            interfaceC3048aMo12172C.mo12262r();
                            Unit unit4 = Unit.f159932a;
                        }
                    } else if (role.equals("STRIKEOUT")) {
                        interfaceC3048aMo12172C.mo12271u(1823266701);
                        DisplayPrice displayPrice4 = lineItem.getDisplayPrice();
                        if (displayPrice4 != null) {
                            m189107w(displayPrice4, interfaceC3048aMo12172C, 0);
                            Unit unit5 = Unit.f159932a;
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        Unit unit6 = Unit.f159932a;
                    }
                }
                interfaceC3048aMo12172C.mo12271u(686981309);
                interfaceC3048aMo12172C.mo12262r();
                Unit unit7 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12271u(-1425756652);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                final LodgingEnrichedMessage lodgingEnrichedMessage2 = ((PriceDisplayMessage.LineItem) it.next()).getLodgingEnrichedMessage();
                interfaceC3048aMo12172C.mo12271u(-1425754465);
                if (lodgingEnrichedMessage2 != null) {
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    interfaceC3048aMo12172C.mo12271u(1823284454);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(lodgingEnrichedMessage2);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: pl2.k
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C60543l.m189105u(lodgingEnrichedMessage2, (InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C18465v0.m46468a(lodgingEnrichedMessage2.getValue(), new AbstractC52073a.b(null, EnumC52075c.f208134e, 0, null, 13, null), C3519q2.m15206a(C1998d1.m7352o(FocusableKt.m6657c(C77028m.m241498f(companion4, false, (Function1) objMo12199O2, 1, null), false, null, 3, null), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48469t5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), "Price Qualifier"), C33529t.INSTANCE.m99604b(), 1, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 27648, 32);
                    Unit unit8 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1425722368);
            if (lodgingEnrichedMessage != null) {
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                C60555x.m189130s(lodgingEnrichedMessage, null, null, interfaceC3048aMo12172C, 0, 6);
                Unit unit9 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            Unit unit10 = Unit.f159932a;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pl2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60543l.m189106v(displayMessage, lodgingEnrichedMessage, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m189104t(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m189105u(LodgingEnrichedMessage lodgingEnrichedMessage, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibilityLabel = lodgingEnrichedMessage.getAccessibilityLabel();
        if (accessibilityLabel != null) {
            C77035t.m241632d0(semantics, accessibilityLabel);
        }
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m189106v(PriceDisplayMessage priceDisplayMessage, LodgingEnrichedMessage lodgingEnrichedMessage, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m189103s(priceDisplayMessage, lodgingEnrichedMessage, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m189107w(final DisplayPrice displayPrice, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final InterfaceC53449i1 interfaceC53449i1;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2065940315);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(displayPrice) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2065940315, i15, -1, "com.eg.shareduicomponents.priceshort.StrikeoutPrice (RedesignShortPriceSummary.kt:123)");
            }
            interfaceC3048aMo12172C.mo12271u(1652548266);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1652549768);
            if (((Boolean) interfaceC53449i12.getValue()).booleanValue()) {
                DisplayPrice.Disclaimer disclaimer = displayPrice.getDisclaimer();
                interfaceC53449i1 = interfaceC53449i12;
                C32368f.m95822c(StringsKt.m130354u1(String.valueOf(disclaimer != null ? disclaimer.m207980a() : null), '[', ']'), interfaceC53449i1, true, interfaceC3048aMo12172C, 432, 0);
            } else {
                interfaceC53449i1 = interfaceC53449i12;
            }
            interfaceC3048aMo12172C.mo12262r();
            String formatted = displayPrice.getPrice().getFormatted();
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null);
            interfaceC3048aMo12172C.mo12271u(1652564018);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(displayPrice);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: pl2.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C60543l.m189108x(displayPrice, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O2, 1, null);
            interfaceC3048aMo12172C.mo12271u(1652569091);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: pl2.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C60543l.m189109y(interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C2258n.m8471d(modifierM241498f, false, null, null, (Function0) objMo12199O3, 7, null), "Strikeout Price formatted");
            C33520k.Companion companion2 = C33520k.INSTANCE;
            C18465v0.m46468a(formatted, new AbstractC52073a.c(null, null, C33519j.INSTANCE.m99525a(), companion2.m99539b().m99537f(companion2.m99541d()), 3, null), modifierM15206a, C33529t.INSTANCE.m99604b(), 1, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 27648, 32);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pl2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60543l.m189110z(displayPrice, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m189108x(DisplayPrice displayPrice, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibilityLabel = displayPrice.getPrice().getAccessibilityLabel();
        if (accessibilityLabel != null) {
            C77035t.m241632d0(semantics, accessibilityLabel);
        }
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m189109y(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m189110z(DisplayPrice displayPrice, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m189107w(displayPrice, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
