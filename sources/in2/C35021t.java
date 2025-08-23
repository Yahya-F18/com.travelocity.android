package in2;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bm2.C6738a;
import com.expedia.cars.utils.Navigation;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import ge.EgdsHeading;
import ge.EgdsParagraph;
import ge.EgdsStylizedText;
import i00.AndroidProductDetailPageReviewsOverviewComponentQuery;
import in2.AbstractC35023u;
import in2.C35021t;
import io.ably.lib.transport.Defaults;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import jn2.C37329a;
import k00.FooterFragment;
import k00.ReviewOverviewEgdsStandardLinkFragment;
import k00.ReviewsCarouselCardFragment;
import kb3.EnumC39133a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma3.C46540c;
import md0.io0;
import md0.um0;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import na3.AbstractC53901a;
import na3.CarouselFreeScrollVisibleItemStyle;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p396l2.C42759h;
import p396l2.C42769r;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qq1.C62919e0;
import qq1.C62931l;
import qq1.C62940u;
import re.EgdsStylizedTextFragment;
import rz2.C66903q;
import s72.C68037m;
import s72.C68038n;
import s72.C68042r;
import sl2.C69229c;
import sl2.C69262m;
import tz2.AbstractC74583o;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vq1.C78233p;
import vq1.ComposableSize;

/* compiled from: ProductReviewsOverviewCarousel.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a3\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t\u001a=\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a+\u0010\u0018\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001aC\u0010\u001e\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a#\u0010\"\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010 H\u0001¢\u0006\u0004\b\"\u0010#\u001a\u0015\u0010&\u001a\u00020%*\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b&\u0010'\u001a\u0017\u0010)\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u001aH\u0003¢\u0006\u0004\b)\u0010*¨\u0006+"}, m122960d2 = {"Li00/a$d;", "data", "Lkotlin/Function1;", "Lin2/u;", "", "reviewsOverviewInteraction", "Ll2/h;", CarouselElement.JSON_PROPERTY_HORIZONTAL_PADDING, "J", "(Li00/a$d;Lkotlin/jvm/functions/Function1;FLandroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "Li00/a$i;", Navigation.NAV_CUSTOMER_RECOMMENDATION, "", "shouldShowSpacingForLegalDisclaimer", "r", "(Landroidx/compose/ui/Modifier;Li00/a$i;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lk00/j0$b;", "footer", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/ui/Modifier;Lk00/j0$b;Landroidx/compose/runtime/a;II)V", "Lk00/j0$a;", "disclaimer", "H", "(Landroidx/compose/ui/Modifier;Lk00/j0$a;ZLandroidx/compose/runtime/a;II)V", "Lk00/c0;", "egdsStandardLinkFragment", "", "itemId", "C", "(Landroidx/compose/ui/Modifier;Lk00/c0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lk00/j0$c;", "heading", "z", "(Landroidx/compose/ui/Modifier;Lk00/j0$c;Landroidx/compose/runtime/a;II)V", "Lre/fu;", "Lmd3/a;", "Q", "(Lre/fu;)Lmd3/a;", "it", "P", "(Lk00/c0;Landroidx/compose/runtime/a;I)Z", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: in2.t */
/* loaded from: classes2.dex */
public final class C35021t {

    /* compiled from: ProductReviewsOverviewCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: in2.t$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AndroidProductDetailPageReviewsOverviewComponentQuery.Item f133496d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f133497e;

        /* renamed from: f */
        public final /* synthetic */ boolean f133498f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC35023u, Unit> f133499g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(AndroidProductDetailPageReviewsOverviewComponentQuery.Item item, Modifier modifier, boolean z14, Function1<? super AbstractC35023u, Unit> function1) {
            this.f133496d = item;
            this.f133497e = modifier;
            this.f133498f = z14;
            this.f133499g = function1;
        }

        /* renamed from: h */
        public static final Unit m104702h(String str, InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241632d0(clearAndSetSemantics, str);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m104703g(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Modifier.Companion companion;
            C18518c c18518c;
            int i16;
            int i17;
            Function1<AbstractC35023u, Unit> function1;
            Unit unit;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a2.mo12268t(it) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-231951954, i15, -1, "com.eg.shareduicomponents.product.reviewsoverview.ProductReviewOverviewItem.<anonymous> (ProductReviewsOverviewCarousel.kt:203)");
            }
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7347j = C1998d1.m7347j(companion2, it);
            AndroidProductDetailPageReviewsOverviewComponentQuery.Item item = this.f133496d;
            Modifier modifier = this.f133497e;
            boolean z14 = this.f133498f;
            Function1<AbstractC35023u, Unit> function12 = this.f133499g;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion3.m12808k(), interfaceC3048a2, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7347j);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            ReviewsCarouselCardFragment reviewsCarouselCardFragment = item.getReviewsCarouselCardFragment();
            interfaceC3048a2.mo12271u(1287122587);
            if (reviewsCarouselCardFragment != null) {
                C35021t.m104700z(C3519q2.m15206a(companion2, "carouselItemHeading"), reviewsCarouselCardFragment.getHeading(), interfaceC3048a2, 6, 0);
                C18518c c18518c2 = C18518c.f60317a;
                int i18 = C18518c.f60318b;
                Modifier modifierM7574i = C2043r1.m7574i(modifier, C42759h.m134762p(c18518c2.m48135D4(interfaceC3048a2, i18) + c18518c2.m48183J4(interfaceC3048a2, i18)));
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion3.m12808k(), interfaceC3048a2, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM7574i);
                Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                final String message = reviewsCarouselCardFragment.getMessage();
                interfaceC3048a2.mo12271u(-918640116);
                if (message == null) {
                    function1 = function12;
                    c18518c = c18518c2;
                    i17 = i18;
                    companion = companion2;
                    i16 = 0;
                    unit = null;
                } else {
                    companion = companion2;
                    Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion2, 0.0f, c18518c2.m48112A5(interfaceC3048a2, i18), 0.0f, 0.0f, 13, null), "CarouselItemMessage");
                    interfaceC3048a2.mo12271u(-1874079824);
                    boolean zMo12268t = interfaceC3048a2.mo12268t(message);
                    Object objMo12199O = interfaceC3048a2.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: in2.s
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C35021t.a.m104702h(message, (InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048a2.mo12187I(objMo12199O);
                    }
                    interfaceC3048a2.mo12262r();
                    c18518c = c18518c2;
                    i16 = 0;
                    i17 = i18;
                    function1 = function12;
                    C62940u.m195924b(C77028m.m241495c(modifierM15206a, (Function1) objMo12199O), null, false, EnumC39133a.f151752j, null, 0, new EgdsParagraph(message, io0.f193082h), interfaceC3048a, 3072, 54);
                    interfaceC3048a2 = interfaceC3048a;
                    unit = Unit.f159932a;
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12271u(-918640396);
                if (unit == null) {
                    C2049t1.m7612a(C2043r1.m7574i(companion, C42759h.m134762p(C42759h.m134762p(c18518c.m48135D4(interfaceC3048a2, i17) + c18518c.m48112A5(interfaceC3048a2, i17)) + c18518c.m48469t5(interfaceC3048a2, i17))), interfaceC3048a2, i16);
                }
                interfaceC3048a2.mo12262r();
                int i19 = i17;
                int i24 = i16;
                Modifier.Companion companion5 = companion;
                C18518c c18518c3 = c18518c;
                Modifier modifierM7352o = C1998d1.m7352o(companion5, 0.0f, c18518c.m48112A5(interfaceC3048a2, i17), 0.0f, 0.0f, 13, null);
                ReviewsCarouselCardFragment.Link link = reviewsCarouselCardFragment.getLink();
                InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                C35021t.m104660C(modifierM7352o, link != null ? link.getReviewOverviewEgdsStandardLinkFragment() : null, reviewsCarouselCardFragment.getId(), function1, interfaceC3048a3, 0, 0);
                interfaceC3048a3.mo12244l();
                C35021t.m104696v(C1998d1.m7352o(C3519q2.m15206a(companion5, "carouselItemFoocarouselItemHeadingter"), 0.0f, c18518c3.m48144E5(interfaceC3048a3, i19), 0.0f, 0.0f, 13, null), item.getReviewsCarouselCardFragment().getFooter(), interfaceC3048a3, i24, i24);
                C35021t.m104665H(C1998d1.m7352o(companion5, 0.0f, c18518c3.m48112A5(interfaceC3048a3, i19), 0.0f, 0.0f, 13, null), item.getReviewsCarouselCardFragment().getDisclaimer(), z14, interfaceC3048a3, 0, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m104703g(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductReviewsOverviewCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: in2.t$b */
    public static final class b implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AndroidProductDetailPageReviewsOverviewComponentQuery.Data f133500d;

        /* renamed from: e */
        public final /* synthetic */ boolean f133501e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC35023u, Unit> f133502f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(AndroidProductDetailPageReviewsOverviewComponentQuery.Data data, boolean z14, Function1<? super AbstractC35023u, Unit> function1) {
            this.f133500d = data;
            this.f133501e = z14;
            this.f133502f = function1;
        }

        /* renamed from: a */
        public final void m104704a(InterfaceC2021k EGDSCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(69117120, i15, -1, "com.eg.shareduicomponents.product.reviewsoverview.ProductReviewsOverviewCarousel.<anonymous>.<anonymous> (ProductReviewsOverviewCarousel.kt:165)");
            }
            AndroidProductDetailPageReviewsOverviewComponentQuery.Item item = (AndroidProductDetailPageReviewsOverviewComponentQuery.Item) CollectionsKt.m123365x0(this.f133500d.getReviewsOverview().getCarousel().m99110b(), i14);
            if (item != null) {
                C35021t.m104692r(C3519q2.m15206a(C2043r1.m7561E(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null), "carouselItem"), item, this.f133501e, this.f133502f, interfaceC3048a, 6, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m104704a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m104658A(ReviewsCarouselCardFragment.Heading heading, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, heading.getEgdsStylizedTextFragment().getText());
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m104659B(Modifier modifier, ReviewsCarouselCardFragment.Heading heading, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m104700z(modifier, heading, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01ae  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m104660C(androidx.compose.p019ui.Modifier r26, final k00.ReviewOverviewEgdsStandardLinkFragment r27, final java.lang.String r28, kotlin.jvm.functions.Function1<? super in2.AbstractC35023u, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in2.C35021t.m104660C(androidx.compose.ui.Modifier, k00.c0, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: D */
    public static final Unit m104661D(AbstractC35023u it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m104662E(ReviewOverviewEgdsStandardLinkFragment reviewOverviewEgdsStandardLinkFragment, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        String accessibility = reviewOverviewEgdsStandardLinkFragment.getAction().getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(clearAndSetSemantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m104663F(ReviewOverviewEgdsStandardLinkFragment reviewOverviewEgdsStandardLinkFragment, InterfaceC74590v interfaceC74590v, ReviewOverviewEgdsStandardLinkFragment reviewOverviewEgdsStandardLinkFragment2, Function1 function1, String str) {
        ReviewOverviewEgdsStandardLinkFragment.OnHttpURI onHttpURI = reviewOverviewEgdsStandardLinkFragment.getAction().getResource().getOnHttpURI();
        if (onHttpURI != null && onHttpURI.getValue() != null) {
            function1.invoke(new AbstractC35023u.ReviewsOverviewShowAllProductReviewsEvent(str));
        }
        C68042r.m213549l(interfaceC74590v, reviewOverviewEgdsStandardLinkFragment2.getAction().getAnalytics().getClientSideAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m104664G(Modifier modifier, ReviewOverviewEgdsStandardLinkFragment reviewOverviewEgdsStandardLinkFragment, String str, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m104660C(modifier, reviewOverviewEgdsStandardLinkFragment, str, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m104665H(Modifier modifier, final ReviewsCarouselCardFragment.Disclaimer disclaimer, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Unit unit;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1942114481);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(disclaimer) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1942114481, i16, -1, "com.eg.shareduicomponents.product.reviewsoverview.ProductReviewOverviewLegalDisclaimerText (ProductReviewsOverviewCarousel.kt:288)");
            }
            interfaceC3048aMo12172C.mo12271u(884463544);
            if (disclaimer == null) {
                unit = null;
            } else {
                C18465v0.m46468a(disclaimer.getEgdsStylizedTextFragment().getText(), m104674Q(disclaimer.getEgdsStylizedTextFragment()), C3519q2.m15206a(modifier, "LegalVerifiedReviewsDisclaimer"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f208120e << 3, 56);
                unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (unit == null) {
                interfaceC3048aMo12172C.mo12271u(884473194);
                if (z14) {
                    C2049t1.m7612a(C2043r1.m7573h(C2043r1.m7574i(modifier, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), 0.0f, 1, null), interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: in2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35021t.m104666I(modifier2, disclaimer, z14, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m104666I(Modifier modifier, ReviewsCarouselCardFragment.Disclaimer disclaimer, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m104665H(modifier, disclaimer, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m104667J(@NotNull AndroidProductDetailPageReviewsOverviewComponentQuery.Data data, @NotNull Function1<? super AbstractC35023u, Unit> function1, final float f14, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        int i16;
        boolean z14;
        InterfaceC2006f1 interfaceC2006f1M7342e;
        LazyListState lazyListState;
        Ref.IntRef intRef;
        InterfaceC74590v interfaceC74590v;
        final InterfaceC53434f1 interfaceC53434f1;
        final InterfaceC53434f1 interfaceC53434f12;
        int i17;
        boolean z15;
        int i18;
        final AndroidProductDetailPageReviewsOverviewComponentQuery.Data data2;
        AndroidProductDetailPageReviewsOverviewComponentQuery.Carousel carousel;
        AndroidProductDetailPageReviewsOverviewComponentQuery.Heading1 heading;
        EgdsStylizedTextFragment egdsStylizedTextFragment;
        String accessibility;
        AndroidProductDetailPageReviewsOverviewComponentQuery.Heading heading2;
        AndroidProductDetailPageReviewsOverviewComponentQuery.Carousel carousel2;
        final Function1<? super AbstractC35023u, Unit> reviewsOverviewInteraction = function1;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(reviewsOverviewInteraction, "reviewsOverviewInteraction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-162176502);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(reviewsOverviewInteraction) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            data2 = data;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-162176502, i15, -1, "com.eg.shareduicomponents.product.reviewsoverview.ProductReviewsOverviewCarousel (ProductReviewsOverviewCarousel.kt:71)");
            }
            LazyListState lazyListStateM7737c = C2079a0.m7737c(0, 0, interfaceC3048aMo12172C, 0, 3);
            Ref.IntRef intRef2 = new Ref.IntRef();
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            boolean zM29135e = C6738a.m29135e((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()));
            interfaceC3048aMo12172C.mo12271u(-259690337);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53434f1 interfaceC53434f13 = (InterfaceC53434f1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-259688705);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53434f1 interfaceC53434f14 = (InterfaceC53434f1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            AndroidProductDetailPageReviewsOverviewComponentQuery.ReviewsOverview reviewsOverview = data.getReviewsOverview();
            List<AndroidProductDetailPageReviewsOverviewComponentQuery.Item> listM99110b = (reviewsOverview == null || (carousel2 = reviewsOverview.getCarousel()) == null) ? null : carousel2.m99110b();
            if (listM99110b != null) {
                List<AndroidProductDetailPageReviewsOverviewComponentQuery.Item> list = listM99110b;
                i16 = 3;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        ReviewsCarouselCardFragment reviewsCarouselCardFragment = ((AndroidProductDetailPageReviewsOverviewComponentQuery.Item) it.next()).getReviewsCarouselCardFragment();
                        if ((reviewsCarouselCardFragment != null ? reviewsCarouselCardFragment.getDisclaimer() : null) != null) {
                            z14 = true;
                            break;
                        }
                    }
                }
            } else {
                i16 = 3;
            }
            z14 = false;
            AndroidProductDetailPageReviewsOverviewComponentQuery.ReviewsOverview reviewsOverview2 = data.getReviewsOverview();
            EgdsStylizedTextFragment egdsStylizedTextFragment2 = (reviewsOverview2 == null || (heading2 = reviewsOverview2.getHeading()) == null) ? null : heading2.getEgdsStylizedTextFragment();
            interfaceC3048aMo12172C.mo12271u(-259677838);
            if (egdsStylizedTextFragment2 == null) {
                lazyListState = lazyListStateM7737c;
                intRef = intRef2;
                interfaceC74590v = interfaceC74590vM234673a;
                interfaceC53434f1 = interfaceC53434f13;
                interfaceC53434f12 = interfaceC53434f14;
                i17 = i16;
                z15 = z14;
                i18 = 2;
            } else {
                if (zM29135e) {
                    interfaceC3048aMo12172C.mo12271u(426927397);
                    C18518c c18518c = C18518c.f60317a;
                    int i19 = C18518c.f60318b;
                    interfaceC2006f1M7342e = C1998d1.m7342e(0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i19), 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i19), 5, null);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(427028581);
                    C18518c c18518c2 = C18518c.f60317a;
                    int i24 = C18518c.f60318b;
                    interfaceC2006f1M7342e = C1998d1.m7342e(0.0f, c18518c2.m48144E5(interfaceC3048aMo12172C, i24), 0.0f, c18518c2.m48120B5(interfaceC3048aMo12172C, i24), 5, null);
                    interfaceC3048aMo12172C.mo12262r();
                }
                if (zM29135e) {
                    interfaceC3048aMo12172C.mo12271u(427176978);
                    i17 = i16;
                    interfaceC53434f12 = interfaceC53434f14;
                    intRef = intRef2;
                    interfaceC74590v = interfaceC74590vM234673a;
                    lazyListState = lazyListStateM7737c;
                    interfaceC53434f1 = interfaceC53434f13;
                    z15 = z14;
                    i18 = 2;
                    C18400a1.m45686b(egdsStylizedTextFragment2.getText(), AbstractC52077e.h.f208223b, C1998d1.m7347j(C3519q2.m15206a(Modifier.INSTANCE, "recentReviews"), interfaceC2006f1M7342e), null, true, null, null, C33519j.INSTANCE.m99530f(), interfaceC3048aMo12172C, (AbstractC52077e.h.f208232k << 3) | 24576, 104);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    lazyListState = lazyListStateM7737c;
                    intRef = intRef2;
                    interfaceC74590v = interfaceC74590vM234673a;
                    interfaceC53434f1 = interfaceC53434f13;
                    interfaceC53434f12 = interfaceC53434f14;
                    i17 = i16;
                    z15 = z14;
                    i18 = 2;
                    interfaceC3048aMo12172C.mo12271u(427552419);
                    EgdsStylizedTextFragment egdsStylizedTextFragment3 = egdsStylizedTextFragment2;
                    C18465v0.m46468a(egdsStylizedTextFragment3.getText(), new AbstractC52073a.e(C68038n.m213519a(egdsStylizedTextFragment3.getWeight()), C68037m.m213518a(egdsStylizedTextFragment3.getTheme()), 0, null, 12, null), C1998d1.m7347j(C3519q2.m15206a(Modifier.INSTANCE, "recentReviews"), interfaceC2006f1M7342e), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.e.f208129f << 3, 56);
                    interfaceC3048aMo12172C.mo12262r();
                }
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-259637729);
            AndroidProductDetailPageReviewsOverviewComponentQuery.ReviewsOverview reviewsOverview3 = data.getReviewsOverview();
            C69229c.m216329c(null, (reviewsOverview3 == null || (carousel = reviewsOverview3.getCarousel()) == null || (heading = carousel.getHeading()) == null || (egdsStylizedTextFragment = heading.getEgdsStylizedTextFragment()) == null || (accessibility = egdsStylizedTextFragment.getAccessibility()) == null || StringsKt.m130339n0(accessibility)) ? null : accessibility, true, interfaceC3048aMo12172C, 384, 1);
            interfaceC3048aMo12172C.mo12262r();
            Integer numValueOf = listM99110b != null ? Integer.valueOf(listM99110b.size()) : null;
            if (numValueOf == null) {
                data2 = data;
                reviewsOverviewInteraction = function1;
            } else {
                int iIntValue = numValueOf.intValue();
                Modifier modifierM15206a = C3519q2.m15206a(C69262m.m216366c(Modifier.INSTANCE, f14), "recentReviewsCarousel");
                interfaceC3048aMo12172C.mo12271u(1676393674);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
                if (objMo12199O3 == companion2.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: in2.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C35021t.m104669L(interfaceC53434f1, interfaceC53434f12, (InterfaceC3348w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM14150a = C3343t0.m14150a(modifierM15206a, (Function1) objMo12199O3);
                ComposableSize composableSize = new ComposableSize(interfaceC53434f12.getIntValue(), interfaceC53434f1.getIntValue());
                interfaceC3048aMo12172C.mo12271u(1676408319);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O4 == companion2.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: in2.j
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C35021t.m104670M();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                data2 = data;
                final LazyListState lazyListState2 = lazyListState;
                final Ref.IntRef intRef3 = intRef;
                final InterfaceC74590v interfaceC74590v2 = interfaceC74590v;
                reviewsOverviewInteraction = function1;
                InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                C46540c.m146582g(iIntValue, C3519q2.m15206a(C78233p.m245735z(modifierM14150a, "recentReviewsCarousel", composableSize, false, false, true, null, (Function0) objMo12199O4, 44, null), "recentReviewsCarousel"), null, null, new CarouselFreeScrollVisibleItemStyle(1, i18, i17), null, new AbstractC53901a.a(f14, f14, f14, null), null, false, false, null, new Function1() { // from class: in2.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C35021t.m104668K(lazyListState2, interfaceC74590v2, data2, intRef3, (List) obj);
                    }
                }, null, null, C76975c.m241308e(69117120, true, new b(data2, z15, function1), interfaceC3048aMo12172C, 54), interfaceC3048a2, (CarouselFreeScrollVisibleItemStyle.f216068d << 12) | (AbstractC53901a.a.f216054e << 18), 24576, 14252);
                interfaceC3048aMo12172C = interfaceC3048a2;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: in2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35021t.m104671N(data2, reviewsOverviewInteraction, f14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final Unit m104668K(LazyListState lazyListState, InterfaceC74590v interfaceC74590v, AndroidProductDetailPageReviewsOverviewComponentQuery.Data data, Ref.IntRef intRef, List it) {
        ReviewsCarouselCardFragment reviewsCarouselCardFragment;
        Intrinsics.checkNotNullParameter(it, "it");
        int iM7712n = lazyListState.m7712n();
        AndroidProductDetailPageReviewsOverviewComponentQuery.Item item = (AndroidProductDetailPageReviewsOverviewComponentQuery.Item) CollectionsKt.m123365x0(data.getReviewsOverview().getCarousel().m99110b(), iM7712n);
        C68042r.m213549l(interfaceC74590v, (item == null || (reviewsCarouselCardFragment = item.getReviewsCarouselCardFragment()) == null) ? null : C37329a.m111571a(reviewsCarouselCardFragment));
        int i14 = intRef.f160326d;
        if (i14 < iM7712n) {
            C68042r.m213549l(interfaceC74590v, C37329a.m111574d(data));
        } else if (i14 > iM7712n) {
            C68042r.m213549l(interfaceC74590v, C37329a.m111573c(data));
        }
        intRef.f160326d = iM7712n;
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m104669L(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w layout) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        interfaceC53434f1.setIntValue(C42769r.m134846g(layout.mo14052b()));
        interfaceC53434f12.setIntValue(C42769r.m134845f(layout.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m104670M() {
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m104671N(AndroidProductDetailPageReviewsOverviewComponentQuery.Data data, Function1 function1, float f14, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m104667J(data, function1, f14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final boolean m104673P(ReviewOverviewEgdsStandardLinkFragment reviewOverviewEgdsStandardLinkFragment, InterfaceC3048a interfaceC3048a, int i14) {
        ReviewOverviewEgdsStandardLinkFragment.OnHttpURI onHttpURI;
        String value;
        interfaceC3048a.mo12271u(-729392017);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-729392017, i14, -1, "com.eg.shareduicomponents.product.reviewsoverview.checkNotEmpty (ProductReviewsOverviewCarousel.kt:371)");
        }
        boolean z14 = reviewOverviewEgdsStandardLinkFragment.getText().length() > 0 && (onHttpURI = reviewOverviewEgdsStandardLinkFragment.getAction().getResource().getOnHttpURI()) != null && (value = onHttpURI.getValue()) != null && value.length() > 0;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }

    /* renamed from: Q */
    public static final AbstractC52073a m104674Q(EgdsStylizedTextFragment egdsStylizedTextFragment) {
        String text = egdsStylizedTextFragment != null ? egdsStylizedTextFragment.getText() : null;
        if (text == null) {
            text = "";
        }
        return C62919e0.m195865l(new EgdsStylizedText(text, egdsStylizedTextFragment != null ? egdsStylizedTextFragment.getTheme() : null, egdsStylizedTextFragment != null ? egdsStylizedTextFragment.getWeight() : null, egdsStylizedTextFragment != null ? egdsStylizedTextFragment.getSize() : null));
    }

    /* renamed from: r */
    public static final void m104692r(Modifier modifier, @NotNull final AndroidProductDetailPageReviewsOverviewComponentQuery.Item review, final boolean z14, @NotNull final Function1<? super AbstractC35023u, Unit> reviewsOverviewInteraction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(review, "review");
        Intrinsics.checkNotNullParameter(reviewsOverviewInteraction, "reviewsOverviewInteraction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(737544684);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(review) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(reviewsOverviewInteraction) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(737544684, i16, -1, "com.eg.shareduicomponents.product.reviewsoverview.ProductReviewOverviewItem (ProductReviewsOverviewCarousel.kt:188)");
            }
            interfaceC3048aMo12172C.mo12271u(-1650852202);
            boolean zMo12203Q = ((i16 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(review);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: in2.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C35021t.m104693s(reviewsOverviewInteraction, review, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifier5 = modifier4;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18436j.m46020j(true, C77028m.m241498f(modifier4, false, (Function1) objMo12199O, 1, null), null, null, null, false, false, false, null, null, C76975c.m241308e(-231951954, true, new a(review, modifier4, z14, reviewsOverviewInteraction), interfaceC3048aMo12172C, 54), interfaceC3048a2, 6, 6, 1020);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: in2.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35021t.m104695u(modifier3, review, z14, reviewsOverviewInteraction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m104693s(final Function1 function1, final AndroidProductDetailPageReviewsOverviewComponentQuery.Item item, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241593B(semantics, null, new Function0() { // from class: in2.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C35021t.m104694t(function1, item));
            }
        }, 1, null);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final boolean m104694t(Function1 function1, AndroidProductDetailPageReviewsOverviewComponentQuery.Item item) {
        ReviewsCarouselCardFragment reviewsCarouselCardFragment = item.getReviewsCarouselCardFragment();
        function1.invoke(new AbstractC35023u.ReviewsOverviewShowAllProductReviewsEvent(reviewsCarouselCardFragment != null ? reviewsCarouselCardFragment.getId() : null));
        return true;
    }

    /* renamed from: u */
    public static final Unit m104695u(Modifier modifier, AndroidProductDetailPageReviewsOverviewComponentQuery.Item item, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m104692r(modifier, item, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m104696v(Modifier modifier, final ReviewsCarouselCardFragment.Footer footer, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1945017146);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(footer) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1945017146, i16, -1, "com.eg.shareduicomponents.product.reviewsoverview.ProductReviewOverviewItemFooter (ProductReviewsOverviewCarousel.kt:258)");
            }
            if (footer != null) {
                FooterFragment footerFragment = footer.getFooterFragment();
                FooterFragment.Primary primary = footerFragment.getPrimary();
                EgdsStylizedTextFragment egdsStylizedTextFragment = primary != null ? primary.getEgdsStylizedTextFragment() : null;
                interfaceC3048aMo12172C.mo12271u(1143013523);
                if (egdsStylizedTextFragment != null) {
                    interfaceC3048aMo12172C.mo12271u(-1401767832);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: in2.c
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C35021t.m104697w((InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    Modifier modifierM241495c = C77028m.m241495c(modifier3, (Function1) objMo12199O);
                    EgdsStylizedTextFragment egdsStylizedTextFragment2 = egdsStylizedTextFragment;
                    C18465v0.m46468a(egdsStylizedTextFragment2.getText(), new AbstractC52073a.c(C68038n.m213519a(egdsStylizedTextFragment2.getWeight()), C68037m.m213518a(egdsStylizedTextFragment2.getTheme()), 0, null, 12, null), modifierM241495c, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                }
                interfaceC3048aMo12172C.mo12262r();
                String text = footerFragment.getText();
                interfaceC3048aMo12172C.mo12271u(1143025619);
                if (text != null) {
                    Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48469t5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                    interfaceC3048aMo12172C.mo12271u(-1401754360);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: in2.d
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C35021t.m104698x((InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C18465v0.m46468a(text, new AbstractC52073a.b(null, null, 0, null, 15, null), C77028m.m241495c(modifierM7352o, (Function1) objMo12199O2), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: in2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35021t.m104699y(modifier3, footer, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m104697w(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241675z(clearAndSetSemantics);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m104698x(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241675z(clearAndSetSemantics);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m104699y(Modifier modifier, ReviewsCarouselCardFragment.Footer footer, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m104696v(modifier, footer, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m104700z(final Modifier modifier, final ReviewsCarouselCardFragment.Heading heading, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(976219542);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(heading) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(976219542, i16, -1, "com.eg.shareduicomponents.product.reviewsoverview.ProductReviewOverviewItemHeading (ProductReviewsOverviewCarousel.kt:347)");
            }
            if (heading != null) {
                interfaceC3048aMo12172C.mo12271u(-1079815264);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(heading);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: in2.q
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C35021t.m104658A(heading, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C62931l.m195906b(C77028m.m241495c(modifier, (Function1) objMo12199O), new EgdsHeading(heading.getEgdsStylizedTextFragment().getText(), um0.f202306m), EnumC39133a.f151749g, null, 0, interfaceC3048aMo12172C, 384, 24);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: in2.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35021t.m104659B(modifier, heading, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
