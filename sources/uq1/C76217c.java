package uq1;

import com.expedia.bookings.utils.Constants;
import du3.C23268a;
import java.util.List;
import kotlin.C76878a;
import kotlin.C76883b0;
import kotlin.C76926m;
import kotlin.InterfaceC76970z;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p396l2.C42769r;
import p396l2.C42776y;
import p421m1.PointerInputChange;
import p436n1.C53535d;
import uq1.C76217c;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: ZoomState.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001Bk\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010JF\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u0018H\u0096@¢\u0006\u0004\b\u001b\u0010\u001cJ\u001e\u0010\u001f\u001a\u00020\u001a2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001dH\u0096@¢\u0006\u0004\b\u001f\u0010 J<\u0010\"\u001a\u00020\u001a2\b\b\u0002\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\u00042\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001dH\u0086@¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u0002H\u0010¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u001aH\u0082@¢\u0006\u0004\b'\u0010(J\u001f\u0010,\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u0011H\u0002¢\u0006\u0004\b,\u0010-J\u001e\u00100\u001a\u00020/2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001dH\u0082@¢\u0006\u0004\b0\u0010 J\u000f\u00101\u001a\u00020\u001aH\u0002¢\u0006\u0004\b1\u00102R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b9\u00106\u001a\u0004\b:\u00108R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010@\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00106¨\u0006A"}, m122960d2 = {"Luq1/c;", "Luq1/t;", "Ll2/r;", "contentSize", "", "initialZoom", "minZoom", "maxZoom", "", "fling", "moveToBounds", "zoomable", "pannable", "rotatable", "limitPan", "<init>", "(JFFFZZZZZZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ld1/g;", "centroid", "pan", "zoom", "rotation", "Lm1/x;", "mainPointer", "", "changes", "", "Q", "(JJFFLm1/x;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function0;", "onBoundsCalculated", "S", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onAnimationEnd", "O", "(JFFLkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "size", "k", "(J)J", "V", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "timeMillis", "position", "L", "(JJ)V", "onFlingStart", "Lxv3/b2;", "M", "W", "()V", "n", "J", "o", "Z", "N", "()Z", "p", "getMoveToBounds", "Ln1/d;", "q", "Ln1/d;", "velocityTracker", "r", "doubleTapped", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uq1.c */
/* loaded from: classes18.dex */
public class C76217c extends C76234t {

    /* renamed from: n, reason: from kotlin metadata */
    public final long contentSize;

    /* renamed from: o, reason: from kotlin metadata */
    public final boolean fling;

    /* renamed from: p, reason: from kotlin metadata */
    public final boolean moveToBounds;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final C53535d velocityTracker;

    /* renamed from: r, reason: from kotlin metadata */
    public boolean doubleTapped;

    /* compiled from: ZoomState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lxv3/b2;", "<anonymous>", "(Lxv3/o0;)Lxv3/b2;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.image.zoom.EnhancedZoomState$fling$2", m123675f = "ZoomState.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: uq1.c$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InterfaceC84046b2>, Object> {

        /* renamed from: d */
        public int f309095d;

        /* renamed from: e */
        public /* synthetic */ Object f309096e;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f309098g;

        /* compiled from: ZoomState.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.image.zoom.EnhancedZoomState$fling$2$1", m123675f = "ZoomState.kt", m123676l = {144}, m123677m = "invokeSuspend")
        /* renamed from: uq1.c$a$a, reason: collision with other inner class name */
        public static final class C90190a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f309099d;

            /* renamed from: e */
            public final /* synthetic */ C76217c f309100e;

            /* renamed from: f */
            public final /* synthetic */ long f309101f;

            /* renamed from: g */
            public final /* synthetic */ Ref.BooleanRef f309102g;

            /* renamed from: h */
            public final /* synthetic */ Function0<Unit> f309103h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90190a(C76217c c76217c, long j14, Ref.BooleanRef booleanRef, Function0<Unit> function0, Continuation<? super C90190a> continuation) {
                super(2, continuation);
                this.f309100e = c76217c;
                this.f309101f = j14;
                this.f309102g = booleanRef;
                this.f309103h = function0;
            }

            /* renamed from: n */
            public static final Unit m238767n(Ref.BooleanRef booleanRef, Function0 function0, C76878a c76878a) {
                if (!booleanRef.f160321d) {
                    function0.invoke();
                    booleanRef.f160321d = true;
                }
                return Unit.f159932a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C90190a(this.f309100e, this.f309101f, this.f309102g, this.f309103h, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f309099d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C76878a<Float, C76926m> c76878aM238825i = this.f309100e.m238825i();
                    Float fM123671c = Boxing.m123671c(C21061g.m61896m(this.f309101f));
                    InterfaceC76970z<Float> interfaceC76970zM240853c = C76883b0.m240853c(0.0f, 20.0f, 1, null);
                    final Ref.BooleanRef booleanRef = this.f309102g;
                    final Function0<Unit> function0 = this.f309103h;
                    Function1<? super C76878a<Float, V>, Unit> function1 = new Function1() { // from class: uq1.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C76217c.a.C90190a.m238767n(booleanRef, function0, (C76878a) obj2);
                        }
                    };
                    this.f309099d = 1;
                    if (c76878aM238825i.m240814e(fM123671c, interfaceC76970zM240853c, function1, this) == objM68194g) {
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
                return ((C90190a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: ZoomState.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.image.zoom.EnhancedZoomState$fling$2$2", m123675f = "ZoomState.kt", m123676l = {158}, m123677m = "invokeSuspend")
        /* renamed from: uq1.c$a$b */
        public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f309104d;

            /* renamed from: e */
            public final /* synthetic */ C76217c f309105e;

            /* renamed from: f */
            public final /* synthetic */ long f309106f;

            /* renamed from: g */
            public final /* synthetic */ Ref.BooleanRef f309107g;

            /* renamed from: h */
            public final /* synthetic */ Function0<Unit> f309108h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C76217c c76217c, long j14, Ref.BooleanRef booleanRef, Function0<Unit> function0, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f309105e = c76217c;
                this.f309106f = j14;
                this.f309107g = booleanRef;
                this.f309108h = function0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: n */
            public static final Unit m238769n(Ref.BooleanRef booleanRef, Function0 function0, C76878a c76878a) {
                if (!booleanRef.f160321d) {
                    function0.invoke();
                    booleanRef.f160321d = true;
                }
                return Unit.f159932a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f309105e, this.f309106f, this.f309107g, this.f309108h, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f309104d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C76878a<Float, C76926m> c76878aM238826j = this.f309105e.m238826j();
                    Float fM123671c = Boxing.m123671c(C21061g.m61897n(this.f309106f));
                    InterfaceC76970z<Float> interfaceC76970zM240853c = C76883b0.m240853c(0.0f, 20.0f, 1, null);
                    final Ref.BooleanRef booleanRef = this.f309107g;
                    final Function0<Unit> function0 = this.f309108h;
                    Function1<? super C76878a<Float, V>, Unit> function1 = new Function1() { // from class: uq1.d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C76217c.a.b.m238769n(booleanRef, function0, (C76878a) obj2);
                        }
                    };
                    this.f309104d = 1;
                    if (c76878aM238826j.m240814e(fM123671c, interfaceC76970zM240853c, function1, this) == objM68194g) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function0<Unit> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f309098g = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = C76217c.this.new a(this.f309098g, continuation);
            aVar.f309096e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f309095d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f309096e;
            long jM167757b = C76217c.this.velocityTracker.m167757b();
            long jM61909a = C21062h.m61909a(C42776y.m134900h(jM167757b), C42776y.m134901i(jM167757b));
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            C84086k.m264625d(interfaceC84103o0, null, null, new C90190a(C76217c.this, jM61909a, booleanRef, this.f309098g, null), 3, null);
            return C84086k.m264625d(interfaceC84103o0, null, null, new b(C76217c.this, jM61909a, booleanRef, this.f309098g, null), 3, null);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super InterfaceC84046b2> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ZoomState.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.image.zoom.EnhancedZoomState", m123675f = "ZoomState.kt", m123676l = {109}, m123677m = "onDoubleTap-ULxng0E")
    /* renamed from: uq1.c$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public Object f309109d;

        /* renamed from: e */
        public /* synthetic */ Object f309110e;

        /* renamed from: g */
        public int f309112g;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f309110e = obj;
            this.f309112g |= Integer.MIN_VALUE;
            return C76217c.this.m238760O(0L, 0.0f, 0.0f, null, this);
        }
    }

    /* compiled from: ZoomState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.image.zoom.EnhancedZoomState$onGesture$2", m123675f = "ZoomState.kt", m123676l = {58}, m123677m = "invokeSuspend")
    /* renamed from: uq1.c$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f309113d;

        /* renamed from: f */
        public final /* synthetic */ long f309115f;

        /* renamed from: g */
        public final /* synthetic */ long f309116g;

        /* renamed from: h */
        public final /* synthetic */ float f309117h;

        /* renamed from: i */
        public final /* synthetic */ float f309118i;

        /* renamed from: j */
        public final /* synthetic */ List<PointerInputChange> f309119j;

        /* renamed from: k */
        public final /* synthetic */ PointerInputChange f309120k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j14, long j15, float f14, float f15, List<PointerInputChange> list, PointerInputChange pointerInputChange, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f309115f = j14;
            this.f309116g = j15;
            this.f309117h = f14;
            this.f309118i = f15;
            this.f309119j = list;
            this.f309120k = pointerInputChange;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C76217c.this.new c(this.f309115f, this.f309116g, this.f309117h, this.f309118i, this.f309119j, this.f309120k, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            c cVar;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f309113d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C76217c.this.doubleTapped = false;
                C76217c c76217c = C76217c.this;
                long j14 = this.f309115f;
                long j15 = this.f309116g;
                float f14 = this.f309117h;
                float f15 = this.f309118i;
                this.f309113d = 1;
                cVar = this;
                if (c76217c.m238820E(j14, j15, f14, f15, cVar) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                cVar = this;
            }
            if (C76217c.this.getFling() && cVar.f309119j.size() == 1) {
                C76217c.this.m238757L(cVar.f309120k.getUptimeMillis(), cVar.f309120k.getPosition());
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ZoomState.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.image.zoom.EnhancedZoomState", m123675f = "ZoomState.kt", m123676l = {82, 92}, m123677m = "onGestureEnd$suspendImpl")
    /* renamed from: uq1.c$d */
    public static final class d extends ContinuationImpl {

        /* renamed from: d */
        public Object f309121d;

        /* renamed from: e */
        public /* synthetic */ Object f309122e;

        /* renamed from: g */
        public int f309124g;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f309122e = obj;
            this.f309124g |= Integer.MIN_VALUE;
            return C76217c.m238756U(C76217c.this, null, this);
        }
    }

    /* compiled from: ZoomState.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.image.zoom.EnhancedZoomState", m123675f = "ZoomState.kt", m123676l = {Constants.SWIPE_MIN_DISTANCE}, m123677m = "resetToValidBounds")
    /* renamed from: uq1.c$e */
    public static final class e extends ContinuationImpl {

        /* renamed from: d */
        public Object f309125d;

        /* renamed from: e */
        public /* synthetic */ Object f309126e;

        /* renamed from: g */
        public int f309128g;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f309126e = obj;
            this.f309128g |= Integer.MIN_VALUE;
            return C76217c.this.m238763V(this);
        }
    }

    public /* synthetic */ C76217c(long j14, float f14, float f15, float f16, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, f14, f15, f16, z14, z15, z16, z17, z18, z19);
    }

    /* renamed from: P */
    public static /* synthetic */ Object m238753P(C76217c c76217c, long j14, float f14, float f15, Function0 function0, Continuation continuation, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onDoubleTap-ULxng0E");
        }
        if ((i14 & 1) != 0) {
            j14 = C21061g.INSTANCE.m61908c();
        }
        long j15 = j14;
        if ((i14 & 2) != 0) {
            f14 = 1.0f;
        }
        float f16 = f14;
        if ((i14 & 4) != 0) {
            f15 = 0.0f;
        }
        return c76217c.m238760O(j15, f16, f15, function0, continuation);
    }

    /* renamed from: R */
    public static /* synthetic */ Object m238754R(C76217c c76217c, long j14, long j15, float f14, float f15, PointerInputChange pointerInputChange, List<PointerInputChange> list, Continuation<? super Unit> continuation) {
        Object objM264718e = C84107p0.m264718e(c76217c.new c(j14, j15, f14, f15, list, pointerInputChange, null), continuation);
        return objM264718e == C23268a.m68194g() ? objM264718e : Unit.f159932a;
    }

    /* renamed from: T */
    public static final Unit m238755T(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0073, code lost:
    
        if (r5.m238763V(r0) == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: U */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object m238756U(uq1.C76217c r5, final kotlin.jvm.functions.Function0<kotlin.Unit> r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            boolean r0 = r7 instanceof uq1.C76217c.d
            if (r0 == 0) goto L13
            r0 = r7
            uq1.c$d r0 = (uq1.C76217c.d) r0
            int r1 = r0.f309124g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f309124g = r1
            goto L18
        L13:
            uq1.c$d r0 = new uq1.c$d
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f309122e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f309124g
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.m122984b(r7)
            goto L76
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            java.lang.Object r5 = r0.f309121d
            uq1.c r5 = (uq1.C76217c) r5
            kotlin.ResultKt.m122984b(r7)
            goto L66
        L3c:
            kotlin.ResultKt.m122984b(r7)
            boolean r7 = r5.doubleTapped
            if (r7 != 0) goto L79
            boolean r7 = r5.fling
            if (r7 == 0) goto L61
            float r7 = r5.m238833r()
            r2 = 1065353216(0x3f800000, float:1.0)
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 <= 0) goto L61
            uq1.a r7 = new uq1.a
            r7.<init>()
            r0.f309121d = r5
            r0.f309124g = r4
            java.lang.Object r6 = r5.m238758M(r7, r0)
            if (r6 != r1) goto L66
            goto L75
        L61:
            r6.invoke()
            kotlin.Unit r6 = kotlin.Unit.f159932a
        L66:
            boolean r6 = r5.moveToBounds
            if (r6 == 0) goto L79
            r6 = 0
            r0.f309121d = r6
            r0.f309124g = r3
            java.lang.Object r5 = r5.m238763V(r0)
            if (r5 != r1) goto L76
        L75:
            return r1
        L76:
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        L79:
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: uq1.C76217c.m238756U(uq1.c, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: L */
    public final void m238757L(long timeMillis, long position) {
        this.velocityTracker.m167756a(timeMillis, position);
    }

    /* renamed from: M */
    public final Object m238758M(Function0<Unit> function0, Continuation<? super InterfaceC84046b2> continuation) {
        return C84107p0.m264718e(new a(function0, null), continuation);
    }

    /* renamed from: N, reason: from getter */
    public final boolean getFling() {
        return this.fling;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m238760O(long r8, float r10, float r11, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            r7 = this;
            boolean r0 = r13 instanceof uq1.C76217c.b
            if (r0 == 0) goto L14
            r0 = r13
            uq1.c$b r0 = (uq1.C76217c.b) r0
            int r1 = r0.f309112g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f309112g = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            uq1.c$b r0 = new uq1.c$b
            r0.<init>(r13)
            goto L12
        L1a:
            java.lang.Object r13 = r6.f309110e
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r6.f309112g
            r2 = 1
            if (r1 == 0) goto L38
            if (r1 != r2) goto L30
            java.lang.Object r7 = r6.f309109d
            r12 = r7
            kotlin.jvm.functions.Function0 r12 = (kotlin.jvm.functions.Function0) r12
            kotlin.ResultKt.m122984b(r13)
            goto L53
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L38:
            kotlin.ResultKt.m122984b(r13)
            r7.doubleTapped = r2
            boolean r13 = r7.fling
            if (r13 == 0) goto L44
            r7.m238764W()
        L44:
            r6.f309109d = r12
            r6.f309112g = r2
            r1 = r7
            r2 = r8
            r4 = r10
            r5 = r11
            java.lang.Object r7 = r1.m238837v(r2, r4, r5, r6)
            if (r7 != r0) goto L53
            return r0
        L53:
            r12.invoke()
            kotlin.Unit r7 = kotlin.Unit.f159932a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: uq1.C76217c.m238760O(long, float, float, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: Q */
    public Object m238761Q(long j14, long j15, float f14, float f15, @NotNull PointerInputChange pointerInputChange, @NotNull List<PointerInputChange> list, @NotNull Continuation<? super Unit> continuation) {
        return m238754R(this, j14, j15, f14, f15, pointerInputChange, list, continuation);
    }

    /* renamed from: S */
    public Object m238762S(@NotNull Function0<Unit> function0, @NotNull Continuation<? super Unit> continuation) {
        return m238756U(this, function0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m238763V(kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof uq1.C76217c.e
            if (r0 == 0) goto L14
            r0 = r12
            uq1.c$e r0 = (uq1.C76217c.e) r0
            int r1 = r0.f309128g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f309128g = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            uq1.c$e r0 = new uq1.c$e
            r0.<init>(r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.f309126e
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r6.f309128g
            r2 = 1
            if (r1 == 0) goto L37
            if (r1 != r2) goto L2f
            java.lang.Object r11 = r6.f309125d
            uq1.c r11 = (uq1.C76217c) r11
            kotlin.ResultKt.m122984b(r12)
            goto L7b
        L2f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L37:
            kotlin.ResultKt.m122984b(r12)
            float r12 = r11.m238833r()
            r1 = 1065353216(0x3f800000, float:1.0)
            float r4 = kotlin.ranges.C41123b.m123968f(r12, r1)
            long r7 = r11.m238827l()
            long r9 = r11.m238829n()
            float r12 = p165d1.C21061g.m61896m(r7)
            float r12 = -r12
            float r1 = p165d1.C21061g.m61896m(r7)
            kotlin.ranges.ClosedFloatingPointRange r12 = lu3.C45420c.m143229b(r12, r1)
            float r1 = p165d1.C21061g.m61897n(r7)
            float r1 = -r1
            float r3 = p165d1.C21061g.m61897n(r7)
            kotlin.ranges.ClosedFloatingPointRange r1 = lu3.C45420c.m143229b(r1, r3)
            long r7 = uq1.C76216b0.m238740g(r9, r12, r1)
            r6.f309125d = r11
            r6.f309128g = r2
            r5 = 0
            r2 = r7
            r7 = 4
            r8 = 0
            r1 = r11
            java.lang.Object r11 = uq1.C76234t.m238814w(r1, r2, r4, r5, r6, r7, r8)
            if (r11 != r0) goto L7a
            return r0
        L7a:
            r11 = r1
        L7b:
            r11.m238764W()
            kotlin.Unit r11 = kotlin.Unit.f159932a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: uq1.C76217c.m238763V(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: W */
    public final void m238764W() {
        this.velocityTracker.m167761f();
    }

    @Override // uq1.C76234t
    /* renamed from: k */
    public long mo238765k(long size) {
        int iM134846g;
        int iM134845f;
        if (C42769r.m134844e(this.contentSize, C42769r.INSTANCE.m134850a())) {
            iM134846g = C42769r.m134846g(size);
            iM134845f = C42769r.m134845f(size);
        } else {
            iM134846g = C42769r.m134846g(this.contentSize);
            iM134845f = C42769r.m134845f(this.contentSize);
        }
        return C21062h.m61909a(C41123b.m123968f(((iM134846g * m238833r()) - C42769r.m134846g(size)) / 2.0f, 0.0f), C41123b.m123968f(((iM134845f * m238833r()) - C42769r.m134845f(size)) / 2.0f, 0.0f));
    }

    public C76217c(long j14, float f14, float f15, float f16, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19) {
        super(f14, 0.0f, f15, f16, z16, z17, z18, z19);
        this.contentSize = j14;
        this.fling = z14;
        this.moveToBounds = z15;
        this.velocityTracker = new C53535d();
    }
}
