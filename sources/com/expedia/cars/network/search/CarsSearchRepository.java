package com.expedia.cars.network.search;

import aw3.InterfaceC5604i;
import com.expedia.cars.data.feedback.CarFeedBackRequest;
import com.expedia.cars.data.feedback.CarFeedBackResponse;
import com.expedia.cars.domain.CarSearchResultsQueryUseCase;
import com.expedia.cars.network.carapi.Result;
import com.expedia.cars.utils.Navigation;
import com.expedia.cars.utils.ReqResponseLog;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import md0.ProductShoppingCriteriaInput;
import md0.SponsoredContentContextInput;
import org.jetbrains.annotations.NotNull;
import p579rl.CarsSearchResultsQuery;
import uz2.AbstractC76863d;
import x20.BrandResultsListingCarsAdQuery;

/* compiled from: CarsSearchRepository.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J/\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\t\u0010\nJ#\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u0010\u0010\u0011J&\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H¦@¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/cars/network/search/CarsSearchRepository;", "", "Lmd0/sl3;", "sponsoredContentContext", "Lmd0/ty2;", "productShoppingCriteriaInput", "Law3/i;", "Luz2/d;", "Lx20/b$c;", "carBRLData", "(Lmd0/sl3;Lmd0/ty2;)Law3/i;", "Lcom/expedia/cars/domain/CarSearchResultsQueryUseCase$Parameters;", Navigation.CAR_SEARCH_PARAMS, "Lcom/expedia/cars/network/search/CarPagingSource;", "Lrl/g$j;", "Lrl/g$q;", "carSearchResultsData", "(Lcom/expedia/cars/domain/CarSearchResultsQueryUseCase$Parameters;)Lcom/expedia/cars/network/search/CarPagingSource;", "", "url", "Lcom/expedia/cars/data/feedback/CarFeedBackRequest;", ReqResponseLog.KEY_REQUEST, "Lcom/expedia/cars/network/carapi/Result;", "Lcom/expedia/cars/data/feedback/CarFeedBackResponse;", "sendFeedBack", "(Ljava/lang/String;Lcom/expedia/cars/data/feedback/CarFeedBackRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CarsSearchRepository {
    @NotNull
    InterfaceC5604i<AbstractC76863d<BrandResultsListingCarsAdQuery.Data>> carBRLData(@NotNull SponsoredContentContextInput sponsoredContentContext, ProductShoppingCriteriaInput productShoppingCriteriaInput);

    @NotNull
    CarPagingSource<CarsSearchResultsQuery.CarSearchListing, CarsSearchResultsQuery.Data> carSearchResultsData(@NotNull CarSearchResultsQueryUseCase.Parameters params);

    Object sendFeedBack(@NotNull String str, @NotNull CarFeedBackRequest carFeedBackRequest, @NotNull Continuation<? super Result<CarFeedBackResponse>> continuation);
}
