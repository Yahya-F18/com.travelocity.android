package com.expedia.hotels.searchresults.splitview;

import androidx.compose.foundation.gestures.InterfaceC1935r;
import com.expedia.bookings.utils.Constants;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: SwipableStateV2.kt */
@Metadata(m122959d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m122960d2 = {"<anonymous>", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.hotels.searchresults.splitview.SwipeableV2State$swipeDraggableState$1$drag$2", m123675f = "SwipableStateV2.kt", m123676l = {Constants.MERCH_WEB_VIEW_REQUEST_CODE}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class SwipeableV2State$swipeDraggableState$1$drag$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<InterfaceC1935r, Continuation<? super Unit>, Object> $block;
    int label;
    final /* synthetic */ SwipeableV2State$swipeDraggableState$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SwipeableV2State$swipeDraggableState$1$drag$2(Function2<? super InterfaceC1935r, ? super Continuation<? super Unit>, ? extends Object> function2, SwipeableV2State$swipeDraggableState$1 swipeableV2State$swipeDraggableState$1, Continuation<? super SwipeableV2State$swipeDraggableState$1$drag$2> continuation) {
        super(1, continuation);
        this.$block = function2;
        this.this$0 = swipeableV2State$swipeDraggableState$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SwipeableV2State$swipeDraggableState$1$drag$2(this.$block, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            Function2<InterfaceC1935r, Continuation<? super Unit>, Object> function2 = this.$block;
            SwipeableV2State$swipeDraggableState$1$dragScope$1 swipeableV2State$swipeDraggableState$1$dragScope$1 = this.this$0.dragScope;
            this.label = 1;
            if (function2.invoke(swipeableV2State$swipeDraggableState$1$dragScope$1, this) == objM68194g) {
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
        return ((SwipeableV2State$swipeDraggableState$1$drag$2) create(continuation)).invokeSuspend(Unit.f159932a);
    }
}
