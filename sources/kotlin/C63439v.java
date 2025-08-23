package kotlin;

import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import hn.DestinationHeadingExpandoPeek;
import hn.DestinationHeadingGallery;
import hn.DestinationHeadingImage;
import ik3.C34874g;
import ik3.PagerState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C63439v;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ly1.C45622e0;
import ly1.C45657t;
import ly1.ExternalDestinationAnalyticsData;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p165d1.C21063i;
import p183dn.DestinationLabels;
import p183dn.DestinationRecommendationAnalytics;
import p244fn.DestinationGuideHeadingQuery;
import p307i2.C33529t;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qc3.EnumC62202d;
import qc3.EnumC62203e;
import ry1.C66870o;
import rz2.C66903q;
import sy1.C71219t;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vq1.C78226i;

/* compiled from: DestinationHeadingComponentContainer.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000e\u001aI\u0010\n\u001a\u00020\u00052\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001af\u0010\u0019\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022!\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00050\u0007H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a5\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001ad\u0010!\u001a\u00020\u00052\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022!\u0010 \u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00050\u0007H\u0003¢\u0006\u0004\b!\u0010\"\u001aZ\u0010'\u001a\u00020\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00072\u0006\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020\b2!\u0010&\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u00050\u0007H\u0003¢\u0006\u0004\b'\u0010(\u001a\u0017\u0010)\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\fH\u0003¢\u0006\u0004\b)\u0010*¨\u0006,²\u0006\u000e\u0010\u0017\u001a\u00020\f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010$\u001a\u00020\b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010+\u001a\u00020\b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lfn/a$e;", "data", "Lly1/f0;", "externalAnalyticsData", "Lkotlin/Function0;", "", "topBar", "Lkotlin/Function1;", "", "onHeadingTitleVisible", "u", "(Lfn/a$e;Lly1/f0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ll2/h;", "carouselHeight", "", "Lhn/k$d;", "imageList", "Ll2/d;", "density", "Lik3/f;", "pagerState", "Lkotlin/ParameterName;", "name", OTUXParamsKeys.OT_UX_HEIGHT, "updateHeightCallback", "s", "(FLjava/util/List;Ll2/d;Lik3/f;Lly1/f0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "boxWidth", "G", "(FFLik3/f;Ljava/util/List;Landroidx/compose/runtime/a;I)V", "", "pageIndex", "updateHeight", "R", "(ILjava/util/List;Ll2/d;FLly1/f0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "dataOfQuery", "isExpand", "newValue", "updateIsExpand", "I", "(Lkotlin/jvm/functions/Function1;Lfn/a$e;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "E", "(FLandroidx/compose/runtime/a;I)V", "isVisible", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qy1.v */
/* loaded from: classes18.dex */
public final class C63439v {

    /* compiled from: DestinationHeadingComponentContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: qy1.v$a */
    public static final class a implements Function3<Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<DestinationHeadingGallery.Item> f253123d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC42755d f253124e;

        /* renamed from: f */
        public final /* synthetic */ float f253125f;

        /* renamed from: g */
        public final /* synthetic */ ExternalDestinationAnalyticsData f253126g;

        /* renamed from: h */
        public final /* synthetic */ Function1<C42759h, Unit> f253127h;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<DestinationHeadingGallery.Item> list, InterfaceC42755d interfaceC42755d, float f14, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, Function1<? super C42759h, Unit> function1) {
            this.f253123d = list;
            this.f253124e = interfaceC42755d;
            this.f253125f = f14;
            this.f253126g = externalDestinationAnalyticsData;
            this.f253127h = function1;
        }

        /* renamed from: h */
        public static final Unit m197548h(Function1 function1, C42759h c42759h) {
            function1.invoke(c42759h);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m197549g(int i14, InterfaceC3048a interfaceC3048a, int i15) {
            if ((i15 & 6) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 4 : 2;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1158168880, i15, -1, "com.eg.shareduicomponents.destination.heading.finalcomponent.DestinationHeadingCarousel.<anonymous> (DestinationHeadingComponentContainer.kt:147)");
            }
            List<DestinationHeadingGallery.Item> list = this.f253123d;
            InterfaceC42755d interfaceC42755d = this.f253124e;
            float f14 = this.f253125f;
            ExternalDestinationAnalyticsData externalDestinationAnalyticsData = this.f253126g;
            interfaceC3048a.mo12271u(-165529329);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f253127h);
            final Function1<C42759h, Unit> function1 = this.f253127h;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: qy1.u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C63439v.a.m197548h(function1, (C42759h) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C63439v.m197511R(i14, list, interfaceC42755d, f14, externalDestinationAnalyticsData, (Function1) objMo12199O, interfaceC3048a, i15 & 14, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m197549g(num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DestinationHeadingComponentContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: qy1.v$b */
    public static final class b implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<DestinationHeadingGallery.Item> f253128d;

        /* renamed from: e */
        public final /* synthetic */ ExternalDestinationAnalyticsData f253129e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<C42759h> f253130f;

        public b(List<DestinationHeadingGallery.Item> list, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, InterfaceC53449i1<C42759h> interfaceC53449i1) {
            this.f253128d = list;
            this.f253129e = externalDestinationAnalyticsData;
            this.f253130f = interfaceC53449i1;
        }

        /* renamed from: h */
        public static final Unit m197551h(InterfaceC53449i1 interfaceC53449i1, C42759h c42759h) {
            C63439v.m197546z(interfaceC53449i1, c42759h.m134769v());
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m197552g(InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(BoxWithConstraints) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-164071949, i14, -1, "com.eg.shareduicomponents.destination.heading.finalcomponent.DestinationHeadingContainer.<anonymous>.<anonymous> (DestinationHeadingComponentContainer.kt:92)");
            }
            PagerState pagerStateM104334a = C34874g.m104334a(0, interfaceC3048a, 0, 1);
            float fMo7530f = BoxWithConstraints.mo7530f();
            float fM197542v = C63439v.m197542v(this.f253130f);
            List<DestinationHeadingGallery.Item> list = this.f253128d;
            ExternalDestinationAnalyticsData externalDestinationAnalyticsData = this.f253129e;
            interfaceC3048a.mo12271u(-1299196765);
            final InterfaceC53449i1<C42759h> interfaceC53449i1 = this.f253130f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: qy1.w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C63439v.b.m197551h(interfaceC53449i1, (C42759h) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C63439v.m197539s(fM197542v, list, null, pagerStateM104334a, externalDestinationAnalyticsData, (Function1) objMo12199O, interfaceC3048a, 196608, 4);
            C63439v.m197500G(C63439v.m197542v(this.f253130f), fMo7530f, pagerStateM104334a, this.f253128d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m197552g(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final InterfaceC53449i1 m197494A() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: B */
    public static final boolean m197495B(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: C */
    public static final void m197496C(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: D */
    public static final Unit m197497D(DestinationGuideHeadingQuery.DestinationHeading destinationHeading, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, Function2 function2, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m197541u(destinationHeading, externalDestinationAnalyticsData, function2, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m197498E(final float f14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1517851185);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12277w(f14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1517851185, i15, -1, "com.eg.shareduicomponents.destination.heading.finalcomponent.DestinationHeadingImageErrorIfEmptyListOnCarousel (DestinationHeadingComponentContainer.kt:320)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(new AbstractC62206h.Remote("", false, null, false, 14, null), C2043r1.m7574i(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), f14), "", null, null, new EGDSImageRoundCorner(EnumC62203e.f247605f, C41062e.m123518e(EnumC62202d.f247599j)), EnumC62201c.f247587e, 0, false, null, null, null, null, interfaceC3048a2, 1769856, 0, 8088);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qy1.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63439v.m197499F(f14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m197499F(float f14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m197498E(f14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m197500G(final float f14, final float f15, final PagerState pagerState, List<DestinationHeadingGallery.Item> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final List<DestinationHeadingGallery.Item> list2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(175668008);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12277w(f14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f15) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(pagerState) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            list2 = list;
            i15 |= interfaceC3048aMo12172C.mo12203Q(list2) ? 2048 : 1024;
        } else {
            list2 = list;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(175668008, i15, -1, "com.eg.shareduicomponents.destination.heading.finalcomponent.DestinationHeadingPagerDotsCarousel (DestinationHeadingComponentContainer.kt:169)");
            }
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7557A(C2043r1.m7574i(Modifier.INSTANCE, f14), f15), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7420a(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 54);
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
            C66870o.m209634o(pagerState, null, list2.size(), list2.size(), 0L, 0L, interfaceC3048aMo12172C, (i15 >> 6) & 14, 50);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qy1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63439v.m197501H(f14, f15, pagerState, list2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m197501H(float f14, float f15, PagerState pagerState, List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m197500G(f14, f15, pagerState, list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m197502I(Function1<? super Boolean, Unit> function1, final DestinationGuideHeadingQuery.DestinationHeading destinationHeading, boolean z14, final Function1<? super Boolean, Unit> function12, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Function1<? super Boolean, Unit> function13;
        int i16;
        final Function1<? super Boolean, Unit> function14;
        long jM47250Tl;
        long jM47544f;
        final boolean z15 = z14;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2123391242);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            function13 = function1;
        } else if ((i14 & 6) == 0) {
            function13 = function1;
            i16 = (interfaceC3048aMo12172C.mo12203Q(function13) ? 4 : 2) | i14;
        } else {
            function13 = function1;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(destinationHeading) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z15) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function14 = function13;
        } else {
            function14 = i17 != 0 ? null : function13;
            if (C3049b.m12463J()) {
                C3049b.m12472S(2123391242, i16, -1, "com.eg.shareduicomponents.destination.heading.finalcomponent.DestinationHeadingTitleAndDescription (DestinationHeadingComponentContainer.kt:243)");
            }
            boolean zM10476a = C2654u.m10476a(interfaceC3048aMo12172C, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM7561E = C2043r1.m7561E(C2043r1.m7573h(C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i18), c18518c.m48144E5(interfaceC3048aMo12172C, i18), c18518c.m48152F5(interfaceC3048aMo12172C, i18), 0.0f, 8, null), 0.0f, 1, null), null, false, 3, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7561E);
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
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48517z5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
            String subtitle = destinationHeading.getSubtitle();
            if (subtitle == null) {
                subtitle = "";
            }
            String str = subtitle;
            AbstractC52073a.b bVar = new AbstractC52073a.b(EnumC52076d.f208150g, null, 0, null, 14, null);
            interfaceC3048aMo12172C.mo12271u(2135632186);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion3.m12453a()) {
                objMo12199O = new Function1() { // from class: qy1.p
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C63439v.m197503J((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(C77028m.m241497e(companion, true, (Function1) objMo12199O), 0.0f, 1, null), "subTitle");
            C33529t.Companion companion4 = C33529t.INSTANCE;
            int i19 = i16;
            C18465v0.m46468a(str, bVar, modifierM15206a, companion4.m99604b(), 1, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 27648, 32);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(2135641358);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
            String title = destinationHeading.getTitle();
            AbstractC52073a.g gVar = new AbstractC52073a.g(EnumC52076d.f208149f, null, 0, null, 14, null);
            interfaceC3048aMo12172C.mo12271u(2135650938);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion3.m12453a()) {
                objMo12199O3 = new Function1() { // from class: qy1.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C63439v.m197506M((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a2 = C3519q2.m15206a(C77028m.m241497e(companion, true, (Function1) objMo12199O3), "title");
            interfaceC3048aMo12172C.mo12271u(2135655236);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC42755d) | ((i19 & 14) == 4);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O4 == companion3.m12453a()) {
                objMo12199O4 = new Function1() { // from class: qy1.r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C63439v.m197507N(interfaceC42755d, function14, interfaceC53449i1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(title, gVar, C3343t0.m14150a(modifierM15206a2, (Function1) objMo12199O4), companion4.m99604b(), 1, null, interfaceC3048aMo12172C, (AbstractC52073a.g.f208131f << 3) | 27648, 32);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
            DestinationLabels destinationLabels = destinationHeading.getDestinationBadges().getDestinationLabels();
            List<DestinationLabels.Badge> listM66692b = destinationLabels.m66692b();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listM66692b.iterator();
            while (it.hasNext()) {
                String text = ((DestinationLabels.Badge) it.next()).getText();
                if (text != null) {
                    arrayList.add(text);
                }
            }
            String accessibility = destinationLabels.getAccessibility();
            if (zM10476a) {
                interfaceC3048aMo12172C.mo12271u(2135689337);
                jM47250Tl = C18516a.f60310a.m47433am(interfaceC3048aMo12172C, C18516a.f60311b);
            } else {
                interfaceC3048aMo12172C.mo12271u(2135690264);
                jM47250Tl = C18516a.f60310a.m47250Tl(interfaceC3048aMo12172C, C18516a.f60311b);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (zM10476a) {
                interfaceC3048aMo12172C.mo12271u(2135692504);
                jM47544f = C18516a.f60310a.m47198Rl(interfaceC3048aMo12172C, C18516a.f60311b);
            } else {
                interfaceC3048aMo12172C.mo12271u(2135693398);
                jM47544f = C18516a.f60310a.m47544f(interfaceC3048aMo12172C, C18516a.f60311b);
            }
            interfaceC3048aMo12172C.mo12262r();
            C45657t.m143868i(arrayList, accessibility, jM47250Tl, jM47544f, interfaceC3048aMo12172C, 0, 0);
            Modifier.Companion companion5 = Modifier.INSTANCE;
            C2049t1.m7612a(C2043r1.m7574i(companion5, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(2135699248);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion6 = InterfaceC3048a.INSTANCE;
            if (objMo12199O5 == companion6.m12453a()) {
                objMo12199O5 = new Function1() { // from class: qy1.s
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C63439v.m197508O((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(companion5, true, (Function1) objMo12199O5);
            interfaceC3048aMo12172C.mo12271u(2135700748);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(destinationHeading);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O6 == companion6.m12453a()) {
                objMo12199O6 = new Function1() { // from class: qy1.t
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C63439v.m197509P(destinationHeading, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM241497e, (Function1) objMo12199O6);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241495c);
            InterfaceC3377c.Companion companion7 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a2 = companion7.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion7.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion7.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion7.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion7.m14362f());
            C2024l c2024l = C2024l.f10204a;
            z15 = z14;
            C71219t.m222783D(destinationHeading, z15, function12, interfaceC3048aMo12172C, (i19 >> 3) & 1022);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qy1.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63439v.m197510Q(function14, destinationHeading, z15, function12, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m197503J(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final boolean m197504K(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: L */
    public static final void m197505L(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: M */
    public static final Unit m197506M(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m197507N(InterfaceC42755d interfaceC42755d, Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        C21063i c21063iM14158c = C3350x.m14158c(coordinates);
        InterfaceC3348w interfaceC3348wMo14055k0 = coordinates.mo14055k0();
        boolean z14 = false;
        int iM134845f = interfaceC3348wMo14055k0 != null ? C42769r.m134845f(interfaceC3348wMo14055k0.mo14052b()) : 0;
        float fM61933r = c21063iM14158c.m61933r() / interfaceC42755d.getDensity();
        float fM61924i = c21063iM14158c.m61924i() / interfaceC42755d.getDensity();
        if (fM61933r < iM134845f && fM61924i > 0.0f) {
            z14 = true;
        }
        if (z14 != m197504K(interfaceC53449i1)) {
            m197505L(interfaceC53449i1, z14);
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(m197504K(interfaceC53449i1)));
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m197508O(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m197509P(DestinationGuideHeadingQuery.DestinationHeading destinationHeading, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, String.valueOf(destinationHeading.getDescription()));
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m197510Q(Function1 function1, DestinationGuideHeadingQuery.DestinationHeading destinationHeading, boolean z14, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m197502I(function1, destinationHeading, z14, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final void m197511R(int i14, final List<DestinationHeadingGallery.Item> list, final InterfaceC42755d interfaceC42755d, final float f14, final ExternalDestinationAnalyticsData externalDestinationAnalyticsData, final Function1<? super C42759h, Unit> function1, InterfaceC3048a interfaceC3048a, final int i15, final int i16) {
        int i17;
        int i18;
        int i19;
        InterfaceC3048a interfaceC3048a2;
        final int i24;
        DestinationHeadingGallery.Impression impression;
        DestinationHeadingGallery.Image image;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1300248943);
        int i25 = i16 & 1;
        if (i25 != 0) {
            i18 = i15 | 6;
            i17 = i14;
        } else if ((i15 & 6) == 0) {
            i17 = i14;
            i18 = (interfaceC3048aMo12172C.mo12283y(i17) ? 4 : 2) | i15;
        } else {
            i17 = i14;
            i18 = i15;
        }
        if ((i16 & 2) != 0) {
            i18 |= 48;
        } else if ((i15 & 48) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i16 & 4) != 0) {
            i18 |= 384;
        } else if ((i15 & 384) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12268t(interfaceC42755d) ? 256 : 128;
        }
        if ((i16 & 8) != 0) {
            i18 |= 3072;
        } else if ((i15 & 3072) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12277w(f14) ? 2048 : 1024;
        }
        if ((i16 & 16) != 0) {
            i18 |= 24576;
        } else if ((i15 & 24576) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12268t(externalDestinationAnalyticsData) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 32) != 0) {
            i18 |= 196608;
        } else if ((i15 & 196608) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 131072 : 65536;
        }
        if ((74899 & i18) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            i24 = i17;
        } else {
            int i26 = i25 != 0 ? 0 : i17;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1300248943, i18, -1, "com.eg.shareduicomponents.destination.heading.finalcomponent.PagerContentImageCarousel (DestinationHeadingComponentContainer.kt:194)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            DestinationHeadingGallery.OnDestinationImageGalleryItem onDestinationImageGalleryItem = list.size() > i26 ? list.get(i26).getOnDestinationImageGalleryItem() : null;
            DestinationHeadingImage destinationHeadingImage = (onDestinationImageGalleryItem == null || (image = onDestinationImageGalleryItem.getImage()) == null) ? null : image.getDestinationHeadingImage();
            String url = destinationHeadingImage != null ? destinationHeadingImage.getUrl() : null;
            String str = url == null ? "" : url;
            String description = destinationHeadingImage != null ? destinationHeadingImage.getDescription() : null;
            String str2 = description != null ? description : "";
            final DestinationRecommendationAnalytics destinationRecommendationAnalytics = (onDestinationImageGalleryItem == null || (impression = onDestinationImageGalleryItem.getImpression()) == null) ? null : impression.getDestinationRecommendationAnalytics();
            interfaceC3048aMo12172C.mo12271u(-2104087833);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3143y();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C3143y c3143y = (C3143y) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-2104084179);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: qy1.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C63439v.m197512S((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7561E = C2043r1.m7561E(C77028m.m241497e(companion2, true, (Function1) objMo12199O2), null, false, 3, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7561E);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            if (!list.isEmpty() || str.length() > 0) {
                interfaceC3048aMo12172C.mo12271u(2126829243);
                Modifier modifierM7573h = C2043r1.m7573h(companion2, 0.0f, 1, null);
                interfaceC3048aMo12172C.mo12271u(207158357);
                boolean z14 = ((458752 & i18) == 131072) | ((i18 & 896) == 256);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: qy1.i
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C63439v.m197513T(function1, interfaceC42755d, (InterfaceC3348w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM14150a = C3343t0.m14150a(modifierM7573h, (Function1) objMo12199O3);
                String strValueOf = String.valueOf(destinationRecommendationAnalytics != null ? destinationRecommendationAnalytics.getReferrerId() : null);
                interfaceC3048aMo12172C.mo12271u(207164215);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(destinationRecommendationAnalytics) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | ((i18 & 57344) == 16384);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: qy1.j
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C63439v.m197514U(destinationRecommendationAnalytics, interfaceC74590vM234673a, externalDestinationAnalyticsData);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                i19 = i26;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18399a0.m45666b(new AbstractC62206h.Remote(str, false, null, false, 14, null), FocusableKt.m6657c(C3144z.m13102a(C78226i.m245677h(modifierM14150a, strValueOf, false, false, (Function0) objMo12199O4, 6, null), c3143y), false, null, 3, null), str2, new AbstractC62205g.FillMaximumSize(0.0f, 1, null), EnumC62199a.f247573j, null, null, 0, false, null, null, null, null, interfaceC3048a2, 12607488, 0, 8032);
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(2127727840);
                m197498E(f14, interfaceC3048aMo12172C, (i18 >> 9) & 14);
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                i19 = i26;
            }
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            i24 = i19;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qy1.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63439v.m197515V(i24, list, interfaceC42755d, f14, externalDestinationAnalyticsData, function1, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: S */
    public static final Unit m197512S(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final Unit m197513T(Function1 function1, InterfaceC42755d interfaceC42755d, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(C42759h.m134760k(interfaceC42755d.mo6764w(C42769r.m134845f(it.mo14052b()))));
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m197514U(DestinationRecommendationAnalytics destinationRecommendationAnalytics, InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData) {
        if (destinationRecommendationAnalytics != null) {
            C45622e0.m143640A1(interfaceC74590v, destinationRecommendationAnalytics, externalDestinationAnalyticsData);
        }
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m197515V(int i14, List list, InterfaceC42755d interfaceC42755d, float f14, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m197511R(i14, list, interfaceC42755d, f14, externalDestinationAnalyticsData, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x017f  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m197539s(float r24, java.util.List<hn.DestinationHeadingGallery.Item> r25, p396l2.InterfaceC42755d r26, final ik3.PagerState r27, final ly1.ExternalDestinationAnalyticsData r28, final kotlin.jvm.functions.Function1<? super p396l2.C42759h, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C63439v.m197539s(float, java.util.List, l2.d, ik3.f, ly1.f0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m197540t(float f14, List list, InterfaceC42755d interfaceC42755d, PagerState pagerState, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m197539s(f14, list, interfaceC42755d, pagerState, externalDestinationAnalyticsData, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0155  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m197541u(final p244fn.DestinationGuideHeadingQuery.DestinationHeading r30, final ly1.ExternalDestinationAnalyticsData r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r32, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 722
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C63439v.m197541u(fn.a$e, ly1.f0, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: v */
    public static final float m197542v(InterfaceC53449i1<C42759h> interfaceC53449i1) {
        return interfaceC53449i1.getValue().m134769v();
    }

    /* renamed from: w */
    public static final Unit m197543w(DestinationGuideHeadingQuery.DestinationHeading destinationHeading, InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        DestinationHeadingExpandoPeek.ExpandAnalytics expandAnalytics;
        DestinationHeadingExpandoPeek.CollapseAnalytics collapseAnalytics;
        m197496C(interfaceC53449i1, z14);
        DestinationGuideHeadingQuery.ExpandoPeek expandoPeek = destinationHeading.getExpandoPeek();
        DestinationRecommendationAnalytics destinationRecommendationAnalytics = null;
        DestinationHeadingExpandoPeek destinationHeadingExpandoPeek = expandoPeek != null ? expandoPeek.getDestinationHeadingExpandoPeek() : null;
        if (m197495B(interfaceC53449i1)) {
            if (destinationHeadingExpandoPeek != null && (collapseAnalytics = destinationHeadingExpandoPeek.getCollapseAnalytics()) != null) {
                destinationRecommendationAnalytics = collapseAnalytics.getDestinationRecommendationAnalytics();
            }
        } else if (destinationHeadingExpandoPeek != null && (expandAnalytics = destinationHeadingExpandoPeek.getExpandAnalytics()) != null) {
            destinationRecommendationAnalytics = expandAnalytics.getDestinationRecommendationAnalytics();
        }
        if (destinationRecommendationAnalytics != null) {
            C45622e0.m143640A1(interfaceC74590v, destinationRecommendationAnalytics, externalDestinationAnalyticsData);
        }
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m197544x(DestinationRecommendationAnalytics destinationRecommendationAnalytics, InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData) {
        if (destinationRecommendationAnalytics != null) {
            C45622e0.m143640A1(interfaceC74590v, destinationRecommendationAnalytics, externalDestinationAnalyticsData);
        }
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m197545y(DestinationGuideHeadingQuery.DestinationHeading destinationHeading, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, Function2 function2, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m197541u(destinationHeading, externalDestinationAnalyticsData, function2, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m197546z(InterfaceC53449i1<C42759h> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(C42759h.m134760k(f14));
    }
}
