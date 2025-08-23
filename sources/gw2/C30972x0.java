package gw2;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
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
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18460t;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsExpandoListItemFragment;
import gw2.C30972x0;
import java.util.ArrayList;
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
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import nc3.EGDSExpandoListItem;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import rb0.ManageExternalItemsLearnMoreAction;
import rz2.C66903q;
import s72.C68042r;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: LearnMoreExpandoList.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005*\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0003¢\u0006\u0004\b\b\u0010\t\"\u001e\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\n0\u0005*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\"\u0018\u0010\u0010\u001a\u00020\r*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0013²\u0006\u000e\u0010\u0012\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lrb0/t1;", "content", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lrb0/t1;Landroidx/compose/runtime/a;I)V", "", "Lrb0/t1$b;", "Lnc3/a;", "h", "(Ljava/util/List;Landroidx/compose/runtime/a;I)Ljava/util/List;", "", PhoneLaunchActivity.TAG, "(Lrb0/t1$b;)Ljava/util/List;", "Lge/i3;", "g", "(Lrb0/t1$b;)Lge/i3;", "expandoListItem", "", "expanded", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gw2.x0 */
/* loaded from: classes2.dex */
public final class C30972x0 {

    /* compiled from: LearnMoreExpandoList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gw2.x0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EgdsExpandoListItemFragment f115878d;

        /* renamed from: e */
        public final /* synthetic */ String f115879e;

        public a(EgdsExpandoListItemFragment egdsExpandoListItemFragment, String str) {
            this.f115878d = egdsExpandoListItemFragment;
            this.f115879e = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m92328h(String str, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, str);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m92329g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(282271606, i14, -1, "com.eg.shareduicomponents.trips.tripItems.external.toExpandoListItems.<anonymous>.<anonymous> (LearnMoreExpandoList.kt:67)");
            }
            String collapsedLabel = this.f115878d.getCollapsedLabel();
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(1581484163);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f115879e);
            final String str = this.f115879e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: gw2.w0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C30972x0.a.m92328h(str, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM7573h = C2043r1.m7573h(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C18465v0.m46468a(collapsedLabel, new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null), C3519q2.m15206a(C1998d1.m7352o(modifierM7573h, 0.0f, c18518c.m48120B5(interfaceC3048a, i15), 0.0f, c18518c.m48120B5(interfaceC3048a, i15), 5, null), "learn-more-collapsed-text-tag"), 0, 0, null, interfaceC3048a, AbstractC52073a.d.f208128f << 3, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m92329g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LearnMoreExpandoList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gw2.x0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ManageExternalItemsLearnMoreAction.Expando f115880d;

        public b(ManageExternalItemsLearnMoreAction.Expando expando) {
            this.f115880d = expando;
        }

        /* renamed from: a */
        public final void m92330a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(45653781, i14, -1, "com.eg.shareduicomponents.trips.tripItems.external.toExpandoListItems.<anonymous>.<anonymous> (LearnMoreExpandoList.kt:83)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48136D5(interfaceC3048a, C18518c.f60318b));
            ManageExternalItemsLearnMoreAction.Expando expando = this.f115880d;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a.mo12271u(-1329527797);
            Iterator it = C30972x0.m92321f(expando).iterator();
            while (it.hasNext()) {
                C18465v0.m46468a((String) it.next(), new AbstractC52073a.c(null, null, 0, null, 15, null), C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0, 0, null, interfaceC3048a, (AbstractC52073a.c.f208127f << 3) | 384, 56);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m92330a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: c */
    public static final void m92318c(@NotNull final ManageExternalItemsLearnMoreAction content, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-126243807);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(content) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-126243807, i15, -1, "com.eg.shareduicomponents.trips.tripItems.external.LearnMoreContent (LearnMoreExpandoList.kt:33)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM6667f = ScrollKt.m6667f(C2043r1.m7571f(companion, 0.0f, 1, null), ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6667f);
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
            List<EGDSExpandoListItem> listM92323h = m92323h(content.m199069b(), interfaceC3048aMo12172C, 0);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C18460t.m46397a(listM92323h, C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48144E5(interfaceC3048aMo12172C, i16), 2, null), false, false, false, interfaceC3048aMo12172C, 3072, 20);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gw2.u0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30972x0.m92319d(content, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m92319d(ManageExternalItemsLearnMoreAction manageExternalItemsLearnMoreAction, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m92318c(manageExternalItemsLearnMoreAction, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final List<String> m92321f(ManageExternalItemsLearnMoreAction.Expando expando) {
        return expando.getExpandoTextList().m198926a();
    }

    /* renamed from: g */
    public static final EgdsExpandoListItemFragment m92322g(ManageExternalItemsLearnMoreAction.Expando expando) {
        return expando.getExpandoTextList().getExpando().getEgdsExpandoListItemFragment();
    }

    /* renamed from: h */
    public static final List<EGDSExpandoListItem> m92323h(List<ManageExternalItemsLearnMoreAction.Expando> list, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-241186730);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-241186730, i14, -1, "com.eg.shareduicomponents.trips.tripItems.external.toExpandoListItems (LearnMoreExpandoList.kt:52)");
        }
        final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U()));
        List<ManageExternalItemsLearnMoreAction.Expando> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (ManageExternalItemsLearnMoreAction.Expando expando : list2) {
            final EgdsExpandoListItemFragment egdsExpandoListItemFragmentM92322g = m92322g(expando);
            interfaceC3048a.mo12271u(2145643116);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.valueOf(egdsExpandoListItemFragmentM92322g.getExpanded()), null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(282271606, true, new a(egdsExpandoListItemFragmentM92322g, m92324i(interfaceC53449i1) ? egdsExpandoListItemFragmentM92322g.getExpandedLabel() : egdsExpandoListItemFragmentM92322g.getCollapsedLabel()), interfaceC3048a, 54);
            InterfaceC76973a interfaceC76973aM241308e2 = C76975c.m241308e(45653781, true, new b(expando), interfaceC3048a, 54);
            boolean zM92324i = m92324i(interfaceC53449i1);
            interfaceC3048a.mo12271u(2145692035);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC74590vM234673a) | interfaceC3048a.mo12203Q(egdsExpandoListItemFragmentM92322g);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: gw2.v0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C30972x0.m92326k(interfaceC74590vM234673a, egdsExpandoListItemFragmentM92322g, interfaceC53449i1, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            arrayList.add(new EGDSExpandoListItem(interfaceC76973aM241308e, interfaceC76973aM241308e2, zM92324i, (Function1) objMo12199O2));
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return arrayList;
    }

    /* renamed from: i */
    public static final boolean m92324i(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: j */
    public static final void m92325j(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: k */
    public static final Unit m92326k(InterfaceC74590v interfaceC74590v, EgdsExpandoListItemFragment egdsExpandoListItemFragment, InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m92325j(interfaceC53449i1, z14);
        if (m92324i(interfaceC53449i1)) {
            EgdsExpandoListItemFragment.ExpandAnalytics expandAnalytics = egdsExpandoListItemFragment.getExpandAnalytics();
            C68042r.m213549l(interfaceC74590v, expandAnalytics != null ? expandAnalytics.getClientSideAnalytics() : null);
        } else {
            EgdsExpandoListItemFragment.CollapseAnalytics collapseAnalytics = egdsExpandoListItemFragment.getCollapseAnalytics();
            C68042r.m213549l(interfaceC74590v, collapseAnalytics != null ? collapseAnalytics.getClientSideAnalytics() : null);
        }
        return Unit.f159932a;
    }
}
