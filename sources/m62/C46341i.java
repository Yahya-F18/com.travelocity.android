package m62;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import f32.C26330e;
import ge.EgdsLoyaltyBadge;
import iq1.C35322c;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p415lq.PriceMatchPromiseHeadingSection;
import p415lq.UIGraphicFragment;

/* compiled from: ToggleableCardHeadingSection.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Llq/jh;", "data", "", "b", "(Landroidx/compose/ui/Modifier;Llq/jh;Landroidx/compose/runtime/a;II)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m62.i */
/* loaded from: classes19.dex */
public final class C46341i {
    /* renamed from: b */
    public static final void m145978b(Modifier modifier, @NotNull final PriceMatchPromiseHeadingSection data, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        C2038p1 c2038p1;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(33484910);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(33484910, i16, -1, "com.eg.shareduicomponents.flights.pdrp.ToggleableCardHeadingSection (ToggleableCardHeadingSection.kt:32)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier3, "ToggleableCardHeadingSection");
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion.m12806i();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p12 = C2038p1.f10238a;
            PriceMatchPromiseHeadingSection.Graphic graphic = data.getGraphic();
            UIGraphicFragment uIGraphicFragment = graphic != null ? graphic.getUIGraphicFragment() : null;
            PriceMatchPromiseHeadingSection.Badge badge = data.getBadge();
            EgdsLoyaltyBadge egdsLoyaltyBadge = badge != null ? badge.getEgdsLoyaltyBadge() : null;
            if (egdsLoyaltyBadge != null) {
                interfaceC3048aMo12172C.mo12271u(2132172211);
                Modifier.Companion companion3 = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i18 = C18518c.f60318b;
                Modifier modifierM7352o = C1998d1.m7352o(companion3, c18518c.m48112A5(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, 0.0f, 14, null);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
                C2044s c2044s = C2044s.f10280a;
                C2049t1.m7612a(C2043r1.m7574i(companion3, c18518c.m48215N4(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
                Modifier modifierM15206a2 = C3519q2.m15206a(companion3, "ToggleableCardHeadingSectionGraphic");
                InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7426g(), companion.m12809l(), interfaceC3048aMo12172C, 0);
                int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a2);
                Function0<InterfaceC3377c> function0M14357a3 = companion2.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b2, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion2.m14358b();
                if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                    interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                    interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                }
                C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion2.m14362f());
                C35322c.m105599c(null, egdsLoyaltyBadge, interfaceC3048aMo12172C, 0, 1);
                C2049t1.m7612a(C2043r1.m7557A(companion3, c18518c.m48112A5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12271u(664555608);
                if (uIGraphicFragment != null) {
                    C26330e.m78254e(uIGraphicFragment, interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
                InterfaceC3321k0 interfaceC3321k0M7537b3 = C2032n1.m7537b(c2008g.m7426g(), companion.m12809l(), interfaceC3048aMo12172C, 0);
                int iM167445a4 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
                Function0<InterfaceC3377c> function0M14357a4 = companion2.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a4);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7537b3, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion2.m14358b();
                if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                    interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                    interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
                }
                C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion2.m14362f());
                String title = data.getTitle();
                interfaceC3048aMo12172C.mo12271u(664561390);
                if (title != null) {
                    C18400a1.m45686b(title, AbstractC52077e.h.f208223b, null, null, false, null, null, 0, interfaceC3048aMo12172C, AbstractC52077e.h.f208232k << 3, 252);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
                Unit unit2 = Unit.f159932a;
            } else {
                interfaceC3048aMo12172C.mo12271u(2132975142);
                interfaceC3048aMo12172C.mo12271u(-1732309295);
                if (uIGraphicFragment != null) {
                    Modifier modifierMo7513c = c2038p12.mo7513c(C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "ToggleableCardHeadingSectionGraphic"), 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null), companion.m12798a());
                    InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048aMo12172C, 0);
                    int iM167445a5 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                    InterfaceC53486r interfaceC53486rMo12239i5 = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f5 = C3093f.m12883f(interfaceC3048aMo12172C, modifierMo7513c);
                    Function0<InterfaceC3377c> function0M14357a5 = companion2.m14357a();
                    if (interfaceC3048aMo12172C.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048aMo12172C.mo12250n();
                    if (interfaceC3048aMo12172C.getInserting()) {
                        interfaceC3048aMo12172C.mo12213V(function0M14357a5);
                    } else {
                        interfaceC3048aMo12172C.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a5 = C53451i3.m167455a(interfaceC3048aMo12172C);
                    C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC3321k0M7539a2, companion2.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC53486rMo12239i5, companion2.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b5 = companion2.m14358b();
                    if (interfaceC3048aM167455a5.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a5.mo12199O(), Integer.valueOf(iM167445a5))) {
                        interfaceC3048aM167455a5.mo12187I(Integer.valueOf(iM167445a5));
                        interfaceC3048aM167455a5.mo12235g(Integer.valueOf(iM167445a5), function2M14358b5);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a5, modifierM12883f5, companion2.m14362f());
                    C2044s c2044s2 = C2044s.f10280a;
                    C26330e.m78254e(uIGraphicFragment, interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12244l();
                    Unit unit3 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                String title2 = data.getTitle();
                interfaceC3048aMo12172C.mo12271u(-1732297333);
                if (title2 == null) {
                    c2038p1 = c2038p12;
                } else {
                    c2038p1 = c2038p12;
                    C18400a1.m45686b(title2, AbstractC52077e.h.f208223b, InterfaceC2035o1.m7538e(c2038p1, Modifier.INSTANCE, 0.75f, false, 2, null), null, true, null, null, 0, interfaceC3048aMo12172C, (AbstractC52077e.h.f208232k << 3) | 24576, 232);
                    Unit unit4 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                String price = data.getPrice();
                if (price != null) {
                    C18465v0.m46468a(price, new AbstractC52073a.c(null, null, C33519j.INSTANCE.m99526b(), null, 11, null), InterfaceC2035o1.m7538e(c2038p1, C3519q2.m15206a(Modifier.INSTANCE, "ToggleableCardHeadingSectionPrice"), 0.25f, false, 2, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    Unit unit5 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: m62.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C46341i.m145979c(modifier3, data, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m145979c(Modifier modifier, PriceMatchPromiseHeadingSection priceMatchPromiseHeadingSection, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m145978b(modifier, priceMatchPromiseHeadingSection, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
