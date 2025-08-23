package com.expedia.search.utils;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.WindowInsetsController;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.android.design.C9671R;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.searchentry.AppGlobalNavItemFactory;
import com.expedia.bookings.androidcommon.searchentry.GlobalNavLobProvider;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.data.BaseHotelFilterOptions;
import com.expedia.bookings.data.BaseSearchParams;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.cars.CarSearchParams;
import com.expedia.bookings.data.flights.FlightMultiDestinationSearchParam;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.data.hotels.HotelFlexibleSearchData;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.data.p075lx.LxSearchParams;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import com.expedia.cars.utils.Navigation;
import com.expedia.p125lx.common.MapConstants;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.Airport;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.Coordinates;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.Country;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.EssId;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.FilterCategoryValue;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.FilterValue;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.FlexibleDates;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.HierarchyInfo;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.LodgingSRPParams;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.RegionNames;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.TypeAheadRepositoryHelper;
import cr3.C20574q;
import gq2.EnumC30575c;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ke.Date;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41404j;
import lq2.PackagesSearchParams;
import ma.AbstractC46506w0;
import md0.ActivitiySearchCriteriaInput;
import md0.PrimaryActivitySearchCriteriaInput;
import md0.PropertySearchCriteriaInput;
import md0.SelectedValueInput;
import md0.ak2;
import md0.t11;
import md0.ud1;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTimeZone;
import org.joda.time.LocalDate;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;
import qp2.GooglePrediction;
import ro2.FlightSRPParams;
import ro2.LegData;

/* compiled from: SearchFormHelper.kt */
@Metadata(m122959d1 = {"\u0000\u0088\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u0013\u0010\u001a\u001a\u00020\u0015*\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010\u001eJ\r\u0010 \u001a\u00020\u001c¢\u0006\u0004\b \u0010\u001eJ\r\u0010!\u001a\u00020\u001c¢\u0006\u0004\b!\u0010\u001eJ\r\u0010\"\u001a\u00020\u001c¢\u0006\u0004\b\"\u0010\u001eJ-\u0010'\u001a\u00020&2\u0006\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b*\u0010+J\u001d\u00101\u001a\u0002002\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b1\u00102J\u0015\u00105\u001a\u0002042\u0006\u0010-\u001a\u000203¢\u0006\u0004\b5\u00106J\u0019\u0010:\u001a\u0004\u0018\u0001092\b\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\b:\u0010;J\r\u0010<\u001a\u00020\u001c¢\u0006\u0004\b<\u0010\u001eJ\r\u0010=\u001a\u00020\u001c¢\u0006\u0004\b=\u0010\u001eJ\r\u0010>\u001a\u00020\u001c¢\u0006\u0004\b>\u0010\u001eJ\r\u0010?\u001a\u00020\u001c¢\u0006\u0004\b?\u0010\u001eJ\r\u0010@\u001a\u00020\u001c¢\u0006\u0004\b@\u0010\u001eJ\r\u0010A\u001a\u00020\u001c¢\u0006\u0004\bA\u0010\u001eJ\r\u0010B\u001a\u00020\u001c¢\u0006\u0004\bB\u0010\u001eJ\r\u0010C\u001a\u00020\u001c¢\u0006\u0004\bC\u0010\u001eJ\u0015\u0010G\u001a\u00020F2\u0006\u0010E\u001a\u00020D¢\u0006\u0004\bG\u0010HJ-\u0010I\u001a\u0002092\u0006\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\bI\u0010JJ\u0015\u0010N\u001a\u00020M2\u0006\u0010L\u001a\u00020K¢\u0006\u0004\bN\u0010OJ\u0015\u0010R\u001a\u00020Q2\u0006\u0010P\u001a\u00020\u001c¢\u0006\u0004\bR\u0010SJ'\u0010X\u001a\u00020Q2\b\u0010U\u001a\u0004\u0018\u00010T2\u0006\u0010V\u001a\u00020\u001c2\u0006\u0010W\u001a\u00020\u001c¢\u0006\u0004\bX\u0010YJ\u001d\u0010^\u001a\u00020\u00152\u0006\u0010[\u001a\u00020Z2\u0006\u0010]\u001a\u00020\\¢\u0006\u0004\b^\u0010_J\u0015\u0010a\u001a\u00020`2\u0006\u0010W\u001a\u00020\u001c¢\u0006\u0004\ba\u0010bJ\u0017\u0010f\u001a\u00020c2\u0006\u0010W\u001a\u00020\u001cH\u0007¢\u0006\u0004\bd\u0010eJ\u0017\u0010i\u001a\u00020`2\b\u0010h\u001a\u0004\u0018\u00010g¢\u0006\u0004\bi\u0010jJ\u0017\u0010k\u001a\u0004\u0018\u00010\u00152\u0006\u0010-\u001a\u000203¢\u0006\u0004\bk\u0010lR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010mR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010nR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010oR$\u0010q\u001a\u0004\u0018\u00010p8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\"\u0010w\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010\u001e\"\u0004\bz\u0010SR\"\u0010{\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b{\u0010x\u001a\u0004\b|\u0010\u001e\"\u0004\b}\u0010SR'\u0010\u007f\u001a\u00020~8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R&\u0010\u0085\u0001\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0085\u0001\u0010x\u001a\u0005\b\u0086\u0001\u0010\u001e\"\u0005\b\u0087\u0001\u0010SR5\u0010\u0088\u0001\u001a\u0004\u0018\u00010K2\b\u0010P\u001a\u0004\u0018\u00010K8\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001e\u0010\u008f\u0001\u001a\t\u0012\u0004\u0012\u00020\u001c0\u008e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R&\u0010\u0091\u0001\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0091\u0001\u0010x\u001a\u0005\b\u0092\u0001\u0010\u001e\"\u0005\b\u0093\u0001\u0010SR\u001b\u0010\u0097\u0001\u001a\t\u0012\u0004\u0012\u00020\u001c0\u0094\u00018F¢\u0006\b\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001¨\u0006\u0098\u0001"}, m122960d2 = {"Lcom/expedia/search/utils/SearchFormHelper;", "", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;)V", "Lmd0/ud1;", "flightsTripType", "Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;", "convertSharedUITripType2BexTripType", "(Lmd0/ud1;)Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;", "Lcom/expedia/bookings/data/SuggestionV4$LatLng;", "coordinates", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/LodgingSRPParams;", "lodgingSRPParams", "resolveCoordinates", "(Lcom/expedia/bookings/data/SuggestionV4$LatLng;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/LodgingSRPParams;)Lcom/expedia/bookings/data/SuggestionV4$LatLng;", "", "getBexClientHeader", "()Ljava/lang/String;", "getVrboClientHeader", "Lmd0/t11;", "toTrackingCode", "(Lmd0/t11;)Ljava/lang/String;", "", "isRecentSearchOnLobSelectorEnabled", "()Z", "isHcom", "isExpedia", "isPreSearchEnabled", "isSortOrderDisclaimerAccessibilityEnabled", "Lcom/expedia/bookings/data/SuggestionV4$Bounds;", "mapBounds", "mapCenter", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "createHotelSearchParams", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/LodgingSRPParams;Lcom/expedia/bookings/data/SuggestionV4$Bounds;Lcom/expedia/bookings/data/SuggestionV4$LatLng;)Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "Lmd0/w23;", "mapToSearchCriteriaInput", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/LodgingSRPParams;)Lmd0/w23;", "Lro2/c;", Navigation.CAR_SEARCH_PARAMS, "Lcom/expedia/bookings/data/flights/FlightSearchParams$Builder;", "flightBuilder", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "convertSharedUIParams2FlightSearchParams", "(Lro2/c;Lcom/expedia/bookings/data/flights/FlightSearchParams$Builder;)Lcom/expedia/bookings/data/flights/FlightSearchParams;", "Llq2/q;", "Lcom/expedia/bookings/data/packages/PackageSearchParams;", "convertPackagesSearchParams", "(Llq2/q;)Lcom/expedia/bookings/data/packages/PackageSearchParams;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "sharedUISuggestion", "Lcom/expedia/bookings/data/SuggestionV4;", "convertSuggestion", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;)Lcom/expedia/bookings/data/SuggestionV4;", "shouldUseAutoCompletion", "isRecentSearchesWithNightsEnabled", "isFlexDateWithOneMonthDurationEnabled", "isFocusedSearchEntryEnabled", "isSearchLocationPackagesBFFEnabled", "areFocusedSearchEntryFeaturesEnabledForHcom", "isVrbo", "isHomeAway", "Lmd0/ak2;", "packageType", "Lcom/expedia/bookings/data/packages/PackageSearchParams$PackageType;", "convertPackageType", "(Lmd0/ak2;)Lcom/expedia/bookings/data/packages/PackageSearchParams$PackageType;", "getDestination", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/LodgingSRPParams;Lcom/expedia/bookings/data/SuggestionV4$Bounds;Lcom/expedia/bookings/data/SuggestionV4$LatLng;)Lcom/expedia/bookings/data/SuggestionV4;", "Lcom/expedia/bookings/data/lx/LxSearchParams;", "lxSearchParams", "Lmd0/v;", "convertLxSearchParamsToActivitySearchCriteriaInput", "(Lcom/expedia/bookings/data/lx/LxSearchParams;)Lmd0/v;", "value", "", "phoneLaunchFragmentOnPaused", "(Z)V", "Landroid/app/Activity;", "activity", "isBrandColor", "isSystemDarkTheme", "trySetStatusBarColorForFocusedSearchEntry", "(Landroid/app/Activity;ZZ)V", "Lcom/expedia/bookings/androidcommon/searchentry/GlobalNavLobProvider;", "lobsProvider", "Lcom/expedia/bookings/androidcommon/searchentry/AppGlobalNavItemFactory;", "navItemFactory", "getToolbarTitleLodgingFocusedSearchEntry", "(Lcom/expedia/bookings/androidcommon/searchentry/GlobalNavLobProvider;Lcom/expedia/bookings/androidcommon/searchentry/AppGlobalNavItemFactory;)Ljava/lang/String;", "", "setBackgroundColorForFocusedSearchEntry", "(Z)I", "Landroidx/compose/ui/graphics/Color;", "setSearchEntrySearchFromContainerColor-XeAY9LY", "(ZLandroidx/compose/runtime/a;I)J", "setSearchEntrySearchFromContainerColor", "Landroid/content/Context;", "context", "getStatusBarHeight", "(Landroid/content/Context;)I", "convertToPackageWebViewUrl", "(Llq2/q;)Ljava/lang/String;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "Lcom/expedia/bookings/data/cars/CarSearchParams;", "carSearchParams", "Lcom/expedia/bookings/data/cars/CarSearchParams;", "getCarSearchParams", "()Lcom/expedia/bookings/data/cars/CarSearchParams;", "setCarSearchParams", "(Lcom/expedia/bookings/data/cars/CarSearchParams;)V", "lodgingSoftPackagesSearch", "Z", "getLodgingSoftPackagesSearch", "setLodgingSoftPackagesSearch", "flightSoftPackagesSearch", "getFlightSoftPackagesSearch", "setFlightSoftPackagesSearch", "Lgq2/c;", "lodgingSearchFormCalledFrom", "Lgq2/c;", "getLodgingSearchFormCalledFrom", "()Lgq2/c;", "setLodgingSearchFormCalledFrom", "(Lgq2/c;)V", "lodgingSearchEntryFromRecentSearches", "getLodgingSearchEntryFromRecentSearches", "setLodgingSearchEntryFromRecentSearches", "activitySearchParams", "Lcom/expedia/bookings/data/lx/LxSearchParams;", "getActivitySearchParams", "()Lcom/expedia/bookings/data/lx/LxSearchParams;", "setActivitySearchParams", "(Lcom/expedia/bookings/data/lx/LxSearchParams;)V", "Law3/e0;", "_phoneLaunchFragmentOnPausedSignal", "Law3/e0;", "homeWarmState", "getHomeWarmState", "setHomeWarmState", "Law3/s0;", "getPhoneLaunchFragmentOnPausedSignal", "()Law3/s0;", "phoneLaunchFragmentOnPausedSignal", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class SearchFormHelper {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<Boolean> _phoneLaunchFragmentOnPausedSignal;
    private LxSearchParams activitySearchParams;

    @NotNull
    private final BuildConfigProvider buildConfigProvider;
    private CarSearchParams carSearchParams;
    private boolean flightSoftPackagesSearch;
    private boolean homeWarmState;
    private boolean lodgingSearchEntryFromRecentSearches;

    @NotNull
    private EnumC30575c lodgingSearchFormCalledFrom;
    private boolean lodgingSoftPackagesSearch;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    /* compiled from: SearchFormHelper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[ud1.values().length];
            try {
                iArr[ud1.f202150h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ud1.f202151i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ud1.f202149g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ak2.values().length];
            try {
                iArr2[ak2.f187878g.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ak2.f187880i.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ak2.f187879h.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ak2.f187882k.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[t11.values().length];
            try {
                iArr3[t11.f201226i.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[t11.f201228k.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[t11.f201225h.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[t11.f201227j.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    public SearchFormHelper(@NotNull TnLEvaluator tnLEvaluator, @NotNull BuildConfigProvider buildConfigProvider, @NotNull PointOfSaleSource pointOfSaleSource) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        this.tnLEvaluator = tnLEvaluator;
        this.buildConfigProvider = buildConfigProvider;
        this.pointOfSaleSource = pointOfSaleSource;
        this.lodgingSearchFormCalledFrom = EnumC30575c.f114243f;
        this._phoneLaunchFragmentOnPausedSignal = C5629u0.m25784a(Boolean.FALSE);
        TypeAheadRepositoryHelper typeAheadRepositoryHelper = TypeAheadRepositoryHelper.INSTANCE;
        typeAheadRepositoryHelper.setAppName(buildConfigProvider.getUserAgent());
        typeAheadRepositoryHelper.setAppVersion(buildConfigProvider.getVersionName());
        typeAheadRepositoryHelper.setBexClient(isRecentSearchOnLobSelectorEnabled() ? getBexClientHeader() : null);
        typeAheadRepositoryHelper.setHcomClient(isHcom() ? buildConfigProvider.getUserAgent() : null);
        typeAheadRepositoryHelper.setVrboClient(isVrbo() ? getVrboClientHeader() : null);
    }

    private final FlightSearchParams.TripType convertSharedUITripType2BexTripType(ud1 flightsTripType) {
        int i14 = WhenMappings.$EnumSwitchMapping$0[flightsTripType.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? FlightSearchParams.TripType.RETURN : FlightSearchParams.TripType.MULTI_DEST : FlightSearchParams.TripType.RETURN : FlightSearchParams.TripType.ONE_WAY;
    }

    public static /* synthetic */ HotelSearchParams createHotelSearchParams$default(SearchFormHelper searchFormHelper, LodgingSRPParams lodgingSRPParams, SuggestionV4.Bounds bounds, SuggestionV4.LatLng latLng, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            bounds = null;
        }
        if ((i14 & 4) != 0) {
            latLng = null;
        }
        return searchFormHelper.createHotelSearchParams(lodgingSRPParams, bounds, latLng);
    }

    private final String getBexClientHeader() {
        Map mapM123594n = C41077t.m123594n(TuplesKt.m122991a("APP_IDENTIFIER", this.buildConfigProvider.getUserAgent()), TuplesKt.m122991a("APP_VERSION", this.buildConfigProvider.getVersionName()), TuplesKt.m122991a("PLATFORM", "Android"), TuplesKt.m122991a("OS_VERSION", String.valueOf(Build.VERSION.SDK_INT)));
        StringBuilder sb4 = new StringBuilder();
        for (Map.Entry entry : mapM123594n.entrySet()) {
            sb4.append(entry.getKey() + ":" + entry.getValue() + ";");
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ SuggestionV4 getDestination$default(SearchFormHelper searchFormHelper, LodgingSRPParams lodgingSRPParams, SuggestionV4.Bounds bounds, SuggestionV4.LatLng latLng, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            bounds = null;
        }
        if ((i14 & 4) != 0) {
            latLng = null;
        }
        return searchFormHelper.getDestination(lodgingSRPParams, bounds, latLng);
    }

    private final String getVrboClientHeader() {
        return this.buildConfigProvider.getUserAgent() + AgentHeaderCreator.AGENT_DIVIDER + this.buildConfigProvider.getVersionName();
    }

    private final SuggestionV4.LatLng resolveCoordinates(SuggestionV4.LatLng coordinates, LodgingSRPParams lodgingSRPParams) {
        double dDoubleValue;
        Coordinates coordinates2;
        String lat;
        Coordinates coordinates3;
        String str;
        SuggestionV4.LatLng latLng = new SuggestionV4.LatLng();
        double dDoubleValue2 = MapConstants.DEFAULT_COORDINATE;
        Double dM130396m = null;
        if (coordinates != null) {
            dDoubleValue = coordinates.lat;
        } else {
            com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4 destination = lodgingSRPParams.getDestination();
            Double dM130396m2 = (destination == null || (coordinates2 = destination.getCoordinates()) == null || (lat = coordinates2.getLat()) == null) ? null : C41404j.m130396m(lat);
            dDoubleValue = dM130396m2 != null ? dM130396m2.doubleValue() : 0.0d;
        }
        latLng.lat = dDoubleValue;
        if (coordinates != null) {
            dDoubleValue2 = coordinates.lng;
        } else {
            com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4 destination2 = lodgingSRPParams.getDestination();
            if (destination2 != null && (coordinates3 = destination2.getCoordinates()) != null && (str = coordinates3.getLong()) != null) {
                dM130396m = C41404j.m130396m(str);
            }
            if (dM130396m != null) {
                dDoubleValue2 = dM130396m.doubleValue();
            }
        }
        latLng.lng = dDoubleValue2;
        return latLng;
    }

    private final String toTrackingCode(t11 t11Var) {
        int i14 = WhenMappings.$EnumSwitchMapping$2[t11Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? "m" : PhoneLaunchActivity.TAG : "b" : "pe" : "e";
    }

    public final boolean areFocusedSearchEntryFeaturesEnabledForHcom() {
        return isHcom() && this.tnLEvaluator.isVariant(TnLMVTValue.SIGN_IN_TOP_SECTION_HOMEPAGE, true);
    }

    @NotNull
    public final ActivitiySearchCriteriaInput convertLxSearchParamsToActivitySearchCriteriaInput(@NotNull LxSearchParams lxSearchParams) {
        Intrinsics.checkNotNullParameter(lxSearchParams, "lxSearchParams");
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new ActivitiySearchCriteriaInput(new PrimaryActivitySearchCriteriaInput(companion.m146519c(ActivitySearchFormUtilsKt.toActivitySearchCriteriaDateRangeInput(lxSearchParams)), companion.m146519c(ActivitySearchFormUtilsKt.toActivitySearchCriteriaLocationInput(lxSearchParams))), companion.m146517a());
    }

    @NotNull
    public final PackageSearchParams.PackageType convertPackageType(@NotNull ak2 packageType) {
        Intrinsics.checkNotNullParameter(packageType, "packageType");
        int i14 = WhenMappings.$EnumSwitchMapping$1[packageType.ordinal()];
        if (i14 == 1) {
            return PackageSearchParams.PackageType.FLIGHT_CAR;
        }
        if (i14 == 2) {
            return PackageSearchParams.PackageType.FLIGHT_HOTEL_CAR;
        }
        if (i14 == 3) {
            return PackageSearchParams.PackageType.FLIGHT_HOTEL;
        }
        if (i14 == 4) {
            return PackageSearchParams.PackageType.HOTEL_CAR;
        }
        throw new IllegalStateException("Not supported package type");
    }

    @NotNull
    public final PackageSearchParams convertPackagesSearchParams(@NotNull PackagesSearchParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Date dateM142325l = params.getStartDate();
        LocalDate localDate = dateM142325l != null ? new LocalDate(dateM142325l.getYear(), dateM142325l.getMonth(), dateM142325l.getDay()) : new LocalDate(LocalDate.now(), DateTimeZone.UTC);
        Date dateM142315b = params.getEndDate();
        LocalDate localDate2 = dateM142315b != null ? new LocalDate(dateM142315b.getYear(), dateM142315b.getMonth(), dateM142315b.getDay()) : null;
        Date dateM142317d = params.getHotelCheckInDate();
        LocalDate localDate3 = dateM142317d != null ? new LocalDate(dateM142317d.getYear(), dateM142317d.getMonth(), dateM142317d.getDay()) : null;
        Date dateM142318e = params.getHotelCheckOutDate();
        LocalDate localDate4 = dateM142318e != null ? new LocalDate(dateM142318e.getYear(), dateM142318e.getMonth(), dateM142318e.getDay()) : null;
        Map<Integer, List<Integer>> mapM142322i = params.m142322i();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41076s.m123583e(mapM142322i.size()));
        Iterator<T> it = mapM142322i.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), CollectionsKt.m123319V0(CollectionsKt.m123319V0((Collection) entry.getValue(), params.m142324k().getOrDefault(entry.getKey(), C41063f.m123527n())), params.m142323j().getOrDefault(entry.getKey(), C41063f.m123527n())));
        }
        SuggestionV4 suggestionV4ConvertSuggestion = convertSuggestion(params.getOrigin());
        SuggestionV4 suggestionV4ConvertSuggestion2 = convertSuggestion(params.getDestination());
        int iH1 = CollectionsKt.m123334h1(params.m142321h().values());
        List listM123538A = C41064g.m123538A(linkedHashMap.values());
        boolean z14 = !C41064g.m123538A(params.m142324k().values()).isEmpty();
        t11 t11VarM142316c = params.getFlightCabinClass();
        PackageSearchParams packageSearchParams = new PackageSearchParams(suggestionV4ConvertSuggestion, suggestionV4ConvertSuggestion2, localDate, localDate2, iH1, listM123538A, z14, false, false, localDate3, localDate4, t11VarM142316c != null ? t11VarM142316c.getRawValue() : null, params.m142321h(), linkedHashMap, false, convertPackageType(params.getPackageType()), null, null, null, 475520, null);
        packageSearchParams.setHotelPartialDatesEnabled(Boolean.valueOf((localDate3 == null || localDate4 == null) ? false : true));
        return packageSearchParams;
    }

    @NotNull
    public final FlightSearchParams convertSharedUIParams2FlightSearchParams(@NotNull FlightSRPParams params, @NotNull FlightSearchParams.Builder flightBuilder) {
        List<FlightMultiDestinationSearchParam> listM123527n;
        Date dateM206394d;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(flightBuilder, "flightBuilder");
        FlightSearchParams.TripType tripTypeConvertSharedUITripType2BexTripType = convertSharedUITripType2BexTripType(params.getFlightsTripType());
        LocalDate localDate = null;
        if (tripTypeConvertSharedUITripType2BexTripType != FlightSearchParams.TripType.MULTI_DEST || params.m206375h().isEmpty()) {
            listM123527n = C41063f.m123527n();
        } else {
            List<LegData> listM206375h = params.m206375h();
            listM123527n = new ArrayList<>();
            for (LegData c65774h : listM206375h) {
                SuggestionV4 suggestionV4ConvertSuggestion = convertSuggestion(c65774h.getDestination());
                SuggestionV4 suggestionV4ConvertSuggestion2 = convertSuggestion(c65774h.getOrigin());
                Date dateM206396f = c65774h.getStartDate();
                LocalDate localDate2 = dateM206396f != null ? SearchFormsUtilsKt.toLocalDate(dateM206396f) : null;
                FlightMultiDestinationSearchParam flightMultiDestinationSearchParam = (suggestionV4ConvertSuggestion == null || suggestionV4ConvertSuggestion2 == null || localDate2 == null) ? null : new FlightMultiDestinationSearchParam(suggestionV4ConvertSuggestion, suggestionV4ConvertSuggestion2, localDate2);
                if (flightMultiDestinationSearchParam != null) {
                    listM123527n.add(flightMultiDestinationSearchParam);
                }
            }
        }
        BaseSearchParams.Builder builderDestination = flightBuilder.flightCabinClass(params.getCabinClass()).tripType(tripTypeConvertSharedUITripType2BexTripType).trips(listM123527n).infantSeatingInLap(!params.m206374g().isEmpty()).origin(convertSuggestion(params.m206375h().get(0).getOrigin())).destination(convertSuggestion(params.m206375h().get(0).getDestination()));
        Date dateM206396f2 = params.m206375h().get(0).getStartDate();
        BaseSearchParams.Builder builderStartDate = builderDestination.startDate(dateM206396f2 != null ? SearchFormsUtilsKt.toLocalDate(dateM206396f2) : null);
        if (tripTypeConvertSharedUITripType2BexTripType == FlightSearchParams.TripType.RETURN && (dateM206394d = params.m206375h().get(0).getEndDate()) != null) {
            localDate = SearchFormsUtilsKt.toLocalDate(dateM206394d);
        }
        BaseSearchParams baseSearchParamsBuild = builderStartDate.endDate(localDate).adults(params.getAdults()).children(CollectionsKt.m123319V0(CollectionsKt.m123319V0(params.m206371d(), params.m206373f()), params.m206374g())).build();
        Intrinsics.m123813h(baseSearchParamsBuild, "null cannot be cast to non-null type com.expedia.bookings.data.flights.FlightSearchParams");
        return (FlightSearchParams) baseSearchParamsBuild;
    }

    public final SuggestionV4 convertSuggestion(com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4 sharedUISuggestion) {
        String shortestRegionName;
        String shortestRegionName2;
        Country country;
        Country country2;
        String str;
        Double dM130396m;
        String lat;
        Double dM130396m2;
        String isoCode3 = null;
        if (sharedUISuggestion == null) {
            return null;
        }
        SuggestionV4 suggestionV4 = new SuggestionV4();
        suggestionV4.gaiaId = sharedUISuggestion.getGaiaId();
        suggestionV4.type = sharedUISuggestion.getType();
        SuggestionV4.RegionNames regionNames = new SuggestionV4.RegionNames();
        RegionNames regionNames2 = sharedUISuggestion.getRegionNames();
        if (regionNames2 == null || (shortestRegionName = regionNames2.getFullName()) == null) {
            RegionNames regionNames3 = sharedUISuggestion.getRegionNames();
            shortestRegionName = regionNames3 != null ? regionNames3.getShortestRegionName() : null;
        }
        regionNames.fullName = shortestRegionName;
        RegionNames regionNames4 = sharedUISuggestion.getRegionNames();
        regionNames.displayName = regionNames4 != null ? regionNames4.getDisplayName() : null;
        RegionNames regionNames5 = sharedUISuggestion.getRegionNames();
        regionNames.shortName = regionNames5 != null ? regionNames5.getShortName() : null;
        RegionNames regionNames6 = sharedUISuggestion.getRegionNames();
        regionNames.lastSearchName = regionNames6 != null ? regionNames6.getLastSearchName() : null;
        RegionNames regionNames7 = sharedUISuggestion.getRegionNames();
        regionNames.primaryDisplayName = regionNames7 != null ? regionNames7.getPrimaryDisplayName() : null;
        RegionNames regionNames8 = sharedUISuggestion.getRegionNames();
        regionNames.secondaryDisplayName = regionNames8 != null ? regionNames8.getSecondaryDisplayName() : null;
        suggestionV4.regionNames = regionNames;
        SuggestionV4.EssId essId = new SuggestionV4.EssId();
        EssId essId2 = sharedUISuggestion.getEssId();
        essId.sourceName = essId2 != null ? essId2.getSourceName() : null;
        EssId essId3 = sharedUISuggestion.getEssId();
        SuggestionV4.EssId.sourceId = essId3 != null ? essId3.getSourceId() : null;
        suggestionV4.essId = essId;
        SuggestionV4.LatLng latLng = new SuggestionV4.LatLng();
        Coordinates coordinates = sharedUISuggestion.getCoordinates();
        double dDoubleValue = MapConstants.DEFAULT_COORDINATE;
        latLng.lat = (coordinates == null || (lat = coordinates.getLat()) == null || (dM130396m2 = C41404j.m130396m(lat)) == null) ? 0.0d : dM130396m2.doubleValue();
        Coordinates coordinates2 = sharedUISuggestion.getCoordinates();
        if (coordinates2 != null && (str = coordinates2.getLong()) != null && (dM130396m = C41404j.m130396m(str)) != null) {
            dDoubleValue = dM130396m.doubleValue();
        }
        latLng.lng = dDoubleValue;
        suggestionV4.coordinates = latLng;
        SuggestionV4.HierarchyInfo hierarchyInfo = new SuggestionV4.HierarchyInfo();
        SuggestionV4.Airport airport = new SuggestionV4.Airport();
        HierarchyInfo hierarchyInfo2 = sharedUISuggestion.getHierarchyInfo();
        Airport airport2 = hierarchyInfo2 != null ? hierarchyInfo2.getAirport() : null;
        if (airport2 == null || (shortestRegionName2 = airport2.getAirportCode()) == null) {
            RegionNames regionNames9 = sharedUISuggestion.getRegionNames();
            shortestRegionName2 = regionNames9 != null ? regionNames9.getShortestRegionName() : null;
        }
        airport.airportCode = shortestRegionName2;
        airport.regionId = airport2 != null ? airport2.getAirportId() : null;
        airport.multicity = airport2 != null ? airport2.getMulticity() : null;
        hierarchyInfo.airport = airport;
        SuggestionV4.Country country3 = new SuggestionV4.Country();
        HierarchyInfo hierarchyInfo3 = sharedUISuggestion.getHierarchyInfo();
        country3.name = (hierarchyInfo3 == null || (country2 = hierarchyInfo3.getCountry()) == null) ? null : country2.getName();
        HierarchyInfo hierarchyInfo4 = sharedUISuggestion.getHierarchyInfo();
        if (hierarchyInfo4 != null && (country = hierarchyInfo4.getCountry()) != null) {
            isoCode3 = country.getIsoCode3();
        }
        country3.countryCode = isoCode3;
        hierarchyInfo.country = country3;
        suggestionV4.hierarchyInfo = hierarchyInfo;
        Boolean boolIsMinorAirport = sharedUISuggestion.isMinorAirport();
        suggestionV4.isMinorAirport = boolIsMinorAirport != null ? boolIsMinorAirport.booleanValue() : false;
        String hotelId = sharedUISuggestion.getHotelId();
        if (hotelId != null) {
            suggestionV4.hotelId = hotelId;
        }
        return suggestionV4;
    }

    public final String convertToPackageWebViewUrl(@NotNull PackagesSearchParams params) {
        SuggestionV4.HierarchyInfo hierarchyInfo;
        SuggestionV4.Airport airport;
        SuggestionV4.RegionNames regionNames;
        SuggestionV4.HierarchyInfo hierarchyInfo2;
        SuggestionV4.Airport airport2;
        SuggestionV4.RegionNames regionNames2;
        Intrinsics.checkNotNullParameter(params, "params");
        PackageSearchParams packageSearchParamsConvertPackagesSearchParams = convertPackagesSearchParams(params);
        DateTimeFormatter dateTimeFormatterForPattern = DateTimeFormat.forPattern("yyyy-MM-dd");
        SuggestionV4 destination = packageSearchParamsConvertPackagesSearchParams.getDestination();
        String str = (destination == null || (regionNames2 = destination.regionNames) == null) ? null : regionNames2.fullName;
        String destinationId = packageSearchParamsConvertPackagesSearchParams.getDestinationId();
        SuggestionV4 destination2 = packageSearchParamsConvertPackagesSearchParams.getDestination();
        String str2 = (destination2 == null || (hierarchyInfo2 = destination2.hierarchyInfo) == null || (airport2 = hierarchyInfo2.airport) == null) ? null : airport2.airportCode;
        LocalDate startDate = packageSearchParamsConvertPackagesSearchParams.getStartDate();
        String string = startDate != null ? startDate.toString(dateTimeFormatterForPattern) : null;
        LocalDate endDate = packageSearchParamsConvertPackagesSearchParams.getEndDate();
        String string2 = endDate != null ? endDate.toString(dateTimeFormatterForPattern) : null;
        String strValueOf = String.valueOf(packageSearchParamsConvertPackagesSearchParams.getMultiRoomAdults().size());
        SuggestionV4 origin = packageSearchParamsConvertPackagesSearchParams.getOrigin();
        String str3 = (origin == null || (regionNames = origin.regionNames) == null) ? null : regionNames.fullName;
        String originId = packageSearchParamsConvertPackagesSearchParams.getOriginId();
        SuggestionV4 origin2 = packageSearchParamsConvertPackagesSearchParams.getOrigin();
        String str4 = (origin2 == null || (hierarchyInfo = origin2.hierarchyInfo) == null || (airport = hierarchyInfo.airport) == null) ? null : airport.airportCode;
        LocalDate hotelCheckInDate = packageSearchParamsConvertPackagesSearchParams.getHotelCheckInDate();
        String string3 = hotelCheckInDate != null ? hotelCheckInDate.toString(dateTimeFormatterForPattern) : null;
        LocalDate hotelCheckOutDate = packageSearchParamsConvertPackagesSearchParams.getHotelCheckOutDate();
        C20574q.b bVarM60221b = new C20574q.b().m60234w(CarSearchUrlQueryParams.SCHEME_HTTPS).m60225k(this.pointOfSaleSource.getPointOfSale().getUrl()).m60220a("flexibleshopping").m60221b("originId", originId).m60221b("ftla", str4).m60221b("packageType", packageSearchParamsConvertPackagesSearchParams.getPackageType() == PackageSearchParams.PackageType.FLIGHT_HOTEL_CAR ? "fhc" : "hc").m60221b("origin", str3).m60221b("checkInDate", string3).m60221b("checkOutDate", hotelCheckOutDate != null ? hotelCheckOutDate.toString(dateTimeFormatterForPattern) : null).m60221b("isPartialStay", String.valueOf(Intrinsics.m123810e(packageSearchParamsConvertPackagesSearchParams.getIsHotelPartialDatesEnabled(), Boolean.TRUE) ? 1 : 0)).m60221b("partialStay", String.valueOf(packageSearchParamsConvertPackagesSearchParams.getIsHotelPartialDatesEnabled()));
        t11 t11VarM142316c = params.getFlightCabinClass();
        C20574q.b bVarM60221b2 = bVarM60221b.m60221b("cabinClass", t11VarM142316c != null ? toTrackingCode(t11VarM142316c) : null).m60221b("destination", str).m60221b("destinationId", destinationId).m60221b("ttla", str2).m60221b("fromDate", string).m60221b("toDate", string2).m60221b("numberOfRooms", strValueOf);
        int size = packageSearchParamsConvertPackagesSearchParams.getMultiRoomAdults().size();
        if (1 <= size) {
            int i14 = 1;
            while (true) {
                bVarM60221b2.m60221b("adultsPerRoom[" + i14 + "]", String.valueOf(packageSearchParamsConvertPackagesSearchParams.getMultiRoomAdults().get(Integer.valueOf(i14))));
                if (i14 == size) {
                    break;
                }
                i14++;
            }
        }
        int size2 = packageSearchParamsConvertPackagesSearchParams.getMultiRoomChildren().size();
        if (1 <= size2) {
            int i15 = 1;
            while (true) {
                String str5 = "childrenPerRoom[" + i15 + "]";
                List<Integer> list = packageSearchParamsConvertPackagesSearchParams.getMultiRoomChildren().get(Integer.valueOf(i15));
                bVarM60221b2.m60221b(str5, String.valueOf(list != null ? Integer.valueOf(list.size()) : null));
                if (i15 == size2) {
                    break;
                }
                i15++;
            }
        }
        int size3 = packageSearchParamsConvertPackagesSearchParams.getMultiRoomChildren().size();
        if (1 <= size3) {
            int i16 = 1;
            while (true) {
                List<Integer> list2 = packageSearchParamsConvertPackagesSearchParams.getMultiRoomChildren().get(Integer.valueOf(i16));
                int size4 = list2 != null ? list2.size() : 0;
                if (1 <= size4) {
                    int i17 = 1;
                    while (true) {
                        String str6 = "childAges[" + i16 + "][" + i17 + "]";
                        List<Integer> list3 = packageSearchParamsConvertPackagesSearchParams.getMultiRoomChildren().get(Integer.valueOf(i16));
                        bVarM60221b2.m60221b(str6, String.valueOf(list3 != null ? list3.get(i17 - 1) : null));
                        if (i17 == size4) {
                            break;
                        }
                        i17++;
                    }
                }
                if (i16 == size3) {
                    break;
                }
                i16++;
            }
        }
        bVarM60221b2.m60221b("infantsInSeats", Intrinsics.m123810e(packageSearchParamsConvertPackagesSearchParams.getInfantsInSeats(), Boolean.TRUE) ? "1" : "0");
        bVarM60221b2.m60221b(CarSearchUrlQueryParams.PARAM_MICID, "App.Package.WebView");
        if (Intrinsics.m123810e(packageSearchParamsConvertPackagesSearchParams.getDriverCheckboxEnabled(), Boolean.FALSE)) {
            bVarM60221b2.m60221b("driverAge", String.valueOf(packageSearchParamsConvertPackagesSearchParams.getDriverAge()));
        }
        return bVarM60221b2.m60222c().m60199I().toString();
    }

    @NotNull
    public final HotelSearchParams createHotelSearchParams(@NotNull LodgingSRPParams lodgingSRPParams, SuggestionV4.Bounds mapBounds, SuggestionV4.LatLng mapCenter) {
        Intrinsics.checkNotNullParameter(lodgingSRPParams, "lodgingSRPParams");
        int iH1 = CollectionsKt.m123334h1(lodgingSRPParams.getMultiRoomAdults().values());
        List<Integer> listM123538A = C41064g.m123538A(lodgingSRPParams.getMultiRoomChildren().values());
        HotelSearchParams.Builder builderMultiRoomChildren = new HotelSearchParams.Builder(Integer.MAX_VALUE, Integer.MAX_VALUE).destination(getDestination(lodgingSRPParams, mapBounds, mapCenter)).multiRoomAdults(lodgingSRPParams.getMultiRoomAdults()).multiRoomChildren(lodgingSRPParams.getMultiRoomChildren());
        if (Intrinsics.m123810e(lodgingSRPParams.isPetsChecked(), Boolean.TRUE)) {
            builderMultiRoomChildren.selection(BaseHotelFilterOptions.Selections.HOUSE_RULES_GROUP_PETS_ALLOWED.getItem()).amenitiesDeeplink(C41081x.m123630f("PETS"));
        }
        FlexibleDates flexibleDates = lodgingSRPParams.getFlexibleDates();
        if (flexibleDates != null) {
            builderMultiRoomChildren.flexibilityData(new HotelFlexibleSearchData(flexibleDates.getSelectedFlexibleValue(), flexibleDates.getMustIncludeWeekend(), flexibleDates.getSearchRanges()));
        }
        FilterValue filterValue = lodgingSRPParams.getFilterValue();
        if (filterValue != null) {
            if (filterValue.getLegacyId().length() <= 0 || filterValue.getLegacyValue().length() <= 0) {
                List<String> refinementGroupSet = filterValue.getRefinementGroupSet();
                ArrayList arrayList = new ArrayList();
                for (Object obj : refinementGroupSet) {
                    if (!Intrinsics.m123810e((String) obj, FilterCategoryValue.POPULAR_FILTER.getId())) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    builderMultiRoomChildren.selection(new SelectedValueInput((String) it.next(), filterValue.getExternalId()));
                }
            } else {
                builderMultiRoomChildren.selection(new SelectedValueInput(filterValue.getLegacyId(), filterValue.getLegacyValue()));
            }
        }
        java.time.LocalDate checkIn = lodgingSRPParams.getCheckIn();
        BaseSearchParams.Builder builderStartDate = builderMultiRoomChildren.startDate(checkIn != null ? new LocalDate(checkIn.getYear(), checkIn.getMonthValue(), checkIn.getDayOfMonth()) : null);
        java.time.LocalDate checkOut = lodgingSRPParams.getCheckOut();
        builderStartDate.endDate(checkOut != null ? new LocalDate(checkOut.getYear(), checkOut.getMonthValue(), checkOut.getDayOfMonth()) : null).adults(iH1).children(listM123538A);
        return builderMultiRoomChildren.build();
    }

    public final LxSearchParams getActivitySearchParams() {
        return this.activitySearchParams;
    }

    public final CarSearchParams getCarSearchParams() {
        return this.carSearchParams;
    }

    @NotNull
    public final SuggestionV4 getDestination(@NotNull LodgingSRPParams lodgingSRPParams, SuggestionV4.Bounds mapBounds, SuggestionV4.LatLng mapCenter) {
        String cityId;
        String cityId2;
        String hotelId;
        GooglePrediction googlePrediction;
        Boolean boolIsMinorAirport;
        EssId essId;
        EssId essId2;
        RegionNames regionNames;
        RegionNames regionNames2;
        RegionNames regionNames3;
        RegionNames regionNames4;
        RegionNames regionNames5;
        RegionNames regionNames6;
        Intrinsics.checkNotNullParameter(lodgingSRPParams, "lodgingSRPParams");
        SuggestionV4 suggestionV4 = new SuggestionV4();
        com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4 destination = lodgingSRPParams.getDestination();
        if (destination == null || (cityId = destination.getGaiaId()) == null) {
            com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4 destination2 = lodgingSRPParams.getDestination();
            cityId = destination2 != null ? destination2.getCityId() : null;
        }
        suggestionV4.gaiaId = cityId;
        com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4 destination3 = lodgingSRPParams.getDestination();
        suggestionV4.type = destination3 != null ? destination3.getType() : null;
        SuggestionV4.RegionNames regionNames7 = new SuggestionV4.RegionNames();
        com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4 destination4 = lodgingSRPParams.getDestination();
        regionNames7.fullName = (destination4 == null || (regionNames6 = destination4.getRegionNames()) == null) ? null : regionNames6.getFullName();
        com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4 destination5 = lodgingSRPParams.getDestination();
        regionNames7.displayName = (destination5 == null || (regionNames5 = destination5.getRegionNames()) == null) ? null : regionNames5.getDisplayName();
        com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4 destination6 = lodgingSRPParams.getDestination();
        regionNames7.shortName = (destination6 == null || (regionNames4 = destination6.getRegionNames()) == null) ? null : regionNames4.getShortName();
        com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4 destination7 = lodgingSRPParams.getDestination();
        regionNames7.lastSearchName = (destination7 == null || (regionNames3 = destination7.getRegionNames()) == null) ? null : regionNames3.getLastSearchName();
        com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4 destination8 = lodgingSRPParams.getDestination();
        regionNames7.primaryDisplayName = (destination8 == null || (regionNames2 = destination8.getRegionNames()) == null) ? null : regionNames2.getPrimaryDisplayName();
        com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4 destination9 = lodgingSRPParams.getDestination();
        regionNames7.secondaryDisplayName = (destination9 == null || (regionNames = destination9.getRegionNames()) == null) ? null : regionNames.getSecondaryDisplayName();
        suggestionV4.regionNames = regionNames7;
        SuggestionV4.EssId essId3 = new SuggestionV4.EssId();
        com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4 destination10 = lodgingSRPParams.getDestination();
        essId3.sourceName = (destination10 == null || (essId2 = destination10.getEssId()) == null) ? null : essId2.getSourceName();
        com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4 destination11 = lodgingSRPParams.getDestination();
        SuggestionV4.EssId.sourceId = (destination11 == null || (essId = destination11.getEssId()) == null) ? null : essId.getSourceId();
        suggestionV4.essId = essId3;
        suggestionV4.coordinates = resolveCoordinates(mapCenter, lodgingSRPParams);
        suggestionV4.bounds = mapBounds;
        com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4 destination12 = lodgingSRPParams.getDestination();
        suggestionV4.isMinorAirport = (destination12 == null || (boolIsMinorAirport = destination12.isMinorAirport()) == null) ? false : boolIsMinorAirport.booleanValue();
        com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4 destination13 = lodgingSRPParams.getDestination();
        suggestionV4.googlePrediction = (destination13 == null || (googlePrediction = destination13.getGooglePrediction()) == null) ? null : new com.expedia.bookings.data.GooglePrediction(googlePrediction.getDescription(), googlePrediction.getDistanceMeters(), googlePrediction.getId(), googlePrediction.getPlaceId(), googlePrediction.m195815e());
        com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4 destination14 = lodgingSRPParams.getDestination();
        if (destination14 != null && (hotelId = destination14.getHotelId()) != null) {
            suggestionV4.hotelId = hotelId;
            if (isVrbo()) {
                suggestionV4.gaiaId = null;
            }
        }
        com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4 destination15 = lodgingSRPParams.getDestination();
        if (destination15 != null && (cityId2 = destination15.getCityId()) != null) {
            suggestionV4.cityId = cityId2;
        }
        return suggestionV4;
    }

    public final boolean getFlightSoftPackagesSearch() {
        return this.flightSoftPackagesSearch;
    }

    public final boolean getHomeWarmState() {
        return this.homeWarmState;
    }

    public final boolean getLodgingSearchEntryFromRecentSearches() {
        return this.lodgingSearchEntryFromRecentSearches;
    }

    @NotNull
    public final EnumC30575c getLodgingSearchFormCalledFrom() {
        return this.lodgingSearchFormCalledFrom;
    }

    public final boolean getLodgingSoftPackagesSearch() {
        return this.lodgingSoftPackagesSearch;
    }

    @NotNull
    public final InterfaceC5625s0<Boolean> getPhoneLaunchFragmentOnPausedSignal() {
        return this._phoneLaunchFragmentOnPausedSignal;
    }

    public final int getStatusBarHeight(Context context) {
        if (context != null) {
            return C10637Ui.getStatusBarHeight(context);
        }
        return 0;
    }

    @NotNull
    public final String getToolbarTitleLodgingFocusedSearchEntry(@NotNull GlobalNavLobProvider lobsProvider, @NotNull AppGlobalNavItemFactory navItemFactory) {
        Object next;
        String strM67307e;
        Intrinsics.checkNotNullParameter(lobsProvider, "lobsProvider");
        Intrinsics.checkNotNullParameter(navItemFactory, "navItemFactory");
        if (!isFocusedSearchEntryEnabled()) {
            return "";
        }
        Iterator<T> it = lobsProvider.lobs().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((LineOfBusiness) next) == LineOfBusiness.HOTELS) {
                break;
            }
        }
        LineOfBusiness lineOfBusiness = (LineOfBusiness) next;
        return (lineOfBusiness == null || (strM67307e = navItemFactory.productSelector(lineOfBusiness).getLabel()) == null) ? "Stays" : strM67307e;
    }

    public final boolean isExpedia() {
        return Intrinsics.m123810e(this.buildConfigProvider.getFlavor(), "expedia");
    }

    public final boolean isFlexDateWithOneMonthDurationEnabled() {
        return isVrbo() || isHomeAway();
    }

    public final boolean isFocusedSearchEntryEnabled() {
        return isHcom() || isVrbo() || isHomeAway();
    }

    public final boolean isHcom() {
        return Intrinsics.m123810e(this.buildConfigProvider.getFlavor(), "hcom");
    }

    public final boolean isHomeAway() {
        return Intrinsics.m123810e(this.buildConfigProvider.getFlavor(), Constants.HOMEAWAY_FLAVOR);
    }

    public final boolean isPreSearchEnabled() {
        return this.tnLEvaluator.isVariant(isVrbo() ? TnLMVTValue.SHARED_UI_LODGING_SEARCH_FORM_PRESEARCH_VRBO : TnLMVTValue.SHARED_UI_LODGING_SEARCH_FORM_PRESEARCH, true);
    }

    public final boolean isRecentSearchOnLobSelectorEnabled() {
        return C41063f.m123530q("expedia", Constants.CHEAPTICKETS_FLAVOR, Constants.EBOOKERS_FLAVOR, Constants.MRJET_FLAVOR, Constants.ORBITZ_FLAVOR, "travelocity", Constants.WOTIF_FLAVOR).contains(this.buildConfigProvider.getFlavor());
    }

    public final boolean isRecentSearchesWithNightsEnabled() {
        return (isRecentSearchOnLobSelectorEnabled() || isHcom()) ? false : true;
    }

    public final boolean isSearchLocationPackagesBFFEnabled() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.SEARCH_LOCATION_BFF_PACKAGES, true);
    }

    public final boolean isSortOrderDisclaimerAccessibilityEnabled() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.SORT_ORDER_DISCLAIMER_ACCESSIBILITY_IMPROVEMENT, true);
    }

    public final boolean isVrbo() {
        return Intrinsics.m123810e(this.buildConfigProvider.getFlavor(), "vrbo");
    }

    public final PropertySearchCriteriaInput mapToSearchCriteriaInput(@NotNull LodgingSRPParams lodgingSRPParams) {
        Intrinsics.checkNotNullParameter(lodgingSRPParams, "lodgingSRPParams");
        try {
            return SearchFormParamsManagerKt.toPropertyCriteriaInput(createHotelSearchParams$default(this, lodgingSRPParams, null, null, 6, null));
        } catch (IllegalArgumentException e14) {
            String simpleName = SearchFormHelper.class.getSimpleName();
            String localizedMessage = e14.getLocalizedMessage();
            if (localizedMessage == null) {
                localizedMessage = "Exception: " + e14;
            }
            Log.m40556e(simpleName, localizedMessage);
            return null;
        }
    }

    public final void phoneLaunchFragmentOnPaused(boolean value) {
        this._phoneLaunchFragmentOnPausedSignal.setValue(Boolean.valueOf(value));
    }

    public final void setActivitySearchParams(LxSearchParams lxSearchParams) {
        this.activitySearchParams = lxSearchParams;
    }

    public final int setBackgroundColorForFocusedSearchEntry(boolean isSystemDarkTheme) {
        return isSystemDarkTheme ? C18515R.color.dark_1__surface_container_variant : C18515R.color.brand__1;
    }

    public final void setCarSearchParams(CarSearchParams carSearchParams) {
        this.carSearchParams = carSearchParams;
    }

    public final void setFlightSoftPackagesSearch(boolean z14) {
        this.flightSoftPackagesSearch = z14;
    }

    public final void setHomeWarmState(boolean z14) {
        this.homeWarmState = z14;
    }

    public final void setLodgingSearchEntryFromRecentSearches(boolean z14) {
        this.lodgingSearchEntryFromRecentSearches = z14;
    }

    public final void setLodgingSearchFormCalledFrom(@NotNull EnumC30575c enumC30575c) {
        Intrinsics.checkNotNullParameter(enumC30575c, "<set-?>");
        this.lodgingSearchFormCalledFrom = enumC30575c;
    }

    public final void setLodgingSoftPackagesSearch(boolean z14) {
        this.lodgingSoftPackagesSearch = z14;
    }

    /* renamed from: setSearchEntrySearchFromContainerColor-XeAY9LY, reason: not valid java name */
    public final long m280064setSearchEntrySearchFromContainerColorXeAY9LY(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        long jM47433am;
        interfaceC3048a.mo12271u(905938579);
        if (C3049b.m12463J()) {
            C3049b.m12472S(905938579, i14, -1, "com.expedia.search.utils.SearchFormHelper.setSearchEntrySearchFromContainerColor (SearchFormHelper.kt:506)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(1390074976);
            jM47433am = C18516a.f60310a.m47657j5(interfaceC3048a, C18516a.f60311b);
        } else {
            interfaceC3048a.mo12271u(1390075904);
            jM47433am = C18516a.f60310a.m47433am(interfaceC3048a, C18516a.f60311b);
        }
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47433am;
    }

    public final boolean shouldUseAutoCompletion() {
        return isRecentSearchOnLobSelectorEnabled() || isHcom();
    }

    public final void trySetStatusBarColorForFocusedSearchEntry(Activity activity, boolean isBrandColor, boolean isSystemDarkTheme) {
        if (!isFocusedSearchEntryEnabled() || activity == null) {
            return;
        }
        activity.getWindow().setStatusBarColor(activity.getColor(isBrandColor ? setBackgroundColorForFocusedSearchEntry(isSystemDarkTheme) : C9671R.color.statusBarBackground));
        if (Build.VERSION.SDK_INT < 30) {
            activity.getWindow().getDecorView().setSystemUiVisibility((isBrandColor || isSystemDarkTheme) ? activity.getWindow().getDecorView().getSystemUiVisibility() & (-8193) : activity.getWindow().getDecorView().getSystemUiVisibility() | Segment.SIZE);
            return;
        }
        WindowInsetsController insetsController = activity.getWindow().getInsetsController();
        if (insetsController != null) {
            insetsController.setSystemBarsAppearance((isBrandColor || isSystemDarkTheme) ? 0 : 8, 8);
        }
    }
}
