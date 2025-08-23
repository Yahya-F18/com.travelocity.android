package com.expedia.bookings.services.graphql;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import com.apollographql.apollo.exception.ApolloException;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.util.ApolloResponseExtensionsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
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

/* compiled from: PageAwareGraphqlClient.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000f\u001a\u00020\u000e\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010JW\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f0\u001b\"\b\b\u0000\u0010\u0012*\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJW\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f0\u001b\"\b\b\u0000\u0010\u0012*\u00020\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018H\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010%¨\u0006&"}, m122960d2 = {"Lcom/expedia/bookings/services/graphql/PageAwareGraphqlClient;", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "Lla/c;", "client", "Lcom/expedia/bookings/services/graphql/GraphqlCallSystemEvent;", "systemEvent", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "<init>", "(Lla/c;Lcom/expedia/bookings/services/graphql/GraphqlCallSystemEvent;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "Lma/u0$a;", "T", "Lma/e;", ReqResponseLog.KEY_RESPONSE, "", "logErrorsIfPresent", "(Lma/e;)V", "Lma/y0$a;", "D", "Lma/y0;", "q", "", "Lna/f;", "headers", "", "", "additionalData", "Law3/i;", "query", "(Lma/y0;Ljava/util/List;Ljava/util/Map;)Law3/i;", "Lma/q0$a;", "Lma/q0;", "mutation", "mutate", "(Lma/q0;Ljava/util/List;Ljava/util/Map;)Law3/i;", "Lla/c;", "Lcom/expedia/bookings/services/graphql/GraphqlCallSystemEvent;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class PageAwareGraphqlClient implements GraphqlClient {

    @NotNull
    private final C43325c client;

    @NotNull
    private final GraphqlCallSystemEvent systemEvent;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* compiled from: PageAwareGraphqlClient.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.services.graphql.PageAwareGraphqlClient$mutate$1 */
    public /* synthetic */ class C125451<D> extends AdaptedFunctionReference implements Function2<C46469e<D>, Continuation<? super Unit>, Object>, SuspendFunction {
        public C125451(Object obj) {
            super(2, obj, PageAwareGraphqlClient.class, "logErrorsIfPresent", "logErrorsIfPresent(Lcom/apollographql/apollo/api/ApolloResponse;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C46469e<D> c46469e, Continuation<? super Unit> continuation) {
            return PageAwareGraphqlClient.mutate$logErrorsIfPresent$0((PageAwareGraphqlClient) this.receiver, c46469e, continuation);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* compiled from: PageAwareGraphqlClient.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.services.graphql.PageAwareGraphqlClient$query$1 */
    public /* synthetic */ class C125461<D> extends AdaptedFunctionReference implements Function2<C46469e<D>, Continuation<? super Unit>, Object>, SuspendFunction {
        public C125461(Object obj) {
            super(2, obj, PageAwareGraphqlClient.class, "logErrorsIfPresent", "logErrorsIfPresent(Lcom/apollographql/apollo/api/ApolloResponse;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C46469e<D> c46469e, Continuation<? super Unit> continuation) {
            return PageAwareGraphqlClient.query$logErrorsIfPresent((PageAwareGraphqlClient) this.receiver, c46469e, continuation);
        }
    }

    public PageAwareGraphqlClient(@NotNull C43325c client, @NotNull GraphqlCallSystemEvent systemEvent, @NotNull SystemEventLogger systemEventLogger) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(systemEvent, "systemEvent");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        this.client = client;
        this.systemEvent = systemEvent;
        this.systemEventLogger = systemEventLogger;
    }

    private final <T extends InterfaceC46502u0.a> void logErrorsIfPresent(C46469e<T> response) {
        ArrayList arrayList;
        String strValueOf;
        if (response.m146408a() || ApolloResponseExtensionsKt.hasApolloException(response)) {
            SystemEventLogger systemEventLogger = this.systemEventLogger;
            GraphqlCallSystemEvent graphqlCallSystemEvent = this.systemEvent;
            ApolloException apolloException = response.exception;
            if (apolloException == null || (strValueOf = apolloException.getMessage()) == null) {
                List<Error> list = response.errors;
                if (list != null) {
                    List<Error> list2 = list;
                    arrayList = new ArrayList(C41064g.m123540y(list2, 10));
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Error) it.next()).getMessage());
                    }
                } else {
                    arrayList = null;
                }
                strValueOf = String.valueOf(arrayList);
            }
            SystemEventLogger.DefaultImpls.log$default(systemEventLogger, graphqlCallSystemEvent, C41077t.m123594n(TuplesKt.m122991a("errors", strValueOf), TuplesKt.m122991a(GraphQLAction.JSON_PROPERTY_OPERATION_NAME, response.operation.name())), null, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object mutate$logErrorsIfPresent$0(PageAwareGraphqlClient pageAwareGraphqlClient, C46469e c46469e, Continuation continuation) {
        pageAwareGraphqlClient.logErrorsIfPresent(c46469e);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object query$logErrorsIfPresent(PageAwareGraphqlClient pageAwareGraphqlClient, C46469e c46469e, Continuation continuation) {
        pageAwareGraphqlClient.logErrorsIfPresent(c46469e);
        return Unit.f159932a;
    }

    @Override // com.expedia.bookings.services.graphql.GraphqlClient
    @NotNull
    public <D extends InterfaceC46494q0.a> InterfaceC5604i<C46469e<D>> mutate(@NotNull InterfaceC46494q0<D> mutation, @NotNull List<HttpHeader> headers, Map<String, String> additionalData) {
        Intrinsics.checkNotNullParameter(mutation, "mutation");
        Intrinsics.checkNotNullParameter(headers, "headers");
        return C5608k.m25669T(this.client.m136656v(mutation).m136640i(headers).m136642k(), new C125451(this));
    }

    @Override // com.expedia.bookings.services.graphql.GraphqlClient
    @NotNull
    public <D extends InterfaceC46510y0.a> InterfaceC5604i<C46469e<D>> query(@NotNull InterfaceC46510y0<D> q14, @NotNull List<HttpHeader> headers, Map<String, String> additionalData) {
        Intrinsics.checkNotNullParameter(q14, "q");
        Intrinsics.checkNotNullParameter(headers, "headers");
        return C5608k.m25669T(this.client.m136657x(q14).m136640i(headers).m136642k(), new C125461(this));
    }
}
