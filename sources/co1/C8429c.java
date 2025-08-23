package co1;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import fi.CreditCardBookingBreakdown;
import fi.CreditCardBookingBreakdownLineItem;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qq1.C62919e0;

/* compiled from: BookingBreakdown.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lfi/a;", "bookingBreakdown", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lfi/a;Landroidx/compose/runtime/a;II)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: co1.c */
/* loaded from: classes18.dex */
public final class C8429c {
    /* renamed from: c */
    public static final void m34357c(Modifier modifier, final CreditCardBookingBreakdown creditCardBookingBreakdown, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2127912391);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(creditCardBookingBreakdown) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2127912391, i16, -1, "com.eg.shareduicomponents.checkout.okcc.composables.common.BookingBreakdown (BookingBreakdown.kt:25)");
            }
            if (creditCardBookingBreakdown != null) {
                int i18 = 1;
                Modifier modifierM6657c = FocusableKt.m6657c(modifier3, true, null, 2, null);
                interfaceC3048aMo12172C.mo12271u(2122980699);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(creditCardBookingBreakdown);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: co1.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C8429c.m34358d(creditCardBookingBreakdown, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241495c = C77028m.m241495c(modifierM6657c, (Function1) objMo12199O);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241495c);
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
                interfaceC3048aMo12172C.mo12271u(247343869);
                for (CreditCardBookingBreakdown.BookingBreakdownLineItem bookingBreakdownLineItem : creditCardBookingBreakdown.m81174b()) {
                    interfaceC3048aMo12172C.mo12271u(247344661);
                    CreditCardBookingBreakdownLineItem creditCardBookingBreakdownLineItem = bookingBreakdownLineItem.getCreditCardBookingBreakdownLineItem();
                    Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, i18, null), "cardBookingBreakdownRow");
                    InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7424e(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 6);
                    int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                    InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
                    InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion2.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
                    if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                        interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                        interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
                    C2038p1 c2038p1 = C2038p1.f10238a;
                    String text = creditCardBookingBreakdownLineItem.getTitle().getEgdsStylizedText().getText();
                    AbstractC52073a abstractC52073aM195863j = C62919e0.m195863j(creditCardBookingBreakdownLineItem.getTitle().getEgdsStylizedText(), null, 0, 3, null);
                    int i19 = AbstractC52073a.f208120e;
                    C18465v0.m46468a(text, abstractC52073aM195863j, null, 0, 0, null, interfaceC3048aMo12172C, i19 << 3, 60);
                    C18465v0.m46468a(creditCardBookingBreakdownLineItem.getValue().getEgdsStylizedText().getText(), C62919e0.m195863j(creditCardBookingBreakdownLineItem.getValue().getEgdsStylizedText(), null, 0, 3, null), null, 0, 0, null, interfaceC3048aMo12172C, i19 << 3, 60);
                    interfaceC3048aMo12172C.mo12244l();
                    Unit unit = Unit.f159932a;
                    interfaceC3048aMo12172C.mo12262r();
                    i18 = 1;
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier.Companion companion3 = Modifier.INSTANCE;
                C18452r.m46347a(C1998d1.m7350m(C2043r1.m7573h(companion3, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12271u(247374251);
                CreditCardBookingBreakdownLineItem creditCardBookingBreakdownLineItem2 = creditCardBookingBreakdown.getTotal().getCreditCardBookingBreakdownLineItem();
                Modifier modifierM15206a2 = C3519q2.m15206a(C2043r1.m7573h(companion3, 0.0f, 1, null), "cardBookingBreakdownTotal");
                InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(C2008g.f10113a.m7424e(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 6);
                int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a2);
                InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a3 = companion4.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b2, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion4.m14358b();
                if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                    interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                    interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                }
                C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion4.m14362f());
                C2038p1 c2038p12 = C2038p1.f10238a;
                String text2 = creditCardBookingBreakdownLineItem2.getTitle().getEgdsStylizedText().getText();
                AbstractC52073a abstractC52073aM195863j2 = C62919e0.m195863j(creditCardBookingBreakdownLineItem2.getTitle().getEgdsStylizedText(), null, 0, 3, null);
                int i24 = AbstractC52073a.f208120e;
                C18465v0.m46468a(text2, abstractC52073aM195863j2, null, 0, 0, null, interfaceC3048aMo12172C, i24 << 3, 60);
                C18465v0.m46468a(creditCardBookingBreakdownLineItem2.getValue().getEgdsStylizedText().getText(), C62919e0.m195863j(creditCardBookingBreakdownLineItem2.getValue().getEgdsStylizedText(), null, 0, 3, null), null, 0, 0, null, interfaceC3048aMo12172C, i24 << 3, 60);
                interfaceC3048aMo12172C.mo12244l();
                Unit unit2 = Unit.f159932a;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: co1.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C8429c.m34359e(modifier3, creditCardBookingBreakdown, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m34358d(CreditCardBookingBreakdown creditCardBookingBreakdown, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, creditCardBookingBreakdown.getAccessibility());
        C77035t.m241666u0(clearAndSetSemantics, "cardBookingBreakdown");
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m34359e(Modifier modifier, CreditCardBookingBreakdown creditCardBookingBreakdown, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m34357c(modifier, creditCardBookingBreakdown, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
