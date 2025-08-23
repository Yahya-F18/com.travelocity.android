package gb;

import com.apollographql.apollo.exception.ApolloNetworkException;
import com.expedia.android.foundation.remotelogger.model.ConfigurationKt;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import du3.C23268a;
import gb.AbstractC29220j;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46467d;
import ma.InterfaceC46502u0;
import na.C53882d;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84103o0;

/* compiled from: SubscriptionWsProtocol.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001$B]\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012.\b\u0002\u0010\r\u001a(\b\u0001\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\f0\b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0016\u001a\u00020\u00122\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001c\u001a\u00020\u0012\"\b\b\u0000\u0010\u0019*\u00020\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010\u001e\u001a\u00020\u0012\"\b\b\u0000\u0010\u0019*\u00020\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R:\u0010\r\u001a(\b\u0001\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\f0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010!R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, m122960d2 = {"Lgb/e;", "Lgb/j;", "Lgb/f;", "webSocketConnection", "Lgb/j$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "connectionAcknowledgeTimeoutMs", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "", "connectionPayload", "Lgb/i;", "frameType", "<init>", "(Lgb/f;Lgb/j$b;JLkotlin/jvm/functions/Function1;Lgb/i;)V", "", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "messageMap", "d", "(Ljava/util/Map;)V", "Lma/u0$a;", "D", "Lma/d;", ReqResponseLog.KEY_REQUEST, "k", "(Lma/d;)V", "l", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "J", "Lkotlin/jvm/functions/Function1;", "e", "Lgb/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gb.e */
/* loaded from: classes12.dex */
public final class C29215e extends AbstractC29220j {

    /* renamed from: c, reason: from kotlin metadata */
    public final long connectionAcknowledgeTimeoutMs;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<Continuation<? super Map<String, ? extends Object>>, Object> connectionPayload;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final EnumC29219i frameType;

    /* compiled from: SubscriptionWsProtocol.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.apollographql.apollo.network.ws.SubscriptionWsProtocol", m123675f = "SubscriptionWsProtocol.kt", m123676l = {31, 38}, m123677m = "connectionInit")
    /* renamed from: gb.e$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public Object f108429d;

        /* renamed from: e */
        public Object f108430e;

        /* renamed from: f */
        public /* synthetic */ Object f108431f;

        /* renamed from: h */
        public int f108433h;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f108431f = obj;
            this.f108433h |= Integer.MIN_VALUE;
            return C29215e.this.mo86921b(this);
        }
    }

    /* compiled from: SubscriptionWsProtocol.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.apollographql.apollo.network.ws.SubscriptionWsProtocol$connectionInit$2", m123675f = "SubscriptionWsProtocol.kt", m123676l = {39}, m123677m = "invokeSuspend")
    /* renamed from: gb.e$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f108434d;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C29215e.this.new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f108434d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C29215e c29215e = C29215e.this;
                this.f108434d = 1;
                obj = c29215e.m86951e(this);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            Map map = (Map) obj;
            Object obj2 = map.get("type");
            if (Intrinsics.m123810e(obj2, "connection_ack")) {
                return Unit.f159932a;
            }
            if (Intrinsics.m123810e(obj2, "connection_error")) {
                throw new ApolloNetworkException("Connection error:\n" + map, null, 2, null);
            }
            System.out.println((Object) ("unknown message while waiting for connection_ack: '" + obj2));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public C29215e(@NotNull InterfaceC29216f webSocketConnection, @NotNull AbstractC29220j.b listener, long j14, @NotNull Function1<? super Continuation<? super Map<String, ? extends Object>>, ? extends Object> connectionPayload, @NotNull EnumC29219i frameType) {
        super(webSocketConnection, listener);
        Intrinsics.checkNotNullParameter(webSocketConnection, "webSocketConnection");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(connectionPayload, "connectionPayload");
        Intrinsics.checkNotNullParameter(frameType, "frameType");
        this.connectionAcknowledgeTimeoutMs = j14;
        this.connectionPayload = connectionPayload;
        this.frameType = frameType;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0086, code lost:
    
        if (xv3.C84047b3.m264446c(r7, r4, r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // gb.AbstractC29220j
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo86921b(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof gb.C29215e.b
            if (r0 == 0) goto L13
            r0 = r8
            gb.e$b r0 = (gb.C29215e.b) r0
            int r1 = r0.f108433h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f108433h = r1
            goto L18
        L13:
            gb.e$b r0 = new gb.e$b
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f108431f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f108433h
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.m122984b(r8)
            goto L89
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            java.lang.Object r7 = r0.f108430e
            java.util.Map r7 = (java.util.Map) r7
            java.lang.Object r2 = r0.f108429d
            gb.e r2 = (gb.C29215e) r2
            kotlin.ResultKt.m122984b(r8)
            goto L66
        L40:
            kotlin.ResultKt.m122984b(r8)
            java.lang.String r8 = "type"
            java.lang.String r2 = "connection_init"
            kotlin.Pair r8 = kotlin.TuplesKt.m122991a(r8, r2)
            kotlin.Pair[] r8 = new kotlin.Pair[]{r8}
            java.util.Map r8 = kotlin.collections.C41077t.m123595o(r8)
            kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, ? extends java.lang.Object>>, java.lang.Object> r2 = r7.connectionPayload
            r0.f108429d = r7
            r0.f108430e = r8
            r0.f108433h = r4
            java.lang.Object r2 = r2.invoke(r0)
            if (r2 != r1) goto L62
            goto L88
        L62:
            r6 = r2
            r2 = r7
            r7 = r8
            r8 = r6
        L66:
            java.util.Map r8 = (java.util.Map) r8
            if (r8 == 0) goto L6f
            java.lang.String r4 = "payload"
            r7.put(r4, r8)
        L6f:
            gb.i r8 = r2.frameType
            r2.m86953h(r7, r8)
            long r7 = r2.connectionAcknowledgeTimeoutMs
            gb.e$c r4 = new gb.e$c
            r5 = 0
            r4.<init>(r5)
            r0.f108429d = r5
            r0.f108430e = r5
            r0.f108433h = r3
            java.lang.Object r7 = xv3.C84047b3.m264446c(r7, r4, r0)
            if (r7 != r1) goto L89
        L88:
            return r1
        L89:
            kotlin.Unit r7 = kotlin.Unit.f159932a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: gb.C29215e.mo86921b(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // gb.AbstractC29220j
    /* renamed from: d */
    public void mo86922d(@NotNull Map<String, ? extends Object> messageMap) {
        Intrinsics.checkNotNullParameter(messageMap, "messageMap");
        Object obj = messageMap.get("type");
        if (Intrinsics.m123810e(obj, "data")) {
            AbstractC29220j.b bVar = getCom.google.android.gms.common.internal.ServiceSpecificExtraArgs.CastExtraArgs.LISTENER java.lang.String();
            Object obj2 = messageMap.get("id");
            Intrinsics.m123813h(obj2, "null cannot be cast to non-null type kotlin.String");
            Object obj3 = messageMap.get("payload");
            Intrinsics.m123813h(obj3, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
            bVar.mo86945d((String) obj2, (Map) obj3);
            return;
        }
        if (Intrinsics.m123810e(obj, "error")) {
            Object obj4 = messageMap.get("id");
            if (obj4 instanceof String) {
                getCom.google.android.gms.common.internal.ServiceSpecificExtraArgs.CastExtraArgs.LISTENER java.lang.String().mo86942a((String) obj4, (Map) messageMap.get("payload"));
                return;
            } else {
                getCom.google.android.gms.common.internal.ServiceSpecificExtraArgs.CastExtraArgs.LISTENER java.lang.String().mo86943b((Map) messageMap.get("payload"));
                return;
            }
        }
        if (Intrinsics.m123810e(obj, "complete")) {
            AbstractC29220j.b bVar2 = getCom.google.android.gms.common.internal.ServiceSpecificExtraArgs.CastExtraArgs.LISTENER java.lang.String();
            Object obj5 = messageMap.get("id");
            Intrinsics.m123813h(obj5, "null cannot be cast to non-null type kotlin.String");
            bVar2.mo86944c((String) obj5);
        }
    }

    @Override // gb.AbstractC29220j
    /* renamed from: k */
    public <D extends InterfaceC46502u0.a> void mo86923k(@NotNull C46467d<D> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        m86953h(C41077t.m123594n(TuplesKt.m122991a("type", "start"), TuplesKt.m122991a("id", request.getRequestUuid().toString()), TuplesKt.m122991a("payload", C53882d.INSTANCE.m168836l(request))), this.frameType);
    }

    @Override // gb.AbstractC29220j
    /* renamed from: l */
    public <D extends InterfaceC46502u0.a> void mo86924l(@NotNull C46467d<D> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        m86953h(C41077t.m123594n(TuplesKt.m122991a("type", "stop"), TuplesKt.m122991a("id", request.getRequestUuid().toString())), this.frameType);
    }

    /* compiled from: SubscriptionWsProtocol.kt */
    @Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001BM\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012.\b\u0002\u0010\t\u001a(\b\u0001\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017R:\u0010\t\u001a(\b\u0001\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lgb/e$a;", "Lgb/j$a;", "", "connectionAcknowledgeTimeoutMs", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "", "connectionPayload", "Lgb/i;", "frameType", "<init>", "(JLkotlin/jvm/functions/Function1;Lgb/i;)V", "Lgb/f;", "webSocketConnection", "Lgb/j$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lxv3/o0;", "scope", "Lgb/j;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lgb/f;Lgb/j$b;Lxv3/o0;)Lgb/j;", "J", "b", "Lkotlin/jvm/functions/Function1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lgb/i;", "getName", "()Ljava/lang/String;", "name", "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gb.e$a */
    public static final class a implements AbstractC29220j.a {

        /* renamed from: a, reason: from kotlin metadata */
        public final long connectionAcknowledgeTimeoutMs;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final Function1<Continuation<? super Map<String, ? extends Object>>, Object> connectionPayload;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final EnumC29219i frameType;

        /* compiled from: SubscriptionWsProtocol.kt */
        @Metadata(m122959d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0001\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, m122960d2 = {"<anonymous>", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.apollographql.apollo.network.ws.SubscriptionWsProtocol$Factory$1", m123675f = "SubscriptionWsProtocol.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: gb.e$a$a, reason: collision with other inner class name */
        public static final class C89719a extends SuspendLambda implements Function1<Continuation, Object> {

            /* renamed from: d */
            public int f108428d;

            public C89719a(Continuation<? super C89719a> continuation) {
                super(1, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C89719a(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f108428d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation continuation) {
                return ((C89719a) create(continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @JvmOverloads
        public a(long j14, @NotNull Function1<? super Continuation<? super Map<String, ? extends Object>>, ? extends Object> connectionPayload, @NotNull EnumC29219i frameType) {
            Intrinsics.checkNotNullParameter(connectionPayload, "connectionPayload");
            Intrinsics.checkNotNullParameter(frameType, "frameType");
            this.connectionAcknowledgeTimeoutMs = j14;
            this.connectionPayload = connectionPayload;
            this.frameType = frameType;
        }

        @Override // gb.AbstractC29220j.a
        @NotNull
        /* renamed from: a */
        public AbstractC29220j mo86925a(@NotNull InterfaceC29216f webSocketConnection, @NotNull AbstractC29220j.b listener, @NotNull InterfaceC84103o0 scope) {
            Intrinsics.checkNotNullParameter(webSocketConnection, "webSocketConnection");
            Intrinsics.checkNotNullParameter(listener, "listener");
            Intrinsics.checkNotNullParameter(scope, "scope");
            return new C29215e(webSocketConnection, listener, this.connectionAcknowledgeTimeoutMs, this.connectionPayload, this.frameType);
        }

        @Override // gb.AbstractC29220j.a
        @NotNull
        public String getName() {
            return "graphql-ws";
        }

        public /* synthetic */ a(long j14, Function1 function1, EnumC29219i enumC29219i, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY : j14, (i14 & 2) != 0 ? new C89719a(null) : function1, (i14 & 4) != 0 ? EnumC29219i.f108515d : enumC29219i);
        }
    }
}
