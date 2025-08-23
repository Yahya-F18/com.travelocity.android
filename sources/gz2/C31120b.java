package gz2;

import aw3.C5608k;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.vacsdk.vacwebsocket.VacWebsocket;
import com.vacsdk.vacwebsocket.model.CPCEEvent;
import com.vacsdk.vacwebsocket.model.VacWebsocketType;
import com.vacsdk.vacwebsocket.utils.WebSocketContext;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: RealTimeDataSourceImpl.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\fJ\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R(\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00170\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e\"\u0004\b\u001f\u0010 R(\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00170\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001d\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R&\u0010'\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\r0%0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019R4\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\r0%0(8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\"\u0010)\u001a\u0004\b\u0014\u0010*\"\u0004\b+\u0010,R&\u0010/\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\r0%0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010\u0019R4\u00102\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\r0%0(8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b0\u0010)\u001a\u0004\b\u0018\u0010*\"\u0004\b1\u0010,¨\u00063"}, m122960d2 = {"Lgz2/b;", "Lgz2/a;", "Lcom/vacsdk/vacwebsocket/VacWebsocket;", "websocketProvider", "<init>", "(Lcom/vacsdk/vacwebsocket/VacWebsocket;)V", "", "auth", "", "d", "(Ljava/lang/Object;)V", "forceConnect", "()V", "", "subscriptionId", "e", "(Ljava/lang/String;)V", "disconnect", "token", "updateAuthToken", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/vacsdk/vacwebsocket/VacWebsocket;", "Law3/d0;", "Lcom/vacsdk/vacwebsocket/model/CPCEEvent;", "b", "Law3/d0;", "_eventFlow", "Law3/i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Law3/i;", "()Law3/i;", "setMessageFlow", "(Law3/i;)V", "messageFlow", PhoneLaunchActivity.TAG, "setNonMessageFlow", "nonMessageFlow", "Lkotlin/Pair;", "Lcom/vacsdk/vacwebsocket/model/VacWebsocketType;", "_webSocketChannelState", "Law3/i0;", "Law3/i0;", "()Law3/i0;", "setWebSocketChannelState", "(Law3/i0;)V", "webSocketChannelState", "g", "_webSocketConnectionState", "h", "setWebSocketConnectionState", "webSocketConnectionState", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gz2.b */
/* loaded from: classes2.dex */
public final class C31120b implements InterfaceC31119a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final VacWebsocket websocketProvider;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<CPCEEvent> _eventFlow;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5604i<CPCEEvent> messageFlow;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5604i<CPCEEvent> nonMessageFlow;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<Pair<VacWebsocketType, String>> _webSocketChannelState;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5605i0<? extends Pair<? extends VacWebsocketType, String>> webSocketChannelState;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<Pair<VacWebsocketType, String>> _webSocketConnectionState;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5605i0<? extends Pair<? extends VacWebsocketType, String>> webSocketConnectionState;

    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gz2.b$a */
    public static final class a implements InterfaceC5604i<CPCEEvent> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f116566d;

        /* compiled from: Emitters.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: gz2.b$a$a, reason: collision with other inner class name */
        public static final class C89736a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f116567d;

            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.websocketconnector.RealTimeDataSourceImpl$special$$inlined$filter$1$2", m123675f = "RealTimeDataSourceImpl.kt", m123676l = {50}, m123677m = "emit")
            /* renamed from: gz2.b$a$a$a, reason: collision with other inner class name */
            public static final class C89737a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f116568d;

                /* renamed from: e */
                public int f116569e;

                public C89737a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f116568d = obj;
                    this.f116569e |= Integer.MIN_VALUE;
                    return C89736a.this.emit(null, this);
                }
            }

            public C89736a(InterfaceC5606j interfaceC5606j) {
                this.f116567d = interfaceC5606j;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof gz2.C31120b.a.C89736a.C89737a
                    if (r0 == 0) goto L13
                    r0 = r6
                    gz2.b$a$a$a r0 = (gz2.C31120b.a.C89736a.C89737a) r0
                    int r1 = r0.f116569e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f116569e = r1
                    goto L18
                L13:
                    gz2.b$a$a$a r0 = new gz2.b$a$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f116568d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f116569e
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.m122984b(r6)
                    goto L4e
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.m122984b(r6)
                    aw3.j r4 = r4.f116567d
                    r6 = r5
                    com.vacsdk.vacwebsocket.model.CPCEEvent r6 = (com.vacsdk.vacwebsocket.model.CPCEEvent) r6
                    java.lang.String r6 = r6.getTrigger()
                    java.lang.String r2 = "message"
                    boolean r6 = kotlin.jvm.internal.Intrinsics.m123810e(r6, r2)
                    if (r6 == 0) goto L4e
                    r0.f116569e = r3
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L4e
                    return r1
                L4e:
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: gz2.C31120b.a.C89736a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public a(InterfaceC5604i interfaceC5604i) {
            this.f116566d = interfaceC5604i;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j<? super CPCEEvent> interfaceC5606j, Continuation continuation) {
            Object objCollect = this.f116566d.collect(new C89736a(interfaceC5606j), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gz2.b$b */
    public static final class b implements InterfaceC5604i<CPCEEvent> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f116571d;

        /* compiled from: Emitters.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: gz2.b$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f116572d;

            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.websocketconnector.RealTimeDataSourceImpl$special$$inlined$filter$2$2", m123675f = "RealTimeDataSourceImpl.kt", m123676l = {50}, m123677m = "emit")
            /* renamed from: gz2.b$b$a$a, reason: collision with other inner class name */
            public static final class C89738a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f116573d;

                /* renamed from: e */
                public int f116574e;

                public C89738a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f116573d = obj;
                    this.f116574e |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC5606j interfaceC5606j) {
                this.f116572d = interfaceC5606j;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof gz2.C31120b.b.a.C89738a
                    if (r0 == 0) goto L13
                    r0 = r6
                    gz2.b$b$a$a r0 = (gz2.C31120b.b.a.C89738a) r0
                    int r1 = r0.f116574e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f116574e = r1
                    goto L18
                L13:
                    gz2.b$b$a$a r0 = new gz2.b$b$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f116573d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f116574e
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.m122984b(r6)
                    goto L4e
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.m122984b(r6)
                    aw3.j r4 = r4.f116572d
                    r6 = r5
                    com.vacsdk.vacwebsocket.model.CPCEEvent r6 = (com.vacsdk.vacwebsocket.model.CPCEEvent) r6
                    java.lang.String r6 = r6.getTrigger()
                    java.lang.String r2 = "message"
                    boolean r6 = kotlin.jvm.internal.Intrinsics.m123810e(r6, r2)
                    if (r6 != 0) goto L4e
                    r0.f116574e = r3
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L4e
                    return r1
                L4e:
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: gz2.C31120b.b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public b(InterfaceC5604i interfaceC5604i) {
            this.f116571d = interfaceC5604i;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j<? super CPCEEvent> interfaceC5606j, Continuation continuation) {
            Object objCollect = this.f116571d.collect(new a(interfaceC5606j), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C31120b() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // gz2.InterfaceC31119a
    @NotNull
    /* renamed from: a */
    public InterfaceC5605i0<Pair<VacWebsocketType, String>> mo92794a() {
        return this.webSocketChannelState;
    }

    @Override // gz2.InterfaceC31119a
    @NotNull
    /* renamed from: b */
    public InterfaceC5605i0<Pair<VacWebsocketType, String>> mo92795b() {
        return this.webSocketConnectionState;
    }

    @Override // gz2.InterfaceC31119a
    @NotNull
    /* renamed from: c */
    public InterfaceC5604i<CPCEEvent> mo92796c() {
        return this.messageFlow;
    }

    @Override // gz2.InterfaceC31119a
    /* renamed from: d */
    public void mo92797d(@NotNull Object auth) {
        Intrinsics.checkNotNullParameter(auth, "auth");
        try {
            this.websocketProvider.connect((String) auth, this._webSocketConnectionState);
        } catch (Exception e14) {
            System.out.println((Object) ("VAC " + C31120b.class.getSimpleName() + " connection error: " + e14));
        }
    }

    @Override // gz2.InterfaceC31119a
    public void disconnect() {
        this.websocketProvider.disconnect();
    }

    @Override // gz2.InterfaceC31119a
    /* renamed from: e */
    public void mo92798e(@NotNull String subscriptionId) {
        Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
        this.websocketProvider.subscribe(subscriptionId, this._webSocketChannelState, this._eventFlow);
    }

    @Override // gz2.InterfaceC31119a
    @NotNull
    /* renamed from: f */
    public InterfaceC5604i<CPCEEvent> mo92799f() {
        return this.nonMessageFlow;
    }

    @Override // gz2.InterfaceC31119a
    public void forceConnect() {
        this.websocketProvider.forceConnect();
    }

    @Override // gz2.InterfaceC31119a
    public void updateAuthToken(@NotNull String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        this.websocketProvider.updateAuthToken(token);
    }

    public C31120b(@NotNull VacWebsocket websocketProvider) {
        Intrinsics.checkNotNullParameter(websocketProvider, "websocketProvider");
        this.websocketProvider = websocketProvider;
        InterfaceC5595d0<CPCEEvent> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 7, null);
        this._eventFlow = interfaceC5595d0M25715b;
        this.messageFlow = new a(interfaceC5595d0M25715b);
        this.nonMessageFlow = new b(interfaceC5595d0M25715b);
        InterfaceC5595d0<Pair<VacWebsocketType, String>> interfaceC5595d0M25715b2 = C5609k0.m25715b(0, 0, null, 7, null);
        this._webSocketChannelState = interfaceC5595d0M25715b2;
        this.webSocketChannelState = C5608k.m25676a(interfaceC5595d0M25715b2);
        InterfaceC5595d0<Pair<VacWebsocketType, String>> interfaceC5595d0M25715b3 = C5609k0.m25715b(0, 0, null, 7, null);
        this._webSocketConnectionState = interfaceC5595d0M25715b3;
        this.webSocketConnectionState = C5608k.m25676a(interfaceC5595d0M25715b3);
    }

    public /* synthetic */ C31120b(VacWebsocket vacWebsocket, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new VacWebsocket(new WebSocketContext(true, null, 2, null)) : vacWebsocket);
    }
}
