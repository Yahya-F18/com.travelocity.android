package com.expedia.flights.search;

import com.expedia.bookings.services.Rx3ApolloSource;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.utils.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import la.C43323a;
import la.C43325c;
import ma.AbstractC46506w0;
import ma.C46469e;
import md0.FlightsDetailCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p573rf.FlightsDetailsJourneySearchCriteriaQuery;
import sa.C68114o;
import sa.EnumC68109j;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import zs3.InterfaceC88525o;

/* compiled from: FlightsJourneyContinuationIdGraphqlRepo.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001cR\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001cR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/flights/search/FlightsJourneyContinuationIdGraphqlRepo;", "Lcom/expedia/flights/search/IFlightsJourneyContinuationIdGraphqlRepo;", "Lla/c;", "apolloClient", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "rx3ApolloSource", "Lws3/y;", "observeOn", "subscribeOn", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "<init>", "(Lla/c;Lcom/expedia/bookings/services/Rx3ApolloSource;Lws3/y;Lws3/y;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "Lma/w0;", "Lmd0/x21;", "flightsDetailCriteriaInput", "Lrf/e;", "androidFlightsRateDetailSearchContextFlightsDetailQuery", "(Lma/w0;)Lrf/e;", "", "journeyContinuationId", "Lws3/q;", "", "Lrf/e$e;", "getFlightsSelectedJourneyDetails", "(Ljava/lang/String;)Lws3/q;", "Lla/c;", "Lcom/expedia/bookings/services/Rx3ApolloSource;", "Lws3/y;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsJourneyContinuationIdGraphqlRepo implements IFlightsJourneyContinuationIdGraphqlRepo {
    public static final int $stable = 8;

    @NotNull
    private final C43325c apolloClient;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    @NotNull
    private final AbstractC80857y observeOn;

    @NotNull
    private final Rx3ApolloSource rx3ApolloSource;

    @NotNull
    private final AbstractC80857y subscribeOn;

    public FlightsJourneyContinuationIdGraphqlRepo(@NotNull C43325c apolloClient, @NotNull Rx3ApolloSource rx3ApolloSource, @NotNull AbstractC80857y observeOn, @NotNull AbstractC80857y subscribeOn, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(rx3ApolloSource, "rx3ApolloSource");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        this.apolloClient = apolloClient;
        this.rx3ApolloSource = rx3ApolloSource;
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
        this.contextInputProvider = contextInputProvider;
    }

    private final FlightsDetailsJourneySearchCriteriaQuery androidFlightsRateDetailSearchContextFlightsDetailQuery(AbstractC46506w0<FlightsDetailCriteriaInput> flightsDetailCriteriaInput) {
        return new FlightsDetailsJourneySearchCriteriaQuery(this.contextInputProvider.getContextInput(), null, flightsDetailCriteriaInput, null, null, 26, null);
    }

    @Override // com.expedia.flights.search.IFlightsJourneyContinuationIdGraphqlRepo
    @NotNull
    public AbstractC80849q<List<FlightsDetailsJourneySearchCriteriaQuery.FlightsSelectedJourneyDetail>> getFlightsSelectedJourneyDetails(@NotNull String journeyContinuationId) {
        Intrinsics.checkNotNullParameter(journeyContinuationId, "journeyContinuationId");
        C43323a c43323a = (C43323a) C68114o.m213793f(this.apolloClient.m136657x(androidFlightsRateDetailSearchContextFlightsDetailQuery(AbstractC46506w0.INSTANCE.m146519c(new FlightsDetailCriteriaInput(null, null, null, null, null, journeyContinuationId, null, null, null, null, 991, null)))), EnumC68109j.f272421g);
        c43323a.m136635d(Constants.SERVICE_HEADER_NAME, "flights");
        AbstractC80849q<List<FlightsDetailsJourneySearchCriteriaQuery.FlightsSelectedJourneyDetail>> map = this.rx3ApolloSource.from(c43323a).observeOn(this.observeOn).subscribeOn(this.subscribeOn).map(new InterfaceC88525o() { // from class: com.expedia.flights.search.FlightsJourneyContinuationIdGraphqlRepo.getFlightsSelectedJourneyDetails.1
            @Override // zs3.InterfaceC88525o
            public final List<FlightsDetailsJourneySearchCriteriaQuery.FlightsSelectedJourneyDetail> apply(C46469e<FlightsDetailsJourneySearchCriteriaQuery.Data> it) {
                FlightsDetailsJourneySearchCriteriaQuery.FlightsRateDetail flightsRateDetail;
                List<FlightsDetailsJourneySearchCriteriaQuery.FlightsSelectedJourneyDetail> listM204443a;
                Intrinsics.checkNotNullParameter(it, "it");
                FlightsDetailsJourneySearchCriteriaQuery.Data data = (FlightsDetailsJourneySearchCriteriaQuery.Data) it.data;
                return (data == null || (flightsRateDetail = data.getFlightsRateDetail()) == null || (listM204443a = flightsRateDetail.m204443a()) == null) ? C41063f.m123527n() : listM204443a;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
