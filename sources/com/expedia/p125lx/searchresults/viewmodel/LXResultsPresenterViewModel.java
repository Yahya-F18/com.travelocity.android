package com.expedia.p125lx.searchresults.viewmodel;

import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.calendar.CalendarDateFormatter;
import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import com.expedia.bookings.androidcommon.trips.TripsNavUtils;
import com.expedia.bookings.androidcommon.trips.TripsViewDataHandler;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.p075lx.LxSearchParams;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatUtils;
import com.expedia.p125lx.common.DestinationData;
import com.expedia.p125lx.common.DestinationInputHelper;
import com.expedia.p125lx.common.LXFilterSelection;
import com.expedia.p125lx.common.LXUtils;
import com.expedia.p125lx.common.ResultsInfo;
import com.expedia.p125lx.common.SearchParamsInfo;
import com.expedia.p125lx.dependency.LXDependencySource;
import com.expedia.p125lx.error.LXErrorViewModel;
import com.expedia.p125lx.searchresults.onekey.OneKeyBannerInteraction;
import com.expedia.p125lx.tracking.LXResultsTrackingSource;
import com.expedia.util.Optional;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ActivityDestinationInput;
import nr2.C55921b;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import p431mf.AndroidActivityResultsActivitySearchQuery;
import p475of.ActivityMessagingCard;
import p707wk.ActivitySelectionClickAction;
import qz0.EnumC63456e;
import tz2.C74592x;
import vt3.C78332b;
import ws3.AbstractC80849q;
import ws3.InterfaceC80854v;
import xs3.C83961b;
import zs3.InterfaceC88513c;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88518h;
import zs3.InterfaceC88525o;
import zs3.InterfaceC88527q;

/* compiled from: LXResultsPresenterViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u000eJ\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u000eJ\r\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u000eJ\r\u0010\u001b\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u000eJ\r\u0010\u001c\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u000eJ\u0015\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u0012¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\f¢\u0006\u0004\b \u0010\u000eJ\u001d\u0010#\u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u000f¢\u0006\u0004\b#\u0010\u0014J\r\u0010$\u001a\u00020\f¢\u0006\u0004\b$\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010.\u001a\u0004\b/\u00100R%\u00103\u001a\u0010\u0012\f\u0012\n 2*\u0004\u0018\u00010\u00120\u0012018\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R=\u00108\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f 2*\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010707018\u0006¢\u0006\f\n\u0004\b8\u00104\u001a\u0004\b9\u00106R%\u0010;\u001a\u0010\u0012\f\u0012\n 2*\u0004\u0018\u00010:0:018\u0006¢\u0006\f\n\u0004\b;\u00104\u001a\u0004\b<\u00106R%\u0010=\u001a\u0010\u0012\f\u0012\n 2*\u0004\u0018\u00010\f0\f018\u0006¢\u0006\f\n\u0004\b=\u00104\u001a\u0004\b>\u00106R%\u0010@\u001a\u0010\u0012\f\u0012\n 2*\u0004\u0018\u00010?0?018\u0006¢\u0006\f\n\u0004\b@\u00104\u001a\u0004\bA\u00106R%\u0010B\u001a\u0010\u0012\f\u0012\n 2*\u0004\u0018\u00010?0?018\u0006¢\u0006\f\n\u0004\bB\u00104\u001a\u0004\bC\u00106R%\u0010D\u001a\u0010\u0012\f\u0012\n 2*\u0004\u0018\u00010?0?018\u0006¢\u0006\f\n\u0004\bD\u00104\u001a\u0004\bE\u00106R%\u0010F\u001a\u0010\u0012\f\u0012\n 2*\u0004\u0018\u00010\f0\f018\u0006¢\u0006\f\n\u0004\bF\u00104\u001a\u0004\bG\u00106R1\u0010J\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020I 2*\n\u0012\u0004\u0012\u00020I\u0018\u00010H0H018\u0006¢\u0006\f\n\u0004\bJ\u00104\u001a\u0004\bK\u00106R%\u0010L\u001a\u0010\u0012\f\u0012\n 2*\u0004\u0018\u00010\f0\f018\u0006¢\u0006\f\n\u0004\bL\u00104\u001a\u0004\bM\u00106R%\u0010N\u001a\u0010\u0012\f\u0012\n 2*\u0004\u0018\u00010\f0\f018\u0006¢\u0006\f\n\u0004\bN\u00104\u001a\u0004\bO\u00106R%\u0010P\u001a\u0010\u0012\f\u0012\n 2*\u0004\u0018\u00010?0?018\u0006¢\u0006\f\n\u0004\bP\u00104\u001a\u0004\bQ\u00106R%\u0010R\u001a\u0010\u0012\f\u0012\n 2*\u0004\u0018\u00010\f0\f018\u0006¢\u0006\f\n\u0004\bR\u00104\u001a\u0004\bS\u00106R%\u0010T\u001a\u0010\u0012\f\u0012\n 2*\u0004\u0018\u00010\f0\f018\u0006¢\u0006\f\n\u0004\bT\u00104\u001a\u0004\bU\u00106R\u0014\u0010W\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR0\u0010Y\u001a\u0010\u0012\f\u0012\n 2*\u0004\u0018\u00010?0?018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u00104\u001a\u0004\bZ\u00106\"\u0004\b[\u0010\\R%\u0010]\u001a\u0010\u0012\f\u0012\n 2*\u0004\u0018\u00010\f0\f018\u0006¢\u0006\f\n\u0004\b]\u00104\u001a\u0004\b^\u00106R\u0017\u0010`\u001a\u00020_8\u0006¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010cR\u001b\u0010i\u001a\u00020d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010hR\u001b\u0010n\u001a\u00020j8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bk\u0010f\u001a\u0004\bl\u0010mR\u0014\u0010p\u001a\u00020o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010q¨\u0006r"}, m122960d2 = {"Lcom/expedia/lx/searchresults/viewmodel/LXResultsPresenterViewModel;", "", "Lcom/expedia/lx/dependency/LXDependencySource;", "lxDependencySource", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "tripsViewDataHandler", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "tripsNavigationEventProducer", "Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "tripsNavUtils", "<init>", "(Lcom/expedia/lx/dependency/LXDependencySource;Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;)V", "", "toggleShopWithPointsState", "()V", "Lorg/joda/time/LocalDate;", "start", "end", "", "getDateText", "(Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;)Ljava/lang/String;", "resetResultPresenter", "", "getAppliedFilterCount", "()I", "trackLocationSearchBox", "trackLXMapCloseButtonClicked", "trackLXMapListButtonClicked", "trackLXMapToggleButtonClicked", "activityPrice", "trackLXMapMarkerClicked", "(Ljava/lang/String;)V", "trackAllFiltersModalOpened", "startDate", "endDate", "getDateRangeText", "cleanup", "Lcom/expedia/lx/dependency/LXDependencySource;", "getLxDependencySource", "()Lcom/expedia/lx/dependency/LXDependencySource;", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "getTripsViewDataHandler", "()Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "getTripsNavigationEventProducer", "()Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "getTripsNavUtils", "()Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "Lvt3/b;", "kotlin.jvm.PlatformType", "titleStream", "Lvt3/b;", "getTitleStream", "()Lvt3/b;", "Lkotlin/Pair;", "subtitleStream", "getSubtitleStream", "Lcom/expedia/bookings/data/lx/LxSearchParams;", "lxSearchParamsStream", "getLxSearchParamsStream", "showErrorScreenStream", "getShowErrorScreenStream", "", "resultsWidgetVisibilityStream", "getResultsWidgetVisibilityStream", "errorWidgetVisibilityStream", "getErrorWidgetVisibilityStream", "sortFilterButtonVisibilityStream", "getSortFilterButtonVisibilityStream", "trackFilteredResultStream", "getTrackFilteredResultStream", "Lcom/expedia/util/Optional;", "Lcom/expedia/lx/common/SearchParamsInfo;", "newSearchParamsWithFilters", "getNewSearchParamsWithFilters", "applyServerFiltersStream", "getApplyServerFiltersStream", "showModifySearchStream", "getShowModifySearchStream", "modifySearchVisibilityStream", "getModifySearchVisibilityStream", "swpToggleStream", "getSwpToggleStream", "hideSwpLoaderStream", "getHideSwpLoaderStream", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "lxToolbarCloseBtn", "getLxToolbarCloseBtn", "setLxToolbarCloseBtn", "(Lvt3/b;)V", "mapClickedStream", "getMapClickedStream", "Lxs3/b;", "disposable", "Lxs3/b;", "getDisposable", "()Lxs3/b;", "Lcom/expedia/lx/searchresults/viewmodel/LXSearchResultsViewModel;", "lxSearchResultsViewModel$delegate", "Lkotlin/Lazy;", "getLxSearchResultsViewModel", "()Lcom/expedia/lx/searchresults/viewmodel/LXSearchResultsViewModel;", "lxSearchResultsViewModel", "Lcom/expedia/lx/error/LXErrorViewModel;", "errorWidgetViewModel$delegate", "getErrorWidgetViewModel", "()Lcom/expedia/lx/error/LXErrorViewModel;", "errorWidgetViewModel", "Lcom/expedia/lx/tracking/LXResultsTrackingSource;", "resultsTracking", "Lcom/expedia/lx/tracking/LXResultsTrackingSource;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class LXResultsPresenterViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Unit> applyServerFiltersStream;

    @NotNull
    private final C83961b disposable;

    /* renamed from: errorWidgetViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy errorWidgetViewModel;

    @NotNull
    private final C78332b<Boolean> errorWidgetVisibilityStream;

    @NotNull
    private final C78332b<Unit> hideSwpLoaderStream;

    @NotNull
    private final LXDependencySource lxDependencySource;

    @NotNull
    private final C78332b<LxSearchParams> lxSearchParamsStream;

    /* renamed from: lxSearchResultsViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy lxSearchResultsViewModel;

    @NotNull
    private C78332b<Boolean> lxToolbarCloseBtn;

    @NotNull
    private final C78332b<Unit> mapClickedStream;

    @NotNull
    private final C78332b<Boolean> modifySearchVisibilityStream;

    @NotNull
    private final C78332b<Optional<SearchParamsInfo>> newSearchParamsWithFilters;

    @NotNull
    private final LXResultsTrackingSource resultsTracking;

    @NotNull
    private final C78332b<Boolean> resultsWidgetVisibilityStream;

    @NotNull
    private final C78332b<Unit> showErrorScreenStream;

    @NotNull
    private final C78332b<Unit> showModifySearchStream;

    @NotNull
    private final C78332b<Boolean> sortFilterButtonVisibilityStream;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final C78332b<Pair<LocalDate, LocalDate>> subtitleStream;

    @NotNull
    private final C78332b<Unit> swpToggleStream;

    @NotNull
    private final C78332b<String> titleStream;

    @NotNull
    private final C78332b<Unit> trackFilteredResultStream;

    @NotNull
    private final TripsNavUtils tripsNavUtils;

    @NotNull
    private final TripsNavigationEventProducer tripsNavigationEventProducer;

    @NotNull
    private final TripsViewDataHandler tripsViewDataHandler;

    public LXResultsPresenterViewModel(@NotNull LXDependencySource lxDependencySource, @NotNull TripsViewDataHandler tripsViewDataHandler, @NotNull TripsNavigationEventProducer tripsNavigationEventProducer, @NotNull TripsNavUtils tripsNavUtils) {
        Intrinsics.checkNotNullParameter(lxDependencySource, "lxDependencySource");
        Intrinsics.checkNotNullParameter(tripsViewDataHandler, "tripsViewDataHandler");
        Intrinsics.checkNotNullParameter(tripsNavigationEventProducer, "tripsNavigationEventProducer");
        Intrinsics.checkNotNullParameter(tripsNavUtils, "tripsNavUtils");
        this.lxDependencySource = lxDependencySource;
        this.tripsViewDataHandler = tripsViewDataHandler;
        this.tripsNavigationEventProducer = tripsNavigationEventProducer;
        this.tripsNavUtils = tripsNavUtils;
        C78332b<String> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.titleStream = c78332bM246056c;
        C78332b<Pair<LocalDate, LocalDate>> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.subtitleStream = c78332bM246056c2;
        C78332b<LxSearchParams> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.lxSearchParamsStream = c78332bM246056c3;
        C78332b<Unit> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.showErrorScreenStream = c78332bM246056c4;
        C78332b<Boolean> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.resultsWidgetVisibilityStream = c78332bM246056c5;
        C78332b<Boolean> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.errorWidgetVisibilityStream = c78332bM246056c6;
        C78332b<Boolean> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.sortFilterButtonVisibilityStream = c78332bM246056c7;
        C78332b<Unit> c78332bM246056c8 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c8, "create(...)");
        this.trackFilteredResultStream = c78332bM246056c8;
        C78332b<Optional<SearchParamsInfo>> c78332bM246056c9 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c9, "create(...)");
        this.newSearchParamsWithFilters = c78332bM246056c9;
        C78332b<Unit> c78332bM246056c10 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c10, "create(...)");
        this.applyServerFiltersStream = c78332bM246056c10;
        C78332b<Unit> c78332bM246056c11 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c11, "create(...)");
        this.showModifySearchStream = c78332bM246056c11;
        C78332b<Boolean> c78332bM246056c12 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c12, "create(...)");
        this.modifySearchVisibilityStream = c78332bM246056c12;
        C78332b<Unit> c78332bM246056c13 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c13, "create(...)");
        this.swpToggleStream = c78332bM246056c13;
        C78332b<Unit> c78332bM246056c14 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c14, "create(...)");
        this.hideSwpLoaderStream = c78332bM246056c14;
        this.stringSource = lxDependencySource.getStringSource();
        C78332b<Boolean> c78332bM246056c15 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c15, "create(...)");
        this.lxToolbarCloseBtn = c78332bM246056c15;
        C78332b<Unit> c78332bM246056c16 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c16, "create(...)");
        this.mapClickedStream = c78332bM246056c16;
        C83961b c83961b = new C83961b();
        this.disposable = c83961b;
        this.lxSearchResultsViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.searchresults.viewmodel.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXResultsPresenterViewModel.lxSearchResultsViewModel_delegate$lambda$0(this.f53369d);
            }
        });
        this.errorWidgetViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.searchresults.viewmodel.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXResultsPresenterViewModel.errorWidgetViewModel_delegate$lambda$1(this.f53370d);
            }
        });
        this.resultsTracking = lxDependencySource.getLxResultsTracking();
        c83961b.m264281d(c78332bM246056c3.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.viewmodel.LXResultsPresenterViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(LxSearchParams lxSearchParams) {
                AbstractC46506w0<String> abstractC46506w0M149176e;
                String strM146515a;
                ActivityDestinationInput activityDestinationInput = lxSearchParams.getActivityDestinationInput();
                if (activityDestinationInput != null && (abstractC46506w0M149176e = activityDestinationInput.m149176e()) != null && (strM146515a = abstractC46506w0M149176e.m146515a()) != null) {
                    LXResultsPresenterViewModel.this.getTitleStream().onNext(strM146515a);
                }
                LXResultsPresenterViewModel.this.getSubtitleStream().onNext(new Pair<>(lxSearchParams.getActivityStartDate(), lxSearchParams.getActivityEndDate()));
                LXResultsPresenterViewModel.this.getLxSearchResultsViewModel().getLxSearchParamsStream().onNext(lxSearchParams);
            }
        }), getLxSearchResultsViewModel().getAreResultAvailableStream().subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.viewmodel.LXResultsPresenterViewModel.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean bool) {
                LXResultsPresenterViewModel.this.getSortFilterButtonVisibilityStream().onNext(bool);
                LXResultsPresenterViewModel.this.getHideSwpLoaderStream().onNext(Unit.f159932a);
            }
        }), getLxSearchResultsViewModel().getResultsInfoStream().subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.viewmodel.LXResultsPresenterViewModel.3
            @Override // zs3.InterfaceC88517g
            public final void accept(ResultsInfo resultsInfo) {
                C78332b<String> titleStream = LXResultsPresenterViewModel.this.getTitleStream();
                AndroidActivityResultsActivitySearchQuery.ResolvedRegion resolvedRegion = resultsInfo.getSearchSummary().getResolvedRegion();
                String fullRegionName = resolvedRegion != null ? resolvedRegion.getFullRegionName() : null;
                if (fullRegionName == null) {
                    fullRegionName = "";
                }
                titleStream.onNext(fullRegionName);
            }
        }), AbstractC80849q.merge(getLxSearchResultsViewModel().getLxResultsRecyclerAdapterViewModel().getHeaderViewHolderViewModel().getSwpToggleStream(), getLxSearchResultsViewModel().getLxResultsRecyclerAdapterViewModel().getOneKeySwpChanged()).subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.viewmodel.LXResultsPresenterViewModel.4
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                LXResultsPresenterViewModel.this.toggleShopWithPointsState();
            }
        }), lxDependencySource.getSwpApplied().subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.viewmodel.LXResultsPresenterViewModel.5
            @Override // zs3.InterfaceC88517g
            public final void accept(OneKeyBannerInteraction oneKeyBannerInteraction) {
                if (Intrinsics.m123810e(oneKeyBannerInteraction, OneKeyBannerInteraction.OneKeyStateToggled.INSTANCE)) {
                    LXResultsPresenterViewModel.this.toggleShopWithPointsState();
                }
            }
        }), c78332bM246056c8.withLatestFrom(getLxSearchResultsViewModel().getResultsInfoStream(), new InterfaceC88513c() { // from class: com.expedia.lx.searchresults.viewmodel.LXResultsPresenterViewModel.6
            @Override // zs3.InterfaceC88513c
            public /* bridge */ /* synthetic */ Object apply(Object obj, Object obj2) {
                apply((Unit) obj, (ResultsInfo) obj2);
                return Unit.f159932a;
            }

            public final void apply(Unit unit, ResultsInfo resultsInfo) {
                LXSearchResultsViewModel lxSearchResultsViewModel = LXResultsPresenterViewModel.this.getLxSearchResultsViewModel();
                Intrinsics.m123812g(resultsInfo);
                lxSearchResultsViewModel.trackAppLXSearch(resultsInfo);
            }
        }).subscribe(), getLxSearchResultsViewModel().getShowModifySearchVisibilityStream().subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.viewmodel.LXResultsPresenterViewModel.7
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                LXResultsPresenterViewModel.this.getModifySearchVisibilityStream().onNext(Boolean.TRUE);
            }
        }), getErrorWidgetViewModel().getHandlePaginationError().withLatestFrom(c78332bM246056c3, new InterfaceC88513c() { // from class: com.expedia.lx.searchresults.viewmodel.LXResultsPresenterViewModel.8
            @Override // zs3.InterfaceC88513c
            public /* bridge */ /* synthetic */ Object apply(Object obj, Object obj2) {
                apply((Unit) obj, (LxSearchParams) obj2);
                return Unit.f159932a;
            }

            public final void apply(Unit unit, LxSearchParams lxSearchParams) {
                LXResultsPresenterViewModel.this.getLxSearchResultsViewModel().getHandlePaginationError().onNext(Integer.valueOf(lxSearchParams.getStartIndex()));
            }
        }).subscribe());
        getLxSearchResultsViewModel().getQuickFilterClicked().withLatestFrom(c78332bM246056c3, getLxSearchResultsViewModel().getResultsInfoStream(), new InterfaceC88518h() { // from class: com.expedia.lx.searchresults.viewmodel.LXResultsPresenterViewModel.9
            @Override // zs3.InterfaceC88518h
            public final Optional<SearchParamsInfo> apply(ActivityMessagingCard.ClickAction clickAction, LxSearchParams lxSearchParams, ResultsInfo resultsInfo) {
                LXUtils lXUtils = LXUtils.INSTANCE;
                Intrinsics.m123812g(lxSearchParams);
                IFetchResources fetchResources = LXResultsPresenterViewModel.this.getLxDependencySource().getFetchResources();
                DestinationInputHelper destinationInputHelper = LXResultsPresenterViewModel.this.getLxDependencySource().getDestinationInputHelper();
                AndroidActivityResultsActivitySearchQuery.ResolvedRegion resolvedRegion = resultsInfo.getSearchSummary().getResolvedRegion();
                ArrayList arrayList = null;
                String fullRegionName = resolvedRegion != null ? resolvedRegion.getFullRegionName() : null;
                AndroidActivityResultsActivitySearchQuery.ResolvedRegion resolvedRegion2 = resultsInfo.getSearchSummary().getResolvedRegion();
                SearchParamsInfo searchParamsInfoPrepareSearchParamsInfo = lXUtils.prepareSearchParamsInfo(lxSearchParams, fetchResources, destinationInputHelper.buildDestinationInput(new DestinationData(null, null, fullRegionName, resolvedRegion2 != null ? resolvedRegion2.getRegionId() : null, 3, null)));
                ActivitySelectionClickAction activitySelectionClickAction = clickAction.getActivitySelectionClickAction();
                if (activitySelectionClickAction != null) {
                    List<ActivitySelectionClickAction.SelectionList> listM252140a = activitySelectionClickAction.m252140a();
                    if (listM252140a != null) {
                        List<ActivitySelectionClickAction.SelectionList> list = listM252140a;
                        arrayList = new ArrayList(C41064g.m123540y(list, 10));
                        for (ActivitySelectionClickAction.SelectionList selectionList : list) {
                            arrayList.add(new LXFilterSelection(selectionList.getId(), selectionList.getValue()));
                        }
                    }
                    searchParamsInfoPrepareSearchParamsInfo.setFiltersSelections(arrayList);
                }
                if (searchParamsInfoPrepareSearchParamsInfo.getFiltersSelections() == null) {
                    LXResultsPresenterViewModel.this.getLxDependencySource().getLxResultsMapper().reset();
                }
                return new Optional<>(searchParamsInfoPrepareSearchParamsInfo);
            }
        }).subscribe(c78332bM246056c9);
        c78332bM246056c10.withLatestFrom(c78332bM246056c3, getLxSearchResultsViewModel().getResultsInfoStream(), new InterfaceC88518h() { // from class: com.expedia.lx.searchresults.viewmodel.LXResultsPresenterViewModel.10

            /* compiled from: LXResultsPresenterViewModel.kt */
            @Metadata(m122959d1 = {"\u0000\u001b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u001b\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\b\u001a\n \u0004*\u0004\u0018\u00010\t0\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"com/expedia/lx/searchresults/viewmodel/LXResultsPresenterViewModel$10$1", "", "searchParams", "Lcom/expedia/bookings/data/lx/LxSearchParams;", "kotlin.jvm.PlatformType", "getSearchParams", "()Lcom/expedia/bookings/data/lx/LxSearchParams;", "Lcom/expedia/bookings/data/lx/LxSearchParams;", "resultsInfo", "Lcom/expedia/lx/common/ResultsInfo;", "getResultsInfo", "()Lcom/expedia/lx/common/ResultsInfo;", "Lcom/expedia/lx/common/ResultsInfo;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: com.expedia.lx.searchresults.viewmodel.LXResultsPresenterViewModel$10$1, reason: invalid class name */
            public static final class AnonymousClass1 {
                private final ResultsInfo resultsInfo;
                private final LxSearchParams searchParams;

                public AnonymousClass1(LxSearchParams lxSearchParams, ResultsInfo resultsInfo) {
                    this.searchParams = lxSearchParams;
                    this.resultsInfo = resultsInfo;
                }

                public final ResultsInfo getResultsInfo() {
                    return this.resultsInfo;
                }

                public final LxSearchParams getSearchParams() {
                    return this.searchParams;
                }
            }

            @Override // zs3.InterfaceC88518h
            public final AnonymousClass1 apply(Unit unit, LxSearchParams lxSearchParams, ResultsInfo resultsInfo) {
                return new AnonymousClass1(lxSearchParams, resultsInfo);
            }
        }).filter(new InterfaceC88527q() { // from class: com.expedia.lx.searchresults.viewmodel.LXResultsPresenterViewModel.11
            @Override // zs3.InterfaceC88527q
            public final boolean test(C1632010.AnonymousClass1 it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return LXResultsPresenterViewModel.this.getLxDependencySource().getLxResultsMapper().areNewFiltersApplied();
            }
        }).map(new InterfaceC88525o() { // from class: com.expedia.lx.searchresults.viewmodel.LXResultsPresenterViewModel.12
            @Override // zs3.InterfaceC88525o
            public final Optional<SearchParamsInfo> apply(C1632010.AnonymousClass1 it) {
                Intrinsics.checkNotNullParameter(it, "it");
                LXUtils lXUtils = LXUtils.INSTANCE;
                LxSearchParams searchParams = it.getSearchParams();
                Intrinsics.checkNotNullExpressionValue(searchParams, "<get-searchParams>(...)");
                IFetchResources fetchResources = LXResultsPresenterViewModel.this.getLxDependencySource().getFetchResources();
                DestinationInputHelper destinationInputHelper = LXResultsPresenterViewModel.this.getLxDependencySource().getDestinationInputHelper();
                AndroidActivityResultsActivitySearchQuery.ResolvedRegion resolvedRegion = it.getResultsInfo().getSearchSummary().getResolvedRegion();
                String fullRegionName = resolvedRegion != null ? resolvedRegion.getFullRegionName() : null;
                AndroidActivityResultsActivitySearchQuery.ResolvedRegion resolvedRegion2 = it.getResultsInfo().getSearchSummary().getResolvedRegion();
                SearchParamsInfo searchParamsInfoPrepareSearchParamsInfo = lXUtils.prepareSearchParamsInfo(searchParams, fetchResources, destinationInputHelper.buildDestinationInput(new DestinationData(null, null, fullRegionName, resolvedRegion2 != null ? resolvedRegion2.getRegionId() : null, 3, null)));
                searchParamsInfoPrepareSearchParamsInfo.setFiltersSelections(LXResultsPresenterViewModel.this.getLxDependencySource().getLxResultsMapper().getNewFiltersApplied());
                return new Optional<>(searchParamsInfoPrepareSearchParamsInfo);
            }
        }).subscribe(c78332bM246056c9);
        getErrorWidgetViewModel().getShowErrorScreen().subscribe(c78332bM246056c4);
        if (TnLEvaluator.DefaultImpls.isVariant$default(lxDependencySource.getTnLEvaluator(), TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null)) {
            c83961b.mo25118a(c78332bM246056c3.take(1L).flatMap(new InterfaceC88525o() { // from class: com.expedia.lx.searchresults.viewmodel.LXResultsPresenterViewModel.13
                @Override // zs3.InterfaceC88525o
                public final InterfaceC80854v<? extends Boolean> apply(LxSearchParams lxSearchParams) {
                    return LXResultsPresenterViewModel.this.getLxDependencySource().getUserLoginStateChangeListener().getUserLoginStateChanged().filter(new InterfaceC88527q() { // from class: com.expedia.lx.searchresults.viewmodel.LXResultsPresenterViewModel.13.1
                        @Override // zs3.InterfaceC88527q
                        public final boolean test(Boolean it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            return it.booleanValue();
                        }
                    }).distinct();
                }
            }).subscribe((InterfaceC88517g<? super R>) new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.viewmodel.LXResultsPresenterViewModel.14
                @Override // zs3.InterfaceC88517g
                public final void accept(Boolean it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    LxSearchParams lxSearchParams = LXResultsPresenterViewModel.this.getLxDependencySource().getLxState().searchParams;
                    Intrinsics.m123812g(lxSearchParams);
                    LxSearchParams lxSearchParamsBuild = new LxSearchParams.Builder(lxSearchParams).hasShopWithPoints(true).build();
                    LXResultsPresenterViewModel.this.resultsTracking.trackSWPToggle(true);
                    LXResultsPresenterViewModel.this.getLxDependencySource().getLxState().searchParams = lxSearchParamsBuild;
                    LXResultsPresenterViewModel.this.getSwpToggleStream().onNext(Unit.f159932a);
                }
            }));
        }
        lxDependencySource.getLxResultsMapper().reset();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXErrorViewModel errorWidgetViewModel_delegate$lambda$1(LXResultsPresenterViewModel lXResultsPresenterViewModel) {
        return new LXErrorViewModel(lXResultsPresenterViewModel.lxDependencySource.getStringSource(), lXResultsPresenterViewModel.lxDependencySource.getLxResultsTracking(), lXResultsPresenterViewModel.lxDependencySource.getBrandNameSource(), lXResultsPresenterViewModel.lxDependencySource.getFetchResources());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXSearchResultsViewModel lxSearchResultsViewModel_delegate$lambda$0(LXResultsPresenterViewModel lXResultsPresenterViewModel) {
        return new LXSearchResultsViewModel(lXResultsPresenterViewModel.lxDependencySource, null, null, lXResultsPresenterViewModel.tripsViewDataHandler, lXResultsPresenterViewModel.tripsNavigationEventProducer, lXResultsPresenterViewModel.tripsNavUtils, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toggleShopWithPointsState() {
        LxSearchParams lxSearchParams = this.lxDependencySource.getLxState().searchParams;
        this.resultsTracking.trackSWPToggle(!lxSearchParams.getShopWithPoints());
        Intrinsics.m123812g(lxSearchParams);
        this.lxDependencySource.getLxState().searchParams = new LxSearchParams.Builder(lxSearchParams).hasShopWithPoints(!lxSearchParams.getShopWithPoints()).startIndex(0).build();
        this.swpToggleStream.onNext(Unit.f159932a);
    }

    public final void cleanup() {
        this.disposable.m264282e();
    }

    public final int getAppliedFilterCount() {
        return this.lxDependencySource.getLxResultsMapper().getAppliedFilterCount();
    }

    @NotNull
    public final C78332b<Unit> getApplyServerFiltersStream() {
        return this.applyServerFiltersStream;
    }

    @NotNull
    public final String getDateRangeText(@NotNull LocalDate startDate, @NotNull LocalDate endDate) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        return endDate.isEqual(startDate) ? LocaleBasedDateFormatUtils.localDateToMMMd(startDate) : this.lxDependencySource.getStringSource().template(C10001R.string.start_dash_end_date_range_TEMPLATE).put("startdate", LocaleBasedDateFormatUtils.localDateToMMMd(startDate)).put("enddate", LocaleBasedDateFormatUtils.localDateToMMMd(endDate)).format().toString();
    }

    @NotNull
    public final String getDateText(@NotNull LocalDate start, LocalDate end) {
        Intrinsics.checkNotNullParameter(start, "start");
        return (end == null || Intrinsics.m123810e(end, start)) ? CalendarDateFormatter.INSTANCE.formatStart(start) : CalendarDateFormatter.INSTANCE.formatStartToEnd(this.stringSource, start, end);
    }

    @NotNull
    public final C83961b getDisposable() {
        return this.disposable;
    }

    @NotNull
    public final LXErrorViewModel getErrorWidgetViewModel() {
        return (LXErrorViewModel) this.errorWidgetViewModel.getValue();
    }

    @NotNull
    public final C78332b<Boolean> getErrorWidgetVisibilityStream() {
        return this.errorWidgetVisibilityStream;
    }

    @NotNull
    public final C78332b<Unit> getHideSwpLoaderStream() {
        return this.hideSwpLoaderStream;
    }

    @NotNull
    public final LXDependencySource getLxDependencySource() {
        return this.lxDependencySource;
    }

    @NotNull
    public final C78332b<LxSearchParams> getLxSearchParamsStream() {
        return this.lxSearchParamsStream;
    }

    @NotNull
    public final LXSearchResultsViewModel getLxSearchResultsViewModel() {
        return (LXSearchResultsViewModel) this.lxSearchResultsViewModel.getValue();
    }

    @NotNull
    public final C78332b<Boolean> getLxToolbarCloseBtn() {
        return this.lxToolbarCloseBtn;
    }

    @NotNull
    public final C78332b<Unit> getMapClickedStream() {
        return this.mapClickedStream;
    }

    @NotNull
    public final C78332b<Boolean> getModifySearchVisibilityStream() {
        return this.modifySearchVisibilityStream;
    }

    @NotNull
    public final C78332b<Optional<SearchParamsInfo>> getNewSearchParamsWithFilters() {
        return this.newSearchParamsWithFilters;
    }

    @NotNull
    public final C78332b<Boolean> getResultsWidgetVisibilityStream() {
        return this.resultsWidgetVisibilityStream;
    }

    @NotNull
    public final C78332b<Unit> getShowErrorScreenStream() {
        return this.showErrorScreenStream;
    }

    @NotNull
    public final C78332b<Unit> getShowModifySearchStream() {
        return this.showModifySearchStream;
    }

    @NotNull
    public final C78332b<Boolean> getSortFilterButtonVisibilityStream() {
        return this.sortFilterButtonVisibilityStream;
    }

    @NotNull
    public final C78332b<Pair<LocalDate, LocalDate>> getSubtitleStream() {
        return this.subtitleStream;
    }

    @NotNull
    public final C78332b<Unit> getSwpToggleStream() {
        return this.swpToggleStream;
    }

    @NotNull
    public final C78332b<String> getTitleStream() {
        return this.titleStream;
    }

    @NotNull
    public final C78332b<Unit> getTrackFilteredResultStream() {
        return this.trackFilteredResultStream;
    }

    @NotNull
    public final TripsNavUtils getTripsNavUtils() {
        return this.tripsNavUtils;
    }

    @NotNull
    public final TripsNavigationEventProducer getTripsNavigationEventProducer() {
        return this.tripsNavigationEventProducer;
    }

    @NotNull
    public final TripsViewDataHandler getTripsViewDataHandler() {
        return this.tripsViewDataHandler;
    }

    public final void resetResultPresenter() {
        C78332b<Boolean> c78332b = this.modifySearchVisibilityStream;
        Boolean bool = Boolean.FALSE;
        c78332b.onNext(bool);
        getLxSearchResultsViewModel().getShowLoadingStream().onNext(Unit.f159932a);
        this.errorWidgetVisibilityStream.onNext(bool);
        this.resultsWidgetVisibilityStream.onNext(Boolean.TRUE);
    }

    public final void setLxToolbarCloseBtn(@NotNull C78332b<Boolean> c78332b) {
        Intrinsics.checkNotNullParameter(c78332b, "<set-?>");
        this.lxToolbarCloseBtn = c78332b;
    }

    public final void trackAllFiltersModalOpened() {
        C55921b.m174486c(C74592x.m234673a(this.resultsTracking), EnumC63456e.f253219h, null, 2, null);
    }

    public final void trackLXMapCloseButtonClicked() {
        this.resultsTracking.trackLXMapCloseClick();
    }

    public final void trackLXMapListButtonClicked() {
        this.resultsTracking.trackLXMapListClick();
    }

    public final void trackLXMapMarkerClicked(@NotNull String activityPrice) {
        Intrinsics.checkNotNullParameter(activityPrice, "activityPrice");
        this.resultsTracking.trackLXMapMarkerClick(activityPrice);
    }

    public final void trackLXMapToggleButtonClicked() {
        this.resultsTracking.trackLXMapToggleClick();
    }

    public final void trackLocationSearchBox() {
        this.resultsTracking.trackLocationSearchBox();
    }
}
