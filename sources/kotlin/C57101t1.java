package kotlin;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.BoxKt;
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
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18439k0;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsHeading;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l72.InterfaceC43220i;
import md0.um0;
import org.jetbrains.annotations.NotNull;
import p358jt.HelpCenterTripViewQuery;
import qq1.C62931l;
import zc3.AbstractC87105b;

/* compiled from: HelpCenterTripView.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a=\u0010\u000b\u001a\u00020\n2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f²\u0006\u000e\u0010\u000e\u001a\u00020\r8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ljt/l$j;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Ll72/i;", "actionHandler", "Lkotlin/Function0;", "Ln0/i1;", "", "isVAEnabled", "", PhoneLaunchActivity.TAG, "(Ljt/l$j;Landroidx/compose/ui/Modifier;Ll72/i;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "selectedTab", "help-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: o72.t1 */
/* loaded from: classes19.dex */
public final class C57101t1 {
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public static final void m177981f(final HelpCenterTripViewQuery.HelpCenterPersonalization helpCenterPersonalization, @NotNull final Modifier modifier, @NotNull final InterfaceC43220i actionHandler, @NotNull final Function0<? extends InterfaceC53449i1<Boolean>> isVAEnabled, InterfaceC3048a interfaceC3048a, final int i14) {
        HelpCenterTripViewQuery.HelpCenterTripView helpCenterTripView;
        HelpCenterTripViewQuery.Trip trip;
        InterfaceC3048a interfaceC3048a2;
        Object next;
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(isVAEnabled, "isVAEnabled");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(662410979);
        int i16 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(helpCenterPersonalization) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i16 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(actionHandler) : interfaceC3048aMo12172C.mo12203Q(actionHandler) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(isVAEnabled) ? 2048 : 1024;
        }
        int i17 = i16;
        if ((i17 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(662410979, i17, -1, "com.eg.shareduicomponents.helpcenter.tripview.HelpCenterTripView (HelpCenterTripView.kt:37)");
            }
            if (helpCenterPersonalization == null || (helpCenterTripView = helpCenterPersonalization.getHelpCenterTripView()) == null || (trip = helpCenterTripView.getTrip()) == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o72.o1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C57101t1.m177982g(helpCenterPersonalization, modifier, actionHandler, isVAEnabled, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            List<HelpCenterTripViewQuery.AllTrip> listM113953a = trip.m113953a();
            interfaceC3048aMo12172C.mo12271u(601939734);
            if (listM113953a == null) {
                C57062g1.m177902h(helpCenterPersonalization, modifier, actionHandler, isVAEnabled, interfaceC3048aMo12172C, i17 & 8190);
                interfaceC3048aMo12172C.mo12262r();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F2 != null) {
                    interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: o72.p1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C57101t1.m177983h(helpCenterPersonalization, modifier, actionHandler, isVAEnabled, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            interfaceC3048aMo12172C.mo12262r();
            String header = trip.getHeader();
            if (header == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F3 = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F3 != null) {
                    interfaceC53450i2Mo12181F3.mo12535a(new Function2() { // from class: o72.q1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C57101t1.m177986k(helpCenterPersonalization, modifier, actionHandler, isVAEnabled, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            HelpCenterTripViewQuery.GoToTrips goToTrips = trip.getGoToTrips();
            String primary = goToTrips != null ? goToTrips.getPrimary() : null;
            interfaceC3048aMo12172C.mo12271u(601946749);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            int i18 = 0;
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(listM113953a.get(0).getTabTitle(), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.b bVarM12808k = companion.m12808k();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), bVarM12808k, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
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
            final InterfaceC53449i1 interfaceC53449i12 = interfaceC53449i1;
            C62931l.m195906b(null, new EgdsHeading(header, um0.f202304k), null, null, 0, interfaceC3048aMo12172C, 0, 29);
            InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
            C2049t1.m7612a(C2043r1.m7574i(companion2, C18518c.f60317a.m48128C5(interfaceC3048a3, C18518c.f60318b)), interfaceC3048a3, 0);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion.m12809l(), interfaceC3048a3, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a3, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a3.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a3, companion2);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a3.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a3.mo12250n();
            if (interfaceC3048a3.getInserting()) {
                interfaceC3048a3.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a3.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a3);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048a3.mo12271u(2120456543);
            for (final HelpCenterTripViewQuery.AllTrip allTrip : listM113953a) {
                String tabTitle = allTrip.getTabTitle();
                AbstractC87105b.b bVar = AbstractC87105b.b.f360155b;
                boolean zM123810e = Intrinsics.m123810e(allTrip.getTabTitle(), m177987l(interfaceC53449i12));
                Modifier modifierM15206a = C3519q2.m15206a(modifier, allTrip.getTabTitle());
                interfaceC3048a3.mo12271u(92678522);
                boolean zMo12203Q = interfaceC3048a3.mo12203Q(allTrip);
                Object objMo12199O2 = interfaceC3048a3.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: o72.r1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C57101t1.m177984i(allTrip, interfaceC53449i12);
                        }
                    };
                    interfaceC3048a3.mo12187I(objMo12199O2);
                }
                interfaceC3048a3.mo12262r();
                int i19 = i18;
                InterfaceC3048a interfaceC3048a4 = interfaceC3048a3;
                C18439k0.m46044c(tabTitle, zM123810e, modifierM15206a, null, bVar, false, null, false, null, (Function0) objMo12199O2, interfaceC3048a4, 24576, 488);
                C2049t1.m7612a(C2043r1.m7557A(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048a4, C18518c.f60318b)), interfaceC3048a4, i19);
                i18 = i19;
                interfaceC3048a3 = interfaceC3048a4;
                interfaceC53449i12 = interfaceC53449i12;
                primary = primary;
                trip = trip;
            }
            HelpCenterTripViewQuery.Trip trip2 = trip;
            interfaceC3048a2 = interfaceC3048a3;
            InterfaceC53449i1 interfaceC53449i13 = interfaceC53449i12;
            String str = primary;
            boolean z14 = i18;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            Modifier.Companion companion4 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i24 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion4, c18518c.m48112A5(interfaceC3048a2, i24)), interfaceC3048a2, z14 ? 1 : 0);
            Modifier modifierM7574i = C2043r1.m7574i(C2043r1.m7573h(companion4, 0.0f, 1, null), c18518c.m48255S4(interfaceC3048a2, i24));
            InterfaceC3070c.Companion companion5 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion5.m12812o(), z14);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a2, z14 ? 1 : 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a2, modifierM7574i);
            InterfaceC3377c.Companion companion6 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a3 = companion6.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7207h, companion6.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion6.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion6.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion6.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier modifierM6667f = ScrollKt.m6667f(C2043r1.m7571f(companion4, 0.0f, 1, null), ScrollKt.m6664c(0, interfaceC3048a2, 0, 1), false, null, false, 14, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(C2008g.f10113a.m7427h(), companion5.m12808k(), interfaceC3048a2, 0);
            int iM167445a4 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048a2, modifierM6667f);
            Function0<InterfaceC3377c> function0M14357a4 = companion6.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a4);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7539a2, companion6.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion6.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion6.m14358b();
            if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
            }
            C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion6.m14362f());
            C2044s c2044s2 = C2044s.f10280a;
            C2049t1.m7612a(C2043r1.m7574i(companion4, c18518c.m48128C5(interfaceC3048a2, i24)), interfaceC3048a2, 0);
            interfaceC3048a2.mo12271u(92701142);
            String strM177987l = m177987l(interfaceC53449i13);
            Iterator<T> it = trip2.m113953a().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.m123810e(((HelpCenterTripViewQuery.AllTrip) next).getTabTitle(), strM177987l)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            HelpCenterTripViewQuery.AllTrip allTrip2 = (HelpCenterTripViewQuery.AllTrip) next;
            List<HelpCenterTripViewQuery.TripInfo> listM113927c = allTrip2 != null ? allTrip2.m113927c() : null;
            interfaceC3048a2.mo12271u(92705464);
            if (listM113927c == null) {
                i15 = 0;
            } else {
                if (Intrinsics.m123810e(strM177987l, "Past")) {
                    interfaceC3048a2.mo12271u(213577909);
                    int i25 = i17 << 3;
                    i15 = 0;
                    C57103u0.m177992d(listM113927c, Boolean.TRUE, modifier, actionHandler, isVAEnabled, interfaceC3048a2, (i25 & 896) | 48 | (i25 & 7168) | (57344 & i25), 0);
                    interfaceC3048a2.mo12262r();
                } else {
                    i15 = 0;
                    interfaceC3048a2.mo12271u(213748564);
                    int i26 = i17 << 3;
                    C57103u0.m177992d(listM113927c, Boolean.FALSE, modifier, actionHandler, isVAEnabled, interfaceC3048a2, (i26 & 896) | 48 | (i26 & 7168) | (57344 & i26), 0);
                    interfaceC3048a2.mo12262r();
                }
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            Unit unit2 = Unit.f159932a;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12271u(192193292);
            if (str != null) {
                C57051d.m177859c(str, interfaceC3048a2, i15);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F4 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F4 != null) {
            interfaceC53450i2Mo12181F4.mo12535a(new Function2() { // from class: o72.s1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C57101t1.m177985j(helpCenterPersonalization, modifier, actionHandler, isVAEnabled, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m177982g(HelpCenterTripViewQuery.HelpCenterPersonalization helpCenterPersonalization, Modifier modifier, InterfaceC43220i interfaceC43220i, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m177981f(helpCenterPersonalization, modifier, interfaceC43220i, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m177983h(HelpCenterTripViewQuery.HelpCenterPersonalization helpCenterPersonalization, Modifier modifier, InterfaceC43220i interfaceC43220i, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m177981f(helpCenterPersonalization, modifier, interfaceC43220i, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m177984i(HelpCenterTripViewQuery.AllTrip allTrip, InterfaceC53449i1 interfaceC53449i1) {
        m177988m(interfaceC53449i1, allTrip.getTabTitle());
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m177985j(HelpCenterTripViewQuery.HelpCenterPersonalization helpCenterPersonalization, Modifier modifier, InterfaceC43220i interfaceC43220i, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m177981f(helpCenterPersonalization, modifier, interfaceC43220i, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m177986k(HelpCenterTripViewQuery.HelpCenterPersonalization helpCenterPersonalization, Modifier modifier, InterfaceC43220i interfaceC43220i, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m177981f(helpCenterPersonalization, modifier, interfaceC43220i, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final String m177987l(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: m */
    public static final void m177988m(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }
}
