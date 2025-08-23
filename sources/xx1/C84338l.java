package xx1;

import aw3.C5608k;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import wx1.AbstractC81038i;
import wx1.C81039j;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: DealsTrackingCarouselUiModel.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\fB\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lxx1/l;", "", "Lwx1/j;", "fetchUseCase", "Lxv3/o0;", "coroutineScope", "<init>", "(Lwx1/j;Lxv3/o0;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwx1/j;", "b", "Lxv3/o0;", "getCoroutineScope", "()Lxv3/o0;", "Law3/d0;", "", "Law3/d0;", "retry", "Law3/s0;", "Lwx1/i;", "d", "Law3/s0;", "()Law3/s0;", "uiState", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xx1.l */
/* loaded from: classes18.dex */
public final class C84338l {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C81039j fetchUseCase;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 coroutineScope;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<Integer> retry;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC81038i> uiState;

    /* compiled from: DealsTrackingCarouselUiModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lxx1/l$a;", "", "Lxv3/o0;", "coroutineScope", "Lxx1/l;", "create", "(Lxv3/o0;)Lxx1/l;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xx1.l$a */
    public interface a {
        @NotNull
        C84338l create(@NotNull InterfaceC84103o0 coroutineScope);
    }

    /* compiled from: DealsTrackingCarouselUiModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.trackingCarousel.presentation.DealsTrackingCarouselUiModel$fetch$1", m123675f = "DealsTrackingCarouselUiModel.kt", m123676l = {Constants.MERCH_WEB_VIEW_REQUEST_CODE}, m123677m = "invokeSuspend")
    /* renamed from: xx1.l$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f347507d;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C84338l.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f347507d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = C84338l.this.retry;
                Integer numM123672d = Boxing.m123672d(1);
                this.f347507d = 1;
                if (interfaceC5595d0.emit(numM123672d, this) == objM68194g) {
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
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Merge.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0015\u0010\u0006\u001a\u00118\u0001¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005H\n"}, m122960d2 = {"R", "T", "Law3/j;", "Lkotlin/ParameterName;", "name", "value", "it", "", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.trackingCarousel.presentation.DealsTrackingCarouselUiModel$special$$inlined$flatMapLatest$1", m123675f = "DealsTrackingCarouselUiModel.kt", m123676l = {189}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: xx1.l$c */
    public static final class c extends SuspendLambda implements Function3<InterfaceC5606j<? super AbstractC81038i>, Integer, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f347509d;

        /* renamed from: e */
        public /* synthetic */ Object f347510e;

        /* renamed from: f */
        public /* synthetic */ Object f347511f;

        /* renamed from: g */
        public final /* synthetic */ C84338l f347512g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Continuation continuation, C84338l c84338l) {
            super(3, continuation);
            this.f347512g = c84338l;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC5606j<? super AbstractC81038i> interfaceC5606j, Integer num, Continuation<? super Unit> continuation) {
            c cVar = new c(continuation, this.f347512g);
            cVar.f347510e = interfaceC5606j;
            cVar.f347511f = num;
            return cVar.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f347509d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.f347510e;
                ((Number) this.f347511f).intValue();
                d dVar = new d(this.f347512g.fetchUseCase.invoke(Unit.f159932a), this.f347512g);
                this.f347509d = 1;
                if (C5608k.m25712y(interfaceC5606j, dVar, this) == objM68194g) {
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
    }

    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xx1.l$d */
    public static final class d implements InterfaceC5604i<AbstractC81038i> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f347513d;

        /* renamed from: e */
        public final /* synthetic */ C84338l f347514e;

        /* compiled from: Emitters.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: xx1.l$d$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f347515d;

            /* renamed from: e */
            public final /* synthetic */ C84338l f347516e;

            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.trackingCarousel.presentation.DealsTrackingCarouselUiModel$uiState$lambda$3$$inlined$map$1$2", m123675f = "DealsTrackingCarouselUiModel.kt", m123676l = {50}, m123677m = "emit")
            /* renamed from: xx1.l$d$a$a, reason: collision with other inner class name */
            public static final class C90319a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f347517d;

                /* renamed from: e */
                public int f347518e;

                public C90319a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f347517d = obj;
                    this.f347518e |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC5606j interfaceC5606j, C84338l c84338l) {
                this.f347515d = interfaceC5606j;
                this.f347516e = c84338l;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof xx1.C84338l.d.a.C90319a
                    if (r0 == 0) goto L13
                    r0 = r6
                    xx1.l$d$a$a r0 = (xx1.C84338l.d.a.C90319a) r0
                    int r1 = r0.f347518e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f347518e = r1
                    goto L18
                L13:
                    xx1.l$d$a$a r0 = new xx1.l$d$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f347517d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f347518e
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.m122984b(r6)
                    goto L7e
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.m122984b(r6)
                    aw3.j r4 = r4.f347515d
                    uz2.d r5 = (uz2.AbstractC76863d) r5
                    boolean r6 = r5 instanceof uz2.AbstractC76863d.Loading
                    if (r6 == 0) goto L3f
                    wx1.i$b r5 = wx1.AbstractC81038i.b.f334770a
                    goto L75
                L3f:
                    boolean r6 = r5 instanceof uz2.AbstractC76863d.Success
                    if (r6 == 0) goto L65
                    uz2.d$c r5 = (uz2.AbstractC76863d.Success) r5
                    java.lang.Object r5 = r5.mo240752a()
                    wx1.d r5 = (wx1.DealTrackingInsightsData) r5
                    if (r5 == 0) goto L58
                    wx1.i$c r6 = new wx1.i$c
                    wx1.h r5 = wx1.C81032c.m256289a(r5)
                    r6.<init>(r5)
                L56:
                    r5 = r6
                    goto L75
                L58:
                    wx1.i$a r5 = new wx1.i$a
                    java.lang.NullPointerException r6 = new java.lang.NullPointerException
                    java.lang.String r2 = "Data is null"
                    r6.<init>(r2)
                    r5.<init>(r6)
                    goto L75
                L65:
                    boolean r6 = r5 instanceof uz2.AbstractC76863d.Error
                    if (r6 == 0) goto L81
                    wx1.i$a r6 = new wx1.i$a
                    uz2.d$a r5 = (uz2.AbstractC76863d.Error) r5
                    java.lang.Throwable r5 = r5.getThrowable()
                    r6.<init>(r5)
                    goto L56
                L75:
                    r0.f347518e = r3
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L7e
                    return r1
                L7e:
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                L81:
                    kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
                    r4.<init>()
                    throw r4
                */
                throw new UnsupportedOperationException("Method not decompiled: xx1.C84338l.d.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public d(InterfaceC5604i interfaceC5604i, C84338l c84338l) {
            this.f347513d = interfaceC5604i;
            this.f347514e = c84338l;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j<? super AbstractC81038i> interfaceC5606j, Continuation continuation) {
            Object objCollect = this.f347513d.collect(new a(interfaceC5606j, this.f347514e), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    public C84338l(@NotNull C81039j fetchUseCase, @NotNull InterfaceC84103o0 coroutineScope) {
        Intrinsics.checkNotNullParameter(fetchUseCase, "fetchUseCase");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.fetchUseCase = fetchUseCase;
        this.coroutineScope = coroutineScope;
        InterfaceC5595d0<Integer> interfaceC5595d0M25715b = C5609k0.m25715b(1, 0, null, 6, null);
        this.retry = interfaceC5595d0M25715b;
        this.uiState = C5608k.m25683d0(C5608k.m25697k0(interfaceC5595d0M25715b, new c(null, this)), coroutineScope, InterfaceC5617o0.INSTANCE.m25748c(), AbstractC81038i.b.f334770a);
    }

    /* renamed from: c */
    public final void m265399c() {
        C84086k.m264625d(this.coroutineScope, null, null, new b(null), 3, null);
    }

    @NotNull
    /* renamed from: d */
    public final InterfaceC5625s0<AbstractC81038i> m265400d() {
        return this.uiState;
    }

    /* renamed from: e */
    public final void m265401e() {
        m265399c();
    }
}
