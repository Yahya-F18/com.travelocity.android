package com.vacsdk.vacwebsocket.provider.ably.listener;

import aw3.InterfaceC5595d0;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.google.gson.C19427e;
import com.vacsdk.vacwebsocket.model.CPCEEvent;
import com.vacsdk.vacwebsocket.model.VacWebsocketType;
import du3.C23268a;
import io.ably.lib.realtime.Channel;
import io.ably.lib.types.Message;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: AblyChannelMessageListener.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B/\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR&\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0010R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/provider/ably/listener/AblyChannelMessageListener;", "Lio/ably/lib/realtime/Channel$MessageListener;", "Law3/d0;", "Lkotlin/Pair;", "Lcom/vacsdk/vacwebsocket/model/VacWebsocketType;", "", "websocketStatus", "Lcom/vacsdk/vacwebsocket/model/CPCEEvent;", "payloadStateFlow", "<init>", "(Law3/d0;Law3/d0;)V", "Lio/ably/lib/types/Message;", GrowthMobileProviderImpl.MESSAGE, "", "onMessage", "(Lio/ably/lib/types/Message;)V", "Law3/d0;", "Lxv3/o0;", "scope", "Lxv3/o0;", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class AblyChannelMessageListener implements Channel.MessageListener {

    @NotNull
    private final InterfaceC5595d0<CPCEEvent> payloadStateFlow;

    @NotNull
    private final InterfaceC84103o0 scope;

    @NotNull
    private final InterfaceC5595d0<Pair<VacWebsocketType, String>> websocketStatus;

    /* compiled from: AblyChannelMessageListener.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "com.vacsdk.vacwebsocket.provider.ably.listener.AblyChannelMessageListener$onMessage$2", m123675f = "AblyChannelMessageListener.kt", m123676l = {32}, m123677m = "invokeSuspend")
    /* renamed from: com.vacsdk.vacwebsocket.provider.ably.listener.AblyChannelMessageListener$onMessage$2 */
    public static final class C204012 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Exception $error;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C204012(Exception exc, Continuation<? super C204012> continuation) {
            super(2, continuation);
            this.$error = exc;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return AblyChannelMessageListener.this.new C204012(this.$error, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = AblyChannelMessageListener.this.websocketStatus;
                Pair pair = new Pair(VacWebsocketType.VAC_WEBSOCKET_LIB_ERROR, "Failed payload parsing: " + this.$error.getMessage());
                this.label = 1;
                if (interfaceC5595d0.emit(pair, this) == objM68194g) {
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
            return ((C204012) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public AblyChannelMessageListener(@NotNull InterfaceC5595d0<Pair<VacWebsocketType, String>> websocketStatus, @NotNull InterfaceC5595d0<CPCEEvent> payloadStateFlow) {
        Intrinsics.checkNotNullParameter(websocketStatus, "websocketStatus");
        Intrinsics.checkNotNullParameter(payloadStateFlow, "payloadStateFlow");
        this.websocketStatus = websocketStatus;
        this.payloadStateFlow = payloadStateFlow;
        this.scope = C84107p0.m264714a(C84060e1.m264495b());
    }

    @Override // io.ably.lib.realtime.ChannelBase.MessageListener
    public void onMessage(Message message) {
        Object obj;
        if (message != null) {
            try {
                obj = message.data;
            } catch (Exception e14) {
                C84086k.m264625d(this.scope, null, null, new C204012(e14, null), 3, null);
                return;
            }
        } else {
            obj = null;
        }
        CPCEEvent cPCEEvent = (CPCEEvent) new C19427e().m53906l(String.valueOf(obj), CPCEEvent.class);
        if (cPCEEvent.getTrigger() != null) {
            C84086k.m264625d(C84107p0.m264714a(C84060e1.m264495b()), null, null, new AblyChannelMessageListener$onMessage$1$1(this, cPCEEvent, null), 3, null);
        }
    }
}
