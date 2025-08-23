package com.expedia.p125lx.searchresults.viewmodel;

import android.location.Location;
import bg.InlineNotification;
import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import com.expedia.bookings.androidcommon.trips.TripsNavUtils;
import com.expedia.bookings.androidcommon.trips.TripsViewDataHandler;
import com.expedia.bookings.data.ApiError;
import com.expedia.bookings.data.BaseSearchParams;
import com.expedia.bookings.data.p075lx.LxSearchParams;
import com.expedia.bookings.data.p075lx.SearchType;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.extensions.LXGraphQLExtensionsKt;
import com.expedia.bookings.extensions.ObserverExtensionsKt;
import com.expedia.bookings.services.NotificationSpinnerService;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.CollectionUtils;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.common.DestinationData;
import com.expedia.p125lx.common.LXCustomerNotificationOptionalContextInputUtil;
import com.expedia.p125lx.common.LXUtils;
import com.expedia.p125lx.common.SearchParamsInfo;
import com.expedia.p125lx.common.SuggestionLocation;
import com.expedia.p125lx.dependency.LXDependencySource;
import com.expedia.p125lx.error.LXErrorViewModel;
import com.expedia.p125lx.searchresults.currentlocation.LXCurrentLocationSuggestionObserver;
import com.expedia.p125lx.searchresults.onekey.OneKeyBannerInteraction;
import com.expedia.p125lx.searchresults.viewmodel.LXResultsActivityViewModel;
import com.expedia.p125lx.tracking.LXResultsTrackingSource;
import com.expedia.search.utils.SearchFormHelper;
import com.expedia.util.Optional;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import ma.C46469e;
import md0.ActivityDestinationInput;
import md0.NotificationOptionalContextInput;
import md0.xx1;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import p431mf.AndroidActivityResultsActivitySearchQuery;
import p809zf.InlineNotificationQuery;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88513c;
import zs3.InterfaceC88517g;

/* compiled from: LXResultsActivityViewModel.kt */
@Metadata(m122959d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\"\u001a\u00020\f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\f2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\fH\u0002¢\u0006\u0004\b(\u0010\u000eJ\u0017\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b,\u0010-J\u0019\u0010.\u001a\u00020\f2\b\u0010*\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\f2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b2\u00103J\u001d\u00106\u001a\u00020 2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00105\u001a\u000204¢\u0006\u0004\b6\u00107J\u001d\u00108\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00105\u001a\u000204¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\f¢\u0006\u0004\b:\u0010\u000eJ\r\u0010;\u001a\u00020\f¢\u0006\u0004\b;\u0010\u000eJ\u0017\u0010>\u001a\u0002042\b\u0010=\u001a\u0004\u0018\u00010<¢\u0006\u0004\b>\u0010?J\r\u0010@\u001a\u00020\f¢\u0006\u0004\b@\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010AR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010BR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010CR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010DR1\u0010G\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020  F*\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001f0\u001f0E8\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR%\u0010K\u001a\u0010\u0012\f\u0012\n F*\u0004\u0018\u00010\u00140\u00140E8\u0006¢\u0006\f\n\u0004\bK\u0010H\u001a\u0004\bL\u0010JR%\u0010M\u001a\u0010\u0012\f\u0012\n F*\u0004\u0018\u00010\f0\f0E8\u0006¢\u0006\f\n\u0004\bM\u0010H\u001a\u0004\bN\u0010JR%\u0010O\u001a\u0010\u0012\f\u0012\n F*\u0004\u0018\u00010$0$0E8\u0006¢\u0006\f\n\u0004\bO\u0010H\u001a\u0004\bP\u0010JR=\u0010R\u001a(\u0012$\u0012\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0Q F*\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0Q\u0018\u00010\u001f0\u001f0E8\u0006¢\u0006\f\n\u0004\bR\u0010H\u001a\u0004\bS\u0010JR%\u0010T\u001a\u0010\u0012\f\u0012\n F*\u0004\u0018\u00010\f0\f0E8\u0006¢\u0006\f\n\u0004\bT\u0010H\u001a\u0004\bU\u0010JR%\u0010V\u001a\u0010\u0012\f\u0012\n F*\u0004\u0018\u00010\f0\f0E8\u0006¢\u0006\f\n\u0004\bV\u0010H\u001a\u0004\bW\u0010JR%\u0010X\u001a\u0010\u0012\f\u0012\n F*\u0004\u0018\u00010\f0\f0E8\u0006¢\u0006\f\n\u0004\bX\u0010H\u001a\u0004\bY\u0010JR%\u0010[\u001a\u0010\u0012\f\u0012\n F*\u0004\u0018\u00010Z0Z0E8\u0006¢\u0006\f\n\u0004\b[\u0010H\u001a\u0004\b\\\u0010JR%\u0010]\u001a\u0010\u0012\f\u0012\n F*\u0004\u0018\u00010\f0\f0E8\u0006¢\u0006\f\n\u0004\b]\u0010H\u001a\u0004\b^\u0010JR%\u0010_\u001a\u0010\u0012\f\u0012\n F*\u0004\u0018\u00010\f0\f0E8\u0006¢\u0006\f\n\u0004\b_\u0010H\u001a\u0004\b`\u0010JR%\u0010a\u001a\u0010\u0012\f\u0012\n F*\u0004\u0018\u00010\f0\f0E8\u0006¢\u0006\f\n\u0004\ba\u0010H\u001a\u0004\bb\u0010JR\u0017\u0010d\u001a\u00020c8\u0006¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\u0018\u0010i\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0014\u0010l\u001a\u00020k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR(\u0010o\u001a\u00020n8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bo\u0010p\u0012\u0004\bu\u0010\u000e\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\u001b\u0010{\u001a\u00020v8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bw\u0010x\u001a\u0004\by\u0010zR\u0018\u0010}\u001a\u00020|8\u0006¢\u0006\r\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001R7\u0010\u0084\u0001\u001a\u001d\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0014\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00180\u0083\u00010\u0082\u00010\u0081\u00018\u0006¢\u0006\u0010\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001¨\u0006\u0088\u0001"}, m122960d2 = {"Lcom/expedia/lx/searchresults/viewmodel/LXResultsActivityViewModel;", "", "Lcom/expedia/lx/dependency/LXDependencySource;", "lxDependencySource", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "tripsViewDataHandler", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "tripsNavigationEventProducer", "Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "tripsNavUtils", "<init>", "(Lcom/expedia/lx/dependency/LXDependencySource;Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;)V", "", "handleErrors", "()V", "", "cause", "Lcom/expedia/bookings/data/ApiError$ErrorInfo;", "addCauseToError", "(Ljava/lang/String;)Lcom/expedia/bookings/data/ApiError$ErrorInfo;", "Lcom/expedia/bookings/data/lx/LxSearchParams;", "searchParams", "doSearch", "(Lcom/expedia/bookings/data/lx/LxSearchParams;)V", "Lmf/d$h;", "data", "Lorg/joda/time/LocalDate;", "activityStartDate", "activityEndDate", "makeProhibitionCustomerNotificationCall", "(Lmf/d$h;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;)V", "Lcom/expedia/util/Optional;", "Lcom/expedia/lx/common/SearchParamsInfo;", "searchParamsInfo", "handleNavigation", "(Lcom/expedia/util/Optional;)V", "", "permissionGranted", "triggerCurrentLocationSuggestions", "(Z)V", "setupCurrentLocationSuggestions", "Landroid/location/Location;", "location", "Lcom/expedia/lx/common/SuggestionLocation;", "getSuggestionLocation", "(Landroid/location/Location;)Lcom/expedia/lx/common/SuggestionLocation;", "setSearchSuggestionForActivityDistance", "(Landroid/location/Location;)V", "", "error", "handleCurrentLocationFailure", "(Ljava/lang/Throwable;)V", "Lmd0/e1;", "destinationInput", "prepareSearchParamsInfo", "(Lcom/expedia/bookings/data/lx/LxSearchParams;Lmd0/e1;)Lcom/expedia/lx/common/SearchParamsInfo;", "updateDestination", "(Lcom/expedia/bookings/data/lx/LxSearchParams;Lmd0/e1;)Lcom/expedia/bookings/data/lx/LxSearchParams;", "trackLXSearch", "cleanup", "Lmf/d$k;", "resolvedRegion", "getDestinationInput", "(Lmf/d$k;)Lmd0/e1;", "handleBackReturnFromActivityDetails", "Lcom/expedia/lx/dependency/LXDependencySource;", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "Lvt3/b;", "kotlin.jvm.PlatformType", "searchParamsInfoStream", "Lvt3/b;", "getSearchParamsInfoStream", "()Lvt3/b;", "lxSearchParamsStream", "getLxSearchParamsStream", "triggerCurrentLocationSuggestionsStream", "getTriggerCurrentLocationSuggestionsStream", "locationPermissionStream", "getLocationPermissionStream", "Lkotlin/Function0;", "showNoInternetMessageStream", "getShowNoInternetMessageStream", "showDefaultSearchWidgetStream", "getShowDefaultSearchWidgetStream", "navigateBackStream", "getNavigateBackStream", "retrySearchStream", "getRetrySearchStream", "Lcom/expedia/bookings/data/ApiError;", "apiErrorStream", "getApiErrorStream", "updateSearchParamsOnSearchFormStream", "getUpdateSearchParamsOnSearchFormStream", "showModifySearchStream", "getShowModifySearchStream", "filtersApplied", "getFiltersApplied", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "Lxs3/c;", "lxSearchSubscription", "Lxs3/c;", "Lcom/expedia/lx/tracking/LXResultsTrackingSource;", "resultsTracking", "Lcom/expedia/lx/tracking/LXResultsTrackingSource;", "Lcom/expedia/lx/searchresults/currentlocation/LXCurrentLocationSuggestionObserver;", "currentLocationSuggestionObserver", "Lcom/expedia/lx/searchresults/currentlocation/LXCurrentLocationSuggestionObserver;", "getCurrentLocationSuggestionObserver", "()Lcom/expedia/lx/searchresults/currentlocation/LXCurrentLocationSuggestionObserver;", "setCurrentLocationSuggestionObserver", "(Lcom/expedia/lx/searchresults/currentlocation/LXCurrentLocationSuggestionObserver;)V", "getCurrentLocationSuggestionObserver$annotations", "Lcom/expedia/lx/searchresults/viewmodel/LXResultsPresenterViewModel;", "resultsPresenterViewModel$delegate", "Lkotlin/Lazy;", "getResultsPresenterViewModel", "()Lcom/expedia/lx/searchresults/viewmodel/LXResultsPresenterViewModel;", "resultsPresenterViewModel", "Lcom/expedia/search/utils/SearchFormHelper;", "searchFormHelper", "Lcom/expedia/search/utils/SearchFormHelper;", "getSearchFormHelper", "()Lcom/expedia/search/utils/SearchFormHelper;", "Lio/reactivex/rxjava3/observers/c;", "Lkotlin/Pair;", "Lma/e;", "searchResultsObserver", "Lio/reactivex/rxjava3/observers/c;", "getSearchResultsObserver", "()Lio/reactivex/rxjava3/observers/c;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LXResultsActivityViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<ApiError> apiErrorStream;

    @NotNull
    private final C83961b compositeDisposable;
    public LXCurrentLocationSuggestionObserver currentLocationSuggestionObserver;

    @NotNull
    private final C78332b<Unit> filtersApplied;

    @NotNull
    private final C78332b<Boolean> locationPermissionStream;

    @NotNull
    private final LXDependencySource lxDependencySource;

    @NotNull
    private final C78332b<LxSearchParams> lxSearchParamsStream;
    private InterfaceC83962c lxSearchSubscription;

    @NotNull
    private final C78332b<Unit> navigateBackStream;

    /* renamed from: resultsPresenterViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy resultsPresenterViewModel;

    @NotNull
    private final LXResultsTrackingSource resultsTracking;

    @NotNull
    private final C78332b<Unit> retrySearchStream;

    @NotNull
    private final SearchFormHelper searchFormHelper;

    @NotNull
    private final C78332b<Optional<SearchParamsInfo>> searchParamsInfoStream;

    @NotNull
    private final AbstractC35179c<Pair<LxSearchParams, C46469e<AndroidActivityResultsActivitySearchQuery.Data>>> searchResultsObserver;

    @NotNull
    private final C78332b<Unit> showDefaultSearchWidgetStream;

    @NotNull
    private final C78332b<Unit> showModifySearchStream;

    @NotNull
    private final C78332b<Optional<Function0<Unit>>> showNoInternetMessageStream;

    @NotNull
    private final C78332b<Unit> triggerCurrentLocationSuggestionsStream;

    @NotNull
    private final TripsNavUtils tripsNavUtils;

    @NotNull
    private final TripsNavigationEventProducer tripsNavigationEventProducer;

    @NotNull
    private final TripsViewDataHandler tripsViewDataHandler;

    @NotNull
    private final C78332b<Unit> updateSearchParamsOnSearchFormStream;

    /* compiled from: LXResultsActivityViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.lx.searchresults.viewmodel.LXResultsActivityViewModel$handleErrors$1 */
    public static final class C163131<T> implements InterfaceC88517g {
        public C163131() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit accept$lambda$0(LXResultsActivityViewModel lXResultsActivityViewModel) {
            C78332b<Unit> retrySearchStream = lXResultsActivityViewModel.getRetrySearchStream();
            Unit unit = Unit.f159932a;
            retrySearchStream.onNext(unit);
            return unit;
        }

        @Override // zs3.InterfaceC88517g
        public final void accept(Unit unit) {
            C78332b<Optional<Function0<Unit>>> showNoInternetMessageStream = LXResultsActivityViewModel.this.getShowNoInternetMessageStream();
            final LXResultsActivityViewModel lXResultsActivityViewModel = LXResultsActivityViewModel.this;
            showNoInternetMessageStream.onNext(new Optional<>(new Function0() { // from class: com.expedia.lx.searchresults.viewmodel.d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LXResultsActivityViewModel.C163131.accept$lambda$0(lXResultsActivityViewModel);
                }
            }));
        }
    }

    public LXResultsActivityViewModel(@NotNull LXDependencySource lxDependencySource, @NotNull TripsViewDataHandler tripsViewDataHandler, @NotNull TripsNavigationEventProducer tripsNavigationEventProducer, @NotNull TripsNavUtils tripsNavUtils) {
        Intrinsics.checkNotNullParameter(lxDependencySource, "lxDependencySource");
        Intrinsics.checkNotNullParameter(tripsViewDataHandler, "tripsViewDataHandler");
        Intrinsics.checkNotNullParameter(tripsNavigationEventProducer, "tripsNavigationEventProducer");
        Intrinsics.checkNotNullParameter(tripsNavUtils, "tripsNavUtils");
        this.lxDependencySource = lxDependencySource;
        this.tripsViewDataHandler = tripsViewDataHandler;
        this.tripsNavigationEventProducer = tripsNavigationEventProducer;
        this.tripsNavUtils = tripsNavUtils;
        C78332b<Optional<SearchParamsInfo>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.searchParamsInfoStream = c78332bM246056c;
        C78332b<LxSearchParams> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.lxSearchParamsStream = c78332bM246056c2;
        C78332b<Unit> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.triggerCurrentLocationSuggestionsStream = c78332bM246056c3;
        C78332b<Boolean> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.locationPermissionStream = c78332bM246056c4;
        C78332b<Optional<Function0<Unit>>> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.showNoInternetMessageStream = c78332bM246056c5;
        C78332b<Unit> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.showDefaultSearchWidgetStream = c78332bM246056c6;
        C78332b<Unit> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.navigateBackStream = c78332bM246056c7;
        C78332b<Unit> c78332bM246056c8 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c8, "create(...)");
        this.retrySearchStream = c78332bM246056c8;
        C78332b<ApiError> c78332bM246056c9 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c9, "create(...)");
        this.apiErrorStream = c78332bM246056c9;
        C78332b<Unit> c78332bM246056c10 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c10, "create(...)");
        this.updateSearchParamsOnSearchFormStream = c78332bM246056c10;
        C78332b<Unit> c78332bM246056c11 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c11, "create(...)");
        this.showModifySearchStream = c78332bM246056c11;
        C78332b<Unit> c78332bM246056c12 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c12, "create(...)");
        this.filtersApplied = c78332bM246056c12;
        this.compositeDisposable = new C83961b();
        this.resultsTracking = lxDependencySource.getLxResultsTracking();
        this.resultsPresenterViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.searchresults.viewmodel.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXResultsActivityViewModel.resultsPresenterViewModel_delegate$lambda$0(this.f53367d);
            }
        });
        this.searchFormHelper = lxDependencySource.getSearchFormHelper();
        c78332bM246056c.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.viewmodel.LXResultsActivityViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Optional<SearchParamsInfo> optional) {
                LXResultsActivityViewModel lXResultsActivityViewModel = LXResultsActivityViewModel.this;
                Intrinsics.m123812g(optional);
                lXResultsActivityViewModel.handleNavigation(optional);
            }
        });
        c78332bM246056c2.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.viewmodel.LXResultsActivityViewModel.2
            @Override // zs3.InterfaceC88517g
            public final void accept(LxSearchParams lxSearchParams) {
                LXResultsActivityViewModel lXResultsActivityViewModel = LXResultsActivityViewModel.this;
                Intrinsics.m123812g(lxSearchParams);
                lXResultsActivityViewModel.doSearch(lxSearchParams);
            }
        });
        getResultsPresenterViewModel().getNewSearchParamsWithFilters().subscribe(c78332bM246056c);
        getResultsPresenterViewModel().getSwpToggleStream().subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.viewmodel.LXResultsActivityViewModel.3
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                LXResultsActivityViewModel.this.getLxSearchParamsStream().onNext(LXResultsActivityViewModel.this.lxDependencySource.getLxState().searchParams);
            }
        });
        getResultsPresenterViewModel().getLxSearchResultsViewModel().getLxResultsRecyclerAdapterViewModel().getLoadNextPageStream().withLatestFrom(c78332bM246056c2, (InterfaceC88513c<? super Integer, ? super U, ? extends R>) new InterfaceC88513c() { // from class: com.expedia.lx.searchresults.viewmodel.LXResultsActivityViewModel.4
            @Override // zs3.InterfaceC88513c
            public final LxSearchParams apply(Integer num, LxSearchParams lxSearchParams) {
                Intrinsics.m123812g(lxSearchParams);
                LxSearchParams.Builder builder = new LxSearchParams.Builder(lxSearchParams);
                Intrinsics.m123812g(num);
                return builder.startIndex(num.intValue()).build();
            }
        }).subscribe(c78332bM246056c2);
        c78332bM246056c3.withLatestFrom(c78332bM246056c4, new InterfaceC88513c() { // from class: com.expedia.lx.searchresults.viewmodel.LXResultsActivityViewModel.5
            @Override // zs3.InterfaceC88513c
            public /* bridge */ /* synthetic */ Object apply(Object obj, Object obj2) {
                apply((Unit) obj, (Boolean) obj2);
                return Unit.f159932a;
            }

            public final void apply(Unit unit, Boolean bool) {
                LXResultsActivityViewModel lXResultsActivityViewModel = LXResultsActivityViewModel.this;
                Intrinsics.m123812g(bool);
                lXResultsActivityViewModel.triggerCurrentLocationSuggestions(bool.booleanValue());
            }
        }).subscribe();
        c78332bM246056c8.withLatestFrom(c78332bM246056c2, new InterfaceC88513c() { // from class: com.expedia.lx.searchresults.viewmodel.LXResultsActivityViewModel.6
            @Override // zs3.InterfaceC88513c
            public /* bridge */ /* synthetic */ Object apply(Object obj, Object obj2) {
                apply((Unit) obj, (LxSearchParams) obj2);
                return Unit.f159932a;
            }

            public final void apply(Unit unit, LxSearchParams lxSearchParams) {
                LXResultsActivityViewModel.this.getResultsPresenterViewModel().getHideSwpLoaderStream().onNext(Unit.f159932a);
                LXResultsActivityViewModel.this.getResultsPresenterViewModel().resetResultPresenter();
                LXResultsActivityViewModel lXResultsActivityViewModel = LXResultsActivityViewModel.this;
                Intrinsics.m123812g(lxSearchParams);
                lXResultsActivityViewModel.doSearch(lxSearchParams);
            }
        }).subscribe();
        c78332bM246056c9.withLatestFrom(c78332bM246056c2, new InterfaceC88513c() { // from class: com.expedia.lx.searchresults.viewmodel.LXResultsActivityViewModel.7
            @Override // zs3.InterfaceC88513c
            public final ApiError apply(ApiError apiError, LxSearchParams lxSearchParams) {
                AbstractC46506w0<String> abstractC46506w0M149175d;
                LXResultsActivityViewModel.this.getResultsPresenterViewModel().getHideSwpLoaderStream().onNext(Unit.f159932a);
                if (!lxSearchParams.isFirstPage()) {
                    apiError.setErrorCode(ApiError.Code.LX_PAGINATION_ERROR);
                }
                ActivityDestinationInput activityDestinationInput = lxSearchParams.getActivityDestinationInput();
                apiError.regionId = (activityDestinationInput == null || (abstractC46506w0M149175d = activityDestinationInput.m149175d()) == null) ? null : abstractC46506w0M149175d.m146515a();
                return apiError;
            }
        }).subscribe(getResultsPresenterViewModel().getErrorWidgetViewModel().getSearchApiErrorObserver());
        getResultsPresenterViewModel().getShowModifySearchStream().subscribe(c78332bM246056c11);
        handleErrors();
        this.searchResultsObserver = new AbstractC35179c<Pair<? extends LxSearchParams, ? extends C46469e<AndroidActivityResultsActivitySearchQuery.Data>>>() { // from class: com.expedia.lx.searchresults.viewmodel.LXResultsActivityViewModel$searchResultsObserver$1
            @Override // ws3.InterfaceC80856x
            public void onError(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                this.this$0.getApiErrorStream().onNext(new ApiError().getApiError(throwable));
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(Pair<LxSearchParams, C46469e<AndroidActivityResultsActivitySearchQuery.Data>> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                LxSearchParams lxSearchParamsM122970e = response.m122970e();
                AndroidActivityResultsActivitySearchQuery.Data data = (AndroidActivityResultsActivitySearchQuery.Data) response.m122971f().data;
                if (response.m122971f().m146408a() || data == null) {
                    ApiError apiError = new ApiError(ApiError.Code.GRAHPQL_SEARCH_ERROR);
                    apiError.errorInfo = LXResultsActivityViewModel.addCauseToError$default(this.this$0, null, 1, null);
                    this.this$0.getApiErrorStream().onNext(apiError);
                } else if (!CollectionUtils.isEmpty(LXGraphQLExtensionsKt.toActivityTiles(data.getActivitySearch()))) {
                    this.this$0.getResultsPresenterViewModel().getLxSearchResultsViewModel().getMapResponseStream().onNext(data.getActivitySearch());
                    this.this$0.makeProhibitionCustomerNotificationCall(data, lxSearchParamsM122970e.getActivityStartDate(), lxSearchParamsM122970e.getActivityEndDate());
                } else {
                    ApiError apiError2 = new ApiError(ApiError.Code.LX_SEARCH_NO_RESULTS);
                    apiError2.errorInfo = LXResultsActivityViewModel.addCauseToError$default(this.this$0, null, 1, null);
                    this.this$0.getApiErrorStream().onNext(apiError2);
                    this.this$0.getResultsPresenterViewModel().getLxSearchResultsViewModel().getSearchResponseStream().onNext(data.getActivitySearch());
                }
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }
        };
    }

    private final ApiError.ErrorInfo addCauseToError(String cause) {
        ApiError.ErrorInfo errorInfo = new ApiError.ErrorInfo();
        errorInfo.cause = cause;
        return errorInfo;
    }

    public static /* synthetic */ ApiError.ErrorInfo addCauseToError$default(LXResultsActivityViewModel lXResultsActivityViewModel, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "No results from api.";
        }
        return lXResultsActivityViewModel.addCauseToError(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doSearch(final LxSearchParams searchParams) {
        this.lxDependencySource.getLxState().searchParams = searchParams;
        getResultsPresenterViewModel().getLxSearchParamsStream().onNext(searchParams);
        InterfaceC83962c interfaceC83962c = this.lxSearchSubscription;
        if (interfaceC83962c != null) {
            interfaceC83962c.dispose();
        }
        this.lxSearchSubscription = this.lxDependencySource.getGraphQLLXServices().search(searchParams, new AbstractC35179c<C46469e<AndroidActivityResultsActivitySearchQuery.Data>>() { // from class: com.expedia.lx.searchresults.viewmodel.LXResultsActivityViewModel.doSearch.1
            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
                LXResultsActivityViewModel.this.getSearchResultsObserver().onError(e14);
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(C46469e<AndroidActivityResultsActivitySearchQuery.Data> t14) {
                Intrinsics.checkNotNullParameter(t14, "t");
                LXResultsActivityViewModel.this.getSearchResultsObserver().onNext(TuplesKt.m122991a(searchParams, t14));
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }
        });
    }

    private final SuggestionLocation getSuggestionLocation(Location location) {
        return new SuggestionLocation(null, Double.valueOf(location.getLatitude()), Double.valueOf(location.getLongitude()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleCurrentLocationFailure(Throwable error) {
        this.showDefaultSearchWidgetStream.onNext(Unit.f159932a);
        if (error instanceof ApiError) {
            this.resultsTracking.trackCurrentLocationFailure((ApiError) error);
        }
    }

    private final void handleErrors() {
        LXErrorViewModel errorWidgetViewModel = getResultsPresenterViewModel().getErrorWidgetViewModel();
        this.compositeDisposable.mo25118a(errorWidgetViewModel.getShowNoInternetDialog().subscribe(new C163131()));
        errorWidgetViewModel.getShowModifySearchScreen().subscribe(this.showModifySearchStream);
        errorWidgetViewModel.getRetryButtonClicked().subscribe(this.retrySearchStream);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleNavigation(Optional<SearchParamsInfo> searchParamsInfo) {
        getResultsPresenterViewModel().resetResultPresenter();
        C78332b<Unit> pageUsableTimeStartedStream = getResultsPresenterViewModel().getLxSearchResultsViewModel().getPageUsableTimeStartedStream();
        Unit unit = Unit.f159932a;
        pageUsableTimeStartedStream.onNext(unit);
        SearchParamsInfo value = searchParamsInfo.getValue();
        if (value == null) {
            this.triggerCurrentLocationSuggestionsStream.onNext(unit);
            return;
        }
        try {
            LxSearchParams lXSearchParams = LXUtils.INSTANCE.getLXSearchParams(value, this.lxDependencySource.getDestinationInputHelper());
            setSearchSuggestionForActivityDistance(null);
            this.lxSearchParamsStream.onNext(lXSearchParams);
        } catch (Exception unused) {
            this.triggerCurrentLocationSuggestionsStream.onNext(Unit.f159932a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void makeProhibitionCustomerNotificationCall(final AndroidActivityResultsActivitySearchQuery.Data data, LocalDate activityStartDate, LocalDate activityEndDate) {
        AndroidActivityResultsActivitySearchQuery.ResolvedRegion resolvedRegion;
        LXCustomerNotificationOptionalContextInputUtil customerNotificationOptionalContextUtil = this.lxDependencySource.getCustomerNotificationOptionalContextUtil();
        AndroidActivityResultsActivitySearchQuery.SearchSummary searchSummary = data.getActivitySearch().getSearchSummary();
        NotificationOptionalContextInput optionalContextInput = customerNotificationOptionalContextUtil.getOptionalContextInput((searchSummary == null || (resolvedRegion = searchSummary.getResolvedRegion()) == null) ? null : resolvedRegion.getRegionId(), activityStartDate, activityEndDate);
        this.lxDependencySource.getNotificationOptionalContextSubject().onNext(optionalContextInput);
        this.compositeDisposable.mo25118a(NotificationSpinnerService.DefaultImpls.inlineNotification$default(this.lxDependencySource.getNotificationSpinnerService(), xx1.f206403g, zl2.f207722r, optionalContextInput, null, 8, null).subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.viewmodel.LXResultsActivityViewModel.makeProhibitionCustomerNotificationCall.1
            @Override // zs3.InterfaceC88517g
            public final void accept(C46469e<InlineNotificationQuery.Data> it) {
                InlineNotificationQuery.Notification notification;
                InlineNotificationQuery.InlineNotification inlineNotification;
                Intrinsics.checkNotNullParameter(it, "it");
                C78332b<InlineNotification> prohibitionMessagingStream = LXResultsActivityViewModel.this.getResultsPresenterViewModel().getLxSearchResultsViewModel().getLxResultsRecyclerAdapterViewModel().getHeaderViewHolderViewModel().getProhibitionMessagingStream();
                InlineNotificationQuery.Data data2 = (InlineNotificationQuery.Data) it.data;
                ObserverExtensionsKt.safeOnNext(prohibitionMessagingStream, (data2 == null || (notification = data2.getNotification()) == null || (inlineNotification = notification.getInlineNotification()) == null) ? null : inlineNotification.getInlineNotification());
                LXResultsActivityViewModel.this.getResultsPresenterViewModel().getLxSearchResultsViewModel().getLxResultsRecyclerAdapterViewModel().getOneKeyViewHolderViewModel().getParamsUpdated().onNext(Unit.f159932a);
                LXResultsActivityViewModel.this.getResultsPresenterViewModel().getLxSearchResultsViewModel().getSearchResponseStream().onNext(data.getActivitySearch());
            }
        }, new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.viewmodel.LXResultsActivityViewModel.makeProhibitionCustomerNotificationCall.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                LXResultsActivityViewModel.this.getResultsPresenterViewModel().getLxSearchResultsViewModel().getLxResultsRecyclerAdapterViewModel().getOneKeyViewHolderViewModel().getParamsUpdated().onNext(Unit.f159932a);
                LXResultsActivityViewModel.this.getResultsPresenterViewModel().getLxSearchResultsViewModel().getSearchResponseStream().onNext(data.getActivitySearch());
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXResultsPresenterViewModel resultsPresenterViewModel_delegate$lambda$0(LXResultsActivityViewModel lXResultsActivityViewModel) {
        return new LXResultsPresenterViewModel(lXResultsActivityViewModel.lxDependencySource, lXResultsActivityViewModel.tripsViewDataHandler, lXResultsActivityViewModel.tripsNavigationEventProducer, lXResultsActivityViewModel.tripsNavUtils);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSearchSuggestionForActivityDistance(Location location) {
        Optional<SuggestionLocation> optional = new Optional<>(location != null ? getSuggestionLocation(location) : null);
        getResultsPresenterViewModel().getLxSearchResultsViewModel().getCurrentLocationSuggestionStream().onNext(optional);
        getResultsPresenterViewModel().getLxSearchResultsViewModel().getSelectedLocationSuggestionStream().onNext(optional);
    }

    private final void setupCurrentLocationSuggestions() {
        setCurrentLocationSuggestionObserver(new LXCurrentLocationSuggestionObserver());
        getCurrentLocationSuggestionObserver().showNoInternetErrorStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.viewmodel.LXResultsActivityViewModel.setupCurrentLocationSuggestions.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                LXResultsActivityViewModel.this.getShowNoInternetMessageStream().onNext(new Optional<>(null));
            }
        });
        getCurrentLocationSuggestionObserver().currentLocationFailureStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.viewmodel.LXResultsActivityViewModel.setupCurrentLocationSuggestions.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Throwable th4) {
                LXResultsActivityViewModel lXResultsActivityViewModel = LXResultsActivityViewModel.this;
                Intrinsics.m123812g(th4);
                lXResultsActivityViewModel.handleCurrentLocationFailure(th4);
            }
        });
        getCurrentLocationSuggestionObserver().currentLocationSuggestionStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.viewmodel.LXResultsActivityViewModel.setupCurrentLocationSuggestions.3
            @Override // zs3.InterfaceC88517g
            public final void accept(Optional<Location> optional) {
                Location value = optional.getValue();
                LXResultsActivityViewModel.this.setSearchSuggestionForActivityDistance(value);
                if (value != null) {
                    BaseSearchParams baseSearchParamsBuild = new LxSearchParams.Builder().searchType(SearchType.DEFAULT_SEARCH).activityDestinationInput(LXResultsActivityViewModel.this.lxDependencySource.getDestinationInputHelper().buildDestinationInput(new DestinationData(Double.valueOf(value.getLatitude()), Double.valueOf(value.getLongitude()), null, null, 12, null))).hasShopWithPoints(TnLEvaluator.DefaultImpls.isVariant$default(LXResultsActivityViewModel.this.lxDependencySource.getTnLEvaluator(), TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null)).startDate(LocalDate.now()).endDate(LocalDate.now().plusDays(LXResultsActivityViewModel.this.lxDependencySource.getFetchResources().mo279873int(C16007R.integer.lx_default_search_range))).build();
                    Intrinsics.m123813h(baseSearchParamsBuild, "null cannot be cast to non-null type com.expedia.bookings.data.lx.LxSearchParams");
                    LXResultsActivityViewModel.this.getLxSearchParamsStream().onNext((LxSearchParams) baseSearchParamsBuild);
                }
            }
        });
        this.lxDependencySource.getLocationObservable().subscribe(getCurrentLocationSuggestionObserver());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void triggerCurrentLocationSuggestions(boolean permissionGranted) {
        if (permissionGranted) {
            setupCurrentLocationSuggestions();
        } else {
            this.showDefaultSearchWidgetStream.onNext(Unit.f159932a);
        }
    }

    public final void cleanup() {
        InterfaceC83962c interfaceC83962c = this.lxSearchSubscription;
        if (interfaceC83962c != null) {
            interfaceC83962c.dispose();
        }
        this.compositeDisposable.m264282e();
    }

    @NotNull
    public final C78332b<ApiError> getApiErrorStream() {
        return this.apiErrorStream;
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @NotNull
    public final LXCurrentLocationSuggestionObserver getCurrentLocationSuggestionObserver() {
        LXCurrentLocationSuggestionObserver lXCurrentLocationSuggestionObserver = this.currentLocationSuggestionObserver;
        if (lXCurrentLocationSuggestionObserver != null) {
            return lXCurrentLocationSuggestionObserver;
        }
        Intrinsics.m123828w("currentLocationSuggestionObserver");
        return null;
    }

    @NotNull
    public final ActivityDestinationInput getDestinationInput(AndroidActivityResultsActivitySearchQuery.ResolvedRegion resolvedRegion) {
        return this.lxDependencySource.getDestinationInputHelper().buildDestinationInput(new DestinationData(null, null, resolvedRegion != null ? resolvedRegion.getFullRegionName() : null, resolvedRegion != null ? resolvedRegion.getRegionId() : null, 3, null));
    }

    @NotNull
    public final C78332b<Unit> getFiltersApplied() {
        return this.filtersApplied;
    }

    @NotNull
    public final C78332b<Boolean> getLocationPermissionStream() {
        return this.locationPermissionStream;
    }

    @NotNull
    public final C78332b<LxSearchParams> getLxSearchParamsStream() {
        return this.lxSearchParamsStream;
    }

    @NotNull
    public final C78332b<Unit> getNavigateBackStream() {
        return this.navigateBackStream;
    }

    @NotNull
    public final LXResultsPresenterViewModel getResultsPresenterViewModel() {
        return (LXResultsPresenterViewModel) this.resultsPresenterViewModel.getValue();
    }

    @NotNull
    public final C78332b<Unit> getRetrySearchStream() {
        return this.retrySearchStream;
    }

    @NotNull
    public final SearchFormHelper getSearchFormHelper() {
        return this.searchFormHelper;
    }

    @NotNull
    public final C78332b<Optional<SearchParamsInfo>> getSearchParamsInfoStream() {
        return this.searchParamsInfoStream;
    }

    @NotNull
    public final AbstractC35179c<Pair<LxSearchParams, C46469e<AndroidActivityResultsActivitySearchQuery.Data>>> getSearchResultsObserver() {
        return this.searchResultsObserver;
    }

    @NotNull
    public final C78332b<Unit> getShowDefaultSearchWidgetStream() {
        return this.showDefaultSearchWidgetStream;
    }

    @NotNull
    public final C78332b<Unit> getShowModifySearchStream() {
        return this.showModifySearchStream;
    }

    @NotNull
    public final C78332b<Optional<Function0<Unit>>> getShowNoInternetMessageStream() {
        return this.showNoInternetMessageStream;
    }

    @NotNull
    public final C78332b<Unit> getTriggerCurrentLocationSuggestionsStream() {
        return this.triggerCurrentLocationSuggestionsStream;
    }

    @NotNull
    public final C78332b<Unit> getUpdateSearchParamsOnSearchFormStream() {
        return this.updateSearchParamsOnSearchFormStream;
    }

    public final void handleBackReturnFromActivityDetails() {
        OneKeyBannerInteraction oneKeyBannerInteractionM246049e;
        trackLXSearch();
        if (!TnLEvaluator.DefaultImpls.isVariant$default(this.lxDependencySource.getTnLEvaluator(), TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null) || (oneKeyBannerInteractionM246049e = this.lxDependencySource.getSwpApplied().m246049e()) == null) {
            return;
        }
        OneKeyBannerInteraction.NoInteraction noInteraction = OneKeyBannerInteraction.NoInteraction.INSTANCE;
        if (Intrinsics.m123810e(oneKeyBannerInteractionM246049e, noInteraction)) {
            return;
        }
        if (!Intrinsics.m123810e(oneKeyBannerInteractionM246049e, OneKeyBannerInteraction.OneKeyStateToggled.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        if (this.lxDependencySource.getLxState().searchParams != null) {
            this.lxSearchParamsStream.onNext(this.lxDependencySource.getLxState().searchParams);
        }
        this.lxDependencySource.getSwpApplied().onNext(noInteraction);
    }

    @NotNull
    public final SearchParamsInfo prepareSearchParamsInfo(@NotNull LxSearchParams searchParams, @NotNull ActivityDestinationInput destinationInput) {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        Intrinsics.checkNotNullParameter(destinationInput, "destinationInput");
        return LXUtils.INSTANCE.prepareSearchParamsInfo(searchParams, this.lxDependencySource.getFetchResources(), destinationInput);
    }

    public final void setCurrentLocationSuggestionObserver(@NotNull LXCurrentLocationSuggestionObserver lXCurrentLocationSuggestionObserver) {
        Intrinsics.checkNotNullParameter(lXCurrentLocationSuggestionObserver, "<set-?>");
        this.currentLocationSuggestionObserver = lXCurrentLocationSuggestionObserver;
    }

    public final void trackLXSearch() {
        getResultsPresenterViewModel().getTrackFilteredResultStream().onNext(Unit.f159932a);
    }

    @NotNull
    public final LxSearchParams updateDestination(@NotNull LxSearchParams searchParams, @NotNull ActivityDestinationInput destinationInput) {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        Intrinsics.checkNotNullParameter(destinationInput, "destinationInput");
        return LXUtils.INSTANCE.updateDestination(searchParams, destinationInput);
    }

    public static /* synthetic */ void getCurrentLocationSuggestionObserver$annotations() {
    }
}
