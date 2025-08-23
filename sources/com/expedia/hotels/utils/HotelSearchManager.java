package com.expedia.hotels.utils;

import bg.InlineNotification;
import com.expedia.bookings.data.ApiError;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.data.hotels.HotelSearchResponse;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.bookings.extensions.HotelSearchParamsGraphQLExtensionsKt;
import com.expedia.bookings.services.NotificationSpinnerService;
import com.expedia.bookings.utils.NetworkError;
import com.expedia.bookings.utils.RetrofitUtils;
import com.expedia.cars.utils.Navigation;
import com.expedia.util.Optional;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.NotificationOptionalContextInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingSortAndFilters;
import vt3.C78331a;
import vt3.C78332b;

/* compiled from: HotelSearchManager.kt */
@Metadata(m122959d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0015\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u000fJ\r\u0010\u0018\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u000bJ\u0011\u0010\u0019\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001d\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\"R%\u0010%\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010\u001b0\u001b0#8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R%\u0010)\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010\f0\f0#8\u0006¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b*\u0010(R%\u0010,\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010+0+0#8\u0006¢\u0006\f\n\u0004\b,\u0010&\u001a\u0004\b-\u0010(R%\u0010/\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010.0.0#8\u0006¢\u0006\f\n\u0004\b/\u0010&\u001a\u0004\b0\u0010(R%\u00102\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u000101010#8\u0006¢\u0006\f\n\u0004\b2\u0010&\u001a\u0004\b3\u0010(R%\u00105\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u000104040#8\u0006¢\u0006\f\n\u0004\b5\u0010&\u001a\u0004\b6\u0010(R%\u00107\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u000104040#8\u0006¢\u0006\f\n\u0004\b7\u0010&\u001a\u0004\b8\u0010(RA\u0010:\u001a,\u0012(\u0012&\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013 $*\u0012\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u000109090#8\u0006¢\u0006\f\n\u0004\b:\u0010&\u001a\u0004\b;\u0010(R(\u0010=\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010<0<0#8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010&\u001a\u0004\b>\u0010(R%\u0010?\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010\t0\t0#8\u0006¢\u0006\f\n\u0004\b?\u0010&\u001a\u0004\b@\u0010(R\"\u0010A\u001a\u00020.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR$\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u0018\u0010L\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010O\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR(\u0010Q\u001a\u00020.8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bQ\u0010B\u0012\u0004\bS\u0010\u000b\u001a\u0004\bQ\u0010D\"\u0004\bR\u0010FR\u0016\u0010U\u001a\u00020T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR$\u0010X\u001a\u0004\u0018\u00010W8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u0018\u0010^\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R4\u0010b\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020a $*\n\u0012\u0004\u0012\u00020a\u0018\u00010`0`0\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\bb\u0010\"\u001a\u0004\bc\u0010dR)\u0010f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\f090e8\u0006¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bh\u0010iR\u001d\u0010j\u001a\b\u0012\u0004\u0012\u00020N0e8\u0006¢\u0006\f\n\u0004\bj\u0010g\u001a\u0004\bk\u0010i¨\u0006l"}, m122960d2 = {"Lcom/expedia/hotels/utils/HotelSearchManager;", "Lcom/expedia/hotels/utils/HotelSortAndFilterManager;", "Lcom/expedia/bookings/services/NotificationSpinnerService;", "notificationSpinnerService", "Lvt3/a;", "Lmd0/ef2;", "notificationOptionalContextSubject", "<init>", "(Lcom/expedia/bookings/services/NotificationSpinnerService;Lvt3/a;)V", "", "clearSubscription", "()V", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", Navigation.CAR_SEARCH_PARAMS, "getTravelAdvisoryMessaging", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;)V", "Lcom/expedia/hotels/utils/SortAndFilterData;", "sortAndFilterData", "()Lcom/expedia/hotels/utils/SortAndFilterData;", "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "session", "doSearch", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;)V", "prefetchSearch", "reset", "getHotelSearchParams", "()Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "Lcom/expedia/bookings/data/hotels/HotelSearchResponse;", "searchResponse", "updateHotelSearchResponse", "(Lcom/expedia/bookings/data/hotels/HotelSearchResponse;Lcom/expedia/bookings/data/hotels/HotelSearchParams;)V", "Lcom/expedia/bookings/services/NotificationSpinnerService;", "getNotificationSpinnerService", "()Lcom/expedia/bookings/services/NotificationSpinnerService;", "Lvt3/a;", "Lvt3/b;", "kotlin.jvm.PlatformType", "successSubject", "Lvt3/b;", "getSuccessSubject", "()Lvt3/b;", "successSearchParamsSubject", "getSuccessSearchParamsSubject", "Lcom/expedia/bookings/data/ApiError;", "errorSubject", "getErrorSubject", "", "noResultsSubject", "getNoResultsSubject", "Lcom/expedia/bookings/utils/NetworkError;", "retrofitErrorSubject", "getRetrofitErrorSubject", "", "throwableErrorSubject", "getThrowableErrorSubject", "throwableFilterErrorSubject", "getThrowableFilterErrorSubject", "Lkotlin/Pair;", "batchSearchSubject", "getBatchSearchSubject", "Lmd0/ge3;", "universalFiltersAppliedSubject", "getUniversalFiltersAppliedSubject", "apiCompleteSubject", "getApiCompleteSubject", "fetchingResults", "Z", "getFetchingResults", "()Z", "setFetchingResults", "(Z)V", "Lcom/expedia/bookings/data/hotels/HotelSearchResponse;", "getSearchResponse", "()Lcom/expedia/bookings/data/hotels/HotelSearchResponse;", "setSearchResponse", "(Lcom/expedia/bookings/data/hotels/HotelSearchResponse;)V", "searchRequest", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "Lzj/cb;", "shoppingSortAndFilters", "Lzj/cb;", "isCurrentLocationSearch", "setCurrentLocationSearch", "isCurrentLocationSearch$annotations", "", "startIndex", "I", "Lbg/a;", "prohibitionMessagingOnHSR", "Lbg/a;", "getProhibitionMessagingOnHSR", "()Lbg/a;", "setProhibitionMessagingOnHSR", "(Lbg/a;)V", "criteriaInput", "Lmd0/ge3;", "Lcom/expedia/util/Optional;", "Lcom/expedia/hotels/utils/SearchByHotelNameData;", "searchByHotelNameFilterDestinationHolder", "getSearchByHotelNameFilterDestinationHolder", "()Lvt3/a;", "Lio/reactivex/rxjava3/observers/c;", "searchResponseObserver", "Lio/reactivex/rxjava3/observers/c;", "getSearchResponseObserver", "()Lio/reactivex/rxjava3/observers/c;", "filtersObserver", "getFiltersObserver", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelSearchManager implements HotelSortAndFilterManager {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Unit> apiCompleteSubject;

    @NotNull
    private final C78332b<Pair<HotelSearchParams, MultiItemSessionInfo>> batchSearchSubject;
    private ShoppingSearchCriteriaInput criteriaInput;

    @NotNull
    private final C78332b<ApiError> errorSubject;
    private boolean fetchingResults;

    @NotNull
    private final AbstractC35179c<ShoppingSortAndFilters> filtersObserver;
    private boolean isCurrentLocationSearch;

    @NotNull
    private final C78332b<Boolean> noResultsSubject;

    @NotNull
    private final C78331a<NotificationOptionalContextInput> notificationOptionalContextSubject;

    @NotNull
    private final NotificationSpinnerService notificationSpinnerService;
    private InlineNotification prohibitionMessagingOnHSR;

    @NotNull
    private final C78332b<NetworkError> retrofitErrorSubject;

    @NotNull
    private final C78331a<Optional<SearchByHotelNameData>> searchByHotelNameFilterDestinationHolder;
    private HotelSearchParams searchRequest;
    private HotelSearchResponse searchResponse;

    @NotNull
    private final AbstractC35179c<Pair<HotelSearchResponse, HotelSearchParams>> searchResponseObserver;
    private ShoppingSortAndFilters shoppingSortAndFilters;
    private int startIndex;

    @NotNull
    private final C78332b<HotelSearchParams> successSearchParamsSubject;

    @NotNull
    private final C78332b<HotelSearchResponse> successSubject;

    @NotNull
    private final C78332b<Throwable> throwableErrorSubject;

    @NotNull
    private final C78332b<Throwable> throwableFilterErrorSubject;

    @NotNull
    private final C78332b<ShoppingSearchCriteriaInput> universalFiltersAppliedSubject;

    public HotelSearchManager(@NotNull NotificationSpinnerService notificationSpinnerService, @NotNull C78331a<NotificationOptionalContextInput> notificationOptionalContextSubject) {
        Intrinsics.checkNotNullParameter(notificationSpinnerService, "notificationSpinnerService");
        Intrinsics.checkNotNullParameter(notificationOptionalContextSubject, "notificationOptionalContextSubject");
        this.notificationSpinnerService = notificationSpinnerService;
        this.notificationOptionalContextSubject = notificationOptionalContextSubject;
        C78332b<HotelSearchResponse> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.successSubject = c78332bM246056c;
        C78332b<HotelSearchParams> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.successSearchParamsSubject = c78332bM246056c2;
        C78332b<ApiError> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.errorSubject = c78332bM246056c3;
        C78332b<Boolean> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.noResultsSubject = c78332bM246056c4;
        C78332b<NetworkError> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.retrofitErrorSubject = c78332bM246056c5;
        C78332b<Throwable> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.throwableErrorSubject = c78332bM246056c6;
        C78332b<Throwable> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.throwableFilterErrorSubject = c78332bM246056c7;
        C78332b<Pair<HotelSearchParams, MultiItemSessionInfo>> c78332bM246056c8 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c8, "create(...)");
        this.batchSearchSubject = c78332bM246056c8;
        C78332b<ShoppingSearchCriteriaInput> c78332bM246056c9 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c9, "create(...)");
        this.universalFiltersAppliedSubject = c78332bM246056c9;
        C78332b<Unit> c78332bM246056c10 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c10, "create(...)");
        this.apiCompleteSubject = c78332bM246056c10;
        C78331a<Optional<SearchByHotelNameData>> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.searchByHotelNameFilterDestinationHolder = c78331aM246046c;
        this.searchResponseObserver = new AbstractC35179c<Pair<? extends HotelSearchResponse, ? extends HotelSearchParams>>() { // from class: com.expedia.hotels.utils.HotelSearchManager$searchResponseObserver$1
            @Override // ws3.InterfaceC80856x
            public void onComplete() {
                this.this$0.setFetchingResults(false);
            }

            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
                this.this$0.getThrowableErrorSubject().onNext(e14);
                this.this$0.setFetchingResults(false);
                if (this.this$0.startIndex == 0) {
                    NetworkError networkError = RetrofitUtils.getNetworkError(e14);
                    if (Intrinsics.m123810e(e14.getCause(), new ApiError(ApiError.Code.HOTEL_FILTER_NO_RESULTS)) || new ApiError().isHotelFilterNoResults(e14.getMessage()).booleanValue()) {
                        this.this$0.getNoResultsSubject().onNext(Boolean.TRUE);
                    } else {
                        this.this$0.getRetrofitErrorSubject().onNext(networkError);
                    }
                }
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(Pair<HotelSearchResponse, ? extends HotelSearchParams> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                HotelSearchResponse hotelSearchResponseM122967a = response.m122967a();
                HotelSearchParams hotelSearchParamsM122968b = response.m122968b();
                this.this$0.startIndex = hotelSearchParamsM122968b.getStartIndex();
                if (this.this$0.startIndex > 0) {
                    this.this$0.getTravelAdvisoryMessaging(hotelSearchParamsM122968b);
                }
                this.this$0.setFetchingResults(false);
                if (!hotelSearchResponseM122967a.hasErrors()) {
                    this.this$0.setSearchResponse(hotelSearchResponseM122967a);
                    this.this$0.searchRequest = hotelSearchParamsM122968b;
                    this.this$0.criteriaInput = hotelSearchParamsM122968b.getFilterCriteria();
                    this.this$0.getSuccessSearchParamsSubject().onNext(hotelSearchParamsM122968b);
                    this.this$0.getSuccessSubject().onNext(hotelSearchResponseM122967a);
                    return;
                }
                if (hotelSearchResponseM122967a.getFirstError().getErrorCode() == ApiError.Code.HOTEL_FILTER_NO_RESULTS) {
                    if (this.this$0.startIndex == 0) {
                        this.this$0.getNoResultsSubject().onNext(Boolean.TRUE);
                    }
                } else {
                    this.this$0.getThrowableErrorSubject().onNext(hotelSearchResponseM122967a.getFirstError());
                    if (this.this$0.startIndex == 0) {
                        this.this$0.getNoResultsSubject().onNext(Boolean.FALSE);
                    }
                }
            }
        };
        this.filtersObserver = new AbstractC35179c<ShoppingSortAndFilters>() { // from class: com.expedia.hotels.utils.HotelSearchManager$filtersObserver$1
            @Override // ws3.InterfaceC80856x
            public void onError(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(ShoppingSortAndFilters sortAndFilters) {
                Intrinsics.checkNotNullParameter(sortAndFilters, "sortAndFilters");
                this.this$0.shoppingSortAndFilters = sortAndFilters;
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }
        };
    }

    private final void clearSubscription() {
        this.fetchingResults = false;
    }

    public static /* synthetic */ void doSearch$default(HotelSearchManager hotelSearchManager, HotelSearchParams hotelSearchParams, MultiItemSessionInfo multiItemSessionInfo, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            multiItemSessionInfo = null;
        }
        hotelSearchManager.doSearch(hotelSearchParams, multiItemSessionInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getTravelAdvisoryMessaging(HotelSearchParams params) {
        this.notificationOptionalContextSubject.onNext(new NotificationOptionalContextInput(null, null, null, null, null, AbstractC46506w0.INSTANCE.m146519c(C41062e.m123518e(HotelSearchParamsGraphQLExtensionsKt.getJourneyCriteria(params))), null, null, null, null, null, null, null, 8159, null));
    }

    public final void doSearch(@NotNull HotelSearchParams params, MultiItemSessionInfo session) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.startIndex = params.getStartIndex();
        this.isCurrentLocationSearch = params.getSuggestion().isCurrentLocationSearch();
        if (this.startIndex == 0) {
            reset();
            getTravelAdvisoryMessaging(params);
        } else {
            clearSubscription();
        }
        this.batchSearchSubject.onNext(new Pair<>(params, session));
    }

    @NotNull
    public final C78332b<Unit> getApiCompleteSubject() {
        return this.apiCompleteSubject;
    }

    @NotNull
    public final C78332b<Pair<HotelSearchParams, MultiItemSessionInfo>> getBatchSearchSubject() {
        return this.batchSearchSubject;
    }

    @NotNull
    public final C78332b<ApiError> getErrorSubject() {
        return this.errorSubject;
    }

    public final boolean getFetchingResults() {
        return this.fetchingResults;
    }

    @NotNull
    public final AbstractC35179c<ShoppingSortAndFilters> getFiltersObserver() {
        return this.filtersObserver;
    }

    @Override // com.expedia.hotels.utils.HotelSortAndFilterManager
    /* renamed from: getHotelSearchParams, reason: from getter */
    public HotelSearchParams getSearchRequest() {
        return this.searchRequest;
    }

    @NotNull
    public final C78332b<Boolean> getNoResultsSubject() {
        return this.noResultsSubject;
    }

    @NotNull
    public final NotificationSpinnerService getNotificationSpinnerService() {
        return this.notificationSpinnerService;
    }

    public final InlineNotification getProhibitionMessagingOnHSR() {
        return this.prohibitionMessagingOnHSR;
    }

    @NotNull
    public final C78332b<NetworkError> getRetrofitErrorSubject() {
        return this.retrofitErrorSubject;
    }

    @Override // com.expedia.hotels.utils.HotelSortAndFilterManager
    @NotNull
    public C78331a<Optional<SearchByHotelNameData>> getSearchByHotelNameFilterDestinationHolder() {
        return this.searchByHotelNameFilterDestinationHolder;
    }

    public final HotelSearchResponse getSearchResponse() {
        return this.searchResponse;
    }

    @NotNull
    public final AbstractC35179c<Pair<HotelSearchResponse, HotelSearchParams>> getSearchResponseObserver() {
        return this.searchResponseObserver;
    }

    @NotNull
    public final C78332b<HotelSearchParams> getSuccessSearchParamsSubject() {
        return this.successSearchParamsSubject;
    }

    @NotNull
    public final C78332b<HotelSearchResponse> getSuccessSubject() {
        return this.successSubject;
    }

    @NotNull
    public final C78332b<Throwable> getThrowableErrorSubject() {
        return this.throwableErrorSubject;
    }

    @NotNull
    public final C78332b<Throwable> getThrowableFilterErrorSubject() {
        return this.throwableFilterErrorSubject;
    }

    @Override // com.expedia.hotels.utils.HotelSortAndFilterManager
    @NotNull
    public C78332b<ShoppingSearchCriteriaInput> getUniversalFiltersAppliedSubject() {
        return this.universalFiltersAppliedSubject;
    }

    /* renamed from: isCurrentLocationSearch, reason: from getter */
    public final boolean getIsCurrentLocationSearch() {
        return this.isCurrentLocationSearch;
    }

    public final void prefetchSearch(@NotNull HotelSearchParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.startIndex = 0;
        this.isCurrentLocationSearch = params.getSuggestion().isCurrentLocationSearch();
        reset();
        getTravelAdvisoryMessaging(params);
        this.successSearchParamsSubject.onNext(params);
    }

    public final void reset() {
        this.prohibitionMessagingOnHSR = null;
        this.searchResponse = null;
        this.searchRequest = null;
        this.criteriaInput = null;
        clearSubscription();
    }

    public final void setCurrentLocationSearch(boolean z14) {
        this.isCurrentLocationSearch = z14;
    }

    public final void setFetchingResults(boolean z14) {
        this.fetchingResults = z14;
    }

    public final void setProhibitionMessagingOnHSR(InlineNotification inlineNotification) {
        this.prohibitionMessagingOnHSR = inlineNotification;
    }

    public final void setSearchResponse(HotelSearchResponse hotelSearchResponse) {
        this.searchResponse = hotelSearchResponse;
    }

    @Override // com.expedia.hotels.utils.HotelSortAndFilterManager
    @NotNull
    public SortAndFilterData sortAndFilterData() {
        ShoppingSortAndFilters shoppingSortAndFilters = this.shoppingSortAndFilters;
        HotelSearchResponse hotelSearchResponse = this.searchResponse;
        return new SortAndFilterData(shoppingSortAndFilters, this.criteriaInput, hotelSearchResponse != null ? hotelSearchResponse.getSearchRegionId() : null);
    }

    public final void updateHotelSearchResponse(HotelSearchResponse searchResponse, HotelSearchParams params) {
        this.searchResponse = searchResponse;
        this.searchRequest = params;
        this.criteriaInput = params != null ? params.getFilterCriteria() : null;
    }

    public static /* synthetic */ void isCurrentLocationSearch$annotations() {
    }
}
