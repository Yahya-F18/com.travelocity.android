package tm2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.lazy.grid.InterfaceC2097b;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import ge.EgdsImageCard;
import hq1.C32718a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import ke.Image;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import ld3.EGDSGridColumn;
import ld3.InterfaceC43633b;
import md0.vr0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pk.ProductLocationImagesSection;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import rz2.C66903q;
import s72.C68042r;
import sb3.EnumC68178c;
import ta3.C72050a;
import tm2.C73753x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xv3.InterfaceC84103o0;

/* compiled from: ProductLocationImageRich.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\b\u001a\u00020\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\b\u0010\t\u001a-\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\f\u0010\r\u001a'\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a/\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a/\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0016\u0010\u0015\u001a\u001b\u0010\u001b\u001a\u00020\u001a*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lpk/o;", "productLocationImagesSection", "Landroidx/compose/ui/Modifier;", "modifier", "", "isTabletMode", "isNativePLVCEnabled", "", PhoneLaunchActivity.TAG, "(Lpk/o;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/runtime/a;II)V", "", "Lld3/b;", "m", "(Lpk/o;ZZLandroidx/compose/runtime/a;I)Ljava/util/List;", "Lpk/o$a;", "imageCardData", "Ltz2/v;", "tracking", "h", "(Lpk/o$a;Landroidx/compose/ui/Modifier;Ltz2/v;Landroidx/compose/runtime/a;I)V", "n", "(Lpk/o;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)Ljava/util/List;", "o", "Lke/n;", "Lmd0/vr0;", ProductTemplateFailureEventKeys.EVENT_TYPE, "Lke/l;", "p", "(Lke/n;Lmd0/vr0;)Lke/l;", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tm2.x */
/* loaded from: classes2.dex */
public final class C73753x {

    /* compiled from: ProductLocationImageRich.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.location.ProductLocationImageRichKt$ProductLocationImageRich$1$1$1", m123675f = "ProductLocationImageRich.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: tm2.x$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f297987d;

        /* renamed from: e */
        public final /* synthetic */ ProductLocationImagesSection f297988e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f297989f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ProductLocationImagesSection productLocationImagesSection, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f297988e = productLocationImagesSection;
            this.f297989f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f297988e, this.f297989f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f297987d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ProductLocationImagesSection.ImpressionAnalytics impressionAnalytics = this.f297988e.getImpressionAnalytics();
            if (impressionAnalytics != null) {
                C68042r.m213549l(this.f297989f, C73753x.m232494p(impressionAnalytics.getClientSideImpressionEventAnalytics(), vr0.f205001h));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProductLocationImageRich.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: tm2.x$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Image f297990d;

        public b(Image image) {
            this.f297990d = image;
        }

        /* renamed from: h */
        public static final Unit m232496h(Image image, InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            if (StringsKt.m130339n0(image.m120541e())) {
                C77035t.m241675z(clearAndSetSemantics);
            } else {
                C77035t.m241632d0(clearAndSetSemantics, image.m120541e());
                C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241448d());
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m232497g(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(365192901, i14, -1, "com.eg.shareduicomponents.product.location.ProductLocationImageRichCard.<anonymous>.<anonymous>.<anonymous> (ProductLocationImageRich.kt:111)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(247485093);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f297990d);
            final Image image = this.f297990d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: tm2.y
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C73753x.b.m232496h(image, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18399a0.m45666b(new AbstractC62206h.Remote(this.f297990d.m120543g(), true, null, false, 12, null), C77028m.m241495c(companion, (Function1) objMo12199O), null, null, C32718a.m96930d(this.f297990d.m120540d(), EnumC62199a.f247569f), null, null, 0, false, null, null, null, null, interfaceC3048a, 0, 0, 8172);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m232497g(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductLocationImageRich.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm2.x$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProductLocationImagesSection f297991d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f297992e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f297993f;

        public c(ProductLocationImagesSection productLocationImagesSection, Modifier modifier, InterfaceC74590v interfaceC74590v) {
            this.f297991d = productLocationImagesSection;
            this.f297992e = modifier;
            this.f297993f = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m232498a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-353433817, i14, -1, "com.eg.shareduicomponents.product.location.getImageRichItemsPhone.<anonymous> (ProductLocationImageRich.kt:168)");
            }
            C73753x.m232486h(this.f297991d.m188732b().get(0), this.f297992e, this.f297993f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m232498a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductLocationImageRich.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: tm2.x$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f297994d;

        /* renamed from: e */
        public final /* synthetic */ ProductLocationImagesSection f297995e;

        /* renamed from: f */
        public final /* synthetic */ int f297996f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f297997g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f297998h;

        /* compiled from: ProductLocationImageRich.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: tm2.x$d$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ ProductLocationImagesSection f297999d;

            /* renamed from: e */
            public final /* synthetic */ int f298000e;

            /* renamed from: f */
            public final /* synthetic */ int f298001f;

            /* renamed from: g */
            public final /* synthetic */ Modifier f298002g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC74590v f298003h;

            public a(ProductLocationImagesSection productLocationImagesSection, int i14, int i15, Modifier modifier, InterfaceC74590v interfaceC74590v) {
                this.f297999d = productLocationImagesSection;
                this.f298000e = i14;
                this.f298001f = i15;
                this.f298002g = modifier;
                this.f298003h = interfaceC74590v;
            }

            /* renamed from: a */
            public final void m232500a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1698371486, i14, -1, "com.eg.shareduicomponents.product.location.getImageRichItemsPhone.<anonymous>.<anonymous>.<anonymous> (ProductLocationImageRich.kt:184)");
                }
                C73753x.m232486h(this.f297999d.m188732b().get(this.f298000e + this.f298001f), this.f298002g, this.f298003h, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m232500a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public d(boolean z14, ProductLocationImagesSection productLocationImagesSection, int i14, Modifier modifier, InterfaceC74590v interfaceC74590v) {
            this.f297994d = z14;
            this.f297995e = productLocationImagesSection;
            this.f297996f = i14;
            this.f297997g = modifier;
            this.f297998h = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m232499a(InterfaceC3048a interfaceC3048a, int i14) {
            float fM48120B5;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-867115776, i14, -1, "com.eg.shareduicomponents.product.location.getImageRichItemsPhone.<anonymous> (ProductLocationImageRich.kt:180)");
            }
            InterfaceC2097b.b bVar = new InterfaceC2097b.b(2);
            interfaceC3048a.mo12271u(80858653);
            IntRange intRange = new IntRange(0, 1);
            ProductLocationImagesSection productLocationImagesSection = this.f297995e;
            int i15 = this.f297996f;
            Modifier modifier = this.f297997g;
            InterfaceC74590v interfaceC74590v = this.f297998h;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(intRange, 10));
            Iterator<Integer> it = intRange.iterator();
            while (it.hasNext()) {
                arrayList.add(new EGDSGridColumn(1, null, C76975c.m241308e(-1698371486, true, new a(productLocationImagesSection, i15, ((IntIterator) it).nextInt(), modifier, interfaceC74590v), interfaceC3048a, 54), 2, null));
            }
            interfaceC3048a.mo12262r();
            if (this.f297994d) {
                interfaceC3048a.mo12271u(80874577);
                fM48120B5 = C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b);
            } else {
                interfaceC3048a.mo12271u(80875409);
                fM48120B5 = C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b);
            }
            interfaceC3048a.mo12262r();
            C72050a.m224847b(bVar, arrayList, null, fM48120B5, null, false, false, null, null, interfaceC3048a, 0, TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m232499a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductLocationImageRich.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm2.x$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProductLocationImagesSection f298004d;

        /* renamed from: e */
        public final /* synthetic */ int f298005e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f298006f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f298007g;

        public e(ProductLocationImagesSection productLocationImagesSection, int i14, Modifier modifier, InterfaceC74590v interfaceC74590v) {
            this.f298004d = productLocationImagesSection;
            this.f298005e = i14;
            this.f298006f = modifier;
            this.f298007g = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m232501a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(717927249, i14, -1, "com.eg.shareduicomponents.product.location.getImageRichItemsTablet.<anonymous> (ProductLocationImageRich.kt:215)");
            }
            C73753x.m232486h(this.f298004d.m188732b().get(this.f298005e - 1), this.f298006f, this.f298007g, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m232501a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductLocationImageRich.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm2.x$f */
    public static final class f implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<InterfaceC43633b> f298008d;

        /* renamed from: e */
        public final /* synthetic */ boolean f298009e;

        public f(List<InterfaceC43633b> list, boolean z14) {
            this.f298008d = list;
            this.f298009e = z14;
        }

        /* renamed from: a */
        public final void m232502a(InterfaceC3048a interfaceC3048a, int i14) {
            float fM48120B5;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1423833229, i14, -1, "com.eg.shareduicomponents.product.location.getImageRichItemsTablet.<anonymous> (ProductLocationImageRich.kt:223)");
            }
            InterfaceC2097b.b bVar = new InterfaceC2097b.b(3);
            List<InterfaceC43633b> list = this.f298008d;
            if (this.f298009e) {
                interfaceC3048a.mo12271u(-1121344621);
                fM48120B5 = C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b);
            } else {
                interfaceC3048a.mo12271u(-1121343789);
                fM48120B5 = C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b);
            }
            interfaceC3048a.mo12262r();
            C72050a.m224847b(bVar, list, null, fM48120B5, null, false, false, null, null, interfaceC3048a, 0, TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m232502a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductLocationImageRich.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: tm2.x$g */
    public static final class g implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProductLocationImagesSection f298010d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f298011e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f298012f;

        /* renamed from: g */
        public final /* synthetic */ boolean f298013g;

        /* compiled from: ProductLocationImageRich.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: tm2.x$g$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ ProductLocationImagesSection.ImageCard f298014d;

            /* renamed from: e */
            public final /* synthetic */ Modifier f298015e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC74590v f298016f;

            public a(ProductLocationImagesSection.ImageCard imageCard, Modifier modifier, InterfaceC74590v interfaceC74590v) {
                this.f298014d = imageCard;
                this.f298015e = modifier;
                this.f298016f = interfaceC74590v;
            }

            /* renamed from: a */
            public final void m232504a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1514972800, i14, -1, "com.eg.shareduicomponents.product.location.getImageRichItemsTablet.<anonymous>.<anonymous>.<anonymous> (ProductLocationImageRich.kt:235)");
                }
                C73753x.m232486h(this.f298014d, this.f298015e, this.f298016f, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m232504a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public g(ProductLocationImagesSection productLocationImagesSection, Modifier modifier, InterfaceC74590v interfaceC74590v, boolean z14) {
            this.f298010d = productLocationImagesSection;
            this.f298011e = modifier;
            this.f298012f = interfaceC74590v;
            this.f298013g = z14;
        }

        /* renamed from: a */
        public final void m232503a(InterfaceC3048a interfaceC3048a, int i14) {
            float fM48120B5;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1988752618, i14, -1, "com.eg.shareduicomponents.product.location.getImageRichItemsTablet.<anonymous> (ProductLocationImageRich.kt:232)");
            }
            interfaceC3048a.mo12271u(-1121335504);
            List listI1 = CollectionsKt.m123336i1(this.f298010d.m188732b(), 2);
            Modifier modifier = this.f298011e;
            InterfaceC74590v interfaceC74590v = this.f298012f;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listI1, 10));
            Iterator it = listI1.iterator();
            while (it.hasNext()) {
                arrayList.add(new EGDSGridColumn(1, null, C76975c.m241308e(1514972800, true, new a((ProductLocationImagesSection.ImageCard) it.next(), modifier, interfaceC74590v), interfaceC3048a, 54), 2, null));
            }
            interfaceC3048a.mo12262r();
            boolean z14 = this.f298013g;
            InterfaceC2097b.b bVar = new InterfaceC2097b.b(2);
            if (z14) {
                interfaceC3048a.mo12271u(-298967566);
                fM48120B5 = C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b);
            } else {
                interfaceC3048a.mo12271u(-298966734);
                fM48120B5 = C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b);
            }
            interfaceC3048a.mo12262r();
            C72050a.m224847b(bVar, arrayList, null, fM48120B5, null, false, false, null, null, interfaceC3048a, 0, TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m232503a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductLocationImageRich.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm2.x$h */
    public static final class h implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSGridColumn> f298017d;

        /* renamed from: e */
        public final /* synthetic */ boolean f298018e;

        public h(List<EGDSGridColumn> list, boolean z14) {
            this.f298017d = list;
            this.f298018e = z14;
        }

        /* renamed from: a */
        public final void m232505a(InterfaceC3048a interfaceC3048a, int i14) {
            float fM48120B5;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1363730104, i14, -1, "com.eg.shareduicomponents.product.location.getImageRichItemsTablet.<anonymous> (ProductLocationImageRich.kt:258)");
            }
            InterfaceC2097b.b bVar = new InterfaceC2097b.b(3);
            List<EGDSGridColumn> list = this.f298017d;
            if (this.f298018e) {
                interfaceC3048a.mo12271u(-1121295405);
                fM48120B5 = C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b);
            } else {
                interfaceC3048a.mo12271u(-1121294573);
                fM48120B5 = C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b);
            }
            interfaceC3048a.mo12262r();
            C72050a.m224847b(bVar, list, null, fM48120B5, null, false, false, null, null, interfaceC3048a, 0, TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m232505a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductLocationImageRich.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm2.x$i */
    public static final class i implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProductLocationImagesSection f298019d;

        /* renamed from: e */
        public final /* synthetic */ int f298020e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f298021f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f298022g;

        public i(ProductLocationImagesSection productLocationImagesSection, int i14, Modifier modifier, InterfaceC74590v interfaceC74590v) {
            this.f298019d = productLocationImagesSection;
            this.f298020e = i14;
            this.f298021f = modifier;
            this.f298022g = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m232506a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1723239891, i14, -1, "com.eg.shareduicomponents.product.location.getImageRichItemsTablet.<anonymous>.<anonymous> (ProductLocationImageRich.kt:250)");
            }
            C73753x.m232486h(this.f298019d.m188732b().get(this.f298020e + 2), this.f298021f, this.f298022g, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m232506a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m232484f(final pk.ProductLocationImagesSection r18, androidx.compose.p019ui.Modifier r19, final boolean r20, final boolean r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tm2.C73753x.m232484f(pk.o, androidx.compose.ui.Modifier, boolean, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m232485g(ProductLocationImagesSection productLocationImagesSection, Modifier modifier, boolean z14, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m232484f(productLocationImagesSection, modifier, z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m232486h(@NotNull final ProductLocationImagesSection.ImageCard imageCardData, @NotNull final Modifier modifier, @NotNull final InterfaceC74590v tracking, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        boolean z14;
        Modifier.Companion companion;
        Intrinsics.checkNotNullParameter(imageCardData, "imageCardData");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2021437673);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(imageCardData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2021437673, i15, -1, "com.eg.shareduicomponents.product.location.ProductLocationImageRichCard (ProductLocationImageRich.kt:93)");
            }
            interfaceC3048aMo12172C.mo12271u(-1679866728);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new Function1() { // from class: tm2.t
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C73753x.m232490l((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(modifier, false, (Function1) objMo12199O, 1, null), "product_location_image_rich_content");
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion3.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            EgdsImageCard.Image image = imageCardData.getEgdsImageCard().getImage();
            final Image image2 = image != null ? image.getImage() : null;
            interfaceC3048aMo12172C.mo12271u(302324967);
            if (image2 == null) {
                z14 = true;
            } else {
                EnumC68178c enumC68178c = EnumC68178c.f272727d;
                Modifier modifierM15206a2 = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "product_location_image_rich_card");
                interfaceC3048aMo12172C.mo12271u(176044092);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(image2) | interfaceC3048aMo12172C.mo12203Q(tracking);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: tm2.u
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C73753x.m232488j(image2, tracking);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(365192901, true, new b(image2), interfaceC3048aMo12172C, 54);
                z14 = true;
                C18436j.m46020j(false, modifierM15206a2, (Function0) objMo12199O2, null, enumC68178c, false, false, false, null, null, interfaceC76973aM241308e, interfaceC3048aMo12172C, 24630, 6, 1000);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion5 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(302369247);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = new Function1() { // from class: tm2.v
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C73753x.m232487i((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(companion5, z14, (Function1) objMo12199O3);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion3.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241497e);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            String title = imageCardData.getEgdsImageCard().getTitle();
            interfaceC3048aMo12172C.mo12271u(176081470);
            if (title == null) {
                companion = companion5;
            } else {
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                companion = companion5;
                C18465v0.m46468a(title, new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null), C3519q2.m15206a(C1998d1.m7352o(companion5, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 5, null), "product_location_image_rich_card_title"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            String subTitle = imageCardData.getEgdsImageCard().getSubTitle();
            interfaceC3048aMo12172C.mo12271u(176096413);
            if (subTitle != null) {
                C18465v0.m46468a(subTitle, new AbstractC52073a.b(null, null, 0, null, 15, null), C3519q2.m15206a(companion, "product_location_image_rich_card_sub_title"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 384, 56);
                Unit unit3 = Unit.f159932a;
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tm2.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73753x.m232489k(imageCardData, modifier, tracking, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m232487i(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m232488j(Image image, InterfaceC74590v interfaceC74590v) {
        Image.ThumbnailClickAnalytics thumbnailClickAnalytics = image.getThumbnailClickAnalytics();
        if (thumbnailClickAnalytics != null) {
            C68042r.m213549l(interfaceC74590v, thumbnailClickAnalytics.getClientSideAnalytics());
        }
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m232489k(ProductLocationImagesSection.ImageCard imageCard, Modifier modifier, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m232486h(imageCard, modifier, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m232490l(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final List<InterfaceC43633b> m232491m(ProductLocationImagesSection productLocationImagesSection, boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048a2;
        List<InterfaceC43633b> listM232492n;
        interfaceC3048a.mo12271u(844716301);
        if (C3049b.m12463J()) {
            C3049b.m12472S(844716301, i14, -1, "com.eg.shareduicomponents.product.location.getImageRichItems (ProductLocationImageRich.kt:79)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(802763691);
            listM232492n = m232493o(productLocationImagesSection, C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), z15, interfaceC3048a, (i14 & 14) | 48 | (i14 & 896), 0);
            interfaceC3048a2 = interfaceC3048a;
            interfaceC3048a2.mo12262r();
        } else {
            interfaceC3048a2 = interfaceC3048a;
            interfaceC3048a2.mo12271u(802882700);
            listM232492n = m232492n(productLocationImagesSection, C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), z15, interfaceC3048a2, (i14 & 14) | 48 | (i14 & 896), 0);
            interfaceC3048a2.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a2.mo12262r();
        return listM232492n;
    }

    /* renamed from: n */
    public static final List<InterfaceC43633b> m232492n(ProductLocationImagesSection productLocationImagesSection, Modifier modifier, boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        ProductLocationImagesSection productLocationImagesSection2;
        interfaceC3048a.mo12271u(1393040858);
        Modifier modifier2 = (i15 & 2) != 0 ? Modifier.INSTANCE : modifier;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1393040858, i14, -1, "com.eg.shareduicomponents.product.location.getImageRichItemsPhone (ProductLocationImageRich.kt:160)");
        }
        ArrayList arrayList = new ArrayList();
        int size = productLocationImagesSection.m188732b().size();
        InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
        interfaceC3048a.mo12271u(766772431);
        if (size <= 0 || size % 2 == 0) {
            productLocationImagesSection2 = productLocationImagesSection;
        } else {
            productLocationImagesSection2 = productLocationImagesSection;
            arrayList.add(new EGDSGridColumn(2, null, C76975c.m241308e(-353433817, true, new c(productLocationImagesSection2, modifier2, tracking), interfaceC3048a, 54), 2, null));
        }
        interfaceC3048a.mo12262r();
        if (1 <= size && size < 6) {
            IntProgression intProgressionM123964B = C41123b.m123964B(C41123b.m123966D(1, size), 2);
            int first = intProgressionM123964B.getFirst();
            int last = intProgressionM123964B.getLast();
            int step = intProgressionM123964B.getStep();
            if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                int i16 = first;
                while (true) {
                    arrayList.add(new EGDSGridColumn(2, null, C76975c.m241308e(-867115776, true, new d(z14, productLocationImagesSection2, size % 2 == 0 ? i16 - 1 : i16, modifier2, tracking), interfaceC3048a, 54), 2, null));
                    if (i16 == last) {
                        break;
                    }
                    i16 += step;
                    productLocationImagesSection2 = productLocationImagesSection;
                }
            }
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return arrayList;
    }

    /* renamed from: o */
    public static final List<InterfaceC43633b> m232493o(ProductLocationImagesSection productLocationImagesSection, Modifier modifier, boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        ProductLocationImagesSection productLocationImagesSection2 = productLocationImagesSection;
        interfaceC3048a.mo12271u(1177274144);
        Modifier modifier2 = (i15 & 2) != 0 ? Modifier.INSTANCE : modifier;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1177274144, i14, -1, "com.eg.shareduicomponents.product.location.getImageRichItemsTablet (ProductLocationImageRich.kt:205)");
        }
        ArrayList arrayList = new ArrayList();
        int size = productLocationImagesSection2.m188732b().size();
        InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
        int i16 = 54;
        boolean z15 = true;
        if (size == 3) {
            interfaceC3048a.mo12271u(1252855564);
            ArrayList arrayList2 = new ArrayList();
            interfaceC3048a.mo12271u(-1622149499);
            if (1 <= size) {
                int i17 = 1;
                while (true) {
                    arrayList2.add(new EGDSGridColumn(1, "inner_" + i17, C76975c.m241308e(717927249, true, new e(productLocationImagesSection2, i17, modifier2, tracking), interfaceC3048a, 54)));
                    if (i17 == size) {
                        break;
                    }
                    i17++;
                }
            }
            interfaceC3048a.mo12262r();
            arrayList.add(new EGDSGridColumn(3, null, C76975c.m241308e(-1423833229, true, new f(arrayList2, z14), interfaceC3048a, 54), 2, null));
            interfaceC3048a.mo12262r();
        } else if (size > 0) {
            interfaceC3048a.mo12271u(1253640887);
            arrayList.add(new EGDSGridColumn(3, null, C76975c.m241308e(1988752618, true, new g(productLocationImagesSection2, modifier2, tracking, z14), interfaceC3048a, 54), 2, null));
            IntProgression intProgressionM123964B = C41123b.m123964B(C41123b.m123966D(2, size), 3);
            int first = intProgressionM123964B.getFirst();
            int last = intProgressionM123964B.getLast();
            int step = intProgressionM123964B.getStep();
            if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                while (true) {
                    interfaceC3048a.mo12271u(-1622101729);
                    IntRange intRangeM123966D = C41123b.m123966D(0, size - 2);
                    ArrayList arrayList3 = new ArrayList(C41064g.m123540y(intRangeM123966D, 10));
                    Iterator<Integer> it = intRangeM123966D.iterator();
                    while (it.hasNext()) {
                        int iNextInt = ((IntIterator) it).nextInt();
                        arrayList3.add(new EGDSGridColumn(1, "inner_" + (iNextInt + 1), C76975c.m241308e(1723239891, true, new i(productLocationImagesSection2, iNextInt, modifier2, tracking), interfaceC3048a, 54)));
                        it = it;
                        i16 = 54;
                        z15 = true;
                        modifier2 = modifier2;
                        productLocationImagesSection2 = productLocationImagesSection;
                    }
                    Modifier modifier3 = modifier2;
                    int i18 = i16;
                    boolean z16 = z15;
                    interfaceC3048a.mo12262r();
                    arrayList.add(new EGDSGridColumn(3, null, C76975c.m241308e(-1363730104, z16, new h(arrayList3, z14), interfaceC3048a, i18), 2, null));
                    if (first == last) {
                        break;
                    }
                    first += step;
                    i16 = i18;
                    z15 = z16;
                    modifier2 = modifier3;
                    productLocationImagesSection2 = productLocationImagesSection;
                }
            }
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1255116983);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return arrayList;
    }

    @NotNull
    /* renamed from: p */
    public static final ClientSideAnalytics m232494p(@NotNull ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics, @NotNull vr0 eventType) {
        Intrinsics.checkNotNullParameter(clientSideImpressionEventAnalytics, "<this>");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        String referrerId = clientSideImpressionEventAnalytics.getReferrerId();
        String linkName = clientSideImpressionEventAnalytics.getLinkName();
        if (linkName == null) {
            linkName = "";
        }
        return new ClientSideAnalytics(linkName, referrerId, eventType);
    }
}
