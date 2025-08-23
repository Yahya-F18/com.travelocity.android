package md2;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd2.AbstractC7918j1;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21574e;
import ge.EgdsButton;
import ge.EgdsSheet;
import ke.ClientSideAnalytics;
import ke.Image;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import md2.C52056j;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import p254fz.PropertyExploreDestinationQuery;
import p303hz.ExploreCard;
import p303hz.ExploreContent;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pz2.InterfaceC61717d;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qc3.EnumC62203e;
import s72.C68042r;
import tz2.InterfaceC74590v;
import vh2.C77793n;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: LodgingDestinationExplore.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aF\u0010\n\u001a\u00020\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002#\b\u0002\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u00022\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e²\u0006\u000e\u0010\r\u001a\u00020\f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lfz/a$e;", "exploreDestination", "Lkotlin/Function1;", "Lcd2/j1;", "Lkotlin/ParameterName;", "name", "interaction", "", "Lpz2/d;", "neighbourhoodSearchExperiment", "e", "(Lfz/a$e;Lkotlin/jvm/functions/Function1;Lpz2/d;Landroidx/compose/runtime/a;II)V", "", "showNeighborhoodBottomSheet", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: md2.j */
/* loaded from: classes19.dex */
public final class C52056j {

    /* compiled from: LodgingDestinationExplore.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md2.j$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ExploreContent f208076d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f208077e;

        /* renamed from: f */
        public final /* synthetic */ C20475j f208078f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC7918j1, Unit> f208079g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f208080h;

        /* JADX WARN: Multi-variable type inference failed */
        public a(ExploreContent exploreContent, InterfaceC74590v interfaceC74590v, C20475j c20475j, Function1<? super AbstractC7918j1, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f208076d = exploreContent;
            this.f208077e = interfaceC74590v;
            this.f208078f = c20475j;
            this.f208079g = function1;
            this.f208080h = interfaceC53449i1;
        }

        /* renamed from: h */
        public static final Unit m163766h(ExploreContent exploreContent, C20475j c20475j, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1) {
            EgdsSheet egdsSheet;
            EgdsSheet.CloseAnalytics closeAnalytics;
            UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics;
            ExploreContent.Sheet sheet = exploreContent.getSheet();
            if (sheet != null && (egdsSheet = sheet.getEgdsSheet()) != null && (closeAnalytics = egdsSheet.getCloseAnalytics()) != null && (uisPrimeClientSideAnalytics = closeAnalytics.getUisPrimeClientSideAnalytics()) != null) {
                interfaceC74590v.trackEvent(uisPrimeClientSideAnalytics.getReferrerId(), uisPrimeClientSideAnalytics.getLinkName(), vr0.f205000g.getRawValue(), C77793n.m244609E(uisPrimeClientSideAnalytics.m120756c()));
            }
            c20475j.m59708g();
            C52056j.m163762j(interfaceC53449i1, false);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m163767g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1825609824, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.destinationExplore.DestinationExploreCard.<anonymous>.<anonymous> (LodgingDestinationExplore.kt:78)");
            }
            ExploreContent exploreContent = this.f208076d;
            interfaceC3048a.mo12271u(1813661860);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f208076d) | interfaceC3048a.mo12203Q(this.f208077e) | interfaceC3048a.mo12203Q(this.f208078f);
            final ExploreContent exploreContent2 = this.f208076d;
            final C20475j c20475j = this.f208078f;
            final InterfaceC74590v interfaceC74590v = this.f208077e;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f208080h;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: md2.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C52056j.a.m163766h(exploreContent2, c20475j, interfaceC74590v, interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C52040a0.m163711n(exploreContent, (Function0) objMo12199O, this.f208079g, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m163767g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingDestinationExplore.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md2.j$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ExploreCard f208081d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f208082e;

        /* renamed from: f */
        public final /* synthetic */ String f208083f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f208084g;

        /* compiled from: LodgingDestinationExplore.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: md2.j$b$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ ExploreCard f208085d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC74590v f208086e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f208087f;

            public a(ExploreCard exploreCard, InterfaceC74590v interfaceC74590v, InterfaceC53449i1<Boolean> interfaceC53449i1) {
                this.f208085d = exploreCard;
                this.f208086e = interfaceC74590v;
                this.f208087f = interfaceC53449i1;
            }

            /* renamed from: h */
            public static final Unit m163774h(InterfaceC74590v interfaceC74590v, ExploreCard exploreCard, InterfaceC53449i1 interfaceC53449i1) {
                EgdsButton egdsButton;
                EgdsButton.Analytics analytics;
                C52056j.m163762j(interfaceC53449i1, true);
                ExploreCard.Button button = exploreCard.getButton();
                C68042r.m213549l(interfaceC74590v, (button == null || (egdsButton = button.getEgdsButton()) == null || (analytics = egdsButton.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m163775g(InterfaceC3048a interfaceC3048a, int i14) {
                EgdsButton egdsButton;
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(2076701999, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.destinationExplore.DestinationExploreCard.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LodgingDestinationExplore.kt:152)");
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
                C21574e c21574e = C21574e.f74567a;
                int i15 = C21574e.f74568b;
                Modifier modifierM6778d = C1882e.m6778d(modifierM7571f, Color.m13120n(c21574e.m63399a(interfaceC3048a, i15).m11279e(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
                InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
                C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
                final ExploreCard exploreCard = this.f208085d;
                final InterfaceC74590v interfaceC74590v = this.f208086e;
                final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f208087f;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7421b, bVarM12804g, interfaceC3048a, 54);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM6778d);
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
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48493w5(interfaceC3048a, i16)), interfaceC3048a, 0);
                String heading = exploreCard.getHeading();
                if (heading == null) {
                    heading = "";
                }
                EnumC52076d enumC52076d = EnumC52076d.f208150g;
                EnumC52075c enumC52075c = EnumC52075c.f208140k;
                C18465v0.m46468a(heading, new AbstractC52073a.b(enumC52076d, enumC52075c, 0, null, 12, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.b.f208126f << 3, 60);
                String message = exploreCard.getMessage();
                if (message == null) {
                    message = "";
                }
                C18465v0.m46468a(message, new AbstractC52073a.f(EnumC52076d.f208149f, enumC52075c, 0, null, 12, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.f.f208130f << 3, 60);
                C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48128C5(interfaceC3048a, i16)), interfaceC3048a, 0);
                AbstractC82441k.Secondary secondary = new AbstractC82441k.Secondary(EnumC82438h.f340253g);
                boolean zM11289o = c21574e.m63399a(interfaceC3048a, i15).m11289o();
                ExploreCard.Button button = exploreCard.getButton();
                String primary = (button == null || (egdsButton = button.getEgdsButton()) == null) ? null : egdsButton.getPrimary();
                String str = primary == null ? "" : primary;
                interfaceC3048a.mo12271u(311420306);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC74590v) | interfaceC3048a.mo12203Q(exploreCard);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: md2.m
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C52056j.b.a.m163774h(interfaceC74590v, exploreCard, interfaceC53449i1);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                EGDSButtonKt.m45618g(secondary, (Function0) objMo12199O, null, null, str, null, zM11289o, false, false, null, interfaceC3048a, 6, 940);
                C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48493w5(interfaceC3048a, i16)), interfaceC3048a, 0);
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m163775g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public b(ExploreCard exploreCard, InterfaceC74590v interfaceC74590v, String str, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f208081d = exploreCard;
            this.f208082e = interfaceC74590v;
            this.f208083f = str;
            this.f208084g = interfaceC53449i1;
        }

        /* renamed from: i */
        public static final Unit m163770i(ExploreCard exploreCard, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v) {
            ClientSideAnalytics clientSideAnalytics;
            C52056j.m163762j(interfaceC53449i1, true);
            ExploreCard.InteractionAnalytics interactionAnalytics = exploreCard.getInteractionAnalytics();
            if (interactionAnalytics != null && (clientSideAnalytics = interactionAnalytics.getClientSideAnalytics()) != null) {
                InterfaceC74590v.a.m234672f(interfaceC74590v, clientSideAnalytics.getReferrerId(), clientSideAnalytics.getLinkName(), vr0.f205000g.toString(), null, 8, null);
            }
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m163771k(String str, InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241632d0(clearAndSetSemantics, str);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m163772h(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Image image;
            Image image2;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1297239205, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.destinationExplore.DestinationExploreCard.<anonymous>.<anonymous> (LodgingDestinationExplore.kt:125)");
            }
            String strM120541e = null;
            Modifier modifierM7573h = C2043r1.m7573h(C2042r0.m7555a(Modifier.INSTANCE, EnumC2048t0.Min), 0.0f, 1, null);
            C77024i c77024iM241438h = C77024i.m241438h(C77024i.INSTANCE.m241445a());
            interfaceC3048a.mo12271u(1813735010);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f208081d) | interfaceC3048a.mo12203Q(this.f208082e);
            final ExploreCard exploreCard = this.f208081d;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f208084g;
            final InterfaceC74590v interfaceC74590v = this.f208082e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: md2.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C52056j.b.m163770i(exploreCard, interfaceC53449i1, interfaceC74590v);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(modifierM7573h, false, null, c77024iM241438h, (Function0) objMo12199O, 3, null);
            interfaceC3048a.mo12271u(1813752206);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f208083f);
            final String str = this.f208083f;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: md2.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C52056j.b.m163771k(str, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM8471d, (Function1) objMo12199O2);
            InterfaceC3070c interfaceC3070cM12802e = InterfaceC3070c.INSTANCE.m12802e();
            ExploreCard exploreCard2 = this.f208081d;
            InterfaceC74590v interfaceC74590v2 = this.f208082e;
            InterfaceC53449i1<Boolean> interfaceC53449i12 = this.f208084g;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12802e, false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM241495c);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            ExploreCard.Image image3 = exploreCard2.getImage();
            String strM120543g = (image3 == null || (image2 = image3.getImage()) == null) ? null : image2.m120543g();
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote(strM120543g == null ? "" : strM120543g, false, null, false, 14, null);
            AbstractC62205g.FillMaximumSize fillMaximumSize = new AbstractC62205g.FillMaximumSize(0.0f, 1, null);
            EnumC62199a enumC62199a = EnumC62199a.f247568e;
            EGDSImageRoundCorner eGDSImageRoundCorner = new EGDSImageRoundCorner(EnumC62203e.f247605f, null, 2, null);
            EnumC62201c enumC62201c = EnumC62201c.f247587e;
            ExploreCard.Image image4 = exploreCard2.getImage();
            if (image4 != null && (image = image4.getImage()) != null) {
                strM120541e = image.m120541e();
            }
            if (strM120541e == null) {
                strM120541e = "";
            }
            C18399a0.m45666b(remote, null, strM120541e, fillMaximumSize, enumC62199a, eGDSImageRoundCorner, enumC62201c, 0, false, null, null, null, C76975c.m241308e(2076701999, true, new a(exploreCard2, interfaceC74590v2, interfaceC53449i12), interfaceC3048a, 54), interfaceC3048a, 1794048, 384, 3970);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m163772h(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x017f  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m163757e(final p254fz.PropertyExploreDestinationQuery.ExploreDestination r25, kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r26, @org.jetbrains.annotations.NotNull final pz2.InterfaceC61717d r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: md2.C52056j.m163757e(fz.a$e, kotlin.jvm.functions.Function1, pz2.d, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m163758f(AbstractC7918j1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m163759g(ExploreCard exploreCard, InterfaceC74590v interfaceC74590v) {
        ClientSideAnalytics clientSideAnalytics;
        ExploreCard.ImpressionAnalytics impressionAnalytics = exploreCard.getImpressionAnalytics();
        if (impressionAnalytics != null && (clientSideAnalytics = impressionAnalytics.getClientSideAnalytics()) != null) {
            InterfaceC74590v.a.m234672f(interfaceC74590v, clientSideAnalytics.getReferrerId(), clientSideAnalytics.getLinkName(), vr0.f205001h.toString(), null, 8, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m163760h(PropertyExploreDestinationQuery.ExploreDestination exploreDestination, Function1 function1, InterfaceC61717d interfaceC61717d, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m163757e(exploreDestination, function1, interfaceC61717d, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final boolean m163761i(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: j */
    public static final void m163762j(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: k */
    public static final Unit m163763k(PropertyExploreDestinationQuery.ExploreDestination exploreDestination, Function1 function1, InterfaceC61717d interfaceC61717d, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m163757e(exploreDestination, function1, interfaceC61717d, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
