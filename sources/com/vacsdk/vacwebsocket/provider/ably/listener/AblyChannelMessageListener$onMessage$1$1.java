package com.vacsdk.vacwebsocket.provider.ably.listener;

import aw3.InterfaceC5595d0;
import com.vacsdk.vacwebsocket.model.CPCEEvent;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84103o0;

/* compiled from: AblyChannelMessageListener.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
@DebugMetadata(m123674c = "com.vacsdk.vacwebsocket.provider.ably.listener.AblyChannelMessageListener$onMessage$1$1", m123675f = "AblyChannelMessageListener.kt", m123676l = {27}, m123677m = "invokeSuspend")
/* loaded from: classes11.dex */
public final class AblyChannelMessageListener$onMessage$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ CPCEEvent $event;
    int label;
    final /* synthetic */ AblyChannelMessageListener this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AblyChannelMessageListener$onMessage$1$1(AblyChannelMessageListener ablyChannelMessageListener, CPCEEvent cPCEEvent, Continuation<? super AblyChannelMessageListener$onMessage$1$1> continuation) {
        super(2, continuation);
        this.this$0 = ablyChannelMessageListener;
        this.$event = cPCEEvent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
        return new AblyChannelMessageListener$onMessage$1$1(this.this$0, this.$event, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5595d0 interfaceC5595d0 = this.this$0.payloadStateFlow;
            CPCEEvent event = this.$event;
            Intrinsics.checkNotNullExpressionValue(event, "event");
            this.label = 1;
            if (interfaceC5595d0.emit(event, this) == objM68194g) {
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
    public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((AblyChannelMessageListener$onMessage$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
