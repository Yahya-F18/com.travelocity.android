package com.expedia.bookings.tripplanning.domain;

import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.navigation.HotelLauncher;
import com.expedia.bookings.androidcommon.utils.LaunchDataItem;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.apollographql.SearchHistoryQuery;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.navigation.FlightLauncher;
import com.expedia.bookings.p090vo.CarSearchDetails;
import com.expedia.bookings.p090vo.FlightSearchDetails;
import com.expedia.bookings.p090vo.LXSearchDetails;
import com.expedia.bookings.p090vo.PropertySearchDetails;
import com.expedia.bookings.p090vo.Rating;
import com.expedia.bookings.p090vo.RecentSearchSection;
import com.expedia.bookings.p090vo.Region;
import com.expedia.bookings.p090vo.SearchHistoryFilter;
import com.expedia.bookings.p090vo.SearchHistoryItem;
import com.expedia.bookings.p090vo.SearchHistoryLobItems;
import com.expedia.bookings.p090vo.TripOverviewRecentSearchItems;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.repo.SearchHistoryRepo;
import com.expedia.bookings.scheduler.RxScheduler;
import com.expedia.bookings.scheduler.RxSchedulers;
import com.expedia.bookings.shared.data.BadgeDataItem;
import com.expedia.bookings.shared.data.CarouselDataItem;
import com.expedia.bookings.shared.data.LaunchTextDataItem;
import com.expedia.bookings.tripplanning.TripPlanningFoldersTracking;
import com.expedia.bookings.tripplanning.car.TripPlanningCarSectionUseCase;
import com.expedia.bookings.tripplanning.carousel.TripPlanningCarouselViewModel;
import com.expedia.bookings.tripplanning.flight.TripPlanningFlightSectionUseCase;
import com.expedia.bookings.tripplanning.hotel.TripPlanningHotelSearchCardFactory;
import com.expedia.bookings.tripplanning.hotel.TripPlanningPropertyCarouselViewModel;
import com.expedia.bookings.tripplanning.p089lx.TripPlanningLXCarouselViewModel;
import com.expedia.bookings.tripplanning.p089lx.TripPlanningLxSearchCardFactory;
import com.expedia.bookings.tripplanning.searchcard.TripPlanningSearchCardDataItem;
import com.expedia.bookings.tripplanning.searchhistory.SearchHistoryType;
import com.expedia.bookings.utils.GuestRatingFormatter;
import com.expedia.hotels.deeplink.HotelExtras;
import com.expedia.p125lx.common.LXNavigator;
import com.expedia.p125lx.common.MapConstants;
import com.expedia.p125lx.infosite.data.LXInfositeParcelableParams;
import cu3.C20691b;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41067j;
import kotlin.collections.C41068k;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTimeZone;
import org.joda.time.LocalDate;
import vt3.C78332b;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;

/* compiled from: RecentSearchesUseCase.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B[\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0001\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\u001b0\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJI\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\u001b2\u0012\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b(\u0010)J=\u0010,\u001a\u00020'2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010+\u001a\u00020%2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b,\u0010-JA\u00105\u001a\u0004\u0018\u0001042\u0006\u0010.\u001a\u00020\u00182\u0006\u00100\u001a\u00020/2\u0006\u0010\"\u001a\u00020!2\u0006\u0010&\u001a\u00020%2\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u000201H\u0002¢\u0006\u0004\b5\u00106J5\u00109\u001a\b\u0012\u0004\u0012\u0002080\u001c2\u0006\u00100\u001a\u00020/2\u0006\u0010&\u001a\u00020%2\u0006\u0010\"\u001a\u00020!2\u0006\u00107\u001a\u00020%H\u0002¢\u0006\u0004\b9\u0010:J\u001f\u0010?\u001a\u00020>2\u0006\u00100\u001a\u00020;2\u0006\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b?\u0010@Jo\u0010?\u001a\u00020>2\u0006\u0010=\u001a\u00020<2\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u0002012\u0006\u0010B\u001a\u00020A2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020A0\u001c2\u0014\b\u0002\u0010E\u001a\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020A0D2\u001a\b\u0002\u0010F\u001a\u0014\u0012\u0004\u0012\u00020A\u0012\n\u0012\b\u0012\u0004\u0012\u00020A0\u001c0DH\u0002¢\u0006\u0004\b?\u0010GJ3\u0010=\u001a\u00020<2\b\u0010I\u001a\u0004\u0018\u00010H2\u0006\u0010&\u001a\u00020%2\u0006\u00107\u001a\u00020%2\b\u0010J\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b=\u0010KJ?\u0010N\u001a\u00020M2\u0006\u0010\"\u001a\u00020!2\u0006\u0010L\u001a\u00020;2\u0006\u0010&\u001a\u00020%2\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u0002012\u0006\u00107\u001a\u00020%H\u0002¢\u0006\u0004\bN\u0010OJ9\u0010R\u001a\u0004\u0018\u00010Q2\u0006\u0010.\u001a\u00020\u00182\u0006\u00100\u001a\u00020P2\u0006\u0010&\u001a\u00020%2\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u000201H\u0002¢\u0006\u0004\bR\u0010SJ\u001f\u0010V\u001a\u00020U2\u0006\u00100\u001a\u00020T2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\bV\u0010WJ\u0019\u0010[\u001a\u00020Z2\b\u0010Y\u001a\u0004\u0018\u00010XH\u0002¢\u0006\u0004\b[\u0010\\J<\u0010]\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u001b0\u001a2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0086\u0002¢\u0006\u0004\b]\u0010^R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010_R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010`R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010bR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010cR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010dR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010eR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010fR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010gR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010hR\u0014\u0010i\u001a\u00020A8\u0002X\u0082D¢\u0006\u0006\n\u0004\bi\u0010jR\u0014\u0010k\u001a\u00020A8\u0002X\u0082D¢\u0006\u0006\n\u0004\bk\u0010jR\u0014\u0010m\u001a\u00020l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR.\u0010q\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020' p*\n\u0012\u0004\u0012\u00020'\u0018\u00010\u001b0\u001b0o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u0010s\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bs\u0010tR\u0016\u0010u\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bu\u0010vR\u0016\u0010w\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bw\u0010xR\u0016\u0010y\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\by\u0010z¨\u0006{"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/domain/RecentSearchesUseCase;", "", "Lcom/expedia/bookings/repo/SearchHistoryRepo;", "searchHistoryRepo", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/utils/GuestRatingFormatter;", "ratingFormatter", "Lcom/expedia/lx/common/LXNavigator;", "lxNavigator", "Lcom/expedia/bookings/tripplanning/lx/TripPlanningLxSearchCardFactory;", "lxSearchCardFactory", "Lcom/expedia/bookings/tripplanning/hotel/TripPlanningHotelSearchCardFactory;", "hotelSearchCardFactory", "Lcom/expedia/bookings/tripplanning/car/TripPlanningCarSectionUseCase;", "carSectionUseCase", "Lcom/expedia/bookings/tripplanning/flight/TripPlanningFlightSectionUseCase;", "flightSectionUseCase", "Lcom/expedia/bookings/tripplanning/TripPlanningFoldersTracking;", "tripPlanningFoldersTracking", "Lws3/y;", "mainThread", "<init>", "(Lcom/expedia/bookings/repo/SearchHistoryRepo;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/utils/GuestRatingFormatter;Lcom/expedia/lx/common/LXNavigator;Lcom/expedia/bookings/tripplanning/lx/TripPlanningLxSearchCardFactory;Lcom/expedia/bookings/tripplanning/hotel/TripPlanningHotelSearchCardFactory;Lcom/expedia/bookings/tripplanning/car/TripPlanningCarSectionUseCase;Lcom/expedia/bookings/tripplanning/flight/TripPlanningFlightSectionUseCase;Lcom/expedia/bookings/tripplanning/TripPlanningFoldersTracking;Lws3/y;)V", "Lcom/expedia/bookings/vo/SearchHistoryFilter;", "filter", "Lws3/q;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "", "Lcom/expedia/bookings/vo/SearchHistoryLobItems;", "searchHistoryTripDetails", "(Lcom/expedia/bookings/vo/SearchHistoryFilter;)Lws3/q;", SearchHistoryQuery.OPERATION_NAME, "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "hotelLauncher", "Lcom/expedia/bookings/navigation/FlightLauncher;", "flightLauncher", "", "tripName", "Lcom/expedia/bookings/vo/TripOverviewRecentSearchItems;", "combine", "(Lcom/expedia/bookings/platformfeatures/result/EGResult;Lcom/expedia/bookings/vo/SearchHistoryFilter;Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;Lcom/expedia/bookings/navigation/FlightLauncher;Ljava/lang/String;)Lcom/expedia/bookings/platformfeatures/result/EGResult;", "lobSearchItems", "tripTitle", "recentSearchItems", "(Ljava/util/List;Ljava/lang/String;Lcom/expedia/bookings/vo/SearchHistoryFilter;Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;Lcom/expedia/bookings/navigation/FlightLauncher;)Lcom/expedia/bookings/vo/TripOverviewRecentSearchItems;", "searchHistoryFilter", "Lcom/expedia/bookings/vo/SearchHistoryLobItems$PropertyDetails;", "details", "Lorg/joda/time/LocalDate;", "startDate", "endDate", "Lcom/expedia/bookings/vo/RecentSearchSection$Property;", "propertySection", "(Lcom/expedia/bookings/vo/SearchHistoryFilter;Lcom/expedia/bookings/vo/SearchHistoryLobItems$PropertyDetails;Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;Ljava/lang/String;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;)Lcom/expedia/bookings/vo/RecentSearchSection$Property;", "gaiaId", "Lcom/expedia/bookings/tripplanning/hotel/TripPlanningPropertyCarouselViewModel;", "getCarouselViewModelFromPropertyDetails", "(Lcom/expedia/bookings/vo/SearchHistoryLobItems$PropertyDetails;Ljava/lang/String;Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;Ljava/lang/String;)Ljava/util/List;", "Lcom/expedia/bookings/vo/PropertySearchDetails;", "Lcom/expedia/bookings/data/SuggestionV4;", "destination", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", HotelExtras.EXTRA_HOTEL_SEARCH_PARAMS, "(Lcom/expedia/bookings/vo/PropertySearchDetails;Lcom/expedia/bookings/data/SuggestionV4;)Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "", "adults", "children", "", "multiRoomAdults", "multiRoomChildren", "(Lcom/expedia/bookings/data/SuggestionV4;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;ILjava/util/List;Ljava/util/Map;Ljava/util/Map;)Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "Lcom/expedia/bookings/vo/Region;", "region", "propertyId", "(Lcom/expedia/bookings/vo/Region;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/data/SuggestionV4;", "propertyDetails", "Lcom/expedia/bookings/tripplanning/searchcard/TripPlanningSearchCardDataItem;", "hotelSearchCard", "(Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;Lcom/expedia/bookings/vo/PropertySearchDetails;Ljava/lang/String;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Ljava/lang/String;)Lcom/expedia/bookings/tripplanning/searchcard/TripPlanningSearchCardDataItem;", "Lcom/expedia/bookings/vo/SearchHistoryLobItems$LXDetails;", "Lcom/expedia/bookings/vo/RecentSearchSection$LX;", "lxSection", "(Lcom/expedia/bookings/vo/SearchHistoryFilter;Lcom/expedia/bookings/vo/SearchHistoryLobItems$LXDetails;Ljava/lang/String;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;)Lcom/expedia/bookings/vo/RecentSearchSection$LX;", "Lcom/expedia/bookings/vo/LXSearchDetails;", "Lcom/expedia/lx/infosite/data/LXInfositeParcelableParams;", "lxInfositeParams", "(Lcom/expedia/bookings/vo/LXSearchDetails;Ljava/lang/String;)Lcom/expedia/lx/infosite/data/LXInfositeParcelableParams;", "Lcom/expedia/bookings/vo/SearchHistoryItem;", "searchHistoryItem", "", "removeSearch", "(Lcom/expedia/bookings/vo/SearchHistoryItem;)V", "invoke", "(Lcom/expedia/bookings/vo/SearchHistoryFilter;Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;Lcom/expedia/bookings/navigation/FlightLauncher;Ljava/lang/String;)Lws3/q;", "Lcom/expedia/bookings/repo/SearchHistoryRepo;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/utils/GuestRatingFormatter;", "Lcom/expedia/lx/common/LXNavigator;", "Lcom/expedia/bookings/tripplanning/lx/TripPlanningLxSearchCardFactory;", "Lcom/expedia/bookings/tripplanning/hotel/TripPlanningHotelSearchCardFactory;", "Lcom/expedia/bookings/tripplanning/car/TripPlanningCarSectionUseCase;", "Lcom/expedia/bookings/tripplanning/flight/TripPlanningFlightSectionUseCase;", "Lcom/expedia/bookings/tripplanning/TripPlanningFoldersTracking;", "Lws3/y;", "maxResults", "I", "maxFlightResults", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Lvt3/b;", "kotlin.jvm.PlatformType", "recentSearchObservable", "Lvt3/b;", "currentSearchHistoryFilter", "Lcom/expedia/bookings/vo/SearchHistoryFilter;", "currentHotelLauncher", "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "currentFlightLauncher", "Lcom/expedia/bookings/navigation/FlightLauncher;", "currentTripName", "Ljava/lang/String;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class RecentSearchesUseCase {
    public static final int $stable = 8;

    @NotNull
    private final TripPlanningCarSectionUseCase carSectionUseCase;

    @NotNull
    private final C83961b compositeDisposable;
    private FlightLauncher currentFlightLauncher;
    private HotelLauncher currentHotelLauncher;
    private SearchHistoryFilter currentSearchHistoryFilter;
    private String currentTripName;

    @NotNull
    private final TripPlanningFlightSectionUseCase flightSectionUseCase;

    @NotNull
    private final TripPlanningHotelSearchCardFactory hotelSearchCardFactory;

    @NotNull
    private final LXNavigator lxNavigator;

    @NotNull
    private final TripPlanningLxSearchCardFactory lxSearchCardFactory;

    @NotNull
    private final AbstractC80857y mainThread;
    private final int maxFlightResults;
    private final int maxResults;

    @NotNull
    private final GuestRatingFormatter ratingFormatter;

    @NotNull
    private final C78332b<EGResult<TripOverviewRecentSearchItems>> recentSearchObservable;

    @NotNull
    private final SearchHistoryRepo searchHistoryRepo;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final TripPlanningFoldersTracking tripPlanningFoldersTracking;

    public RecentSearchesUseCase(@NotNull SearchHistoryRepo searchHistoryRepo, @NotNull StringSource stringSource, @NotNull GuestRatingFormatter ratingFormatter, @NotNull LXNavigator lxNavigator, @NotNull TripPlanningLxSearchCardFactory lxSearchCardFactory, @NotNull TripPlanningHotelSearchCardFactory hotelSearchCardFactory, @NotNull TripPlanningCarSectionUseCase carSectionUseCase, @NotNull TripPlanningFlightSectionUseCase flightSectionUseCase, @NotNull TripPlanningFoldersTracking tripPlanningFoldersTracking, @RxScheduler(RxSchedulers.MAIN) @NotNull AbstractC80857y mainThread) {
        Intrinsics.checkNotNullParameter(searchHistoryRepo, "searchHistoryRepo");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(ratingFormatter, "ratingFormatter");
        Intrinsics.checkNotNullParameter(lxNavigator, "lxNavigator");
        Intrinsics.checkNotNullParameter(lxSearchCardFactory, "lxSearchCardFactory");
        Intrinsics.checkNotNullParameter(hotelSearchCardFactory, "hotelSearchCardFactory");
        Intrinsics.checkNotNullParameter(carSectionUseCase, "carSectionUseCase");
        Intrinsics.checkNotNullParameter(flightSectionUseCase, "flightSectionUseCase");
        Intrinsics.checkNotNullParameter(tripPlanningFoldersTracking, "tripPlanningFoldersTracking");
        Intrinsics.checkNotNullParameter(mainThread, "mainThread");
        this.searchHistoryRepo = searchHistoryRepo;
        this.stringSource = stringSource;
        this.ratingFormatter = ratingFormatter;
        this.lxNavigator = lxNavigator;
        this.lxSearchCardFactory = lxSearchCardFactory;
        this.hotelSearchCardFactory = hotelSearchCardFactory;
        this.carSectionUseCase = carSectionUseCase;
        this.flightSectionUseCase = flightSectionUseCase;
        this.tripPlanningFoldersTracking = tripPlanningFoldersTracking;
        this.mainThread = mainThread;
        this.maxResults = 6;
        this.maxFlightResults = 3;
        C83961b c83961b = new C83961b();
        this.compositeDisposable = c83961b;
        C78332b<EGResult<TripOverviewRecentSearchItems>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.recentSearchObservable = c78332bM246056c;
        InterfaceC83962c interfaceC83962cSubscribe = carSectionUseCase.getRemoveItemObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.tripplanning.domain.RecentSearchesUseCase.1
            @Override // zs3.InterfaceC88517g
            public final void accept(CarSearchDetails carSearchDetails) {
                RecentSearchesUseCase.this.removeSearch(carSearchDetails);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, c83961b);
        InterfaceC83962c interfaceC83962cSubscribe2 = flightSectionUseCase.getRemoveItemObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.tripplanning.domain.RecentSearchesUseCase.2
            @Override // zs3.InterfaceC88517g
            public final void accept(FlightSearchDetails flightSearchDetails) {
                RecentSearchesUseCase.this.removeSearch(flightSearchDetails);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, c83961b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EGResult<TripOverviewRecentSearchItems> combine(EGResult<? extends List<? extends SearchHistoryLobItems>> searchHistory, SearchHistoryFilter filter, HotelLauncher hotelLauncher, FlightLauncher flightLauncher, String tripName) {
        List<? extends SearchHistoryLobItems> data = searchHistory.getData();
        if (data == null) {
            data = C41063f.m123527n();
        }
        TripOverviewRecentSearchItems tripOverviewRecentSearchItemsRecentSearchItems = recentSearchItems(data, tripName, filter, hotelLauncher, flightLauncher);
        return searchHistory instanceof EGResult.Loading ? new EGResult.Loading(tripOverviewRecentSearchItemsRecentSearchItems) : searchHistory.transferData(tripOverviewRecentSearchItemsRecentSearchItems);
    }

    private final SuggestionV4 destination(Region region, String tripName, String gaiaId, String propertyId) {
        String fullName;
        SuggestionV4.LatLng latLng;
        String id4;
        String name;
        SuggestionV4.RegionNames regionNames = new SuggestionV4.RegionNames();
        if (region == null || (fullName = region.getFullName()) == null) {
            fullName = tripName;
        }
        regionNames.fullName = fullName;
        regionNames.displayName = tripName;
        if (region != null && (name = region.getName()) != null) {
            tripName = name;
        }
        regionNames.shortName = tripName;
        if (region != null) {
            latLng = new SuggestionV4.LatLng();
            latLng.lat = region.getLatitude();
            latLng.lng = region.getLongitude();
        } else {
            latLng = null;
        }
        SuggestionV4 suggestionV4 = new SuggestionV4();
        if (region != null && (id4 = region.getId()) != null) {
            gaiaId = id4;
        }
        suggestionV4.gaiaId = gaiaId;
        suggestionV4.regionNames = regionNames;
        suggestionV4.coordinates = latLng;
        suggestionV4.hotelId = propertyId;
        suggestionV4.type = "HOTEL";
        return suggestionV4;
    }

    private final List<TripPlanningPropertyCarouselViewModel> getCarouselViewModelFromPropertyDetails(SearchHistoryLobItems.PropertyDetails details, String tripName, HotelLauncher hotelLauncher, String gaiaId) {
        List<PropertySearchDetails> items = details.getItems();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(items, 10));
        for (PropertySearchDetails propertySearchDetails : items) {
            HotelSearchParams hotelSearchParams = hotelSearchParams(propertySearchDetails, destination(propertySearchDetails.getRegion(), tripName, propertySearchDetails.getGaiaId(), propertySearchDetails.getPropertyId()));
            long lastViewed = propertySearchDetails.getLastViewed();
            String propertyId = propertySearchDetails.getPropertyId();
            String name = propertySearchDetails.getName();
            Rating rating = propertySearchDetails.getRating();
            TripPlanningPropertyCarouselViewModel tripPlanningPropertyCarouselViewModel = new TripPlanningPropertyCarouselViewModel(new CarouselDataItem(propertyId, name, rating != null ? GuestRatingFormatter.getDisplayRating$default(this.ratingFormatter, propertySearchDetails.getReviewCount(), (float) rating.getRaw(), rating.getFormatted(), 0, 8, null) : null, propertySearchDetails.getImage(), new BadgeDataItem(this.stringSource.fetch(C9869R.string.badge_text_viewed), null, 0, Integer.valueOf(C9869R.drawable.icon__visibility_badge_notification2), 6, null), null, false, lastViewed, 96, null), true, hotelLauncher, this.tripPlanningFoldersTracking);
            tripPlanningPropertyCarouselViewModel.setSearchParams(hotelSearchParams);
            arrayList.add(tripPlanningPropertyCarouselViewModel);
        }
        return arrayList;
    }

    private final TripPlanningSearchCardDataItem hotelSearchCard(HotelLauncher hotelLauncher, PropertySearchDetails propertyDetails, String tripName, LocalDate startDate, LocalDate endDate, String gaiaId) {
        Region region = propertyDetails.getRegion();
        return this.hotelSearchCardFactory.create(hotelSearchParams$default(this, destination(region != null ? Region.copy$default(region, null, tripName, null, MapConstants.DEFAULT_COORDINATE, MapConstants.DEFAULT_COORDINATE, 29, null) : null, tripName, gaiaId, null), startDate, endDate, propertyDetails.getAdults(), propertyDetails.getChildren(), null, null, 96, null), tripName, hotelLauncher);
    }

    private final HotelSearchParams hotelSearchParams(PropertySearchDetails details, SuggestionV4 destination) {
        long checkIn = details.getCheckIn();
        DateTimeZone dateTimeZone = DateTimeZone.UTC;
        return hotelSearchParams$default(this, destination, new LocalDate(checkIn, dateTimeZone), new LocalDate(details.getCheckOut(), dateTimeZone), details.getAdults(), details.getChildren(), null, null, 96, null);
    }

    public static /* synthetic */ HotelSearchParams hotelSearchParams$default(RecentSearchesUseCase recentSearchesUseCase, SuggestionV4 suggestionV4, LocalDate localDate, LocalDate localDate2, int i14, List list, Map map, Map map2, int i15, Object obj) {
        if ((i15 & 32) != 0) {
            map = C41077t.m123590j();
        }
        return recentSearchesUseCase.hotelSearchParams(suggestionV4, localDate, localDate2, i14, list, map, (i15 & 64) != 0 ? C41077t.m123590j() : map2);
    }

    private final LXInfositeParcelableParams lxInfositeParams(LXSearchDetails details, String tripName) {
        String name;
        String strValueOf = String.valueOf(details.getActivityDetailsId());
        String gaiaId = details.getGaiaId();
        Region region = details.getRegion();
        String str = (region == null || (name = region.getName()) == null) ? tripName : name;
        Region region2 = details.getRegion();
        Double dValueOf = region2 != null ? Double.valueOf(region2.getLatitude()) : null;
        Region region3 = details.getRegion();
        Double dValueOf2 = region3 != null ? Double.valueOf(region3.getLongitude()) : null;
        long startDate = details.getStartDate();
        DateTimeZone dateTimeZone = DateTimeZone.UTC;
        return new LXInfositeParcelableParams(strValueOf, false, gaiaId, str, dValueOf, dValueOf2, new LocalDate(startDate, dateTimeZone), new LocalDate(details.getEndDate(), dateTimeZone), 2, null);
    }

    private final RecentSearchSection.LX lxSection(SearchHistoryFilter searchHistoryFilter, SearchHistoryLobItems.LXDetails details, String tripName, LocalDate startDate, LocalDate endDate) {
        if (details.getItems().isEmpty()) {
            return null;
        }
        boolean z14 = false;
        LaunchTextDataItem launchTextDataItem = new LaunchTextDataItem(this.stringSource.fetch(C9869R.string.trip_planning_lx_section_header), 0, 2, null);
        List<LXSearchDetails> items = details.getItems();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(items, 10));
        for (LXSearchDetails lXSearchDetails : items) {
            TripPlanningLXCarouselViewModel tripPlanningLXCarouselViewModel = new TripPlanningLXCarouselViewModel(new CarouselDataItem(String.valueOf(lXSearchDetails.getActivityDetailsId()), lXSearchDetails.getName(), null, lXSearchDetails.getImage(), new BadgeDataItem(this.stringSource.fetch(C9869R.string.badge_text_viewed), null, 0, Integer.valueOf(C9869R.drawable.icon__visibility_badge_notification2), 6, null), null, false, lXSearchDetails.getLastViewed(), 96, null), true, this.lxNavigator, this.tripPlanningFoldersTracking);
            tripPlanningLXCarouselViewModel.setSearchParams(lxInfositeParams(lXSearchDetails, tripName));
            arrayList.add(tripPlanningLXCarouselViewModel);
            z14 = z14;
        }
        TripPlanningSearchCardDataItem tripPlanningSearchCardDataItemCreate = this.lxSearchCardFactory.create(searchHistoryFilter.getGaiaId(), startDate, endDate, tripName);
        TripPlanningCarouselViewModel tripPlanningCarouselViewModel = new TripPlanningCarouselViewModel(3, this.stringSource.fetch(C9869R.string.trip_planning_properties_carousel_title), arrayList);
        LaunchDataItem[] launchDataItemArr = new LaunchDataItem[3];
        launchDataItemArr[z14 ? 1 : 0] = launchTextDataItem;
        launchDataItemArr[1] = tripPlanningSearchCardDataItemCreate;
        launchDataItemArr[2] = tripPlanningCarouselViewModel;
        return new RecentSearchSection.LX(C41063f.m123530q(launchDataItemArr));
    }

    private final RecentSearchSection.Property propertySection(SearchHistoryFilter searchHistoryFilter, SearchHistoryLobItems.PropertyDetails details, HotelLauncher hotelLauncher, String tripName, LocalDate startDate, LocalDate endDate) {
        if (details.getItems().isEmpty()) {
            return null;
        }
        LaunchTextDataItem launchTextDataItem = new LaunchTextDataItem(this.stringSource.fetch(C9869R.string.trip_planning_properties_section_header), 0, 2, null);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(getCarouselViewModelFromPropertyDetails(details, tripName, hotelLauncher, searchHistoryFilter.getGaiaId()));
        if (arrayList.size() > 1) {
            C41067j.m123543D(arrayList, new Comparator() { // from class: com.expedia.bookings.tripplanning.domain.RecentSearchesUseCase$propertySection$$inlined$sortByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t14, T t15) {
                    return C20691b.m60631d(Long.valueOf(((TripPlanningPropertyCarouselViewModel) t15).getCarouselDataItem().getInteractionEpochMillis()), Long.valueOf(((TripPlanningPropertyCarouselViewModel) t14).getCarouselDataItem().getInteractionEpochMillis()));
                }
            });
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        int i14 = 0;
        for (Object obj : arrayList) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            TripPlanningPropertyCarouselViewModel tripPlanningPropertyCarouselViewModel = (TripPlanningPropertyCarouselViewModel) obj;
            tripPlanningPropertyCarouselViewModel.setPosition(i14);
            arrayList2.add(tripPlanningPropertyCarouselViewModel);
            i14 = i15;
        }
        return new RecentSearchSection.Property(C41063f.m123532s(launchTextDataItem, details.getItems().isEmpty() ? null : hotelSearchCard(hotelLauncher, (PropertySearchDetails) CollectionsKt.m123361v0(details.getItems()), tripName, startDate, endDate, searchHistoryFilter.getGaiaId()), new TripPlanningCarouselViewModel(2, this.stringSource.fetch(C9869R.string.trip_planning_properties_carousel_title), arrayList)));
    }

    private final TripOverviewRecentSearchItems recentSearchItems(List<? extends SearchHistoryLobItems> lobSearchItems, String tripTitle, SearchHistoryFilter filter, HotelLauncher hotelLauncher, FlightLauncher flightLauncher) {
        Object next;
        Object next2;
        RecentSearchesUseCase recentSearchesUseCase;
        LocalDate localDate;
        List<? extends SearchHistoryLobItems> list = lobSearchItems;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList, ((SearchHistoryLobItems) it.next()).getItems());
        }
        if (arrayList.isEmpty()) {
            return TripOverviewRecentSearchItems.INSTANCE.getEMPTY();
        }
        LocalDate localDate2 = LocalDate.parse(filter.getStartDate());
        Iterator it4 = arrayList.iterator();
        if (it4.hasNext()) {
            next = it4.next();
            if (it4.hasNext()) {
                long startDate = ((SearchHistoryItem) next).getStartDate();
                do {
                    Object next3 = it4.next();
                    long startDate2 = ((SearchHistoryItem) next3).getStartDate();
                    if (startDate > startDate2) {
                        next = next3;
                        startDate = startDate2;
                    }
                } while (it4.hasNext());
            }
        } else {
            next = null;
        }
        SearchHistoryItem searchHistoryItem = (SearchHistoryItem) next;
        LocalDate localDate3 = searchHistoryItem != null ? new LocalDate(searchHistoryItem.getStartDate(), DateTimeZone.UTC) : localDate2;
        LocalDate localDate4 = localDate3.isBefore(localDate2) ? localDate3 : localDate2;
        LocalDate localDate5 = LocalDate.parse(filter.getEndDate());
        Iterator it5 = arrayList.iterator();
        if (it5.hasNext()) {
            next2 = it5.next();
            if (it5.hasNext()) {
                long endDate = ((SearchHistoryItem) next2).getEndDate();
                while (true) {
                    Object next4 = it5.next();
                    long endDate2 = ((SearchHistoryItem) next4).getEndDate();
                    if (endDate < endDate2) {
                        next2 = next4;
                        endDate = endDate2;
                    }
                    if (!it5.hasNext()) {
                        break;
                    }
                    localDate4 = localDate4;
                }
            }
        } else {
            next2 = null;
        }
        SearchHistoryItem searchHistoryItem2 = (SearchHistoryItem) next2;
        LocalDate localDate6 = searchHistoryItem2 != null ? new LocalDate(searchHistoryItem2.getEndDate(), DateTimeZone.UTC) : localDate5;
        LocalDate localDate7 = localDate6.isAfter(localDate5) ? localDate6 : localDate5;
        RecentSearchSection.Car carInvoke = null;
        RecentSearchSection.Property propertyPropertySection = null;
        RecentSearchSection.LX lxLxSection = null;
        RecentSearchSection.Flight flightInvoke = null;
        for (SearchHistoryLobItems searchHistoryLobItems : list) {
            if (searchHistoryLobItems instanceof SearchHistoryLobItems.PropertyDetails) {
                Intrinsics.m123812g(localDate4);
                Intrinsics.m123812g(localDate7);
                localDate = localDate4;
                propertyPropertySection = propertySection(filter, (SearchHistoryLobItems.PropertyDetails) searchHistoryLobItems, hotelLauncher, tripTitle, localDate, localDate7);
            } else {
                localDate = localDate4;
                if (searchHistoryLobItems instanceof SearchHistoryLobItems.LXDetails) {
                    Intrinsics.m123812g(localDate);
                    Intrinsics.m123812g(localDate7);
                    lxLxSection = lxSection(filter, (SearchHistoryLobItems.LXDetails) searchHistoryLobItems, tripTitle, localDate, localDate7);
                    localDate = localDate;
                } else if (searchHistoryLobItems instanceof SearchHistoryLobItems.CarDetails) {
                    String gaiaId = filter.getGaiaId();
                    Intrinsics.m123812g(localDate);
                    Intrinsics.m123812g(localDate7);
                    carInvoke = this.carSectionUseCase.invoke((SearchHistoryLobItems.CarDetails) searchHistoryLobItems, gaiaId, localDate, localDate7, tripTitle);
                } else {
                    if (!(searchHistoryLobItems instanceof SearchHistoryLobItems.FlightDetails)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Intrinsics.m123812g(localDate);
                    Intrinsics.m123812g(localDate7);
                    flightInvoke = this.flightSectionUseCase.invoke((SearchHistoryLobItems.FlightDetails) searchHistoryLobItems, localDate, localDate7, flightLauncher);
                }
            }
            localDate4 = localDate;
        }
        LocalDate localDate8 = localDate4;
        if (propertyPropertySection == null) {
            SearchHistoryLobItems.PropertyDetails propertyDetails = new SearchHistoryLobItems.PropertyDetails(C41063f.m123527n());
            Intrinsics.m123812g(localDate8);
            Intrinsics.m123812g(localDate7);
            propertyPropertySection = propertySection(filter, propertyDetails, hotelLauncher, tripTitle, localDate8, localDate7);
            recentSearchesUseCase = this;
        } else {
            recentSearchesUseCase = this;
        }
        if (carInvoke == null) {
            SearchHistoryLobItems.CarDetails carDetails = new SearchHistoryLobItems.CarDetails(C41063f.m123527n());
            TripPlanningCarSectionUseCase tripPlanningCarSectionUseCase = recentSearchesUseCase.carSectionUseCase;
            String gaiaId2 = filter.getGaiaId();
            Intrinsics.m123812g(localDate8);
            Intrinsics.m123812g(localDate7);
            carInvoke = tripPlanningCarSectionUseCase.invoke(carDetails, gaiaId2, localDate8, localDate7, tripTitle);
        }
        return new TripOverviewRecentSearchItems(propertyPropertySection, lxLxSection, carInvoke, flightInvoke);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeSearch(SearchHistoryItem searchHistoryItem) {
        SearchHistoryFilter searchHistoryFilter;
        HotelLauncher hotelLauncher;
        FlightLauncher flightLauncher;
        String str;
        if (searchHistoryItem != null) {
            SearchHistoryRepo searchHistoryRepo = this.searchHistoryRepo;
            SearchHistoryFilter searchHistoryFilter2 = this.currentSearchHistoryFilter;
            if (searchHistoryFilter2 == null) {
                Intrinsics.m123828w("currentSearchHistoryFilter");
                searchHistoryFilter2 = null;
            }
            searchHistoryRepo.hideSearchHistory(searchHistoryItem, searchHistoryFilter2).subscribe();
        }
        SearchHistoryRepo searchHistoryRepo2 = this.searchHistoryRepo;
        SearchHistoryFilter searchHistoryFilter3 = this.currentSearchHistoryFilter;
        if (searchHistoryFilter3 == null) {
            Intrinsics.m123828w("currentSearchHistoryFilter");
            searchHistoryFilter3 = null;
        }
        List<SearchHistoryLobItems> cachedSearchHistoryTripDetails = searchHistoryRepo2.getCachedSearchHistoryTripDetails(searchHistoryFilter3, this.maxResults, this.maxFlightResults);
        if (cachedSearchHistoryTripDetails != null) {
            C78332b<EGResult<TripOverviewRecentSearchItems>> c78332b = this.recentSearchObservable;
            EGResult.Success success = new EGResult.Success(cachedSearchHistoryTripDetails);
            SearchHistoryFilter searchHistoryFilter4 = this.currentSearchHistoryFilter;
            if (searchHistoryFilter4 == null) {
                Intrinsics.m123828w("currentSearchHistoryFilter");
                searchHistoryFilter = null;
            } else {
                searchHistoryFilter = searchHistoryFilter4;
            }
            HotelLauncher hotelLauncher2 = this.currentHotelLauncher;
            if (hotelLauncher2 == null) {
                Intrinsics.m123828w("currentHotelLauncher");
                hotelLauncher = null;
            } else {
                hotelLauncher = hotelLauncher2;
            }
            FlightLauncher flightLauncher2 = this.currentFlightLauncher;
            if (flightLauncher2 == null) {
                Intrinsics.m123828w("currentFlightLauncher");
                flightLauncher = null;
            } else {
                flightLauncher = flightLauncher2;
            }
            String str2 = this.currentTripName;
            if (str2 == null) {
                Intrinsics.m123828w("currentTripName");
                str = null;
            } else {
                str = str2;
            }
            c78332b.onNext(combine(success, searchHistoryFilter, hotelLauncher, flightLauncher, str));
        }
    }

    private final AbstractC80849q<EGResult<List<SearchHistoryLobItems>>> searchHistoryTripDetails(SearchHistoryFilter filter) {
        AbstractC80849q<EGResult<List<SearchHistoryLobItems>>> abstractC80849qSubscribeOn = this.searchHistoryRepo.searchHistoryTripDetails(filter, C41063f.m123530q(SearchHistoryType.PROPERTY_DETAIL, SearchHistoryType.ACTIVITY_DETAIL, SearchHistoryType.CAR_DETAIL, SearchHistoryType.FLIGHT_DETAIL), this.maxResults, this.maxFlightResults, false).observeOn(this.mainThread).subscribeOn(this.mainThread);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        return abstractC80849qSubscribeOn;
    }

    @NotNull
    public final AbstractC80849q<EGResult<TripOverviewRecentSearchItems>> invoke(@NotNull final SearchHistoryFilter filter, @NotNull final HotelLauncher hotelLauncher, @NotNull final FlightLauncher flightLauncher, @NotNull final String tripName) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(hotelLauncher, "hotelLauncher");
        Intrinsics.checkNotNullParameter(flightLauncher, "flightLauncher");
        Intrinsics.checkNotNullParameter(tripName, "tripName");
        this.currentSearchHistoryFilter = filter;
        this.currentHotelLauncher = hotelLauncher;
        this.currentFlightLauncher = flightLauncher;
        this.currentTripName = tripName;
        InterfaceC83962c interfaceC83962cSubscribe = searchHistoryTripDetails(filter).map(new InterfaceC88525o() { // from class: com.expedia.bookings.tripplanning.domain.RecentSearchesUseCase.invoke.1
            @Override // zs3.InterfaceC88525o
            public final EGResult<TripOverviewRecentSearchItems> apply(EGResult<? extends List<? extends SearchHistoryLobItems>> searchHistory) {
                Intrinsics.checkNotNullParameter(searchHistory, "searchHistory");
                return RecentSearchesUseCase.this.combine(searchHistory, filter, hotelLauncher, flightLauncher, tripName);
            }
        }).subscribe((InterfaceC88517g<? super R>) new InterfaceC88517g() { // from class: com.expedia.bookings.tripplanning.domain.RecentSearchesUseCase.invoke.2
            @Override // zs3.InterfaceC88517g
            public final void accept(EGResult<TripOverviewRecentSearchItems> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                RecentSearchesUseCase.this.recentSearchObservable.onNext(result);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        return this.recentSearchObservable;
    }

    private final HotelSearchParams hotelSearchParams(SuggestionV4 destination, LocalDate startDate, LocalDate endDate, int adults, List<Integer> children, Map<Integer, Integer> multiRoomAdults, Map<Integer, ? extends List<Integer>> multiRoomChildren) {
        return new HotelSearchParams(destination, startDate, endDate, adults, children, false, multiRoomAdults, multiRoomChildren, null, null, null, null, null, false, false, false, null, 130816, null);
    }
}
