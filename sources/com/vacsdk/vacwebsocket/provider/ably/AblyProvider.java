package com.vacsdk.vacwebsocket.provider.ably;

import aw3.InterfaceC5595d0;
import com.vacsdk.vacwebsocket.model.CPCEEvent;
import com.vacsdk.vacwebsocket.model.VacWebsocketType;
import com.vacsdk.vacwebsocket.provider.WebSocketProvider;
import com.vacsdk.vacwebsocket.provider.ably.listener.AblyChannelEventListener;
import com.vacsdk.vacwebsocket.provider.ably.listener.AblyChannelMessageListener;
import du3.C23268a;
import io.ably.lib.realtime.AblyRealtime;
import io.ably.lib.realtime.Channel;
import io.ably.lib.rest.Auth;
import io.ably.lib.types.ClientOptions;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84060e1;
import xv3.C84078i;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.C84146z;
import xv3.InterfaceC84103o0;
import xv3.InterfaceC84138x;

/* compiled from: AblyProvider.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t0\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J?\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00062\u0018\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t0\b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u0013J\u000f\u0010\u001a\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001a\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR&\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u001fj\b\u0012\u0004\u0012\u00020\u0006` 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R(\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t0\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u0010&R*\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006."}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/provider/ably/AblyProvider;", "Lcom/vacsdk/vacwebsocket/provider/WebSocketProvider;", "", "enableLibraryLogOutput", "<init>", "(Z)V", "", "auth", "Law3/d0;", "Lkotlin/Pair;", "Lcom/vacsdk/vacwebsocket/model/VacWebsocketType;", "websocketStatus", "", "connect", "(Ljava/lang/String;Law3/d0;)V", "forceConnect", "()V", "token", "updateAuthToken", "(Ljava/lang/String;)V", "subscriptionId", "Lcom/vacsdk/vacwebsocket/model/CPCEEvent;", "payloadStateFlow", "subscribe", "(Ljava/lang/String;Law3/d0;Law3/d0;)V", "unsubscribe", "disconnect", "Z", "Lio/ably/lib/realtime/AblyRealtime;", "ablyClient", "Lio/ably/lib/realtime/AblyRealtime;", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "subscriptionIdSet", "Ljava/util/HashSet;", "Lxv3/o0;", "coroutineScope", "Lxv3/o0;", "Law3/d0;", "Lxv3/x;", "tokenDeferred", "Lxv3/x;", "getTokenDeferred", "()Lxv3/x;", "setTokenDeferred", "(Lxv3/x;)V", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class AblyProvider implements WebSocketProvider {
    private AblyRealtime ablyClient;
    private final boolean enableLibraryLogOutput;
    private InterfaceC84138x<String> tokenDeferred;
    private InterfaceC5595d0<Pair<VacWebsocketType, String>> websocketStatus;

    @NotNull
    private HashSet<String> subscriptionIdSet = new HashSet<>();

    @NotNull
    private final InterfaceC84103o0 coroutineScope = C84107p0.m264714a(C84060e1.m264495b());

    /* compiled from: AblyProvider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "com.vacsdk.vacwebsocket.provider.ably.AblyProvider$connect$1", m123675f = "AblyProvider.kt", m123676l = {55}, m123677m = "invokeSuspend")
    /* renamed from: com.vacsdk.vacwebsocket.provider.ably.AblyProvider$connect$1 */
    public static final class C203921 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Exception $error;
        final /* synthetic */ InterfaceC5595d0<Pair<VacWebsocketType, String>> $websocketStatus;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C203921(InterfaceC5595d0<Pair<VacWebsocketType, String>> interfaceC5595d0, Exception exc, Continuation<? super C203921> continuation) {
            super(2, continuation);
            this.$websocketStatus = interfaceC5595d0;
            this.$error = exc;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new C203921(this.$websocketStatus, this.$error, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0<Pair<VacWebsocketType, String>> interfaceC5595d0 = this.$websocketStatus;
                Pair<VacWebsocketType, String> pair = new Pair<>(VacWebsocketType.VAC_WEBSOCKET_LIB_ERROR, "During Ably instantiation: " + this.$error);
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
            return ((C203921) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AblyProvider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "com.vacsdk.vacwebsocket.provider.ably.AblyProvider$subscribe$1", m123675f = "AblyProvider.kt", m123676l = {86}, m123677m = "invokeSuspend")
    /* renamed from: com.vacsdk.vacwebsocket.provider.ably.AblyProvider$subscribe$1 */
    public static final class C203931 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Exception $error;
        final /* synthetic */ InterfaceC5595d0<Pair<VacWebsocketType, String>> $websocketStatus;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C203931(InterfaceC5595d0<Pair<VacWebsocketType, String>> interfaceC5595d0, Exception exc, Continuation<? super C203931> continuation) {
            super(2, continuation);
            this.$websocketStatus = interfaceC5595d0;
            this.$error = exc;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new C203931(this.$websocketStatus, this.$error, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0<Pair<VacWebsocketType, String>> interfaceC5595d0 = this.$websocketStatus;
                Pair<VacWebsocketType, String> pair = new Pair<>(VacWebsocketType.VAC_WEBSOCKET_LIB_ERROR, "During subscribe: " + this.$error);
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
            return ((C203931) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AblyProvider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "com.vacsdk.vacwebsocket.provider.ably.AblyProvider$unsubscribe$3", m123675f = "AblyProvider.kt", m123676l = {100, 104}, m123677m = "invokeSuspend")
    /* renamed from: com.vacsdk.vacwebsocket.provider.ably.AblyProvider$unsubscribe$3 */
    public static final class C203943 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $subscriptionId;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C203943(String str, Continuation<? super C203943> continuation) {
            super(2, continuation);
            this.$subscriptionId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return AblyProvider.this.new C203943(this.$subscriptionId, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x0090, code lost:
        
            if (r1.emit(r3, r8) != r0) goto L29;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r8.label
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L26
                if (r1 == r3) goto L1c
                if (r1 != r2) goto L14
                kotlin.ResultKt.m122984b(r9)
                goto L93
            L14:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L1c:
                java.lang.Object r1 = r8.L$0
                io.ably.lib.realtime.Channel r1 = (io.ably.lib.realtime.Channel) r1
                kotlin.ResultKt.m122984b(r9)     // Catch: io.ably.lib.types.AblyException -> L24
                goto L4f
            L24:
                r9 = move-exception
                goto L5e
            L26:
                kotlin.ResultKt.m122984b(r9)
                com.vacsdk.vacwebsocket.provider.ably.AblyProvider r9 = com.vacsdk.vacwebsocket.provider.ably.AblyProvider.this     // Catch: io.ably.lib.types.AblyException -> L24
                io.ably.lib.realtime.AblyRealtime r9 = com.vacsdk.vacwebsocket.provider.ably.AblyProvider.access$getAblyClient$p(r9)     // Catch: io.ably.lib.types.AblyException -> L24
                if (r9 != 0) goto L37
                java.lang.String r9 = "ablyClient"
                kotlin.jvm.internal.Intrinsics.m123828w(r9)     // Catch: io.ably.lib.types.AblyException -> L24
                r9 = r4
            L37:
                io.ably.lib.realtime.AblyRealtime$Channels r9 = r9.channels     // Catch: io.ably.lib.types.AblyException -> L24
                java.lang.String r1 = r8.$subscriptionId     // Catch: io.ably.lib.types.AblyException -> L24
                io.ably.lib.realtime.Channel r1 = r9.get(r1)     // Catch: io.ably.lib.types.AblyException -> L24
                r1.detach()     // Catch: io.ably.lib.types.AblyException -> L24
                r8.L$0 = r1     // Catch: io.ably.lib.types.AblyException -> L24
                r8.label = r3     // Catch: io.ably.lib.types.AblyException -> L24
                r5 = 2000(0x7d0, double:9.88E-321)
                java.lang.Object r9 = xv3.C84143y0.m264760b(r5, r8)     // Catch: io.ably.lib.types.AblyException -> L24
                if (r9 != r0) goto L4f
                goto L92
            L4f:
                r1.unsubscribe()     // Catch: io.ably.lib.types.AblyException -> L24
                com.vacsdk.vacwebsocket.provider.ably.AblyProvider r9 = com.vacsdk.vacwebsocket.provider.ably.AblyProvider.this     // Catch: io.ably.lib.types.AblyException -> L24
                java.util.HashSet r9 = com.vacsdk.vacwebsocket.provider.ably.AblyProvider.access$getSubscriptionIdSet$p(r9)     // Catch: io.ably.lib.types.AblyException -> L24
                java.lang.String r1 = r8.$subscriptionId     // Catch: io.ably.lib.types.AblyException -> L24
                r9.remove(r1)     // Catch: io.ably.lib.types.AblyException -> L24
                goto L93
            L5e:
                com.vacsdk.vacwebsocket.provider.ably.AblyProvider r1 = com.vacsdk.vacwebsocket.provider.ably.AblyProvider.this
                aw3.d0 r1 = com.vacsdk.vacwebsocket.provider.ably.AblyProvider.access$getWebsocketStatus$p(r1)
                if (r1 != 0) goto L6c
                java.lang.String r1 = "websocketStatus"
                kotlin.jvm.internal.Intrinsics.m123828w(r1)
                r1 = r4
            L6c:
                kotlin.Pair r3 = new kotlin.Pair
                com.vacsdk.vacwebsocket.model.VacWebsocketType r5 = com.vacsdk.vacwebsocket.model.VacWebsocketType.VAC_WEBSOCKET_LIB_ERROR
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                r6.<init>()
                java.lang.String r7 = "During unsubscribe: "
                r6.append(r7)
                java.lang.String r9 = r9.getMessage()
                r6.append(r9)
                java.lang.String r9 = r6.toString()
                r3.<init>(r5, r9)
                r8.L$0 = r4
                r8.label = r2
                java.lang.Object r8 = r1.emit(r3, r8)
                if (r8 != r0) goto L93
            L92:
                return r0
            L93:
                kotlin.Unit r8 = kotlin.Unit.f159932a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.vacsdk.vacwebsocket.provider.ably.AblyProvider.C203943.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C203943) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public AblyProvider(boolean z14) {
        this.enableLibraryLogOutput = z14;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object connect$lambda$1$lambda$0(AblyProvider this$0, InterfaceC5595d0 websocketStatus, Auth.TokenParams tokenParams) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(websocketStatus, "$websocketStatus");
        this$0.tokenDeferred = C84146z.m264773b(null, 1, null);
        return C84078i.m264604e(C84060e1.m264495b(), new AblyProvider$connect$ablyClientOptions$1$1$1(websocketStatus, this$0, null));
    }

    @Override // com.vacsdk.vacwebsocket.provider.WebSocketProvider
    public void connect(@NotNull String auth, @NotNull final InterfaceC5595d0<Pair<VacWebsocketType, String>> websocketStatus) {
        Intrinsics.checkNotNullParameter(auth, "auth");
        Intrinsics.checkNotNullParameter(websocketStatus, "websocketStatus");
        try {
            this.websocketStatus = websocketStatus;
            ClientOptions clientOptions = new ClientOptions();
            clientOptions.environment = "expedia";
            clientOptions.fallbackHosts = (String[]) AblyProviderSettingsKt.getABLY_FALLBACK_URLS().toArray(new String[0]);
            clientOptions.token = auth;
            clientOptions.logLevel = 5;
            clientOptions.logHandler = AblyProviderSettingsKt.createLogHandler(this.enableLibraryLogOutput, websocketStatus);
            clientOptions.authCallback = new Auth.TokenCallback() { // from class: com.vacsdk.vacwebsocket.provider.ably.a
                @Override // io.ably.lib.rest.Auth.TokenCallback
                public final Object getTokenRequest(Auth.TokenParams tokenParams) {
                    return AblyProvider.connect$lambda$1$lambda$0(this.f70098a, websocketStatus, tokenParams);
                }
            };
            AblyRealtime ablyRealtimeInitializeAblyClient = AblyProviderHelper.initializeAblyClient(clientOptions);
            this.ablyClient = ablyRealtimeInitializeAblyClient;
            if (ablyRealtimeInitializeAblyClient == null) {
                Intrinsics.m123828w("ablyClient");
                ablyRealtimeInitializeAblyClient = null;
            }
            ablyRealtimeInitializeAblyClient.connect();
            AblyRealtime ablyRealtime = this.ablyClient;
            if (ablyRealtime == null) {
                Intrinsics.m123828w("ablyClient");
                ablyRealtime = null;
            }
            AblyProviderHelper.initializeConnectionListener(ablyRealtime, websocketStatus);
        } catch (Exception e14) {
            C84086k.m264625d(this.coroutineScope, null, null, new C203921(websocketStatus, e14, null), 3, null);
        }
    }

    @Override // com.vacsdk.vacwebsocket.provider.WebSocketProvider
    public void disconnect() {
        AblyRealtime ablyRealtime = this.ablyClient;
        if (ablyRealtime == null || this.websocketStatus == null) {
            return;
        }
        if (ablyRealtime == null) {
            Intrinsics.m123828w("ablyClient");
            ablyRealtime = null;
        }
        ablyRealtime.close();
    }

    @Override // com.vacsdk.vacwebsocket.provider.WebSocketProvider
    public void forceConnect() {
        AblyRealtime ablyRealtime = this.ablyClient;
        if (ablyRealtime == null) {
            Intrinsics.m123828w("ablyClient");
            ablyRealtime = null;
        }
        ablyRealtime.connect();
    }

    public final InterfaceC84138x<String> getTokenDeferred() {
        return this.tokenDeferred;
    }

    public final void setTokenDeferred(InterfaceC84138x<String> interfaceC84138x) {
        this.tokenDeferred = interfaceC84138x;
    }

    @Override // com.vacsdk.vacwebsocket.provider.WebSocketProvider
    public void subscribe(@NotNull String subscriptionId, @NotNull InterfaceC5595d0<Pair<VacWebsocketType, String>> websocketStatus, @NotNull InterfaceC5595d0<CPCEEvent> payloadStateFlow) {
        Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
        Intrinsics.checkNotNullParameter(websocketStatus, "websocketStatus");
        Intrinsics.checkNotNullParameter(payloadStateFlow, "payloadStateFlow");
        try {
            AblyRealtime ablyRealtime = this.ablyClient;
            if (ablyRealtime == null) {
                Intrinsics.m123828w("ablyClient");
                ablyRealtime = null;
            }
            Channel channel = ablyRealtime.channels.get(subscriptionId);
            channel.m104742on(new AblyChannelEventListener(websocketStatus));
            channel.subscribe(new AblyChannelMessageListener(websocketStatus, payloadStateFlow));
            this.subscriptionIdSet.add(subscriptionId);
        } catch (Exception e14) {
            C84086k.m264625d(this.coroutineScope, null, null, new C203931(websocketStatus, e14, null), 3, null);
        }
    }

    @Override // com.vacsdk.vacwebsocket.provider.WebSocketProvider
    public void unsubscribe(@NotNull String subscriptionId) {
        Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
        if (this.ablyClient == null || this.websocketStatus == null) {
            return;
        }
        C84086k.m264625d(C84107p0.m264714a(C84060e1.m264494a()), null, null, new C203943(subscriptionId, null), 3, null);
    }

    @Override // com.vacsdk.vacwebsocket.provider.WebSocketProvider
    public void updateAuthToken(@NotNull String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        InterfaceC84138x<String> interfaceC84138x = this.tokenDeferred;
        if (interfaceC84138x != null) {
            interfaceC84138x.mo264754A(token);
        }
    }
}
