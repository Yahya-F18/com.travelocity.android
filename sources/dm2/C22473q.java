package dm2;

import androidx.compose.p019ui.C3274k;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bm2.C6738a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import db3.C21571b;
import dm2.C22473q;
import du3.C23268a;
import eb3.C24469a;
import fm2.AbstractC27554c;
import gb3.C29279h;
import ge.EgdsOverlayButton;
import gm2.EnumC30359m;
import gm2.EnumC30361o;
import gm2.MainProductGalleryData;
import gm2.NavigationIconData;
import gm2.ProductFullGalleryConfig;
import gm2.ProductFullGalleryData;
import gm2.ProductGalleryAnalyticsData;
import gm2.ProductGallerySignal;
import hm2.C32394b;
import hz2.C33416e;
import im2.C34963z;
import java.util.Iterator;
import java.util.List;
import kotlin.C20520z;
import kotlin.C53512x1;
import kotlin.FullScreenDialogData;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ProductIdentifierInput;
import nd3.AbstractC54951c;
import nd3.AbstractC54976y;
import nd3.EGDSToolBarActionElement;
import nd3.EnumC54971t;
import nd3.EnumC54973v;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p453ns.EgdsToolbarActionButton;
import p453ns.ProductCategorizedContent;
import p453ns.ProductCategorizedImages;
import p453ns.ProductDialogToolbar;
import p453ns.ProductScrollToButton;
import p658v0.C76975c;
import rz2.C66903q;
import s72.C68042r;
import tz2.AbstractC74583o;
import tz2.C74592x;
import vj0.InterfaceC77835d;
import xv3.InterfaceC84103o0;
import yl2.C85702b;

/* compiled from: ProductFullGallery.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0085\u0001\u0010\u0016\u001a\u00020\u00122\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0014\u0010\u0007\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00102\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u008d\u0001\u0010\u001a\u001a\u00020\u00122\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0014\u0010\u0007\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001aI\u0010&\u001a\u00020\u00122\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u001c2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010!\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'\u001aE\u0010,\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010)\u001a\u00020(2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00120\u00142\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014H\u0003¢\u0006\u0004\b,\u0010-\u001a!\u0010/\u001a\u0004\u0018\u00010\b2\u0006\u0010.\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b/\u00100\"(\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u00068"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lgm2/k;", "data", "Ln0/d3;", "Luz2/d;", "Lmo/a$b;", "ugcdata", "", "productId", "Lns/s;", "toolbarData", "Lgm2/j;", "config", "Lmd0/jx2;", "productIdentifierInput", "Lkotlin/Function1;", "Lfm2/c;", "", "actionHandler", "Lkotlin/Function0;", "onToolbarBackPress", "x", "(Landroidx/compose/ui/Modifier;Lgm2/k;Ln0/d3;Ljava/lang/String;Lns/s;Lgm2/j;Lmd0/jx2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Ll2/h;", "reserveButtonHeightDp", "o", "(Landroidx/compose/ui/Modifier;Lgm2/k;Ln0/d3;Ljava/lang/String;Lns/s;Lkotlin/jvm/functions/Function0;Lgm2/j;FLmd0/jx2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "imageSize", "imageIndex", "Lgm2/o;", "listType", "filterSelection", "Lvj0/d;", "signalProvider", "Lgm2/l$a;", "interaction", "H", "(IILgm2/o;Ljava/lang/String;Lvj0/d;Lgm2/l$a;)V", "Lgm2/f;", "navigationIconData", "toolbarBackPress", "changeListGrid", "C", "(Lns/s;Lgm2/o;Lgm2/f;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "elementId", "F", "(Ljava/lang/String;Lns/s;)Ljava/lang/String;", "Ln0/i1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/i1;", "G", "()Ln0/i1;", "J", "(Ln0/i1;)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dm2.q */
/* loaded from: classes2.dex */
public final class C22473q {

    /* renamed from: a */
    public static InterfaceC53449i1<EnumC30361o> f77660a;

    /* compiled from: ProductFullGallery.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dm2.q$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProductFullGalleryConfig f77661d;

        /* renamed from: e */
        public final /* synthetic */ List<ProductCategorizedImages.CategoryContent> f77662e;

        /* renamed from: f */
        public final /* synthetic */ int f77663f;

        /* renamed from: g */
        public final /* synthetic */ C20520z f77664g;

        /* renamed from: h */
        public final /* synthetic */ ProductFullGalleryData f77665h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AbstractC27554c, Unit> f77666i;

        /* compiled from: ProductFullGallery.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: dm2.q$a$a, reason: collision with other inner class name */
        public static final class C89635a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ ProductFullGalleryConfig f77667d;

            /* renamed from: e */
            public final /* synthetic */ List<ProductCategorizedImages.CategoryContent> f77668e;

            /* renamed from: f */
            public final /* synthetic */ int f77669f;

            /* renamed from: g */
            public final /* synthetic */ C20520z f77670g;

            /* renamed from: h */
            public final /* synthetic */ ProductFullGalleryData f77671h;

            /* renamed from: i */
            public final /* synthetic */ Function1<AbstractC27554c, Unit> f77672i;

            /* JADX WARN: Multi-variable type inference failed */
            public C89635a(ProductFullGalleryConfig productFullGalleryConfig, List<ProductCategorizedImages.CategoryContent> list, int i14, C20520z c20520z, ProductFullGalleryData productFullGalleryData, Function1<? super AbstractC27554c, Unit> function1) {
                this.f77667d = productFullGalleryConfig;
                this.f77668e = list;
                this.f77669f = i14;
                this.f77670g = c20520z;
                this.f77671h = productFullGalleryData;
                this.f77672i = function1;
            }

            /* renamed from: i */
            public static final Unit m65692i(C20520z c20520z) {
                c20520z.m59847g();
                return Unit.f159932a;
            }

            /* renamed from: k */
            public static final Unit m65693k(C20520z c20520z, Function1 function1, AbstractC27554c action) {
                Intrinsics.checkNotNullParameter(action, "action");
                if (action instanceof AbstractC27554c.e) {
                    c20520z.m59847g();
                }
                function1.invoke(action);
                return Unit.f159932a;
            }

            /* renamed from: h */
            public final void m65694h(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(706244930, i14, -1, "com.eg.shareduicomponents.product.gallery.GalleryFullScreenView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductFullGallery.kt:227)");
                }
                boolean isPinchToZoomEnabled = this.f77667d.getIsPinchToZoomEnabled();
                List<ProductCategorizedImages.CategoryContent> list = this.f77668e;
                int i15 = this.f77669f;
                interfaceC3048a.mo12271u(81616936);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f77670g);
                final C20520z c20520z = this.f77670g;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: dm2.o
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C22473q.a.C89635a.m65692i(c20520z);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                Function0 function0 = (Function0) objMo12199O;
                interfaceC3048a.mo12262r();
                ProductFullGalleryData productFullGalleryData = this.f77671h;
                interfaceC3048a.mo12271u(81619848);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f77670g) | interfaceC3048a.mo12268t(this.f77672i);
                final C20520z c20520z2 = this.f77670g;
                final Function1<AbstractC27554c, Unit> function1 = this.f77672i;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: dm2.p
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C22473q.a.C89635a.m65693k(c20520z2, function1, (AbstractC27554c) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C34963z.m104528v(null, list, i15, isPinchToZoomEnabled, function0, productFullGalleryData, (Function1) objMo12199O2, interfaceC3048a, 0, 1);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m65694h(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(ProductFullGalleryConfig productFullGalleryConfig, List<ProductCategorizedImages.CategoryContent> list, int i14, C20520z c20520z, ProductFullGalleryData productFullGalleryData, Function1<? super AbstractC27554c, Unit> function1) {
            this.f77661d = productFullGalleryConfig;
            this.f77662e = list;
            this.f77663f = i14;
            this.f77664g = c20520z;
            this.f77665h = productFullGalleryData;
            this.f77666i = function1;
        }

        /* renamed from: a */
        public final void m65689a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1198000613, i14, -1, "com.eg.shareduicomponents.product.gallery.GalleryFullScreenView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductFullGallery.kt:226)");
            }
            C24469a.m72288b(C21571b.m63344a(interfaceC3048a, 0), null, false, C76975c.m241308e(706244930, true, new C89635a(this.f77661d, this.f77662e, this.f77663f, this.f77664g, this.f77665h, this.f77666i), interfaceC3048a, 54), interfaceC3048a, 3072, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m65689a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductFullGallery.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.gallery.ProductFullGalleryKt$ProductFullGallery$3$1", m123675f = "ProductFullGallery.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: dm2.q$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f77673d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC27554c, Unit> f77674e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super AbstractC27554c, Unit> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f77674e = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f77674e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f77673d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f77674e.invoke(new AbstractC27554c.f(false));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProductFullGallery.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dm2.q$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f77675a;

        static {
            int[] iArr = new int[EnumC30361o.values().length];
            try {
                iArr[EnumC30361o.f113618e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC30361o.f113617d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f77675a = iArr;
        }
    }

    /* renamed from: A */
    public static final Unit m65653A(ProductScrollToButton productScrollToButton, Function1 function1, boolean z14) {
        C68042r.m213549l(C74592x.m234673a(C33416e.f126056a.m99027j()), C32394b.m95942b(productScrollToButton, false));
        function1.invoke(AbstractC27554c.e.f101413a);
        function1.invoke(new AbstractC27554c.f(z14));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m65654B(Modifier modifier, ProductFullGalleryData productFullGalleryData, InterfaceC53426d3 interfaceC53426d3, String str, ProductDialogToolbar productDialogToolbar, ProductFullGalleryConfig productFullGalleryConfig, ProductIdentifierInput productIdentifierInput, Function1 function1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m65686x(modifier, productFullGalleryData, interfaceC53426d3, str, productDialogToolbar, productFullGalleryConfig, productIdentifierInput, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m65655C(final ProductDialogToolbar productDialogToolbar, EnumC30361o enumC30361o, final NavigationIconData navigationIconData, final Function0<Unit> function0, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EnumC30361o enumC30361o2;
        NavigationIconData navigationIconData2;
        Function0<Unit> function03;
        Function0<Unit> function04;
        int i16;
        String strM65658F;
        InterfaceC3048a interfaceC3048a2;
        ProductDialogToolbar.Icon icon;
        Icon icon2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1438844687);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(productDialogToolbar) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            enumC30361o2 = enumC30361o;
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC30361o2) ? 32 : 16;
        } else {
            enumC30361o2 = enumC30361o;
        }
        if ((i14 & 384) == 0) {
            navigationIconData2 = navigationIconData;
            i15 |= interfaceC3048aMo12172C.mo12268t(navigationIconData2) ? 256 : 128;
        } else {
            navigationIconData2 = navigationIconData;
        }
        if ((i14 & 3072) == 0) {
            function03 = function0;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function03) ? 2048 : 1024;
        } else {
            function03 = function0;
        }
        if ((i14 & 24576) == 0) {
            function04 = function02;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function04) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            function04 = function02;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1438844687, i15, -1, "com.eg.shareduicomponents.product.gallery.ProductGalleryDialogToolbar (ProductFullGallery.kt:297)");
            }
            interfaceC3048aMo12172C.mo12271u(-227556471);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(productDialogToolbar) | ((i15 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                int[] iArr = c.f77675a;
                int i17 = iArr[enumC30361o2.ordinal()];
                if (i17 == 1) {
                    i16 = C18515R.drawable.icon__view_list;
                } else {
                    if (i17 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i16 = C18515R.drawable.icon__apps;
                }
                AbstractC54951c.Icon icon3 = new AbstractC54951c.Icon(i16);
                int i18 = iArr[enumC30361o2.ordinal()];
                if (i18 == 1) {
                    strM65658F = m65658F(EnumC30359m.f113610f.getValue(), productDialogToolbar);
                } else {
                    if (i18 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    strM65658F = m65658F(EnumC30359m.f113609e.getValue(), productDialogToolbar);
                }
                objMo12199O = C41062e.m123518e(new EGDSToolBarActionElement("listgrid", icon3, null, strM65658F, null, false, function04, 36, null));
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            List list = (List) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            boolean zM29135e = C6738a.m29135e((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()));
            AbstractC54976y.b bVar = new AbstractC54976y.b(EnumC54973v.f217488e);
            EnumC54971t icon4 = navigationIconData2.getIcon();
            if (icon4 == null) {
                icon4 = zM29135e ? EnumC54971t.f217476f : EnumC54971t.f217475e;
            }
            Modifier modifierM15206a = C3519q2.m15206a(C3274k.m13892a(Modifier.INSTANCE, Float.MAX_VALUE), "fullGalleryToolbar");
            String description = null;
            String title = productDialogToolbar != null ? productDialogToolbar.getTitle() : null;
            if (title == null) {
                title = "";
            }
            String contentDescription = navigationIconData2.getContentDescription();
            if (productDialogToolbar != null && (icon = productDialogToolbar.getIcon()) != null && (icon2 = icon.getIcon()) != null) {
                description = icon2.getDescription();
            }
            String strM269157a = C85702b.m269157a(contentDescription, description != null ? description : "");
            interfaceC3048aMo12172C.mo12271u(-227496079);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: dm2.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C22473q.m65656D((EGDSToolBarActionElement) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C29279h.m87161b(bVar, icon4, function03, modifierM15206a, title, null, null, false, strM269157a, null, list, (Function1) objMo12199O2, null, interfaceC3048a2, 1575936 | AbstractC54976y.b.f217508d | ((i15 >> 3) & 896), 48, 4768);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final EnumC30361o enumC30361o3 = enumC30361o2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dm2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22473q.m65657E(productDialogToolbar, enumC30361o3, navigationIconData, function0, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m65656D(EGDSToolBarActionElement action) {
        Intrinsics.checkNotNullParameter(action, "action");
        action.m171011a().invoke();
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m65657E(ProductDialogToolbar productDialogToolbar, EnumC30361o enumC30361o, NavigationIconData navigationIconData, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m65655C(productDialogToolbar, enumC30361o, navigationIconData, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final String m65658F(@NotNull String elementId, ProductDialogToolbar productDialogToolbar) {
        List<ProductDialogToolbar.Action> listM174638a;
        Object next;
        EgdsToolbarActionButton egdsToolbarActionButton;
        EgdsToolbarActionButton.OnEGDSOverlayButton onEGDSOverlayButton;
        EgdsOverlayButton egdsOverlayButton;
        EgdsOverlayButton egdsOverlayButton2;
        Intrinsics.checkNotNullParameter(elementId, "elementId");
        if (productDialogToolbar != null && (listM174638a = productDialogToolbar.m174638a()) != null) {
            Iterator<T> it = listM174638a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                EgdsToolbarActionButton.OnEGDSOverlayButton onEGDSOverlayButton2 = ((ProductDialogToolbar.Action) next).getEgdsToolbarActionButton().getOnEGDSOverlayButton();
                if (Intrinsics.m123810e((onEGDSOverlayButton2 == null || (egdsOverlayButton2 = onEGDSOverlayButton2.getEgdsOverlayButton()) == null) ? null : egdsOverlayButton2.getEgdsElementId(), elementId)) {
                    break;
                }
            }
            ProductDialogToolbar.Action action = (ProductDialogToolbar.Action) next;
            if (action != null && (egdsToolbarActionButton = action.getEgdsToolbarActionButton()) != null && (onEGDSOverlayButton = egdsToolbarActionButton.getOnEGDSOverlayButton()) != null && (egdsOverlayButton = onEGDSOverlayButton.getEgdsOverlayButton()) != null) {
                return egdsOverlayButton.getAccessibility();
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: G */
    public static final InterfaceC53449i1<EnumC30361o> m65659G() {
        InterfaceC53449i1<EnumC30361o> interfaceC53449i1 = f77660a;
        if (interfaceC53449i1 != null) {
            return interfaceC53449i1;
        }
        Intrinsics.m123828w("listType");
        return null;
    }

    /* renamed from: H */
    public static final void m65660H(int i14, int i15, EnumC30361o enumC30361o, String str, InterfaceC77835d interfaceC77835d, ProductGalleryAnalyticsData.a aVar) {
        interfaceC77835d.publish(new ProductGallerySignal(null, new MainProductGalleryData(Integer.valueOf(i14), i15, str, enumC30361o, aVar), 1, null));
    }

    /* renamed from: I */
    public static /* synthetic */ void m65661I(int i14, int i15, EnumC30361o enumC30361o, String str, InterfaceC77835d interfaceC77835d, ProductGalleryAnalyticsData.a aVar, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            i14 = 0;
        }
        if ((i16 & 2) != 0) {
            i15 = 0;
        }
        if ((i16 & 4) != 0) {
            enumC30361o = null;
        }
        if ((i16 & 8) != 0) {
            str = "";
        }
        m65660H(i14, i15, enumC30361o, str, interfaceC77835d, aVar);
    }

    /* renamed from: J */
    public static final void m65662J(@NotNull InterfaceC53449i1<EnumC30361o> interfaceC53449i1) {
        Intrinsics.checkNotNullParameter(interfaceC53449i1, "<set-?>");
        f77660a = interfaceC53449i1;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x05a6  */
    /* JADX WARN: Removed duplicated region for block: B:265:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f5  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m65677o(androidx.compose.p019ui.Modifier r26, final gm2.ProductFullGalleryData r27, final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<mo.RandomAccessOneQuery.Data>> r28, java.lang.String r29, final p453ns.ProductDialogToolbar r30, final kotlin.jvm.functions.Function0<kotlin.Unit> r31, final gm2.ProductFullGalleryConfig r32, final float r33, md0.ProductIdentifierInput r34, kotlin.jvm.functions.Function1<? super fm2.AbstractC27554c, kotlin.Unit> r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 1471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dm2.C22473q.m65677o(androidx.compose.ui.Modifier, gm2.k, n0.d3, java.lang.String, ns.s, kotlin.jvm.functions.Function0, gm2.j, float, md0.jx2, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m65678p(AbstractC27554c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m65679q(Modifier modifier, ProductFullGalleryData productFullGalleryData, InterfaceC53426d3 interfaceC53426d3, String str, ProductDialogToolbar productDialogToolbar, Function0 function0, ProductFullGalleryConfig productFullGalleryConfig, float f14, ProductIdentifierInput productIdentifierInput, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m65677o(modifier, productFullGalleryData, interfaceC53426d3, str, productDialogToolbar, function0, productFullGalleryConfig, f14, productIdentifierInput, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m65680r(InterfaceC77835d interfaceC77835d) {
        m65661I(0, 0, m65659G().getValue(), null, interfaceC77835d, ProductGalleryAnalyticsData.a.f113604m, 11, null);
        int i14 = c.f77675a[m65659G().getValue().ordinal()];
        if (i14 == 1) {
            m65659G().setValue(EnumC30361o.f113617d);
        } else {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            m65659G().setValue(EnumC30361o.f113618e);
        }
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m65681s(InterfaceC77835d interfaceC77835d, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, String groupId, String pillName) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(pillName, "pillName");
        m65661I(0, 0, null, pillName, interfaceC77835d, ProductGalleryAnalyticsData.a.f113602k, 7, null);
        interfaceC53449i1.setValue(groupId);
        interfaceC53449i12.setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m65682t(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m65683u(List list, C20520z c20520z, InterfaceC53449i1 interfaceC53449i1, InterfaceC77835d interfaceC77835d, ProductFullGalleryConfig productFullGalleryConfig, ProductFullGalleryData productFullGalleryData, Function1 function1, int i14) {
        ProductCategorizedContent productCategorizedContent;
        if (list != null) {
            int size = list.size();
            ProductCategorizedImages.CategoryContent categoryContent = (ProductCategorizedImages.CategoryContent) CollectionsKt.m123365x0(list, i14);
            if (categoryContent == null || (productCategorizedContent = categoryContent.getProductCategorizedContent()) == null || !C22464h0.m65652p(productCategorizedContent)) {
                m65661I(size, i14, null, (String) interfaceC53449i1.getValue(), interfaceC77835d, ProductGalleryAnalyticsData.a.f113603l, 4, null);
            }
        }
        c20520z.m59848h(new FullScreenDialogData(null, null, null, null, null, null, C76975c.m241306c(-1198000613, true, new a(productFullGalleryConfig, list, i14, c20520z, productFullGalleryData, function1)), 0, null, 439, null));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m65684v(List list, InterfaceC53449i1 interfaceC53449i1, InterfaceC77835d interfaceC77835d, int i14, ProductGalleryAnalyticsData.a galleryInteractionType) {
        Intrinsics.checkNotNullParameter(galleryInteractionType, "galleryInteractionType");
        if (list != null) {
            int size = list.size();
            if (!C22464h0.m65652p(((ProductCategorizedImages.CategoryContent) list.get(i14)).getProductCategorizedContent())) {
                m65661I(size, i14, null, (String) interfaceC53449i1.getValue(), interfaceC77835d, galleryInteractionType, 4, null);
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m65685w(Modifier modifier, ProductFullGalleryData productFullGalleryData, InterfaceC53426d3 interfaceC53426d3, String str, ProductDialogToolbar productDialogToolbar, Function0 function0, ProductFullGalleryConfig productFullGalleryConfig, float f14, ProductIdentifierInput productIdentifierInput, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m65677o(modifier, productFullGalleryData, interfaceC53426d3, str, productDialogToolbar, function0, productFullGalleryConfig, f14, productIdentifierInput, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011c  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m65686x(androidx.compose.p019ui.Modifier r34, final gm2.ProductFullGalleryData r35, final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<mo.RandomAccessOneQuery.Data>> r36, java.lang.String r37, final p453ns.ProductDialogToolbar r38, @org.jetbrains.annotations.NotNull final gm2.ProductFullGalleryConfig r39, md0.ProductIdentifierInput r40, kotlin.jvm.functions.Function1<? super fm2.AbstractC27554c, kotlin.Unit> r41, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r42, androidx.compose.runtime.InterfaceC3048a r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 942
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dm2.C22473q.m65686x(androidx.compose.ui.Modifier, gm2.k, n0.d3, java.lang.String, ns.s, gm2.j, md0.jx2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: y */
    public static final Unit m65687y(AbstractC27554c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m65688z(InterfaceC53449i1 interfaceC53449i1, InterfaceC42755d interfaceC42755d, InterfaceC3348w coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        interfaceC53449i1.setValue(C42759h.m134760k(interfaceC42755d.mo6764w(C42769r.m134845f(coordinates.mo14052b()))));
        return Unit.f159932a;
    }
}
