package wz1;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C1997d0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2809s0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c02.AbstractC7318s;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsBadge;
import ge.EgdsGraphicText;
import ge.EgdsPlainText;
import ge.EgdsStandardBadge;
import iq1.C35325f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jo.DemandSurgeBusiestEventDateSectionFragment;
import jo.DemandSurgeContentSectionFragment;
import jo.DemandSurgeDetailedContentFragment;
import jo.DemandSurgeEventInformationAndLabelsSectionFragment;
import jo.DemandSurgeSheetContentFragment;
import jo.DemandSurgeTripTrendsCardFragment;
import jo.DemandSurgeTripTrendsSectionFragment;
import jo.DiscoveryText;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import p607t1.C71326e;
import p658v0.C76975c;
import qq1.C62928j;
import qr1.C62963h;
import s72.C68031g;
import s72.C68032h;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;
import vb3.EnumC77608b;
import yz1.C86394b;
import yz1.EnumC86395c;

/* compiled from: DemandSurgeBottomSheetContent.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a!\u0010\u0013\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a!\u0010\u0017\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a1\u0010\u001a\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00190\u000e2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001a1\u0010\u001d\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000e2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0003¢\u0006\u0004\b\u001d\u0010\u001b\u001a\u001d\u0010 \u001a\u00020\u00042\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000eH\u0003¢\u0006\u0004\b \u0010!\u001a\u001b\u0010%\u001a\u00020\u0004*\u00020\"2\u0006\u0010$\u001a\u00020#H\u0003¢\u0006\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Ljo/m0;", "content", "Lkotlin/Function1;", "Lc02/s;", "", "interaction", "m", "(Ljo/m0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ljo/r0;", "data", "s", "(Ljo/r0;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "", "Ljo/r0$b;", "k", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Landroidx/compose/runtime/a;II)V", "Ljo/u;", "o", "(Landroidx/compose/ui/Modifier;Ljo/u;Landroidx/compose/runtime/a;II)V", "", "description", "q", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Ljo/y0$b;", "w", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ljo/k1$b;", "y", "Ljo/g1$b;", "contentItems", "B", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/foundation/layout/o1;", "Llq/fi;", "graphic", "u", "(Landroidx/compose/foundation/layout/o1;Llq/fi;Landroidx/compose/runtime/a;I)V", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wz1.s */
/* loaded from: classes19.dex */
public final class C81198s {

    /* compiled from: DemandSurgeBottomSheetContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wz1.s$a */
    public static final class a implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<DemandSurgeEventInformationAndLabelsSectionFragment.EventLabel> f335291d;

        public a(List<DemandSurgeEventInformationAndLabelsSectionFragment.EventLabel> list) {
            this.f335291d = list;
        }

        /* renamed from: a */
        public final void m256737a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-112285972, i14, -1, "com.eg.shareduicomponents.discovery.attach.DemandSurgeBadges.<anonymous> (DemandSurgeBottomSheetContent.kt:127)");
            }
            List<DemandSurgeEventInformationAndLabelsSectionFragment.EventLabel> list = this.f335291d;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((DemandSurgeEventInformationAndLabelsSectionFragment.EventLabel) it.next()).getEgdsBadge());
            }
            int i15 = 0;
            for (Object obj : arrayList) {
                int i16 = i15 + 1;
                if (i15 < 0) {
                    C41063f.m123537x();
                }
                C86394b.m271118b((EgdsBadge) obj, EnumC86395c.f356561f, String.valueOf(i15), i15, null, null, interfaceC3048a, 24624, 32);
                i15 = i16;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m256737a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DemandSurgeBottomSheetContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wz1.s$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DemandSurgeTripTrendsSectionFragment.TripTrendsCard f335292d;

        public b(DemandSurgeTripTrendsSectionFragment.TripTrendsCard tripTrendsCard) {
            this.f335292d = tripTrendsCard;
        }

        /* renamed from: a */
        public final void m256738a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-509729549, i14, -1, "com.eg.shareduicomponents.discovery.attach.DemandSurgeTripTrendsCards.<anonymous>.<anonymous>.<anonymous> (DemandSurgeBottomSheetContent.kt:239)");
            }
            C81198s.m256708B(this.f335292d.getDemandSurgeTripTrendsCardFragment().m111896b(), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m256738a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m256707A(List list, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256735y(list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m256708B(final List<DemandSurgeTripTrendsCardFragment.ContentItem> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Modifier.Companion companion;
        Iterator it;
        int i16;
        C18518c c18518c;
        int i17;
        int i18;
        C2038p1 c2038p1;
        int i19;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(209193556);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(209193556, i15, -1, "com.eg.shareduicomponents.discovery.attach.DemandSurgeTripTrendsContent (DemandSurgeBottomSheetContent.kt:259)");
            }
            Modifier.Companion companion2 = Modifier.INSTANCE;
            int i24 = 0;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            interfaceC3048aMo12172C.mo12271u(1461316708);
            List<DemandSurgeTripTrendsCardFragment.ContentItem> list2 = list;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it4 = list2.iterator();
            while (it4.hasNext()) {
                arrayList.add(((DemandSurgeTripTrendsCardFragment.ContentItem) it4.next()).getDemandSurgeContentItemFragment().getDemandSurgeContentSectionFragment());
            }
            Iterator it5 = arrayList.iterator();
            int i25 = 0;
            while (it5.hasNext()) {
                Object next = it5.next();
                int i26 = i25 + 1;
                if (i25 < 0) {
                    C41063f.m123537x();
                }
                DemandSurgeContentSectionFragment demandSurgeContentSectionFragment = (DemandSurgeContentSectionFragment) next;
                Modifier.Companion companion4 = Modifier.INSTANCE;
                C18518c c18518c2 = C18518c.f60317a;
                int i27 = C18518c.f60318b;
                Modifier modifierM7348k = C1998d1.m7348k(companion4, c18518c2.m48120B5(interfaceC3048aMo12172C, i27));
                InterfaceC3070c.Companion companion5 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), companion5.m12806i(), interfaceC3048aMo12172C, 48);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, i24);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
                InterfaceC3377c.Companion companion6 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a2 = companion6.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion6.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion6.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion6.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion6.m14362f());
                C2038p1 c2038p12 = C2038p1.f10238a;
                DemandSurgeContentSectionFragment.Graphic graphic = demandSurgeContentSectionFragment != null ? demandSurgeContentSectionFragment.getGraphic() : null;
                String primary = demandSurgeContentSectionFragment != null ? demandSurgeContentSectionFragment.getPrimary() : null;
                DemandSurgeContentSectionFragment.RightIcon rightIcon = demandSurgeContentSectionFragment != null ? demandSurgeContentSectionFragment.getRightIcon() : null;
                UIGraphicFragment uIGraphicFragment = graphic != null ? graphic.getUIGraphicFragment() : null;
                interfaceC3048aMo12172C.mo12271u(-1914840988);
                if (uIGraphicFragment != null) {
                    m256731u(c2038p12, uIGraphicFragment, interfaceC3048aMo12172C, 6);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-1914836707);
                if (primary == null) {
                    it = it5;
                    c18518c = c18518c2;
                    i16 = i27;
                    i18 = i26;
                    c2038p1 = c2038p12;
                    i17 = 48;
                    companion = companion4;
                } else {
                    Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p12, companion4, 1.0f, false, 2, null);
                    companion = companion4;
                    String str = primary;
                    InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                    it = it5;
                    i16 = i27;
                    c18518c = c18518c2;
                    i17 = 48;
                    i18 = i26;
                    c2038p1 = c2038p12;
                    C18465v0.m46468a(str, new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null), modifierM7538e, 0, 0, null, interfaceC3048a2, AbstractC52073a.c.f208127f << 3, 56);
                    interfaceC3048aMo12172C = interfaceC3048a2;
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-1914825323);
                if (rightIcon == null) {
                    i19 = 0;
                } else {
                    Integer numM195972m = C62963h.m195972m(rightIcon.getIconFragment().getToken(), "icon__", interfaceC3048aMo12172C, i17, 0);
                    interfaceC3048aMo12172C.mo12271u(-1914821997);
                    if (numM195972m == null) {
                        i19 = 0;
                    } else {
                        int iIntValue = numM195972m.intValue();
                        Modifier modifierM7352o = C1998d1.m7352o(c2038p1.mo7513c(companion, companion5.m12806i()), c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 0.0f, 14, null);
                        i19 = 0;
                        C18470y.m46501b(C71326e.m223049c(iIntValue, interfaceC3048aMo12172C, 0), C68031g.m213507b(rightIcon.getIconFragment().getSize()), modifierM7352o, rightIcon.getIconFragment().getDescription(), C68032h.m213511b(rightIcon.getIconFragment().getTheme()), interfaceC3048aMo12172C, 0, 0);
                        Unit unit3 = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    Unit unit4 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12271u(1461369673);
                if (i25 < list.size() - 1) {
                    C2809s0.m11172a(C2043r1.m7573h(companion, 0.0f, 1, null), 0L, 0.0f, 0.0f, interfaceC3048aMo12172C, 6, 14);
                }
                interfaceC3048aMo12172C.mo12262r();
                i24 = i19;
                i25 = i18;
                it5 = it;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wz1.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81198s.m256709C(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m256709C(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256708B(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m256721k(final Modifier modifier, @NotNull final List<DemandSurgeEventInformationAndLabelsSectionFragment.EventLabel> data, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1906553735);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1906553735, i16, -1, "com.eg.shareduicomponents.discovery.attach.DemandSurgeBadges (DemandSurgeBottomSheetContent.kt:121)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "Demand Surge Sheet Badges");
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            C1997d0.m7318a(modifierM15206a, c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i18)), c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i18)), 0, 0, null, C76975c.m241308e(-112285972, true, new a(data), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572864, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wz1.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81198s.m256722l(modifier, data, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m256722l(Modifier modifier, List list, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m256721k(modifier, list, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m256723m(@NotNull final DemandSurgeDetailedContentFragment content, @NotNull final Function1<? super AbstractC7318s, Unit> interaction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1501589160);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(content) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1501589160, i15, -1, "com.eg.shareduicomponents.discovery.attach.DemandSurgeBottomSheetContent (DemandSurgeBottomSheetContent.kt:57)");
            }
            DemandSurgeEventInformationAndLabelsSectionFragment demandSurgeEventInformationAndLabelsSectionFragment = content.getSheetContent().getDemandSurgeSheetContentFragment().getEventInformationAndLabels().getDemandSurgeEventInformationAndLabelsSectionFragment();
            List<DemandSurgeSheetContentFragment.TripTrend> listM112599b = content.getSheetContent().getDemandSurgeSheetContentFragment().m112599b();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Demand Surge Sheet");
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM6667f = ScrollKt.m6667f(C3080h.m12843a(C1998d1.m7350m(modifierM15206a, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 2, null), C2329e.m8722f(c18518c.m48136D5(interfaceC3048aMo12172C, i16), c18518c.m48136D5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 12, null)), ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6667f);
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
            m256729s(demandSurgeEventInformationAndLabelsSectionFragment, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(915660404);
            if (!listM112599b.isEmpty()) {
                m256733w(listM112599b, interaction, interfaceC3048aMo12172C, i15 & 112);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wz1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81198s.m256724n(content, interaction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m256724n(DemandSurgeDetailedContentFragment demandSurgeDetailedContentFragment, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256723m(demandSurgeDetailedContentFragment, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m256725o(Modifier modifier, final DemandSurgeBusiestEventDateSectionFragment demandSurgeBusiestEventDateSectionFragment, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1717870783);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(demandSurgeBusiestEventDateSectionFragment) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1717870783, i16, -1, "com.eg.shareduicomponents.discovery.attach.DemandSurgeBusiestDate (DemandSurgeBottomSheetContent.kt:143)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b));
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, companion.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier3);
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
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18465v0.m46468a(demandSurgeBusiestEventDateSectionFragment.getBusiestEventDate(), new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048a2, AbstractC52073a.c.f208127f << 3, 60);
            EgdsStandardBadge egdsStandardBadge = demandSurgeBusiestEventDateSectionFragment.getBadge().getEgdsBadge().getEgdsStandardBadge();
            interfaceC3048a2.mo12271u(-1095384519);
            if (egdsStandardBadge != null) {
                C35325f.m105605c(c2038p1.mo7513c(Modifier.INSTANCE, companion.m12806i()), egdsStandardBadge, EnumC77608b.f316457k, interfaceC3048a2, 384, 0);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wz1.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81198s.m256726p(modifier3, demandSurgeBusiestEventDateSectionFragment, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m256726p(Modifier modifier, DemandSurgeBusiestEventDateSectionFragment demandSurgeBusiestEventDateSectionFragment, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m256725o(modifier, demandSurgeBusiestEventDateSectionFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m256727q(Modifier modifier, final String str, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2008504068);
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
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2008504068, i16, -1, "com.eg.shareduicomponents.discovery.attach.DemandSurgeDescription (DemandSurgeBottomSheetContent.kt:172)");
            }
            C18465v0.m46468a(str, new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null), modifier3, 0, 0, null, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | (AbstractC52073a.c.f208127f << 3) | ((i16 << 6) & 896), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wz1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81198s.m256728r(modifier3, str, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m256728r(Modifier modifier, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m256727q(modifier, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m256729s(@NotNull final DemandSurgeEventInformationAndLabelsSectionFragment data, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        Modifier.Companion companion;
        int i17;
        int i18;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(528268630);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(528268630, i15, -1, "com.eg.shareduicomponents.discovery.attach.DemandSurgeEventInfo (DemandSurgeBottomSheetContent.kt:82)");
            }
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion2, 0.0f, 0.0f, 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i19), 7, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            interfaceC3048aMo12172C.mo12271u(1465107946);
            if (data.getEventTitle().length() > 0) {
                i16 = i19;
                C18465v0.m46468a(data.getEventTitle(), new AbstractC52073a.f(EnumC52076d.f208149f, null, 0, null, 14, null), C1998d1.m7352o(C3519q2.m15206a(companion2, "Demand Surge Sheet Event Title"), 0.0f, 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i19), 7, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f.f208130f << 3, 56);
            } else {
                i16 = i19;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1465121182);
            if (data.m112313c().isEmpty()) {
                companion = companion2;
                i17 = 0;
                i18 = i16;
            } else {
                i18 = i16;
                companion = companion2;
                i17 = 0;
                m256721k(C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i18), 7, null), data.m112313c(), interfaceC3048aMo12172C, 0, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            m256725o(C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i18), 7, null), data.getBusiestEventDateSection().getDemandSurgeBusiestEventDateSectionFragment(), interfaceC3048aMo12172C, i17, i17);
            interfaceC3048aMo12172C.mo12271u(1465134691);
            if (data.getEventDescription().length() > 0) {
                m256727q(C3519q2.m15206a(companion, "Demand Surge Sheet Event Description"), data.getEventDescription(), interfaceC3048aMo12172C, 6, i17);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wz1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81198s.m256730t(data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m256730t(DemandSurgeEventInformationAndLabelsSectionFragment demandSurgeEventInformationAndLabelsSectionFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256729s(demandSurgeEventInformationAndLabelsSectionFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0142  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m256731u(final androidx.compose.foundation.layout.InterfaceC2035o1 r21, final p415lq.UIGraphicFragment r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wz1.C81198s.m256731u(androidx.compose.foundation.layout.o1, lq.fi, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: v */
    public static final Unit m256732v(InterfaceC2035o1 interfaceC2035o1, UIGraphicFragment uIGraphicFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256731u(interfaceC2035o1, uIGraphicFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m256733w(@NotNull final List<DemandSurgeSheetContentFragment.TripTrend> data, @NotNull final Function1<? super AbstractC7318s, Unit> interaction, InterfaceC3048a interfaceC3048a, final int i14) {
        Iterator it;
        Unit unit;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(872501370);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(872501370, i16, -1, "com.eg.shareduicomponents.discovery.attach.DemandSurgeTripTrends (DemandSurgeBottomSheetContent.kt:184)");
            }
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
            int i17 = 0;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            interfaceC3048aMo12172C.mo12271u(-1263372181);
            List<DemandSurgeSheetContentFragment.TripTrend> list = data;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it4 = list.iterator();
            while (it4.hasNext()) {
                arrayList.add(((DemandSurgeSheetContentFragment.TripTrend) it4.next()).getDemandSurgeTripTrendsSectionFragment());
            }
            Iterator it5 = arrayList.iterator();
            int i18 = 0;
            while (it5.hasNext()) {
                Object next = it5.next();
                int i19 = i18 + 1;
                if (i18 < 0) {
                    C41063f.m123537x();
                }
                DemandSurgeTripTrendsSectionFragment demandSurgeTripTrendsSectionFragment = (DemandSurgeTripTrendsSectionFragment) next;
                interfaceC3048aMo12172C.mo12271u(-1263370734);
                if (demandSurgeTripTrendsSectionFragment.m112048c().isEmpty()) {
                    it = it5;
                } else {
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    Modifier modifierM15206a = C3519q2.m15206a(companion2, i18 + "_Demand Surge Sheet Trip Trend");
                    C18518c c18518c = C18518c.f60317a;
                    int i24 = C18518c.f60318b;
                    Modifier modifierM7352o2 = C1998d1.m7352o(modifierM15206a, 0.0f, 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i24), 7, null);
                    InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, i17);
                    int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, i17);
                    InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o2);
                    InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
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
                    it = it5;
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                    if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                        interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                        interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                    C2044s c2044s2 = C2044s.f10280a;
                    Modifier modifierM7352o3 = C1998d1.m7352o(companion2, 0.0f, 0.0f, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i24), 7, null);
                    String primary = demandSurgeTripTrendsSectionFragment.getPrimary();
                    if (primary == null) {
                        primary = "";
                    }
                    C18465v0.m46468a(primary, new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null), modifierM7352o3, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.d.f208128f << 3, 56);
                    interfaceC3048aMo12172C.mo12271u(1721601708);
                    for (DemandSurgeTripTrendsSectionFragment.Secondary secondary : demandSurgeTripTrendsSectionFragment.m112047b()) {
                        DiscoveryText.OnEGDSPlainText onEGDSPlainText = secondary.getDiscoveryText().getOnEGDSPlainText();
                        EgdsPlainText egdsPlainText = onEGDSPlainText != null ? onEGDSPlainText.getEgdsPlainText() : null;
                        interfaceC3048aMo12172C.mo12271u(1721604553);
                        if (egdsPlainText == null) {
                            unit = null;
                        } else {
                            C18465v0.m46468a(egdsPlainText.getText(), new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
                            unit = Unit.f159932a;
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        interfaceC3048aMo12172C.mo12271u(1721603143);
                        if (unit == null) {
                            DiscoveryText.OnEGDSGraphicText onEGDSGraphicText = secondary.getDiscoveryText().getOnEGDSGraphicText();
                            EgdsGraphicText egdsGraphicText = onEGDSGraphicText != null ? onEGDSGraphicText.getEgdsGraphicText() : null;
                            if (egdsGraphicText != null) {
                                InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                                C62928j.m195884k(null, 0.0f, egdsGraphicText, new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null), null, interfaceC3048a2, AbstractC52073a.c.f208127f << 9, 19);
                                interfaceC3048aMo12172C = interfaceC3048a2;
                                Unit unit2 = Unit.f159932a;
                            }
                        }
                        interfaceC3048aMo12172C.mo12262r();
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12244l();
                    m256735y(demandSurgeTripTrendsSectionFragment.m112048c(), interaction, interfaceC3048aMo12172C, i16 & 112);
                }
                interfaceC3048aMo12172C.mo12262r();
                i18 = i19;
                it5 = it;
                i17 = 0;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wz1.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81198s.m256734x(data, interaction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m256734x(List list, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256733w(list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m256735y(final List<DemandSurgeTripTrendsSectionFragment.TripTrendsCard> list, final Function1<? super AbstractC7318s, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1392700233);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1392700233, i16, -1, "com.eg.shareduicomponents.discovery.attach.DemandSurgeTripTrendsCards (DemandSurgeBottomSheetContent.kt:228)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            interfaceC3048aMo12172C.mo12271u(-1749240660);
            int i17 = 0;
            for (Object obj : list) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    C41063f.m123537x();
                }
                final DemandSurgeTripTrendsSectionFragment.TripTrendsCard tripTrendsCard = (DemandSurgeTripTrendsSectionFragment.TripTrendsCard) obj;
                Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, i17 + "_Demand Surge Sheet Trip Trends Card"), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
                EGDSCardAttributes eGDSCardAttributes = new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-509729549, true, new b(tripTrendsCard), interfaceC3048aMo12172C, 54), 2, null), null, null, null, EnumC68178c.f272728e, false, false, 110, null);
                interfaceC3048aMo12172C.mo12271u(191013667);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripTrendsCard) | ((i16 & 112) == 32);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: wz1.l
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C81198s.m256736z(tripTrendsCard, function1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18436j.m46018h(eGDSCardAttributes, modifierM7352o, (Function0) objMo12199O, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 0);
                i17 = i18;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wz1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C81198s.m256707A(list, function1, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m256736z(DemandSurgeTripTrendsSectionFragment.TripTrendsCard tripTrendsCard, Function1 function1) {
        DemandSurgeTripTrendsCardFragment.Action action = tripTrendsCard.getDemandSurgeTripTrendsCardFragment().getAction();
        if (action != null) {
            function1.invoke(new AbstractC7318s.h(action));
        }
        return Unit.f159932a;
    }
}
