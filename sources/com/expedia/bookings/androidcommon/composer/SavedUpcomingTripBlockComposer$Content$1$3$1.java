package com.expedia.bookings.androidcommon.composer;

import com.expedia.bookings.androidcommon.action.ImpressionAction;
import com.expedia.bookings.androidcommon.uilistitem.SavedUpcomingTripItem;
import com.expedia.bookings.data.sdui.SDUIImpressionEventTracking;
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

/* compiled from: SavedUpcomingTripBlockComposer.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.composer.SavedUpcomingTripBlockComposer$Content$1$3$1", m123675f = "SavedUpcomingTripBlockComposer.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class SavedUpcomingTripBlockComposer$Content$1$3$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ SavedUpcomingTripItem $block;
    final /* synthetic */ Function1<Object, Unit> $onAction;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SavedUpcomingTripBlockComposer$Content$1$3$1(Function1<Object, Unit> function1, SavedUpcomingTripItem savedUpcomingTripItem, Continuation<? super SavedUpcomingTripBlockComposer$Content$1$3$1> continuation) {
        super(2, continuation);
        this.$onAction = function1;
        this.$block = savedUpcomingTripItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SavedUpcomingTripBlockComposer$Content$1$3$1(this.$onAction, this.$block, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        Function1<Object, Unit> function1 = this.$onAction;
        String link = this.$block.getServedAnalytics().getLink();
        function1.invoke(new ImpressionAction(new SDUIImpressionEventTracking(this.$block.getServedAnalytics().getEventType().name(), this.$block.getServedAnalytics().getRefId(), link)));
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((SavedUpcomingTripBlockComposer$Content$1$3$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
