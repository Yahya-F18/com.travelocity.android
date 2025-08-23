package androidx.compose.foundation.gestures;

import androidx.compose.foundation.EnumC2657v0;
import androidx.compose.foundation.gestures.AbstractC1929o;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p165d1.C21061g;
import p396l2.C42776y;
import p421m1.PointerInputChange;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: Draggable.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0000\u0018\u00002\u00020\u0001BÉ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012<\u0010\u0018\u001a8\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u000e¢\u0006\u0002\b\u0017\u0012<\u0010\u001b\u001a8\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u000e¢\u0006\u0002\b\u0017\u0012\u0006\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001eJ\u0016\u0010 \u001a\u00020\u001f*\u00020\u001fH\u0002ø\u0001\u0000¢\u0006\u0004\b \u0010!J\u0016\u0010\"\u001a\u00020\u0010*\u00020\u0010H\u0002ø\u0001\u0000¢\u0006\u0004\b\"\u0010!JO\u0010'\u001a\u00020\u00152=\u0010&\u001a9\b\u0001\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110$¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u00150\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00160#H\u0096@¢\u0006\u0004\b'\u0010(J\u001a\u0010)\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u0010H\u0016ø\u0001\u0000¢\u0006\u0004\b)\u0010*J\u001a\u0010+\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001fH\u0016ø\u0001\u0000¢\u0006\u0004\b+\u0010*J\u000f\u0010,\u001a\u00020\u0006H\u0016¢\u0006\u0004\b,\u0010-JÏ\u0001\u0010.\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u00062<\u0010\u0018\u001a8\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u000e¢\u0006\u0002\b\u00172<\u0010\u001b\u001a8\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u000e¢\u0006\u0002\b\u00172\u0006\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b.\u0010\u001eR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u0010\r\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104RL\u0010\u0018\u001a8\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u000e¢\u0006\u0002\b\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106RL\u0010\u001b\u001a8\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u000e¢\u0006\u0002\b\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00106R\u0016\u0010\u001c\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00104\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00069"}, m122960d2 = {"Landroidx/compose/foundation/gestures/x;", "Landroidx/compose/foundation/gestures/q;", "Landroidx/compose/foundation/gestures/y;", "state", "Lkotlin/Function1;", "Lm1/x;", "", "canDrag", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "enabled", "La0/l;", "interactionSource", "startDragImmediately", "Lkotlin/Function3;", "Lxv3/o0;", "Ld1/g;", "Lkotlin/ParameterName;", "name", "startedPosition", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "onDragStarted", "", "velocity", "onDragStopped", "reverseDirection", "<init>", "(Landroidx/compose/foundation/gestures/y;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/gestures/c0;ZLa0/l;ZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Z)V", "Ll2/y;", "i2", "(J)J", "j2", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/o$b;", "dragDelta", "forEachDelta", "Q1", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "U1", "(J)V", "V1", "Z1", "()Z", "k2", "m", "Landroidx/compose/foundation/gestures/y;", "n", "Landroidx/compose/foundation/gestures/c0;", "o", "Z", "p", "Lkotlin/jvm/functions/Function3;", "q", "r", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.gestures.x */
/* loaded from: classes.dex */
public final class C1947x extends AbstractC1933q {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public InterfaceC1949y state;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public EnumC1906c0 orientation;

    /* renamed from: o, reason: from kotlin metadata */
    public boolean startDragImmediately;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public Function3<? super InterfaceC84103o0, ? super C21061g, ? super Continuation<? super Unit>, ? extends Object> onDragStarted;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public Function3<? super InterfaceC84103o0, ? super Float, ? super Continuation<? super Unit>, ? extends Object> onDragStopped;

    /* renamed from: r, reason: from kotlin metadata */
    public boolean reverseDirection;

    /* compiled from: Draggable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/gestures/r;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/r;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.DraggableNode$drag$2", m123675f = "Draggable.kt", m123676l = {305}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.x$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC1935r, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9801d;

        /* renamed from: e */
        public /* synthetic */ Object f9802e;

        /* renamed from: f */
        public final /* synthetic */ Function2<Function1<? super AbstractC1929o.b, Unit>, Continuation<? super Unit>, Object> f9803f;

        /* renamed from: g */
        public final /* synthetic */ C1947x f9804g;

        /* compiled from: Draggable.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/foundation/gestures/o$b;", "dragDelta", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/gestures/o$b;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.gestures.x$a$a, reason: collision with other inner class name */
        public static final class C89084a extends Lambda implements Function1<AbstractC1929o.b, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC1935r f9805d;

            /* renamed from: e */
            public final /* synthetic */ C1947x f9806e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89084a(InterfaceC1935r interfaceC1935r, C1947x c1947x) {
                super(1);
                this.f9805d = interfaceC1935r;
                this.f9806e = c1947x;
            }

            /* renamed from: a */
            public final void m7133a(@NotNull AbstractC1929o.b bVar) {
                this.f9805d.dragBy(C1945w.m7119j(this.f9806e.m7130j2(bVar.getDelta()), this.f9806e.orientation));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC1929o.b bVar) {
                m7133a(bVar);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super Function1<? super AbstractC1929o.b, Unit>, ? super Continuation<? super Unit>, ? extends Object> function2, C1947x c1947x, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f9803f = function2;
            this.f9804g = c1947x;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            a aVar = new a(this.f9803f, this.f9804g, continuation);
            aVar.f9802e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9801d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC1935r interfaceC1935r = (InterfaceC1935r) this.f9802e;
                Function2<Function1<? super AbstractC1929o.b, Unit>, Continuation<? super Unit>, Object> function2 = this.f9803f;
                C89084a c89084a = new C89084a(interfaceC1935r, this.f9804g);
                this.f9801d = 1;
                if (function2.invoke(c89084a, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC1935r interfaceC1935r, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC1935r, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Draggable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.DraggableNode$onDragStarted$1", m123675f = "Draggable.kt", m123676l = {314}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.x$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9807d;

        /* renamed from: e */
        public /* synthetic */ Object f9808e;

        /* renamed from: g */
        public final /* synthetic */ long f9810g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j14, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f9810g = j14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            b bVar = C1947x.this.new b(this.f9810g, continuation);
            bVar.f9808e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9807d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f9808e;
                Function3 function3 = C1947x.this.onDragStarted;
                C21061g c21061gM61887d = C21061g.m61887d(this.f9810g);
                this.f9807d = 1;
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

    /* compiled from: Draggable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.DraggableNode$onDragStopped$1", m123675f = "Draggable.kt", m123676l = {321}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.x$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9811d;

        /* renamed from: e */
        public /* synthetic */ Object f9812e;

        /* renamed from: g */
        public final /* synthetic */ long f9814g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j14, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f9814g = j14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            c cVar = C1947x.this.new c(this.f9814g, continuation);
            cVar.f9812e = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9811d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f9812e;
                Function3 function3 = C1947x.this.onDragStopped;
                Float fM123671c = Boxing.m123671c(C1945w.m7120k(C1947x.this.m7129i2(this.f9814g), C1947x.this.orientation));
                this.f9811d = 1;
                if (function3.invoke(interfaceC84103o0, fM123671c, this) == objM68194g) {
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

    public C1947x(@NotNull InterfaceC1949y interfaceC1949y, @NotNull Function1<? super PointerInputChange, Boolean> function1, @NotNull EnumC1906c0 enumC1906c0, boolean z14, InterfaceC0016l interfaceC0016l, boolean z15, @NotNull Function3<? super InterfaceC84103o0, ? super C21061g, ? super Continuation<? super Unit>, ? extends Object> function3, @NotNull Function3<? super InterfaceC84103o0, ? super Float, ? super Continuation<? super Unit>, ? extends Object> function32, boolean z16) {
        super(function1, z14, interfaceC0016l, enumC1906c0);
        this.state = interfaceC1949y;
        this.orientation = enumC1906c0;
        this.startDragImmediately = z15;
        this.onDragStarted = function3;
        this.onDragStopped = function32;
        this.reverseDirection = z16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i2 */
    public final long m7129i2(long j14) {
        return C42776y.m134905m(j14, this.reverseDirection ? -1.0f : 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j2 */
    public final long m7130j2(long j14) {
        return C21061g.m61902s(j14, this.reverseDirection ? -1.0f : 1.0f);
    }

    @Override // androidx.compose.foundation.gestures.AbstractC1933q
    /* renamed from: Q1 */
    public Object mo6846Q1(@NotNull Function2<? super Function1<? super AbstractC1929o.b, Unit>, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        Object objDrag = this.state.drag(EnumC2657v0.UserInput, new a(function2, this, null), continuation);
        return objDrag == C23268a.m68194g() ? objDrag : Unit.f159932a;
    }

    @Override // androidx.compose.foundation.gestures.AbstractC1933q
    /* renamed from: U1 */
    public void mo6847U1(long startedPosition) {
        if (!getIsAttached() || Intrinsics.m123810e(this.onDragStarted, C1945w.f9790a)) {
            return;
        }
        C84086k.m264625d(getCoroutineScope(), null, null, new b(startedPosition, null), 3, null);
    }

    @Override // androidx.compose.foundation.gestures.AbstractC1933q
    /* renamed from: V1 */
    public void mo6848V1(long velocity) {
        if (!getIsAttached() || Intrinsics.m123810e(this.onDragStopped, C1945w.f9791b)) {
            return;
        }
        C84086k.m264625d(getCoroutineScope(), null, null, new c(velocity, null), 3, null);
    }

    @Override // androidx.compose.foundation.gestures.AbstractC1933q
    /* renamed from: Z1, reason: from getter */
    public boolean getStartDragImmediately() {
        return this.startDragImmediately;
    }

    /* renamed from: k2 */
    public final void m7131k2(@NotNull InterfaceC1949y state, @NotNull Function1<? super PointerInputChange, Boolean> canDrag, @NotNull EnumC1906c0 orientation, boolean enabled, InterfaceC0016l interactionSource, boolean startDragImmediately, @NotNull Function3<? super InterfaceC84103o0, ? super C21061g, ? super Continuation<? super Unit>, ? extends Object> onDragStarted, @NotNull Function3<? super InterfaceC84103o0, ? super Float, ? super Continuation<? super Unit>, ? extends Object> onDragStopped, boolean reverseDirection) {
        boolean z14;
        boolean z15 = true;
        if (Intrinsics.m123810e(this.state, state)) {
            z14 = false;
        } else {
            this.state = state;
            z14 = true;
        }
        if (this.orientation != orientation) {
            this.orientation = orientation;
            z14 = true;
        }
        if (this.reverseDirection != reverseDirection) {
            this.reverseDirection = reverseDirection;
        } else {
            z15 = z14;
        }
        this.onDragStarted = onDragStarted;
        this.onDragStopped = onDragStopped;
        this.startDragImmediately = startDragImmediately;
        m7054b2(canDrag, enabled, interactionSource, orientation, z15);
    }
}
