package androidx.compose.foundation.gestures;

import androidx.compose.foundation.EnumC2657v0;
import androidx.compose.foundation.gestures.AbstractC1929o;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p165d1.C21061g;
import p396l2.C42776y;
import p421m1.PointerInputChange;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: Draggable2D.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0000\u0018\u00002\u00020\u0001B\u008f\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012>\b\u0002\u0010\u0017\u001a8\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00150\r¢\u0006\u0002\b\u0016\u0012#\b\u0002\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00140\u0004\u0012>\b\u0002\u0010\u001b\u001a8\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00150\r¢\u0006\u0002\b\u0016\u0012#\b\u0002\u0010\u001c\u001a\u001d\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00140\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ\u0016\u0010\u001f\u001a\u00020\u0019*\u00020\u0019H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 J\u0016\u0010!\u001a\u00020\u000f*\u00020\u000fH\u0002ø\u0001\u0000¢\u0006\u0004\b!\u0010 JO\u0010&\u001a\u00020\u00142=\u0010%\u001a9\b\u0001\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110#¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00140\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00150\"H\u0096@¢\u0006\u0004\b&\u0010'J\u001a\u0010(\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b(\u0010)J\u001a\u0010*\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0019H\u0016ø\u0001\u0000¢\u0006\u0004\b*\u0010)J\u000f\u0010+\u001a\u00020\u0006H\u0016¢\u0006\u0004\b+\u0010,J\u0095\u0002\u0010-\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062>\b\u0002\u0010\u0017\u001a8\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00150\r¢\u0006\u0002\b\u00162>\b\u0002\u0010\u001b\u001a8\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00150\r¢\u0006\u0002\b\u00162#\b\u0002\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00140\u00042#\b\u0002\u0010\u001c\u001a\u001d\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00140\u0004¢\u0006\u0004\b-\u0010.R\u0016\u0010\u000b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010\f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00100RL\u0010\u0017\u001a8\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00150\r¢\u0006\u0002\b\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R1\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00140\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105RL\u0010\u001b\u001a8\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00150\r¢\u0006\u0002\b\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00103R1\u0010\u001c\u001a\u001d\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00140\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00105\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00068"}, m122960d2 = {"Landroidx/compose/foundation/gestures/t;", "Landroidx/compose/foundation/gestures/q;", "Landroidx/compose/foundation/gestures/u;", "state", "Lkotlin/Function1;", "Lm1/x;", "", "canDrag", "enabled", "La0/l;", "interactionSource", "startDragImmediately", "reverseDirection", "Lkotlin/Function3;", "Lxv3/o0;", "Ld1/g;", "Lkotlin/ParameterName;", "name", "startedPosition", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "onDragStarted", "onDragStart", "Ll2/y;", "velocity", "onDragStopped", "onDragStop", "<init>", "(Landroidx/compose/foundation/gestures/u;Lkotlin/jvm/functions/Function1;ZLa0/l;ZZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;)V", "h2", "(J)J", "i2", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/o$b;", "dragDelta", "forEachDelta", "Q1", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "U1", "(J)V", "V1", "Z1", "()Z", "j2", "(Landroidx/compose/foundation/gestures/u;Lkotlin/jvm/functions/Function1;ZLa0/l;ZZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "m", "Z", "n", "o", "Lkotlin/jvm/functions/Function3;", "p", "Lkotlin/jvm/functions/Function1;", "q", "r", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.gestures.t */
/* loaded from: classes.dex */
public final class C1939t extends AbstractC1933q {

    /* renamed from: m, reason: from kotlin metadata */
    public boolean startDragImmediately;

    /* renamed from: n, reason: from kotlin metadata */
    public boolean reverseDirection;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public Function3<? super InterfaceC84103o0, ? super C21061g, ? super Continuation<? super Unit>, ? extends Object> onDragStarted;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public Function1<? super C21061g, Unit> onDragStart;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public Function3<? super InterfaceC84103o0, ? super C42776y, ? super Continuation<? super Unit>, ? extends Object> onDragStopped;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public Function1<? super C42776y, Unit> onDragStop;

    /* compiled from: Draggable2D.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/gestures/n;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/n;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.Draggable2DNode$drag$2", m123675f = "Draggable2D.kt", m123676l = {416}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.t$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC1927n, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9759d;

        /* renamed from: e */
        public /* synthetic */ Object f9760e;

        /* renamed from: f */
        public final /* synthetic */ Function2<Function1<? super AbstractC1929o.b, Unit>, Continuation<? super Unit>, Object> f9761f;

        /* renamed from: g */
        public final /* synthetic */ C1939t f9762g;

        /* compiled from: Draggable2D.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/foundation/gestures/o$b;", "dragDelta", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/gestures/o$b;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.gestures.t$a$a, reason: collision with other inner class name */
        public static final class C89083a extends Lambda implements Function1<AbstractC1929o.b, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC1927n f9763d;

            /* renamed from: e */
            public final /* synthetic */ C1939t f9764e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89083a(InterfaceC1927n interfaceC1927n, C1939t c1939t) {
                super(1);
                this.f9763d = interfaceC1927n;
                this.f9764e = c1939t;
            }

            /* renamed from: a */
            public final void m7093a(@NotNull AbstractC1929o.b bVar) {
                this.f9763d.m6971a(this.f9764e.m7089i2(bVar.getDelta()));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC1929o.b bVar) {
                m7093a(bVar);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super Function1<? super AbstractC1929o.b, Unit>, ? super Continuation<? super Unit>, ? extends Object> function2, C1939t c1939t, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f9761f = function2;
            this.f9762g = c1939t;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            a aVar = new a(this.f9761f, this.f9762g, continuation);
            aVar.f9760e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9759d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC1927n interfaceC1927n = (InterfaceC1927n) this.f9760e;
                Function2<Function1<? super AbstractC1929o.b, Unit>, Continuation<? super Unit>, Object> function2 = this.f9761f;
                C89083a c89083a = new C89083a(interfaceC1927n, this.f9762g);
                this.f9759d = 1;
                if (function2.invoke(c89083a, this) == objM68194g) {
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
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC1927n interfaceC1927n, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC1927n, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Draggable2D.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.Draggable2DNode$onDragStarted$1", m123675f = "Draggable2D.kt", m123676l = {427}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.t$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9765d;

        /* renamed from: e */
        public /* synthetic */ Object f9766e;

        /* renamed from: g */
        public final /* synthetic */ long f9768g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j14, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f9768g = j14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            b bVar = C1939t.this.new b(this.f9768g, continuation);
            bVar.f9766e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9765d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f9766e;
                Function3 function3 = C1939t.this.onDragStarted;
                C21061g c21061gM61887d = C21061g.m61887d(this.f9768g);
                this.f9765d = 1;
                if (function3.invoke(interfaceC84103o0, c21061gM61887d, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Draggable2D.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.Draggable2DNode$onDragStopped$1", m123675f = "Draggable2D.kt", m123676l = {436}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.t$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9769d;

        /* renamed from: e */
        public /* synthetic */ Object f9770e;

        /* renamed from: g */
        public final /* synthetic */ long f9772g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j14, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f9772g = j14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            c cVar = C1939t.this.new c(this.f9772g, continuation);
            cVar.f9770e = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9769d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f9770e;
                Function3 function3 = C1939t.this.onDragStopped;
                C42776y c42776yM134894b = C42776y.m134894b(C1939t.this.m7088h2(this.f9772g));
                this.f9769d = 1;
                if (function3.invoke(interfaceC84103o0, c42776yM134894b, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public /* synthetic */ C1939t(InterfaceC1941u interfaceC1941u, Function1 function1, boolean z14, InterfaceC0016l interfaceC0016l, boolean z15, boolean z16, Function3 function3, Function1 function12, Function3 function32, Function1 function13, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC1941u, function1, z14, interfaceC0016l, z15, z16, (i14 & 64) != 0 ? C1937s.f9743a : function3, (i14 & 128) != 0 ? C1937s.f9744b : function12, (i14 & 256) != 0 ? C1937s.f9745c : function32, (i14 & 512) != 0 ? C1937s.f9746d : function13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h2 */
    public final long m7088h2(long j14) {
        return C42776y.m134905m(j14, this.reverseDirection ? -1.0f : 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i2 */
    public final long m7089i2(long j14) {
        return C21061g.m61902s(j14, this.reverseDirection ? -1.0f : 1.0f);
    }

    /* renamed from: k2 */
    public static /* synthetic */ void m7090k2(C1939t c1939t, InterfaceC1941u interfaceC1941u, Function1 function1, boolean z14, InterfaceC0016l interfaceC0016l, boolean z15, boolean z16, Function3 function3, Function3 function32, Function1 function12, Function1 function13, int i14, Object obj) {
        Function1 function14;
        C1939t c1939t2;
        InterfaceC1941u interfaceC1941u2;
        Function1 function15;
        boolean z17;
        InterfaceC0016l interfaceC0016l2;
        boolean z18;
        boolean z19;
        Function3 function33 = (i14 & 64) != 0 ? c1939t.onDragStarted : function3;
        Function3 function34 = (i14 & 128) != 0 ? c1939t.onDragStopped : function32;
        Function1 function16 = (i14 & 256) != 0 ? c1939t.onDragStart : function12;
        if ((i14 & 512) != 0) {
            function14 = c1939t.onDragStop;
            c1939t2 = c1939t;
            function15 = function1;
            z17 = z14;
            interfaceC0016l2 = interfaceC0016l;
            z18 = z15;
            z19 = z16;
            interfaceC1941u2 = interfaceC1941u;
        } else {
            function14 = function13;
            c1939t2 = c1939t;
            interfaceC1941u2 = interfaceC1941u;
            function15 = function1;
            z17 = z14;
            interfaceC0016l2 = interfaceC0016l;
            z18 = z15;
            z19 = z16;
        }
        c1939t2.m7091j2(interfaceC1941u2, function15, z17, interfaceC0016l2, z18, z19, function33, function34, function16, function14);
    }

    @Override // androidx.compose.foundation.gestures.AbstractC1933q
    /* renamed from: Q1 */
    public Object mo6846Q1(@NotNull Function2<? super Function1<? super AbstractC1929o.b, Unit>, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        EnumC2657v0 enumC2657v0 = EnumC2657v0.Default;
        new a(function2, this, null);
        throw null;
    }

    @Override // androidx.compose.foundation.gestures.AbstractC1933q
    /* renamed from: U1 */
    public void mo6847U1(long startedPosition) {
        this.onDragStart.invoke(C21061g.m61887d(startedPosition));
        if (!getIsAttached() || this.onDragStarted == C1937s.f9743a) {
            return;
        }
        C84086k.m264625d(getCoroutineScope(), null, null, new b(startedPosition, null), 3, null);
    }

    @Override // androidx.compose.foundation.gestures.AbstractC1933q
    /* renamed from: V1 */
    public void mo6848V1(long velocity) {
        this.onDragStop.invoke(C42776y.m134894b(velocity));
        if (!getIsAttached() || this.onDragStopped == C1937s.f9745c) {
            return;
        }
        C84086k.m264625d(getCoroutineScope(), null, null, new c(velocity, null), 3, null);
    }

    @Override // androidx.compose.foundation.gestures.AbstractC1933q
    /* renamed from: Z1, reason: from getter */
    public boolean getStartDragImmediately() {
        return this.startDragImmediately;
    }

    /* renamed from: j2 */
    public final void m7091j2(@NotNull InterfaceC1941u state, @NotNull Function1<? super PointerInputChange, Boolean> canDrag, boolean enabled, InterfaceC0016l interactionSource, boolean startDragImmediately, boolean reverseDirection, @NotNull Function3<? super InterfaceC84103o0, ? super C21061g, ? super Continuation<? super Unit>, ? extends Object> onDragStarted, @NotNull Function3<? super InterfaceC84103o0, ? super C42776y, ? super Continuation<? super Unit>, ? extends Object> onDragStopped, @NotNull Function1<? super C21061g, Unit> onDragStart, @NotNull Function1<? super C42776y, Unit> onDragStop) {
        boolean z14 = true;
        boolean z15 = !Intrinsics.m123810e(null, state);
        if (this.reverseDirection != reverseDirection) {
            this.reverseDirection = reverseDirection;
        } else {
            z14 = z15;
        }
        this.onDragStarted = onDragStarted;
        this.onDragStopped = onDragStopped;
        this.onDragStart = onDragStart;
        this.onDragStop = onDragStop;
        this.startDragImmediately = startDragImmediately;
        m7054b2(canDrag, enabled, interactionSource, null, z14);
    }

    public C1939t(@NotNull InterfaceC1941u interfaceC1941u, @NotNull Function1<? super PointerInputChange, Boolean> function1, boolean z14, InterfaceC0016l interfaceC0016l, boolean z15, boolean z16, @NotNull Function3<? super InterfaceC84103o0, ? super C21061g, ? super Continuation<? super Unit>, ? extends Object> function3, @NotNull Function1<? super C21061g, Unit> function12, @NotNull Function3<? super InterfaceC84103o0, ? super C42776y, ? super Continuation<? super Unit>, ? extends Object> function32, @NotNull Function1<? super C42776y, Unit> function13) {
        super(function1, z14, interfaceC0016l, null);
        this.startDragImmediately = z15;
        this.reverseDirection = z16;
        this.onDragStarted = function3;
        this.onDragStart = function12;
        this.onDragStopped = function32;
        this.onDragStop = function13;
    }
}
