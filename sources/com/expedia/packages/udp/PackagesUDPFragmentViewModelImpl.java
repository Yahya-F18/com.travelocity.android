package com.expedia.packages.udp;

import android.view.View;
import androidx.compose.material.C2749h3;
import androidx.compose.material.EnumC2739f3;
import androidx.compose.material.InterfaceC2728d3;
import androidx.view.AbstractC4088e0;
import androidx.view.C4089e1;
import androidx.view.C4103j0;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import bq1.FooterLoaderData;
import c52.FlightDetailsSheetData;
import ci1.CallBackMessage;
import ci1.OfferTripAction;
import com.expedia.analytics.tracking.stepIndicator.StepIndicatorTracking;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.androidcommon.calendar.CalendarRules;
import com.expedia.bookings.androidcommon.commerce.action.ResultsTemplateActions;
import com.expedia.bookings.androidcommon.commerce.action.analytics.Analytics;
import com.expedia.bookings.androidcommon.commerce.uimodels.cells.stepindicator.ResultTemplateStepIndicatorItemData;
import com.expedia.bookings.androidcommon.extensions.CollectionsExtKt;
import com.expedia.bookings.androidcommon.repository.Result;
import com.expedia.bookings.androidcommon.socialshare.NewGrowthViewModel;
import com.expedia.bookings.androidcommon.sponsoredcontent.MesoEventCollectorDataSource;
import com.expedia.bookings.androidcommon.stepIndicator.StepIndicatorResponseAdapter;
import com.expedia.bookings.androidcommon.trips.TripsViewDataHandler;
import com.expedia.bookings.androidcommon.utils.AccessibilityState;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.packages.MultiItemSessionData;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.bookings.data.packages.PackagesErrorAction;
import com.expedia.bookings.data.packages.PackagesErrorData;
import com.expedia.bookings.data.pricepresentation.PackagePricePresentationFactory;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.extensions.HotelGraphQLOfferExtensionsKt;
import com.expedia.bookings.extensions.LocalDateGraphQLExtensionKt;
import com.expedia.bookings.extensions.ObserverExtensionsKt;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.packages.deeplink.PackageExtras;
import com.expedia.bookings.platformfeatures.Money;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.services.NotificationSpinnerService;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.stepIndicator.StepIndicatorRepository;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatUtils;
import com.expedia.cars.search.suggestion.CarSuggestionAdapterViewModel;
import com.expedia.cars.utils.Navigation;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.flights.fdo.domain.SelectedFareData;
import com.expedia.flights.fdo.domain.TravelerDetailInput;
import com.expedia.flights.network.ancillary.domain.FlightsAncillaryBaggageUseCase;
import com.expedia.flights.network.ancillary.domain.FlightsAncillarySeatMapUseCase;
import com.expedia.flights.network.extensions.FlightsRateDetailsGraphqlExtensions;
import com.expedia.flights.rateDetails.JourneyDetails;
import com.expedia.flights.rateDetails.ancillary.FlightsAncillaryDataHandler;
import com.expedia.flights.results.sponsoredContent.tracking.InterstitialAdTracking;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.ToolbarData;
import com.expedia.flights.shared.accessibility.AccessibilityProvider;
import com.expedia.flights.shared.customerNotifications.CustomerNotificationsData;
import com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.expedia.hotels.utils.UriParameterExtractor;
import com.expedia.legacy.utils.PackageUtil;
import com.expedia.packages.C16389R;
import com.expedia.packages.checkout.tracking.PackagesPrepareCheckoutTracking;
import com.expedia.packages.common.BaseViewModel;
import com.expedia.packages.common.displayController.PackagesToastDisplayController;
import com.expedia.packages.data.ClickAnalytics;
import com.expedia.packages.data.PackagesConstants;
import com.expedia.packages.data.PackagesUdpHotelDetailsHeader;
import com.expedia.packages.data.PrepareCheckoutData;
import com.expedia.packages.data.PricePresentationDialogData;
import com.expedia.packages.network.analytics.MergeMultiItemAnalyticsRepo;
import com.expedia.packages.network.details.PackagesDetailRepository;
import com.expedia.packages.network.extensions.PackagesGraphQLExtensions;
import com.expedia.packages.network.extensions.PackagesUdpExtensions;
import com.expedia.packages.network.save.TripSaveItemRepository;
import com.expedia.packages.psr.common.interceptors.PackagesUISPrimeMergeTraceIdInterceptor;
import com.expedia.packages.psr.common.tracking.telemetry.PSRTelemetryLogger;
import com.expedia.packages.psr.common.tracking.telemetry.PackagesTravelerMismatchError;
import com.expedia.packages.psr.detailsPage.compose.lodging.LodgingChangeRoomInput;
import com.expedia.packages.psr.network.addProduct.PackagesAddProductRepository;
import com.expedia.packages.psr.network.removeProduct.PackagesRemoveProductRepository;
import com.expedia.packages.psr.network.selectFare.PSRMishopUIUpdateProductRepository;
import com.expedia.packages.shared.PackagesNavigationSource;
import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.packages.shared.PkgScreen;
import com.expedia.packages.shared.data.ActivityProduct;
import com.expedia.packages.shared.data.CheckoutButtonPrimers;
import com.expedia.packages.shared.data.CheckoutOption;
import com.expedia.packages.shared.data.CheckoutPrimerProducts;
import com.expedia.packages.shared.data.Date;
import com.expedia.packages.shared.data.FlightNaturalKey;
import com.expedia.packages.shared.data.FlightProduct;
import com.expedia.packages.shared.data.GTProduct;
import com.expedia.packages.shared.data.PrimersError;
import com.expedia.packages.shared.data.PropertyNaturalKey;
import com.expedia.packages.shared.data.PropertyProduct;
import com.expedia.packages.shared.data.PropertyRoom;
import com.expedia.packages.shared.data.Room;
import com.expedia.packages.shared.data.SelectedProducts;
import com.expedia.packages.shared.data.ShoppingPathPrimers;
import com.expedia.packages.shared.data.Traveler;
import com.expedia.packages.shared.data.TravelerDetail;
import com.expedia.packages.shared.data.TripSaveItemPrimer;
import com.expedia.packages.statemanagers.PackagesErrorDetails;
import com.expedia.packages.udp.OneKeyLoyaltyCardState;
import com.expedia.packages.udp.data.ActivitiesCarousalInput;
import com.expedia.packages.udp.data.BottomPriceSummaryData;
import com.expedia.packages.udp.data.FlightCardInput;
import com.expedia.packages.udp.data.GTAction;
import com.expedia.packages.udp.data.GTCarouselInput;
import com.expedia.packages.udp.data.GTMessagingCardInput;
import com.expedia.packages.udp.data.LodgingCardInput;
import com.expedia.packages.udp.helpers.PackageUDPHelper;
import com.expedia.packages.udp.interaction.PackageInteraction;
import com.expedia.packages.udp.performance.PackagesUDPComponentId;
import com.expedia.packages.udp.performance.PackagesUDPKeyComponents;
import com.expedia.packages.udp.sponsoredcontent.PackagesUDPSponsoredContentMapper;
import com.expedia.packages.udp.tracking.PackagesUDPTracking;
import com.expedia.packages.udp.tracking.PackagesUDPTrackingV2;
import com.expedia.packages.udp.tracking.PackagesUdpPageLoadTracking;
import com.expedia.packages.utils.PackageSearchParamsUtilsKt;
import com.expedia.performance.tracker.model.ScreenId;
import com.expedia.search.utils.ActivitySearchFormUtilsKt;
import com.expedia.search.utils.PackagesSearchUtilsKt;
import com.expedia.util.Optional;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import cr.BaggageAncillaryDetailsLoadedQuery;
import du3.C23268a;
import e30.AndroidMultiItemStepIndicatorQuery;
import e52.AbstractC24049c;
import eg.PackageDetailsQuery;
import eg.PackagesPriceDetailsQuery;
import gg.MishopUIPriceDetailViewFragment;
import gg.PackagesFlightsInformationResponse;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import jh1.EnumC36643j;
import js2.AbstractC37958f;
import kb2.TripsViewData;
import ke.ClientSideAnalytics;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.collections.C41077t;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import ma.C46469e;
import md0.ActivityDateRangeInput;
import md0.ActivityDestinationInput;
import md0.ActivityNaturalKeyInput;
import md0.ActivityOfferNaturalKeyInput;
import md0.ActivityUpdateInput;
import md0.ActivityXsellTravelerInfoInput;
import md0.CarNaturalKeyInput;
import md0.DateInput;
import md0.DateRangeInput;
import md0.EnumC51946zk;
import md0.FlightNaturalKeyInput;
import md0.FlightsAncillaryCriteriaInput;
import md0.FlightsDetailComponentsCriteriaInput;
import md0.FlightsSearchContextInput;
import md0.FlightsTravelerDetailsInput;
import md0.GroundTransfersNaturalKeyInput;
import md0.MultiItemContextInput;
import md0.MultiItemSearchContextInput;
import md0.NotificationOptionalContextInput;
import md0.NotificationOptionalContextJourneyCriteriaInput;
import md0.NotificationOptionalContextJourneyCriteriaLocationInput;
import md0.PackageUIMessagingCardInputsInput;
import md0.PropertySearchCriteriaInput;
import md0.ShoppingContextInput;
import md0.SponsoredContentContextInput;
import md0.af2;
import md0.ak2;
import md0.ax1;
import md0.d01;
import md0.j31;
import md0.p01;
import md0.ud1;
import md0.xx1;
import md0.zl2;
import md3.AbstractC52073a;
import oj2.PackagesError;
import oj2.PackagesErrorButton;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import p307i2.C33519j;
import p415lq.FlightsAction;
import p415lq.FlightsDialogFragment;
import p415lq.FlightsJourneySearchCriteria;
import p415lq.FlightsPlacard;
import p415lq.FlightsSelectionActionFragment;
import p43.EnumC59477f;
import p43.InterfaceViewOnClickListenerC59475d;
import p43.StepIndicatorData;
import p497oy.LodgingCard;
import p655uw.OneKeyStandardMessagingCard;
import p699wb.PackageDetailsOneKeyBannerQuery;
import p755xw.FlightNaturalKey;
import p755xw.MishopUIButton;
import p755xw.MishopUIDialogTrigger;
import p755xw.MishopUIEmptyStateErrorElement;
import p755xw.MishopUIExternalLinkButton;
import p755xw.MishopUIInstallmentPlan;
import p755xw.MishopUINonFullscreenDialog;
import p755xw.MishopUIText;
import p755xw.PropertyNaturalKey;
import p786yr.AndroidSeatMapDetailsLoadedQuery;
import p809zf.InlineNotificationQuery;
import p813zj.Money;
import q22.PreLoadAncillaryCardSection;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;
import s72.C68042r;
import sy.RatePlan;
import t50.TripsUIToast;
import tj0.ComponentReadyForInteraction;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;
import tj0.ViewUnload;
import tj0.ViewUsable;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import vt3.C78331a;
import vt3.C78332b;
import ws3.C80845m;
import x40.TripSaveItemQuery;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zh2.AbstractC87370i;
import zs3.InterfaceC88511a;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;
import zs3.InterfaceC88527q;

/* compiled from: PackagesUDPFragmentViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000¸\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bB\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B·\u0004\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u000e\b\u0001\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019\u0012\u000e\b\u0001\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0019\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u000e\b\u0001\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 \u0012\u000e\b\u0001\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u0019\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010(\u001a\u00020'\u0012\u0014\b\u0001\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)0\u0019\u0012\u000e\b\u0001\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u0019\u0012\u001a\b\u0001\u00100\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/0.0\u0019\u0012\u0016\b\u0001\u00102\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010,010\u0019\u0012\u000e\b\u0001\u00104\u001a\b\u0012\u0004\u0012\u0002030\u0019\u0012\b\b\u0001\u00106\u001a\u000205\u0012\u0006\u00108\u001a\u000207\u0012\u0006\u0010:\u001a\u000209\u0012\u0006\u0010<\u001a\u00020;\u0012\u0006\u0010>\u001a\u00020=\u0012$\b\u0001\u0010C\u001a\u001e\u0012\u0004\u0012\u00020@\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020/\u0012\u0006\u0012\u0004\u0018\u00010B\u0018\u00010A0?\u0012\u0006\u0010E\u001a\u00020D\u0012\u0006\u0010G\u001a\u00020F\u0012\u0006\u0010I\u001a\u00020H\u0012\u0006\u0010K\u001a\u00020J\u0012\u0006\u0010M\u001a\u00020L\u0012\u0006\u0010O\u001a\u00020N\u0012\u0006\u0010Q\u001a\u00020P\u0012\u0006\u0010S\u001a\u00020R\u0012\u0006\u0010U\u001a\u00020T\u0012\u0006\u0010W\u001a\u00020V\u0012\b\b\u0001\u0010Y\u001a\u00020X\u0012\b\b\u0001\u0010Z\u001a\u00020X\u0012\u0006\u0010\\\u001a\u00020[\u0012\u0006\u0010^\u001a\u00020]\u0012\u0006\u0010`\u001a\u00020_\u0012\u0006\u0010b\u001a\u00020a\u0012\u0006\u0010d\u001a\u00020c\u0012\u0006\u0010f\u001a\u00020e\u0012\u0006\u0010h\u001a\u00020g\u0012\u0006\u0010j\u001a\u00020i\u0012\u0006\u0010l\u001a\u00020k\u0012\u0006\u0010n\u001a\u00020m\u0012\u0006\u0010p\u001a\u00020o\u0012\u0006\u0010r\u001a\u00020q¢\u0006\u0004\bs\u0010tJ\u0017\u0010x\u001a\u00020w2\u0006\u0010v\u001a\u00020uH\u0002¢\u0006\u0004\bx\u0010yJ+\u0010}\u001a\u0002032\f\u0010{\u001a\b\u0012\u0004\u0012\u00020z012\f\u0010|\u001a\b\u0012\u0004\u0012\u00020z01H\u0002¢\u0006\u0004\b}\u0010~J.\u0010\u0081\u0001\u001a\u0002032\f\u0010{\u001a\b\u0012\u0004\u0012\u00020z012\r\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u007f01H\u0002¢\u0006\u0005\b\u0081\u0001\u0010~J/\u0010\u0084\u0001\u001a\u0002032\r\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\u007f012\r\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020\u007f01H\u0002¢\u0006\u0005\b\u0084\u0001\u0010~J\u001a\u0010\u0086\u0001\u001a\u00020w2\u0007\u0010\u0085\u0001\u001a\u00020uH\u0002¢\u0006\u0005\b\u0086\u0001\u0010yJ\u001a\u0010\u0087\u0001\u001a\u00020w2\u0007\u0010\u0085\u0001\u001a\u00020uH\u0002¢\u0006\u0005\b\u0087\u0001\u0010yJ\u0012\u0010\u0088\u0001\u001a\u00020wH\u0002¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J-\u0010\u008b\u0001\u001a\u00020w2\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010/2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J&\u0010\u0091\u0001\u001a\u00020/2\b\u0010\u008e\u0001\u001a\u00030\u008d\u00012\b\u0010\u0090\u0001\u001a\u00030\u008f\u0001H\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u001a\u0010\u0093\u0001\u001a\u00020w2\u0007\u0010\u0085\u0001\u001a\u00020uH\u0002¢\u0006\u0005\b\u0093\u0001\u0010yJ\u001a\u0010\u0094\u0001\u001a\u00020w2\u0007\u0010\u0085\u0001\u001a\u00020uH\u0002¢\u0006\u0005\b\u0094\u0001\u0010yJ\u001a\u0010\u0095\u0001\u001a\u00020w2\u0007\u0010\u0085\u0001\u001a\u00020uH\u0002¢\u0006\u0005\b\u0095\u0001\u0010yJ\u001a\u0010\u0096\u0001\u001a\u00020w2\u0007\u0010\u0085\u0001\u001a\u00020uH\u0002¢\u0006\u0005\b\u0096\u0001\u0010yJ\u001a\u0010\u0097\u0001\u001a\u00020w2\u0007\u0010\u0085\u0001\u001a\u00020uH\u0002¢\u0006\u0005\b\u0097\u0001\u0010yJ\u001a\u0010\u0098\u0001\u001a\u00020w2\u0007\u0010\u0085\u0001\u001a\u00020uH\u0002¢\u0006\u0005\b\u0098\u0001\u0010yJ\u001e\u0010\u009b\u0001\u001a\u00020w2\n\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0099\u0001H\u0002¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u001c\u0010\u009e\u0001\u001a\u00030\u009d\u00012\u0007\u0010\u0085\u0001\u001a\u00020uH\u0002¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u0013\u0010¡\u0001\u001a\u00030 \u0001H\u0002¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u001b\u0010¤\u0001\u001a\u00030£\u00012\u0006\u0010v\u001a\u00020uH\u0002¢\u0006\u0006\b¤\u0001\u0010¥\u0001J\u001b\u0010§\u0001\u001a\u00030¦\u00012\u0006\u0010v\u001a\u00020uH\u0002¢\u0006\u0006\b§\u0001\u0010¨\u0001J*\u0010\u00ad\u0001\u001a\u00020w2\u0016\u0010¬\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030«\u00010ª\u00010©\u0001H\u0002¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J'\u0010²\u0001\u001a\u00030±\u00012\b\u0010°\u0001\u001a\u00030¯\u00012\b\u0010\u009a\u0001\u001a\u00030\u0099\u0001H\u0002¢\u0006\u0006\b²\u0001\u0010³\u0001J&\u0010´\u0001\u001a\u00020w2\b\u0010°\u0001\u001a\u00030¯\u00012\b\u0010\u009a\u0001\u001a\u00030\u0099\u0001H\u0002¢\u0006\u0006\b´\u0001\u0010µ\u0001J&\u0010¸\u0001\u001a\u00020w2\b\u0010·\u0001\u001a\u00030¶\u00012\b\u0010\u009a\u0001\u001a\u00030\u0099\u0001H\u0002¢\u0006\u0006\b¸\u0001\u0010¹\u0001J&\u0010º\u0001\u001a\u00020w2\b\u0010·\u0001\u001a\u00030¶\u00012\b\u0010\u009a\u0001\u001a\u00030\u0099\u0001H\u0002¢\u0006\u0006\bº\u0001\u0010¹\u0001J&\u0010»\u0001\u001a\u00020w2\b\u0010·\u0001\u001a\u00030¶\u00012\b\u0010\u009a\u0001\u001a\u00030\u0099\u0001H\u0002¢\u0006\u0006\b»\u0001\u0010¹\u0001J\u0013\u0010½\u0001\u001a\u00030¼\u0001H\u0002¢\u0006\u0006\b½\u0001\u0010¾\u0001J\u0018\u0010¿\u0001\u001a\b\u0012\u0004\u0012\u00020/01H\u0002¢\u0006\u0006\b¿\u0001\u0010À\u0001J0\u0010Å\u0001\u001a\u00020w2\u0007\u0010Á\u0001\u001a\u00020/2\u0007\u0010Â\u0001\u001a\u00020/2\n\u0010Ä\u0001\u001a\u0005\u0018\u00010Ã\u0001H\u0002¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J\u001b\u0010È\u0001\u001a\u00020w2\u0007\u0010Ç\u0001\u001a\u00020\u001aH\u0002¢\u0006\u0006\bÈ\u0001\u0010É\u0001J\u0013\u0010Ë\u0001\u001a\u00030Ê\u0001H\u0002¢\u0006\u0006\bË\u0001\u0010Ì\u0001JX\u0010Ô\u0001\u001a\u00020w2\u0007\u0010Í\u0001\u001a\u00020/2\u000b\b\u0002\u0010Â\u0001\u001a\u0004\u0018\u00010/2\u0012\b\u0002\u0010Ï\u0001\u001a\u000b\u0012\u0005\u0012\u00030Î\u0001\u0018\u0001012\f\b\u0002\u0010Ñ\u0001\u001a\u0005\u0018\u00010Ð\u00012\f\b\u0002\u0010Ó\u0001\u001a\u0005\u0018\u00010Ò\u0001H\u0002¢\u0006\u0006\bÔ\u0001\u0010Õ\u0001J)\u0010Ú\u0001\u001a\u00030Ù\u00012\n\u0010×\u0001\u001a\u0005\u0018\u00010Ö\u00012\b\u0010Ø\u0001\u001a\u00030\u008f\u0001H\u0002¢\u0006\u0006\bÚ\u0001\u0010Û\u0001J\u0013\u0010Ý\u0001\u001a\u00030Ü\u0001H\u0002¢\u0006\u0006\bÝ\u0001\u0010Þ\u0001J\u001c\u0010à\u0001\u001a\u00030ß\u00012\u0007\u0010\u0085\u0001\u001a\u00020uH\u0002¢\u0006\u0006\bà\u0001\u0010á\u0001J\u001c\u0010ä\u0001\u001a\u00020w2\b\u0010ã\u0001\u001a\u00030â\u0001H\u0002¢\u0006\u0006\bä\u0001\u0010å\u0001J\u001c\u0010è\u0001\u001a\u00030ç\u00012\u0007\u0010æ\u0001\u001a\u00020/H\u0002¢\u0006\u0006\bè\u0001\u0010é\u0001J\u001c\u0010ì\u0001\u001a\u00020w2\b\u0010ë\u0001\u001a\u00030ê\u0001H\u0002¢\u0006\u0006\bì\u0001\u0010í\u0001J\u001a\u0010î\u0001\u001a\u00020w2\u0007\u0010\u0085\u0001\u001a\u00020uH\u0002¢\u0006\u0005\bî\u0001\u0010yJ\u001a\u0010ï\u0001\u001a\u00020w2\u0007\u0010\u0085\u0001\u001a\u00020uH\u0002¢\u0006\u0005\bï\u0001\u0010yJ \u0010ò\u0001\u001a\u00020w2\f\b\u0002\u0010ñ\u0001\u001a\u0005\u0018\u00010ð\u0001H\u0002¢\u0006\u0006\bò\u0001\u0010ó\u0001J\u0012\u0010ô\u0001\u001a\u00020wH\u0002¢\u0006\u0006\bô\u0001\u0010\u0089\u0001J\u0012\u0010õ\u0001\u001a\u00020wH\u0002¢\u0006\u0006\bõ\u0001\u0010\u0089\u0001J\u0012\u0010ö\u0001\u001a\u00020wH\u0002¢\u0006\u0006\bö\u0001\u0010\u0089\u0001J\u0012\u0010÷\u0001\u001a\u00020wH\u0002¢\u0006\u0006\b÷\u0001\u0010\u0089\u0001J\u0017\u0010ù\u0001\u001a\u00030ø\u0001*\u00020/H\u0002¢\u0006\u0006\bù\u0001\u0010ú\u0001J\u0017\u0010ü\u0001\u001a\u00030û\u0001*\u00020/H\u0002¢\u0006\u0006\bü\u0001\u0010ý\u0001J#\u0010þ\u0001\u001a\t\u0012\u0005\u0012\u00030û\u000101*\b\u0012\u0004\u0012\u00020/01H\u0002¢\u0006\u0006\bþ\u0001\u0010ÿ\u0001J&\u0010\u0084\u0002\u001a\u00030\u0083\u00022\b\u0010\u0081\u0002\u001a\u00030\u0080\u00022\u0007\u0010\u0082\u0002\u001a\u00020XH\u0002¢\u0006\u0006\b\u0084\u0002\u0010\u0085\u0002J&\u0010\u0088\u0002\u001a\u00020w2\u0012\b\u0002\u0010\u0087\u0002\u001a\u000b\u0012\u0005\u0012\u00030\u0086\u0002\u0018\u000101H\u0002¢\u0006\u0006\b\u0088\u0002\u0010\u0089\u0002Je\u0010\u008e\u0002\u001a\u00020w2\u0007\u0010Á\u0001\u001a\u00020/2\f\b\u0002\u0010Ó\u0001\u001a\u0005\u0018\u00010Ò\u00012\u0012\b\u0002\u0010\u008b\u0002\u001a\u000b\u0012\u0005\u0012\u00030\u008a\u0002\u0018\u0001012\u0012\b\u0002\u0010\u008c\u0002\u001a\u000b\u0012\u0005\u0012\u00030û\u0001\u0018\u0001012\u0012\b\u0002\u0010\u008d\u0002\u001a\u000b\u0012\u0005\u0012\u00030ç\u0001\u0018\u000101H\u0002¢\u0006\u0006\b\u008e\u0002\u0010\u008f\u0002Je\u0010\u0090\u0002\u001a\u00020w2\u0007\u0010Á\u0001\u001a\u00020/2\f\b\u0002\u0010Ó\u0001\u001a\u0005\u0018\u00010Ò\u00012\u0012\b\u0002\u0010\u008b\u0002\u001a\u000b\u0012\u0005\u0012\u00030\u008a\u0002\u0018\u0001012\u0012\b\u0002\u0010\u008c\u0002\u001a\u000b\u0012\u0005\u0012\u00030û\u0001\u0018\u0001012\u0012\b\u0002\u0010\u008d\u0002\u001a\u000b\u0012\u0005\u0012\u00030ç\u0001\u0018\u000101H\u0002¢\u0006\u0006\b\u0090\u0002\u0010\u008f\u0002J&\u0010\u0095\u0002\u001a\u00020w2\b\u0010\u0092\u0002\u001a\u00030\u0091\u00022\b\u0010\u0094\u0002\u001a\u00030\u0093\u0002H\u0016¢\u0006\u0006\b\u0095\u0002\u0010\u0096\u0002J\u0013\u0010\u0098\u0002\u001a\u00030\u0097\u0002H\u0016¢\u0006\u0006\b\u0098\u0002\u0010\u0099\u0002J\u0012\u0010\u009a\u0002\u001a\u00020wH\u0014¢\u0006\u0006\b\u009a\u0002\u0010\u0089\u0001J\u0012\u0010\u009b\u0002\u001a\u00020wH\u0016¢\u0006\u0006\b\u009b\u0002\u0010\u0089\u0001J\u0012\u0010\u009c\u0002\u001a\u000203H\u0016¢\u0006\u0006\b\u009c\u0002\u0010\u009d\u0002J\u0012\u0010\u009e\u0002\u001a\u00020\u000bH\u0016¢\u0006\u0006\b\u009e\u0002\u0010\u009f\u0002J\u001a\u0010¢\u0002\u001a\n\u0012\u0005\u0012\u00030¡\u00020 \u0002H\u0016¢\u0006\u0006\b¢\u0002\u0010£\u0002J(\u0010¤\u0002\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010/\u0012\f\u0012\n\u0012\u0004\u0012\u00020/\u0018\u0001010.H\u0016¢\u0006\u0006\b¤\u0002\u0010¥\u0002J\u0012\u0010¦\u0002\u001a\u00020wH\u0016¢\u0006\u0006\b¦\u0002\u0010\u0089\u0001J\u001c\u0010©\u0002\u001a\u00020w2\b\u0010¨\u0002\u001a\u00030§\u0002H\u0016¢\u0006\u0006\b©\u0002\u0010ª\u0002J\u0012\u0010«\u0002\u001a\u000203H\u0016¢\u0006\u0006\b«\u0002\u0010\u009d\u0002J\u0012\u0010¬\u0002\u001a\u000203H\u0016¢\u0006\u0006\b¬\u0002\u0010\u009d\u0002J\u001a\u0010\u00ad\u0002\u001a\n\u0012\u0005\u0012\u00030\u009d\u00010 \u0002H\u0016¢\u0006\u0006\b\u00ad\u0002\u0010£\u0002J\u001a\u0010®\u0002\u001a\n\u0012\u0005\u0012\u00030£\u00010 \u0002H\u0016¢\u0006\u0006\b®\u0002\u0010£\u0002J\u001a\u0010¯\u0002\u001a\n\u0012\u0005\u0012\u00030 \u00010 \u0002H\u0016¢\u0006\u0006\b¯\u0002\u0010£\u0002J\u001a\u0010°\u0002\u001a\n\u0012\u0005\u0012\u00030¦\u00010 \u0002H\u0016¢\u0006\u0006\b°\u0002\u0010£\u0002J\u0019\u0010±\u0002\u001a\t\u0012\u0004\u0012\u0002030 \u0002H\u0016¢\u0006\u0006\b±\u0002\u0010£\u0002J\u0012\u0010²\u0002\u001a\u00020wH\u0016¢\u0006\u0006\b²\u0002\u0010\u0089\u0001J\u001c\u0010µ\u0002\u001a\u00020w2\b\u0010´\u0002\u001a\u00030³\u0002H\u0016¢\u0006\u0006\bµ\u0002\u0010¶\u0002J%\u0010º\u0002\u001a\u00020w2\b\u0010¸\u0002\u001a\u00030·\u00022\u0007\u0010¹\u0002\u001a\u00020/H\u0016¢\u0006\u0006\bº\u0002\u0010»\u0002J\u001c\u0010¼\u0002\u001a\u00020w2\b\u0010´\u0002\u001a\u00030³\u0002H\u0016¢\u0006\u0006\b¼\u0002\u0010¶\u0002J\u001c\u0010¿\u0002\u001a\u00020w2\b\u0010¾\u0002\u001a\u00030½\u0002H\u0016¢\u0006\u0006\b¿\u0002\u0010À\u0002J%\u0010Â\u0002\u001a\u00020w2\b\u0010¾\u0002\u001a\u00030½\u00022\u0007\u0010Á\u0002\u001a\u000203H\u0016¢\u0006\u0006\bÂ\u0002\u0010Ã\u0002J4\u0010Ê\u0002\u001a\u00020w2\n\u0010Å\u0002\u001a\u0005\u0018\u00010Ä\u00022\n\u0010Ç\u0002\u001a\u0005\u0018\u00010Æ\u00022\b\u0010É\u0002\u001a\u00030È\u0002H\u0016¢\u0006\u0006\bÊ\u0002\u0010Ë\u0002J3\u0010Ï\u0002\u001a\u00020w2\b\u0010Í\u0002\u001a\u00030Ì\u00022\n\u0010Î\u0002\u001a\u0005\u0018\u00010Î\u00012\t\u0010Í\u0001\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0006\bÏ\u0002\u0010Ð\u0002J!\u0010Ñ\u0002\u001a\t\u0012\u0005\u0012\u00030Ù\u0001012\b\u0010\u008e\u0001\u001a\u00030\u008d\u0001¢\u0006\u0006\bÑ\u0002\u0010Ò\u0002J$\u0010Õ\u0002\u001a\u00020w2\u0007\u0010Ó\u0002\u001a\u00020/2\u0007\u0010Ô\u0002\u001a\u00020/H\u0016¢\u0006\u0006\bÕ\u0002\u0010Ö\u0002J\u001c\u0010Ù\u0002\u001a\u00020w2\b\u0010Ø\u0002\u001a\u00030×\u0002H\u0016¢\u0006\u0006\bÙ\u0002\u0010Ú\u0002J.\u0010Þ\u0002\u001a\u00020w2\n\u0010Ø\u0002\u001a\u0005\u0018\u00010Û\u00022\u000e\u0010Ý\u0002\u001a\t\u0012\u0004\u0012\u00020w0Ü\u0002H\u0016¢\u0006\u0006\bÞ\u0002\u0010ß\u0002J4\u0010ä\u0002\u001a\u00020w2\t\u0010à\u0002\u001a\u0004\u0018\u00010/2\t\u0010á\u0002\u001a\u0004\u0018\u00010/2\n\u0010ã\u0002\u001a\u0005\u0018\u00010â\u0002H\u0016¢\u0006\u0006\bä\u0002\u0010å\u0002J&\u0010è\u0002\u001a\u00020w2\b\u0010ç\u0002\u001a\u00030æ\u00022\b\u0010ã\u0002\u001a\u00030â\u0002H\u0016¢\u0006\u0006\bè\u0002\u0010é\u0002J&\u0010í\u0002\u001a\u00020w2\b\u0010ë\u0002\u001a\u00030ê\u00022\b\u0010ì\u0002\u001a\u00030â\u0002H\u0016¢\u0006\u0006\bí\u0002\u0010î\u0002J\u001f\u0010ð\u0002\u001a\u0005\u0018\u00010ï\u00022\b\u0010ã\u0002\u001a\u00030\u0080\u0002H\u0016¢\u0006\u0006\bð\u0002\u0010ñ\u0002J\u001f\u0010ò\u0002\u001a\u0005\u0018\u00010æ\u00022\b\u0010ì\u0002\u001a\u00030â\u0002H\u0016¢\u0006\u0006\bò\u0002\u0010ó\u0002J\u001a\u0010ö\u0002\u001a\n\u0012\u0005\u0012\u00030õ\u00020ô\u0002H\u0016¢\u0006\u0006\bö\u0002\u0010÷\u0002J\u001a\u0010ø\u0002\u001a\n\u0012\u0005\u0012\u00030õ\u00020ô\u0002H\u0016¢\u0006\u0006\bø\u0002\u0010÷\u0002J(\u0010ý\u0002\u001a\u00020w2\n\u0010ú\u0002\u001a\u0005\u0018\u00010ù\u00022\b\u0010ü\u0002\u001a\u00030û\u0002H\u0016¢\u0006\u0006\bý\u0002\u0010þ\u0002J\u001d\u0010\u0082\u0003\u001a\u00030\u0081\u00032\b\u0010\u0080\u0003\u001a\u00030ÿ\u0002H\u0016¢\u0006\u0006\b\u0082\u0003\u0010\u0083\u0003J\u0012\u0010\u0084\u0003\u001a\u00020wH\u0016¢\u0006\u0006\b\u0084\u0003\u0010\u0089\u0001J\u001d\u0010\u0087\u0003\u001a\u00030\u0086\u00032\b\u0010\u0085\u0003\u001a\u00030\u008d\u0001H\u0016¢\u0006\u0006\b\u0087\u0003\u0010\u0088\u0003J\u001c\u0010\u008b\u0003\u001a\u00020w2\b\u0010\u008a\u0003\u001a\u00030\u0089\u0003H\u0016¢\u0006\u0006\b\u008b\u0003\u0010\u008c\u0003J\u001d\u0010\u008e\u0003\u001a\u00020w2\t\u0010\u008d\u0003\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0006\b\u008e\u0003\u0010\u008f\u0003J\u001c\u0010\u0092\u0003\u001a\u00020w2\b\u0010\u0091\u0003\u001a\u00030\u0090\u0003H\u0016¢\u0006\u0006\b\u0092\u0003\u0010\u0093\u0003J4\u0010\u0096\u0003\u001a\u00020w2\t\u0010\u0094\u0003\u001a\u0004\u0018\u00010/2\t\u0010\u0095\u0003\u001a\u0004\u0018\u00010/2\n\u0010\u0081\u0002\u001a\u0005\u0018\u00010â\u0002H\u0016¢\u0006\u0006\b\u0096\u0003\u0010å\u0002J\u0013\u0010\u0098\u0003\u001a\u00030\u0097\u0003H\u0016¢\u0006\u0006\b\u0098\u0003\u0010\u0099\u0003J(\u0010\u009d\u0003\u001a\u00020w2\u0007\u0010\u009a\u0003\u001a\u00020/2\n\b\u0002\u0010\u009c\u0003\u001a\u00030\u009b\u0003H\u0087@¢\u0006\u0006\b\u009d\u0003\u0010\u009e\u0003J\u0012\u0010\u009f\u0003\u001a\u000203H\u0016¢\u0006\u0006\b\u009f\u0003\u0010\u009d\u0002J\u0012\u0010 \u0003\u001a\u000203H\u0016¢\u0006\u0006\b \u0003\u0010\u009d\u0002R\u0015\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0004\u0010¡\u0003R\u0015\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0006\u0010¢\u0003R\u0015\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\b\u0010£\u0003R\u0015\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\n\u0010¤\u0003R\u0015\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\f\u0010¥\u0003R\u0015\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000e\u0010¦\u0003R\u0015\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0010\u0010§\u0003R\u0015\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0012\u0010¨\u0003R\u0015\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0014\u0010©\u0003R\u001b\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001b\u0010ª\u0003R \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00198\u0006¢\u0006\u000f\n\u0005\b\u001d\u0010ª\u0003\u001a\u0006\b«\u0003\u0010¬\u0003R\u0015\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001f\u0010\u00ad\u0003R\u001b\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\"\u0010®\u0003R \u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u00198\u0006¢\u0006\u000f\n\u0005\b$\u0010ª\u0003\u001a\u0006\b¯\u0003\u0010¬\u0003R\u0015\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b&\u0010°\u0003R\u0015\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b(\u0010±\u0003R)\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)0\u00198\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b+\u0010ª\u0003\u001a\u0006\b²\u0003\u0010¬\u0003R \u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u00198\u0006¢\u0006\u000f\n\u0005\b-\u0010ª\u0003\u001a\u0006\b³\u0003\u0010¬\u0003R,\u00100\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/0.0\u00198\u0006¢\u0006\u000f\n\u0005\b0\u0010ª\u0003\u001a\u0006\b´\u0003\u0010¬\u0003R(\u00102\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010,010\u00198\u0006¢\u0006\u000f\n\u0005\b2\u0010ª\u0003\u001a\u0006\bµ\u0003\u0010¬\u0003R \u00104\u001a\b\u0012\u0004\u0012\u0002030\u00198\u0006¢\u0006\u000f\n\u0005\b4\u0010ª\u0003\u001a\u0006\b¶\u0003\u0010¬\u0003R\u001a\u00106\u001a\u0002058\u0006¢\u0006\u000f\n\u0005\b6\u0010·\u0003\u001a\u0006\b¸\u0003\u0010¹\u0003R\u0015\u0010:\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b:\u0010º\u0003R\u0015\u0010<\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b<\u0010»\u0003R\u0015\u0010>\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b>\u0010¼\u0003R1\u0010C\u001a\u001e\u0012\u0004\u0012\u00020@\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020/\u0012\u0006\u0012\u0004\u0018\u00010B\u0018\u00010A0?8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bC\u0010½\u0003R\u0015\u0010E\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bE\u0010¾\u0003R\u0015\u0010G\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bG\u0010¿\u0003R\u0015\u0010I\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bI\u0010À\u0003R\u0015\u0010K\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bK\u0010Á\u0003R\u0015\u0010M\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bM\u0010Â\u0003R\u001d\u0010O\u001a\u00020N8\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\bO\u0010Ã\u0003\u001a\u0006\bÄ\u0003\u0010Å\u0003R\u0015\u0010Q\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bQ\u0010Æ\u0003R\u001d\u0010S\u001a\u00020R8\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\bS\u0010Ç\u0003\u001a\u0006\bÈ\u0003\u0010É\u0003R\u001a\u0010U\u001a\u00020T8\u0006¢\u0006\u000f\n\u0005\bU\u0010Ê\u0003\u001a\u0006\bË\u0003\u0010Ì\u0003R\u0015\u0010W\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bW\u0010Í\u0003R\u001d\u0010Y\u001a\u00020X8\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bY\u0010Î\u0003\u001a\u0006\bÏ\u0003\u0010Ð\u0003R\u001d\u0010Z\u001a\u00020X8\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bZ\u0010Î\u0003\u001a\u0006\bÑ\u0003\u0010Ð\u0003R\u0015\u0010\\\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\\\u0010Ò\u0003R\u0015\u0010^\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b^\u0010Ó\u0003R\u0015\u0010`\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b`\u0010Ô\u0003R\u0015\u0010b\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bb\u0010Õ\u0003R\u0015\u0010d\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bd\u0010Ö\u0003R\u0015\u0010f\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bf\u0010×\u0003R\u0015\u0010h\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bh\u0010Ø\u0003R\u0015\u0010j\u001a\u00020i8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bj\u0010Ù\u0003R\u0015\u0010l\u001a\u00020k8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bl\u0010Ú\u0003R\u0015\u0010n\u001a\u00020m8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bn\u0010Û\u0003R\u0015\u0010p\u001a\u00020o8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bp\u0010Ü\u0003R\u0015\u0010r\u001a\u00020q8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\br\u0010Ý\u0003R-\u0010ß\u0003\u001a\u0010\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0093\u00020Þ\u00030 8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bß\u0003\u0010®\u0003\u001a\u0006\bà\u0003\u0010á\u0003R&\u0010ã\u0003\u001a\t\u0012\u0005\u0012\u00030â\u00030\u00198\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bã\u0003\u0010ª\u0003\u001a\u0006\bä\u0003\u0010¬\u0003R \u0010æ\u0003\u001a\u00030å\u00038\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bæ\u0003\u0010ç\u0003\u001a\u0006\bè\u0003\u0010é\u0003R%\u0010ê\u0003\u001a\b\u0012\u0004\u0012\u00020w0\u00198\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bê\u0003\u0010ª\u0003\u001a\u0006\bë\u0003\u0010¬\u0003R&\u0010ì\u0003\u001a\t\u0012\u0005\u0012\u00030ß\u00010\u00198\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bì\u0003\u0010ª\u0003\u001a\u0006\bí\u0003\u0010¬\u0003R,\u0010ï\u0003\u001a\u0005\u0018\u00010î\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bï\u0003\u0010ð\u0003\u001a\u0006\bñ\u0003\u0010ò\u0003\"\u0006\bó\u0003\u0010ô\u0003R2\u0010õ\u0003\u001a\u0015\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u000203\u0012\u0005\u0012\u00030§\u00020.0\u00198\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bõ\u0003\u0010ª\u0003\u001a\u0006\bö\u0003\u0010¬\u0003R \u0010ú\u0003\u001a\u0002038VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\b÷\u0003\u0010ø\u0003\u001a\u0006\bù\u0003\u0010\u009d\u0002R \u0010ý\u0003\u001a\u0002038VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\bû\u0003\u0010ø\u0003\u001a\u0006\bü\u0003\u0010\u009d\u0002R \u0010ÿ\u0003\u001a\u0002038VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\bþ\u0003\u0010ø\u0003\u001a\u0006\bÿ\u0003\u0010\u009d\u0002R \u0010\u0082\u0004\u001a\u0002038VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\b\u0080\u0004\u0010ø\u0003\u001a\u0006\b\u0081\u0004\u0010\u009d\u0002R \u0010\u0084\u0004\u001a\u0002038VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\b\u0083\u0004\u0010ø\u0003\u001a\u0006\b\u0084\u0004\u0010\u009d\u0002R \u0010\u0086\u0004\u001a\u0002038VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\b\u0085\u0004\u0010ø\u0003\u001a\u0006\b\u0086\u0004\u0010\u009d\u0002R#\u0010\u0088\u0004\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0083\u00020\u0087\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0004\u0010\u0089\u0004R#\u0010\u008a\u0004\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0083\u00020\u0087\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0004\u0010\u0089\u0004R#\u0010\u008c\u0004\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u008b\u00040\u0087\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0004\u0010\u0089\u0004R \u0010\u008d\u0004\u001a\t\u0012\u0004\u0012\u0002030\u0087\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0004\u0010\u0089\u0004R,\u0010\u008e\u0004\u001a\u0005\u0018\u00010î\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u008e\u0004\u0010ð\u0003\u001a\u0006\b\u008f\u0004\u0010ò\u0003\"\u0006\b\u0090\u0004\u0010ô\u0003R%\u0010\u0093\u0004\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020B0\u0092\u00040\u0091\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0004\u0010\u0094\u0004R/\u0010\u0095\u0004\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010/\u0012\f\u0012\n\u0012\u0004\u0012\u00020/\u0018\u0001010.8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0095\u0004\u0010\u0096\u0004R\u001f\u0010\u0097\u0004\u001a\n\u0012\u0005\u0012\u00030¡\u00020\u0091\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0004\u0010\u0094\u0004R$\u0010\u0098\u0004\u001a\n\u0012\u0005\u0012\u00030¡\u00020 \u00028\u0006¢\u0006\u0010\n\u0006\b\u0098\u0004\u0010\u0099\u0004\u001a\u0006\b\u009a\u0004\u0010£\u0002R\u001f\u0010\u009b\u0004\u001a\n\u0012\u0005\u0012\u00030\u009d\u00010\u0091\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0004\u0010\u0094\u0004R\u001f\u0010\u009c\u0004\u001a\n\u0012\u0005\u0012\u00030\u009d\u00010 \u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0004\u0010\u0099\u0004R\u001f\u0010\u009d\u0004\u001a\n\u0012\u0005\u0012\u00030£\u00010\u0091\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0004\u0010\u0094\u0004R\u001f\u0010\u009e\u0004\u001a\n\u0012\u0005\u0012\u00030£\u00010 \u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009e\u0004\u0010\u0099\u0004R\u001f\u0010\u009f\u0004\u001a\n\u0012\u0005\u0012\u00030 \u00010\u0091\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0004\u0010\u0094\u0004R\u001f\u0010 \u0004\u001a\n\u0012\u0005\u0012\u00030 \u00010 \u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0004\u0010\u0099\u0004R\u001f\u0010¡\u0004\u001a\n\u0012\u0005\u0012\u00030¦\u00010\u0091\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0004\u0010\u0094\u0004R\u001f\u0010¢\u0004\u001a\n\u0012\u0005\u0012\u00030¦\u00010 \u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0004\u0010\u0099\u0004R\u001e\u0010£\u0004\u001a\t\u0012\u0004\u0012\u0002030\u0091\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0004\u0010\u0094\u0004R\u001e\u0010¤\u0004\u001a\t\u0012\u0004\u0012\u0002030 \u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0004\u0010\u0099\u0004R \u0010¦\u0004\u001a\u00030¥\u00048\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¦\u0004\u0010§\u0004\u001a\u0006\b¨\u0004\u0010©\u0004R!\u0010®\u0004\u001a\u00030ª\u00048BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b«\u0004\u0010ø\u0003\u001a\u0006\b¬\u0004\u0010\u00ad\u0004R\u0019\u0010¯\u0004\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¯\u0004\u0010°\u0004R\u001f\u0010±\u0004\u001a\n\u0012\u0005\u0012\u00030õ\u00020\u0087\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0004\u0010\u0089\u0004R\u001f\u0010²\u0004\u001a\n\u0012\u0005\u0012\u00030õ\u00020\u0087\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0004\u0010\u0089\u0004R\u001b\u0010³\u0004\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0004\u0010´\u0004R\u001b\u0010µ\u0004\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bµ\u0004\u0010¶\u0004R \u0010¸\u0004\u001a\t\u0012\u0004\u0012\u00020/0·\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0004\u0010¹\u0004R!\u0010º\u0004\u001a\n\u0012\u0005\u0012\u00030ø\u00010·\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0004\u0010¹\u0004R\u001a\u0010¼\u0004\u001a\u00030»\u00048\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¼\u0004\u0010½\u0004R \u0010À\u0004\u001a\u0002038VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\b¾\u0004\u0010ø\u0003\u001a\u0006\b¿\u0004\u0010\u009d\u0002R \u0010Â\u0004\u001a\u0002038VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\bÁ\u0004\u0010ø\u0003\u001a\u0006\bÂ\u0004\u0010\u009d\u0002R*\u0010Æ\u0004\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0083\u00020ô\u00028VX\u0096\u0084\u0002¢\u0006\u0010\u001a\u0006\bÃ\u0004\u0010÷\u0002*\u0006\bÄ\u0004\u0010Å\u0004R*\u0010É\u0004\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u008b\u00040ô\u00028VX\u0096\u0084\u0002¢\u0006\u0010\u001a\u0006\bÇ\u0004\u0010÷\u0002*\u0006\bÈ\u0004\u0010Å\u0004R'\u0010Ì\u0004\u001a\t\u0012\u0004\u0012\u0002030ô\u00028VX\u0096\u0084\u0002¢\u0006\u0010\u001a\u0006\bÊ\u0004\u0010÷\u0002*\u0006\bË\u0004\u0010Å\u0004R*\u0010Ï\u0004\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0083\u00020ô\u00028VX\u0096\u0084\u0002¢\u0006\u0010\u001a\u0006\bÍ\u0004\u0010÷\u0002*\u0006\bÎ\u0004\u0010Å\u0004R%\u0010Ñ\u0004\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020B0\u0092\u00040 \u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\bÐ\u0004\u0010£\u0002¨\u0006Ò\u0004"}, m122960d2 = {"Lcom/expedia/packages/udp/PackagesUDPFragmentViewModelImpl;", "Lcom/expedia/packages/common/BaseViewModel;", "Lcom/expedia/packages/udp/PackagesUDPFragmentViewModel;", "Lcom/expedia/packages/network/details/PackagesDetailRepository;", "packagesDetailRepository", "Lcom/expedia/packages/network/save/TripSaveItemRepository;", "tripSaveItemRepository", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "packagesSharedViewModel", "Lcom/expedia/bookings/androidcommon/utils/AccessibilityState;", "accessibilityState", "Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;", "accessibilityProvider", "Lcom/expedia/hotels/infosite/widgetManager/InfoSiteWidgetManager;", "infoSiteWidgetManager", "Lcom/expedia/packages/psr/network/selectFare/PSRMishopUIUpdateProductRepository;", "updateProductRepository", "Lcom/expedia/packages/psr/network/addProduct/PackagesAddProductRepository;", "addProductRepository", "Lcom/expedia/packages/psr/network/removeProduct/PackagesRemoveProductRepository;", "removeProductRepository", "Lcom/expedia/bookings/androidcommon/stepIndicator/StepIndicatorResponseAdapter;", "stepIndicatorAdapter", "Lcom/expedia/bookings/services/stepIndicator/StepIndicatorRepository;", "stepIndicatorRepository", "Lvt3/b;", "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "changeHotelSubject", "Lcom/expedia/flights/shared/customerNotifications/CustomerNotificationsData;", "customerNotificationsDataSubject", "Lcom/expedia/bookings/services/NotificationSpinnerService;", "notificationSpinnerService", "Lvt3/a;", "Lmd0/ef2;", "notificationOptionalContextSubject", "Lcom/expedia/packages/udp/data/BottomPriceSummaryData;", "bottomPriceSummarySubject", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "brandNameSource", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/packages/data/PrepareCheckoutData;", "communicateCheckoutStateSubject", "Llq/pc;", "freeCancellationCardSubject", "Lkotlin/Pair;", "", "splitTicketMessagingCardDataSubject", "", "messagingCardResponseSubject", "", "changeFareLoaderSubject", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "calendarRules", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "navigationSource", "Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationFactory;", "pricePresentationFactory", "Lcom/expedia/packages/checkout/tracking/PackagesPrepareCheckoutTracking;", "prepareCheckoutTracking", "", "Lcom/expedia/analytics/tracking/uisPrime/Component;", "", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "extensionProvider", "Lcom/expedia/packages/statemanagers/PackagesErrorDetails;", "packagesErrorDetails", "Lcom/expedia/packages/udp/tracking/PackagesUdpPageLoadTracking;", "udpPageLoadTracking", "Lcom/expedia/analytics/tracking/stepIndicator/StepIndicatorTracking;", "stepIndicatorTracking", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;", "newGrowthViewModel", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "tripsViewDataHandler", "Lcom/expedia/packages/udp/tracking/PackagesUDPTracking;", "packageUDPTracking", "Lcom/expedia/packages/udp/tracking/PackagesUDPTrackingV2;", "packageUDPTrackingV2", "Ltj0/c0;", "rumTrackerProvider", "Lcom/expedia/flights/rateDetails/ancillary/FlightsAncillaryDataHandler;", "flightsSeatDataHandler", "flightsBaggageDataHandler", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "bexApiContextInputProvider", "Lcom/expedia/flights/network/ancillary/domain/FlightsAncillarySeatMapUseCase;", "flightsAncillarySeatMapUseCase", "Lcom/expedia/flights/network/ancillary/domain/FlightsAncillaryBaggageUseCase;", "flightsAncillaryBaggageUseCase", "Lcom/expedia/packages/udp/sponsoredcontent/PackagesUDPSponsoredContentMapper;", "packagesUDPSponsoredContentMapper", "Lcom/expedia/flights/results/sponsoredContent/tracking/InterstitialAdTracking;", "interstitialAdTracking", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;", "mesoEventCollectorDataSource", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "remoteLogger", "Lcom/expedia/packages/common/displayController/PackagesToastDisplayController;", "packagesToastDisplayController", "Lcom/expedia/packages/network/analytics/MergeMultiItemAnalyticsRepo;", "mergeMultiItemAnalyticsRepo", "Lcom/expedia/packages/psr/common/interceptors/PackagesUISPrimeMergeTraceIdInterceptor;", "packagesMergeTraceIdInterceptor", "Lcom/expedia/packages/psr/common/tracking/telemetry/PSRTelemetryLogger;", "psrTelemetryLogger", "Lcom/expedia/packages/udp/performance/PackagesUDPKeyComponents;", "packagesUDPKeyComponents", "<init>", "(Lcom/expedia/packages/network/details/PackagesDetailRepository;Lcom/expedia/packages/network/save/TripSaveItemRepository;Lcom/expedia/packages/shared/PackagesSharedViewModel;Lcom/expedia/bookings/androidcommon/utils/AccessibilityState;Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;Lcom/expedia/hotels/infosite/widgetManager/InfoSiteWidgetManager;Lcom/expedia/packages/psr/network/selectFare/PSRMishopUIUpdateProductRepository;Lcom/expedia/packages/psr/network/addProduct/PackagesAddProductRepository;Lcom/expedia/packages/psr/network/removeProduct/PackagesRemoveProductRepository;Lcom/expedia/bookings/androidcommon/stepIndicator/StepIndicatorResponseAdapter;Lcom/expedia/bookings/services/stepIndicator/StepIndicatorRepository;Lvt3/b;Lvt3/b;Lcom/expedia/bookings/services/NotificationSpinnerService;Lvt3/a;Lvt3/b;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;Lvt3/b;Lvt3/b;Lvt3/b;Lvt3/b;Lvt3/b;Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/packages/shared/PackagesNavigationSource;Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationFactory;Lcom/expedia/packages/checkout/tracking/PackagesPrepareCheckoutTracking;Ljava/util/Map;Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;Lcom/expedia/packages/statemanagers/PackagesErrorDetails;Lcom/expedia/packages/udp/tracking/PackagesUdpPageLoadTracking;Lcom/expedia/analytics/tracking/stepIndicator/StepIndicatorTracking;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;Lcom/expedia/packages/udp/tracking/PackagesUDPTracking;Lcom/expedia/packages/udp/tracking/PackagesUDPTrackingV2;Ltj0/c0;Lcom/expedia/flights/rateDetails/ancillary/FlightsAncillaryDataHandler;Lcom/expedia/flights/rateDetails/ancillary/FlightsAncillaryDataHandler;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/flights/network/ancillary/domain/FlightsAncillarySeatMapUseCase;Lcom/expedia/flights/network/ancillary/domain/FlightsAncillaryBaggageUseCase;Lcom/expedia/packages/udp/sponsoredcontent/PackagesUDPSponsoredContentMapper;Lcom/expedia/flights/results/sponsoredContent/tracking/InterstitialAdTracking;Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;Lcom/expedia/android/foundation/remotelogger/RemoteLogger;Lcom/expedia/packages/common/displayController/PackagesToastDisplayController;Lcom/expedia/packages/network/analytics/MergeMultiItemAnalyticsRepo;Lcom/expedia/packages/psr/common/interceptors/PackagesUISPrimeMergeTraceIdInterceptor;Lcom/expedia/packages/psr/common/tracking/telemetry/PSRTelemetryLogger;Lcom/expedia/packages/udp/performance/PackagesUDPKeyComponents;)V", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers;", "data", "", "validateTravelerMismatch", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers;)V", "Lcom/expedia/packages/shared/data/PropertyRoom;", "selectedHotelRooms", "searchContextRooms", "isHotelTravelerValid", "(Ljava/util/List;Ljava/util/List;)Z", "Lcom/expedia/packages/shared/data/TravelerDetail;", "flightTravelers", "isHotelAndFlightSelectedTravelersValid", "selectedFlightTravelers", "flightContextTravelers", "isFlightTravelerValid", "shoppingPathPrimers", "prepareSeatAncillaryData", "prepareBagAncillaryData", "subscribeToChangeHotelSubject", "()V", "stepIndicatorMultiSessionId", "makeStepIndicatorCall", "(Ljava/lang/String;Lcom/expedia/bookings/services/stepIndicator/StepIndicatorRepository;Lcom/expedia/bookings/androidcommon/stepIndicator/StepIndicatorResponseAdapter;)V", "Lcom/expedia/bookings/data/packages/PackageSearchParams;", Navigation.CAR_SEARCH_PARAMS, "Lorg/joda/time/LocalDate;", "endDate", "getSubtitle", "(Lcom/expedia/bookings/data/packages/PackageSearchParams;Lorg/joda/time/LocalDate;)Ljava/lang/String;", "makeTripSaveItemCall", "makePackageDetailsOneKeyCall", "makePackagesPriceDetailCall", "handleProductTitles", "makePackagesDetailSplitCall", "makePackagesDetailCall", "Lcom/expedia/packages/shared/data/CheckoutButtonPrimers;", "checkoutButtonPrimers", "emitPriceSummaryErrorData", "(Lcom/expedia/packages/shared/data/CheckoutButtonPrimers;)V", "Lcom/expedia/packages/udp/data/FlightCardInput;", "getFlightCardData", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers;)Lcom/expedia/packages/udp/data/FlightCardInput;", "Lcom/expedia/packages/udp/data/ActivitiesCarousalInput;", "getLXSearchData", "()Lcom/expedia/packages/udp/data/ActivitiesCarousalInput;", "Lcom/expedia/packages/udp/data/GTCarouselInput;", "getGTCarouselData", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers;)Lcom/expedia/packages/udp/data/GTCarouselInput;", "Lcom/expedia/packages/udp/data/GTMessagingCardInput;", "getGTMessagingCardData", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers;)Lcom/expedia/packages/udp/data/GTMessagingCardInput;", "Lcom/expedia/bookings/platformfeatures/result/EGResult$Success;", "Lma/e;", "Leg/d$b;", ReqResponseLog.KEY_RESPONSE, "fireUdpPageLoadTracking", "(Lcom/expedia/bookings/platformfeatures/result/EGResult$Success;)V", "Lgg/a$m;", "priceDetailView", "Lcom/expedia/packages/udp/data/BottomPriceSummaryData$BottomPriceSummary;", "getBottomPriceSummaryData", "(Lgg/a$m;Lcom/expedia/packages/shared/data/CheckoutButtonPrimers;)Lcom/expedia/packages/udp/data/BottomPriceSummaryData$BottomPriceSummary;", "setCheckoutButtonPrimers", "(Lgg/a$m;Lcom/expedia/packages/shared/data/CheckoutButtonPrimers;)V", "Lgg/a$b;", "checkoutButtonPrimer", "setProductsInCheckoutButtonPrimers", "(Lgg/a$b;Lcom/expedia/packages/shared/data/CheckoutButtonPrimers;)V", "setTotalPriceInCheckoutButtonPrimers", "setCheckoutOptionsInCheckoutButtonPrimers", "Lcom/expedia/performance/tracker/model/ScreenId;", "getScreenId", "()Lcom/expedia/performance/tracker/model/ScreenId;", "getKeyComponents", "()Ljava/util/List;", "sessionId", "priceToken", "Lcom/expedia/packages/shared/data/SelectedProducts;", "selectedProducts", "invokeSelectProducts", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/packages/shared/data/SelectedProducts;)V", "newSession", "setUdpSessionCache", "(Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;)V", "Lcom/expedia/packages/psr/detailsPage/compose/lodging/LodgingChangeRoomInput;", "createLodgingChangeRoomInput", "()Lcom/expedia/packages/psr/detailsPage/compose/lodging/LodgingChangeRoomInput;", "sessionID", "Lmd0/py0;", "flightsInput", "Lmd0/k5;", "activityInput", "Lci1/d;", "callBackMessage", "makeProductUpdateCall", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lmd0/k5;Lci1/d;)V", "Lcom/expedia/bookings/data/SuggestionV4;", "destination", "date", "Lmd0/gf2;", "getJourneyCriteria", "(Lcom/expedia/bookings/data/SuggestionV4;Lorg/joda/time/LocalDate;)Lmd0/gf2;", "Lmd0/nd2;", "multiItemSearchContextInput", "()Lmd0/nd2;", "Lcom/expedia/packages/udp/data/LodgingCardInput;", "getLodgingCardInput", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers;)Lcom/expedia/packages/udp/data/LodgingCardInput;", "Leg/d$h;", "packageDetails", "populateHotelDetailsCard", "(Leg/d$h;)V", "offerToken", "Lmd0/kf1;", "provideGTKeyInput", "(Ljava/lang/String;)Lmd0/kf1;", "Lgg/y;", "flightDetailsResponse", "populateUDPBanners", "(Lgg/y;)V", "updateLXCachedOfferData", "updateCachedGTData", "Lcom/expedia/bookings/data/packages/PackagesErrorData;", "errorData", "showErrorScreen", "(Lcom/expedia/bookings/data/packages/PackagesErrorData;)V", "startUDPPerformanceTracker", "stopUDPPerformanceTracker", "callBaggageAncillaryDetailsData", "callSeatMapAncillaryDetailsData", "Lmd0/d3;", "toOfferNaturalKey", "(Ljava/lang/String;)Lmd0/d3;", "Lmd0/t2;", "toActivityNaturalKey", "(Ljava/lang/String;)Lmd0/t2;", "toActivityNaturalKeyList", "(Ljava/util/List;)Ljava/util/List;", "Lmd0/p01;", "ancillaryType", "ancillaryDataHandler", "Lmd0/b01;", "getAncillaryDataQueryParams", "(Lmd0/p01;Lcom/expedia/flights/rateDetails/ancillary/FlightsAncillaryDataHandler;)Lmd0/b01;", "Lgg/a$i;", "priceSummaryData", "updateSeatAncillaryCheckOutDialogData", "(Ljava/util/List;)V", "Lmd0/pw;", CarSuggestionAdapterViewModel.LINE_OF_BUSINESS, "activities", "groundTransfers", "handleAddToPackage", "(Ljava/lang/String;Lci1/d;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "handleRemoveFromPackage", "", FlightsConstants.LEG_NUMBER, "Lp43/c;", "stepIndicatorData", "handleStepIndicatorClick", "(ILp43/c;)V", "Lcom/expedia/flights/shared/ToolbarData;", "getToolbarData", "()Lcom/expedia/flights/shared/ToolbarData;", "onCleared", "makeCustomerNotificationsCall", "isTalkBackEnabled", "()Z", "getAccessibilityProvider", "()Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;", "Law3/s0;", "Lcom/expedia/packages/udp/OneKeyLoyaltyCardState;", "getOneKeyLoyaltyState", "()Law3/s0;", "getFlightsTitle", "()Lkotlin/Pair;", "navigateToSearch", "Lcom/expedia/packages/data/ClickAnalytics;", "analytics", "trackPrepareCheckoutData", "(Lcom/expedia/packages/data/ClickAnalytics;)V", "isSharedUIGTCarouselEnabled", "showLXCarouselInUDP", "getFlightCardState", "getGTCardState", "getLXCarousalCardState", "getGTMessagingCardState", "getLoaderState", "syncSharedSessionCache", "Lsy/qt;", "ratePlan", "handleLodgingChangeRoomButtonClick", "(Lsy/qt;)V", "Loy/c1$j0;", "linkAction", "propertyId", "handleStayDetailsLinkClick", "(Loy/c1$j0;Ljava/lang/String;)V", "handleRoomDetailsLinkClick", "Llq/p1;", "flightAction", "handleChangeFlightClickFromError", "(Llq/p1;)V", "isInBound", "handleChangeFlightClick", "(Llq/p1;Z)V", "Lmd0/v21;", "detailCriteriaInput", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lc52/b;", "flightDetailsSheetData", "handleFlightDetailsLinkClick", "(Lmd0/v21;Lmd0/db3;Lc52/b;)V", "Le52/c$o;", "flightsAction", "fightNaturalKeyInput", "handleChangeFareClick", "(Le52/c$o;Lmd0/py0;Ljava/lang/String;)V", "getJourneyCriteriaListForPackageResults", "(Lcom/expedia/bookings/data/packages/PackageSearchParams;)Ljava/util/List;", "actionId", "misId", "handleLodgingCardFooterButtonClick", "(Ljava/lang/String;Ljava/lang/String;)V", "Lzh2/i;", "interaction", "handleGTCardInteraction", "(Lzh2/i;)V", "Lci1/o;", "Lkotlin/Function0;", "onDismiss", "handleActivityOfferInteraction", "(Lci1/o;Lkotlin/jvm/functions/Function0;)V", "id", "error", "Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;", "type", "setAncillaryResult", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;)V", "Lro/b$e;", "ancillaryDetails", "setAncillaryDetails", "(Lro/b$e;Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;)V", "Lmd0/d01;", "flightsAncillaryDisplayAction", "flightsAncillaryType", "checkDisplayAction", "(Lmd0/d01;Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;)V", "Lq22/p;", "getCachedData", "(Lmd0/p01;)Lq22/p;", "getAncillaryDetails", "(Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;)Lro/b$e;", "Landroidx/lifecycle/e0;", "Llq/a5;", "getSeatAncillaryCheckOutDialogData", "()Landroidx/lifecycle/e0;", "getBaggageAncillaryCheckOutDialogData", "Landroid/view/View;", "view", "Lcom/expedia/packages/udp/interaction/PackageInteraction;", "packageInteraction", "handleSaveItemStateChange", "(Landroid/view/View;Lcom/expedia/packages/udp/interaction/PackageInteraction;)V", "Lt50/r4;", "tripsUIToast", "Lkb2/k2;", "convertToTripsViewData", "(Lt50/r4;)Lkb2/k2;", "onLodgingCardLoaded", PackageExtras.EXTRA_PACKAGE_SEARCH_PARAMS, "Lmd0/sl3;", "getSponsoredContentContext", "(Lcom/expedia/bookings/data/packages/PackageSearchParams;)Lmd0/sl3;", "Lke/l;", "clientSideAnalytics", "trackInterstitialAdImpression", "(Lke/l;)V", "beaconUrl", "fireRenderBeacon", "(Ljava/lang/String;)V", "Ljs2/f;", "sponsoredContentAction", "handleSponsoredContentAction", "(Ljs2/f;)V", "ancillaryId", "errorString", "handleAncillaryBookingResult", "Lbq1/e;", "getPackageLoadingFooter", "()Lbq1/e;", GrowthMobileProviderImpl.MESSAGE, "Landroidx/compose/material/f3;", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "showToastMessage", "(Ljava/lang/String;Landroidx/compose/material/f3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shouldShowPopupOnBackPress", "isUDPCancelRefundEnabled", "Lcom/expedia/packages/network/details/PackagesDetailRepository;", "Lcom/expedia/packages/network/save/TripSaveItemRepository;", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "Lcom/expedia/bookings/androidcommon/utils/AccessibilityState;", "Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;", "Lcom/expedia/hotels/infosite/widgetManager/InfoSiteWidgetManager;", "Lcom/expedia/packages/psr/network/selectFare/PSRMishopUIUpdateProductRepository;", "Lcom/expedia/packages/psr/network/addProduct/PackagesAddProductRepository;", "Lcom/expedia/packages/psr/network/removeProduct/PackagesRemoveProductRepository;", "Lvt3/b;", "getCustomerNotificationsDataSubject", "()Lvt3/b;", "Lcom/expedia/bookings/services/NotificationSpinnerService;", "Lvt3/a;", "getBottomPriceSummarySubject", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "getCommunicateCheckoutStateSubject", "getFreeCancellationCardSubject", "getSplitTicketMessagingCardDataSubject", "getMessagingCardResponseSubject", "getChangeFareLoaderSubject", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "getCalendarRules", "()Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationFactory;", "Lcom/expedia/packages/checkout/tracking/PackagesPrepareCheckoutTracking;", "Ljava/util/Map;", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "Lcom/expedia/packages/statemanagers/PackagesErrorDetails;", "Lcom/expedia/packages/udp/tracking/PackagesUdpPageLoadTracking;", "Lcom/expedia/analytics/tracking/stepIndicator/StepIndicatorTracking;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;", "getNewGrowthViewModel", "()Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "Lcom/expedia/packages/udp/tracking/PackagesUDPTracking;", "getPackageUDPTracking", "()Lcom/expedia/packages/udp/tracking/PackagesUDPTracking;", "Lcom/expedia/packages/udp/tracking/PackagesUDPTrackingV2;", "getPackageUDPTrackingV2", "()Lcom/expedia/packages/udp/tracking/PackagesUDPTrackingV2;", "Ltj0/c0;", "Lcom/expedia/flights/rateDetails/ancillary/FlightsAncillaryDataHandler;", "getFlightsSeatDataHandler$packages_release", "()Lcom/expedia/flights/rateDetails/ancillary/FlightsAncillaryDataHandler;", "getFlightsBaggageDataHandler$packages_release", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lcom/expedia/flights/network/ancillary/domain/FlightsAncillarySeatMapUseCase;", "Lcom/expedia/flights/network/ancillary/domain/FlightsAncillaryBaggageUseCase;", "Lcom/expedia/packages/udp/sponsoredcontent/PackagesUDPSponsoredContentMapper;", "Lcom/expedia/flights/results/sponsoredContent/tracking/InterstitialAdTracking;", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "Lcom/expedia/packages/common/displayController/PackagesToastDisplayController;", "Lcom/expedia/packages/network/analytics/MergeMultiItemAnalyticsRepo;", "Lcom/expedia/packages/psr/common/interceptors/PackagesUISPrimeMergeTraceIdInterceptor;", "Lcom/expedia/packages/psr/common/tracking/telemetry/PSRTelemetryLogger;", "Lcom/expedia/packages/udp/performance/PackagesUDPKeyComponents;", "Lcom/expedia/util/Optional;", "stepIndicatorDataListener", "getStepIndicatorDataListener", "()Lvt3/a;", "Lcom/expedia/packages/data/PackagesUdpHotelDetailsHeader;", "hotelDetailsHeaderSubject", "getHotelDetailsHeaderSubject", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "flightsRateDetailsResponseReceived", "getFlightsRateDetailsResponseReceived", "lodgingShoppingPathPrimersReceived", "getLodgingShoppingPathPrimersReceived", "Loj2/i;", "lodgingErrorCardData", "Loj2/i;", "getLodgingErrorCardData", "()Loj2/i;", "setLodgingErrorCardData", "(Loj2/i;)V", "retryCheckoutButtonClick", "getRetryCheckoutButtonClick", "showShare$delegate", "Lkotlin/Lazy;", "getShowShare", "showShare", "showSocialShareButton$delegate", "getShowSocialShareButton", "showSocialShareButton", "isPackageDetailQuerySplitEnabled$delegate", "isPackageDetailQuerySplitEnabled", "showFavorite$delegate", "getShowFavorite", "showFavorite", "isInterstitialAdEnabled$delegate", "isInterstitialAdEnabled", "isUDPPerformanceImprovementEnabled$delegate", "isUDPPerformanceImprovementEnabled", "Landroidx/lifecycle/j0;", "_populateSeatAncillaryCriteria", "Landroidx/lifecycle/j0;", "_populateBagAncillaryCriteria", "Lx40/a$b;", "_tripSaveItemData", "_tripSaveItemLoader", "defaultFlightComponentErrorData", "getDefaultFlightComponentErrorData", "setDefaultFlightComponentErrorData", "Law3/e0;", "Luz2/d;", "_packageNewLoaderProgress", "Law3/e0;", "flightsCardTitle", "Lkotlin/Pair;", "_oneKeyState", "oneKeyState", "Law3/s0;", "getOneKeyState", "_flightCardState", "flightCardState", "_gtCarouselState", "gtCarouselState", "_lxCarouselState", "lxCarouselState", "_gtMessagingCardState", "gtMessagingCardState", "_packagesLoaderState", "packagesLoaderState", "Landroidx/compose/material/h3;", "toastState", "Landroidx/compose/material/h3;", "getToastState", "()Landroidx/compose/material/h3;", "Lcom/expedia/packages/udp/helpers/PackageUDPHelper;", "sharedHelperData$delegate", "getSharedHelperData", "()Lcom/expedia/packages/udp/helpers/PackageUDPHelper;", "sharedHelperData", "isLoadingFirstTime", "Z", "seatsAncillaryFlightsDialogFragment", "baggageAncillaryFlightsDialogFragment", "udpCachedSession", "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "udpInitialSessionId", "Ljava/lang/String;", "", "udpCachedGTOfferToken", "Ljava/util/List;", "udpCachedLXOfferToken", "Lmd0/m5;", "lxTravelerInput", "Lmd0/m5;", "shouldUseAppShellToolbar$delegate", "getShouldUseAppShellToolbar", "shouldUseAppShellToolbar", "isFlightDetailsLinkTnlEnabled$delegate", "isFlightDetailsLinkTnlEnabled", "getPopulateSeatAncillaryCriteria", "getPopulateSeatAncillaryCriteria$delegate", "(Lcom/expedia/packages/udp/PackagesUDPFragmentViewModelImpl;)Ljava/lang/Object;", "populateSeatAncillaryCriteria", "getTripSaveItemData", "getTripSaveItemData$delegate", "tripSaveItemData", "getTripSaveItemLoader", "getTripSaveItemLoader$delegate", "tripSaveItemLoader", "getPopulateBagAncillaryCriteria", "getPopulateBagAncillaryCriteria$delegate", "populateBagAncillaryCriteria", "getPackageNewLoaderProgress", "packageNewLoaderProgress", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackagesUDPFragmentViewModelImpl extends BaseViewModel implements PackagesUDPFragmentViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<FlightCardInput> _flightCardState;

    @NotNull
    private final InterfaceC5597e0<GTCarouselInput> _gtCarouselState;

    @NotNull
    private final InterfaceC5597e0<GTMessagingCardInput> _gtMessagingCardState;

    @NotNull
    private final InterfaceC5597e0<ActivitiesCarousalInput> _lxCarouselState;

    @NotNull
    private final InterfaceC5597e0<OneKeyLoyaltyCardState> _oneKeyState;

    @NotNull
    private final InterfaceC5597e0<AbstractC76863d<Object>> _packageNewLoaderProgress;

    @NotNull
    private final InterfaceC5597e0<Boolean> _packagesLoaderState;

    @NotNull
    private C4103j0<FlightsAncillaryCriteriaInput> _populateBagAncillaryCriteria;

    @NotNull
    private C4103j0<FlightsAncillaryCriteriaInput> _populateSeatAncillaryCriteria;

    @NotNull
    private C4103j0<TripSaveItemQuery.Data> _tripSaveItemData;

    @NotNull
    private C4103j0<Boolean> _tripSaveItemLoader;

    @NotNull
    private final AccessibilityProvider accessibilityProvider;

    @NotNull
    private final AccessibilityState accessibilityState;

    @NotNull
    private final PackagesAddProductRepository addProductRepository;

    @NotNull
    private final C4103j0<FlightsDialogFragment> baggageAncillaryFlightsDialogFragment;

    @NotNull
    private final BexApiContextInputProvider bexApiContextInputProvider;

    @NotNull
    private final C78332b<BottomPriceSummaryData> bottomPriceSummarySubject;

    @NotNull
    private final BrandNameSource brandNameSource;

    @NotNull
    private final CalendarRules calendarRules;

    @NotNull
    private final C78332b<Boolean> changeFareLoaderSubject;

    @NotNull
    private final C78332b<MultiItemSessionInfo> changeHotelSubject;

    @NotNull
    private final C78332b<EGResult<PrepareCheckoutData>> communicateCheckoutStateSubject;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final C78332b<CustomerNotificationsData> customerNotificationsDataSubject;
    private PackagesError defaultFlightComponentErrorData;

    @NotNull
    private final ExtensionProvider extensionProvider;

    @NotNull
    private final Map<Component, Map<String, Object>> extensions;

    @NotNull
    private final InterfaceC5625s0<FlightCardInput> flightCardState;

    @NotNull
    private final FlightsAncillaryBaggageUseCase flightsAncillaryBaggageUseCase;

    @NotNull
    private final FlightsAncillarySeatMapUseCase flightsAncillarySeatMapUseCase;

    @NotNull
    private final FlightsAncillaryDataHandler flightsBaggageDataHandler;
    private Pair<String, ? extends List<String>> flightsCardTitle;

    @NotNull
    private final C78332b<Unit> flightsRateDetailsResponseReceived;

    @NotNull
    private final FlightsAncillaryDataHandler flightsSeatDataHandler;

    @NotNull
    private final C78332b<FlightsPlacard> freeCancellationCardSubject;

    @NotNull
    private final InterfaceC5625s0<GTCarouselInput> gtCarouselState;

    @NotNull
    private final InterfaceC5625s0<GTMessagingCardInput> gtMessagingCardState;

    @NotNull
    private final C78332b<PackagesUdpHotelDetailsHeader> hotelDetailsHeaderSubject;

    @NotNull
    private final InfoSiteWidgetManager infoSiteWidgetManager;

    @NotNull
    private final InterstitialAdTracking interstitialAdTracking;

    /* renamed from: isFlightDetailsLinkTnlEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isFlightDetailsLinkTnlEnabled;

    /* renamed from: isInterstitialAdEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isInterstitialAdEnabled;
    private boolean isLoadingFirstTime;

    /* renamed from: isPackageDetailQuerySplitEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isPackageDetailQuerySplitEnabled;

    /* renamed from: isUDPPerformanceImprovementEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isUDPPerformanceImprovementEnabled;
    private PackagesError lodgingErrorCardData;

    @NotNull
    private final C78332b<LodgingCardInput> lodgingShoppingPathPrimersReceived;

    @NotNull
    private final InterfaceC5625s0<ActivitiesCarousalInput> lxCarouselState;
    private ActivityXsellTravelerInfoInput lxTravelerInput;

    @NotNull
    private final MergeMultiItemAnalyticsRepo mergeMultiItemAnalyticsRepo;

    @NotNull
    private final MesoEventCollectorDataSource mesoEventCollectorDataSource;

    @NotNull
    private final C78332b<List<FlightsPlacard>> messagingCardResponseSubject;

    @NotNull
    private final PackagesNavigationSource navigationSource;

    @NotNull
    private final NewGrowthViewModel newGrowthViewModel;

    @NotNull
    private final C78331a<NotificationOptionalContextInput> notificationOptionalContextSubject;

    @NotNull
    private final NotificationSpinnerService notificationSpinnerService;

    @NotNull
    private final InterfaceC5625s0<OneKeyLoyaltyCardState> oneKeyState;

    @NotNull
    private final PackagesUDPTracking packageUDPTracking;

    @NotNull
    private final PackagesUDPTrackingV2 packageUDPTrackingV2;

    @NotNull
    private final PackagesDetailRepository packagesDetailRepository;

    @NotNull
    private final PackagesErrorDetails packagesErrorDetails;

    @NotNull
    private final InterfaceC5625s0<Boolean> packagesLoaderState;

    @NotNull
    private final PackagesUISPrimeMergeTraceIdInterceptor packagesMergeTraceIdInterceptor;

    @NotNull
    private final PackagesSharedViewModel packagesSharedViewModel;

    @NotNull
    private final PackagesToastDisplayController packagesToastDisplayController;

    @NotNull
    private final PackagesUDPKeyComponents packagesUDPKeyComponents;

    @NotNull
    private final PackagesUDPSponsoredContentMapper packagesUDPSponsoredContentMapper;

    @NotNull
    private final PackagesPrepareCheckoutTracking prepareCheckoutTracking;

    @NotNull
    private final PackagePricePresentationFactory pricePresentationFactory;

    @NotNull
    private final PSRTelemetryLogger psrTelemetryLogger;

    @NotNull
    private final RemoteLogger remoteLogger;

    @NotNull
    private final PackagesRemoveProductRepository removeProductRepository;

    @NotNull
    private final C78332b<Pair<Boolean, ClickAnalytics>> retryCheckoutButtonClick;

    @NotNull
    private final InterfaceC72640c0 rumTrackerProvider;

    @NotNull
    private final C4103j0<FlightsDialogFragment> seatsAncillaryFlightsDialogFragment;

    /* renamed from: sharedHelperData$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy sharedHelperData;

    /* renamed from: shouldUseAppShellToolbar$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy shouldUseAppShellToolbar;

    /* renamed from: showFavorite$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy showFavorite;

    /* renamed from: showShare$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy showShare;

    /* renamed from: showSocialShareButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy showSocialShareButton;

    @NotNull
    private final C78332b<Pair<String, String>> splitTicketMessagingCardDataSubject;

    @NotNull
    private final C78331a<Optional<StepIndicatorData>> stepIndicatorDataListener;

    @NotNull
    private final StepIndicatorTracking stepIndicatorTracking;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final C2749h3 toastState;

    @NotNull
    private final TripSaveItemRepository tripSaveItemRepository;

    @NotNull
    private final TripsViewDataHandler tripsViewDataHandler;

    @NotNull
    private List<String> udpCachedGTOfferToken;

    @NotNull
    private List<ActivityOfferNaturalKeyInput> udpCachedLXOfferToken;
    private MultiItemSessionInfo udpCachedSession;
    private String udpInitialSessionId;

    @NotNull
    private final PackagesUdpPageLoadTracking udpPageLoadTracking;

    @NotNull
    private final PSRMishopUIUpdateProductRepository updateProductRepository;

    /* compiled from: PackagesUDPFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$8", m123675f = "PackagesUDPFragmentViewModelImpl.kt", m123676l = {540}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$8 */
    public static final class C169258 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C169258(Continuation<? super C169258> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PackagesUDPFragmentViewModelImpl.this.new C169258(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<List<String>> traceIdFlow = PackagesUDPFragmentViewModelImpl.this.packagesMergeTraceIdInterceptor.getTraceIdFlow();
                final PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl = PackagesUDPFragmentViewModelImpl.this;
                InterfaceC5606j<? super List<String>> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.8.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((List<String>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(List<String> list, Continuation<? super Unit> continuation) {
                        if (!list.isEmpty()) {
                            PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl2 = packagesUDPFragmentViewModelImpl;
                            packagesUDPFragmentViewModelImpl2.getRoutineJobs().add(C84086k.m264625d(C4089e1.m18680a(packagesUDPFragmentViewModelImpl2), null, null, new PackagesUDPFragmentViewModelImpl$8$1$emit$$inlined$addJob$1(null, packagesUDPFragmentViewModelImpl2, list), 3, null));
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (traceIdFlow.collect(interfaceC5606j, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C169258) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PackagesUDPFragmentViewModelImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FlightsConstants.FlightsAncillaryType.values().length];
            try {
                iArr[FlightsConstants.FlightsAncillaryType.BAG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FlightsConstants.FlightsAncillaryType.SEAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: PackagesUDPFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$callBaggageAncillaryDetailsData$1", m123675f = "PackagesUDPFragmentViewModelImpl.kt", m123676l = {1721, 1729}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$callBaggageAncillaryDetailsData$1 */
    public static final class C169261 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ FlightsAncillaryCriteriaInput $ancillaryInput;
        int label;

        /* compiled from: PackagesUDPFragmentViewModelImpl.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Luz2/d;", "Lcr/b$e;", "it", "", "<anonymous>", "(Luz2/d;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$callBaggageAncillaryDetailsData$1$1", m123675f = "PackagesUDPFragmentViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$callBaggageAncillaryDetailsData$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<AbstractC76863d<? extends BaggageAncillaryDetailsLoadedQuery.Data>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PackagesUDPFragmentViewModelImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = packagesUDPFragmentViewModelImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(AbstractC76863d<? extends BaggageAncillaryDetailsLoadedQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                return invoke2((AbstractC76863d<BaggageAncillaryDetailsLoadedQuery.Data>) abstractC76863d, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.this$0.getFlightsBaggageDataHandler().setBaggageDetailsLoadedQueryData((AbstractC76863d) this.L$0);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(AbstractC76863d<BaggageAncillaryDetailsLoadedQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(abstractC76863d, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C169261(FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput, Continuation<? super C169261> continuation) {
            super(2, continuation);
            this.$ancillaryInput = flightsAncillaryCriteriaInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PackagesUDPFragmentViewModelImpl.this.new C169261(this.$ancillaryInput, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x005d, code lost:
        
            if (aw3.C5608k.m25696k((aw3.InterfaceC5604i) r12, r1, r11) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r11.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r12)
                goto L60
            L12:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1a:
                kotlin.ResultKt.m122984b(r12)
                goto L4d
            L1e:
                kotlin.ResultKt.m122984b(r12)
                com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl r12 = com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.this
                com.expedia.flights.network.ancillary.domain.FlightsAncillaryBaggageUseCase r12 = com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.access$getFlightsAncillaryBaggageUseCase$p(r12)
                com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl r1 = com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.this
                com.expedia.bookings.services.graphql.BexApiContextInputProvider r1 = com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.access$getBexApiContextInputProvider$p(r1)
                md0.u40 r5 = r1.getContextInput()
                ma.w0$b r1 = ma.AbstractC46506w0.INSTANCE
                md0.i91 r4 = md0.i91.f192828g
                ma.w0 r7 = r1.m146519c(r4)
                cr.b r4 = new cr.b
                md0.b01 r6 = r11.$ancillaryInput
                r9 = 8
                r10 = 0
                r8 = 0
                r4.<init>(r5, r6, r7, r8, r9, r10)
                r11.label = r3
                java.lang.Object r12 = r12.doWork2(r4, r11)
                if (r12 != r0) goto L4d
                goto L5f
            L4d:
                aw3.i r12 = (aw3.InterfaceC5604i) r12
                com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$callBaggageAncillaryDetailsData$1$1 r1 = new com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$callBaggageAncillaryDetailsData$1$1
                com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl r3 = com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.this
                r4 = 0
                r1.<init>(r3, r4)
                r11.label = r2
                java.lang.Object r11 = aw3.C5608k.m25696k(r12, r1, r11)
                if (r11 != r0) goto L60
            L5f:
                return r0
            L60:
                kotlin.Unit r11 = kotlin.Unit.f159932a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.C169261.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C169261) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PackagesUDPFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$callSeatMapAncillaryDetailsData$1", m123675f = "PackagesUDPFragmentViewModelImpl.kt", m123676l = {1738, 1746}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$callSeatMapAncillaryDetailsData$1 */
    public static final class C169271 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ FlightsAncillaryCriteriaInput $ancillaryInput;
        int label;

        /* compiled from: PackagesUDPFragmentViewModelImpl.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Luz2/d;", "Lyr/b$c;", "it", "", "<anonymous>", "(Luz2/d;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$callSeatMapAncillaryDetailsData$1$1", m123675f = "PackagesUDPFragmentViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$callSeatMapAncillaryDetailsData$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<AbstractC76863d<? extends AndroidSeatMapDetailsLoadedQuery.Data>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PackagesUDPFragmentViewModelImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = packagesUDPFragmentViewModelImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(AbstractC76863d<? extends AndroidSeatMapDetailsLoadedQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                return invoke2((AbstractC76863d<AndroidSeatMapDetailsLoadedQuery.Data>) abstractC76863d, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.this$0.getFlightsSeatDataHandler().setSeatMapDetailsLoadedQueryData((AbstractC76863d) this.L$0);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(AbstractC76863d<AndroidSeatMapDetailsLoadedQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(abstractC76863d, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C169271(FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput, Continuation<? super C169271> continuation) {
            super(2, continuation);
            this.$ancillaryInput = flightsAncillaryCriteriaInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PackagesUDPFragmentViewModelImpl.this.new C169271(this.$ancillaryInput, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x005c, code lost:
        
            if (aw3.C5608k.m25696k((aw3.InterfaceC5604i) r12, r1, r11) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r11.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r12)
                goto L5f
            L12:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1a:
                kotlin.ResultKt.m122984b(r12)
                goto L4c
            L1e:
                kotlin.ResultKt.m122984b(r12)
                com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl r12 = com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.this
                com.expedia.flights.network.ancillary.domain.FlightsAncillarySeatMapUseCase r12 = com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.access$getFlightsAncillarySeatMapUseCase$p(r12)
                com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl r1 = com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.this
                com.expedia.bookings.services.graphql.BexApiContextInputProvider r1 = com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.access$getBexApiContextInputProvider$p(r1)
                md0.u40 r5 = r1.getContextInput()
                ma.w0$b r1 = ma.AbstractC46506w0.INSTANCE
                md0.i91 r4 = md0.i91.f192828g
                ma.w0 r8 = r1.m146519c(r4)
                yr.b r4 = new yr.b
                md0.b01 r6 = r11.$ancillaryInput
                r9 = 4
                r10 = 0
                r7 = 0
                r4.<init>(r5, r6, r7, r8, r9, r10)
                r11.label = r3
                java.lang.Object r12 = r12.doWork2(r4, r11)
                if (r12 != r0) goto L4c
                goto L5e
            L4c:
                aw3.i r12 = (aw3.InterfaceC5604i) r12
                com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$callSeatMapAncillaryDetailsData$1$1 r1 = new com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$callSeatMapAncillaryDetailsData$1$1
                com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl r3 = com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.this
                r4 = 0
                r1.<init>(r3, r4)
                r11.label = r2
                java.lang.Object r11 = aw3.C5608k.m25696k(r12, r1, r11)
                if (r11 != r0) goto L5f
            L5e:
                return r0
            L5f:
                kotlin.Unit r11 = kotlin.Unit.f159932a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.C169271.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C169271) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PackagesUDPFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$startUDPPerformanceTracker$1", m123675f = "PackagesUDPFragmentViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$startUDPPerformanceTracker$1 */
    public static final class C169411 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C169411(Continuation<? super C169411> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PackagesUDPFragmentViewModelImpl.this.new C169411(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            PackagesUDPFragmentViewModelImpl.this.rumTrackerProvider.trackEvent(new ViewInit(PackagesUDPFragmentViewModelImpl.this.getScreenId().getId(), PackagesUDPFragmentViewModelImpl.this.getScreenId().getId(), PackagesUDPFragmentViewModelImpl.this.getKeyComponents(), null, 8, null));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C169411) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PackagesUDPFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$stopUDPPerformanceTracker$1", m123675f = "PackagesUDPFragmentViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$stopUDPPerformanceTracker$1 */
    public static final class C169421 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C169421(Continuation<? super C169421> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PackagesUDPFragmentViewModelImpl.this.new C169421(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            PackagesUDPFragmentViewModelImpl.this.rumTrackerProvider.trackEvent(new ViewUsable(PackagesUDPFragmentViewModelImpl.this.getScreenId().getId(), null, 2, null));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C169421) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public PackagesUDPFragmentViewModelImpl(@NotNull PackagesDetailRepository packagesDetailRepository, @NotNull TripSaveItemRepository tripSaveItemRepository, @NotNull PackagesSharedViewModel packagesSharedViewModel, @NotNull AccessibilityState accessibilityState, @NotNull AccessibilityProvider accessibilityProvider, @NotNull InfoSiteWidgetManager infoSiteWidgetManager, @NotNull PSRMishopUIUpdateProductRepository updateProductRepository, @NotNull PackagesAddProductRepository addProductRepository, @NotNull PackagesRemoveProductRepository removeProductRepository, @NotNull final StepIndicatorResponseAdapter stepIndicatorAdapter, @NotNull final StepIndicatorRepository stepIndicatorRepository, @NotNull C78332b<MultiItemSessionInfo> changeHotelSubject, @NotNull C78332b<CustomerNotificationsData> customerNotificationsDataSubject, @NotNull NotificationSpinnerService notificationSpinnerService, @NotNull C78331a<NotificationOptionalContextInput> notificationOptionalContextSubject, @NotNull C78332b<BottomPriceSummaryData> bottomPriceSummarySubject, @NotNull StringSource stringSource, @NotNull BrandNameSource brandNameSource, @NotNull C78332b<EGResult<PrepareCheckoutData>> communicateCheckoutStateSubject, @NotNull C78332b<FlightsPlacard> freeCancellationCardSubject, @NotNull C78332b<Pair<String, String>> splitTicketMessagingCardDataSubject, @NotNull C78332b<List<FlightsPlacard>> messagingCardResponseSubject, @NotNull C78332b<Boolean> changeFareLoaderSubject, @NotNull CalendarRules calendarRules, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull PackagesNavigationSource navigationSource, @NotNull PackagePricePresentationFactory pricePresentationFactory, @NotNull PackagesPrepareCheckoutTracking prepareCheckoutTracking, @NotNull Map<Component, Map<String, Object>> extensions, @NotNull ExtensionProvider extensionProvider, @NotNull PackagesErrorDetails packagesErrorDetails, @NotNull PackagesUdpPageLoadTracking udpPageLoadTracking, @NotNull StepIndicatorTracking stepIndicatorTracking, @NotNull TnLEvaluator tnLEvaluator, @NotNull NewGrowthViewModel newGrowthViewModel, @NotNull TripsViewDataHandler tripsViewDataHandler, @NotNull PackagesUDPTracking packageUDPTracking, @NotNull PackagesUDPTrackingV2 packageUDPTrackingV2, @NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull FlightsAncillaryDataHandler flightsSeatDataHandler, @NotNull FlightsAncillaryDataHandler flightsBaggageDataHandler, @NotNull BexApiContextInputProvider bexApiContextInputProvider, @NotNull FlightsAncillarySeatMapUseCase flightsAncillarySeatMapUseCase, @NotNull FlightsAncillaryBaggageUseCase flightsAncillaryBaggageUseCase, @NotNull PackagesUDPSponsoredContentMapper packagesUDPSponsoredContentMapper, @NotNull InterstitialAdTracking interstitialAdTracking, @NotNull MesoEventCollectorDataSource mesoEventCollectorDataSource, @NotNull RemoteLogger remoteLogger, @NotNull PackagesToastDisplayController packagesToastDisplayController, @NotNull MergeMultiItemAnalyticsRepo mergeMultiItemAnalyticsRepo, @NotNull PackagesUISPrimeMergeTraceIdInterceptor packagesMergeTraceIdInterceptor, @NotNull PSRTelemetryLogger psrTelemetryLogger, @NotNull PackagesUDPKeyComponents packagesUDPKeyComponents) {
        Intrinsics.checkNotNullParameter(packagesDetailRepository, "packagesDetailRepository");
        Intrinsics.checkNotNullParameter(tripSaveItemRepository, "tripSaveItemRepository");
        Intrinsics.checkNotNullParameter(packagesSharedViewModel, "packagesSharedViewModel");
        Intrinsics.checkNotNullParameter(accessibilityState, "accessibilityState");
        Intrinsics.checkNotNullParameter(accessibilityProvider, "accessibilityProvider");
        Intrinsics.checkNotNullParameter(infoSiteWidgetManager, "infoSiteWidgetManager");
        Intrinsics.checkNotNullParameter(updateProductRepository, "updateProductRepository");
        Intrinsics.checkNotNullParameter(addProductRepository, "addProductRepository");
        Intrinsics.checkNotNullParameter(removeProductRepository, "removeProductRepository");
        Intrinsics.checkNotNullParameter(stepIndicatorAdapter, "stepIndicatorAdapter");
        Intrinsics.checkNotNullParameter(stepIndicatorRepository, "stepIndicatorRepository");
        Intrinsics.checkNotNullParameter(changeHotelSubject, "changeHotelSubject");
        Intrinsics.checkNotNullParameter(customerNotificationsDataSubject, "customerNotificationsDataSubject");
        Intrinsics.checkNotNullParameter(notificationSpinnerService, "notificationSpinnerService");
        Intrinsics.checkNotNullParameter(notificationOptionalContextSubject, "notificationOptionalContextSubject");
        Intrinsics.checkNotNullParameter(bottomPriceSummarySubject, "bottomPriceSummarySubject");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(brandNameSource, "brandNameSource");
        Intrinsics.checkNotNullParameter(communicateCheckoutStateSubject, "communicateCheckoutStateSubject");
        Intrinsics.checkNotNullParameter(freeCancellationCardSubject, "freeCancellationCardSubject");
        Intrinsics.checkNotNullParameter(splitTicketMessagingCardDataSubject, "splitTicketMessagingCardDataSubject");
        Intrinsics.checkNotNullParameter(messagingCardResponseSubject, "messagingCardResponseSubject");
        Intrinsics.checkNotNullParameter(changeFareLoaderSubject, "changeFareLoaderSubject");
        Intrinsics.checkNotNullParameter(calendarRules, "calendarRules");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(navigationSource, "navigationSource");
        Intrinsics.checkNotNullParameter(pricePresentationFactory, "pricePresentationFactory");
        Intrinsics.checkNotNullParameter(prepareCheckoutTracking, "prepareCheckoutTracking");
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        Intrinsics.checkNotNullParameter(extensionProvider, "extensionProvider");
        Intrinsics.checkNotNullParameter(packagesErrorDetails, "packagesErrorDetails");
        Intrinsics.checkNotNullParameter(udpPageLoadTracking, "udpPageLoadTracking");
        Intrinsics.checkNotNullParameter(stepIndicatorTracking, "stepIndicatorTracking");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(newGrowthViewModel, "newGrowthViewModel");
        Intrinsics.checkNotNullParameter(tripsViewDataHandler, "tripsViewDataHandler");
        Intrinsics.checkNotNullParameter(packageUDPTracking, "packageUDPTracking");
        Intrinsics.checkNotNullParameter(packageUDPTrackingV2, "packageUDPTrackingV2");
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        Intrinsics.checkNotNullParameter(flightsSeatDataHandler, "flightsSeatDataHandler");
        Intrinsics.checkNotNullParameter(flightsBaggageDataHandler, "flightsBaggageDataHandler");
        Intrinsics.checkNotNullParameter(bexApiContextInputProvider, "bexApiContextInputProvider");
        Intrinsics.checkNotNullParameter(flightsAncillarySeatMapUseCase, "flightsAncillarySeatMapUseCase");
        Intrinsics.checkNotNullParameter(flightsAncillaryBaggageUseCase, "flightsAncillaryBaggageUseCase");
        Intrinsics.checkNotNullParameter(packagesUDPSponsoredContentMapper, "packagesUDPSponsoredContentMapper");
        Intrinsics.checkNotNullParameter(interstitialAdTracking, "interstitialAdTracking");
        Intrinsics.checkNotNullParameter(mesoEventCollectorDataSource, "mesoEventCollectorDataSource");
        Intrinsics.checkNotNullParameter(remoteLogger, "remoteLogger");
        Intrinsics.checkNotNullParameter(packagesToastDisplayController, "packagesToastDisplayController");
        Intrinsics.checkNotNullParameter(mergeMultiItemAnalyticsRepo, "mergeMultiItemAnalyticsRepo");
        Intrinsics.checkNotNullParameter(packagesMergeTraceIdInterceptor, "packagesMergeTraceIdInterceptor");
        Intrinsics.checkNotNullParameter(psrTelemetryLogger, "psrTelemetryLogger");
        Intrinsics.checkNotNullParameter(packagesUDPKeyComponents, "packagesUDPKeyComponents");
        this.packagesDetailRepository = packagesDetailRepository;
        this.tripSaveItemRepository = tripSaveItemRepository;
        this.packagesSharedViewModel = packagesSharedViewModel;
        this.accessibilityState = accessibilityState;
        this.accessibilityProvider = accessibilityProvider;
        this.infoSiteWidgetManager = infoSiteWidgetManager;
        this.updateProductRepository = updateProductRepository;
        this.addProductRepository = addProductRepository;
        this.removeProductRepository = removeProductRepository;
        this.changeHotelSubject = changeHotelSubject;
        this.customerNotificationsDataSubject = customerNotificationsDataSubject;
        this.notificationSpinnerService = notificationSpinnerService;
        this.notificationOptionalContextSubject = notificationOptionalContextSubject;
        this.bottomPriceSummarySubject = bottomPriceSummarySubject;
        this.stringSource = stringSource;
        this.brandNameSource = brandNameSource;
        this.communicateCheckoutStateSubject = communicateCheckoutStateSubject;
        this.freeCancellationCardSubject = freeCancellationCardSubject;
        this.splitTicketMessagingCardDataSubject = splitTicketMessagingCardDataSubject;
        this.messagingCardResponseSubject = messagingCardResponseSubject;
        this.changeFareLoaderSubject = changeFareLoaderSubject;
        this.calendarRules = calendarRules;
        this.navigationSource = navigationSource;
        this.pricePresentationFactory = pricePresentationFactory;
        this.prepareCheckoutTracking = prepareCheckoutTracking;
        this.extensions = extensions;
        this.extensionProvider = extensionProvider;
        this.packagesErrorDetails = packagesErrorDetails;
        this.udpPageLoadTracking = udpPageLoadTracking;
        this.stepIndicatorTracking = stepIndicatorTracking;
        this.tnLEvaluator = tnLEvaluator;
        this.newGrowthViewModel = newGrowthViewModel;
        this.tripsViewDataHandler = tripsViewDataHandler;
        this.packageUDPTracking = packageUDPTracking;
        this.packageUDPTrackingV2 = packageUDPTrackingV2;
        this.rumTrackerProvider = rumTrackerProvider;
        this.flightsSeatDataHandler = flightsSeatDataHandler;
        this.flightsBaggageDataHandler = flightsBaggageDataHandler;
        this.bexApiContextInputProvider = bexApiContextInputProvider;
        this.flightsAncillarySeatMapUseCase = flightsAncillarySeatMapUseCase;
        this.flightsAncillaryBaggageUseCase = flightsAncillaryBaggageUseCase;
        this.packagesUDPSponsoredContentMapper = packagesUDPSponsoredContentMapper;
        this.interstitialAdTracking = interstitialAdTracking;
        this.mesoEventCollectorDataSource = mesoEventCollectorDataSource;
        this.remoteLogger = remoteLogger;
        this.packagesToastDisplayController = packagesToastDisplayController;
        this.mergeMultiItemAnalyticsRepo = mergeMultiItemAnalyticsRepo;
        this.packagesMergeTraceIdInterceptor = packagesMergeTraceIdInterceptor;
        this.psrTelemetryLogger = psrTelemetryLogger;
        this.packagesUDPKeyComponents = packagesUDPKeyComponents;
        C78331a<Optional<StepIndicatorData>> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.stepIndicatorDataListener = c78331aM246046c;
        C78332b<PackagesUdpHotelDetailsHeader> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.hotelDetailsHeaderSubject = c78332bM246056c;
        this.compositeDisposable = new C83961b();
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.flightsRateDetailsResponseReceived = c78332bM246056c2;
        C78332b<LodgingCardInput> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.lodgingShoppingPathPrimersReceived = c78332bM246056c3;
        C78332b<Pair<Boolean, ClickAnalytics>> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.retryCheckoutButtonClick = c78332bM246056c4;
        this.showShare = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.packages.udp.z1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(PackagesUDPFragmentViewModelImpl.showShare_delegate$lambda$0(this.f54037d));
            }
        });
        this.showSocialShareButton = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.packages.udp.b2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(PackagesUDPFragmentViewModelImpl.showSocialShareButton_delegate$lambda$1(this.f53900d));
            }
        });
        this.isPackageDetailQuerySplitEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.packages.udp.c2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(PackagesUDPFragmentViewModelImpl.isPackageDetailQuerySplitEnabled_delegate$lambda$2(this.f53909d));
            }
        });
        this.showFavorite = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.packages.udp.d2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(PackagesUDPFragmentViewModelImpl.showFavorite_delegate$lambda$3(this.f53914d));
            }
        });
        this.isInterstitialAdEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.packages.udp.e2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(PackagesUDPFragmentViewModelImpl.isInterstitialAdEnabled_delegate$lambda$4(this.f53919d));
            }
        });
        this.isUDPPerformanceImprovementEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.packages.udp.f2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(PackagesUDPFragmentViewModelImpl.isUDPPerformanceImprovementEnabled_delegate$lambda$5(this.f53925d));
            }
        });
        this._populateSeatAncillaryCriteria = new C4103j0<>();
        this._populateBagAncillaryCriteria = new C4103j0<>();
        this._tripSaveItemData = new C4103j0<>();
        this._tripSaveItemLoader = new C4103j0<>();
        this._packageNewLoaderProgress = C5629u0.m25784a(new AbstractC76863d.Loading(null, null, 2, null));
        InterfaceC5597e0<OneKeyLoyaltyCardState> interfaceC5597e0M25784a = C5629u0.m25784a(OneKeyLoyaltyCardState.Empty.INSTANCE);
        this._oneKeyState = interfaceC5597e0M25784a;
        this.oneKeyState = interfaceC5597e0M25784a;
        InterfaceC5597e0<FlightCardInput> interfaceC5597e0M25784a2 = C5629u0.m25784a(new FlightCardInput(null, null, null, null, 15, null));
        this._flightCardState = interfaceC5597e0M25784a2;
        this.flightCardState = interfaceC5597e0M25784a2;
        InterfaceC5597e0<GTCarouselInput> interfaceC5597e0M25784a3 = C5629u0.m25784a(new GTCarouselInput(null, 1, null));
        this._gtCarouselState = interfaceC5597e0M25784a3;
        this.gtCarouselState = interfaceC5597e0M25784a3;
        InterfaceC5597e0<ActivitiesCarousalInput> interfaceC5597e0M25784a4 = C5629u0.m25784a(new ActivitiesCarousalInput(null, null, null, null, null, null, 63, null));
        this._lxCarouselState = interfaceC5597e0M25784a4;
        this.lxCarouselState = interfaceC5597e0M25784a4;
        InterfaceC5597e0<GTMessagingCardInput> interfaceC5597e0M25784a5 = C5629u0.m25784a(new GTMessagingCardInput(null, 1, null));
        this._gtMessagingCardState = interfaceC5597e0M25784a5;
        this.gtMessagingCardState = interfaceC5597e0M25784a5;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a6 = C5629u0.m25784a(Boolean.FALSE);
        this._packagesLoaderState = interfaceC5597e0M25784a6;
        this.packagesLoaderState = interfaceC5597e0M25784a6;
        this.toastState = packagesToastDisplayController.getHostState();
        this.sharedHelperData = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.packages.udp.g2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackagesUDPFragmentViewModelImpl.sharedHelperData_delegate$lambda$6();
            }
        });
        this.isLoadingFirstTime = true;
        this.seatsAncillaryFlightsDialogFragment = new C4103j0<>();
        this.baggageAncillaryFlightsDialogFragment = new C4103j0<>();
        this.udpCachedGTOfferToken = new ArrayList();
        this.udpCachedLXOfferToken = new ArrayList();
        this.shouldUseAppShellToolbar = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.packages.udp.h2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(PackagesUDPFragmentViewModelImpl.shouldUseAppShellToolbar_delegate$lambda$7(this.f53939d));
            }
        });
        startUDPPerformanceTracker();
        tnLEvaluator.report(TnLMVTValue.PACKAGES_UDP_APP_SHELL_ADAPTIVE_PRODUCT_CARDS);
        InterfaceC83962c interfaceC83962cSubscribe = userLoginStateChangeListener.getUserLoginStateChanged().distinct().filter(new InterfaceC88527q() { // from class: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.1
            @Override // zs3.InterfaceC88527q
            public final boolean test(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.booleanValue();
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (TnLEvaluator.DefaultImpls.isVariant$default(PackagesUDPFragmentViewModelImpl.this.tnLEvaluator, TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null)) {
                    String flightsPriceToken = PackagesUDPFragmentViewModelImpl.this.packagesSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getFlightsPriceToken();
                    MultiItemSessionInfo session = PackagesUDPFragmentViewModelImpl.this.packagesSharedViewModel.getSession(PkgScreen.UDP);
                    String sessionId = session != null ? session.getSessionId() : null;
                    if (sessionId != null) {
                        PackagesUDPFragmentViewModelImpl.this.packagesSharedViewModel.primers(sessionId, flightsPriceToken);
                    } else {
                        PackagesUDPFragmentViewModelImpl.this._oneKeyState.setValue(OneKeyLoyaltyCardState.Empty.INSTANCE);
                    }
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
        InterfaceC83962c interfaceC83962cSubscribe2 = packagesSharedViewModel.getPrimersResponseSubject().doOnSubscribe(new InterfaceC88517g() { // from class: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.3
            @Override // zs3.InterfaceC88517g
            public final void accept(InterfaceC83962c it) {
                Intrinsics.checkNotNullParameter(it, "it");
                PackagesUDPFragmentViewModelImpl.this.packagesMergeTraceIdInterceptor.resetPropertyTraceId();
            }
        }).doOnEach(new InterfaceC88517g() { // from class: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.4
            @Override // zs3.InterfaceC88517g
            public final void accept(C80845m<EGResult<ShoppingPathPrimers>> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (PackagesUDPFragmentViewModelImpl.this.isLoadingFirstTime) {
                    return;
                }
                PackagesUDPFragmentViewModelImpl.this.getChangeFareLoaderSubject().onNext(Boolean.FALSE);
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.5
            @Override // zs3.InterfaceC88517g
            public final void accept(EGResult<ShoppingPathPrimers> it) {
                PropertySearchCriteriaInput searchCriteriaWithUpdatedDate;
                ArrayList arrayList;
                List<FlightNaturalKey> flights;
                ShoppingPathPrimers.CrossSellProductPrimers crossSellProductPrimers;
                PropertyNaturalKey propertyNaturalKey;
                PackagesErrorAction buttonAction;
                Intrinsics.checkNotNullParameter(it, "it");
                if (!(it instanceof EGResult.Success)) {
                    if (it instanceof EGResult.Loading) {
                        PackagesUDPFragmentViewModelImpl.this.startUDPPerformanceTracker();
                        return;
                    } else {
                        PackagesUDPFragmentViewModelImpl.showErrorScreen$default(PackagesUDPFragmentViewModelImpl.this, null, 1, null);
                        PackagesUDPFragmentViewModelImpl.this.isLoadingFirstTime = true;
                        return;
                    }
                }
                EGResult.Success success = (EGResult.Success) it;
                if (((ShoppingPathPrimers) success.getData()).getPrimersError() != null) {
                    PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl = PackagesUDPFragmentViewModelImpl.this;
                    PrimersError primersError = ((ShoppingPathPrimers) success.getData()).getPrimersError();
                    String icon = primersError != null ? primersError.getIcon() : null;
                    String str = icon == null ? "" : icon;
                    PrimersError primersError2 = ((ShoppingPathPrimers) success.getData()).getPrimersError();
                    if (primersError2 == null || (buttonAction = primersError2.getButtonAction()) == null) {
                        buttonAction = PackagesErrorAction.GO_TO_SEARCH;
                    }
                    PackagesErrorAction packagesErrorAction = buttonAction;
                    PrimersError primersError3 = ((ShoppingPathPrimers) success.getData()).getPrimersError();
                    String heading = primersError3 != null ? primersError3.getHeading() : null;
                    String str2 = heading == null ? "" : heading;
                    PrimersError primersError4 = ((ShoppingPathPrimers) success.getData()).getPrimersError();
                    String buttonText = primersError4 != null ? primersError4.getButtonText() : null;
                    String str3 = buttonText == null ? "" : buttonText;
                    PrimersError primersError5 = ((ShoppingPathPrimers) success.getData()).getPrimersError();
                    String subtext = primersError5 != null ? primersError5.getSubtext() : null;
                    PrimersError primersError6 = ((ShoppingPathPrimers) success.getData()).getPrimersError();
                    String linkName = primersError6 != null ? primersError6.getLinkName() : null;
                    PrimersError primersError7 = ((ShoppingPathPrimers) success.getData()).getPrimersError();
                    packagesUDPFragmentViewModelImpl.showErrorScreen(new PackagesErrorData(str, str2, subtext, str3, null, linkName, primersError7 != null ? primersError7.getReferrerId() : null, C41077t.m123590j(), packagesErrorAction));
                } else {
                    if (PackagesUDPFragmentViewModelImpl.this.isPackageDetailQuerySplitEnabled() && PackagesUDPFragmentViewModelImpl.this.isUDPPerformanceImprovementEnabled()) {
                        PackagesUDPFragmentViewModelImpl.this.handleProductTitles((ShoppingPathPrimers) success.getData());
                        PackagesUDPFragmentViewModelImpl.this.makePackagesDetailSplitCall((ShoppingPathPrimers) success.getData());
                        PackagesUDPFragmentViewModelImpl.this.makePackagesPriceDetailCall((ShoppingPathPrimers) success.getData());
                        PackagesUDPFragmentViewModelImpl.this.makePackageDetailsOneKeyCall((ShoppingPathPrimers) success.getData());
                    } else {
                        PackagesUDPFragmentViewModelImpl.this.makePackagesDetailCall((ShoppingPathPrimers) success.getData());
                    }
                    PackagesUDPFragmentViewModelImpl.this.makeStepIndicatorCall(((ShoppingPathPrimers) success.getData()).getStepIndicatorMultiSessionId(), stepIndicatorRepository, stepIndicatorAdapter);
                    if (TnLEvaluator.DefaultImpls.isVariant$default(PackagesUDPFragmentViewModelImpl.this.tnLEvaluator, TnLMVTValue.PACKAGES_SAVE_NATIVE, false, 2, null)) {
                        PackagesUDPFragmentViewModelImpl.this.makeTripSaveItemCall((ShoppingPathPrimers) success.getData());
                    }
                    if (TnLEvaluator.DefaultImpls.isVariant$default(PackagesUDPFragmentViewModelImpl.this.tnLEvaluator, TnLMVTValue.PACKAGES_TRAVELER_MISMATCH_ERROR_HANDLING, false, 2, null)) {
                        PackagesUDPFragmentViewModelImpl.this.validateTravelerMismatch((ShoppingPathPrimers) success.getData());
                    }
                    String sessionId = ((ShoppingPathPrimers) success.getData()).getSessionId();
                    if (sessionId != null) {
                        PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl2 = PackagesUDPFragmentViewModelImpl.this;
                        packagesUDPFragmentViewModelImpl2.setUdpSessionCache(new MultiItemSessionInfo(sessionId, "FLIGHT_HOTEL"));
                        if (packagesUDPFragmentViewModelImpl2.isLoadingFirstTime) {
                            packagesUDPFragmentViewModelImpl2.udpInitialSessionId = sessionId;
                        }
                    }
                    PackagesUDPFragmentViewModelImpl.this.packagesSharedViewModel.getSearchHandler().setUDPScreenShown(true);
                    PackagesUDPFragmentViewModelImpl.this.updateCachedGTData((ShoppingPathPrimers) success.getData());
                    PackagesUDPFragmentViewModelImpl.this.updateLXCachedOfferData((ShoppingPathPrimers) success.getData());
                    PackagesUDPFragmentViewModelImpl.this._flightCardState.setValue(PackagesUDPFragmentViewModelImpl.this.getFlightCardData((ShoppingPathPrimers) success.getData()));
                    C78332b<LodgingCardInput> lodgingShoppingPathPrimersReceived = PackagesUDPFragmentViewModelImpl.this.getLodgingShoppingPathPrimersReceived();
                    LodgingCardInput lodgingCardInput = PackagesUDPFragmentViewModelImpl.this.getLodgingCardInput((ShoppingPathPrimers) success.getData());
                    PropertySearchCriteriaInput propertySearchCriteriaInput = lodgingCardInput.getPropertySearchCriteriaInput();
                    if (propertySearchCriteriaInput != null) {
                        PackagesGraphQLExtensions packagesGraphQLExtensions = PackagesGraphQLExtensions.INSTANCE;
                        ShoppingPathPrimers.PropertyPrimers propertyPrimers = ((ShoppingPathPrimers) success.getData()).getPropertyPrimers();
                        searchCriteriaWithUpdatedDate = packagesGraphQLExtensions.toSearchCriteriaWithUpdatedDate(propertySearchCriteriaInput, (propertyPrimers == null || (propertyNaturalKey = propertyPrimers.getPropertyNaturalKey()) == null) ? null : packagesGraphQLExtensions.toPropertyNaturalKeyInput(propertyNaturalKey));
                    } else {
                        searchCriteriaWithUpdatedDate = null;
                    }
                    lodgingShoppingPathPrimersReceived.onNext(LodgingCardInput.copy$default(lodgingCardInput, searchCriteriaWithUpdatedDate, null, null, null, 14, null));
                    if (PackagesUDPFragmentViewModelImpl.this.isSharedUIGTCarouselEnabled()) {
                        PackagesUDPFragmentViewModelImpl.this._gtCarouselState.setValue(PackagesUDPFragmentViewModelImpl.this.getGTCarouselData((ShoppingPathPrimers) success.getData()));
                        PackagesUDPFragmentViewModelImpl.this._gtMessagingCardState.setValue(PackagesUDPFragmentViewModelImpl.this.getGTMessagingCardData((ShoppingPathPrimers) success.getData()));
                    }
                    if (PackagesUDPFragmentViewModelImpl.this.showLXCarouselInUDP()) {
                        List<ShoppingPathPrimers.CrossSellProductPrimers> crossSellPrimer = ((ShoppingPathPrimers) success.getData()).getCrossSellPrimer();
                        if (crossSellPrimer != null && (crossSellProductPrimers = (ShoppingPathPrimers.CrossSellProductPrimers) CollectionsKt.m123306I0(crossSellPrimer)) != null) {
                            PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl3 = PackagesUDPFragmentViewModelImpl.this;
                            Integer adults = crossSellProductPrimers.getAdults();
                            int iIntValue = adults != null ? adults.intValue() : 0;
                            List<Integer> childAges = crossSellProductPrimers.getChildAges();
                            if (childAges == null) {
                                childAges = C41063f.m123527n();
                            }
                            packagesUDPFragmentViewModelImpl3.lxTravelerInput = new ActivityXsellTravelerInfoInput(iIntValue, childAges);
                        }
                        PackagesUDPFragmentViewModelImpl.this._lxCarouselState.setValue(PackagesUDPFragmentViewModelImpl.this.getLXSearchData());
                    }
                    PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl4 = PackagesUDPFragmentViewModelImpl.this;
                    ShoppingPathPrimers.PropertyPrimers propertyPrimers2 = ((ShoppingPathPrimers) success.getData()).getPropertyPrimers();
                    packagesUDPFragmentViewModelImpl4.setLodgingErrorCardData(propertyPrimers2 != null ? propertyPrimers2.getFallbackErrorCard() : null);
                    PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl5 = PackagesUDPFragmentViewModelImpl.this;
                    ShoppingPathPrimers.FlightPrimers flightPrimers = ((ShoppingPathPrimers) success.getData()).getFlightPrimers();
                    packagesUDPFragmentViewModelImpl5.setDefaultFlightComponentErrorData(flightPrimers != null ? flightPrimers.getModuleFallbackError() : null);
                    PackagesUDPFragmentViewModelImpl.this.prepareSeatAncillaryData((ShoppingPathPrimers) success.getData());
                    PackagesUDPFragmentViewModelImpl.this.prepareBagAncillaryData((ShoppingPathPrimers) success.getData());
                    List<ShoppingPathPrimers.ShoppedProducts> pricingDetailsPrimers = ((ShoppingPathPrimers) success.getData()).getPricingDetailsPrimers();
                    if (pricingDetailsPrimers != null) {
                        List<ShoppingPathPrimers.ShoppedProducts> list = pricingDetailsPrimers;
                        PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl6 = PackagesUDPFragmentViewModelImpl.this;
                        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
                        Iterator<T> it4 = list.iterator();
                        while (it4.hasNext()) {
                            ShoppingPathPrimers.ShoppedProducts.MultiItemProducts products = ((ShoppingPathPrimers.ShoppedProducts) it4.next()).getProducts();
                            if (products == null || (flights = products.getFlights()) == null) {
                                arrayList = null;
                            } else {
                                List<FlightNaturalKey> list2 = flights;
                                arrayList = new ArrayList(C41064g.m123540y(list2, 10));
                                for (FlightNaturalKey flightNaturalKey : list2) {
                                    String ancillaryId = packagesUDPFragmentViewModelImpl6.getFlightsSeatDataHandler().getAncillaryId();
                                    if (ancillaryId == null) {
                                        ancillaryId = packagesUDPFragmentViewModelImpl6.getFlightsBaggageDataHandler().getAncillaryId();
                                    }
                                    flightNaturalKey.setAncillaryId(ancillaryId);
                                    arrayList.add(Unit.f159932a);
                                }
                            }
                            arrayList2.add(arrayList);
                        }
                    }
                    if (PackagesUDPFragmentViewModelImpl.this.getShowShare() || PackagesUDPFragmentViewModelImpl.this.getShowSocialShareButton()) {
                        PackagesUDPFragmentViewModelImpl.this.getNewGrowthViewModel().shareData(PackagesUDPFragmentViewModelImpl.this.getSharedHelperData().getSharedData(PackagesUDPFragmentViewModelImpl.this.brandNameSource.getBrandName(), PackagesUDPFragmentViewModelImpl.this.packagesSharedViewModel, (ShoppingPathPrimers) success.getData()));
                    }
                }
                PackagesUDPFragmentViewModelImpl.this.isLoadingFirstTime = false;
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, getCompositeDisposable());
        subscribeToChangeHotelSubject();
        InterfaceC83962c interfaceC83962cSubscribe3 = getCommunicateCheckoutStateSubject().filter(new InterfaceC88527q() { // from class: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.6
            @Override // zs3.InterfaceC88527q
            public final boolean test(EGResult<PrepareCheckoutData> eGResult) {
                return eGResult.getData() != null;
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.7
            @Override // zs3.InterfaceC88517g
            public final void accept(EGResult<PrepareCheckoutData> eGResult) {
                Map map = PackagesUDPFragmentViewModelImpl.this.extensions;
                Component.UDPPrepareCheckout uDPPrepareCheckout = Component.UDPPrepareCheckout.INSTANCE;
                PrepareCheckoutData data = eGResult.getData();
                map.put(uDPPrepareCheckout, data != null ? data.getExtensions() : null);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, getCompositeDisposable());
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C169258(null), 3, null);
        this.isFlightDetailsLinkTnlEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.packages.udp.i2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(PackagesUDPFragmentViewModelImpl.isFlightDetailsLinkTnlEnabled_delegate$lambda$73(this.f53945d));
            }
        });
    }

    private final void callBaggageAncillaryDetailsData() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C169261(getAncillaryDataQueryParams(p01.f197415h, this.flightsBaggageDataHandler), null), 3, null);
    }

    private final void callSeatMapAncillaryDetailsData() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C169271(getAncillaryDataQueryParams(p01.f197417j, this.flightsSeatDataHandler), null), 3, null);
    }

    private final LodgingChangeRoomInput createLodgingChangeRoomInput() {
        return new LodgingChangeRoomInput(this.infoSiteWidgetManager.shouldShowPriceDetails(), false, true, null, true, false, TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null), true, true, true, TnLEvaluator.DefaultImpls.isControl$default(this.tnLEvaluator, TnLMVTValue.LEGACY_FALLBACK_DEPRECATED_ON_SUVR, false, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emitPriceSummaryErrorData(CheckoutButtonPrimers checkoutButtonPrimers) {
        this._packageNewLoaderProgress.setValue(new AbstractC76863d.Success(Unit.f159932a, false, null, null, 14, null));
        if (checkoutButtonPrimers != null) {
            this.bottomPriceSummarySubject.onNext(new BottomPriceSummaryData.BottomPriceErrorSummary(null, null, checkoutButtonPrimers, 3, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fireUdpPageLoadTracking(EGResult.Success<C46469e<PackageDetailsQuery.Data>> response) {
        Map<String, ? extends Object> extension;
        PackageDetailsQuery.FlightsDetail flightsDetail;
        PackagesFlightsInformationResponse packagesFlightsInformationResponse;
        this.packageUDPTrackingV2.trackPageLoadEvent(true);
        PackageDetailsQuery.Data data = (PackageDetailsQuery.Data) response.getData().data;
        if (((data == null || (flightsDetail = data.getFlightsDetail()) == null || (packagesFlightsInformationResponse = flightsDetail.getPackagesFlightsInformationResponse()) == null) ? null : packagesFlightsInformationResponse.getServerErrorMessaging()) == null && (extension = this.extensionProvider.getExtension(Component.UDPPackageDetail.INSTANCE)) != null) {
            this.udpPageLoadTracking.trackUdpPageLoad(extension);
        }
    }

    private final FlightsAncillaryCriteriaInput getAncillaryDataQueryParams(p01 ancillaryType, FlightsAncillaryDataHandler ancillaryDataHandler) {
        String journeyContinuationId = ancillaryDataHandler.getJourneyContinuationId();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(ancillaryDataHandler.getSelectedOfferToken());
        return new FlightsAncillaryCriteriaInput(null, companion.m146519c(ancillaryDataHandler.getAncillaryId()), null, companion.m146518b(EnumC51946zk.f207678g), ancillaryType, null, companion.m146518b(ancillaryDataHandler.getFlightsDetailComponentCriteria()), journeyContinuationId, abstractC46506w0M146519c, 37, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BottomPriceSummaryData.BottomPriceSummary getBottomPriceSummaryData(MishopUIPriceDetailViewFragment.OnMishopUIPriceDetailViewSuccess priceDetailView, CheckoutButtonPrimers checkoutButtonPrimers) {
        MishopUINonFullscreenDialog mishopUINonFullscreenDialog;
        MishopUINonFullscreenDialog.Content content;
        List<MishopUINonFullscreenDialog.Element> listM265068a;
        MishopUINonFullscreenDialog.Element element;
        MishopUINonFullscreenDialog.OnMishopUIStrikeThroughPriceDisclaimer onMishopUIStrikeThroughPriceDisclaimer;
        MishopUINonFullscreenDialog.Text text;
        MishopUIText mishopUIText;
        MishopUIDialogTrigger.Analytics1 analytics;
        MishopUINonFullscreenDialog mishopUINonFullscreenDialog2;
        MishopUINonFullscreenDialog.Trigger trigger;
        MishopUIDialogTrigger mishopUIDialogTrigger;
        MishopUIDialogTrigger.OnMishopUIDialogPriceLockupTrigger onMishopUIDialogPriceLockupTrigger;
        MishopUIDialogTrigger.PriceLockup priceLockup;
        MishopUIInstallmentPlan mishopUIInstallmentPlan;
        MishopUIPriceDetailViewFragment.PriceSummary priceSummary = priceDetailView.getPricePresentationAndSummary().getPriceSummary();
        MishopUIPriceDetailViewFragment.InstallmentPlan installmentPlan = priceDetailView.getInstallmentPlan();
        String text2 = null;
        String totalPrice = (installmentPlan == null || (mishopUIInstallmentPlan = installmentPlan.getMishopUIInstallmentPlan()) == null) ? null : mishopUIInstallmentPlan.getTotalPrice();
        MishopUIPriceDetailViewFragment.ReassuranceCard reassuranceCard = priceDetailView.getReassuranceCard();
        PricePresentationDialogData pricePresentationDialogData = PackagesUdpExtensions.INSTANCE.toPricePresentationDialogData(priceDetailView.getPricePresentationAndSummary().getPricePresentationDialog().getMishopUIFullscreenDialog(), this.pricePresentationFactory, totalPrice, reassuranceCard != null ? reassuranceCard.getEgdsStandardMessagingCard() : null);
        MishopUIDialogTrigger.OnMishopUIDialogLinkTrigger onMishopUIDialogLinkTrigger = priceDetailView.getPricePresentationAndSummary().getPricePresentationDialog().getMishopUIFullscreenDialog().getTrigger().getMishopUIDialogTrigger().getOnMishopUIDialogLinkTrigger();
        setCheckoutButtonPrimers(priceDetailView, checkoutButtonPrimers);
        String text3 = priceSummary.getTitle().getMishopUIText().getText();
        String text4 = priceSummary.getDisplayPrice().getMishopUIText().getText();
        MishopUIPriceDetailViewFragment.StrikeThroughPriceDialog strikeThroughPriceDialog = priceSummary.getStrikeThroughPriceDialog();
        String strikeThroughPrice = (strikeThroughPriceDialog == null || (mishopUINonFullscreenDialog2 = strikeThroughPriceDialog.getMishopUINonFullscreenDialog()) == null || (trigger = mishopUINonFullscreenDialog2.getTrigger()) == null || (mishopUIDialogTrigger = trigger.getMishopUIDialogTrigger()) == null || (onMishopUIDialogPriceLockupTrigger = mishopUIDialogTrigger.getOnMishopUIDialogPriceLockupTrigger()) == null || (priceLockup = onMishopUIDialogPriceLockupTrigger.getPriceLockup()) == null) ? null : priceLockup.getStrikeThroughPrice();
        String label = onMishopUIDialogLinkTrigger != null ? onMishopUIDialogLinkTrigger.getLabel() : null;
        if (label == null) {
            label = "";
        }
        String str = label;
        ClickAnalytics clickAnalytics = com.expedia.packages.udp.extensions.PackagesUdpExtensions.INSTANCE.toClickAnalytics((onMishopUIDialogLinkTrigger == null || (analytics = onMishopUIDialogLinkTrigger.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
        MishopUIPriceDetailViewFragment.StrikeThroughPriceDialog strikeThroughPriceDialog2 = priceSummary.getStrikeThroughPriceDialog();
        if (strikeThroughPriceDialog2 != null && (mishopUINonFullscreenDialog = strikeThroughPriceDialog2.getMishopUINonFullscreenDialog()) != null && (content = mishopUINonFullscreenDialog.getContent()) != null && (listM265068a = content.m265068a()) != null && (element = (MishopUINonFullscreenDialog.Element) CollectionsKt.firstOrNull(listM265068a)) != null && (onMishopUIStrikeThroughPriceDisclaimer = element.getOnMishopUIStrikeThroughPriceDisclaimer()) != null && (text = onMishopUIStrikeThroughPriceDisclaimer.getText()) != null && (mishopUIText = text.getMishopUIText()) != null) {
            text2 = mishopUIText.getText();
        }
        return new BottomPriceSummaryData.BottomPriceSummary(text3, text4, strikeThroughPrice, str, checkoutButtonPrimers, pricePresentationDialogData, clickAnalytics, String.valueOf(text2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FlightCardInput getFlightCardData(ShoppingPathPrimers shoppingPathPrimers) {
        FlightNaturalKey naturalKey;
        String sessionId = shoppingPathPrimers.getSessionId();
        if (sessionId == null) {
            sessionId = "";
        }
        ShoppingContextInput shoppingContextInput = new ShoppingContextInput(new AbstractC46506w0.Present(new MultiItemContextInput(sessionId, PackagesSearchUtilsKt.toGraphQlPackageType(this.packagesSharedViewModel.getPackageSearchParams().getPackageType()), null, 4, null)));
        FlightsDetailComponentsCriteriaInput flightsDetailComponentCriteria = PackagesUdpExtensions.INSTANCE.getFlightsDetailComponentCriteria(shoppingPathPrimers);
        ShoppingPathPrimers.FlightPrimers flightPrimers = shoppingPathPrimers.getFlightPrimers();
        FlightNaturalKeyInput flightNaturalKeyInput = (flightPrimers == null || (naturalKey = flightPrimers.getNaturalKey()) == null) ? null : PackagesGraphQLExtensions.INSTANCE.toFlightNaturalKeyInput(naturalKey);
        String sessionId2 = shoppingPathPrimers.getSessionId();
        return new FlightCardInput(flightsDetailComponentCriteria, shoppingContextInput, flightNaturalKeyInput, sessionId2 != null ? sessionId2 : "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GTCarouselInput getGTCarouselData(ShoppingPathPrimers data) {
        PropertyNaturalKey propertyNaturalKey;
        PackageSearchParams packageSearchParams = this.packagesSharedViewModel.getPackageSearchParams();
        CalendarRules calendarRules = this.calendarRules;
        ShoppingPathPrimers.PropertyPrimers propertyPrimers = data.getPropertyPrimers();
        return new GTCarouselInput(PackageSearchParamsUtilsKt.toGTProductShoppingCriteriaInput(packageSearchParams, calendarRules, null, (propertyPrimers == null || (propertyNaturalKey = propertyPrimers.getPropertyNaturalKey()) == null) ? null : propertyNaturalKey.getPropertyId(), Util.toImmutableList(this.udpCachedGTOfferToken)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GTMessagingCardInput getGTMessagingCardData(ShoppingPathPrimers data) {
        PropertyNaturalKey propertyNaturalKey;
        ShoppingPathPrimers.FlightPrimers.DetailsCriteria detailsCriteria;
        List<ShoppingPathPrimers.FlightPrimers.JourneyCriteria> journeyCriteria;
        ShoppingPathPrimers.FlightPrimers.JourneyCriteria journeyCriteria2;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        ShoppingPathPrimers.FlightPrimers flightPrimers = data.getFlightPrimers();
        String propertyId = null;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c((flightPrimers == null || (detailsCriteria = flightPrimers.getDetailsCriteria()) == null || (journeyCriteria = detailsCriteria.getJourneyCriteria()) == null || (journeyCriteria2 = (ShoppingPathPrimers.FlightPrimers.JourneyCriteria) CollectionsKt.firstOrNull(journeyCriteria)) == null) ? null : journeyCriteria2.getDestination());
        ShoppingPathPrimers.PropertyPrimers propertyPrimers = data.getPropertyPrimers();
        if (propertyPrimers != null && (propertyNaturalKey = propertyPrimers.getPropertyNaturalKey()) != null) {
            propertyId = propertyNaturalKey.getPropertyId();
        }
        return new GTMessagingCardInput(new PackageUIMessagingCardInputsInput(abstractC46506w0M146519c, companion.m146519c(propertyId)));
    }

    private final NotificationOptionalContextJourneyCriteriaInput getJourneyCriteria(SuggestionV4 destination, LocalDate date) {
        DateInput dateInput = ActivitySearchFormUtilsKt.toDateInput(date);
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new NotificationOptionalContextJourneyCriteriaInput(null, companion.m146519c(new DateRangeInput(dateInput, dateInput)), companion.m146519c(new NotificationOptionalContextJourneyCriteriaLocationInput(null, null, companion.m146519c(destination != null ? destination.gaiaId : null), 3, null)), null, null, null, null, null, null, 505, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<String> getKeyComponents() {
        return this.packagesUDPKeyComponents.getComponentsIds();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ActivitiesCarousalInput getLXSearchData() {
        ActivityDateRangeInput activityDateRangeInput;
        DateInput bexDateInput;
        ActivityXsellTravelerInfoInput activityXsellTravelerInfoInput;
        PackageSearchParams packageSearchParams = this.packagesSharedViewModel.getPackageSearchParams();
        LocalDate startDate = packageSearchParams.getStartDate();
        if (startDate != null) {
            LocalDate endDate = packageSearchParams.getEndDate();
            activityDateRangeInput = endDate != null ? new ActivityDateRangeInput(LocalDateGraphQLExtensionKt.toBexDateInput(endDate), LocalDateGraphQLExtensionKt.toBexDateInput(startDate)) : null;
        } else {
            activityDateRangeInput = null;
        }
        ActivityDestinationInput activityDestinationInput = new ActivityDestinationInput(null, null, null, AbstractC46506w0.INSTANCE.m146519c(packageSearchParams.getDestinationId()), null, null, 55, null);
        EnumC36643j enumC36643j = EnumC36643j.f140747e;
        List immutableList = Util.toImmutableList(this.udpCachedLXOfferToken);
        LocalDate startDate2 = packageSearchParams.getStartDate();
        if (startDate2 == null || (bexDateInput = LocalDateGraphQLExtensionKt.toBexDateInput(startDate2)) == null) {
            LocalDate localDateNow = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
            bexDateInput = LocalDateGraphQLExtensionKt.toBexDateInput(localDateNow);
        }
        DateInput dateInput = bexDateInput;
        ActivityXsellTravelerInfoInput activityXsellTravelerInfoInput2 = this.lxTravelerInput;
        if (activityXsellTravelerInfoInput2 == null) {
            activityXsellTravelerInfoInput = null;
        } else if (activityXsellTravelerInfoInput2 == null) {
            Intrinsics.m123828w("lxTravelerInput");
            activityXsellTravelerInfoInput = null;
        } else {
            activityXsellTravelerInfoInput = activityXsellTravelerInfoInput2;
        }
        return new ActivitiesCarousalInput(activityDateRangeInput, activityDestinationInput, immutableList, enumC36643j, dateInput, activityXsellTravelerInfoInput);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LodgingCardInput getLodgingCardInput(ShoppingPathPrimers shoppingPathPrimers) {
        MultiItemSearchContextInput multiItemSearchContextInput = multiItemSearchContextInput();
        String sessionId = shoppingPathPrimers.getSessionId();
        if (sessionId == null) {
            sessionId = "";
        }
        ak2 packageType = shoppingPathPrimers.getPackageType();
        if (packageType == null) {
            packageType = ak2.f187879h;
        }
        ShoppingContextInput shoppingContextInput = new ShoppingContextInput(new AbstractC46506w0.Present(new MultiItemContextInput(sessionId, packageType, null, 4, null)));
        List<PropertySearchCriteriaInput> listM146515a = multiItemSearchContextInput.m154352c().m146515a();
        return new LodgingCardInput(listM146515a != null ? (PropertySearchCriteriaInput) CollectionsKt.firstOrNull(listM146515a) : null, shoppingContextInput, shoppingPathPrimers, createLodgingChangeRoomInput());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ScreenId getScreenId() {
        return ScreenId.PACKAGES_UDP;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PackageUDPHelper getSharedHelperData() {
        return (PackageUDPHelper) this.sharedHelperData.getValue();
    }

    private final String getSubtitle(PackageSearchParams params, LocalDate endDate) {
        PackageUtil packageUtil = PackageUtil.INSTANCE;
        StringSource stringSource = this.stringSource;
        LocalDate startDate = params.getStartDate();
        if (startDate == null) {
            startDate = LocalDate.now();
        }
        LocalDate localDate = startDate;
        Intrinsics.m123812g(localDate);
        return packageUtil.packageTravelDatesWithTravelersAndRooms(stringSource, localDate, endDate, params.getNumberOfRoomsForMultiRoom(), params.getGuests());
    }

    private final void handleAddToPackage(String sessionId, CallBackMessage callBackMessage, List<CarNaturalKeyInput> cars, List<ActivityNaturalKeyInput> activities, List<GroundTransfersNaturalKeyInput> groundTransfers) {
        getRoutineJobs().add(C84086k.m264625d(C4089e1.m18680a(this), null, null, new C16915x8f915258(null, this, sessionId, cars, activities, groundTransfers, this, callBackMessage), 3, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void handleAddToPackage$default(PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl, String str, CallBackMessage callBackMessage, List list, List list2, List list3, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            callBackMessage = null;
        }
        if ((i14 & 4) != 0) {
            list = null;
        }
        if ((i14 & 8) != 0) {
            list2 = null;
        }
        if ((i14 & 16) != 0) {
            list3 = null;
        }
        packagesUDPFragmentViewModelImpl.handleAddToPackage(str, callBackMessage, list, list2, list3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleProductTitles(ShoppingPathPrimers shoppingPathPrimers) {
        List<String> secondaries;
        ShoppingPathPrimers.FlightPrimers flightPrimers = shoppingPathPrimers.getFlightPrimers();
        String str = null;
        String primaryHeading = flightPrimers != null ? flightPrimers.getPrimaryHeading() : null;
        ShoppingPathPrimers.FlightPrimers flightPrimers2 = shoppingPathPrimers.getFlightPrimers();
        this.flightsCardTitle = new Pair<>(primaryHeading, flightPrimers2 != null ? flightPrimers2.getSecondaries() : null);
        C78332b<PackagesUdpHotelDetailsHeader> hotelDetailsHeaderSubject = getHotelDetailsHeaderSubject();
        ShoppingPathPrimers.PropertyPrimers propertyPrimers = shoppingPathPrimers.getPropertyPrimers();
        String primaryHeading2 = propertyPrimers != null ? propertyPrimers.getPrimaryHeading() : null;
        if (primaryHeading2 == null) {
            primaryHeading2 = "";
        }
        ShoppingPathPrimers.PropertyPrimers propertyPrimers2 = shoppingPathPrimers.getPropertyPrimers();
        if (propertyPrimers2 != null && (secondaries = propertyPrimers2.getSecondaries()) != null) {
            str = (String) CollectionsKt.firstOrNull(secondaries);
        }
        hotelDetailsHeaderSubject.onNext(new PackagesUdpHotelDetailsHeader(primaryHeading2, str != null ? str : ""));
    }

    private final void handleRemoveFromPackage(String sessionId, CallBackMessage callBackMessage, List<CarNaturalKeyInput> cars, List<ActivityNaturalKeyInput> activities, List<GroundTransfersNaturalKeyInput> groundTransfers) {
        getRoutineJobs().add(C84086k.m264625d(C4089e1.m18680a(this), null, null, new C16916xcacc6e6e(null, this, sessionId, cars, activities, groundTransfers, this, callBackMessage), 3, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void handleRemoveFromPackage$default(PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl, String str, CallBackMessage callBackMessage, List list, List list2, List list3, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            callBackMessage = null;
        }
        if ((i14 & 4) != 0) {
            list = null;
        }
        if ((i14 & 8) != 0) {
            list2 = null;
        }
        if ((i14 & 16) != 0) {
            list3 = null;
        }
        packagesUDPFragmentViewModelImpl.handleRemoveFromPackage(str, callBackMessage, list, list2, list3);
    }

    private final void invokeSelectProducts(String sessionId, final String priceToken, SelectedProducts selectedProducts) {
        if (selectedProducts != null) {
            InterfaceC83962c interfaceC83962cSubscribe = this.packagesSharedViewModel.selectProducts(null, sessionId, priceToken, selectedProducts).subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.invokeSelectProducts.1
                @Override // zs3.InterfaceC88517g
                public final void accept(EGResult<MultiItemSessionData> response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                    if (response instanceof EGResult.Success) {
                        EGResult.Success success = (EGResult.Success) response;
                        if (((MultiItemSessionData) success.getData()).getErrorData() == null) {
                            MultiItemSessionInfo sessionInfo = ((MultiItemSessionData) success.getData()).getSessionInfo();
                            String sessionId2 = sessionInfo != null ? sessionInfo.getSessionId() : null;
                            if (sessionId2 == null) {
                                sessionId2 = "";
                            }
                            MultiItemSessionInfo sessionInfo2 = ((MultiItemSessionData) success.getData()).getSessionInfo();
                            if (sessionInfo2 != null) {
                                PackagesUDPFragmentViewModelImpl.this.setUdpSessionCache(sessionInfo2);
                            }
                            PackagesUDPFragmentViewModelImpl.this.packagesSharedViewModel.primers(sessionId2, priceToken);
                        }
                    }
                }
            });
            Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isFlightDetailsLinkTnlEnabled_delegate$lambda$73(PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl) {
        return TnLEvaluator.DefaultImpls.isVariant$default(packagesUDPFragmentViewModelImpl.tnLEvaluator, TnLMVTValue.PACKAGES_NEW_FLIGHTS_DETAILS_CARD_TEST, false, 2, null);
    }

    private final boolean isFlightTravelerValid(List<TravelerDetail> selectedFlightTravelers, List<TravelerDetail> flightContextTravelers) {
        return selectedFlightTravelers.size() == flightContextTravelers.size() && selectedFlightTravelers.containsAll(flightContextTravelers);
    }

    private final boolean isHotelAndFlightSelectedTravelersValid(List<PropertyRoom> selectedHotelRooms, List<TravelerDetail> flightTravelers) {
        List<PropertyRoom> list = selectedHotelRooms;
        Iterator<T> it = list.iterator();
        int numberOfAdults = 0;
        while (it.hasNext()) {
            numberOfAdults += ((PropertyRoom) it.next()).getNumberOfAdults();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it4 = list.iterator();
        while (it4.hasNext()) {
            C41068k.m123544E(arrayList, ((PropertyRoom) it4.next()).getChildAges());
        }
        return flightTravelers.size() == numberOfAdults + arrayList.size();
    }

    private final boolean isHotelTravelerValid(List<PropertyRoom> selectedHotelRooms, List<PropertyRoom> searchContextRooms) {
        return selectedHotelRooms.size() == searchContextRooms.size() && selectedHotelRooms.containsAll(searchContextRooms);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isInterstitialAdEnabled_delegate$lambda$4(PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl) {
        return TnLEvaluator.DefaultImpls.isVariant$default(packagesUDPFragmentViewModelImpl.tnLEvaluator, TnLMVTValue.PACKAGES_ENABLE_INTERSTITIAL_ADS, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isPackageDetailQuerySplitEnabled_delegate$lambda$2(PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl) {
        return packagesUDPFragmentViewModelImpl.tnLEvaluator.isVariant(TnLMVTValue.PACKAGES_UDP_PACKAGE_DETAIL_QUERY_SPLIT_EXPERIENCE, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isUDPPerformanceImprovementEnabled_delegate$lambda$5(PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl) {
        return packagesUDPFragmentViewModelImpl.tnLEvaluator.isVariantOne(TnLMVTValue.PACKAGES_UDP_PERFORMANCE_IMPROVEMENT, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void makePackageDetailsOneKeyCall(ShoppingPathPrimers shoppingPathPrimers) {
        String flightsPriceToken = this.packagesSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getFlightsPriceToken();
        if (TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null)) {
            InterfaceC83962c interfaceC83962cSubscribe = this.packagesDetailRepository.packageDetailsOneKeyBanner(shoppingPathPrimers, flightsPriceToken).doOnSubscribe(new InterfaceC88517g() { // from class: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.makePackageDetailsOneKeyCall.1
                @Override // zs3.InterfaceC88517g
                public final void accept(InterfaceC83962c it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    PackagesUDPFragmentViewModelImpl.this._oneKeyState.setValue(OneKeyLoyaltyCardState.Loading.INSTANCE);
                }
            }).doOnError(new InterfaceC88517g() { // from class: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.makePackageDetailsOneKeyCall.2
                @Override // zs3.InterfaceC88517g
                public final void accept(Throwable it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    PackagesUDPFragmentViewModelImpl.this._oneKeyState.setValue(OneKeyLoyaltyCardState.Empty.INSTANCE);
                }
            }).subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.makePackageDetailsOneKeyCall.3
                @Override // zs3.InterfaceC88517g
                public final void accept(EGResult<C46469e<PackageDetailsOneKeyBannerQuery.Data>> response) {
                    PackageDetailsOneKeyBannerQuery.PackageDetails packageDetails;
                    PackageDetailsOneKeyBannerQuery.OneKeyBanner oneKeyBanner;
                    Intrinsics.checkNotNullParameter(response, "response");
                    if (!(response instanceof EGResult.Success)) {
                        if (response instanceof EGResult.Error) {
                            PackagesUDPFragmentViewModelImpl.this._oneKeyState.setValue(OneKeyLoyaltyCardState.Empty.INSTANCE);
                        }
                    } else {
                        PackageDetailsOneKeyBannerQuery.Data data = (PackageDetailsOneKeyBannerQuery.Data) ((C46469e) ((EGResult.Success) response).getData()).data;
                        OneKeyStandardMessagingCard oneKeyStandardMessagingCard = (data == null || (packageDetails = data.getPackageDetails()) == null || (oneKeyBanner = packageDetails.getOneKeyBanner()) == null) ? null : oneKeyBanner.getOneKeyStandardMessagingCard();
                        if (oneKeyStandardMessagingCard == null) {
                            PackagesUDPFragmentViewModelImpl.this._oneKeyState.setValue(OneKeyLoyaltyCardState.Empty.INSTANCE);
                        } else {
                            PackagesUDPFragmentViewModelImpl.this._oneKeyState.setValue(new OneKeyLoyaltyCardState.Loaded(oneKeyStandardMessagingCard));
                        }
                    }
                }
            });
            Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void makePackagesDetailCall(final ShoppingPathPrimers shoppingPathPrimers) {
        if (TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null)) {
            this._oneKeyState.setValue(OneKeyLoyaltyCardState.Loading.INSTANCE);
        }
        InterfaceC83962c interfaceC83962cSubscribe = this.packagesDetailRepository.packagesDetail(shoppingPathPrimers, this.packagesSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getFlightsPriceToken(), false).doOnComplete(new InterfaceC88511a() { // from class: com.expedia.packages.udp.a2
            @Override // zs3.InterfaceC88511a
            public final void run() {
                this.f53894d.stopUDPPerformanceTracker();
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.makePackagesDetailCall.2
            @Override // zs3.InterfaceC88517g
            public final void accept(EGResult<C46469e<PackageDetailsQuery.Data>> response) {
                MishopUIPriceDetailViewFragment mishopUIPriceDetailViewFragment;
                String label;
                MishopUIButton mishopUIButton;
                MishopUIButton.Analytics analytics;
                ClientSideAnalytics clientSideAnalytics;
                MishopUIButton mishopUIButton2;
                MishopUIButton.Analytics analytics2;
                ClientSideAnalytics clientSideAnalytics2;
                MishopUIText mishopUIText;
                MishopUIPriceDetailViewFragment mishopUIPriceDetailViewFragment2;
                MishopUIPriceDetailViewFragment.OnMishopUIPriceDetailViewFailure onMishopUIPriceDetailViewFailure;
                MishopUIPriceDetailViewFragment.Content content;
                Intrinsics.checkNotNullParameter(response, "response");
                CheckoutButtonPrimers checkoutButtonPrimers = shoppingPathPrimers.getCheckoutButtonPrimers();
                if (!(response instanceof EGResult.Success)) {
                    if (checkoutButtonPrimers != null) {
                        this.emitPriceSummaryErrorData(checkoutButtonPrimers);
                        return;
                    }
                    return;
                }
                EGResult.Success success = (EGResult.Success) response;
                this.extensions.put(Component.UDPPackageDetail.INSTANCE, ((C46469e) success.getData()).extensions);
                PackageDetailsQuery.Data data = (PackageDetailsQuery.Data) ((C46469e) success.getData()).data;
                if (data == null) {
                    PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl = this;
                    if (checkoutButtonPrimers != null) {
                        packagesUDPFragmentViewModelImpl.emitPriceSummaryErrorData(checkoutButtonPrimers);
                        return;
                    }
                    return;
                }
                PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl2 = this;
                ShoppingPathPrimers shoppingPathPrimers2 = shoppingPathPrimers;
                PackageDetailsQuery.PriceDetails priceDetails = data.getPackageDetails().getPriceDetails();
                MishopUIEmptyStateErrorElement mishopUIEmptyStateErrorElement = (priceDetails == null || (mishopUIPriceDetailViewFragment2 = priceDetails.getMishopUIPriceDetailViewFragment()) == null || (onMishopUIPriceDetailViewFailure = mishopUIPriceDetailViewFragment2.getOnMishopUIPriceDetailViewFailure()) == null || (content = onMishopUIPriceDetailViewFailure.getContent()) == null) ? null : content.getMishopUIEmptyStateErrorElement();
                if (mishopUIEmptyStateErrorElement != null) {
                    MishopUIExternalLinkButton mishopUIExternalLinkButton = mishopUIEmptyStateErrorElement.getAction().getMishopUIExternalLinkButton();
                    String id4 = mishopUIEmptyStateErrorElement.getIcon().getIcon().getId();
                    String text = mishopUIEmptyStateErrorElement.getPrimary().getText();
                    MishopUIEmptyStateErrorElement.Secondary secondary = (MishopUIEmptyStateErrorElement.Secondary) CollectionsKt.firstOrNull(mishopUIEmptyStateErrorElement.m264936d());
                    String text2 = (secondary == null || (mishopUIText = secondary.getMishopUIText()) == null) ? null : mishopUIText.getText();
                    PackagesErrorAction packagesErrorAction = Intrinsics.m123810e(mishopUIEmptyStateErrorElement.getAction().get__typename(), "RetryMultiItemShoppingAction") ? PackagesErrorAction.RETRY : PackagesErrorAction.GO_TO_SEARCH;
                    if (mishopUIExternalLinkButton == null || (label = mishopUIExternalLinkButton.getLabel()) == null) {
                        label = "";
                    }
                    packagesUDPFragmentViewModelImpl2.showErrorScreen(new PackagesErrorData(id4, text, text2, label, null, (mishopUIExternalLinkButton == null || (mishopUIButton2 = mishopUIExternalLinkButton.getMishopUIButton()) == null || (analytics2 = mishopUIButton2.getAnalytics()) == null || (clientSideAnalytics2 = analytics2.getClientSideAnalytics()) == null) ? null : clientSideAnalytics2.getLinkName(), (mishopUIExternalLinkButton == null || (mishopUIButton = mishopUIExternalLinkButton.getMishopUIButton()) == null || (analytics = mishopUIButton.getAnalytics()) == null || (clientSideAnalytics = analytics.getClientSideAnalytics()) == null) ? null : clientSideAnalytics.getReferrerId(), C41077t.m123590j(), packagesErrorAction));
                }
                PackageDetailsQuery.PriceDetails priceDetails2 = data.getPackageDetails().getPriceDetails();
                MishopUIPriceDetailViewFragment.OnMishopUIPriceDetailViewSuccess onMishopUIPriceDetailViewSuccess = (priceDetails2 == null || (mishopUIPriceDetailViewFragment = priceDetails2.getMishopUIPriceDetailViewFragment()) == null) ? null : mishopUIPriceDetailViewFragment.getOnMishopUIPriceDetailViewSuccess();
                if (TnLEvaluator.DefaultImpls.isVariant$default(packagesUDPFragmentViewModelImpl2.tnLEvaluator, TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null)) {
                    PackageDetailsQuery.OneKeyBanner oneKeyBanner = data.getPackageDetails().getOneKeyBanner();
                    OneKeyStandardMessagingCard oneKeyStandardMessagingCard = oneKeyBanner != null ? oneKeyBanner.getOneKeyStandardMessagingCard() : null;
                    if (oneKeyStandardMessagingCard == null) {
                        packagesUDPFragmentViewModelImpl2._oneKeyState.setValue(OneKeyLoyaltyCardState.Empty.INSTANCE);
                    } else {
                        packagesUDPFragmentViewModelImpl2._oneKeyState.setValue(new OneKeyLoyaltyCardState.Loaded(oneKeyStandardMessagingCard));
                    }
                }
                ShoppingPathPrimers.FlightPrimers flightPrimers = shoppingPathPrimers2.getFlightPrimers();
                String primaryHeading = flightPrimers != null ? flightPrimers.getPrimaryHeading() : null;
                ShoppingPathPrimers.FlightPrimers flightPrimers2 = shoppingPathPrimers2.getFlightPrimers();
                packagesUDPFragmentViewModelImpl2.flightsCardTitle = new Pair(primaryHeading, flightPrimers2 != null ? flightPrimers2.getSecondaries() : null);
                packagesUDPFragmentViewModelImpl2.populateHotelDetailsCard(data.getPackageDetails());
                packagesUDPFragmentViewModelImpl2.populateUDPBanners(data.getFlightsDetail().getPackagesFlightsInformationResponse());
                C78332b<Unit> flightsRateDetailsResponseReceived = packagesUDPFragmentViewModelImpl2.getFlightsRateDetailsResponseReceived();
                Unit unit = Unit.f159932a;
                flightsRateDetailsResponseReceived.onNext(unit);
                if (checkoutButtonPrimers != null && onMishopUIPriceDetailViewSuccess != null) {
                    packagesUDPFragmentViewModelImpl2.updateSeatAncillaryCheckOutDialogData(onMishopUIPriceDetailViewSuccess.m89089b());
                    packagesUDPFragmentViewModelImpl2.getBottomPriceSummarySubject().onNext(packagesUDPFragmentViewModelImpl2.getBottomPriceSummaryData(onMishopUIPriceDetailViewSuccess, checkoutButtonPrimers));
                }
                packagesUDPFragmentViewModelImpl2.fireUdpPageLoadTracking(success);
                packagesUDPFragmentViewModelImpl2._packageNewLoaderProgress.setValue(new AbstractC76863d.Success(unit, false, null, null, 14, null));
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void makePackagesDetailSplitCall(ShoppingPathPrimers shoppingPathPrimers) {
        InterfaceC83962c interfaceC83962cSubscribe = this.packagesDetailRepository.packagesDetail(shoppingPathPrimers, this.packagesSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getFlightsPriceToken(), true).subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.makePackagesDetailSplitCall.1
            @Override // zs3.InterfaceC88517g
            public final void accept(EGResult<C46469e<PackageDetailsQuery.Data>> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                if (!(response instanceof EGResult.Success)) {
                    PackagesUDPFragmentViewModelImpl.showErrorScreen$default(PackagesUDPFragmentViewModelImpl.this, null, 1, null);
                    return;
                }
                EGResult.Success success = (EGResult.Success) response;
                PackagesUDPFragmentViewModelImpl.this.extensions.put(Component.UDPPackageDetail.INSTANCE, ((C46469e) success.getData()).extensions);
                PackageDetailsQuery.Data data = (PackageDetailsQuery.Data) ((C46469e) success.getData()).data;
                if (data == null) {
                    PackagesUDPFragmentViewModelImpl.showErrorScreen$default(PackagesUDPFragmentViewModelImpl.this, null, 1, null);
                    return;
                }
                PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl = PackagesUDPFragmentViewModelImpl.this;
                packagesUDPFragmentViewModelImpl.populateUDPBanners(data.getFlightsDetail().getPackagesFlightsInformationResponse());
                packagesUDPFragmentViewModelImpl.getFlightsRateDetailsResponseReceived().onNext(Unit.f159932a);
                packagesUDPFragmentViewModelImpl.fireUdpPageLoadTracking(success);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void makePackagesPriceDetailCall(final ShoppingPathPrimers shoppingPathPrimers) {
        InterfaceC83962c interfaceC83962cSubscribe = this.packagesDetailRepository.packagesPriceDetails(shoppingPathPrimers, this.packagesSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getFlightsPriceToken()).subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.makePackagesPriceDetailCall.1
            @Override // zs3.InterfaceC88517g
            public final void accept(EGResult<C46469e<PackagesPriceDetailsQuery.Data>> response) {
                String label;
                MishopUIButton mishopUIButton;
                MishopUIButton.Analytics analytics;
                ClientSideAnalytics clientSideAnalytics;
                MishopUIButton mishopUIButton2;
                MishopUIButton.Analytics analytics2;
                ClientSideAnalytics clientSideAnalytics2;
                MishopUIText mishopUIText;
                MishopUIPriceDetailViewFragment.Content content;
                Intrinsics.checkNotNullParameter(response, "response");
                CheckoutButtonPrimers checkoutButtonPrimers = shoppingPathPrimers.getCheckoutButtonPrimers();
                if (!(response instanceof EGResult.Success)) {
                    if (checkoutButtonPrimers != null) {
                        this.emitPriceSummaryErrorData(checkoutButtonPrimers);
                        return;
                    }
                    return;
                }
                PackagesPriceDetailsQuery.Data data = (PackagesPriceDetailsQuery.Data) ((C46469e) ((EGResult.Success) response).getData()).data;
                if (data == null) {
                    PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl = this;
                    if (checkoutButtonPrimers != null) {
                        packagesUDPFragmentViewModelImpl.emitPriceSummaryErrorData(checkoutButtonPrimers);
                        return;
                    }
                    return;
                }
                PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl2 = this;
                MishopUIPriceDetailViewFragment.OnMishopUIPriceDetailViewFailure onMishopUIPriceDetailViewFailure = data.getPackageDetails().getPriceDetails().getMishopUIPriceDetailViewFragment().getOnMishopUIPriceDetailViewFailure();
                String referrerId = null;
                MishopUIEmptyStateErrorElement mishopUIEmptyStateErrorElement = (onMishopUIPriceDetailViewFailure == null || (content = onMishopUIPriceDetailViewFailure.getContent()) == null) ? null : content.getMishopUIEmptyStateErrorElement();
                if (mishopUIEmptyStateErrorElement != null) {
                    MishopUIExternalLinkButton mishopUIExternalLinkButton = mishopUIEmptyStateErrorElement.getAction().getMishopUIExternalLinkButton();
                    String id4 = mishopUIEmptyStateErrorElement.getIcon().getIcon().getId();
                    String text = mishopUIEmptyStateErrorElement.getPrimary().getText();
                    MishopUIEmptyStateErrorElement.Secondary secondary = (MishopUIEmptyStateErrorElement.Secondary) CollectionsKt.firstOrNull(mishopUIEmptyStateErrorElement.m264936d());
                    String text2 = (secondary == null || (mishopUIText = secondary.getMishopUIText()) == null) ? null : mishopUIText.getText();
                    PackagesErrorAction packagesErrorAction = Intrinsics.m123810e(mishopUIEmptyStateErrorElement.getAction().get__typename(), "RetryMultiItemShoppingAction") ? PackagesErrorAction.RETRY : PackagesErrorAction.GO_TO_SEARCH;
                    if (mishopUIExternalLinkButton == null || (label = mishopUIExternalLinkButton.getLabel()) == null) {
                        label = "";
                    }
                    String str = label;
                    String linkName = (mishopUIExternalLinkButton == null || (mishopUIButton2 = mishopUIExternalLinkButton.getMishopUIButton()) == null || (analytics2 = mishopUIButton2.getAnalytics()) == null || (clientSideAnalytics2 = analytics2.getClientSideAnalytics()) == null) ? null : clientSideAnalytics2.getLinkName();
                    if (mishopUIExternalLinkButton != null && (mishopUIButton = mishopUIExternalLinkButton.getMishopUIButton()) != null && (analytics = mishopUIButton.getAnalytics()) != null && (clientSideAnalytics = analytics.getClientSideAnalytics()) != null) {
                        referrerId = clientSideAnalytics.getReferrerId();
                    }
                    packagesUDPFragmentViewModelImpl2.showErrorScreen(new PackagesErrorData(id4, text, text2, str, null, linkName, referrerId, C41077t.m123590j(), packagesErrorAction));
                }
                MishopUIPriceDetailViewFragment.OnMishopUIPriceDetailViewSuccess onMishopUIPriceDetailViewSuccess = data.getPackageDetails().getPriceDetails().getMishopUIPriceDetailViewFragment().getOnMishopUIPriceDetailViewSuccess();
                if (checkoutButtonPrimers != null && onMishopUIPriceDetailViewSuccess != null) {
                    packagesUDPFragmentViewModelImpl2.updateSeatAncillaryCheckOutDialogData(onMishopUIPriceDetailViewSuccess.m89089b());
                    packagesUDPFragmentViewModelImpl2.getBottomPriceSummarySubject().onNext(packagesUDPFragmentViewModelImpl2.getBottomPriceSummaryData(onMishopUIPriceDetailViewSuccess, checkoutButtonPrimers));
                }
                packagesUDPFragmentViewModelImpl2._packageNewLoaderProgress.setValue(new AbstractC76863d.Success(Unit.f159932a, false, null, null, 14, null));
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
    }

    private final void makeProductUpdateCall(String sessionID, String priceToken, List<FlightNaturalKeyInput> flightsInput, ActivityUpdateInput activityInput, CallBackMessage callBackMessage) {
        getRoutineJobs().add(C84086k.m264625d(C4089e1.m18680a(this), null, null, new C16917x97859366(null, this, sessionID, priceToken, flightsInput, activityInput, this, callBackMessage), 3, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void makeProductUpdateCall$default(PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl, String str, String str2, List list, ActivityUpdateInput activityUpdateInput, CallBackMessage callBackMessage, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = null;
        }
        if ((i14 & 4) != 0) {
            list = null;
        }
        if ((i14 & 8) != 0) {
            activityUpdateInput = null;
        }
        if ((i14 & 16) != 0) {
            callBackMessage = null;
        }
        packagesUDPFragmentViewModelImpl.makeProductUpdateCall(str, str2, list, activityUpdateInput, callBackMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void makeStepIndicatorCall(String stepIndicatorMultiSessionId, StepIndicatorRepository stepIndicatorRepository, final StepIndicatorResponseAdapter stepIndicatorAdapter) {
        InterfaceC83962c interfaceC83962cSubscribe = StepIndicatorRepository.DefaultImpls.stepIndicator$default(stepIndicatorRepository, Integer.MAX_VALUE, "App.Packages.FH.RateDetails,P,30", null, AbstractC46506w0.INSTANCE.m146519c(stepIndicatorMultiSessionId), null, null, 52, null).mapOptional(new InterfaceC88525o() { // from class: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.makeStepIndicatorCall.1
            @Override // zs3.InterfaceC88525o
            public final java.util.Optional<? extends StepIndicatorData> apply(Pair<Integer, ? extends EGResult<C46469e<AndroidMultiItemStepIndicatorQuery.Data>>> it) {
                StepIndicatorData mapped$default;
                Intrinsics.checkNotNullParameter(it, "it");
                EGResult<C46469e<AndroidMultiItemStepIndicatorQuery.Data>> eGResultM122971f = it.m122971f();
                PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl = PackagesUDPFragmentViewModelImpl.this;
                StepIndicatorResponseAdapter stepIndicatorResponseAdapter = stepIndicatorAdapter;
                EGResult<C46469e<AndroidMultiItemStepIndicatorQuery.Data>> eGResult = eGResultM122971f;
                if (eGResult instanceof EGResult.Success) {
                    Map map = packagesUDPFragmentViewModelImpl.extensions;
                    Component.StepIndicator stepIndicator = Component.StepIndicator.INSTANCE;
                    EGResult.Success success = (EGResult.Success) eGResult;
                    map.put(stepIndicator, ((C46469e) success.getData()).extensions);
                    mapped$default = StepIndicatorResponseAdapter.DefaultImpls.toMapped$default(stepIndicatorResponseAdapter, (C46469e) success.getData(), packagesUDPFragmentViewModelImpl.extensionProvider.getExtension(stepIndicator), false, 4, null);
                } else {
                    mapped$default = null;
                }
                return java.util.Optional.ofNullable(mapped$default);
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.makeStepIndicatorCall.2
            @Override // zs3.InterfaceC88517g
            public final void accept(StepIndicatorData it) {
                Intrinsics.checkNotNullParameter(it, "it");
                PackagesUDPFragmentViewModelImpl.this.getStepIndicatorDataListener().onNext(new Optional<>(it));
            }
        }, new InterfaceC88517g() { // from class: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.makeStepIndicatorCall.3
            @Override // zs3.InterfaceC88517g
            public final void accept(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                PackagesUDPFragmentViewModelImpl.this.getStepIndicatorDataListener().onNext(new Optional<>(null));
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void makeTripSaveItemCall(ShoppingPathPrimers shoppingPathPrimers) {
        shoppingPathPrimers.getTripSaveItemPrimer();
        TripSaveItemRepository tripSaveItemRepository = this.tripSaveItemRepository;
        TripSaveItemPrimer tripSaveItemPrimer = shoppingPathPrimers.getTripSaveItemPrimer();
        TripSaveItemPrimer tripSaveItemPrimer2 = shoppingPathPrimers.getTripSaveItemPrimer();
        InterfaceC83962c interfaceC83962cSubscribe = tripSaveItemRepository.tripSaveItem(tripSaveItemPrimer, tripSaveItemPrimer2 != null ? tripSaveItemPrimer2.getEncodedString() : null).doOnComplete(new InterfaceC88511a() { // from class: com.expedia.packages.udp.j2
            @Override // zs3.InterfaceC88511a
            public final void run() {
                PackagesUDPFragmentViewModelImpl.makeTripSaveItemCall$lambda$17$lambda$16();
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl$makeTripSaveItemCall$1$2
            @Override // zs3.InterfaceC88517g
            public final void accept(EGResult<C46469e<TripSaveItemQuery.Data>> response) {
                TripSaveItemQuery.Data data;
                Intrinsics.checkNotNullParameter(response, "response");
                if (!(response instanceof EGResult.Success) || (data = (TripSaveItemQuery.Data) ((C46469e) ((EGResult.Success) response).getData()).data) == null) {
                    return;
                }
                this.this$0._tripSaveItemData.mo18675p(data);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "let(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
    }

    private final MultiItemSearchContextInput multiItemSearchContextInput() {
        return PackageSearchParamsUtilsKt.multiItemSearchContextInput(this.packagesSharedViewModel.getPackageSearchParams(), this.calendarRules, this.psrTelemetryLogger, this.tnLEvaluator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void populateHotelDetailsCard(PackageDetailsQuery.PackageDetails packageDetails) {
        getHotelDetailsHeaderSubject().onNext(com.expedia.packages.udp.extensions.PackagesUdpExtensions.INSTANCE.toHotelHeader(packageDetails));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void populateUDPBanners(PackagesFlightsInformationResponse flightDetailsResponse) {
        com.expedia.packages.udp.extensions.PackagesUdpExtensions packagesUdpExtensions = com.expedia.packages.udp.extensions.PackagesUdpExtensions.INSTANCE;
        FlightsPlacard flightsPlacardInfo = packagesUdpExtensions.toFlightsPlacardInfo(flightDetailsResponse);
        if (flightsPlacardInfo != null) {
            this.freeCancellationCardSubject.onNext(flightsPlacardInfo);
        }
        Pair<String, String> splitTicketMessagingInfo = packagesUdpExtensions.toSplitTicketMessagingInfo(flightDetailsResponse);
        if (splitTicketMessagingInfo != null) {
            this.splitTicketMessagingCardDataSubject.onNext(splitTicketMessagingInfo);
        }
        List<FlightsPlacard> messagingCardsData = packagesUdpExtensions.toMessagingCardsData(flightDetailsResponse);
        if (messagingCardsData != null) {
            this.messagingCardResponseSubject.onNext(messagingCardsData);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void prepareBagAncillaryData(ShoppingPathPrimers shoppingPathPrimers) {
        List<p01> supportedAncillaries;
        MultiItemSessionInfo changeProperty;
        ShoppingPathPrimers.FlightPrimers flightPrimers = shoppingPathPrimers.getFlightPrimers();
        if (flightPrimers == null || (supportedAncillaries = flightPrimers.getSupportedAncillaries()) == null) {
            return;
        }
        p01 p01Var = p01.f197415h;
        if (supportedAncillaries.contains(p01Var)) {
            FlightsAncillaryDataHandler flightsAncillaryDataHandler = this.flightsBaggageDataHandler;
            ShoppingPathPrimers.PropertyPrimers propertyPrimers = shoppingPathPrimers.getPropertyPrimers();
            flightsAncillaryDataHandler.setShoppingContextInput((propertyPrimers == null || (changeProperty = propertyPrimers.getChangeProperty()) == null) ? null : HotelGraphQLOfferExtensionsKt.toShoppingContextInput(changeProperty));
            FlightsAncillaryDataHandler flightsAncillaryDataHandler2 = this.flightsBaggageDataHandler;
            PackagesUdpExtensions packagesUdpExtensions = PackagesUdpExtensions.INSTANCE;
            flightsAncillaryDataHandler2.setFlightsDetailComponentCriteria(packagesUdpExtensions.getFlightsDetailComponentCriteria(shoppingPathPrimers));
            C4103j0<FlightsAncillaryCriteriaInput> c4103j0 = this._populateBagAncillaryCriteria;
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            c4103j0.mo18675p(new FlightsAncillaryCriteriaInput(null, null, null, companion.m146518b(EnumC51946zk.f207678g), p01Var, null, companion.m146518b(packagesUdpExtensions.getFlightsDetailComponentCriteria(shoppingPathPrimers)), "", null, 295, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void prepareSeatAncillaryData(ShoppingPathPrimers shoppingPathPrimers) {
        List<p01> supportedAncillaries;
        MultiItemSessionInfo changeProperty;
        ShoppingPathPrimers.FlightPrimers flightPrimers = shoppingPathPrimers.getFlightPrimers();
        if (flightPrimers == null || (supportedAncillaries = flightPrimers.getSupportedAncillaries()) == null) {
            return;
        }
        p01 p01Var = p01.f197417j;
        if (supportedAncillaries.contains(p01Var)) {
            FlightsAncillaryDataHandler flightsAncillaryDataHandler = this.flightsSeatDataHandler;
            ShoppingPathPrimers.PropertyPrimers propertyPrimers = shoppingPathPrimers.getPropertyPrimers();
            flightsAncillaryDataHandler.setShoppingContextInput((propertyPrimers == null || (changeProperty = propertyPrimers.getChangeProperty()) == null) ? null : HotelGraphQLOfferExtensionsKt.toShoppingContextInput(changeProperty));
            FlightsAncillaryDataHandler flightsAncillaryDataHandler2 = this.flightsSeatDataHandler;
            PackagesUdpExtensions packagesUdpExtensions = PackagesUdpExtensions.INSTANCE;
            flightsAncillaryDataHandler2.setFlightsDetailComponentCriteria(packagesUdpExtensions.getFlightsDetailComponentCriteria(shoppingPathPrimers));
            C4103j0<FlightsAncillaryCriteriaInput> c4103j0 = this._populateSeatAncillaryCriteria;
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            c4103j0.mo18675p(new FlightsAncillaryCriteriaInput(null, null, null, companion.m146518b(EnumC51946zk.f207678g), p01Var, null, companion.m146518b(packagesUdpExtensions.getFlightsDetailComponentCriteria(shoppingPathPrimers)), "", null, 295, null));
        }
    }

    private final GroundTransfersNaturalKeyInput provideGTKeyInput(String offerToken) {
        return new GroundTransfersNaturalKeyInput(offerToken);
    }

    private final void setCheckoutButtonPrimers(MishopUIPriceDetailViewFragment.OnMishopUIPriceDetailViewSuccess priceDetailView, CheckoutButtonPrimers checkoutButtonPrimers) {
        setProductsInCheckoutButtonPrimers(priceDetailView.getCheckoutButtonPrimer(), checkoutButtonPrimers);
        setTotalPriceInCheckoutButtonPrimers(priceDetailView.getCheckoutButtonPrimer(), checkoutButtonPrimers);
        setCheckoutOptionsInCheckoutButtonPrimers(priceDetailView.getCheckoutButtonPrimer(), checkoutButtonPrimers);
    }

    private final void setCheckoutOptionsInCheckoutButtonPrimers(MishopUIPriceDetailViewFragment.CheckoutButtonPrimer checkoutButtonPrimer, CheckoutButtonPrimers checkoutButtonPrimers) {
        List<MishopUIPriceDetailViewFragment.CheckoutOption> listM89062b = checkoutButtonPrimer.m89062b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM89062b, 10));
        for (MishopUIPriceDetailViewFragment.CheckoutOption checkoutOption : listM89062b) {
            arrayList.add(new CheckoutOption(checkoutOption.getType(), checkoutOption.getValue()));
        }
        checkoutButtonPrimers.setCheckoutOptions(arrayList);
    }

    private final void setProductsInCheckoutButtonPrimers(MishopUIPriceDetailViewFragment.CheckoutButtonPrimer checkoutButtonPrimer, CheckoutButtonPrimers checkoutButtonPrimers) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        List<MishopUIPriceDetailViewFragment.Flight> listM89102b = checkoutButtonPrimer.getProducts().m89102b();
        ArrayList arrayList4 = null;
        if (listM89102b != null) {
            List<MishopUIPriceDetailViewFragment.Flight> list = listM89102b;
            ArrayList arrayList5 = new ArrayList(C41064g.m123540y(list, 10));
            for (MishopUIPriceDetailViewFragment.Flight flight : list) {
                List<String> listM264929c = flight.getFlightNaturalKey().m264929c();
                String offerToken = flight.getFlightNaturalKey().getOfferToken();
                List<FlightNaturalKey.Traveler> listM264930d = flight.getFlightNaturalKey().m264930d();
                ArrayList arrayList6 = new ArrayList(C41064g.m123540y(listM264930d, 10));
                for (FlightNaturalKey.Traveler traveler : listM264930d) {
                    arrayList6.add(new TravelerDetail(traveler.getAge(), traveler.getType()));
                }
                arrayList5.add(new FlightProduct(listM264929c, offerToken, arrayList6));
            }
            arrayList = arrayList5;
        } else {
            arrayList = null;
        }
        List<MishopUIPriceDetailViewFragment.Property> listM89104d = checkoutButtonPrimer.getProducts().m89104d();
        if (listM89104d != null) {
            List<MishopUIPriceDetailViewFragment.Property> list2 = listM89104d;
            ArrayList arrayList7 = new ArrayList(C41064g.m123540y(list2, 10));
            for (MishopUIPriceDetailViewFragment.Property property : list2) {
                PackagesGraphQLExtensions packagesGraphQLExtensions = PackagesGraphQLExtensions.INSTANCE;
                Date date = packagesGraphQLExtensions.toDate(property.getPropertyNaturalKey().getCheckIn().getDate());
                Date date2 = packagesGraphQLExtensions.toDate(property.getPropertyNaturalKey().getCheckOut().getDate());
                String id4 = property.getPropertyNaturalKey().getId();
                ax1 inventoryType = property.getPropertyNaturalKey().getInventoryType();
                Boolean noCreditCard = property.getPropertyNaturalKey().getNoCreditCard();
                String ratePlanId = property.getPropertyNaturalKey().getRatePlanId();
                String ratePlanType = property.getPropertyNaturalKey().getRatePlanType();
                String roomTypeId = property.getPropertyNaturalKey().getRoomTypeId();
                List<PropertyNaturalKey.Room> listM265126j = property.getPropertyNaturalKey().m265126j();
                ArrayList arrayList8 = new ArrayList(C41064g.m123540y(listM265126j, 10));
                for (PropertyNaturalKey.Room room : listM265126j) {
                    arrayList8.add(new PropertyRoom(room.m265132a(), room.getNumberOfAdults()));
                }
                arrayList7.add(new PropertyProduct(date, date2, id4, inventoryType, noCreditCard, ratePlanId, ratePlanType, roomTypeId, arrayList8, property.getPropertyNaturalKey().getShoppingPath()));
            }
            arrayList2 = arrayList7;
        } else {
            arrayList2 = null;
        }
        List<MishopUIPriceDetailViewFragment.GroundTransfer> listM89103c = checkoutButtonPrimer.getProducts().m89103c();
        if (listM89103c != null) {
            List<MishopUIPriceDetailViewFragment.GroundTransfer> list3 = listM89103c;
            ArrayList arrayList9 = new ArrayList(C41064g.m123540y(list3, 10));
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                arrayList9.add(new GTProduct(((MishopUIPriceDetailViewFragment.GroundTransfer) it.next()).getGroundTransfersNaturalKey().getOfferToken()));
            }
            arrayList3 = arrayList9;
        } else {
            arrayList3 = null;
        }
        List<MishopUIPriceDetailViewFragment.Activity> listM89101a = checkoutButtonPrimer.getProducts().m89101a();
        if (listM89101a != null) {
            List<MishopUIPriceDetailViewFragment.Activity> list4 = listM89101a;
            arrayList4 = new ArrayList(C41064g.m123540y(list4, 10));
            Iterator<T> it4 = list4.iterator();
            while (it4.hasNext()) {
                arrayList4.add(new ActivityProduct(((MishopUIPriceDetailViewFragment.Activity) it4.next()).getOfferToken()));
            }
        }
        checkoutButtonPrimers.setProducts(new CheckoutPrimerProducts(arrayList, arrayList2, arrayList3, arrayList4, null, 16, null));
    }

    private final void setTotalPriceInCheckoutButtonPrimers(MishopUIPriceDetailViewFragment.CheckoutButtonPrimer checkoutButtonPrimer, CheckoutButtonPrimers checkoutButtonPrimers) {
        Money money = null;
        if (checkoutButtonPrimer.getTotalPrice() != null) {
            MishopUIPriceDetailViewFragment.TotalPrice totalPrice = checkoutButtonPrimer.getTotalPrice();
            Intrinsics.m123813h(totalPrice, "null cannot be cast to non-null type com.bex.graphqlmodels.legacy.spinner.packages.fragment.MishopUIPriceDetailViewFragment.TotalPrice");
            BigDecimal bigDecimal = new BigDecimal(String.valueOf(totalPrice.getMoney().getAmount()));
            Money.CurrencyInfo currencyInfo = totalPrice.getMoney().getCurrencyInfo();
            money = new com.expedia.bookings.platformfeatures.Money(bigDecimal, currencyInfo != null ? currencyInfo.getCode() : null);
        }
        checkoutButtonPrimers.setTotalPrice(money);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setUdpSessionCache(MultiItemSessionInfo newSession) {
        this.udpCachedSession = newSession;
        PackagesSharedViewModel.setSession$default(this.packagesSharedViewModel, newSession, PkgScreen.UDP, false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PackageUDPHelper sharedHelperData_delegate$lambda$6() {
        return new PackageUDPHelper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean shouldUseAppShellToolbar_delegate$lambda$7(PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl) {
        return packagesUDPFragmentViewModelImpl.tnLEvaluator.isVariant(TnLMVTValue.PACKAGES_UDP_APP_SHELL_NEW_HEADER_TOOLBAR, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showErrorScreen(PackagesErrorData errorData) {
        this.packagesErrorDetails.setErrorData(PkgScreen.UDP, getToolbarData().getTitle(), getToolbarData().getSubtitle(), errorData);
        this.navigationSource.navigateToErrorScreenFromDeeplink();
    }

    public static /* synthetic */ void showErrorScreen$default(PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl, PackagesErrorData packagesErrorData, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            packagesErrorData = null;
        }
        packagesUDPFragmentViewModelImpl.showErrorScreen(packagesErrorData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean showFavorite_delegate$lambda$3(PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl) {
        return packagesUDPFragmentViewModelImpl.tnLEvaluator.isVariant(TnLMVTValue.PACKAGES_SAVE_NATIVE, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean showShare_delegate$lambda$0(PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl) {
        return packagesUDPFragmentViewModelImpl.tnLEvaluator.isVariant(TnLMVTValue.PACKAGES_SHAREABLE_LINK_UDP_FH, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean showSocialShareButton_delegate$lambda$1(PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl) {
        return packagesUDPFragmentViewModelImpl.tnLEvaluator.isVariantTwo(TnLMVTValue.PACKAGES_SHAREABLE_LINK_UDP_FH, true);
    }

    public static /* synthetic */ Object showToastMessage$default(PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl, String str, EnumC2739f3 enumC2739f3, Continuation continuation, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            enumC2739f3 = EnumC2739f3.Short;
        }
        return packagesUDPFragmentViewModelImpl.showToastMessage(str, enumC2739f3, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startUDPPerformanceTracker() {
        C84086k.m264625d(C4089e1.m18680a(this), C84060e1.m264495b(), null, new C169411(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopUDPPerformanceTracker() {
        C84086k.m264625d(C4089e1.m18680a(this), C84060e1.m264495b(), null, new C169421(null), 2, null);
    }

    private final void subscribeToChangeHotelSubject() {
        InterfaceC83962c interfaceC83962cSubscribe = this.changeHotelSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.subscribeToChangeHotelSubject.1
            @Override // zs3.InterfaceC88517g
            public final void accept(MultiItemSessionInfo multiItemSessionInfo) {
                PackagesUDPFragmentViewModelImpl.this.navigationSource.handleChangeAction(new ResultsTemplateActions.PackagesStepIndicatorItemAction(0, null, multiItemSessionInfo.getSessionId(), null, EnumC59477f.f236302d, C41081x.m123629e()));
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
    }

    private final ActivityNaturalKeyInput toActivityNaturalKey(String str) {
        return new ActivityNaturalKeyInput(str, "");
    }

    private final List<ActivityNaturalKeyInput> toActivityNaturalKeyList(List<String> list) {
        List<String> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new ActivityNaturalKeyInput((String) it.next(), ""));
        }
        return arrayList;
    }

    private final ActivityOfferNaturalKeyInput toOfferNaturalKey(String str) {
        return new ActivityOfferNaturalKeyInput(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateCachedGTData(ShoppingPathPrimers shoppingPathPrimers) {
        CheckoutPrimerProducts products;
        List<GTProduct> groundTransfers;
        List<String> list = this.udpCachedGTOfferToken;
        list.clear();
        CheckoutButtonPrimers checkoutButtonPrimers = shoppingPathPrimers.getCheckoutButtonPrimers();
        if (checkoutButtonPrimers == null || (products = checkoutButtonPrimers.getProducts()) == null || (groundTransfers = products.getGroundTransfers()) == null) {
            return;
        }
        List<GTProduct> list2 = groundTransfers;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((GTProduct) it.next()).getOfferToken());
        }
        list.addAll(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateLXCachedOfferData(ShoppingPathPrimers shoppingPathPrimers) {
        CheckoutPrimerProducts products;
        List<ActivityProduct> activities;
        List<ActivityOfferNaturalKeyInput> list = this.udpCachedLXOfferToken;
        list.clear();
        CheckoutButtonPrimers checkoutButtonPrimers = shoppingPathPrimers.getCheckoutButtonPrimers();
        if (checkoutButtonPrimers == null || (products = checkoutButtonPrimers.getProducts()) == null || (activities = products.getActivities()) == null) {
            return;
        }
        List<ActivityProduct> list2 = activities;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(toOfferNaturalKey(((ActivityProduct) it.next()).getOfferToken()));
        }
        list.addAll(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateSeatAncillaryCheckOutDialogData(List<MishopUIPriceDetailViewFragment.FlightsAncillaryAlertDialogList> priceSummaryData) {
        ArrayList arrayList;
        ArrayList arrayList2 = null;
        if (priceSummaryData != null) {
            arrayList = new ArrayList();
            for (Object obj : priceSummaryData) {
                if (((MishopUIPriceDetailViewFragment.FlightsAncillaryAlertDialogList) obj).getFlightsDialogFragment().getDialogId() == j31.f193352M) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            this.seatsAncillaryFlightsDialogFragment.mo18675p(((MishopUIPriceDetailViewFragment.FlightsAncillaryAlertDialogList) CollectionsKt.m123361v0(arrayList)).getFlightsDialogFragment());
        }
        if (priceSummaryData != null) {
            arrayList2 = new ArrayList();
            for (Object obj2 : priceSummaryData) {
                if (((MishopUIPriceDetailViewFragment.FlightsAncillaryAlertDialogList) obj2).getFlightsDialogFragment().getDialogId() == j31.f193374m) {
                    arrayList2.add(obj2);
                }
            }
        }
        if (arrayList2 == null || arrayList2.isEmpty()) {
            return;
        }
        this.baggageAncillaryFlightsDialogFragment.mo18675p(((MishopUIPriceDetailViewFragment.FlightsAncillaryAlertDialogList) CollectionsKt.m123361v0(arrayList2)).getFlightsDialogFragment());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void updateSeatAncillaryCheckOutDialogData$default(PackagesUDPFragmentViewModelImpl packagesUDPFragmentViewModelImpl, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = null;
        }
        packagesUDPFragmentViewModelImpl.updateSeatAncillaryCheckOutDialogData(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void validateTravelerMismatch(ShoppingPathPrimers data) {
        ArrayList arrayList;
        ArrayList arrayList2;
        CheckoutPrimerProducts products;
        List<FlightProduct> flight;
        FlightProduct flightProduct;
        com.expedia.packages.shared.data.FlightNaturalKey naturalKey;
        List<Traveler> travelers;
        CheckoutPrimerProducts products2;
        List<PropertyProduct> property;
        PropertyProduct propertyProduct;
        com.expedia.packages.shared.data.PropertyNaturalKey propertyNaturalKey;
        List<Room> rooms;
        ShoppingPathPrimers.PropertyPrimers propertyPrimers = data.getPropertyPrimers();
        if (propertyPrimers == null || (propertyNaturalKey = propertyPrimers.getPropertyNaturalKey()) == null || (rooms = propertyNaturalKey.getRooms()) == null) {
            arrayList = null;
        } else {
            List<Room> list = rooms;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (Room room : list) {
                arrayList.add(new PropertyRoom(room.getChildAges(), room.getNumberOfAdults()));
            }
        }
        CheckoutButtonPrimers checkoutButtonPrimers = data.getCheckoutButtonPrimers();
        List<PropertyRoom> rooms2 = (checkoutButtonPrimers == null || (products2 = checkoutButtonPrimers.getProducts()) == null || (property = products2.getProperty()) == null || (propertyProduct = (PropertyProduct) CollectionsKt.m123365x0(property, 0)) == null) ? null : propertyProduct.getRooms();
        ShoppingPathPrimers.FlightPrimers flightPrimers = data.getFlightPrimers();
        if (flightPrimers == null || (naturalKey = flightPrimers.getNaturalKey()) == null || (travelers = naturalKey.getTravelers()) == null) {
            arrayList2 = null;
        } else {
            List<Traveler> list2 = travelers;
            arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
            for (Traveler traveler : list2) {
                arrayList2.add(new TravelerDetail(traveler.getAge(), traveler.getType()));
            }
        }
        CheckoutButtonPrimers checkoutButtonPrimers2 = data.getCheckoutButtonPrimers();
        List<TravelerDetail> travelers2 = (checkoutButtonPrimers2 == null || (products = checkoutButtonPrimers2.getProducts()) == null || (flight = products.getFlight()) == null || (flightProduct = (FlightProduct) CollectionsKt.m123365x0(flight, 0)) == null) ? null : flightProduct.getTravelers();
        if (arrayList == null || rooms2 == null || arrayList2 == null || travelers2 == null) {
            return;
        }
        if (isHotelTravelerValid(arrayList, rooms2) && isFlightTravelerValid(arrayList2, travelers2) && isHotelAndFlightSelectedTravelersValid(arrayList, arrayList2)) {
            return;
        }
        PSRTelemetryLogger.DefaultImpls.log$default(this.psrTelemetryLogger, new PackagesTravelerMismatchError(), C41077t.m123594n(new Pair("selectedHotelRooms", String.valueOf(arrayList)), new Pair("hotelSearchContextRooms", String.valueOf(rooms2)), new Pair("selectedFlightTravelers", String.valueOf(arrayList2)), new Pair("flightContextTravelers", String.valueOf(travelers2))), null, 4, null);
        PrimersError primersError = data.getPrimersError();
        String icon = primersError != null ? primersError.getIcon() : null;
        if (icon == null) {
            icon = "";
        }
        String str = icon;
        PackagesErrorAction packagesErrorAction = PackagesErrorAction.GO_TO_SEARCH;
        String strFetch = this.stringSource.fetch(C16389R.string.packages_traveler_mismatch_error_heading);
        String strFetch2 = this.stringSource.fetch(C16389R.string.back_to_search);
        String strFetch3 = this.stringSource.fetch(C16389R.string.packages_traveler_mismatch_error_body);
        PrimersError primersError2 = data.getPrimersError();
        String linkName = primersError2 != null ? primersError2.getLinkName() : null;
        PrimersError primersError3 = data.getPrimersError();
        showErrorScreen(new PackagesErrorData(str, strFetch, strFetch3, strFetch2, null, linkName, primersError3 != null ? primersError3.getReferrerId() : null, C41077t.m123590j(), packagesErrorAction));
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public void checkDisplayAction(@NotNull d01 flightsAncillaryDisplayAction, @NotNull FlightsConstants.FlightsAncillaryType flightsAncillaryType) {
        Intrinsics.checkNotNullParameter(flightsAncillaryDisplayAction, "flightsAncillaryDisplayAction");
        Intrinsics.checkNotNullParameter(flightsAncillaryType, "flightsAncillaryType");
        this.flightsBaggageDataHandler.setBaggageDetailsLoadedQueryData(null);
        this.flightsSeatDataHandler.setSeatMapDetailsLoadedQueryData(null);
        if (flightsAncillaryDisplayAction == d01.f189530h) {
            int i14 = WhenMappings.$EnumSwitchMapping$0[flightsAncillaryType.ordinal()];
            if (i14 == 1) {
                callBaggageAncillaryDetailsData();
            } else {
                if (i14 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                callSeatMapAncillaryDetailsData();
            }
        }
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    @NotNull
    public TripsViewData convertToTripsViewData(@NotNull TripsUIToast tripsUIToast) {
        Intrinsics.checkNotNullParameter(tripsUIToast, "tripsUIToast");
        return this.tripsViewDataHandler.convertToTripsViewToast(tripsUIToast);
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public void fireRenderBeacon(String beaconUrl) {
        this.mesoEventCollectorDataSource.fireBeacon(beaconUrl);
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    @NotNull
    public AccessibilityProvider getAccessibilityProvider() {
        return this.accessibilityProvider;
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public AndroidFlightsAncillarySummaryLoadingQuery.Data getAncillaryDetails(@NotNull FlightsConstants.FlightsAncillaryType flightsAncillaryType) {
        Intrinsics.checkNotNullParameter(flightsAncillaryType, "flightsAncillaryType");
        return flightsAncillaryType == FlightsConstants.FlightsAncillaryType.SEAT ? this.flightsSeatDataHandler.getAncillaryDetails() : this.flightsBaggageDataHandler.getAncillaryDetails();
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    @NotNull
    public AbstractC4088e0<FlightsDialogFragment> getBaggageAncillaryCheckOutDialogData() {
        return this.baggageAncillaryFlightsDialogFragment;
    }

    @NotNull
    public final C78332b<BottomPriceSummaryData> getBottomPriceSummarySubject() {
        return this.bottomPriceSummarySubject;
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public PreLoadAncillaryCardSection getCachedData(@NotNull p01 type) {
        JourneyDetails[] journeyDetails;
        Intrinsics.checkNotNullParameter(type, "type");
        if (!this.packagesSharedViewModel.getSearchHandler().isPerceivedLatencyFlowEnabled(0) || (journeyDetails = this.packagesSharedViewModel.getFlightsRateDetailsFragmentDataHandler().getFlightRateDetailsCachedData().getJourneyDetails()) == null) {
            return null;
        }
        return FlightsRateDetailsGraphqlExtensions.INSTANCE.toPreLoadedAncillaryInfo(journeyDetails, type);
    }

    @NotNull
    public final CalendarRules getCalendarRules() {
        return this.calendarRules;
    }

    @NotNull
    public final C78332b<Boolean> getChangeFareLoaderSubject() {
        return this.changeFareLoaderSubject;
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    @NotNull
    public C78332b<EGResult<PrepareCheckoutData>> getCommunicateCheckoutStateSubject() {
        return this.communicateCheckoutStateSubject;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsResponseListener
    @NotNull
    public C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @NotNull
    public final C78332b<CustomerNotificationsData> getCustomerNotificationsDataSubject() {
        return this.customerNotificationsDataSubject;
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public PackagesError getDefaultFlightComponentErrorData() {
        return this.defaultFlightComponentErrorData;
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    @NotNull
    public InterfaceC5625s0<FlightCardInput> getFlightCardState() {
        return this.flightCardState;
    }

    @NotNull
    /* renamed from: getFlightsBaggageDataHandler$packages_release, reason: from getter */
    public final FlightsAncillaryDataHandler getFlightsBaggageDataHandler() {
        return this.flightsBaggageDataHandler;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsResponseListener
    @NotNull
    public C78332b<Unit> getFlightsRateDetailsResponseReceived() {
        return this.flightsRateDetailsResponseReceived;
    }

    @NotNull
    /* renamed from: getFlightsSeatDataHandler$packages_release, reason: from getter */
    public final FlightsAncillaryDataHandler getFlightsSeatDataHandler() {
        return this.flightsSeatDataHandler;
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    @NotNull
    public Pair<String, List<String>> getFlightsTitle() {
        Pair pair = this.flightsCardTitle;
        if (pair != null) {
            return pair;
        }
        Intrinsics.m123828w("flightsCardTitle");
        return null;
    }

    @NotNull
    public final C78332b<FlightsPlacard> getFreeCancellationCardSubject() {
        return this.freeCancellationCardSubject;
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    @NotNull
    public InterfaceC5625s0<GTCarouselInput> getGTCardState() {
        return this.gtCarouselState;
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    @NotNull
    public InterfaceC5625s0<GTMessagingCardInput> getGTMessagingCardState() {
        return this.gtMessagingCardState;
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    @NotNull
    public C78332b<PackagesUdpHotelDetailsHeader> getHotelDetailsHeaderSubject() {
        return this.hotelDetailsHeaderSubject;
    }

    @NotNull
    public final List<NotificationOptionalContextJourneyCriteriaInput> getJourneyCriteriaListForPackageResults(@NotNull PackageSearchParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ArrayList arrayList = new ArrayList();
        SuggestionV4 destination = params.getDestination();
        LocalDate startDate = params.getStartDate();
        if (startDate == null) {
            startDate = LocalDate.now();
        }
        Intrinsics.m123812g(startDate);
        arrayList.add(getJourneyCriteria(destination, startDate));
        SuggestionV4 origin = params.getOrigin();
        LocalDate endDate = params.getEndDate();
        if (endDate == null) {
            endDate = LocalDate.now().plusDays(4);
        }
        Intrinsics.m123812g(endDate);
        arrayList.add(getJourneyCriteria(origin, endDate));
        return arrayList;
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    @NotNull
    public InterfaceC5625s0<ActivitiesCarousalInput> getLXCarousalCardState() {
        return this.lxCarouselState;
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    @NotNull
    public InterfaceC5625s0<Boolean> getLoaderState() {
        return this.packagesLoaderState;
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public PackagesError getLodgingErrorCardData() {
        return this.lodgingErrorCardData;
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    @NotNull
    public C78332b<LodgingCardInput> getLodgingShoppingPathPrimersReceived() {
        return this.lodgingShoppingPathPrimersReceived;
    }

    @NotNull
    public final C78332b<List<FlightsPlacard>> getMessagingCardResponseSubject() {
        return this.messagingCardResponseSubject;
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    @NotNull
    public NewGrowthViewModel getNewGrowthViewModel() {
        return this.newGrowthViewModel;
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    @NotNull
    public InterfaceC5625s0<OneKeyLoyaltyCardState> getOneKeyLoyaltyState() {
        return this.oneKeyState;
    }

    @NotNull
    public final InterfaceC5625s0<OneKeyLoyaltyCardState> getOneKeyState() {
        return this.oneKeyState;
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    @NotNull
    public FooterLoaderData getPackageLoadingFooter() {
        return new FooterLoaderData(this.stringSource.fetch(C16389R.string.packages_udp_new_loading_footer), new AbstractC52073a.c(null, null, C33519j.INSTANCE.m99525a(), null, 11, null));
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    @NotNull
    public InterfaceC5625s0<AbstractC76863d<Object>> getPackageNewLoaderProgress() {
        return this._packageNewLoaderProgress;
    }

    @NotNull
    public final PackagesUDPTrackingV2 getPackageUDPTrackingV2() {
        return this.packageUDPTrackingV2;
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    @NotNull
    public AbstractC4088e0<FlightsAncillaryCriteriaInput> getPopulateBagAncillaryCriteria() {
        return this._populateBagAncillaryCriteria;
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    @NotNull
    public AbstractC4088e0<FlightsAncillaryCriteriaInput> getPopulateSeatAncillaryCriteria() {
        return this._populateSeatAncillaryCriteria;
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    @NotNull
    public C78332b<Pair<Boolean, ClickAnalytics>> getRetryCheckoutButtonClick() {
        return this.retryCheckoutButtonClick;
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    @NotNull
    public AbstractC4088e0<FlightsDialogFragment> getSeatAncillaryCheckOutDialogData() {
        return this.seatsAncillaryFlightsDialogFragment;
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public boolean getShouldUseAppShellToolbar() {
        return ((Boolean) this.shouldUseAppShellToolbar.getValue()).booleanValue();
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public boolean getShowFavorite() {
        return ((Boolean) this.showFavorite.getValue()).booleanValue();
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public boolean getShowShare() {
        return ((Boolean) this.showShare.getValue()).booleanValue();
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public boolean getShowSocialShareButton() {
        return ((Boolean) this.showSocialShareButton.getValue()).booleanValue();
    }

    @NotNull
    public final C78332b<Pair<String, String>> getSplitTicketMessagingCardDataSubject() {
        return this.splitTicketMessagingCardDataSubject;
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    @NotNull
    public SponsoredContentContextInput getSponsoredContentContext(@NotNull PackageSearchParams packageSearchParams) {
        Intrinsics.checkNotNullParameter(packageSearchParams, "packageSearchParams");
        return this.packagesUDPSponsoredContentMapper.toSponsoredContentContext(packageSearchParams);
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    @NotNull
    public C78331a<Optional<StepIndicatorData>> getStepIndicatorDataListener() {
        return this.stepIndicatorDataListener;
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    @NotNull
    public C2749h3 getToastState() {
        return this.toastState;
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    @NotNull
    public ToolbarData getToolbarData() {
        SuggestionV4.RegionNames regionNames;
        String str;
        StepIndicatorData value;
        List<InterfaceViewOnClickListenerC59475d> listM186023c;
        PackageSearchParams packageSearchParams = this.packagesSharedViewModel.getPackageSearchParams();
        Optional<StepIndicatorData> optionalM246049e = getStepIndicatorDataListener().m246049e();
        boolean z14 = false;
        if (optionalM246049e != null && (value = optionalM246049e.getValue()) != null && (listM186023c = value.m186023c()) != null && listM186023c.isEmpty()) {
            z14 = true;
        }
        if (getShouldUseAppShellToolbar() || z14) {
            LocalDate startDate = packageSearchParams.getStartDate();
            LocalDate endDate = packageSearchParams.getEndDate();
            return (startDate == null || endDate == null) ? new ToolbarData(this.stringSource.fetch(C16389R.string.packages_udp_header), "") : new ToolbarData(this.stringSource.fetch(C16389R.string.packages_udp_header), this.stringSource.template(C16389R.string.packages_udp_subheader_TEMPLATE).put(C20312i.a.f69505h, LocaleBasedDateFormatUtils.localDateToMMMdyyyy(startDate)).put(C20312i.a.f69506i, LocaleBasedDateFormatUtils.localDateToMMMdyyyy(endDate)).format().toString());
        }
        SuggestionV4 destination = packageSearchParams.getDestination();
        if (destination == null || (regionNames = destination.regionNames) == null || (str = regionNames.displayName) == null) {
            return new ToolbarData("", "");
        }
        String strFetchWithFormat = this.stringSource.fetchWithFormat(C16389R.string.your_trip_to_TEMPLATE, str);
        LocalDate endDate2 = packageSearchParams.getEndDate();
        String subtitle = endDate2 != null ? getSubtitle(packageSearchParams, endDate2) : null;
        return new ToolbarData(strFetchWithFormat, subtitle != null ? subtitle : "");
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    @NotNull
    public AbstractC4088e0<TripSaveItemQuery.Data> getTripSaveItemData() {
        return this._tripSaveItemData;
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    @NotNull
    public AbstractC4088e0<Boolean> getTripSaveItemLoader() {
        return this._tripSaveItemLoader;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13, types: [md0.d3] */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.lang.String] */
    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public void handleActivityOfferInteraction(OfferTripAction interaction, @NotNull Function0<Unit> onDismiss) {
        String sessionId;
        List<String> listM33673d;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        MultiItemSessionInfo multiItemSessionInfo = this.udpCachedSession;
        if (multiItemSessionInfo == null || (sessionId = multiItemSessionInfo.getSessionId()) == null) {
            return;
        }
        List<ActivityOfferNaturalKeyInput> list = this.udpCachedLXOfferToken;
        if ((interaction != null ? interaction.getOfferNaturalKey() : null) != null && interaction.getOldOfferNaturalKey() == null) {
            String offerNaturalKey = interaction.getOfferNaturalKey();
            CollectionsExtKt.addIfNonNull(list, offerNaturalKey != null ? toOfferNaturalKey(offerNaturalKey) : null);
            CallBackMessage callBackMessage = interaction.getCallBackMessage();
            String offerNaturalKey2 = interaction.getOfferNaturalKey();
            handleAddToPackage(sessionId, callBackMessage, null, C41062e.m123518e(toActivityNaturalKey(offerNaturalKey2 != null ? offerNaturalKey2 : "")), null);
            onDismiss.invoke();
            return;
        }
        List<ActivityNaturalKeyInput> activityNaturalKeyList = null;
        if ((interaction != null ? interaction.getOldOfferNaturalKey() : null) == null || interaction.getOfferNaturalKey() == null) {
            CallBackMessage callBackMessage2 = interaction != null ? interaction.getCallBackMessage() : null;
            if (interaction != null && (listM33673d = interaction.m33673d()) != null) {
                activityNaturalKeyList = toActivityNaturalKeyList(listM33673d);
            }
            handleRemoveFromPackage$default(this, sessionId, callBackMessage2, null, activityNaturalKeyList, null, 20, null);
            onDismiss.invoke();
            return;
        }
        List<ActivityOfferNaturalKeyInput> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            ?? offerNaturalKey3 = (ActivityOfferNaturalKeyInput) it.next();
            if (Intrinsics.m123810e(offerNaturalKey3.getOfferProductNaturalKey(), interaction.getOldOfferNaturalKey())) {
                offerNaturalKey3 = interaction.getOfferNaturalKey();
            }
            arrayList.add(offerNaturalKey3);
        }
        String oldOfferNaturalKey = interaction.getOldOfferNaturalKey();
        if (oldOfferNaturalKey == null) {
            oldOfferNaturalKey = "";
        }
        ActivityNaturalKeyInput activityNaturalKey = toActivityNaturalKey(oldOfferNaturalKey);
        String offerNaturalKey4 = interaction.getOfferNaturalKey();
        makeProductUpdateCall$default(this, sessionId, null, null, new ActivityUpdateInput(toActivityNaturalKey(offerNaturalKey4 != null ? offerNaturalKey4 : ""), activityNaturalKey), interaction.getCallBackMessage(), 6, null);
        onDismiss.invoke();
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public void handleAncillaryBookingResult(String ancillaryId, String errorString, FlightsConstants.FlightsAncillaryType ancillaryType) {
        PackagesNavigationSource packagesNavigationSource = this.navigationSource;
        MultiItemSessionInfo multiItemSessionInfo = this.udpCachedSession;
        packagesNavigationSource.navigateToUDPForPriceSummaryRefresh(ancillaryId, errorString, ancillaryType, multiItemSessionInfo != null ? multiItemSessionInfo.getSessionId() : null);
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public void handleChangeFareClick(@NotNull AbstractC24049c.FlightsSelectionAction flightsAction, FlightNaturalKeyInput fightNaturalKeyInput, String sessionID) {
        Intrinsics.checkNotNullParameter(flightsAction, "flightsAction");
        if (!this.isLoadingFirstTime) {
            this.changeFareLoaderSubject.onNext(Boolean.TRUE);
        }
        if (fightNaturalKeyInput != null) {
            FlightsSelectionActionFragment flightsSelectionAction = flightsAction.getFlightsSelectionAction();
            objM155881b = FlightNaturalKeyInput.m155881b(fightNaturalKeyInput, null, null, String.valueOf(flightsSelectionAction != null ? flightsSelectionAction.getValue() : null), null, null, 27, null);
        }
        if (objM155881b == null || sessionID == null) {
            return;
        }
        makeProductUpdateCall$default(this, sessionID, null, C41062e.m123518e(objM155881b), null, null, 26, null);
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public void handleChangeFlightClick(@NotNull FlightsAction flightAction, boolean isInBound) {
        String str;
        FlightsJourneySearchCriteria flightsJourneySearchCriteria;
        FlightsJourneySearchCriteria.FlightsSearchContext flightsSearchContext;
        PackagesErrorButton button;
        Intrinsics.checkNotNullParameter(flightAction, "flightAction");
        InterfaceC74590v tracking = getPackageUDPTracking().getTracking();
        PackagesError defaultFlightComponentErrorData = getDefaultFlightComponentErrorData();
        String journeysContinuationId = null;
        C68042r.m213549l(tracking, (defaultFlightComponentErrorData == null || (button = defaultFlightComponentErrorData.getButton()) == null) ? null : button.getClientSideAnalytics());
        FlightsAction.RelativeURI relativeURI = flightAction.getRelativeURI();
        if (relativeURI != null) {
            String orDefault = new UriParameterExtractor(relativeURI.getRelativePath()).extractParameters().getOrDefault("misId", null);
            if (orDefault != null) {
                str = orDefault;
            } else {
                MultiItemSessionInfo session = this.packagesSharedViewModel.getSession(PkgScreen.UDP);
                if (session != null) {
                    orDefault = session.getSessionId();
                    str = orDefault;
                } else {
                    str = null;
                }
            }
            if (str != null) {
                setUdpSessionCache(new MultiItemSessionInfo(str, "FLIGHT_HOTEL"));
                if (this.packagesSharedViewModel.getIsPackageUDPBackButtonEnabled()) {
                    this.packagesSharedViewModel.getSearchHandler().getSearchResponseSubject().onNext(new Pair<>(0, Result.Loading.INSTANCE));
                }
                PackagesNavigationSource packagesNavigationSource = this.navigationSource;
                int i14 = !isInBound ? 1 : 0;
                FlightsAction.JourneySearchCriteria journeySearchCriteria = flightAction.getJourneySearchCriteria();
                if (journeySearchCriteria != null && (flightsJourneySearchCriteria = journeySearchCriteria.getFlightsJourneySearchCriteria()) != null && (flightsSearchContext = flightsJourneySearchCriteria.getFlightsSearchContext()) != null) {
                    journeysContinuationId = flightsSearchContext.getJourneysContinuationId();
                }
                packagesNavigationSource.handleChangeAction(new ResultsTemplateActions.PackagesStepIndicatorItemAction(i14, journeysContinuationId, str, null, EnumC59477f.f236303e, C41081x.m123629e()));
            }
        }
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public void handleChangeFlightClickFromError(@NotNull FlightsAction flightAction) {
        String sessionId;
        Intrinsics.checkNotNullParameter(flightAction, "flightAction");
        FlightsAction.RelativeURI relativeURI = flightAction.getRelativeURI();
        if (relativeURI != null) {
            String orDefault = new UriParameterExtractor(relativeURI.getRelativePath()).extractParameters().getOrDefault("misId", null);
            if (orDefault == null) {
                MultiItemSessionInfo session = this.packagesSharedViewModel.getSession(PkgScreen.UDP);
                sessionId = session != null ? session.getSessionId() : null;
            } else {
                sessionId = orDefault;
            }
            if (sessionId != null) {
                setUdpSessionCache(new MultiItemSessionInfo(sessionId, "FLIGHT_HOTEL"));
                this.navigationSource.handleChangeAction(new ResultsTemplateActions.PackagesStepIndicatorItemAction(0, null, sessionId, null, EnumC59477f.f236303e, C41081x.m123629e()));
            }
        }
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public void handleFlightDetailsLinkClick(FlightsDetailComponentsCriteriaInput detailCriteriaInput, ShoppingContextInput shoppingContext, @NotNull FlightDetailsSheetData flightDetailsSheetData) {
        ArrayList arrayList;
        ak2 packageType;
        FlightsSearchContextInput flightsSearchContext;
        ud1 tripType;
        AbstractC46506w0<MultiItemContextInput> abstractC46506w0M148775a;
        MultiItemContextInput multiItemContextInputM146515a;
        AbstractC46506w0<MultiItemContextInput> abstractC46506w0M148775a2;
        MultiItemContextInput multiItemContextInputM146515a2;
        AbstractC46506w0<String> abstractC46506w0M159508h;
        List<FlightsTravelerDetailsInput> listM159507g;
        Intrinsics.checkNotNullParameter(flightDetailsSheetData, "flightDetailsSheetData");
        String rawValue = null;
        if (detailCriteriaInput == null || (listM159507g = detailCriteriaInput.m159507g()) == null) {
            arrayList = null;
        } else {
            List<FlightsTravelerDetailsInput> list = listM159507g;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
            for (FlightsTravelerDetailsInput flightsTravelerDetailsInput : list) {
                arrayList2.add(new TravelerDetailInput(flightsTravelerDetailsInput.getTravelerType().toString(), flightsTravelerDetailsInput.getCount(), null, 4, null));
            }
            arrayList = arrayList2;
        }
        PackagesNavigationSource packagesNavigationSource = this.navigationSource;
        String strValueOf = String.valueOf(detailCriteriaInput != null ? detailCriteriaInput.getJourneyIdentifier() : null);
        String strM146515a = (detailCriteriaInput == null || (abstractC46506w0M159508h = detailCriteriaInput.m159508h()) == null) ? null : abstractC46506w0M159508h.m146515a();
        String id4 = (shoppingContext == null || (abstractC46506w0M148775a2 = shoppingContext.m148775a()) == null || (multiItemContextInputM146515a2 = abstractC46506w0M148775a2.m146515a()) == null) ? null : multiItemContextInputM146515a2.getId();
        if (shoppingContext == null || (abstractC46506w0M148775a = shoppingContext.m148775a()) == null || (multiItemContextInputM146515a = abstractC46506w0M148775a.m146515a()) == null || (packageType = multiItemContextInputM146515a.getPackageType()) == null) {
            packageType = ak2.f187883l;
        }
        ak2 ak2Var = packageType;
        if (detailCriteriaInput != null && (flightsSearchContext = detailCriteriaInput.getFlightsSearchContext()) != null && (tripType = flightsSearchContext.getTripType()) != null) {
            rawValue = tripType.getRawValue();
        }
        packagesNavigationSource.navigateFromUDPToFlightJourneySummaryDetailsFragment(new SelectedFareData(strValueOf, strM146515a, null, arrayList, id4, rawValue, ak2Var, 4, null), flightDetailsSheetData.getSelectedId(), flightDetailsSheetData.getToolbarData());
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public void handleGTCardInteraction(@NotNull AbstractC87370i interaction) {
        MultiItemSessionInfo multiItemSessionInfo;
        String sessionId;
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        if (!(interaction instanceof AbstractC87370i.SummaryFooterViewButtonAction) || (multiItemSessionInfo = this.udpCachedSession) == null || (sessionId = multiItemSessionInfo.getSessionId()) == null) {
            return;
        }
        List<String> list = this.udpCachedGTOfferToken;
        AbstractC87370i.SummaryFooterViewButtonAction summaryFooterViewButtonAction = (AbstractC87370i.SummaryFooterViewButtonAction) interaction;
        String actionName = summaryFooterViewButtonAction.getActionName();
        if (Intrinsics.m123810e(actionName, GTAction.AddToTrip.getActionName())) {
            CollectionsExtKt.addIfNonNull(list, summaryFooterViewButtonAction.getPayLoad());
            handleAddToPackage$default(this, sessionId, null, null, null, C41062e.m123518e(provideGTKeyInput(summaryFooterViewButtonAction.getPayLoad())), 14, null);
        } else if (Intrinsics.m123810e(actionName, GTAction.RemoveFromTrip.getActionName())) {
            list.remove(summaryFooterViewButtonAction.getPayLoad());
            handleRemoveFromPackage$default(this, sessionId, null, null, null, C41062e.m123518e(provideGTKeyInput(summaryFooterViewButtonAction.getPayLoad())), 14, null);
        }
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public void handleLodgingCardFooterButtonClick(@NotNull String actionId, @NotNull String misId) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        Intrinsics.checkNotNullParameter(misId, "misId");
        if (Intrinsics.m123810e(actionId, PackagesConstants.CHANGE_STAY_ACTION_ID)) {
            this.navigationSource.handleChangeAction(new ResultsTemplateActions.PackagesStepIndicatorItemAction(0, null, misId, null, EnumC59477f.f236302d, C41081x.m123629e()));
        }
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public void handleLodgingChangeRoomButtonClick(@NotNull RatePlan ratePlan) {
        Intrinsics.checkNotNullParameter(ratePlan, "ratePlan");
        MultiItemSessionInfo session = this.packagesSharedViewModel.getSession(PkgScreen.UDP);
        String sessionId = session != null ? session.getSessionId() : null;
        if (sessionId == null) {
            sessionId = "";
        }
        com.expedia.packages.udp.extensions.PackagesUdpExtensions packagesUdpExtensions = com.expedia.packages.udp.extensions.PackagesUdpExtensions.INSTANCE;
        invokeSelectProducts(sessionId, packagesUdpExtensions.toPriceToken(ratePlan), packagesUdpExtensions.toSelectedProducts(ratePlan));
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public void handleRoomDetailsLinkClick(@NotNull RatePlan ratePlan) {
        Intrinsics.checkNotNullParameter(ratePlan, "ratePlan");
        MultiItemSessionInfo session = this.packagesSharedViewModel.getSession(PkgScreen.UDP);
        String sessionId = session != null ? session.getSessionId() : null;
        if (sessionId == null) {
            sessionId = "";
        }
        com.expedia.packages.udp.extensions.PackagesUdpExtensions packagesUdpExtensions = com.expedia.packages.udp.extensions.PackagesUdpExtensions.INSTANCE;
        invokeSelectProducts(sessionId, packagesUdpExtensions.toPriceToken(ratePlan), packagesUdpExtensions.toSelectedProducts(ratePlan));
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public void handleSaveItemStateChange(View view, @NotNull PackageInteraction packageInteraction) {
        Intrinsics.checkNotNullParameter(packageInteraction, "packageInteraction");
        if (packageInteraction instanceof PackageInteraction.SaveTripItemLoadingState) {
            this._tripSaveItemLoader.mo18675p(Boolean.valueOf(((PackageInteraction.SaveTripItemLoadingState) packageInteraction).getIsLoading()));
        } else {
            if (!(packageInteraction instanceof PackageInteraction.SaveTripItemResponse)) {
                throw new NoWhenBranchMatchedException();
            }
            if (view != null) {
                this.tripsViewDataHandler.handle(view, null, ((PackageInteraction.SaveTripItemResponse) packageInteraction).getTripsViewData());
            }
        }
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public void handleSponsoredContentAction(@NotNull AbstractC37958f sponsoredContentAction) {
        Intrinsics.checkNotNullParameter(sponsoredContentAction, "sponsoredContentAction");
        if (!(sponsoredContentAction instanceof AbstractC37958f.AdImpressionCallback)) {
            if (sponsoredContentAction instanceof AbstractC37958f.BeaconCallback) {
                fireRenderBeacon(((AbstractC37958f.BeaconCallback) sponsoredContentAction).getUrl());
            }
        } else {
            ClientSideAnalytics clientSideAnalytics = ((AbstractC37958f.AdImpressionCallback) sponsoredContentAction).getClientSideAnalytics();
            if (clientSideAnalytics != null) {
                trackInterstitialAdImpression(clientSideAnalytics);
            }
        }
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public void handleStayDetailsLinkClick(@NotNull LodgingCard.OnShoppingNavigateToURI linkAction, @NotNull String propertyId) {
        String orDefault;
        Intrinsics.checkNotNullParameter(linkAction, "linkAction");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        if (!Intrinsics.m123810e(linkAction.getActionId(), "propertyDetailsId") || (orDefault = new UriParameterExtractor(linkAction.getResource().getValue()).extractParameters().getOrDefault("misId", null)) == null) {
            return;
        }
        Log.m40552d("UDPViewModel", propertyId + " \n\n " + orDefault);
        this.navigationSource.navigateFromUdpToPdp(propertyId, orDefault);
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public void handleStepIndicatorClick(int legNumber, @NotNull StepIndicatorData stepIndicatorData) {
        Intrinsics.checkNotNullParameter(stepIndicatorData, "stepIndicatorData");
        InterfaceViewOnClickListenerC59475d interfaceViewOnClickListenerC59475d = stepIndicatorData.m186023c().get(legNumber);
        if (interfaceViewOnClickListenerC59475d instanceof ResultTemplateStepIndicatorItemData) {
            ResultTemplateStepIndicatorItemData resultTemplateStepIndicatorItemData = (ResultTemplateStepIndicatorItemData) interfaceViewOnClickListenerC59475d;
            if (resultTemplateStepIndicatorItemData.getAction() != null) {
                ResultsTemplateActions action = resultTemplateStepIndicatorItemData.getAction();
                PackagesNavigationSource packagesNavigationSource = this.navigationSource;
                ResultsTemplateActions action2 = resultTemplateStepIndicatorItemData.getAction();
                Intrinsics.m123813h(action2, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.commerce.action.ResultsTemplateActions");
                packagesNavigationSource.handleChangeAction(action2);
                if (action instanceof ResultsTemplateActions.PackagesStepIndicatorItemAction) {
                    StepIndicatorTracking stepIndicatorTracking = this.stepIndicatorTracking;
                    Set<Analytics.Click> analytics = ((ResultsTemplateActions.PackagesStepIndicatorItemAction) action).getAnalytics();
                    ArrayList arrayList = new ArrayList(C41064g.m123540y(analytics, 10));
                    for (Analytics.Click click : analytics) {
                        arrayList.add(new Pair<>(click.getReferrerId(), click.getLinkName()));
                    }
                    stepIndicatorTracking.trackClick(arrayList);
                }
            }
        }
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public boolean isFlightDetailsLinkTnlEnabled() {
        return ((Boolean) this.isFlightDetailsLinkTnlEnabled.getValue()).booleanValue();
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public boolean isInterstitialAdEnabled() {
        return ((Boolean) this.isInterstitialAdEnabled.getValue()).booleanValue();
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public boolean isPackageDetailQuerySplitEnabled() {
        return ((Boolean) this.isPackageDetailQuerySplitEnabled.getValue()).booleanValue();
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public boolean isSharedUIGTCarouselEnabled() {
        return this.tnLEvaluator.isVariantOne(TnLMVTValue.PACKAGES_UDP_SHARED_UI_GT_CAROUSEL, true);
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public boolean isTalkBackEnabled() {
        return this.accessibilityState.isEnabled();
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public boolean isUDPCancelRefundEnabled() {
        return this.tnLEvaluator.isVariantOne(TnLMVTValue.PACKAGES_UDP_REFUND_CANCELATION, true);
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public boolean isUDPPerformanceImprovementEnabled() {
        return ((Boolean) this.isUDPPerformanceImprovementEnabled.getValue()).booleanValue();
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public void makeCustomerNotificationsCall() {
        NotificationOptionalContextInput notificationOptionalContextInput = new NotificationOptionalContextInput(null, null, null, null, null, AbstractC46506w0.INSTANCE.m146519c(getJourneyCriteriaListForPackageResults(this.packagesSharedViewModel.getPackageSearchParams())), null, null, null, null, null, null, null, 8159, null);
        this.notificationOptionalContextSubject.onNext(notificationOptionalContextInput);
        InterfaceC83962c interfaceC83962cSubscribe = this.notificationSpinnerService.inlineNotification(xx1.f206409m, zl2.f207715k, notificationOptionalContextInput, af2.f187794g).subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.makeCustomerNotificationsCall.1
            @Override // zs3.InterfaceC88517g
            public final void accept(C46469e<InlineNotificationQuery.Data> it) {
                InlineNotificationQuery.Notification notification;
                Intrinsics.checkNotNullParameter(it, "it");
                C78332b<CustomerNotificationsData> customerNotificationsDataSubject = PackagesUDPFragmentViewModelImpl.this.getCustomerNotificationsDataSubject();
                InlineNotificationQuery.Data data = (InlineNotificationQuery.Data) it.data;
                ObserverExtensionsKt.safeOnNext(customerNotificationsDataSubject, (data == null || (notification = data.getNotification()) == null) ? null : PackagesGraphQLExtensions.INSTANCE.toCustomerNotificationsData(notification));
            }
        }, new InterfaceC88517g() { // from class: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.makeCustomerNotificationsCall.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public void navigateToSearch() {
        this.navigationSource.navigateToSearch();
    }

    @Override // com.expedia.packages.common.BaseViewModel, androidx.view.AbstractC4086d1
    public void onCleared() {
        super.onCleared();
        this.extensions.remove(Component.UDPPackageDetail.INSTANCE);
        this.extensions.remove(Component.StepIndicator.INSTANCE);
        this.extensions.remove(Component.UDPPrepareCheckout.INSTANCE);
        getCompositeDisposable().dispose();
        this.rumTrackerProvider.trackEvent(new ViewUnload(getScreenId().getId(), null, 2, null));
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public void onLodgingCardLoaded() {
        this.rumTrackerProvider.trackEvent(new ComponentReadyForInteraction(getScreenId().getId(), PackagesUDPComponentId.PACKAGE_LODGING_PRODUCT_CARD.getId(), 0, null, 12, null));
        if (isUDPPerformanceImprovementEnabled()) {
            stopUDPPerformanceTracker();
            this._packageNewLoaderProgress.setValue(new AbstractC76863d.Success(Unit.f159932a, false, null, null, 14, null));
        }
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public void setAncillaryDetails(@NotNull AndroidFlightsAncillarySummaryLoadingQuery.Data ancillaryDetails, @NotNull FlightsConstants.FlightsAncillaryType type) {
        Intrinsics.checkNotNullParameter(ancillaryDetails, "ancillaryDetails");
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == FlightsConstants.FlightsAncillaryType.SEAT) {
            this.flightsSeatDataHandler.setAncillaryDetails(ancillaryDetails);
            this.flightsSeatDataHandler.setPackageAncillaryPath(true);
        } else if (type == FlightsConstants.FlightsAncillaryType.BAG) {
            this.flightsBaggageDataHandler.setAncillaryDetails(ancillaryDetails);
            this.flightsBaggageDataHandler.setPackageAncillaryPath(true);
        }
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public void setAncillaryResult(String id4, String error, FlightsConstants.FlightsAncillaryType type) {
        if (type == FlightsConstants.FlightsAncillaryType.SEAT) {
            this.flightsSeatDataHandler.setAncillaryId(id4);
            this.flightsSeatDataHandler.setInlineErrorMessage(error);
        } else if (type == FlightsConstants.FlightsAncillaryType.BAG) {
            this.flightsBaggageDataHandler.setAncillaryId(id4);
            this.flightsBaggageDataHandler.setInlineErrorMessage(error);
        }
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public void setDefaultFlightComponentErrorData(PackagesError packagesError) {
        this.defaultFlightComponentErrorData = packagesError;
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public void setLodgingErrorCardData(PackagesError packagesError) {
        this.lodgingErrorCardData = packagesError;
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public boolean shouldShowPopupOnBackPress() {
        String str = this.udpInitialSessionId;
        if (str == null) {
            return false;
        }
        MultiItemSessionInfo multiItemSessionInfo = this.udpCachedSession;
        return !Intrinsics.m123810e(str, multiItemSessionInfo != null ? multiItemSessionInfo.getSessionId() : null);
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public boolean showLXCarouselInUDP() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.LX_CAROUSEL_IN_UDP, true);
    }

    public final Object showToastMessage(@NotNull String str, @NotNull EnumC2739f3 enumC2739f3, @NotNull Continuation<? super Unit> continuation) {
        Object objShowToastBanner = this.packagesToastDisplayController.showToastBanner(new InterfaceC2728d3(enumC2739f3, str) { // from class: com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl.showToastMessage.2
            private final String actionLabel = "";
            private final EnumC2739f3 duration;
            private final String message;

            {
                this.duration = enumC2739f3;
                this.message = str;
            }

            @Override // androidx.compose.material.InterfaceC2728d3
            public String getActionLabel() {
                return this.actionLabel;
            }

            @Override // androidx.compose.material.InterfaceC2728d3
            public EnumC2739f3 getDuration() {
                return this.duration;
            }

            @Override // androidx.compose.material.InterfaceC2728d3
            public String getMessage() {
                return this.message;
            }

            @Override // androidx.compose.material.InterfaceC2728d3
            public void dismiss() {
            }

            @Override // androidx.compose.material.InterfaceC2728d3
            public void performAction() {
            }
        }, continuation);
        return objShowToastBanner == C23268a.m68194g() ? objShowToastBanner : Unit.f159932a;
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public void syncSharedSessionCache() {
        MultiItemSessionInfo multiItemSessionInfo;
        PackagesSharedViewModel packagesSharedViewModel = this.packagesSharedViewModel;
        PkgScreen pkgScreen = PkgScreen.UDP;
        MultiItemSessionInfo session = packagesSharedViewModel.getSession(pkgScreen);
        if ((session != null ? session.getSessionId() : null) != null || (multiItemSessionInfo = this.udpCachedSession) == null) {
            return;
        }
        PackagesSharedViewModel.setSession$default(this.packagesSharedViewModel, multiItemSessionInfo, pkgScreen, false, 4, null);
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public void trackInterstitialAdImpression(@NotNull ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
        this.interstitialAdTracking.trackImpression(clientSideAnalytics);
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    public void trackPrepareCheckoutData(@NotNull ClickAnalytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.prepareCheckoutTracking.trackClickEvent(com.expedia.packages.udp.extensions.PackagesUdpExtensions.INSTANCE.toAnalytics(analytics));
    }

    @Override // com.expedia.packages.udp.PackagesUDPFragmentViewModel
    @NotNull
    public PackagesUDPTracking getPackageUDPTracking() {
        return this.packageUDPTracking;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void makeTripSaveItemCall$lambda$17$lambda$16() {
    }
}
