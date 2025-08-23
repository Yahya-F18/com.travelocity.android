package gc2;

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
import cd2.AbstractC7918j1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import gc2.C29339e;
import ge.EgdsStandardBadge;
import ge.EgdsStylizedText;
import iq1.C35325f;
import java.util.Iterator;
import java.util.List;
import ke.HttpURI;
import ke.Mark;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p415lq.UIGraphicFragment;
import p519pv.ShoppingButtonFragment;
import p825zx.ShoppingProductJoinListContainer;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qc3.EnumC62202d;
import qc3.EnumC62203e;
import qq1.C62919e0;
import s72.C68042r;
import tz2.InterfaceC74590v;
import vb3.EnumC77608b;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: FlightDetailsCard.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a5\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lgc2/a;", "data", "Lkotlin/Function1;", "Lcd2/j1;", "", "interaction", "Landroidx/compose/ui/Modifier;", "modifier", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lgc2/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lgc2/j;", "selectedBundleProducts", "e", "(Lgc2/j;Landroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gc2.e */
/* loaded from: classes19.dex */
public final class C29339e {

    /* compiled from: FlightDetailsCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gc2.e$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ FlightDetailsCardData f109479d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f109480e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f109481f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC7918j1, Unit> f109482g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(FlightDetailsCardData flightDetailsCardData, Modifier modifier, InterfaceC74590v interfaceC74590v, Function1<? super AbstractC7918j1, Unit> function1) {
            this.f109479d = flightDetailsCardData;
            this.f109480e = modifier;
            this.f109481f = interfaceC74590v;
            this.f109482g = function1;
        }

        /* renamed from: h */
        public static final Unit m87235h(FlightDetailsCardData flightDetailsCardData, InterfaceC74590v interfaceC74590v, Function1 function1) {
            ShoppingProductJoinListContainer.OnShoppingInvokeFunction shoppingJoinListContainerInvokeFunction = flightDetailsCardData.getShoppingJoinListContainerInvokeFunction();
            if (shoppingJoinListContainerInvokeFunction != null) {
                C68042r.m213549l(interfaceC74590v, shoppingJoinListContainerInvokeFunction.getShoppingInvokeFunction().getAnalytics().getClientSideAnalytics());
            }
            ProductActionParamFragment params = flightDetailsCardData.getParams();
            if (params != null) {
                function1.invoke(new AbstractC7918j1.DynamicFlightCardInteraction(params));
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m87236g(InterfaceC3048a interfaceC3048a, int i14) {
            ShoppingButtonFragment actions;
            List<SelectedBundleProducts> listM87246b;
            List<SelectedBundleProducts> listM87246b2;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-617583158, i14, -1, "com.eg.shareduicomponents.lodging.dynamicOffer.flightDetailsCard.FlightDetailsCard.<anonymous> (FlightDetailsCard.kt:67)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7351n = C1998d1.m7351n(companion, c18518c.m48183J4(interfaceC3048a, i15), c18518c.m48183J4(interfaceC3048a, i15), c18518c.m48183J4(interfaceC3048a, i15), c18518c.m48143E4(interfaceC3048a, i15));
            final FlightDetailsCardData flightDetailsCardData = this.f109479d;
            Modifier modifier = this.f109480e;
            final InterfaceC74590v interfaceC74590v = this.f109481f;
            final Function1<AbstractC7918j1, Unit> function1 = this.f109482g;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7351n);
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
            SelectedBundleProductCardFragment cards = flightDetailsCardData.getCards();
            String primary = null;
            C29339e.m87232e((cards == null || (listM87246b2 = cards.m87246b()) == null) ? null : (SelectedBundleProducts) CollectionsKt.m123365x0(listM87246b2, 0), interfaceC3048a, 0);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48120B5(interfaceC3048a, i15)), interfaceC3048a, 0);
            C18436j.m46023m(C2043r1.m7573h(modifier, 0.0f, 1, null), interfaceC3048a, 0);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48120B5(interfaceC3048a, i15)), interfaceC3048a, 0);
            SelectedBundleProductCardFragment cards2 = flightDetailsCardData.getCards();
            C29339e.m87232e((cards2 == null || (listM87246b = cards2.m87246b()) == null) ? null : (SelectedBundleProducts) CollectionsKt.m123365x0(listM87246b, 1), interfaceC3048a, 0);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48128C5(interfaceC3048a, i15)), interfaceC3048a, 0);
            Modifier modifierM15206a = C3519q2.m15206a(companion, "FlightDetailsCardButton");
            SelectedBundleProductCardFragment cards3 = flightDetailsCardData.getCards();
            if (cards3 != null && (actions = cards3.getActions()) != null) {
                primary = actions.getPrimary();
            }
            if (primary == null) {
                primary = "";
            }
            String str = primary;
            AbstractC82441k.Primary primary2 = new AbstractC82441k.Primary(EnumC82438h.f340253g);
            interfaceC3048a.mo12271u(-2138119521);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(flightDetailsCardData) | interfaceC3048a.mo12203Q(interfaceC74590v) | interfaceC3048a.mo12268t(function1);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: gc2.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C29339e.a.m87235h(flightDetailsCardData, interfaceC74590v, function1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            EGDSButtonKt.m45618g(primary2, (Function0) objMo12199O, modifierM15206a, null, str, null, false, false, false, null, interfaceC3048a, 390, 1000);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m87236g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m87230c(@org.jetbrains.annotations.NotNull final gc2.FlightDetailsCardData r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r25, androidx.compose.p019ui.Modifier r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gc2.C29339e.m87230c(gc2.a, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m87231d(FlightDetailsCardData flightDetailsCardData, Function1 function1, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m87230c(flightDetailsCardData, function1, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final void m87232e(final SelectedBundleProducts selectedBundleProducts, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EgdsStylizedText egdsStylizedText;
        C18518c c18518c;
        int i16;
        Mark mark;
        Mark.Url url;
        HttpURI httpURI;
        SelectedBundlePrimarySection primarySection;
        SelectedBundlePrimarySection primarySection2;
        ProductContentsPrimary primary;
        SelectedBundlePrimarySection primarySection3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-448667712);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12203Q(selectedBundleProducts) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-448667712, i15, -1, "com.eg.shareduicomponents.lodging.dynamicOffer.flightDetailsCard.FlightDetailsCardRow (FlightDetailsCard.kt:117)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            EgdsStandardBadge badge = (selectedBundleProducts == null || (primarySection3 = selectedBundleProducts.getPrimarySection()) == null) ? null : primarySection3.getBadge();
            interfaceC3048aMo12172C.mo12271u(-1495614484);
            if (badge != null) {
                C35325f.m105605c(null, badge, EnumC77608b.f316456j, interfaceC3048aMo12172C, 384, 1);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7557A(companion, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            List<EgdsStylizedText> listM87241a = (selectedBundleProducts == null || (primarySection2 = selectedBundleProducts.getPrimarySection()) == null || (primary = primarySection2.getPrimary()) == null) ? null : primary.m87241a();
            interfaceC3048aMo12172C.mo12271u(-1495605507);
            if (listM87241a != null) {
                interfaceC3048aMo12172C.mo12271u(-1495604060);
                Iterator<T> it = listM87241a.iterator();
                while (it.hasNext()) {
                    C62919e0.m195855b(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null), (EgdsStylizedText) it.next(), 0, 0, 0, interfaceC3048aMo12172C, 0, 28);
                }
                interfaceC3048aMo12172C.mo12262r();
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            Modifier.Companion companion3 = Modifier.INSTANCE;
            C18518c c18518c2 = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion3, c18518c2.m48517z5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
            EgdsStylizedText airportCodes = selectedBundleProducts != null ? selectedBundleProducts.getAirportCodes() : null;
            interfaceC3048aMo12172C.mo12271u(1570014772);
            if (airportCodes != null) {
                C62919e0.m195855b(null, airportCodes, 0, 0, 0, interfaceC3048aMo12172C, 0, 29);
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(companion3, c18518c2.m48517z5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
            Modifier modifierM7573h = C2043r1.m7573h(companion3, 0.0f, 1, null);
            InterfaceC3070c.Companion companion4 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion4.m12806i();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a2 = companion5.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b2, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion5.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion5.m14362f());
            C2038p1 c2038p12 = C2038p1.f10238a;
            UIGraphicFragment graphics = selectedBundleProducts != null ? selectedBundleProducts.getGraphics() : null;
            interfaceC3048aMo12172C.mo12271u(-1495583681);
            if (graphics == null) {
                egdsStylizedText = null;
                c18518c = c18518c2;
                i16 = i17;
            } else {
                UIGraphicFragment.OnMark onMark = graphics.getOnMark();
                String value = (onMark == null || (mark = onMark.getMark()) == null || (url = mark.getUrl()) == null || (httpURI = url.getHttpURI()) == null) ? null : httpURI.getValue();
                if (value == null) {
                    value = "";
                }
                InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                egdsStylizedText = null;
                c18518c = c18518c2;
                i16 = i17;
                C18399a0.m45666b(new AbstractC62206h.Remote(value, false, null, false, 12, null), null, null, new AbstractC62205g.SizeValue(c18518c2.m48299Y1(interfaceC3048aMo12172C, i17), c18518c2.m48299Y1(interfaceC3048aMo12172C, i17), null), EnumC62199a.f247572i, new EGDSImageRoundCorner(EnumC62203e.f247605f, C41062e.m123518e(EnumC62202d.f247593d)), EnumC62201c.f247586d, 0, false, null, null, null, null, interfaceC3048a2, 1794048, 0, 8070);
                interfaceC3048aMo12172C = interfaceC3048a2;
                Unit unit4 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7557A(companion3, c18518c.m48120B5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion4.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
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
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion5.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion5.m14362f());
            C2044s c2044s = C2044s.f10280a;
            EgdsStylizedText legDuration = selectedBundleProducts != null ? selectedBundleProducts.getLegDuration() : egdsStylizedText;
            interfaceC3048aMo12172C.mo12271u(-1669144334);
            if (legDuration != null) {
                C62919e0.m195855b(null, legDuration, 0, 0, 0, interfaceC3048aMo12172C, 0, 29);
                Unit unit5 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            EgdsStylizedText airlineName = (selectedBundleProducts == null || (primarySection = selectedBundleProducts.getPrimarySection()) == null) ? egdsStylizedText : primarySection.getAirlineName();
            interfaceC3048aMo12172C.mo12271u(-1669138606);
            if (airlineName != null) {
                C62919e0.m195855b(null, airlineName, 0, 0, 0, interfaceC3048aMo12172C, 0, 29);
                Unit unit6 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            C2049t1.m7612a(InterfaceC2035o1.m7538e(c2038p12, companion3, 1.0f, false, 2, null), interfaceC3048aMo12172C, 0);
            Modifier modifierM7352o = C1998d1.m7352o(companion3, 0.0f, 0.0f, c18518c.m48509y5(interfaceC3048aMo12172C, i16), 0.0f, 11, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion4.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a4 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            Function0<InterfaceC3377c> function0M14357a4 = companion5.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7539a2, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion5.m14358b();
            if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
            }
            C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion5.m14362f());
            EgdsStylizedText stops = selectedBundleProducts != null ? selectedBundleProducts.getStops() : egdsStylizedText;
            interfaceC3048aMo12172C.mo12271u(-1669128590);
            if (stops != null) {
                C62919e0.m195855b(null, stops, 0, 0, 0, interfaceC3048aMo12172C, 0, 29);
                Unit unit7 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            EgdsStylizedText cabinClass = selectedBundleProducts != null ? selectedBundleProducts.getCabinClass() : egdsStylizedText;
            interfaceC3048aMo12172C.mo12271u(-1669123374);
            if (cabinClass != null) {
                C62919e0.m195855b(null, cabinClass, 0, 0, 0, interfaceC3048aMo12172C, 0, 29);
                Unit unit8 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gc2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29339e.m87233f(selectedBundleProducts, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m87233f(SelectedBundleProducts selectedBundleProducts, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m87232e(selectedBundleProducts, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
