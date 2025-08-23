package com.vacsdk.vacwebsocket.provider.ably;

import aw3.InterfaceC5595d0;
import com.vacsdk.vacwebsocket.model.VacWebsocketType;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84103o0;

/* compiled from: AblyProvider.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)Ljava/lang/String;"}, m122961k = 3, m122962mv = {1, 8, 0})
@DebugMetadata(m123674c = "com.vacsdk.vacwebsocket.provider.ably.AblyProvider$connect$ablyClientOptions$1$1$1", m123675f = "AblyProvider.kt", m123676l = {43, 46}, m123677m = "invokeSuspend")
/* loaded from: classes11.dex */
public final class AblyProvider$connect$ablyClientOptions$1$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super String>, Object> {
    final /* synthetic */ InterfaceC5595d0<Pair<VacWebsocketType, String>> $websocketStatus;
    int label;
    final /* synthetic */ AblyProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AblyProvider$connect$ablyClientOptions$1$1$1(InterfaceC5595d0<Pair<VacWebsocketType, String>> interfaceC5595d0, AblyProvider ablyProvider, Continuation<? super AblyProvider$connect$ablyClientOptions$1$1$1> continuation) {
        super(2, continuation);
        this.$websocketStatus = interfaceC5595d0;
        this.this$0 = ablyProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
        return new AblyProvider$connect$ablyClientOptions$1$1$1(this.$websocketStatus, this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
    
        if (r7 == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.m122984b(r7)
            goto L46
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1a:
            kotlin.ResultKt.m122984b(r7)
            goto L35
        L1e:
            kotlin.ResultKt.m122984b(r7)
            aw3.d0<kotlin.Pair<com.vacsdk.vacwebsocket.model.VacWebsocketType, java.lang.String>> r7 = r6.$websocketStatus
            kotlin.Pair r1 = new kotlin.Pair
            com.vacsdk.vacwebsocket.model.VacWebsocketType r4 = com.vacsdk.vacwebsocket.model.VacWebsocketType.VAC_WEBSOCKET_LIB_WS_REFETCH_TOKEN
            java.lang.String r5 = "Refetching token..."
            r1.<init>(r4, r5)
            r6.label = r3
            java.lang.Object r7 = r7.emit(r1, r6)
            if (r7 != r0) goto L35
            goto L45
        L35:
            com.vacsdk.vacwebsocket.provider.ably.AblyProvider r7 = r6.this$0
            xv3.x r7 = r7.getTokenDeferred()
            if (r7 == 0) goto L4c
            r6.label = r2
            java.lang.Object r7 = r7.mo264749l(r6)
            if (r7 != r0) goto L46
        L45:
            return r0
        L46:
            java.lang.String r7 = (java.lang.String) r7
            if (r7 != 0) goto L4b
            goto L4c
        L4b:
            return r7
        L4c:
            java.lang.String r6 = ""
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vacsdk.vacwebsocket.provider.ably.AblyProvider$connect$ablyClientOptions$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super String> continuation) {
        return ((AblyProvider$connect$ablyClientOptions$1$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
