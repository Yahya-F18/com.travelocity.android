package com.expedia.hotels.searchresults.splitview;

import androidx.compose.foundation.EnumC2657v0;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: SwipableStateV2.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.hotels.searchresults.splitview.SwipeableV2State$swipe$2", m123675f = "SwipableStateV2.kt", m123676l = {345}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class SwipeableV2State$swipe$2 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Continuation<? super Unit>, Object> $action;
    final /* synthetic */ EnumC2657v0 $swipePriority;
    int label;
    final /* synthetic */ SwipeableV2State<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SwipeableV2State$swipe$2(SwipeableV2State<T> swipeableV2State, EnumC2657v0 enumC2657v0, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super SwipeableV2State$swipe$2> continuation) {
        super(2, continuation);
        this.this$0 = swipeableV2State;
        this.$swipePriority = enumC2657v0;
        this.$action = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SwipeableV2State$swipe$2(this.this$0, this.$swipePriority, this.$action, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InternalMutatorMutex internalMutatorMutex = ((SwipeableV2State) this.this$0).swipeMutex;
            EnumC2657v0 enumC2657v0 = this.$swipePriority;
            Function1<Continuation<? super Unit>, Object> function1 = this.$action;
            this.label = 1;
            if (internalMutatorMutex.mutate(enumC2657v0, function1, this) == objM68194g) {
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
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((SwipeableV2State$swipe$2) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
