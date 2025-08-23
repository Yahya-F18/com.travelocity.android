package hb2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kb2.TripsHomeCardIcons;
import kb2.TripsHomeCardVM;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import p307i2.C33519j;
import p307i2.C33529t;
import p396l2.C42759h;
import p396l2.C42769r;
import p659v1.C77024i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qr1.C62959d;
import qr1.C62963h;
import s72.C68042r;
import tz2.InterfaceC74590v;
import za2.C86982b;
import za2.ClientSideImpressionAnalytics;

/* compiled from: TripsCarouselCard.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u001a9\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u0010\u001a\u00020\u00072\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rH\u0003¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0014²\u0006\u000e\u0010\u0012\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0013\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lkb2/v0;", "data", "Lkotlin/Function0;", "", "onClick", "l", "(Landroidx/compose/ui/Modifier;ILkb2/v0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "j", "(Lkb2/v0;Landroidx/compose/runtime/a;I)V", "", "Lqr1/d;", "icons", "h", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hb2.g0 */
/* loaded from: classes19.dex */
public final class C31717g0 {

    /* compiled from: TripsCarouselCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hb2.g0$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsHomeCardVM f119236d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f119237e;

        public a(TripsHomeCardVM tripsHomeCardVM, Modifier modifier) {
            this.f119236d = tripsHomeCardVM;
            this.f119237e = modifier;
        }

        /* renamed from: a */
        public final void m94191a(InterfaceC2006f1 paddingValues, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            int i16;
            InterfaceC3048a interfaceC3048a2;
            InterfaceC3048a interfaceC3048a3;
            Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(paddingValues) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1944358947, i15, -1, "com.eg.shareduicomponents.legacy.trips.composables.TripsCarouselCard.<anonymous> (TripsCarouselCard.kt:96)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7347j = C1998d1.m7347j(companion, paddingValues);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.b bVarM12804g = companion2.m12804g();
            TripsHomeCardVM tripsHomeCardVM = this.f119236d;
            Modifier modifier = this.f119237e;
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), bVarM12804g, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7347j);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C31717g0.m94177j(tripsHomeCardVM, interfaceC3048a, 0);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7574i = C2043r1.m7574i(C1998d1.m7348k(modifier, c18518c.m48128C5(interfaceC3048a, i17)), C42759h.m134762p(90));
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7574i);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(modifier, 0.0f, 1, null), "tripTitle");
            String tripTitle = tripsHomeCardVM.getTripTitle();
            C33519j.Companion companion4 = C33519j.INSTANCE;
            AbstractC52073a.f fVar = new AbstractC52073a.f(EnumC52076d.f208149f, null, companion4.m99530f(), null, 10, null);
            C33529t.Companion companion5 = C33529t.INSTANCE;
            C18465v0.m46468a(tripTitle, fVar, modifierM15206a, companion5.m99604b(), 1, null, interfaceC3048a, (AbstractC52073a.f.f208130f << 3) | 27648, 32);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48112A5(interfaceC3048a, i17)), interfaceC3048a, 0);
            String tripDates = tripsHomeCardVM.getTripDates();
            interfaceC3048a.mo12271u(-2012874913);
            if (tripDates == null) {
                i16 = 0;
                interfaceC3048a2 = interfaceC3048a;
            } else {
                Modifier modifierM15206a2 = C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7573h(modifier, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, C42759h.m134762p(c18518c.m48517z5(interfaceC3048a, i17) + c18518c.m48469t5(interfaceC3048a, i17)), 7, null), "tripDates");
                i16 = 0;
                C18465v0.m46468a(tripsHomeCardVM.getTripDates(), new AbstractC52073a.b(EnumC52076d.f208148e, null, companion4.m99530f(), null, 10, null), modifierM15206a2, companion5.m99604b(), 1, null, interfaceC3048a, (AbstractC52073a.b.f208126f << 3) | 27648, 32);
                interfaceC3048a2 = interfaceC3048a;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            int i18 = i16;
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, C42759h.m134762p(c18518c.m48517z5(interfaceC3048a2, i17) + c18518c.m48469t5(interfaceC3048a2, i17)), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12806i(), interfaceC3048a2, 48);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a2, i18);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a2, modifierM7352o);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            TripsHomeCardIcons lobIcons = tripsHomeCardVM.getLobIcons();
            interfaceC3048a2.mo12271u(405059187);
            if (lobIcons == null) {
                interfaceC3048a3 = interfaceC3048a2;
            } else {
                C31717g0.m94175h(lobIcons.m116871b(), interfaceC3048a2, i18);
                C2049t1.m7612a(C2043r1.m7557A(companion, c18518c.m48517z5(interfaceC3048a2, i17)), interfaceC3048a2, i18);
                interfaceC3048a3 = interfaceC3048a2;
                C18465v0.m46468a(lobIcons.getIconLabel(), new AbstractC52073a.b(EnumC52076d.f208148e, null, companion4.m99530f(), null, 10, null), C3519q2.m15206a(c2038p1.mo7513c(C1998d1.m7348k(companion, c18518c.m48461s5(interfaceC3048a2, i17)), companion2.m12806i()), "tripLobLabel"), companion5.m99604b(), 1, null, interfaceC3048a3, (AbstractC52073a.b.f208126f << 3) | 27648, 32);
                C2049t1.m7612a(C2043r1.m7557A(companion, c18518c.m48120B5(interfaceC3048a3, i17)), interfaceC3048a3, i18);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a3.mo12262r();
            TripsHomeCardIcons favoriteIcon = tripsHomeCardVM.getFavoriteIcon();
            interfaceC3048a3.mo12271u(405089288);
            if (favoriteIcon != null) {
                C31717g0.m94175h(favoriteIcon.m116871b(), interfaceC3048a3, i18);
                C2049t1.m7612a(C2043r1.m7557A(companion, c18518c.m48517z5(interfaceC3048a3, i17)), interfaceC3048a3, i18);
                C18465v0.m46468a(favoriteIcon.getIconLabel(), new AbstractC52073a.b(EnumC52076d.f208148e, null, companion4.m99530f(), null, 10, null), C3519q2.m15206a(c2038p1.mo7513c(C1998d1.m7348k(companion, c18518c.m48461s5(interfaceC3048a3, i17)), companion2.m12806i()), "tripFavoriteLabel"), companion5.m99604b(), 1, null, interfaceC3048a3, (AbstractC52073a.b.f208126f << 3) | 27648, 32);
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m94191a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: h */
    public static final void m94175h(final List<C62959d> list, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-595349358);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-595349358, i15, -1, "com.eg.shareduicomponents.legacy.trips.composables.IconRow (TripsCarouselCard.kt:193)");
            }
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48516z4(interfaceC3048aMo12172C, i16));
            Modifier modifierM7348k = C1998d1.m7348k(Modifier.INSTANCE, c18518c.m48461s5(interfaceC3048aMo12172C, i16));
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(-1075440438);
            for (C62959d c62959d : list) {
                interfaceC3048aMo12172C.mo12271u(-1075439642);
                if (c62959d != null) {
                    C62963h.m195963d(C3519q2.m15206a(C2043r1.m7587v(Modifier.INSTANCE, C18518c.f60317a.m48362g2(interfaceC3048aMo12172C, C18518c.f60318b)), "homeTripCardIcon"), c62959d, null, null, null, null, interfaceC3048aMo12172C, C62959d.f251130g << 3, 60);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hb2.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31717g0.m94176i(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m94176i(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m94175h(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m94177j(final TripsHomeCardVM tripsHomeCardVM, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-346061889);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsHomeCardVM) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-346061889, i15, -1, "com.eg.shareduicomponents.legacy.trips.composables.TopImage (TripsCarouselCard.kt:182)");
            }
            EnumC62199a enumC62199a = EnumC62199a.f247571h;
            String imageUrl = tripsHomeCardVM.getImageUrl();
            if (imageUrl == null) {
                imageUrl = "";
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(new AbstractC62206h.Remote(imageUrl, false, null, false, 14, null), null, "destinationImage", new AbstractC62205g.FillMaxWidth(0.0f, 1, null), enumC62199a, null, EnumC62201c.f247587e, 0, false, null, null, null, null, interfaceC3048a2, 1597824, 0, 8098);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hb2.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31717g0.m94178k(tripsHomeCardVM, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m94178k(TripsHomeCardVM tripsHomeCardVM, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m94177j(tripsHomeCardVM, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m94179l(androidx.compose.p019ui.Modifier r27, int r28, @org.jetbrains.annotations.NotNull final kb2.TripsHomeCardVM r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 533
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hb2.C31717g0.m94179l(androidx.compose.ui.Modifier, int, kb2.v0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final int m94180m(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: n */
    public static final Unit m94181n(TripsHomeCardVM tripsHomeCardVM, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        String accessibilityString = tripsHomeCardVM.getAccessibilityString();
        if (accessibilityString != null) {
            C77035t.m241632d0(clearAndSetSemantics, accessibilityString);
        } else {
            String tripTitle = tripsHomeCardVM.getTripTitle();
            TripsHomeCardIcons lobIcons = tripsHomeCardVM.getLobIcons();
            String iconLabel = lobIcons != null ? lobIcons.getIconLabel() : null;
            TripsHomeCardIcons favoriteIcon = tripsHomeCardVM.getFavoriteIcon();
            C77035t.m241632d0(clearAndSetSemantics, tripTitle + ". " + iconLabel + ", " + (favoriteIcon != null ? favoriteIcon.getIconLabel() : null));
        }
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m94182o(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m94187t(interfaceC53434f1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m94185r(interfaceC53434f12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m94183p(TripsHomeCardVM tripsHomeCardVM, InterfaceC74590v interfaceC74590v) {
        ClientSideAnalytics clientSideAnalyticsM272983d;
        ClientSideImpressionAnalytics impressionAnalytics = tripsHomeCardVM.getImpressionAnalytics();
        if (impressionAnalytics != null && (clientSideAnalyticsM272983d = C86982b.m272983d(impressionAnalytics)) != null) {
            C68042r.m213549l(interfaceC74590v, clientSideAnalyticsM272983d);
        }
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m94184q(Modifier modifier, int i14, TripsHomeCardVM tripsHomeCardVM, Function0 function0, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m94179l(modifier, i14, tripsHomeCardVM, function0, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m94185r(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: s */
    public static final int m94186s(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: t */
    public static final void m94187t(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: u */
    public static final Unit m94188u(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }
}
