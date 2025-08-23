package com.expedia.cars.network.search;

import aw3.InterfaceC5604i;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphqlClient;
import com.expedia.cars.analytics.CarsTracking;
import com.expedia.cars.common.ReqResponseLoggingManager;
import com.expedia.cars.domain.CarSearchResultsQueryUseCase;
import com.expedia.cars.network.carapi.service.CarApiService;
import com.expedia.cars.utils.Navigation;
import com.expedia.cars.utils.ReqResponseLog;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ProductShoppingCriteriaInput;
import md0.SponsoredContentContextInput;
import org.jetbrains.annotations.NotNull;
import p579rl.CarsSearchResultsQuery;
import uz2.AbstractC76863d;
import x20.BrandResultsListingCarsAdQuery;

/* compiled from: CarsSearchRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001Bi\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\r\u001a\u00020\f\u0012$\b\u0001\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u00100\u000e\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u001f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001d0\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001f\u0010 J#\u0010&\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b&\u0010'J&\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+2\u0006\u0010(\u001a\u00020\u00112\u0006\u0010*\u001a\u00020)H\u0096@¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00100R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00101R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00102R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00103R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00104R0\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u00100\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00105R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00106¨\u00067"}, m122960d2 = {"Lcom/expedia/cars/network/search/CarsSearchRepositoryImpl;", "Lcom/expedia/cars/network/search/CarsSearchRepository;", "Lcom/expedia/cars/network/search/CarBRLNetworkDataSource;", "carBRLNetworkDataSource", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "apolloClient", "Lcom/expedia/cars/network/carapi/service/CarApiService;", "service", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/cars/analytics/CarsTracking;", "carResultTracking", "", "Lcom/expedia/analytics/tracking/uisPrime/Component;", "", "", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "Lcom/expedia/cars/common/ReqResponseLoggingManager;", "reqResponseLoggingManager", "<init>", "(Lcom/expedia/cars/network/search/CarBRLNetworkDataSource;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/bookings/services/graphql/GraphqlClient;Lcom/expedia/cars/network/carapi/service/CarApiService;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/cars/analytics/CarsTracking;Ljava/util/Map;Lcom/expedia/cars/common/ReqResponseLoggingManager;)V", "Lmd0/sl3;", "sponsoredContentContext", "Lmd0/ty2;", "productShoppingCriteriaInput", "Law3/i;", "Luz2/d;", "Lx20/b$c;", "carBRLData", "(Lmd0/sl3;Lmd0/ty2;)Law3/i;", "Lcom/expedia/cars/domain/CarSearchResultsQueryUseCase$Parameters;", Navigation.CAR_SEARCH_PARAMS, "Lcom/expedia/cars/network/search/CarPagingSource;", "Lrl/g$j;", "Lrl/g$q;", "carSearchResultsData", "(Lcom/expedia/cars/domain/CarSearchResultsQueryUseCase$Parameters;)Lcom/expedia/cars/network/search/CarPagingSource;", "url", "Lcom/expedia/cars/data/feedback/CarFeedBackRequest;", ReqResponseLog.KEY_REQUEST, "Lcom/expedia/cars/network/carapi/Result;", "Lcom/expedia/cars/data/feedback/CarFeedBackResponse;", "sendFeedBack", "(Ljava/lang/String;Lcom/expedia/cars/data/feedback/CarFeedBackRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/cars/network/search/CarBRLNetworkDataSource;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "Lcom/expedia/cars/network/carapi/service/CarApiService;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/cars/analytics/CarsTracking;", "Ljava/util/Map;", "Lcom/expedia/cars/common/ReqResponseLoggingManager;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarsSearchRepositoryImpl implements CarsSearchRepository {
    public static final int $stable = 8;

    @NotNull
    private final GraphqlClient apolloClient;

    @NotNull
    private final CarBRLNetworkDataSource carBRLNetworkDataSource;

    @NotNull
    private final CarsTracking carResultTracking;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    @NotNull
    private final Map<Component, Map<String, Object>> extensions;

    @NotNull
    private final ReqResponseLoggingManager reqResponseLoggingManager;

    @NotNull
    private final CarApiService service;

    @NotNull
    private final StringSource stringSource;

    /* compiled from: CarsSearchRepositoryImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.cars.network.search.CarsSearchRepositoryImpl", m123675f = "CarsSearchRepositoryImpl.kt", m123676l = {73}, m123677m = "sendFeedBack")
    /* renamed from: com.expedia.cars.network.search.CarsSearchRepositoryImpl$sendFeedBack$1 */
    public static final class C138541 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C138541(Continuation<? super C138541> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CarsSearchRepositoryImpl.this.sendFeedBack(null, null, this);
        }
    }

    public CarsSearchRepositoryImpl(@NotNull CarBRLNetworkDataSource carBRLNetworkDataSource, @NotNull BexApiContextInputProvider contextInputProvider, @NotNull GraphqlClient apolloClient, @NotNull CarApiService service, @NotNull StringSource stringSource, @NotNull CarsTracking carResultTracking, @NotNull Map<Component, Map<String, Object>> extensions, @NotNull ReqResponseLoggingManager reqResponseLoggingManager) {
        Intrinsics.checkNotNullParameter(carBRLNetworkDataSource, "carBRLNetworkDataSource");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(carResultTracking, "carResultTracking");
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        Intrinsics.checkNotNullParameter(reqResponseLoggingManager, "reqResponseLoggingManager");
        this.carBRLNetworkDataSource = carBRLNetworkDataSource;
        this.contextInputProvider = contextInputProvider;
        this.apolloClient = apolloClient;
        this.service = service;
        this.stringSource = stringSource;
        this.carResultTracking = carResultTracking;
        this.extensions = extensions;
        this.reqResponseLoggingManager = reqResponseLoggingManager;
    }

    @Override // com.expedia.cars.network.search.CarsSearchRepository
    @NotNull
    public InterfaceC5604i<AbstractC76863d<BrandResultsListingCarsAdQuery.Data>> carBRLData(@NotNull SponsoredContentContextInput sponsoredContentContext, ProductShoppingCriteriaInput productShoppingCriteriaInput) {
        Intrinsics.checkNotNullParameter(sponsoredContentContext, "sponsoredContentContext");
        return this.carBRLNetworkDataSource.search(new BrandResultsListingCarsAdQuery(this.contextInputProvider.getContextInput(), sponsoredContentContext, AbstractC46506w0.INSTANCE.m146519c(productShoppingCriteriaInput)));
    }

    @Override // com.expedia.cars.network.search.CarsSearchRepository
    @NotNull
    public CarPagingSource<CarsSearchResultsQuery.CarSearchListing, CarsSearchResultsQuery.Data> carSearchResultsData(@NotNull CarSearchResultsQueryUseCase.Parameters params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new CarSearchResultsPagingDataSource(new CarsSearchResultsQuery(this.contextInputProvider.getContextInput(), params.getPrimaryCarCriteriaInput(), params.getShoppingSearchCriteriaInput(), null, null, 24, null), this.apolloClient, this.carResultTracking, this.extensions, this.reqResponseLoggingManager);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.cars.network.search.CarsSearchRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object sendFeedBack(@org.jetbrains.annotations.NotNull java.lang.String r5, @org.jetbrains.annotations.NotNull com.expedia.cars.data.feedback.CarFeedBackRequest r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.expedia.cars.network.carapi.Result<com.expedia.cars.data.feedback.CarFeedBackResponse>> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.expedia.cars.network.search.CarsSearchRepositoryImpl.C138541
            if (r0 == 0) goto L13
            r0 = r7
            com.expedia.cars.network.search.CarsSearchRepositoryImpl$sendFeedBack$1 r0 = (com.expedia.cars.network.search.CarsSearchRepositoryImpl.C138541) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.cars.network.search.CarsSearchRepositoryImpl$sendFeedBack$1 r0 = new com.expedia.cars.network.search.CarsSearchRepositoryImpl$sendFeedBack$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.L$0
            com.expedia.cars.network.search.CarsSearchRepositoryImpl r4 = (com.expedia.cars.network.search.CarsSearchRepositoryImpl) r4
            kotlin.ResultKt.m122984b(r7)     // Catch: java.lang.Exception -> L88
            goto L45
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.m122984b(r7)
            com.expedia.cars.network.carapi.service.CarApiService r7 = r4.service     // Catch: java.lang.Exception -> L88
            r0.L$0 = r4     // Catch: java.lang.Exception -> L88
            r0.label = r3     // Catch: java.lang.Exception -> L88
            java.lang.Object r7 = r7.sendFeedBack(r5, r6, r0)     // Catch: java.lang.Exception -> L88
            if (r7 != r1) goto L45
            return r1
        L45:
            retrofit2.Response r7 = (retrofit2.Response) r7     // Catch: java.lang.Exception -> L88
            boolean r5 = r7.isSuccessful()     // Catch: java.lang.Exception -> L88
            if (r5 == 0) goto L60
            java.lang.Object r5 = r7.body()     // Catch: java.lang.Exception -> L88
            if (r5 == 0) goto L60
            com.expedia.cars.network.carapi.Success r4 = new com.expedia.cars.network.carapi.Success     // Catch: java.lang.Exception -> L88
            java.lang.Object r5 = r7.body()     // Catch: java.lang.Exception -> L88
            kotlin.jvm.internal.Intrinsics.m123812g(r5)     // Catch: java.lang.Exception -> L88
            r4.<init>(r5)     // Catch: java.lang.Exception -> L88
            return r4
        L60:
            boolean r5 = r7.isSuccessful()     // Catch: java.lang.Exception -> L88
            if (r5 != 0) goto L75
            com.expedia.cars.network.carapi.Failure r4 = new com.expedia.cars.network.carapi.Failure     // Catch: java.lang.Exception -> L88
            java.lang.Throwable r5 = new java.lang.Throwable     // Catch: java.lang.Exception -> L88
            java.lang.String r6 = r7.message()     // Catch: java.lang.Exception -> L88
            r5.<init>(r6)     // Catch: java.lang.Exception -> L88
            r4.<init>(r5)     // Catch: java.lang.Exception -> L88
            return r4
        L75:
            com.expedia.cars.network.carapi.Failure r5 = new com.expedia.cars.network.carapi.Failure     // Catch: java.lang.Exception -> L88
            java.lang.Throwable r6 = new java.lang.Throwable     // Catch: java.lang.Exception -> L88
            com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource r4 = r4.stringSource     // Catch: java.lang.Exception -> L88
            int r7 = com.expedia.cars.C13193R.string.some_thing_went_wrong     // Catch: java.lang.Exception -> L88
            java.lang.String r4 = r4.fetch(r7)     // Catch: java.lang.Exception -> L88
            r6.<init>(r4)     // Catch: java.lang.Exception -> L88
            r5.<init>(r6)     // Catch: java.lang.Exception -> L88
            return r5
        L88:
            r4 = move-exception
            com.expedia.cars.network.carapi.Failure r5 = new com.expedia.cars.network.carapi.Failure
            java.lang.Throwable r6 = new java.lang.Throwable
            java.lang.String r4 = r4.getMessage()
            r6.<init>(r4)
            r5.<init>(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.network.search.CarsSearchRepositoryImpl.sendFeedBack(java.lang.String, com.expedia.cars.data.feedback.CarFeedBackRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
