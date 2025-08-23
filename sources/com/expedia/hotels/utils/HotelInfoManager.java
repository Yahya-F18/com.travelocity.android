package com.expedia.hotels.utils;

import bg.InlineNotification;
import com.expedia.analytics.legacy.UISPrimeMergeInterceptor;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.data.ApiError;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.hotels.HotelFeeType;
import com.expedia.bookings.data.hotels.HotelOffersResponse;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.data.hotels.SearchOfferData;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.extensions.HotelGraphQLInfoExtensionsKt;
import com.expedia.bookings.services.IHotelServices;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.utils.NetworkError;
import com.expedia.cars.utils.Navigation;
import com.expedia.hotels.infosite.details.BaseHotelDetailViewModel;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.PriceInsightsSearchContextInput;
import org.jetbrains.annotations.NotNull;
import p457nx.AndroidPriceInsightsSummaryQuery;
import p556qy.PropertySummaryQuery;
import vt3.C78332b;
import ws3.AbstractC80849q;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88513c;
import zs3.InterfaceC88517g;

/* compiled from: HotelInfoManager.kt */
@Metadata(m122959d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJE\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\n¢\u0006\u0004\b\u001f\u0010\fJS\u0010$\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u00112\b\u0010!\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010#\u001a\u00020\"2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b$\u0010%JA\u0010&\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b&\u0010'JS\u0010(\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u00112\b\u0010!\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010#\u001a\u00020\"2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b(\u0010%JA\u0010)\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b)\u0010'J5\u0010*\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b*\u0010+J5\u0010,\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b,\u0010+J\u0015\u0010.\u001a\u00020-2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00102R%\u00106\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010404038\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R%\u0010:\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010404038\u0006¢\u0006\f\n\u0004\b:\u00107\u001a\u0004\b;\u00109R%\u0010<\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010404038\u0006¢\u0006\f\n\u0004\b<\u00107\u001a\u0004\b=\u00109R%\u0010>\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010\r0\r038\u0006¢\u0006\f\n\u0004\b>\u00107\u001a\u0004\b?\u00109R%\u0010A\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010@0@038\u0006¢\u0006\f\n\u0004\bA\u00107\u001a\u0004\bB\u00109R%\u0010C\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010@0@038\u0006¢\u0006\f\n\u0004\bC\u00107\u001a\u0004\bD\u00109R%\u0010F\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010E0E038\u0006¢\u0006\f\n\u0004\bF\u00107\u001a\u0004\bG\u00109R%\u0010I\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010H0H038\u0006¢\u0006\f\n\u0004\bI\u00107\u001a\u0004\bJ\u00109R$\u0010L\u001a\u0004\u0018\u00010K8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u0016\u0010R\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010SR\u0017\u0010U\u001a\u00020T8\u0006¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X¨\u0006Y"}, m122960d2 = {"Lcom/expedia/hotels/utils/HotelInfoManager;", "", "Lcom/expedia/bookings/services/IHotelServices;", "hotelServices", "Lcom/expedia/analytics/legacy/UISPrimeMergeInterceptor;", "uISPrimeMergeInterceptor", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "<init>", "(Lcom/expedia/bookings/services/IHotelServices;Lcom/expedia/analytics/legacy/UISPrimeMergeInterceptor;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "", "setShareduiABSCombinedSubject", "()V", "Lqy/s$c;", "propertyInfo", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", Navigation.CAR_SEARCH_PARAMS, "", "hotelId", "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "multiItemSession", "Lcom/expedia/bookings/data/hotels/SearchOfferData;", "searchOfferData", "referrer", "Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel$PropertySharedUiPublish;", "propertySharedUIPublish", "(Lqy/s$c;Lcom/expedia/bookings/data/hotels/HotelSearchParams;Ljava/lang/String;Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;Lcom/expedia/bookings/data/hotels/SearchOfferData;Ljava/lang/String;)Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel$PropertySharedUiPublish;", "Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;", "baseHotelDetailViewModel", "init", "(Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;)V", "onDestroy", "Lcom/expedia/bookings/data/hotels/HotelFeeType;", "hotelFeeType", "", "shouldFetchLodgingOffersPriceDetails", "fetchOffers", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/hotels/HotelFeeType;Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;ZLcom/expedia/bookings/data/hotels/SearchOfferData;)V", "fetchOffersOnOneKeyToggleStateChange", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;Lcom/expedia/bookings/data/hotels/SearchOfferData;)V", "fetchMuvrTnLDatedInfo", "fetchMuvrTnLDatedInfoOnToggleStateChange", "fetchDatelessInfo", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;)V", "fetchMuvrTnLDatelessInfo", "Lnx/a;", "createPriceTrackingQuery", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;)Lnx/a;", "Lcom/expedia/bookings/services/IHotelServices;", "Lcom/expedia/analytics/legacy/UISPrimeMergeInterceptor;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lvt3/b;", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse;", "kotlin.jvm.PlatformType", "combinedOfferSuccessSubject", "Lvt3/b;", "getCombinedOfferSuccessSubject", "()Lvt3/b;", "infoSuccessSubject", "getInfoSuccessSubject", "propertyOffersSubject", "getPropertyOffersSubject", "propertyInfoSubject", "getPropertyInfoSubject", "Lcom/expedia/bookings/utils/NetworkError;", "absOfferErrorSubject", "getAbsOfferErrorSubject", "summaryErrorSubject", "getSummaryErrorSubject", "Lcom/expedia/bookings/data/ApiError;", "apiErrorSubject", "getApiErrorSubject", "", "throwableErrorSubject", "getThrowableErrorSubject", "Lbg/a;", "prohibitionMessagingOnHIS", "Lbg/a;", "getProhibitionMessagingOnHIS", "()Lbg/a;", "setProhibitionMessagingOnHIS", "(Lbg/a;)V", "hotelDetailViewModel", "Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public class HotelInfoManager {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<NetworkError> absOfferErrorSubject;

    @NotNull
    private final C78332b<ApiError> apiErrorSubject;

    @NotNull
    private final C78332b<HotelOffersResponse> combinedOfferSuccessSubject;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;
    private BaseHotelDetailViewModel hotelDetailViewModel;

    @NotNull
    private final IHotelServices hotelServices;

    @NotNull
    private final C78332b<HotelOffersResponse> infoSuccessSubject;
    private InlineNotification prohibitionMessagingOnHIS;

    @NotNull
    private final C78332b<PropertySummaryQuery.PropertyInfo> propertyInfoSubject;

    @NotNull
    private final C78332b<HotelOffersResponse> propertyOffersSubject;

    @NotNull
    private final C78332b<NetworkError> summaryErrorSubject;

    @NotNull
    private final C78332b<Throwable> throwableErrorSubject;

    @NotNull
    private final UISPrimeMergeInterceptor uISPrimeMergeInterceptor;

    public HotelInfoManager(@NotNull IHotelServices hotelServices, @NotNull UISPrimeMergeInterceptor uISPrimeMergeInterceptor, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(hotelServices, "hotelServices");
        Intrinsics.checkNotNullParameter(uISPrimeMergeInterceptor, "uISPrimeMergeInterceptor");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        this.hotelServices = hotelServices;
        this.uISPrimeMergeInterceptor = uISPrimeMergeInterceptor;
        this.contextInputProvider = contextInputProvider;
        C78332b<HotelOffersResponse> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.combinedOfferSuccessSubject = c78332bM246056c;
        C78332b<HotelOffersResponse> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.infoSuccessSubject = c78332bM246056c2;
        C78332b<HotelOffersResponse> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.propertyOffersSubject = c78332bM246056c3;
        C78332b<PropertySummaryQuery.PropertyInfo> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.propertyInfoSubject = c78332bM246056c4;
        C78332b<NetworkError> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.absOfferErrorSubject = c78332bM246056c5;
        C78332b<NetworkError> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.summaryErrorSubject = c78332bM246056c6;
        C78332b<ApiError> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.apiErrorSubject = c78332bM246056c7;
        C78332b<Throwable> c78332bM246056c8 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c8, "create(...)");
        this.throwableErrorSubject = c78332bM246056c8;
        this.compositeDisposable = new C83961b();
    }

    public static /* synthetic */ void fetchDatelessInfo$default(HotelInfoManager hotelInfoManager, HotelSearchParams hotelSearchParams, String str, String str2, MultiItemSessionInfo multiItemSessionInfo, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchDatelessInfo");
        }
        if ((i14 & 8) != 0) {
            multiItemSessionInfo = null;
        }
        hotelInfoManager.fetchDatelessInfo(hotelSearchParams, str, str2, multiItemSessionInfo);
    }

    public static /* synthetic */ void fetchMuvrTnLDatedInfo$default(HotelInfoManager hotelInfoManager, HotelSearchParams hotelSearchParams, String str, String str2, HotelFeeType hotelFeeType, MultiItemSessionInfo multiItemSessionInfo, boolean z14, SearchOfferData searchOfferData, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchMuvrTnLDatedInfo");
        }
        if ((i14 & 16) != 0) {
            multiItemSessionInfo = null;
        }
        if ((i14 & 64) != 0) {
            searchOfferData = null;
        }
        hotelInfoManager.fetchMuvrTnLDatedInfo(hotelSearchParams, str, str2, hotelFeeType, multiItemSessionInfo, z14, searchOfferData);
    }

    public static /* synthetic */ void fetchMuvrTnLDatedInfoOnToggleStateChange$default(HotelInfoManager hotelInfoManager, HotelSearchParams hotelSearchParams, String str, String str2, MultiItemSessionInfo multiItemSessionInfo, SearchOfferData searchOfferData, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchMuvrTnLDatedInfoOnToggleStateChange");
        }
        if ((i14 & 8) != 0) {
            multiItemSessionInfo = null;
        }
        if ((i14 & 16) != 0) {
            searchOfferData = null;
        }
        hotelInfoManager.fetchMuvrTnLDatedInfoOnToggleStateChange(hotelSearchParams, str, str2, multiItemSessionInfo, searchOfferData);
    }

    public static /* synthetic */ void fetchMuvrTnLDatelessInfo$default(HotelInfoManager hotelInfoManager, HotelSearchParams hotelSearchParams, String str, String str2, MultiItemSessionInfo multiItemSessionInfo, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchMuvrTnLDatelessInfo");
        }
        if ((i14 & 8) != 0) {
            multiItemSessionInfo = null;
        }
        hotelInfoManager.fetchMuvrTnLDatelessInfo(hotelSearchParams, str, str2, multiItemSessionInfo);
    }

    public static /* synthetic */ void fetchOffers$default(HotelInfoManager hotelInfoManager, HotelSearchParams hotelSearchParams, String str, String str2, HotelFeeType hotelFeeType, MultiItemSessionInfo multiItemSessionInfo, boolean z14, SearchOfferData searchOfferData, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchOffers");
        }
        if ((i14 & 16) != 0) {
            multiItemSessionInfo = null;
        }
        if ((i14 & 64) != 0) {
            searchOfferData = null;
        }
        hotelInfoManager.fetchOffers(hotelSearchParams, str, str2, hotelFeeType, multiItemSessionInfo, z14, searchOfferData);
    }

    public static /* synthetic */ void fetchOffersOnOneKeyToggleStateChange$default(HotelInfoManager hotelInfoManager, HotelSearchParams hotelSearchParams, String str, String str2, MultiItemSessionInfo multiItemSessionInfo, SearchOfferData searchOfferData, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchOffersOnOneKeyToggleStateChange");
        }
        if ((i14 & 8) != 0) {
            multiItemSessionInfo = null;
        }
        if ((i14 & 16) != 0) {
            searchOfferData = null;
        }
        hotelInfoManager.fetchOffersOnOneKeyToggleStateChange(hotelSearchParams, str, str2, multiItemSessionInfo, searchOfferData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUIPublish(PropertySummaryQuery.PropertyInfo propertyInfo, HotelSearchParams params, String hotelId, MultiItemSessionInfo multiItemSession, SearchOfferData searchOfferData, String referrer) throws IllegalArgumentException {
        HotelOffersResponse hotelOffersResponse = new HotelOffersResponse();
        HotelInfoManagerKt.populateSummary(hotelOffersResponse, propertyInfo);
        HotelGraphQLInfoExtensionsKt.populateCheckInCheckOut(hotelOffersResponse, params.getCheckIn(), params.getCheckOut());
        String str = hotelOffersResponse.hotelId;
        if (str == null || str.length() == 0) {
            hotelOffersResponse.hotelId = hotelId;
        }
        this.infoSuccessSubject.onNext(hotelOffersResponse);
        BaseHotelDetailViewModel baseHotelDetailViewModel = this.hotelDetailViewModel;
        if (baseHotelDetailViewModel == null) {
            Intrinsics.m123828w("hotelDetailViewModel");
            baseHotelDetailViewModel = null;
        }
        HotelSearchParams hotelSearchParamsBuild = HotelSearchParams.Builder.from$default(baseHotelDetailViewModel.newParamBuilder(), params, false, 2, null).build();
        SuggestionV4 suggestion = hotelSearchParamsBuild.getSuggestion();
        String hotelId2 = hotelOffersResponse.hotelId;
        suggestion.hotelId = hotelId2;
        Intrinsics.checkNotNullExpressionValue(hotelId2, "hotelId");
        return new BaseHotelDetailViewModel.PropertySharedUiPublish(hotelId2, AbstractC46506w0.INSTANCE.m146519c(this.hotelServices.createPropertySearchCriteriaInput(hotelSearchParamsBuild)), referrer, params.getMarketingChannelTypeCode(), params.getAdTrackingInfo(), multiItemSession, searchOfferData);
    }

    private final void setShareduiABSCombinedSubject() {
        InterfaceC83962c interfaceC83962cSubscribe = AbstractC80849q.zip(this.propertyOffersSubject, this.propertyInfoSubject, new InterfaceC88513c() { // from class: com.expedia.hotels.utils.a
            @Override // zs3.InterfaceC88513c
            public final Object apply(Object obj, Object obj2) {
                return HotelInfoManager.setShareduiABSCombinedSubject$lambda$0((HotelOffersResponse) obj, (PropertySummaryQuery.PropertyInfo) obj2);
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.utils.HotelInfoManager.setShareduiABSCombinedSubject.1
            @Override // zs3.InterfaceC88517g
            public final void accept(HotelOffersResponse offersResponse) {
                Intrinsics.checkNotNullParameter(offersResponse, "offersResponse");
                HotelInfoManager.this.getCombinedOfferSuccessSubject().onNext(offersResponse);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HotelOffersResponse setShareduiABSCombinedSubject$lambda$0(HotelOffersResponse offers, PropertySummaryQuery.PropertyInfo propertyInfo) {
        Intrinsics.checkNotNullParameter(offers, "offers");
        Intrinsics.checkNotNullParameter(propertyInfo, "propertyInfo");
        return HotelInfoManagerKt.combine(offers, propertyInfo);
    }

    @NotNull
    public final AndroidPriceInsightsSummaryQuery createPriceTrackingQuery(@NotNull HotelSearchParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ContextInput contextInputCreateContextInput = this.contextInputProvider.createContextInput(null);
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new AndroidPriceInsightsSummaryQuery(contextInputCreateContextInput, companion.m146517a(), new PriceInsightsSearchContextInput(null, null, companion.m146518b(this.hotelServices.createPropertySearchCriteriaInput(params)), 3, null));
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, xs3.c] */
    public void fetchDatelessInfo(@NotNull final HotelSearchParams params, @NotNull final String hotelId, String referrer, MultiItemSessionInfo multiItemSession) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(hotelId, "hotelId");
        this.uISPrimeMergeInterceptor.resetPropertyTraceId();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f160328d = this.propertyInfoSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.utils.HotelInfoManager.fetchDatelessInfo.1
            @Override // zs3.InterfaceC88517g
            public final void accept(PropertySummaryQuery.PropertyInfo cVar) {
                InterfaceC83962c interfaceC83962c;
                HotelOffersResponse hotelOffersResponse = new HotelOffersResponse();
                Intrinsics.m123812g(cVar);
                HotelInfoManagerKt.populateSummary(hotelOffersResponse, cVar);
                HotelGraphQLInfoExtensionsKt.populateCheckInCheckOut(hotelOffersResponse, params.getCheckIn(), params.getCheckOut());
                hotelOffersResponse.hotelId = hotelId;
                this.getInfoSuccessSubject().onNext(hotelOffersResponse);
                InterfaceC83962c interfaceC83962c2 = objectRef.f160328d;
                if (interfaceC83962c2 == null) {
                    Intrinsics.m123828w("disposable");
                    interfaceC83962c = null;
                } else {
                    interfaceC83962c = interfaceC83962c2;
                }
                interfaceC83962c.dispose();
            }
        });
        BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUiPublish = new BaseHotelDetailViewModel.PropertySharedUiPublish(hotelId, AbstractC46506w0.INSTANCE.m146519c(this.hotelServices.createPropertySearchCriteriaInput(params)), referrer, params.getMarketingChannelTypeCode(), params.getAdTrackingInfo(), multiItemSession, null, 64, null);
        BaseHotelDetailViewModel baseHotelDetailViewModel = this.hotelDetailViewModel;
        BaseHotelDetailViewModel baseHotelDetailViewModel2 = null;
        if (baseHotelDetailViewModel == null) {
            Intrinsics.m123828w("hotelDetailViewModel");
            baseHotelDetailViewModel = null;
        }
        baseHotelDetailViewModel.getShowSharedUiInfoComponent().onNext(new Pair<>(params, propertySharedUiPublish));
        BaseHotelDetailViewModel baseHotelDetailViewModel3 = this.hotelDetailViewModel;
        if (baseHotelDetailViewModel3 == null) {
            Intrinsics.m123828w("hotelDetailViewModel");
        } else {
            baseHotelDetailViewModel2 = baseHotelDetailViewModel3;
        }
        baseHotelDetailViewModel2.getShowSharedUIOfferComponent().onNext(new Pair<>(params, propertySharedUiPublish));
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, xs3.c] */
    public void fetchMuvrTnLDatedInfo(@NotNull final HotelSearchParams params, @NotNull final String hotelId, final String referrer, HotelFeeType hotelFeeType, final MultiItemSessionInfo multiItemSession, boolean shouldFetchLodgingOffersPriceDetails, final SearchOfferData searchOfferData) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(hotelId, "hotelId");
        this.uISPrimeMergeInterceptor.resetPropertyTraceId();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f160328d = this.propertyInfoSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.utils.HotelInfoManager.fetchMuvrTnLDatedInfo.1
            @Override // zs3.InterfaceC88517g
            public final void accept(PropertySummaryQuery.PropertyInfo cVar) throws IllegalArgumentException {
                HotelInfoManager hotelInfoManager = HotelInfoManager.this;
                Intrinsics.m123812g(cVar);
                BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUIPublish = hotelInfoManager.propertySharedUIPublish(cVar, params, hotelId, multiItemSession, searchOfferData, referrer);
                Log.m40569w("SUIOfferComponent", "DATED show offer -- fetchOffers > propertyInfoSubject");
                BaseHotelDetailViewModel baseHotelDetailViewModel = HotelInfoManager.this.hotelDetailViewModel;
                InterfaceC83962c interfaceC83962c = null;
                if (baseHotelDetailViewModel == null) {
                    Intrinsics.m123828w("hotelDetailViewModel");
                    baseHotelDetailViewModel = null;
                }
                baseHotelDetailViewModel.getShowSharedUIOfferComponent().onNext(new Pair<>(params, propertySharedUIPublish));
                InterfaceC83962c interfaceC83962c2 = objectRef.f160328d;
                if (interfaceC83962c2 == null) {
                    Intrinsics.m123828w("disposable");
                } else {
                    interfaceC83962c = interfaceC83962c2;
                }
                interfaceC83962c.dispose();
            }
        });
        BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUiPublish = new BaseHotelDetailViewModel.PropertySharedUiPublish(hotelId, AbstractC46506w0.INSTANCE.m146519c(this.hotelServices.createPropertySearchCriteriaInput(params)), referrer, params.getMarketingChannelTypeCode(), params.getAdTrackingInfo(), multiItemSession, searchOfferData);
        BaseHotelDetailViewModel baseHotelDetailViewModel = this.hotelDetailViewModel;
        if (baseHotelDetailViewModel == null) {
            Intrinsics.m123828w("hotelDetailViewModel");
            baseHotelDetailViewModel = null;
        }
        baseHotelDetailViewModel.getShowSharedUiInfoComponent().onNext(new Pair<>(params, propertySharedUiPublish));
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, xs3.c] */
    public void fetchMuvrTnLDatedInfoOnToggleStateChange(@NotNull final HotelSearchParams params, @NotNull final String hotelId, final String referrer, final MultiItemSessionInfo multiItemSession, final SearchOfferData searchOfferData) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(hotelId, "hotelId");
        this.uISPrimeMergeInterceptor.resetPropertyTraceId();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f160328d = this.propertyInfoSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.utils.HotelInfoManager.fetchMuvrTnLDatedInfoOnToggleStateChange.1
            @Override // zs3.InterfaceC88517g
            public final void accept(PropertySummaryQuery.PropertyInfo cVar) throws IllegalArgumentException {
                HotelInfoManager hotelInfoManager = HotelInfoManager.this;
                Intrinsics.m123812g(cVar);
                BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUIPublish = hotelInfoManager.propertySharedUIPublish(cVar, params, hotelId, multiItemSession, searchOfferData, referrer);
                Log.m40569w("SUIOfferComponent", "DATED show offer -- fetchOffers > propertyInfoSubject");
                BaseHotelDetailViewModel baseHotelDetailViewModel = HotelInfoManager.this.hotelDetailViewModel;
                InterfaceC83962c interfaceC83962c = null;
                if (baseHotelDetailViewModel == null) {
                    Intrinsics.m123828w("hotelDetailViewModel");
                    baseHotelDetailViewModel = null;
                }
                baseHotelDetailViewModel.getShowVrbexSharedUIOfferComponentOnOneKeyToggleStateChange().onNext(new Pair<>(params, propertySharedUIPublish));
                InterfaceC83962c interfaceC83962c2 = objectRef.f160328d;
                if (interfaceC83962c2 == null) {
                    Intrinsics.m123828w("disposable");
                } else {
                    interfaceC83962c = interfaceC83962c2;
                }
                interfaceC83962c.dispose();
            }
        });
        BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUiPublish = new BaseHotelDetailViewModel.PropertySharedUiPublish(hotelId, AbstractC46506w0.INSTANCE.m146519c(this.hotelServices.createPropertySearchCriteriaInput(params)), referrer, params.getMarketingChannelTypeCode(), params.getAdTrackingInfo(), multiItemSession, searchOfferData);
        BaseHotelDetailViewModel baseHotelDetailViewModel = this.hotelDetailViewModel;
        if (baseHotelDetailViewModel == null) {
            Intrinsics.m123828w("hotelDetailViewModel");
            baseHotelDetailViewModel = null;
        }
        baseHotelDetailViewModel.getShowVrbexSharedUIOfferComponentOnOneKeyToggleStateChange().onNext(new Pair<>(params, propertySharedUiPublish));
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, xs3.c] */
    public void fetchMuvrTnLDatelessInfo(@NotNull final HotelSearchParams params, @NotNull final String hotelId, final String referrer, final MultiItemSessionInfo multiItemSession) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(hotelId, "hotelId");
        this.uISPrimeMergeInterceptor.resetPropertyTraceId();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f160328d = this.propertyInfoSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.utils.HotelInfoManager.fetchMuvrTnLDatelessInfo.1
            @Override // zs3.InterfaceC88517g
            public final void accept(PropertySummaryQuery.PropertyInfo cVar) throws IllegalArgumentException {
                HotelOffersResponse hotelOffersResponse = new HotelOffersResponse();
                Intrinsics.m123812g(cVar);
                HotelInfoManagerKt.populateSummary(hotelOffersResponse, cVar);
                HotelGraphQLInfoExtensionsKt.populateCheckInCheckOut(hotelOffersResponse, params.getCheckIn(), params.getCheckOut());
                String str = hotelOffersResponse.hotelId;
                if (str == null || str.length() == 0) {
                    hotelOffersResponse.hotelId = hotelId;
                }
                this.getInfoSuccessSubject().onNext(hotelOffersResponse);
                BaseHotelDetailViewModel baseHotelDetailViewModel = this.hotelDetailViewModel;
                InterfaceC83962c interfaceC83962c = null;
                if (baseHotelDetailViewModel == null) {
                    Intrinsics.m123828w("hotelDetailViewModel");
                    baseHotelDetailViewModel = null;
                }
                HotelSearchParams hotelSearchParamsBuild = HotelSearchParams.Builder.from$default(baseHotelDetailViewModel.newParamBuilder(), params, false, 2, null).build();
                SuggestionV4 suggestion = hotelSearchParamsBuild.getSuggestion();
                String hotelId2 = hotelOffersResponse.hotelId;
                suggestion.hotelId = hotelId2;
                Intrinsics.checkNotNullExpressionValue(hotelId2, "hotelId");
                BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUiPublish = new BaseHotelDetailViewModel.PropertySharedUiPublish(hotelId2, AbstractC46506w0.INSTANCE.m146519c(this.hotelServices.createPropertySearchCriteriaInput(hotelSearchParamsBuild)), referrer, params.getMarketingChannelTypeCode(), params.getAdTrackingInfo(), multiItemSession, null, 64, null);
                Log.m40569w("SUIOfferComponent", "DATELESS show offer -- fetchDatelessInfo > propertyInfoSubject");
                BaseHotelDetailViewModel baseHotelDetailViewModel2 = this.hotelDetailViewModel;
                if (baseHotelDetailViewModel2 == null) {
                    Intrinsics.m123828w("hotelDetailViewModel");
                    baseHotelDetailViewModel2 = null;
                }
                baseHotelDetailViewModel2.getShowSharedUIOfferComponent().onNext(new Pair<>(params, propertySharedUiPublish));
                InterfaceC83962c interfaceC83962c2 = objectRef.f160328d;
                if (interfaceC83962c2 == null) {
                    Intrinsics.m123828w("disposable");
                } else {
                    interfaceC83962c = interfaceC83962c2;
                }
                interfaceC83962c.dispose();
            }
        });
        BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUiPublish = new BaseHotelDetailViewModel.PropertySharedUiPublish(hotelId, AbstractC46506w0.INSTANCE.m146519c(this.hotelServices.createPropertySearchCriteriaInput(params)), referrer, params.getMarketingChannelTypeCode(), params.getAdTrackingInfo(), multiItemSession, null, 64, null);
        BaseHotelDetailViewModel baseHotelDetailViewModel = this.hotelDetailViewModel;
        if (baseHotelDetailViewModel == null) {
            Intrinsics.m123828w("hotelDetailViewModel");
            baseHotelDetailViewModel = null;
        }
        baseHotelDetailViewModel.getShowSharedUiInfoComponent().onNext(new Pair<>(params, propertySharedUiPublish));
    }

    public void fetchOffers(@NotNull HotelSearchParams params, @NotNull String hotelId, String referrer, HotelFeeType hotelFeeType, MultiItemSessionInfo multiItemSession, boolean shouldFetchLodgingOffersPriceDetails, SearchOfferData searchOfferData) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(hotelId, "hotelId");
        this.uISPrimeMergeInterceptor.resetPropertyTraceId();
        BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUiPublish = new BaseHotelDetailViewModel.PropertySharedUiPublish(hotelId, AbstractC46506w0.INSTANCE.m146519c(this.hotelServices.createPropertySearchCriteriaInput(params)), referrer, params.getMarketingChannelTypeCode(), params.getAdTrackingInfo(), multiItemSession, searchOfferData);
        BaseHotelDetailViewModel baseHotelDetailViewModel = this.hotelDetailViewModel;
        BaseHotelDetailViewModel baseHotelDetailViewModel2 = null;
        if (baseHotelDetailViewModel == null) {
            Intrinsics.m123828w("hotelDetailViewModel");
            baseHotelDetailViewModel = null;
        }
        baseHotelDetailViewModel.getShowSharedUiInfoComponent().onNext(new Pair<>(params, propertySharedUiPublish));
        BaseHotelDetailViewModel baseHotelDetailViewModel3 = this.hotelDetailViewModel;
        if (baseHotelDetailViewModel3 == null) {
            Intrinsics.m123828w("hotelDetailViewModel");
        } else {
            baseHotelDetailViewModel2 = baseHotelDetailViewModel3;
        }
        baseHotelDetailViewModel2.getShowSharedUIOfferComponent().onNext(new Pair<>(params, propertySharedUiPublish));
    }

    public void fetchOffersOnOneKeyToggleStateChange(@NotNull HotelSearchParams params, @NotNull String hotelId, String referrer, MultiItemSessionInfo multiItemSession, SearchOfferData searchOfferData) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(hotelId, "hotelId");
        this.uISPrimeMergeInterceptor.resetPropertyTraceId();
        BaseHotelDetailViewModel.PropertySharedUiPublish propertySharedUiPublish = new BaseHotelDetailViewModel.PropertySharedUiPublish(hotelId, AbstractC46506w0.INSTANCE.m146519c(this.hotelServices.createPropertySearchCriteriaInput(params)), referrer, params.getMarketingChannelTypeCode(), params.getAdTrackingInfo(), multiItemSession, searchOfferData);
        BaseHotelDetailViewModel baseHotelDetailViewModel = this.hotelDetailViewModel;
        if (baseHotelDetailViewModel == null) {
            Intrinsics.m123828w("hotelDetailViewModel");
            baseHotelDetailViewModel = null;
        }
        baseHotelDetailViewModel.getShowSharedUIOfferComponentOnOneKeyToggleStateChange().onNext(new Pair<>(params, propertySharedUiPublish));
    }

    @NotNull
    public final C78332b<NetworkError> getAbsOfferErrorSubject() {
        return this.absOfferErrorSubject;
    }

    @NotNull
    public final C78332b<ApiError> getApiErrorSubject() {
        return this.apiErrorSubject;
    }

    @NotNull
    public final C78332b<HotelOffersResponse> getCombinedOfferSuccessSubject() {
        return this.combinedOfferSuccessSubject;
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @NotNull
    public final C78332b<HotelOffersResponse> getInfoSuccessSubject() {
        return this.infoSuccessSubject;
    }

    public final InlineNotification getProhibitionMessagingOnHIS() {
        return this.prohibitionMessagingOnHIS;
    }

    @NotNull
    public final C78332b<PropertySummaryQuery.PropertyInfo> getPropertyInfoSubject() {
        return this.propertyInfoSubject;
    }

    @NotNull
    public final C78332b<HotelOffersResponse> getPropertyOffersSubject() {
        return this.propertyOffersSubject;
    }

    @NotNull
    public final C78332b<NetworkError> getSummaryErrorSubject() {
        return this.summaryErrorSubject;
    }

    @NotNull
    public final C78332b<Throwable> getThrowableErrorSubject() {
        return this.throwableErrorSubject;
    }

    public final void init(@NotNull BaseHotelDetailViewModel baseHotelDetailViewModel) {
        Intrinsics.checkNotNullParameter(baseHotelDetailViewModel, "baseHotelDetailViewModel");
        this.hotelDetailViewModel = baseHotelDetailViewModel;
        setShareduiABSCombinedSubject();
    }

    public final void onDestroy() {
        this.compositeDisposable.m264282e();
    }

    public final void setProhibitionMessagingOnHIS(InlineNotification inlineNotification) {
        this.prohibitionMessagingOnHIS = inlineNotification;
    }
}
