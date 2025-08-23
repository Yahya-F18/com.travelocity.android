package com.expedia.cars.network.search;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.bookings.services.graphql.GraphqlClient;
import com.expedia.cars.analytics.CarsTracking;
import com.expedia.cars.analytics.PageLoad;
import com.expedia.cars.common.CollectionExtensionsKt;
import com.expedia.cars.common.ReqResponseLoggingManager;
import com.expedia.cars.data.ServerResponse;
import com.expedia.cars.utils.APIHeaders;
import com.expedia.cars.utils.Navigation;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.cars.utils.ShoppingSearchCriteria;
import com.expedia.packages.data.PackagesConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.MultiItemContextInput;
import md0.SelectedValueInput;
import md0.ShoppingContextInput;
import md0.ShoppingSearchCriteriaInput;
import md0.ak2;
import na.HttpHeader;
import org.jetbrains.annotations.NotNull;
import p401l7.PagingState;
import p579rl.CarsSearchResultsQuery;
import tl.CarAnalytics;
import tl.CarMessagingCard;
import tl.CarRecommendation;

/* compiled from: CarSearchResultsPagingDataSource.kt */
@Metadata(m122959d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BO\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\"\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f0\n\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0017\u001a\u00020\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010!\u001a\u0004\u0018\u00010\r2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b!\u0010\"J#\u0010%\u001a\u00020\u001b2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00020#H\u0016¢\u0006\u0004\b%\u0010&J*\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00020)2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001b0'H\u0096@¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010,R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010-R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010.R0\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010/R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00100R\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u00101R\u0018\u00102\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R$\u00105\u001a\u0004\u0018\u0001048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R \u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030<0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R&\u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030<0?8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR!\u0010I\u001a\b\u0012\u0004\u0012\u00020D0\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H¨\u0006J"}, m122960d2 = {"Lcom/expedia/cars/network/search/CarSearchResultsPagingDataSource;", "Lcom/expedia/cars/network/search/CarPagingSource;", "Lrl/g$j;", "Lrl/g$q;", "Lrl/g;", "query", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "apolloClient", "Lcom/expedia/cars/analytics/CarsTracking;", "carResultTracking", "", "Lcom/expedia/analytics/tracking/uisPrime/Component;", "", "", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "Lcom/expedia/cars/common/ReqResponseLoggingManager;", "reqResponseLoggingManager", "<init>", "(Lrl/g;Lcom/expedia/bookings/services/graphql/GraphqlClient;Lcom/expedia/cars/analytics/CarsTracking;Ljava/util/Map;Lcom/expedia/cars/common/ReqResponseLoggingManager;)V", "", "carSearchList", "", "trackRecommendationEvent", "(Ljava/util/List;)V", "trackPageLoad", "()V", "", Element.JSON_PROPERTY_KEY, "updateQueryParams", "(I)Lrl/g;", "Lmd0/ak2;", "packageType", "getPackageShortForm", "(Lmd0/ak2;)Ljava/lang/String;", "Ll7/o0;", "state", "getRefreshKey", "(Ll7/o0;)Ljava/lang/Integer;", "Ll7/n0$a;", Navigation.CAR_SEARCH_PARAMS, "Ll7/n0$b;", "load", "(Ll7/n0$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lrl/g;", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "Lcom/expedia/cars/analytics/CarsTracking;", "Ljava/util/Map;", "Lcom/expedia/cars/common/ReqResponseLoggingManager;", "Lmd0/ak2;", "searchId", "Ljava/lang/String;", "Ltl/j;", "loadMoreAnalytics", "Ltl/j;", "getLoadMoreAnalytics", "()Ltl/j;", "setLoadMoreAnalytics", "(Ltl/j;)V", "Law3/e0;", "Lcom/expedia/cars/data/ServerResponse;", "_response", "Law3/e0;", "Law3/i;", ReqResponseLog.KEY_RESPONSE, "Law3/i;", "getResponse", "()Law3/i;", "Lna/f;", "requestHeaders$delegate", "Lkotlin/Lazy;", "getRequestHeaders", "()Ljava/util/List;", "requestHeaders", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CarSearchResultsPagingDataSource extends CarPagingSource<CarsSearchResultsQuery.CarSearchListing, CarsSearchResultsQuery.Data> {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<ServerResponse<CarsSearchResultsQuery.Data>> _response;

    @NotNull
    private final GraphqlClient apolloClient;

    @NotNull
    private final CarsTracking carResultTracking;

    @NotNull
    private final Map<Component, Map<String, Object>> extensions;
    private CarAnalytics loadMoreAnalytics;
    private ak2 packageType;

    @NotNull
    private final CarsSearchResultsQuery query;

    @NotNull
    private final ReqResponseLoggingManager reqResponseLoggingManager;

    /* renamed from: requestHeaders$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy requestHeaders;

    @NotNull
    private final InterfaceC5604i<ServerResponse<CarsSearchResultsQuery.Data>> response;
    private String searchId;

    /* compiled from: CarSearchResultsPagingDataSource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ak2.values().length];
            try {
                iArr[ak2.f187882k.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ak2.f187878g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ak2.f187880i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: CarSearchResultsPagingDataSource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.cars.network.search.CarSearchResultsPagingDataSource", m123675f = "CarSearchResultsPagingDataSource.kt", m123676l = {94}, m123677m = "load")
    /* renamed from: com.expedia.cars.network.search.CarSearchResultsPagingDataSource$load$1 */
    public static final class C138531 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C138531(Continuation<? super C138531> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CarSearchResultsPagingDataSource.this.load(null, this);
        }
    }

    public CarSearchResultsPagingDataSource(@NotNull CarsSearchResultsQuery query, @NotNull GraphqlClient apolloClient, @NotNull CarsTracking carResultTracking, @NotNull Map<Component, Map<String, Object>> extensions, @NotNull ReqResponseLoggingManager reqResponseLoggingManager) {
        AbstractC46506w0<MultiItemContextInput> abstractC46506w0M148775a;
        MultiItemContextInput multiItemContextInputM146515a;
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(carResultTracking, "carResultTracking");
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        Intrinsics.checkNotNullParameter(reqResponseLoggingManager, "reqResponseLoggingManager");
        this.query = query;
        this.apolloClient = apolloClient;
        this.carResultTracking = carResultTracking;
        this.extensions = extensions;
        this.reqResponseLoggingManager = reqResponseLoggingManager;
        ShoppingContextInput shoppingContextInputM146515a = query.m205756g().m146515a();
        this.packageType = (shoppingContextInputM146515a == null || (abstractC46506w0M148775a = shoppingContextInputM146515a.m148775a()) == null || (multiItemContextInputM146515a = abstractC46506w0M148775a.m146515a()) == null) ? null : multiItemContextInputM146515a.getPackageType();
        InterfaceC5597e0<ServerResponse<CarsSearchResultsQuery.Data>> interfaceC5597e0M25784a = C5629u0.m25784a(new ServerResponse(new CarsSearchResultsQuery.Data(new CarsSearchResultsQuery.CarSearchOrRecommendations(C41063f.m123527n(), null, null)), null, null, 4, null));
        this._response = interfaceC5597e0M25784a;
        this.response = interfaceC5597e0M25784a;
        this.requestHeaders = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.cars.network.search.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CarSearchResultsPagingDataSource.requestHeaders_delegate$lambda$1(this.f51119d);
            }
        });
    }

    private final String getPackageShortForm(ak2 packageType) {
        int i14 = packageType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[packageType.ordinal()];
        if (i14 == 1) {
            return PackagesConstants.UDP_PAGE_ID;
        }
        if (i14 == 2) {
            return "FC";
        }
        if (i14 != 3) {
            return null;
        }
        return "FHC";
    }

    private final List<HttpHeader> getRequestHeaders() {
        return (List) this.requestHeaders.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List requestHeaders_delegate$lambda$1(CarSearchResultsPagingDataSource carSearchResultsPagingDataSource) {
        String packageShortForm = carSearchResultsPagingDataSource.getPackageShortForm(carSearchResultsPagingDataSource.packageType);
        if (packageShortForm != null) {
            String str = String.format(APIHeaders.VALUE_X_PAGE_ID_HEADER_PACKAGE_TEMPLATE, Arrays.copyOf(new Object[]{packageShortForm}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            List listM123518e = C41062e.m123518e(new HttpHeader("x-page-id", str));
            if (listM123518e != null) {
                return listM123518e;
            }
        }
        return C41062e.m123518e(new HttpHeader("x-page-id", APIHeaders.VALUE_X_PAGE_ID_HEADER));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackPageLoad() {
        this.carResultTracking.trackImpression(new CarAnalytics("", PageLoad.LINK_NAME, "App.Car-Search.native"));
    }

    private final void trackRecommendationEvent(List<CarsSearchResultsQuery.CarSearchListing> carSearchList) {
        List<CarMessagingCard.CarRecommendation> listM230047b;
        ArrayList arrayList;
        CarRecommendation carRecommendation;
        List<CarRecommendation.Analytic> listM230477a;
        List<CarsSearchResultsQuery.CarSearchListing> list = carSearchList;
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            CarMessagingCard carMessagingCard = ((CarsSearchResultsQuery.CarSearchListing) it.next()).getCarMessagingCard();
            ArrayList arrayList3 = null;
            if (carMessagingCard != null && (listM230047b = carMessagingCard.m230047b()) != null) {
                List<CarMessagingCard.CarRecommendation> list2 = listM230047b;
                ArrayList arrayList4 = new ArrayList(C41064g.m123540y(list2, 10));
                for (CarMessagingCard.CarRecommendation carRecommendation2 : list2) {
                    if (carRecommendation2 == null || (carRecommendation = carRecommendation2.getCarRecommendation()) == null || (listM230477a = carRecommendation.m230477a()) == null) {
                        arrayList = null;
                    } else {
                        List<CarRecommendation.Analytic> list3 = listM230477a;
                        arrayList = new ArrayList(C41064g.m123540y(list3, 10));
                        Iterator<T> it4 = list3.iterator();
                        while (it4.hasNext()) {
                            this.carResultTracking.trackClick(((CarRecommendation.Analytic) it4.next()).getCarAnalytics());
                            arrayList.add(Unit.f159932a);
                        }
                    }
                    arrayList4.add(arrayList);
                }
                arrayList3 = arrayList4;
            }
            arrayList2.add(arrayList3);
        }
    }

    private final CarsSearchResultsQuery updateQueryParams(int key) {
        List<SelectedValueInput> listM146515a = this.query.getShoppingCarSearchCriteria().m150482g().m146515a();
        if (listM146515a == null) {
            listM146515a = C41063f.m123527n();
        }
        SelectedValueInput selectedValueInput = new SelectedValueInput(ShoppingSearchCriteria.KEY_PAGE_INDEX, String.valueOf(key));
        String str = this.searchId;
        List listPlus = CollectionExtensionsKt.plus(CollectionExtensionsKt.plus(listM146515a, selectedValueInput), str != null ? new SelectedValueInput("searchId", str) : null);
        CarsSearchResultsQuery carsSearchResultsQuery = this.query;
        return CarsSearchResultsQuery.m205750b(carsSearchResultsQuery, null, null, ShoppingSearchCriteriaInput.m150476b(carsSearchResultsQuery.getShoppingCarSearchCriteria(), null, null, null, null, AbstractC46506w0.INSTANCE.m146519c(listPlus), 15, null), null, null, 27, null);
    }

    public final CarAnalytics getLoadMoreAnalytics() {
        return this.loadMoreAnalytics;
    }

    @Override // p401l7.AbstractC43179n0
    public /* bridge */ /* synthetic */ Integer getRefreshKey(PagingState pagingState) {
        return getRefreshKey((PagingState<Integer, CarsSearchResultsQuery.CarSearchListing>) pagingState);
    }

    @Override // com.expedia.cars.network.search.CarPagingSource
    @NotNull
    public InterfaceC5604i<ServerResponse<CarsSearchResultsQuery.Data>> getResponse() {
        return this.response;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.cars.network.search.CarPagingSource, p401l7.AbstractC43179n0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object load(@org.jetbrains.annotations.NotNull p401l7.AbstractC43179n0.a<java.lang.Integer> r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super p401l7.AbstractC43179n0.b<java.lang.Integer, p579rl.CarsSearchResultsQuery.CarSearchListing>> r12) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.network.search.CarSearchResultsPagingDataSource.load(l7.n0$a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void setLoadMoreAnalytics(CarAnalytics carAnalytics) {
        this.loadMoreAnalytics = carAnalytics;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.expedia.cars.network.search.CarPagingSource, p401l7.AbstractC43179n0
    @NotNull
    public Integer getRefreshKey(@NotNull PagingState<Integer, CarsSearchResultsQuery.CarSearchListing> state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return Integer.valueOf(state.getConfig().prefetchDistance);
    }
}
