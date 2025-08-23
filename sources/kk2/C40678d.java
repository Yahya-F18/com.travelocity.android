package kk2;

import androidx.compose.foundation.C2654u;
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
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21571b;
import db3.C21584o;
import db3.EGDSColorTheme;
import eb3.C24469a;
import java.util.Iterator;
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
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p714wr.FlightsChangeAndCancellationFeesFragment;
import p714wr.FlightsJourneySummaryLabelAndValueFragment;

/* compiled from: FlightChangeAndCancellationFee.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lwr/d5;", "changeAndCancelFee", "Landroidx/compose/ui/Modifier;", "modifier", "", "g", "(Lwr/d5;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Lwr/aa;", "item", "d", "(Lwr/aa;Landroidx/compose/runtime/a;I)V", "packages_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kk2.d */
/* loaded from: classes2.dex */
public final class C40678d {

    /* compiled from: FlightChangeAndCancellationFee.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kk2.d$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f158306d;

        /* renamed from: e */
        public final /* synthetic */ FlightsChangeAndCancellationFeesFragment f158307e;

        public a(Modifier modifier, FlightsChangeAndCancellationFeesFragment flightsChangeAndCancellationFeesFragment) {
            this.f158306d = modifier;
            this.f158307e = flightsChangeAndCancellationFeesFragment;
        }

        /* renamed from: a */
        public final void m122212a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(512653904, i14, -1, "com.eg.shareduicomponents.packages.udp.flightsProductCard.changeAndCancel.FlightChangeAndCancelFee.<anonymous> (FlightChangeAndCancellationFee.kt:33)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(this.f158306d, "FlightsChangeAndCancellation");
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM15206a, 0.0f, c18518c.m48128C5(interfaceC3048a, i15), 0.0f, 0.0f, 13, null);
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(c18518c.m48517z5(interfaceC3048a, i15));
            FlightsChangeAndCancellationFeesFragment flightsChangeAndCancellationFeesFragment = this.f158307e;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, bVarM12804g, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7352o);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String heading = flightsChangeAndCancellationFeesFragment.getHeading();
            AbstractC52073a.b bVar = new AbstractC52073a.b(EnumC52076d.f208150g, null, C33519j.INSTANCE.m99530f(), null, 10, null);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18465v0.m46468a(heading, bVar, C2043r1.m7573h(companion2, 0.0f, 1, null), 0, 0, null, interfaceC3048a, (AbstractC52073a.b.f208126f << 3) | 384, 56);
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48112A5(interfaceC3048a, i15)), interfaceC3048a, 0);
            interfaceC3048a.mo12271u(-616419179);
            Iterator<T> it = flightsChangeAndCancellationFeesFragment.m253962a().iterator();
            while (it.hasNext()) {
                C40678d.m122207d(((FlightsChangeAndCancellationFeesFragment.ChangeAndCancellationDetail) it.next()).getFlightsJourneySummaryLabelAndValueFragment(), interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m122212a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: d */
    public static final void m122207d(@NotNull final FlightsJourneySummaryLabelAndValueFragment item, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(item, "item");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(326427082);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(item) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(326427082, i15, -1, "com.eg.shareduicomponents.packages.udp.flightsProductCard.changeAndCancel.ChangeAndCancelDetailsItem (FlightChangeAndCancellationFee.kt:59)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(companion, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
            interfaceC3048aMo12172C.mo12271u(8917427);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(item);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: kk2.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C40678d.m122208e(item, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM7352o, (Function1) objMo12199O);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241495c);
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
            C2038p1 c2038p1 = C2038p1.f10238a;
            String label = item.getLabel();
            C33519j.Companion companion3 = C33519j.INSTANCE;
            AbstractC52073a.b bVar = new AbstractC52073a.b(null, null, companion3.m99530f(), null, 11, null);
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null);
            int i16 = AbstractC52073a.b.f208126f;
            C18465v0.m46468a(label, bVar, modifierM7538e, 0, 0, null, interfaceC3048aMo12172C, i16 << 3, 56);
            C18465v0.m46468a(item.getValue(), new AbstractC52073a.b(null, null, companion3.m99526b(), null, 11, null), InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), 0, 0, null, interfaceC3048aMo12172C, i16 << 3, 56);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kk2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40678d.m122209f(item, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m122208e(FlightsJourneySummaryLabelAndValueFragment flightsJourneySummaryLabelAndValueFragment, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, flightsJourneySummaryLabelAndValueFragment.getAccessibilityMessage());
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m122209f(FlightsJourneySummaryLabelAndValueFragment flightsJourneySummaryLabelAndValueFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m122207d(flightsJourneySummaryLabelAndValueFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m122210g(@NotNull final FlightsChangeAndCancellationFeesFragment changeAndCancelFee, @NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EGDSColorTheme eGDSColorThemeM63419a;
        Intrinsics.checkNotNullParameter(changeAndCancelFee, "changeAndCancelFee");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-616529559);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(changeAndCancelFee) ? 4 : 2) | i14;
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
                C3049b.m12472S(-616529559, i15, -1, "com.eg.shareduicomponents.packages.udp.flightsProductCard.changeAndCancel.FlightChangeAndCancelFee (FlightChangeAndCancellationFee.kt:29)");
            }
            if (C2654u.m10476a(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(-2038244841);
                eGDSColorThemeM63419a = C21571b.m63344a(interfaceC3048aMo12172C, 0);
            } else {
                interfaceC3048aMo12172C.mo12271u(-2038244104);
                eGDSColorThemeM63419a = C21584o.m63419a(interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            C24469a.m72288b(eGDSColorThemeM63419a, null, false, C76975c.m241308e(512653904, true, new a(modifier, changeAndCancelFee), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 3072, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kk2.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40678d.m122211h(changeAndCancelFee, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m122211h(FlightsChangeAndCancellationFeesFragment flightsChangeAndCancellationFeesFragment, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m122210g(flightsChangeAndCancellationFeesFragment, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
