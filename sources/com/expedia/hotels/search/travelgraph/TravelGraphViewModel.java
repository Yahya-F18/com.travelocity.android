package com.expedia.hotels.search.travelgraph;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.data.travelgraph.TravelGraphUserHistoryResponse;
import com.expedia.bookings.services.travelgraph.TravelGraphLOBFilters;
import com.expedia.bookings.services.travelgraph.TravelGraphServices;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.AbstractC78335e;
import ws3.InterfaceC80856x;

/* compiled from: TravelGraphViewModel.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0012\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/hotels/search/travelgraph/TravelGraphViewModel;", "", "Lcom/expedia/bookings/services/travelgraph/TravelGraphServices;", "travelGraphServices", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "<init>", "(Lcom/expedia/bookings/services/travelgraph/TravelGraphServices;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;)V", "Lvt3/e;", "Lcom/expedia/bookings/data/travelgraph/TravelGraphUserHistoryResponse;", "searchHistoryResultSubject", "Lws3/x;", "createTravelGraphResponseObserver", "(Lvt3/e;)Lws3/x;", "", "Lcom/expedia/bookings/services/travelgraph/TravelGraphLOBFilters;", "lobFilters", "", "fetchUserHistory", "(Ljava/util/List;Lvt3/e;)V", "Lcom/expedia/bookings/services/travelgraph/TravelGraphServices;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TravelGraphViewModel {
    public static final int $stable = 8;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final TravelGraphServices travelGraphServices;

    public TravelGraphViewModel(@NotNull TravelGraphServices travelGraphServices, @NotNull PointOfSaleSource pointOfSaleSource) {
        Intrinsics.checkNotNullParameter(travelGraphServices, "travelGraphServices");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        this.travelGraphServices = travelGraphServices;
        this.pointOfSaleSource = pointOfSaleSource;
    }

    private final InterfaceC80856x<TravelGraphUserHistoryResponse> createTravelGraphResponseObserver(final AbstractC78335e<TravelGraphUserHistoryResponse> searchHistoryResultSubject) {
        return new AbstractC35179c<TravelGraphUserHistoryResponse>() { // from class: com.expedia.hotels.search.travelgraph.TravelGraphViewModel.createTravelGraphResponseObserver.1
            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(TravelGraphUserHistoryResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                searchHistoryResultSubject.onNext(response);
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }
        };
    }

    public final void fetchUserHistory(@NotNull List<? extends TravelGraphLOBFilters> lobFilters, @NotNull AbstractC78335e<TravelGraphUserHistoryResponse> searchHistoryResultSubject) {
        Intrinsics.checkNotNullParameter(lobFilters, "lobFilters");
        Intrinsics.checkNotNullParameter(searchHistoryResultSubject, "searchHistoryResultSubject");
        TravelGraphServices travelGraphServices = this.travelGraphServices;
        String strValueOf = String.valueOf(this.pointOfSaleSource.getPointOfSale().getSiteId());
        String localeIdentifier = this.pointOfSaleSource.getPointOfSale().getLocaleIdentifier();
        Intrinsics.checkNotNullExpressionValue(localeIdentifier, "getLocaleIdentifier(...)");
        travelGraphServices.fetchUserHistory(strValueOf, localeIdentifier, lobFilters, createTravelGraphResponseObserver(searchHistoryResultSubject));
    }
}
