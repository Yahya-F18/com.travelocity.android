package fm2;

import am2.C1371c;
import androidx.compose.foundation.gestures.C1934q0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3208o2;
import androidx.compose.p019ui.graphics.InterfaceC3247z0;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.cars.utils.TimeFormattersKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import fm2.AbstractC27551b;
import fm2.C27556c1;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import p165d1.C21061g;
import p165d1.C21062h;
import p396l2.C42769r;
import p421m1.InterfaceC45853e0;
import p421m1.PointerInputChange;
import qc3.EGDSImageAttributes;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ProductCarouselSingleImageZoomableView.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a?\u0010\n\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a9\u0010\u0014\u001a\u00020\f*\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015\u001a%\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001a²\u0006\u000e\u0010\u0010\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0019\u001a\u00020\f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lqc3/b;", "egdsImageAttributes", "Lkotlin/Function1;", "Lfm2/b;", "", "interaction", "", "contentDescription", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lqc3/b;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Ld1/g;", "centroid", "pan", "", "scale", "gestureZoom", "Ll2/r;", "size", "o", "(JJJFFJ)J", "tapOffset", "n", "(FJJ)J", "offset", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fm2.c1 */
/* loaded from: classes2.dex */
public final class C27556c1 {

    /* compiled from: ProductCarouselSingleImageZoomableView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.gallery.carousel.ProductCarouselSingleImageZoomableViewKt$ProductCarouselSingleImageZoomableView$1$1", m123675f = "ProductCarouselSingleImageZoomableView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: fm2.c1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f101416d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f101417e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC5595d0<C21061g> f101418f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC27551b, Unit> f101419g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Float> f101420h;

        /* compiled from: ProductCarouselSingleImageZoomableView.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.gallery.carousel.ProductCarouselSingleImageZoomableViewKt$ProductCarouselSingleImageZoomableView$1$1$1", m123675f = "ProductCarouselSingleImageZoomableView.kt", m123676l = {66}, m123677m = "invokeSuspend")
        /* renamed from: fm2.c1$a$a, reason: collision with other inner class name */
        public static final class C89699a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f101421d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC5595d0<C21061g> f101422e;

            /* renamed from: f */
            public final /* synthetic */ Function1<AbstractC27551b, Unit> f101423f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC53449i1<Float> f101424g;

            /* compiled from: ProductCarouselSingleImageZoomableView.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: fm2.c1$a$a$a, reason: collision with other inner class name */
            public static final class C89700a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ Function1<AbstractC27551b, Unit> f101425d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC53449i1<Float> f101426e;

                /* JADX WARN: Multi-variable type inference failed */
                public C89700a(Function1<? super AbstractC27551b, Unit> function1, InterfaceC53449i1<Float> interfaceC53449i1) {
                    this.f101425d = function1;
                    this.f101426e = interfaceC53449i1;
                }

                /* renamed from: a */
                public final Object m81924a(long j14, Continuation<? super Unit> continuation) {
                    this.f101425d.invoke(new AbstractC27551b.ImagePinch(C27556c1.m81912d(this.f101426e) > 1.0f));
                    return Unit.f159932a;
                }

                @Override // aw3.InterfaceC5606j
                public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    return m81924a(((C21061g) obj).getPackedValue(), continuation);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C89699a(InterfaceC5595d0<C21061g> interfaceC5595d0, Function1<? super AbstractC27551b, Unit> function1, InterfaceC53449i1<Float> interfaceC53449i1, Continuation<? super C89699a> continuation) {
                super(2, continuation);
                this.f101422e = interfaceC5595d0;
                this.f101423f = function1;
                this.f101424g = interfaceC53449i1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C89699a(this.f101422e, this.f101423f, this.f101424g, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f101421d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5604i interfaceC5604iM25705r = C5608k.m25705r(C5608k.m25707t(this.f101422e), 1000L);
                    C89700a c89700a = new C89700a(this.f101423f, this.f101424g);
                    this.f101421d = 1;
                    if (interfaceC5604iM25705r.collect(c89700a, this) == objM68194g) {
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
                return ((C89699a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC84103o0 interfaceC84103o0, InterfaceC5595d0<C21061g> interfaceC5595d0, Function1<? super AbstractC27551b, Unit> function1, InterfaceC53449i1<Float> interfaceC53449i1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f101417e = interfaceC84103o0;
            this.f101418f = interfaceC5595d0;
            this.f101419g = function1;
            this.f101420h = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f101417e, this.f101418f, this.f101419g, this.f101420h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f101416d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C84086k.m264625d(this.f101417e, C84060e1.m264495b(), null, new C89699a(this.f101418f, this.f101419g, this.f101420h, null), 2, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProductCarouselSingleImageZoomableView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.gallery.carousel.ProductCarouselSingleImageZoomableViewKt$ProductCarouselSingleImageZoomableView$2$1$1", m123675f = "ProductCarouselSingleImageZoomableView.kt", m123676l = {86}, m123677m = "invokeSuspend")
    /* renamed from: fm2.c1$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f101427d;

        /* renamed from: e */
        public /* synthetic */ Object f101428e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC27551b, Unit> f101429f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Float> f101430g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<C21061g> f101431h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super AbstractC27551b, Unit> function1, InterfaceC53449i1<Float> interfaceC53449i1, InterfaceC53449i1<C21061g> interfaceC53449i12, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f101429f = function1;
            this.f101430g = interfaceC53449i1;
            this.f101431h = interfaceC53449i12;
        }

        /* renamed from: n */
        public static final Unit m81926n(InterfaceC45853e0 interfaceC45853e0, Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, C21061g c21061g) {
            C27556c1.m81915g(interfaceC53449i1, C27556c1.m81912d(interfaceC53449i1) <= 1.0f ? 2.0f : 1.0f);
            C27556c1.m81917i(interfaceC53449i12, C27556c1.m81922n(C27556c1.m81912d(interfaceC53449i1), interfaceC45853e0.getBoundsSize(), c21061g.getPackedValue()));
            function1.invoke(AbstractC27551b.a.f101386a);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f101429f, this.f101430g, this.f101431h, continuation);
            bVar.f101428e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f101427d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f101428e;
                final Function1<AbstractC27551b, Unit> function1 = this.f101429f;
                final InterfaceC53449i1<Float> interfaceC53449i1 = this.f101430g;
                final InterfaceC53449i1<C21061g> interfaceC53449i12 = this.f101431h;
                Function1 function12 = new Function1() { // from class: fm2.d1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C27556c1.b.m81926n(interfaceC45853e0, function1, interfaceC53449i1, interfaceC53449i12, (C21061g) obj2);
                    }
                };
                this.f101427d = 1;
                if (C1934q0.m7069j(interfaceC45853e0, function12, null, null, null, this, 14, null) == objM68194g) {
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
        public final Object invoke(InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProductCarouselSingleImageZoomableView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.gallery.carousel.ProductCarouselSingleImageZoomableViewKt$ProductCarouselSingleImageZoomableView$2$2$1", m123675f = "ProductCarouselSingleImageZoomableView.kt", m123676l = {TimeFormattersKt.CAR_MAX_TIME_INTERVAL_VALUE}, m123677m = "invokeSuspend")
    /* renamed from: fm2.c1$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f101432d;

        /* renamed from: e */
        public /* synthetic */ Object f101433e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<C21061g> f101434f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Float> f101435g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC84103o0 f101436h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC5595d0<C21061g> f101437i;

        /* compiled from: ProductCarouselSingleImageZoomableView.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.gallery.carousel.ProductCarouselSingleImageZoomableViewKt$ProductCarouselSingleImageZoomableView$2$2$1$2$1", m123675f = "ProductCarouselSingleImageZoomableView.kt", m123676l = {105}, m123677m = "invokeSuspend")
        /* renamed from: fm2.c1$c$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f101438d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC5595d0<C21061g> f101439e;

            /* renamed from: f */
            public final /* synthetic */ PointerInputChange f101440f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC5595d0<C21061g> interfaceC5595d0, PointerInputChange pointerInputChange, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f101439e = interfaceC5595d0;
                this.f101440f = pointerInputChange;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f101439e, this.f101440f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f101438d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5595d0<C21061g> interfaceC5595d0 = this.f101439e;
                    C21061g c21061gM61887d = C21061g.m61887d(this.f101440f.getPosition());
                    this.f101438d = 1;
                    if (interfaceC5595d0.emit(c21061gM61887d, this) == objM68194g) {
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
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC53449i1<C21061g> interfaceC53449i1, InterfaceC53449i1<Float> interfaceC53449i12, InterfaceC84103o0 interfaceC84103o0, InterfaceC5595d0<C21061g> interfaceC5595d0, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f101434f = interfaceC53449i1;
            this.f101435g = interfaceC53449i12;
            this.f101436h = interfaceC84103o0;
            this.f101437i = interfaceC5595d0;
        }

        /* renamed from: w */
        public static final Unit m81929w(InterfaceC45853e0 interfaceC45853e0, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, C21061g c21061g, C21061g c21061g2, float f14, float f15, PointerInputChange pointerInputChange, List list) {
            C27556c1.m81917i(interfaceC53449i1, C27556c1.m81923o(C27556c1.m81916h(interfaceC53449i1), c21061g.getPackedValue(), c21061g2.getPackedValue(), C27556c1.m81912d(interfaceC53449i12), f14, interfaceC45853e0.getBoundsSize()));
            C27556c1.m81915g(interfaceC53449i12, Math.max(1.0f, C27556c1.m81912d(interfaceC53449i12) * f14));
            return Unit.f159932a;
        }

        /* renamed from: x */
        public static final Unit m81930x(InterfaceC84103o0 interfaceC84103o0, InterfaceC5595d0 interfaceC5595d0, PointerInputChange pointerInputChange) {
            C84086k.m264625d(interfaceC84103o0, null, null, new a(interfaceC5595d0, pointerInputChange, null), 3, null);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f101434f, this.f101435g, this.f101436h, this.f101437i, continuation);
            cVar.f101433e = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f101432d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f101433e;
                final InterfaceC53449i1<C21061g> interfaceC53449i1 = this.f101434f;
                final InterfaceC53449i1<Float> interfaceC53449i12 = this.f101435g;
                Function6 function6 = new Function6() { // from class: fm2.e1
                    @Override // kotlin.jvm.functions.Function6
                    /* renamed from: p */
                    public final Object mo10115p(Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
                        return C27556c1.c.m81929w(interfaceC45853e0, interfaceC53449i1, interfaceC53449i12, (C21061g) obj2, (C21061g) obj3, ((Float) obj4).floatValue(), ((Float) obj5).floatValue(), (PointerInputChange) obj6, (List) obj7);
                    }
                };
                final InterfaceC84103o0 interfaceC84103o0 = this.f101436h;
                final InterfaceC5595d0<C21061g> interfaceC5595d0 = this.f101437i;
                Function1 function1 = new Function1() { // from class: fm2.f1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C27556c1.c.m81930x(interfaceC84103o0, interfaceC5595d0, (PointerInputChange) obj2);
                    }
                };
                this.f101432d = 1;
                if (C1371c.m4365d(interfaceC45853e0, false, false, null, function6, function1, this, 5, null) == objM68194g) {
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
        public final Object invoke(InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x022f  */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean, int] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m81911c(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r25, @org.jetbrains.annotations.NotNull final qc3.EGDSImageAttributes r26, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super fm2.AbstractC27551b, kotlin.Unit> r27, java.lang.String r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 737
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fm2.C27556c1.m81911c(androidx.compose.ui.Modifier, qc3.b, kotlin.jvm.functions.Function1, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final float m81912d(InterfaceC53449i1<Float> interfaceC53449i1) {
        return interfaceC53449i1.getValue().floatValue();
    }

    /* renamed from: e */
    public static final Unit m81913e(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC3247z0 graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.mo13176m((-C21061g.m61896m(m81916h(interfaceC53449i1))) * m81912d(interfaceC53449i12));
        graphicsLayer.mo13165e((-C21061g.m61897n(m81916h(interfaceC53449i1))) * m81912d(interfaceC53449i12));
        graphicsLayer.mo13171j(m81912d(interfaceC53449i12));
        graphicsLayer.mo13174l(m81912d(interfaceC53449i12));
        graphicsLayer.mo13159W(C3208o2.m13518a(0.0f, 0.0f));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m81914f(Modifier modifier, EGDSImageAttributes eGDSImageAttributes, Function1 function1, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m81911c(modifier, eGDSImageAttributes, function1, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m81915g(InterfaceC53449i1<Float> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(Float.valueOf(f14));
    }

    /* renamed from: h */
    public static final long m81916h(InterfaceC53449i1<C21061g> interfaceC53449i1) {
        return interfaceC53449i1.getValue().getPackedValue();
    }

    /* renamed from: i */
    public static final void m81917i(InterfaceC53449i1<C21061g> interfaceC53449i1, long j14) {
        interfaceC53449i1.setValue(C21061g.m61887d(j14));
    }

    /* renamed from: n */
    public static final long m81922n(float f14, long j14, long j15) {
        long jM61909a = C21062h.m61909a(C21061g.m61896m(j15), C21061g.m61897n(j15));
        float f15 = f14 - 1.0f;
        return C21062h.m61909a(C41123b.m123978p(C21061g.m61896m(jM61909a), 0.0f, (C42769r.m134846g(j14) / f14) * f15), C41123b.m123978p(C21061g.m61897n(jM61909a), 0.0f, (C42769r.m134845f(j14) / f14) * f15));
    }

    /* renamed from: o */
    public static final long m81923o(long j14, long j15, long j16, float f14, float f15, long j17) {
        long jM61900q = C21061g.m61900q(C21061g.m61901r(j14, C21061g.m61891h(j15, f14)), C21061g.m61901r(C21061g.m61891h(j15, Math.max(1.0f, f15 * f14)), C21061g.m61891h(j16, f14)));
        float f16 = f14 - 1.0f;
        return C21062h.m61909a(C41123b.m123978p(C21061g.m61896m(jM61900q), 0.0f, (C42769r.m134846g(j17) / f14) * f16), C41123b.m123978p(C21061g.m61897n(jM61900q), 0.0f, (C42769r.m134845f(j17) / f14) * f16));
    }
}
