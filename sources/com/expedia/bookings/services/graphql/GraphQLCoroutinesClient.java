package com.expedia.bookings.services.graphql;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import ma.C46469e;
import ma.InterfaceC46494q0;
import ma.InterfaceC46510y0;
import na.HttpHeader;
import org.jetbrains.annotations.NotNull;

/* compiled from: GraphQLCoroutinesClient.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JV\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH¦@¢\u0006\u0004\b\r\u0010\u000eJV\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\b\b\u0000\u0010\u0003*\u00020\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00102\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH¦@¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "", "Lma/y0$a;", "D", "Lma/y0;", "q", "", "Lna/f;", "headers", "", "", "additionalData", "Lma/e;", "query", "(Lma/y0;Ljava/util/List;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lma/q0$a;", "Lma/q0;", "mutation", "(Lma/q0;Ljava/util/List;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface GraphQLCoroutinesClient {

    /* compiled from: GraphQLCoroutinesClient.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object mutation$default(GraphQLCoroutinesClient graphQLCoroutinesClient, InterfaceC46494q0 interfaceC46494q0, List list, Map map, Continuation continuation, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: mutation");
            }
            if ((i14 & 2) != 0) {
                list = C41063f.m123527n();
            }
            if ((i14 & 4) != 0) {
                map = null;
            }
            return graphQLCoroutinesClient.mutation(interfaceC46494q0, list, map, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object query$default(GraphQLCoroutinesClient graphQLCoroutinesClient, InterfaceC46510y0 interfaceC46510y0, List list, Map map, Continuation continuation, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: query");
            }
            if ((i14 & 2) != 0) {
                list = C41063f.m123527n();
            }
            if ((i14 & 4) != 0) {
                map = null;
            }
            return graphQLCoroutinesClient.query(interfaceC46510y0, list, map, continuation);
        }
    }

    <D extends InterfaceC46494q0.a> Object mutation(@NotNull InterfaceC46494q0<D> interfaceC46494q0, @NotNull List<HttpHeader> list, Map<String, String> map, @NotNull Continuation<? super C46469e<D>> continuation);

    <D extends InterfaceC46510y0.a> Object query(@NotNull InterfaceC46510y0<D> interfaceC46510y0, @NotNull List<HttpHeader> list, Map<String, String> map, @NotNull Continuation<? super C46469e<D>> continuation);
}
