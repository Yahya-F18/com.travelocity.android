package ic2;

import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.C2258n;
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
import cd3.AbstractC7990d;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import hc2.FlightDetailsPopnoteContents;
import ic2.C34048j;
import ke.ClientSideAnalytics;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p825zx.ShoppingOverlay;
import p825zx.ShoppingOverlayContainer;
import pc3.EnumC59867a;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import za3.C87005e;

/* compiled from: FlightDisclaimerPopnote.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a7\u0010\t\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a7\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, m122960d2 = {"", "visible", "Lic2/a;", "data", "Lkotlin/Function0;", "", "onDismiss", "Landroidx/compose/ui/Modifier;", "modifier", "d", "(ZLic2/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "g", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ic2.j */
/* loaded from: classes19.dex */
public final class C34048j {

    /* compiled from: FlightDisclaimerPopnote.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ic2.j$a */
    public static final class a implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f129290d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f129291e;

        /* renamed from: f */
        public final /* synthetic */ FlightDisclaimerPopnoteData f129292f;

        /* compiled from: FlightDisclaimerPopnote.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: ic2.j$a$a, reason: collision with other inner class name */
        public static final class C89794a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ FlightDisclaimerPopnoteData f129293d;

            /* renamed from: e */
            public final /* synthetic */ Function0<Unit> f129294e;

            public C89794a(FlightDisclaimerPopnoteData flightDisclaimerPopnoteData, Function0<Unit> function0) {
                this.f129293d = flightDisclaimerPopnoteData;
                this.f129294e = function0;
            }

            /* renamed from: k */
            public static final Unit m101396k(InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C77035t.m241667v(semantics);
                return Unit.f159932a;
            }

            /* renamed from: m */
            public static final Unit m101397m(InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C77035t.m241640h0(semantics, true);
                return Unit.f159932a;
            }

            /* renamed from: n */
            public static final Unit m101398n(Function0 function0) {
                function0.invoke();
                return Unit.f159932a;
            }

            /* JADX WARN: Type inference failed for: r13v6 */
            /* JADX WARN: Type inference failed for: r13v7, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r13v8 */
            /* renamed from: i */
            public final void m101399i(InterfaceC3048a interfaceC3048a, int i14) {
                ?? r132;
                int i15;
                C18518c c18518c;
                Modifier.Companion companion;
                ShoppingOverlayContainer.Overlay overlay;
                ShoppingOverlay shoppingOverlay;
                ShoppingOverlay.OnEGDSSheet onEGDSSheet;
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1591261429, i14, -1, "com.eg.shareduicomponents.lodging.dynamicOffer.flightDisclaimerPopnote.PopnoteContainer.<anonymous>.<anonymous> (FlightDisclaimerPopnote.kt:71)");
                }
                FlightDisclaimerPopnoteData flightDisclaimerPopnoteData = this.f129293d;
                final Function0<Unit> function0 = this.f129294e;
                Modifier.Companion companion2 = Modifier.INSTANCE;
                C2008g c2008g = C2008g.f10113a;
                C2008g.e eVarM7426g = c2008g.m7426g();
                InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion3.m12809l(), interfaceC3048a, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion2);
                InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                C18518c c18518c2 = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, C1998d1.m7352o(companion2, c18518c2.m48144E5(interfaceC3048a, i16), c18518c2.m48144E5(interfaceC3048a, i16), 0.0f, c18518c2.m48144E5(interfaceC3048a, i16), 4, null), 0.9f, false, 2, null);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion3.m12808k(), interfaceC3048a, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7538e);
                Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                C2044s c2044s = C2044s.f10280a;
                FlightDetailsPopnoteContents popnoteContents = flightDisclaimerPopnoteData.getPopnoteContents();
                String title = popnoteContents != null ? popnoteContents.getTitle() : null;
                interfaceC3048a.mo12271u(1131616651);
                if (title == null) {
                    companion = companion2;
                    c18518c = c18518c2;
                    r132 = 0;
                    i15 = i16;
                } else {
                    interfaceC3048a.mo12271u(2024787099);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: ic2.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C34048j.a.C89794a.m101396k((InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    r132 = 0;
                    i15 = i16;
                    c18518c = c18518c2;
                    companion = companion2;
                    C18465v0.m46468a(title, new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null), C3519q2.m15206a(C77028m.m241498f(companion2, false, (Function1) objMo12199O, 1, null), "DynamicOfferPopnoteTitle"), 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 56);
                    C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48112A5(interfaceC3048a, i15)), interfaceC3048a, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
                FlightDetailsPopnoteContents popnoteContents2 = flightDisclaimerPopnoteData.getPopnoteContents();
                String subtitle = popnoteContents2 != null ? popnoteContents2.getSubtitle() : null;
                interfaceC3048a.mo12271u(1131637523);
                if (subtitle != null) {
                    C18465v0.m46468a(subtitle, new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(companion, "DynamicOfferPopnoteSubtitle"), 0, 0, null, interfaceC3048a, (AbstractC52073a.c.f208127f << 3) | 384, 56);
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12244l();
                Modifier.Companion companion5 = companion;
                Modifier modifierM7538e2 = InterfaceC2035o1.m7538e(c2038p1, companion5, 0.1f, false, 2, null);
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion3.m12808k(), interfaceC3048a, r132);
                int iM167445a3 = C53447i.m167445a(interfaceC3048a, r132);
                InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, modifierM7538e2);
                Function0<InterfaceC3377c> function0M14357a3 = companion4.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a3);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion4.m14358b();
                if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                    interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                    interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                }
                C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion4.m14362f());
                ShoppingOverlayContainer overlayFragment = flightDisclaimerPopnoteData.getOverlayData().getOverlayFragment();
                String closeAccessibility = (overlayFragment == null || (overlay = overlayFragment.getOverlay()) == null || (shoppingOverlay = overlay.getShoppingOverlay()) == null || (onEGDSSheet = shoppingOverlay.getOnEGDSSheet()) == null) ? null : onEGDSSheet.getCloseAccessibility();
                C2049t1.m7612a(C2043r1.m7574i(companion5, c18518c.m48128C5(interfaceC3048a, i15)), interfaceC3048a, r132);
                Modifier modifierM15206a = C3519q2.m15206a(companion5, "DynamicOfferCloseIconButton");
                interfaceC3048a.mo12271u(1131671525);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                InterfaceC3048a.Companion companion6 = InterfaceC3048a.INSTANCE;
                if (objMo12199O2 == companion6.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: ic2.h
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C34048j.a.C89794a.m101397m((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, r132, (Function1) objMo12199O2, 1, null);
                C77024i c77024iM241438h = C77024i.m241438h(C77024i.INSTANCE.m241445a());
                interfaceC3048a.mo12271u(1131676322);
                boolean zMo12268t = interfaceC3048a.mo12268t(function0);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O3 == companion6.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: ic2.i
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C34048j.a.C89794a.m101398n(function0);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM8471d = C2258n.m8471d(modifierM241498f, false, null, c77024iM241438h, (Function0) objMo12199O3, 3, null);
                String str = closeAccessibility;
                int i17 = C18515R.drawable.icon__close;
                String str2 = str;
                EnumC59867a enumC59867a = EnumC59867a.f237976g;
                long jM47616hh = C18516a.f60310a.m47616hh(interfaceC3048a, C18516a.f60311b);
                if (str2 == null) {
                    str2 = "";
                }
                C18470y.m46503d(i17, enumC59867a, modifierM8471d, str2, jM47616hh, interfaceC3048a, 48, 0);
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m101399i(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(Modifier modifier, Function0<Unit> function0, FlightDisclaimerPopnoteData flightDisclaimerPopnoteData) {
            this.f129290d = modifier;
            this.f129291e = function0;
            this.f129292f = flightDisclaimerPopnoteData;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m101391h(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m101392g(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1933650122, i14, -1, "com.eg.shareduicomponents.lodging.dynamicOffer.flightDisclaimerPopnote.PopnoteContainer.<anonymous> (FlightDisclaimerPopnote.kt:67)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(this.f129290d, "DynamicOfferPopnote");
            AbstractC7990d.c cVar = new AbstractC7990d.c(false, C76975c.m241308e(1591261429, true, new C89794a(this.f129292f, this.f129291e), interfaceC3048a, 54));
            interfaceC3048a.mo12271u(1108984353);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f129291e);
            final Function0<Unit> function0 = this.f129291e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ic2.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C34048j.a.m101391h(function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C87005e.m273034b(cVar, modifierM15206a, false, (Function0) objMo12199O, interfaceC3048a, AbstractC7990d.c.f41033d, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
            m101392g(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: d */
    public static final void m101385d(boolean z14, @NotNull FlightDisclaimerPopnoteData data, @NotNull final Function0<Unit> onDismiss, Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        FlightDisclaimerPopnoteData flightDisclaimerPopnoteData;
        final boolean z15;
        final Modifier modifier2;
        ShoppingOverlay.OnEGDSSheet onEGDSSheet;
        ShoppingOverlay.CloseAnalytics closeAnalytics;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-441806284);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 256 : 128;
        }
        int i17 = i15 & 8;
        if (i17 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            flightDisclaimerPopnoteData = data;
            modifier2 = modifier;
            z15 = z14;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-441806284, i16, -1, "com.eg.shareduicomponents.lodging.dynamicOffer.flightDisclaimerPopnote.FlightDisclaimerPopnote (FlightDisclaimerPopnote.kt:38)");
            }
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            ShoppingOverlayContainer overlayFragment = data.getOverlayData().getOverlayFragment();
            final ClientSideAnalytics clientSideAnalytics = null;
            ShoppingOverlayContainer.Overlay overlay = overlayFragment != null ? overlayFragment.getOverlay() : null;
            ShoppingOverlay shoppingOverlay = overlay != null ? overlay.getShoppingOverlay() : null;
            if (shoppingOverlay != null && (onEGDSSheet = shoppingOverlay.getOnEGDSSheet()) != null && (closeAnalytics = onEGDSSheet.getCloseAnalytics()) != null) {
                clientSideAnalytics = closeAnalytics.getClientSideAnalytics();
            }
            interfaceC3048aMo12172C.mo12271u(-52597423);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics) | ((i16 & 896) == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ic2.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C34048j.m101386e(tracking, clientSideAnalytics, onDismiss);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            flightDisclaimerPopnoteData = data;
            m101388g(z14, flightDisclaimerPopnoteData, (Function0) objMo12199O, modifier3, interfaceC3048aMo12172C, i16 & 7294, 0);
            z15 = z14;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final FlightDisclaimerPopnoteData flightDisclaimerPopnoteData2 = flightDisclaimerPopnoteData;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ic2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34048j.m101387f(z15, flightDisclaimerPopnoteData2, onDismiss, modifier2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m101386e(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, Function0 function0) {
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m101387f(boolean z14, FlightDisclaimerPopnoteData flightDisclaimerPopnoteData, Function0 function0, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m101385d(z14, flightDisclaimerPopnoteData, function0, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m101388g(final boolean r16, @org.jetbrains.annotations.NotNull final ic2.FlightDisclaimerPopnoteData r17, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r18, androidx.compose.p019ui.Modifier r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ic2.C34048j.m101388g(boolean, ic2.a, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m101389h(boolean z14, FlightDisclaimerPopnoteData flightDisclaimerPopnoteData, Function0 function0, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m101388g(z14, flightDisclaimerPopnoteData, function0, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
