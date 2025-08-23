package androidx.compose.material;

import androidx.compose.foundation.EnumC2657v0;
import androidx.compose.foundation.gestures.InterfaceC1935r;
import androidx.compose.foundation.gestures.InterfaceC1949y;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import kotlin.C53480p1;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53429e1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC76910i;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnchoredDraggable.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b(\b\u0001\u0018\u0000 B*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u00018Bs\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\f\u0012#\b\u0002\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0005¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010#\u001a\u00020\"2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\b\b\u0002\u0010!\u001a\u00028\u0000¢\u0006\u0004\b#\u0010$J\u0018\u0010%\u001a\u00020\"2\u0006\u0010\u0015\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b%\u0010&J^\u0010/\u001a\u00020\"2\b\b\u0002\u0010(\u001a\u00020'2B\u0010.\u001a>\b\u0001\u0012\u0004\u0012\u00020*\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u001f¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(+\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0,\u0012\u0006\u0012\u0004\u0018\u00010\u00020)¢\u0006\u0002\b-H\u0086@¢\u0006\u0004\b/\u00100J{\u00102\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00028\u00002\b\b\u0002\u0010(\u001a\u00020'2W\u0010.\u001aS\b\u0001\u0012\u0004\u0012\u00020*\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u001f¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(+\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0,\u0012\u0006\u0012\u0004\u0018\u00010\u000201¢\u0006\u0002\b-H\u0086@¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u0005H\u0000¢\u0006\u0004\b5\u00106J\u0015\u00107\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u0005¢\u0006\u0004\b7\u00106R5\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\f8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR5\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bD\u00109\u001a\u0004\bE\u0010;R\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u001a\u0010O\u001a\u00020J8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR+\u0010\u0014\u001a\u00028\u00002\u0006\u0010P\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u001b\u0010\u001a\u001a\u00028\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010TR\u001b\u0010[\u001a\u00028\u00008@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b/\u0010X\u001a\u0004\bZ\u0010TR+\u0010\u0013\u001a\u00020\u00052\u0006\u0010P\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b2\u0010\\\u001a\u0004\b]\u0010\u001e\"\u0004\b^\u0010_R\u001b\u0010b\u001a\u00020\u00058GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b`\u0010X\u001a\u0004\ba\u0010\u001eR+\u0010e\u001a\u00020\u00052\u0006\u0010P\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\\\u001a\u0004\bc\u0010\u001e\"\u0004\bd\u0010_R/\u0010h\u001a\u0004\u0018\u00018\u00002\b\u0010P\u001a\u0004\u0018\u00018\u00008B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010R\u001a\u0004\bf\u0010T\"\u0004\bg\u0010VR7\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\f\u0010P\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b7\u0010R\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\u0014\u0010n\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010mR\u0011\u0010q\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\bo\u0010p¨\u0006r"}, m122960d2 = {"Landroidx/compose/material/c;", "T", "", "initialValue", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "totalDistance", "positionalThreshold", "Lkotlin/Function0;", "velocityThreshold", "Lv/i;", "animationSpec", "newValue", "", "confirmValueChange", "<init>", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lv/i;Lkotlin/jvm/functions/Function1;)V", "offset", "currentValue", "velocity", "l", "(FLjava/lang/Object;F)Ljava/lang/Object;", "m", "(FLjava/lang/Object;)Ljava/lang/Object;", "targetValue", "I", "(Ljava/lang/Object;)Z", "B", "()F", "Landroidx/compose/material/u0;", "newAnchors", "newTarget", "", "J", "(Landroidx/compose/material/u0;Ljava/lang/Object;)V", "H", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/v0;", "dragPriority", "Lkotlin/Function3;", "Landroidx/compose/material/a;", "anchors", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "block", "i", "(Landroidx/compose/foundation/v0;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function4;", "j", "(Ljava/lang/Object;Landroidx/compose/foundation/v0;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delta", "A", "(F)F", "n", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", "getPositionalThreshold$material_release", "()Lkotlin/jvm/functions/Function1;", "b", "Lkotlin/jvm/functions/Function0;", "getVelocityThreshold$material_release", "()Lkotlin/jvm/functions/Function0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lv/i;", "p", "()Lv/i;", "d", "r", "Landroidx/compose/material/u1;", "e", "Landroidx/compose/material/u1;", "dragMutex", "Landroidx/compose/foundation/gestures/y;", PhoneLaunchActivity.TAG, "Landroidx/compose/foundation/gestures/y;", "u", "()Landroidx/compose/foundation/gestures/y;", "draggableState", "<set-?>", "g", "Ln0/i1;", "s", "()Ljava/lang/Object;", "D", "(Ljava/lang/Object;)V", "h", "Ln0/d3;", "y", "q", "closestValue", "Ln0/e1;", "w", "G", "(F)V", "k", "x", "progress", Defaults.ABLY_VERSION_PARAM, "F", "lastVelocity", "t", "E", "dragTarget", "o", "()Landroidx/compose/material/u0;", "C", "(Landroidx/compose/material/u0;)V", "Landroidx/compose/material/a;", "anchoredDragScope", "z", "()Z", "isAnimationRunning", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.c */
/* loaded from: classes.dex */
public final class C2718c<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function1<Float, Float> positionalThreshold;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<Float> velocityThreshold;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76910i<Float> animationSpec;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<T, Boolean> confirmValueChange;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 currentValue;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C2820u1 dragMutex = new C2820u1();

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1949y draggableState = new h(this);

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3 targetValue = C53493s2.m167617d(new j(this));

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3 closestValue = C53493s2.m167617d(new g(this));

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53429e1 offset = C53480p1.m167583a(Float.NaN);

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3 progress = C53493s2.m167618e(C53493s2.m167633t(), new i(this));

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53429e1 lastVelocity = C53480p1.m167583a(0.0f);

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 dragTarget = C53513x2.m167685f(null, null, 2, null);

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 anchors = C53513x2.m167685f(C2712b.m10619i(), null, 2, null);

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2706a anchoredDragScope = new f(this);

    /* compiled from: AnchoredDraggable.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.material.AnchoredDraggableState", m123675f = "AnchoredDraggable.kt", m123676l = {539}, m123677m = "anchoredDrag")
    /* renamed from: androidx.compose.material.c$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public Object f14190d;

        /* renamed from: e */
        public /* synthetic */ Object f14191e;

        /* renamed from: f */
        public final /* synthetic */ C2718c<T> f14192f;

        /* renamed from: g */
        public int f14193g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C2718c<T> c2718c, Continuation<? super b> continuation) {
            super(continuation);
            this.f14192f = c2718c;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f14191e = obj;
            this.f14193g |= Integer.MIN_VALUE;
            return this.f14192f.m10662i(null, null, this);
        }
    }

    /* compiled from: AnchoredDraggable.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\u008a@"}, m122960d2 = {"<anonymous>", "", "T"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.material.AnchoredDraggableState$anchoredDrag$2", m123675f = "AnchoredDraggable.kt", m123676l = {540}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material.c$c */
    public static final class c extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f14194d;

        /* renamed from: e */
        public final /* synthetic */ C2718c<T> f14195e;

        /* renamed from: f */
        public final /* synthetic */ Function3<InterfaceC2706a, InterfaceC2819u0<T>, Continuation<? super Unit>, Object> f14196f;

        /* compiled from: AnchoredDraggable.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"T", "Landroidx/compose/material/u0;", "g", "()Landroidx/compose/material/u0;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.c$c$a */
        public static final class a extends Lambda implements Function0<InterfaceC2819u0<T>> {

            /* renamed from: d */
            public final /* synthetic */ C2718c<T> f14197d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2718c<T> c2718c) {
                super(0);
                this.f14197d = c2718c;
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final InterfaceC2819u0<T> invoke() {
                return this.f14197d.m10667o();
            }
        }

        /* compiled from: AnchoredDraggable.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "Landroidx/compose/material/u0;", "latestAnchors", "", "<anonymous>", "(Landroidx/compose/material/u0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.material.AnchoredDraggableState$anchoredDrag$2$2", m123675f = "AnchoredDraggable.kt", m123676l = {541}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.material.c$c$b */
        public static final class b extends SuspendLambda implements Function2<InterfaceC2819u0<T>, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f14198d;

            /* renamed from: e */
            public /* synthetic */ Object f14199e;

            /* renamed from: f */
            public final /* synthetic */ Function3<InterfaceC2706a, InterfaceC2819u0<T>, Continuation<? super Unit>, Object> f14200f;

            /* renamed from: g */
            public final /* synthetic */ C2718c<T> f14201g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(Function3<? super InterfaceC2706a, ? super InterfaceC2819u0<T>, ? super Continuation<? super Unit>, ? extends Object> function3, C2718c<T> c2718c, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f14200f = function3;
                this.f14201g = c2718c;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                b bVar = new b(this.f14200f, this.f14201g, continuation);
                bVar.f14199e = obj;
                return bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f14198d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC2819u0<T> interfaceC2819u0 = (InterfaceC2819u0) this.f14199e;
                    Function3<InterfaceC2706a, InterfaceC2819u0<T>, Continuation<? super Unit>, Object> function3 = this.f14200f;
                    InterfaceC2706a interfaceC2706a = this.f14201g.anchoredDragScope;
                    this.f14198d = 1;
                    if (function3.invoke(interfaceC2706a, interfaceC2819u0, this) == objM68194g) {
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
            public final Object invoke(@NotNull InterfaceC2819u0<T> interfaceC2819u0, Continuation<? super Unit> continuation) {
                return ((b) create(interfaceC2819u0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(C2718c<T> c2718c, Function3<? super InterfaceC2706a, ? super InterfaceC2819u0<T>, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super c> continuation) {
            super(1, continuation);
            this.f14195e = c2718c;
            this.f14196f = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return new c(this.f14195e, this.f14196f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f14194d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                a aVar = new a(this.f14195e);
                b bVar = new b(this.f14196f, this.f14195e, null);
                this.f14194d = 1;
                if (C2712b.m10620j(aVar, bVar, this) == objM68194g) {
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

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((c) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AnchoredDraggable.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.material.AnchoredDraggableState", m123675f = "AnchoredDraggable.kt", m123676l = {585}, m123677m = "anchoredDrag")
    /* renamed from: androidx.compose.material.c$d */
    public static final class d extends ContinuationImpl {

        /* renamed from: d */
        public Object f14202d;

        /* renamed from: e */
        public /* synthetic */ Object f14203e;

        /* renamed from: f */
        public final /* synthetic */ C2718c<T> f14204f;

        /* renamed from: g */
        public int f14205g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C2718c<T> c2718c, Continuation<? super d> continuation) {
            super(continuation);
            this.f14204f = c2718c;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f14203e = obj;
            this.f14205g |= Integer.MIN_VALUE;
            return this.f14204f.m10663j(null, null, null, this);
        }
    }

    /* compiled from: AnchoredDraggable.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\u008a@"}, m122960d2 = {"<anonymous>", "", "T"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.material.AnchoredDraggableState$anchoredDrag$4", m123675f = "AnchoredDraggable.kt", m123676l = {587}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material.c$e */
    public static final class e extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f14206d;

        /* renamed from: e */
        public final /* synthetic */ C2718c<T> f14207e;

        /* renamed from: f */
        public final /* synthetic */ T f14208f;

        /* renamed from: g */
        public final /* synthetic */ Function4<InterfaceC2706a, InterfaceC2819u0<T>, T, Continuation<? super Unit>, Object> f14209g;

        /* compiled from: AnchoredDraggable.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Lkotlin/Pair;", "Landroidx/compose/material/u0;", "g", "()Lkotlin/Pair;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.c$e$a */
        public static final class a extends Lambda implements Function0<Pair<? extends InterfaceC2819u0<T>, ? extends T>> {

            /* renamed from: d */
            public final /* synthetic */ C2718c<T> f14210d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2718c<T> c2718c) {
                super(0);
                this.f14210d = c2718c;
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Pair<InterfaceC2819u0<T>, T> invoke() {
                return TuplesKt.m122991a(this.f14210d.m10667o(), this.f14210d.m10677y());
            }
        }

        /* compiled from: AnchoredDraggable.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u0018\u0010\u0003\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Lkotlin/Pair;", "Landroidx/compose/material/u0;", "<name for destructuring parameter 0>", "", "<anonymous>", "(Lkotlin/Pair;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.material.AnchoredDraggableState$anchoredDrag$4$2", m123675f = "AnchoredDraggable.kt", m123676l = {590}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.material.c$e$b */
        public static final class b extends SuspendLambda implements Function2<Pair<? extends InterfaceC2819u0<T>, ? extends T>, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f14211d;

            /* renamed from: e */
            public /* synthetic */ Object f14212e;

            /* renamed from: f */
            public final /* synthetic */ Function4<InterfaceC2706a, InterfaceC2819u0<T>, T, Continuation<? super Unit>, Object> f14213f;

            /* renamed from: g */
            public final /* synthetic */ C2718c<T> f14214g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(Function4<? super InterfaceC2706a, ? super InterfaceC2819u0<T>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function4, C2718c<T> c2718c, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f14213f = function4;
                this.f14214g = c2718c;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                b bVar = new b(this.f14213f, this.f14214g, continuation);
                bVar.f14212e = obj;
                return bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f14211d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    Pair pair = (Pair) this.f14212e;
                    InterfaceC2819u0 interfaceC2819u0 = (InterfaceC2819u0) pair.m122967a();
                    Object objM122968b = pair.m122968b();
                    Function4<InterfaceC2706a, InterfaceC2819u0<T>, T, Continuation<? super Unit>, Object> function4 = this.f14213f;
                    InterfaceC2706a interfaceC2706a = this.f14214g.anchoredDragScope;
                    this.f14211d = 1;
                    if (function4.invoke(interfaceC2706a, interfaceC2819u0, objM122968b, this) == objM68194g) {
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
            public final Object invoke(@NotNull Pair<? extends InterfaceC2819u0<T>, ? extends T> pair, Continuation<? super Unit> continuation) {
                return ((b) create(pair, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(C2718c<T> c2718c, T t14, Function4<? super InterfaceC2706a, ? super InterfaceC2819u0<T>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function4, Continuation<? super e> continuation) {
            super(1, continuation);
            this.f14207e = c2718c;
            this.f14208f = t14;
            this.f14209g = function4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return new e(this.f14207e, this.f14208f, this.f14209g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f14206d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f14207e.m10656E(this.f14208f);
                a aVar = new a(this.f14207e);
                b bVar = new b(this.f14209g, this.f14207e, null);
                this.f14206d = 1;
                if (C2712b.m10620j(aVar, bVar, this) == objM68194g) {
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

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((e) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AnchoredDraggable.kt */
    @Metadata(m122959d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"androidx/compose/material/c$f", "Landroidx/compose/material/a;", "", "newOffset", "lastKnownVelocity", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FF)V", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.c$f */
    public static final class f implements InterfaceC2706a {

        /* renamed from: a */
        public final /* synthetic */ C2718c<T> f14215a;

        public f(C2718c<T> c2718c) {
            this.f14215a = c2718c;
        }

        @Override // androidx.compose.material.InterfaceC2706a
        /* renamed from: a */
        public void mo10594a(float newOffset, float lastKnownVelocity) {
            this.f14215a.m10658G(newOffset);
            this.f14215a.m10657F(lastKnownVelocity);
        }
    }

    /* compiled from: AnchoredDraggable.kt */
    @Metadata(m122959d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "T", "invoke", "()Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.c$g */
    public static final class g extends Lambda implements Function0<T> {

        /* renamed from: d */
        public final /* synthetic */ C2718c<T> f14216d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C2718c<T> c2718c) {
            super(0);
            this.f14216d = c2718c;
        }

        @Override // kotlin.jvm.functions.Function0
        public final T invoke() {
            T t14 = (T) this.f14216d.m10672t();
            if (t14 != null) {
                return t14;
            }
            C2718c<T> c2718c = this.f14216d;
            float fM10675w = c2718c.m10675w();
            return !Float.isNaN(fM10675w) ? (T) c2718c.m10665m(fM10675w, c2718c.m10671s()) : c2718c.m10671s();
        }
    }

    /* compiled from: AnchoredDraggable.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0002\u0000\r\b\n\u0018\u00002\u00020\u0001JA\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022'\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004¢\u0006\u0002\b\tH\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"androidx/compose/material/c$h", "Landroidx/compose/foundation/gestures/y;", "Landroidx/compose/foundation/v0;", "dragPriority", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/r;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "drag", "(Landroidx/compose/foundation/v0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidx/compose/material/c$h$b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/material/c$h$b;", "dragScope", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.c$h */
    public static final class h implements InterfaceC1949y {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final b dragScope;

        /* renamed from: b */
        public final /* synthetic */ C2718c<T> f14218b;

        /* compiled from: AnchoredDraggable.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/material/a;", "Landroidx/compose/material/u0;", "it", "", "<anonymous>", "(Landroidx/compose/material/a;Landroidx/compose/material/u0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.material.AnchoredDraggableState$draggableState$1$drag$2", m123675f = "AnchoredDraggable.kt", m123676l = {292}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: androidx.compose.material.c$h$a */
        public static final class a extends SuspendLambda implements Function3<InterfaceC2706a, InterfaceC2819u0<T>, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f14219d;

            /* renamed from: f */
            public final /* synthetic */ Function2<InterfaceC1935r, Continuation<? super Unit>, Object> f14221f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Function2 function2, Continuation continuation) {
                super(3, continuation);
                this.f14221f = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f14219d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    b bVar = h.this.dragScope;
                    Function2<InterfaceC1935r, Continuation<? super Unit>, Object> function2 = this.f14221f;
                    this.f14219d = 1;
                    if (function2.invoke(bVar, this) == objM68194g) {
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

            @Override // kotlin.jvm.functions.Function3
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull InterfaceC2706a interfaceC2706a, @NotNull InterfaceC2819u0<T> interfaceC2819u0, Continuation<? super Unit> continuation) {
                return h.this.new a(this.f14221f, continuation).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: AnchoredDraggable.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"androidx/compose/material/c$h$b", "Landroidx/compose/foundation/gestures/r;", "", "pixels", "", "dragBy", "(F)V", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.material.c$h$b */
        public static final class b implements InterfaceC1935r {

            /* renamed from: a */
            public final /* synthetic */ C2718c<T> f14222a;

            public b(C2718c<T> c2718c) {
                this.f14222a = c2718c;
            }

            @Override // androidx.compose.foundation.gestures.InterfaceC1935r
            public void dragBy(float pixels) {
                InterfaceC2706a.m10593b(this.f14222a.anchoredDragScope, this.f14222a.m10652A(pixels), 0.0f, 2, null);
            }
        }

        public h(C2718c<T> c2718c) {
            this.f14218b = c2718c;
            this.dragScope = new b(c2718c);
        }

        @Override // androidx.compose.foundation.gestures.InterfaceC1949y
        public Object drag(@NotNull EnumC2657v0 enumC2657v0, @NotNull Function2<? super InterfaceC1935r, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
            Object objM10662i = this.f14218b.m10662i(enumC2657v0, new a(function2, null), continuation);
            return objM10662i == C23268a.m68194g() ? objM10662i : Unit.f159932a;
        }
    }

    /* compiled from: AnchoredDraggable.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"<anonymous>", "", "T", "invoke", "()Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.c$i */
    public static final class i extends Lambda implements Function0<Float> {

        /* renamed from: d */
        public final /* synthetic */ C2718c<T> f14223d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(C2718c<T> c2718c) {
            super(0);
            this.f14223d = c2718c;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Float invoke() {
            float fMo11197e = this.f14223d.m10667o().mo11197e(this.f14223d.m10671s());
            float fMo11197e2 = this.f14223d.m10667o().mo11197e(this.f14223d.m10669q()) - fMo11197e;
            float fAbs = Math.abs(fMo11197e2);
            float f14 = 1.0f;
            if (!Float.isNaN(fAbs) && fAbs > 1.0E-6f) {
                float fM10653B = (this.f14223d.m10653B() - fMo11197e) / fMo11197e2;
                if (fM10653B < 1.0E-6f) {
                    f14 = 0.0f;
                } else if (fM10653B <= 0.999999f) {
                    f14 = fM10653B;
                }
            }
            return Float.valueOf(f14);
        }
    }

    /* compiled from: AnchoredDraggable.kt */
    @Metadata(m122959d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "T", "invoke", "()Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.c$j */
    public static final class j extends Lambda implements Function0<T> {

        /* renamed from: d */
        public final /* synthetic */ C2718c<T> f14224d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(C2718c<T> c2718c) {
            super(0);
            this.f14224d = c2718c;
        }

        @Override // kotlin.jvm.functions.Function0
        public final T invoke() {
            T t14 = (T) this.f14224d.m10672t();
            if (t14 != null) {
                return t14;
            }
            C2718c<T> c2718c = this.f14224d;
            float fM10675w = c2718c.m10675w();
            return !Float.isNaN(fM10675w) ? (T) c2718c.m10664l(fM10675w, c2718c.m10671s(), 0.0f) : c2718c.m10671s();
        }
    }

    /* compiled from: AnchoredDraggable.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, m122960d2 = {"<anonymous>", "", "T", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.c$k */
    public static final class k extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2718c<T> f14225d;

        /* renamed from: e */
        public final /* synthetic */ T f14226e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(C2718c<T> c2718c, T t14) {
            super(0);
            this.f14225d = c2718c;
            this.f14226e = t14;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            InterfaceC2706a interfaceC2706a = this.f14225d.anchoredDragScope;
            C2718c<T> c2718c = this.f14225d;
            T t14 = this.f14226e;
            float fMo11197e = c2718c.m10667o().mo11197e(t14);
            if (!Float.isNaN(fMo11197e)) {
                InterfaceC2706a.m10593b(interfaceC2706a, fMo11197e, 0.0f, 2, null);
                c2718c.m10656E(null);
            }
            c2718c.m10655D(t14);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2718c(T t14, @NotNull Function1<? super Float, Float> function1, @NotNull Function0<Float> function0, @NotNull InterfaceC76910i<Float> interfaceC76910i, @NotNull Function1<? super T, Boolean> function12) {
        this.positionalThreshold = function1;
        this.velocityThreshold = function0;
        this.animationSpec = interfaceC76910i;
        this.confirmValueChange = function12;
        this.currentValue = C53513x2.m167685f(t14, null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: K */
    public static /* synthetic */ void m10642K(C2718c c2718c, InterfaceC2819u0 interfaceC2819u0, Object obj, int i14, Object obj2) {
        if ((i14 & 2) != 0 && (Float.isNaN(c2718c.m10675w()) || (obj = interfaceC2819u0.mo11194b(c2718c.m10675w())) == null)) {
            obj = c2718c.m10677y();
        }
        c2718c.m10661J(interfaceC2819u0, obj);
    }

    /* renamed from: k */
    public static /* synthetic */ Object m10651k(C2718c c2718c, Object obj, EnumC2657v0 enumC2657v0, Function4 function4, Continuation continuation, int i14, Object obj2) {
        if ((i14 & 2) != 0) {
            enumC2657v0 = EnumC2657v0.Default;
        }
        return c2718c.m10663j(obj, enumC2657v0, function4, continuation);
    }

    /* renamed from: A */
    public final float m10652A(float delta) {
        return C41123b.m123978p((Float.isNaN(m10675w()) ? 0.0f : m10675w()) + delta, m10667o().mo11196d(), m10667o().mo11198f());
    }

    /* renamed from: B */
    public final float m10653B() {
        if (Float.isNaN(m10675w())) {
            throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return m10675w();
    }

    /* renamed from: C */
    public final void m10654C(InterfaceC2819u0<T> interfaceC2819u0) {
        this.anchors.setValue(interfaceC2819u0);
    }

    /* renamed from: D */
    public final void m10655D(T t14) {
        this.currentValue.setValue(t14);
    }

    /* renamed from: E */
    public final void m10656E(T t14) {
        this.dragTarget.setValue(t14);
    }

    /* renamed from: F */
    public final void m10657F(float f14) {
        this.lastVelocity.mo12772k(f14);
    }

    /* renamed from: G */
    public final void m10658G(float f14) {
        this.offset.mo12772k(f14);
    }

    /* renamed from: H */
    public final Object m10659H(float f14, @NotNull Continuation<? super Unit> continuation) {
        T tM10671s = m10671s();
        T tM10664l = m10664l(m10653B(), tM10671s, f14);
        if (this.confirmValueChange.invoke(tM10664l).booleanValue()) {
            Object objM10616f = C2712b.m10616f(this, tM10664l, f14, continuation);
            return objM10616f == C23268a.m68194g() ? objM10616f : Unit.f159932a;
        }
        Object objM10616f2 = C2712b.m10616f(this, tM10671s, f14, continuation);
        return objM10616f2 == C23268a.m68194g() ? objM10616f2 : Unit.f159932a;
    }

    /* renamed from: I */
    public final boolean m10660I(T targetValue) {
        return this.dragMutex.m11203e(new k(this, targetValue));
    }

    /* renamed from: J */
    public final void m10661J(@NotNull InterfaceC2819u0<T> newAnchors, T newTarget) {
        if (Intrinsics.m123810e(m10667o(), newAnchors)) {
            return;
        }
        m10654C(newAnchors);
        if (m10660I(newTarget)) {
            return;
        }
        m10656E(newTarget);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m10662i(@org.jetbrains.annotations.NotNull androidx.compose.foundation.EnumC2657v0 r7, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super androidx.compose.material.InterfaceC2706a, ? super androidx.compose.material.InterfaceC2819u0<T>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof androidx.compose.material.C2718c.b
            if (r0 == 0) goto L13
            r0 = r9
            androidx.compose.material.c$b r0 = (androidx.compose.material.C2718c.b) r0
            int r1 = r0.f14193g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14193g = r1
            goto L18
        L13:
            androidx.compose.material.c$b r0 = new androidx.compose.material.c$b
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.f14191e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f14193g
            r3 = 1056964608(0x3f000000, float:0.5)
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 != r4) goto L31
            java.lang.Object r6 = r0.f14190d
            androidx.compose.material.c r6 = (androidx.compose.material.C2718c) r6
            kotlin.ResultKt.m122984b(r9)     // Catch: java.lang.Throwable -> L2f
            goto L4f
        L2f:
            r7 = move-exception
            goto L86
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L39:
            kotlin.ResultKt.m122984b(r9)
            androidx.compose.material.u1 r9 = r6.dragMutex     // Catch: java.lang.Throwable -> L2f
            androidx.compose.material.c$c r2 = new androidx.compose.material.c$c     // Catch: java.lang.Throwable -> L2f
            r5 = 0
            r2.<init>(r6, r8, r5)     // Catch: java.lang.Throwable -> L2f
            r0.f14190d = r6     // Catch: java.lang.Throwable -> L2f
            r0.f14193g = r4     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r7 = r9.m11202d(r7, r2, r0)     // Catch: java.lang.Throwable -> L2f
            if (r7 != r1) goto L4f
            return r1
        L4f:
            androidx.compose.material.u0 r7 = r6.m10667o()
            float r8 = r6.m10675w()
            java.lang.Object r7 = r7.mo11194b(r8)
            if (r7 == 0) goto L83
            float r8 = r6.m10675w()
            androidx.compose.material.u0 r9 = r6.m10667o()
            float r9 = r9.mo11197e(r7)
            float r8 = r8 - r9
            float r8 = java.lang.Math.abs(r8)
            int r8 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r8 > 0) goto L83
            kotlin.jvm.functions.Function1<T, java.lang.Boolean> r8 = r6.confirmValueChange
            java.lang.Object r8 = r8.invoke(r7)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L83
            r6.m10655D(r7)
        L83:
            kotlin.Unit r6 = kotlin.Unit.f159932a
            return r6
        L86:
            androidx.compose.material.u0 r8 = r6.m10667o()
            float r9 = r6.m10675w()
            java.lang.Object r8 = r8.mo11194b(r9)
            if (r8 == 0) goto Lba
            float r9 = r6.m10675w()
            androidx.compose.material.u0 r0 = r6.m10667o()
            float r0 = r0.mo11197e(r8)
            float r9 = r9 - r0
            float r9 = java.lang.Math.abs(r9)
            int r9 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r9 > 0) goto Lba
            kotlin.jvm.functions.Function1<T, java.lang.Boolean> r9 = r6.confirmValueChange
            java.lang.Object r9 = r9.invoke(r8)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto Lba
            r6.m10655D(r8)
        Lba:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2718c.m10662i(androidx.compose.foundation.v0, kotlin.jvm.functions.Function3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m10663j(T r7, @org.jetbrains.annotations.NotNull androidx.compose.foundation.EnumC2657v0 r8, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function4<? super androidx.compose.material.InterfaceC2706a, ? super androidx.compose.material.InterfaceC2819u0<T>, ? super T, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof androidx.compose.material.C2718c.d
            if (r0 == 0) goto L13
            r0 = r10
            androidx.compose.material.c$d r0 = (androidx.compose.material.C2718c.d) r0
            int r1 = r0.f14205g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14205g = r1
            goto L18
        L13:
            androidx.compose.material.c$d r0 = new androidx.compose.material.c$d
            r0.<init>(r6, r10)
        L18:
            java.lang.Object r10 = r0.f14203e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f14205g
            r3 = 1056964608(0x3f000000, float:0.5)
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3a
            if (r2 != r4) goto L32
            java.lang.Object r6 = r0.f14202d
            androidx.compose.material.c r6 = (androidx.compose.material.C2718c) r6
            kotlin.ResultKt.m122984b(r10)     // Catch: java.lang.Throwable -> L30
            goto L59
        L30:
            r7 = move-exception
            goto L91
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3a:
            kotlin.ResultKt.m122984b(r10)
            androidx.compose.material.u0 r10 = r6.m10667o()
            boolean r10 = r10.mo11195c(r7)
            if (r10 == 0) goto Lc9
            androidx.compose.material.u1 r10 = r6.dragMutex     // Catch: java.lang.Throwable -> L30
            androidx.compose.material.c$e r2 = new androidx.compose.material.c$e     // Catch: java.lang.Throwable -> L30
            r2.<init>(r6, r7, r9, r5)     // Catch: java.lang.Throwable -> L30
            r0.f14202d = r6     // Catch: java.lang.Throwable -> L30
            r0.f14205g = r4     // Catch: java.lang.Throwable -> L30
            java.lang.Object r7 = r10.m11202d(r8, r2, r0)     // Catch: java.lang.Throwable -> L30
            if (r7 != r1) goto L59
            return r1
        L59:
            r6.m10656E(r5)
            androidx.compose.material.u0 r7 = r6.m10667o()
            float r8 = r6.m10675w()
            java.lang.Object r7 = r7.mo11194b(r8)
            if (r7 == 0) goto Lcc
            float r8 = r6.m10675w()
            androidx.compose.material.u0 r9 = r6.m10667o()
            float r9 = r9.mo11197e(r7)
            float r8 = r8 - r9
            float r8 = java.lang.Math.abs(r8)
            int r8 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r8 > 0) goto Lcc
            kotlin.jvm.functions.Function1<T, java.lang.Boolean> r8 = r6.confirmValueChange
            java.lang.Object r8 = r8.invoke(r7)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto Lcc
            r6.m10655D(r7)
            goto Lcc
        L91:
            r6.m10656E(r5)
            androidx.compose.material.u0 r8 = r6.m10667o()
            float r9 = r6.m10675w()
            java.lang.Object r8 = r8.mo11194b(r9)
            if (r8 == 0) goto Lc8
            float r9 = r6.m10675w()
            androidx.compose.material.u0 r10 = r6.m10667o()
            float r10 = r10.mo11197e(r8)
            float r9 = r9 - r10
            float r9 = java.lang.Math.abs(r9)
            int r9 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r9 > 0) goto Lc8
            kotlin.jvm.functions.Function1<T, java.lang.Boolean> r9 = r6.confirmValueChange
            java.lang.Object r9 = r9.invoke(r8)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto Lc8
            r6.m10655D(r8)
        Lc8:
            throw r7
        Lc9:
            r6.m10655D(r7)
        Lcc:
            kotlin.Unit r6 = kotlin.Unit.f159932a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2718c.m10663j(java.lang.Object, androidx.compose.foundation.v0, kotlin.jvm.functions.Function4, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: l */
    public final T m10664l(float offset, T currentValue, float velocity) {
        InterfaceC2819u0<T> interfaceC2819u0M10667o = m10667o();
        float fMo11197e = interfaceC2819u0M10667o.mo11197e(currentValue);
        float fFloatValue = this.velocityThreshold.invoke().floatValue();
        if (fMo11197e != offset && !Float.isNaN(fMo11197e)) {
            if (fMo11197e < offset) {
                if (velocity >= fFloatValue) {
                    T tMo11193a = interfaceC2819u0M10667o.mo11193a(offset, true);
                    Intrinsics.m123812g(tMo11193a);
                    return tMo11193a;
                }
                T tMo11193a2 = interfaceC2819u0M10667o.mo11193a(offset, true);
                Intrinsics.m123812g(tMo11193a2);
                if (offset >= Math.abs(fMo11197e + Math.abs(this.positionalThreshold.invoke(Float.valueOf(Math.abs(interfaceC2819u0M10667o.mo11197e(tMo11193a2) - fMo11197e))).floatValue()))) {
                    return tMo11193a2;
                }
            } else {
                if (velocity <= (-fFloatValue)) {
                    T tMo11193a3 = interfaceC2819u0M10667o.mo11193a(offset, false);
                    Intrinsics.m123812g(tMo11193a3);
                    return tMo11193a3;
                }
                T tMo11193a4 = interfaceC2819u0M10667o.mo11193a(offset, false);
                Intrinsics.m123812g(tMo11193a4);
                float fAbs = Math.abs(fMo11197e - Math.abs(this.positionalThreshold.invoke(Float.valueOf(Math.abs(fMo11197e - interfaceC2819u0M10667o.mo11197e(tMo11193a4)))).floatValue()));
                if (offset >= 0.0f ? offset <= fAbs : Math.abs(offset) >= fAbs) {
                    return tMo11193a4;
                }
            }
        }
        return currentValue;
    }

    /* renamed from: m */
    public final T m10665m(float offset, T currentValue) {
        InterfaceC2819u0<T> interfaceC2819u0M10667o = m10667o();
        float fMo11197e = interfaceC2819u0M10667o.mo11197e(currentValue);
        if (fMo11197e != offset && !Float.isNaN(fMo11197e)) {
            if (fMo11197e < offset) {
                T tMo11193a = interfaceC2819u0M10667o.mo11193a(offset, true);
                if (tMo11193a != null) {
                    return tMo11193a;
                }
            } else {
                T tMo11193a2 = interfaceC2819u0M10667o.mo11193a(offset, false);
                if (tMo11193a2 != null) {
                    return tMo11193a2;
                }
            }
        }
        return currentValue;
    }

    /* renamed from: n */
    public final float m10666n(float delta) {
        float fM10652A = m10652A(delta);
        float fM10675w = Float.isNaN(m10675w()) ? 0.0f : m10675w();
        m10658G(fM10652A);
        return fM10652A - fM10675w;
    }

    @NotNull
    /* renamed from: o */
    public final InterfaceC2819u0<T> m10667o() {
        return (InterfaceC2819u0) this.anchors.getValue();
    }

    @NotNull
    /* renamed from: p */
    public final InterfaceC76910i<Float> m10668p() {
        return this.animationSpec;
    }

    /* renamed from: q */
    public final T m10669q() {
        return (T) this.closestValue.getValue();
    }

    @NotNull
    /* renamed from: r */
    public final Function1<T, Boolean> m10670r() {
        return this.confirmValueChange;
    }

    /* renamed from: s */
    public final T m10671s() {
        return this.currentValue.getValue();
    }

    /* renamed from: t */
    public final T m10672t() {
        return this.dragTarget.getValue();
    }

    @NotNull
    /* renamed from: u, reason: from getter */
    public final InterfaceC1949y getDraggableState() {
        return this.draggableState;
    }

    /* renamed from: v */
    public final float m10674v() {
        return this.lastVelocity.mo12771a();
    }

    /* renamed from: w */
    public final float m10675w() {
        return this.offset.mo12771a();
    }

    /* renamed from: x */
    public final float m10676x() {
        return ((Number) this.progress.getValue()).floatValue();
    }

    /* renamed from: y */
    public final T m10677y() {
        return (T) this.targetValue.getValue();
    }

    /* renamed from: z */
    public final boolean m10678z() {
        return m10672t() != null;
    }
}
