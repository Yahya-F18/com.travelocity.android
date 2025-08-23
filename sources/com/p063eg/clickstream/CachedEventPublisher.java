package com.p063eg.clickstream;

import aw3.C5608k;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TrackingAction;
import com.google.gson.AbstractC19433k;
import com.google.gson.C19427e;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.p063eg.clickstream.android.ClickstreamApi;
import com.p063eg.clickstream.android.ConnectivityObserver;
import com.p063eg.clickstream.api.EventPayload;
import com.p063eg.clickstream.api.EventPublisher;
import com.p063eg.clickstream.debugger.EventValidator;
import com.p063eg.clickstream.serde.Key;
import com.p063eg.clickstream.storage.Persistence;
import com.p063eg.clickstream.time.DateTimeSource;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import vx3.C78546a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: CachedEventPublisher.kt */
@Metadata(m122959d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001Bw\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\b\b\u0003\u0010\t\u001a\u00020\b\u0012\b\b\u0003\u0010\u000b\u001a\u00020\n\u0012\b\b\u0003\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\"\u001a\u00020!2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0082@ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J!\u0010$\u001a\u00020\u001b2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0082@ø\u0001\u0000¢\u0006\u0004\b$\u0010#J!\u0010%\u001a\u00020\u001b2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0082@ø\u0001\u0000¢\u0006\u0004\b%\u0010#J\u0017\u0010(\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020&H\u0017¢\u0006\u0004\b(\u0010)J\u0017\u0010(\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\u001fH\u0016¢\u0006\u0004\b(\u0010*J\u001d\u0010(\u001a\u00020\u001b2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0016¢\u0006\u0004\b(\u0010+J_\u00106\u001a\u00028\u0000\"\u0004\b\u0000\u0010,2\b\b\u0002\u0010-\u001a\u00020\n2\b\b\u0002\u0010.\u001a\u00020\u00052\u001c\u00102\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u000000\u0012\u0006\u0012\u0004\u0018\u0001010/2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020!0/H\u0080@ø\u0001\u0000¢\u0006\u0004\b4\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00107R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00108R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00109R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010:R\u0014\u0010\f\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010;R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010<R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010=R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010>R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010?R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010@R.\u0010B\u001a\b\u0012\u0004\u0012\u00020!0A8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bB\u0010C\u0012\u0004\bG\u0010\u001d\u001a\u0004\bB\u0010D\"\u0004\bE\u0010F\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006H"}, m122960d2 = {"Lcom/eg/clickstream/CachedEventPublisher;", "Lcom/eg/clickstream/api/EventPublisher;", "Lcom/eg/clickstream/android/ClickstreamApi;", "api", "Lcom/eg/clickstream/storage/Persistence;", "", "", "persistentCache", "Lxv3/o0;", "coroutineScope", "", "retries", "retryDelay", "Lcom/eg/clickstream/Clickstream;", TrackingAction.JSON_PROPERTY_CLICKSTREAM, "Lcom/google/gson/e;", "gson", "Lcom/eg/clickstream/debugger/EventValidator;", "eventValidator", "Lcom/eg/clickstream/time/DateTimeSource;", "dateTimeSource", "Lcom/eg/clickstream/CachedWorkRequester;", "cachedWorkRequester", "Lcom/eg/clickstream/android/ConnectivityObserver;", "connectivityObserver", "<init>", "(Lcom/eg/clickstream/android/ClickstreamApi;Lcom/eg/clickstream/storage/Persistence;Lxv3/o0;IJLcom/eg/clickstream/Clickstream;Lcom/google/gson/e;Lcom/eg/clickstream/debugger/EventValidator;Lcom/eg/clickstream/time/DateTimeSource;Lcom/eg/clickstream/CachedWorkRequester;Lcom/eg/clickstream/android/ConnectivityObserver;)V", "", "collectNetworkStatus", "()V", "", "Lcom/google/gson/k;", Key.EVENTS, "", "send", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleFailedEvents", "cacheEvents", "Lcom/eg/clickstream/api/EventPayload;", "event", "publish", "(Lcom/eg/clickstream/api/EventPayload;)V", "(Lcom/google/gson/k;)V", "(Ljava/util/List;)V", "T", "times", "delayMs", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "block", "until", "retryUntil$clickstream_sdk_android_release", "(IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retryUntil", "Lcom/eg/clickstream/android/ClickstreamApi;", "Lcom/eg/clickstream/storage/Persistence;", "Lxv3/o0;", "I", "J", "Lcom/eg/clickstream/Clickstream;", "Lcom/google/gson/e;", "Lcom/eg/clickstream/debugger/EventValidator;", "Lcom/eg/clickstream/time/DateTimeSource;", "Lcom/eg/clickstream/CachedWorkRequester;", "Law3/s0;", "isConnected", "Law3/s0;", "()Law3/s0;", "setConnected", "(Law3/s0;)V", "isConnected$annotations", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes12.dex */
public final class CachedEventPublisher implements EventPublisher {

    @NotNull
    private final ClickstreamApi api;

    @NotNull
    private final CachedWorkRequester cachedWorkRequester;

    @NotNull
    private final Clickstream clickstream;

    @NotNull
    private final InterfaceC84103o0 coroutineScope;

    @NotNull
    private final DateTimeSource dateTimeSource;

    @NotNull
    private final EventValidator eventValidator;

    @NotNull
    private final C19427e gson;

    @NotNull
    private InterfaceC5625s0<Boolean> isConnected;

    @NotNull
    private final Persistence<Long, String> persistentCache;
    private final int retries;
    private final long retryDelay;

    /* compiled from: CachedEventPublisher.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.clickstream.CachedEventPublisher", m123675f = "CachedEventPublisher.kt", m123676l = {154, 156}, m123677m = "cacheEvents")
    /* renamed from: com.eg.clickstream.CachedEventPublisher$cacheEvents$1 */
    public static final class C89531 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C89531(Continuation<? super C89531> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CachedEventPublisher.this.cacheEvents(null, this);
        }
    }

    /* compiled from: CachedEventPublisher.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.clickstream.CachedEventPublisher", m123675f = "CachedEventPublisher.kt", m123676l = {146}, m123677m = "handleFailedEvents")
    /* renamed from: com.eg.clickstream.CachedEventPublisher$handleFailedEvents$1 */
    public static final class C89541 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C89541(Continuation<? super C89541> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CachedEventPublisher.this.handleFailedEvents(null, this);
        }
    }

    /* compiled from: CachedEventPublisher.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.eg.clickstream.CachedEventPublisher$publish$1", m123675f = "CachedEventPublisher.kt", m123676l = {90, 94, 100, 103}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.clickstream.CachedEventPublisher$publish$1 */
    public static final class C89551 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<AbstractC19433k> $events;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C89551(List<? extends AbstractC19433k> list, Continuation<? super C89551> continuation) {
            super(2, continuation);
            this.$events = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return CachedEventPublisher.this.new C89551(this.$events, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x006f, code lost:
        
            if (r7.handleFailedEvents(r1, r6) == r0) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x009c, code lost:
        
            if (r7.handleFailedEvents(r1, r6) == r0) goto L33;
         */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0092  */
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
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L2d
                if (r1 == r5) goto L29
                if (r1 == r4) goto L25
                if (r1 == r3) goto L21
                if (r1 != r2) goto L19
                kotlin.ResultKt.m122984b(r7)
                goto L9f
            L19:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L21:
                kotlin.ResultKt.m122984b(r7)
                goto L8a
            L25:
                kotlin.ResultKt.m122984b(r7)
                goto L72
            L29:
                kotlin.ResultKt.m122984b(r7)
                goto L53
            L2d:
                kotlin.ResultKt.m122984b(r7)
                com.eg.clickstream.CachedEventPublisher r7 = com.p063eg.clickstream.CachedEventPublisher.this
                com.eg.clickstream.Clickstream r7 = com.p063eg.clickstream.CachedEventPublisher.access$getClickstream$p(r7)
                boolean r7 = r7.get_isDebuggerEnabled()
                if (r7 == 0) goto L53
                com.eg.clickstream.CachedEventPublisher r7 = com.p063eg.clickstream.CachedEventPublisher.this
                com.eg.clickstream.debugger.EventValidator r7 = com.p063eg.clickstream.CachedEventPublisher.access$getEventValidator$p(r7)
                java.util.List<com.google.gson.k> r1 = r6.$events
                java.lang.Object r1 = kotlin.collections.CollectionsKt.m123361v0(r1)
                com.google.gson.k r1 = (com.google.gson.AbstractC19433k) r1
                r6.label = r5
                java.lang.Object r7 = r7.validate(r1, r6)
                if (r7 != r0) goto L53
                goto L9e
            L53:
                com.eg.clickstream.CachedEventPublisher r7 = com.p063eg.clickstream.CachedEventPublisher.this
                aw3.s0 r7 = r7.isConnected()
                java.lang.Object r7 = r7.getValue()
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                if (r7 != 0) goto L7d
                com.eg.clickstream.CachedEventPublisher r7 = com.p063eg.clickstream.CachedEventPublisher.this
                java.util.List<com.google.gson.k> r1 = r6.$events
                r6.label = r4
                java.lang.Object r6 = com.p063eg.clickstream.CachedEventPublisher.access$handleFailedEvents(r7, r1, r6)
                if (r6 != r0) goto L72
                goto L9e
            L72:
                r6 = 0
                java.lang.Object[] r6 = new java.lang.Object[r6]
                java.lang.String r7 = "Not connected. Could not publish event. Scheduling work task to retry."
                vx3.C78546a.m246633c(r7, r6)
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            L7d:
                com.eg.clickstream.CachedEventPublisher r7 = com.p063eg.clickstream.CachedEventPublisher.this
                java.util.List<com.google.gson.k> r1 = r6.$events
                r6.label = r3
                java.lang.Object r7 = com.p063eg.clickstream.CachedEventPublisher.access$send(r7, r1, r6)
                if (r7 != r0) goto L8a
                goto L9e
            L8a:
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                if (r7 != 0) goto L9f
                com.eg.clickstream.CachedEventPublisher r7 = com.p063eg.clickstream.CachedEventPublisher.this
                java.util.List<com.google.gson.k> r1 = r6.$events
                r6.label = r2
                java.lang.Object r6 = com.p063eg.clickstream.CachedEventPublisher.access$handleFailedEvents(r7, r1, r6)
                if (r6 != r0) goto L9f
            L9e:
                return r0
            L9f:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.p063eg.clickstream.CachedEventPublisher.C89551.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C89551) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CachedEventPublisher.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.clickstream.CachedEventPublisher", m123675f = "CachedEventPublisher.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED}, m123677m = "send")
    /* renamed from: com.eg.clickstream.CachedEventPublisher$send$1 */
    public static final class C89561 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C89561(Continuation<? super C89561> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CachedEventPublisher.this.send(null, this);
        }
    }

    public CachedEventPublisher(@NotNull ClickstreamApi api, @NotNull Persistence<Long, String> persistentCache, @NotNull InterfaceC84103o0 coroutineScope, int i14, long j14, @NotNull Clickstream clickstream, @NotNull C19427e gson, @NotNull EventValidator eventValidator, @NotNull DateTimeSource dateTimeSource, @NotNull CachedWorkRequester cachedWorkRequester, @NotNull ConnectivityObserver connectivityObserver) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(persistentCache, "persistentCache");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(clickstream, "clickstream");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(eventValidator, "eventValidator");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        Intrinsics.checkNotNullParameter(cachedWorkRequester, "cachedWorkRequester");
        Intrinsics.checkNotNullParameter(connectivityObserver, "connectivityObserver");
        this.api = api;
        this.persistentCache = persistentCache;
        this.coroutineScope = coroutineScope;
        this.retries = i14;
        this.retryDelay = j14;
        this.clickstream = clickstream;
        this.gson = gson;
        this.eventValidator = eventValidator;
        this.dateTimeSource = dateTimeSource;
        this.cachedWorkRequester = cachedWorkRequester;
        this.isConnected = C5608k.m25683d0(connectivityObserver.isConnected(), coroutineScope, InterfaceC5617o0.INSTANCE.m25749d(), Boolean.FALSE);
        collectNetworkStatus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c3, code lost:
    
        if (r7.write(r2, r0) == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object cacheEvents(java.util.List<? extends com.google.gson.AbstractC19433k> r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.p063eg.clickstream.CachedEventPublisher.C89531
            if (r0 == 0) goto L13
            r0 = r9
            com.eg.clickstream.CachedEventPublisher$cacheEvents$1 r0 = (com.p063eg.clickstream.CachedEventPublisher.C89531) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.eg.clickstream.CachedEventPublisher$cacheEvents$1 r0 = new com.eg.clickstream.CachedEventPublisher$cacheEvents$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.m122984b(r9)
            goto Lc6
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            java.lang.Object r7 = r0.L$1
            java.util.Map r7 = (java.util.Map) r7
            java.lang.Object r8 = r0.L$0
            com.eg.clickstream.CachedEventPublisher r8 = (com.p063eg.clickstream.CachedEventPublisher) r8
            kotlin.ResultKt.m122984b(r9)
            goto Lac
        L41:
            kotlin.ResultKt.m122984b(r9)
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r9 = new java.util.ArrayList
            r2 = 10
            int r5 = kotlin.collections.C41064g.m123540y(r8, r2)
            r9.<init>(r5)
            java.util.Iterator r8 = r8.iterator()
        L55:
            boolean r5 = r8.hasNext()
            if (r5 == 0) goto L69
            java.lang.Object r5 = r8.next()
            com.google.gson.k r5 = (com.google.gson.AbstractC19433k) r5
            java.lang.String r5 = r5.toString()
            r9.add(r5)
            goto L55
        L69:
            int r8 = kotlin.collections.C41064g.m123540y(r9, r2)
            int r8 = kotlin.collections.C41076s.m123583e(r8)
            r2 = 16
            int r8 = kotlin.ranges.C41123b.m123969g(r8, r2)
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>(r8)
            java.util.Iterator r8 = r9.iterator()
        L80:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L9b
            java.lang.Object r9 = r8.next()
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
            com.eg.clickstream.time.DateTimeSource r5 = r7.dateTimeSource
            long r5 = r5.now()
            java.lang.Long r5 = kotlin.coroutines.jvm.internal.Boxing.m123673e(r5)
            r2.put(r5, r9)
            goto L80
        L9b:
            com.eg.clickstream.storage.Persistence<java.lang.Long, java.lang.String> r8 = r7.persistentCache
            r0.L$0 = r7
            r0.L$1 = r2
            r0.label = r4
            java.lang.Object r9 = r8.read(r0)
            if (r9 != r1) goto Laa
            goto Lc5
        Laa:
            r8 = r7
            r7 = r2
        Lac:
            java.util.Map r9 = (java.util.Map) r9
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>(r9)
            r2.putAll(r7)
            com.eg.clickstream.storage.Persistence<java.lang.Long, java.lang.String> r7 = r8.persistentCache
            r8 = 0
            r0.L$0 = r8
            r0.L$1 = r8
            r0.label = r3
            java.lang.Object r7 = r7.write(r2, r0)
            if (r7 != r1) goto Lc6
        Lc5:
            return r1
        Lc6:
            kotlin.Unit r7 = kotlin.Unit.f159932a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.clickstream.CachedEventPublisher.cacheEvents(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void collectNetworkStatus() {
        C5608k.m25664O(this.isConnected, this.coroutineScope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object handleFailedEvents(java.util.List<? extends com.google.gson.AbstractC19433k> r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.p063eg.clickstream.CachedEventPublisher.C89541
            if (r0 == 0) goto L13
            r0 = r6
            com.eg.clickstream.CachedEventPublisher$handleFailedEvents$1 r0 = (com.p063eg.clickstream.CachedEventPublisher.C89541) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.eg.clickstream.CachedEventPublisher$handleFailedEvents$1 r0 = new com.eg.clickstream.CachedEventPublisher$handleFailedEvents$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.L$0
            com.eg.clickstream.CachedEventPublisher r4 = (com.p063eg.clickstream.CachedEventPublisher) r4
            kotlin.ResultKt.m122984b(r6)
            goto L43
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.m122984b(r6)
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = r4.cacheEvents(r5, r0)
            if (r5 != r1) goto L43
            return r1
        L43:
            com.eg.clickstream.CachedWorkRequester r4 = r4.cachedWorkRequester
            r4.startWorkRequest()
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.clickstream.CachedEventPublisher.handleFailedEvents(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object retryUntil$clickstream_sdk_android_release$default(CachedEventPublisher cachedEventPublisher, int i14, long j14, Function1 function1, Function1 function12, Continuation continuation, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = cachedEventPublisher.retries;
        }
        if ((i15 & 2) != 0) {
            j14 = cachedEventPublisher.retryDelay;
        }
        return cachedEventPublisher.retryUntil$clickstream_sdk_android_release(i14, j14, function1, function12, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object send(java.util.List<? extends com.google.gson.AbstractC19433k> r12, kotlin.coroutines.Continuation<? super java.lang.Boolean> r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof com.p063eg.clickstream.CachedEventPublisher.C89561
            if (r0 == 0) goto L14
            r0 = r13
            com.eg.clickstream.CachedEventPublisher$send$1 r0 = (com.p063eg.clickstream.CachedEventPublisher.C89561) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r7 = r0
            goto L1a
        L14:
            com.eg.clickstream.CachedEventPublisher$send$1 r0 = new com.eg.clickstream.CachedEventPublisher$send$1
            r0.<init>(r13)
            goto L12
        L1a:
            java.lang.Object r13 = r7.result
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r7.label
            r2 = 1
            r10 = 0
            if (r1 == 0) goto L3c
            if (r1 != r2) goto L34
            java.lang.Object r11 = r7.L$0
            com.eg.clickstream.CachedEventPublisher r11 = (com.p063eg.clickstream.CachedEventPublisher) r11
            kotlin.ResultKt.m122984b(r13)     // Catch: java.lang.Exception -> L30
            goto L59
        L30:
            r0 = move-exception
        L31:
            r12 = r0
            goto La2
        L34:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L3c:
            kotlin.ResultKt.m122984b(r13)
            com.eg.clickstream.CachedEventPublisher$send$result$1 r5 = new com.eg.clickstream.CachedEventPublisher$send$result$1     // Catch: java.lang.Exception -> L9f
            r13 = 0
            r5.<init>(r11, r12, r13)     // Catch: java.lang.Exception -> L9f
            com.eg.clickstream.CachedEventPublisher$send$result$2 r6 = new kotlin.jvm.functions.Function1<retrofit2.Response<kotlin.Unit>, java.lang.Boolean>() { // from class: com.eg.clickstream.CachedEventPublisher$send$result$2
                static {
                    /*
                        com.eg.clickstream.CachedEventPublisher$send$result$2 r0 = new com.eg.clickstream.CachedEventPublisher$send$result$2
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:com.eg.clickstream.CachedEventPublisher$send$result$2) com.eg.clickstream.CachedEventPublisher$send$result$2.INSTANCE com.eg.clickstream.CachedEventPublisher$send$result$2
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.p063eg.clickstream.CachedEventPublisher$send$result$2.<clinit>():void");
                }

                {
                    /*
                        r1 = this;
                        r0 = 1
                        r1.<init>(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.p063eg.clickstream.CachedEventPublisher$send$result$2.<init>():void");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ java.lang.Boolean invoke(retrofit2.Response<kotlin.Unit> r1) {
                    /*
                        r0 = this;
                        retrofit2.Response r1 = (retrofit2.Response) r1
                        java.lang.Boolean r0 = r0.invoke(r1)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.p063eg.clickstream.CachedEventPublisher$send$result$2.invoke(java.lang.Object):java.lang.Object");
                }

                @Override // kotlin.jvm.functions.Function1
                @org.jetbrains.annotations.NotNull
                public final java.lang.Boolean invoke(@org.jetbrains.annotations.NotNull retrofit2.Response<kotlin.Unit> r1) {
                    /*
                        r0 = this;
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                        boolean r0 = r1.isSuccessful()
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.p063eg.clickstream.CachedEventPublisher$send$result$2.invoke(retrofit2.Response):java.lang.Boolean");
                }
            }     // Catch: java.lang.Exception -> L9f
            r7.L$0 = r11     // Catch: java.lang.Exception -> L9f
            r7.label = r2     // Catch: java.lang.Exception -> L9f
            r2 = 0
            r3 = 0
            r8 = 3
            r9 = 0
            r1 = r11
            java.lang.Object r13 = retryUntil$clickstream_sdk_android_release$default(r1, r2, r3, r5, r6, r7, r8, r9)     // Catch: java.lang.Exception -> L9b
            if (r13 != r0) goto L58
            return r0
        L58:
            r11 = r1
        L59:
            retrofit2.Response r13 = (retrofit2.Response) r13     // Catch: java.lang.Exception -> L30
            int r12 = r13.code()     // Catch: java.lang.Exception -> L30
            r0 = 200(0xc8, float:2.8E-43)
            r1 = 300(0x12c, float:4.2E-43)
            if (r0 > r12) goto L6f
            if (r12 >= r1) goto L6f
            java.lang.String r12 = "Event published successfully"
            java.lang.Object[] r0 = new java.lang.Object[r10]     // Catch: java.lang.Exception -> L30
            vx3.C78546a.m246632b(r12, r0)     // Catch: java.lang.Exception -> L30
            goto L92
        L6f:
            r0 = 400(0x190, float:5.6E-43)
            if (r1 > r12) goto L7d
            if (r12 >= r0) goto L7d
            java.lang.String r12 = "Redirect request. Will wait for response from the redirect destination"
            java.lang.Object[] r0 = new java.lang.Object[r10]     // Catch: java.lang.Exception -> L30
            vx3.C78546a.m246633c(r12, r0)     // Catch: java.lang.Exception -> L30
            goto L92
        L7d:
            if (r0 > r12) goto L8b
            r0 = 500(0x1f4, float:7.0E-43)
            if (r12 >= r0) goto L8b
            java.lang.String r12 = "Illegal request. Aborting and dropping event."
            java.lang.Object[] r0 = new java.lang.Object[r10]     // Catch: java.lang.Exception -> L30
            vx3.C78546a.m246633c(r12, r0)     // Catch: java.lang.Exception -> L30
            goto L92
        L8b:
            java.lang.String r12 = "Failed posting event. Storing in cache."
            java.lang.Object[] r0 = new java.lang.Object[r10]     // Catch: java.lang.Exception -> L30
            vx3.C78546a.m246633c(r12, r0)     // Catch: java.lang.Exception -> L30
        L92:
            boolean r12 = r13.isSuccessful()     // Catch: java.lang.Exception -> L30
            java.lang.Boolean r11 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r12)     // Catch: java.lang.Exception -> L30
            return r11
        L9b:
            r0 = move-exception
            r12 = r0
            r11 = r1
            goto La2
        L9f:
            r0 = move-exception
            r1 = r11
            goto L31
        La2:
            com.eg.clickstream.storage.Persistence<java.lang.Long, java.lang.String> r11 = r11.persistentCache
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r0 = "Failed posting event. Storing in cache. "
            r13.append(r0)
            r13.append(r11)
            java.lang.String r11 = r13.toString()
            java.lang.Object[] r13 = new java.lang.Object[r10]
            vx3.C78546a.m246635e(r12, r11, r13)
            java.lang.Boolean r11 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r10)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.clickstream.CachedEventPublisher.send(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    public final InterfaceC5625s0<Boolean> isConnected() {
        return this.isConnected;
    }

    @Override // com.p063eg.clickstream.api.EventPublisher
    @Deprecated
    public void publish(@NotNull EventPayload event) {
        Intrinsics.checkNotNullParameter(event, "event");
        AbstractC19433k abstractC19433kM53897D = this.gson.m53897D(event);
        Intrinsics.m123812g(abstractC19433kM53897D);
        publish(abstractC19433kM53897D);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0128 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01a5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0180 -> B:61:0x0182). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> java.lang.Object retryUntil$clickstream_sdk_android_release(int r20, long r21, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r23, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r24, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super T> r25) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.clickstream.CachedEventPublisher.retryUntil$clickstream_sdk_android_release(int, long, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void setConnected(@NotNull InterfaceC5625s0<Boolean> interfaceC5625s0) {
        Intrinsics.checkNotNullParameter(interfaceC5625s0, "<set-?>");
        this.isConnected = interfaceC5625s0;
    }

    @Override // com.p063eg.clickstream.api.EventPublisher
    public void publish(@NotNull AbstractC19433k event) {
        Intrinsics.checkNotNullParameter(event, "event");
        publish(C41062e.m123518e(event));
    }

    @Override // com.p063eg.clickstream.api.EventPublisher
    public void publish(@NotNull List<? extends AbstractC19433k> events) {
        Intrinsics.checkNotNullParameter(events, "events");
        if (this.clickstream.validate()) {
            C84086k.m264625d(this.coroutineScope, null, null, new C89551(events, null), 3, null);
        } else {
            C78546a.m246633c("Clickstream invalid. Could not publish event. Aborting.", new Object[0]);
        }
    }

    public static /* synthetic */ void isConnected$annotations() {
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ CachedEventPublisher(com.p063eg.clickstream.android.ClickstreamApi r15, com.p063eg.clickstream.storage.Persistence r16, xv3.InterfaceC84103o0 r17, int r18, long r19, com.p063eg.clickstream.Clickstream r21, com.google.gson.C19427e r22, com.p063eg.clickstream.debugger.EventValidator r23, com.p063eg.clickstream.time.DateTimeSource r24, com.p063eg.clickstream.CachedWorkRequester r25, com.p063eg.clickstream.android.ConnectivityObserver r26, int r27, kotlin.jvm.internal.DefaultConstructorMarker r28) {
        /*
            r14 = this;
            r0 = r27 & 4
            if (r0 == 0) goto L1b
            androidx.lifecycle.x r0 = androidx.view.C4120n0.m18726k()
            java.lang.String r1 = "get(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            androidx.lifecycle.r r0 = androidx.view.C4151y.m18797a(r0)
            xv3.k0 r1 = xv3.C84060e1.m264495b()
            xv3.o0 r0 = xv3.C84107p0.m264721h(r0, r1)
            r4 = r0
            goto L1d
        L1b:
            r4 = r17
        L1d:
            r0 = r27 & 8
            if (r0 == 0) goto L24
            r0 = 3
            r5 = r0
            goto L26
        L24:
            r5 = r18
        L26:
            r0 = r27 & 16
            if (r0 == 0) goto L3e
            r0 = 750(0x2ee, double:3.705E-321)
            r6 = r0
            r2 = r15
            r3 = r16
            r8 = r21
            r9 = r22
            r10 = r23
            r11 = r24
            r12 = r25
            r13 = r26
            r1 = r14
            goto L50
        L3e:
            r6 = r19
            r1 = r14
            r2 = r15
            r3 = r16
            r8 = r21
            r9 = r22
            r10 = r23
            r11 = r24
            r12 = r25
            r13 = r26
        L50:
            r1.<init>(r2, r3, r4, r5, r6, r8, r9, r10, r11, r12, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.clickstream.CachedEventPublisher.<init>(com.eg.clickstream.android.ClickstreamApi, com.eg.clickstream.storage.Persistence, xv3.o0, int, long, com.eg.clickstream.Clickstream, com.google.gson.e, com.eg.clickstream.debugger.EventValidator, com.eg.clickstream.time.DateTimeSource, com.eg.clickstream.CachedWorkRequester, com.eg.clickstream.android.ConnectivityObserver, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
