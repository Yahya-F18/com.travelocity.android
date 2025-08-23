package com.expedia.bookings.services.tripplanning;

import com.expedia.bookings.apollographql.DestinationTravelGuideQuery;
import com.expedia.bookings.services.Rx3ApolloSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import la.C43325c;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import zs3.InterfaceC88525o;

/* compiled from: TravelGuideService.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/services/tripplanning/TravelGuideServiceImpl;", "Lcom/expedia/bookings/services/tripplanning/TravelGuideService;", "Lla/c;", "apolloClient", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "rx3ApolloSource", "<init>", "(Lla/c;Lcom/expedia/bookings/services/Rx3ApolloSource;)V", "Lcom/expedia/bookings/apollographql/DestinationTravelGuideQuery;", "query", "Lws3/q;", "", "travelGuideUrl", "(Lcom/expedia/bookings/apollographql/DestinationTravelGuideQuery;)Lws3/q;", "Lla/c;", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TravelGuideServiceImpl implements TravelGuideService {

    @NotNull
    private final C43325c apolloClient;

    @NotNull
    private final Rx3ApolloSource rx3ApolloSource;

    public TravelGuideServiceImpl(@NotNull C43325c apolloClient, @NotNull Rx3ApolloSource rx3ApolloSource) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(rx3ApolloSource, "rx3ApolloSource");
        this.apolloClient = apolloClient;
        this.rx3ApolloSource = rx3ApolloSource;
    }

    @Override // com.expedia.bookings.services.tripplanning.TravelGuideService
    @NotNull
    public AbstractC80849q<String> travelGuideUrl(@NotNull DestinationTravelGuideQuery query) {
        Intrinsics.checkNotNullParameter(query, "query");
        AbstractC80849q<String> map = this.rx3ApolloSource.from(this.apolloClient.m136657x(query)).map(new InterfaceC88525o() { // from class: com.expedia.bookings.services.tripplanning.TravelGuideServiceImpl.travelGuideUrl.1
            @Override // zs3.InterfaceC88525o
            public final String apply(C46469e<DestinationTravelGuideQuery.Data> it) {
                DestinationTravelGuideQuery.DestinationInsights destinationInsights;
                DestinationTravelGuideQuery.TravelGuide travelGuide;
                String url;
                Intrinsics.checkNotNullParameter(it, "it");
                DestinationTravelGuideQuery.Data data = (DestinationTravelGuideQuery.Data) it.data;
                return (data == null || (destinationInsights = data.getDestinationInsights()) == null || (travelGuide = destinationInsights.getTravelGuide()) == null || (url = travelGuide.getUrl()) == null) ? "" : url;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
