package com.expedia.hotels.searchresults.splitview;

import androidx.compose.foundation.EnumC2657v0;
import androidx.compose.foundation.gestures.InterfaceC1949y;
import com.expedia.hotels.searchresults.splitview.SwipeableV2State;
import du3.C23268a;
import java.util.Map;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.C76954t1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC76910i;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p396l2.InterfaceC42755d;
import p723x0.C81234l;
import p723x0.InterfaceC81233k;
import p723x0.InterfaceC81235m;
import xv3.C84107p0;

/* compiled from: SwipableStateV2.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b7\b\u0001\u0018\u0000 \u0084\u0001*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002\u0084\u0001B~\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012#\b\u0002\u0010\f\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0007\u0012.\b\u0002\u0010\u0011\u001a(\u0012\u0004\u0012\u00020\u000e\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00050\r¢\u0006\u0002\b\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0005¢\u0006\u0004\b\u001a\u0010\u001bJ7\u0010!\u001a\u00020\u000b2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u001c2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u001cH\u0000¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00028\u0000¢\u0006\u0004\b#\u0010$J\u0018\u0010%\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00028\u0000H\u0086@¢\u0006\u0004\b%\u0010&J\"\u0010(\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00028\u00002\b\b\u0002\u0010'\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b(\u0010)J\u0018\u0010*\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u0005¢\u0006\u0004\b-\u0010.J'\u00103\u001a\u00028\u00002\u0006\u0010/\u001a\u00020\u00052\u0006\u00100\u001a\u00028\u00002\u0006\u0010'\u001a\u00020\u0005H\u0000¢\u0006\u0004\b1\u00102J\u000f\u00106\u001a\u00020\u000eH\u0000¢\u0006\u0004\b4\u00105J8\u0010=\u001a\u00020\u00172\b\b\u0002\u00108\u001a\u0002072\u001c\u0010:\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001709\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0007H\u0080@¢\u0006\u0004\b;\u0010<J\u0017\u0010?\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00028\u0000H\u0000¢\u0006\u0004\b>\u0010$R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010@\u001a\u0004\bA\u0010BR5\u0010\f\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010C\u001a\u0004\bD\u0010ER@\u0010\u0011\u001a(\u0012\u0004\u0012\u00020\u000e\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00050\r¢\u0006\u0002\b\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010F\u001a\u0004\bG\u0010HR\u001a\u0010\u0013\u001a\u00020\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010I\u001a\u0004\bJ\u0010\u001bR\u0014\u0010L\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u001a\u0010O\u001a\u00020N8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR+\u00100\u001a\u00028\u00002\u0006\u0010S\u001a\u00028\u00008F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010\u0019R\u001b\u0010\u0016\u001a\u00028\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010WR/\u0010/\u001a\u0004\u0018\u00010\u00052\b\u0010S\u001a\u0004\u0018\u00010\u00058F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\\\u0010U\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\u001b\u0010c\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\ba\u0010Z\u001a\u0004\bb\u0010\u001bR+\u0010h\u001a\u00020\u00052\u0006\u0010S\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bd\u0010U\u001a\u0004\be\u0010\u001b\"\u0004\bf\u0010gR\u001b\u0010k\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bi\u0010Z\u001a\u0004\bj\u0010\u001bR\u001b\u0010n\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bl\u0010Z\u001a\u0004\bm\u0010\u001bR/\u0010r\u001a\u0004\u0018\u00018\u00002\b\u0010S\u001a\u0004\u0018\u00018\u00008B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bo\u0010U\u001a\u0004\bp\u0010W\"\u0004\bq\u0010\u0019RC\u0010x\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u001c2\u0012\u0010S\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u001c8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bs\u0010U\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wRC\u0010|\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u001c2\u0012\u0010S\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u001c8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\by\u0010U\u001a\u0004\bz\u0010u\"\u0004\b{\u0010wR&\u0010}\u001a\u0004\u0018\u00010\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0014\n\u0004\b}\u0010~\u001a\u0004\b\u007f\u00105\"\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0014\u0010\u0082\u0001\u001a\u00020\u000b8F¢\u0006\b\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001¨\u0006\u0085\u0001"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/splitview/SwipeableV2State;", "T", "", "initialValue", "Lv/i;", "", "animationSpec", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "newValue", "", "confirmValueChange", "Lkotlin/Function2;", "Ll2/d;", "totalDistance", "Lkotlin/ExtensionFunctionType;", "positionalThreshold", "Ll2/h;", "velocityThreshold", "<init>", "(Ljava/lang/Object;Lv/i;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "targetValue", "", "snap", "(Ljava/lang/Object;)V", "requireOffset", "()F", "", "newAnchors", "newHiddenAnchors", "updateAnchors$hotels_release", "(Ljava/util/Map;Ljava/util/Map;)Z", "updateAnchors", "value", "hasAnchorForValue", "(Ljava/lang/Object;)Z", "snapTo", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "velocity", "animateTo", "(Ljava/lang/Object;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "settle", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delta", "dispatchRawDelta", "(F)F", "offset", "currentValue", "computeTarget$hotels_release", "(FLjava/lang/Object;F)Ljava/lang/Object;", "computeTarget", "requireDensity$hotels_release", "()Ll2/d;", "requireDensity", "Landroidx/compose/foundation/v0;", "swipePriority", "Lkotlin/coroutines/Continuation;", "action", "swipe$hotels_release", "(Landroidx/compose/foundation/v0;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "swipe", "trySnapTo$hotels_release", "trySnapTo", "Lv/i;", "getAnimationSpec$hotels_release", "()Lv/i;", "Lkotlin/jvm/functions/Function1;", "getConfirmValueChange$hotels_release", "()Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function2;", "getPositionalThreshold$hotels_release", "()Lkotlin/jvm/functions/Function2;", "F", "getVelocityThreshold-D9Ej5fM$hotels_release", "Lcom/expedia/hotels/searchresults/splitview/InternalMutatorMutex;", "swipeMutex", "Lcom/expedia/hotels/searchresults/splitview/InternalMutatorMutex;", "Landroidx/compose/foundation/gestures/y;", "swipeDraggableState", "Landroidx/compose/foundation/gestures/y;", "getSwipeDraggableState$hotels_release", "()Landroidx/compose/foundation/gestures/y;", "<set-?>", "currentValue$delegate", "Ln0/i1;", "getCurrentValue", "()Ljava/lang/Object;", "setCurrentValue$hotels_release", "targetValue$delegate", "Ln0/d3;", "getTargetValue", "offset$delegate", "getOffset", "()Ljava/lang/Float;", "setOffset$hotels_release", "(Ljava/lang/Float;)V", "progress$delegate", "getProgress", "progress", "lastVelocity$delegate", "getLastVelocity", "setLastVelocity", "(F)V", "lastVelocity", "minOffset$delegate", "getMinOffset", "minOffset", "maxOffset$delegate", "getMaxOffset", "maxOffset", "animationTarget$delegate", "getAnimationTarget", "setAnimationTarget", "animationTarget", "anchors$delegate", "getAnchors$hotels_release", "()Ljava/util/Map;", "setAnchors$hotels_release", "(Ljava/util/Map;)V", "anchors", "hiddenAnchors$delegate", "getHiddenAnchors$hotels_release", "setHiddenAnchors$hotels_release", "hiddenAnchors", "density", "Ll2/d;", "getDensity$hotels_release", "setDensity$hotels_release", "(Ll2/d;)V", "isAnimationRunning", "()Z", "Companion", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class SwipeableV2State<T> {

    /* renamed from: anchors$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53449i1 anchors;

    @NotNull
    private final InterfaceC76910i<Float> animationSpec;

    /* renamed from: animationTarget$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53449i1 animationTarget;

    @NotNull
    private final Function1<T, Boolean> confirmValueChange;

    /* renamed from: currentValue$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53449i1 currentValue;
    private InterfaceC42755d density;

    /* renamed from: hiddenAnchors$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53449i1 hiddenAnchors;

    /* renamed from: lastVelocity$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53449i1 lastVelocity;

    /* renamed from: maxOffset$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53426d3 maxOffset;

    /* renamed from: minOffset$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53426d3 minOffset;

    /* renamed from: offset$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53449i1 offset;

    @NotNull
    private final Function2<InterfaceC42755d, Float, Float> positionalThreshold;

    /* renamed from: progress$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53426d3 progress;

    @NotNull
    private final InterfaceC1949y swipeDraggableState;

    @NotNull
    private final InternalMutatorMutex swipeMutex;

    /* renamed from: targetValue$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53426d3 targetValue;
    private final float velocityThreshold;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: SwipableStateV2.kt */
    @Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0083\u0001\u0010\u0018\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0015\u0012\u0004\u0012\u00028\u00010\u0014\"\b\b\u0001\u0010\u0004*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\t0\b2,\u0010\u0011\u001a(\u0012\u0004\u0012\u00020\f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0002\b\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/splitview/SwipeableV2State$Companion;", "", "<init>", "()V", "T", "Lv/i;", "", "animationSpec", "Lkotlin/Function1;", "", "confirmValueChange", "Lkotlin/Function2;", "Ll2/d;", "Lkotlin/ParameterName;", "name", "distance", "Lkotlin/ExtensionFunctionType;", "positionalThreshold", "Ll2/h;", "velocityThreshold", "Lx0/k;", "Lcom/expedia/hotels/searchresults/splitview/SwipeableV2State;", "Saver-eqLRuRQ", "(Lv/i;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;F)Lx0/k;", "Saver", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object Saver_eqLRuRQ$lambda$0(InterfaceC81235m Saver, SwipeableV2State it) {
            Intrinsics.checkNotNullParameter(Saver, "$this$Saver");
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getCurrentValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final SwipeableV2State Saver_eqLRuRQ$lambda$1(InterfaceC76910i interfaceC76910i, Function1 function1, Function2 function2, float f14, Object it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new SwipeableV2State(it, interfaceC76910i, function1, function2, f14, null);
        }

        @NotNull
        /* renamed from: Saver-eqLRuRQ, reason: not valid java name */
        public final <T> InterfaceC81233k<SwipeableV2State<T>, T> m280010SavereqLRuRQ(@NotNull final InterfaceC76910i<Float> animationSpec, @NotNull final Function1<? super T, Boolean> confirmValueChange, @NotNull final Function2<? super InterfaceC42755d, ? super Float, Float> positionalThreshold, final float velocityThreshold) {
            Intrinsics.checkNotNullParameter(animationSpec, "animationSpec");
            Intrinsics.checkNotNullParameter(confirmValueChange, "confirmValueChange");
            Intrinsics.checkNotNullParameter(positionalThreshold, "positionalThreshold");
            return C81234l.m256829a(new Function2() { // from class: com.expedia.hotels.searchresults.splitview.v0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SwipeableV2State.Companion.Saver_eqLRuRQ$lambda$0((InterfaceC81235m) obj, (SwipeableV2State) obj2);
                }
            }, new Function1() { // from class: com.expedia.hotels.searchresults.splitview.w0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SwipeableV2State.Companion.Saver_eqLRuRQ$lambda$1(animationSpec, confirmValueChange, positionalThreshold, velocityThreshold, obj);
                }
            });
        }

        private Companion() {
        }
    }

    /* compiled from: SwipableStateV2.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.hotels.searchresults.splitview.SwipeableV2State", m123675f = "SwipableStateV2.kt", m123676l = {227}, m123677m = "animateTo")
    /* renamed from: com.expedia.hotels.searchresults.splitview.SwipeableV2State$animateTo$1 */
    public static final class C157681 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ SwipeableV2State<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C157681(SwipeableV2State<T> swipeableV2State, Continuation<? super C157681> continuation) {
            super(continuation);
            this.this$0 = swipeableV2State;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.animateTo(null, 0.0f, this);
        }
    }

    /* compiled from: SwipableStateV2.kt */
    @Metadata(m122959d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m122960d2 = {"<anonymous>", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.hotels.searchresults.splitview.SwipeableV2State$animateTo$2", m123675f = "SwipableStateV2.kt", m123676l = {230}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.hotels.searchresults.splitview.SwipeableV2State$animateTo$2 */
    public static final class C157692 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ Float $targetOffset;
        final /* synthetic */ T $targetValue;
        final /* synthetic */ float $velocity;
        int label;
        final /* synthetic */ SwipeableV2State<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C157692(SwipeableV2State<T> swipeableV2State, T t14, Float f14, float f15, Continuation<? super C157692> continuation) {
            super(1, continuation);
            this.this$0 = swipeableV2State;
            this.$targetValue = t14;
            this.$targetOffset = f14;
            this.$velocity = f15;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(SwipeableV2State swipeableV2State, Ref.FloatRef floatRef, float f14, float f15) {
            swipeableV2State.setOffset$hotels_release(Float.valueOf(f14));
            floatRef.f160325d = f14;
            swipeableV2State.setLastVelocity(f15);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C157692(this.this$0, this.$targetValue, this.$targetOffset, this.$velocity, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C157692 c157692;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.this$0.setAnimationTarget(this.$targetValue);
                final Ref.FloatRef floatRef = new Ref.FloatRef();
                Float offset = this.this$0.getOffset();
                float fFloatValue = offset != null ? offset.floatValue() : 0.0f;
                floatRef.f160325d = fFloatValue;
                float fFloatValue2 = this.$targetOffset.floatValue();
                float f14 = this.$velocity;
                InterfaceC76910i<Float> animationSpec$hotels_release = this.this$0.getAnimationSpec$hotels_release();
                final SwipeableV2State<T> swipeableV2State = this.this$0;
                Function2 function2 = new Function2() { // from class: com.expedia.hotels.searchresults.splitview.x0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return SwipeableV2State.C157692.invokeSuspend$lambda$0(swipeableV2State, floatRef, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
                    }
                };
                this.label = 1;
                c157692 = this;
                if (C76954t1.m241105b(fFloatValue, fFloatValue2, f14, animationSpec$hotels_release, function2, c157692) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                c157692 = this;
            }
            c157692.this$0.setLastVelocity(0.0f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C157692) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SwipableStateV2.kt */
    @Metadata(m122959d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m122960d2 = {"<anonymous>", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.hotels.searchresults.splitview.SwipeableV2State$snapTo$2", m123675f = "SwipableStateV2.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.hotels.searchresults.splitview.SwipeableV2State$snapTo$2 */
    public static final class C157702 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ T $targetValue;
        int label;
        final /* synthetic */ SwipeableV2State<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C157702(SwipeableV2State<T> swipeableV2State, T t14, Continuation<? super C157702> continuation) {
            super(1, continuation);
            this.this$0 = swipeableV2State;
            this.$targetValue = t14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C157702(this.this$0, this.$targetValue, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.this$0.snap(this.$targetValue);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C157702) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public /* synthetic */ SwipeableV2State(Object obj, InterfaceC76910i interfaceC76910i, Function1 function1, Function2 function2, float f14, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, interfaceC76910i, function1, function2, f14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0(Object obj) {
        return true;
    }

    public static /* synthetic */ Object animateTo$default(SwipeableV2State swipeableV2State, Object obj, float f14, Continuation continuation, int i14, Object obj2) {
        if ((i14 & 2) != 0) {
            f14 = swipeableV2State.getLastVelocity();
        }
        return swipeableV2State.animateTo(obj, f14, continuation);
    }

    private final T getAnimationTarget() {
        return this.animationTarget.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float maxOffset_delegate$lambda$6(SwipeableV2State swipeableV2State) {
        Float fMaxOrNull = SwipableStateV2Kt.maxOrNull(swipeableV2State.getAnchors$hotels_release());
        if (fMaxOrNull != null) {
            return fMaxOrNull.floatValue();
        }
        return Float.POSITIVE_INFINITY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float minOffset_delegate$lambda$5(SwipeableV2State swipeableV2State) {
        Float fMinOrNull = SwipableStateV2Kt.minOrNull(swipeableV2State.getAnchors$hotels_release());
        if (fMinOrNull != null) {
            return fMinOrNull.floatValue();
        }
        return Float.NEGATIVE_INFINITY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float progress_delegate$lambda$4(SwipeableV2State swipeableV2State) {
        Float f14 = swipeableV2State.getAnchors$hotels_release().get(swipeableV2State.getCurrentValue());
        float fFloatValue = f14 != null ? f14.floatValue() : 0.0f;
        Float f15 = swipeableV2State.getAnchors$hotels_release().get(swipeableV2State.getTargetValue());
        float fFloatValue2 = (f15 != null ? f15.floatValue() : 0.0f) - fFloatValue;
        if (Math.abs(fFloatValue2) <= 1.0E-6f) {
            return 1.0f;
        }
        float fRequireOffset = (swipeableV2State.requireOffset() - fFloatValue) / fFloatValue2;
        if (fRequireOffset < 1.0E-6f) {
            return 0.0f;
        }
        if (fRequireOffset > 0.999999f) {
            return 1.0f;
        }
        return fRequireOffset;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAnimationTarget(T t14) {
        this.animationTarget.setValue(t14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLastVelocity(float f14) {
        this.lastVelocity.setValue(Float.valueOf(f14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void snap(T targetValue) {
        Float f14 = getAnchors$hotels_release().get(targetValue);
        if (f14 == null) {
            setCurrentValue$hotels_release(targetValue);
            return;
        }
        float fFloatValue = f14.floatValue();
        Float offset = getOffset();
        dispatchRawDelta(fFloatValue - (offset != null ? offset.floatValue() : 0.0f));
        setCurrentValue$hotels_release(targetValue);
        setAnimationTarget(null);
    }

    public static /* synthetic */ Object swipe$hotels_release$default(SwipeableV2State swipeableV2State, EnumC2657v0 enumC2657v0, Function1 function1, Continuation continuation, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            enumC2657v0 = EnumC2657v0.Default;
        }
        return swipeableV2State.swipe$hotels_release(enumC2657v0, function1, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object targetValue_delegate$lambda$2(SwipeableV2State swipeableV2State) {
        Object animationTarget = swipeableV2State.getAnimationTarget();
        if (animationTarget != null) {
            return animationTarget;
        }
        Float offset = swipeableV2State.getOffset();
        return offset != null ? swipeableV2State.computeTarget$hotels_release(offset.floatValue(), swipeableV2State.getCurrentValue(), 0.0f) : swipeableV2State.getCurrentValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit trySnapTo$lambda$11(SwipeableV2State swipeableV2State, Object obj) {
        swipeableV2State.snap(obj);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00aa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00e6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0132 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x016e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object animateTo(T r12, float r13, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.searchresults.splitview.SwipeableV2State.animateTo(java.lang.Object, float, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final T computeTarget$hotels_release(float offset, T currentValue, float velocity) {
        Map<T, Float> anchors$hotels_release = getAnchors$hotels_release();
        Float f14 = anchors$hotels_release.get(currentValue);
        InterfaceC42755d interfaceC42755dRequireDensity$hotels_release = requireDensity$hotels_release();
        float fMo6765w1 = interfaceC42755dRequireDensity$hotels_release.mo6765w1(this.velocityThreshold);
        if (!Intrinsics.m123808c(f14, offset) && f14 != null) {
            if (f14.floatValue() < offset) {
                if (velocity >= fMo6765w1) {
                    return (T) SwipableStateV2Kt.closestAnchor(anchors$hotels_release, offset, true);
                }
                T t14 = (T) SwipableStateV2Kt.closestAnchor(anchors$hotels_release, offset, true);
                if (offset >= Math.abs(f14.floatValue() + Math.abs(this.positionalThreshold.invoke(interfaceC42755dRequireDensity$hotels_release, Float.valueOf(Math.abs(((Number) C41077t.m123591k(anchors$hotels_release, t14)).floatValue() - f14.floatValue()))).floatValue()))) {
                    return t14;
                }
            } else {
                if (velocity <= (-fMo6765w1)) {
                    return (T) SwipableStateV2Kt.closestAnchor(anchors$hotels_release, offset, false);
                }
                T t15 = (T) SwipableStateV2Kt.closestAnchor(anchors$hotels_release, offset, false);
                float fAbs = Math.abs(f14.floatValue() - Math.abs(this.positionalThreshold.invoke(interfaceC42755dRequireDensity$hotels_release, Float.valueOf(Math.abs(f14.floatValue() - ((Number) C41077t.m123591k(anchors$hotels_release, t15)).floatValue()))).floatValue()));
                if (offset >= 0.0f ? offset <= fAbs : Math.abs(offset) >= fAbs) {
                    return t15;
                }
            }
        }
        return currentValue;
    }

    public final float dispatchRawDelta(float delta) {
        Float offset = getOffset();
        float fFloatValue = offset != null ? offset.floatValue() : 0.0f;
        float fM123978p = C41123b.m123978p(delta + fFloatValue, getMinOffset(), getMaxOffset()) - fFloatValue;
        if (Math.abs(fM123978p) >= 0.0f) {
            Float offset2 = getOffset();
            setOffset$hotels_release(Float.valueOf(C41123b.m123978p((offset2 != null ? offset2.floatValue() : 0.0f) + fM123978p, getMinOffset(), getMaxOffset())));
        }
        return fM123978p;
    }

    @NotNull
    public final Map<T, Float> getAnchors$hotels_release() {
        return (Map) this.anchors.getValue();
    }

    @NotNull
    public final InterfaceC76910i<Float> getAnimationSpec$hotels_release() {
        return this.animationSpec;
    }

    @NotNull
    public final Function1<T, Boolean> getConfirmValueChange$hotels_release() {
        return this.confirmValueChange;
    }

    public final T getCurrentValue() {
        return this.currentValue.getValue();
    }

    /* renamed from: getDensity$hotels_release, reason: from getter */
    public final InterfaceC42755d getDensity() {
        return this.density;
    }

    @NotNull
    public final Map<T, Float> getHiddenAnchors$hotels_release() {
        return (Map) this.hiddenAnchors.getValue();
    }

    public final float getLastVelocity() {
        return ((Number) this.lastVelocity.getValue()).floatValue();
    }

    public final float getMaxOffset() {
        return ((Number) this.maxOffset.getValue()).floatValue();
    }

    public final float getMinOffset() {
        return ((Number) this.minOffset.getValue()).floatValue();
    }

    public final Float getOffset() {
        return (Float) this.offset.getValue();
    }

    @NotNull
    public final Function2<InterfaceC42755d, Float, Float> getPositionalThreshold$hotels_release() {
        return this.positionalThreshold;
    }

    public final float getProgress() {
        return ((Number) this.progress.getValue()).floatValue();
    }

    @NotNull
    /* renamed from: getSwipeDraggableState$hotels_release, reason: from getter */
    public final InterfaceC1949y getSwipeDraggableState() {
        return this.swipeDraggableState;
    }

    public final T getTargetValue() {
        return (T) this.targetValue.getValue();
    }

    /* renamed from: getVelocityThreshold-D9Ej5fM$hotels_release, reason: not valid java name and from getter */
    public final float getVelocityThreshold() {
        return this.velocityThreshold;
    }

    public final boolean hasAnchorForValue(T value) {
        return getAnchors$hotels_release().containsKey(value);
    }

    public final boolean isAnimationRunning() {
        return getAnimationTarget() != null;
    }

    @NotNull
    public final InterfaceC42755d requireDensity$hotels_release() {
        InterfaceC42755d interfaceC42755d = this.density;
        if (interfaceC42755d != null) {
            return interfaceC42755d;
        }
        throw new IllegalArgumentException(("SwipeableState did not have a density attached. Are you using Modifier.swipeable with this=" + this + " SwipeableState?").toString());
    }

    public final float requireOffset() {
        Float offset = getOffset();
        if (offset != null) {
            return offset.floatValue();
        }
        throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
    }

    public final void setAnchors$hotels_release(@NotNull Map<T, Float> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.anchors.setValue(map);
    }

    public final void setCurrentValue$hotels_release(T t14) {
        this.currentValue.setValue(t14);
    }

    public final void setDensity$hotels_release(InterfaceC42755d interfaceC42755d) {
        this.density = interfaceC42755d;
    }

    public final void setHiddenAnchors$hotels_release(@NotNull Map<T, Float> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.hiddenAnchors.setValue(map);
    }

    public final void setOffset$hotels_release(Float f14) {
        this.offset.setValue(f14);
    }

    public final Object settle(float f14, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        T currentValue = getCurrentValue();
        T tComputeTarget$hotels_release = computeTarget$hotels_release(requireOffset(), currentValue, f14);
        if (this.confirmValueChange.invoke(tComputeTarget$hotels_release).booleanValue()) {
            Object objAnimateTo = animateTo(tComputeTarget$hotels_release, f14, continuation);
            return objAnimateTo == C23268a.m68194g() ? objAnimateTo : Unit.f159932a;
        }
        Object objAnimateTo2 = animateTo(currentValue, f14, continuation);
        return objAnimateTo2 == C23268a.m68194g() ? objAnimateTo2 : Unit.f159932a;
    }

    public final Object snapTo(T t14, @NotNull Continuation<? super Unit> continuation) {
        Object objSwipe$hotels_release$default = swipe$hotels_release$default(this, null, new C157702(this, t14, null), continuation, 1, null);
        return objSwipe$hotels_release$default == C23268a.m68194g() ? objSwipe$hotels_release$default : Unit.f159932a;
    }

    public final Object swipe$hotels_release(@NotNull EnumC2657v0 enumC2657v0, @NotNull Function1<? super Continuation<? super Unit>, ? extends Object> function1, @NotNull Continuation<? super Unit> continuation) {
        Object objM264718e = C84107p0.m264718e(new SwipeableV2State$swipe$2(this, enumC2657v0, function1, null), continuation);
        return objM264718e == C23268a.m68194g() ? objM264718e : Unit.f159932a;
    }

    public final boolean trySnapTo$hotels_release(final T targetValue) {
        return this.swipeMutex.tryMutate(new Function0() { // from class: com.expedia.hotels.searchresults.splitview.p0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SwipeableV2State.trySnapTo$lambda$11(this.f52974d, targetValue);
            }
        });
    }

    public final boolean updateAnchors$hotels_release(@NotNull Map<T, Float> newAnchors, @NotNull Map<T, Float> newHiddenAnchors) {
        boolean z14;
        Intrinsics.checkNotNullParameter(newAnchors, "newAnchors");
        Intrinsics.checkNotNullParameter(newHiddenAnchors, "newHiddenAnchors");
        boolean zIsEmpty = getAnchors$hotels_release().isEmpty();
        setAnchors$hotels_release(newAnchors);
        setHiddenAnchors$hotels_release(newHiddenAnchors);
        if (zIsEmpty) {
            T currentValue = getCurrentValue();
            z14 = getAnchors$hotels_release().get(currentValue) != null;
            if (z14) {
                trySnapTo$hotels_release(currentValue);
            }
        } else {
            z14 = true;
        }
        return (z14 && zIsEmpty) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private SwipeableV2State(T t14, InterfaceC76910i<Float> animationSpec, Function1<? super T, Boolean> confirmValueChange, Function2<? super InterfaceC42755d, ? super Float, Float> positionalThreshold, float f14) {
        Intrinsics.checkNotNullParameter(animationSpec, "animationSpec");
        Intrinsics.checkNotNullParameter(confirmValueChange, "confirmValueChange");
        Intrinsics.checkNotNullParameter(positionalThreshold, "positionalThreshold");
        this.animationSpec = animationSpec;
        this.confirmValueChange = confirmValueChange;
        this.positionalThreshold = positionalThreshold;
        this.velocityThreshold = f14;
        this.swipeMutex = new InternalMutatorMutex();
        this.swipeDraggableState = new SwipeableV2State$swipeDraggableState$1(this);
        this.currentValue = C53513x2.m167685f(t14, null, 2, null);
        this.targetValue = C53493s2.m167617d(new Function0() { // from class: com.expedia.hotels.searchresults.splitview.r0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SwipeableV2State.targetValue_delegate$lambda$2(this.f52982d);
            }
        });
        this.offset = C53513x2.m167685f(null, null, 2, null);
        this.progress = C53493s2.m167617d(new Function0() { // from class: com.expedia.hotels.searchresults.splitview.s0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(SwipeableV2State.progress_delegate$lambda$4(this.f52989d));
            }
        });
        this.lastVelocity = C53513x2.m167685f(Float.valueOf(0.0f), null, 2, null);
        this.minOffset = C53493s2.m167617d(new Function0() { // from class: com.expedia.hotels.searchresults.splitview.t0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(SwipeableV2State.minOffset_delegate$lambda$5(this.f52991d));
            }
        });
        this.maxOffset = C53493s2.m167617d(new Function0() { // from class: com.expedia.hotels.searchresults.splitview.u0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(SwipeableV2State.maxOffset_delegate$lambda$6(this.f53000d));
            }
        });
        this.animationTarget = C53513x2.m167685f(null, null, 2, null);
        this.anchors = C53513x2.m167685f(C41077t.m123590j(), null, 2, null);
        this.hiddenAnchors = C53513x2.m167685f(C41077t.m123590j(), null, 2, null);
    }

    public /* synthetic */ SwipeableV2State(Object obj, InterfaceC76910i interfaceC76910i, Function1 function1, Function2 function2, float f14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i14 & 2) != 0 ? SwipeableV2Defaults.INSTANCE.getAnimationSpec() : interfaceC76910i, (i14 & 4) != 0 ? new Function1() { // from class: com.expedia.hotels.searchresults.splitview.q0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return Boolean.valueOf(SwipeableV2State._init_$lambda$0(obj2));
            }
        } : function1, (i14 & 8) != 0 ? SwipeableV2Defaults.INSTANCE.getPositionalThreshold() : function2, (i14 & 16) != 0 ? SwipeableV2Defaults.INSTANCE.m280008getVelocityThresholdD9Ej5fM() : f14, null);
    }
}
