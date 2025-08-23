package com.expedia.packages.network.cars;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphqlClient;
import com.expedia.cars.analytics.CarsTracking;
import com.expedia.cars.common.ReqResponseLoggingManager;
import com.expedia.cars.data.feedback.CarFeedBackRequest;
import com.expedia.cars.data.feedback.CarFeedBackResponse;
import com.expedia.cars.domain.CarSearchResultsQueryUseCase;
import com.expedia.cars.network.carapi.Failure;
import com.expedia.cars.network.carapi.Result;
import com.expedia.cars.network.search.CarPagingSource;
import com.expedia.cars.network.search.CarSearchResultsPagingDataSource;
import com.expedia.cars.network.search.CarsSearchRepository;
import com.expedia.cars.utils.Navigation;
import com.expedia.cars.utils.ReqResponseLog;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ProductShoppingCriteriaInput;
import md0.SponsoredContentContextInput;
import org.jetbrains.annotations.NotNull;
import p579rl.CarsSearchResultsQuery;
import uz2.AbstractC76863d;
import x20.BrandResultsListingCarsAdQuery;

/* compiled from: PackagesCarsSearchRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\"\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\n0\b\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0019\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00170\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b \u0010!J&\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020#H\u0096@¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010+R0\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010,R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010-¨\u0006."}, m122960d2 = {"Lcom/expedia/packages/network/cars/PackagesCarsSearchRepositoryImpl;", "Lcom/expedia/cars/network/search/CarsSearchRepository;", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "apolloClient", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/cars/analytics/CarsTracking;", "carTracking", "", "Lcom/expedia/analytics/tracking/uisPrime/Component;", "", "", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "Lcom/expedia/cars/common/ReqResponseLoggingManager;", "reqResponseLoggingManager", "<init>", "(Lcom/expedia/bookings/services/graphql/GraphqlClient;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/cars/analytics/CarsTracking;Ljava/util/Map;Lcom/expedia/cars/common/ReqResponseLoggingManager;)V", "Lmd0/sl3;", "sponsoredContentContext", "Lmd0/ty2;", "productShoppingCriteriaInput", "Law3/i;", "Luz2/d;", "Lx20/b$c;", "carBRLData", "(Lmd0/sl3;Lmd0/ty2;)Law3/i;", "Lcom/expedia/cars/domain/CarSearchResultsQueryUseCase$Parameters;", Navigation.CAR_SEARCH_PARAMS, "Lcom/expedia/cars/network/search/CarPagingSource;", "Lrl/g$j;", "Lrl/g$q;", "carSearchResultsData", "(Lcom/expedia/cars/domain/CarSearchResultsQueryUseCase$Parameters;)Lcom/expedia/cars/network/search/CarPagingSource;", "url", "Lcom/expedia/cars/data/feedback/CarFeedBackRequest;", ReqResponseLog.KEY_REQUEST, "Lcom/expedia/cars/network/carapi/Result;", "Lcom/expedia/cars/data/feedback/CarFeedBackResponse;", "sendFeedBack", "(Ljava/lang/String;Lcom/expedia/cars/data/feedback/CarFeedBackRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lcom/expedia/cars/analytics/CarsTracking;", "Ljava/util/Map;", "Lcom/expedia/cars/common/ReqResponseLoggingManager;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesCarsSearchRepositoryImpl implements CarsSearchRepository {
    public static final int $stable = 8;

    @NotNull
    private final GraphqlClient apolloClient;

    @NotNull
    private final CarsTracking carTracking;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    @NotNull
    private final Map<Component, Map<String, Object>> extensions;

    @NotNull
    private final ReqResponseLoggingManager reqResponseLoggingManager;

    public PackagesCarsSearchRepositoryImpl(@NotNull GraphqlClient apolloClient, @NotNull BexApiContextInputProvider contextInputProvider, @NotNull CarsTracking carTracking, @NotNull Map<Component, Map<String, Object>> extensions, @NotNull ReqResponseLoggingManager reqResponseLoggingManager) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(carTracking, "carTracking");
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        Intrinsics.checkNotNullParameter(reqResponseLoggingManager, "reqResponseLoggingManager");
        this.apolloClient = apolloClient;
        this.contextInputProvider = contextInputProvider;
        this.carTracking = carTracking;
        this.extensions = extensions;
        this.reqResponseLoggingManager = reqResponseLoggingManager;
    }

    @Override // com.expedia.cars.network.search.CarsSearchRepository
    @NotNull
    public InterfaceC5604i<AbstractC76863d<BrandResultsListingCarsAdQuery.Data>> carBRLData(@NotNull SponsoredContentContextInput sponsoredContentContext, ProductShoppingCriteriaInput productShoppingCriteriaInput) {
        Intrinsics.checkNotNullParameter(sponsoredContentContext, "sponsoredContentContext");
        return C5608k.m25650A();
    }

    @Override // com.expedia.cars.network.search.CarsSearchRepository
    @NotNull
    public CarPagingSource<CarsSearchResultsQuery.CarSearchListing, CarsSearchResultsQuery.Data> carSearchResultsData(@NotNull CarSearchResultsQueryUseCase.Parameters params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new CarSearchResultsPagingDataSource(new CarsSearchResultsQuery(this.contextInputProvider.getContextInput(), params.getPrimaryCarCriteriaInput(), params.getShoppingSearchCriteriaInput(), AbstractC46506w0.INSTANCE.m146519c(params.getShoppingContext()), null, 16, null), this.apolloClient, this.carTracking, this.extensions, this.reqResponseLoggingManager);
    }

    @Override // com.expedia.cars.network.search.CarsSearchRepository
    public Object sendFeedBack(@NotNull String str, @NotNull CarFeedBackRequest carFeedBackRequest, @NotNull Continuation<? super Result<CarFeedBackResponse>> continuation) {
        return new Failure(new Throwable("Won't implement"));
    }
}
