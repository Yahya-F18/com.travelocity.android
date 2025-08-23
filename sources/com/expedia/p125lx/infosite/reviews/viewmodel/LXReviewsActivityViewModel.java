package com.expedia.p125lx.infosite.reviews.viewmodel;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.AbstractC4086d1;
import com.expedia.bookings.analytics.ClickAnalytics;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.hotels.DialogButton;
import com.expedia.bookings.data.hotels.FilterEmptyData;
import com.expedia.bookings.data.hotels.HeaderData;
import com.expedia.bookings.data.hotels.MoreInfo;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.extensions.ObserverExtensionsKt;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.reviews.LXReviewParam;
import com.expedia.bookings.reviews.dagger.scopes.ReviewsScope;
import com.expedia.bookings.reviews.recycler.adapter.item.ReviewsAdapterItem;
import com.expedia.bookings.reviews.recycler.adapter.item.ReviewsRecyclerAdapter;
import com.expedia.bookings.reviews.repository.ReviewsRepository;
import com.expedia.bookings.reviews.viewmodel.ReviewsActivityViewModel;
import com.expedia.cars.utils.Navigation;
import com.expedia.p125lx.common.LXUtils;
import com.expedia.p125lx.infosite.reviews.filter.LXReviewOptionValue;
import com.expedia.p125lx.infosite.reviews.filter.LXReviewsFilterMapper;
import com.expedia.p125lx.infosite.reviews.tracking.LXReviewsTracking;
import com.expedia.productdetails.template.ProductDetailsComponentIdKt;
import com.expediagroup.egds.tokens.C18515R;
import ge.EgdsActionDialog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.AbstractC7552q;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.ActivitySelectedValueInput;
import md0.PaginationInput;
import org.jetbrains.annotations.NotNull;
import p431mf.AndroidActivityDetailsActivityReviewsQuery;
import p707wk.ActivityAnalytics;
import p707wk.ActivityLinkDialogTrigger;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: LXReviewsActivityViewModel.kt */
@ReviewsScope
@Metadata(m122959d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00142\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u0019\u0010\u001d\u001a\u00020\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u00020\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b \u0010\u001eJ\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010%J%\u0010*\u001a\u00020\u00172\u0006\u0010'\u001a\u00020&2\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\u0014¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0017H\u0014¢\u0006\u0004\b,\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010-\u001a\u0004\b.\u0010/R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00100R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00101R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00102R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00103R(\u00106\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010\u00170\u0017048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R(\u0010:\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010\u00170\u0017048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u00107\u001a\u0004\b;\u00109R%\u0010<\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010\u00170\u0017048\u0006¢\u0006\f\n\u0004\b<\u00107\u001a\u0004\b=\u00109R%\u0010>\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010\u00170\u0017048\u0006¢\u0006\f\n\u0004\b>\u00107\u001a\u0004\b?\u00109R%\u0010@\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010\u000f0\u000f048\u0006¢\u0006\f\n\u0004\b@\u00107\u001a\u0004\bA\u00109R%\u0010B\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010\u000f0\u000f048\u0006¢\u0006\f\n\u0004\bB\u00107\u001a\u0004\bC\u00109R\u0016\u0010D\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010G\u001a\u00020F8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010J\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010M\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006O"}, m122960d2 = {"Lcom/expedia/lx/infosite/reviews/viewmodel/LXReviewsActivityViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/reviews/viewmodel/ReviewsActivityViewModel;", "Lcom/expedia/bookings/reviews/recycler/adapter/item/ReviewsRecyclerAdapter;", "adapter", "Lcom/expedia/bookings/reviews/repository/ReviewsRepository;", "reviewsRepository", "Lcom/expedia/lx/infosite/reviews/filter/LXReviewsFilterMapper;", "reviewsFilterMapper", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/lx/infosite/reviews/tracking/LXReviewsTracking;", "reviewsTracking", "<init>", "(Lcom/expedia/bookings/reviews/recycler/adapter/item/ReviewsRecyclerAdapter;Lcom/expedia/bookings/reviews/repository/ReviewsRepository;Lcom/expedia/lx/infosite/reviews/filter/LXReviewsFilterMapper;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/lx/infosite/reviews/tracking/LXReviewsTracking;)V", "Lmf/b$h;", "data", "Lcom/expedia/bookings/reviews/recycler/adapter/item/ReviewsAdapterItem;", "getHeader", "(Lmf/b$h;)Lcom/expedia/bookings/reviews/recycler/adapter/item/ReviewsAdapterItem;", "", "getFiltersAndReviews", "(Lmf/b$h;)Ljava/util/List;", "", "setRetryEmptyState", "()V", "setRetryScreenEmptyState", "", "hotelId", "fetchHotelReviewsScreenData", "(Ljava/lang/String;)V", "activityId", "fetchLXReviewsScreenData", "Landroidx/recyclerview/widget/LinearLayoutManager;", "linearLayoutManager", "Lc53/q;", "getScrollListener", "(Landroidx/recyclerview/widget/LinearLayoutManager;)Lc53/q;", "", "pageNumber", "Lmd0/u4;", "filtersInput", "fetchMoreReviews", "(ILjava/util/List;)V", "onCleared", "Lcom/expedia/bookings/reviews/recycler/adapter/item/ReviewsRecyclerAdapter;", "getAdapter", "()Lcom/expedia/bookings/reviews/recycler/adapter/item/ReviewsRecyclerAdapter;", "Lcom/expedia/bookings/reviews/repository/ReviewsRepository;", "Lcom/expedia/lx/infosite/reviews/filter/LXReviewsFilterMapper;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/lx/infosite/reviews/tracking/LXReviewsTracking;", "Lvt3/b;", "kotlin.jvm.PlatformType", "showLoaderObservable", "Lvt3/b;", "getShowLoaderObservable", "()Lvt3/b;", "hideLoaderObservable", "getHideLoaderObservable", "errorRetryFilteredReviews", "getErrorRetryFilteredReviews", "errorRetryEmptyScreen", "getErrorRetryEmptyScreen", "reviewsResponse", "getReviewsResponse", "filteredReviewsResponse", "getFilteredReviewsResponse", "paginationListener", "Lc53/q;", "Lcom/expedia/bookings/reviews/LXReviewParam;", Navigation.CAR_SEARCH_PARAMS, "Lcom/expedia/bookings/reviews/LXReviewParam;", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "pageUsableData", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class LXReviewsActivityViewModel extends AbstractC4086d1 implements ReviewsActivityViewModel {
    public static final int $stable = 8;

    @NotNull
    private final ReviewsRecyclerAdapter adapter;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final C78332b<Unit> errorRetryEmptyScreen;

    @NotNull
    private final C78332b<Unit> errorRetryFilteredReviews;

    @NotNull
    private final C78332b<AndroidActivityDetailsActivityReviewsQuery.Data> filteredReviewsResponse;

    @NotNull
    private final C78332b<Unit> hideLoaderObservable;

    @NotNull
    private final PageUsableData pageUsableData;
    private AbstractC7552q paginationListener;
    private LXReviewParam params;

    @NotNull
    private final LXReviewsFilterMapper reviewsFilterMapper;

    @NotNull
    private final ReviewsRepository reviewsRepository;

    @NotNull
    private final C78332b<AndroidActivityDetailsActivityReviewsQuery.Data> reviewsResponse;

    @NotNull
    private final LXReviewsTracking reviewsTracking;

    @NotNull
    private final C78332b<Unit> showLoaderObservable;

    @NotNull
    private final StringSource stringSource;

    public LXReviewsActivityViewModel(@NotNull ReviewsRecyclerAdapter adapter, @NotNull ReviewsRepository reviewsRepository, @NotNull LXReviewsFilterMapper reviewsFilterMapper, @NotNull StringSource stringSource, @NotNull LXReviewsTracking reviewsTracking) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(reviewsRepository, "reviewsRepository");
        Intrinsics.checkNotNullParameter(reviewsFilterMapper, "reviewsFilterMapper");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(reviewsTracking, "reviewsTracking");
        this.adapter = adapter;
        this.reviewsRepository = reviewsRepository;
        this.reviewsFilterMapper = reviewsFilterMapper;
        this.stringSource = stringSource;
        this.reviewsTracking = reviewsTracking;
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.showLoaderObservable = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.hideLoaderObservable = c78332bM246056c2;
        C78332b<Unit> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.errorRetryFilteredReviews = c78332bM246056c3;
        C78332b<Unit> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.errorRetryEmptyScreen = c78332bM246056c4;
        C78332b<AndroidActivityDetailsActivityReviewsQuery.Data> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.reviewsResponse = c78332bM246056c5;
        C78332b<AndroidActivityDetailsActivityReviewsQuery.Data> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.filteredReviewsResponse = c78332bM246056c6;
        this.pageUsableData = new PageUsableData();
        C83961b c83961b = new C83961b();
        this.compositeDisposable = c83961b;
        InterfaceC83962c interfaceC83962cSubscribe = c78332bM246056c5.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.reviews.viewmodel.LXReviewsActivityViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(AndroidActivityDetailsActivityReviewsQuery.Data data) {
                List<AndroidActivityDetailsActivityReviewsQuery.Tab> listM164041b;
                AndroidActivityDetailsActivityReviewsQuery.Tab tab;
                AndroidActivityDetailsActivityReviewsQuery.OnNavigationTab onNavigationTab;
                AndroidActivityDetailsActivityReviewsQuery.ClickAction clickAction;
                AndroidActivityDetailsActivityReviewsQuery.Analytics analytics;
                ActivityAnalytics activityAnalytics;
                List<AndroidActivityDetailsActivityReviewsQuery.Tab> listM164041b2;
                AndroidActivityDetailsActivityReviewsQuery.Tab tab2;
                AndroidActivityDetailsActivityReviewsQuery.OnNavigationTab onNavigationTab2;
                AndroidActivityDetailsActivityReviewsQuery.ClickAction clickAction2;
                AndroidActivityDetailsActivityReviewsQuery.Analytics analytics2;
                ActivityAnalytics activityAnalytics2;
                String total;
                LXReviewParam lXReviewParam = LXReviewsActivityViewModel.this.params;
                String referrerId = null;
                if (lXReviewParam == null) {
                    Intrinsics.m123828w(Navigation.CAR_SEARCH_PARAMS);
                    lXReviewParam = null;
                }
                AndroidActivityDetailsActivityReviewsQuery.Summary summary = data.getActivityReviews().getSummary();
                lXReviewParam.setTotalReviewsCount((summary == null || (total = summary.getTotal()) == null) ? Integer.MAX_VALUE : Integer.parseInt(total));
                ArrayList arrayList = new ArrayList();
                arrayList.add(LXReviewsActivityViewModel.this.getHeader(data));
                arrayList.addAll(LXReviewsActivityViewModel.this.getFiltersAndReviews(data));
                LXReviewsActivityViewModel.this.getAdapter().setData(arrayList);
                LXReviewsTracking lXReviewsTracking = LXReviewsActivityViewModel.this.reviewsTracking;
                AndroidActivityDetailsActivityReviewsQuery.SortTabs sortTabs = data.getActivityReviews().getSortTabs();
                String linkName = (sortTabs == null || (listM164041b2 = sortTabs.m164041b()) == null || (tab2 = (AndroidActivityDetailsActivityReviewsQuery.Tab) CollectionsKt.firstOrNull(listM164041b2)) == null || (onNavigationTab2 = tab2.getOnNavigationTab()) == null || (clickAction2 = onNavigationTab2.getClickAction()) == null || (analytics2 = clickAction2.getAnalytics()) == null || (activityAnalytics2 = analytics2.getActivityAnalytics()) == null) ? null : activityAnalytics2.getLinkName();
                if (linkName == null) {
                    linkName = "";
                }
                AndroidActivityDetailsActivityReviewsQuery.SortTabs sortTabs2 = data.getActivityReviews().getSortTabs();
                if (sortTabs2 != null && (listM164041b = sortTabs2.m164041b()) != null && (tab = (AndroidActivityDetailsActivityReviewsQuery.Tab) CollectionsKt.firstOrNull(listM164041b)) != null && (onNavigationTab = tab.getOnNavigationTab()) != null && (clickAction = onNavigationTab.getClickAction()) != null && (analytics = clickAction.getAnalytics()) != null && (activityAnalytics = analytics.getActivityAnalytics()) != null) {
                    referrerId = activityAnalytics.getReferrerId();
                }
                lXReviewsTracking.trackClickEvent(new ClickAnalytics(linkName, referrerId != null ? referrerId : ""));
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, c83961b);
        InterfaceC83962c interfaceC83962cSubscribe2 = reviewsFilterMapper.getMakeFiltersCall().subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.reviews.viewmodel.LXReviewsActivityViewModel.2
            @Override // zs3.InterfaceC88517g
            public final void accept(List<LXReviewOptionValue> list) {
                Intrinsics.m123812g(list);
                List<LXReviewOptionValue> list2 = list;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
                for (LXReviewOptionValue lXReviewOptionValue : list2) {
                    arrayList.add(new ActivitySelectedValueInput(lXReviewOptionValue.getId(), lXReviewOptionValue.getValue()));
                }
                LXReviewsActivityViewModel.this.fetchMoreReviews(0, arrayList);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, c83961b);
        InterfaceC83962c interfaceC83962cSubscribe3 = c78332bM246056c6.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.reviews.viewmodel.LXReviewsActivityViewModel.3
            @Override // zs3.InterfaceC88517g
            public final void accept(AndroidActivityDetailsActivityReviewsQuery.Data data) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(LXReviewsActivityViewModel.this.getFiltersAndReviews(data));
                ReviewsRecyclerAdapter adapter2 = LXReviewsActivityViewModel.this.getAdapter();
                LXReviewParam lXReviewParam = LXReviewsActivityViewModel.this.params;
                if (lXReviewParam == null) {
                    Intrinsics.m123828w(Navigation.CAR_SEARCH_PARAMS);
                    lXReviewParam = null;
                }
                adapter2.setFilteredReviews(arrayList, lXReviewParam.isPaginationCall());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, c83961b);
        InterfaceC83962c interfaceC83962cSubscribe4 = c78332bM246056c3.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.reviews.viewmodel.LXReviewsActivityViewModel.4
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                LXReviewsActivityViewModel lXReviewsActivityViewModel = LXReviewsActivityViewModel.this;
                LXReviewParam lXReviewParam = lXReviewsActivityViewModel.params;
                if (lXReviewParam == null) {
                    Intrinsics.m123828w(Navigation.CAR_SEARCH_PARAMS);
                    lXReviewParam = null;
                }
                lXReviewsActivityViewModel.fetchMoreReviews(0, lXReviewParam.getFilters());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe4, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe4, c83961b);
        InterfaceC83962c interfaceC83962cSubscribe5 = c78332bM246056c4.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.reviews.viewmodel.LXReviewsActivityViewModel.5
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                LXReviewsActivityViewModel.this.getAdapter().setData(C41063f.m123527n());
                LXReviewsActivityViewModel lXReviewsActivityViewModel = LXReviewsActivityViewModel.this;
                LXReviewParam lXReviewParam = lXReviewsActivityViewModel.params;
                if (lXReviewParam == null) {
                    Intrinsics.m123828w(Navigation.CAR_SEARCH_PARAMS);
                    lXReviewParam = null;
                }
                lXReviewsActivityViewModel.fetchLXReviewsScreenData(lXReviewParam.getActivityId());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe5, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe5, c83961b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0199 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0178  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.expedia.bookings.reviews.recycler.adapter.item.ReviewsAdapterItem> getFiltersAndReviews(p431mf.AndroidActivityDetailsActivityReviewsQuery.Data r20) {
        /*
            Method dump skipped, instructions count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.p125lx.infosite.reviews.viewmodel.LXReviewsActivityViewModel.getFiltersAndReviews(mf.b$h):java.util.List");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ReviewsAdapterItem getHeader(AndroidActivityDetailsActivityReviewsQuery.Data data) {
        List<DialogButton> dialogButtons$lx_release;
        AndroidActivityDetailsActivityReviewsQuery.Trigger trigger;
        ActivityLinkDialogTrigger activityLinkDialogTrigger;
        AndroidActivityDetailsActivityReviewsQuery.Dialog dialog;
        EgdsActionDialog egdsActionDialog;
        EgdsActionDialog.Footer footer;
        List<EgdsActionDialog.Button> listM87943a;
        ArrayList arrayList;
        List<AndroidActivityDetailsActivityReviewsQuery.Content> listM164030a;
        AndroidActivityDetailsActivityReviewsQuery.Content content;
        AndroidActivityDetailsActivityReviewsQuery.OnEGDSParagraph onEGDSParagraph;
        AndroidActivityDetailsActivityReviewsQuery.ActivityReviews activityReviews;
        AndroidActivityDetailsActivityReviewsQuery.Summary summary;
        AndroidActivityDetailsActivityReviewsQuery.ActivityReviews activityReviews2;
        AndroidActivityDetailsActivityReviewsQuery.Summary summary2;
        String total;
        AndroidActivityDetailsActivityReviewsQuery.ActivityReviews activityReviews3;
        AndroidActivityDetailsActivityReviewsQuery.Summary summary3;
        AndroidActivityDetailsActivityReviewsQuery.ActivityReviews activityReviews4;
        AndroidActivityDetailsActivityReviewsQuery.Summary summary4;
        AndroidActivityDetailsActivityReviewsQuery.ActivityReviews activityReviews5;
        AndroidActivityDetailsActivityReviewsQuery.Summary summary5;
        AndroidActivityDetailsActivityReviewsQuery.Disclaimer disclaimer;
        AndroidActivityDetailsActivityReviewsQuery.Dialog dialog2;
        EgdsActionDialog egdsActionDialog2;
        EgdsActionDialog.CloseAnalytics closeAnalytics;
        AndroidActivityDetailsActivityReviewsQuery.ActivityReviews activityReviews6;
        AndroidActivityDetailsActivityReviewsQuery.Summary summary6;
        AndroidActivityDetailsActivityReviewsQuery.Disclaimer disclaimer2;
        AndroidActivityDetailsActivityReviewsQuery.Trigger trigger2;
        ActivityLinkDialogTrigger activityLinkDialogTrigger2;
        ActivityLinkDialogTrigger.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics = (data == null || (activityReviews6 = data.getActivityReviews()) == null || (summary6 = activityReviews6.getSummary()) == null || (disclaimer2 = summary6.getDisclaimer()) == null || (trigger2 = disclaimer2.getTrigger()) == null || (activityLinkDialogTrigger2 = trigger2.getActivityLinkDialogTrigger()) == null || (analytics = activityLinkDialogTrigger2.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics();
        ClientSideAnalytics clientSideAnalytics2 = (data == null || (activityReviews5 = data.getActivityReviews()) == null || (summary5 = activityReviews5.getSummary()) == null || (disclaimer = summary5.getDisclaimer()) == null || (dialog2 = disclaimer.getDialog()) == null || (egdsActionDialog2 = dialog2.getEgdsActionDialog()) == null || (closeAnalytics = egdsActionDialog2.getCloseAnalytics()) == null) ? null : closeAnalytics.getClientSideAnalytics();
        AndroidActivityDetailsActivityReviewsQuery.Disclaimer disclaimer3 = (data == null || (activityReviews4 = data.getActivityReviews()) == null || (summary4 = activityReviews4.getSummary()) == null) ? null : summary4.getDisclaimer();
        String reviewRatingMessage = (data == null || (activityReviews3 = data.getActivityReviews()) == null || (summary3 = activityReviews3.getSummary()) == null) ? null : summary3.getReviewRatingMessage();
        String string = this.stringSource.template(C10001R.plurals.n_reviews_TEMPLATE, (data == null || (activityReviews2 = data.getActivityReviews()) == null || (summary2 = activityReviews2.getSummary()) == null || (total = summary2.getTotal()) == null) ? Integer.MAX_VALUE : Integer.parseInt(total)).put(ProductDetailsComponentIdKt.REVIEWS_TEMPLATE_ID, String.valueOf((data == null || (activityReviews = data.getActivityReviews()) == null || (summary = activityReviews.getSummary()) == null) ? null : summary.getTotal())).format().toString();
        String text = (disclaimer3 == null || (listM164030a = disclaimer3.m164030a()) == null || (content = (AndroidActivityDetailsActivityReviewsQuery.Content) CollectionsKt.firstOrNull(listM164030a)) == null || (onEGDSParagraph = content.getOnEGDSParagraph()) == null) ? null : onEGDSParagraph.getText();
        String linkName = clientSideAnalytics != null ? clientSideAnalytics.getLinkName() : null;
        if (linkName == null) {
            linkName = "";
        }
        String referrerId = clientSideAnalytics != null ? clientSideAnalytics.getReferrerId() : null;
        if (referrerId == null) {
            referrerId = "";
        }
        ClickAnalytics clickAnalytics = new ClickAnalytics(linkName, referrerId);
        String linkName2 = clientSideAnalytics2 != null ? clientSideAnalytics2.getLinkName() : null;
        if (linkName2 == null) {
            linkName2 = "";
        }
        String referrerId2 = clientSideAnalytics2 != null ? clientSideAnalytics2.getReferrerId() : null;
        ClickAnalytics clickAnalytics2 = new ClickAnalytics(linkName2, referrerId2 != null ? referrerId2 : "");
        if (disclaimer3 == null || (dialog = disclaimer3.getDialog()) == null || (egdsActionDialog = dialog.getEgdsActionDialog()) == null || (footer = egdsActionDialog.getFooter()) == null || (listM87943a = footer.m87943a()) == null) {
            dialogButtons$lx_release = null;
        } else {
            LXUtils lXUtils = LXUtils.INSTANCE;
            List<AndroidActivityDetailsActivityReviewsQuery.DialogAction> listM164032c = disclaimer3.m164032c();
            if (listM164032c != null) {
                List<AndroidActivityDetailsActivityReviewsQuery.DialogAction> list = listM164032c;
                arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    AndroidActivityDetailsActivityReviewsQuery.OnActivityLinkClickAction onActivityLinkClickAction = ((AndroidActivityDetailsActivityReviewsQuery.DialogAction) it.next()).getOnActivityLinkClickAction();
                    arrayList.add(onActivityLinkClickAction != null ? onActivityLinkClickAction.getLinkTagUrl() : null);
                }
            } else {
                arrayList = null;
            }
            dialogButtons$lx_release = lXUtils.toDialogButtons$lx_release(listM87943a, arrayList);
        }
        return new ReviewsAdapterItem.Header(new HeaderData(reviewRatingMessage, null, new MoreInfo(string, text, null, clickAnalytics, clickAnalytics2, dialogButtons$lx_release, (disclaimer3 == null || (trigger = disclaimer3.getTrigger()) == null || (activityLinkDialogTrigger = trigger.getActivityLinkDialogTrigger()) == null) ? null : activityLinkDialogTrigger.getAccessibility(), 4, null), null));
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
    public void fetchLXReviewsScreenData(String activityId) {
        if (activityId == null || StringsKt.m130339n0(activityId)) {
            return;
        }
        this.pageUsableData.markPageLoadStarted(System.currentTimeMillis());
        LXReviewParam lXReviewParam = new LXReviewParam(activityId, 0, 10, null, 0, 24, null);
        this.params = lXReviewParam;
        ReviewsRepository reviewsRepository = this.reviewsRepository;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(Integer.valueOf(lXReviewParam.getNumReviewsPerPage()));
        LXReviewParam lXReviewParam2 = this.params;
        if (lXReviewParam2 == null) {
            Intrinsics.m123828w(Navigation.CAR_SEARCH_PARAMS);
            lXReviewParam2 = null;
        }
        InterfaceC83962c interfaceC83962cSubscribe = ReviewsRepository.DefaultImpls.activityReviews$default(reviewsRepository, activityId, new PaginationInput(abstractC46506w0M146519c, companion.m146519c(Integer.valueOf(lXReviewParam2.getPageNumber()))), null, 4, null).subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.reviews.viewmodel.LXReviewsActivityViewModel.fetchLXReviewsScreenData.1
            @Override // zs3.InterfaceC88517g
            public final void accept(EGResult<AndroidActivityDetailsActivityReviewsQuery.Data> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (it instanceof EGResult.Success) {
                    LXReviewsActivityViewModel.this.getHideLoaderObservable().onNext(Unit.f159932a);
                    ObserverExtensionsKt.safeOnNext(LXReviewsActivityViewModel.this.getReviewsResponse(), ((EGResult.Success) it).getData());
                    LXReviewsActivityViewModel.this.pageUsableData.markAllViewsLoaded(System.currentTimeMillis());
                    LXReviewsActivityViewModel.this.reviewsTracking.trackPageLoad(LXReviewsActivityViewModel.this.pageUsableData);
                    return;
                }
                if (it instanceof EGResult.Loading) {
                    LXReviewsActivityViewModel.this.getShowLoaderObservable().onNext(Unit.f159932a);
                } else {
                    LXReviewsActivityViewModel.this.getHideLoaderObservable().onNext(Unit.f159932a);
                    LXReviewsActivityViewModel.this.setRetryScreenEmptyState();
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    public final void fetchMoreReviews(int pageNumber, List<ActivitySelectedValueInput> filtersInput) {
        LXReviewParam lXReviewParam = this.params;
        LXReviewParam lXReviewParam2 = null;
        if (lXReviewParam == null) {
            Intrinsics.m123828w(Navigation.CAR_SEARCH_PARAMS);
            lXReviewParam = null;
        }
        String activityId = lXReviewParam.getActivityId();
        List<ActivitySelectedValueInput> listM123527n = filtersInput == null ? C41063f.m123527n() : filtersInput;
        LXReviewParam lXReviewParam3 = this.params;
        if (lXReviewParam3 == null) {
            Intrinsics.m123828w(Navigation.CAR_SEARCH_PARAMS);
            lXReviewParam3 = null;
        }
        LXReviewParam lXReviewParam4 = new LXReviewParam(activityId, pageNumber, 10, listM123527n, lXReviewParam3.getTotalReviewsCount());
        this.params = lXReviewParam4;
        ReviewsRepository reviewsRepository = this.reviewsRepository;
        String activityId2 = lXReviewParam4.getActivityId();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        LXReviewParam lXReviewParam5 = this.params;
        if (lXReviewParam5 == null) {
            Intrinsics.m123828w(Navigation.CAR_SEARCH_PARAMS);
            lXReviewParam5 = null;
        }
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(Integer.valueOf(lXReviewParam5.getNumReviewsPerPage()));
        LXReviewParam lXReviewParam6 = this.params;
        if (lXReviewParam6 == null) {
            Intrinsics.m123828w(Navigation.CAR_SEARCH_PARAMS);
        } else {
            lXReviewParam2 = lXReviewParam6;
        }
        InterfaceC83962c interfaceC83962cSubscribe = reviewsRepository.activityReviews(activityId2, new PaginationInput(abstractC46506w0M146519c, companion.m146519c(Integer.valueOf(lXReviewParam2.getPageNumber()))), filtersInput).subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.reviews.viewmodel.LXReviewsActivityViewModel.fetchMoreReviews.1
            @Override // zs3.InterfaceC88517g
            public final void accept(EGResult<AndroidActivityDetailsActivityReviewsQuery.Data> resp) {
                Intrinsics.checkNotNullParameter(resp, "resp");
                LXReviewParam lXReviewParam7 = null;
                AbstractC7552q abstractC7552q = null;
                AbstractC7552q abstractC7552q2 = null;
                if (resp instanceof EGResult.Success) {
                    LXReviewsActivityViewModel.this.getAdapter().removeListLoader();
                    AbstractC7552q abstractC7552q3 = LXReviewsActivityViewModel.this.paginationListener;
                    if (abstractC7552q3 == null) {
                        Intrinsics.m123828w("paginationListener");
                    } else {
                        abstractC7552q = abstractC7552q3;
                    }
                    abstractC7552q.setAdditionalItemsAddedCount(0);
                    ObserverExtensionsKt.safeOnNext(LXReviewsActivityViewModel.this.getFilteredReviewsResponse(), ((EGResult.Success) resp).getData());
                    return;
                }
                if (resp instanceof EGResult.Loading) {
                    LXReviewParam lXReviewParam8 = LXReviewsActivityViewModel.this.params;
                    if (lXReviewParam8 == null) {
                        Intrinsics.m123828w(Navigation.CAR_SEARCH_PARAMS);
                        lXReviewParam8 = null;
                    }
                    if (!lXReviewParam8.isPaginationCall()) {
                        LXReviewsActivityViewModel.this.getAdapter().setFilterEmptyState(null);
                        AbstractC7552q abstractC7552q4 = LXReviewsActivityViewModel.this.paginationListener;
                        if (abstractC7552q4 == null) {
                            Intrinsics.m123828w("paginationListener");
                            abstractC7552q4 = null;
                        }
                        abstractC7552q4.resetState();
                    }
                    LXReviewsActivityViewModel.this.getAdapter().addListLoader();
                    AbstractC7552q abstractC7552q5 = LXReviewsActivityViewModel.this.paginationListener;
                    if (abstractC7552q5 == null) {
                        Intrinsics.m123828w("paginationListener");
                    } else {
                        abstractC7552q2 = abstractC7552q5;
                    }
                    abstractC7552q2.setAdditionalItemsAddedCount(1);
                    return;
                }
                if (!(resp instanceof EGResult.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                LXReviewsActivityViewModel.this.getAdapter().removeListLoader();
                AbstractC7552q abstractC7552q6 = LXReviewsActivityViewModel.this.paginationListener;
                if (abstractC7552q6 == null) {
                    Intrinsics.m123828w("paginationListener");
                    abstractC7552q6 = null;
                }
                abstractC7552q6.setAdditionalItemsAddedCount(0);
                AbstractC7552q abstractC7552q7 = LXReviewsActivityViewModel.this.paginationListener;
                if (abstractC7552q7 == null) {
                    Intrinsics.m123828w("paginationListener");
                    abstractC7552q7 = null;
                }
                LXReviewParam lXReviewParam9 = LXReviewsActivityViewModel.this.params;
                if (lXReviewParam9 == null) {
                    Intrinsics.m123828w(Navigation.CAR_SEARCH_PARAMS);
                    lXReviewParam9 = null;
                }
                abstractC7552q7.restoreState(lXReviewParam9.getPageNumber() - 1, LXReviewsActivityViewModel.this.getAdapter().getItemCount());
                LXReviewParam lXReviewParam10 = LXReviewsActivityViewModel.this.params;
                if (lXReviewParam10 == null) {
                    Intrinsics.m123828w(Navigation.CAR_SEARCH_PARAMS);
                } else {
                    lXReviewParam7 = lXReviewParam10;
                }
                if (lXReviewParam7.isPaginationCall()) {
                    return;
                }
                LXReviewsActivityViewModel.this.setRetryEmptyState();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    @Override // com.expedia.bookings.reviews.viewmodel.ReviewsActivityViewModel
    @NotNull
    public ReviewsRecyclerAdapter getAdapter() {
        return this.adapter;
    }

    @NotNull
    public final C78332b<Unit> getErrorRetryEmptyScreen() {
        return this.errorRetryEmptyScreen;
    }

    @NotNull
    public final C78332b<Unit> getErrorRetryFilteredReviews() {
        return this.errorRetryFilteredReviews;
    }

    @NotNull
    public final C78332b<AndroidActivityDetailsActivityReviewsQuery.Data> getFilteredReviewsResponse() {
        return this.filteredReviewsResponse;
    }

    @Override // com.expedia.bookings.reviews.viewmodel.ReviewsActivityViewModel
    @NotNull
    public C78332b<Unit> getHideLoaderObservable() {
        return this.hideLoaderObservable;
    }

    @NotNull
    public final C78332b<AndroidActivityDetailsActivityReviewsQuery.Data> getReviewsResponse() {
        return this.reviewsResponse;
    }

    @Override // com.expedia.bookings.reviews.viewmodel.ReviewsActivityViewModel
    @NotNull
    public AbstractC7552q getScrollListener(@NotNull LinearLayoutManager linearLayoutManager) {
        Intrinsics.checkNotNullParameter(linearLayoutManager, "linearLayoutManager");
        AbstractC7552q abstractC7552q = new AbstractC7552q(linearLayoutManager) { // from class: com.expedia.lx.infosite.reviews.viewmodel.LXReviewsActivityViewModel.getScrollListener.1
            @Override // kotlin.AbstractC7552q
            public int getTotalPages() {
                LXReviewParam lXReviewParam = this.params;
                if (lXReviewParam == null) {
                    Intrinsics.m123828w(Navigation.CAR_SEARCH_PARAMS);
                    lXReviewParam = null;
                }
                return (int) Math.ceil(lXReviewParam.getTotalReviewsCount() / 10);
            }

            @Override // kotlin.AbstractC7552q
            public void onLoadMore(int page, int totalItemsCount, RecyclerView view) {
                LXReviewsActivityViewModel lXReviewsActivityViewModel = this;
                LXReviewParam lXReviewParam = lXReviewsActivityViewModel.params;
                List<ActivitySelectedValueInput> filters = null;
                LXReviewParam lXReviewParam2 = null;
                if (lXReviewParam == null) {
                    Intrinsics.m123828w(Navigation.CAR_SEARCH_PARAMS);
                    lXReviewParam = null;
                }
                if (!lXReviewParam.getFilters().isEmpty()) {
                    LXReviewParam lXReviewParam3 = this.params;
                    if (lXReviewParam3 == null) {
                        Intrinsics.m123828w(Navigation.CAR_SEARCH_PARAMS);
                    } else {
                        lXReviewParam2 = lXReviewParam3;
                    }
                    filters = lXReviewParam2.getFilters();
                }
                lXReviewsActivityViewModel.fetchMoreReviews(page, filters);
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
    public void fetchHotelReviewsScreenData(String hotelId) {
    }
}
