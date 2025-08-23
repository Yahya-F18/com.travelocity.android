package k02;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c02.AbstractC7318s;
import c02.C7317r;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import j02.C35901p;
import jo.DiscoveryCard;
import jo.DiscoveryFooter;
import jo.DiscoveryHeading;
import jo.DiscoveryItemsGroup;
import jo.DiscoveryStandardLink;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import m02.ListCollectionDiscoveryStyle;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p02.DiscoveryModuleProperties;
import p396l2.C42759h;
import p658v0.C76975c;
import vq1.ScreenBorderRatio;
import zz1.C89008u;
import zz1.DiscoveryCardsProperties;
import zz1.InterfaceC89010v;

/* compiled from: DiscoveryItemsGroupList.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aI\u0010\r\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Landroidx/compose/foundation/lazy/x;", "", "singleItemsGroupIdentifier", "", "tripId", "Lm02/n2;", "style", "Ljo/y5;", "itemsGroupData", "Lkotlin/Function1;", "Lc02/s;", "", "interaction", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/x;ILjava/lang/String;Lm02/n2;Ljo/y5;Lkotlin/jvm/functions/Function1;)V", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k02.k */
/* loaded from: classes19.dex */
public final class C38580k {

    /* compiled from: DiscoveryItemsGroupList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: k02.k$a */
    public static final class a implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DiscoveryHeading f149204d;

        /* renamed from: e */
        public final /* synthetic */ int f149205e;

        /* renamed from: f */
        public final /* synthetic */ ListCollectionDiscoveryStyle f149206f;

        public a(DiscoveryHeading discoveryHeading, int i14, ListCollectionDiscoveryStyle listCollectionDiscoveryStyle) {
            this.f149204d = discoveryHeading;
            this.f149205e = i14;
            this.f149206f = listCollectionDiscoveryStyle;
        }

        /* renamed from: a */
        public final void m115430a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-497372956, i14, -1, "com.eg.shareduicomponents.discovery.itemsgroup.discoveryItemsGroupList.<anonymous>.<anonymous> (DiscoveryItemsGroupList.kt:24)");
            }
            DiscoveryHeading discoveryHeading = this.f149204d;
            String strValueOf = String.valueOf(this.f149205e);
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 7, null);
            AbstractC52073a titleStyle = this.f149206f.getModuleProperties().getTitleStyle();
            AbstractC52073a subTitleStyle = this.f149206f.getModuleProperties().getSubTitleStyle();
            AbstractC52073a highlightStyle = this.f149206f.getModuleProperties().getHighlightStyle();
            DiscoveryModuleProperties moduleProperties = this.f149206f.getModuleProperties();
            int i15 = AbstractC52073a.f208120e;
            C35901p.m107281h(discoveryHeading, strValueOf, modifierM7352o, titleStyle, subTitleStyle, highlightStyle, false, moduleProperties, 0.0f, 0.0f, 0, interfaceC3048a, (i15 << 9) | (i15 << 12) | (i15 << 15), 0, 1856);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m115430a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DiscoveryItemsGroupList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: k02.k$b */
    public static final class b implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ListCollectionDiscoveryStyle f149207d;

        /* renamed from: e */
        public final /* synthetic */ DiscoveryItemsGroup f149208e;

        /* renamed from: f */
        public final /* synthetic */ String f149209f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC7318s, Unit> f149210g;

        /* JADX WARN: Multi-variable type inference failed */
        public b(ListCollectionDiscoveryStyle listCollectionDiscoveryStyle, DiscoveryItemsGroup discoveryItemsGroup, String str, Function1<? super AbstractC7318s, Unit> function1) {
            this.f149207d = listCollectionDiscoveryStyle;
            this.f149208e = discoveryItemsGroup;
            this.f149209f = str;
            this.f149210g = function1;
        }

        /* renamed from: a */
        public final void m115431a(InterfaceC2082c items, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            Intrinsics.checkNotNullParameter(items, "$this$items");
            if ((i15 & 48) == 0) {
                i16 = i15 | (interfaceC3048a.mo12283y(i14) ? 32 : 16);
            } else {
                i16 = i15;
            }
            if ((i16 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1054019476, i16, -1, "com.eg.shareduicomponents.discovery.itemsgroup.discoveryItemsGroupList.<anonymous> (DiscoveryItemsGroupList.kt:36)");
            }
            DiscoveryCardsProperties cardsProperties = this.f149207d.getCardsProperties();
            DiscoveryCard discoveryCard = this.f149208e.m112619c().get(i14).getDiscoveryCard();
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            InterfaceC89010v.Static r74 = new InterfaceC89010v.Static(c18518c.m48461s5(interfaceC3048a, i17), null);
            Modifier.Companion companion = Modifier.INSTANCE;
            C42759h horizontalPadding = this.f149207d.getModuleProperties().getHorizontalPadding();
            interfaceC3048a.mo12271u(227454875);
            float fM48461s5 = horizontalPadding == null ? c18518c.m48461s5(interfaceC3048a, i17) : horizontalPadding.m134769v();
            interfaceC3048a.mo12262r();
            C42759h horizontalPadding2 = this.f149207d.getModuleProperties().getHorizontalPadding();
            interfaceC3048a.mo12271u(227457691);
            float fM48461s52 = horizontalPadding2 == null ? c18518c.m48461s5(interfaceC3048a, i17) : horizontalPadding2.m134769v();
            interfaceC3048a.mo12262r();
            C42759h cardsVerticalArrangement = i14 != C41063f.m123529p(this.f149208e.m112619c()) ? this.f149207d.getCardsVerticalArrangement() : null;
            interfaceC3048a.mo12271u(227460680);
            float fM48461s53 = cardsVerticalArrangement == null ? c18518c.m48461s5(interfaceC3048a, i17) : cardsVerticalArrangement.m134769v();
            interfaceC3048a.mo12262r();
            C89008u.m279657d(C1998d1.m7352o(companion, fM48461s5, 0.0f, fM48461s52, fM48461s53, 2, null), cardsProperties, discoveryCard, i14, this.f149209f, this.f149210g, null, r74, null, null, interfaceC3048a, ((ScreenBorderRatio.f320522e | AbstractC52073a.f208120e) << 3) | ((i16 << 6) & 7168), 832);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m115431a(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DiscoveryItemsGroupList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: k02.k$c */
    public static final class c implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ListCollectionDiscoveryStyle f149211d;

        /* renamed from: e */
        public final /* synthetic */ DiscoveryStandardLink f149212e;

        /* renamed from: f */
        public final /* synthetic */ int f149213f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC7318s, Unit> f149214g;

        /* JADX WARN: Multi-variable type inference failed */
        public c(ListCollectionDiscoveryStyle listCollectionDiscoveryStyle, DiscoveryStandardLink discoveryStandardLink, int i14, Function1<? super AbstractC7318s, Unit> function1) {
            this.f149211d = listCollectionDiscoveryStyle;
            this.f149212e = discoveryStandardLink;
            this.f149213f = i14;
            this.f149214g = function1;
        }

        /* renamed from: a */
        public final void m115432a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1414986652, i14, -1, "com.eg.shareduicomponents.discovery.itemsgroup.discoveryItemsGroupList.<anonymous>.<anonymous> (DiscoveryItemsGroupList.kt:54)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            float fM48120B5 = c18518c.m48120B5(interfaceC3048a, i15);
            float fM48120B52 = c18518c.m48120B5(interfaceC3048a, i15);
            C42759h horizontalPadding = this.f149211d.getModuleProperties().getHorizontalPadding();
            interfaceC3048a.mo12271u(1496093146);
            float fM48461s5 = horizontalPadding == null ? c18518c.m48461s5(interfaceC3048a, i15) : horizontalPadding.m134769v();
            interfaceC3048a.mo12262r();
            C42759h horizontalPadding2 = this.f149211d.getModuleProperties().getHorizontalPadding();
            interfaceC3048a.mo12271u(1496096090);
            float fM48461s52 = horizontalPadding2 == null ? c18518c.m48461s5(interfaceC3048a, i15) : horizontalPadding2.m134769v();
            interfaceC3048a.mo12262r();
            C38579j.m115410j(this.f149212e, this.f149213f, this.f149214g, C1998d1.m7351n(companion, fM48461s5, fM48120B5, fM48461s52, fM48120B52), interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m115432a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DiscoveryItemsGroupList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: k02.k$d */
    public static final class d implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ListCollectionDiscoveryStyle f149215d;

        /* renamed from: e */
        public final /* synthetic */ DiscoveryFooter f149216e;

        /* renamed from: f */
        public final /* synthetic */ int f149217f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC7318s, Unit> f149218g;

        /* JADX WARN: Multi-variable type inference failed */
        public d(ListCollectionDiscoveryStyle listCollectionDiscoveryStyle, DiscoveryFooter discoveryFooter, int i14, Function1<? super AbstractC7318s, Unit> function1) {
            this.f149215d = listCollectionDiscoveryStyle;
            this.f149216e = discoveryFooter;
            this.f149217f = i14;
            this.f149218g = function1;
        }

        /* renamed from: a */
        public final void m115433a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(396693601, i14, -1, "com.eg.shareduicomponents.discovery.itemsgroup.discoveryItemsGroupList.<anonymous>.<anonymous> (DiscoveryItemsGroupList.kt:69)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            float fM48120B5 = c18518c.m48120B5(interfaceC3048a, i15);
            float fM48120B52 = c18518c.m48120B5(interfaceC3048a, i15);
            C42759h horizontalPadding = this.f149215d.getModuleProperties().getHorizontalPadding();
            interfaceC3048a.mo12271u(1496113146);
            float fM48461s5 = horizontalPadding == null ? c18518c.m48461s5(interfaceC3048a, i15) : horizontalPadding.m134769v();
            interfaceC3048a.mo12262r();
            C42759h horizontalPadding2 = this.f149215d.getModuleProperties().getHorizontalPadding();
            interfaceC3048a.mo12271u(1496116090);
            float fM48461s52 = horizontalPadding2 == null ? c18518c.m48461s5(interfaceC3048a, i15) : horizontalPadding2.m134769v();
            interfaceC3048a.mo12262r();
            C7317r.m30827f(this.f149216e, this.f149217f, this.f149218g, C1998d1.m7351n(companion, fM48461s5, fM48120B5, fM48461s52, fM48120B52), interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m115433a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: a */
    public static final void m115428a(@NotNull InterfaceC2252x interfaceC2252x, int i14, String str, @NotNull ListCollectionDiscoveryStyle style, @NotNull DiscoveryItemsGroup itemsGroupData, @NotNull Function1<? super AbstractC7318s, Unit> interaction) {
        DiscoveryFooter discoveryFooter;
        DiscoveryStandardLink discoveryStandardLink;
        DiscoveryHeading discoveryHeading;
        Intrinsics.checkNotNullParameter(interfaceC2252x, "<this>");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(itemsGroupData, "itemsGroupData");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        DiscoveryItemsGroup.Heading heading = itemsGroupData.getHeading();
        if (heading != null && (discoveryHeading = heading.getDiscoveryHeading()) != null) {
            InterfaceC2252x.m8447f(interfaceC2252x, null, null, C76975c.m241306c(-497372956, true, new a(discoveryHeading, i14, style)), 3, null);
        }
        InterfaceC2252x.m8446e(interfaceC2252x, itemsGroupData.m112619c().size(), null, null, C76975c.m241306c(-1054019476, true, new b(style, itemsGroupData, str, interaction)), 6, null);
        DiscoveryItemsGroup.FooterLink footerLink = itemsGroupData.getFooterLink();
        if (footerLink != null && (discoveryStandardLink = footerLink.getDiscoveryStandardLink()) != null) {
            InterfaceC2252x.m8447f(interfaceC2252x, null, null, C76975c.m241306c(1414986652, true, new c(style, discoveryStandardLink, i14, interaction)), 3, null);
        }
        DiscoveryItemsGroup.Footer footer = itemsGroupData.getFooter();
        if (footer == null || (discoveryFooter = footer.getDiscoveryFooter()) == null) {
            return;
        }
        InterfaceC2252x.m8447f(interfaceC2252x, null, null, C76975c.m241306c(396693601, true, new d(style, discoveryFooter, i14, interaction)), 3, null);
    }

    /* renamed from: b */
    public static /* synthetic */ void m115429b(InterfaceC2252x interfaceC2252x, int i14, String str, ListCollectionDiscoveryStyle listCollectionDiscoveryStyle, DiscoveryItemsGroup discoveryItemsGroup, Function1 function1, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            str = null;
        }
        m115428a(interfaceC2252x, i14, str, listCollectionDiscoveryStyle, discoveryItemsGroup, function1);
    }
}
