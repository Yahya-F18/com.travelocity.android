package com.expedia.legacy.results.flexSearch;

import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.services.flights.graphql.FlexSearchServicesSource;
import com.expedia.cars.utils.Navigation;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.legacy.data.FlexOWSearchData;
import com.expedia.legacy.data.FlexStatus;
import com.expedia.legacy.network.extensions.FlightsGraphQLExtensions;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import p573rf.AndroidFlightsFlexOWFlightsSearchQuery;
import vt3.C78332b;

/* compiled from: FlexSearchServiceManager.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\r\u001a\u00020\f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/legacy/results/flexSearch/FlexSearchServiceManager;", "", "Lcom/expedia/bookings/services/flights/graphql/FlexSearchServicesSource;", "flexSearchServices", "<init>", "(Lcom/expedia/bookings/services/flights/graphql/FlexSearchServicesSource;)V", "Lma/e;", "Lrf/a$c;", ReqResponseLog.KEY_RESPONSE, "Lvt3/b;", "Lcom/expedia/legacy/data/FlexOWSearchData;", "successHandler", "", "doOnNext", "(Lma/e;Lvt3/b;)V", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", Navigation.CAR_SEARCH_PARAMS, "doFlexSearch", "(Lcom/expedia/bookings/data/flights/FlightSearchParams;Lvt3/b;)V", "terminateFlexSearch", "()V", "Lcom/expedia/bookings/services/flights/graphql/FlexSearchServicesSource;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlexSearchServiceManager {
    public static final int $stable = 8;

    @NotNull
    private final FlexSearchServicesSource flexSearchServices;

    public FlexSearchServiceManager(@NotNull FlexSearchServicesSource flexSearchServices) {
        Intrinsics.checkNotNullParameter(flexSearchServices, "flexSearchServices");
        this.flexSearchServices = flexSearchServices;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doOnNext(C46469e<AndroidFlightsFlexOWFlightsSearchQuery.Data> response, C78332b<FlexOWSearchData> successHandler) {
        AndroidFlightsFlexOWFlightsSearchQuery.FlightsSearch fVarM204386a;
        AndroidFlightsFlexOWFlightsSearchQuery.Data cVar = (AndroidFlightsFlexOWFlightsSearchQuery.Data) response.data;
        AndroidFlightsFlexOWFlightsSearchQuery.FlexibleSearchResponse eVarM204393a = (cVar == null || (fVarM204386a = cVar.getFlightsSearch()) == null) ? null : fVarM204386a.getFlexibleSearchResponse();
        if (eVarM204393a != null) {
            successHandler.onNext(new FlexOWSearchData(FlightsGraphQLExtensions.INSTANCE.toFlexibleSearchResponse(eVarM204393a), FlexStatus.SUCCESS));
        }
    }

    public final void doFlexSearch(@NotNull FlightSearchParams params, @NotNull final C78332b<FlexOWSearchData> successHandler) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(successHandler, "successHandler");
        this.flexSearchServices.flexOWSearch(params, new AbstractC35179c<C46469e<AndroidFlightsFlexOWFlightsSearchQuery.Data>>() { // from class: com.expedia.legacy.results.flexSearch.FlexSearchServiceManager$doFlexSearch$flexObserver$1
            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(C46469e<AndroidFlightsFlexOWFlightsSearchQuery.Data> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                this.this$0.doOnNext(response, successHandler);
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }
        });
    }

    public final void terminateFlexSearch() {
        this.flexSearchServices.terminateFlexOWSearch();
    }
}
