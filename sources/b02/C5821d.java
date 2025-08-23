package b02;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import b02.C5821d;
import c02.AbstractC7318s;
import com.expedia.flights.shared.FlightsConstants;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import fo.CategoricalRecommendationsModuleQuery;
import j02.C35901p;
import java.util.List;
import jo.CollectionTabbedCarouselTileFragment;
import jo.CollectionTabbedCarouselTilesBodyFragment;
import jo.DiscoveryHeading;
import jo.DiscoveryIncentivesCollectionHeaderFragment;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import n02.InterfaceC53526a;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p189du.CollectionHeroTile;
import p189du.IncentivesActionLinkFragment;
import p396l2.C42769r;
import p658v0.C76975c;
import uz2.AbstractC76863d;
import v02.C76994k;
import vq1.C78228k;
import vq1.C78233p;
import vq1.ComposableSize;
import vz1.C78616c;
import xb3.EnumC82438h;
import zz1.C88981g0;

/* compiled from: CategoricalRecommendationContainer.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u008f\u0001\u0010\u0014\u001a\u00020\b*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u000b\u001a\u00020\n26\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\n¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\b0\f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u008b\u0001\u0010\u0017\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u000b\u001a\u00020\n26\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\n¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\b0\f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\b0\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a+\u0010\u001f\u001a\u00020\u0019*\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 \u001aG\u0010$\u001a\u00020\u0019*\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010!\u001a\u00020\n2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%\u001a?\u0010(\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)\u001a\u0013\u0010,\u001a\u00020+*\u00020*H\u0002¢\u0006\u0004\b,\u0010-\u001a\u0013\u00100\u001a\u00020/*\u00020.H\u0002¢\u0006\u0004\b0\u00101*\f\b\u0002\u00103\"\u0002022\u000202¨\u00065²\u0006\u000e\u00104\u001a\u00020\"8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/foundation/lazy/x;", "Luz2/d;", "Lfo/a$e;", "catRecsResult", "Lb02/a;", "uiConfiguration", "Lkotlin/Function1;", "Lc02/s;", "", "interaction", "", "selectedCategoryIndex", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "tabsOffset", "onCategorySelected", "Ln02/a;", "onClickStreamEvent", "j", "(Landroidx/compose/foundation/lazy/x;Luz2/d;Lb02/a;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "catRecsData", "k", "(Landroidx/compose/foundation/lazy/x;Lfo/a$e;Lb02/a;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/Modifier;", "Ll2/h;", CarouselElement.JSON_PROPERTY_HORIZONTAL_PADDING, "topPadding", "", "singleButtonIdentifier", "r", "(Landroidx/compose/ui/Modifier;FFLjava/lang/String;)Landroidx/compose/ui/Modifier;", "cardIndex", "Ll2/r;", "layoutSize", "p", "(Landroidx/compose/ui/Modifier;Lfo/a$e;ILkotlin/jvm/functions/Function1;IJ)Landroidx/compose/ui/Modifier;", "Ldu/z0;", "incentivesActionLinkFragment", "o", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ldu/z0;)V", "Ljo/i$b;", "Ldu/c$a;", "s", "(Ljo/i$b;)Ldu/c$a;", "Ljo/e5;", "Ljo/a5;", "t", "(Ljo/e5;)Ljo/a5;", "Lc02/s$i;", "ViewMoreButtonClick", "size", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: b02.d */
/* loaded from: classes19.dex */
public final class C5821d {

    /* compiled from: CategoricalRecommendationContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: b02.d$a */
    public static final class a implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CategoricalRecommendationsModuleQuery.Data f30764d;

        /* renamed from: e */
        public final /* synthetic */ CatRecsUIConfiguration f30765e;

        public a(CategoricalRecommendationsModuleQuery.Data data, CatRecsUIConfiguration catRecsUIConfiguration) {
            this.f30764d = data;
            this.f30765e = catRecsUIConfiguration;
        }

        /* renamed from: a */
        public final void m26324a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1722805986, i14, -1, "com.eg.shareduicomponents.discovery.collectiontabcarouselcontainer.catRecsSuccessContent.<anonymous> (CategoricalRecommendationContainer.kt:87)");
            }
            CategoricalRecommendationsModuleQuery.CollectionHeader collectionHeader = this.f30764d.getCategoricalRecommendationsTabs().getCollectionHeader();
            Unit unit = null;
            DiscoveryIncentivesCollectionHeaderFragment discoveryIncentivesCollectionHeaderFragment = collectionHeader != null ? collectionHeader.getDiscoveryIncentivesCollectionHeaderFragment() : null;
            interfaceC3048a.mo12271u(-234825001);
            if (discoveryIncentivesCollectionHeaderFragment != null) {
                C35901p.m107281h(C5821d.m26323t(discoveryIncentivesCollectionHeaderFragment), "Discovery Heading Container", C3519q2.m15206a(C1998d1.m7352o(this.f30765e.getHeaderModifier(), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b), 7, null), "Discovery Heading Container"), new AbstractC52073a.e(EnumC52076d.f208149f, EnumC52075c.f208135f, 0, null, 12, null), null, null, false, null, 0.0f, 0.0f, 0, interfaceC3048a, (AbstractC52073a.e.f208129f << 9) | 48, 0, 2032);
                unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            if (unit == null) {
                C2049t1.m7612a(this.f30765e.getHeaderModifier(), interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m26324a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CategoricalRecommendationContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: b02.d$b */
    public static final class b implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CategoricalRecommendationsModuleQuery.Data f30766d;

        /* renamed from: e */
        public final /* synthetic */ Function1<InterfaceC53526a, Unit> f30767e;

        /* renamed from: f */
        public final /* synthetic */ int f30768f;

        /* renamed from: g */
        public final /* synthetic */ CatRecsUIConfiguration f30769g;

        /* renamed from: h */
        public final /* synthetic */ Function2<Integer, Integer, Unit> f30770h;

        /* JADX WARN: Multi-variable type inference failed */
        public b(CategoricalRecommendationsModuleQuery.Data data, Function1<? super InterfaceC53526a, Unit> function1, int i14, CatRecsUIConfiguration catRecsUIConfiguration, Function2<? super Integer, ? super Integer, Unit> function2) {
            this.f30766d = data;
            this.f30767e = function1;
            this.f30768f = i14;
            this.f30769g = catRecsUIConfiguration;
            this.f30770h = function2;
        }

        /* renamed from: h */
        public static final Unit m26326h(Function2 function2, int i14) {
            function2.invoke(Integer.valueOf(i14), 1);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m26327g(InterfaceC2082c stickyHeader, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(stickyHeader, "$this$stickyHeader");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2813499, i14, -1, "com.eg.shareduicomponents.discovery.collectiontabcarouselcontainer.catRecsSuccessContent.<anonymous> (CategoricalRecommendationContainer.kt:104)");
            }
            CategoricalRecommendationsModuleQuery.Data data = this.f30766d;
            Function1<InterfaceC53526a, Unit> function1 = this.f30767e;
            int i15 = this.f30768f;
            Modifier tabModifier = this.f30769g.getTabModifier();
            float tabEdgePadding = this.f30769g.getTabEdgePadding();
            interfaceC3048a.mo12271u(-234792859);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f30770h);
            final Function2<Integer, Integer, Unit> function2 = this.f30770h;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: b02.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C5821d.b.m26326h(function2, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C76994k.m241356f(data, function1, i15, tabModifier, tabEdgePadding, (Function1) objMo12199O, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m26327g(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CategoricalRecommendationContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: b02.d$c */
    public static final class c implements Function1<Modifier, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ CategoricalRecommendationsModuleQuery.Data f30771d;

        /* renamed from: e */
        public final /* synthetic */ int f30772e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC53526a, Unit> f30773f;

        /* renamed from: g */
        public final /* synthetic */ int f30774g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<C42769r> f30775h;

        /* compiled from: CategoricalRecommendationContainer.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: b02.d$c$a */
        public static final class a implements Function1<InterfaceC3348w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<C42769r> f30776d;

            public a(InterfaceC53449i1<C42769r> interfaceC53449i1) {
                this.f30776d = interfaceC53449i1;
            }

            /* renamed from: a */
            public final void m26329a(InterfaceC3348w layoutCoordinates) {
                Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
                C5821d.m26317n(this.f30776d, layoutCoordinates.mo14052b());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3348w interfaceC3348w) {
                m26329a(interfaceC3348w);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(CategoricalRecommendationsModuleQuery.Data data, int i14, Function1<? super InterfaceC53526a, Unit> function1, int i15, InterfaceC53449i1<C42769r> interfaceC53449i1) {
            this.f30771d = data;
            this.f30772e = i14;
            this.f30773f = function1;
            this.f30774g = i15;
            this.f30775h = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Modifier invoke(Modifier conditional) {
            Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
            return C5821d.m26319p(C3343t0.m14150a(conditional, new a(this.f30775h)), this.f30771d, this.f30772e, this.f30773f, this.f30774g, C5821d.m26316m(this.f30775h));
        }
    }

    /* compiled from: CategoricalRecommendationContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: b02.d$d */
    public static final class d implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CatRecsUIConfiguration f30777d;

        /* renamed from: e */
        public final /* synthetic */ int f30778e;

        /* renamed from: f */
        public final /* synthetic */ CollectionTabbedCarouselTileFragment.CtaButton f30779f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC7318s, Unit> f30780g;

        /* renamed from: h */
        public final /* synthetic */ Function1<InterfaceC53526a, Unit> f30781h;

        /* JADX WARN: Multi-variable type inference failed */
        public d(CatRecsUIConfiguration catRecsUIConfiguration, int i14, CollectionTabbedCarouselTileFragment.CtaButton ctaButton, Function1<? super AbstractC7318s, Unit> function1, Function1<? super InterfaceC53526a, Unit> function12) {
            this.f30777d = catRecsUIConfiguration;
            this.f30778e = i14;
            this.f30779f = ctaButton;
            this.f30780g = function1;
            this.f30781h = function12;
        }

        /* renamed from: h */
        public static final Unit m26331h(Function1 function1, Function1 function12, CollectionTabbedCarouselTileFragment.CtaButton ctaButton) {
            C5821d.m26318o(function1, function12, ctaButton.getIncentivesActionLinkFragment());
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m26332g(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(965430884, i14, -1, "com.eg.shareduicomponents.discovery.collectiontabcarouselcontainer.catRecsSuccessContent.<anonymous>.<anonymous>.<anonymous> (CategoricalRecommendationContainer.kt:148)");
            }
            Modifier modifierM26321r = C5821d.m26321r(Modifier.INSTANCE, this.f30777d.getListHorizontalPadding(), this.f30777d.getInnerVerticalPadding(), String.valueOf(this.f30778e));
            CollectionHeroTile.CarouselCTAButton carouselCTAButtonM26322s = C5821d.m26322s(this.f30779f);
            EnumC82438h enumC82438h = EnumC82438h.f340254h;
            interfaceC3048a.mo12271u(-865042487);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f30780g) | interfaceC3048a.mo12268t(this.f30781h) | interfaceC3048a.mo12203Q(this.f30779f);
            final Function1<AbstractC7318s, Unit> function1 = this.f30780g;
            final Function1<InterfaceC53526a, Unit> function12 = this.f30781h;
            final CollectionTabbedCarouselTileFragment.CtaButton ctaButton = this.f30779f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: b02.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C5821d.d.m26331h(function1, function12, ctaButton);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C78616c.m246904c(modifierM26321r, carouselCTAButtonM26322s, enumC82438h, false, (Function0) objMo12199O, interfaceC3048a, 384, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m26332g(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: b02.d$e */
    public static final class e extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ Function2 f30782d;

        /* renamed from: e */
        public final /* synthetic */ List f30783e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Function2 function2, List list) {
            super(1);
            this.f30782d = function2;
            this.f30783e = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        @NotNull
        public final Object invoke(int i14) {
            return this.f30782d.invoke(Integer.valueOf(i14), this.f30783e.get(i14));
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: b02.d$f */
    public static final class f extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ List f30784d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(List list) {
            super(1);
            this.f30784d = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            return ((CollectionTabbedCarouselTileFragment.Offer) this.f30784d.get(i14)).get__typename();
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: b02.d$g */
    public static final class g extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f30785d;

        /* renamed from: e */
        public final /* synthetic */ int f30786e;

        /* renamed from: f */
        public final /* synthetic */ Function1 f30787f;

        /* renamed from: g */
        public final /* synthetic */ Function1 f30788g;

        /* renamed from: h */
        public final /* synthetic */ CatRecsUIConfiguration f30789h;

        /* renamed from: i */
        public final /* synthetic */ CategoricalRecommendationsModuleQuery.Data f30790i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(List list, int i14, Function1 function1, Function1 function12, CatRecsUIConfiguration catRecsUIConfiguration, CategoricalRecommendationsModuleQuery.Data data) {
            super(4);
            this.f30785d = list;
            this.f30786e = i14;
            this.f30787f = function1;
            this.f30788g = function12;
            this.f30789h = catRecsUIConfiguration;
            this.f30790i = data;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            if ((i15 & 6) == 0) {
                i16 = i15 | (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2);
            } else {
                i16 = i15;
            }
            if ((i15 & 48) == 0) {
                i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1091073711, i16, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
            }
            Object obj = this.f30785d.get(i14);
            int i17 = i16 & WebSocketProtocol.PAYLOAD_SHORT;
            CollectionTabbedCarouselTileFragment.Offer offer = (CollectionTabbedCarouselTileFragment.Offer) obj;
            interfaceC3048a.mo12271u(1190791594);
            interfaceC3048a.mo12271u(1146790544);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(C42769r.m134841b(C42769r.INSTANCE.m134850a()), null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            String str = this.f30786e + FlightsConstants.MINUS_OPERATOR + i14;
            Function1 function1 = this.f30787f;
            Function1 function12 = this.f30788g;
            Modifier modifierM7352o = C1998d1.m7352o(C1998d1.m7350m(Modifier.INSTANCE, this.f30789h.getListHorizontalPadding(), 0.0f, 2, null), 0.0f, this.f30789h.getInnerVerticalPadding(), 0.0f, 0.0f, 13, null);
            boolean z14 = i14 == 0;
            interfaceC3048a.mo12271u(1146809933);
            boolean zMo12283y = interfaceC3048a.mo12283y(this.f30786e) | interfaceC3048a.mo12203Q(this.f30790i) | interfaceC3048a.mo12268t(this.f30788g) | ((((i16 & 112) ^ 48) > 32 && interfaceC3048a.mo12283y(i14)) || (i16 & 48) == 32);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12283y || objMo12199O2 == companion.m12453a()) {
                c cVar = new c(this.f30790i, this.f30786e, this.f30788g, i14, interfaceC53449i1);
                interfaceC3048a.mo12187I(cVar);
                objMo12199O2 = cVar;
            }
            interfaceC3048a.mo12262r();
            C88981g0.m279589f(i14, str, offer, function1, function12, C78228k.m245701d(modifierM7352o, z14, (Function1) objMo12199O2), interfaceC3048a, (i17 >> 3) & 14);
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* renamed from: j */
    public static final void m26313j(@NotNull InterfaceC2252x interfaceC2252x, @NotNull AbstractC76863d<CategoricalRecommendationsModuleQuery.Data> catRecsResult, @NotNull CatRecsUIConfiguration uiConfiguration, @NotNull Function1<? super AbstractC7318s, Unit> interaction, int i14, @NotNull Function2<? super Integer, ? super Integer, Unit> onCategorySelected, @NotNull Function1<? super InterfaceC53526a, Unit> onClickStreamEvent) {
        Intrinsics.checkNotNullParameter(interfaceC2252x, "<this>");
        Intrinsics.checkNotNullParameter(catRecsResult, "catRecsResult");
        Intrinsics.checkNotNullParameter(uiConfiguration, "uiConfiguration");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(onCategorySelected, "onCategorySelected");
        Intrinsics.checkNotNullParameter(onClickStreamEvent, "onClickStreamEvent");
        if (catRecsResult instanceof AbstractC76863d.Success) {
            m26314k(interfaceC2252x, (CategoricalRecommendationsModuleQuery.Data) ((AbstractC76863d.Success) catRecsResult).mo240752a(), uiConfiguration, interaction, i14, onCategorySelected, onClickStreamEvent);
        } else if (catRecsResult instanceof AbstractC76863d.Loading) {
            InterfaceC2252x.m8447f(interfaceC2252x, null, null, C5825h.f30801a.m26338a(), 3, null);
        }
    }

    /* renamed from: k */
    public static final void m26314k(InterfaceC2252x interfaceC2252x, CategoricalRecommendationsModuleQuery.Data data, CatRecsUIConfiguration catRecsUIConfiguration, Function1<? super AbstractC7318s, Unit> function1, int i14, Function2<? super Integer, ? super Integer, Unit> function2, Function1<? super InterfaceC53526a, Unit> function12) {
        CollectionTabbedCarouselTilesBodyFragment collectionTabbedCarouselTilesBodyFragment;
        List<CollectionTabbedCarouselTilesBodyFragment.Tile> listM112263b;
        CollectionTabbedCarouselTilesBodyFragment.Tile tile;
        CollectionTabbedCarouselTileFragment collectionTabbedCarouselTileFragment;
        InterfaceC2252x.m8447f(interfaceC2252x, "key_catrecs_heading", null, C76975c.m241306c(-1722805986, true, new a(data, catRecsUIConfiguration)), 2, null);
        InterfaceC2252x.m8445d(interfaceC2252x, "key_catrecs_tabs", null, C76975c.m241306c(2813499, true, new b(data, function12, i14, catRecsUIConfiguration, function2)), 2, null);
        CategoricalRecommendationsModuleQuery.CollectionBody collectionBody = data.getCategoricalRecommendationsTabs().getCollectionBody();
        if (collectionBody == null || (collectionTabbedCarouselTilesBodyFragment = collectionBody.getCollectionTabbedCarouselTilesBodyFragment()) == null || (listM112263b = collectionTabbedCarouselTilesBodyFragment.m112263b()) == null || (tile = listM112263b.get(i14)) == null || (collectionTabbedCarouselTileFragment = tile.getCollectionTabbedCarouselTileFragment()) == null) {
            return;
        }
        List<CollectionTabbedCarouselTileFragment.Offer> listM111966d = collectionTabbedCarouselTileFragment.m111966d();
        interfaceC2252x.mo7967j(listM111966d.size(), new e(new Function2() { // from class: b02.b
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C5821d.m26315l(((Integer) obj).intValue(), (CollectionTabbedCarouselTileFragment.Offer) obj2);
            }
        }, listM111966d), new f(listM111966d), C76975c.m241306c(-1091073711, true, new g(listM111966d, i14, function1, function12, catRecsUIConfiguration, data)));
        CollectionTabbedCarouselTileFragment.CtaButton ctaButton = collectionTabbedCarouselTileFragment.getCtaButton();
        if (ctaButton != null) {
            InterfaceC2252x.m8447f(interfaceC2252x, ctaButton.getIncentivesActionLinkFragment().getImpressionAnalytics().getIncentivesAnalytics().getReferrerId(), null, C76975c.m241306c(965430884, true, new d(catRecsUIConfiguration, i14, ctaButton, function1, function12)), 2, null);
        }
    }

    /* renamed from: l */
    public static final Object m26315l(int i14, CollectionTabbedCarouselTileFragment.Offer offer) {
        Intrinsics.checkNotNullParameter(offer, "offer");
        return offer.getDiscoveryIncentivesMediaTileFragment().getCardLink().getIncentivesActionLinkFragment().getImpressionAnalytics().getIncentivesAnalytics().getReferrerId();
    }

    /* renamed from: m */
    public static final long m26316m(InterfaceC53449i1<C42769r> interfaceC53449i1) {
        return interfaceC53449i1.getValue().getPackedValue();
    }

    /* renamed from: n */
    public static final void m26317n(InterfaceC53449i1<C42769r> interfaceC53449i1, long j14) {
        interfaceC53449i1.setValue(C42769r.m134841b(j14));
    }

    /* renamed from: o */
    public static final void m26318o(Function1<? super AbstractC7318s, Unit> function1, Function1<? super InterfaceC53526a, Unit> function12, IncentivesActionLinkFragment incentivesActionLinkFragment) {
        String value = incentivesActionLinkFragment.getResource().getValue();
        IncentivesActionLinkFragment.SelectedAnalytics selectedAnalytics = incentivesActionLinkFragment.getSelectedAnalytics();
        function1.invoke(new AbstractC7318s.i(value, null, selectedAnalytics != null ? selectedAnalytics.getCollectionClickstreamAnalytics() : null));
        IncentivesActionLinkFragment.SelectedAnalytics selectedAnalytics2 = incentivesActionLinkFragment.getSelectedAnalytics();
        function12.invoke(new InterfaceC53526a.k(selectedAnalytics2 != null ? selectedAnalytics2.getCollectionClickstreamAnalytics() : null));
    }

    /* renamed from: p */
    public static final Modifier m26319p(Modifier modifier, final CategoricalRecommendationsModuleQuery.Data data, final int i14, final Function1<? super InterfaceC53526a, Unit> function1, int i15, long j14) {
        return C78233p.m245735z(modifier, "Discovery Product List " + i14 + FlightsConstants.MINUS_OPERATOR + i15, new ComposableSize(C42769r.m134845f(j14), C42769r.m134846g(j14)), false, false, false, null, new Function0() { // from class: b02.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C5821d.m26320q(data, i14, function1);
            }
        }, 60, null);
    }

    /* renamed from: q */
    public static final Unit m26320q(CategoricalRecommendationsModuleQuery.Data data, int i14, Function1 function1) {
        CollectionTabbedCarouselTilesBodyFragment collectionTabbedCarouselTilesBodyFragment;
        List<CollectionTabbedCarouselTilesBodyFragment.Tile> listM112263b;
        CollectionTabbedCarouselTilesBodyFragment.Tile tile;
        CollectionTabbedCarouselTileFragment collectionTabbedCarouselTileFragment;
        CollectionTabbedCarouselTileFragment.ListPresentedAnalytics listPresentedAnalytics;
        CategoricalRecommendationsModuleQuery.CollectionBody collectionBody = data.getCategoricalRecommendationsTabs().getCollectionBody();
        function1.invoke(new InterfaceC53526a.j((collectionBody == null || (collectionTabbedCarouselTilesBodyFragment = collectionBody.getCollectionTabbedCarouselTilesBodyFragment()) == null || (listM112263b = collectionTabbedCarouselTilesBodyFragment.m112263b()) == null || (tile = listM112263b.get(i14)) == null || (collectionTabbedCarouselTileFragment = tile.getCollectionTabbedCarouselTileFragment()) == null || (listPresentedAnalytics = collectionTabbedCarouselTileFragment.getListPresentedAnalytics()) == null) ? null : listPresentedAnalytics.getCollectionClickstreamAnalytics()));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Modifier m26321r(Modifier modifier, float f14, float f15, String str) {
        return C1998d1.m7352o(C3519q2.m15206a(C2043r1.m7573h(modifier, 0.0f, 1, null), "Discovery Cta Button " + str), f14, f15, f14, 0.0f, 8, null);
    }

    /* renamed from: s */
    public static final CollectionHeroTile.CarouselCTAButton m26322s(CollectionTabbedCarouselTileFragment.CtaButton ctaButton) {
        return new CollectionHeroTile.CarouselCTAButton(ctaButton.get__typename(), ctaButton.getIncentivesActionLinkFragment());
    }

    /* renamed from: t */
    public static final DiscoveryHeading m26323t(DiscoveryIncentivesCollectionHeaderFragment discoveryIncentivesCollectionHeaderFragment) {
        return new DiscoveryHeading(discoveryIncentivesCollectionHeaderFragment.getTitle(), discoveryIncentivesCollectionHeaderFragment.getTitle(), null, null, null, null);
    }
}
