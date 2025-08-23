package com.expedia.hotels.searchresults.splitview;

import androidx.compose.foundation.EnumC2657v0;
import androidx.compose.foundation.gestures.InterfaceC1935r;
import androidx.compose.foundation.gestures.InterfaceC1949y;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* compiled from: SwipableStateV2.kt */
@Metadata(m122959d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\b\u0004*\u0002\u0000\u0011\b\n\u0018\u00002\u00020\u0001JA\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022'\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004¢\u0006\u0002\b\tH\u0096@¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"com/expedia/hotels/searchresults/splitview/SwipeableV2State$swipeDraggableState$1", "Landroidx/compose/foundation/gestures/y;", "Landroidx/compose/foundation/v0;", "dragPriority", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/r;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "drag", "(Landroidx/compose/foundation/v0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "delta", "dispatchRawDelta", "(F)V", "com/expedia/hotels/searchresults/splitview/SwipeableV2State$swipeDraggableState$1$dragScope$1", "dragScope", "Lcom/expedia/hotels/searchresults/splitview/SwipeableV2State$swipeDraggableState$1$dragScope$1;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class SwipeableV2State$swipeDraggableState$1 implements InterfaceC1949y {
    private final SwipeableV2State$swipeDraggableState$1$dragScope$1 dragScope;
    final /* synthetic */ SwipeableV2State<T> this$0;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.expedia.hotels.searchresults.splitview.SwipeableV2State$swipeDraggableState$1$dragScope$1] */
    public SwipeableV2State$swipeDraggableState$1(final SwipeableV2State<T> swipeableV2State) {
        this.this$0 = swipeableV2State;
        this.dragScope = new InterfaceC1935r() { // from class: com.expedia.hotels.searchresults.splitview.SwipeableV2State$swipeDraggableState$1$dragScope$1
            @Override // androidx.compose.foundation.gestures.InterfaceC1935r
            public void dragBy(float pixels) {
                swipeableV2State.dispatchRawDelta(pixels);
            }
        };
    }

    public void dispatchRawDelta(float delta) {
        this.this$0.dispatchRawDelta(delta);
    }

    @Override // androidx.compose.foundation.gestures.InterfaceC1949y
    public Object drag(EnumC2657v0 enumC2657v0, Function2<? super InterfaceC1935r, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        Object objSwipe$hotels_release = this.this$0.swipe$hotels_release(enumC2657v0, new SwipeableV2State$swipeDraggableState$1$drag$2(function2, this, null), continuation);
        return objSwipe$hotels_release == C23268a.m68194g() ? objSwipe$hotels_release : Unit.f159932a;
    }
}
