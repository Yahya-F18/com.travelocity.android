package com.expedia.bookings.services.graphql;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import la.C43325c;
import ma.C46469e;
import ma.Error;
import ma.InterfaceC46494q0;
import ma.InterfaceC46502u0;
import ma.InterfaceC46510y0;
import na.HttpHeader;
import org.jetbrains.annotations.NotNull;

/* compiled from: GraphQLCoroutinesClient.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J]\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015\"\b\b\u0000\u0010\t*\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\n\u0010\u0014\u001a\u00060\u0012j\u0002`\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017JR\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015\"\b\b\u0000\u0010\t*\u00020\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u00192\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0096@¢\u0006\u0004\b\u001b\u0010\u001cJR\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015\"\b\b\u0000\u0010\t*\u00020\u001d2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001e2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0096@¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClientImpl;", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "Lla/c;", "client", "Lcom/expedia/bookings/services/graphql/GraphQlResponseLogger;", "logger", "<init>", "(Lla/c;Lcom/expedia/bookings/services/graphql/GraphQlResponseLogger;)V", "Lma/u0$a;", "D", "Lma/u0;", "operation", "", "Lna/f;", "headers", "", "", "additionalData", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "Lma/e;", "generateBlankResponseAndLogError", "(Lma/u0;Ljava/util/List;Ljava/util/Map;Ljava/lang/Exception;)Lma/e;", "Lma/y0$a;", "Lma/y0;", "q", "query", "(Lma/y0;Ljava/util/List;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lma/q0$a;", "Lma/q0;", "mutation", "(Lma/q0;Ljava/util/List;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lla/c;", "Lcom/expedia/bookings/services/graphql/GraphQlResponseLogger;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class GraphQLCoroutinesClientImpl implements GraphQLCoroutinesClient {

    @NotNull
    private final C43325c client;

    @NotNull
    private final GraphQlResponseLogger logger;

    /* compiled from: GraphQLCoroutinesClient.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.services.graphql.GraphQLCoroutinesClientImpl", m123675f = "GraphQLCoroutinesClient.kt", m123676l = {56}, m123677m = "mutation")
    /* renamed from: com.expedia.bookings.services.graphql.GraphQLCoroutinesClientImpl$mutation$1 */
    public static final class C125411<D extends InterfaceC46494q0.a> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C125411(Continuation<? super C125411> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GraphQLCoroutinesClientImpl.this.mutation(null, null, null, this);
        }
    }

    /* compiled from: GraphQLCoroutinesClient.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.services.graphql.GraphQLCoroutinesClientImpl", m123675f = "GraphQLCoroutinesClient.kt", m123676l = {38}, m123677m = "query")
    /* renamed from: com.expedia.bookings.services.graphql.GraphQLCoroutinesClientImpl$query$1 */
    public static final class C125421<D extends InterfaceC46510y0.a> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C125421(Continuation<? super C125421> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GraphQLCoroutinesClientImpl.this.query(null, null, null, this);
        }
    }

    public GraphQLCoroutinesClientImpl(@NotNull C43325c client, @NotNull GraphQlResponseLogger logger) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.client = client;
        this.logger = logger;
    }

    private final <D extends InterfaceC46502u0.a> C46469e<D> generateBlankResponseAndLogError(InterfaceC46502u0<D> operation, List<HttpHeader> headers, Map<String, String> additionalData, Exception exception) {
        Map<String, String> linkedHashMap;
        if (additionalData == null || (linkedHashMap = C41077t.m123589B(additionalData)) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        String message = exception.getMessage();
        if (message == null) {
            message = "";
        }
        linkedHashMap.put("exception", message);
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
        C46469e.a aVar = new C46469e.a(operation, uuidRandomUUID, null);
        Map mapM123590j = C41077t.m123590j();
        List listM123527n = C41063f.m123527n();
        String message2 = exception.getMessage();
        C46469e<D> c46469eM146411b = aVar.m146413d(C41062e.m123518e(new Error(message2 == null ? "" : message2, listM123527n, C41063f.m123527n(), mapM123590j, C41077t.m123590j()))).m146411b();
        this.logger.logResponseEvent(c46469eM146411b, headers, linkedHashMap);
        return c46469eM146411b;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.bookings.services.graphql.GraphQLCoroutinesClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <D extends ma.InterfaceC46494q0.a> java.lang.Object mutation(@org.jetbrains.annotations.NotNull ma.InterfaceC46494q0<D> r5, @org.jetbrains.annotations.NotNull java.util.List<na.HttpHeader> r6, java.util.Map<java.lang.String, java.lang.String> r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super ma.C46469e<D>> r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof com.expedia.bookings.services.graphql.GraphQLCoroutinesClientImpl.C125411
            if (r0 == 0) goto L13
            r0 = r8
            com.expedia.bookings.services.graphql.GraphQLCoroutinesClientImpl$mutation$1 r0 = (com.expedia.bookings.services.graphql.GraphQLCoroutinesClientImpl.C125411) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.services.graphql.GraphQLCoroutinesClientImpl$mutation$1 r0 = new com.expedia.bookings.services.graphql.GraphQLCoroutinesClientImpl$mutation$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L46
            if (r2 != r3) goto L3e
            java.lang.Object r4 = r0.L$3
            r7 = r4
            java.util.Map r7 = (java.util.Map) r7
            java.lang.Object r4 = r0.L$2
            r6 = r4
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r4 = r0.L$1
            r5 = r4
            ma.q0 r5 = (ma.InterfaceC46494q0) r5
            java.lang.Object r4 = r0.L$0
            com.expedia.bookings.services.graphql.GraphQLCoroutinesClientImpl r4 = (com.expedia.bookings.services.graphql.GraphQLCoroutinesClientImpl) r4
            kotlin.ResultKt.m122984b(r8)     // Catch: java.lang.Exception -> L3c
            goto L64
        L3c:
            r8 = move-exception
            goto L6f
        L3e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L46:
            kotlin.ResultKt.m122984b(r8)
            la.c r8 = r4.client     // Catch: java.lang.Exception -> L3c
            la.a r8 = r8.m136656v(r5)     // Catch: java.lang.Exception -> L3c
            la.a r8 = r8.m136640i(r6)     // Catch: java.lang.Exception -> L3c
            r0.L$0 = r4     // Catch: java.lang.Exception -> L3c
            r0.L$1 = r5     // Catch: java.lang.Exception -> L3c
            r0.L$2 = r6     // Catch: java.lang.Exception -> L3c
            r0.L$3 = r7     // Catch: java.lang.Exception -> L3c
            r0.label = r3     // Catch: java.lang.Exception -> L3c
            java.lang.Object r8 = r8.m136638g(r0)     // Catch: java.lang.Exception -> L3c
            if (r8 != r1) goto L64
            return r1
        L64:
            r0 = r8
            ma.e r0 = (ma.C46469e) r0     // Catch: java.lang.Exception -> L3c
            com.expedia.bookings.services.graphql.GraphQlResponseLogger r1 = r4.logger     // Catch: java.lang.Exception -> L3c
            r1.logResponseEvent(r0, r6, r7)     // Catch: java.lang.Exception -> L3c
            ma.e r8 = (ma.C46469e) r8     // Catch: java.lang.Exception -> L3c
            return r8
        L6f:
            la.c r0 = r4.client
            la.a r5 = r0.m136656v(r5)
            ma.u0 r5 = r5.m136639h()
            ma.e r4 = r4.generateBlankResponseAndLogError(r5, r6, r7, r8)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.services.graphql.GraphQLCoroutinesClientImpl.mutation(ma.q0, java.util.List, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.bookings.services.graphql.GraphQLCoroutinesClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <D extends ma.InterfaceC46510y0.a> java.lang.Object query(@org.jetbrains.annotations.NotNull ma.InterfaceC46510y0<D> r5, @org.jetbrains.annotations.NotNull java.util.List<na.HttpHeader> r6, java.util.Map<java.lang.String, java.lang.String> r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super ma.C46469e<D>> r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof com.expedia.bookings.services.graphql.GraphQLCoroutinesClientImpl.C125421
            if (r0 == 0) goto L13
            r0 = r8
            com.expedia.bookings.services.graphql.GraphQLCoroutinesClientImpl$query$1 r0 = (com.expedia.bookings.services.graphql.GraphQLCoroutinesClientImpl.C125421) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.services.graphql.GraphQLCoroutinesClientImpl$query$1 r0 = new com.expedia.bookings.services.graphql.GraphQLCoroutinesClientImpl$query$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L46
            if (r2 != r3) goto L3e
            java.lang.Object r4 = r0.L$3
            r7 = r4
            java.util.Map r7 = (java.util.Map) r7
            java.lang.Object r4 = r0.L$2
            r6 = r4
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r4 = r0.L$1
            r5 = r4
            ma.y0 r5 = (ma.InterfaceC46510y0) r5
            java.lang.Object r4 = r0.L$0
            com.expedia.bookings.services.graphql.GraphQLCoroutinesClientImpl r4 = (com.expedia.bookings.services.graphql.GraphQLCoroutinesClientImpl) r4
            kotlin.ResultKt.m122984b(r8)     // Catch: java.lang.Exception -> L3c
            goto L64
        L3c:
            r8 = move-exception
            goto L6f
        L3e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L46:
            kotlin.ResultKt.m122984b(r8)
            la.c r8 = r4.client     // Catch: java.lang.Exception -> L3c
            la.a r8 = r8.m136657x(r5)     // Catch: java.lang.Exception -> L3c
            la.a r8 = r8.m136640i(r6)     // Catch: java.lang.Exception -> L3c
            r0.L$0 = r4     // Catch: java.lang.Exception -> L3c
            r0.L$1 = r5     // Catch: java.lang.Exception -> L3c
            r0.L$2 = r6     // Catch: java.lang.Exception -> L3c
            r0.L$3 = r7     // Catch: java.lang.Exception -> L3c
            r0.label = r3     // Catch: java.lang.Exception -> L3c
            java.lang.Object r8 = r8.m136638g(r0)     // Catch: java.lang.Exception -> L3c
            if (r8 != r1) goto L64
            return r1
        L64:
            r0 = r8
            ma.e r0 = (ma.C46469e) r0     // Catch: java.lang.Exception -> L3c
            com.expedia.bookings.services.graphql.GraphQlResponseLogger r1 = r4.logger     // Catch: java.lang.Exception -> L3c
            r1.logResponseEvent(r0, r6, r7)     // Catch: java.lang.Exception -> L3c
            ma.e r8 = (ma.C46469e) r8     // Catch: java.lang.Exception -> L3c
            return r8
        L6f:
            la.c r0 = r4.client
            la.a r5 = r0.m136657x(r5)
            ma.u0 r5 = r5.m136639h()
            ma.e r4 = r4.generateBlankResponseAndLogError(r5, r6, r7, r8)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.services.graphql.GraphQLCoroutinesClientImpl.query(ma.y0, java.util.List, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
