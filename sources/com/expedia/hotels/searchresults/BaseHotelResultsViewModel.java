package com.expedia.hotels.searchresults;

import android.content.Context;
import com.expedia.bookings.data.ApiError;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.hotels.HotelFilterOptions;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.data.hotels.HotelSearchResponse;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.searchresults.helpers.SearchTrackingHelper;
import com.expedia.hotels.utils.HotelSearchManager;
import com.expedia.util.Optional;
import gc2.ProductActionParamFragment;
import hz2.C33416e;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ShoppingSearchCriteriaInput;
import md0.ak2;
import org.jetbrains.annotations.NotNull;
import p43.StepIndicatorData;
import vj0.InterfaceC77835d;
import vt3.C78332b;
import xs3.C83961b;

/* compiled from: BaseHotelResultsViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0017¢\u0006\u0004\b\u0013\u0010\nJ\u001b\u0010\u0016\u001a\u00020\b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\b2\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\nJ\u0017\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001dH&¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001dH&¢\u0006\u0004\b!\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010'R%\u0010*\u001a\u0010\u0012\f\u0012\n )*\u0004\u0018\u00010\u000b0\u000b0(8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R%\u0010.\u001a\u0010\u0012\f\u0012\n )*\u0004\u0018\u00010\u000e0\u000e0(8\u0006¢\u0006\f\n\u0004\b.\u0010+\u001a\u0004\b/\u0010-R%\u00100\u001a\u0010\u0012\f\u0012\n )*\u0004\u0018\u00010\u000e0\u000e0(8\u0006¢\u0006\f\n\u0004\b0\u0010+\u001a\u0004\b1\u0010-R%\u00103\u001a\u0010\u0012\f\u0012\n )*\u0004\u0018\u000102020(8\u0006¢\u0006\f\n\u0004\b3\u0010+\u001a\u0004\b4\u0010-R%\u00105\u001a\u0010\u0012\f\u0012\n )*\u0004\u0018\u00010\b0\b0(8\u0006¢\u0006\f\n\u0004\b5\u0010+\u001a\u0004\b6\u0010-R\u001d\u00108\u001a\b\u0012\u0004\u0012\u00020\u0018078\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R%\u0010<\u001a\u0010\u0012\f\u0012\n )*\u0004\u0018\u00010\u00140\u00140(8\u0006¢\u0006\f\n\u0004\b<\u0010+\u001a\u0004\b=\u0010-R=\u0010?\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000b )*\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000b\u0018\u00010>0>0(8\u0006¢\u0006\f\n\u0004\b?\u0010+\u001a\u0004\b@\u0010-R%\u0010B\u001a\u0010\u0012\f\u0012\n )*\u0004\u0018\u00010A0A0(8\u0006¢\u0006\f\n\u0004\bB\u0010+\u001a\u0004\bC\u0010-R%\u0010E\u001a\u0010\u0012\f\u0012\n )*\u0004\u0018\u00010D0D0(8\u0006¢\u0006\f\n\u0004\bE\u0010+\u001a\u0004\bF\u0010-R%\u0010G\u001a\u0010\u0012\f\u0012\n )*\u0004\u0018\u00010\u00180\u00180(8\u0006¢\u0006\f\n\u0004\bG\u0010+\u001a\u0004\bH\u0010-R\u0017\u0010J\u001a\u00020I8\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR/\u0010S\u001a\u0004\u0018\u00010\u000b2\b\u0010N\u001a\u0004\u0018\u00010\u000b8F@GX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bO\u00109\u001a\u0004\bP\u0010\r\"\u0004\bQ\u0010RR\"\u0010T\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010\u001bR\"\u0010Y\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010U\u001a\u0004\bZ\u0010W\"\u0004\b[\u0010\u001bR\"\u0010\\\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010U\u001a\u0004\b]\u0010W\"\u0004\b^\u0010\u001bR\"\u0010_\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010U\u001a\u0004\b_\u0010W\"\u0004\b`\u0010\u001bR\"\u0010b\u001a\u00020a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\"\u0010h\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010U\u001a\u0004\bi\u0010W\"\u0004\bj\u0010\u001bR\"\u0010k\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bk\u0010U\u001a\u0004\bl\u0010W\"\u0004\bm\u0010\u001bR\u001b\u0010s\u001a\u00020n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u0010rR\u001c\u0010y\u001a\u00020t8&@&X¦\u000e¢\u0006\f\u001a\u0004\bu\u0010v\"\u0004\bw\u0010x¨\u0006z"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/BaseHotelResultsViewModel;", "", "Lcom/expedia/hotels/utils/HotelSearchManager;", "hotelSearchManager", "Lcom/expedia/hotels/searchresults/helpers/SearchTrackingHelper;", "searchTrackingHelper", "<init>", "(Lcom/expedia/hotels/utils/HotelSearchManager;Lcom/expedia/hotels/searchresults/helpers/SearchTrackingHelper;)V", "", "clearCachedParamsFilterOptions", "()V", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "getSearchParams", "()Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "Lcom/expedia/bookings/data/hotels/HotelSearchResponse;", "hotelSearchResponse", "", "getAvailableResultsCount", "(Lcom/expedia/bookings/data/hotels/HotelSearchResponse;)I", "onDestroy", "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "mSessionInfo", "makeStepIndicatorCall", "(Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;)V", "", "noSecondPage", "hideMapLoadingOverlay", "(Z)V", "showMapLoadingOverlay", "Landroid/content/Context;", "context", "showPersonalisedSurvey", "(Landroid/content/Context;)V", "showAlwaysOnSurvey", "Lcom/expedia/hotels/utils/HotelSearchManager;", "getHotelSearchManager", "()Lcom/expedia/hotels/utils/HotelSearchManager;", "Lcom/expedia/hotels/searchresults/helpers/SearchTrackingHelper;", "getSearchTrackingHelper", "()Lcom/expedia/hotels/searchresults/helpers/SearchTrackingHelper;", "Lvt3/b;", "kotlin.jvm.PlatformType", "paramsSubject", "Lvt3/b;", "getParamsSubject", "()Lvt3/b;", "hotelResultsObservable", "getHotelResultsObservable", "filterResultsObservable", "getFilterResultsObservable", "Lp43/c;", "stepIndicatorDataObservable", "getStepIndicatorDataObservable", "showHotelSearchViewObservable", "getShowHotelSearchViewObservable", "Ln0/i1;", "mapOverlayVisibility", "Ln0/i1;", "getMapOverlayVisibility", "()Ln0/i1;", "sessionIdSubject", "getSessionIdSubject", "Lkotlin/Pair;", "fireHotelsSearchSubject", "getFireHotelsSearchSubject", "Lgc2/f;", "defaultChangeFlightClick", "getDefaultChangeFlightClick", "Lcom/expedia/bookings/data/ApiError;", "searchApiErrorObservable", "getSearchApiErrorObservable", "swpToggleClickSubject", "getSwpToggleClickSubject", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "<set-?>", "cachedParams$delegate", "getCachedParams", "setCachedParams", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;)V", "cachedParams", "fromPackages", "Z", "getFromPackages", "()Z", "setFromPackages", "fromPreBundlePackages", "getFromPreBundlePackages", "setFromPreBundlePackages", "fromPDP", "getFromPDP", "setFromPDP", "isPackagesNewLoaderEnabled", "setPackagesNewLoaderEnabled", "Lmd0/ak2;", "currentPackageType", "Lmd0/ak2;", "getCurrentPackageType", "()Lmd0/ak2;", "setCurrentPackageType", "(Lmd0/ak2;)V", "fromHotelPDPDeepLink", "getFromHotelPDPDeepLink", "setFromHotelPDPDeepLink", "shouldDisplayInterstitialAd", "getShouldDisplayInterstitialAd", "setShouldDisplayInterstitialAd", "Lvj0/d;", "sharedUiSignalProvider$delegate", "Lkotlin/Lazy;", "getSharedUiSignalProvider", "()Lvj0/d;", "sharedUiSignalProvider", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "getLineOfBusiness", "()Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "setLineOfBusiness", "(Lcom/expedia/bookings/platformfeatures/LineOfBusiness;)V", CarConstants.KEY_LINE_OF_BUSINESS, "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public abstract class BaseHotelResultsViewModel {
    public static final int $stable = 8;

    /* renamed from: cachedParams$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53449i1 cachedParams;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private ak2 currentPackageType;

    @NotNull
    private final C78332b<ProductActionParamFragment> defaultChangeFlightClick;

    @NotNull
    private final C78332b<HotelSearchResponse> filterResultsObservable;

    @NotNull
    private final C78332b<Pair<MultiItemSessionInfo, HotelSearchParams>> fireHotelsSearchSubject;
    private boolean fromHotelPDPDeepLink;
    private boolean fromPDP;
    private boolean fromPackages;
    private boolean fromPreBundlePackages;

    @NotNull
    private final C78332b<HotelSearchResponse> hotelResultsObservable;

    @NotNull
    private final HotelSearchManager hotelSearchManager;
    private boolean isPackagesNewLoaderEnabled;

    @NotNull
    private final InterfaceC53449i1<Boolean> mapOverlayVisibility;

    @NotNull
    private final C78332b<HotelSearchParams> paramsSubject;

    @NotNull
    private final C78332b<ApiError> searchApiErrorObservable;

    @NotNull
    private final SearchTrackingHelper searchTrackingHelper;

    @NotNull
    private final C78332b<MultiItemSessionInfo> sessionIdSubject;

    /* renamed from: sharedUiSignalProvider$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy sharedUiSignalProvider;
    private boolean shouldDisplayInterstitialAd;

    @NotNull
    private final C78332b<Unit> showHotelSearchViewObservable;

    @NotNull
    private final C78332b<StepIndicatorData> stepIndicatorDataObservable;

    @NotNull
    private final C78332b<Boolean> swpToggleClickSubject;

    public BaseHotelResultsViewModel(@NotNull HotelSearchManager hotelSearchManager, @NotNull SearchTrackingHelper searchTrackingHelper) {
        Intrinsics.checkNotNullParameter(hotelSearchManager, "hotelSearchManager");
        Intrinsics.checkNotNullParameter(searchTrackingHelper, "searchTrackingHelper");
        this.hotelSearchManager = hotelSearchManager;
        this.searchTrackingHelper = searchTrackingHelper;
        C78332b<HotelSearchParams> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.paramsSubject = c78332bM246056c;
        C78332b<HotelSearchResponse> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.hotelResultsObservable = c78332bM246056c2;
        C78332b<HotelSearchResponse> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.filterResultsObservable = c78332bM246056c3;
        C78332b<StepIndicatorData> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.stepIndicatorDataObservable = c78332bM246056c4;
        C78332b<Unit> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.showHotelSearchViewObservable = c78332bM246056c5;
        this.mapOverlayVisibility = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
        C78332b<MultiItemSessionInfo> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.sessionIdSubject = c78332bM246056c6;
        C78332b<Pair<MultiItemSessionInfo, HotelSearchParams>> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.fireHotelsSearchSubject = c78332bM246056c7;
        C78332b<ProductActionParamFragment> c78332bM246056c8 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c8, "create(...)");
        this.defaultChangeFlightClick = c78332bM246056c8;
        C78332b<ApiError> c78332bM246056c9 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c9, "create(...)");
        this.searchApiErrorObservable = c78332bM246056c9;
        C78332b<Boolean> c78332bM246056c10 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c10, "create(...)");
        this.swpToggleClickSubject = c78332bM246056c10;
        this.compositeDisposable = new C83961b();
        this.cachedParams = C53513x2.m167685f(null, null, 2, null);
        this.currentPackageType = ak2.f187879h;
        this.sharedUiSignalProvider = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.hotels.searchresults.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseHotelResultsViewModel.sharedUiSignalProvider_delegate$lambda$0();
            }
        });
    }

    public static /* synthetic */ void hideMapLoadingOverlay$default(BaseHotelResultsViewModel baseHotelResultsViewModel, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hideMapLoadingOverlay");
        }
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        baseHotelResultsViewModel.hideMapLoadingOverlay(z14);
    }

    public static /* synthetic */ void makeStepIndicatorCall$default(BaseHotelResultsViewModel baseHotelResultsViewModel, MultiItemSessionInfo multiItemSessionInfo, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: makeStepIndicatorCall");
        }
        if ((i14 & 1) != 0) {
            multiItemSessionInfo = null;
        }
        baseHotelResultsViewModel.makeStepIndicatorCall(multiItemSessionInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC77835d sharedUiSignalProvider_delegate$lambda$0() {
        return C33416e.f126056a.m99023f();
    }

    public final void clearCachedParamsFilterOptions() {
        SuggestionV4 suggestion;
        this.hotelSearchManager.getSearchByHotelNameFilterDestinationHolder().onNext(new Optional<>(null));
        HotelSearchParams cachedParams = getCachedParams();
        if (cachedParams != null && (suggestion = cachedParams.getSuggestion()) != null) {
            suggestion.filteredHotelId = null;
        }
        HotelSearchParams cachedParams2 = getCachedParams();
        if (cachedParams2 != null) {
            cachedParams2.setFilterOptions(new HotelFilterOptions());
        }
        HotelSearchParams cachedParams3 = getCachedParams();
        if (cachedParams3 != null) {
            cachedParams3.setFilterCriteria(new ShoppingSearchCriteriaInput(null, null, null, null, null, 31, null));
        }
    }

    public int getAvailableResultsCount(@NotNull HotelSearchResponse hotelSearchResponse) {
        Intrinsics.checkNotNullParameter(hotelSearchResponse, "hotelSearchResponse");
        return hotelSearchResponse.getTotalPropertiesCount();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final HotelSearchParams getCachedParams() {
        return (HotelSearchParams) this.cachedParams.getValue();
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @NotNull
    public final ak2 getCurrentPackageType() {
        return this.currentPackageType;
    }

    @NotNull
    public final C78332b<ProductActionParamFragment> getDefaultChangeFlightClick() {
        return this.defaultChangeFlightClick;
    }

    @NotNull
    public final C78332b<HotelSearchResponse> getFilterResultsObservable() {
        return this.filterResultsObservable;
    }

    @NotNull
    public final C78332b<Pair<MultiItemSessionInfo, HotelSearchParams>> getFireHotelsSearchSubject() {
        return this.fireHotelsSearchSubject;
    }

    public final boolean getFromHotelPDPDeepLink() {
        return this.fromHotelPDPDeepLink;
    }

    public final boolean getFromPDP() {
        return this.fromPDP;
    }

    public final boolean getFromPackages() {
        return this.fromPackages;
    }

    public final boolean getFromPreBundlePackages() {
        return this.fromPreBundlePackages;
    }

    @NotNull
    public final C78332b<HotelSearchResponse> getHotelResultsObservable() {
        return this.hotelResultsObservable;
    }

    @NotNull
    public final HotelSearchManager getHotelSearchManager() {
        return this.hotelSearchManager;
    }

    @NotNull
    public abstract LineOfBusiness getLineOfBusiness();

    @NotNull
    public final InterfaceC53449i1<Boolean> getMapOverlayVisibility() {
        return this.mapOverlayVisibility;
    }

    @NotNull
    public final C78332b<HotelSearchParams> getParamsSubject() {
        return this.paramsSubject;
    }

    @NotNull
    public final C78332b<ApiError> getSearchApiErrorObservable() {
        return this.searchApiErrorObservable;
    }

    public final HotelSearchParams getSearchParams() {
        return getCachedParams();
    }

    @NotNull
    public final SearchTrackingHelper getSearchTrackingHelper() {
        return this.searchTrackingHelper;
    }

    @NotNull
    public final C78332b<MultiItemSessionInfo> getSessionIdSubject() {
        return this.sessionIdSubject;
    }

    @NotNull
    public final InterfaceC77835d getSharedUiSignalProvider() {
        return (InterfaceC77835d) this.sharedUiSignalProvider.getValue();
    }

    public final boolean getShouldDisplayInterstitialAd() {
        return this.shouldDisplayInterstitialAd;
    }

    @NotNull
    public final C78332b<Unit> getShowHotelSearchViewObservable() {
        return this.showHotelSearchViewObservable;
    }

    @NotNull
    public final C78332b<StepIndicatorData> getStepIndicatorDataObservable() {
        return this.stepIndicatorDataObservable;
    }

    @NotNull
    public final C78332b<Boolean> getSwpToggleClickSubject() {
        return this.swpToggleClickSubject;
    }

    public void hideMapLoadingOverlay(boolean noSecondPage) {
        this.mapOverlayVisibility.setValue(Boolean.FALSE);
    }

    /* renamed from: isPackagesNewLoaderEnabled, reason: from getter */
    public final boolean getIsPackagesNewLoaderEnabled() {
        return this.isPackagesNewLoaderEnabled;
    }

    public abstract void makeStepIndicatorCall(MultiItemSessionInfo mSessionInfo);

    public void onDestroy() {
        this.compositeDisposable.m264282e();
    }

    public final void setCachedParams(HotelSearchParams hotelSearchParams) {
        this.cachedParams.setValue(hotelSearchParams);
    }

    public final void setCurrentPackageType(@NotNull ak2 ak2Var) {
        Intrinsics.checkNotNullParameter(ak2Var, "<set-?>");
        this.currentPackageType = ak2Var;
    }

    public final void setFromHotelPDPDeepLink(boolean z14) {
        this.fromHotelPDPDeepLink = z14;
    }

    public final void setFromPDP(boolean z14) {
        this.fromPDP = z14;
    }

    public final void setFromPackages(boolean z14) {
        this.fromPackages = z14;
    }

    public final void setFromPreBundlePackages(boolean z14) {
        this.fromPreBundlePackages = z14;
    }

    public abstract void setLineOfBusiness(@NotNull LineOfBusiness lineOfBusiness);

    public final void setPackagesNewLoaderEnabled(boolean z14) {
        this.isPackagesNewLoaderEnabled = z14;
    }

    public final void setShouldDisplayInterstitialAd(boolean z14) {
        this.shouldDisplayInterstitialAd = z14;
    }

    public abstract void showAlwaysOnSurvey(@NotNull Context context);

    public void showMapLoadingOverlay() {
        this.mapOverlayVisibility.setValue(Boolean.TRUE);
    }

    public abstract void showPersonalisedSurvey(@NotNull Context context);
}
