package com.expedia.bookings.services.graphql;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import du3.C23268a;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import la.C43325c;
import ma.C46469e;
import ma.InterfaceC46494q0;
import ma.InterfaceC46510y0;
import na.HttpHeader;
import org.jetbrains.annotations.NotNull;

/* compiled from: GraphqlClientImpl.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JW\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00130\u0012\"\b\b\u0000\u0010\t*\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015JW\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00130\u0012\"\b\b\u0000\u0010\t*\u00020\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00172\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/services/graphql/GraphqlClientImpl;", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "Lla/c;", "client", "Lcom/expedia/bookings/services/graphql/GraphQlResponseLogger;", "logger", "<init>", "(Lla/c;Lcom/expedia/bookings/services/graphql/GraphQlResponseLogger;)V", "Lma/y0$a;", "D", "Lma/y0;", "q", "", "Lna/f;", "headers", "", "", "additionalData", "Law3/i;", "Lma/e;", "query", "(Lma/y0;Ljava/util/List;Ljava/util/Map;)Law3/i;", "Lma/q0$a;", "Lma/q0;", "mutation", "mutate", "(Lma/q0;Ljava/util/List;Ljava/util/Map;)Law3/i;", "Lla/c;", "Lcom/expedia/bookings/services/graphql/GraphQlResponseLogger;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class GraphqlClientImpl implements GraphqlClient {

    @NotNull
    private final C43325c client;

    @NotNull
    private final GraphQlResponseLogger logger;

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* compiled from: GraphqlClientImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lma/q0$a;", "D", "Lma/e;", "it", "", "<anonymous>", "(Lma/e;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.services.graphql.GraphqlClientImpl$mutate$1", m123675f = "GraphqlClientImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.services.graphql.GraphqlClientImpl$mutate$1 */
    public static final class C125431<D> extends SuspendLambda implements Function2<C46469e<D>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Map<String, String> $additionalData;
        final /* synthetic */ List<HttpHeader> $headers;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C125431(List<HttpHeader> list, Map<String, String> map, Continuation<? super C125431> continuation) {
            super(2, continuation);
            this.$headers = list;
            this.$additionalData = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C125431 c125431 = GraphqlClientImpl.this.new C125431(this.$headers, this.$additionalData, continuation);
            c125431.L$0 = obj;
            return c125431;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            GraphqlClientImpl.this.logger.logResponseEvent((C46469e) this.L$0, this.$headers, this.$additionalData);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C46469e<D> c46469e, Continuation<? super Unit> continuation) {
            return ((C125431) create(c46469e, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* compiled from: GraphqlClientImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lma/y0$a;", "D", "Lma/e;", "it", "", "<anonymous>", "(Lma/e;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.services.graphql.GraphqlClientImpl$query$1", m123675f = "GraphqlClientImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.services.graphql.GraphqlClientImpl$query$1 */
    public static final class C125441<D> extends SuspendLambda implements Function2<C46469e<D>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Map<String, String> $additionalData;
        final /* synthetic */ List<HttpHeader> $headers;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C125441(List<HttpHeader> list, Map<String, String> map, Continuation<? super C125441> continuation) {
            super(2, continuation);
            this.$headers = list;
            this.$additionalData = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C125441 c125441 = GraphqlClientImpl.this.new C125441(this.$headers, this.$additionalData, continuation);
            c125441.L$0 = obj;
            return c125441;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            GraphqlClientImpl.this.logger.logResponseEvent((C46469e) this.L$0, this.$headers, this.$additionalData);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C46469e<D> c46469e, Continuation<? super Unit> continuation) {
            return ((C125441) create(c46469e, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public GraphqlClientImpl(@NotNull C43325c client, @NotNull GraphQlResponseLogger logger) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.client = client;
        this.logger = logger;
    }

    @Override // com.expedia.bookings.services.graphql.GraphqlClient
    @NotNull
    public <D extends InterfaceC46494q0.a> InterfaceC5604i<C46469e<D>> mutate(@NotNull InterfaceC46494q0<D> mutation, @NotNull List<HttpHeader> headers, Map<String, String> additionalData) {
        Intrinsics.checkNotNullParameter(mutation, "mutation");
        Intrinsics.checkNotNullParameter(headers, "headers");
        return C5608k.m25669T(this.client.m136656v(mutation).m136640i(headers).m136642k(), new C125431(headers, additionalData, null));
    }

    @Override // com.expedia.bookings.services.graphql.GraphqlClient
    @NotNull
    public <D extends InterfaceC46510y0.a> InterfaceC5604i<C46469e<D>> query(@NotNull InterfaceC46510y0<D> q14, @NotNull List<HttpHeader> headers, Map<String, String> additionalData) {
        Intrinsics.checkNotNullParameter(q14, "q");
        Intrinsics.checkNotNullParameter(headers, "headers");
        return C5608k.m25669T(this.client.m136657x(q14).m136640i(headers).m136642k(), new C125441(headers, additionalData, null));
    }
}
