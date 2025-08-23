package im2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.C3274k;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.media3.exoplayer.InterfaceC4371k;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21585p;
import dm2.C22464h0;
import dm2.C22478v;
import du3.C23268a;
import fm2.AbstractC27554c;
import fm2.C27575j;
import fm2.C27610u1;
import gm2.ProductFullGalleryData;
import hm2.C32394b;
import hz2.C33416e;
import io.ably.lib.transport.Defaults;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.List;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kr1.CommonVideoPlayerAttributes;
import kr1.PlayerControlAttributes;
import ld3.EnumC43634c;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p214em.ProductVideoInfo;
import p396l2.C42759h;
import p453ns.ProductCategorizedContent;
import p453ns.ProductCategorizedImages;
import p453ns.ProductScrollToButton;
import p724x1.C81400d;
import s72.C68042r;
import tm2.C73742t0;
import tz2.C74592x;
import xv3.InterfaceC84103o0;

/* compiled from: ProductGalleryFullScreen.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ao\u0010\u0011\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aq\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\u000e2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001aq\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\u000e2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001aq\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\u000e2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0001¢\u0006\u0004\b\u001c\u0010\u001b\u001a?\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\u000eH\u0001¢\u0006\u0004\b\u001f\u0010 \u001a7\u0010!\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\u000eH\u0001¢\u0006\u0004\b!\u0010\"\u001a7\u0010%\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0003¢\u0006\u0004\b%\u0010&\u001a!\u0010'\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0007¢\u0006\u0004\b'\u0010(\u001a\u001f\u0010+\u001a\u00020*2\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u0005H\u0000¢\u0006\u0004\b+\u0010,\u001a\r\u0010.\u001a\u00020-¢\u0006\u0004\b.\u0010/¨\u00061²\u0006\u000e\u0010\u0015\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00100\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "Lns/m$a;", "content", "", "startIndex", "", "isPinchToZoomEnabled", "Lkotlin/Function0;", "", "onNavigationClick", "Lgm2/k;", "productFullGalleryData", "Lkotlin/Function1;", "Lfm2/c;", "actionHandler", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/ui/Modifier;Ljava/util/List;IZLkotlin/jvm/functions/Function0;Lgm2/k;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/pager/PagerState;", "pagerState", "currentIndex", "Landroidx/media3/exoplayer/k;", "player", "G", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Landroidx/compose/foundation/pager/PagerState;IZLandroidx/media3/exoplayer/k;Lgm2/k;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "O", "(Landroidx/compose/ui/Modifier;Ljava/util/List;IZLandroidx/compose/foundation/pager/PagerState;Landroidx/media3/exoplayer/k;Lgm2/k;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "M", "Lns/i;", "item", "p", "(Landroidx/compose/ui/Modifier;Lns/i;Lgm2/k;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "I", "(Landroidx/compose/ui/Modifier;Lgm2/k;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "imageIndex", "totalCount", "t", "(Landroidx/compose/ui/Modifier;IILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "r", "(Landroidx/compose/ui/Modifier;Lns/i;Landroidx/compose/runtime/a;I)V", "pageCount", "", "V", "(II)Ljava/lang/String;", "Lkr1/a;", "U", "()Lkr1/a;", "previousIndex", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: im2.z */
/* loaded from: classes2.dex */
public final class C34963z {

    /* compiled from: ProductGalleryFullScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: im2.z$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f133267d;

        /* renamed from: e */
        public final /* synthetic */ int f133268e;

        public a(int i14, int i15) {
            this.f133267d = i14;
            this.f133268e = i15;
        }

        /* renamed from: a */
        public final void m104533a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1999831995, i14, -1, "com.eg.shareduicomponents.product.gallery.fullscreen.ProductGalleryFullScreenToolbar.<anonymous> (ProductGalleryFullScreen.kt:355)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null), "productGalleryFullScreenImageCounter");
            int i15 = this.f133267d;
            int i16 = this.f133268e;
            C81400d.a aVar = new C81400d.a(0, 1, null);
            aVar.m257448g(C34963z.m104506V(i15, i16));
            C18465v0.m46469b(aVar.m257458q(), new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null), modifierM15206a, 0, 0, null, interfaceC3048a, AbstractC52073a.d.f208128f << 3, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m104533a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductGalleryFullScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.gallery.fullscreen.ProductGalleryFullScreenKt$ProductGalleryFullScreenView$4$1", m123675f = "ProductGalleryFullScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: im2.z$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f133269d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC27554c, Unit> f133270e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super AbstractC27554c, Unit> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f133270e = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f133270e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f133269d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f133270e.invoke(new AbstractC27554c.f(false));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProductGalleryFullScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.gallery.fullscreen.ProductGalleryFullScreenKt$ProductGalleryFullScreenView$5$1", m123675f = "ProductGalleryFullScreen.kt", m123676l = {88}, m123677m = "invokeSuspend")
    /* renamed from: im2.z$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f133271d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f133272e;

        /* renamed from: f */
        public final /* synthetic */ List<ProductCategorizedImages.CategoryContent> f133273f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC27554c, Unit> f133274g;

        /* renamed from: h */
        public final /* synthetic */ ProductFullGalleryData f133275h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53434f1 f133276i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53434f1 f133277j;

        /* compiled from: ProductGalleryFullScreen.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: im2.z$c$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ List<ProductCategorizedImages.CategoryContent> f133278d;

            /* renamed from: e */
            public final /* synthetic */ Function1<AbstractC27554c, Unit> f133279e;

            /* renamed from: f */
            public final /* synthetic */ ProductFullGalleryData f133280f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC53434f1 f133281g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC53434f1 f133282h;

            /* JADX WARN: Multi-variable type inference failed */
            public a(List<ProductCategorizedImages.CategoryContent> list, Function1<? super AbstractC27554c, Unit> function1, ProductFullGalleryData productFullGalleryData, InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12) {
                this.f133278d = list;
                this.f133279e = function1;
                this.f133280f = productFullGalleryData;
                this.f133281g = interfaceC53434f1;
                this.f133282h = interfaceC53434f12;
            }

            /* renamed from: a */
            public final Object m104535a(int i14, Continuation<? super Unit> continuation) {
                if (C34963z.m104489E(this.f133281g) != i14) {
                    C34963z.m104531y(this.f133282h, C34963z.m104489E(this.f133281g));
                    C34963z.m104490F(this.f133281g, i14);
                    if (!C22464h0.m65652p(this.f133278d.get(C34963z.m104489E(this.f133281g)).getProductCategorizedContent())) {
                        Function1<AbstractC27554c, Unit> function1 = this.f133279e;
                        boolean z14 = i14 > C34963z.m104530x(this.f133282h);
                        ProductFullGalleryData productFullGalleryData = this.f133280f;
                        function1.invoke(new AbstractC27554c.c(z14, i14, productFullGalleryData != null ? productFullGalleryData.getProductId() : null, Boxing.m123672d(this.f133278d.size()), C22464h0.m65642f(this.f133278d.get(C34963z.m104489E(this.f133281g)).getProductCategorizedContent())));
                    }
                }
                return Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m104535a(((Number) obj).intValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(PagerState pagerState, List<ProductCategorizedImages.CategoryContent> list, Function1<? super AbstractC27554c, Unit> function1, ProductFullGalleryData productFullGalleryData, InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f133272e = pagerState;
            this.f133273f = list;
            this.f133274g = function1;
            this.f133275h = productFullGalleryData;
            this.f133276i = interfaceC53434f1;
            this.f133277j = interfaceC53434f12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f133272e, this.f133273f, this.f133274g, this.f133275h, this.f133276i, this.f133277j, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f133271d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final PagerState pagerState = this.f133272e;
                InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C53493s2.m167632s(new Function0() { // from class: im2.a0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(pagerState.getCurrentPage());
                    }
                }));
                a aVar = new a(this.f133273f, this.f133274g, this.f133275h, this.f133276i, this.f133277j);
                this.f133271d = 1;
                if (interfaceC5604iM25707t.collect(aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"im2/z$d", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: im2.z$d */
    public static final class d implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC4371k f133283a;

        public d(InterfaceC4371k interfaceC4371k) {
            this.f133283a = interfaceC4371k;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            if (this.f133283a.mo70615F()) {
                this.f133283a.mo70624c();
            }
        }
    }

    /* renamed from: A */
    public static final InterfaceC53418c0 m104485A(InterfaceC4371k interfaceC4371k, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new d(interfaceC4371k);
    }

    /* renamed from: B */
    public static final Unit m104486B(Modifier modifier, List list, int i14, boolean z14, Function0 function0, ProductFullGalleryData productFullGalleryData, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m104528v(modifier, list, i14, z14, function0, productFullGalleryData, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m104487C(AbstractC27554c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m104488D(Modifier modifier, List list, int i14, boolean z14, Function0 function0, ProductFullGalleryData productFullGalleryData, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m104528v(modifier, list, i14, z14, function0, productFullGalleryData, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final int m104489E(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: F */
    public static final void m104490F(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: G */
    public static final void m104491G(@NotNull final Modifier modifier, @NotNull final List<ProductCategorizedImages.CategoryContent> content, @NotNull final PagerState pagerState, final int i14, final boolean z14, @NotNull final InterfaceC4371k player, final ProductFullGalleryData productFullGalleryData, @NotNull final Function1<? super AbstractC27554c, Unit> actionHandler, @NotNull final Function0<Unit> onNavigationClick, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        int i17;
        boolean z15;
        ProductFullGalleryData productFullGalleryData2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(pagerState, "pagerState");
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(onNavigationClick, "onNavigationClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1416740562);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(content) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(pagerState) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i17 = i14;
            i16 |= interfaceC3048aMo12172C.mo12283y(i17) ? 2048 : 1024;
        } else {
            i17 = i14;
        }
        if ((i15 & 24576) == 0) {
            z15 = z14;
            i16 |= interfaceC3048aMo12172C.mo12274v(z15) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            z15 = z14;
        }
        if ((196608 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(player) ? 131072 : 65536;
        }
        if ((1572864 & i15) == 0) {
            productFullGalleryData2 = productFullGalleryData;
            i16 |= interfaceC3048aMo12172C.mo12203Q(productFullGalleryData2) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        } else {
            productFullGalleryData2 = productFullGalleryData;
        }
        if ((12582912 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(actionHandler) ? 8388608 : 4194304;
        }
        if ((100663296 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onNavigationClick) ? 67108864 : 33554432;
        }
        if ((38347923 & i16) == 38347922 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1416740562, i16, -1, "com.eg.shareduicomponents.product.gallery.fullscreen.ProductGalleryFullScreenViewContent (ProductGalleryFullScreen.kt:147)");
            }
            if (C73742t0.m232451W((EnumC43634c) interfaceC3048aMo12172C.mo12231e(C21585p.m63427h()))) {
                interfaceC3048aMo12172C.mo12271u(-2052120290);
                int i18 = i16 >> 3;
                m104499O(modifier, content, i17, z15, pagerState, player, productFullGalleryData2, actionHandler, onNavigationClick, interfaceC3048aMo12172C, (i16 & WebSocketProtocol.PAYLOAD_SHORT) | (i18 & 896) | (i18 & 7168) | ((i16 << 6) & 57344) | (i16 & 458752) | (i16 & 3670016) | (i16 & 29360128) | (i16 & 234881024));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-2051664249);
                int i19 = i16 >> 3;
                m104497M(modifier, content, i14, z14, pagerState, player, productFullGalleryData, actionHandler, onNavigationClick, interfaceC3048aMo12172C, (i16 & WebSocketProtocol.PAYLOAD_SHORT) | (i19 & 896) | (i19 & 7168) | ((i16 << 6) & 57344) | (i16 & 458752) | (i16 & 3670016) | (i16 & 29360128) | (i16 & 234881024));
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: im2.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34963z.m104492H(modifier, content, pagerState, i14, z14, player, productFullGalleryData, actionHandler, onNavigationClick, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m104492H(Modifier modifier, List list, PagerState pagerState, int i14, boolean z14, InterfaceC4371k interfaceC4371k, ProductFullGalleryData productFullGalleryData, Function1 function1, Function0 function0, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m104491G(modifier, list, pagerState, i14, z14, interfaceC4371k, productFullGalleryData, function1, function0, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m104493I(@NotNull final Modifier modifier, final ProductFullGalleryData productFullGalleryData, Function1<? super AbstractC27554c, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Function1<? super AbstractC27554c, Unit> function12;
        final Function1<? super AbstractC27554c, Unit> function13;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(590978309);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(productFullGalleryData) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function13 = function1;
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(526506541);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: im2.n
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C34963z.m104494J((AbstractC27554c) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                function12 = (Function1) objMo12199O;
            } else {
                function12 = function1;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(590978309, i16, -1, "com.eg.shareduicomponents.product.gallery.fullscreen.ProductOverlayButton (ProductGalleryFullScreen.kt:317)");
            }
            if ((productFullGalleryData != null ? productFullGalleryData.getScrollToButtonData() : null) != null) {
                final ProductScrollToButton scrollToButtonData = productFullGalleryData.getScrollToButtonData();
                interfaceC3048aMo12172C.mo12271u(526516474);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(scrollToButtonData) | ((i16 & 896) == 256);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: im2.o
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C34963z.m104495K(scrollToButtonData, function12, ((Boolean) obj).booleanValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C22478v.m65699e(modifier, scrollToButtonData, true, (Function1) objMo12199O2, interfaceC3048aMo12172C, (i16 & 14) | 384, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function13 = function12;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: im2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34963z.m104496L(modifier, productFullGalleryData, function13, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m104494J(AbstractC27554c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m104495K(ProductScrollToButton productScrollToButton, Function1 function1, boolean z14) {
        C68042r.m213549l(C74592x.m234673a(C33416e.f126056a.m99027j()), C32394b.m95942b(productScrollToButton, true));
        function1.invoke(AbstractC27554c.e.f101413a);
        function1.invoke(new AbstractC27554c.f(z14));
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m104496L(Modifier modifier, ProductFullGalleryData productFullGalleryData, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m104493I(modifier, productFullGalleryData, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final void m104497M(@NotNull final Modifier modifier, @NotNull final List<ProductCategorizedImages.CategoryContent> content, final int i14, final boolean z14, @NotNull final PagerState pagerState, @NotNull final InterfaceC4371k player, final ProductFullGalleryData productFullGalleryData, @NotNull final Function1<? super AbstractC27554c, Unit> actionHandler, @NotNull final Function0<Unit> onNavigationClick, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(pagerState, "pagerState");
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(onNavigationClick, "onNavigationClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1746020898);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(content) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(pagerState) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(player) ? 131072 : 65536;
        }
        if ((1572864 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(productFullGalleryData) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(actionHandler) ? 8388608 : 4194304;
        }
        if ((100663296 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onNavigationClick) ? 67108864 : 33554432;
        }
        if ((38347923 & i16) == 38347922 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1746020898, i16, -1, "com.eg.shareduicomponents.product.gallery.fullscreen.PropertyGalleryFullScreenCompactView (ProductGalleryFullScreen.kt:234)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(modifier, 0.0f, 1, null), "FullScreenDialogContainer");
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            Modifier.Companion companion3 = Modifier.INSTANCE;
            int i17 = i16 >> 15;
            m104526t(C3274k.m13892a(C3519q2.m15206a(companion3, "TOOLBAR"), 1.0f), i14, content.size(), onNavigationClick, interfaceC3048aMo12172C, ((i16 >> 3) & 112) | 6 | (i17 & 7168), 0);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            Modifier modifierM7546b = InterfaceC2039q.m7546b(c2044s, C2043r1.m7573h(companion3, 0.0f, 1, null), 1.0f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7421b(), companion.m12808k(), interfaceC3048aMo12172C, 6);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7546b);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            int i18 = i16 >> 6;
            C34947j.m104463h(C3519q2.m15206a(companion3, "productGalleryFullScreen"), content, pagerState, player, z14, actionHandler, interfaceC3048aMo12172C, (458752 & i18) | ((i16 << 3) & 57344) | (i16 & 112) | 6 | (i18 & 896) | (i18 & 7168));
            Modifier modifierMo7548c = c2044s.mo7548c(C2043r1.m7573h(companion3, 0.0f, 1, null), companion.m12808k());
            C18518c c18518c = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(modifierMo7548c, c18518c.m48128C5(interfaceC3048aMo12172C, i19));
            ProductCategorizedImages.CategoryContent categoryContent = (ProductCategorizedImages.CategoryContent) CollectionsKt.m123365x0(content, i14);
            m104524r(modifierM7348k, categoryContent != null ? categoryContent.getProductCategorizedContent() : null, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            m104493I(c2044s.mo7548c(C1998d1.m7352o(C3519q2.m15206a(companion3, "photoFullGalleryReserveButton"), 0.0f, 0.0f, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i19), 7, null), companion.m12804g()), productFullGalleryData, actionHandler, interfaceC3048aMo12172C, i17 & 1008, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: im2.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34963z.m104498N(modifier, content, i14, z14, pagerState, player, productFullGalleryData, actionHandler, onNavigationClick, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: N */
    public static final Unit m104498N(Modifier modifier, List list, int i14, boolean z14, PagerState pagerState, InterfaceC4371k interfaceC4371k, ProductFullGalleryData productFullGalleryData, Function1 function1, Function0 function0, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m104497M(modifier, list, i14, z14, pagerState, interfaceC4371k, productFullGalleryData, function1, function0, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final void m104499O(@NotNull final Modifier modifier, @NotNull final List<ProductCategorizedImages.CategoryContent> content, final int i14, final boolean z14, @NotNull final PagerState pagerState, @NotNull final InterfaceC4371k player, final ProductFullGalleryData productFullGalleryData, @NotNull final Function1<? super AbstractC27554c, Unit> actionHandler, @NotNull final Function0<Unit> onNavigationClick, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(pagerState, "pagerState");
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(onNavigationClick, "onNavigationClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1518016156);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(content) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(pagerState) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(player) ? 131072 : 65536;
        }
        if ((1572864 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(productFullGalleryData) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(actionHandler) ? 8388608 : 4194304;
        }
        if ((100663296 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onNavigationClick) ? 67108864 : 33554432;
        }
        if ((38347923 & i16) == 38347922 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1518016156, i16, -1, "com.eg.shareduicomponents.product.gallery.fullscreen.PropertyGalleryFullScreenMediumOrExpandedView (ProductGalleryFullScreen.kt:187)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(modifier, 0.0f, 1, null), "FullScreenDialogContainer");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            Modifier.Companion companion2 = Modifier.INSTANCE;
            m104526t(C3274k.m13892a(C3519q2.m15206a(companion2, "TOOLBAR"), 1.0f), i14, content.size(), onNavigationClick, interfaceC3048aMo12172C, ((i16 >> 3) & 112) | 6 | ((i16 >> 15) & 7168), 0);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            int i17 = i16 >> 6;
            int i18 = i16;
            C34947j.m104463h(C3519q2.m15206a(InterfaceC2039q.m7546b(c2044s, C2043r1.m7573h(companion2, 0.0f, 1, null), 1.0f, false, 2, null), "productGalleryFullScreen"), content, pagerState, player, z14, actionHandler, interfaceC3048aMo12172C, (i16 & 112) | (i17 & 896) | (i17 & 7168) | (57344 & (i16 << 3)) | (i17 & 458752));
            Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7573h(companion2, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null);
            ProductCategorizedImages.CategoryContent categoryContent = (ProductCategorizedImages.CategoryContent) CollectionsKt.m123365x0(content, i14);
            m104522p(modifierM7350m, categoryContent != null ? categoryContent.getProductCategorizedContent() : null, productFullGalleryData, actionHandler, interfaceC3048aMo12172C, (i18 >> 12) & 8064);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: im2.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34963z.m104500P(modifier, content, i14, z14, pagerState, player, productFullGalleryData, actionHandler, onNavigationClick, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: P */
    public static final Unit m104500P(Modifier modifier, List list, int i14, boolean z14, PagerState pagerState, InterfaceC4371k interfaceC4371k, ProductFullGalleryData productFullGalleryData, Function1 function1, Function0 function0, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m104499O(modifier, list, i14, z14, pagerState, interfaceC4371k, productFullGalleryData, function1, function0, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: U */
    public static final CommonVideoPlayerAttributes m104505U() {
        return new CommonVideoPlayerAttributes(new PlayerControlAttributes(0.0f, 1, 1, 1, null), true, null, null, false, null, 60, null);
    }

    @NotNull
    /* renamed from: V */
    public static final String m104506V(int i14, int i15) {
        return (i14 + 1) + AgentHeaderCreator.AGENT_DIVIDER + i15;
    }

    /* renamed from: p */
    public static final void m104522p(@NotNull final Modifier modifier, final ProductCategorizedContent productCategorizedContent, final ProductFullGalleryData productFullGalleryData, @NotNull final Function1<? super AbstractC27554c, Unit> actionHandler, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ProductFullGalleryData productFullGalleryData2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1017290971);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(productCategorizedContent) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            productFullGalleryData2 = productFullGalleryData;
            i15 |= interfaceC3048aMo12172C.mo12203Q(productFullGalleryData2) ? 256 : 128;
        } else {
            productFullGalleryData2 = productFullGalleryData;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(actionHandler) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1017290971, i15, -1, "com.eg.shareduicomponents.product.gallery.fullscreen.ProductGalleryFullScreenBottomBar (ProductGalleryFullScreen.kt:288)");
            }
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48152F5(interfaceC3048aMo12172C, i16));
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, companion.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
            Modifier.Companion companion3 = Modifier.INSTANCE;
            m104524r(C2043r1.m7559C(C1998d1.m7349l(c2044s.mo7548c(companion3, companion.m12804g()), c18518c.m48112A5(interfaceC3048aMo12172C, i16), c18518c.m48144E5(interfaceC3048aMo12172C, i16)), 0.0f, C42759h.m134762p(C42759h.m134762p(c18518c.m48452r4(interfaceC3048aMo12172C, i16) + c18518c.m48508y4(interfaceC3048aMo12172C, i16)) + c18518c.m48143E4(interfaceC3048aMo12172C, i16)), 1, null), productCategorizedContent, interfaceC3048aMo12172C, i15 & 112);
            m104493I(c2044s.mo7548c(C1998d1.m7352o(C3519q2.m15206a(companion3, "photoFullGalleryReserveButton"), 0.0f, 0.0f, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i16), 7, null), companion.m12804g()), productFullGalleryData2, actionHandler, interfaceC3048aMo12172C, (i15 >> 3) & 1008, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: im2.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34963z.m104523q(modifier, productCategorizedContent, productFullGalleryData, actionHandler, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m104523q(Modifier modifier, ProductCategorizedContent productCategorizedContent, ProductFullGalleryData productFullGalleryData, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m104522p(modifier, productCategorizedContent, productFullGalleryData, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m104524r(@NotNull final Modifier modifier, final ProductCategorizedContent productCategorizedContent, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ProductCategorizedContent.OnProductVideoInfo onProductVideoInfo;
        ProductVideoInfo productVideoInfo;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1829284274);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(productCategorizedContent) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1829284274, i15, -1, "com.eg.shareduicomponents.product.gallery.fullscreen.ProductGalleryFullScreenMediaDescription (ProductGalleryFullScreen.kt:375)");
            }
            ProductVideoInfo.Creator creator = (productCategorizedContent == null || (onProductVideoInfo = productCategorizedContent.getOnProductVideoInfo()) == null || (productVideoInfo = onProductVideoInfo.getProductVideoInfo()) == null) ? null : productVideoInfo.getCreator();
            if (productCategorizedContent == null || !C22464h0.m65652p(productCategorizedContent) || creator == null) {
                interfaceC3048aMo12172C.mo12271u(-1770732779);
                C27575j.m81946i(C3519q2.m15206a(modifier, "FullScreenDialogItemDescriptionLabel"), productCategorizedContent != null ? C22464h0.m65640d(productCategorizedContent) : null, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1770965713);
                Modifier modifierM15206a = C3519q2.m15206a(modifier, "VideoDescription");
                ProductCategorizedContent.OnProductVideoInfo onProductVideoInfo2 = productCategorizedContent.getOnProductVideoInfo();
                C27610u1.m82117y(modifierM15206a, onProductVideoInfo2 != null ? onProductVideoInfo2.getProductVideoInfo() : null, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: im2.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34963z.m104525s(modifier, productCategorizedContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m104525s(Modifier modifier, ProductCategorizedContent productCategorizedContent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m104524r(modifier, productCategorizedContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m104526t(androidx.compose.p019ui.Modifier r23, final int r24, final int r25, final kotlin.jvm.functions.Function0<kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: im2.C34963z.m104526t(androidx.compose.ui.Modifier, int, int, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: u */
    public static final Unit m104527u(Modifier modifier, int i14, int i15, Function0 function0, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m104526t(modifier, i14, i15, function0, interfaceC3048a, C53512x1.m167679a(i16 | 1), i17);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011f  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m104528v(androidx.compose.p019ui.Modifier r19, final java.util.List<p453ns.ProductCategorizedImages.CategoryContent> r20, int r21, boolean r22, kotlin.jvm.functions.Function0<kotlin.Unit> r23, gm2.ProductFullGalleryData r24, kotlin.jvm.functions.Function1<? super fm2.AbstractC27554c, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 830
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: im2.C34963z.m104528v(androidx.compose.ui.Modifier, java.util.List, int, boolean, kotlin.jvm.functions.Function0, gm2.k, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w */
    public static final Unit m104529w() {
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final int m104530x(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: y */
    public static final void m104531y(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: z */
    public static final int m104532z(List list) {
        return list.size();
    }
}
