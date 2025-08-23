package com.vacsdk.vacwebsocket.provider.ably.listener;

import aw3.InterfaceC5595d0;
import com.google.android.gms.common.ConnectionResult;
import com.vacsdk.vacwebsocket.model.VacWebsocketType;
import du3.C23268a;
import io.ably.lib.realtime.ChannelEvent;
import io.ably.lib.realtime.ChannelStateListener;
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

/* compiled from: AblyChannelEventListener.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rR&\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/provider/ably/listener/AblyChannelEventListener;", "Lio/ably/lib/realtime/ChannelStateListener;", "Law3/d0;", "Lkotlin/Pair;", "Lcom/vacsdk/vacwebsocket/model/VacWebsocketType;", "", "websocketStatus", "<init>", "(Law3/d0;)V", "Lio/ably/lib/realtime/ChannelStateListener$ChannelStateChange;", "stateChange", "", "onChannelStateChanged", "(Lio/ably/lib/realtime/ChannelStateListener$ChannelStateChange;)V", "Law3/d0;", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class AblyChannelEventListener implements ChannelStateListener {

    @NotNull
    private final InterfaceC5595d0<Pair<VacWebsocketType, String>> websocketStatus;

    /* compiled from: AblyChannelEventListener.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ChannelEvent.values().length];
            try {
                iArr[ChannelEvent.failed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChannelEvent.attached.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: AblyChannelEventListener.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "com.vacsdk.vacwebsocket.provider.ably.listener.AblyChannelEventListener$onChannelStateChanged$1", m123675f = "AblyChannelEventListener.kt", m123676l = {18}, m123677m = "invokeSuspend")
    /* renamed from: com.vacsdk.vacwebsocket.provider.ably.listener.AblyChannelEventListener$onChannelStateChanged$1 */
    public static final class C203991 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C203991(Continuation<? super C203991> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return AblyChannelEventListener.this.new C203991(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = AblyChannelEventListener.this.websocketStatus;
                Pair pair = new Pair(VacWebsocketType.VAC_CHANNEL_FAILED, "channel failed");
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
            return ((C203991) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AblyChannelEventListener.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "com.vacsdk.vacwebsocket.provider.ably.listener.AblyChannelEventListener$onChannelStateChanged$2", m123675f = "AblyChannelEventListener.kt", m123676l = {ConnectionResult.API_DISABLED}, m123677m = "invokeSuspend")
    /* renamed from: com.vacsdk.vacwebsocket.provider.ably.listener.AblyChannelEventListener$onChannelStateChanged$2 */
    public static final class C204002 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C204002(Continuation<? super C204002> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return AblyChannelEventListener.this.new C204002(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = AblyChannelEventListener.this.websocketStatus;
                Pair pair = new Pair(VacWebsocketType.VAC_CHANNEL_ATTACHED, "channel attached");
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
            return ((C204002) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public AblyChannelEventListener(@NotNull InterfaceC5595d0<Pair<VacWebsocketType, String>> websocketStatus) {
        Intrinsics.checkNotNullParameter(websocketStatus, "websocketStatus");
        this.websocketStatus = websocketStatus;
    }

    @Override // io.ably.lib.realtime.ChannelStateListener
    public void onChannelStateChanged(ChannelStateListener.ChannelStateChange stateChange) {
        ChannelEvent channelEvent = stateChange != null ? stateChange.event : null;
        int i14 = channelEvent == null ? -1 : WhenMappings.$EnumSwitchMapping$0[channelEvent.ordinal()];
        if (i14 == 1) {
            C84086k.m264625d(C84107p0.m264714a(C84060e1.m264495b()), null, null, new C203991(null), 3, null);
        } else {
            if (i14 != 2) {
                return;
            }
            C84086k.m264625d(C84107p0.m264714a(C84060e1.m264495b()), null, null, new C204002(null), 3, null);
        }
    }
}
