package com.expedia.bookings.tripplanning;

import com.expedia.bookings.androidcommon.navigation.HotelLauncher;
import com.expedia.bookings.androidcommon.utils.LaunchDataItem;
import com.expedia.bookings.data.ChildTraveler;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.launch.pullrefresh.PullRefreshMessageDataItem;
import com.expedia.bookings.launch.pullrefresh.PullRefreshMessageViewModel;
import com.expedia.bookings.navigation.FlightLauncher;
import com.expedia.bookings.p090vo.RecentSearchSection;
import com.expedia.bookings.p090vo.SearchHistoryFilter;
import com.expedia.bookings.p090vo.TripOverviewRecentSearchItems;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.tripplanning.car.TripPlanningCarSectionUseCase;
import com.expedia.bookings.tripplanning.crosssell.TripPlanningHotelXSellDataItem;
import com.expedia.bookings.tripplanning.crosssell.TripPlanningHotelXSellViewModel;
import com.expedia.bookings.tripplanning.directword.TripPlanningDirectWordDataItemFactory;
import com.expedia.bookings.tripplanning.domain.CouponBannerUseCase;
import com.expedia.bookings.tripplanning.domain.RecentSearchesUseCase;
import com.expedia.bookings.tripplanning.domain.TravelGuideUseCase;
import com.expedia.bookings.tripplanning.domain.TripPlanningItemsUseCase;
import com.expedia.bookings.tripplanning.domain.TripPlanningLXSectionUseCase;
import com.expedia.bookings.tripplanning.domain.TripPlanningPropertyUnintendedUseCase;
import com.expedia.bookings.tripplanning.flight.TripPlanningFlightSearchCardViewModel;
import com.expedia.bookings.tripplanning.flight.TripPlanningFlightSectionUseCase;
import com.expedia.bookings.tripplanning.searchcard.TripPlanningSearchCardDataItem;
import com.expedia.bookings.tripplanning.searchcard.TripPlanningSearchCardViewModel;
import com.expedia.cars.utils.Navigation;
import com.expedia.flights.search.params.FlightSearchParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import qt3.C63080b;
import vt3.AbstractC78335e;
import vt3.C78331a;
import vt3.C78332b;
import ws3.AbstractC80849q;
import ws3.InterfaceC80854v;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88522l;
import zs3.InterfaceC88525o;
import zs3.InterfaceC88527q;

/* compiled from: TripPlanningFoldersViewModel.kt */
@Metadata(m122959d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b!\u0010\"J)\u0010)\u001a\u00020(2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%H\u0002¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020(¢\u0006\u0004\b+\u0010,J7\u00101\u001a\u00020(2\u0006\u0010.\u001a\u00020-2\u0006\u0010&\u001a\u00020-2\u0006\u0010'\u001a\u00020-2\u0006\u0010/\u001a\u00020-2\b\u00100\u001a\u0004\u0018\u00010-¢\u0006\u0004\b1\u00102J7\u00103\u001a\u00020(2\u0006\u0010.\u001a\u00020-2\u0006\u0010&\u001a\u00020-2\u0006\u0010'\u001a\u00020-2\u0006\u0010/\u001a\u00020-2\b\u00100\u001a\u0004\u0018\u00010-¢\u0006\u0004\b3\u00102R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00104R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00105R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00106R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00107R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00108R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00109R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010:R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010;R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010<R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010=R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010>R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010?R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010@R\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010AR\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010F\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR&\u0010L\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020K0J0I0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010N\u001a\u0004\u0018\u00010 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR&\u0010P\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020K0J0I0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010MR&\u0010Q\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020K0J0I0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010MR \u0010R\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0I0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010MR&\u0010S\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020K0J0I0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010MR \u0010T\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020K0J0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010MR \u0010U\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020K0J0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010MR\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020B0V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR,\u0010Y\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020K0J0I0V8\u0002X\u0082\u0004¢\u0006\f\n\u0004\bY\u0010X\u0012\u0004\bZ\u0010,R\u0017\u0010\\\u001a\u00020[8\u0006¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R#\u0010`\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020K0J0V8\u0006¢\u0006\f\n\u0004\b`\u0010X\u001a\u0004\ba\u0010bR\u001d\u0010c\u001a\b\u0012\u0004\u0012\u00020B0V8\u0006¢\u0006\f\n\u0004\bc\u0010X\u001a\u0004\bc\u0010bR\u001d\u0010d\u001a\b\u0012\u0004\u0012\u00020B0V8\u0006¢\u0006\f\n\u0004\bd\u0010X\u001a\u0004\bd\u0010bR%\u0010g\u001a\u0010\u0012\f\u0012\n f*\u0004\u0018\u00010(0(0e8\u0006¢\u0006\f\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j¨\u0006k"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/TripPlanningFoldersViewModel;", "", "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "hotelLauncher", "Lcom/expedia/bookings/navigation/FlightLauncher;", "flightLauncher", "Lcom/expedia/bookings/tripplanning/TripPlanningFoldersTracking;", "tripPlanningFoldersTracking", "Lcom/expedia/bookings/tripplanning/domain/TripPlanningItemsUseCase;", "tripPlanningItemsUseCase", "Lcom/expedia/bookings/tripplanning/domain/CouponBannerUseCase;", "couponBannerUseCase", "Lcom/expedia/bookings/tripplanning/domain/TripPlanningLXSectionUseCase;", "lxSectionUseCase", "Lcom/expedia/bookings/tripplanning/domain/RecentSearchesUseCase;", "recentSearchesUseCase", "Lcom/expedia/bookings/tripplanning/domain/TravelGuideUseCase;", "travelGuideUseCase", "Lcom/expedia/bookings/tripplanning/domain/TripPlanningPropertyUnintendedUseCase;", "propertyUnintendedUseCase", "Lcom/expedia/bookings/tripplanning/car/TripPlanningCarSectionUseCase;", "carSectionUseCase", "Lcom/expedia/bookings/tripplanning/flight/TripPlanningFlightSectionUseCase;", "flightSectionUseCase", "Lcom/expedia/bookings/launch/pullrefresh/PullRefreshMessageViewModel;", "pullRefreshMessageViewModel", "Lcom/expedia/bookings/tripplanning/crosssell/TripPlanningHotelXSellViewModel;", "tripPlanningHotelXSellViewModel", "Lcom/expedia/bookings/tripplanning/directword/TripPlanningDirectWordDataItemFactory;", "directWordDataItemFactory", "<init>", "(Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;Lcom/expedia/bookings/navigation/FlightLauncher;Lcom/expedia/bookings/tripplanning/TripPlanningFoldersTracking;Lcom/expedia/bookings/tripplanning/domain/TripPlanningItemsUseCase;Lcom/expedia/bookings/tripplanning/domain/CouponBannerUseCase;Lcom/expedia/bookings/tripplanning/domain/TripPlanningLXSectionUseCase;Lcom/expedia/bookings/tripplanning/domain/RecentSearchesUseCase;Lcom/expedia/bookings/tripplanning/domain/TravelGuideUseCase;Lcom/expedia/bookings/tripplanning/domain/TripPlanningPropertyUnintendedUseCase;Lcom/expedia/bookings/tripplanning/car/TripPlanningCarSectionUseCase;Lcom/expedia/bookings/tripplanning/flight/TripPlanningFlightSectionUseCase;Lcom/expedia/bookings/launch/pullrefresh/PullRefreshMessageViewModel;Lcom/expedia/bookings/tripplanning/crosssell/TripPlanningHotelXSellViewModel;Lcom/expedia/bookings/tripplanning/directword/TripPlanningDirectWordDataItemFactory;)V", "Lcom/expedia/bookings/tripplanning/crosssell/TripPlanningHotelXSellDataItem;", "createHotelXSellDataItem", "()Lcom/expedia/bookings/tripplanning/crosssell/TripPlanningHotelXSellDataItem;", "Lcom/expedia/bookings/vo/TripOverviewRecentSearchItems;", Navigation.NAV_RECENT_SEARCH_KEY, "Lorg/joda/time/LocalDate;", "startDate", "endDate", "", "updateXSellDataFromRecentSearch", "(Lcom/expedia/bookings/vo/TripOverviewRecentSearchItems;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;)V", "onDestroy", "()V", "", "gaiaId", "tripName", "location", "update", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "pullRefreshUpdate", "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "Lcom/expedia/bookings/navigation/FlightLauncher;", "Lcom/expedia/bookings/tripplanning/TripPlanningFoldersTracking;", "Lcom/expedia/bookings/tripplanning/domain/TripPlanningItemsUseCase;", "Lcom/expedia/bookings/tripplanning/domain/CouponBannerUseCase;", "Lcom/expedia/bookings/tripplanning/domain/TripPlanningLXSectionUseCase;", "Lcom/expedia/bookings/tripplanning/domain/RecentSearchesUseCase;", "Lcom/expedia/bookings/tripplanning/domain/TravelGuideUseCase;", "Lcom/expedia/bookings/tripplanning/domain/TripPlanningPropertyUnintendedUseCase;", "Lcom/expedia/bookings/tripplanning/car/TripPlanningCarSectionUseCase;", "Lcom/expedia/bookings/tripplanning/flight/TripPlanningFlightSectionUseCase;", "Lcom/expedia/bookings/launch/pullrefresh/PullRefreshMessageViewModel;", "Lcom/expedia/bookings/tripplanning/crosssell/TripPlanningHotelXSellViewModel;", "Lcom/expedia/bookings/tripplanning/directword/TripPlanningDirectWordDataItemFactory;", "", "isPullToRefresh", "Z", "Lcom/expedia/bookings/launch/pullrefresh/PullRefreshMessageDataItem;", "pullRefreshMessageDataItem", "Lcom/expedia/bookings/launch/pullrefresh/PullRefreshMessageDataItem;", "Lvt3/e;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "", "Lcom/expedia/bookings/androidcommon/utils/LaunchDataItem;", "couponBannerResult", "Lvt3/e;", "hotelXSellDataItem", "Lcom/expedia/bookings/tripplanning/crosssell/TripPlanningHotelXSellDataItem;", "travelGuideResult", "lxSectionResult", "recentSearchResults", "propertyUnintendedResult", "carUnintended", "flightUnintended", "Lws3/q;", "pullToRefreshFinish", "Lws3/q;", "result", "getResult$annotations", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "listItems", "getListItems", "()Lws3/q;", "isInitialLoading", "isError", "Lvt3/b;", "kotlin.jvm.PlatformType", "stopPullToRefreshLoading", "Lvt3/b;", "getStopPullToRefreshLoading", "()Lvt3/b;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class TripPlanningFoldersViewModel {
    public static final int $stable = 8;

    @NotNull
    private final TripPlanningCarSectionUseCase carSectionUseCase;

    @NotNull
    private final AbstractC78335e<List<LaunchDataItem>> carUnintended;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final AbstractC78335e<EGResult<List<LaunchDataItem>>> couponBannerResult;

    @NotNull
    private final CouponBannerUseCase couponBannerUseCase;

    @NotNull
    private final TripPlanningDirectWordDataItemFactory directWordDataItemFactory;

    @NotNull
    private final FlightLauncher flightLauncher;

    @NotNull
    private final TripPlanningFlightSectionUseCase flightSectionUseCase;

    @NotNull
    private final AbstractC78335e<List<LaunchDataItem>> flightUnintended;

    @NotNull
    private final HotelLauncher hotelLauncher;
    private final TripPlanningHotelXSellDataItem hotelXSellDataItem;

    @NotNull
    private final AbstractC80849q<Boolean> isError;

    @NotNull
    private final AbstractC80849q<Boolean> isInitialLoading;
    private boolean isPullToRefresh;

    @NotNull
    private final AbstractC80849q<List<LaunchDataItem>> listItems;

    @NotNull
    private final AbstractC78335e<EGResult<List<LaunchDataItem>>> lxSectionResult;

    @NotNull
    private final TripPlanningLXSectionUseCase lxSectionUseCase;

    @NotNull
    private final AbstractC78335e<EGResult<List<LaunchDataItem>>> propertyUnintendedResult;

    @NotNull
    private final TripPlanningPropertyUnintendedUseCase propertyUnintendedUseCase;

    @NotNull
    private final PullRefreshMessageDataItem pullRefreshMessageDataItem;

    @NotNull
    private final PullRefreshMessageViewModel pullRefreshMessageViewModel;

    @NotNull
    private final AbstractC80849q<Boolean> pullToRefreshFinish;

    @NotNull
    private final AbstractC78335e<EGResult<TripOverviewRecentSearchItems>> recentSearchResults;

    @NotNull
    private final RecentSearchesUseCase recentSearchesUseCase;

    @NotNull
    private final AbstractC80849q<EGResult<List<LaunchDataItem>>> result;

    @NotNull
    private final C78332b<Unit> stopPullToRefreshLoading;

    @NotNull
    private final AbstractC78335e<EGResult<List<LaunchDataItem>>> travelGuideResult;

    @NotNull
    private final TravelGuideUseCase travelGuideUseCase;

    @NotNull
    private final TripPlanningFoldersTracking tripPlanningFoldersTracking;

    @NotNull
    private final TripPlanningHotelXSellViewModel tripPlanningHotelXSellViewModel;

    @NotNull
    private final TripPlanningItemsUseCase tripPlanningItemsUseCase;

    public TripPlanningFoldersViewModel(@NotNull HotelLauncher hotelLauncher, @NotNull FlightLauncher flightLauncher, @NotNull TripPlanningFoldersTracking tripPlanningFoldersTracking, @NotNull TripPlanningItemsUseCase tripPlanningItemsUseCase, @NotNull CouponBannerUseCase couponBannerUseCase, @NotNull TripPlanningLXSectionUseCase lxSectionUseCase, @NotNull RecentSearchesUseCase recentSearchesUseCase, @NotNull TravelGuideUseCase travelGuideUseCase, @NotNull TripPlanningPropertyUnintendedUseCase propertyUnintendedUseCase, @NotNull TripPlanningCarSectionUseCase carSectionUseCase, @NotNull TripPlanningFlightSectionUseCase flightSectionUseCase, @NotNull PullRefreshMessageViewModel pullRefreshMessageViewModel, @NotNull TripPlanningHotelXSellViewModel tripPlanningHotelXSellViewModel, @NotNull TripPlanningDirectWordDataItemFactory directWordDataItemFactory) {
        Intrinsics.checkNotNullParameter(hotelLauncher, "hotelLauncher");
        Intrinsics.checkNotNullParameter(flightLauncher, "flightLauncher");
        Intrinsics.checkNotNullParameter(tripPlanningFoldersTracking, "tripPlanningFoldersTracking");
        Intrinsics.checkNotNullParameter(tripPlanningItemsUseCase, "tripPlanningItemsUseCase");
        Intrinsics.checkNotNullParameter(couponBannerUseCase, "couponBannerUseCase");
        Intrinsics.checkNotNullParameter(lxSectionUseCase, "lxSectionUseCase");
        Intrinsics.checkNotNullParameter(recentSearchesUseCase, "recentSearchesUseCase");
        Intrinsics.checkNotNullParameter(travelGuideUseCase, "travelGuideUseCase");
        Intrinsics.checkNotNullParameter(propertyUnintendedUseCase, "propertyUnintendedUseCase");
        Intrinsics.checkNotNullParameter(carSectionUseCase, "carSectionUseCase");
        Intrinsics.checkNotNullParameter(flightSectionUseCase, "flightSectionUseCase");
        Intrinsics.checkNotNullParameter(pullRefreshMessageViewModel, "pullRefreshMessageViewModel");
        Intrinsics.checkNotNullParameter(tripPlanningHotelXSellViewModel, "tripPlanningHotelXSellViewModel");
        Intrinsics.checkNotNullParameter(directWordDataItemFactory, "directWordDataItemFactory");
        this.hotelLauncher = hotelLauncher;
        this.flightLauncher = flightLauncher;
        this.tripPlanningFoldersTracking = tripPlanningFoldersTracking;
        this.tripPlanningItemsUseCase = tripPlanningItemsUseCase;
        this.couponBannerUseCase = couponBannerUseCase;
        this.lxSectionUseCase = lxSectionUseCase;
        this.recentSearchesUseCase = recentSearchesUseCase;
        this.travelGuideUseCase = travelGuideUseCase;
        this.propertyUnintendedUseCase = propertyUnintendedUseCase;
        this.carSectionUseCase = carSectionUseCase;
        this.flightSectionUseCase = flightSectionUseCase;
        this.pullRefreshMessageViewModel = pullRefreshMessageViewModel;
        this.tripPlanningHotelXSellViewModel = tripPlanningHotelXSellViewModel;
        this.directWordDataItemFactory = directWordDataItemFactory;
        this.pullRefreshMessageDataItem = new PullRefreshMessageDataItem(pullRefreshMessageViewModel);
        C78331a c78331aM246047d = C78331a.m246047d(new EGResult.Loading(null));
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d, "createDefault(...)");
        this.couponBannerResult = c78331aM246047d;
        this.hotelXSellDataItem = createHotelXSellDataItem();
        C78331a c78331aM246047d2 = C78331a.m246047d(new EGResult.Loading(null));
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d2, "createDefault(...)");
        this.travelGuideResult = c78331aM246047d2;
        C78331a c78331aM246047d3 = C78331a.m246047d(new EGResult.Loading(C41063f.m123527n()));
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d3, "createDefault(...)");
        this.lxSectionResult = c78331aM246047d3;
        C78331a c78331aM246047d4 = C78331a.m246047d(new EGResult.Loading(null));
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d4, "createDefault(...)");
        this.recentSearchResults = c78331aM246047d4;
        C78331a c78331aM246047d5 = C78331a.m246047d(new EGResult.Loading(C41063f.m123527n()));
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d5, "createDefault(...)");
        this.propertyUnintendedResult = c78331aM246047d5;
        C78331a c78331aM246047d6 = C78331a.m246047d(C41063f.m123527n());
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d6, "createDefault(...)");
        this.carUnintended = c78331aM246047d6;
        C78331a c78331aM246047d7 = C78331a.m246047d(C41063f.m123527n());
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d7, "createDefault(...)");
        this.flightUnintended = c78331aM246047d7;
        AbstractC80849q<Boolean> map = c78331aM246047d4.filter(new InterfaceC88527q() { // from class: com.expedia.bookings.tripplanning.TripPlanningFoldersViewModel$pullToRefreshFinish$1
            @Override // zs3.InterfaceC88527q
            public final boolean test(EGResult<TripOverviewRecentSearchItems> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                return !(result instanceof EGResult.Loading) && this.this$0.isPullToRefresh;
            }
        }).map(new InterfaceC88525o() { // from class: com.expedia.bookings.tripplanning.TripPlanningFoldersViewModel$pullToRefreshFinish$2
            @Override // zs3.InterfaceC88525o
            public final Boolean apply(EGResult<TripOverviewRecentSearchItems> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                return Boolean.valueOf(result instanceof EGResult.Success);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        this.pullToRefreshFinish = map;
        C63080b c63080b = C63080b.f251680a;
        InterfaceC80854v interfaceC80854vDistinctUntilChanged = c78331aM246047d4.distinctUntilChanged();
        Intrinsics.checkNotNullExpressionValue(interfaceC80854vDistinctUntilChanged, "distinctUntilChanged(...)");
        AbstractC80849q abstractC80849qCombineLatest = AbstractC80849q.combineLatest(c78331aM246047d, c78331aM246047d2, c78331aM246047d3, interfaceC80854vDistinctUntilChanged, c78331aM246047d5, c78331aM246047d6, c78331aM246047d7, new InterfaceC88522l<T1, T2, T3, T4, T5, T6, T7, R>() { // from class: com.expedia.bookings.tripplanning.TripPlanningFoldersViewModel$special$$inlined$combineLatest$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // zs3.InterfaceC88522l
            public final R apply(@NotNull T1 t14, @NotNull T2 t24, @NotNull T3 t34, @NotNull T4 t44, @NotNull T5 t54, @NotNull T6 t64, @NotNull T7 t74) {
                Intrinsics.checkNotNullParameter(t14, "t1");
                Intrinsics.checkNotNullParameter(t24, "t2");
                Intrinsics.checkNotNullParameter(t34, "t3");
                Intrinsics.checkNotNullParameter(t44, "t4");
                Intrinsics.checkNotNullParameter(t54, "t5");
                Intrinsics.checkNotNullParameter(t64, "t6");
                Intrinsics.checkNotNullParameter(t74, "t7");
                List<? extends LaunchDataItem> list = (List) t64;
                EGResult<? extends List<? extends LaunchDataItem>> eGResult = (EGResult) t54;
                EGResult<TripOverviewRecentSearchItems> eGResult2 = (EGResult) t44;
                EGResult<? extends List<? extends LaunchDataItem>> eGResult3 = (EGResult) t34;
                EGResult<? extends List<? extends LaunchDataItem>> eGResult4 = (EGResult) t24;
                EGResult<? extends List<? extends LaunchDataItem>> eGResult5 = (EGResult) t14;
                return (R) this.this$0.tripPlanningItemsUseCase.invoke(this.this$0.pullRefreshMessageDataItem, eGResult5, this.this$0.hotelXSellDataItem, eGResult4, eGResult3, eGResult2, eGResult, list, (List) t74, this.this$0.directWordDataItemFactory.create());
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qCombineLatest, "Observable.combineLatest…2, t3, t4, t5, t6, t7) })");
        AbstractC80849q<EGResult<List<LaunchDataItem>>> abstractC80849qDistinctUntilChanged = abstractC80849qCombineLatest.distinctUntilChanged();
        Intrinsics.checkNotNullExpressionValue(abstractC80849qDistinctUntilChanged, "distinctUntilChanged(...)");
        this.result = abstractC80849qDistinctUntilChanged;
        this.compositeDisposable = new C83961b();
        AbstractC80849q<List<LaunchDataItem>> abstractC80849qDistinctUntilChanged2 = abstractC80849qDistinctUntilChanged.map(new InterfaceC88525o() { // from class: com.expedia.bookings.tripplanning.TripPlanningFoldersViewModel$listItems$1
            @Override // zs3.InterfaceC88525o
            public final List<LaunchDataItem> apply(EGResult<? extends List<? extends LaunchDataItem>> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                List<LaunchDataItem> list = (List) it.getData();
                return list == null ? C41063f.m123527n() : list;
            }
        }).startWithItem(C41063f.m123527n()).distinctUntilChanged();
        Intrinsics.checkNotNullExpressionValue(abstractC80849qDistinctUntilChanged2, "distinctUntilChanged(...)");
        this.listItems = abstractC80849qDistinctUntilChanged2;
        AbstractC80849q<Boolean> abstractC80849qDistinctUntilChanged3 = abstractC80849qDistinctUntilChanged.map(new InterfaceC88525o() { // from class: com.expedia.bookings.tripplanning.TripPlanningFoldersViewModel.isInitialLoading.1
            @Override // zs3.InterfaceC88525o
            public final Boolean apply(EGResult<? extends List<? extends LaunchDataItem>> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf((it instanceof EGResult.Loading) && !TripPlanningFoldersViewModel.this.isPullToRefresh);
            }
        }).startWithItem(Boolean.TRUE).distinctUntilChanged();
        Intrinsics.checkNotNullExpressionValue(abstractC80849qDistinctUntilChanged3, "distinctUntilChanged(...)");
        this.isInitialLoading = abstractC80849qDistinctUntilChanged3;
        AbstractC80849q<Boolean> abstractC80849qDistinctUntilChanged4 = abstractC80849qDistinctUntilChanged.map(new InterfaceC88525o() { // from class: com.expedia.bookings.tripplanning.TripPlanningFoldersViewModel.isError.1
            @Override // zs3.InterfaceC88525o
            public final Boolean apply(EGResult<? extends List<? extends LaunchDataItem>> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(it instanceof EGResult.Error);
            }
        }).startWithItem(Boolean.FALSE).distinctUntilChanged();
        Intrinsics.checkNotNullExpressionValue(abstractC80849qDistinctUntilChanged4, "distinctUntilChanged(...)");
        this.isError = abstractC80849qDistinctUntilChanged4;
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.stopPullToRefreshLoading = c78332bM246056c;
        map.map(new InterfaceC88525o() { // from class: com.expedia.bookings.tripplanning.TripPlanningFoldersViewModel.1
            public final void apply(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
            }

            @Override // zs3.InterfaceC88525o
            public /* bridge */ /* synthetic */ Object apply(Object obj) {
                apply((Boolean) obj);
                return Unit.f159932a;
            }
        }).subscribe(c78332bM246056c);
        map.subscribe(pullRefreshMessageViewModel.getRefreshStatusObserver());
    }

    private final TripPlanningHotelXSellDataItem createHotelXSellDataItem() {
        if (this.tripPlanningHotelXSellViewModel.hasXSell()) {
            return new TripPlanningHotelXSellDataItem(this.tripPlanningHotelXSellViewModel);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateXSellDataFromRecentSearch(TripOverviewRecentSearchItems recentSearch, LocalDate startDate, LocalDate endDate) {
        LaunchDataItem launchDataItem;
        Object next;
        RecentSearchSection.Flight flightSection;
        List<LaunchDataItem> items = (recentSearch == null || (flightSection = recentSearch.getFlightSection()) == null) ? null : flightSection.getItems();
        if (items != null) {
            Iterator<T> it = items.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                LaunchDataItem launchDataItem2 = (LaunchDataItem) next;
                if ((launchDataItem2 instanceof TripPlanningSearchCardDataItem) && (((TripPlanningSearchCardDataItem) launchDataItem2).getViewModel() instanceof TripPlanningFlightSearchCardViewModel)) {
                    break;
                }
            }
            launchDataItem = (LaunchDataItem) next;
        } else {
            launchDataItem = null;
        }
        TripPlanningSearchCardDataItem tripPlanningSearchCardDataItem = launchDataItem instanceof TripPlanningSearchCardDataItem ? (TripPlanningSearchCardDataItem) launchDataItem : null;
        TripPlanningSearchCardViewModel viewModel = tripPlanningSearchCardDataItem != null ? tripPlanningSearchCardDataItem.getViewModel() : null;
        TripPlanningFlightSearchCardViewModel tripPlanningFlightSearchCardViewModel = viewModel instanceof TripPlanningFlightSearchCardViewModel ? (TripPlanningFlightSearchCardViewModel) viewModel : null;
        if (this.hotelXSellDataItem != null) {
            if (tripPlanningFlightSearchCardViewModel == null) {
                if (Intrinsics.m123810e(startDate, endDate)) {
                    endDate = null;
                }
                this.hotelXSellDataItem.getViewModel().setSearchInfo(startDate, endDate);
                return;
            }
            FlightSearchParams searchParams = tripPlanningFlightSearchCardViewModel.getSearchParams();
            int numAdults = searchParams.getNumAdults();
            List<ChildTraveler> children = searchParams.getChildren();
            Intrinsics.checkNotNullExpressionValue(children, "getChildren(...)");
            List<ChildTraveler> list = children;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it4 = list.iterator();
            while (it4.hasNext()) {
                arrayList.add(Integer.valueOf(((ChildTraveler) it4.next()).getAge()));
            }
            TripPlanningHotelXSellViewModel viewModel2 = this.hotelXSellDataItem.getViewModel();
            LocalDate departureDate = searchParams.getDepartureDate();
            Intrinsics.checkNotNullExpressionValue(departureDate, "getDepartureDate(...)");
            viewModel2.setSearchInfo(departureDate, searchParams.getReturnDate(), numAdults, arrayList);
        }
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @NotNull
    public final AbstractC80849q<List<LaunchDataItem>> getListItems() {
        return this.listItems;
    }

    @NotNull
    public final C78332b<Unit> getStopPullToRefreshLoading() {
        return this.stopPullToRefreshLoading;
    }

    @NotNull
    public final AbstractC80849q<Boolean> isError() {
        return this.isError;
    }

    @NotNull
    public final AbstractC80849q<Boolean> isInitialLoading() {
        return this.isInitialLoading;
    }

    public final void onDestroy() {
        this.compositeDisposable.dispose();
        this.pullRefreshMessageViewModel.onDestroy();
    }

    public final void pullRefreshUpdate(@NotNull String gaiaId, @NotNull String startDate, @NotNull String endDate, @NotNull String tripName, String location) {
        Intrinsics.checkNotNullParameter(gaiaId, "gaiaId");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(tripName, "tripName");
        this.isPullToRefresh = true;
        InterfaceC83962c interfaceC83962cSubscribe = this.recentSearchesUseCase.invoke(new SearchHistoryFilter(gaiaId, startDate, endDate, location), this.hotelLauncher, this.flightLauncher, tripName).subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.tripplanning.TripPlanningFoldersViewModel.pullRefreshUpdate.1
            @Override // zs3.InterfaceC88517g
            public final void accept(EGResult<TripOverviewRecentSearchItems> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                TripPlanningFoldersViewModel.this.recentSearchResults.onNext(it);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        this.tripPlanningFoldersTracking.trackPullToRefresh();
    }

    public final void update(@NotNull String gaiaId, @NotNull String startDate, @NotNull String endDate, @NotNull String tripName, String location) {
        Intrinsics.checkNotNullParameter(gaiaId, "gaiaId");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(tripName, "tripName");
        this.isPullToRefresh = false;
        this.couponBannerUseCase.invoke(this.couponBannerResult);
        this.travelGuideUseCase.invoke(gaiaId, tripName, this.travelGuideResult);
        SearchHistoryFilter searchHistoryFilter = new SearchHistoryFilter(gaiaId, startDate, endDate, location);
        final LocalDate localDate = LocalDate.parse(startDate);
        final LocalDate localDate2 = LocalDate.parse(endDate);
        InterfaceC83962c interfaceC83962cSubscribe = this.recentSearchesUseCase.invoke(searchHistoryFilter, this.hotelLauncher, this.flightLauncher, tripName).subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.tripplanning.TripPlanningFoldersViewModel.update.1
            @Override // zs3.InterfaceC88517g
            public final void accept(EGResult<TripOverviewRecentSearchItems> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                TripPlanningFoldersViewModel tripPlanningFoldersViewModel = TripPlanningFoldersViewModel.this;
                TripOverviewRecentSearchItems data = it.getData();
                LocalDate localDate3 = localDate;
                Intrinsics.m123812g(localDate3);
                LocalDate localDate4 = localDate2;
                Intrinsics.m123812g(localDate4);
                tripPlanningFoldersViewModel.updateXSellDataFromRecentSearch(data, localDate3, localDate4);
                TripPlanningFoldersViewModel.this.recentSearchResults.onNext(it);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        TripPlanningLXSectionUseCase tripPlanningLXSectionUseCase = this.lxSectionUseCase;
        Intrinsics.m123812g(localDate);
        Intrinsics.m123812g(localDate2);
        tripPlanningLXSectionUseCase.invoke(gaiaId, localDate, localDate2, tripName, this.lxSectionResult);
        this.propertyUnintendedUseCase.invoke(gaiaId, localDate, localDate2, tripName, this.hotelLauncher, this.propertyUnintendedResult);
        this.flightUnintended.onNext(this.flightSectionUseCase.invoke(localDate, localDate2, this.flightLauncher));
        this.carUnintended.onNext(this.carSectionUseCase.invoke(gaiaId, localDate, localDate2, tripName));
        updateXSellDataFromRecentSearch(null, localDate, localDate2);
    }

    private static /* synthetic */ void getResult$annotations() {
    }
}
