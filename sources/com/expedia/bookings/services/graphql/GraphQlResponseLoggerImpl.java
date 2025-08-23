package com.expedia.bookings.services.graphql;

import com.apollographql.apollo.exception.ApolloException;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.util.ApolloResponseExtensionsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46469e;
import ma.Error;
import na.HttpHeader;
import org.jetbrains.annotations.NotNull;

/* compiled from: GraphQlResponseLogger.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ?\u0010\u0013\u001a\u00020\u00122\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/services/graphql/GraphQlResponseLoggerImpl;", "Lcom/expedia/bookings/services/graphql/GraphQlResponseLogger;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lcom/expedia/bookings/services/graphql/GraphQLResponseSuccessEvent;", "successEvent", "Lcom/expedia/bookings/services/graphql/GraphQLResponseErrorEvent;", "errorEvent", "<init>", "(Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/services/graphql/GraphQLResponseSuccessEvent;Lcom/expedia/bookings/services/graphql/GraphQLResponseErrorEvent;)V", "Lma/e;", ReqResponseLog.KEY_RESPONSE, "", "Lna/f;", "headers", "", "", "additionalData", "", "logResponseEvent", "(Lma/e;Ljava/util/List;Ljava/util/Map;)V", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Lcom/expedia/bookings/services/graphql/GraphQLResponseSuccessEvent;", "Lcom/expedia/bookings/services/graphql/GraphQLResponseErrorEvent;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class GraphQlResponseLoggerImpl implements GraphQlResponseLogger {

    @NotNull
    private final GraphQLResponseErrorEvent errorEvent;

    @NotNull
    private final GraphQLResponseSuccessEvent successEvent;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    public GraphQlResponseLoggerImpl(@NotNull SystemEventLogger systemEventLogger, @NotNull GraphQLResponseSuccessEvent successEvent, @NotNull GraphQLResponseErrorEvent errorEvent) {
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(successEvent, "successEvent");
        Intrinsics.checkNotNullParameter(errorEvent, "errorEvent");
        this.systemEventLogger = systemEventLogger;
        this.successEvent = successEvent;
        this.errorEvent = errorEvent;
    }

    @Override // com.expedia.bookings.services.graphql.GraphQlResponseLogger
    public void logResponseEvent(@NotNull C46469e<?> response, @NotNull List<HttpHeader> headers, Map<String, String> additionalData) {
        Object next;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Map mapM123595o = C41077t.m123595o(TuplesKt.m122991a(GraphQLAction.JSON_PROPERTY_OPERATION_NAME, response.operation.name()));
        Iterator<T> it = headers.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.m123810e(((HttpHeader) next).getName(), Constants.SERVICE_HEADER_NAME)) {
                    break;
                }
            }
        }
        HttpHeader httpHeader = (HttpHeader) next;
        if (httpHeader != null) {
            mapM123595o.put(Constants.SERVICE_LOG_KEY, httpHeader.getValue());
        }
        if (additionalData != null) {
            if (additionalData.isEmpty()) {
                additionalData = null;
            }
            if (additionalData != null) {
                mapM123595o.putAll(additionalData);
            }
        }
        if (ApolloResponseExtensionsKt.hasApolloException(response)) {
            ApolloException apolloException = response.exception;
            mapM123595o.put("errors", String.valueOf(apolloException != null ? apolloException.getMessage() : null));
            SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, this.errorEvent, mapM123595o, null, 4, null);
        } else {
            if (!response.m146408a()) {
                SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, this.successEvent, mapM123595o, null, 4, null);
                return;
            }
            List<Error> list = response.errors;
            Intrinsics.m123812g(list);
            List<Error> list2 = list;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it4 = list2.iterator();
            while (it4.hasNext()) {
                arrayList.add(((Error) it4.next()).getMessage());
            }
            mapM123595o.put("errors", arrayList.toString());
            SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, this.errorEvent, mapM123595o, null, 4, null);
        }
    }
}
