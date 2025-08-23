package androidx.compose.material3.internal;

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
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b(\b\u0001\u0018\u0000 B*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u00018Bs\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\f\u0012#\b\u0002\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0005¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010#\u001a\u00020\"2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\b\b\u0002\u0010!\u001a\u00028\u0000¢\u0006\u0004\b#\u0010$J\u0018\u0010%\u001a\u00020\"2\u0006\u0010\u0015\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b%\u0010&J^\u0010/\u001a\u00020\"2\b\b\u0002\u0010(\u001a\u00020'2B\u0010.\u001a>\b\u0001\u0012\u0004\u0012\u00020*\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u001f¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(+\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0,\u0012\u0006\u0012\u0004\u0018\u00010\u00020)¢\u0006\u0002\b-H\u0086@¢\u0006\u0004\b/\u00100J{\u00102\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00028\u00002\b\b\u0002\u0010(\u001a\u00020'2W\u0010.\u001aS\b\u0001\u0012\u0004\u0012\u00020*\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u001f¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(+\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0,\u0012\u0006\u0012\u0004\u0018\u00010\u000201¢\u0006\u0002\b-H\u0086@¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u0005H\u0000¢\u0006\u0004\b5\u00106J\u0015\u00107\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u0005¢\u0006\u0004\b7\u00106R5\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\f8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR5\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bD\u00109\u001a\u0004\bE\u0010;R\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u001a\u0010O\u001a\u00020J8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR+\u0010\u0014\u001a\u00028\u00002\u0006\u0010P\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u001b\u0010\u001a\u001a\u00028\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010TR\u001b\u0010[\u001a\u00028\u00008@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b/\u0010X\u001a\u0004\bZ\u0010TR+\u0010\u0013\u001a\u00020\u00052\u0006\u0010P\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b2\u0010\\\u001a\u0004\b]\u0010\u001e\"\u0004\b^\u0010_R\u001b\u0010b\u001a\u00020\u00058GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b`\u0010X\u001a\u0004\ba\u0010\u001eR+\u0010e\u001a\u00020\u00052\u0006\u0010P\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\\\u001a\u0004\bc\u0010\u001e\"\u0004\bd\u0010_R/\u0010h\u001a\u0004\u0018\u00018\u00002\b\u0010P\u001a\u0004\u0018\u00018\u00008B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010R\u001a\u0004\bf\u0010T\"\u0004\bg\u0010VR7\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\f\u0010P\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b7\u0010R\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\u0014\u0010n\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010mR\u0011\u0010q\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\bo\u0010p¨\u0006r"}, m122960d2 = {"Landroidx/compose/material3/internal/e;", "T", "", "initialValue", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "totalDistance", "positionalThreshold", "Lkotlin/Function0;", "velocityThreshold", "Lv/i;", "animationSpec", "newValue", "", "confirmValueChange", "<init>", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lv/i;Lkotlin/jvm/functions/Function1;)V", "offset", "currentValue", "velocity", "l", "(FLjava/lang/Object;F)Ljava/lang/Object;", "m", "(FLjava/lang/Object;)Ljava/lang/Object;", "targetValue", "H", "(Ljava/lang/Object;)Z", "A", "()F", "Landroidx/compose/material3/internal/h;", "newAnchors", "newTarget", "", "I", "(Landroidx/compose/material3/internal/h;Ljava/lang/Object;)V", "G", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/v0;", "dragPriority", "Lkotlin/Function3;", "Landroidx/compose/material3/internal/c;", "anchors", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "block", "i", "(Landroidx/compose/foundation/v0;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function4;", "j", "(Ljava/lang/Object;Landroidx/compose/foundation/v0;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delta", "z", "(F)F", "n", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", "getPositionalThreshold$material3_release", "()Lkotlin/jvm/functions/Function1;", "b", "Lkotlin/jvm/functions/Function0;", "getVelocityThreshold$material3_release", "()Lkotlin/jvm/functions/Function0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lv/i;", "p", "()Lv/i;", "d", "r", "Landroidx/compose/material3/internal/k;", "e", "Landroidx/compose/material3/internal/k;", "dragMutex", "Landroidx/compose/foundation/gestures/y;", PhoneLaunchActivity.TAG, "Landroidx/compose/foundation/gestures/y;", "u", "()Landroidx/compose/foundation/gestures/y;", "draggableState", "<set-?>", "g", "Ln0/i1;", "s", "()Ljava/lang/Object;", "C", "(Ljava/lang/Object;)V", "h", "Ln0/d3;", "x", "q", "closestValue", "Ln0/e1;", "w", "F", "(F)V", "k", "getProgress", "progress", Defaults.ABLY_VERSION_PARAM, "E", "lastVelocity", "t", "D", "dragTarget", "o", "()Landroidx/compose/material3/internal/h;", "B", "(Landroidx/compose/material3/internal/h;)V", "Landroidx/compose/material3/internal/c;", "anchoredDragScope", "y", "()Z", "isAnimationRunning", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.internal.e */
/* loaded from: classes.dex */
public final class C2954e<T> {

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
    public final C2960k dragMutex = new C2960k();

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
    public final InterfaceC53449i1 anchors = C53513x2.m167685f(C2953d.m11803g(), null, 2, null);

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2952c anchoredDragScope = new f(this);

    /* compiled from: AnchoredDraggable.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.material3.internal.AnchoredDraggableState", m123675f = "AnchoredDraggable.kt", m123676l = {520}, m123677m = "anchoredDrag")
    /* renamed from: androidx.compose.material3.internal.e$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public Object f16978d;

        /* renamed from: e */
        public /* synthetic */ Object f16979e;

        /* renamed from: f */
        public final /* synthetic */ C2954e<T> f16980f;

        /* renamed from: g */
        public int f16981g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C2954e<T> c2954e, Continuation<? super b> continuation) {
            super(continuation);
            this.f16980f = c2954e;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f16979e = obj;
            this.f16981g |= Integer.MIN_VALUE;
            return this.f16980f.m11825i(null, null, this);
        }
    }

    /* compiled from: AnchoredDraggable.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\u008a@"}, m122960d2 = {"<anonymous>", "", "T"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$2", m123675f = "AnchoredDraggable.kt", m123676l = {521}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material3.internal.e$c */
    public static final class c extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f16982d;

        /* renamed from: e */
        public final /* synthetic */ C2954e<T> f16983e;

        /* renamed from: f */
        public final /* synthetic */ Function3<InterfaceC2952c, InterfaceC2957h<T>, Continuation<? super Unit>, Object> f16984f;

        /* compiled from: AnchoredDraggable.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"T", "Landroidx/compose/material3/internal/h;", "g", "()Landroidx/compose/material3/internal/h;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material3.internal.e$c$a */
        public static final class a extends Lambda implements Function0<InterfaceC2957h<T>> {

            /* renamed from: d */
            public final /* synthetic */ C2954e<T> f16985d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2954e<T> c2954e) {
                super(0);
                this.f16985d = c2954e;
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final InterfaceC2957h<T> invoke() {
                return this.f16985d.m11830o();
            }
        }

        /* compiled from: AnchoredDraggable.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "Landroidx/compose/material3/internal/h;", "latestAnchors", "", "<anonymous>", "(Landroidx/compose/material3/internal/h;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$2$2", m123675f = "AnchoredDraggable.kt", m123676l = {522}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.material3.internal.e$c$b */
        public static final class b extends SuspendLambda implements Function2<InterfaceC2957h<T>, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f16986d;

            /* renamed from: e */
            public /* synthetic */ Object f16987e;

            /* renamed from: f */
            public final /* synthetic */ Function3<InterfaceC2952c, InterfaceC2957h<T>, Continuation<? super Unit>, Object> f16988f;

            /* renamed from: g */
            public final /* synthetic */ C2954e<T> f16989g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(Function3<? super InterfaceC2952c, ? super InterfaceC2957h<T>, ? super Continuation<? super Unit>, ? extends Object> function3, C2954e<T> c2954e, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f16988f = function3;
                this.f16989g = c2954e;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                b bVar = new b(this.f16988f, this.f16989g, continuation);
                bVar.f16987e = obj;
                return bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f16986d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC2957h<T> interfaceC2957h = (InterfaceC2957h) this.f16987e;
                    Function3<InterfaceC2952c, InterfaceC2957h<T>, Continuation<? super Unit>, Object> function3 = this.f16988f;
                    InterfaceC2952c interfaceC2952c = this.f16989g.anchoredDragScope;
                    this.f16986d = 1;
                    if (function3.invoke(interfaceC2952c, interfaceC2957h, this) == objM68194g) {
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
            public final Object invoke(@NotNull InterfaceC2957h<T> interfaceC2957h, Continuation<? super Unit> continuation) {
                return ((b) create(interfaceC2957h, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(C2954e<T> c2954e, Function3<? super InterfaceC2952c, ? super InterfaceC2957h<T>, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super c> continuation) {
            super(1, continuation);
            this.f16983e = c2954e;
            this.f16984f = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return new c(this.f16983e, this.f16984f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f16982d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                a aVar = new a(this.f16983e);
                b bVar = new b(this.f16984f, this.f16983e, null);
                this.f16982d = 1;
                if (C2953d.m11804h(aVar, bVar, this) == objM68194g) {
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
    @DebugMetadata(m123674c = "androidx.compose.material3.internal.AnchoredDraggableState", m123675f = "AnchoredDraggable.kt", m123676l = {567}, m123677m = "anchoredDrag")
    /* renamed from: androidx.compose.material3.internal.e$d */
    public static final class d extends ContinuationImpl {

        /* renamed from: d */
        public Object f16990d;

        /* renamed from: e */
        public /* synthetic */ Object f16991e;

        /* renamed from: f */
        public final /* synthetic */ C2954e<T> f16992f;

        /* renamed from: g */
        public int f16993g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C2954e<T> c2954e, Continuation<? super d> continuation) {
            super(continuation);
            this.f16992f = c2954e;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f16991e = obj;
            this.f16993g |= Integer.MIN_VALUE;
            return this.f16992f.m11826j(null, null, null, this);
        }
    }

    /* compiled from: AnchoredDraggable.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\u008a@"}, m122960d2 = {"<anonymous>", "", "T"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$4", m123675f = "AnchoredDraggable.kt", m123676l = {569}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material3.internal.e$e */
    public static final class e extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f16994d;

        /* renamed from: e */
        public final /* synthetic */ C2954e<T> f16995e;

        /* renamed from: f */
        public final /* synthetic */ T f16996f;

        /* renamed from: g */
        public final /* synthetic */ Function4<InterfaceC2952c, InterfaceC2957h<T>, T, Continuation<? super Unit>, Object> f16997g;

        /* compiled from: AnchoredDraggable.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Lkotlin/Pair;", "Landroidx/compose/material3/internal/h;", "g", "()Lkotlin/Pair;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material3.internal.e$e$a */
        public static final class a extends Lambda implements Function0<Pair<? extends InterfaceC2957h<T>, ? extends T>> {

            /* renamed from: d */
            public final /* synthetic */ C2954e<T> f16998d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2954e<T> c2954e) {
                super(0);
                this.f16998d = c2954e;
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Pair<InterfaceC2957h<T>, T> invoke() {
                return TuplesKt.m122991a(this.f16998d.m11830o(), this.f16998d.m11839x());
            }
        }

        /* compiled from: AnchoredDraggable.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u0018\u0010\u0003\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Lkotlin/Pair;", "Landroidx/compose/material3/internal/h;", "<name for destructuring parameter 0>", "", "<anonymous>", "(Lkotlin/Pair;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$4$2", m123675f = "AnchoredDraggable.kt", m123676l = {571}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.material3.internal.e$e$b */
        public static final class b extends SuspendLambda implements Function2<Pair<? extends InterfaceC2957h<T>, ? extends T>, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f16999d;

            /* renamed from: e */
            public /* synthetic */ Object f17000e;

            /* renamed from: f */
            public final /* synthetic */ Function4<InterfaceC2952c, InterfaceC2957h<T>, T, Continuation<? super Unit>, Object> f17001f;

            /* renamed from: g */
            public final /* synthetic */ C2954e<T> f17002g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(Function4<? super InterfaceC2952c, ? super InterfaceC2957h<T>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function4, C2954e<T> c2954e, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f17001f = function4;
                this.f17002g = c2954e;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                b bVar = new b(this.f17001f, this.f17002g, continuation);
                bVar.f17000e = obj;
                return bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f16999d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    Pair pair = (Pair) this.f17000e;
                    InterfaceC2957h interfaceC2957h = (InterfaceC2957h) pair.m122967a();
                    Object objM122968b = pair.m122968b();
                    Function4<InterfaceC2952c, InterfaceC2957h<T>, T, Continuation<? super Unit>, Object> function4 = this.f17001f;
                    InterfaceC2952c interfaceC2952c = this.f17002g.anchoredDragScope;
                    this.f16999d = 1;
                    if (function4.invoke(interfaceC2952c, interfaceC2957h, objM122968b, this) == objM68194g) {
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
            public final Object invoke(@NotNull Pair<? extends InterfaceC2957h<T>, ? extends T> pair, Continuation<? super Unit> continuation) {
                return ((b) create(pair, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(C2954e<T> c2954e, T t14, Function4<? super InterfaceC2952c, ? super InterfaceC2957h<T>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function4, Continuation<? super e> continuation) {
            super(1, continuation);
            this.f16995e = c2954e;
            this.f16996f = t14;
            this.f16997g = function4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return new e(this.f16995e, this.f16996f, this.f16997g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f16994d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f16995e.m11819D(this.f16996f);
                a aVar = new a(this.f16995e);
                b bVar = new b(this.f16997g, this.f16995e, null);
                this.f16994d = 1;
                if (C2953d.m11804h(aVar, bVar, this) == objM68194g) {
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
    @Metadata(m122959d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"androidx/compose/material3/internal/e$f", "Landroidx/compose/material3/internal/c;", "", "newOffset", "lastKnownVelocity", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FF)V", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.internal.e$f */
    public static final class f implements InterfaceC2952c {

        /* renamed from: a */
        public final /* synthetic */ C2954e<T> f17003a;

        public f(C2954e<T> c2954e) {
            this.f17003a = c2954e;
        }

        @Override // androidx.compose.material3.internal.InterfaceC2952c
        /* renamed from: a */
        public void mo11796a(float newOffset, float lastKnownVelocity) {
            this.f17003a.m11821F(newOffset);
            this.f17003a.m11820E(lastKnownVelocity);
        }
    }

    /* compiled from: AnchoredDraggable.kt */
    @Metadata(m122959d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "T", "invoke", "()Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.internal.e$g */
    public static final class g extends Lambda implements Function0<T> {

        /* renamed from: d */
        public final /* synthetic */ C2954e<T> f17004d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C2954e<T> c2954e) {
            super(0);
            this.f17004d = c2954e;
        }

        @Override // kotlin.jvm.functions.Function0
        public final T invoke() {
            T t14 = (T) this.f17004d.m11835t();
            if (t14 != null) {
                return t14;
            }
            C2954e<T> c2954e = this.f17004d;
            float fM11838w = c2954e.m11838w();
            return !Float.isNaN(fM11838w) ? (T) c2954e.m11828m(fM11838w, c2954e.m11834s()) : c2954e.m11834s();
        }
    }

    /* compiled from: AnchoredDraggable.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0002\u0000\r\b\n\u0018\u00002\u00020\u0001JA\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022'\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004¢\u0006\u0002\b\tH\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"androidx/compose/material3/internal/e$h", "Landroidx/compose/foundation/gestures/y;", "Landroidx/compose/foundation/v0;", "dragPriority", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/r;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "drag", "(Landroidx/compose/foundation/v0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidx/compose/material3/internal/e$h$b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/material3/internal/e$h$b;", "dragScope", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.internal.e$h */
    public static final class h implements InterfaceC1949y {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final b dragScope;

        /* renamed from: b */
        public final /* synthetic */ C2954e<T> f17006b;

        /* compiled from: AnchoredDraggable.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/material3/internal/c;", "Landroidx/compose/material3/internal/h;", "it", "", "<anonymous>", "(Landroidx/compose/material3/internal/c;Landroidx/compose/material3/internal/h;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.material3.internal.AnchoredDraggableState$draggableState$1$drag$2", m123675f = "AnchoredDraggable.kt", m123676l = {277}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: androidx.compose.material3.internal.e$h$a */
        public static final class a extends SuspendLambda implements Function3<InterfaceC2952c, InterfaceC2957h<T>, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f17007d;

            /* renamed from: f */
            public final /* synthetic */ Function2<InterfaceC1935r, Continuation<? super Unit>, Object> f17009f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Function2 function2, Continuation continuation) {
                super(3, continuation);
                this.f17009f = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f17007d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    b bVar = h.this.dragScope;
                    Function2<InterfaceC1935r, Continuation<? super Unit>, Object> function2 = this.f17009f;
                    this.f17007d = 1;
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
            public final Object invoke(@NotNull InterfaceC2952c interfaceC2952c, @NotNull InterfaceC2957h<T> interfaceC2957h, Continuation<? super Unit> continuation) {
                return h.this.new a(this.f17009f, continuation).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: AnchoredDraggable.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"androidx/compose/material3/internal/e$h$b", "Landroidx/compose/foundation/gestures/r;", "", "pixels", "", "dragBy", "(F)V", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: androidx.compose.material3.internal.e$h$b */
        public static final class b implements InterfaceC1935r {

            /* renamed from: a */
            public final /* synthetic */ C2954e<T> f17010a;

            public b(C2954e<T> c2954e) {
                this.f17010a = c2954e;
            }

            @Override // androidx.compose.foundation.gestures.InterfaceC1935r
            public void dragBy(float pixels) {
                InterfaceC2952c.m11795b(this.f17010a.anchoredDragScope, this.f17010a.m11841z(pixels), 0.0f, 2, null);
            }
        }

        public h(C2954e<T> c2954e) {
            this.f17006b = c2954e;
            this.dragScope = new b(c2954e);
        }

        @Override // androidx.compose.foundation.gestures.InterfaceC1949y
        public Object drag(@NotNull EnumC2657v0 enumC2657v0, @NotNull Function2<? super InterfaceC1935r, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
            Object objM11825i = this.f17006b.m11825i(enumC2657v0, new a(function2, null), continuation);
            return objM11825i == C23268a.m68194g() ? objM11825i : Unit.f159932a;
        }
    }

    /* compiled from: AnchoredDraggable.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"<anonymous>", "", "T", "invoke", "()Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.internal.e$i */
    public static final class i extends Lambda implements Function0<Float> {

        /* renamed from: d */
        public final /* synthetic */ C2954e<T> f17011d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(C2954e<T> c2954e) {
            super(0);
            this.f17011d = c2954e;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Float invoke() {
            float fMo11855e = this.f17011d.m11830o().mo11855e(this.f17011d.m11834s());
            float fMo11855e2 = this.f17011d.m11830o().mo11855e(this.f17011d.m11832q()) - fMo11855e;
            float fAbs = Math.abs(fMo11855e2);
            float f14 = 1.0f;
            if (!Float.isNaN(fAbs) && fAbs > 1.0E-6f) {
                float fM11816A = (this.f17011d.m11816A() - fMo11855e) / fMo11855e2;
                if (fM11816A < 1.0E-6f) {
                    f14 = 0.0f;
                } else if (fM11816A <= 0.999999f) {
                    f14 = fM11816A;
                }
            }
            return Float.valueOf(f14);
        }
    }

    /* compiled from: AnchoredDraggable.kt */
    @Metadata(m122959d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "T", "invoke", "()Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.internal.e$j */
    public static final class j extends Lambda implements Function0<T> {

        /* renamed from: d */
        public final /* synthetic */ C2954e<T> f17012d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(C2954e<T> c2954e) {
            super(0);
            this.f17012d = c2954e;
        }

        @Override // kotlin.jvm.functions.Function0
        public final T invoke() {
            T t14 = (T) this.f17012d.m11835t();
            if (t14 != null) {
                return t14;
            }
            C2954e<T> c2954e = this.f17012d;
            float fM11838w = c2954e.m11838w();
            return !Float.isNaN(fM11838w) ? (T) c2954e.m11827l(fM11838w, c2954e.m11834s(), 0.0f) : c2954e.m11834s();
        }
    }

    /* compiled from: AnchoredDraggable.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, m122960d2 = {"<anonymous>", "", "T", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.internal.e$k */
    public static final class k extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2954e<T> f17013d;

        /* renamed from: e */
        public final /* synthetic */ T f17014e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(C2954e<T> c2954e, T t14) {
            super(0);
            this.f17013d = c2954e;
            this.f17014e = t14;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            InterfaceC2952c interfaceC2952c = this.f17013d.anchoredDragScope;
            C2954e<T> c2954e = this.f17013d;
            T t14 = this.f17014e;
            float fMo11855e = c2954e.m11830o().mo11855e(t14);
            if (!Float.isNaN(fMo11855e)) {
                InterfaceC2952c.m11795b(interfaceC2952c, fMo11855e, 0.0f, 2, null);
                c2954e.m11819D(null);
            }
            c2954e.m11818C(t14);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2954e(T t14, @NotNull Function1<? super Float, Float> function1, @NotNull Function0<Float> function0, @NotNull InterfaceC76910i<Float> interfaceC76910i, @NotNull Function1<? super T, Boolean> function12) {
        this.positionalThreshold = function1;
        this.velocityThreshold = function0;
        this.animationSpec = interfaceC76910i;
        this.confirmValueChange = function12;
        this.currentValue = C53513x2.m167685f(t14, null, 2, null);
    }

    /* renamed from: k */
    public static /* synthetic */ Object m11815k(C2954e c2954e, Object obj, EnumC2657v0 enumC2657v0, Function4 function4, Continuation continuation, int i14, Object obj2) {
        if ((i14 & 2) != 0) {
            enumC2657v0 = EnumC2657v0.Default;
        }
        return c2954e.m11826j(obj, enumC2657v0, function4, continuation);
    }

    /* renamed from: A */
    public final float m11816A() {
        if (Float.isNaN(m11838w())) {
            throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return m11838w();
    }

    /* renamed from: B */
    public final void m11817B(InterfaceC2957h<T> interfaceC2957h) {
        this.anchors.setValue(interfaceC2957h);
    }

    /* renamed from: C */
    public final void m11818C(T t14) {
        this.currentValue.setValue(t14);
    }

    /* renamed from: D */
    public final void m11819D(T t14) {
        this.dragTarget.setValue(t14);
    }

    /* renamed from: E */
    public final void m11820E(float f14) {
        this.lastVelocity.mo12772k(f14);
    }

    /* renamed from: F */
    public final void m11821F(float f14) {
        this.offset.mo12772k(f14);
    }

    /* renamed from: G */
    public final Object m11822G(float f14, @NotNull Continuation<? super Unit> continuation) {
        T tM11834s = m11834s();
        T tM11827l = m11827l(m11816A(), tM11834s, f14);
        if (this.confirmValueChange.invoke(tM11827l).booleanValue()) {
            Object objM11800d = C2953d.m11800d(this, tM11827l, f14, continuation);
            return objM11800d == C23268a.m68194g() ? objM11800d : Unit.f159932a;
        }
        Object objM11800d2 = C2953d.m11800d(this, tM11834s, f14, continuation);
        return objM11800d2 == C23268a.m68194g() ? objM11800d2 : Unit.f159932a;
    }

    /* renamed from: H */
    public final boolean m11823H(T targetValue) {
        return this.dragMutex.m11869e(new k(this, targetValue));
    }

    /* renamed from: I */
    public final void m11824I(@NotNull InterfaceC2957h<T> newAnchors, T newTarget) {
        if (Intrinsics.m123810e(m11830o(), newAnchors)) {
            return;
        }
        m11817B(newAnchors);
        if (m11823H(newTarget)) {
            return;
        }
        m11819D(newTarget);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m11825i(@org.jetbrains.annotations.NotNull androidx.compose.foundation.EnumC2657v0 r7, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super androidx.compose.material3.internal.InterfaceC2952c, ? super androidx.compose.material3.internal.InterfaceC2957h<T>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof androidx.compose.material3.internal.C2954e.b
            if (r0 == 0) goto L13
            r0 = r9
            androidx.compose.material3.internal.e$b r0 = (androidx.compose.material3.internal.C2954e.b) r0
            int r1 = r0.f16981g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16981g = r1
            goto L18
        L13:
            androidx.compose.material3.internal.e$b r0 = new androidx.compose.material3.internal.e$b
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.f16979e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f16981g
            r3 = 1056964608(0x3f000000, float:0.5)
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 != r4) goto L31
            java.lang.Object r6 = r0.f16978d
            androidx.compose.material3.internal.e r6 = (androidx.compose.material3.internal.C2954e) r6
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
            androidx.compose.material3.internal.k r9 = r6.dragMutex     // Catch: java.lang.Throwable -> L2f
            androidx.compose.material3.internal.e$c r2 = new androidx.compose.material3.internal.e$c     // Catch: java.lang.Throwable -> L2f
            r5 = 0
            r2.<init>(r6, r8, r5)     // Catch: java.lang.Throwable -> L2f
            r0.f16978d = r6     // Catch: java.lang.Throwable -> L2f
            r0.f16981g = r4     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r7 = r9.m11868d(r7, r2, r0)     // Catch: java.lang.Throwable -> L2f
            if (r7 != r1) goto L4f
            return r1
        L4f:
            androidx.compose.material3.internal.h r7 = r6.m11830o()
            float r8 = r6.m11838w()
            java.lang.Object r7 = r7.mo11852b(r8)
            if (r7 == 0) goto L83
            float r8 = r6.m11838w()
            androidx.compose.material3.internal.h r9 = r6.m11830o()
            float r9 = r9.mo11855e(r7)
            float r8 = r8 - r9
            float r8 = java.lang.Math.abs(r8)
            int r8 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r8 > 0) goto L83
            kotlin.jvm.functions.Function1<T, java.lang.Boolean> r8 = r6.confirmValueChange
            java.lang.Object r8 = r8.invoke(r7)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L83
            r6.m11818C(r7)
        L83:
            kotlin.Unit r6 = kotlin.Unit.f159932a
            return r6
        L86:
            androidx.compose.material3.internal.h r8 = r6.m11830o()
            float r9 = r6.m11838w()
            java.lang.Object r8 = r8.mo11852b(r9)
            if (r8 == 0) goto Lba
            float r9 = r6.m11838w()
            androidx.compose.material3.internal.h r0 = r6.m11830o()
            float r0 = r0.mo11855e(r8)
            float r9 = r9 - r0
            float r9 = java.lang.Math.abs(r9)
            int r9 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r9 > 0) goto Lba
            kotlin.jvm.functions.Function1<T, java.lang.Boolean> r9 = r6.confirmValueChange
            java.lang.Object r9 = r9.invoke(r8)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto Lba
            r6.m11818C(r8)
        Lba:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.internal.C2954e.m11825i(androidx.compose.foundation.v0, kotlin.jvm.functions.Function3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m11826j(T r7, @org.jetbrains.annotations.NotNull androidx.compose.foundation.EnumC2657v0 r8, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function4<? super androidx.compose.material3.internal.InterfaceC2952c, ? super androidx.compose.material3.internal.InterfaceC2957h<T>, ? super T, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof androidx.compose.material3.internal.C2954e.d
            if (r0 == 0) goto L13
            r0 = r10
            androidx.compose.material3.internal.e$d r0 = (androidx.compose.material3.internal.C2954e.d) r0
            int r1 = r0.f16993g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16993g = r1
            goto L18
        L13:
            androidx.compose.material3.internal.e$d r0 = new androidx.compose.material3.internal.e$d
            r0.<init>(r6, r10)
        L18:
            java.lang.Object r10 = r0.f16991e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f16993g
            r3 = 1056964608(0x3f000000, float:0.5)
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3a
            if (r2 != r4) goto L32
            java.lang.Object r6 = r0.f16990d
            androidx.compose.material3.internal.e r6 = (androidx.compose.material3.internal.C2954e) r6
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
            androidx.compose.material3.internal.h r10 = r6.m11830o()
            boolean r10 = r10.mo11853c(r7)
            if (r10 == 0) goto Lc9
            androidx.compose.material3.internal.k r10 = r6.dragMutex     // Catch: java.lang.Throwable -> L30
            androidx.compose.material3.internal.e$e r2 = new androidx.compose.material3.internal.e$e     // Catch: java.lang.Throwable -> L30
            r2.<init>(r6, r7, r9, r5)     // Catch: java.lang.Throwable -> L30
            r0.f16990d = r6     // Catch: java.lang.Throwable -> L30
            r0.f16993g = r4     // Catch: java.lang.Throwable -> L30
            java.lang.Object r7 = r10.m11868d(r8, r2, r0)     // Catch: java.lang.Throwable -> L30
            if (r7 != r1) goto L59
            return r1
        L59:
            r6.m11819D(r5)
            androidx.compose.material3.internal.h r7 = r6.m11830o()
            float r8 = r6.m11838w()
            java.lang.Object r7 = r7.mo11852b(r8)
            if (r7 == 0) goto Lcc
            float r8 = r6.m11838w()
            androidx.compose.material3.internal.h r9 = r6.m11830o()
            float r9 = r9.mo11855e(r7)
            float r8 = r8 - r9
            float r8 = java.lang.Math.abs(r8)
            int r8 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r8 > 0) goto Lcc
            kotlin.jvm.functions.Function1<T, java.lang.Boolean> r8 = r6.confirmValueChange
            java.lang.Object r8 = r8.invoke(r7)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto Lcc
            r6.m11818C(r7)
            goto Lcc
        L91:
            r6.m11819D(r5)
            androidx.compose.material3.internal.h r8 = r6.m11830o()
            float r9 = r6.m11838w()
            java.lang.Object r8 = r8.mo11852b(r9)
            if (r8 == 0) goto Lc8
            float r9 = r6.m11838w()
            androidx.compose.material3.internal.h r10 = r6.m11830o()
            float r10 = r10.mo11855e(r8)
            float r9 = r9 - r10
            float r9 = java.lang.Math.abs(r9)
            int r9 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r9 > 0) goto Lc8
            kotlin.jvm.functions.Function1<T, java.lang.Boolean> r9 = r6.confirmValueChange
            java.lang.Object r9 = r9.invoke(r8)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto Lc8
            r6.m11818C(r8)
        Lc8:
            throw r7
        Lc9:
            r6.m11818C(r7)
        Lcc:
            kotlin.Unit r6 = kotlin.Unit.f159932a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.internal.C2954e.m11826j(java.lang.Object, androidx.compose.foundation.v0, kotlin.jvm.functions.Function4, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: l */
    public final T m11827l(float offset, T currentValue, float velocity) {
        InterfaceC2957h<T> interfaceC2957hM11830o = m11830o();
        float fMo11855e = interfaceC2957hM11830o.mo11855e(currentValue);
        float fFloatValue = this.velocityThreshold.invoke().floatValue();
        if (fMo11855e != offset && !Float.isNaN(fMo11855e)) {
            if (fMo11855e < offset) {
                if (velocity >= fFloatValue) {
                    T tMo11851a = interfaceC2957hM11830o.mo11851a(offset, true);
                    Intrinsics.m123812g(tMo11851a);
                    return tMo11851a;
                }
                T tMo11851a2 = interfaceC2957hM11830o.mo11851a(offset, true);
                Intrinsics.m123812g(tMo11851a2);
                if (offset >= Math.abs(fMo11855e + Math.abs(this.positionalThreshold.invoke(Float.valueOf(Math.abs(interfaceC2957hM11830o.mo11855e(tMo11851a2) - fMo11855e))).floatValue()))) {
                    return tMo11851a2;
                }
            } else {
                if (velocity <= (-fFloatValue)) {
                    T tMo11851a3 = interfaceC2957hM11830o.mo11851a(offset, false);
                    Intrinsics.m123812g(tMo11851a3);
                    return tMo11851a3;
                }
                T tMo11851a4 = interfaceC2957hM11830o.mo11851a(offset, false);
                Intrinsics.m123812g(tMo11851a4);
                float fAbs = Math.abs(fMo11855e - Math.abs(this.positionalThreshold.invoke(Float.valueOf(Math.abs(fMo11855e - interfaceC2957hM11830o.mo11855e(tMo11851a4)))).floatValue()));
                if (offset >= 0.0f ? offset <= fAbs : Math.abs(offset) >= fAbs) {
                    return tMo11851a4;
                }
            }
        }
        return currentValue;
    }

    /* renamed from: m */
    public final T m11828m(float offset, T currentValue) {
        InterfaceC2957h<T> interfaceC2957hM11830o = m11830o();
        float fMo11855e = interfaceC2957hM11830o.mo11855e(currentValue);
        if (fMo11855e != offset && !Float.isNaN(fMo11855e)) {
            if (fMo11855e < offset) {
                T tMo11851a = interfaceC2957hM11830o.mo11851a(offset, true);
                if (tMo11851a != null) {
                    return tMo11851a;
                }
            } else {
                T tMo11851a2 = interfaceC2957hM11830o.mo11851a(offset, false);
                if (tMo11851a2 != null) {
                    return tMo11851a2;
                }
            }
        }
        return currentValue;
    }

    /* renamed from: n */
    public final float m11829n(float delta) {
        float fM11841z = m11841z(delta);
        float fM11838w = Float.isNaN(m11838w()) ? 0.0f : m11838w();
        m11821F(fM11841z);
        return fM11841z - fM11838w;
    }

    @NotNull
    /* renamed from: o */
    public final InterfaceC2957h<T> m11830o() {
        return (InterfaceC2957h) this.anchors.getValue();
    }

    @NotNull
    /* renamed from: p */
    public final InterfaceC76910i<Float> m11831p() {
        return this.animationSpec;
    }

    /* renamed from: q */
    public final T m11832q() {
        return (T) this.closestValue.getValue();
    }

    @NotNull
    /* renamed from: r */
    public final Function1<T, Boolean> m11833r() {
        return this.confirmValueChange;
    }

    /* renamed from: s */
    public final T m11834s() {
        return this.currentValue.getValue();
    }

    /* renamed from: t */
    public final T m11835t() {
        return this.dragTarget.getValue();
    }

    @NotNull
    /* renamed from: u, reason: from getter */
    public final InterfaceC1949y getDraggableState() {
        return this.draggableState;
    }

    /* renamed from: v */
    public final float m11837v() {
        return this.lastVelocity.mo12771a();
    }

    /* renamed from: w */
    public final float m11838w() {
        return this.offset.mo12771a();
    }

    /* renamed from: x */
    public final T m11839x() {
        return (T) this.targetValue.getValue();
    }

    /* renamed from: y */
    public final boolean m11840y() {
        return m11835t() != null;
    }

    /* renamed from: z */
    public final float m11841z(float delta) {
        return C41123b.m123978p((Float.isNaN(m11838w()) ? 0.0f : m11838w()) + delta, m11830o().mo11854d(), m11830o().mo11856f());
    }
}
