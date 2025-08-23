package com.expedia.hotels.searchresults.splitview;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3513p1;
import androidx.compose.p019ui.platform.C3523r1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.searchresults.splitview.SwipeableV2State;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.InterfaceC76910i;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p723x0.C81225c;
import p723x0.InterfaceC81233k;

/* compiled from: SwipableStateV2.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\\\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032#\b\u0002\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0006H\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a=\u0010\u0017\u001a(\u0012\u0004\u0012\u00020\u0012\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00040\u0011¢\u0006\u0002\b\u00142\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a=\u0010\u0019\u001a(\u0012\u0004\u0012\u00020\u0012\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00040\u0011¢\u0006\u0002\b\u00142\u0006\u0010\u0018\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0019\u0010\u0016\u001a9\u0010\u001d\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00042\b\b\u0002\u0010\u001c\u001a\u00020\nH\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u008f\u0001\u0010*\u001a\u00020\u001f\"\u0004\b\u0000\u0010\u0001*\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000!2\u0010\b\u0002\u0010%\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010$28\u0010)\u001a4\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110'¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b((\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0011H\u0000¢\u0006\u0004\b*\u0010+\u001a'\u0010,\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u001aH\u0002¢\u0006\u0004\b,\u0010-\u001a'\u0010.\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u001aH\u0002¢\u0006\u0004\b.\u0010-¨\u0006/"}, m122960d2 = {"", "T", "initialValue", "Lv/i;", "", "animationSpec", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "newValue", "", "confirmValueChange", "Lcom/expedia/hotels/searchresults/splitview/SwipeableV2State;", "rememberSwipeableV2State", "(Ljava/lang/Object;Lv/i;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)Lcom/expedia/hotels/searchresults/splitview/SwipeableV2State;", "Ll2/h;", "threshold", "Lkotlin/Function2;", "Ll2/d;", "distance", "Lkotlin/ExtensionFunctionType;", "fixedPositionalThreshold-0680j_4", "(F)Lkotlin/jvm/functions/Function2;", "fixedPositionalThreshold", "fraction", "fractionalPositionalThreshold", "", "offset", "searchUpwards", "closestAnchor", "(Ljava/util/Map;FZ)Ljava/lang/Object;", "Landroidx/compose/ui/Modifier;", "state", "", "userAccessibleValues", "hiddenValues", "Lcom/expedia/hotels/searchresults/splitview/AnchorChangeHandler;", "anchorChangeHandler", "value", "Ll2/r;", "layoutSize", "calculateAnchor", "swipeAnchors", "(Landroidx/compose/ui/Modifier;Lcom/expedia/hotels/searchresults/splitview/SwipeableV2State;Ljava/util/Set;Ljava/util/Set;Lcom/expedia/hotels/searchresults/splitview/AnchorChangeHandler;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/Modifier;", "minOrNull", "(Ljava/util/Map;)Ljava/lang/Float;", "maxOrNull", "hotels_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class SwipableStateV2Kt {
    public static final <T> T closestAnchor(@NotNull Map<T, Float> map, float f14, boolean z14) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (map.isEmpty()) {
            throw new IllegalArgumentException("The anchors were empty when trying to find the closest anchor");
        }
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        T next = it.next();
        if (it.hasNext()) {
            float fFloatValue = ((Number) ((Map.Entry) next).getValue()).floatValue();
            float f15 = z14 ? fFloatValue - f14 : f14 - fFloatValue;
            if (f15 < 0.0f) {
                f15 = Float.POSITIVE_INFINITY;
            }
            do {
                T next2 = it.next();
                float fFloatValue2 = ((Number) ((Map.Entry) next2).getValue()).floatValue();
                float f16 = z14 ? fFloatValue2 - f14 : f14 - fFloatValue2;
                if (f16 < 0.0f) {
                    f16 = Float.POSITIVE_INFINITY;
                }
                if (Float.compare(f15, f16) > 0) {
                    next = next2;
                    f15 = f16;
                }
            } while (it.hasNext());
        }
        return (T) ((Map.Entry) next).getKey();
    }

    public static /* synthetic */ Object closestAnchor$default(Map map, float f14, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = 0.0f;
        }
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return closestAnchor(map, f14, z14);
    }

    @NotNull
    /* renamed from: fixedPositionalThreshold-0680j_4, reason: not valid java name */
    public static final Function2<InterfaceC42755d, Float, Float> m280007fixedPositionalThreshold0680j_4(final float f14) {
        return new Function2() { // from class: com.expedia.hotels.searchresults.splitview.j0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Float.valueOf(SwipableStateV2Kt.fixedPositionalThreshold_0680j_4$lambda$4(f14, (InterfaceC42755d) obj, ((Float) obj2).floatValue()));
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float fixedPositionalThreshold_0680j_4$lambda$4(float f14, InterfaceC42755d interfaceC42755d, float f15) {
        Intrinsics.checkNotNullParameter(interfaceC42755d, "<this>");
        return interfaceC42755d.mo6765w1(f14);
    }

    @NotNull
    public static final Function2<InterfaceC42755d, Float, Float> fractionalPositionalThreshold(final float f14) {
        return new Function2() { // from class: com.expedia.hotels.searchresults.splitview.m0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Float.valueOf(SwipableStateV2Kt.fractionalPositionalThreshold$lambda$5(f14, (InterfaceC42755d) obj, ((Float) obj2).floatValue()));
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float fractionalPositionalThreshold$lambda$5(float f14, InterfaceC42755d interfaceC42755d, float f15) {
        Intrinsics.checkNotNullParameter(interfaceC42755d, "<this>");
        return f15 * f14;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> Float maxOrNull(Map<T, Float> map) {
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = ((Number) ((Map.Entry) it.next()).getValue()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, ((Number) ((Map.Entry) it.next()).getValue()).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> Float minOrNull(Map<T, Float> map) {
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = ((Number) ((Map.Entry) it.next()).getValue()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, ((Number) ((Map.Entry) it.next()).getValue()).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @NotNull
    public static final <T> SwipeableV2State<T> rememberSwipeableV2State(@NotNull final T initialValue, final InterfaceC76910i<Float> interfaceC76910i, final Function1<? super T, Boolean> function1, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(initialValue, "initialValue");
        interfaceC3048a.mo12271u(1261864758);
        if ((i15 & 2) != 0) {
            interfaceC76910i = SwipeableV2Defaults.INSTANCE.getAnimationSpec();
        }
        if ((i15 & 4) != 0) {
            interfaceC3048a.mo12271u(120316429);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.hotels.searchresults.splitview.k0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(SwipableStateV2Kt.rememberSwipeableV2State$lambda$1$lambda$0(obj));
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            function1 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1261864758, i14, -1, "com.expedia.hotels.searchresults.splitview.rememberSwipeableV2State (SwipableStateV2.kt:404)");
        }
        Object[] objArr = {initialValue, interfaceC76910i, function1};
        SwipeableV2State.Companion companion = SwipeableV2State.INSTANCE;
        SwipeableV2Defaults swipeableV2Defaults = SwipeableV2Defaults.INSTANCE;
        InterfaceC81233k<SwipeableV2State<T>, T> interfaceC81233kM280010SavereqLRuRQ = companion.m280010SavereqLRuRQ(interfaceC76910i, function1, swipeableV2Defaults.getPositionalThreshold(), swipeableV2Defaults.m280008getVelocityThresholdD9Ej5fM());
        interfaceC3048a.mo12271u(120330122);
        boolean zMo12203Q = ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12203Q(initialValue)) || (i14 & 6) == 4) | interfaceC3048a.mo12203Q(interfaceC76910i) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(function1)) || (i14 & 384) == 256);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function0() { // from class: com.expedia.hotels.searchresults.splitview.l0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SwipableStateV2Kt.rememberSwipeableV2State$lambda$3$lambda$2(initialValue, interfaceC76910i, function1);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        SwipeableV2State<T> swipeableV2State = (SwipeableV2State) C81225c.m256795d(objArr, interfaceC81233kM280010SavereqLRuRQ, null, (Function0) objMo12199O2, interfaceC3048a, 0, 4);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return swipeableV2State;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean rememberSwipeableV2State$lambda$1$lambda$0(Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SwipeableV2State rememberSwipeableV2State$lambda$3$lambda$2(Object obj, InterfaceC76910i interfaceC76910i, Function1 function1) {
        SwipeableV2Defaults swipeableV2Defaults = SwipeableV2Defaults.INSTANCE;
        return new SwipeableV2State(obj, interfaceC76910i, function1, swipeableV2Defaults.getPositionalThreshold(), swipeableV2Defaults.m280008getVelocityThresholdD9Ej5fM(), null);
    }

    @NotNull
    public static final <T> Modifier swipeAnchors(@NotNull Modifier modifier, @NotNull final SwipeableV2State<T> state, @NotNull final Set<? extends T> userAccessibleValues, @NotNull final Set<? extends T> hiddenValues, final AnchorChangeHandler<T> anchorChangeHandler, @NotNull final Function2<? super T, ? super C42769r, Float> calculateAnchor) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(userAccessibleValues, "userAccessibleValues");
        Intrinsics.checkNotNullParameter(hiddenValues, "hiddenValues");
        Intrinsics.checkNotNullParameter(calculateAnchor, "calculateAnchor");
        return modifier.then(new SwipeAnchorsModifierImpl(new Function1() { // from class: com.expedia.hotels.searchresults.splitview.h0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SwipableStateV2Kt.swipeAnchors$lambda$8(state, (InterfaceC42755d) obj);
            }
        }, new Function1() { // from class: com.expedia.hotels.searchresults.splitview.i0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SwipableStateV2Kt.swipeAnchors$lambda$11(state, userAccessibleValues, hiddenValues, anchorChangeHandler, calculateAnchor, (C42769r) obj);
            }
        }, C3513p1.m15203b() ? new Function1<C3523r1, Unit>() { // from class: com.expedia.hotels.searchresults.splitview.SwipableStateV2Kt$swipeAnchors$$inlined$debugInspectorInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
                invoke2(c3523r1);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C3523r1 c3523r1) {
                c3523r1.m15214d("swipeAnchors");
                c3523r1.getProperties().m15356c("state", state);
                c3523r1.getProperties().m15356c("possibleValues", userAccessibleValues);
                c3523r1.getProperties().m15356c("anchorChangeHandler", anchorChangeHandler);
                c3523r1.getProperties().m15356c("calculateAnchor", calculateAnchor);
            }
        } : C3513p1.m15202a()));
    }

    public static /* synthetic */ Modifier swipeAnchors$default(Modifier modifier, SwipeableV2State swipeableV2State, Set set, Set set2, AnchorChangeHandler anchorChangeHandler, Function2 function2, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            anchorChangeHandler = null;
        }
        return swipeAnchors(modifier, swipeableV2State, set, set2, anchorChangeHandler, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit swipeAnchors$lambda$11(SwipeableV2State swipeableV2State, Set set, Set set2, AnchorChangeHandler anchorChangeHandler, Function2 function2, C42769r c42769r) {
        Map anchors$hotels_release = swipeableV2State.getAnchors$hotels_release();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : set) {
            Float f14 = (Float) function2.invoke(obj, c42769r);
            if (f14 != null) {
                linkedHashMap.put(obj, f14);
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj2 : set2) {
            Float f15 = (Float) function2.invoke(obj2, c42769r);
            if (f15 != null) {
                linkedHashMap2.put(obj2, f15);
            }
        }
        if (!Intrinsics.m123810e(anchors$hotels_release, linkedHashMap)) {
            Object targetValue = swipeableV2State.getTargetValue();
            if (swipeableV2State.updateAnchors$hotels_release(linkedHashMap, linkedHashMap2) && anchorChangeHandler != null) {
                anchorChangeHandler.onAnchorsChanged(targetValue, anchors$hotels_release, linkedHashMap);
            }
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit swipeAnchors$lambda$8(SwipeableV2State swipeableV2State, InterfaceC42755d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        swipeableV2State.setDensity$hotels_release(it);
        return Unit.f159932a;
    }
}
