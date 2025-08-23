package com.expedia.bookings.datasource;

import com.expedia.bookings.apollographql.PropertySearchQuery;
import com.expedia.bookings.services.Rx3ApolloSource;
import java.util.Optional;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import la.C43325c;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import zs3.InterfaceC88525o;

/* compiled from: PropertySearchRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/datasource/PropertySearchRemoteDataSourceImpl;", "Lcom/expedia/bookings/datasource/PropertySearchRemoteDataSource;", "Lla/c;", "apolloClient", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "rx3ApolloSource", "<init>", "(Lla/c;Lcom/expedia/bookings/services/Rx3ApolloSource;)V", "Lcom/expedia/bookings/apollographql/PropertySearchQuery;", "query", "Lws3/q;", "Ljava/util/Optional;", "Lcom/expedia/bookings/apollographql/PropertySearchQuery$PropertySearch;", PropertySearchQuery.OPERATION_NAME, "(Lcom/expedia/bookings/apollographql/PropertySearchQuery;)Lws3/q;", "Lla/c;", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PropertySearchRemoteDataSourceImpl implements PropertySearchRemoteDataSource {
    public static final int $stable = 8;

    @NotNull
    private final C43325c apolloClient;

    @NotNull
    private final Rx3ApolloSource rx3ApolloSource;

    public PropertySearchRemoteDataSourceImpl(@NotNull C43325c apolloClient, @NotNull Rx3ApolloSource rx3ApolloSource) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(rx3ApolloSource, "rx3ApolloSource");
        this.apolloClient = apolloClient;
        this.rx3ApolloSource = rx3ApolloSource;
    }

    @Override // com.expedia.bookings.datasource.PropertySearchRemoteDataSource
    @NotNull
    public AbstractC80849q<Optional<PropertySearchQuery.PropertySearch>> propertySearch(@NotNull PropertySearchQuery query) {
        Intrinsics.checkNotNullParameter(query, "query");
        AbstractC80849q<Optional<PropertySearchQuery.PropertySearch>> map = this.rx3ApolloSource.from(this.apolloClient.m136657x(query)).map(new InterfaceC88525o() { // from class: com.expedia.bookings.datasource.PropertySearchRemoteDataSourceImpl.propertySearch.1
            @Override // zs3.InterfaceC88525o
            public final Optional<PropertySearchQuery.PropertySearch> apply(C46469e<PropertySearchQuery.Data> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                PropertySearchQuery.Data data = (PropertySearchQuery.Data) it.data;
                return Optional.ofNullable(data != null ? data.getPropertySearch() : null);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
