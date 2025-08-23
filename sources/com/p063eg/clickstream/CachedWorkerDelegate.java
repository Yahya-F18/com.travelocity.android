package com.p063eg.clickstream;

import com.expedia.bookings.webview.WebViewConstants;
import com.google.gson.C19427e;
import com.p063eg.clickstream.android.ClickstreamApi;
import com.p063eg.clickstream.serde.Key;
import com.p063eg.clickstream.storage.Persistence;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84103o0;

/* compiled from: CachedWorkerDelegate.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u000fH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0016\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0017"}, m122960d2 = {"Lcom/eg/clickstream/CachedWorkerDelegate;", "", "Lcom/eg/clickstream/android/ClickstreamApi;", "api", "Lcom/eg/clickstream/storage/Persistence;", "", "", "persistentCache", "Lcom/google/gson/e;", "gson", "<init>", "(Lcom/eg/clickstream/android/ClickstreamApi;Lcom/eg/clickstream/storage/Persistence;Lcom/google/gson/e;)V", "", "Lcom/google/gson/k;", Key.EVENTS, "", "send", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doWork", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/eg/clickstream/android/ClickstreamApi;", "Lcom/eg/clickstream/storage/Persistence;", "Lcom/google/gson/e;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class CachedWorkerDelegate {

    @NotNull
    private final ClickstreamApi api;

    @NotNull
    private final C19427e gson;

    @NotNull
    private final Persistence<Long, String> persistentCache;

    /* compiled from: CachedWorkerDelegate.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.clickstream.CachedWorkerDelegate", m123675f = "CachedWorkerDelegate.kt", m123676l = {19, 27}, m123677m = "doWork")
    /* renamed from: com.eg.clickstream.CachedWorkerDelegate$doWork$1 */
    public static final class C89581 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C89581(Continuation<? super C89581> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CachedWorkerDelegate.this.doWork(this);
        }
    }

    /* compiled from: CachedWorkerDelegate.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)Z"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.eg.clickstream.CachedWorkerDelegate$doWork$2", m123675f = "CachedWorkerDelegate.kt", m123676l = {31, WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.eg.clickstream.CachedWorkerDelegate$doWork$2 */
    public static final class C89592 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Map<Long, String> $storedEvents;
        int label;
        final /* synthetic */ CachedWorkerDelegate this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C89592(Map<Long, String> map, CachedWorkerDelegate cachedWorkerDelegate, Continuation<? super C89592> continuation) {
            super(2, continuation);
            this.$storedEvents = map;
            this.this$0 = cachedWorkerDelegate;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new C89592(this.$storedEvents, this.this$0, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x007c, code lost:
        
            if (r10.clear(r9) == r0) goto L26;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r9.label
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L23
                if (r1 == r3) goto L1f
                if (r1 != r2) goto L17
                kotlin.ResultKt.m122984b(r10)     // Catch: java.lang.Exception -> L14
                goto L87
            L14:
                r9 = move-exception
                goto L89
            L17:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L1f:
                kotlin.ResultKt.m122984b(r10)     // Catch: java.lang.Exception -> L14
                goto L68
            L23:
                kotlin.ResultKt.m122984b(r10)
                java.util.Map<java.lang.Long, java.lang.String> r10 = r9.$storedEvents     // Catch: java.lang.Exception -> L14
                com.eg.clickstream.CachedWorkerDelegate r1 = r9.this$0     // Catch: java.lang.Exception -> L14
                java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.Exception -> L14
                int r6 = r10.size()     // Catch: java.lang.Exception -> L14
                r5.<init>(r6)     // Catch: java.lang.Exception -> L14
                java.util.Set r10 = r10.entrySet()     // Catch: java.lang.Exception -> L14
                java.util.Iterator r10 = r10.iterator()     // Catch: java.lang.Exception -> L14
            L3b:
                boolean r6 = r10.hasNext()     // Catch: java.lang.Exception -> L14
                if (r6 == 0) goto L5d
                java.lang.Object r6 = r10.next()     // Catch: java.lang.Exception -> L14
                java.util.Map$Entry r6 = (java.util.Map.Entry) r6     // Catch: java.lang.Exception -> L14
                com.google.gson.e r7 = com.p063eg.clickstream.CachedWorkerDelegate.access$getGson$p(r1)     // Catch: java.lang.Exception -> L14
                java.lang.Object r6 = r6.getValue()     // Catch: java.lang.Exception -> L14
                java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Exception -> L14
                java.lang.Class<com.google.gson.k> r8 = com.google.gson.AbstractC19433k.class
                java.lang.Object r6 = r7.m53906l(r6, r8)     // Catch: java.lang.Exception -> L14
                com.google.gson.k r6 = (com.google.gson.AbstractC19433k) r6     // Catch: java.lang.Exception -> L14
                r5.add(r6)     // Catch: java.lang.Exception -> L14
                goto L3b
            L5d:
                com.eg.clickstream.CachedWorkerDelegate r10 = r9.this$0     // Catch: java.lang.Exception -> L14
                r9.label = r3     // Catch: java.lang.Exception -> L14
                java.lang.Object r10 = com.p063eg.clickstream.CachedWorkerDelegate.access$send(r10, r5, r9)     // Catch: java.lang.Exception -> L14
                if (r10 != r0) goto L68
                goto L7e
            L68:
                java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Exception -> L14
                boolean r10 = r10.booleanValue()     // Catch: java.lang.Exception -> L14
                if (r10 == 0) goto L7f
                com.eg.clickstream.CachedWorkerDelegate r10 = r9.this$0     // Catch: java.lang.Exception -> L14
                com.eg.clickstream.storage.Persistence r10 = com.p063eg.clickstream.CachedWorkerDelegate.access$getPersistentCache$p(r10)     // Catch: java.lang.Exception -> L14
                r9.label = r2     // Catch: java.lang.Exception -> L14
                java.lang.Object r9 = r10.clear(r9)     // Catch: java.lang.Exception -> L14
                if (r9 != r0) goto L87
            L7e:
                return r0
            L7f:
                java.lang.String r9 = "doWork Failed to send events, retrying..."
                java.lang.Object[] r10 = new java.lang.Object[r4]     // Catch: java.lang.Exception -> L14
                vx3.C78546a.m246633c(r9, r10)     // Catch: java.lang.Exception -> L14
                r3 = r4
            L87:
                r4 = r3
                goto L90
            L89:
                java.lang.String r10 = "doWork Exception while sending events, retrying..."
                java.lang.Object[] r0 = new java.lang.Object[r4]
                vx3.C78546a.m246635e(r9, r10, r0)
            L90:
                java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r4)
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.p063eg.clickstream.CachedWorkerDelegate.C89592.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Boolean> continuation) {
            return ((C89592) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CachedWorkerDelegate.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.clickstream.CachedWorkerDelegate", m123675f = "CachedWorkerDelegate.kt", m123676l = {48}, m123677m = "send")
    /* renamed from: com.eg.clickstream.CachedWorkerDelegate$send$1 */
    public static final class C89601 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C89601(Continuation<? super C89601> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CachedWorkerDelegate.this.send(null, this);
        }
    }

    public CachedWorkerDelegate(@NotNull ClickstreamApi api, @NotNull Persistence<Long, String> persistentCache, @NotNull C19427e gson) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(persistentCache, "persistentCache");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.api = api;
        this.persistentCache = persistentCache;
        this.gson = gson;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object send(java.util.List<? extends com.google.gson.AbstractC19433k> r6, kotlin.coroutines.Continuation<? super java.lang.Boolean> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.p063eg.clickstream.CachedWorkerDelegate.C89601
            if (r0 == 0) goto L13
            r0 = r7
            com.eg.clickstream.CachedWorkerDelegate$send$1 r0 = (com.p063eg.clickstream.CachedWorkerDelegate.C89601) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.eg.clickstream.CachedWorkerDelegate$send$1 r0 = new com.eg.clickstream.CachedWorkerDelegate$send$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.m122984b(r7)     // Catch: java.lang.Exception -> L2a
            goto L43
        L2a:
            r5 = move-exception
            goto L9d
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.m122984b(r7)
            com.eg.clickstream.android.ClickstreamApi r5 = r5.api     // Catch: java.lang.Exception -> L2a
            r0.label = r3     // Catch: java.lang.Exception -> L2a
            java.lang.Object r7 = r5.postEvent(r6, r0)     // Catch: java.lang.Exception -> L2a
            if (r7 != r1) goto L43
            return r1
        L43:
            retrofit2.Response r7 = (retrofit2.Response) r7     // Catch: java.lang.Exception -> L2a
            int r5 = r7.code()     // Catch: java.lang.Exception -> L2a
            r6 = 200(0xc8, float:2.8E-43)
            r0 = 300(0x12c, float:4.2E-43)
            if (r6 > r5) goto L59
            if (r5 >= r0) goto L59
            java.lang.String r5 = "Event published successfully"
            java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch: java.lang.Exception -> L2a
            vx3.C78546a.m246632b(r5, r6)     // Catch: java.lang.Exception -> L2a
            goto L94
        L59:
            r6 = 400(0x190, float:5.6E-43)
            if (r0 > r5) goto L67
            if (r5 >= r6) goto L67
            java.lang.String r5 = "Redirect request. Will wait for response from the redirect destination"
            java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch: java.lang.Exception -> L2a
            vx3.C78546a.m246633c(r5, r6)     // Catch: java.lang.Exception -> L2a
            goto L94
        L67:
            if (r6 > r5) goto L75
            r6 = 500(0x1f4, float:7.0E-43)
            if (r5 >= r6) goto L75
            java.lang.String r5 = "Illegal request. Aborting and dropping event."
            java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch: java.lang.Exception -> L2a
            vx3.C78546a.m246633c(r5, r6)     // Catch: java.lang.Exception -> L2a
            goto L94
        L75:
            int r5 = r7.code()     // Catch: java.lang.Exception -> L2a
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L2a
            r6.<init>()     // Catch: java.lang.Exception -> L2a
            java.lang.String r0 = "Failed posting event. "
            r6.append(r0)     // Catch: java.lang.Exception -> L2a
            r6.append(r5)     // Catch: java.lang.Exception -> L2a
            java.lang.String r5 = " error.. Storing in retry cache."
            r6.append(r5)     // Catch: java.lang.Exception -> L2a
            java.lang.String r5 = r6.toString()     // Catch: java.lang.Exception -> L2a
            java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch: java.lang.Exception -> L2a
            vx3.C78546a.m246633c(r5, r6)     // Catch: java.lang.Exception -> L2a
        L94:
            boolean r5 = r7.isSuccessful()     // Catch: java.lang.Exception -> L2a
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r5)     // Catch: java.lang.Exception -> L2a
            return r5
        L9d:
            java.lang.String r6 = "Failed posting event. Storing in retry cache."
            java.lang.Object[] r7 = new java.lang.Object[r4]
            vx3.C78546a.m246635e(r5, r6, r7)
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.clickstream.CachedWorkerDelegate.send(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object doWork(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Boolean> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.p063eg.clickstream.CachedWorkerDelegate.C89581
            if (r0 == 0) goto L13
            r0 = r8
            com.eg.clickstream.CachedWorkerDelegate$doWork$1 r0 = (com.p063eg.clickstream.CachedWorkerDelegate.C89581) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.eg.clickstream.CachedWorkerDelegate$doWork$1 r0 = new com.eg.clickstream.CachedWorkerDelegate$doWork$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.m122984b(r8)
            return r8
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            java.lang.Object r7 = r0.L$0
            com.eg.clickstream.CachedWorkerDelegate r7 = (com.p063eg.clickstream.CachedWorkerDelegate) r7
            kotlin.ResultKt.m122984b(r8)
            goto L4c
        L3c:
            kotlin.ResultKt.m122984b(r8)
            com.eg.clickstream.storage.Persistence<java.lang.Long, java.lang.String> r8 = r7.persistentCache
            r0.L$0 = r7
            r0.label = r4
            java.lang.Object r8 = r8.read(r0)
            if (r8 != r1) goto L4c
            goto L7c
        L4c:
            java.util.Map r8 = (java.util.Map) r8
            java.lang.String r2 = "doWork prepping events to send"
            r5 = 0
            java.lang.Object[] r6 = new java.lang.Object[r5]
            vx3.C78546a.m246632b(r2, r6)
            boolean r2 = r8.isEmpty()
            if (r2 == 0) goto L68
            java.lang.String r7 = "doWork No events to send."
            java.lang.Object[] r8 = new java.lang.Object[r5]
            vx3.C78546a.m246632b(r7, r8)
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r4)
            return r7
        L68:
            xv3.k0 r2 = xv3.C84060e1.m264495b()
            com.eg.clickstream.CachedWorkerDelegate$doWork$2 r4 = new com.eg.clickstream.CachedWorkerDelegate$doWork$2
            r5 = 0
            r4.<init>(r8, r7, r5)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r7 = xv3.C84078i.m264606g(r2, r4, r0)
            if (r7 != r1) goto L7d
        L7c:
            return r1
        L7d:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.clickstream.CachedWorkerDelegate.doWork(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
