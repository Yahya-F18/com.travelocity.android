package androidx.compose.material;

import androidx.compose.foundation.gestures.C1945w;
import androidx.compose.foundation.gestures.InterfaceC1935r;
import androidx.compose.foundation.gestures.InterfaceC1949y;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.Map;
import kotlin.C53480p1;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.C76878a;
import kotlin.C76882b;
import kotlin.C76926m;
import kotlin.Deprecated;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53429e1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC76910i;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p723x0.C81234l;
import p723x0.InterfaceC81233k;
import p723x0.InterfaceC81235m;

/* compiled from: Swipeable.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000 P*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001#BD\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012#\b\u0002\u0010\f\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0005H\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J&\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0018\u001a\u00020\u00102\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0016H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J8\u0010\u001b\u001a\u00020\u00102\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00162\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0016H\u0080@¢\u0006\u0004\b\u001b\u0010\u001cJ(\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00028\u00002\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0087@¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010\"\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\"\u0010\u0012R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R5\u0010\f\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R+\u00102\u001a\u00028\u00002\u0006\u0010+\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R+\u00108\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b3\u0010-\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010>\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010;R\u0014\u0010@\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010;R\u001c\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010-RC\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00162\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00168@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010-\u001a\u0004\bC\u0010D\"\u0004\bE\u0010\u0019R&\u0010J\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00160G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\"\u0010O\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0011\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010R\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bC\u0010\u0011\u001a\u0004\bP\u0010L\"\u0004\bQ\u0010NRO\u0010X\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050S2\u0018\u0010+\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050S8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010-\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR+\u0010[\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u00058@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b)\u0010;\u001a\u0004\bY\u0010L\"\u0004\bZ\u0010NR/\u0010a\u001a\u0004\u0018\u00010\\2\b\u0010+\u001a\u0004\u0018\u00010\\8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b.\u0010-\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\u001a\u0010f\u001a\u00020b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\bc\u0010eR\u0017\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00050g8F¢\u0006\u0006\u001a\u0004\bh\u0010i¨\u0006k"}, m122960d2 = {"Landroidx/compose/material/o3;", "T", "", "initialValue", "Lv/i;", "", "animationSpec", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "newValue", "", "confirmStateChange", "<init>", "(Ljava/lang/Object;Lv/i;Lkotlin/jvm/functions/Function1;)V", "target", "", "F", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "spec", "h", "(FLv/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "newAnchors", "k", "(Ljava/util/Map;)V", "oldAnchors", "y", "(Ljava/util/Map;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "targetValue", "anim", "i", "(Ljava/lang/Object;Lv/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "velocity", "x", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv/i;", "m", "()Lv/i;", "b", "Lkotlin/jvm/functions/Function1;", "n", "()Lkotlin/jvm/functions/Function1;", "<set-?>", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ln0/i1;", "o", "()Ljava/lang/Object;", "B", "(Ljava/lang/Object;)V", "currentValue", "d", "w", "()Z", "A", "(Z)V", "isAnimationRunning", "Ln0/e1;", "e", "Ln0/e1;", "offsetState", PhoneLaunchActivity.TAG, "overflowState", "g", "absoluteOffset", "Ln0/i1;", "animationTarget", "l", "()Ljava/util/Map;", "z", "anchors", "Law3/i;", "j", "Law3/i;", "latestNonEmptyAnchorsFlow", "r", "()F", "setMinBound$material_release", "(F)V", "minBound", "q", "setMaxBound$material_release", "maxBound", "Lkotlin/Function2;", "u", "()Lkotlin/jvm/functions/Function2;", "D", "(Lkotlin/jvm/functions/Function2;)V", "thresholds", Defaults.ABLY_VERSION_PARAM, "E", "velocityThreshold", "Landroidx/compose/material/p2;", "t", "()Landroidx/compose/material/p2;", "C", "(Landroidx/compose/material/p2;)V", "resistance", "Landroidx/compose/foundation/gestures/y;", "p", "Landroidx/compose/foundation/gestures/y;", "()Landroidx/compose/foundation/gestures/y;", "draggableState", "Ln0/d3;", "s", "()Ln0/d3;", "offset", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@Deprecated
@SourceDebugExtension
/* renamed from: androidx.compose.material.o3 */
/* loaded from: classes.dex */
public class C2789o3<T> {

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76910i<Float> animationSpec;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function1<T, Boolean> confirmStateChange;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 currentValue;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 isAnimationRunning = C53513x2.m167685f(Boolean.FALSE, null, 2, null);

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53429e1 offsetState = C53480p1.m167583a(0.0f);

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53429e1 overflowState = C53480p1.m167583a(0.0f);

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53429e1 absoluteOffset = C53480p1.m167583a(0.0f);

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Float> animationTarget = C53513x2.m167685f(null, null, 2, null);

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 anchors = C53513x2.m167685f(C41077t.m123590j(), null, 2, null);

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5604i<Map<Float, T>> latestNonEmptyAnchorsFlow = C5608k.m25685e0(new i(C53493s2.m167632s(new e(this))), 1);

    /* renamed from: k, reason: from kotlin metadata */
    public float minBound = Float.NEGATIVE_INFINITY;

    /* renamed from: l, reason: from kotlin metadata */
    public float maxBound = Float.POSITIVE_INFINITY;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 thresholds = C53513x2.m167685f(j.f15261d, null, 2, null);

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53429e1 velocityThreshold = C53480p1.m167583a(0.0f);

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 resistance = C53513x2.m167685f(null, null, 2, null);

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1949y draggableState = C1945w.m7110a(new d(this));

    /* compiled from: Swipeable.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\r\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\f\u0012\u0004\u0012\u00028\u00010\u000b\"\b\b\u0001\u0010\u0004*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Landroidx/compose/material/o3$a;", "", "<init>", "()V", "T", "Lv/i;", "", "animationSpec", "Lkotlin/Function1;", "", "confirmStateChange", "Lx0/k;", "Landroidx/compose/material/o3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/i;Lkotlin/jvm/functions/Function1;)Lx0/k;", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.o3$a, reason: from kotlin metadata */
    public static final class Companion {

        /* compiled from: Swipeable.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00018\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u0001*\u00020\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"", "T", "Lx0/m;", "Landroidx/compose/material/o3;", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Landroidx/compose/material/o3;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.o3$a$a, reason: collision with other inner class name */
        public static final class C89184a extends Lambda implements Function2<InterfaceC81235m, C2789o3<T>, T> {

            /* renamed from: d */
            public static final C89184a f15224d = new C89184a();

            public C89184a() {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final T invoke(@NotNull InterfaceC81235m interfaceC81235m, @NotNull C2789o3<T> c2789o3) {
                return c2789o3.m11070o();
            }
        }

        /* compiled from: Swipeable.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "T", "it", "Landroidx/compose/material/o3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Landroidx/compose/material/o3;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.o3$a$b */
        public static final class b extends Lambda implements Function1<T, C2789o3<T>> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC76910i<Float> f15225d;

            /* renamed from: e */
            public final /* synthetic */ Function1<T, Boolean> f15226e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(InterfaceC76910i<Float> interfaceC76910i, Function1<? super T, Boolean> function1) {
                super(1);
                this.f15225d = interfaceC76910i;
                this.f15226e = function1;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C2789o3<T> invoke(@NotNull T t14) {
                return new C2789o3<>(t14, this.f15225d, this.f15226e);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final <T> InterfaceC81233k<C2789o3<T>, T> m11082a(@NotNull InterfaceC76910i<Float> animationSpec, @NotNull Function1<? super T, Boolean> confirmStateChange) {
            return C81234l.m256829a(C89184a.f15224d, new b(animationSpec, confirmStateChange));
        }

        public Companion() {
        }
    }

    /* compiled from: Swipeable.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Landroidx/compose/foundation/gestures/r;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/r;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material.SwipeableState$animateInternalToOffset$2", m123675f = "Swipeable.kt", m123676l = {229}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material.o3$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC1935r, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f15227d;

        /* renamed from: e */
        public /* synthetic */ Object f15228e;

        /* renamed from: f */
        public final /* synthetic */ C2789o3<T> f15229f;

        /* renamed from: g */
        public final /* synthetic */ float f15230g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC76910i<Float> f15231h;

        /* compiled from: Swipeable.kt */
        @Metadata(m122959d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Lv/a;", "", "Lv/m;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.o3$b$a */
        public static final class a extends Lambda implements Function1<C76878a<Float, C76926m>, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC1935r f15232d;

            /* renamed from: e */
            public final /* synthetic */ Ref.FloatRef f15233e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC1935r interfaceC1935r, Ref.FloatRef floatRef) {
                super(1);
                this.f15232d = interfaceC1935r;
                this.f15233e = floatRef;
            }

            /* renamed from: a */
            public final void m11086a(@NotNull C76878a<Float, C76926m> c76878a) {
                this.f15232d.dragBy(c76878a.m240822n().floatValue() - this.f15233e.f160325d);
                this.f15233e.f160325d = c76878a.m240822n().floatValue();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C76878a<Float, C76926m> c76878a) {
                m11086a(c76878a);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C2789o3<T> c2789o3, float f14, InterfaceC76910i<Float> interfaceC76910i, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f15229f = c2789o3;
            this.f15230g = f14;
            this.f15231h = interfaceC76910i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            b bVar = new b(this.f15229f, this.f15230g, this.f15231h, continuation);
            bVar.f15228e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f15227d;
            try {
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC1935r interfaceC1935r = (InterfaceC1935r) this.f15228e;
                    Ref.FloatRef floatRef = new Ref.FloatRef();
                    floatRef.f160325d = this.f15229f.absoluteOffset.mo12771a();
                    this.f15229f.animationTarget.setValue(Boxing.m123671c(this.f15230g));
                    this.f15229f.m11058A(true);
                    C76878a c76878aM240842b = C76882b.m240842b(floatRef.f160325d, 0.0f, 2, null);
                    Float fM123671c = Boxing.m123671c(this.f15230g);
                    InterfaceC76910i<Float> interfaceC76910i = this.f15231h;
                    a aVar = new a(interfaceC1935r, floatRef);
                    this.f15227d = 1;
                    if (C76878a.m240813g(c76878aM240842b, fM123671c, interfaceC76910i, null, aVar, this, 4, null) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                this.f15229f.animationTarget.setValue(null);
                this.f15229f.m11058A(false);
                return Unit.f159932a;
            } catch (Throwable th4) {
                this.f15229f.animationTarget.setValue(null);
                this.f15229f.m11058A(false);
                throw th4;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC1935r interfaceC1935r, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC1935r, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Swipeable.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "", "", "anchors", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material.o3$c */
    public static final class c<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ T f15234d;

        /* renamed from: e */
        public final /* synthetic */ C2789o3<T> f15235e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC76910i<Float> f15236f;

        /* compiled from: Swipeable.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "androidx.compose.material.SwipeableState$animateTo$2", m123675f = "Swipeable.kt", m123676l = {341}, m123677m = "emit")
        /* renamed from: androidx.compose.material.o3$c$a */
        public static final class a extends ContinuationImpl {

            /* renamed from: d */
            public Object f15237d;

            /* renamed from: e */
            public Object f15238e;

            /* renamed from: f */
            public /* synthetic */ Object f15239f;

            /* renamed from: g */
            public final /* synthetic */ c<T> f15240g;

            /* renamed from: h */
            public int f15241h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(c<? super T> cVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f15240g = cVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                this.f15239f = obj;
                this.f15241h |= Integer.MIN_VALUE;
                return this.f15240g.emit(null, this);
            }
        }

        public c(T t14, C2789o3<T> c2789o3, InterfaceC76910i<Float> interfaceC76910i) {
            this.f15234d = t14;
            this.f15235e = c2789o3;
            this.f15236f = interfaceC76910i;
        }

        /* JADX WARN: Finally extract failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(@org.jetbrains.annotations.NotNull java.util.Map<java.lang.Float, ? extends T> r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            /*
                Method dump skipped, instructions count: 285
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2789o3.c.emit(java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* compiled from: Swipeable.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.o3$d */
    public static final class d extends Lambda implements Function1<Float, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2789o3<T> f15242d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C2789o3<T> c2789o3) {
            super(1);
            this.f15242d = c2789o3;
        }

        /* renamed from: a */
        public final void m11088a(float f14) {
            float fMo12771a = this.f15242d.absoluteOffset.mo12771a() + f14;
            float fM123978p = C41123b.m123978p(fMo12771a, this.f15242d.getMinBound(), this.f15242d.getMaxBound());
            float f15 = fMo12771a - fM123978p;
            ResistanceConfig resistanceConfigM11075t = this.f15242d.m11075t();
            this.f15242d.offsetState.mo12772k(fM123978p + (resistanceConfigM11075t != null ? resistanceConfigM11075t.m11102a(f15) : 0.0f));
            this.f15242d.overflowState.mo12772k(f15);
            this.f15242d.absoluteOffset.mo12772k(fMo12771a);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Float f14) {
            m11088a(f14.floatValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Swipeable.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "", "", "g", "()Ljava/util/Map;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.o3$e */
    public static final class e extends Lambda implements Function0<Map<Float, ? extends T>> {

        /* renamed from: d */
        public final /* synthetic */ C2789o3<T> f15243d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C2789o3<T> c2789o3) {
            super(0);
            this.f15243d = c2789o3;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Map<Float, T> invoke() {
            return this.f15243d.m11067l();
        }
    }

    /* compiled from: Swipeable.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "", "", "anchors", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.o3$f */
    public static final class f<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ C2789o3<T> f15244d;

        /* renamed from: e */
        public final /* synthetic */ float f15245e;

        public f(C2789o3<T> c2789o3, float f14) {
            this.f15244d = c2789o3;
            this.f15245e = f14;
        }

        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(@NotNull Map<Float, ? extends T> map, @NotNull Continuation<? super Unit> continuation) {
            Float fM11034e = C2784n3.m11034e(map, this.f15244d.m11070o());
            Intrinsics.m123812g(fM11034e);
            float fFloatValue = fM11034e.floatValue();
            T t14 = map.get(Boxing.m123671c(C2784n3.m11032c(this.f15244d.m11074s().getValue().floatValue(), fFloatValue, map.keySet(), this.f15244d.m11076u(), this.f15245e, this.f15244d.m11077v())));
            if (t14 != null && this.f15244d.m11069n().invoke(t14).booleanValue()) {
                Object objM11057j = C2789o3.m11057j(this.f15244d, t14, null, continuation, 2, null);
                return objM11057j == C23268a.m68194g() ? objM11057j : Unit.f159932a;
            }
            C2789o3<T> c2789o3 = this.f15244d;
            Object objM11064h = c2789o3.m11064h(fFloatValue, c2789o3.m11068m(), continuation);
            return objM11064h == C23268a.m68194g() ? objM11064h : Unit.f159932a;
        }
    }

    /* compiled from: Swipeable.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.material.SwipeableState", m123675f = "Swipeable.kt", m123676l = {165, 189, 192}, m123677m = "processNewAnchors$material_release")
    /* renamed from: androidx.compose.material.o3$g */
    public static final class g extends ContinuationImpl {

        /* renamed from: d */
        public Object f15246d;

        /* renamed from: e */
        public Object f15247e;

        /* renamed from: f */
        public float f15248f;

        /* renamed from: g */
        public /* synthetic */ Object f15249g;

        /* renamed from: h */
        public final /* synthetic */ C2789o3<T> f15250h;

        /* renamed from: i */
        public int f15251i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C2789o3<T> c2789o3, Continuation<? super g> continuation) {
            super(continuation);
            this.f15250h = c2789o3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f15249g = obj;
            this.f15251i |= Integer.MIN_VALUE;
            return this.f15250h.m11080y(null, null, this);
        }
    }

    /* compiled from: Swipeable.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Landroidx/compose/foundation/gestures/r;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/r;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material.SwipeableState$snapInternalToOffset$2", m123675f = "Swipeable.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material.o3$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC1935r, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f15252d;

        /* renamed from: e */
        public /* synthetic */ Object f15253e;

        /* renamed from: f */
        public final /* synthetic */ float f15254f;

        /* renamed from: g */
        public final /* synthetic */ C2789o3<T> f15255g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(float f14, C2789o3<T> c2789o3, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f15254f = f14;
            this.f15255g = c2789o3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            h hVar = new h(this.f15254f, this.f15255g, continuation);
            hVar.f15253e = obj;
            return hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f15252d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ((InterfaceC1935r) this.f15253e).dragBy(this.f15254f - this.f15255g.absoluteOffset.mo12771a());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC1935r interfaceC1935r, Continuation<? super Unit> continuation) {
            return ((h) create(interfaceC1935r, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.material.o3$i */
    public static final class i implements InterfaceC5604i<Map<Float, ? extends T>> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f15256d;

        /* compiled from: Emitters.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.material.o3$i$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f15257d;

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "androidx.compose.material.SwipeableState$special$$inlined$filter$1$2", m123675f = "Swipeable.kt", m123676l = {223}, m123677m = "emit")
            @SourceDebugExtension
            /* renamed from: androidx.compose.material.o3$i$a$a, reason: collision with other inner class name */
            public static final class C89185a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f15258d;

                /* renamed from: e */
                public int f15259e;

                public C89185a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f15258d = obj;
                    this.f15259e |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC5606j interfaceC5606j) {
                this.f15257d = interfaceC5606j;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof androidx.compose.material.C2789o3.i.a.C89185a
                    if (r0 == 0) goto L13
                    r0 = r6
                    androidx.compose.material.o3$i$a$a r0 = (androidx.compose.material.C2789o3.i.a.C89185a) r0
                    int r1 = r0.f15259e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f15259e = r1
                    goto L18
                L13:
                    androidx.compose.material.o3$i$a$a r0 = new androidx.compose.material.o3$i$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f15258d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f15259e
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.m122984b(r6)
                    goto L48
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.m122984b(r6)
                    aw3.j r4 = r4.f15257d
                    r6 = r5
                    java.util.Map r6 = (java.util.Map) r6
                    boolean r6 = r6.isEmpty()
                    if (r6 != 0) goto L48
                    r0.f15259e = r3
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L48
                    return r1
                L48:
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2789o3.i.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public i(InterfaceC5604i interfaceC5604i) {
            this.f15256d = interfaceC5604i;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(@NotNull InterfaceC5606j interfaceC5606j, @NotNull Continuation continuation) {
            Object objCollect = this.f15256d.collect(new a(interfaceC5606j), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    /* compiled from: Swipeable.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", "<anonymous parameter 0>", "<anonymous parameter 1>", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FF)Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.o3$j */
    public static final class j extends Lambda implements Function2<Float, Float, Float> {

        /* renamed from: d */
        public static final j f15261d = new j();

        public j() {
            super(2);
        }

        @NotNull
        /* renamed from: a */
        public final Float m11092a(float f14, float f15) {
            return Float.valueOf(0.0f);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Float invoke(Float f14, Float f15) {
            return m11092a(f14.floatValue(), f15.floatValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2789o3(T t14, @NotNull InterfaceC76910i<Float> interfaceC76910i, @NotNull Function1<? super T, Boolean> function1) {
        this.animationSpec = interfaceC76910i;
        this.confirmStateChange = function1;
        this.currentValue = C53513x2.m167685f(t14, null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j */
    public static /* synthetic */ Object m11057j(C2789o3 c2789o3, Object obj, InterfaceC76910i interfaceC76910i, Continuation continuation, int i14, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateTo");
        }
        if ((i14 & 2) != 0) {
            interfaceC76910i = c2789o3.animationSpec;
        }
        return c2789o3.m11065i(obj, interfaceC76910i, continuation);
    }

    /* renamed from: A */
    public final void m11058A(boolean z14) {
        this.isAnimationRunning.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: B */
    public final void m11059B(T t14) {
        this.currentValue.setValue(t14);
    }

    /* renamed from: C */
    public final void m11060C(ResistanceConfig resistanceConfig) {
        this.resistance.setValue(resistanceConfig);
    }

    /* renamed from: D */
    public final void m11061D(@NotNull Function2<? super Float, ? super Float, Float> function2) {
        this.thresholds.setValue(function2);
    }

    /* renamed from: E */
    public final void m11062E(float f14) {
        this.velocityThreshold.mo12772k(f14);
    }

    /* renamed from: F */
    public final Object m11063F(float f14, Continuation<? super Unit> continuation) {
        Object objM7140a = InterfaceC1949y.m7140a(this.draggableState, null, new h(f14, this, null), continuation, 1, null);
        return objM7140a == C23268a.m68194g() ? objM7140a : Unit.f159932a;
    }

    /* renamed from: h */
    public final Object m11064h(float f14, InterfaceC76910i<Float> interfaceC76910i, Continuation<? super Unit> continuation) {
        Object objM7140a = InterfaceC1949y.m7140a(this.draggableState, null, new b(this, f14, interfaceC76910i, null), continuation, 1, null);
        return objM7140a == C23268a.m68194g() ? objM7140a : Unit.f159932a;
    }

    /* renamed from: i */
    public final Object m11065i(T t14, @NotNull InterfaceC76910i<Float> interfaceC76910i, @NotNull Continuation<? super Unit> continuation) {
        Object objCollect = this.latestNonEmptyAnchorsFlow.collect(new c(t14, this, interfaceC76910i), continuation);
        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
    }

    /* renamed from: k */
    public final void m11066k(@NotNull Map<Float, ? extends T> newAnchors) {
        if (m11067l().isEmpty()) {
            Float fM11034e = C2784n3.m11034e(newAnchors, m11070o());
            if (fM11034e == null) {
                throw new IllegalArgumentException("The initial value must have an associated anchor.");
            }
            this.offsetState.mo12772k(fM11034e.floatValue());
            this.absoluteOffset.mo12772k(fM11034e.floatValue());
        }
    }

    @NotNull
    /* renamed from: l */
    public final Map<Float, T> m11067l() {
        return (Map) this.anchors.getValue();
    }

    @NotNull
    /* renamed from: m */
    public final InterfaceC76910i<Float> m11068m() {
        return this.animationSpec;
    }

    @NotNull
    /* renamed from: n */
    public final Function1<T, Boolean> m11069n() {
        return this.confirmStateChange;
    }

    /* renamed from: o */
    public final T m11070o() {
        return this.currentValue.getValue();
    }

    @NotNull
    /* renamed from: p, reason: from getter */
    public final InterfaceC1949y getDraggableState() {
        return this.draggableState;
    }

    /* renamed from: q, reason: from getter */
    public final float getMaxBound() {
        return this.maxBound;
    }

    /* renamed from: r, reason: from getter */
    public final float getMinBound() {
        return this.minBound;
    }

    @NotNull
    /* renamed from: s */
    public final InterfaceC53426d3<Float> m11074s() {
        return this.offsetState;
    }

    /* renamed from: t */
    public final ResistanceConfig m11075t() {
        return (ResistanceConfig) this.resistance.getValue();
    }

    @NotNull
    /* renamed from: u */
    public final Function2<Float, Float, Float> m11076u() {
        return (Function2) this.thresholds.getValue();
    }

    /* renamed from: v */
    public final float m11077v() {
        return this.velocityThreshold.mo12771a();
    }

    /* renamed from: w */
    public final boolean m11078w() {
        return ((Boolean) this.isAnimationRunning.getValue()).booleanValue();
    }

    /* renamed from: x */
    public final Object m11079x(float f14, @NotNull Continuation<? super Unit> continuation) {
        Object objCollect = this.latestNonEmptyAnchorsFlow.collect(new f(this, f14), continuation);
        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a8, code lost:
    
        if (m11063F(r11, r0) == r1) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01d7, code lost:
    
        if (r13 == r1) goto L83;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x021e  */
    /* JADX WARN: Type inference failed for: r10v0, types: [androidx.compose.material.o3, androidx.compose.material.o3<T>, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v3, types: [androidx.compose.material.o3] */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r10v33 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [androidx.compose.material.o3, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v7, types: [androidx.compose.material.o3] */
    /* JADX WARN: Type inference failed for: r11v52 */
    /* JADX WARN: Type inference failed for: r11v64, types: [androidx.compose.material.o3] */
    /* JADX WARN: Type inference failed for: r11v75 */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m11080y(@org.jetbrains.annotations.NotNull java.util.Map<java.lang.Float, ? extends T> r11, @org.jetbrains.annotations.NotNull java.util.Map<java.lang.Float, ? extends T> r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2789o3.m11080y(java.util.Map, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: z */
    public final void m11081z(@NotNull Map<Float, ? extends T> map) {
        this.anchors.setValue(map);
    }
}
