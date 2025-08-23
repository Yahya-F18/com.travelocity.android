package com.expedia.hotels.searchresults;

import android.content.Context;
import androidx.view.AbstractC4088e0;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import cd2.CardLinkData;
import cd2.LodgingCardData;
import com.expedia.analytics.legacy.LegacyUISPrimeProvider;
import com.expedia.analytics.tracking.stepIndicator.StepIndicatorTracking;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.datepicker.CalendarTracking;
import com.expedia.android.design.component.datepicker.CustomDateTitleProvider;
import com.expedia.android.design.component.datepicker.UDSDatePicker;
import com.expedia.android.maps.api.Bounds;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.calendar.CalendarRules;
import com.expedia.bookings.androidcommon.calendar.UDSDatePickerFactory;
import com.expedia.bookings.androidcommon.commerce.action.ResultsTemplateActions;
import com.expedia.bookings.androidcommon.commerce.action.analytics.Analytics;
import com.expedia.bookings.androidcommon.commerce.uimodels.cells.stepindicator.ResultTemplateStepIndicatorItemData;
import com.expedia.bookings.androidcommon.commerce.uimodels.cells.stepindicator.ResultTemplateStepIndicatorViewModel;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.navigation.HotelLauncher;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import com.expedia.bookings.androidcommon.socialshare.NewGrowthViewModel;
import com.expedia.bookings.androidcommon.socialshare.data.ShareData;
import com.expedia.bookings.androidcommon.sponsoredcontent.MeSoRumUtilsKt;
import com.expedia.bookings.androidcommon.sponsoredcontent.MesoEventCollectorDataSource;
import com.expedia.bookings.androidcommon.sponsoredcontent.PrivacyTrackingAllowedProvider;
import com.expedia.bookings.androidcommon.stepIndicator.StepIndicatorResponseAdapter;
import com.expedia.bookings.androidcommon.trips.TripsNavUtils;
import com.expedia.bookings.androidcommon.trips.TripsViewDataHandler;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.DeviceTypeProvider;
import com.expedia.bookings.androidcommon.utils.Event;
import com.expedia.bookings.androidcommon.utils.HotelSettingsProvider;
import com.expedia.bookings.androidcommon.utils.MapSettings;
import com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource;
import com.expedia.bookings.androidcommon.utils.fetchresource.FetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.apollographql.PropertySearchQuery;
import com.expedia.bookings.data.ApiError;
import com.expedia.bookings.data.BaseHotelFilterOptions;
import com.expedia.bookings.data.BaseSearchParams;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.hotels.HotelFilterOptions;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.data.hotels.HotelSearchResponse;
import com.expedia.bookings.data.hotels.MarketingChannelTypeCode;
import com.expedia.bookings.data.hotels.RoomParamsData;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.bookings.data.packages.PackagesErrorAction;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.deeplink.DeeplinkSourceInfo;
import com.expedia.bookings.deeplink.DeeplinkSourceInfoKt;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.extensions.HotelGraphQLSearchExtensionsKt;
import com.expedia.bookings.extensions.HotelSearchParamsGraphQLExtensionsKt;
import com.expedia.bookings.extensions.LocalDateGraphQLExtensionKt;
import com.expedia.bookings.extensions.ObservableExtensionsKt;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.data.utils.LocaleProvider;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.scheduler.BexDispatcher;
import com.expedia.bookings.scheduler.BexDispatchers;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.stepIndicator.StepIndicatorRepository;
import com.expedia.bookings.survey.QualtricsProperty;
import com.expedia.bookings.survey.QualtricsSurvey;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.NetworkError;
import com.expedia.bookings.utils.RxKt;
import com.expedia.bookings.utils.StrUtils;
import com.expedia.bookings.utils.StringExtKt;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatUtils;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.Navigation;
import com.expedia.cars.utils.ShoppingSearchCriteria;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.changedates.HotelStayDates;
import com.expedia.hotels.constants.HotelBatchingConstantsKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.dagger.HotelScope;
import com.expedia.hotels.deeplink.HotelExtras;
import com.expedia.hotels.search.thematicsearch.IHotelThematicSearchCriteriaHandler;
import com.expedia.hotels.searchresults.helpers.EGMapBoundsMapper;
import com.expedia.hotels.searchresults.helpers.HSRShareHelper;
import com.expedia.hotels.searchresults.helpers.HotelResultsFunctionalityBehaviour;
import com.expedia.hotels.searchresults.helpers.SearchTrackingHelper;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationState;
import com.expedia.hotels.searchresults.performance.LodgingSRPKeyComponents;
import com.expedia.hotels.searchresults.performance.PackagesSRPKeyComponents;
import com.expedia.hotels.tracking.HotelErrorTracking;
import com.expedia.hotels.tracking.HotelTracking;
import com.expedia.hotels.utils.HotelEventsUtil;
import com.expedia.hotels.utils.HotelSearchManager;
import com.expedia.hotels.utils.IHotelFavoritesCache;
import com.expedia.hotels.utils.SearchByHotelNameData;
import com.expedia.mobile.egtnl.bucket.EvaluationData;
import com.expedia.performance.tracker.model.ScreenId;
import com.expedia.search.utils.SearchFormHelper;
import com.expedia.search.utils.SearchFormLogHelper;
import com.expedia.search.utils.SearchFormParamsManager;
import com.expedia.search.utils.SearchFormParamsManagerKt;
import com.expedia.util.Optional;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.p063eg.shareduicomponents.searchtools.forms.lodging.p066v2.state.LodgingPlaybackMode;
import dc2.LodgingToolbarData;
import du3.C23268a;
import e30.AndroidMultiItemStepIndicatorQuery;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kb2.TripsViewData;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.OneKeyLoyaltyBannerInput;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41399e;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import l10.ShoppingSearchCriteriaFragment;
import ma.AbstractC46506w0;
import ma.C46469e;
import md0.BooleanValueInput;
import md0.CoordinatesInput;
import md0.DateInput;
import md0.DateRangeInput;
import md0.DestinationInput;
import md0.FlexibleSearchCriteriaInput;
import md0.MultiItemContextInput;
import md0.NumberValueInput;
import md0.PaginationInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.PropertyDateRangeInput;
import md0.PropertySearchCriteriaInput;
import md0.RangeValueInput;
import md0.RoomInput;
import md0.SearchContextInput;
import md0.SelectedValueInput;
import md0.ShoppingContextInput;
import md0.ShoppingSearchCriteriaInput;
import md0.ak2;
import md0.dl3;
import md0.xx1;
import md0.xz3;
import md0.zl2;
import mr1.C53097f;
import n43.InterfaceC53684c;
import nd3.EnumC54971t;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.joda.time.LocalDate;
import p325iv.PropertySearchQuery;
import p397l3.C42822e;
import p43.InterfaceViewOnClickListenerC59475d;
import p43.StepIndicatorData;
import p813zj.ShoppingSortAndFilters;
import p813zj.UiFloatingActionButton;
import s30.TripsChangeSaveItemState;
import s30.TripsView;
import td2.C72193c;
import td2.LodgingPropertiesInputState;
import tj0.EnumC72665t;
import tj0.EnumC72667v;
import tj0.Error;
import tj0.InterfaceC72640c0;
import tj0.InterfaceC72669x;
import tj0.SingleAction;
import tj0.ViewInit;
import tj0.ViewUnload;
import tj0.ViewUsable;
import tv2.C74245j0;
import tz2.InterfaceC74584p;
import uz2.EGError;
import vt3.C78332b;
import vz2.AbstractC78634e;
import ws3.C80845m;
import xs3.InterfaceC83962c;
import xv3.C84107p0;
import yl2.C85702b;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88527q;

/* compiled from: HotelResultsViewModel.kt */
@HotelScope
@Metadata(m122959d1 = {"\u0000\u0082\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010#\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b_\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 ù\u00042\u00020\u0001:\u0002ù\u0004B\u009b\u0003\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012$\b\u0001\u0010-\u001a\u001e\u0012\u0004\u0012\u00020)\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020+\u0012\u0006\u0012\u0004\u0018\u00010,\u0018\u00010*0(\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.\u0012\u0006\u00101\u001a\u000200\u0012\u0006\u00103\u001a\u000202\u0012\u0006\u00105\u001a\u000204\u0012\u0006\u00107\u001a\u000206\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u000108\u0012\u0006\u0010;\u001a\u00020:\u0012\u0006\u0010=\u001a\u00020<\u0012\u0006\u0010?\u001a\u00020>\u0012\u0006\u0010A\u001a\u00020@\u0012\u0006\u0010C\u001a\u00020B\u0012\u0006\u0010E\u001a\u00020D\u0012\u0006\u0010G\u001a\u00020F\u0012\u0006\u0010I\u001a\u00020H\u0012\u0006\u0010K\u001a\u00020J\u0012\u0006\u0010M\u001a\u00020L\u0012\u0006\u0010O\u001a\u00020N\u0012\u0006\u0010Q\u001a\u00020P\u0012\u0006\u0010S\u001a\u00020R\u0012\u0006\u0010U\u001a\u00020T\u0012\u0006\u0010W\u001a\u00020V\u0012\u0006\u0010Y\u001a\u00020X\u0012\u0006\u0010[\u001a\u00020Z\u0012\u0006\u0010]\u001a\u00020\\\u0012\b\b\u0001\u0010_\u001a\u00020^¢\u0006\u0004\b`\u0010aJ\u0015\u0010d\u001a\b\u0012\u0004\u0012\u00020c0bH\u0002¢\u0006\u0004\bd\u0010eJ\u000f\u0010g\u001a\u00020fH\u0002¢\u0006\u0004\bg\u0010hJ\u0019\u0010l\u001a\u00020k2\b\u0010j\u001a\u0004\u0018\u00010iH\u0002¢\u0006\u0004\bl\u0010mJ!\u0010q\u001a\u00020p2\b\u0010n\u001a\u0004\u0018\u00010i2\u0006\u0010o\u001a\u00020iH\u0002¢\u0006\u0004\bq\u0010rJ\u0019\u0010s\u001a\u00020p2\b\u0010j\u001a\u0004\u0018\u00010iH\u0002¢\u0006\u0004\bs\u0010tJ\u000f\u0010u\u001a\u00020pH\u0002¢\u0006\u0004\bu\u0010vJ\u000f\u0010w\u001a\u00020kH\u0002¢\u0006\u0004\bw\u0010xJ\u000f\u0010z\u001a\u00020yH\u0002¢\u0006\u0004\bz\u0010{J!\u0010}\u001a\u00020y2\b\u0010j\u001a\u0004\u0018\u00010i2\u0006\u0010|\u001a\u00020pH\u0002¢\u0006\u0004\b}\u0010~J/\u0010\u0081\u0001\u001a\u00020k2\u0006\u0010j\u001a\u00020i2\b\b\u0002\u0010\u007f\u001a\u00020p2\t\b\u0002\u0010\u0080\u0001\u001a\u00020pH\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u0011\u0010\u0083\u0001\u001a\u00020kH\u0002¢\u0006\u0005\b\u0083\u0001\u0010xJ\u0011\u0010\u0084\u0001\u001a\u00020kH\u0002¢\u0006\u0005\b\u0084\u0001\u0010xJ\u0014\u0010\u0085\u0001\u001a\u0004\u0018\u00010pH\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J&\u0010\u008a\u0001\u001a\u00020k2\b\u0010\u0088\u0001\u001a\u00030\u0087\u00012\b\u0010\u0089\u0001\u001a\u00030\u0087\u0001H\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\"\u0010\u008c\u0001\u001a\u00020k2\u0006\u0010j\u001a\u00020i2\u0006\u0010\u007f\u001a\u00020pH\u0002¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J#\u0010\u008f\u0001\u001a\u00020k2\u0007\u0010\u008e\u0001\u001a\u00020p2\u0006\u0010j\u001a\u00020iH\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u0019\u0010\u008e\u0001\u001a\u00020p2\u0006\u0010j\u001a\u00020iH\u0002¢\u0006\u0005\b\u008e\u0001\u0010tJ\u0011\u0010\u0091\u0001\u001a\u00020kH\u0002¢\u0006\u0005\b\u0091\u0001\u0010xJ\u001f\u0010\u0095\u0001\u001a\u00030\u0094\u00012\n\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0092\u0001H\u0002¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J-\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u0099\u00012\b\u0010\u0098\u0001\u001a\u00030\u0097\u00012\f\b\u0002\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0099\u0001H\u0002¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J*\u0010\u009f\u0001\u001a\f\u0012\u0005\u0012\u00030\u009e\u0001\u0018\u00010\u009d\u0001*\f\u0012\u0005\u0012\u00030\u009e\u0001\u0018\u00010\u009d\u0001H\u0002¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u0011\u0010¡\u0001\u001a\u00020kH\u0002¢\u0006\u0005\b¡\u0001\u0010xJ\u001d\u0010£\u0001\u001a\u00030\u0097\u00012\b\u0010¢\u0001\u001a\u00030\u0097\u0001H\u0002¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u0011\u0010¥\u0001\u001a\u00020kH\u0002¢\u0006\u0005\b¥\u0001\u0010xJ/\u0010¦\u0001\u001a\u0005\u0018\u00010\u0099\u00012\n\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0097\u00012\f\b\u0002\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0099\u0001H\u0002¢\u0006\u0006\b¦\u0001\u0010\u009c\u0001J#\u0010¨\u0001\u001a\u00020k2\u0007\u0010§\u0001\u001a\u00020+2\u0006\u0010j\u001a\u00020iH\u0002¢\u0006\u0006\b¨\u0001\u0010©\u0001J1\u0010\u00ad\u0001\u001a\u0018\u0012\u0005\u0012\u00030¬\u0001\u0012\f\u0012\n\u0012\u0005\u0012\u00030¬\u00010\u009d\u00010«\u00012\u0007\u0010ª\u0001\u001a\u00020+H\u0002¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J&\u0010±\u0001\u001a\u00020i2\u0007\u0010¯\u0001\u001a\u00020i2\t\u0010°\u0001\u001a\u0004\u0018\u00010iH\u0002¢\u0006\u0006\b±\u0001\u0010²\u0001J%\u0010³\u0001\u001a\f\u0012\u0005\u0012\u00030\u009e\u0001\u0018\u00010\u009d\u00012\u0007\u0010¯\u0001\u001a\u00020iH\u0002¢\u0006\u0006\b³\u0001\u0010´\u0001J+\u0010¶\u0001\u001a\u00020k2\u000f\u0010µ\u0001\u001a\n\u0012\u0005\u0012\u00030\u009e\u00010\u009d\u00012\u0006\u0010j\u001a\u00020iH\u0002¢\u0006\u0006\b¶\u0001\u0010·\u0001J+\u0010¹\u0001\u001a\u00020k2\u0006\u0010j\u001a\u00020i2\u000f\u0010µ\u0001\u001a\n\u0012\u0005\u0012\u00030\u009e\u00010¸\u0001H\u0002¢\u0006\u0006\b¹\u0001\u0010º\u0001J\u001e\u0010»\u0001\u001a\u0005\u0018\u00010\u0097\u00012\u0007\u0010°\u0001\u001a\u00020iH\u0002¢\u0006\u0006\b»\u0001\u0010¼\u0001J\u0017\u0010½\u0001\u001a\u00020p*\u00030\u0097\u0001H\u0002¢\u0006\u0006\b½\u0001\u0010¾\u0001J%\u0010À\u0001\u001a\u00020p2\u0007\u0010¯\u0001\u001a\u00020i2\b\u0010¿\u0001\u001a\u00030\u009e\u0001H\u0002¢\u0006\u0006\bÀ\u0001\u0010Á\u0001J\u001c\u0010Â\u0001\u001a\u00020k2\t\u0010¯\u0001\u001a\u0004\u0018\u00010iH\u0002¢\u0006\u0005\bÂ\u0001\u0010mJ*\u0010Å\u0001\u001a\u00020p2\n\u0010Ä\u0001\u001a\u0005\u0018\u00010Ã\u00012\n\u0010¯\u0001\u001a\u0005\u0018\u00010Ã\u0001H\u0002¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J*\u0010Ç\u0001\u001a\u00020p2\n\u0010Ä\u0001\u001a\u0005\u0018\u00010Ã\u00012\n\u0010¯\u0001\u001a\u0005\u0018\u00010Ã\u0001H\u0002¢\u0006\u0006\bÇ\u0001\u0010Æ\u0001J*\u0010È\u0001\u001a\u00020p2\n\u0010Ä\u0001\u001a\u0005\u0018\u00010Ã\u00012\n\u0010¯\u0001\u001a\u0005\u0018\u00010Ã\u0001H\u0002¢\u0006\u0006\bÈ\u0001\u0010Æ\u0001J\u001e\u0010É\u0001\u001a\u00020p2\n\u0010¯\u0001\u001a\u0005\u0018\u00010Ã\u0001H\u0002¢\u0006\u0006\bÉ\u0001\u0010Ê\u0001J*\u0010Ë\u0001\u001a\u00020p2\n\u0010Ä\u0001\u001a\u0005\u0018\u00010Ã\u00012\n\u0010¯\u0001\u001a\u0005\u0018\u00010Ã\u0001H\u0002¢\u0006\u0006\bË\u0001\u0010Æ\u0001J!\u0010Ï\u0001\u001a\u0005\u0018\u00010Î\u00012\n\u0010Í\u0001\u001a\u0005\u0018\u00010Ì\u0001H\u0002¢\u0006\u0006\bÏ\u0001\u0010Ð\u0001J\u001e\u0010Ò\u0001\u001a\u00020+2\n\u0010Ñ\u0001\u001a\u0005\u0018\u00010Ì\u0001H\u0002¢\u0006\u0006\bÒ\u0001\u0010Ó\u0001J.\u0010Ô\u0001\u001a\u0014\u0012\u0007\u0012\u0005\u0018\u00010¬\u0001\u0012\u0006\u0012\u0004\u0018\u00010+0«\u00012\b\u0010Ñ\u0001\u001a\u00030Ì\u0001H\u0002¢\u0006\u0006\bÔ\u0001\u0010Õ\u0001J\u0017\u0010×\u0001\u001a\u00030Ö\u0001*\u00020iH\u0002¢\u0006\u0006\b×\u0001\u0010Ø\u0001J\u0019\u0010Ù\u0001\u001a\t\u0012\u0004\u0012\u00020+0\u009d\u0001H\u0002¢\u0006\u0006\bÙ\u0001\u0010Ú\u0001J\u0011\u0010Û\u0001\u001a\u00020pH\u0002¢\u0006\u0005\bÛ\u0001\u0010vJ\u0011\u0010Ü\u0001\u001a\u00020pH\u0002¢\u0006\u0005\bÜ\u0001\u0010vJ\u0019\u0010Þ\u0001\u001a\u00020k2\u0007\u0010Ý\u0001\u001a\u00020+¢\u0006\u0006\bÞ\u0001\u0010ß\u0001J#\u0010ã\u0001\u001a\u00020k2\u0007\u0010à\u0001\u001a\u00020+2\b\u0010â\u0001\u001a\u00030á\u0001¢\u0006\u0006\bã\u0001\u0010ä\u0001J'\u0010æ\u0001\u001a\u00020k2\b\u0010å\u0001\u001a\u00030¬\u00012\t\b\u0002\u0010\u0080\u0001\u001a\u00020pH\u0007¢\u0006\u0006\bæ\u0001\u0010ç\u0001J\u001a\u0010ê\u0001\u001a\u00020k2\b\u0010é\u0001\u001a\u00030è\u0001¢\u0006\u0006\bê\u0001\u0010ë\u0001J\u001f\u0010ï\u0001\u001a\u0005\u0018\u00010î\u00012\n\u0010í\u0001\u001a\u0005\u0018\u00010ì\u0001¢\u0006\u0006\bï\u0001\u0010ð\u0001J\u001b\u0010ò\u0001\u001a\r\u0012\b\b\u0001\u0012\u0004\u0018\u00010,0ñ\u0001¢\u0006\u0006\bò\u0001\u0010ó\u0001J\u0011\u0010ô\u0001\u001a\u00020kH\u0016¢\u0006\u0005\bô\u0001\u0010xJ\u001e\u0010ö\u0001\u001a\u00020k2\n\u0010õ\u0001\u001a\u0005\u0018\u00010ì\u0001H\u0016¢\u0006\u0006\bö\u0001\u0010÷\u0001J\u001a\u0010ú\u0001\u001a\u00020k2\b\u0010ù\u0001\u001a\u00030ø\u0001¢\u0006\u0006\bú\u0001\u0010û\u0001J\"\u0010ü\u0001\u001a\u00020k2\u0006\u0010j\u001a\u00020i2\b\b\u0002\u0010\u007f\u001a\u00020p¢\u0006\u0006\bü\u0001\u0010\u008d\u0001J#\u0010ÿ\u0001\u001a\u00030Ã\u00012\u0006\u0010\u007f\u001a\u00020p2\u0006\u0010j\u001a\u00020iH\u0000¢\u0006\u0006\bý\u0001\u0010þ\u0001J\u001a\u0010\u0080\u0002\u001a\u00020k2\b\u0010å\u0001\u001a\u00030¬\u0001¢\u0006\u0006\b\u0080\u0002\u0010\u0081\u0002J\u0018\u0010\u0082\u0002\u001a\u00020k2\u0006\u0010\u007f\u001a\u00020p¢\u0006\u0006\b\u0082\u0002\u0010\u0083\u0002J\u0019\u0010\u0085\u0002\u001a\u00020k2\u0007\u0010\u0084\u0002\u001a\u00020+¢\u0006\u0006\b\u0085\u0002\u0010ß\u0001J2\u0010\u008a\u0002\u001a\u00020k2\u0007\u0010\u0086\u0002\u001a\u00020+2\u0015\u0010\u0087\u0002\u001a\u0010\u0012\u0004\u0012\u00020+\u0012\u0006\u0012\u0004\u0018\u00010,0*H\u0000¢\u0006\u0006\b\u0088\u0002\u0010\u0089\u0002J@\u0010\u0090\u0002\u001a\u00020k2\u0007\u0010\u008b\u0002\u001a\u00020+2\u0015\u0010\u0087\u0002\u001a\u0010\u0012\u0004\u0012\u00020+\u0012\u0006\u0012\u0004\u0018\u00010,0*2\f\b\u0002\u0010\u008d\u0002\u001a\u0005\u0018\u00010\u008c\u0002H\u0000¢\u0006\u0006\b\u008e\u0002\u0010\u008f\u0002J\u001c\u0010\u0094\u0002\u001a\u00020k2\b\u0010\u008d\u0002\u001a\u00030\u0091\u0002H\u0000¢\u0006\u0006\b\u0092\u0002\u0010\u0093\u0002J\u001c\u0010\u0099\u0002\u001a\u00020k2\b\u0010\u0096\u0002\u001a\u00030\u0095\u0002H\u0000¢\u0006\u0006\b\u0097\u0002\u0010\u0098\u0002J%\u0010\u009f\u0002\u001a\u00030\u009e\u00022\b\u0010\u009b\u0002\u001a\u00030\u009a\u00022\b\u0010\u009d\u0002\u001a\u00030\u009c\u0002¢\u0006\u0006\b\u009f\u0002\u0010 \u0002JJ\u0010§\u0002\u001a\u00020k2\u000f\u0010\u0098\u0001\u001a\n\u0012\u0005\u0012\u00030\u0097\u00010¡\u00022\f\b\u0002\u0010£\u0002\u001a\u0005\u0018\u00010¢\u00022\f\b\u0002\u0010¥\u0002\u001a\u0005\u0018\u00010¤\u00022\u000b\b\u0002\u0010¦\u0002\u001a\u0004\u0018\u00010i¢\u0006\u0006\b§\u0002\u0010¨\u0002J!\u0010©\u0002\u001a\u00020k2\u000f\u0010\u0098\u0001\u001a\n\u0012\u0005\u0012\u00030\u0097\u00010¡\u0002¢\u0006\u0006\b©\u0002\u0010ª\u0002J\u001a\u0010¬\u0002\u001a\u00020k2\b\u0010«\u0002\u001a\u00030\u009e\u0001¢\u0006\u0006\b¬\u0002\u0010\u00ad\u0002J\u000f\u0010®\u0002\u001a\u00020k¢\u0006\u0005\b®\u0002\u0010xJ\u000f\u0010¯\u0002\u001a\u00020k¢\u0006\u0005\b¯\u0002\u0010xJ\u001b\u0010±\u0002\u001a\u00020k2\t\u0010°\u0002\u001a\u0004\u0018\u00010+¢\u0006\u0006\b±\u0002\u0010ß\u0001J\u000f\u0010²\u0002\u001a\u00020p¢\u0006\u0005\b²\u0002\u0010vJ\u000f\u0010³\u0002\u001a\u00020k¢\u0006\u0005\b³\u0002\u0010xJ\u000f\u0010´\u0002\u001a\u00020k¢\u0006\u0005\b´\u0002\u0010xJ\u0018\u0010µ\u0002\u001a\u00020k2\u0007\u0010¯\u0001\u001a\u00020i¢\u0006\u0005\bµ\u0002\u0010mJ\u0017\u0010¶\u0002\u001a\u00020k2\u0006\u0010j\u001a\u00020i¢\u0006\u0005\b¶\u0002\u0010mJ\u001c\u0010¹\u0002\u001a\u00020k2\b\u0010·\u0002\u001a\u00030\u0095\u0002H\u0000¢\u0006\u0006\b¸\u0002\u0010\u0098\u0002J)\u0010½\u0002\u001a\u0005\u0018\u00010º\u00022\u0012\u0010j\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020+0*H\u0000¢\u0006\u0006\b»\u0002\u0010¼\u0002J\u001c\u0010¿\u0002\u001a\u00020k2\b\u0010·\u0002\u001a\u00030\u0095\u0002H\u0000¢\u0006\u0006\b¾\u0002\u0010\u0098\u0002J\u001c\u0010Á\u0002\u001a\u00020k2\b\u0010·\u0002\u001a\u00030\u0095\u0002H\u0000¢\u0006\u0006\bÀ\u0002\u0010\u0098\u0002J\u001c\u0010Ã\u0002\u001a\u00020k2\b\u0010·\u0002\u001a\u00030\u0095\u0002H\u0000¢\u0006\u0006\bÂ\u0002\u0010\u0098\u0002J\u000f\u0010Ä\u0002\u001a\u00020p¢\u0006\u0005\bÄ\u0002\u0010vJ\u001c\u0010Æ\u0002\u001a\u00020p2\n\u0010Å\u0002\u001a\u0005\u0018\u00010Ã\u0001¢\u0006\u0006\bÆ\u0002\u0010Ê\u0001J\u000f\u0010Ç\u0002\u001a\u00020p¢\u0006\u0005\bÇ\u0002\u0010vJ\u0011\u0010É\u0002\u001a\u00030È\u0002¢\u0006\u0006\bÉ\u0002\u0010Ê\u0002J(\u0010Ë\u0002\u001a\u00030¬\u00012\n\b\u0002\u0010å\u0001\u001a\u00030¬\u00012\t\b\u0002\u0010\u0080\u0001\u001a\u00020p¢\u0006\u0006\bË\u0002\u0010Ì\u0002J\u0011\u0010Î\u0002\u001a\u00030Í\u0002¢\u0006\u0006\bÎ\u0002\u0010Ï\u0002J\u001c\u0010Ð\u0002\u001a\u00020k2\n\u0010Ñ\u0001\u001a\u0005\u0018\u00010Ì\u0001¢\u0006\u0006\bÐ\u0002\u0010Ñ\u0002J\u000f\u0010Ò\u0002\u001a\u00020p¢\u0006\u0005\bÒ\u0002\u0010vJ\u000f\u0010Ó\u0002\u001a\u00020k¢\u0006\u0005\bÓ\u0002\u0010xJ#\u0010Ö\u0002\u001a\u00020p2\u0011\u0010Õ\u0002\u001a\f\u0012\u0005\u0012\u00030Ô\u0002\u0018\u00010\u009d\u0001¢\u0006\u0006\bÖ\u0002\u0010×\u0002J\u0013\u0010Ù\u0002\u001a\u0005\u0018\u00010Ø\u0002¢\u0006\u0006\bÙ\u0002\u0010Ú\u0002J\u0011\u0010Ü\u0002\u001a\u00020kH\u0000¢\u0006\u0005\bÛ\u0002\u0010xJ\u0011\u0010Þ\u0002\u001a\u00020kH\u0000¢\u0006\u0005\bÝ\u0002\u0010xJ\u0013\u0010â\u0002\u001a\u00030ß\u0002H\u0000¢\u0006\u0006\bà\u0002\u0010á\u0002J\u001c\u0010ç\u0002\u001a\u00020k2\b\u0010ä\u0002\u001a\u00030ã\u0002H\u0000¢\u0006\u0006\bå\u0002\u0010æ\u0002J\u001b\u0010é\u0002\u001a\u00020k2\u0007\u0010è\u0002\u001a\u00020pH\u0016¢\u0006\u0006\bé\u0002\u0010\u0083\u0002J\u0011\u0010ê\u0002\u001a\u00020kH\u0016¢\u0006\u0005\bê\u0002\u0010xJ\u001c\u0010ë\u0002\u001a\u00020k2\b\u0010\u009d\u0002\u001a\u00030\u009c\u0002H\u0016¢\u0006\u0006\bë\u0002\u0010ì\u0002J\u001c\u0010í\u0002\u001a\u00020k2\b\u0010\u009d\u0002\u001a\u00030\u009c\u0002H\u0016¢\u0006\u0006\bí\u0002\u0010ì\u0002J\u000f\u0010î\u0002\u001a\u00020p¢\u0006\u0005\bî\u0002\u0010vJ\u0019\u0010ð\u0002\u001a\u00020k2\u0007\u0010ï\u0002\u001a\u00020p¢\u0006\u0006\bð\u0002\u0010\u0083\u0002J\u000f\u0010ñ\u0002\u001a\u00020p¢\u0006\u0005\bñ\u0002\u0010vJ\u001b\u0010õ\u0002\u001a\u00030ô\u00022\b\u0010ó\u0002\u001a\u00030ò\u0002¢\u0006\u0006\bõ\u0002\u0010ö\u0002J\u000f\u0010÷\u0002\u001a\u00020k¢\u0006\u0005\b÷\u0002\u0010xJ\u000f\u0010ø\u0002\u001a\u00020p¢\u0006\u0005\bø\u0002\u0010vJ\u000f\u0010ù\u0002\u001a\u00020p¢\u0006\u0005\bù\u0002\u0010vJ\u0011\u0010û\u0002\u001a\u00020pH\u0000¢\u0006\u0005\bú\u0002\u0010vJ\u0011\u0010ý\u0002\u001a\u00020pH\u0000¢\u0006\u0005\bü\u0002\u0010vR\u001a\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\u000f\n\u0005\b\u0005\u0010þ\u0002\u001a\u0006\bÿ\u0002\u0010\u0080\u0003R\u001a\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\u000f\n\u0005\b\u0007\u0010\u0081\u0003\u001a\u0006\b\u0082\u0003\u0010\u0083\u0003R\u001a\u0010\t\u001a\u00020\b8\u0006¢\u0006\u000f\n\u0005\b\t\u0010\u0084\u0003\u001a\u0006\b\u0085\u0003\u0010\u0086\u0003R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010\u0087\u0003R\u001a\u0010\r\u001a\u00020\f8\u0006¢\u0006\u000f\n\u0005\b\r\u0010\u0088\u0003\u001a\u0006\b\u0089\u0003\u0010\u008a\u0003R\u001a\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\u000f\n\u0005\b\u000f\u0010\u008b\u0003\u001a\u0006\b\u008c\u0003\u0010\u008d\u0003R\u0015\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010\u008e\u0003R\u0015\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010\u008f\u0003R\u0015\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0015\u0010\u0090\u0003R\u001a\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\u000f\n\u0005\b\u0019\u0010\u0091\u0003\u001a\u0006\b\u0092\u0003\u0010\u0093\u0003R\u001a\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\u000f\n\u0005\b\u001b\u0010\u0094\u0003\u001a\u0006\b\u0095\u0003\u0010\u0096\u0003R\u001a\u0010\u001f\u001a\u00020\u001e8\u0006¢\u0006\u000f\n\u0005\b\u001f\u0010\u0097\u0003\u001a\u0006\b\u0098\u0003\u0010\u0099\u0003R\u001a\u0010!\u001a\u00020 8\u0006¢\u0006\u000f\n\u0005\b!\u0010\u009a\u0003\u001a\u0006\b\u009b\u0003\u0010\u009c\u0003R\u001a\u0010#\u001a\u00020\"8\u0006¢\u0006\u000f\n\u0005\b#\u0010\u009d\u0003\u001a\u0006\b\u009e\u0003\u0010\u009f\u0003R\u001a\u0010%\u001a\u00020$8\u0006¢\u0006\u000f\n\u0005\b%\u0010 \u0003\u001a\u0006\b¡\u0003\u0010¢\u0003R\u001a\u0010'\u001a\u00020&8\u0006¢\u0006\u000f\n\u0005\b'\u0010£\u0003\u001a\u0006\b¤\u0003\u0010¥\u0003R1\u0010-\u001a\u001e\u0012\u0004\u0012\u00020)\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020+\u0012\u0006\u0012\u0004\u0018\u00010,\u0018\u00010*0(8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b-\u0010¦\u0003R\u0017\u0010/\u001a\u0004\u0018\u00010.8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b/\u0010§\u0003R\u001a\u00101\u001a\u0002008\u0006¢\u0006\u000f\n\u0005\b1\u0010¨\u0003\u001a\u0006\b©\u0003\u0010ª\u0003R\u0015\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b3\u0010«\u0003R\u001a\u00105\u001a\u0002048\u0006¢\u0006\u000f\n\u0005\b5\u0010¬\u0003\u001a\u0006\b\u00ad\u0003\u0010®\u0003R\u0015\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b7\u0010¯\u0003R\u0017\u00109\u001a\u0004\u0018\u0001088\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b9\u0010°\u0003R\u001a\u0010;\u001a\u00020:8\u0006¢\u0006\u000f\n\u0005\b;\u0010±\u0003\u001a\u0006\b²\u0003\u0010³\u0003R\u001a\u0010=\u001a\u00020<8\u0006¢\u0006\u000f\n\u0005\b=\u0010´\u0003\u001a\u0006\bµ\u0003\u0010¶\u0003R\u001a\u0010?\u001a\u00020>8\u0006¢\u0006\u000f\n\u0005\b?\u0010·\u0003\u001a\u0006\b¸\u0003\u0010¹\u0003R\u001a\u0010A\u001a\u00020@8\u0006¢\u0006\u000f\n\u0005\bA\u0010º\u0003\u001a\u0006\b»\u0003\u0010¼\u0003R\u0015\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bC\u0010½\u0003R\u0015\u0010E\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bE\u0010¾\u0003R\u001d\u0010G\u001a\u00020F8\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bG\u0010¿\u0003\u001a\u0006\bÀ\u0003\u0010Á\u0003R\u001d\u0010I\u001a\u00020H8\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bI\u0010Â\u0003\u001a\u0006\bÃ\u0003\u0010Ä\u0003R\u001d\u0010K\u001a\u00020J8\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bK\u0010Å\u0003\u001a\u0006\bÆ\u0003\u0010Ç\u0003R\u0015\u0010M\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bM\u0010È\u0003R\u001d\u0010O\u001a\u00020N8\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bO\u0010É\u0003\u001a\u0006\bÊ\u0003\u0010Ë\u0003R\u0015\u0010Q\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bQ\u0010Ì\u0003R\u0015\u0010S\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bS\u0010Í\u0003R\u0017\u0010U\u001a\u00020T8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bU\u0010Î\u0003R\u0015\u0010W\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bW\u0010Ï\u0003R\u0015\u0010Y\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bY\u0010Ð\u0003R\u0015\u0010[\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b[\u0010Ñ\u0003R\u0015\u0010]\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b]\u0010Ò\u0003R\u0015\u0010_\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b_\u0010Ó\u0003R*\u0010Õ\u0003\u001a\u00030Ô\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÕ\u0003\u0010Ö\u0003\u001a\u0006\b×\u0003\u0010Ø\u0003\"\u0006\bÙ\u0003\u0010Ú\u0003R.\u0010Þ\u0003\u001a\u0014\u0012\u000f\u0012\r Ý\u0003*\u0005\u0018\u00010Ü\u00030Ü\u00030Û\u00038\u0006¢\u0006\u0010\n\u0006\bÞ\u0003\u0010ß\u0003\u001a\u0006\bà\u0003\u0010á\u0003R.\u0010â\u0003\u001a\u0014\u0012\u000f\u0012\r Ý\u0003*\u0005\u0018\u00010\u0099\u00010\u0099\u00010Û\u00038\u0006¢\u0006\u0010\n\u0006\bâ\u0003\u0010ß\u0003\u001a\u0006\bã\u0003\u0010á\u0003R,\u0010å\u0003\u001a\u0005\u0018\u00010ä\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bå\u0003\u0010æ\u0003\u001a\u0006\bç\u0003\u0010è\u0003\"\u0006\bé\u0003\u0010ê\u0003R(\u0010ë\u0003\u001a\u00020p8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bë\u0003\u0010ì\u0003\u001a\u0005\bí\u0003\u0010v\"\u0006\bî\u0003\u0010\u0083\u0002R,\u0010ï\u0003\u001a\u0012\u0012\r\u0012\u000b Ý\u0003*\u0004\u0018\u00010k0k0Û\u00038\u0006¢\u0006\u0010\n\u0006\bï\u0003\u0010ß\u0003\u001a\u0006\bð\u0003\u0010á\u0003R,\u0010ñ\u0003\u001a\u0012\u0012\r\u0012\u000b Ý\u0003*\u0004\u0018\u00010k0k0Û\u00038\u0006¢\u0006\u0010\n\u0006\bñ\u0003\u0010ß\u0003\u001a\u0006\bò\u0003\u0010á\u0003R*\u0010ô\u0003\u001a\u00030ó\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bô\u0003\u0010õ\u0003\u001a\u0006\bö\u0003\u0010÷\u0003\"\u0006\bø\u0003\u0010ù\u0003R,\u0010ú\u0003\u001a\u0012\u0012\r\u0012\u000b Ý\u0003*\u0004\u0018\u00010i0i0Û\u00038\u0006¢\u0006\u0010\n\u0006\bú\u0003\u0010ß\u0003\u001a\u0006\bû\u0003\u0010á\u0003R^\u0010ý\u0003\u001aD\u0012?\u0012=\u0012\u0016\u0012\u0014\u0012\u0007\u0012\u0005\u0018\u00010¬\u0001\u0012\u0006\u0012\u0004\u0018\u00010+0«\u0001 Ý\u0003*\u001d\u0012\u0016\u0012\u0014\u0012\u0007\u0012\u0005\u0018\u00010¬\u0001\u0012\u0006\u0012\u0004\u0018\u00010+0«\u0001\u0018\u00010ü\u00030ü\u00030Û\u00038\u0006¢\u0006\u0010\n\u0006\bý\u0003\u0010ß\u0003\u001a\u0006\bþ\u0003\u0010á\u0003R,\u0010ÿ\u0003\u001a\u0012\u0012\r\u0012\u000b Ý\u0003*\u0004\u0018\u00010k0k0Û\u00038\u0006¢\u0006\u0010\n\u0006\bÿ\u0003\u0010ß\u0003\u001a\u0006\b\u0080\u0004\u0010á\u0003R,\u0010\u0081\u0004\u001a\u0012\u0012\r\u0012\u000b Ý\u0003*\u0004\u0018\u00010k0k0Û\u00038\u0006¢\u0006\u0010\n\u0006\b\u0081\u0004\u0010ß\u0003\u001a\u0006\b\u0082\u0004\u0010á\u0003R\u0019\u0010\u008e\u0001\u001a\u00020p8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010ì\u0003R\u0019\u0010\u0083\u0004\u001a\u00020p8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0004\u0010ì\u0003R(\u0010\u0084\u0004\u001a\u00020p8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0084\u0004\u0010ì\u0003\u001a\u0005\b\u0085\u0004\u0010v\"\u0006\b\u0086\u0004\u0010\u0083\u0002R!\u0010\u0088\u0004\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010ì\u00010\u0087\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0004\u0010\u0089\u0004R&\u0010\u008b\u0004\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010ì\u00010\u008a\u00048\u0006¢\u0006\u0010\n\u0006\b\u008b\u0004\u0010\u008c\u0004\u001a\u0006\b\u008d\u0004\u0010\u008e\u0004R(\u0010\u008f\u0004\u001a\u00020p8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u008f\u0004\u0010ì\u0003\u001a\u0005\b\u0090\u0004\u0010v\"\u0006\b\u0091\u0004\u0010\u0083\u0002R\u001c\u0010\u0092\u0004\u001a\u00020+8\u0006¢\u0006\u0010\n\u0006\b\u0092\u0004\u0010\u0093\u0004\u001a\u0006\b\u0094\u0004\u0010\u0095\u0004R+\u0010\u0099\u0004\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0098\u00040\u0097\u00040\u0096\u00048\u0006¢\u0006\u0010\n\u0006\b\u0099\u0004\u0010\u009a\u0004\u001a\u0006\b\u009b\u0004\u0010\u009c\u0004R&\u0010\u009f\u0004\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u009e\u00040\u009d\u00048\u0006¢\u0006\u0010\n\u0006\b\u009f\u0004\u0010 \u0004\u001a\u0006\b¡\u0004\u0010¢\u0004R$\u0010¤\u0004\u001a\n\u0012\u0005\u0012\u00030£\u00040\u009d\u00048\u0006¢\u0006\u0010\n\u0006\b¤\u0004\u0010 \u0004\u001a\u0006\b¥\u0004\u0010¢\u0004R\u0019\u0010¦\u0004\u001a\u00020p8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0004\u0010ì\u0003R&\u0010§\u0004\u001a\t\u0012\u0004\u0012\u00020c0\u0087\u00048\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b§\u0004\u0010\u0089\u0004\u001a\u0006\b¨\u0004\u0010©\u0004R$\u0010«\u0004\u001a\n\u0012\u0005\u0012\u00030ª\u00040\u009d\u00048\u0006¢\u0006\u0010\n\u0006\b«\u0004\u0010 \u0004\u001a\u0006\b¬\u0004\u0010¢\u0004R\u0019\u0010\u00ad\u0004\u001a\u00020p8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0004\u0010ì\u0003R.\u0010°\u0004\u001a\u0014\u0012\u0004\u0012\u00020+0®\u0004j\t\u0012\u0004\u0012\u00020+`¯\u00048\u0006¢\u0006\u0010\n\u0006\b°\u0004\u0010±\u0004\u001a\u0006\b²\u0004\u0010³\u0004R(\u0010´\u0004\u001a\u00020p8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b´\u0004\u0010ì\u0003\u001a\u0005\bµ\u0004\u0010v\"\u0006\b¶\u0004\u0010\u0083\u0002R:\u0010·\u0004\u001a\u0013\u0012\u0005\u0012\u00030¢\u0002\u0012\u0005\u0012\u00030¤\u0002\u0018\u00010«\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b·\u0004\u0010¸\u0004\u001a\u0006\b¹\u0004\u0010º\u0004\"\u0006\b»\u0004\u0010¼\u0004R\u001d\u0010¾\u0004\u001a\u00030½\u00048\u0006¢\u0006\u0010\n\u0006\b¾\u0004\u0010¿\u0004\u001a\u0006\bÀ\u0004\u0010Á\u0004R*\u0010Ã\u0004\u001a\u00030Â\u00048\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÃ\u0004\u0010Ä\u0004\u001a\u0006\bÅ\u0004\u0010Æ\u0004\"\u0006\bÇ\u0004\u0010È\u0004R*\u0010Ê\u0004\u001a\u00030É\u00048\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÊ\u0004\u0010Ë\u0004\u001a\u0006\bÌ\u0004\u0010Í\u0004\"\u0006\bÎ\u0004\u0010Ï\u0004R\u001f\u0010Ò\u0004\u001a\u00020p8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\bÐ\u0004\u0010Ñ\u0004\u001a\u0005\bÒ\u0004\u0010vR,\u0010Ó\u0004\u001a\u0005\u0018\u00010\u009e\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÓ\u0004\u0010Ô\u0004\u001a\u0006\bÕ\u0004\u0010Ö\u0004\"\u0006\b×\u0004\u0010\u00ad\u0002R\u001f\u0010Ù\u0004\u001a\u00020p8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\bØ\u0004\u0010Ñ\u0004\u001a\u0005\bÙ\u0004\u0010vR\u001f\u0010Ü\u0004\u001a\u00020p8@X\u0080\u0084\u0002¢\u0006\u000f\n\u0006\bÚ\u0004\u0010Ñ\u0004\u001a\u0005\bÛ\u0004\u0010vR\u001f\u0010Þ\u0004\u001a\u00020p8FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\bÝ\u0004\u0010Ñ\u0004\u001a\u0005\bÞ\u0004\u0010vR\u001f\u0010á\u0004\u001a\u00020p8@X\u0080\u0084\u0002¢\u0006\u000f\n\u0006\bß\u0004\u0010Ñ\u0004\u001a\u0005\bà\u0004\u0010vR\u001f\u0010ä\u0004\u001a\u00020p8@X\u0080\u0084\u0002¢\u0006\u000f\n\u0006\bâ\u0004\u0010Ñ\u0004\u001a\u0005\bã\u0004\u0010vR+\u0010å\u0004\u001a\u0004\u0018\u00010+8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bå\u0004\u0010\u0093\u0004\u001a\u0006\bæ\u0004\u0010\u0095\u0004\"\u0006\bç\u0004\u0010ß\u0001R\u001f\u0010ê\u0004\u001a\u00020p8FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\bè\u0004\u0010Ñ\u0004\u001a\u0005\bé\u0004\u0010vR#\u0010ì\u0004\u001a\t\u0012\u0004\u0012\u00020k0ë\u00048\u0006¢\u0006\u0010\n\u0006\bì\u0004\u0010í\u0004\u001a\u0006\bî\u0004\u0010ï\u0004R#\u0010ð\u0004\u001a\t\u0012\u0004\u0012\u00020k0ë\u00048\u0006¢\u0006\u0010\n\u0006\bð\u0004\u0010í\u0004\u001a\u0006\bñ\u0004\u0010ï\u0004R#\u0010ò\u0004\u001a\t\u0012\u0004\u0012\u00020k0ë\u00048\u0006¢\u0006\u0010\n\u0006\bò\u0004\u0010í\u0004\u001a\u0006\bó\u0004\u0010ï\u0004R\u001c\u0010õ\u0004\u001a\b\u0012\u0004\u0012\u00020c0b8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bô\u0004\u0010eR\u0017\u0010ø\u0004\u001a\u0005\u0018\u00010Ã\u00018F¢\u0006\b\u001a\u0006\bö\u0004\u0010÷\u0004¨\u0006ú\u0004"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/HotelResultsViewModel;", "Lcom/expedia/hotels/searchresults/BaseHotelResultsViewModel;", "Lcom/expedia/hotels/utils/HotelSearchManager;", "hotelSearchManager", "Lcom/expedia/bookings/androidcommon/utils/WebViewConfirmationUtilsSource;", "webViewConfirmationUtils", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endPointProvider", "Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "appTestingStateSource", "Lcom/expedia/hotels/tracking/HotelErrorTracking;", "errorTracking", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "calendarRules", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/services/stepIndicator/StepIndicatorRepository;", "stepIndicatorRepository", "Lcom/expedia/bookings/androidcommon/stepIndicator/StepIndicatorResponseAdapter;", "stepIndicatorAdapter", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/hotels/utils/IHotelFavoritesCache;", "favoritesCache", "Lcom/expedia/hotels/tracking/HotelTracking;", "hotelTracking", "Lcom/expedia/hotels/searchresults/helpers/SearchTrackingHelper;", "searchTrackingHelper", "Lcom/expedia/hotels/searchresults/HSRMapTrackingHelper;", "mapTrackingHelper", "Ltz2/p;", "httpClientProvider", "Lcom/expedia/hotels/searchresults/helpers/HotelResultsFunctionalityBehaviour;", "resultsBehaviorHelper", "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "hotelLauncher", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/PrivacyTrackingAllowedProvider;", "privacyTrackingAllowedProvider", "", "Lcom/expedia/analytics/tracking/uisPrime/Component;", "", "", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "extensionProvider", "Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "tripsNavUtils", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "tripsNavigationEventProducer", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "tripsViewDataHandler", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "productFlavourFeatureConfig", "Lcom/expedia/analytics/tracking/stepIndicator/StepIndicatorTracking;", "stepIndicatorTracking", "Lcom/expedia/search/utils/SearchFormHelper;", "searchFormHelper", "Lcom/expedia/search/utils/SearchFormParamsManager;", "searchFormParamsManager", "Lcom/expedia/search/utils/SearchFormLogHelper;", "searchFormLogHelper", "Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;", "growthViewModel", "Lcom/expedia/hotels/searchresults/helpers/HSRShareHelper;", "shareHelper", "Ltj0/c0;", "rumTrackerProvider", "Lcom/expedia/hotels/searchresults/performance/LodgingSRPKeyComponents;", "srpKeyComponents", "Lcom/expedia/analytics/legacy/LegacyUISPrimeProvider;", "uisPrimeProvider", "Lcom/expedia/bookings/androidcommon/utils/DeviceTypeProvider;", "deviceTypeProvider", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;", "mesoEventCollectorDataSource", "Lcom/expedia/hotels/search/thematicsearch/IHotelThematicSearchCriteriaHandler;", "hotelThematicSearchCriteriaHandler", "Lcom/expedia/bookings/platformfeatures/data/utils/LocaleProvider;", "localeProvider", "Lcom/expedia/bookings/survey/QualtricsSurvey;", "qualtrics", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactory;", "udsDatePickerFactory", "Lcom/expedia/android/design/component/datepicker/CalendarTracking;", "calendarTracking", "Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;", "customDateTitleProvider", "Lkotlin/coroutines/CoroutineContext;", "dispatcher", "<init>", "(Lcom/expedia/hotels/utils/HotelSearchManager;Lcom/expedia/bookings/androidcommon/utils/WebViewConfirmationUtilsSource;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;Lcom/expedia/hotels/tracking/HotelErrorTracking;Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/services/stepIndicator/StepIndicatorRepository;Lcom/expedia/bookings/androidcommon/stepIndicator/StepIndicatorResponseAdapter;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/hotels/utils/IHotelFavoritesCache;Lcom/expedia/hotels/tracking/HotelTracking;Lcom/expedia/hotels/searchresults/helpers/SearchTrackingHelper;Lcom/expedia/hotels/searchresults/HSRMapTrackingHelper;Ltz2/p;Lcom/expedia/hotels/searchresults/helpers/HotelResultsFunctionalityBehaviour;Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;Lcom/expedia/bookings/androidcommon/sponsoredcontent/PrivacyTrackingAllowedProvider;Ljava/util/Map;Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;Lcom/expedia/analytics/tracking/stepIndicator/StepIndicatorTracking;Lcom/expedia/search/utils/SearchFormHelper;Lcom/expedia/search/utils/SearchFormParamsManager;Lcom/expedia/search/utils/SearchFormLogHelper;Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;Lcom/expedia/hotels/searchresults/helpers/HSRShareHelper;Ltj0/c0;Lcom/expedia/hotels/searchresults/performance/LodgingSRPKeyComponents;Lcom/expedia/analytics/legacy/LegacyUISPrimeProvider;Lcom/expedia/bookings/androidcommon/utils/DeviceTypeProvider;Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;Lcom/expedia/hotels/search/thematicsearch/IHotelThematicSearchCriteriaHandler;Lcom/expedia/bookings/platformfeatures/data/utils/LocaleProvider;Lcom/expedia/bookings/survey/QualtricsSurvey;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Lcom/expedia/bookings/platformfeatures/user/UserState;Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactory;Lcom/expedia/android/design/component/datepicker/CalendarTracking;Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;Lkotlin/coroutines/CoroutineContext;)V", "Law3/i;", "Ltd2/b;", "getMapInputStateFlow", "()Law3/i;", "Lvz2/e;", "getSearchBatching", "()Lvz2/e;", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", Navigation.CAR_SEARCH_PARAMS, "", "updatePlaybackMode", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;)V", "cached", "current", "", "shouldTriggerNewSearch", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;Lcom/expedia/bookings/data/hotels/HotelSearchParams;)Z", "isMetaOrSEMChannelDefaultDatesSearch", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;)Z", "isPlaybackAutoExpandEnabled", "()Z", "setupSearchSubscriptions", "()V", "Lcom/expedia/bookings/data/hotels/HotelSearchParams$Builder;", "newParamBuilder", "()Lcom/expedia/bookings/data/hotels/HotelSearchParams$Builder;", "keepSortFilter", "newParamBuilderFromParams", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;Z)Lcom/expedia/bookings/data/hotels/HotelSearchParams$Builder;", "isNewSearch", "isFromMap", "doSearch", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;ZZ)V", "trackSwPOnHSRPageLoad", "trackSwPToggleOnHSR", "isSwPPointsApplied", "()Ljava/lang/Boolean;", "Lorg/joda/time/LocalDate;", "checkInDate", "checkOutDate", "updateParamsWithResolvedDateRange", "(Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;)V", "updateValuesFromParam", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;Z)V", "isFilteredSearch", "updateSharedToolbar", "(ZLcom/expedia/bookings/data/hotels/HotelSearchParams;)V", "refreshMap", "Lcom/expedia/bookings/data/ApiError$Code;", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "Lcom/expedia/bookings/data/packages/PackagesErrorAction;", "getPackagesErrorAction", "(Lcom/expedia/bookings/data/ApiError$Code;)Lcom/expedia/bookings/data/packages/PackagesErrorAction;", "Lmd0/ge3;", "criteriaInput", "Lcom/expedia/bookings/data/SuggestionV4;", "suggestion", "getDestinationFromSearchByNameFilterId", "(Lmd0/ge3;Lcom/expedia/bookings/data/SuggestionV4;)Lcom/expedia/bookings/data/SuggestionV4;", "", "Lmd0/t93;", "checkForPets", "(Ljava/util/List;)Ljava/util/List;", "removeNeighbourhoodCriteriaIfPresent", "newSearchCriteria", "updateSearchCriteriaWhenNeighborhoodIsChanged", "(Lmd0/ge3;)Lmd0/ge3;", "removeThematicSearchCriteriaIfPresent", "getDestinationFromSearchByNameFilter", "passedTitle", "updateTitles", "(Ljava/lang/String;Lcom/expedia/bookings/data/hotels/HotelSearchParams;)V", "roomGuestInfo", "Lkotlin/Pair;", "", "parseRoomGuests", "(Ljava/lang/String;)Lkotlin/Pair;", "newParams", "oldParams", "mergeFilters", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;Lcom/expedia/bookings/data/hotels/HotelSearchParams;)Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "getFilterCriteriaSelectionsWithoutPet", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;)Ljava/util/List;", "selections", "mergeFilterCriteriaSelections", "(Ljava/util/List;Lcom/expedia/bookings/data/hotels/HotelSearchParams;)V", "", "addSelectionsToParams", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;Ljava/util/Set;)V", "evalAndClearFilters", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;)Lmd0/ge3;", "hasAppliedFilters", "(Lmd0/ge3;)Z", "petsSelectItem", "getPetsAllowance", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;Lmd0/t93;)Z", "updatePlaybackCriteriaInputParams", "Lmd0/w23;", "prevParams", "isPetsFiltersChangedForPlayback", "(Lmd0/w23;Lmd0/w23;)Z", "isDatesChanged", "isRoomsChanged", BaseHotelFilterOptions.SEARCH_CRITERIA_IS_INVALIDATE_DATE_KEY, "(Lmd0/w23;)Z", "isLocationChanged", "Lzj/cb;", "sortAndFilter", "Lzj/cb$e;", "getFilterDialogContainer", "(Lzj/cb;)Lzj/cb$e;", "data", "isShoppingDataValid", "(Lzj/cb;)Ljava/lang/String;", "getAppliedFilterCountAndText", "(Lzj/cb;)Lkotlin/Pair;", "Lmd0/g73;", "getSearchContext", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;)Lmd0/g73;", "getKeyComponents", "()Ljava/util/List;", "searchIsNotDatelessVrbo", "searchIsNotFromRecentSearches", "title", "updateToolbarInformation", "(Ljava/lang/String;)V", "viewTraceId", "Liv/b$e;", "criteria", "addTraceIdsForMerging", "(Ljava/lang/String;Liv/b$e;)V", "startIndex", "updatePaginationInput", "(IZ)V", "Lkb2/k2;", "tripsViewData", "handleSaveItemDataChange", "(Lkb2/k2;)V", "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "session", "Lmd0/db3;", "convertToShoppingContextInput", "(Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;)Lmd0/db3;", "Lcom/expedia/android/design/component/datepicker/UDSDatePicker;", "getNewCalendar", "()Lcom/expedia/android/design/component/datepicker/UDSDatePicker;", "onDestroy", "mSessionInfo", "makeStepIndicatorCall", "(Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;)V", "Lcom/expedia/bookings/data/hotels/HotelSearchResponse;", "hotelSearchResponse", "onSearchResponseSuccess", "(Lcom/expedia/bookings/data/hotels/HotelSearchResponse;)V", "updatePropertiesListState", "validatePaginationCriteria$hotels_release", "(ZLcom/expedia/bookings/data/hotels/HotelSearchParams;)Lmd0/w23;", "validatePaginationCriteria", "fetchNextPage", "(I)V", "updateSearchId", "(Z)V", "url", "fireMeSoBeacon", "actionName", "ddAttributes", "sendCustomActionToRum$hotels_release", "(Ljava/lang/String;Ljava/util/Map;)V", "sendCustomActionToRum", GrowthMobileProviderImpl.MESSAGE, "", "error", "sendErrorToRum$hotels_release", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/Throwable;)V", "sendErrorToRum", "Lcom/expedia/bookings/data/ApiError;", "trackErrorForMeSoDeeplink$hotels_release", "(Lcom/expedia/bookings/data/ApiError;)V", "trackErrorForMeSoDeeplink", "Liv/b$e0;", PropertySearchQuery.OPERATION_NAME, "trackIfNoResultsForMeSoDeeplink$hotels_release", "(Liv/b$e0;)V", "trackIfNoResultsForMeSoDeeplink", "Lp43/c;", "stepIndicatorData", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/androidcommon/commerce/uimodels/cells/stepindicator/ResultTemplateStepIndicatorViewModel;", "stepIndicatorViewModel", "(Lp43/c;Landroid/content/Context;)Lcom/expedia/bookings/androidcommon/commerce/uimodels/cells/stepindicator/ResultTemplateStepIndicatorViewModel;", "Lma/w0;", "Lcom/expedia/android/maps/api/EGLatLng;", "mapCenter", "Lcom/expedia/android/maps/api/Bounds;", "mapBounds", HotelExtras.EXTRA_HOTEL_SEARCH_PARAMS, "runFilteredSearch", "(Lma/w0;Lcom/expedia/android/maps/api/EGLatLng;Lcom/expedia/android/maps/api/Bounds;Lcom/expedia/bookings/data/hotels/HotelSearchParams;)V", "runSearchWithAddedFilters", "(Lma/w0;)V", "newCategorySelection", "runThematicSearch", "(Lmd0/t93;)V", "onSRPToastShowed", "trackFloatingPillFilterClick", "egdsElementId", "trackPreAppliedToastDisplayed", "isPrivacyTrackingEnabled", "logSharedUiSrpAATest", "logSharedUiPackagesSrpAATest", "onSearchPlaybackAction", "doCategorySearch", "searchResult", "updateMultiCityTitle$hotels_release", "updateMultiCityTitle", "Lcom/expedia/bookings/data/hotels/RoomParamsData;", "cardLinkParamsToRoomParams$hotels_release", "(Ljava/util/Map;)Lcom/expedia/bookings/data/hotels/RoomParamsData;", "cardLinkParamsToRoomParams", "updateSearchCriteria$hotels_release", "updateSearchCriteria", "updatePlaybackSuggestionCriteria$hotels_release", "updatePlaybackSuggestionCriteria", "updateDateRangeAndPlaybackCriteria$hotels_release", "updateDateRangeAndPlaybackCriteria", "includeSortAndFilterSignals", "newInput", "shouldUpdateSrpPlaybackParams", "isVrBrand", "Lcom/expedia/bookings/androidcommon/utils/MapSettings;", "mapSettings", "()Lcom/expedia/bookings/androidcommon/utils/MapSettings;", "searchPaginationPageSize", "(IZ)I", "Lcom/expedia/bookings/androidcommon/utils/HotelSettingsProvider;", "hotelSettingProvider", "()Lcom/expedia/bookings/androidcommon/utils/HotelSettingsProvider;", "publishFilterState", "(Lzj/cb;)V", "isSharedUITravelAdvisoryTest", "logSrpToPdpExperience", "Luz2/b;", "errors", "isSearchResultsEmpty", "(Ljava/util/List;)Z", "Ltp1/w0;", "getOneKeyLoyaltyInputData", "()Ltp1/w0;", "startSrpPerformanceTracker$hotels_release", "startSrpPerformanceTracker", "stopSrpPerformanceTracker$hotels_release", "stopSrpPerformanceTracker", "Lcom/expedia/performance/tracker/model/ScreenId;", "getScreenId$hotels_release", "()Lcom/expedia/performance/tracker/model/ScreenId;", "getScreenId", "Lcd2/k;", "lodgingCardData", "fireTravelAdClickBeacon$hotels_release", "(Lcd2/k;)V", "fireTravelAdClickBeacon", "noSecondPage", "hideMapLoadingOverlay", "showMapLoadingOverlay", "showPersonalisedSurvey", "(Landroid/content/Context;)V", "showAlwaysOnSurvey", "shouldHotelsResultsUseAutoCompletion", "showCloseIconOnToolbar", "showCloseIconToolbarBtn", "isFlexDateWithOneMonthDurationEnabled", "Ltv2/j0$a;", "payload", "Lcom/expedia/hotels/searchresults/helpers/TripsIconAnimationState;", "getTripsIconAnimationState", "(Ltv2/j0$a;)Lcom/expedia/hotels/searchresults/helpers/TripsIconAnimationState;", "searchParamsWasChangedOnDetailPage", "isRecentSearchesWithNightsEnabled", "isExpediaBrand", "searchIsNotRegionBlocked$hotels_release", "searchIsNotRegionBlocked", "showUSFTCLoadingScreen$hotels_release", "showUSFTCLoadingScreen", "Lcom/expedia/bookings/androidcommon/utils/WebViewConfirmationUtilsSource;", "getWebViewConfirmationUtils", "()Lcom/expedia/bookings/androidcommon/utils/WebViewConfirmationUtilsSource;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "getEndPointProvider", "()Lcom/expedia/bookings/server/EndpointProviderInterface;", "Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "getAppTestingStateSource", "()Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "Lcom/expedia/hotels/tracking/HotelErrorTracking;", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "getCalendarRules", "()Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/services/stepIndicator/StepIndicatorRepository;", "Lcom/expedia/bookings/androidcommon/stepIndicator/StepIndicatorResponseAdapter;", "Lcom/expedia/hotels/utils/IHotelFavoritesCache;", "getFavoritesCache", "()Lcom/expedia/hotels/utils/IHotelFavoritesCache;", "Lcom/expedia/hotels/tracking/HotelTracking;", "getHotelTracking", "()Lcom/expedia/hotels/tracking/HotelTracking;", "Lcom/expedia/hotels/searchresults/HSRMapTrackingHelper;", "getMapTrackingHelper", "()Lcom/expedia/hotels/searchresults/HSRMapTrackingHelper;", "Ltz2/p;", "getHttpClientProvider", "()Ltz2/p;", "Lcom/expedia/hotels/searchresults/helpers/HotelResultsFunctionalityBehaviour;", "getResultsBehaviorHelper", "()Lcom/expedia/hotels/searchresults/helpers/HotelResultsFunctionalityBehaviour;", "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "getHotelLauncher", "()Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/PrivacyTrackingAllowedProvider;", "getPrivacyTrackingAllowedProvider", "()Lcom/expedia/bookings/androidcommon/sponsoredcontent/PrivacyTrackingAllowedProvider;", "Ljava/util/Map;", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "getTripsNavUtils", "()Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "getTripsViewDataHandler", "()Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "Lcom/expedia/analytics/tracking/stepIndicator/StepIndicatorTracking;", "Lcom/expedia/search/utils/SearchFormHelper;", "getSearchFormHelper", "()Lcom/expedia/search/utils/SearchFormHelper;", "Lcom/expedia/search/utils/SearchFormParamsManager;", "getSearchFormParamsManager", "()Lcom/expedia/search/utils/SearchFormParamsManager;", "Lcom/expedia/search/utils/SearchFormLogHelper;", "getSearchFormLogHelper", "()Lcom/expedia/search/utils/SearchFormLogHelper;", "Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;", "getGrowthViewModel", "()Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;", "Lcom/expedia/hotels/searchresults/helpers/HSRShareHelper;", "Ltj0/c0;", "Lcom/expedia/hotels/searchresults/performance/LodgingSRPKeyComponents;", "getSrpKeyComponents$hotels_release", "()Lcom/expedia/hotels/searchresults/performance/LodgingSRPKeyComponents;", "Lcom/expedia/analytics/legacy/LegacyUISPrimeProvider;", "getUisPrimeProvider$hotels_release", "()Lcom/expedia/analytics/legacy/LegacyUISPrimeProvider;", "Lcom/expedia/bookings/androidcommon/utils/DeviceTypeProvider;", "getDeviceTypeProvider$hotels_release", "()Lcom/expedia/bookings/androidcommon/utils/DeviceTypeProvider;", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;", "Lcom/expedia/hotels/search/thematicsearch/IHotelThematicSearchCriteriaHandler;", "getHotelThematicSearchCriteriaHandler$hotels_release", "()Lcom/expedia/hotels/search/thematicsearch/IHotelThematicSearchCriteriaHandler;", "Lcom/expedia/bookings/platformfeatures/data/utils/LocaleProvider;", "Lcom/expedia/bookings/survey/QualtricsSurvey;", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactory;", "Lcom/expedia/android/design/component/datepicker/CalendarTracking;", "Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;", "Lkotlin/coroutines/CoroutineContext;", "Lmd0/fm2;", "listPaginationInput", "Lmd0/fm2;", "getListPaginationInput", "()Lmd0/fm2;", "setListPaginationInput", "(Lmd0/fm2;)V", "Lvt3/b;", "Lcom/expedia/hotels/changedates/HotelStayDates;", "kotlin.jvm.PlatformType", "dateChangedParamsSubject", "Lvt3/b;", "getDateChangedParamsSubject", "()Lvt3/b;", "locationParamsSubject", "getLocationParamsSubject", "Lcom/expedia/bookings/deeplink/DeeplinkSourceInfo;", DeeplinkSourceInfoKt.DEEPLINK_SOURCE_INFO, "Lcom/expedia/bookings/deeplink/DeeplinkSourceInfo;", "getDeeplinkSourceInfo", "()Lcom/expedia/bookings/deeplink/DeeplinkSourceInfo;", "setDeeplinkSourceInfo", "(Lcom/expedia/bookings/deeplink/DeeplinkSourceInfo;)V", "appOpenedFromDeepLink", "Z", "getAppOpenedFromDeepLink", "setAppOpenedFromDeepLink", "searchInProgressSubject", "getSearchInProgressSubject", "networkErrorSubject", "getNetworkErrorSubject", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", CarConstants.KEY_LINE_OF_BUSINESS, "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "getLineOfBusiness", "()Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "setLineOfBusiness", "(Lcom/expedia/bookings/platformfeatures/LineOfBusiness;)V", "userLoginStateChanged", "getUserLoginStateChanged", "Lws3/m;", "filterPillDisplaySubject", "getFilterPillDisplaySubject", "freeCancellationFilterApplied", "getFreeCancellationFilterApplied", "expediaRewardsFilterSubject", "getExpediaRewardsFilterSubject", "isStepIndicatorEmpty", "removeUpsellingCriteriaFromNextSetOfParams", "getRemoveUpsellingCriteriaFromNextSetOfParams", "setRemoveUpsellingCriteriaFromNextSetOfParams", "Law3/e0;", "_sessionState", "Law3/e0;", "Law3/s0;", "sessionState", "Law3/s0;", "getSessionState", "()Law3/s0;", "sessionIdChanged", "getSessionIdChanged", "setSessionIdChanged", "mapOverlayLoadingText", "Ljava/lang/String;", "getMapOverlayLoadingText", "()Ljava/lang/String;", "Landroidx/lifecycle/e0;", "Lcom/expedia/bookings/androidcommon/utils/Event;", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "navigateToTrips", "Landroidx/lifecycle/e0;", "getNavigateToTrips", "()Landroidx/lifecycle/e0;", "Ln0/i1;", "Ls30/o4;", "tripsChangeSaveItemState", "Ln0/i1;", "getTripsChangeSaveItemState", "()Ln0/i1;", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/LodgingPlaybackMode;", "lodgingPlaybackMode", "getLodgingPlaybackMode", "isParamsChangedOnDetailsPage", "listInputState", "getListInputState$hotels_release", "()Law3/e0;", "Ldc2/b;", "toolbarState", "getToolbarState", "isPUTLogged", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "propertySearchTraceIds", "Ljava/util/ArrayList;", "getPropertySearchTraceIds", "()Ljava/util/ArrayList;", "hasPackagesNewLoaderShown", "getHasPackagesNewLoaderShown", "setHasPackagesNewLoaderShown", "pendingFilterSearchMapData", "Lkotlin/Pair;", "getPendingFilterSearchMapData", "()Lkotlin/Pair;", "setPendingFilterSearchMapData", "(Lkotlin/Pair;)V", "Ltd2/c;", "splitViewSlimBanner", "Ltd2/c;", "getSplitViewSlimBanner", "()Ltd2/c;", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "analyticsLogger", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "getAnalyticsLogger", "()Lcom/expedia/bookings/analytics/AnalyticsLogger;", "setAnalyticsLogger", "(Lcom/expedia/bookings/analytics/AnalyticsLogger;)V", "Lcom/expedia/hotels/utils/HotelEventsUtil;", "hotelEventUtil", "Lcom/expedia/hotels/utils/HotelEventsUtil;", "getHotelEventUtil", "()Lcom/expedia/hotels/utils/HotelEventsUtil;", "setHotelEventUtil", "(Lcom/expedia/hotels/utils/HotelEventsUtil;)V", "isThematicSearchPostMVPVariantEnabled$delegate", "Lkotlin/Lazy;", "isThematicSearchPostMVPVariantEnabled", "previousSelectedCategory", "Lmd0/t93;", "getPreviousSelectedCategory", "()Lmd0/t93;", "setPreviousSelectedCategory", "isStreamingSearchExperimentEnabled$delegate", "isStreamingSearchExperimentEnabled", "isMapLoadingStateEnabled$delegate", "isMapLoadingStateEnabled$hotels_release", "isMapLoadingStateEnabled", "isPrefetchSearchExperimentEnabled$delegate", "isPrefetchSearchExperimentEnabled", "useIconsSearchResultsToolbar$delegate", "getUseIconsSearchResultsToolbar$hotels_release", "useIconsSearchResultsToolbar", "isBexColors$delegate", "isBexColors$hotels_release", "isBexColors", "regionSearch", "getRegionSearch$hotels_release", "setRegionSearch$hotels_release", "blockingDividedFetchEnabled$delegate", "getBlockingDividedFetchEnabled", "blockingDividedFetchEnabled", "Lkotlin/Function0;", "toggleSWP", "Lkotlin/jvm/functions/Function0;", "getToggleSWP", "()Lkotlin/jvm/functions/Function0;", "getCancelFun", "getGetCancelFun", "getRetryFun", "getGetRetryFun", "getMapInputState$hotels_release", "mapInputState", "getPropertySearchCriteriaInput", "()Lmd0/w23;", "propertySearchCriteriaInput", "Companion", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelResultsViewModel extends BaseHotelResultsViewModel {

    @NotNull
    public static final String DEEPLINK_VALUE = "deeplink";

    @NotNull
    private final InterfaceC5597e0<MultiItemSessionInfo> _sessionState;
    public AnalyticsLogger analyticsLogger;
    private boolean appOpenedFromDeepLink;

    @NotNull
    private final AppTestingStateSource appTestingStateSource;

    /* renamed from: blockingDividedFetchEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy blockingDividedFetchEnabled;

    @NotNull
    private BuildConfigProvider buildConfigProvider;

    @NotNull
    private final CalendarRules calendarRules;

    @NotNull
    private final CalendarTracking calendarTracking;

    @NotNull
    private final CustomDateTitleProvider customDateTitleProvider;

    @NotNull
    private final C78332b<HotelStayDates> dateChangedParamsSubject;
    private DeeplinkSourceInfo deeplinkSourceInfo;

    @NotNull
    private final DeviceTypeProvider deviceTypeProvider;

    @NotNull
    private final CoroutineContext dispatcher;

    @NotNull
    private final EndpointProviderInterface endPointProvider;

    @NotNull
    private final HotelErrorTracking errorTracking;

    @NotNull
    private final C78332b<Unit> expediaRewardsFilterSubject;
    private final ExtensionProvider extensionProvider;

    @NotNull
    private final Map<Component, Map<String, Object>> extensions;

    @NotNull
    private final IHotelFavoritesCache favoritesCache;

    @NotNull
    private final C78332b<C80845m<Pair<Integer, String>>> filterPillDisplaySubject;

    @NotNull
    private final C78332b<Unit> freeCancellationFilterApplied;

    @NotNull
    private final Function0<Unit> getCancelFun;

    @NotNull
    private final Function0<Unit> getRetryFun;

    @NotNull
    private final NewGrowthViewModel growthViewModel;
    private boolean hasPackagesNewLoaderShown;
    public HotelEventsUtil hotelEventUtil;

    @NotNull
    private final HotelLauncher hotelLauncher;

    @NotNull
    private final IHotelThematicSearchCriteriaHandler hotelThematicSearchCriteriaHandler;

    @NotNull
    private final HotelTracking hotelTracking;

    @NotNull
    private final InterfaceC74584p httpClientProvider;

    /* renamed from: isBexColors$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isBexColors;
    private boolean isFilteredSearch;

    /* renamed from: isMapLoadingStateEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isMapLoadingStateEnabled;
    private boolean isPUTLogged;
    private boolean isParamsChangedOnDetailsPage;

    /* renamed from: isPrefetchSearchExperimentEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isPrefetchSearchExperimentEnabled;
    private boolean isStepIndicatorEmpty;

    /* renamed from: isStreamingSearchExperimentEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isStreamingSearchExperimentEnabled;

    /* renamed from: isThematicSearchPostMVPVariantEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isThematicSearchPostMVPVariantEnabled;

    @NotNull
    private LineOfBusiness lineOfBusiness;

    @NotNull
    private final InterfaceC5597e0<LodgingPropertiesInputState> listInputState;

    @NotNull
    private PaginationInput listPaginationInput;

    @NotNull
    private final LocaleProvider localeProvider;

    @NotNull
    private final C78332b<SuggestionV4> locationParamsSubject;

    @NotNull
    private final InterfaceC53449i1<LodgingPlaybackMode> lodgingPlaybackMode;

    @NotNull
    private final String mapOverlayLoadingText;

    @NotNull
    private final HSRMapTrackingHelper mapTrackingHelper;

    @NotNull
    private final MesoEventCollectorDataSource mesoEventCollectorDataSource;

    @NotNull
    private final AbstractC4088e0<Event<TripsAction>> navigateToTrips;

    @NotNull
    private final C78332b<Unit> networkErrorSubject;
    private Pair<EGLatLng, Bounds> pendingFilterSearchMapData;
    private SelectedValueInput previousSelectedCategory;

    @NotNull
    private final PrivacyTrackingAllowedProvider privacyTrackingAllowedProvider;

    @NotNull
    private final ProductFlavourFeatureConfig productFlavourFeatureConfig;

    @NotNull
    private final ArrayList<String> propertySearchTraceIds;

    @NotNull
    private final QualtricsSurvey qualtrics;
    private String regionSearch;
    private boolean removeUpsellingCriteriaFromNextSetOfParams;

    @NotNull
    private final HotelResultsFunctionalityBehaviour resultsBehaviorHelper;

    @NotNull
    private final InterfaceC72640c0 rumTrackerProvider;

    @NotNull
    private final SearchFormHelper searchFormHelper;

    @NotNull
    private final SearchFormLogHelper searchFormLogHelper;

    @NotNull
    private final SearchFormParamsManager searchFormParamsManager;

    @NotNull
    private final C78332b<Unit> searchInProgressSubject;
    private boolean sessionIdChanged;

    @NotNull
    private final InterfaceC5625s0<MultiItemSessionInfo> sessionState;

    @NotNull
    private final HSRShareHelper shareHelper;

    @NotNull
    private final C72193c splitViewSlimBanner;

    @NotNull
    private final LodgingSRPKeyComponents srpKeyComponents;

    @NotNull
    private final StepIndicatorResponseAdapter stepIndicatorAdapter;

    @NotNull
    private final StepIndicatorRepository stepIndicatorRepository;
    private final StepIndicatorTracking stepIndicatorTracking;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final Function0<Unit> toggleSWP;

    @NotNull
    private final InterfaceC53449i1<LodgingToolbarData> toolbarState;

    @NotNull
    private final InterfaceC53449i1<TripsChangeSaveItemState> tripsChangeSaveItemState;

    @NotNull
    private final TripsNavUtils tripsNavUtils;

    @NotNull
    private final TripsNavigationEventProducer tripsNavigationEventProducer;

    @NotNull
    private final TripsViewDataHandler tripsViewDataHandler;

    @NotNull
    private final UDSDatePickerFactory udsDatePickerFactory;

    @NotNull
    private final LegacyUISPrimeProvider uisPrimeProvider;

    /* renamed from: useIconsSearchResultsToolbar$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy useIconsSearchResultsToolbar;

    @NotNull
    private final C78332b<HotelSearchParams> userLoginStateChanged;

    @NotNull
    private final UserState userState;

    @NotNull
    private final WebViewConfirmationUtilsSource webViewConfirmationUtils;
    public static final int $stable = 8;

    /* compiled from: HotelResultsViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[MarketingChannelTypeCode.values().length];
            try {
                iArr[MarketingChannelTypeCode.TRIVAGO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MarketingChannelTypeCode.TRIPADVISOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MarketingChannelTypeCode.GOOGLE_HA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ApiError.Code.values().length];
            try {
                iArr2[ApiError.Code.HOTEL_FILTER_NO_RESULTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ApiError.Code.HOTEL_MAP_SEARCH_NO_RESULTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ApiError.Code.HOTEL_SEARCH_NO_RESULTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ApiError.Code.HOTEL_PINNED_NOT_FOUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public /* synthetic */ HotelResultsViewModel(HotelSearchManager hotelSearchManager, WebViewConfirmationUtilsSource webViewConfirmationUtilsSource, EndpointProviderInterface endpointProviderInterface, AppTestingStateSource appTestingStateSource, HotelErrorTracking hotelErrorTracking, CalendarRules calendarRules, StringSource stringSource, TnLEvaluator tnLEvaluator, StepIndicatorRepository stepIndicatorRepository, StepIndicatorResponseAdapter stepIndicatorResponseAdapter, UserLoginStateChangeListener userLoginStateChangeListener, IHotelFavoritesCache iHotelFavoritesCache, HotelTracking hotelTracking, SearchTrackingHelper searchTrackingHelper, HSRMapTrackingHelper hSRMapTrackingHelper, InterfaceC74584p interfaceC74584p, HotelResultsFunctionalityBehaviour hotelResultsFunctionalityBehaviour, HotelLauncher hotelLauncher, PrivacyTrackingAllowedProvider privacyTrackingAllowedProvider, Map map, ExtensionProvider extensionProvider, TripsNavUtils tripsNavUtils, TripsNavigationEventProducer tripsNavigationEventProducer, TripsViewDataHandler tripsViewDataHandler, ProductFlavourFeatureConfig productFlavourFeatureConfig, StepIndicatorTracking stepIndicatorTracking, SearchFormHelper searchFormHelper, SearchFormParamsManager searchFormParamsManager, SearchFormLogHelper searchFormLogHelper, NewGrowthViewModel newGrowthViewModel, HSRShareHelper hSRShareHelper, InterfaceC72640c0 interfaceC72640c0, LodgingSRPKeyComponents lodgingSRPKeyComponents, LegacyUISPrimeProvider legacyUISPrimeProvider, DeviceTypeProvider deviceTypeProvider, MesoEventCollectorDataSource mesoEventCollectorDataSource, IHotelThematicSearchCriteriaHandler iHotelThematicSearchCriteriaHandler, LocaleProvider localeProvider, QualtricsSurvey qualtricsSurvey, BuildConfigProvider buildConfigProvider, UserState userState, UDSDatePickerFactory uDSDatePickerFactory, CalendarTracking calendarTracking, CustomDateTitleProvider customDateTitleProvider, CoroutineContext coroutineContext, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(hotelSearchManager, webViewConfirmationUtilsSource, endpointProviderInterface, appTestingStateSource, hotelErrorTracking, calendarRules, stringSource, tnLEvaluator, stepIndicatorRepository, stepIndicatorResponseAdapter, userLoginStateChangeListener, iHotelFavoritesCache, hotelTracking, searchTrackingHelper, hSRMapTrackingHelper, interfaceC74584p, hotelResultsFunctionalityBehaviour, hotelLauncher, privacyTrackingAllowedProvider, map, (i14 & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? null : extensionProvider, tripsNavUtils, tripsNavigationEventProducer, tripsViewDataHandler, productFlavourFeatureConfig, (i14 & 33554432) != 0 ? null : stepIndicatorTracking, searchFormHelper, searchFormParamsManager, searchFormLogHelper, newGrowthViewModel, hSRShareHelper, interfaceC72640c0, lodgingSRPKeyComponents, legacyUISPrimeProvider, deviceTypeProvider, mesoEventCollectorDataSource, iHotelThematicSearchCriteriaHandler, localeProvider, qualtricsSurvey, buildConfigProvider, userState, uDSDatePickerFactory, calendarTracking, customDateTitleProvider, coroutineContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$11(HotelResultsViewModel hotelResultsViewModel, SuggestionV4 suggestionV4) {
        HotelSearchParams cachedParams;
        SuggestionV4 suggestion;
        SuggestionV4 suggestion2;
        SuggestionV4 suggestion3;
        if (!hotelResultsViewModel.isThematicSearchPostMVPVariantEnabled()) {
            hotelResultsViewModel.removeThematicSearchCriteriaIfPresent();
        }
        HotelSearchParams.Builder builderNewParamBuilderFromParams = hotelResultsViewModel.newParamBuilderFromParams(hotelResultsViewModel.getCachedParams(), true);
        SuggestionV4 suggestionV4Copy = suggestionV4.copy();
        HotelSearchParams cachedParams2 = hotelResultsViewModel.getCachedParams();
        String str = null;
        suggestionV4Copy.filteredHotelId = (cachedParams2 == null || (suggestion3 = cachedParams2.getSuggestion()) == null) ? null : suggestion3.filteredHotelId;
        suggestionV4Copy.hotelId = (suggestionV4.isSearchThisArea || (cachedParams = hotelResultsViewModel.getCachedParams()) == null || (suggestion = cachedParams.getSuggestion()) == null) ? null : suggestion.hotelId;
        HotelSearchParams cachedParams3 = hotelResultsViewModel.getCachedParams();
        if (cachedParams3 != null && (suggestion2 = cachedParams3.getSuggestion()) != null) {
            str = suggestion2.type;
        }
        suggestionV4Copy.type = str;
        doSearch$default(hotelResultsViewModel, builderNewParamBuilderFromParams.destination(suggestionV4Copy).build(), false, true, 2, null);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$12(HotelResultsViewModel hotelResultsViewModel, HotelStayDates hotelStayDates) {
        LocalDate startDate = hotelStayDates.getStartDate();
        BaseSearchParams.Builder builderEndDate = hotelResultsViewModel.newParamBuilderFromParams(hotelResultsViewModel.getCachedParams(), true).isDatelessSearchAllowed(hotelResultsViewModel.productFlavourFeatureConfig.shouldAllowDateless()).startDate(startDate).endDate(hotelStayDates.getEndDate());
        Intrinsics.m123813h(builderEndDate, "null cannot be cast to non-null type com.expedia.bookings.data.hotels.HotelSearchParams.Builder");
        doSearch$default(hotelResultsViewModel, ((HotelSearchParams.Builder) builderEndDate).build(), false, false, 6, null);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$9(HotelResultsViewModel hotelResultsViewModel, HotelSearchParams hotelSearchParams) {
        Intrinsics.m123812g(hotelSearchParams);
        doSearch$default(hotelResultsViewModel, hotelSearchParams, hotelResultsViewModel.shouldTriggerNewSearch(hotelResultsViewModel.getCachedParams(), hotelSearchParams), false, 4, null);
        return Unit.f159932a;
    }

    private final void addSelectionsToParams(HotelSearchParams params, Set<SelectedValueInput> selections) {
        ShoppingSearchCriteriaInput filterCriteria = params.getFilterCriteria();
        if (filterCriteria == null) {
            filterCriteria = new ShoppingSearchCriteriaInput(null, null, null, null, null, 31, null);
        }
        params.setFilterCriteria(filterCriteria);
        ShoppingSearchCriteriaInput filterCriteria2 = params.getFilterCriteria();
        params.setFilterCriteria(filterCriteria2 != null ? ShoppingSearchCriteriaInput.m150476b(filterCriteria2, null, null, null, null, AbstractC46506w0.INSTANCE.m146519c(CollectionsKt.m123352q1(selections)), 15, null) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean blockingDividedFetchEnabled_delegate$lambda$8(HotelResultsViewModel hotelResultsViewModel) {
        return TnLEvaluator.DefaultImpls.isVariant$default(hotelResultsViewModel.tnLEvaluator, TnLMVTValue.LODGING_BLOCK_DIVIDED_FETCH, false, 2, null);
    }

    private final List<SelectedValueInput> checkForPets(List<SelectedValueInput> list) {
        if (!isVrBrand()) {
            return list;
        }
        if (list != null) {
            List<SelectedValueInput> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                for (SelectedValueInput selectedValueInput : list2) {
                    if (Intrinsics.m123810e(selectedValueInput.getId(), "house_rules_group") && Intrinsics.m123810e(selectedValueInput.getValue(), "pets_allowed")) {
                        return list;
                    }
                }
            }
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            SelectedValueInput selectedValueInput2 = (SelectedValueInput) obj;
            if (!Intrinsics.m123810e(selectedValueInput2.getId(), Constants.HOTEL_FILTER_AMENITIES_KEY) || !Intrinsics.m123810e(selectedValueInput2.getValue(), "PETS")) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final void doSearch(HotelSearchParams params, boolean isNewSearch, boolean isFromMap) {
        HotelSearchParams hotelSearchParamsBuild;
        this.searchFormLogHelper.logSearchParams("doSearch", params);
        if (params.getStartIndex() == 0) {
            this.searchInProgressSubject.onNext(Unit.f159932a);
            updatePaginationInput(0, isFromMap);
        }
        if (this.removeUpsellingCriteriaFromNextSetOfParams) {
            this.removeUpsellingCriteriaFromNextSetOfParams = false;
            ShoppingSearchCriteriaInput shoppingSearchCriteriaInputRemoveUpsellToastCriteria = HotelSearchParamsGraphQLExtensionsKt.removeUpsellToastCriteria(params);
            if (shoppingSearchCriteriaInputRemoveUpsellToastCriteria != null && (hotelSearchParamsBuild = newParamBuilderFromParams(params, true).filterCriteria(shoppingSearchCriteriaInputRemoveUpsellToastCriteria).build()) != null) {
                params = hotelSearchParamsBuild;
            }
        }
        updateValuesFromParam(params, isNewSearch);
        getSearchTrackingHelper().markAPICallMade();
        BaseHotelResultsViewModel.makeStepIndicatorCall$default(this, null, 1, null);
        getHotelSearchManager().doSearch(params, this.sessionState.getValue());
    }

    public static /* synthetic */ void doSearch$default(HotelResultsViewModel hotelResultsViewModel, HotelSearchParams hotelSearchParams, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        if ((i14 & 4) != 0) {
            z15 = false;
        }
        hotelResultsViewModel.doSearch(hotelSearchParams, z14, z15);
    }

    private final ShoppingSearchCriteriaInput evalAndClearFilters(HotelSearchParams oldParams) {
        ShoppingSearchCriteriaInput filterCriteria = oldParams.getFilterCriteria();
        return (filterCriteria != null && hasAppliedFilters(filterCriteria) && this.tnLEvaluator.isVariantOne(TnLMVTValue.VRBO_FILTER_PERSISTENCE_ON_DESTINATION_CHANGE, true)) ? new ShoppingSearchCriteriaInput(null, null, null, null, null, 31, null) : oldParams.getFilterCriteria();
    }

    private final Pair<Integer, String> getAppliedFilterCountAndText(ShoppingSortAndFilters data) {
        ShoppingSortAndFilters.RevealAction1 revealAction;
        ShoppingSortAndFilters.OnShoppingSortAndFilterDialogContainer filterDialogContainer = getFilterDialogContainer(data);
        UiFloatingActionButton uiFloatingActionButton = (filterDialogContainer == null || (revealAction = filterDialogContainer.getRevealAction()) == null) ? null : revealAction.getUiFloatingActionButton();
        return new Pair<>(uiFloatingActionButton != null ? uiFloatingActionButton.getBadge() : null, uiFloatingActionButton != null ? uiFloatingActionButton.getPrimary() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCancelFun$lambda$34(HotelResultsViewModel hotelResultsViewModel) {
        hotelResultsViewModel.resultsBehaviorHelper.navigateToPackagesSearchScreen();
        C78332b<Unit> showHotelSearchViewObservable = hotelResultsViewModel.getShowHotelSearchViewObservable();
        Unit unit = Unit.f159932a;
        showHotelSearchViewObservable.onNext(unit);
        return unit;
    }

    private final SuggestionV4 getDestinationFromSearchByNameFilter(ShoppingSearchCriteriaInput criteriaInput, SuggestionV4 suggestion) {
        SearchByHotelNameData value;
        SelectedValueInput selectedValueInput;
        SuggestionV4 suggestionV4Copy;
        SuggestionV4 suggestionV4Copy2;
        Object next;
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
        if (suggestion == null) {
            HotelSearchParams searchParams = getSearchParams();
            suggestion = searchParams != null ? searchParams.getSuggestion() : null;
        }
        Optional<SearchByHotelNameData> optionalM246049e = getHotelSearchManager().getSearchByHotelNameFilterDestinationHolder().m246049e();
        if (optionalM246049e == null || (value = optionalM246049e.getValue()) == null) {
            return suggestion;
        }
        List<SelectedValueInput> listM146515a = (criteriaInput == null || (abstractC46506w0M150482g = criteriaInput.m150482g()) == null) ? null : abstractC46506w0M150482g.m146515a();
        if (listM146515a != null) {
            Iterator<T> it = listM146515a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((SelectedValueInput) next).getId(), value.getFieldId())) {
                    break;
                }
            }
            selectedValueInput = (SelectedValueInput) next;
        } else {
            selectedValueInput = null;
        }
        if (Intrinsics.m123810e(selectedValueInput != null ? selectedValueInput.getValue() : null, value.getDestination().regionNames.shortName)) {
            if (suggestion == null || (suggestionV4Copy2 = suggestion.copy()) == null) {
                return null;
            }
            suggestionV4Copy2.filteredHotelId = value.getDestination().hotelId;
            return suggestionV4Copy2;
        }
        getHotelSearchManager().getSearchByHotelNameFilterDestinationHolder().onNext(new Optional<>(null));
        if (suggestion == null || (suggestionV4Copy = suggestion.copy()) == null) {
            return null;
        }
        suggestionV4Copy.filteredHotelId = null;
        return suggestionV4Copy;
    }

    public static /* synthetic */ SuggestionV4 getDestinationFromSearchByNameFilter$default(HotelResultsViewModel hotelResultsViewModel, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, SuggestionV4 suggestionV4, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            suggestionV4 = null;
        }
        return hotelResultsViewModel.getDestinationFromSearchByNameFilter(shoppingSearchCriteriaInput, suggestionV4);
    }

    private final SuggestionV4 getDestinationFromSearchByNameFilterId(ShoppingSearchCriteriaInput criteriaInput, SuggestionV4 suggestion) {
        SuggestionV4 suggestionV4Copy;
        Object next;
        String value = null;
        if (!TnLEvaluator.DefaultImpls.isVariantOne$default(this.tnLEvaluator, TnLMVTValue.FILTERS_SUI_TYPEAHEAD_MIGRATION_FEATURE_GATE, false, 2, null)) {
            return getDestinationFromSearchByNameFilter(criteriaInput, suggestion);
        }
        if (suggestion == null) {
            HotelSearchParams searchParams = getSearchParams();
            suggestion = searchParams != null ? searchParams.getSuggestion() : null;
        }
        if (suggestion == null || (suggestionV4Copy = suggestion.copy()) == null) {
            return null;
        }
        List<SelectedValueInput> listM146515a = criteriaInput.m150482g().m146515a();
        if (listM146515a != null) {
            Iterator<T> it = listM146515a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((SelectedValueInput) next).getId(), "hotelId")) {
                    break;
                }
            }
            SelectedValueInput selectedValueInput = (SelectedValueInput) next;
            if (selectedValueInput != null) {
                value = selectedValueInput.getValue();
            }
        }
        suggestionV4Copy.filteredHotelId = value;
        return suggestionV4Copy;
    }

    public static /* synthetic */ SuggestionV4 getDestinationFromSearchByNameFilterId$default(HotelResultsViewModel hotelResultsViewModel, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, SuggestionV4 suggestionV4, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            suggestionV4 = null;
        }
        return hotelResultsViewModel.getDestinationFromSearchByNameFilterId(shoppingSearchCriteriaInput, suggestionV4);
    }

    private final List<SelectedValueInput> getFilterCriteriaSelectionsWithoutPet(HotelSearchParams newParams) {
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
        List<SelectedValueInput> listM146515a;
        ShoppingSearchCriteriaInput filterCriteria = newParams.getFilterCriteria();
        if (filterCriteria == null || (abstractC46506w0M150482g = filterCriteria.m150482g()) == null || (listM146515a = abstractC46506w0M150482g.m146515a()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM146515a) {
            SelectedValueInput selectedValueInput = (SelectedValueInput) obj;
            if (Intrinsics.m123810e(selectedValueInput.getId(), "regionId")) {
                String value = selectedValueInput.getValue();
                SuggestionV4 destination = newParams.getDestination();
                if (!Intrinsics.m123810e(value, destination != null ? destination.gaiaId : null)) {
                }
            }
            arrayList.add(obj);
        }
        return arrayList;
    }

    private final ShoppingSortAndFilters.OnShoppingSortAndFilterDialogContainer getFilterDialogContainer(ShoppingSortAndFilters sortAndFilter) {
        List<ShoppingSortAndFilters.Container> listM275027d;
        Object next;
        if (sortAndFilter == null || (listM275027d = sortAndFilter.m275027d()) == null) {
            return null;
        }
        Iterator<T> it = listM275027d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            ShoppingSortAndFilters.OnShoppingSortAndFilterDialogContainer onShoppingSortAndFilterDialogContainer = ((ShoppingSortAndFilters.Container) next).getOnShoppingSortAndFilterDialogContainer();
            if ((onShoppingSortAndFilterDialogContainer != null ? onShoppingSortAndFilterDialogContainer.getView() : null) == dl3.f189875i) {
                break;
            }
        }
        ShoppingSortAndFilters.Container container = (ShoppingSortAndFilters.Container) next;
        if (container != null) {
            return container.getOnShoppingSortAndFilterDialogContainer();
        }
        return null;
    }

    private final List<String> getKeyComponents() {
        return getFromPackages() ? PackagesSRPKeyComponents.INSTANCE.getComponentsIds() : this.srpKeyComponents.getComponentsIds();
    }

    private final InterfaceC5604i<LodgingPropertiesInputState> getMapInputStateFlow() {
        final InterfaceC5597e0<LodgingPropertiesInputState> interfaceC5597e0 = this.listInputState;
        if (!getBlockingDividedFetchEnabled()) {
            interfaceC5597e0 = null;
        }
        return interfaceC5597e0 != null ? new InterfaceC5604i<LodgingPropertiesInputState>() { // from class: com.expedia.hotels.searchresults.HotelResultsViewModel$getMapInputStateFlow$$inlined$mapNotNull$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.hotels.searchresults.HotelResultsViewModel$getMapInputStateFlow$$inlined$mapNotNull$1$2 */
            public static final class C156302<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ HotelResultsViewModel this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.hotels.searchresults.HotelResultsViewModel$getMapInputStateFlow$$inlined$mapNotNull$1$2", m123675f = "HotelResultsViewModel.kt", m123676l = {56}, m123677m = "emit")
                /* renamed from: com.expedia.hotels.searchresults.HotelResultsViewModel$getMapInputStateFlow$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C156302.this.emit(null, this);
                    }
                }

                public C156302(InterfaceC5606j interfaceC5606j, HotelResultsViewModel hotelResultsViewModel) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = hotelResultsViewModel;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.expedia.hotels.searchresults.HotelResultsViewModel$getMapInputStateFlow$$inlined$mapNotNull$1.C156302.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.expedia.hotels.searchresults.HotelResultsViewModel$getMapInputStateFlow$$inlined$mapNotNull$1$2$1 r0 = (com.expedia.hotels.searchresults.HotelResultsViewModel$getMapInputStateFlow$$inlined$mapNotNull$1.C156302.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.hotels.searchresults.HotelResultsViewModel$getMapInputStateFlow$$inlined$mapNotNull$1$2$1 r0 = new com.expedia.hotels.searchresults.HotelResultsViewModel$getMapInputStateFlow$$inlined$mapNotNull$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r7)
                        goto L59
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.ResultKt.m122984b(r7)
                        aw3.j r7 = r5.$this_unsafeFlow
                        td2.b r6 = (td2.LodgingPropertiesInputState) r6
                        com.expedia.hotels.searchresults.HotelResultsViewModel r2 = r5.this$0
                        com.expedia.bookings.platformfeatures.LineOfBusiness r2 = r2.getLineOfBusiness()
                        com.expedia.hotels.searchresults.HotelResultsViewModel r4 = r5.this$0
                        com.expedia.bookings.data.hotels.HotelSearchParams r4 = r4.getSearchParams()
                        com.expedia.hotels.searchresults.HotelResultsViewModel r5 = r5.this$0
                        com.expedia.bookings.androidcommon.utils.HotelSettingsProvider r5 = r5.hotelSettingProvider()
                        td2.b r5 = com.expedia.hotels.searchresults.HotelResultsViewModelKt.convertForMaps(r6, r2, r4, r5)
                        if (r5 == 0) goto L59
                        r0.label = r3
                        java.lang.Object r5 = r7.emit(r5, r0)
                        if (r5 != r1) goto L59
                        return r1
                    L59:
                        kotlin.Unit r5 = kotlin.Unit.f159932a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.searchresults.HotelResultsViewModel$getMapInputStateFlow$$inlined$mapNotNull$1.C156302.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super LodgingPropertiesInputState> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5597e0.collect(new C156302(interfaceC5606j, this), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        } : this.listInputState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit getNewCalendar$lambda$20(Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, HotelResultsViewModel hotelResultsViewModel, Object obj) {
        Intrinsics.m123813h(obj, "null cannot be cast to non-null type androidx.core.util.Pair<*, *>");
        C42822e c42822e = (C42822e) obj;
        Long l14 = (Long) c42822e.f170659a;
        Long l15 = (Long) c42822e.f170660b;
        boolean z14 = false;
        boolean z15 = (l14 == null || l15 == null) ? false : true;
        if (l14 == null && l15 == null) {
            z14 = true;
        }
        if (z15 || z14) {
            LocalDate localDate = l14 != null ? new LocalDate(l14.longValue(), DateTimeZone.UTC) : null;
            LocalDate localDate2 = l15 != null ? new LocalDate(l15.longValue(), DateTimeZone.UTC) : null;
            if (!Intrinsics.m123810e(l14, objectRef.f160328d) || !Intrinsics.m123810e(l15, objectRef2.f160328d)) {
                if (Intrinsics.m123810e(localDate, localDate2)) {
                    localDate2 = localDate2 != null ? localDate2.plusDays(1) : null;
                }
                hotelResultsViewModel.dateChangedParamsSubject.onNext(new HotelStayDates(localDate, localDate2));
            }
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PackagesErrorAction getPackagesErrorAction(ApiError.Code code) {
        int i14 = code == null ? -1 : WhenMappings.$EnumSwitchMapping$1[code.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? PackagesErrorAction.GO_TO_SEARCH : PackagesErrorAction.HOTEL_PINNED_NOT_FOUND : PackagesErrorAction.HOTEL_SEARCH_NO_RESULTS : PackagesErrorAction.HOTEL_MAP_SEARCH_NO_RESULTS : PackagesErrorAction.HOTEL_FILTER_NO_RESULTS;
    }

    private final boolean getPetsAllowance(HotelSearchParams newParams, SelectedValueInput petsSelectItem) {
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
        List<SelectedValueInput> listM146515a;
        ShoppingSearchCriteriaInput filterCriteria = newParams.getFilterCriteria();
        boolean z14 = false;
        if (filterCriteria != null && (abstractC46506w0M150482g = filterCriteria.m150482g()) != null && (listM146515a = abstractC46506w0M150482g.m146515a()) != null) {
            for (SelectedValueInput selectedValueInput : listM146515a) {
                if (Intrinsics.m123810e(selectedValueInput.getId(), petsSelectItem.getId()) && Intrinsics.m123810e(selectedValueInput.getValue(), petsSelectItem.getValue())) {
                    z14 = true;
                }
            }
        }
        return z14;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getRetryFun$lambda$35(HotelResultsViewModel hotelResultsViewModel) {
        HotelSearchParams cachedParams = hotelResultsViewModel.getCachedParams();
        if (cachedParams != null) {
            doSearch$default(hotelResultsViewModel, cachedParams, false, false, 4, null);
            hotelResultsViewModel.refreshMap();
        }
        return Unit.f159932a;
    }

    private final AbstractC78634e getSearchBatching() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.SHARED_UI_BATCHING_SRP, false, 2, null) ? new AbstractC78634e.Key(HotelBatchingConstantsKt.LODGING_SEARCH) : AbstractC78634e.b.f322201b;
    }

    private final SearchContextInput getSearchContext(HotelSearchParams hotelSearchParams) {
        LocalDate startDate = hotelSearchParams.getStartDate();
        DateInput dateInput = startDate != null ? LocalDateGraphQLExtensionKt.toDateInput(startDate) : null;
        LocalDate endDate = hotelSearchParams.getEndDate();
        DateInput dateInput2 = endDate != null ? LocalDateGraphQLExtensionKt.toDateInput(endDate) : null;
        DateRangeInput dateRangeInput = (dateInput == null || dateInput2 == null) ? null : new DateRangeInput(dateInput2, dateInput);
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new SearchContextInput(companion.m146519c(dateRangeInput), companion.m146519c(HotelGraphQLSearchExtensionsKt.toDestinationInput$default(hotelSearchParams.getSuggestion(), false, 1, null)));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean hasAppliedFilters(md0.ShoppingSearchCriteriaInput r6) {
        /*
            r5 = this;
            ma.w0 r5 = r6.m150481f()
            java.lang.Object r5 = r5.m146515a()
            r0 = 1
            r1 = 0
            if (r5 == 0) goto Le
            r5 = r0
            goto Lf
        Le:
            r5 = r1
        Lf:
            ma.w0 r6 = r6.m150482g()
            java.lang.Object r6 = r6.m146515a()
            java.util.List r6 = (java.util.List) r6
            if (r6 == 0) goto L62
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            boolean r2 = r6 instanceof java.util.Collection
            if (r2 == 0) goto L2b
            r2 = r6
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L2b
            goto L62
        L2b:
            java.util.Iterator r6 = r6.iterator()
        L2f:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L62
            java.lang.Object r2 = r6.next()
            md0.t93 r2 = (md0.SelectedValueInput) r2
            com.expedia.bookings.data.BaseHotelFilterOptions$Selections r3 = com.expedia.bookings.data.BaseHotelFilterOptions.Selections.HOUSE_RULES_GROUP_PETS_ALLOWED
            md0.t93 r3 = r3.getItem()
            boolean r3 = kotlin.jvm.internal.Intrinsics.m123810e(r2, r3)
            if (r3 != 0) goto L2f
            java.lang.String r3 = r2.getId()
            java.lang.String r4 = "searchId"
            boolean r3 = kotlin.jvm.internal.Intrinsics.m123810e(r3, r4)
            if (r3 != 0) goto L2f
            java.lang.String r2 = r2.getId()
            java.lang.String r3 = "useRewards"
            boolean r2 = kotlin.jvm.internal.Intrinsics.m123810e(r2, r3)
            if (r2 != 0) goto L2f
            r6 = r0
            goto L63
        L62:
            r6 = r1
        L63:
            if (r5 != 0) goto L69
            if (r6 == 0) goto L68
            goto L69
        L68:
            return r1
        L69:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.searchresults.HotelResultsViewModel.hasAppliedFilters(md0.ge3):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isBexColors_delegate$lambda$7(HotelResultsViewModel hotelResultsViewModel) {
        return hotelResultsViewModel.searchFormHelper.isRecentSearchOnLobSelectorEnabled();
    }

    private final boolean isDatesChanged(PropertySearchCriteriaInput prevParams, PropertySearchCriteriaInput newParams) {
        PrimaryPropertyCriteriaInput primary;
        AbstractC46506w0<FlexibleSearchCriteriaInput> abstractC46506w0M153517e;
        PrimaryPropertyCriteriaInput primary2;
        AbstractC46506w0<PropertyDateRangeInput> abstractC46506w0M153515c;
        PropertyDateRangeInput propertyDateRangeInputM146515a;
        PrimaryPropertyCriteriaInput primary3;
        AbstractC46506w0<PropertyDateRangeInput> abstractC46506w0M153515c2;
        PropertyDateRangeInput propertyDateRangeInputM146515a2;
        if (prevParams == null && newParams != null) {
            return true;
        }
        if (newParams == null) {
            return false;
        }
        FlexibleSearchCriteriaInput flexibleSearchCriteriaInputM146515a = null;
        DateInput checkInDate = (prevParams == null || (primary3 = prevParams.getPrimary()) == null || (abstractC46506w0M153515c2 = primary3.m153515c()) == null || (propertyDateRangeInputM146515a2 = abstractC46506w0M153515c2.m146515a()) == null) ? null : propertyDateRangeInputM146515a2.getCheckInDate();
        DateInput checkOutDate = (prevParams == null || (primary2 = prevParams.getPrimary()) == null || (abstractC46506w0M153515c = primary2.m153515c()) == null || (propertyDateRangeInputM146515a = abstractC46506w0M153515c.m146515a()) == null) ? null : propertyDateRangeInputM146515a.getCheckOutDate();
        PropertyDateRangeInput propertyDateRangeInputM146515a3 = newParams.getPrimary().m153515c().m146515a();
        DateInput checkInDate2 = propertyDateRangeInputM146515a3 != null ? propertyDateRangeInputM146515a3.getCheckInDate() : null;
        PropertyDateRangeInput propertyDateRangeInputM146515a4 = newParams.getPrimary().m153515c().m146515a();
        DateInput checkOutDate2 = propertyDateRangeInputM146515a4 != null ? propertyDateRangeInputM146515a4.getCheckOutDate() : null;
        if (prevParams != null && (primary = prevParams.getPrimary()) != null && (abstractC46506w0M153517e = primary.m153517e()) != null) {
            flexibleSearchCriteriaInputM146515a = abstractC46506w0M153517e.m146515a();
        }
        return (Intrinsics.m123810e(checkInDate, checkInDate2) && Intrinsics.m123810e(checkOutDate, checkOutDate2) && Intrinsics.m123810e(flexibleSearchCriteriaInputM146515a, newParams.getPrimary().m153517e().m146515a())) ? false : true;
    }

    private final boolean isFilteredSearch(HotelSearchParams params) {
        HotelFilterOptions filterOptions = params.getFilterOptions();
        return ((filterOptions == null || !filterOptions.isEmpty()) && params.getFilterOptions() != null) || !(params.getFilterCriteria() == null || Intrinsics.m123810e(params.getFilterCriteria(), new ShoppingSearchCriteriaInput(null, null, null, null, null, 31, null)));
    }

    private final boolean isInvalidatedDate(PropertySearchCriteriaInput newParams) {
        AbstractC46506w0<ShoppingSearchCriteriaInput> abstractC46506w0M161537d;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a;
        AbstractC46506w0<List<BooleanValueInput>> abstractC46506w0M150478c;
        List<BooleanValueInput> listM146515a;
        Object next;
        if (newParams == null || (abstractC46506w0M161537d = newParams.m161537d()) == null || (shoppingSearchCriteriaInputM146515a = abstractC46506w0M161537d.m146515a()) == null || (abstractC46506w0M150478c = shoppingSearchCriteriaInputM146515a.m150478c()) == null || (listM146515a = abstractC46506w0M150478c.m146515a()) == null) {
            return false;
        }
        Iterator<T> it = listM146515a.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((BooleanValueInput) next).getId(), BaseHotelFilterOptions.SEARCH_CRITERIA_IS_INVALIDATE_DATE_KEY)) {
                break;
            }
        }
        BooleanValueInput booleanValueInput = (BooleanValueInput) next;
        if (booleanValueInput != null) {
            return booleanValueInput.getValue();
        }
        return false;
    }

    private final boolean isLocationChanged(PropertySearchCriteriaInput prevParams, PropertySearchCriteriaInput newParams) {
        AbstractC46506w0<CoordinatesInput> abstractC46506w0M147215c;
        AbstractC46506w0<String> abstractC46506w0M147220h;
        PrimaryPropertyCriteriaInput primary;
        if (prevParams == null && newParams != null) {
            return true;
        }
        if (newParams == null) {
            return false;
        }
        CoordinatesInput coordinatesInputM146515a = null;
        DestinationInput destination = (prevParams == null || (primary = prevParams.getPrimary()) == null) ? null : primary.getDestination();
        DestinationInput destination2 = newParams.getPrimary().getDestination();
        boolean zM123810e = Intrinsics.m123810e(StringExtKt.nullIfBlank((destination == null || (abstractC46506w0M147220h = destination.m147220h()) == null) ? null : abstractC46506w0M147220h.m146515a()), StringExtKt.nullIfBlank(destination2.m147220h().m146515a()));
        if (destination != null && (abstractC46506w0M147215c = destination.m147215c()) != null) {
            coordinatesInputM146515a = abstractC46506w0M147215c.m146515a();
        }
        return (zM123810e && Intrinsics.m123810e(coordinatesInputM146515a, destination2.m147215c().m146515a())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isMapLoadingStateEnabled_delegate$lambda$4(HotelResultsViewModel hotelResultsViewModel) {
        return TnLEvaluator.DefaultImpls.isVariant$default(hotelResultsViewModel.tnLEvaluator, TnLMVTValue.LOADING_STATE_ON_SRP_MAP_CARD, false, 2, null);
    }

    private final boolean isMetaOrSEMChannelDefaultDatesSearch(HotelSearchParams params) {
        MarketingChannelTypeCode next;
        String metaDistributionPartnersDetails;
        String tripAdvisorMarketingDetails;
        String metaDistributionPartnersDetails2;
        Iterator<MarketingChannelTypeCode> it = MarketingChannelTypeCode.getEntries().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            MarketingChannelTypeCode marketingChannelTypeCode = next;
            if (params != null) {
                int code = marketingChannelTypeCode.getCode();
                Integer marketingChannelTypeCode2 = params.getMarketingChannelTypeCode();
                if (marketingChannelTypeCode2 != null && code == marketingChannelTypeCode2.intValue()) {
                    break;
                }
            }
        }
        MarketingChannelTypeCode marketingChannelTypeCode3 = next;
        if (marketingChannelTypeCode3 == null) {
            return (params != null ? params.getSearchEngineMarketingCodeId() : null) != null;
        }
        int i14 = WhenMappings.$EnumSwitchMapping$0[marketingChannelTypeCode3.ordinal()];
        if (i14 == 1) {
            return (params == null || (metaDistributionPartnersDetails = params.getMetaDistributionPartnersDetails()) == null || !StringsKt.m130301U(metaDistributionPartnersDetails, "defdate=1", false, 2, null)) ? false : true;
        }
        if (i14 == 2) {
            return (params == null || (tripAdvisorMarketingDetails = params.getTripAdvisorMarketingDetails()) == null || !StringsKt.m130301U(tripAdvisorMarketingDetails, "defdate.1", false, 2, null)) ? false : true;
        }
        if (i14 == 3) {
            return (params == null || (metaDistributionPartnersDetails2 = params.getMetaDistributionPartnersDetails()) == null || !StringsKt.m130301U(metaDistributionPartnersDetails2, "DDT", false, 2, null)) ? false : true;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final boolean isPetsFiltersChangedForPlayback(PropertySearchCriteriaInput prevParams, PropertySearchCriteriaInput newParams) {
        SelectedValueInput selectedValueInput;
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
        List<SelectedValueInput> listM146515a;
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g2;
        List<SelectedValueInput> listM146515a2;
        Object next;
        if (prevParams == null) {
            return true;
        }
        if (newParams == null || newParams.m161537d().m146515a() == null) {
            return false;
        }
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a = prevParams.m161537d().m146515a();
        Object obj = null;
        if (shoppingSearchCriteriaInputM146515a == null || (abstractC46506w0M150482g2 = shoppingSearchCriteriaInputM146515a.m150482g()) == null || (listM146515a2 = abstractC46506w0M150482g2.m146515a()) == null) {
            selectedValueInput = null;
        } else {
            Iterator<T> it = listM146515a2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                SelectedValueInput selectedValueInput2 = (SelectedValueInput) next;
                String id4 = selectedValueInput2.getId();
                BaseHotelFilterOptions.Selections selections = BaseHotelFilterOptions.Selections.HOUSE_RULES_GROUP_PETS_ALLOWED;
                if (Intrinsics.m123810e(id4, selections.getItem().getId()) && Intrinsics.m123810e(selectedValueInput2.getValue(), selections.getItem().getValue())) {
                    break;
                }
            }
            selectedValueInput = (SelectedValueInput) next;
        }
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a2 = newParams.m161537d().m146515a();
        if (shoppingSearchCriteriaInputM146515a2 != null && (abstractC46506w0M150482g = shoppingSearchCriteriaInputM146515a2.m150482g()) != null && (listM146515a = abstractC46506w0M150482g.m146515a()) != null) {
            Iterator<T> it4 = listM146515a.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                Object next2 = it4.next();
                SelectedValueInput selectedValueInput3 = (SelectedValueInput) next2;
                String id5 = selectedValueInput3.getId();
                BaseHotelFilterOptions.Selections selections2 = BaseHotelFilterOptions.Selections.HOUSE_RULES_GROUP_PETS_ALLOWED;
                if (Intrinsics.m123810e(id5, selections2.getItem().getId()) && Intrinsics.m123810e(selectedValueInput3.getValue(), selections2.getItem().getValue())) {
                    obj = next2;
                    break;
                }
            }
            obj = (SelectedValueInput) obj;
        }
        return true ^ Intrinsics.m123810e(selectedValueInput, obj);
    }

    private final boolean isPlaybackAutoExpandEnabled() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.AUTO_EXPAND_SEARCH_FORM_FOR_DEFAULT_DATE_META_SEARCH_TRAFFIC, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isPrefetchSearchExperimentEnabled_delegate$lambda$5(HotelResultsViewModel hotelResultsViewModel) {
        return hotelResultsViewModel.tnLEvaluator.isVariant(TnLMVTValue.LODGING_SRP_PRE_FETCHING, true) || hotelResultsViewModel.tnLEvaluator.isVariant(TnLMVTValue.LODGING_SRP_PRE_FETCHING_VRBO, true);
    }

    private final boolean isRoomsChanged(PropertySearchCriteriaInput prevParams, PropertySearchCriteriaInput newParams) {
        PrimaryPropertyCriteriaInput primary;
        PrimaryPropertyCriteriaInput primary2;
        List<RoomInput> listM153518f = null;
        List<RoomInput> listM153518f2 = (prevParams == null || (primary2 = prevParams.getPrimary()) == null) ? null : primary2.m153518f();
        if (newParams != null && (primary = newParams.getPrimary()) != null) {
            listM153518f = primary.m153518f();
        }
        return !Intrinsics.m123810e(listM153518f2, listM153518f);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String isShoppingDataValid(p813zj.ShoppingSortAndFilters r7) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.searchresults.HotelResultsViewModel.isShoppingDataValid(zj.cb):java.lang.String");
    }

    private final boolean isStreamingSearchExperimentEnabled() {
        return ((Boolean) this.isStreamingSearchExperimentEnabled.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isStreamingSearchExperimentEnabled_delegate$lambda$3(HotelResultsViewModel hotelResultsViewModel) {
        return TnLEvaluator.DefaultImpls.isVariant$default(hotelResultsViewModel.tnLEvaluator, TnLMVTValue.STREAMING_SEARCH_ON_LODGING_SRP_MAP, false, 2, null);
    }

    private final Boolean isSwPPointsApplied() {
        HotelSearchParams searchParams;
        HotelSearchResponse searchResponse = getHotelSearchManager().getSearchResponse();
        String shopWithPointsMessage = searchResponse != null ? searchResponse.getShopWithPointsMessage() : null;
        if (shopWithPointsMessage == null || StringsKt.m130339n0(shopWithPointsMessage) || (searchParams = getSearchParams()) == null) {
            return null;
        }
        return Boolean.valueOf(searchParams.getShopWithPoints());
    }

    private final boolean isThematicSearchPostMVPVariantEnabled() {
        return ((Boolean) this.isThematicSearchPostMVPVariantEnabled.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isThematicSearchPostMVPVariantEnabled_delegate$lambda$2(HotelResultsViewModel hotelResultsViewModel) {
        return TnLEvaluator.DefaultImpls.isVariant$default(hotelResultsViewModel.tnLEvaluator, TnLMVTValue.LODGING_SRP_THEMATIC_SEARCH_POST_MVP, false, 2, null);
    }

    private final void mergeFilterCriteriaSelections(List<SelectedValueInput> selections, HotelSearchParams params) {
        List<SelectedValueInput> listM123527n;
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
        List<SelectedValueInput> list = selections;
        ShoppingSearchCriteriaInput filterCriteria = params.getFilterCriteria();
        if (filterCriteria == null || (abstractC46506w0M150482g = filterCriteria.m150482g()) == null || (listM123527n = abstractC46506w0M150482g.m146515a()) == null) {
            listM123527n = C41063f.m123527n();
        }
        addSelectionsToParams(params, CollectionsKt.m123360u1(CollectionsKt.m123364w1(list, listM123527n)));
    }

    private final HotelSearchParams mergeFilters(HotelSearchParams newParams, HotelSearchParams oldParams) {
        HashSet<String> amenities;
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
        List<SelectedValueInput> listM146515a;
        Collection<? extends SelectedValueInput> collectionM123527n;
        HashSet<String> amenities2;
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g2;
        ShoppingSearchCriteriaInput filterCriteria;
        SuggestionV4 suggestion;
        SuggestionV4.RegionNames regionNames;
        SuggestionV4.RegionNames regionNames2 = newParams.getSuggestion().regionNames;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM150476b = null;
        arrayList = null;
        arrayList = null;
        ArrayList arrayList = null;
        boolean zM123810e = Intrinsics.m123810e(regionNames2 != null ? regionNames2.getAnyAvailableName() : null, (oldParams == null || (suggestion = oldParams.getSuggestion()) == null || (regionNames = suggestion.regionNames) == null) ? null : regionNames.getAnyAvailableName());
        if (oldParams != null && !zM123810e) {
            oldParams.setFilterCriteria(!isVrBrand() ? new ShoppingSearchCriteriaInput(null, null, null, null, null, 31, null) : evalAndClearFilters(oldParams));
        }
        SelectedValueInput item = BaseHotelFilterOptions.Selections.HOUSE_RULES_GROUP_PETS_ALLOWED.getItem();
        boolean petsAllowance = getPetsAllowance(newParams, item);
        List<SelectedValueInput> filterCriteriaSelectionsWithoutPet = getFilterCriteriaSelectionsWithoutPet(newParams);
        if (oldParams != null) {
            newParams.setShopWithPoints(oldParams.getShopWithPoints());
        }
        newParams.setFilterOptions(oldParams != null ? oldParams.getFilterOptions() : null);
        newParams.setFilterCriteria((oldParams == null || (filterCriteria = oldParams.getFilterCriteria()) == null) ? null : ShoppingSearchCriteriaInput.m150476b(filterCriteria, null, null, null, null, AbstractC46506w0.INSTANCE.m146519c(getFilterCriteriaSelectionsWithoutPet(oldParams)), 15, null));
        if (petsAllowance) {
            Set<SelectedValueInput> setM123632h = C41081x.m123632h(item);
            ShoppingSearchCriteriaInput filterCriteria2 = newParams.getFilterCriteria();
            if (filterCriteria2 == null || (abstractC46506w0M150482g2 = filterCriteria2.m150482g()) == null || (collectionM123527n = (List) abstractC46506w0M150482g2.m146515a()) == null) {
                collectionM123527n = C41063f.m123527n();
            }
            setM123632h.addAll(collectionM123527n);
            addSelectionsToParams(newParams, setM123632h);
            HotelFilterOptions filterOptions = newParams.getFilterOptions();
            if (filterOptions == null) {
                filterOptions = new HotelFilterOptions();
            }
            newParams.setFilterOptions(filterOptions);
            HotelFilterOptions filterOptions2 = newParams.getFilterOptions();
            if (filterOptions2 != null && (amenities2 = filterOptions2.getAmenities()) != null) {
                amenities2.add("PETS");
            }
        } else {
            ShoppingSearchCriteriaInput filterCriteria3 = newParams.getFilterCriteria();
            if (filterCriteria3 != null) {
                AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                ShoppingSearchCriteriaInput filterCriteria4 = newParams.getFilterCriteria();
                if (filterCriteria4 != null && (abstractC46506w0M150482g = filterCriteria4.m150482g()) != null && (listM146515a = abstractC46506w0M150482g.m146515a()) != null) {
                    arrayList = new ArrayList();
                    for (Object obj : listM146515a) {
                        SelectedValueInput selectedValueInput = (SelectedValueInput) obj;
                        if (!Intrinsics.m123810e(selectedValueInput.getId(), item.getId()) && !Intrinsics.m123810e(selectedValueInput.getValue(), item.getValue())) {
                            arrayList.add(obj);
                        }
                    }
                }
                shoppingSearchCriteriaInputM150476b = ShoppingSearchCriteriaInput.m150476b(filterCriteria3, null, null, null, null, companion.m146519c(checkForPets(arrayList)), 15, null);
            }
            newParams.setFilterCriteria(shoppingSearchCriteriaInputM150476b);
            HotelFilterOptions filterOptions3 = newParams.getFilterOptions();
            if (filterOptions3 != null && (amenities = filterOptions3.getAmenities()) != null) {
                amenities.remove("PETS");
            }
        }
        List<SelectedValueInput> list = filterCriteriaSelectionsWithoutPet;
        if (list != null && !list.isEmpty()) {
            mergeFilterCriteriaSelections(filterCriteriaSelectionsWithoutPet, newParams);
        }
        return newParams;
    }

    private final HotelSearchParams.Builder newParamBuilder() {
        return new HotelSearchParams.Builder(this.calendarRules.getMaxDuration(), this.calendarRules.getMaxRangeFromToday());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HotelSearchParams.Builder newParamBuilderFromParams(HotelSearchParams params, boolean keepSortFilter) {
        HotelSearchParams.Builder builderNewParamBuilder = newParamBuilder();
        if (params != null) {
            builderNewParamBuilder.from(params, keepSortFilter);
        }
        return builderNewParamBuilder;
    }

    private final Pair<Integer, List<Integer>> parseRoomGuests(String roomGuestInfo) {
        Integer intOrNull;
        ArrayList arrayList = new ArrayList();
        while (true) {
            int iIntValue = 0;
            for (String str : StringsKt.split$default(roomGuestInfo, new String[]{":"}, false, 0, 6, null)) {
                if (C41405k.m130413P(str, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, false, 2, null)) {
                    Integer intOrNull2 = StringsKt.toIntOrNull(StringsKt.m130280D0(str, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX));
                    if (intOrNull2 != null) {
                        iIntValue = intOrNull2.intValue();
                    }
                } else if (C41405k.m130413P(str, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, false, 2, null) && (intOrNull = StringsKt.toIntOrNull(StringsKt.m130280D0(str, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX))) != null) {
                    arrayList.add(Integer.valueOf(intOrNull.intValue()));
                }
            }
            return new Pair<>(Integer.valueOf(iIntValue), arrayList);
        }
    }

    private final void refreshMap() {
        getSharedUiSignalProvider().publish(C53097f.f212936a);
    }

    private final void removeNeighbourhoodCriteriaIfPresent() {
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputRemoveNeighbourhoodCriteria;
        HotelSearchParams cachedParams = getCachedParams();
        if (cachedParams == null || (shoppingSearchCriteriaInputRemoveNeighbourhoodCriteria = HotelSearchParamsGraphQLExtensionsKt.removeNeighbourhoodCriteria(cachedParams)) == null) {
            return;
        }
        setCachedParams(newParamBuilderFromParams(getCachedParams(), true).filterCriteria(shoppingSearchCriteriaInputRemoveNeighbourhoodCriteria).build());
    }

    private final void removeThematicSearchCriteriaIfPresent() {
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputRemoveThematicSearchCriteria;
        HotelSearchParams cachedParams = getCachedParams();
        if (cachedParams == null || (shoppingSearchCriteriaInputRemoveThematicSearchCriteria = HotelSearchParamsGraphQLExtensionsKt.removeThematicSearchCriteria(cachedParams)) == null) {
            return;
        }
        setCachedParams(newParamBuilderFromParams(getCachedParams(), true).filterCriteria(shoppingSearchCriteriaInputRemoveThematicSearchCriteria).build());
    }

    public static /* synthetic */ void runFilteredSearch$default(HotelResultsViewModel hotelResultsViewModel, AbstractC46506w0 abstractC46506w0, EGLatLng eGLatLng, Bounds bounds, HotelSearchParams hotelSearchParams, int i14, Object obj) throws IllegalArgumentException {
        if ((i14 & 2) != 0) {
            eGLatLng = null;
        }
        if ((i14 & 4) != 0) {
            bounds = null;
        }
        if ((i14 & 8) != 0) {
            hotelSearchParams = hotelResultsViewModel.getCachedParams();
        }
        hotelResultsViewModel.runFilteredSearch(abstractC46506w0, eGLatLng, bounds, hotelSearchParams);
    }

    private final boolean searchIsNotDatelessVrbo() {
        HotelSearchParams searchParams = getSearchParams();
        return searchParams != null && searchParams.isDatelessSearch() && TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.USFTC_VRBO_LOADING_SCREEN, false, 2, null);
    }

    private final boolean searchIsNotFromRecentSearches() {
        return this.searchFormHelper.getLodgingSearchEntryFromRecentSearches() && TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.USFTC_NATIVE_LOADING_SCREEN, false, 2, null);
    }

    public static /* synthetic */ int searchPaginationPageSize$default(HotelResultsViewModel hotelResultsViewModel, int i14, boolean z14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = 0;
        }
        if ((i15 & 2) != 0) {
            z14 = false;
        }
        return hotelResultsViewModel.searchPaginationPageSize(i14, z14);
    }

    public static /* synthetic */ void sendErrorToRum$hotels_release$default(HotelResultsViewModel hotelResultsViewModel, String str, Map map, Throwable th4, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            th4 = null;
        }
        hotelResultsViewModel.sendErrorToRum$hotels_release(str, map, th4);
    }

    private final void setupSearchSubscriptions() {
        getCompositeDisposable().mo25118a(getHotelSearchManager().getSuccessSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelResultsViewModel.setupSearchSubscriptions.1
            @Override // zs3.InterfaceC88517g
            public final void accept(HotelSearchResponse hotelSearchResponse) {
                LocalDate hotelResolvedCheckInDate = hotelSearchResponse.getHotelResolvedCheckInDate();
                LocalDate hotelResolvedCheckOutDate = hotelSearchResponse.getHotelResolvedCheckOutDate();
                if (hotelResolvedCheckInDate != null && hotelResolvedCheckOutDate != null) {
                    HotelResultsViewModel.this.updateParamsWithResolvedDateRange(hotelResolvedCheckInDate, hotelResolvedCheckOutDate);
                }
                HotelResultsViewModel hotelResultsViewModel = HotelResultsViewModel.this;
                Intrinsics.m123812g(hotelSearchResponse);
                hotelResultsViewModel.onSearchResponseSuccess(hotelSearchResponse);
            }
        }));
        InterfaceC83962c interfaceC83962cSubscribe = getHotelSearchManager().getUniversalFiltersAppliedSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelResultsViewModel.setupSearchSubscriptions.2
            @Override // zs3.InterfaceC88517g
            public final void accept(ShoppingSearchCriteriaInput shoppingSearchCriteriaInput) throws IllegalArgumentException {
                HotelResultsViewModel hotelResultsViewModel = HotelResultsViewModel.this;
                Intrinsics.m123812g(shoppingSearchCriteriaInput);
                ShoppingSearchCriteriaInput shoppingSearchCriteriaInputUpdateSearchCriteriaWhenNeighborhoodIsChanged = hotelResultsViewModel.updateSearchCriteriaWhenNeighborhoodIsChanged(shoppingSearchCriteriaInput);
                HotelResultsViewModel hotelResultsViewModel2 = HotelResultsViewModel.this;
                AbstractC46506w0.Present presentM146518b = AbstractC46506w0.INSTANCE.m146518b(shoppingSearchCriteriaInputUpdateSearchCriteriaWhenNeighborhoodIsChanged);
                Pair<EGLatLng, Bounds> pendingFilterSearchMapData = HotelResultsViewModel.this.getPendingFilterSearchMapData();
                EGLatLng eGLatLngM122970e = pendingFilterSearchMapData != null ? pendingFilterSearchMapData.m122970e() : null;
                Pair<EGLatLng, Bounds> pendingFilterSearchMapData2 = HotelResultsViewModel.this.getPendingFilterSearchMapData();
                HotelResultsViewModel.runFilteredSearch$default(hotelResultsViewModel2, presentM146518b, eGLatLngM122970e, pendingFilterSearchMapData2 != null ? pendingFilterSearchMapData2.m122971f() : null, null, 8, null);
                HotelResultsViewModel.this.setPendingFilterSearchMapData(null);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
        getCompositeDisposable().mo25118a(ObservableExtensionsKt.subscribeObserver(getHotelSearchManager().getErrorSubject(), getSearchApiErrorObservable()));
        getCompositeDisposable().mo25118a(getHotelSearchManager().getNoResultsSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelResultsViewModel.setupSearchSubscriptions.3
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean bool) {
                ApiError apiError = (HotelResultsViewModel.this.isFilteredSearch && bool.booleanValue()) ? new ApiError(ApiError.Code.HOTEL_FILTER_NO_RESULTS) : new ApiError(ApiError.Code.HOTEL_SEARCH_NO_RESULTS);
                SearchFormLogHelper searchFormLogHelper = HotelResultsViewModel.this.getSearchFormLogHelper();
                boolean z14 = HotelResultsViewModel.this.isFilteredSearch;
                Intrinsics.m123812g(bool);
                searchFormLogHelper.logNoResultsSubject("setupSearchSubscriptions::noResultsSubject", apiError, z14, bool.booleanValue());
                if (HotelResultsViewModel.this.getResultsBehaviorHelper().showPackagesNewPathErrorScreen()) {
                    HotelResultsViewModel.this.getResultsBehaviorHelper().navigateFromHotelResultsToErrorScreen(HotelResultsViewModel.this.getPackagesErrorAction(apiError.getErrorCode()));
                } else {
                    HotelResultsViewModel.this.getSearchApiErrorObservable().onNext(apiError);
                }
                HotelResultsViewModel.this.trackErrorForMeSoDeeplink$hotels_release(apiError);
            }
        }));
        getCompositeDisposable().mo25118a(getHotelSearchManager().getRetrofitErrorSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelResultsViewModel.setupSearchSubscriptions.4
            @Override // zs3.InterfaceC88517g
            public final void accept(NetworkError networkError) {
                SearchFormLogHelper searchFormLogHelper = HotelResultsViewModel.this.getSearchFormLogHelper();
                Intrinsics.m123812g(networkError);
                searchFormLogHelper.logRetrofitErrorSubject("setupSearchSubscriptions::retrofitErrorSubject", networkError);
                HotelResultsViewModel.this.errorTracking.trackHotelsNoResult(networkError.getTrackingName());
                HotelSearchParams cachedParams = HotelResultsViewModel.this.getCachedParams();
                if (cachedParams == null || cachedParams.getStartIndex() <= 0) {
                    HotelResultsViewModel.this.getNetworkErrorSubject().onNext(Unit.f159932a);
                }
            }
        }));
    }

    private final boolean shouldTriggerNewSearch(HotelSearchParams cached, HotelSearchParams current) {
        if (cached == null) {
            return false;
        }
        return (Intrinsics.m123810e(cached.getCheckIn(), current.getCheckIn()) && Intrinsics.m123810e(cached.getCheckOut(), current.getCheckOut())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toggleSWP$lambda$32(HotelResultsViewModel hotelResultsViewModel) throws IllegalArgumentException {
        HotelSearchParams searchParams = hotelResultsViewModel.getSearchParams();
        if (searchParams != null) {
            hotelResultsViewModel.trackSwPToggleOnHSR();
            HotelSearchParams.Builder builderNewParamBuilderFromParams = hotelResultsViewModel.newParamBuilderFromParams(searchParams, true);
            boolean z14 = !searchParams.getShopWithPoints();
            builderNewParamBuilderFromParams.shopWithPoints(z14);
            HotelSearchParams hotelSearchParamsBuild = builderNewParamBuilderFromParams.build();
            hotelSearchParamsBuild.setStartIndex(0);
            if (!TnLEvaluator.DefaultImpls.isVariant$default(hotelResultsViewModel.tnLEvaluator, TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null)) {
                hotelResultsViewModel.getSwpToggleClickSubject().onNext(Boolean.valueOf(z14));
            }
            doSearch$default(hotelResultsViewModel, hotelSearchParamsBuild, false, false, 6, null);
        }
        return Unit.f159932a;
    }

    private final void trackSwPOnHSRPageLoad() {
        Boolean boolIsSwPPointsApplied = isSwPPointsApplied();
        if (boolIsSwPPointsApplied != null) {
            this.hotelTracking.trackSWPOnHSRPageLoad(boolIsSwPPointsApplied.booleanValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackSwPToggleOnHSR() {
        if (getSearchParams() != null) {
            this.hotelTracking.trackSwPUDSSwitchCheckChange(!r0.getShopWithPoints());
        }
    }

    public static /* synthetic */ void updatePaginationInput$default(HotelResultsViewModel hotelResultsViewModel, int i14, boolean z14, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            z14 = false;
        }
        hotelResultsViewModel.updatePaginationInput(i14, z14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateParamsWithResolvedDateRange(LocalDate checkInDate, LocalDate checkOutDate) {
        HotelSearchParams cachedParams = getCachedParams();
        if (Intrinsics.m123810e(checkInDate, cachedParams != null ? cachedParams.getCheckIn() : null)) {
            HotelSearchParams cachedParams2 = getCachedParams();
            if (Intrinsics.m123810e(checkOutDate, cachedParams2 != null ? cachedParams2.getCheckOut() : null)) {
                return;
            }
        }
        BaseSearchParams.Builder builderEndDate = newParamBuilderFromParams(getCachedParams(), true).startDate(checkInDate).endDate(checkOutDate);
        Intrinsics.m123813h(builderEndDate, "null cannot be cast to non-null type com.expedia.bookings.data.hotels.HotelSearchParams.Builder");
        doSearch$default(this, ((HotelSearchParams.Builder) builderEndDate).build(), false, false, 6, null);
    }

    private final void updatePlaybackCriteriaInputParams(HotelSearchParams newParams) {
        SuggestionV4 suggestion;
        if (newParams != null && (suggestion = newParams.getSuggestion()) != null && suggestion.isSearchThisArea) {
            SuggestionV4 suggestion2 = newParams.getSuggestion();
            suggestion2.gaiaId = null;
            suggestion2.hotelId = null;
            suggestion2.regionNames = new SuggestionV4.RegionNames();
        }
        this.searchFormParamsManager.updateHotelSearchParams(newParams);
        if (shouldUpdateSrpPlaybackParams(SearchFormParamsManagerKt.toPropertyCriteriaInput(newParams))) {
            this.isParamsChangedOnDetailsPage = false;
            this.searchFormParamsManager.updateSrpPlaybackHotelSearchParams(newParams);
        }
    }

    private final void updatePlaybackMode(HotelSearchParams params) {
        SuggestionV4 suggestion;
        if (((params == null || (suggestion = params.getSuggestion()) == null) ? null : suggestion.hotelId) != null && isMetaOrSEMChannelDefaultDatesSearch(params) && isPlaybackAutoExpandEnabled()) {
            this.lodgingPlaybackMode.setValue(new LodgingPlaybackMode.Expanded(0L, 1, null));
        }
    }

    public static /* synthetic */ void updatePropertiesListState$default(HotelResultsViewModel hotelResultsViewModel, HotelSearchParams hotelSearchParams, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        hotelResultsViewModel.updatePropertiesListState(hotelSearchParams, z14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ShoppingSearchCriteriaInput updateSearchCriteriaWhenNeighborhoodIsChanged(ShoppingSearchCriteriaInput newSearchCriteria) {
        if (getFromPackages()) {
            return newSearchCriteria;
        }
        IHotelThematicSearchCriteriaHandler iHotelThematicSearchCriteriaHandler = this.hotelThematicSearchCriteriaHandler;
        HotelSearchParams cachedParams = getCachedParams();
        return iHotelThematicSearchCriteriaHandler.removeThematicSearchCriteriaWhenNeighborhoodIsChanged(cachedParams != null ? cachedParams.getFilterCriteria() : null, newSearchCriteria);
    }

    private final void updateSharedToolbar(boolean isFilteredSearch, HotelSearchParams params) {
        ShareData shareData = this.shareHelper.getShareData(isFilteredSearch, getFromPackages(), params);
        if (shareData != null) {
            this.growthViewModel.shareData(shareData);
        } else {
            this.growthViewModel.clearShare();
        }
    }

    private final void updateTitles(String passedTitle, HotelSearchParams params) {
        SuggestionV4.RegionNames regionNames;
        String strFetchWithPhrase = null;
        if (this.isStepIndicatorEmpty) {
            passedTitle = this.stringSource.fetch(C15181R.string.packages_srp_toolbar_title_header);
        } else if (passedTitle.length() <= 0 && ((regionNames = params.getSuggestion().regionNames) == null || (passedTitle = regionNames.shortName) == null)) {
            SuggestionV4.RegionNames regionNames2 = params.getSuggestion().regionNames;
            passedTitle = regionNames2 != null ? regionNames2.fullName : null;
            if (passedTitle == null) {
                SuggestionV4.RegionNames regionNames3 = params.getSuggestion().regionNames;
                passedTitle = regionNames3 != null ? regionNames3.displayName : null;
                if (passedTitle == null) {
                    passedTitle = "";
                }
            }
        }
        String str = passedTitle;
        LocalDate startDate = params.getStartDate();
        LocalDate endDate = params.getEndDate();
        if (startDate != null && endDate != null && getFromPackages()) {
            strFetchWithPhrase = this.stringSource.fetchWithPhrase(C15181R.string.start_dash_end_date_range_with_rooms_and_travelers_TEMPLATE, C41077t.m123594n(TuplesKt.m122991a("startdate", LocaleBasedDateFormatUtils.localDateToMMMd(startDate)), TuplesKt.m122991a("enddate", LocaleBasedDateFormatUtils.localDateToMMMd(endDate)), TuplesKt.m122991a(ShareLogConstants.ROOMS, StrUtils.formatRoomString(this.stringSource, params.getMultiRoomAdults().size())), TuplesKt.m122991a("travelers", StrUtils.INSTANCE.formatTravelerString(this.stringSource, params.getGuests()))));
        }
        InterfaceC53449i1<LodgingToolbarData> interfaceC53449i1 = this.toolbarState;
        interfaceC53449i1.setValue(LodgingToolbarData.m63497b(interfaceC53449i1.getValue(), str, strFetchWithPhrase, null, null, null, 28, null));
    }

    private final void updateValuesFromParam(HotelSearchParams params, boolean isNewSearch) {
        getSearchTrackingHelper().setCachedParams(params);
        setCachedParams(params);
        this.isFilteredSearch = isFilteredSearch(params);
        if (!getFromPackages() || this.hasPackagesNewLoaderShown) {
            updateTitles("", params);
        }
        updatePlaybackMode(params);
        updatePlaybackCriteriaInputParams(params);
        updateSharedToolbar(this.isFilteredSearch, params);
        updatePropertiesListState$default(this, params, false, 2, null);
        updateSearchId(isNewSearch);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean useIconsSearchResultsToolbar_delegate$lambda$6(HotelResultsViewModel hotelResultsViewModel) {
        return TnLEvaluator.DefaultImpls.isVariantTwo$default(hotelResultsViewModel.tnLEvaluator, TnLMVTValue.SRP_FOCUSED_SEARCH_ENTRY, false, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void addTraceIdsForMerging(@org.jetbrains.annotations.NotNull java.lang.String r5, @org.jetbrains.annotations.NotNull p325iv.PropertySearchQuery.Criteria r6) {
        /*
            r4 = this;
            java.lang.String r0 = "viewTraceId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "criteria"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            iv.b$k0 r6 = r6.getSecondary()
            if (r6 == 0) goto L5c
            l10.j2 r6 = r6.getShoppingSearchCriteriaFragment()
            if (r6 == 0) goto L5c
            java.util.List r6 = r6.m134455b()
            r0 = 0
            if (r6 == 0) goto L55
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L24:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L42
            java.lang.Object r1 = r6.next()
            r2 = r1
            l10.j2$b r2 = (l10.ShoppingSearchCriteriaFragment.Count) r2
            l10.u1 r2 = r2.getNumberValueFragment()
            java.lang.String r2 = r2.getId()
            java.lang.String r3 = "resultsSize"
            boolean r2 = kotlin.jvm.internal.Intrinsics.m123810e(r2, r3)
            if (r2 == 0) goto L24
            goto L43
        L42:
            r1 = r0
        L43:
            l10.j2$b r1 = (l10.ShoppingSearchCriteriaFragment.Count) r1
            if (r1 == 0) goto L55
            l10.u1 r6 = r1.getNumberValueFragment()
            if (r6 == 0) goto L55
            int r6 = r6.getValue()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
        L55:
            if (r0 == 0) goto L5c
            int r6 = r0.intValue()
            goto L5e
        L5c:
            r6 = 100
        L5e:
            com.expedia.bookings.androidcommon.utils.HotelSettingsProvider r0 = r4.hotelSettingProvider()
            com.expedia.bookings.androidcommon.utils.PreFetchPageSizeConfig r0 = r0.getPrefetchPageSizeConfig()
            int r0 = r0.getTotalPageSize()
            com.expedia.bookings.androidcommon.utils.HotelSettingsProvider r1 = r4.hotelSettingProvider()
            com.expedia.bookings.androidcommon.utils.PreFetchPageSizeConfig r1 = r1.getPrefetchPageSizeConfig()
            int r1 = r1.getFirstPageFirstInstallment()
            com.expedia.bookings.androidcommon.utils.HotelSettingsProvider r2 = r4.hotelSettingProvider()
            com.expedia.bookings.androidcommon.utils.PreFetchPageSizeConfig r2 = r2.getPrefetchPageSizeConfig()
            int r2 = r2.getTotalPageSize()
            com.expedia.bookings.androidcommon.utils.HotelSettingsProvider r3 = r4.hotelSettingProvider()
            com.expedia.bookings.androidcommon.utils.PreFetchPageSizeConfig r3 = r3.getPrefetchPageSizeConfig()
            int r3 = r3.getFirstPageFirstInstallment()
            int r2 = r2 - r3
            boolean r3 = r4.isPrefetchSearchExperimentEnabled()
            if (r3 == 0) goto Lbb
            if (r6 < r0) goto L98
            goto Lbb
        L98:
            if (r6 != r1) goto La8
            java.util.ArrayList<java.lang.String> r0 = r4.propertySearchTraceIds
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto La8
            java.util.ArrayList<java.lang.String> r4 = r4.propertySearchTraceIds
            r4.add(r5)
            return
        La8:
            if (r6 != r2) goto Lbb
            java.util.ArrayList<java.lang.String> r6 = r4.propertySearchTraceIds
            r6.add(r5)
            com.expedia.analytics.legacy.LegacyUISPrimeProvider r6 = r4.uisPrimeProvider
            java.util.ArrayList<java.lang.String> r0 = r4.propertySearchTraceIds
            r6.mergeLodgingTraceId(r0, r5)
            java.util.ArrayList<java.lang.String> r4 = r4.propertySearchTraceIds
            r4.clear()
        Lbb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.searchresults.HotelResultsViewModel.addTraceIdsForMerging(java.lang.String, iv.b$e):void");
    }

    public final RoomParamsData cardLinkParamsToRoomParams$hotels_release(@NotNull Map<String, String> params) {
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(params, "params");
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        int i14 = 0;
        for (Map.Entry<String, String> entry : params.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (C41405k.m130413P(key, PackageUnrealDealsConstantsKt.CARD_LINK_ROOM_PREFIX, false, 2, null) && (intOrNull = StringsKt.toIntOrNull(StringsKt.m130280D0(key, PackageUnrealDealsConstantsKt.CARD_LINK_ROOM_PREFIX))) != null) {
                Pair<Integer, List<Integer>> roomGuests = parseRoomGuests(value);
                int iIntValue = roomGuests.m122967a().intValue();
                List<Integer> listM122968b = roomGuests.m122968b();
                linkedHashMap.put(intOrNull, Integer.valueOf(iIntValue));
                linkedHashMap2.put(intOrNull, listM122968b);
                i14 += iIntValue;
                arrayList.addAll(listM122968b);
            }
        }
        if (i14 == 0 || linkedHashMap.isEmpty()) {
            return null;
        }
        return new RoomParamsData(i14, arrayList, linkedHashMap, linkedHashMap2);
    }

    public final ShoppingContextInput convertToShoppingContextInput(MultiItemSessionInfo session) {
        if (session == null) {
            return null;
        }
        return new ShoppingContextInput(AbstractC46506w0.INSTANCE.m146519c(new MultiItemContextInput(session.getSessionId(), ak2.valueOf(session.getPackageType()), null, 4, null)));
    }

    public final void doCategorySearch(@NotNull HotelSearchParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        SelectedValueInput selectedValueInput = this.previousSelectedCategory;
        if (selectedValueInput != null) {
            Intrinsics.m123812g(selectedValueInput);
            ShoppingSearchCriteriaInput shoppingSearchCriteriaInputApplyThematicSearchCriteria = HotelSearchParamsGraphQLExtensionsKt.applyThematicSearchCriteria(params, selectedValueInput, true);
            if (shoppingSearchCriteriaInputApplyThematicSearchCriteria != null) {
                doSearch$default(this, newParamBuilderFromParams(params, true).filterCriteria(shoppingSearchCriteriaInputApplyThematicSearchCriteria).build(), false, false, 6, null);
            }
        }
    }

    public final void fetchNextPage(int startIndex) {
        HotelSearchParams searchParams = getSearchParams();
        if (searchParams != null) {
            searchParams.setStartIndex(startIndex);
            updatePaginationInput$default(this, startIndex, false, 2, null);
            getSearchTrackingHelper().markAPICallMade();
            if (getBlockingDividedFetchEnabled()) {
                updatePropertiesListState(searchParams, false);
            } else {
                doSearch$default(this, searchParams, false, false, 4, null);
            }
        }
    }

    public final void fireMeSoBeacon(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.mesoEventCollectorDataSource.fireBeacon(url);
    }

    public final void fireTravelAdClickBeacon$hotels_release(@NotNull LodgingCardData lodgingCardData) {
        List<String> listM32364c;
        Intrinsics.checkNotNullParameter(lodgingCardData, "lodgingCardData");
        CardLinkData cardLink = lodgingCardData.getCardLink();
        if (cardLink == null || (listM32364c = cardLink.m32364c()) == null) {
            return;
        }
        Iterator<T> it = listM32364c.iterator();
        while (it.hasNext()) {
            this.mesoEventCollectorDataSource.fireBeacon((String) it.next());
        }
    }

    @NotNull
    public final AnalyticsLogger getAnalyticsLogger() {
        AnalyticsLogger analyticsLogger = this.analyticsLogger;
        if (analyticsLogger != null) {
            return analyticsLogger;
        }
        Intrinsics.m123828w("analyticsLogger");
        return null;
    }

    public final boolean getAppOpenedFromDeepLink() {
        return this.appOpenedFromDeepLink;
    }

    @NotNull
    public final AppTestingStateSource getAppTestingStateSource() {
        return this.appTestingStateSource;
    }

    public final boolean getBlockingDividedFetchEnabled() {
        return ((Boolean) this.blockingDividedFetchEnabled.getValue()).booleanValue();
    }

    @NotNull
    public final CalendarRules getCalendarRules() {
        return this.calendarRules;
    }

    @NotNull
    public final C78332b<HotelStayDates> getDateChangedParamsSubject() {
        return this.dateChangedParamsSubject;
    }

    public final DeeplinkSourceInfo getDeeplinkSourceInfo() {
        return this.deeplinkSourceInfo;
    }

    @NotNull
    /* renamed from: getDeviceTypeProvider$hotels_release, reason: from getter */
    public final DeviceTypeProvider getDeviceTypeProvider() {
        return this.deviceTypeProvider;
    }

    @NotNull
    public final EndpointProviderInterface getEndPointProvider() {
        return this.endPointProvider;
    }

    @NotNull
    public final C78332b<Unit> getExpediaRewardsFilterSubject() {
        return this.expediaRewardsFilterSubject;
    }

    @NotNull
    public final IHotelFavoritesCache getFavoritesCache() {
        return this.favoritesCache;
    }

    @NotNull
    public final C78332b<C80845m<Pair<Integer, String>>> getFilterPillDisplaySubject() {
        return this.filterPillDisplaySubject;
    }

    @NotNull
    public final C78332b<Unit> getFreeCancellationFilterApplied() {
        return this.freeCancellationFilterApplied;
    }

    @NotNull
    public final Function0<Unit> getGetCancelFun() {
        return this.getCancelFun;
    }

    @NotNull
    public final Function0<Unit> getGetRetryFun() {
        return this.getRetryFun;
    }

    @NotNull
    public final NewGrowthViewModel getGrowthViewModel() {
        return this.growthViewModel;
    }

    public final boolean getHasPackagesNewLoaderShown() {
        return this.hasPackagesNewLoaderShown;
    }

    @NotNull
    public final HotelEventsUtil getHotelEventUtil() {
        HotelEventsUtil hotelEventsUtil = this.hotelEventUtil;
        if (hotelEventsUtil != null) {
            return hotelEventsUtil;
        }
        Intrinsics.m123828w("hotelEventUtil");
        return null;
    }

    @NotNull
    public final HotelLauncher getHotelLauncher() {
        return this.hotelLauncher;
    }

    @NotNull
    /* renamed from: getHotelThematicSearchCriteriaHandler$hotels_release, reason: from getter */
    public final IHotelThematicSearchCriteriaHandler getHotelThematicSearchCriteriaHandler() {
        return this.hotelThematicSearchCriteriaHandler;
    }

    @NotNull
    public final HotelTracking getHotelTracking() {
        return this.hotelTracking;
    }

    @NotNull
    public final InterfaceC74584p getHttpClientProvider() {
        return this.httpClientProvider;
    }

    @Override // com.expedia.hotels.searchresults.BaseHotelResultsViewModel
    @NotNull
    public LineOfBusiness getLineOfBusiness() {
        return this.lineOfBusiness;
    }

    @NotNull
    public final InterfaceC5597e0<LodgingPropertiesInputState> getListInputState$hotels_release() {
        return this.listInputState;
    }

    @NotNull
    public final PaginationInput getListPaginationInput() {
        return this.listPaginationInput;
    }

    @NotNull
    public final C78332b<SuggestionV4> getLocationParamsSubject() {
        return this.locationParamsSubject;
    }

    @NotNull
    public final InterfaceC53449i1<LodgingPlaybackMode> getLodgingPlaybackMode() {
        return this.lodgingPlaybackMode;
    }

    @NotNull
    public final InterfaceC5604i<LodgingPropertiesInputState> getMapInputState$hotels_release() {
        return !getFromPackages() ? getMapInputStateFlow() : C5608k.m25683d0(getMapInputStateFlow(), C84107p0.m264714a(this.dispatcher), InterfaceC5617o0.INSTANCE.m25749d(), this.listInputState.getValue());
    }

    @NotNull
    public final String getMapOverlayLoadingText() {
        return this.mapOverlayLoadingText;
    }

    @NotNull
    public final HSRMapTrackingHelper getMapTrackingHelper() {
        return this.mapTrackingHelper;
    }

    @NotNull
    public final AbstractC4088e0<Event<TripsAction>> getNavigateToTrips() {
        return this.navigateToTrips;
    }

    @NotNull
    public final C78332b<Unit> getNetworkErrorSubject() {
        return this.networkErrorSubject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final UDSDatePicker<? extends Object> getNewCalendar() {
        DateTime dateTimeAtStartOfDay;
        DateTime dateTimeAtStartOfDay2;
        HotelSearchParams searchParams = getSearchParams();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        if (searchParams != null && !searchParams.isDatelessSearch()) {
            LocalDate checkIn = searchParams.getCheckIn();
            T tValueOf = 0;
            tValueOf = 0;
            objectRef.f160328d = (checkIn == null || (dateTimeAtStartOfDay2 = checkIn.toDateTimeAtStartOfDay(DateTimeZone.UTC)) == null) ? 0 : Long.valueOf(dateTimeAtStartOfDay2.getMillis());
            LocalDate checkOut = searchParams.getCheckOut();
            if (checkOut != null && (dateTimeAtStartOfDay = checkOut.toDateTimeAtStartOfDay(DateTimeZone.UTC)) != null) {
                tValueOf = Long.valueOf(dateTimeAtStartOfDay.getMillis());
            }
            objectRef2.f160328d = tValueOf;
        }
        return this.udsDatePickerFactory.create((Long) objectRef.f160328d, (Long) objectRef2.f160328d, null, this.calendarRules, null, this.calendarTracking, C10001R.string.date_picker_start_date, C10001R.string.date_picker_end_date, new Function1() { // from class: com.expedia.hotels.searchresults.b2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HotelResultsViewModel.getNewCalendar$lambda$20(objectRef, objectRef2, this, obj);
            }
        });
    }

    public final OneKeyLoyaltyBannerInput getOneKeyLoyaltyInputData() {
        HotelSearchParams searchParams;
        SearchContextInput searchContext = null;
        if (TnLEvaluator.DefaultImpls.isControl$default(this.tnLEvaluator, TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null)) {
            return null;
        }
        xx1 xx1Var = getFromPackages() ? xx1.f206409m : xx1.f206408l;
        ak2 currentPackageType = getFromPackages() ? getCurrentPackageType() : null;
        if (this.userState.isUserAuthenticated() && (searchParams = getSearchParams()) != null) {
            searchContext = getSearchContext(searchParams);
        }
        SearchContextInput searchContextInput = searchContext;
        HotelSearchParams cachedParams = getCachedParams();
        return new OneKeyLoyaltyBannerInput(cachedParams != null ? cachedParams.getShopWithPoints() : true, zl2.f207722r, xx1Var, currentPackageType, searchContextInput);
    }

    public final Pair<EGLatLng, Bounds> getPendingFilterSearchMapData() {
        return this.pendingFilterSearchMapData;
    }

    public final SelectedValueInput getPreviousSelectedCategory() {
        return this.previousSelectedCategory;
    }

    @NotNull
    public final PrivacyTrackingAllowedProvider getPrivacyTrackingAllowedProvider() {
        return this.privacyTrackingAllowedProvider;
    }

    public final PropertySearchCriteriaInput getPropertySearchCriteriaInput() {
        AbstractC46506w0 criteria$default;
        HotelSearchParams cachedParams = getCachedParams();
        if (cachedParams == null || (criteria$default = HotelSearchParamsGraphQLExtensionsKt.toCriteria$default(cachedParams, null, false, 3, null)) == null) {
            return null;
        }
        return (PropertySearchCriteriaInput) criteria$default.m146515a();
    }

    @NotNull
    public final ArrayList<String> getPropertySearchTraceIds() {
        return this.propertySearchTraceIds;
    }

    /* renamed from: getRegionSearch$hotels_release, reason: from getter */
    public final String getRegionSearch() {
        return this.regionSearch;
    }

    public final boolean getRemoveUpsellingCriteriaFromNextSetOfParams() {
        return this.removeUpsellingCriteriaFromNextSetOfParams;
    }

    @NotNull
    public final HotelResultsFunctionalityBehaviour getResultsBehaviorHelper() {
        return this.resultsBehaviorHelper;
    }

    @NotNull
    public final ScreenId getScreenId$hotels_release() {
        return getFromPackages() ? ScreenId.PACKAGES_SRP : ScreenId.HOTELS_SRP;
    }

    @NotNull
    public final SearchFormHelper getSearchFormHelper() {
        return this.searchFormHelper;
    }

    @NotNull
    public final SearchFormLogHelper getSearchFormLogHelper() {
        return this.searchFormLogHelper;
    }

    @NotNull
    public final SearchFormParamsManager getSearchFormParamsManager() {
        return this.searchFormParamsManager;
    }

    @NotNull
    public final C78332b<Unit> getSearchInProgressSubject() {
        return this.searchInProgressSubject;
    }

    public final boolean getSessionIdChanged() {
        return this.sessionIdChanged;
    }

    @NotNull
    public final InterfaceC5625s0<MultiItemSessionInfo> getSessionState() {
        return this.sessionState;
    }

    @NotNull
    public final C72193c getSplitViewSlimBanner() {
        return this.splitViewSlimBanner;
    }

    @NotNull
    /* renamed from: getSrpKeyComponents$hotels_release, reason: from getter */
    public final LodgingSRPKeyComponents getSrpKeyComponents() {
        return this.srpKeyComponents;
    }

    @NotNull
    public final StringSource getStringSource() {
        return this.stringSource;
    }

    @NotNull
    public final Function0<Unit> getToggleSWP() {
        return this.toggleSWP;
    }

    @NotNull
    public final InterfaceC53449i1<LodgingToolbarData> getToolbarState() {
        return this.toolbarState;
    }

    @NotNull
    public final InterfaceC53449i1<TripsChangeSaveItemState> getTripsChangeSaveItemState() {
        return this.tripsChangeSaveItemState;
    }

    @NotNull
    public final TripsIconAnimationState getTripsIconAnimationState(@NotNull C74245j0.Payload payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        if (!payload.getToggleState()) {
            return TripsIconAnimationState.COMPLETED;
        }
        int bucketValue = this.tnLEvaluator.evaluateAndLog(TnLMVTValue.TRIPS_ICON_SRP_ANIMATION.getExperimentId()).getBucketValue();
        return bucketValue != 1 ? bucketValue != 2 ? TripsIconAnimationState.COMPLETED : TripsIconAnimationState.HEART_VARIANT_INITIATED : TripsIconAnimationState.RING_VARIANT_INITIATED;
    }

    @NotNull
    public final TripsNavUtils getTripsNavUtils() {
        return this.tripsNavUtils;
    }

    @NotNull
    public final TripsViewDataHandler getTripsViewDataHandler() {
        return this.tripsViewDataHandler;
    }

    @NotNull
    /* renamed from: getUisPrimeProvider$hotels_release, reason: from getter */
    public final LegacyUISPrimeProvider getUisPrimeProvider() {
        return this.uisPrimeProvider;
    }

    public final boolean getUseIconsSearchResultsToolbar$hotels_release() {
        return ((Boolean) this.useIconsSearchResultsToolbar.getValue()).booleanValue();
    }

    @NotNull
    public final C78332b<HotelSearchParams> getUserLoginStateChanged() {
        return this.userLoginStateChanged;
    }

    @NotNull
    public final WebViewConfirmationUtilsSource getWebViewConfirmationUtils() {
        return this.webViewConfirmationUtils;
    }

    public final void handleSaveItemDataChange(@NotNull TripsViewData tripsViewData) {
        List<TripsView.TripsSideEffect> listM116741d;
        TripsView.TripsSideEffect tripsSideEffect;
        TripsChangeSaveItemState tripsChangeSaveItemState;
        Intrinsics.checkNotNullParameter(tripsViewData, "tripsViewData");
        if (tripsViewData.getStatus() != xz3.f206464h || (listM116741d = tripsViewData.m116741d()) == null || (tripsSideEffect = (TripsView.TripsSideEffect) CollectionsKt.firstOrNull(listM116741d)) == null || (tripsChangeSaveItemState = tripsSideEffect.getTripsChangeSaveItemState()) == null) {
            return;
        }
        this.tripsChangeSaveItemState.setValue(tripsChangeSaveItemState);
    }

    @Override // com.expedia.hotels.searchresults.BaseHotelResultsViewModel
    public void hideMapLoadingOverlay(boolean noSecondPage) {
        Integer numM146515a = this.listPaginationInput.m150057b().m146515a();
        int iIntValue = numM146515a != null ? numM146515a.intValue() : 0;
        if (isPrefetchSearchExperimentEnabled() && iIntValue == 0 && !noSecondPage) {
            return;
        }
        super.hideMapLoadingOverlay(noSecondPage);
    }

    @NotNull
    public final HotelSettingsProvider hotelSettingProvider() {
        return this.productFlavourFeatureConfig.hotelSettingsProvider(this.tnLEvaluator, this.deviceTypeProvider);
    }

    public final boolean includeSortAndFilterSignals() {
        return this.productFlavourFeatureConfig.includeSortAndFilterSignals();
    }

    public final boolean isBexColors$hotels_release() {
        return ((Boolean) this.isBexColors.getValue()).booleanValue();
    }

    public final boolean isExpediaBrand() {
        return Intrinsics.m123810e(this.buildConfigProvider.getFlavor(), "expedia");
    }

    public final boolean isFlexDateWithOneMonthDurationEnabled() {
        return this.searchFormHelper.isFlexDateWithOneMonthDurationEnabled();
    }

    public final boolean isMapLoadingStateEnabled$hotels_release() {
        return ((Boolean) this.isMapLoadingStateEnabled.getValue()).booleanValue();
    }

    public final boolean isPrefetchSearchExperimentEnabled() {
        return ((Boolean) this.isPrefetchSearchExperimentEnabled.getValue()).booleanValue();
    }

    public final boolean isPrivacyTrackingEnabled() {
        return TnLEvaluator.DefaultImpls.isVariantOne$default(this.tnLEvaluator, TnLMVTValue.MESO_CONSENT_TRACKING_VARIANT1, false, 2, null) && this.privacyTrackingAllowedProvider.getIsAllowed();
    }

    public final boolean isRecentSearchesWithNightsEnabled() {
        return this.searchFormHelper.isRecentSearchesWithNightsEnabled();
    }

    public final boolean isSearchResultsEmpty(List<EGError> errors) {
        if (errors == null) {
            return false;
        }
        Iterator<T> it = errors.iterator();
        while (it.hasNext()) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) ((EGError) it.next()).m240747a().get(GraphQLAction.JSON_PROPERTY_EXTENSIONS);
            if (linkedHashMap != null && linkedHashMap.containsKey("event")) {
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) C41077t.m123591k(linkedHashMap, "event");
                if (Intrinsics.m123810e(linkedHashMap2 != null ? linkedHashMap2.get("name") : null, "PropertySearchOverFilteredForAppsEvent")) {
                    return true;
                }
                if (Intrinsics.m123810e(linkedHashMap2 != null ? linkedHashMap2.get("name") : null, "PropertySearchNoResultsEvent")) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean isSharedUITravelAdvisoryTest() {
        return TnLEvaluator.DefaultImpls.isVariantOne$default(this.tnLEvaluator, TnLMVTValue.SURFACE_AFTER_WIZARD_BANNER_NATIVE_TOGGLE, false, 2, null);
    }

    public final boolean isVrBrand() {
        return this.productFlavourFeatureConfig.isVrBrand();
    }

    public final void logSharedUiPackagesSrpAATest() {
        this.tnLEvaluator.getEvaluationData(TnLMVTValue.PACKAGES_SRP_AA_TEST, true);
    }

    public final void logSharedUiSrpAATest() {
        this.tnLEvaluator.getEvaluationData(TnLMVTValue.SRP_AA_TEST, true);
    }

    public final void logSrpToPdpExperience() {
        if (getFromPackages()) {
            return;
        }
        this.tnLEvaluator.report(TnLMVTValue.SRP_TO_PDP_NAVIGATION_EXPERIENCE);
    }

    @Override // com.expedia.hotels.searchresults.BaseHotelResultsViewModel
    public void makeStepIndicatorCall(final MultiItemSessionInfo mSessionInfo) {
        if (mSessionInfo != null) {
            this._sessionState.setValue(mSessionInfo);
        }
        if (!this.resultsBehaviorHelper.shouldShowStepIndicator() || this.sessionState.getValue() == null) {
            return;
        }
        StepIndicatorRepository stepIndicatorRepository = this.stepIndicatorRepository;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        MultiItemSessionInfo value = this.sessionState.getValue();
        InterfaceC83962c interfaceC83962cSubscribe = StepIndicatorRepository.DefaultImpls.stepIndicator$default(stepIndicatorRepository, 0, "App.Package.Hotels.Search", null, companion.m146519c(value != null ? value.getSessionId() : null), null, null, 52, null).subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelResultsViewModel.makeStepIndicatorCall.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<Integer, ? extends EGResult<C46469e<AndroidMultiItemStepIndicatorQuery.Data>>> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.m122971f() instanceof EGResult.Success) {
                    C46469e<AndroidMultiItemStepIndicatorQuery.Data> data = it.m122971f().getData();
                    if ((data != null ? (AndroidMultiItemStepIndicatorQuery.Data) data.data : null) != null) {
                        Map map = HotelResultsViewModel.this.extensions;
                        Component.StepIndicator stepIndicator = Component.StepIndicator.INSTANCE;
                        C46469e<AndroidMultiItemStepIndicatorQuery.Data> data2 = it.m122971f().getData();
                        map.put(stepIndicator, data2 != null ? data2.extensions : null);
                        StepIndicatorResponseAdapter stepIndicatorResponseAdapter = HotelResultsViewModel.this.stepIndicatorAdapter;
                        C46469e<AndroidMultiItemStepIndicatorQuery.Data> data3 = it.m122971f().getData();
                        Intrinsics.m123813h(data3, "null cannot be cast to non-null type com.apollographql.apollo.api.ApolloResponse<com.bex.graphqlmodels.spinner.stepIndicator.AndroidMultiItemStepIndicatorQuery.Data>");
                        C46469e<AndroidMultiItemStepIndicatorQuery.Data> c46469e = data3;
                        ExtensionProvider extensionProvider = HotelResultsViewModel.this.extensionProvider;
                        StepIndicatorData mapped$default = StepIndicatorResponseAdapter.DefaultImpls.toMapped$default(stepIndicatorResponseAdapter, c46469e, extensionProvider != null ? extensionProvider.getExtension(stepIndicator) : null, false, 4, null);
                        if (mapped$default != null) {
                            if (mSessionInfo == null) {
                                HotelResultsViewModel.this.getStepIndicatorDataObservable().onNext(mapped$default);
                            } else {
                                mapped$default.m186024d(Boolean.TRUE);
                                HotelResultsViewModel.this.getStepIndicatorDataObservable().onNext(mapped$default);
                            }
                            HotelResultsViewModel.this.extensions.put(stepIndicator, mapped$default.m186021a());
                            HotelResultsViewModel.this.isStepIndicatorEmpty = mapped$default.m186023c().isEmpty();
                        }
                    }
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
    }

    @NotNull
    public final MapSettings mapSettings() {
        return hotelSettingProvider().getSerpMapSettings();
    }

    @Override // com.expedia.hotels.searchresults.BaseHotelResultsViewModel
    public void onDestroy() {
        super.onDestroy();
        this.growthViewModel.onClear();
        this.extensions.remove(Component.Results.INSTANCE);
        this.extensions.remove(Component.StepIndicator.INSTANCE);
        this.searchFormHelper.setLodgingSearchEntryFromRecentSearches(false);
        this.rumTrackerProvider.trackEvent(new ViewUnload(getScreenId$hotels_release().getId(), null, 2, null));
    }

    public final void onSRPToastShowed() {
        if (!isThematicSearchPostMVPVariantEnabled()) {
            removeNeighbourhoodCriteriaIfPresent();
        }
        this.removeUpsellingCriteriaFromNextSetOfParams = true;
    }

    public final void onSearchPlaybackAction(@NotNull HotelSearchParams newParams) {
        Intrinsics.checkNotNullParameter(newParams, "newParams");
        this.searchFormHelper.setLodgingSearchEntryFromRecentSearches(true);
        if (!isThematicSearchPostMVPVariantEnabled()) {
            removeThematicSearchCriteriaIfPresent();
        }
        HotelSearchParams hotelSearchParamsMergeFilters = mergeFilters(newParams, getSearchParams());
        if (this.previousSelectedCategory == null || !isThematicSearchPostMVPVariantEnabled()) {
            doSearch$default(this, hotelSearchParamsMergeFilters, false, false, 6, null);
        } else if (isThematicSearchPostMVPVariantEnabled()) {
            doCategorySearch(hotelSearchParamsMergeFilters);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSearchResponseSuccess(@org.jetbrains.annotations.NotNull com.expedia.bookings.data.hotels.HotelSearchResponse r4) {
        /*
            r3 = this;
            java.lang.String r0 = "hotelSearchResponse"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            vt3.b r0 = r3.getHotelResultsObservable()
            r0.onNext(r4)
            com.expedia.bookings.data.hotels.HotelSearchParams r0 = r3.getSearchParams()
            if (r0 == 0) goto L1b
            int r0 = r0.getStartIndex()
            if (r0 != 0) goto L1b
            r3.trackSwPOnHSRPageLoad()
        L1b:
            com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource r0 = r3.stringSource
            int r1 = com.expedia.bookings.androidcommon.C10001R.string.current_location
            java.lang.String r0 = r0.fetch(r1)
            com.expedia.bookings.data.hotels.HotelSearchParams r1 = r3.getCachedParams()
            r2 = 0
            if (r1 == 0) goto L37
            com.expedia.bookings.data.SuggestionV4 r1 = r1.getSuggestion()
            if (r1 == 0) goto L37
            com.expedia.bookings.data.SuggestionV4$RegionNames r1 = r1.regionNames
            if (r1 == 0) goto L37
            java.lang.String r1 = r1.shortName
            goto L38
        L37:
            r1 = r2
        L38:
            boolean r1 = kotlin.jvm.internal.Intrinsics.m123810e(r1, r0)
            if (r1 != 0) goto L72
            com.expedia.bookings.data.hotels.HotelSearchParams r1 = r3.getCachedParams()
            if (r1 == 0) goto L51
            com.expedia.bookings.data.SuggestionV4 r1 = r1.getSuggestion()
            if (r1 == 0) goto L51
            com.expedia.bookings.data.SuggestionV4$RegionNames r1 = r1.regionNames
            if (r1 == 0) goto L51
            java.lang.String r1 = r1.displayName
            goto L52
        L51:
            r1 = r2
        L52:
            boolean r1 = kotlin.jvm.internal.Intrinsics.m123810e(r1, r0)
            if (r1 != 0) goto L72
            com.expedia.bookings.data.hotels.HotelSearchParams r1 = r3.getCachedParams()
            if (r1 == 0) goto L6b
            com.expedia.bookings.data.SuggestionV4 r1 = r1.getSuggestion()
            if (r1 == 0) goto L6b
            com.expedia.bookings.data.SuggestionV4$RegionNames r1 = r1.regionNames
            if (r1 == 0) goto L6b
            java.lang.String r1 = r1.fullName
            goto L6c
        L6b:
            r1 = r2
        L6c:
            boolean r0 = kotlin.jvm.internal.Intrinsics.m123810e(r1, r0)
            if (r0 == 0) goto Lac
        L72:
            com.expedia.bookings.data.hotels.HotelSearchParams r0 = r3.getCachedParams()
            if (r0 == 0) goto L84
            com.expedia.bookings.data.SuggestionV4 r0 = r0.getSuggestion()
            if (r0 == 0) goto L84
            com.expedia.bookings.data.SuggestionV4$RegionNames r0 = r0.regionNames
            if (r0 == 0) goto L84
            r0.shortName = r2
        L84:
            com.expedia.bookings.data.hotels.HotelSearchParams r0 = r3.getCachedParams()
            if (r0 == 0) goto L96
            com.expedia.bookings.data.SuggestionV4 r0 = r0.getSuggestion()
            if (r0 == 0) goto L96
            com.expedia.bookings.data.SuggestionV4$RegionNames r0 = r0.regionNames
            if (r0 == 0) goto L96
            r0.displayName = r2
        L96:
            com.expedia.bookings.data.hotels.HotelSearchParams r0 = r3.getCachedParams()
            if (r0 == 0) goto Lac
            com.expedia.bookings.data.SuggestionV4 r0 = r0.getSuggestion()
            if (r0 == 0) goto Lac
            com.expedia.bookings.data.SuggestionV4$RegionNames r0 = r0.regionNames
            if (r0 == 0) goto Lac
            java.lang.String r1 = r4.getRegionName()
            r0.fullName = r1
        Lac:
            com.expedia.search.utils.SearchFormParamsManager r0 = r3.searchFormParamsManager
            r0.updateDates(r4)
            com.expedia.hotels.utils.HotelSearchManager r0 = r3.getHotelSearchManager()
            com.expedia.bookings.data.hotels.HotelSearchParams r1 = r3.getCachedParams()
            r0.updateHotelSearchResponse(r4, r1)
            com.expedia.bookings.data.packages.MultiItemSessionInfo r4 = r4.getSessionInfo()
            if (r4 == 0) goto Lce
            vt3.b r0 = r3.getSessionIdSubject()
            r0.onNext(r4)
            aw3.e0<com.expedia.bookings.data.packages.MultiItemSessionInfo> r3 = r3._sessionState
            r3.setValue(r4)
        Lce:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.searchresults.HotelResultsViewModel.onSearchResponseSuccess(com.expedia.bookings.data.hotels.HotelSearchResponse):void");
    }

    public final void publishFilterState(ShoppingSortAndFilters data) {
        String strIsShoppingDataValid = isShoppingDataValid(data);
        if (data != null && StringsKt.m130339n0(strIsShoppingDataValid)) {
            this.filterPillDisplaySubject.onNext(C80845m.m255818c(getAppliedFilterCountAndText(data)));
            return;
        }
        this.filterPillDisplaySubject.onNext(C80845m.m255817b(new Throwable(C41399e.m130387f("Invalid ShoppingSortAndFilters data " + strIsShoppingDataValid))));
    }

    public final void runFilteredSearch(@NotNull AbstractC46506w0<ShoppingSearchCriteriaInput> criteriaInput, EGLatLng mapCenter, Bounds mapBounds, HotelSearchParams hotelSearchParams) throws IllegalArgumentException {
        HotelSearchParams searchParams;
        SuggestionV4 suggestion;
        SuggestionV4 suggestionV4Copy;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM150476b;
        Intrinsics.checkNotNullParameter(criteriaInput, "criteriaInput");
        getHotelSearchManager().reset();
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a = criteriaInput.m146515a();
        if (shoppingSearchCriteriaInputM146515a == null) {
            return;
        }
        List<SelectedValueInput> listCheckForPets = checkForPets(shoppingSearchCriteriaInputM146515a.m150482g().m146515a());
        if (listCheckForPets != null && (shoppingSearchCriteriaInputM150476b = ShoppingSearchCriteriaInput.m150476b(shoppingSearchCriteriaInputM146515a, null, null, null, null, AbstractC46506w0.INSTANCE.m146519c(listCheckForPets), 15, null)) != null) {
            shoppingSearchCriteriaInputM146515a = shoppingSearchCriteriaInputM150476b;
        }
        SuggestionV4 suggestionV4 = null;
        if (mapBounds != null && (searchParams = getSearchParams()) != null && (suggestion = searchParams.getSuggestion()) != null && (suggestionV4Copy = suggestion.copy()) != null) {
            suggestionV4Copy.isSearchThisArea = false;
            suggestionV4Copy.bounds = EGMapBoundsMapper.INSTANCE.toBounds(mapBounds);
            if (mapCenter != null) {
                SuggestionV4.LatLng latLng = new SuggestionV4.LatLng();
                latLng.lat = mapCenter.getLatitude();
                latLng.lng = mapCenter.getLongitude();
                suggestionV4Copy.coordinates = latLng;
            }
            suggestionV4 = suggestionV4Copy;
        }
        HotelSearchParams hotelSearchParamsBuild = newParamBuilderFromParams(hotelSearchParams, true).destination(getDestinationFromSearchByNameFilterId(shoppingSearchCriteriaInputM146515a, suggestionV4)).filterCriteria(shoppingSearchCriteriaInputM146515a).build();
        hotelSearchParamsBuild.getSuggestion().isFilteredSearch = true;
        doSearch$default(this, hotelSearchParamsBuild, false, false, 6, null);
    }

    public final void runSearchWithAddedFilters(@NotNull AbstractC46506w0<ShoppingSearchCriteriaInput> criteriaInput) {
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputUpdateSelections;
        Intrinsics.checkNotNullParameter(criteriaInput, "criteriaInput");
        getHotelSearchManager().reset();
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a = criteriaInput.m146515a();
        if (shoppingSearchCriteriaInputM146515a != null) {
            HotelSearchParams cachedParams = getCachedParams();
            if (cachedParams == null || (shoppingSearchCriteriaInputUpdateSelections = HotelSearchParamsGraphQLExtensionsKt.updateSelections(cachedParams, criteriaInput)) == null) {
                shoppingSearchCriteriaInputUpdateSelections = shoppingSearchCriteriaInputM146515a;
            }
            HotelSearchParams.Builder builderNewParamBuilderFromParams = newParamBuilderFromParams(getCachedParams(), true);
            SuggestionV4 destinationFromSearchByNameFilterId$default = getDestinationFromSearchByNameFilterId$default(this, shoppingSearchCriteriaInputM146515a, null, 2, null);
            if (destinationFromSearchByNameFilterId$default != null) {
                builderNewParamBuilderFromParams.destination(destinationFromSearchByNameFilterId$default);
            }
            doSearch$default(this, builderNewParamBuilderFromParams.filterCriteria(shoppingSearchCriteriaInputUpdateSelections).build(), false, false, 6, null);
        }
    }

    public final void runThematicSearch(@NotNull SelectedValueInput newCategorySelection) {
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputApplyThematicSearchCriteria$default;
        Intrinsics.checkNotNullParameter(newCategorySelection, "newCategorySelection");
        this.previousSelectedCategory = Intrinsics.m123810e(newCategorySelection, this.previousSelectedCategory) ? null : newCategorySelection;
        HotelSearchParams cachedParams = getCachedParams();
        if (cachedParams == null || (shoppingSearchCriteriaInputApplyThematicSearchCriteria$default = HotelSearchParamsGraphQLExtensionsKt.applyThematicSearchCriteria$default(cachedParams, newCategorySelection, false, 2, null)) == null) {
            return;
        }
        doSearch$default(this, newParamBuilderFromParams(getCachedParams(), true).filterCriteria(shoppingSearchCriteriaInputApplyThematicSearchCriteria$default).build(), false, false, 6, null);
    }

    public final boolean searchIsNotRegionBlocked$hotels_release() {
        String str;
        String str2 = this.regionSearch;
        return (str2 != null && StringsKt.m130301U(str2, this.stringSource.fetch(C10001R.string.country_co), false, 2, null)) || ((str = this.regionSearch) != null && StringsKt.m130301U(str, this.stringSource.fetch(C10001R.string.country_jp), false, 2, null));
    }

    public final int searchPaginationPageSize(int startIndex, boolean isFromMap) {
        return hotelSettingProvider().getSearchPageSize(startIndex, isFromMap);
    }

    public final void searchParamsWasChangedOnDetailPage() {
        this.isParamsChangedOnDetailsPage = true;
    }

    public final void sendCustomActionToRum$hotels_release(@NotNull String actionName, @NotNull Map<String, ? extends Object> ddAttributes) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(ddAttributes, "ddAttributes");
        this.rumTrackerProvider.trackEvent(new SingleAction(getScreenId$hotels_release().getId(), EnumC72665t.f293440i, actionName, C41076s.m123584f(TuplesKt.m122991a(InterfaceC72669x.a.f293467g, ddAttributes))));
    }

    public final void sendErrorToRum$hotels_release(@NotNull String message, @NotNull Map<String, ? extends Object> ddAttributes, Throwable error) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(ddAttributes, "ddAttributes");
        this.rumTrackerProvider.trackEvent(new Error(getScreenId$hotels_release().getId(), C41076s.m123584f(TuplesKt.m122991a(InterfaceC72669x.a.f293467g, ddAttributes)), message, EnumC72667v.f293448d, error));
    }

    public final void setAnalyticsLogger(@NotNull AnalyticsLogger analyticsLogger) {
        Intrinsics.checkNotNullParameter(analyticsLogger, "<set-?>");
        this.analyticsLogger = analyticsLogger;
    }

    public final void setAppOpenedFromDeepLink(boolean z14) {
        this.appOpenedFromDeepLink = z14;
    }

    public final void setDeeplinkSourceInfo(DeeplinkSourceInfo deeplinkSourceInfo) {
        this.deeplinkSourceInfo = deeplinkSourceInfo;
    }

    public final void setHasPackagesNewLoaderShown(boolean z14) {
        this.hasPackagesNewLoaderShown = z14;
    }

    public final void setHotelEventUtil(@NotNull HotelEventsUtil hotelEventsUtil) {
        Intrinsics.checkNotNullParameter(hotelEventsUtil, "<set-?>");
        this.hotelEventUtil = hotelEventsUtil;
    }

    @Override // com.expedia.hotels.searchresults.BaseHotelResultsViewModel
    public void setLineOfBusiness(@NotNull LineOfBusiness lineOfBusiness) {
        Intrinsics.checkNotNullParameter(lineOfBusiness, "<set-?>");
        this.lineOfBusiness = lineOfBusiness;
    }

    public final void setListPaginationInput(@NotNull PaginationInput paginationInput) {
        Intrinsics.checkNotNullParameter(paginationInput, "<set-?>");
        this.listPaginationInput = paginationInput;
    }

    public final void setPendingFilterSearchMapData(Pair<EGLatLng, Bounds> pair) {
        this.pendingFilterSearchMapData = pair;
    }

    public final void setPreviousSelectedCategory(SelectedValueInput selectedValueInput) {
        this.previousSelectedCategory = selectedValueInput;
    }

    public final void setRegionSearch$hotels_release(String str) {
        this.regionSearch = str;
    }

    public final void setRemoveUpsellingCriteriaFromNextSetOfParams(boolean z14) {
        this.removeUpsellingCriteriaFromNextSetOfParams = z14;
    }

    public final void setSessionIdChanged(boolean z14) {
        this.sessionIdChanged = z14;
    }

    public final boolean shouldHotelsResultsUseAutoCompletion() {
        return this.searchFormHelper.shouldUseAutoCompletion();
    }

    public final boolean shouldUpdateSrpPlaybackParams(PropertySearchCriteriaInput newInput) {
        PropertySearchCriteriaInput propertyCriteriaInput = SearchFormParamsManagerKt.toPropertyCriteriaInput(this.searchFormParamsManager.getSrpPlaybackHotelSearchParams().getValue());
        return this.isParamsChangedOnDetailsPage || isLocationChanged(propertyCriteriaInput, newInput) || isPetsFiltersChangedForPlayback(propertyCriteriaInput, newInput) || isInvalidatedDate(newInput) || isDatesChanged(propertyCriteriaInput, newInput) || isRoomsChanged(propertyCriteriaInput, newInput);
    }

    @Override // com.expedia.hotels.searchresults.BaseHotelResultsViewModel
    public void showAlwaysOnSurvey(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (TnLEvaluator.DefaultImpls.isVariantOne$default(this.tnLEvaluator, TnLMVTValue.SRP_DUET_INTEGRATION, false, 2, null)) {
            this.qualtrics.changeInitializationDelay(0L);
            this.qualtrics.addQualtricsProperties(context, C41063f.m123530q(TuplesKt.m122991a(QualtricsProperty.VIEW.getKey(), getFromPackages() ? Constants.LODGING_SRP_PACKAGE_VIEW : Constants.LODGING_SRP_VIEW), TuplesKt.m122991a(QualtricsProperty.SURVEY.getKey(), C41405k.m130407J(Constants.LODGING_SRP_SURVEY, "{brand}", this.buildConfigProvider.getFlavor(), false, 4, null)), TuplesKt.m122991a(QualtricsProperty.LOCALE.getKey(), this.localeProvider.getLocale().getLanguage() + "_" + this.localeProvider.getLocale().getCountry()), TuplesKt.m122991a(QualtricsProperty.LOB.getKey(), getFromPackages() ? Constants.PACKAGES_LOB_SURVEY : Constants.LODGING_LOB_SURVEY), TuplesKt.m122991a(QualtricsProperty.APP.getKey(), this.buildConfigProvider.getFlavor()), TuplesKt.m122991a(QualtricsProperty.LOYALTY.getKey(), C85702b.m269157a(this.userState.getLoyaltyTierName(), ""))));
            QualtricsSurvey qualtricsSurvey = this.qualtrics;
            String hotelInterceptId = this.productFlavourFeatureConfig.getHotelInterceptId(Constants.SRP_ALWAYS_ON_SURVEY);
            qualtricsSurvey.showSurvey(context, hotelInterceptId != null ? hotelInterceptId : "");
        }
    }

    public final void showCloseIconToolbarBtn(boolean showCloseIconOnToolbar) {
        InterfaceC53449i1<LodgingToolbarData> interfaceC53449i1 = this.toolbarState;
        interfaceC53449i1.setValue(LodgingToolbarData.m63497b(interfaceC53449i1.getValue(), null, null, null, showCloseIconOnToolbar ? EnumC54971t.f217476f : EnumC54971t.f217475e, showCloseIconOnToolbar ? this.stringSource.fetch(C9671R.string.toolbar_nav_icon_close_cont_desc) : this.stringSource.fetch(C9671R.string.toolbar_nav_icon_cont_desc), 7, null));
    }

    @Override // com.expedia.hotels.searchresults.BaseHotelResultsViewModel
    public void showMapLoadingOverlay() {
        if (isStreamingSearchExperimentEnabled() || isMapLoadingStateEnabled$hotels_release()) {
            return;
        }
        super.showMapLoadingOverlay();
    }

    @Override // com.expedia.hotels.searchresults.BaseHotelResultsViewModel
    public void showPersonalisedSurvey(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (TnLEvaluator.DefaultImpls.isVariantTwo$default(this.tnLEvaluator, TnLMVTValue.SRP_DUET_INTEGRATION, false, 2, null)) {
            this.qualtrics.changeInitializationDelay(0L);
            this.qualtrics.addQualtricsProperties(context, C41063f.m123530q(TuplesKt.m122991a(QualtricsProperty.VIEW.getKey(), C41405k.m130407J(getFromPackages() ? Constants.LODGING_PERSONALIZED_PACKAGE_VIEW : Constants.LODGING_PERSONALIZED_VIEW, "{brand}", this.buildConfigProvider.getFlavor(), false, 4, null)), TuplesKt.m122991a(QualtricsProperty.SURVEY.getKey(), C41405k.m130407J(Constants.LODGING_SRP_SURVEY, "{brand}", this.buildConfigProvider.getFlavor(), false, 4, null)), TuplesKt.m122991a(QualtricsProperty.LOCALE.getKey(), this.localeProvider.getLocale().getLanguage() + "_" + this.localeProvider.getLocale().getCountry()), TuplesKt.m122991a(QualtricsProperty.LOB.getKey(), getFromPackages() ? Constants.PACKAGES_LOB_SURVEY : Constants.LODGING_LOB_SURVEY), TuplesKt.m122991a(QualtricsProperty.APP.getKey(), this.buildConfigProvider.getFlavor()), TuplesKt.m122991a(QualtricsProperty.LOYALTY.getKey(), C85702b.m269157a(this.userState.getLoyaltyTierName(), ""))));
            QualtricsSurvey qualtricsSurvey = this.qualtrics;
            String hotelInterceptId = this.productFlavourFeatureConfig.getHotelInterceptId(Constants.SRP_PERSONALISED_SURVEY);
            qualtricsSurvey.showSurvey(context, hotelInterceptId != null ? hotelInterceptId : "");
        }
    }

    public final boolean showUSFTCLoadingScreen$hotels_release() {
        return searchIsNotDatelessVrbo() || searchIsNotRegionBlocked$hotels_release() || searchIsNotFromRecentSearches();
    }

    public final void startSrpPerformanceTracker$hotels_release() {
        if (TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.SRP_PERFORMANCE_FIREBASE_LOGGING, false, 2, null)) {
            EvaluationData evaluationData$default = TnLEvaluator.DefaultImpls.getEvaluationData$default(this.tnLEvaluator, TnLMVTValue.LODGING_SRP_ONE_KEY_TMOD, false, 2, null);
            EvaluationData evaluationDataEvaluateAndLog = this.tnLEvaluator.evaluateAndLog(TnLMVTValue.LODGING_SRP_PRE_FETCHING.getExperimentId());
            this.rumTrackerProvider.trackEvent(new ViewInit(getScreenId$hotels_release().getId(), getScreenId$hotels_release().getId(), getKeyComponents(), C41077t.m123594n(TuplesKt.m122991a(InterfaceC72669x.a.f293464d, C41076s.m123584f(TuplesKt.m122991a("deeplink", String.valueOf(this.appOpenedFromDeepLink)))), TuplesKt.m122991a(InterfaceC72669x.a.f293465e, C41077t.m123594n(TuplesKt.m122991a("LODGING_SRP_ONE_KEY_TMOD", evaluationData$default.getExperimentId() + FlightsConstants.MINUS_OPERATOR + evaluationData$default.getBucketValue()), TuplesKt.m122991a("LODGING_SRP_PRE_FETCHING", evaluationDataEvaluateAndLog.getExperimentId() + FlightsConstants.MINUS_OPERATOR + evaluationDataEvaluateAndLog.getBucketValue()))))));
        }
    }

    @NotNull
    public final ResultTemplateStepIndicatorViewModel stepIndicatorViewModel(@NotNull final StepIndicatorData stepIndicatorData, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(stepIndicatorData, "stepIndicatorData");
        Intrinsics.checkNotNullParameter(context, "context");
        return new ResultTemplateStepIndicatorViewModel(stepIndicatorData.m186023c(), new FetchResources(context).dimenPixelSize(C18515R.dimen.spacing__3x), 0, stepIndicatorData.getPriceLockUp(), new InterfaceC53684c() { // from class: com.expedia.hotels.searchresults.HotelResultsViewModel.stepIndicatorViewModel.1
            @Override // n43.InterfaceC53684c
            public void onStepIndicatorItemClick(int legNumber) {
                StepIndicatorTracking stepIndicatorTracking;
                InterfaceViewOnClickListenerC59475d interfaceViewOnClickListenerC59475d = stepIndicatorData.m186023c().get(legNumber);
                if (interfaceViewOnClickListenerC59475d instanceof ResultTemplateStepIndicatorItemData) {
                    ResultTemplateStepIndicatorItemData resultTemplateStepIndicatorItemData = (ResultTemplateStepIndicatorItemData) interfaceViewOnClickListenerC59475d;
                    if (resultTemplateStepIndicatorItemData.getAction() != null) {
                        ResultsTemplateActions action = resultTemplateStepIndicatorItemData.getAction();
                        HotelResultsFunctionalityBehaviour resultsBehaviorHelper = this.getResultsBehaviorHelper();
                        ResultsTemplateActions action2 = resultTemplateStepIndicatorItemData.getAction();
                        Intrinsics.m123813h(action2, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.commerce.action.ResultsTemplateActions");
                        resultsBehaviorHelper.changeAction(action2);
                        if (!(action instanceof ResultsTemplateActions.PackagesStepIndicatorItemAction) || (stepIndicatorTracking = this.stepIndicatorTracking) == null) {
                            return;
                        }
                        Set<Analytics.Click> analytics = ((ResultsTemplateActions.PackagesStepIndicatorItemAction) action).getAnalytics();
                        ArrayList arrayList = new ArrayList(C41064g.m123540y(analytics, 10));
                        for (Analytics.Click click : analytics) {
                            arrayList.add(new Pair<>(click.getReferrerId(), click.getLinkName()));
                        }
                        stepIndicatorTracking.trackClick(arrayList);
                    }
                }
            }
        });
    }

    public final void stopSrpPerformanceTracker$hotels_release() {
        if (this.isPUTLogged) {
            return;
        }
        this.rumTrackerProvider.trackEvent(new ViewUsable(getScreenId$hotels_release().getId(), null, 2, null));
        this.isPUTLogged = true;
    }

    public final void trackErrorForMeSoDeeplink$hotels_release(@NotNull ApiError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        DeeplinkSourceInfo deeplinkSourceInfo = this.deeplinkSourceInfo;
        if (deeplinkSourceInfo == null || !deeplinkSourceInfo.isSponsoredContent()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ApiError.Code errorCode = error.getErrorCode();
        if (errorCode == null) {
            errorCode = ApiError.Code.UNMAPPED_ERROR;
        }
        linkedHashMap.put("error_code", errorCode.name());
        String apiErrorMessage = error.getApiErrorMessage();
        if (apiErrorMessage == null) {
            apiErrorMessage = "";
        }
        linkedHashMap.put("error_description", apiErrorMessage);
        MeSoRumUtilsKt.addMeSoRumAttributes(linkedHashMap, deeplinkSourceInfo, getScreenId$hotels_release().getId());
        sendErrorToRum$hotels_release(MeSoRumUtilsKt.getMeSoErrorMessage(deeplinkSourceInfo), linkedHashMap, error);
    }

    public final void trackFloatingPillFilterClick() {
        this.hotelTracking.trackHotelFilterPillSelected();
    }

    public final void trackIfNoResultsForMeSoDeeplink$hotels_release(@NotNull PropertySearchQuery.PropertySearch propertySearch) {
        Object next;
        Intrinsics.checkNotNullParameter(propertySearch, "propertySearch");
        HotelSearchParams searchParams = getSearchParams();
        if (searchParams == null || searchParams.getStartIndex() != 0) {
            return;
        }
        Iterator<T> it = propertySearch.m106542i().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((PropertySearchQuery.PropertySearchListing) next).getOnLodgingCard() != null) {
                    break;
                }
            }
        }
        if (((PropertySearchQuery.PropertySearchListing) next) == null) {
            trackErrorForMeSoDeeplink$hotels_release(new ApiError(ApiError.Code.HOTEL_SEARCH_NO_RESULTS));
        }
    }

    public final void trackPreAppliedToastDisplayed(String egdsElementId) {
        if (Intrinsics.m123810e(egdsElementId, Constants.PRE_APPIED_FILTERS_TOAST_EGDS_ID)) {
            this.hotelTracking.trackPreAppliedToastMessageViewed();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateDateRangeAndPlaybackCriteria$hotels_release(@org.jetbrains.annotations.NotNull p325iv.PropertySearchQuery.PropertySearch r30) {
        /*
            r29 = this;
            java.lang.String r0 = "searchResult"
            r1 = r30
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            com.expedia.bookings.data.hotels.HotelSearchParams r0 = r29.getCachedParams()
            r2 = 0
            if (r0 == 0) goto L4c
            md0.ge3 r0 = r0.getFilterCriteria()
            if (r0 == 0) goto L4c
            ma.w0 r0 = r0.m150478c()
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r0.m146515a()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L4c
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L28:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L42
            java.lang.Object r3 = r0.next()
            r4 = r3
            md0.fu r4 = (md0.BooleanValueInput) r4
            java.lang.String r4 = r4.getId()
            java.lang.String r5 = "isInvalidatedDate"
            boolean r4 = kotlin.jvm.internal.Intrinsics.m123810e(r4, r5)
            if (r4 == 0) goto L28
            goto L43
        L42:
            r3 = r2
        L43:
            md0.fu r3 = (md0.BooleanValueInput) r3
            if (r3 == 0) goto L4c
            boolean r0 = r3.getValue()
            goto L4d
        L4c:
            r0 = 0
        L4d:
            if (r0 != 0) goto L50
            return
        L50:
            iv.b$e r0 = r1.getCriteria()
            iv.b$b0 r0 = r0.getPrimary()
            jz.a r0 = r0.getPrimaryPropertyCriteria()
            jz.a$c r0 = r0.getDateRange()
            if (r0 == 0) goto L73
            jz.m r1 = r0.getPropertyDateRange()
            if (r1 == 0) goto L73
            jz.m$a r1 = r1.getCheckInDate()
            if (r1 == 0) goto L73
            ke.z r1 = r1.getDate()
            goto L74
        L73:
            r1 = r2
        L74:
            if (r0 == 0) goto L87
            jz.m r0 = r0.getPropertyDateRange()
            if (r0 == 0) goto L87
            jz.m$b r0 = r0.getCheckOutDate()
            if (r0 == 0) goto L87
            ke.z r0 = r0.getDate()
            goto L88
        L87:
            r0 = r2
        L88:
            if (r1 == 0) goto L9d
            org.joda.time.LocalDate r3 = new org.joda.time.LocalDate
            int r4 = r1.getYear()
            int r5 = r1.getMonth()
            int r1 = r1.getDay()
            r3.<init>(r4, r5, r1)
            r8 = r3
            goto L9e
        L9d:
            r8 = r2
        L9e:
            if (r0 == 0) goto Lb3
            org.joda.time.LocalDate r1 = new org.joda.time.LocalDate
            int r3 = r0.getYear()
            int r4 = r0.getMonth()
            int r0 = r0.getDay()
            r1.<init>(r3, r4, r0)
            r9 = r1
            goto Lb4
        Lb3:
            r9 = r2
        Lb4:
            com.expedia.bookings.data.hotels.HotelSearchParams r6 = r29.getCachedParams()
            if (r6 == 0) goto Le0
            r27 = 1048569(0xffff9, float:1.469358E-39)
            r28 = 0
            r7 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            com.expedia.bookings.data.hotels.HotelSearchParams r2 = com.expedia.bookings.data.hotels.HotelSearchParams.copy$default(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
        Le0:
            r0 = r29
            r0.setCachedParams(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.searchresults.HotelResultsViewModel.updateDateRangeAndPlaybackCriteria$hotels_release(iv.b$e0):void");
    }

    public final void updateMultiCityTitle$hotels_release(@NotNull PropertySearchQuery.PropertySearch searchResult) {
        String regionName;
        HotelSearchParams searchParams;
        Intrinsics.checkNotNullParameter(searchResult, "searchResult");
        if (!getFromPackages() || (regionName = searchResult.getCriteria().getPrimary().getPrimaryPropertyCriteria().getDestination().getRegionName()) == null || (searchParams = getSearchParams()) == null) {
            return;
        }
        SuggestionV4.RegionNames regionNames = searchParams.getSuggestion().regionNames;
        if (regionNames != null) {
            regionNames.displayName = regionName;
        }
        SuggestionV4.RegionNames regionNames2 = searchParams.getSuggestion().regionNames;
        if (regionNames2 != null) {
            regionNames2.shortName = regionName;
        }
        if (!getFromPackages() || this.hasPackagesNewLoaderShown) {
            updateTitles("", searchParams);
        }
    }

    public final void updatePaginationInput(int startIndex, boolean isFromMap) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        this.listPaginationInput = new PaginationInput(companion.m146518b(Integer.valueOf(searchPaginationPageSize(startIndex, isFromMap))), companion.m146519c(Integer.valueOf(startIndex)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updatePlaybackSuggestionCriteria$hotels_release(@org.jetbrains.annotations.NotNull p325iv.PropertySearchQuery.PropertySearch r30) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.searchresults.HotelResultsViewModel.updatePlaybackSuggestionCriteria$hotels_release(iv.b$e0):void");
    }

    public final void updatePropertiesListState(@NotNull HotelSearchParams params, boolean isNewSearch) {
        Intrinsics.checkNotNullParameter(params, "params");
        PropertySearchCriteriaInput propertySearchCriteriaInputValidatePaginationCriteria$hotels_release = validatePaginationCriteria$hotels_release(isNewSearch, params);
        InterfaceC5597e0<LodgingPropertiesInputState> interfaceC5597e0 = this.listInputState;
        interfaceC5597e0.setValue(LodgingPropertiesInputState.m225337b(interfaceC5597e0.getValue(), propertySearchCriteriaInputValidatePaginationCriteria$hotels_release, HotelSearchParamsGraphQLExtensionsKt.toMarketing(params).m146515a(), HotelSearchParamsGraphQLExtensionsKt.toProductShoppingCriteriaInput$default(params, getLineOfBusiness(), this.listPaginationInput, null, null, 12, null), HotelSearchParamsGraphQLExtensionsKt.toPropertyShopOptions(params), convertToShoppingContextInput(this.sessionState.getValue()), this.listPaginationInput, null, 64, null));
    }

    public final void updateSearchCriteria$hotels_release(@NotNull PropertySearchQuery.PropertySearch searchResult) {
        ShoppingSearchCriteriaFragment shoppingSearchCriteriaFragment;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ShoppingSearchCriteriaInput filterCriteria;
        Intrinsics.checkNotNullParameter(searchResult, "searchResult");
        PropertySearchQuery.Secondary secondary = searchResult.getCriteria().getSecondary();
        if (secondary == null || (shoppingSearchCriteriaFragment = secondary.getShoppingSearchCriteriaFragment()) == null) {
            return;
        }
        List<ShoppingSearchCriteriaFragment.Selection> listM134458e = shoppingSearchCriteriaFragment.m134458e();
        HotelSearchParams hotelSearchParamsCopy$default = null;
        if (listM134458e != null) {
            List<ShoppingSearchCriteriaFragment.Selection> list = listM134458e;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (ShoppingSearchCriteriaFragment.Selection selection : list) {
                arrayList.add(new SelectedValueInput(selection.getSelectedValueFragment().getId(), selection.getSelectedValueFragment().getValue()));
            }
        } else {
            arrayList = null;
        }
        List<ShoppingSearchCriteriaFragment.Range> listM134457d = shoppingSearchCriteriaFragment.m134457d();
        if (listM134457d != null) {
            List<ShoppingSearchCriteriaFragment.Range> list2 = listM134457d;
            arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
            for (ShoppingSearchCriteriaFragment.Range range : list2) {
                arrayList2.add(new RangeValueInput(range.getRangeValueFragment().getId(), range.getRangeValueFragment().getMax(), range.getRangeValueFragment().getMin()));
            }
        } else {
            arrayList2 = null;
        }
        List<ShoppingSearchCriteriaFragment.Boolean> listM134454a = shoppingSearchCriteriaFragment.m134454a();
        if (listM134454a != null) {
            List<ShoppingSearchCriteriaFragment.Boolean> list3 = listM134454a;
            arrayList3 = new ArrayList(C41064g.m123540y(list3, 10));
            for (ShoppingSearchCriteriaFragment.Boolean r24 : list3) {
                arrayList3.add(new BooleanValueInput(r24.getBooleanValueFragment().getId(), r24.getBooleanValueFragment().getValue()));
            }
        } else {
            arrayList3 = null;
        }
        HotelSearchParams cachedParams = getCachedParams();
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = (cachedParams == null || (filterCriteria = cachedParams.getFilterCriteria()) == null) ? new ShoppingSearchCriteriaInput(null, null, null, null, null, 31, null) : filterCriteria;
        HotelSearchParams cachedParams2 = getCachedParams();
        if (cachedParams2 != null) {
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            hotelSearchParamsCopy$default = HotelSearchParams.copy$default(cachedParams2, null, null, null, null, 0, null, false, null, null, null, false, false, null, false, false, ShoppingSearchCriteriaInput.m150476b(shoppingSearchCriteriaInput, companion.m146519c(arrayList3), null, null, companion.m146519c(arrayList2), companion.m146519c(arrayList), 6, null), null, null, 0, null, 1015807, null);
        }
        setCachedParams(hotelSearchParamsCopy$default);
    }

    public final void updateSearchId(boolean isNewSearch) {
        String searchId;
        HotelSearchParams searchParams = getSearchParams();
        if (searchParams != null) {
            if (isNewSearch || (searchId = searchParams.getSearchId()) == null || searchId.length() == 0) {
                UUID uuidRandomUUID = UUID.randomUUID();
                Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
                searchParams.setSearchId(uuidRandomUUID.toString());
            }
        }
    }

    public final void updateToolbarInformation(@NotNull String title) {
        HotelSearchParams cachedParams;
        Intrinsics.checkNotNullParameter(title, "title");
        if (!getFromPackages()) {
            InterfaceC53449i1<LodgingToolbarData> interfaceC53449i1 = this.toolbarState;
            interfaceC53449i1.setValue(LodgingToolbarData.m63497b(interfaceC53449i1.getValue(), title, null, null, null, null, 30, null));
        } else {
            if (!this.hasPackagesNewLoaderShown || (cachedParams = getCachedParams()) == null) {
                return;
            }
            updateTitles(title, cachedParams);
        }
    }

    @NotNull
    public final PropertySearchCriteriaInput validatePaginationCriteria$hotels_release(boolean isNewSearch, @NotNull HotelSearchParams params) {
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM150476b;
        AbstractC46506w0<ShoppingSearchCriteriaInput> abstractC46506w0M161537d;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a;
        AbstractC46506w0<List<NumberValueInput>> abstractC46506w0M150479d;
        Intrinsics.checkNotNullParameter(params, "params");
        PropertySearchCriteriaInput propertySearchCriteriaInput = (PropertySearchCriteriaInput) HotelSearchParamsGraphQLExtensionsKt.toCriteria$default(params, this.listPaginationInput, false, 2, null).m146516b();
        if (isNewSearch) {
            return propertySearchCriteriaInput;
        }
        PropertySearchCriteriaInput propertySearchCriteria = this.listInputState.getValue().getPropertySearchCriteria();
        if (propertySearchCriteria == null || (abstractC46506w0M161537d = propertySearchCriteria.m161537d()) == null || (shoppingSearchCriteriaInputM146515a = abstractC46506w0M161537d.m146515a()) == null) {
            shoppingSearchCriteriaInputM150476b = null;
        } else {
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a2 = propertySearchCriteriaInput.m161537d().m146515a();
            shoppingSearchCriteriaInputM150476b = ShoppingSearchCriteriaInput.m150476b(shoppingSearchCriteriaInputM146515a, null, companion.m146519c((shoppingSearchCriteriaInputM146515a2 == null || (abstractC46506w0M150479d = shoppingSearchCriteriaInputM146515a2.m150479d()) == null) ? null : abstractC46506w0M150479d.m146515a()), null, null, null, 29, null);
        }
        return PropertySearchCriteriaInput.m161534b(propertySearchCriteriaInput, null, AbstractC46506w0.INSTANCE.m146519c(shoppingSearchCriteriaInputM150476b), 1, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelResultsViewModel(@NotNull final HotelSearchManager hotelSearchManager, @NotNull WebViewConfirmationUtilsSource webViewConfirmationUtils, @NotNull EndpointProviderInterface endPointProvider, @NotNull AppTestingStateSource appTestingStateSource, @NotNull HotelErrorTracking errorTracking, @NotNull CalendarRules calendarRules, @NotNull StringSource stringSource, @NotNull TnLEvaluator tnLEvaluator, @NotNull StepIndicatorRepository stepIndicatorRepository, @NotNull StepIndicatorResponseAdapter stepIndicatorAdapter, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull IHotelFavoritesCache favoritesCache, @NotNull HotelTracking hotelTracking, @NotNull final SearchTrackingHelper searchTrackingHelper, @NotNull HSRMapTrackingHelper mapTrackingHelper, @NotNull InterfaceC74584p httpClientProvider, @NotNull HotelResultsFunctionalityBehaviour resultsBehaviorHelper, @NotNull HotelLauncher hotelLauncher, @NotNull PrivacyTrackingAllowedProvider privacyTrackingAllowedProvider, @NotNull Map<Component, Map<String, Object>> extensions, ExtensionProvider extensionProvider, @NotNull TripsNavUtils tripsNavUtils, @NotNull TripsNavigationEventProducer tripsNavigationEventProducer, @NotNull TripsViewDataHandler tripsViewDataHandler, @NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig, StepIndicatorTracking stepIndicatorTracking, @NotNull SearchFormHelper searchFormHelper, @NotNull SearchFormParamsManager searchFormParamsManager, @NotNull SearchFormLogHelper searchFormLogHelper, @NotNull NewGrowthViewModel growthViewModel, @NotNull HSRShareHelper shareHelper, @NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull LodgingSRPKeyComponents srpKeyComponents, @NotNull LegacyUISPrimeProvider uisPrimeProvider, @NotNull DeviceTypeProvider deviceTypeProvider, @NotNull MesoEventCollectorDataSource mesoEventCollectorDataSource, @NotNull IHotelThematicSearchCriteriaHandler hotelThematicSearchCriteriaHandler, @NotNull LocaleProvider localeProvider, @NotNull QualtricsSurvey qualtrics, @NotNull BuildConfigProvider buildConfigProvider, @NotNull UserState userState, @NotNull UDSDatePickerFactory udsDatePickerFactory, @NotNull CalendarTracking calendarTracking, @NotNull CustomDateTitleProvider customDateTitleProvider, @BexDispatcher(BexDispatchers.f48983IO) @NotNull CoroutineContext dispatcher) {
        SuggestionV4 suggestion;
        SuggestionV4.RegionNames regionNames;
        super(hotelSearchManager, searchTrackingHelper);
        Intrinsics.checkNotNullParameter(hotelSearchManager, "hotelSearchManager");
        Intrinsics.checkNotNullParameter(webViewConfirmationUtils, "webViewConfirmationUtils");
        Intrinsics.checkNotNullParameter(endPointProvider, "endPointProvider");
        Intrinsics.checkNotNullParameter(appTestingStateSource, "appTestingStateSource");
        Intrinsics.checkNotNullParameter(errorTracking, "errorTracking");
        Intrinsics.checkNotNullParameter(calendarRules, "calendarRules");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(stepIndicatorRepository, "stepIndicatorRepository");
        Intrinsics.checkNotNullParameter(stepIndicatorAdapter, "stepIndicatorAdapter");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(favoritesCache, "favoritesCache");
        Intrinsics.checkNotNullParameter(hotelTracking, "hotelTracking");
        Intrinsics.checkNotNullParameter(searchTrackingHelper, "searchTrackingHelper");
        Intrinsics.checkNotNullParameter(mapTrackingHelper, "mapTrackingHelper");
        Intrinsics.checkNotNullParameter(httpClientProvider, "httpClientProvider");
        Intrinsics.checkNotNullParameter(resultsBehaviorHelper, "resultsBehaviorHelper");
        Intrinsics.checkNotNullParameter(hotelLauncher, "hotelLauncher");
        Intrinsics.checkNotNullParameter(privacyTrackingAllowedProvider, "privacyTrackingAllowedProvider");
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        Intrinsics.checkNotNullParameter(tripsNavUtils, "tripsNavUtils");
        Intrinsics.checkNotNullParameter(tripsNavigationEventProducer, "tripsNavigationEventProducer");
        Intrinsics.checkNotNullParameter(tripsViewDataHandler, "tripsViewDataHandler");
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        Intrinsics.checkNotNullParameter(searchFormHelper, "searchFormHelper");
        Intrinsics.checkNotNullParameter(searchFormParamsManager, "searchFormParamsManager");
        Intrinsics.checkNotNullParameter(searchFormLogHelper, "searchFormLogHelper");
        Intrinsics.checkNotNullParameter(growthViewModel, "growthViewModel");
        Intrinsics.checkNotNullParameter(shareHelper, "shareHelper");
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        Intrinsics.checkNotNullParameter(srpKeyComponents, "srpKeyComponents");
        Intrinsics.checkNotNullParameter(uisPrimeProvider, "uisPrimeProvider");
        Intrinsics.checkNotNullParameter(deviceTypeProvider, "deviceTypeProvider");
        Intrinsics.checkNotNullParameter(mesoEventCollectorDataSource, "mesoEventCollectorDataSource");
        Intrinsics.checkNotNullParameter(hotelThematicSearchCriteriaHandler, "hotelThematicSearchCriteriaHandler");
        Intrinsics.checkNotNullParameter(localeProvider, "localeProvider");
        Intrinsics.checkNotNullParameter(qualtrics, "qualtrics");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        Intrinsics.checkNotNullParameter(userState, "userState");
        Intrinsics.checkNotNullParameter(udsDatePickerFactory, "udsDatePickerFactory");
        Intrinsics.checkNotNullParameter(calendarTracking, "calendarTracking");
        Intrinsics.checkNotNullParameter(customDateTitleProvider, "customDateTitleProvider");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.webViewConfirmationUtils = webViewConfirmationUtils;
        this.endPointProvider = endPointProvider;
        this.appTestingStateSource = appTestingStateSource;
        this.errorTracking = errorTracking;
        this.calendarRules = calendarRules;
        this.stringSource = stringSource;
        this.tnLEvaluator = tnLEvaluator;
        this.stepIndicatorRepository = stepIndicatorRepository;
        this.stepIndicatorAdapter = stepIndicatorAdapter;
        this.favoritesCache = favoritesCache;
        this.hotelTracking = hotelTracking;
        this.mapTrackingHelper = mapTrackingHelper;
        this.httpClientProvider = httpClientProvider;
        this.resultsBehaviorHelper = resultsBehaviorHelper;
        this.hotelLauncher = hotelLauncher;
        this.privacyTrackingAllowedProvider = privacyTrackingAllowedProvider;
        this.extensions = extensions;
        this.extensionProvider = extensionProvider;
        this.tripsNavUtils = tripsNavUtils;
        this.tripsNavigationEventProducer = tripsNavigationEventProducer;
        this.tripsViewDataHandler = tripsViewDataHandler;
        this.productFlavourFeatureConfig = productFlavourFeatureConfig;
        this.stepIndicatorTracking = stepIndicatorTracking;
        this.searchFormHelper = searchFormHelper;
        this.searchFormParamsManager = searchFormParamsManager;
        this.searchFormLogHelper = searchFormLogHelper;
        this.growthViewModel = growthViewModel;
        this.shareHelper = shareHelper;
        this.rumTrackerProvider = rumTrackerProvider;
        this.srpKeyComponents = srpKeyComponents;
        this.uisPrimeProvider = uisPrimeProvider;
        this.deviceTypeProvider = deviceTypeProvider;
        this.mesoEventCollectorDataSource = mesoEventCollectorDataSource;
        this.hotelThematicSearchCriteriaHandler = hotelThematicSearchCriteriaHandler;
        this.localeProvider = localeProvider;
        this.qualtrics = qualtrics;
        this.buildConfigProvider = buildConfigProvider;
        this.userState = userState;
        this.udsDatePickerFactory = udsDatePickerFactory;
        this.calendarTracking = calendarTracking;
        this.customDateTitleProvider = customDateTitleProvider;
        this.dispatcher = dispatcher;
        C78332b<HotelStayDates> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.dateChangedParamsSubject = c78332bM246056c;
        C78332b<SuggestionV4> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.locationParamsSubject = c78332bM246056c2;
        C78332b<Unit> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.searchInProgressSubject = c78332bM246056c3;
        C78332b<Unit> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.networkErrorSubject = c78332bM246056c4;
        this.lineOfBusiness = LineOfBusiness.HOTELS;
        C78332b<HotelSearchParams> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.userLoginStateChanged = c78332bM246056c5;
        C78332b<C80845m<Pair<Integer, String>>> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.filterPillDisplaySubject = c78332bM246056c6;
        C78332b<Unit> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.freeCancellationFilterApplied = c78332bM246056c7;
        C78332b<Unit> c78332bM246056c8 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c8, "create(...)");
        this.expediaRewardsFilterSubject = c78332bM246056c8;
        InterfaceC5597e0<MultiItemSessionInfo> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this._sessionState = interfaceC5597e0M25784a;
        this.sessionState = interfaceC5597e0M25784a;
        this.mapOverlayLoadingText = stringSource.fetch(C15181R.string.searching_stays);
        this.navigateToTrips = tripsNavigationEventProducer.getNavigateToTrips();
        this.tripsChangeSaveItemState = C53513x2.m167685f(null, null, 2, null);
        this.lodgingPlaybackMode = C53513x2.m167685f(new LodgingPlaybackMode.Collapsed(0L, 1, null), null, 2, null);
        this.listInputState = C5629u0.m25784a(new LodgingPropertiesInputState(null, null, null, null, null, null, getSearchBatching(), 63, null));
        this.toolbarState = C53513x2.m167685f(new LodgingToolbarData(null, null, null, null, null, 31, null), null, 2, null);
        this.propertySearchTraceIds = new ArrayList<>();
        this.splitViewSlimBanner = new C72193c();
        this.isThematicSearchPostMVPVariantEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.hotels.searchresults.x1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(HotelResultsViewModel.isThematicSearchPostMVPVariantEnabled_delegate$lambda$2(this.f53049d));
            }
        });
        this.isStreamingSearchExperimentEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.hotels.searchresults.f2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(HotelResultsViewModel.isStreamingSearchExperimentEnabled_delegate$lambda$3(this.f52760d));
            }
        });
        this.isMapLoadingStateEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.hotels.searchresults.g2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(HotelResultsViewModel.isMapLoadingStateEnabled_delegate$lambda$4(this.f52765d));
            }
        });
        this.isPrefetchSearchExperimentEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.hotels.searchresults.h2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(HotelResultsViewModel.isPrefetchSearchExperimentEnabled_delegate$lambda$5(this.f52773d));
            }
        });
        this.useIconsSearchResultsToolbar = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.hotels.searchresults.i2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(HotelResultsViewModel.useIconsSearchResultsToolbar_delegate$lambda$6(this.f52797d));
            }
        });
        this.isBexColors = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.hotels.searchresults.j2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(HotelResultsViewModel.isBexColors_delegate$lambda$7(this.f52804d));
            }
        });
        HotelSearchParams value = searchFormParamsManager.getHotelSearchParams().getValue();
        this.regionSearch = (value == null || (suggestion = value.getSuggestion()) == null || (regionNames = suggestion.regionNames) == null) ? null : regionNames.displayName;
        this.blockingDividedFetchEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.hotels.searchresults.k2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(HotelResultsViewModel.blockingDividedFetchEnabled_delegate$lambda$8(this.f52808d));
            }
        });
        searchFormLogHelper.setHotelResultsViewModelSessionId("HRVM|" + UUID.randomUUID());
        this.isPUTLogged = false;
        this.hasPackagesNewLoaderShown = false;
        setPackagesNewLoaderEnabled(false);
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        this.listPaginationInput = new PaginationInput(companion.m146518b(Integer.valueOf(searchPaginationPageSize$default(this, 0, false, 2, null))), companion.m146519c(0));
        getParamsSubject().subscribe(RxKt.endlessObserver(new Function1() { // from class: com.expedia.hotels.searchresults.y1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HotelResultsViewModel._init_$lambda$9(this.f53054d, (HotelSearchParams) obj);
            }
        }));
        InterfaceC83962c interfaceC83962cSubscribe = c78332bM246056c7.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelResultsViewModel.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) throws IllegalArgumentException {
                HotelResultsViewModel.this.getHotelTracking().trackFreeCancellationLinkClicked();
                HotelResultsViewModel hotelResultsViewModel = HotelResultsViewModel.this;
                HotelResultsViewModel.doSearch$default(HotelResultsViewModel.this, hotelResultsViewModel.newParamBuilderFromParams(hotelResultsViewModel.getCachedParams(), true).selection(new SelectedValueInput(Constants.HOTEL_FILTER_PAYMENT_TYPE_KEY, ShoppingSearchCriteria.VALUE_FREE_CANCELLATION)).build(), false, false, 6, null);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
        InterfaceC83962c interfaceC83962cSubscribe2 = c78332bM246056c8.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelResultsViewModel.3
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) throws IllegalArgumentException {
                HotelResultsViewModel hotelResultsViewModel = HotelResultsViewModel.this;
                HotelResultsViewModel.doSearch$default(HotelResultsViewModel.this, hotelResultsViewModel.newParamBuilderFromParams(hotelResultsViewModel.getCachedParams(), true).selection(new SelectedValueInput("rewards", "MEMBER_ONLY")).build(), false, false, 6, null);
                HotelResultsViewModel.this.getHotelTracking().trackMemberOnlyDealsClick();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, getCompositeDisposable());
        InterfaceC83962c interfaceC83962cSubscribe3 = getFireHotelsSearchSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelResultsViewModel.4
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<MultiItemSessionInfo, ? extends HotelSearchParams> pair) {
                HotelResultsViewModel hotelResultsViewModel = HotelResultsViewModel.this;
                String sessionId = pair.m122970e().getSessionId();
                hotelResultsViewModel.setSessionIdChanged(!Intrinsics.m123810e(sessionId, HotelResultsViewModel.this.getSessionState().getValue() != null ? r2.getSessionId() : null));
                HotelResultsViewModel.this._sessionState.setValue(pair.m122970e());
                hotelSearchManager.reset();
                HotelResultsViewModel.this.getParamsSubject().onNext(pair.m122971f());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, getCompositeDisposable());
        c78332bM246056c2.subscribe(RxKt.endlessObserver(new Function1() { // from class: com.expedia.hotels.searchresults.z1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HotelResultsViewModel._init_$lambda$11(this.f53064d, (SuggestionV4) obj);
            }
        }));
        c78332bM246056c.subscribe(RxKt.endlessObserver(new Function1() { // from class: com.expedia.hotels.searchresults.a2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HotelResultsViewModel._init_$lambda$12(this.f52733d, (HotelStayDates) obj);
            }
        }));
        InterfaceC83962c interfaceC83962cSubscribe4 = userLoginStateChangeListener.getUserLoginStateChanged().distinct().filter(new InterfaceC88527q() { // from class: com.expedia.hotels.searchresults.HotelResultsViewModel.7
            @Override // zs3.InterfaceC88527q
            public final boolean test(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.booleanValue();
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelResultsViewModel.8
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean it) throws IllegalArgumentException {
                Intrinsics.checkNotNullParameter(it, "it");
                HotelSearchParams cachedParams = HotelResultsViewModel.this.getCachedParams();
                if (cachedParams != null) {
                    HotelResultsViewModel hotelResultsViewModel = HotelResultsViewModel.this;
                    if (!TnLEvaluator.DefaultImpls.isVariant$default(hotelResultsViewModel.tnLEvaluator, TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null)) {
                        HotelResultsViewModel.doSearch$default(hotelResultsViewModel, cachedParams, false, false, 6, null);
                        hotelResultsViewModel.getUserLoginStateChanged().onNext(cachedParams);
                        return;
                    }
                    hotelResultsViewModel.trackSwPToggleOnHSR();
                    HotelSearchParams.Builder builderNewParamBuilderFromParams = hotelResultsViewModel.newParamBuilderFromParams(cachedParams, true);
                    builderNewParamBuilderFromParams.shopWithPoints(true ^ TnLEvaluator.DefaultImpls.isVariantOne$default(hotelResultsViewModel.tnLEvaluator, TnLMVTValue.ONE_KEY_LOYALTY_LODGING_DEFAULT_TOGGLE_OFF, false, 2, null));
                    HotelSearchParams hotelSearchParamsBuild = builderNewParamBuilderFromParams.build();
                    hotelSearchParamsBuild.setStartIndex(0);
                    HotelResultsViewModel.doSearch$default(hotelResultsViewModel, hotelSearchParamsBuild, false, false, 6, null);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe4, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe4, getCompositeDisposable());
        setupSearchSubscriptions();
        InterfaceC83962c interfaceC83962cSubscribe5 = getHotelResultsObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelResultsViewModel.9
            @Override // zs3.InterfaceC88517g
            public final void accept(HotelSearchResponse hotelSearchResponse) {
                String regionName;
                SearchFormLogHelper searchFormLogHelper2 = HotelResultsViewModel.this.getSearchFormLogHelper();
                Intrinsics.m123812g(hotelSearchResponse);
                searchFormLogHelper2.logSearchResponse("hotelResultsObservable", hotelSearchResponse);
                searchTrackingHelper.markSearchResultsProcessed(hotelSearchResponse);
                String regionName2 = hotelSearchResponse.getRegionName();
                if (regionName2 == null || StringsKt.m130339n0(regionName2) || (regionName = hotelSearchResponse.getRegionName()) == null) {
                    return;
                }
                HotelResultsViewModel.this.updateToolbarInformation(regionName);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe5, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe5, getCompositeDisposable());
        this.toggleSWP = new Function0() { // from class: com.expedia.hotels.searchresults.c2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HotelResultsViewModel.toggleSWP$lambda$32(this.f52745d);
            }
        };
        this.getCancelFun = new Function0() { // from class: com.expedia.hotels.searchresults.d2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HotelResultsViewModel.getCancelFun$lambda$34(this.f52751d);
            }
        };
        this.getRetryFun = new Function0() { // from class: com.expedia.hotels.searchresults.e2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HotelResultsViewModel.getRetryFun$lambda$35(this.f52757d);
            }
        };
    }
}
