package com.expedia.hotels.reviews.viewmodel;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.AbstractC4086d1;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.hotels.FilterEmptyData;
import com.expedia.bookings.data.hotels.HotelReviewsScreenResponse;
import com.expedia.bookings.data.hotels.NewReview;
import com.expedia.bookings.data.hotels.ReviewsAndSortAndFilter;
import com.expedia.bookings.data.hotels.SortAndFilter;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.reviews.HotelReviewParam;
import com.expedia.bookings.reviews.dagger.scopes.ReviewsScope;
import com.expedia.bookings.reviews.recycler.adapter.item.ReviewsAdapterItem;
import com.expedia.bookings.reviews.recycler.adapter.item.ReviewsRecyclerAdapter;
import com.expedia.bookings.reviews.recycler.adapter.item.filter.ReviewsFilterMapper;
import com.expedia.bookings.reviews.repository.ReviewsRepository;
import com.expedia.bookings.reviews.tracking.ReviewsTracking;
import com.expedia.bookings.reviews.viewmodel.ReviewsActivityViewModel;
import com.expedia.bookings.utils.NetworkError;
import com.expedia.bookings.utils.RetrofitUtils;
import com.expedia.cars.utils.Navigation;
import com.expedia.productdetails.template.ProductDetailsComponentIdKt;
import com.expediagroup.egds.tokens.C18515R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC7552q;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: HotelsReviewActivityViewModelImpl.kt */
@ReviewsScope
@Metadata(m122959d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 Z2\u00020\u00012\u00020\u0002:\u0001ZB1\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u0004\u0018\u00010\u00142\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010!\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u001bH\u0014¢\u0006\u0004\b(\u0010\u001dJ\u0019\u0010+\u001a\u00020\u001b2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,J\u0019\u0010.\u001a\u00020\u001b2\b\u0010-\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b.\u0010,J'\u00102\u001a\u00020\u001b2\u000e\b\u0002\u0010/\u001a\b\u0012\u0004\u0012\u00020)0\u000f2\b\b\u0002\u00101\u001a\u000200¢\u0006\u0004\b2\u00103R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u00104R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u00105\u001a\u0004\b6\u00107R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00108R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00109R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010:R\u0014\u0010<\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010?\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010A\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR%\u0010F\u001a\u0010\u0012\f\u0012\n E*\u0004\u0018\u00010D0D0C8\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR%\u0010K\u001a\u0010\u0012\f\u0012\n E*\u0004\u0018\u00010J0J0C8\u0006¢\u0006\f\n\u0004\bK\u0010G\u001a\u0004\bL\u0010IR%\u0010M\u001a\u0010\u0012\f\u0012\n E*\u0004\u0018\u00010\u001b0\u001b0C8\u0006¢\u0006\f\n\u0004\bM\u0010G\u001a\u0004\bN\u0010IR%\u0010O\u001a\u0010\u0012\f\u0012\n E*\u0004\u0018\u00010\u001b0\u001b0C8\u0006¢\u0006\f\n\u0004\bO\u0010G\u001a\u0004\bP\u0010IR%\u0010Q\u001a\u0010\u0012\f\u0012\n E*\u0004\u0018\u00010\u001b0\u001b0C8\u0006¢\u0006\f\n\u0004\bQ\u0010G\u001a\u0004\bR\u0010IR(\u0010S\u001a\u0010\u0012\f\u0012\n E*\u0004\u0018\u00010\u001b0\u001b0C8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bS\u0010G\u001a\u0004\bT\u0010IR(\u0010U\u001a\u0010\u0012\f\u0012\n E*\u0004\u0018\u00010\u001b0\u001b0C8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bU\u0010G\u001a\u0004\bV\u0010IR\u0014\u0010X\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010Y¨\u0006["}, m122960d2 = {"Lcom/expedia/hotels/reviews/viewmodel/HotelsReviewActivityViewModelImpl;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/reviews/viewmodel/ReviewsActivityViewModel;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/reviews/recycler/adapter/item/ReviewsRecyclerAdapter;", "adapter", "Lcom/expedia/bookings/reviews/repository/ReviewsRepository;", "reviewsRepository", "Lcom/expedia/bookings/reviews/recycler/adapter/item/filter/ReviewsFilterMapper;", "reviewsFilterMapper", "Lcom/expedia/bookings/reviews/tracking/ReviewsTracking;", "reviewsTracking", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/reviews/recycler/adapter/item/ReviewsRecyclerAdapter;Lcom/expedia/bookings/reviews/repository/ReviewsRepository;Lcom/expedia/bookings/reviews/recycler/adapter/item/filter/ReviewsFilterMapper;Lcom/expedia/bookings/reviews/tracking/ReviewsTracking;)V", "", "Lcom/expedia/bookings/data/hotels/SortAndFilter;", "sortAndFilter", "Lcom/expedia/bookings/data/hotels/NewReview;", ProductDetailsComponentIdKt.REVIEWS_TEMPLATE_ID, "Lcom/expedia/bookings/reviews/recycler/adapter/item/ReviewsAdapterItem;", "getFiltersAndReviews", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "getFilterPill", "(Ljava/util/List;)Lcom/expedia/bookings/reviews/recycler/adapter/item/ReviewsAdapterItem;", "createOverFilteringEmptyState", "()Lcom/expedia/bookings/reviews/recycler/adapter/item/ReviewsAdapterItem;", "", "setRetryEmptyState", "()V", "setRetryScreenEmptyState", "", "e", "handleTrackingError", "(Ljava/lang/Throwable;)V", "Landroidx/recyclerview/widget/LinearLayoutManager;", "linearLayoutManager", "Lc53/q;", "getScrollListener", "(Landroidx/recyclerview/widget/LinearLayoutManager;)Lc53/q;", "onCleared", "", "hotelId", "fetchHotelReviewsScreenData", "(Ljava/lang/String;)V", "activityId", "fetchLXReviewsScreenData", "filters", "", "pageNumber", "fetchMoreReviews", "(Ljava/util/List;I)V", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/reviews/recycler/adapter/item/ReviewsRecyclerAdapter;", "getAdapter", "()Lcom/expedia/bookings/reviews/recycler/adapter/item/ReviewsRecyclerAdapter;", "Lcom/expedia/bookings/reviews/repository/ReviewsRepository;", "Lcom/expedia/bookings/reviews/recycler/adapter/item/filter/ReviewsFilterMapper;", "Lcom/expedia/bookings/reviews/tracking/ReviewsTracking;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Lcom/expedia/bookings/reviews/HotelReviewParam;", Navigation.CAR_SEARCH_PARAMS, "Lcom/expedia/bookings/reviews/HotelReviewParam;", "paginationListener", "Lc53/q;", "Lvt3/b;", "Lcom/expedia/bookings/data/hotels/HotelReviewsScreenResponse;", "kotlin.jvm.PlatformType", "reviewsScreenResponseObservable", "Lvt3/b;", "getReviewsScreenResponseObservable", "()Lvt3/b;", "Lcom/expedia/bookings/data/hotels/ReviewsAndSortAndFilter;", "reviewsAndSortAndFilterObservable", "getReviewsAndSortAndFilterObservable", "errorRetryFilteredReviews", "getErrorRetryFilteredReviews", "errorClearAllFilters", "getErrorClearAllFilters", "errorRetryEmptyScreen", "getErrorRetryEmptyScreen", "showLoaderObservable", "getShowLoaderObservable", "hideLoaderObservable", "getHideLoaderObservable", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "pageUsableData", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "Companion", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelsReviewActivityViewModelImpl extends AbstractC4086d1 implements ReviewsActivityViewModel {

    @NotNull
    private static final String NO_NETWORK = "No Network";

    @NotNull
    private static final String REVIEWS_OVERFILTERING = "Review Overfiltering";

    @NotNull
    private static final String SERVER_ERROR = "Server Error";

    @NotNull
    private final ReviewsRecyclerAdapter adapter;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final C78332b<Unit> errorClearAllFilters;

    @NotNull
    private final C78332b<Unit> errorRetryEmptyScreen;

    @NotNull
    private final C78332b<Unit> errorRetryFilteredReviews;

    @NotNull
    private final C78332b<Unit> hideLoaderObservable;

    @NotNull
    private final PageUsableData pageUsableData;
    private AbstractC7552q paginationListener;
    private HotelReviewParam params;

    @NotNull
    private final C78332b<ReviewsAndSortAndFilter> reviewsAndSortAndFilterObservable;

    @NotNull
    private final ReviewsFilterMapper reviewsFilterMapper;

    @NotNull
    private final ReviewsRepository reviewsRepository;

    @NotNull
    private final C78332b<HotelReviewsScreenResponse> reviewsScreenResponseObservable;

    @NotNull
    private final ReviewsTracking reviewsTracking;

    @NotNull
    private final C78332b<Unit> showLoaderObservable;

    @NotNull
    private final StringSource stringSource;
    public static final int $stable = 8;

    public HotelsReviewActivityViewModelImpl(@NotNull StringSource stringSource, @NotNull ReviewsRecyclerAdapter adapter, @NotNull ReviewsRepository reviewsRepository, @NotNull ReviewsFilterMapper reviewsFilterMapper, @NotNull ReviewsTracking reviewsTracking) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(reviewsRepository, "reviewsRepository");
        Intrinsics.checkNotNullParameter(reviewsFilterMapper, "reviewsFilterMapper");
        Intrinsics.checkNotNullParameter(reviewsTracking, "reviewsTracking");
        this.stringSource = stringSource;
        this.adapter = adapter;
        this.reviewsRepository = reviewsRepository;
        this.reviewsFilterMapper = reviewsFilterMapper;
        this.reviewsTracking = reviewsTracking;
        C83961b c83961b = new C83961b();
        this.compositeDisposable = c83961b;
        C78332b<HotelReviewsScreenResponse> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.reviewsScreenResponseObservable = c78332bM246056c;
        C78332b<ReviewsAndSortAndFilter> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.reviewsAndSortAndFilterObservable = c78332bM246056c2;
        C78332b<Unit> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.errorRetryFilteredReviews = c78332bM246056c3;
        C78332b<Unit> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.errorClearAllFilters = c78332bM246056c4;
        C78332b<Unit> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.errorRetryEmptyScreen = c78332bM246056c5;
        C78332b<Unit> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.showLoaderObservable = c78332bM246056c6;
        C78332b<Unit> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.hideLoaderObservable = c78332bM246056c7;
        this.pageUsableData = new PageUsableData();
        InterfaceC83962c interfaceC83962cSubscribe = c78332bM246056c.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.reviews.viewmodel.HotelsReviewActivityViewModelImpl.1
            @Override // zs3.InterfaceC88517g
            public final void accept(HotelReviewsScreenResponse hotelReviewsScreenResponse) {
                HotelReviewParam hotelReviewParam = HotelsReviewActivityViewModelImpl.this.params;
                if (hotelReviewParam == null) {
                    Intrinsics.m123828w(Navigation.CAR_SEARCH_PARAMS);
                    hotelReviewParam = null;
                }
                hotelReviewParam.setTotalReviewsCount(hotelReviewsScreenResponse.getReviewsCount());
                ArrayList arrayList = new ArrayList();
                arrayList.add(new ReviewsAdapterItem.Header(hotelReviewsScreenResponse.getHeaderData()));
                arrayList.addAll(HotelsReviewActivityViewModelImpl.this.getFiltersAndReviews(hotelReviewsScreenResponse.getSortAndFilter(), hotelReviewsScreenResponse.getReviews()));
                HotelsReviewActivityViewModelImpl.this.getAdapter().setData(arrayList);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, c83961b);
        InterfaceC83962c interfaceC83962cSubscribe2 = c78332bM246056c2.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.reviews.viewmodel.HotelsReviewActivityViewModelImpl.2
            @Override // zs3.InterfaceC88517g
            public final void accept(ReviewsAndSortAndFilter reviewsAndSortAndFilter) {
                HotelReviewParam hotelReviewParam = HotelsReviewActivityViewModelImpl.this.params;
                HotelReviewParam hotelReviewParam2 = null;
                if (hotelReviewParam == null) {
                    Intrinsics.m123828w(Navigation.CAR_SEARCH_PARAMS);
                    hotelReviewParam = null;
                }
                hotelReviewParam.setTotalReviewsCount(reviewsAndSortAndFilter.getReviewsCount());
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(HotelsReviewActivityViewModelImpl.this.getFiltersAndReviews(reviewsAndSortAndFilter.getSortAndFilter(), reviewsAndSortAndFilter.getReviews()));
                ReviewsRecyclerAdapter adapter2 = HotelsReviewActivityViewModelImpl.this.getAdapter();
                HotelReviewParam hotelReviewParam3 = HotelsReviewActivityViewModelImpl.this.params;
                if (hotelReviewParam3 == null) {
                    Intrinsics.m123828w(Navigation.CAR_SEARCH_PARAMS);
                } else {
                    hotelReviewParam2 = hotelReviewParam3;
                }
                adapter2.setFilteredReviews(arrayList, hotelReviewParam2.isPaginationCall());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, c83961b);
        InterfaceC83962c interfaceC83962cSubscribe3 = reviewsFilterMapper.getMakeFiltersCall().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.reviews.viewmodel.HotelsReviewActivityViewModelImpl.3
            @Override // zs3.InterfaceC88517g
            public final void accept(List<String> list) {
                HotelsReviewActivityViewModelImpl hotelsReviewActivityViewModelImpl = HotelsReviewActivityViewModelImpl.this;
                Intrinsics.m123812g(list);
                HotelsReviewActivityViewModelImpl.fetchMoreReviews$default(hotelsReviewActivityViewModelImpl, list, 0, 2, null);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, c83961b);
        InterfaceC83962c interfaceC83962cSubscribe4 = c78332bM246056c3.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.reviews.viewmodel.HotelsReviewActivityViewModelImpl.4
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                HotelsReviewActivityViewModelImpl hotelsReviewActivityViewModelImpl = HotelsReviewActivityViewModelImpl.this;
                HotelReviewParam hotelReviewParam = hotelsReviewActivityViewModelImpl.params;
                if (hotelReviewParam == null) {
                    Intrinsics.m123828w(Navigation.CAR_SEARCH_PARAMS);
                    hotelReviewParam = null;
                }
                HotelsReviewActivityViewModelImpl.fetchMoreReviews$default(hotelsReviewActivityViewModelImpl, hotelReviewParam.getFilters(), 0, 2, null);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe4, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe4, c83961b);
        InterfaceC83962c interfaceC83962cSubscribe5 = c78332bM246056c5.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.reviews.viewmodel.HotelsReviewActivityViewModelImpl.5
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                HotelsReviewActivityViewModelImpl.this.getAdapter().setData(C41063f.m123527n());
                HotelsReviewActivityViewModelImpl hotelsReviewActivityViewModelImpl = HotelsReviewActivityViewModelImpl.this;
                HotelReviewParam hotelReviewParam = hotelsReviewActivityViewModelImpl.params;
                if (hotelReviewParam == null) {
                    Intrinsics.m123828w(Navigation.CAR_SEARCH_PARAMS);
                    hotelReviewParam = null;
                }
                hotelsReviewActivityViewModelImpl.fetchHotelReviewsScreenData(hotelReviewParam.getProductId());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe5, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe5, c83961b);
        InterfaceC83962c interfaceC83962cSubscribe6 = c78332bM246056c4.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.reviews.viewmodel.HotelsReviewActivityViewModelImpl.6
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                HotelsReviewActivityViewModelImpl.this.reviewsTracking.trackFilterClearAll();
                HotelsReviewActivityViewModelImpl.fetchMoreReviews$default(HotelsReviewActivityViewModelImpl.this, null, 0, 3, null);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe6, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe6, c83961b);
    }

    private final ReviewsAdapterItem createOverFilteringEmptyState() {
        return new ReviewsAdapterItem.FilterEmptyState(new FilterEmptyData(C18515R.drawable.icon__search, this.stringSource.fetch(C10001R.string.error_overfiltering), this.stringSource.fetch(C10001R.string.clear_filters), this.errorClearAllFilters));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void fetchMoreReviews$default(HotelsReviewActivityViewModelImpl hotelsReviewActivityViewModelImpl, List list, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            list = C41063f.m123527n();
        }
        if ((i15 & 2) != 0) {
            i14 = 0;
        }
        hotelsReviewActivityViewModelImpl.fetchMoreReviews(list, i14);
    }

    private final ReviewsAdapterItem getFilterPill(List<SortAndFilter> sortAndFilter) {
        SortAndFilter sortAndFilter2 = (SortAndFilter) CollectionsKt.firstOrNull(sortAndFilter);
        if (sortAndFilter2 == null) {
            return null;
        }
        ReviewsAdapterItem.Filters filters = new ReviewsAdapterItem.Filters(sortAndFilter2);
        this.reviewsFilterMapper.setFilterResponse(sortAndFilter2);
        return filters;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<ReviewsAdapterItem> getFiltersAndReviews(List<SortAndFilter> sortAndFilter, List<NewReview> reviews) {
        ArrayList arrayList = new ArrayList();
        HotelReviewParam hotelReviewParam = this.params;
        if (hotelReviewParam == null) {
            Intrinsics.m123828w(Navigation.CAR_SEARCH_PARAMS);
            hotelReviewParam = null;
        }
        if (!hotelReviewParam.isPaginationCall()) {
            ReviewsAdapterItem filterPill = getFilterPill(sortAndFilter);
            if (filterPill != null) {
                arrayList.add(filterPill);
            }
            if (reviews.isEmpty()) {
                this.reviewsTracking.trackReviewsErrors(REVIEWS_OVERFILTERING);
                arrayList.add(createOverFilteringEmptyState());
            }
        }
        if (!reviews.isEmpty()) {
            Iterator<T> it = reviews.iterator();
            while (it.hasNext()) {
                arrayList.add(new ReviewsAdapterItem.Row((NewReview) it.next()));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleTrackingError(Throwable e14) {
        if (RetrofitUtils.getNetworkError(e14) instanceof NetworkError.NoInternet) {
            this.reviewsTracking.trackReviewsErrors(NO_NETWORK);
        } else {
            this.reviewsTracking.trackReviewsErrors(SERVER_ERROR);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setRetryEmptyState() {
        getAdapter().setFilterEmptyState(new ReviewsAdapterItem.FilterEmptyState(new FilterEmptyData(C18515R.drawable.icon__warning, this.stringSource.fetch(C10001R.string.error_technical_issue), this.stringSource.fetch(C10001R.string.retry), this.errorRetryFilteredReviews)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setRetryScreenEmptyState() {
        getAdapter().setFilterEmptyState(new ReviewsAdapterItem.ScreenEmptyState(new FilterEmptyData(C18515R.drawable.icon__warning, this.stringSource.fetch(C10001R.string.error_technical_issue), this.stringSource.fetch(C10001R.string.retry), this.errorRetryEmptyScreen)));
    }

    @Override // com.expedia.bookings.reviews.viewmodel.ReviewsActivityViewModel
    public void fetchHotelReviewsScreenData(String hotelId) {
        if (hotelId == null || StringsKt.m130339n0(hotelId)) {
            return;
        }
        this.pageUsableData.markPageLoadStarted(System.currentTimeMillis());
        HotelReviewParam hotelReviewParam = new HotelReviewParam(hotelId, 0, 25, null, 0, 24, null);
        this.params = hotelReviewParam;
        InterfaceC83962c interfaceC83962cSubscribe = this.reviewsRepository.reviewsScreenData(hotelReviewParam).subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.reviews.viewmodel.HotelsReviewActivityViewModelImpl.fetchHotelReviewsScreenData.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // zs3.InterfaceC88517g
            public final void accept(EGResult<HotelReviewsScreenResponse> resp) {
                Intrinsics.checkNotNullParameter(resp, "resp");
                if (resp instanceof EGResult.Success) {
                    HotelsReviewActivityViewModelImpl.this.getHideLoaderObservable().onNext(Unit.f159932a);
                    HotelsReviewActivityViewModelImpl.this.getReviewsScreenResponseObservable().onNext(((EGResult.Success) resp).getData());
                    HotelsReviewActivityViewModelImpl.this.pageUsableData.markAllViewsLoaded(System.currentTimeMillis());
                    HotelsReviewActivityViewModelImpl.this.reviewsTracking.trackReviewsScreenLoad(HotelsReviewActivityViewModelImpl.this.pageUsableData);
                    return;
                }
                if (resp instanceof EGResult.Loading) {
                    HotelsReviewActivityViewModelImpl.this.getShowLoaderObservable().onNext(Unit.f159932a);
                } else {
                    if (!(resp instanceof EGResult.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    HotelsReviewActivityViewModelImpl.this.handleTrackingError(((EGResult.Error) resp).getThrowable());
                    HotelsReviewActivityViewModelImpl.this.getHideLoaderObservable().onNext(Unit.f159932a);
                    HotelsReviewActivityViewModelImpl.this.setRetryScreenEmptyState();
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    public final void fetchMoreReviews(@NotNull List<String> filters, int pageNumber) {
        Intrinsics.checkNotNullParameter(filters, "filters");
        HotelReviewParam hotelReviewParam = this.params;
        HotelReviewParam hotelReviewParam2 = null;
        if (hotelReviewParam == null) {
            Intrinsics.m123828w(Navigation.CAR_SEARCH_PARAMS);
            hotelReviewParam = null;
        }
        String productId = hotelReviewParam.getProductId();
        HotelReviewParam hotelReviewParam3 = this.params;
        if (hotelReviewParam3 == null) {
            Intrinsics.m123828w(Navigation.CAR_SEARCH_PARAMS);
        } else {
            hotelReviewParam2 = hotelReviewParam3;
        }
        final HotelReviewParam hotelReviewParam4 = new HotelReviewParam(productId, pageNumber, 25, filters, hotelReviewParam2.getTotalReviewsCount());
        this.params = hotelReviewParam4;
        this.compositeDisposable.mo25118a(this.reviewsRepository.reviews(hotelReviewParam4).subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.reviews.viewmodel.HotelsReviewActivityViewModelImpl.fetchMoreReviews.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // zs3.InterfaceC88517g
            public final void accept(EGResult<ReviewsAndSortAndFilter> resp) {
                Intrinsics.checkNotNullParameter(resp, "resp");
                AbstractC7552q abstractC7552q = null;
                if (resp instanceof EGResult.Success) {
                    HotelsReviewActivityViewModelImpl.this.getAdapter().removeListLoader();
                    AbstractC7552q abstractC7552q2 = HotelsReviewActivityViewModelImpl.this.paginationListener;
                    if (abstractC7552q2 == null) {
                        Intrinsics.m123828w("paginationListener");
                    } else {
                        abstractC7552q = abstractC7552q2;
                    }
                    abstractC7552q.setAdditionalItemsAddedCount(0);
                    HotelsReviewActivityViewModelImpl.this.getReviewsAndSortAndFilterObservable().onNext(((EGResult.Success) resp).getData());
                    return;
                }
                if (resp instanceof EGResult.Loading) {
                    if (!hotelReviewParam4.isPaginationCall()) {
                        HotelsReviewActivityViewModelImpl.this.getAdapter().setFilterEmptyState(null);
                        AbstractC7552q abstractC7552q3 = HotelsReviewActivityViewModelImpl.this.paginationListener;
                        if (abstractC7552q3 == null) {
                            Intrinsics.m123828w("paginationListener");
                            abstractC7552q3 = null;
                        }
                        abstractC7552q3.resetState();
                    }
                    HotelsReviewActivityViewModelImpl.this.getAdapter().addListLoader();
                    AbstractC7552q abstractC7552q4 = HotelsReviewActivityViewModelImpl.this.paginationListener;
                    if (abstractC7552q4 == null) {
                        Intrinsics.m123828w("paginationListener");
                    } else {
                        abstractC7552q = abstractC7552q4;
                    }
                    abstractC7552q.setAdditionalItemsAddedCount(1);
                    return;
                }
                if (!(resp instanceof EGResult.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                HotelsReviewActivityViewModelImpl.this.handleTrackingError(((EGResult.Error) resp).getThrowable());
                HotelsReviewActivityViewModelImpl.this.getAdapter().removeListLoader();
                AbstractC7552q abstractC7552q5 = HotelsReviewActivityViewModelImpl.this.paginationListener;
                if (abstractC7552q5 == null) {
                    Intrinsics.m123828w("paginationListener");
                    abstractC7552q5 = null;
                }
                abstractC7552q5.setAdditionalItemsAddedCount(0);
                AbstractC7552q abstractC7552q6 = HotelsReviewActivityViewModelImpl.this.paginationListener;
                if (abstractC7552q6 == null) {
                    Intrinsics.m123828w("paginationListener");
                } else {
                    abstractC7552q = abstractC7552q6;
                }
                abstractC7552q.restoreState(hotelReviewParam4.getPageNumber() - 1, HotelsReviewActivityViewModelImpl.this.getAdapter().getItemCount());
                if (hotelReviewParam4.isPaginationCall()) {
                    return;
                }
                HotelsReviewActivityViewModelImpl.this.setRetryEmptyState();
            }
        }));
    }

    @Override // com.expedia.bookings.reviews.viewmodel.ReviewsActivityViewModel
    @NotNull
    public ReviewsRecyclerAdapter getAdapter() {
        return this.adapter;
    }

    @NotNull
    public final C78332b<Unit> getErrorClearAllFilters() {
        return this.errorClearAllFilters;
    }

    @NotNull
    public final C78332b<Unit> getErrorRetryEmptyScreen() {
        return this.errorRetryEmptyScreen;
    }

    @NotNull
    public final C78332b<Unit> getErrorRetryFilteredReviews() {
        return this.errorRetryFilteredReviews;
    }

    @Override // com.expedia.bookings.reviews.viewmodel.ReviewsActivityViewModel
    @NotNull
    public C78332b<Unit> getHideLoaderObservable() {
        return this.hideLoaderObservable;
    }

    @NotNull
    public final C78332b<ReviewsAndSortAndFilter> getReviewsAndSortAndFilterObservable() {
        return this.reviewsAndSortAndFilterObservable;
    }

    @NotNull
    public final C78332b<HotelReviewsScreenResponse> getReviewsScreenResponseObservable() {
        return this.reviewsScreenResponseObservable;
    }

    @Override // com.expedia.bookings.reviews.viewmodel.ReviewsActivityViewModel
    @NotNull
    public AbstractC7552q getScrollListener(@NotNull LinearLayoutManager linearLayoutManager) {
        Intrinsics.checkNotNullParameter(linearLayoutManager, "linearLayoutManager");
        AbstractC7552q abstractC7552q = new AbstractC7552q(linearLayoutManager) { // from class: com.expedia.hotels.reviews.viewmodel.HotelsReviewActivityViewModelImpl.getScrollListener.1
            @Override // kotlin.AbstractC7552q
            public int getTotalPages() {
                HotelReviewParam hotelReviewParam = this.params;
                if (hotelReviewParam == null) {
                    Intrinsics.m123828w(Navigation.CAR_SEARCH_PARAMS);
                    hotelReviewParam = null;
                }
                return (int) Math.ceil(hotelReviewParam.getTotalReviewsCount() / 25);
            }

            @Override // kotlin.AbstractC7552q
            public void onLoadMore(int page, int totalItemsCount, RecyclerView view) {
                HotelsReviewActivityViewModelImpl hotelsReviewActivityViewModelImpl = this;
                HotelReviewParam hotelReviewParam = hotelsReviewActivityViewModelImpl.params;
                if (hotelReviewParam == null) {
                    Intrinsics.m123828w(Navigation.CAR_SEARCH_PARAMS);
                    hotelReviewParam = null;
                }
                hotelsReviewActivityViewModelImpl.fetchMoreReviews(hotelReviewParam.getFilters(), page);
            }
        };
        this.paginationListener = abstractC7552q;
        return abstractC7552q;
    }

    @Override // com.expedia.bookings.reviews.viewmodel.ReviewsActivityViewModel
    @NotNull
    public C78332b<Unit> getShowLoaderObservable() {
        return this.showLoaderObservable;
    }

    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        super.onCleared();
        this.compositeDisposable.m264282e();
    }

    @Override // com.expedia.bookings.reviews.viewmodel.ReviewsActivityViewModel
    public void fetchLXReviewsScreenData(String activityId) {
    }
}
