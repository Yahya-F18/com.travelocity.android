package com.expedia.hotels.searchresults.splitview;

import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import java.util.Map;
import kotlin.C76936o1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;

/* compiled from: SwipableStateV2.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0093\u0001\u0010\u0014\u001a\u0017\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n0\u0011\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u000526\u0010\u000e\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u00072!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\r0\u000fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR=\u0010\"\u001a(\u0012\u0004\u0012\u00020\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u000b0\u0007¢\u0006\u0002\b!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/splitview/SwipeableV2Defaults;", "", "<init>", "()V", "T", "Lcom/expedia/hotels/searchresults/splitview/SwipeableV2State;", "state", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "target", "", "velocity", "", "animate", "Lkotlin/Function1;", "snap", "Lcom/expedia/hotels/searchresults/splitview/AnchorChangeHandler;", "ReconcileAnimationOnAnchorChangeHandler$hotels_release", "(Lcom/expedia/hotels/searchresults/splitview/SwipeableV2State;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)Lcom/expedia/hotels/searchresults/splitview/AnchorChangeHandler;", "ReconcileAnimationOnAnchorChangeHandler", "Lv/o1;", "AnimationSpec", "Lv/o1;", "getAnimationSpec", "()Lv/o1;", "Ll2/h;", "VelocityThreshold", "F", "getVelocityThreshold-D9Ej5fM", "()F", "Ll2/d;", "totalDistance", "Lkotlin/ExtensionFunctionType;", "PositionalThreshold", "Lkotlin/jvm/functions/Function2;", "getPositionalThreshold", "()Lkotlin/jvm/functions/Function2;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class SwipeableV2Defaults {
    public static final int $stable = 0;

    @NotNull
    public static final SwipeableV2Defaults INSTANCE = new SwipeableV2Defaults();

    @NotNull
    private static final C76936o1<Float> AnimationSpec = new C76936o1<>(0.0f, 0.0f, null, 7, null);
    private static final float VelocityThreshold = C42759h.m134762p(TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION);

    @NotNull
    private static final Function2<InterfaceC42755d, Float, Float> PositionalThreshold = SwipableStateV2Kt.m280007fixedPositionalThreshold0680j_4(C42759h.m134762p(56));

    private SwipeableV2Defaults() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ReconcileAnimationOnAnchorChangeHandler$lambda$0(Function2 function2, SwipeableV2State swipeableV2State, Function1 function1, Object obj, Map previousAnchors, Map newAnchors) {
        Intrinsics.checkNotNullParameter(previousAnchors, "previousAnchors");
        Intrinsics.checkNotNullParameter(newAnchors, "newAnchors");
        Float f14 = (Float) previousAnchors.get(obj);
        Float f15 = (Float) newAnchors.get(obj);
        if (Intrinsics.m123809d(f14, f15)) {
            return;
        }
        if (f15 != null) {
            function2.invoke(obj, Float.valueOf(swipeableV2State.getLastVelocity()));
        } else {
            function1.invoke(SwipableStateV2Kt.closestAnchor$default(newAnchors, swipeableV2State.requireOffset(), false, 2, null));
        }
    }

    @NotNull
    public final <T> AnchorChangeHandler<T> ReconcileAnimationOnAnchorChangeHandler$hotels_release(@NotNull final SwipeableV2State<T> state, @NotNull final Function2<? super T, ? super Float, Unit> animate, @NotNull final Function1<? super T, Unit> snap) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(animate, "animate");
        Intrinsics.checkNotNullParameter(snap, "snap");
        return new AnchorChangeHandler() { // from class: com.expedia.hotels.searchresults.splitview.o0
            @Override // com.expedia.hotels.searchresults.splitview.AnchorChangeHandler
            public final void onAnchorsChanged(Object obj, Map map, Map map2) {
                SwipeableV2Defaults.ReconcileAnimationOnAnchorChangeHandler$lambda$0(animate, state, snap, obj, map, map2);
            }
        };
    }

    @NotNull
    public final C76936o1<Float> getAnimationSpec() {
        return AnimationSpec;
    }

    @NotNull
    public final Function2<InterfaceC42755d, Float, Float> getPositionalThreshold() {
        return PositionalThreshold;
    }

    /* renamed from: getVelocityThreshold-D9Ej5fM, reason: not valid java name */
    public final float m280008getVelocityThresholdD9Ej5fM() {
        return VelocityThreshold;
    }
}
