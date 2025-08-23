package com.expedia.bookings.services.graphql;

import aw3.InterfaceC5604i;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import ma.C46469e;
import ma.InterfaceC46494q0;
import ma.InterfaceC46510y0;
import na.HttpHeader;
import org.jetbrains.annotations.NotNull;

/* compiled from: GraphqlClientImpl.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J[\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r0\f\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH&¢\u0006\u0004\b\u000e\u0010\u000fJ[\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r0\f\"\b\b\u0000\u0010\u0003*\u00020\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH&¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/services/graphql/GraphqlClient;", "", "Lma/y0$a;", "D", "Lma/y0;", "q", "", "Lna/f;", "headers", "", "", "additionalData", "Law3/i;", "Lma/e;", "query", "(Lma/y0;Ljava/util/List;Ljava/util/Map;)Law3/i;", "Lma/q0$a;", "Lma/q0;", "mutation", "mutate", "(Lma/q0;Ljava/util/List;Ljava/util/Map;)Law3/i;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface GraphqlClient {

    /* compiled from: GraphqlClientImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ InterfaceC5604i mutate$default(GraphqlClient graphqlClient, InterfaceC46494q0 interfaceC46494q0, List list, Map map, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: mutate");
            }
            if ((i14 & 2) != 0) {
                list = C41063f.m123527n();
            }
            if ((i14 & 4) != 0) {
                map = null;
            }
            return graphqlClient.mutate(interfaceC46494q0, list, map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ InterfaceC5604i query$default(GraphqlClient graphqlClient, InterfaceC46510y0 interfaceC46510y0, List list, Map map, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: query");
            }
            if ((i14 & 2) != 0) {
                list = C41063f.m123527n();
            }
            if ((i14 & 4) != 0) {
                map = null;
            }
            return graphqlClient.query(interfaceC46510y0, list, map);
        }
    }

    @NotNull
    <D extends InterfaceC46494q0.a> InterfaceC5604i<C46469e<D>> mutate(@NotNull InterfaceC46494q0<D> mutation, @NotNull List<HttpHeader> headers, Map<String, String> additionalData);

    @NotNull
    <D extends InterfaceC46510y0.a> InterfaceC5604i<C46469e<D>> query(@NotNull InterfaceC46510y0<D> q14, @NotNull List<HttpHeader> headers, Map<String, String> additionalData);
}
