package com.expedia.hotels.reviews.repository;

import aw3.InterfaceC5604i;
import az.AndroidPropertyTranslateReviewQuery;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.hotels.HotelReviewsScreenResponse;
import com.expedia.bookings.data.hotels.NewReview;
import com.expedia.bookings.data.hotels.ReviewsAndSortAndFilter;
import com.expedia.bookings.extensions.HotelReviewsInfoExtensionKt;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.reviews.HotelReviewParam;
import com.expedia.bookings.utils.Constants;
import com.expedia.productdetails.template.ProductDetailsComponentIdKt;
import cz.PropertyReview;
import fw3.C28469j;
import fw3.C28472m;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import la.C43323a;
import la.C43325c;
import ma.AbstractC46506w0;
import ma.C46469e;
import md0.ContextInput;
import md0.PaginationInput;
import md0.PropertyReviewFiltersInput;
import na.HttpHeader;
import org.jetbrains.annotations.NotNull;
import p476og.AndroidPropertyReviewsInfoQuery;
import p476og.AndroidPropertyReviewsQuery;
import p538qg.PropertyReviews;
import sa.C68114o;
import sa.EnumC68109j;
import ut3.C76443a;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import zs3.InterfaceC88525o;

/* compiled from: ReviewsNetworkDataSource.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u00192\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001a0\u00192\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u001f\u0010\u001dJ1\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u001a0\u00192\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010)R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010)R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010*R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010+¨\u0006,"}, m122960d2 = {"Lcom/expedia/hotels/reviews/repository/ReviewsNetworkDataSource;", "", "Lla/c;", "apolloClient", "Lws3/y;", "observeOn", "subscribeOn", "Lmd0/u40;", "contextInput", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "<init>", "(Lla/c;Lws3/y;Lws3/y;Lmd0/u40;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "Lcom/expedia/bookings/reviews/HotelReviewParam;", "reviewsParams", "Lmd0/fm2;", "getPaginationInput", "(Lcom/expedia/bookings/reviews/HotelReviewParam;)Lmd0/fm2;", "Lmd0/h23;", "getFilterInput", "(Lcom/expedia/bookings/reviews/HotelReviewParam;)Lmd0/h23;", "", "Lna/f;", "getRequestHeaders", "()Ljava/util/List;", "Lws3/q;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/data/hotels/HotelReviewsScreenResponse;", "reviewsScreenData", "(Lcom/expedia/bookings/reviews/HotelReviewParam;)Lws3/q;", "Lcom/expedia/bookings/data/hotels/ReviewsAndSortAndFilter;", ProductDetailsComponentIdKt.REVIEWS_TEMPLATE_ID, "", "hotelId", "reviewId", "Ljava/util/Locale;", "targetLocale", "Lcom/expedia/bookings/data/hotels/NewReview;", "translate", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;)Lws3/q;", "Lla/c;", "Lws3/y;", "Lmd0/u40;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ReviewsNetworkDataSource {
    public static final int $stable = 8;

    @NotNull
    private final C43325c apolloClient;

    @NotNull
    private final ContextInput contextInput;

    @NotNull
    private final AbstractC80857y observeOn;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final AbstractC80857y subscribeOn;

    public ReviewsNetworkDataSource(@NotNull C43325c apolloClient, @NotNull AbstractC80857y observeOn, @NotNull AbstractC80857y subscribeOn, @NotNull ContextInput contextInput, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.apolloClient = apolloClient;
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
        this.contextInput = contextInput;
        this.stringSource = stringSource;
    }

    private final PropertyReviewFiltersInput getFilterInput(HotelReviewParam reviewsParams) {
        return new PropertyReviewFiltersInput(null, null, null, null, null, null, null, null, null, null, null, null, AbstractC46506w0.INSTANCE.m146519c(reviewsParams.getFilters()), null, 12287, null);
    }

    private final PaginationInput getPaginationInput(HotelReviewParam reviewsParams) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new PaginationInput(companion.m146519c(Integer.valueOf(reviewsParams.getNumReviewsPerPage())), companion.m146519c(Integer.valueOf(reviewsParams.getPageNumber() * reviewsParams.getNumReviewsPerPage())));
    }

    private final List<HttpHeader> getRequestHeaders() {
        return C41062e.m123518e(new HttpHeader("x-page-id", Constants.PAGE_SITE_HOTELS_INFO_SITE_HEADER_VALUE));
    }

    @NotNull
    public final AbstractC80849q<EGResult<ReviewsAndSortAndFilter>> reviews(@NotNull final HotelReviewParam reviewsParams) {
        Intrinsics.checkNotNullParameter(reviewsParams, "reviewsParams");
        InterfaceC5604i interfaceC5604iM136642k = ((C43323a) C68114o.m213793f(this.apolloClient.m136657x(new AndroidPropertyReviewsQuery(this.contextInput, reviewsParams.getProductId(), getPaginationInput(reviewsParams), AbstractC46506w0.INSTANCE.m146519c(getFilterInput(reviewsParams)))), EnumC68109j.f272421g)).m136640i(getRequestHeaders()).m136642k();
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        AbstractC80849q<EGResult<ReviewsAndSortAndFilter>> abstractC80849qStartWithItem = C28469j.m84801c(interfaceC5604iM136642k, C28472m.m84811e(abstractC80857yM239500d)).m255809t().observeOn(this.observeOn).subscribeOn(this.subscribeOn).map(new InterfaceC88525o() { // from class: com.expedia.hotels.reviews.repository.ReviewsNetworkDataSource.reviews.1
            @Override // zs3.InterfaceC88525o
            public final EGResult<ReviewsAndSortAndFilter> apply(C46469e<AndroidPropertyReviewsQuery.Data> responseData) {
                AndroidPropertyReviewsQuery.PropertyInfo cVarM179534a;
                AndroidPropertyReviewsQuery.ReviewInfo dVarM179535a;
                Intrinsics.checkNotNullParameter(responseData, "responseData");
                AndroidPropertyReviewsQuery.Data bVar = (AndroidPropertyReviewsQuery.Data) responseData.data;
                PropertyReviews propertyReviewsM179536a = (bVar == null || (cVarM179534a = bVar.getPropertyInfo()) == null || (dVarM179535a = cVarM179534a.getReviewInfo()) == null) ? null : dVarM179535a.getPropertyReviews();
                if (propertyReviewsM179536a != null) {
                    return new EGResult.Success(HotelReviewsInfoExtensionKt.toHotelReviewsAndSNFResponse(propertyReviewsM179536a, reviewsParams.getProductId()));
                }
                Throwable th4 = responseData.exception;
                if (th4 == null) {
                    th4 = new Throwable("Null data received");
                }
                return new EGResult.Error(null, th4);
            }
        }).onErrorReturn(new InterfaceC88525o() { // from class: com.expedia.hotels.reviews.repository.ReviewsNetworkDataSource.reviews.2
            @Override // zs3.InterfaceC88525o
            public final EGResult<ReviewsAndSortAndFilter> apply(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                return new EGResult.Error(null, error);
            }
        }).startWithItem(new EGResult.Loading(null));
        Intrinsics.checkNotNullExpressionValue(abstractC80849qStartWithItem, "startWithItem(...)");
        return abstractC80849qStartWithItem;
    }

    @NotNull
    public final AbstractC80849q<EGResult<HotelReviewsScreenResponse>> reviewsScreenData(@NotNull HotelReviewParam reviewsParams) {
        Intrinsics.checkNotNullParameter(reviewsParams, "reviewsParams");
        InterfaceC5604i interfaceC5604iM136642k = ((C43323a) C68114o.m213793f(this.apolloClient.m136657x(new AndroidPropertyReviewsInfoQuery(this.contextInput, reviewsParams.getProductId(), getPaginationInput(reviewsParams), null, 8, null)), EnumC68109j.f272421g)).m136640i(getRequestHeaders()).m136642k();
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        AbstractC80849q<EGResult<HotelReviewsScreenResponse>> abstractC80849qStartWithItem = C28469j.m84801c(interfaceC5604iM136642k, C28472m.m84811e(abstractC80857yM239500d)).m255809t().observeOn(this.observeOn).subscribeOn(this.subscribeOn).map(new InterfaceC88525o() { // from class: com.expedia.hotels.reviews.repository.ReviewsNetworkDataSource.reviewsScreenData.1
            @Override // zs3.InterfaceC88525o
            public final EGResult<HotelReviewsScreenResponse> apply(C46469e<AndroidPropertyReviewsInfoQuery.Data> responseData) {
                AndroidPropertyReviewsInfoQuery.PropertyInfo cVarM179522a;
                Intrinsics.checkNotNullParameter(responseData, "responseData");
                AndroidPropertyReviewsInfoQuery.Data bVar = (AndroidPropertyReviewsInfoQuery.Data) responseData.data;
                AndroidPropertyReviewsInfoQuery.ReviewInfo dVarM179523a = (bVar == null || (cVarM179522a = bVar.getPropertyInfo()) == null) ? null : cVarM179522a.getReviewInfo();
                if (dVarM179523a != null) {
                    return new EGResult.Success(HotelReviewsInfoExtensionKt.toHotelReviewScreenResponse(dVarM179523a, C41063f.m123530q(ReviewsNetworkDataSource.this.stringSource.fetch(C10001R.string.review_disclaimer_more_info), ReviewsNetworkDataSource.this.stringSource.fetch(C10001R.string.close_dialog))));
                }
                Throwable th4 = responseData.exception;
                if (th4 == null) {
                    th4 = new Throwable("Null data received");
                }
                return new EGResult.Error(null, th4);
            }
        }).onErrorReturn(new InterfaceC88525o() { // from class: com.expedia.hotels.reviews.repository.ReviewsNetworkDataSource.reviewsScreenData.2
            @Override // zs3.InterfaceC88525o
            public final EGResult<HotelReviewsScreenResponse> apply(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                return new EGResult.Error(null, error);
            }
        }).startWithItem(new EGResult.Loading(null));
        Intrinsics.checkNotNullExpressionValue(abstractC80849qStartWithItem, "startWithItem(...)");
        return abstractC80849qStartWithItem;
    }

    @NotNull
    public final AbstractC80849q<EGResult<NewReview>> translate(@NotNull final String hotelId, @NotNull String reviewId, @NotNull Locale targetLocale) {
        Intrinsics.checkNotNullParameter(hotelId, "hotelId");
        Intrinsics.checkNotNullParameter(reviewId, "reviewId");
        Intrinsics.checkNotNullParameter(targetLocale, "targetLocale");
        InterfaceC5604i interfaceC5604iM136642k = ((C43323a) C68114o.m213793f(this.apolloClient.m136657x(new AndroidPropertyTranslateReviewQuery(this.contextInput, hotelId, reviewId, AbstractC46506w0.INSTANCE.m146519c(targetLocale.toString()))), EnumC68109j.f272421g)).m136640i(getRequestHeaders()).m136642k();
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        AbstractC80849q<EGResult<NewReview>> abstractC80849qStartWithItem = C28469j.m84801c(interfaceC5604iM136642k, C28472m.m84811e(abstractC80857yM239500d)).m255809t().observeOn(this.observeOn).subscribeOn(this.subscribeOn).map(new InterfaceC88525o() { // from class: com.expedia.hotels.reviews.repository.ReviewsNetworkDataSource.translate.1
            @Override // zs3.InterfaceC88525o
            public final EGResult<NewReview> apply(C46469e<AndroidPropertyTranslateReviewQuery.Data> responseData) {
                AndroidPropertyTranslateReviewQuery.PropertyInfo cVarM25995a;
                AndroidPropertyTranslateReviewQuery.Review dVarM25996a;
                PropertyReview propertyReviewM25997a;
                Intrinsics.checkNotNullParameter(responseData, "responseData");
                AndroidPropertyTranslateReviewQuery.Data bVar = (AndroidPropertyTranslateReviewQuery.Data) responseData.data;
                NewReview newReview = (bVar == null || (cVarM25995a = bVar.getPropertyInfo()) == null || (dVarM25996a = cVarM25995a.getReview()) == null || (propertyReviewM25997a = dVarM25996a.getPropertyReview()) == null) ? null : HotelReviewsInfoExtensionKt.toNewReview(propertyReviewM25997a, hotelId);
                if (newReview != null) {
                    return new EGResult.Success(newReview);
                }
                Throwable th4 = responseData.exception;
                if (th4 == null) {
                    th4 = new Throwable("Null data received");
                }
                return new EGResult.Error(null, th4);
            }
        }).onErrorReturn(new InterfaceC88525o() { // from class: com.expedia.hotels.reviews.repository.ReviewsNetworkDataSource.translate.2
            @Override // zs3.InterfaceC88525o
            public final EGResult<NewReview> apply(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                return new EGResult.Error(null, error);
            }
        }).startWithItem(new EGResult.Loading(null));
        Intrinsics.checkNotNullExpressionValue(abstractC80849qStartWithItem, "startWithItem(...)");
        return abstractC80849qStartWithItem;
    }
}
