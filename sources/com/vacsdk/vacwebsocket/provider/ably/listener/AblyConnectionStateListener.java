package com.vacsdk.vacwebsocket.provider.ably.listener;

import aw3.InterfaceC5595d0;
import com.expedia.account.presenter.Presenter;
import com.vacsdk.vacwebsocket.model.VacWebsocketType;
import du3.C23268a;
import io.ably.lib.realtime.ConnectionState;
import io.ably.lib.realtime.ConnectionStateListener;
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

/* compiled from: AblyConnectionStateListener.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rR&\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/provider/ably/listener/AblyConnectionStateListener;", "Lio/ably/lib/realtime/ConnectionStateListener;", "Law3/d0;", "Lkotlin/Pair;", "Lcom/vacsdk/vacwebsocket/model/VacWebsocketType;", "", "websocketStatus", "<init>", "(Law3/d0;)V", "Lio/ably/lib/realtime/ConnectionStateListener$ConnectionStateChange;", "state", "", "onConnectionStateChanged", "(Lio/ably/lib/realtime/ConnectionStateListener$ConnectionStateChange;)V", "Law3/d0;", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class AblyConnectionStateListener implements ConnectionStateListener {

    @NotNull
    private final InterfaceC5595d0<Pair<VacWebsocketType, String>> websocketStatus;

    /* compiled from: AblyConnectionStateListener.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ConnectionState.values().length];
            try {
                iArr[ConnectionState.connected.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ConnectionState.failed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ConnectionState.disconnected.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ConnectionState.suspended.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: AblyConnectionStateListener.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "com.vacsdk.vacwebsocket.provider.ably.listener.AblyConnectionStateListener$onConnectionStateChanged$1", m123675f = "AblyConnectionStateListener.kt", m123676l = {19}, m123677m = "invokeSuspend")
    /* renamed from: com.vacsdk.vacwebsocket.provider.ably.listener.AblyConnectionStateListener$onConnectionStateChanged$1 */
    public static final class C204021 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C204021(Continuation<? super C204021> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return AblyConnectionStateListener.this.new C204021(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = AblyConnectionStateListener.this.websocketStatus;
                Pair pair = new Pair(VacWebsocketType.VAC_CONNECTION_CONNECTED, "connection successful");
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
            return ((C204021) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AblyConnectionStateListener.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "com.vacsdk.vacwebsocket.provider.ably.listener.AblyConnectionStateListener$onConnectionStateChanged$2", m123675f = "AblyConnectionStateListener.kt", m123676l = {24}, m123677m = "invokeSuspend")
    /* renamed from: com.vacsdk.vacwebsocket.provider.ably.listener.AblyConnectionStateListener$onConnectionStateChanged$2 */
    public static final class C204032 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C204032(Continuation<? super C204032> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return AblyConnectionStateListener.this.new C204032(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = AblyConnectionStateListener.this.websocketStatus;
                Pair pair = new Pair(VacWebsocketType.VAC_CONNECTION_FAILED, "connection failed");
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
            return ((C204032) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AblyConnectionStateListener.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "com.vacsdk.vacwebsocket.provider.ably.listener.AblyConnectionStateListener$onConnectionStateChanged$3", m123675f = "AblyConnectionStateListener.kt", m123676l = {29}, m123677m = "invokeSuspend")
    /* renamed from: com.vacsdk.vacwebsocket.provider.ably.listener.AblyConnectionStateListener$onConnectionStateChanged$3 */
    public static final class C204043 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C204043(Continuation<? super C204043> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return AblyConnectionStateListener.this.new C204043(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = AblyConnectionStateListener.this.websocketStatus;
                Pair pair = new Pair(VacWebsocketType.VAC_CONNECTION_DISCONNECTED, "connection disconnected");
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
            return ((C204043) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AblyConnectionStateListener.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "com.vacsdk.vacwebsocket.provider.ably.listener.AblyConnectionStateListener$onConnectionStateChanged$4", m123675f = "AblyConnectionStateListener.kt", m123676l = {Presenter.FLAG_SKIP_ANIMATION_TIME}, m123677m = "invokeSuspend")
    /* renamed from: com.vacsdk.vacwebsocket.provider.ably.listener.AblyConnectionStateListener$onConnectionStateChanged$4 */
    public static final class C204054 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C204054(Continuation<? super C204054> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return AblyConnectionStateListener.this.new C204054(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = AblyConnectionStateListener.this.websocketStatus;
                Pair pair = new Pair(VacWebsocketType.VAC_CONNECTION_SUSPENDED, "connection suspended");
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
            return ((C204054) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public AblyConnectionStateListener(@NotNull InterfaceC5595d0<Pair<VacWebsocketType, String>> websocketStatus) {
        Intrinsics.checkNotNullParameter(websocketStatus, "websocketStatus");
        this.websocketStatus = websocketStatus;
    }

    @Override // io.ably.lib.realtime.ConnectionStateListener
    public void onConnectionStateChanged(ConnectionStateListener.ConnectionStateChange state) {
        ConnectionState connectionState = state != null ? state.current : null;
        int i14 = connectionState == null ? -1 : WhenMappings.$EnumSwitchMapping$0[connectionState.ordinal()];
        if (i14 == 1) {
            C84086k.m264625d(C84107p0.m264714a(C84060e1.m264494a()), null, null, new C204021(null), 3, null);
            return;
        }
        if (i14 == 2) {
            C84086k.m264625d(C84107p0.m264714a(C84060e1.m264494a()), null, null, new C204032(null), 3, null);
        } else if (i14 == 3) {
            C84086k.m264625d(C84107p0.m264714a(C84060e1.m264494a()), null, null, new C204043(null), 3, null);
        } else {
            if (i14 != 4) {
                return;
            }
            C84086k.m264625d(C84107p0.m264714a(C84060e1.m264494a()), null, null, new C204054(null), 3, null);
        }
    }
}
