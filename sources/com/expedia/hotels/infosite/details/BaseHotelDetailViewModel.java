package com.expedia.hotels.infosite.details;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import android.view.View;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import bc2.LodgingStatusBarUiState;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.analytics.tracking.HotelTravelerSelectorTracker;
import com.expedia.analytics.tracking.stepIndicator.StepIndicatorTracking;
import com.expedia.android.design.component.datepicker.CalendarTracking;
import com.expedia.android.design.component.datepicker.CustomDateTitleProvider;
import com.expedia.android.design.component.datepicker.UDSDatePicker;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.banner.UDSBannerWidgetViewModel;
import com.expedia.bookings.androidcommon.bitmaps.HotelMedia;
import com.expedia.bookings.androidcommon.calendar.CalendarRules;
import com.expedia.bookings.androidcommon.calendar.UDSDatePickerFactory;
import com.expedia.bookings.androidcommon.commerce.action.ResultsTemplateActions;
import com.expedia.bookings.androidcommon.commerce.action.analytics.Analytics;
import com.expedia.bookings.androidcommon.commerce.uimodels.cells.stepindicator.ResultTemplateStepIndicatorItemData;
import com.expedia.bookings.androidcommon.commerce.uimodels.cells.stepindicator.ResultTemplateStepIndicatorViewModel;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.extensions.BoolExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.LoyaltyEarnInfoExtensionsKt;
import com.expedia.bookings.androidcommon.navigation.HotelLauncher;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.screenshotdetector.ScreenshotDetector;
import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModel;
import com.expedia.bookings.androidcommon.socialshare.NewGrowthViewModel;
import com.expedia.bookings.androidcommon.socialshare.ShareBannerProvider;
import com.expedia.bookings.androidcommon.socialshare.data.ShareData;
import com.expedia.bookings.androidcommon.socialshare.providers.GrowthMobileProvider;
import com.expedia.bookings.androidcommon.socialshare.utils.ShareScreenshot;
import com.expedia.bookings.androidcommon.sponsoredcontent.MeSoRumUtilsKt;
import com.expedia.bookings.androidcommon.sponsoredcontent.MesoEventCollectorDataSource;
import com.expedia.bookings.androidcommon.travelerselector.TravelerSelectorFragment;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.Room;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.StepData;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.TravelerSelectionInfo;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.TravelerType;
import com.expedia.bookings.androidcommon.travelerselector.utils.HotelConfig;
import com.expedia.bookings.androidcommon.travelerselector.utils.TravelerSelectorFactoryImpl;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.androidcommon.utils.MapSettings;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.androidcommon.utils.PhoneCallUtil;
import com.expedia.bookings.androidcommon.utils.SnackbarProvider;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.ApiError;
import com.expedia.bookings.data.LodgingType;
import com.expedia.bookings.data.hotels.Hotel;
import com.expedia.bookings.data.hotels.HotelFeeType;
import com.expedia.bookings.data.hotels.HotelOfferErrorMessage;
import com.expedia.bookings.data.hotels.HotelOffersResponse;
import com.expedia.bookings.data.hotels.HotelRate;
import com.expedia.bookings.data.hotels.HotelSearchMessageResult;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.data.hotels.PriceSummary;
import com.expedia.bookings.data.hotels.ReviewSummary;
import com.expedia.bookings.data.hotels.SearchOfferData;
import com.expedia.bookings.data.hotels.SingleUnitOffer;
import com.expedia.bookings.data.hotels.SpaceDetails;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.bookings.data.payment.LoyaltyEarnInfo;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.data.utils.AssetProvider;
import com.expedia.bookings.deeplink.DeeplinkSourceInfo;
import com.expedia.bookings.deeplink.DeeplinkSourceInfoKt;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.extensions.HotelGraphQLOfferExtensionsKt;
import com.expedia.bookings.extensions.LocalDateGraphQLExtensionKt;
import com.expedia.bookings.extensions.ObservableOld;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.features.Features;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.lodging.LodgingPriceAlertsDataPersistence;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.platformfeatures.Money;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.data.utils.LocaleProvider;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogLevel;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.platformfeatures.user.IUser;
import com.expedia.bookings.platformfeatures.user.LoyaltyMembershipTier;
import com.expedia.bookings.platformfeatures.user.UserLoginClosedListener;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.platformfeatures.user.UserLoyaltyMembershipInfo;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.bookings.utils.CollectionUtils;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.GuestRatingFormatter;
import com.expedia.bookings.utils.LoyaltyUtil;
import com.expedia.bookings.utils.RxKt;
import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import com.expedia.bookings.utils.Strings;
import com.expedia.bookings.utils.currency.CurrencyCodeProvider;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.data.HotelValueAddMappingImpl;
import com.expedia.hotels.data.VIPAccessInfo;
import com.expedia.hotels.extensions.PriceDataModelsToSharedUIConvertExtensionsKt;
import com.expedia.hotels.infosite.details.content.roomOffers.detail.HotelRoomDetailViewModel;
import com.expedia.hotels.infosite.details.content.topamenities.HotelDetailTopAmenitiesViewModel;
import com.expedia.hotels.infosite.details.event.PageUsableTimeEvent;
import com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel;
import com.expedia.hotels.infosite.gallery.data.ImageDownloadStatus;
import com.expedia.hotels.infosite.performance.PackagesPDPKeyComponents;
import com.expedia.hotels.infosite.performance.PdpKeyComponents;
import com.expedia.hotels.infosite.pricebreakdown.PriceDetailData;
import com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager;
import com.expedia.hotels.tracking.HotelTracking;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.expedia.hotels.utils.HotelPDPBannerHelper;
import com.expedia.hotels.utils.HotelResortFeeFormatter;
import com.expedia.hotels.utils.HotelTravelerParamsUtilsKt;
import com.expedia.hotels.utils.HotelUtils;
import com.expedia.hotels.utils.HotelsV2DataUtil;
import com.expedia.hotels.utils.LodgingContainerTNLKt;
import com.expedia.p125lx.common.MapConstants;
import com.expedia.performance.rum.utils.EvaluationDataExtensionsKt;
import com.expedia.performance.tracker.model.ScreenId;
import com.expedia.util.Optional;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.google.android.material.snackbar.Snackbar;
import com.p063eg.shareduicomponents.pricesummary.PriceSummaryData;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import cu3.C20691b;
import du3.C23268a;
import fm2.ProductCarouselConfigState;
import hz2.C33416e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kb2.TripsViewData;
import kotlin.EnumC73855f;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import lf2.AbstractC43754b;
import ma.AbstractC46506w0;
import md0.BooleanValueInput;
import md0.DateInput;
import md0.DateRangeInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.PropertyDateRangeInput;
import md0.PropertySearchCriteriaInput;
import md0.PropertyTravelAdTrackingInfoInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import md0.ax1;
import mr1.C53095d;
import n43.InterfaceC53684c;
import nd3.EnumC54975x;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.joda.time.LocalDate;
import p302hy.PropertyMapQuery;
import p397l3.C42822e;
import p43.InterfaceViewOnClickListenerC59475d;
import p43.StepIndicatorData;
import p497oy.TrackingInfo;
import p556qy.PropertySummaryQuery;
import sy.PropertyUnitCategorization;
import sy.RatePlan;
import tj0.EnumC72667v;
import tj0.Error;
import tj0.InterfaceC72640c0;
import tj0.InterfaceC72669x;
import tj0.ViewInit;
import tj0.ViewUsable;
import tv2.C74237f0;
import vb2.InterfaceC77553f;
import vc2.PropertyGalleryAnalyticsData;
import vj0.InterfaceC77835d;
import vt3.C78331a;
import vt3.C78332b;
import wb2.InterfaceC79132l;
import ws3.AbstractC80849q;
import ws3.InterfaceC80856x;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;
import yg2.AbstractC85395g0;
import zg2.AbstractC87321w;
import zg2.PriceSummaryBottomSheetState;
import zk2.InterfaceC87968d;
import zs3.InterfaceC88513c;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;

/* compiled from: BaseHotelDetailViewModel.kt */
@Metadata(m122959d1 = {"\u0000¬\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bj\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u0013\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\t\b'\u0018\u00002\u00020\u0001:\u0006\u0098\u0007\u0099\u0007\u009a\u0007B\u008f\u0003\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200\u0012\u0006\u00103\u001a\u000202\u0012\u0006\u00105\u001a\u000204\u0012\u0006\u00107\u001a\u000206\u0012\u0006\u00109\u001a\u000208\u0012\u0006\u0010;\u001a\u00020:\u0012\u0006\u0010=\u001a\u00020<\u0012\u0006\u0010?\u001a\u00020>\u0012\u0006\u0010A\u001a\u00020@\u0012\u0006\u0010C\u001a\u00020B\u0012\u0006\u0010E\u001a\u00020D\u0012\u0006\u0010G\u001a\u00020F\u0012\u0006\u0010I\u001a\u00020H\u0012\u0006\u0010K\u001a\u00020J\u0012\u0006\u0010M\u001a\u00020L\u0012\u0006\u0010O\u001a\u00020N\u0012\u0006\u0010Q\u001a\u00020P\u0012\u0006\u0010S\u001a\u00020R\u0012\b\u0010U\u001a\u0004\u0018\u00010T\u0012\u0006\u0010W\u001a\u00020V\u0012\b\b\u0001\u0010Y\u001a\u00020X\u0012\u0006\u0010[\u001a\u00020Z\u0012\u0006\u0010]\u001a\u00020\\\u0012\u0006\u0010_\u001a\u00020^\u0012\u0006\u0010a\u001a\u00020`¢\u0006\u0004\bb\u0010cJ\u000f\u0010e\u001a\u00020dH\u0002¢\u0006\u0004\be\u0010fJ\u001f\u0010k\u001a\u00020d2\u0006\u0010h\u001a\u00020g2\u0006\u0010j\u001a\u00020iH\u0002¢\u0006\u0004\bk\u0010lJ\u0017\u0010o\u001a\u00020d2\u0006\u0010n\u001a\u00020mH\u0002¢\u0006\u0004\bo\u0010pJ\u001f\u0010q\u001a\u00020i2\u0006\u0010h\u001a\u00020g2\u0006\u0010j\u001a\u00020iH\u0002¢\u0006\u0004\bq\u0010rJ#\u0010v\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020i0u0u2\u0006\u0010t\u001a\u00020sH\u0002¢\u0006\u0004\bv\u0010wJ)\u0010y\u001a\b\u0012\u0004\u0012\u00020i0u2\u0012\u0010x\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020i0u0uH\u0002¢\u0006\u0004\by\u0010zJ\u0017\u0010|\u001a\u00020i2\u0006\u0010{\u001a\u00020sH\u0002¢\u0006\u0004\b|\u0010}J-\u0010\u0083\u0001\u001a\u00030\u0082\u00012\u0018\u0010\u0081\u0001\u001a\u0013\u0012\u0004\u0012\u00020\u007f0~j\t\u0012\u0004\u0012\u00020\u007f`\u0080\u0001H\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u001d\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0085\u00012\u0006\u0010{\u001a\u00020sH\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J)\u0010\u0089\u0001\u001a\u00020i2\u0006\u0010\u0005\u001a\u00020\u00042\r\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020i0uH\u0002¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u001a\u0010\u008b\u0001\u001a\u00020d2\u0006\u0010{\u001a\u00020sH\u0002¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J&\u0010\u0091\u0001\u001a\u00030\u0090\u00012\b\u0010\u008e\u0001\u001a\u00030\u008d\u00012\u0007\u0010\u008f\u0001\u001a\u00020iH\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u0011\u0010\u0093\u0001\u001a\u00020dH\u0002¢\u0006\u0005\b\u0093\u0001\u0010fJ\u0013\u0010\u0094\u0001\u001a\u00030\u0082\u0001H\u0002¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u0018\u0010\u0096\u0001\u001a\b\u0012\u0004\u0012\u00020i0uH\u0002¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u0011\u0010\u0098\u0001\u001a\u00020dH\u0002¢\u0006\u0005\b\u0098\u0001\u0010fJ\u0011\u0010\u0099\u0001\u001a\u00020dH\u0002¢\u0006\u0005\b\u0099\u0001\u0010fJ\u001c\u0010\u009b\u0001\u001a\u00020d2\b\u0010\u009a\u0001\u001a\u00030\u0085\u0001H&¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u001c\u0010\u009d\u0001\u001a\u00020d2\b\u0010\u009a\u0001\u001a\u00030\u0085\u0001H&¢\u0006\u0006\b\u009d\u0001\u0010\u009c\u0001J\u001d\u0010\u009e\u0001\u001a\u00030\u0082\u00012\b\u0010\u009a\u0001\u001a\u00030\u0085\u0001H&¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u0012\u0010 \u0001\u001a\u00020iH&¢\u0006\u0006\b \u0001\u0010¡\u0001J\u0012\u0010¢\u0001\u001a\u00020iH&¢\u0006\u0006\b¢\u0001\u0010¡\u0001J\u0012\u0010£\u0001\u001a\u00020iH&¢\u0006\u0006\b£\u0001\u0010¡\u0001J\u0013\u0010¤\u0001\u001a\u00030\u0082\u0001H&¢\u0006\u0006\b¤\u0001\u0010\u0095\u0001J\u0013\u0010¥\u0001\u001a\u00030\u0082\u0001H&¢\u0006\u0006\b¥\u0001\u0010\u0095\u0001J\u0013\u0010§\u0001\u001a\u00030¦\u0001H&¢\u0006\u0006\b§\u0001\u0010¨\u0001J\u0011\u0010©\u0001\u001a\u00020dH&¢\u0006\u0005\b©\u0001\u0010fJ\u0011\u0010ª\u0001\u001a\u00020dH&¢\u0006\u0005\bª\u0001\u0010fJ\u0011\u0010«\u0001\u001a\u00020dH&¢\u0006\u0005\b«\u0001\u0010fJ\u0011\u0010¬\u0001\u001a\u00020dH&¢\u0006\u0005\b¬\u0001\u0010fJ\u0011\u0010\u00ad\u0001\u001a\u00020dH&¢\u0006\u0005\b\u00ad\u0001\u0010fJ\u0011\u0010®\u0001\u001a\u00020dH&¢\u0006\u0005\b®\u0001\u0010fJ\u0011\u0010¯\u0001\u001a\u00020dH&¢\u0006\u0005\b¯\u0001\u0010fJ\u0011\u0010°\u0001\u001a\u00020dH&¢\u0006\u0005\b°\u0001\u0010fJ\u001c\u0010²\u0001\u001a\u00020d2\b\u0010±\u0001\u001a\u00030\u0082\u0001H&¢\u0006\u0006\b²\u0001\u0010³\u0001J\u0011\u0010´\u0001\u001a\u00020dH&¢\u0006\u0005\b´\u0001\u0010fJ\u001c\u0010¶\u0001\u001a\u00020d2\b\u0010µ\u0001\u001a\u00030\u0082\u0001H&¢\u0006\u0006\b¶\u0001\u0010³\u0001J\u0011\u0010·\u0001\u001a\u00020dH&¢\u0006\u0005\b·\u0001\u0010fJ\u0011\u0010¸\u0001\u001a\u00020dH&¢\u0006\u0005\b¸\u0001\u0010fJ\u0011\u0010¹\u0001\u001a\u00020dH&¢\u0006\u0005\b¹\u0001\u0010fJ\u0013\u0010º\u0001\u001a\u00030\u0082\u0001H&¢\u0006\u0006\bº\u0001\u0010\u0095\u0001J\u0013\u0010»\u0001\u001a\u00030\u0082\u0001H&¢\u0006\u0006\b»\u0001\u0010\u0095\u0001J\u0013\u0010¼\u0001\u001a\u00030\u0082\u0001H&¢\u0006\u0006\b¼\u0001\u0010\u0095\u0001J\u001f\u0010½\u0001\u001a\u00030\u0082\u00012\n\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0085\u0001H&¢\u0006\u0006\b½\u0001\u0010\u009f\u0001J\u001e\u0010¾\u0001\u001a\u00020i2\n\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0085\u0001H&¢\u0006\u0006\b¾\u0001\u0010¿\u0001J\u0012\u0010À\u0001\u001a\u00020iH&¢\u0006\u0006\bÀ\u0001\u0010¡\u0001J\u001d\u0010Â\u0001\u001a\u00030\u0082\u00012\b\u0010Á\u0001\u001a\u00030\u0082\u0001H&¢\u0006\u0006\bÂ\u0001\u0010Ã\u0001J\u0012\u0010Ä\u0001\u001a\u00020mH&¢\u0006\u0006\bÄ\u0001\u0010Å\u0001J\u0013\u0010Æ\u0001\u001a\u00030\u0082\u0001H&¢\u0006\u0006\bÆ\u0001\u0010\u0095\u0001J\u001e\u0010É\u0001\u001a\u00020d2\n\u0010È\u0001\u001a\u0005\u0018\u00010Ç\u0001H&¢\u0006\u0006\bÉ\u0001\u0010Ê\u0001J\u0015\u0010Ì\u0001\u001a\u0005\u0018\u00010Ë\u0001H&¢\u0006\u0006\bÌ\u0001\u0010Í\u0001J\u0013\u0010Î\u0001\u001a\u00030\u0082\u0001H&¢\u0006\u0006\bÎ\u0001\u0010\u0095\u0001J\u0013\u0010Ï\u0001\u001a\u00030\u0082\u0001H&¢\u0006\u0006\bÏ\u0001\u0010\u0095\u0001J*\u0010Ó\u0001\u001a\u00020d2\u0016\u0010Ò\u0001\u001a\u0011\u0012\u0005\u0012\u00030Ñ\u0001\u0012\u0005\u0012\u00030\u0082\u00010Ð\u0001H&¢\u0006\u0006\bÓ\u0001\u0010Ô\u0001J\u001c\u0010×\u0001\u001a\u00020d2\b\u0010Ö\u0001\u001a\u00030Õ\u0001H&¢\u0006\u0006\b×\u0001\u0010Ø\u0001J\u001c\u0010Ù\u0001\u001a\u00020d2\b\u0010Ö\u0001\u001a\u00030Õ\u0001H&¢\u0006\u0006\bÙ\u0001\u0010Ø\u0001J\u001c\u0010Ü\u0001\u001a\u00020d2\b\u0010Û\u0001\u001a\u00030Ú\u0001H&¢\u0006\u0006\bÜ\u0001\u0010Ý\u0001J\u001c\u0010Þ\u0001\u001a\u00020d2\b\u0010Û\u0001\u001a\u00030Ú\u0001H&¢\u0006\u0006\bÞ\u0001\u0010Ý\u0001J\u001c\u0010á\u0001\u001a\u00020d2\b\u0010à\u0001\u001a\u00030ß\u0001H&¢\u0006\u0006\bá\u0001\u0010â\u0001J\u0011\u0010ã\u0001\u001a\u00020dH&¢\u0006\u0005\bã\u0001\u0010fJ\u0011\u0010ä\u0001\u001a\u00020dH&¢\u0006\u0005\bä\u0001\u0010fJ\u0011\u0010å\u0001\u001a\u00020dH&¢\u0006\u0005\bå\u0001\u0010fJ\u0012\u0010æ\u0001\u001a\u00020mH&¢\u0006\u0006\bæ\u0001\u0010Å\u0001J'\u0010é\u0001\u001a\u00020d2\u0007\u0010ç\u0001\u001a\u00020m2\n\b\u0002\u0010è\u0001\u001a\u00030\u0082\u0001H&¢\u0006\u0006\bé\u0001\u0010ê\u0001J\u001a\u0010ì\u0001\u001a\u00020d2\u0007\u0010ë\u0001\u001a\u00020mH&¢\u0006\u0005\bì\u0001\u0010pJ\u001c\u0010î\u0001\u001a\u00020d2\b\u0010í\u0001\u001a\u00030\u0082\u0001H&¢\u0006\u0006\bî\u0001\u0010³\u0001J\u001b\u0010ð\u0001\u001a\u00020d2\u0007\u0010ï\u0001\u001a\u00020iH&¢\u0006\u0006\bð\u0001\u0010ñ\u0001J\u001c\u0010ô\u0001\u001a\u00020d2\b\u0010ó\u0001\u001a\u00030ò\u0001H&¢\u0006\u0006\bô\u0001\u0010õ\u0001J\u0013\u0010÷\u0001\u001a\u00030ö\u0001H&¢\u0006\u0006\b÷\u0001\u0010ø\u0001J%\u0010ü\u0001\u001a\u00020d2\u0007\u0010ù\u0001\u001a\u00020i2\b\u0010û\u0001\u001a\u00030ú\u0001H&¢\u0006\u0006\bü\u0001\u0010ý\u0001J\u001a\u0010\u0080\u0002\u001a\u00020d2\b\u0010ÿ\u0001\u001a\u00030þ\u0001¢\u0006\u0006\b\u0080\u0002\u0010\u0081\u0002J\u000f\u0010\u0082\u0002\u001a\u00020d¢\u0006\u0005\b\u0082\u0002\u0010fJ\u000f\u0010\u0083\u0002\u001a\u00020d¢\u0006\u0005\b\u0083\u0002\u0010fJ\u0011\u0010\u0084\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\b\u0084\u0002\u0010\u0095\u0001J\u0011\u0010\u0085\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\b\u0085\u0002\u0010\u0095\u0001J\u0011\u0010\u0086\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\b\u0086\u0002\u0010\u0095\u0001J\u0011\u0010\u0087\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\b\u0087\u0002\u0010\u0095\u0001J\u0011\u0010\u0088\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\b\u0088\u0002\u0010\u0095\u0001J\u0011\u0010\u0089\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\b\u0089\u0002\u0010\u0095\u0001J\u001b\u0010\u008d\u0002\u001a\u00030\u008c\u00022\b\u0010\u008b\u0002\u001a\u00030\u008a\u0002¢\u0006\u0006\b\u008d\u0002\u0010\u008e\u0002J\u0011\u0010\u008f\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\b\u008f\u0002\u0010\u0095\u0001J\u0011\u0010\u0090\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\b\u0090\u0002\u0010\u0095\u0001J\u0011\u0010\u0091\u0002\u001a\u00020dH\u0017¢\u0006\u0005\b\u0091\u0002\u0010fJ\u001a\u0010\u0092\u0002\u001a\u00020d2\b\u0010û\u0001\u001a\u00030ú\u0001¢\u0006\u0006\b\u0092\u0002\u0010\u0093\u0002Jd\u0010\u0097\u0002\u001aF\u0012\u0004\u0012\u00020i\u0012\u0017\u0012\u0015\u0012\u0005\u0012\u00030Ñ\u00010~j\n\u0012\u0005\u0012\u00030Ñ\u0001`\u0080\u00010\u0095\u0002j\"\u0012\u0004\u0012\u00020i\u0012\u0017\u0012\u0015\u0012\u0005\u0012\u00030Ñ\u00010~j\n\u0012\u0005\u0012\u00030Ñ\u0001`\u0080\u0001`\u0096\u00022\u000e\u0010\u0094\u0002\u001a\t\u0012\u0005\u0012\u00030Ñ\u00010u¢\u0006\u0006\b\u0097\u0002\u0010\u0098\u0002J\u000f\u0010\u0099\u0002\u001a\u00020d¢\u0006\u0005\b\u0099\u0002\u0010fJ\u001a\u0010\u009b\u0002\u001a\u00030\u0082\u00012\u0007\u0010\u009a\u0002\u001a\u00020s¢\u0006\u0006\b\u009b\u0002\u0010\u009c\u0002J\u001a\u0010\u009d\u0002\u001a\u00020d2\u0006\u0010{\u001a\u00020sH\u0015¢\u0006\u0006\b\u009d\u0002\u0010\u008c\u0001J\u001c\u0010\u009f\u0002\u001a\u00020i2\b\u0010\u009e\u0002\u001a\u00030\u0082\u0001H\u0016¢\u0006\u0006\b\u009f\u0002\u0010 \u0002J\u0011\u0010¢\u0002\u001a\u00030¡\u0002¢\u0006\u0006\b¢\u0002\u0010£\u0002J\u0018\u0010¤\u0002\u001a\u00020d2\u0006\u0010{\u001a\u00020s¢\u0006\u0006\b¤\u0002\u0010\u008c\u0001J\u0010\u0010¥\u0002\u001a\u00020i¢\u0006\u0006\b¥\u0002\u0010¡\u0001J\u0011\u0010¦\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\b¦\u0002\u0010\u0095\u0001J\u0011\u0010§\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\b§\u0002\u0010\u0095\u0001J\u0010\u0010¨\u0002\u001a\u00020i¢\u0006\u0006\b¨\u0002\u0010¡\u0001J\u001b\u0010¬\u0002\u001a\u00030«\u00022\b\u0010ª\u0002\u001a\u00030©\u0002¢\u0006\u0006\b¬\u0002\u0010\u00ad\u0002J\u0011\u0010®\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\b®\u0002\u0010\u0095\u0001J$\u0010³\u0002\u001a\u00020d2\b\u0010°\u0002\u001a\u00030¯\u00022\b\u0010²\u0002\u001a\u00030±\u0002¢\u0006\u0006\b³\u0002\u0010´\u0002J6\u0010¹\u0002\u001a\u00020\u007f2\b\u0010µ\u0002\u001a\u00030Ñ\u00012\u0007\u0010¶\u0002\u001a\u00020m2\u0007\u0010·\u0002\u001a\u00020m2\b\u0010¸\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\b¹\u0002\u0010º\u0002J\u0013\u0010»\u0002\u001a\u00030\u0082\u0001H\u0004¢\u0006\u0006\b»\u0002\u0010\u0095\u0001J\u0011\u0010¼\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\b¼\u0002\u0010\u0095\u0001J\u0011\u0010½\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\b½\u0002\u0010\u0095\u0001J\u0011\u0010¾\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\b¾\u0002\u0010\u0095\u0001J\u001b\u0010À\u0002\u001a\r\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010¿\u0002¢\u0006\u0006\bÀ\u0002\u0010Á\u0002J\u0011\u0010Ã\u0002\u001a\u00030Â\u0002¢\u0006\u0006\bÃ\u0002\u0010Ä\u0002J8\u0010È\u0002\u001a\u00020d2\u0007\u0010Å\u0002\u001a\u00020m2\u0011\b\u0002\u0010Æ\u0002\u001a\n\u0012\u0004\u0012\u00020m\u0018\u00010u2\n\b\u0002\u0010Ç\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\bÈ\u0002\u0010É\u0002J\u0011\u0010Ê\u0002\u001a\u00020dH\u0016¢\u0006\u0005\bÊ\u0002\u0010fJ\u001c\u0010Ì\u0002\u001a\u00020d2\b\u0010Ë\u0002\u001a\u00030\u0082\u0001H\u0016¢\u0006\u0006\bÌ\u0002\u0010³\u0001J6\u0010Ñ\u0002\u001a\u00020d2\n\u0010Î\u0002\u001a\u0005\u0018\u00010Í\u00022\n\u0010Ï\u0002\u001a\u0005\u0018\u00010Í\u00022\n\b\u0002\u0010Ð\u0002\u001a\u00030\u0082\u0001H\u0016¢\u0006\u0006\bÑ\u0002\u0010Ò\u0002J\u001c\u0010Õ\u0002\u001a\u00020d2\b\u0010Ô\u0002\u001a\u00030Ó\u0002H\u0016¢\u0006\u0006\bÕ\u0002\u0010Ö\u0002J\u0011\u0010×\u0002\u001a\u00020dH\u0016¢\u0006\u0005\b×\u0002\u0010fJ\u0015\u0010Ù\u0002\u001a\u0005\u0018\u00010Ø\u0002H\u0016¢\u0006\u0006\bÙ\u0002\u0010Ú\u0002J\u0011\u0010Û\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\bÛ\u0002\u0010\u0095\u0001J\u0011\u0010Ü\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\bÜ\u0002\u0010\u0095\u0001J\u001b\u0010Þ\u0002\u001a\u00020d2\t\u0010Ý\u0002\u001a\u0004\u0018\u00010i¢\u0006\u0006\bÞ\u0002\u0010ñ\u0001J\u001c\u0010â\u0002\u001a\u00020d2\b\u0010Û\u0001\u001a\u00030ß\u0002H\u0000¢\u0006\u0006\bà\u0002\u0010á\u0002J\u0011\u0010ã\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\bã\u0002\u0010\u0095\u0001J\u0011\u0010ä\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\bä\u0002\u0010\u0095\u0001J\u001b\u0010æ\u0002\u001a\u00030\u0082\u00012\b\u0010å\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\bæ\u0002\u0010Ã\u0001J\u0011\u0010ç\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\bç\u0002\u0010\u0095\u0001J\u0011\u0010è\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\bè\u0002\u0010\u0095\u0001J7\u0010í\u0002\u001a\u00020d2\b\u0010é\u0002\u001a\u00030\u0082\u00012\b\u0010ë\u0002\u001a\u00030ê\u00022\u0011\b\u0002\u0010ì\u0002\u001a\n\u0012\u0004\u0012\u00020i\u0018\u00010u¢\u0006\u0006\bí\u0002\u0010î\u0002J\u0011\u0010ï\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\bï\u0002\u0010\u0095\u0001J\u000f\u0010ð\u0002\u001a\u00020d¢\u0006\u0005\bð\u0002\u0010fJ\u000f\u0010ñ\u0002\u001a\u00020d¢\u0006\u0005\bñ\u0002\u0010fJ\u001c\u0010ò\u0002\u001a\u00020d2\n\u0010ë\u0002\u001a\u0005\u0018\u00010ê\u0002¢\u0006\u0006\bò\u0002\u0010ó\u0002J\u000f\u0010ô\u0002\u001a\u00020d¢\u0006\u0005\bô\u0002\u0010fJ\u000f\u0010õ\u0002\u001a\u00020d¢\u0006\u0005\bõ\u0002\u0010fJ\u0011\u0010ö\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\bö\u0002\u0010\u0095\u0001J\u0011\u0010÷\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\b÷\u0002\u0010\u0095\u0001J\u0011\u0010ø\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\bø\u0002\u0010\u0095\u0001J\u0011\u0010ù\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\bù\u0002\u0010\u0095\u0001J\u0014\u0010û\u0002\u001a\u0004\u0018\u00010iH\u0000¢\u0006\u0006\bú\u0002\u0010¡\u0001J\u0011\u0010ü\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\bü\u0002\u0010\u0095\u0001J\u0011\u0010ý\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\bý\u0002\u0010\u0095\u0001J\u0011\u0010þ\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\bþ\u0002\u0010\u0095\u0001J\u001d\u0010\u0080\u0003\u001a\u00030\u0082\u00012\n\b\u0002\u0010ÿ\u0002\u001a\u00030\u0082\u0001¢\u0006\u0006\b\u0080\u0003\u0010Ã\u0001J\u0011\u0010\u0082\u0003\u001a\u00030\u0081\u0003¢\u0006\u0006\b\u0082\u0003\u0010\u0083\u0003J\u000f\u0010\u0084\u0003\u001a\u00020d¢\u0006\u0005\b\u0084\u0003\u0010fJ\u0011\u0010\u0085\u0003\u001a\u00030\u0082\u0001¢\u0006\u0006\b\u0085\u0003\u0010\u0095\u0001J\u001e\u0010\u0088\u0003\u001a\u0010\u0012\u0005\u0012\u00030\u0087\u0003\u0012\u0004\u0012\u00020d0\u0086\u0003¢\u0006\u0006\b\u0088\u0003\u0010\u0089\u0003J\u0013\u0010\u008b\u0003\u001a\u00030\u008a\u0003H\u0007¢\u0006\u0006\b\u008b\u0003\u0010\u008c\u0003J\u001a\u0010\u008d\u0003\u001a\u00020d2\b\u0010û\u0001\u001a\u00030ú\u0001¢\u0006\u0006\b\u008d\u0003\u0010\u0093\u0002J\u0019\u0010\u008f\u0003\u001a\u00020d2\u0007\u0010\u008e\u0003\u001a\u00020i¢\u0006\u0006\b\u008f\u0003\u0010ñ\u0001J\u000f\u0010\u0090\u0003\u001a\u00020d¢\u0006\u0005\b\u0090\u0003\u0010fJ\u001a\u0010\u0092\u0003\u001a\u00020d2\b\u0010ÿ\u0001\u001a\u00030\u0091\u0003¢\u0006\u0006\b\u0092\u0003\u0010\u0093\u0003J<\u0010\u0097\u0003\u001a\u001d\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010i\u0012\u0007\u0012\u0005\u0018\u00010\u0082\u00010Ð\u0001\u0018\u00010\u0096\u00032\u000f\u0010\u0095\u0003\u001a\n\u0012\u0005\u0012\u00030\u0082\u00010\u0094\u0003¢\u0006\u0006\b\u0097\u0003\u0010\u0098\u0003R\u001a\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u000f\n\u0005\b\u0003\u0010\u0099\u0003\u001a\u0006\b\u009a\u0003\u0010\u009b\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\u000f\n\u0005\b\u0005\u0010\u009c\u0003\u001a\u0006\b\u009d\u0003\u0010\u009e\u0003R\u001a\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\u000f\n\u0005\b\u0007\u0010\u009f\u0003\u001a\u0006\b \u0003\u0010¡\u0003R\u001a\u0010\t\u001a\u00020\b8\u0006¢\u0006\u000f\n\u0005\b\t\u0010¢\u0003\u001a\u0006\b£\u0003\u0010¤\u0003R\u001d\u0010\u000b\u001a\u00020\n8\u0004X\u0084\u0004¢\u0006\u000f\n\u0005\b\u000b\u0010¥\u0003\u001a\u0006\b¦\u0003\u0010§\u0003R\u001a\u0010\r\u001a\u00020\f8\u0006¢\u0006\u000f\n\u0005\b\r\u0010¨\u0003\u001a\u0006\b©\u0003\u0010ª\u0003R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010«\u0003R\u0015\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010¬\u0003R\u0015\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010\u00ad\u0003R\u0015\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0015\u0010®\u0003R\u0015\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0017\u0010¯\u0003R\u001a\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\u000f\n\u0005\b\u0019\u0010°\u0003\u001a\u0006\b±\u0003\u0010²\u0003R\u0015\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001b\u0010³\u0003R\u0015\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001d\u0010´\u0003R\u0015\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001f\u0010µ\u0003R\u0015\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b#\u0010¶\u0003R\u001d\u0010%\u001a\u00020$8\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b%\u0010·\u0003\u001a\u0006\b¸\u0003\u0010¹\u0003R\u0015\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b'\u0010º\u0003R\u0015\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b)\u0010»\u0003R\u0015\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b+\u0010¼\u0003R\u0017\u0010-\u001a\u0004\u0018\u00010,8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b-\u0010½\u0003R\u0015\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b/\u0010¾\u0003R\u0015\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b1\u0010¿\u0003R\u0015\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b3\u0010À\u0003R\u0015\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b5\u0010Á\u0003R\u001a\u00107\u001a\u0002068\u0006¢\u0006\u000f\n\u0005\b7\u0010Â\u0003\u001a\u0006\bÃ\u0003\u0010Ä\u0003R\u001a\u00109\u001a\u0002088\u0006¢\u0006\u000f\n\u0005\b9\u0010Å\u0003\u001a\u0006\bÆ\u0003\u0010Ç\u0003R\u0015\u0010;\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b;\u0010È\u0003R\u001d\u0010=\u001a\u00020<8\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b=\u0010É\u0003\u001a\u0006\bÊ\u0003\u0010Ë\u0003R\u001a\u0010?\u001a\u00020>8\u0006¢\u0006\u000f\n\u0005\b?\u0010Ì\u0003\u001a\u0006\bÍ\u0003\u0010Î\u0003R\u001a\u0010A\u001a\u00020@8\u0006¢\u0006\u000f\n\u0005\bA\u0010Ï\u0003\u001a\u0006\bÐ\u0003\u0010Ñ\u0003R\u001a\u0010C\u001a\u00020B8\u0006¢\u0006\u000f\n\u0005\bC\u0010Ò\u0003\u001a\u0006\bÓ\u0003\u0010Ô\u0003R\u001a\u0010E\u001a\u00020D8\u0006¢\u0006\u000f\n\u0005\bE\u0010Õ\u0003\u001a\u0006\bÖ\u0003\u0010×\u0003R\u001a\u0010G\u001a\u00020F8\u0006¢\u0006\u000f\n\u0005\bG\u0010Ø\u0003\u001a\u0006\bÙ\u0003\u0010Ú\u0003R\u001a\u0010I\u001a\u00020H8\u0006¢\u0006\u000f\n\u0005\bI\u0010Û\u0003\u001a\u0006\bÜ\u0003\u0010Ý\u0003R\u001a\u0010K\u001a\u00020J8\u0006¢\u0006\u000f\n\u0005\bK\u0010Þ\u0003\u001a\u0006\bß\u0003\u0010à\u0003R\u001a\u0010M\u001a\u00020L8\u0006¢\u0006\u000f\n\u0005\bM\u0010á\u0003\u001a\u0006\bâ\u0003\u0010ã\u0003R\u001a\u0010O\u001a\u00020N8\u0006¢\u0006\u000f\n\u0005\bO\u0010ä\u0003\u001a\u0006\bå\u0003\u0010æ\u0003R\u001a\u0010Q\u001a\u00020P8\u0006¢\u0006\u000f\n\u0005\bQ\u0010ç\u0003\u001a\u0006\bè\u0003\u0010é\u0003R\u001a\u0010S\u001a\u00020R8\u0006¢\u0006\u000f\n\u0005\bS\u0010ê\u0003\u001a\u0006\bë\u0003\u0010ì\u0003R)\u0010U\u001a\u0004\u0018\u00010T8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bU\u0010í\u0003\u001a\u0006\bî\u0003\u0010ï\u0003\"\u0006\bð\u0003\u0010ñ\u0003R\u001a\u0010W\u001a\u00020V8\u0006¢\u0006\u000f\n\u0005\bW\u0010ò\u0003\u001a\u0006\bó\u0003\u0010ô\u0003R\u001a\u0010Y\u001a\u00020X8\u0006¢\u0006\u000f\n\u0005\bY\u0010õ\u0003\u001a\u0006\bö\u0003\u0010÷\u0003R\u001a\u0010]\u001a\u00020\\8\u0006¢\u0006\u000f\n\u0005\b]\u0010ø\u0003\u001a\u0006\bù\u0003\u0010ú\u0003R\u001a\u0010_\u001a\u00020^8\u0006¢\u0006\u000f\n\u0005\b_\u0010û\u0003\u001a\u0006\bü\u0003\u0010ý\u0003R\u001a\u0010a\u001a\u00020`8\u0006¢\u0006\u000f\n\u0005\ba\u0010þ\u0003\u001a\u0006\bÿ\u0003\u0010\u0080\u0004RJ\u0010\u0083\u0004\u001a0\u0012+\u0012)\u0012\u0005\u0012\u00030Ñ\u0001\u0012\u0005\u0012\u00030\u0082\u0001 \u0082\u0004*\u0013\u0012\u0005\u0012\u00030Ñ\u0001\u0012\u0005\u0012\u00030\u0082\u0001\u0018\u00010Ð\u00010Ð\u00010\u0081\u00048\u0006¢\u0006\u0010\n\u0006\b\u0083\u0004\u0010\u0084\u0004\u001a\u0006\b\u0085\u0004\u0010\u0086\u0004RJ\u0010\u0087\u0004\u001a0\u0012+\u0012)\u0012\u0005\u0012\u00030Ñ\u0001\u0012\u0005\u0012\u00030\u0082\u0001 \u0082\u0004*\u0013\u0012\u0005\u0012\u00030Ñ\u0001\u0012\u0005\u0012\u00030\u0082\u0001\u0018\u00010Ð\u00010Ð\u00010\u0094\u00038\u0006¢\u0006\u0010\n\u0006\b\u0087\u0004\u0010\u0088\u0004\u001a\u0006\b\u0089\u0004\u0010\u008a\u0004R.\u0010\u008c\u0004\u001a\u0014\u0012\u000f\u0012\r \u0082\u0004*\u0005\u0018\u00010\u008b\u00040\u008b\u00040\u0094\u00038\u0006¢\u0006\u0010\n\u0006\b\u008c\u0004\u0010\u0088\u0004\u001a\u0006\b\u008d\u0004\u0010\u008a\u0004R8\u0010\u008e\u0004\u001a\u001e\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020i \u0082\u0004*\n\u0012\u0004\u0012\u00020i\u0018\u00010u0u0\u0081\u00048\u0006¢\u0006\u0010\n\u0006\b\u008e\u0004\u0010\u0084\u0004\u001a\u0006\b\u008f\u0004\u0010\u0086\u0004R,\u0010\u0090\u0004\u001a\u0012\u0012\r\u0012\u000b \u0082\u0004*\u0004\u0018\u00010d0d0\u0094\u00038\u0006¢\u0006\u0010\n\u0006\b\u0090\u0004\u0010\u0088\u0004\u001a\u0006\b\u0091\u0004\u0010\u008a\u0004R,\u0010\u0092\u0004\u001a\u0012\u0012\r\u0012\u000b \u0082\u0004*\u0004\u0018\u00010d0d0\u0094\u00038\u0006¢\u0006\u0010\n\u0006\b\u0092\u0004\u0010\u0088\u0004\u001a\u0006\b\u0093\u0004\u0010\u008a\u0004RJ\u0010\u0094\u0004\u001a0\u0012+\u0012)\u0012\u0005\u0012\u00030Ñ\u0001\u0012\u0005\u0012\u00030\u0082\u0001 \u0082\u0004*\u0013\u0012\u0005\u0012\u00030Ñ\u0001\u0012\u0005\u0012\u00030\u0082\u0001\u0018\u00010Ð\u00010Ð\u00010\u0081\u00048\u0006¢\u0006\u0010\n\u0006\b\u0094\u0004\u0010\u0084\u0004\u001a\u0006\b\u0095\u0004\u0010\u0086\u0004R,\u0010\u0096\u0004\u001a\u0012\u0012\r\u0012\u000b \u0082\u0004*\u0004\u0018\u00010i0i0\u0094\u00038\u0006¢\u0006\u0010\n\u0006\b\u0096\u0004\u0010\u0088\u0004\u001a\u0006\b\u0097\u0004\u0010\u008a\u0004R,\u0010\u0098\u0004\u001a\u0012\u0012\r\u0012\u000b \u0082\u0004*\u0004\u0018\u00010s0s0\u0081\u00048\u0006¢\u0006\u0010\n\u0006\b\u0098\u0004\u0010\u0084\u0004\u001a\u0006\b\u0099\u0004\u0010\u0086\u0004R,\u0010\u009a\u0004\u001a\u0012\u0012\r\u0012\u000b \u0082\u0004*\u0004\u0018\u00010i0i0\u0081\u00048\u0006¢\u0006\u0010\n\u0006\b\u009a\u0004\u0010\u0084\u0004\u001a\u0006\b\u009b\u0004\u0010\u0086\u0004R.\u0010\u009c\u0004\u001a\u0014\u0012\u000f\u0012\r \u0082\u0004*\u0005\u0018\u00010\u0082\u00010\u0082\u00010\u0081\u00048\u0006¢\u0006\u0010\n\u0006\b\u009c\u0004\u0010\u0084\u0004\u001a\u0006\b\u009d\u0004\u0010\u0086\u0004R'\u0010t\u001a\u00020s8\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0005\bt\u0010\u009e\u0004\u001a\u0006\b\u009f\u0004\u0010 \u0004\"\u0006\b¡\u0004\u0010\u008c\u0001R<\u0010¢\u0004\u001a\u0015\u0012\u0005\u0012\u00030Ñ\u00010~j\n\u0012\u0005\u0012\u00030Ñ\u0001`\u0080\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¢\u0004\u0010£\u0004\u001a\u0006\b¤\u0004\u0010¥\u0004\"\u0006\b¦\u0004\u0010§\u0004R.\u0010©\u0004\u001a\u0014\u0012\u000f\u0012\r \u0082\u0004*\u0005\u0018\u00010¨\u00040¨\u00040\u0081\u00048\u0006¢\u0006\u0010\n\u0006\b©\u0004\u0010\u0084\u0004\u001a\u0006\bª\u0004\u0010\u0086\u0004R\u001d\u0010¬\u0004\u001a\u00030«\u00048\u0006¢\u0006\u0010\n\u0006\b¬\u0004\u0010\u00ad\u0004\u001a\u0006\b®\u0004\u0010¯\u0004R*\u0010±\u0004\u001a\u0010\u0012\u000b\u0012\t0\u0082\u0001¢\u0006\u0003\b°\u00040\u0081\u00048\u0006¢\u0006\u0010\n\u0006\b±\u0004\u0010\u0084\u0004\u001a\u0006\b²\u0004\u0010\u0086\u0004RT\u0010´\u0004\u001a:\u00125\u00123\u0012\u0005\u0012\u00030³\u0004 \u0082\u0004*\u0019\u0012\u0005\u0012\u00030³\u0004\u0018\u00010~j\f\u0012\u0005\u0012\u00030³\u0004\u0018\u0001`\u0080\u00010~j\n\u0012\u0005\u0012\u00030³\u0004`\u0080\u00010\u0094\u00038\u0006¢\u0006\u0010\n\u0006\b´\u0004\u0010\u0088\u0004\u001a\u0006\bµ\u0004\u0010\u008a\u0004R,\u0010¶\u0004\u001a\u0012\u0012\r\u0012\u000b \u0082\u0004*\u0004\u0018\u00010i0i0\u0081\u00048\u0006¢\u0006\u0010\n\u0006\b¶\u0004\u0010\u0084\u0004\u001a\u0006\b·\u0004\u0010\u0086\u0004R,\u0010¸\u0004\u001a\u0012\u0012\r\u0012\u000b \u0082\u0004*\u0004\u0018\u00010i0i0\u0081\u00048\u0006¢\u0006\u0010\n\u0006\b¸\u0004\u0010\u0084\u0004\u001a\u0006\b¹\u0004\u0010\u0086\u0004RF\u0010º\u0004\u001a,\u0012'\u0012%\u0012\u0004\u0012\u00020i\u0012\u0004\u0012\u00020i \u0082\u0004*\u0011\u0012\u0004\u0012\u00020i\u0012\u0004\u0012\u00020i\u0018\u00010Ð\u00010Ð\u00010\u0081\u00048\u0006¢\u0006\u0010\n\u0006\bº\u0004\u0010\u0084\u0004\u001a\u0006\b»\u0004\u0010\u0086\u0004RT\u0010¼\u0004\u001a:\u00125\u00123\u0012\u0004\u0012\u00020i\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030Ñ\u00010u \u0082\u0004*\u0018\u0012\u0004\u0012\u00020i\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030Ñ\u00010u\u0018\u00010Ð\u00010Ð\u00010\u0081\u00048\u0006¢\u0006\u0010\n\u0006\b¼\u0004\u0010\u0084\u0004\u001a\u0006\b½\u0004\u0010\u0086\u0004R:\u0010¾\u0004\u001a \u0012\u001b\u0012\u0019\u0012\u0005\u0012\u00030Ñ\u0001 \u0082\u0004*\u000b\u0012\u0005\u0012\u00030Ñ\u0001\u0018\u00010u0u0\u0081\u00048\u0006¢\u0006\u0010\n\u0006\b¾\u0004\u0010\u0084\u0004\u001a\u0006\b¿\u0004\u0010\u0086\u0004RP\u0010À\u0004\u001a6\u00121\u0012/\u0012\u0004\u0012\u00020\u007f \u0082\u0004*\u0017\u0012\u0004\u0012\u00020\u007f\u0018\u00010~j\u000b\u0012\u0004\u0012\u00020\u007f\u0018\u0001`\u0080\u00010~j\t\u0012\u0004\u0012\u00020\u007f`\u0080\u00010\u0081\u00048\u0006¢\u0006\u0010\n\u0006\bÀ\u0004\u0010\u0084\u0004\u001a\u0006\bÁ\u0004\u0010\u0086\u0004R)\u0010Â\u0004\u001a\u000f\u0012\n\u0012\b0i¢\u0006\u0003\b°\u00040\u0081\u00048\u0006¢\u0006\u0010\n\u0006\bÂ\u0004\u0010\u0084\u0004\u001a\u0006\bÃ\u0004\u0010\u0086\u0004R,\u0010Ä\u0004\u001a\u0012\u0012\r\u0012\u000b \u0082\u0004*\u0004\u0018\u00010i0i0\u0081\u00048\u0006¢\u0006\u0010\n\u0006\bÄ\u0004\u0010\u0084\u0004\u001a\u0006\bÅ\u0004\u0010\u0086\u0004R.\u0010Æ\u0004\u001a\u0014\u0012\u000f\u0012\r \u0082\u0004*\u0005\u0018\u00010\u0082\u00010\u0082\u00010\u0094\u00038\u0006¢\u0006\u0010\n\u0006\bÆ\u0004\u0010\u0088\u0004\u001a\u0006\bÇ\u0004\u0010\u008a\u0004R,\u0010È\u0004\u001a\u0012\u0012\r\u0012\u000b \u0082\u0004*\u0004\u0018\u00010i0i0\u0081\u00048\u0006¢\u0006\u0010\n\u0006\bÈ\u0004\u0010\u0084\u0004\u001a\u0006\bÉ\u0004\u0010\u0086\u0004R,\u0010Ê\u0004\u001a\u0012\u0012\r\u0012\u000b \u0082\u0004*\u0004\u0018\u00010i0i0\u0081\u00048\u0006¢\u0006\u0010\n\u0006\bÊ\u0004\u0010\u0084\u0004\u001a\u0006\bË\u0004\u0010\u0086\u0004R,\u0010Ì\u0004\u001a\u0012\u0012\r\u0012\u000b \u0082\u0004*\u0004\u0018\u00010g0g0\u0081\u00048\u0006¢\u0006\u0010\n\u0006\bÌ\u0004\u0010\u0084\u0004\u001a\u0006\bÍ\u0004\u0010\u0086\u0004R,\u0010Î\u0004\u001a\u0012\u0012\r\u0012\u000b \u0082\u0004*\u0004\u0018\u00010i0i0\u0081\u00048\u0006¢\u0006\u0010\n\u0006\bÎ\u0004\u0010\u0084\u0004\u001a\u0006\bÏ\u0004\u0010\u0086\u0004R.\u0010Ð\u0004\u001a\u0014\u0012\u000f\u0012\r \u0082\u0004*\u0005\u0018\u00010\u0082\u00010\u0082\u00010\u0081\u00048\u0006¢\u0006\u0010\n\u0006\bÐ\u0004\u0010\u0084\u0004\u001a\u0006\bÑ\u0004\u0010\u0086\u0004R*\u0010Ò\u0004\u001a\u0010\u0012\u000b\u0012\t0\u0082\u0001¢\u0006\u0003\b°\u00040\u0081\u00048\u0006¢\u0006\u0010\n\u0006\bÒ\u0004\u0010\u0084\u0004\u001a\u0006\bÓ\u0004\u0010\u0086\u0004R,\u0010Ô\u0004\u001a\u0012\u0012\r\u0012\u000b \u0082\u0004*\u0004\u0018\u00010i0i0\u0081\u00048\u0006¢\u0006\u0010\n\u0006\bÔ\u0004\u0010\u0084\u0004\u001a\u0006\bÕ\u0004\u0010\u0086\u0004R,\u0010Ö\u0004\u001a\u0012\u0012\r\u0012\u000b \u0082\u0004*\u0004\u0018\u00010i0i0\u0081\u00048\u0006¢\u0006\u0010\n\u0006\bÖ\u0004\u0010\u0084\u0004\u001a\u0006\b×\u0004\u0010\u0086\u0004R,\u0010Ø\u0004\u001a\u0012\u0012\r\u0012\u000b \u0082\u0004*\u0004\u0018\u00010i0i0\u0081\u00048\u0006¢\u0006\u0010\n\u0006\bØ\u0004\u0010\u0084\u0004\u001a\u0006\bÙ\u0004\u0010\u0086\u0004R:\u0010Û\u0004\u001a \u0012\u001b\u0012\u0019\u0012\u0005\u0012\u00030Ú\u0004 \u0082\u0004*\u000b\u0012\u0005\u0012\u00030Ú\u0004\u0018\u00010u0u0\u0081\u00048\u0006¢\u0006\u0010\n\u0006\bÛ\u0004\u0010\u0084\u0004\u001a\u0006\bÜ\u0004\u0010\u0086\u0004R,\u0010Ý\u0004\u001a\u0012\u0012\r\u0012\u000b \u0082\u0004*\u0004\u0018\u00010i0i0\u0094\u00038\u0006¢\u0006\u0010\n\u0006\bÝ\u0004\u0010\u0088\u0004\u001a\u0006\bÞ\u0004\u0010\u008a\u0004R,\u0010ß\u0004\u001a\u0012\u0012\r\u0012\u000b \u0082\u0004*\u0004\u0018\u00010i0i0\u0081\u00048\u0006¢\u0006\u0010\n\u0006\bß\u0004\u0010\u0084\u0004\u001a\u0006\bà\u0004\u0010\u0086\u0004R,\u0010á\u0004\u001a\u0012\u0012\r\u0012\u000b \u0082\u0004*\u0004\u0018\u00010i0i0\u0094\u00038\u0006¢\u0006\u0010\n\u0006\bá\u0004\u0010\u0088\u0004\u001a\u0006\bâ\u0004\u0010\u008a\u0004R.\u0010ã\u0004\u001a\u0014\u0012\u000f\u0012\r \u0082\u0004*\u0005\u0018\u00010\u0082\u00010\u0082\u00010\u0094\u00038\u0006¢\u0006\u0010\n\u0006\bã\u0004\u0010\u0088\u0004\u001a\u0006\bä\u0004\u0010\u008a\u0004R.\u0010å\u0004\u001a\u0014\u0012\u000f\u0012\r \u0082\u0004*\u0005\u0018\u00010\u0082\u00010\u0082\u00010\u0094\u00038\u0006¢\u0006\u0010\n\u0006\bå\u0004\u0010\u0088\u0004\u001a\u0006\bæ\u0004\u0010\u008a\u0004R.\u0010ç\u0004\u001a\u0014\u0012\u000f\u0012\r \u0082\u0004*\u0005\u0018\u00010\u0082\u00010\u0082\u00010\u0094\u00038\u0006¢\u0006\u0010\n\u0006\bç\u0004\u0010\u0088\u0004\u001a\u0006\bè\u0004\u0010\u008a\u0004R,\u0010é\u0004\u001a\u0012\u0012\r\u0012\u000b \u0082\u0004*\u0004\u0018\u00010i0i0\u0081\u00048\u0006¢\u0006\u0010\n\u0006\bé\u0004\u0010\u0084\u0004\u001a\u0006\bê\u0004\u0010\u0086\u0004R.\u0010ë\u0004\u001a\u0014\u0012\u000f\u0012\r \u0082\u0004*\u0005\u0018\u00010\u0082\u00010\u0082\u00010\u0081\u00048\u0006¢\u0006\u0010\n\u0006\bë\u0004\u0010\u0084\u0004\u001a\u0006\bë\u0004\u0010\u0086\u0004R,\u0010ì\u0004\u001a\u0012\u0012\r\u0012\u000b \u0082\u0004*\u0004\u0018\u00010i0i0\u0094\u00038\u0006¢\u0006\u0010\n\u0006\bì\u0004\u0010\u0088\u0004\u001a\u0006\bí\u0004\u0010\u008a\u0004R,\u0010î\u0004\u001a\u0012\u0012\r\u0012\u000b \u0082\u0004*\u0004\u0018\u00010i0i0\u0081\u00048\u0006¢\u0006\u0010\n\u0006\bî\u0004\u0010\u0084\u0004\u001a\u0006\bï\u0004\u0010\u0086\u0004R,\u0010ð\u0004\u001a\u0012\u0012\r\u0012\u000b \u0082\u0004*\u0004\u0018\u00010i0i0\u0081\u00048\u0006¢\u0006\u0010\n\u0006\bð\u0004\u0010\u0084\u0004\u001a\u0006\bñ\u0004\u0010\u0086\u0004R)\u0010ò\u0004\u001a\u000f\u0012\n\u0012\b0m¢\u0006\u0003\b°\u00040\u0096\u00038\u0006¢\u0006\u0010\n\u0006\bò\u0004\u0010ó\u0004\u001a\u0006\bô\u0004\u0010õ\u0004R,\u0010ö\u0004\u001a\u0012\u0012\r\u0012\u000b \u0082\u0004*\u0004\u0018\u00010i0i0\u0081\u00048\u0006¢\u0006\u0010\n\u0006\bö\u0004\u0010\u0084\u0004\u001a\u0006\b÷\u0004\u0010\u0086\u0004R.\u0010ù\u0004\u001a\u0014\u0012\u000f\u0012\r \u0082\u0004*\u0005\u0018\u00010ø\u00040ø\u00040\u0081\u00048\u0006¢\u0006\u0010\n\u0006\bù\u0004\u0010\u0084\u0004\u001a\u0006\bú\u0004\u0010\u0086\u0004R.\u0010û\u0004\u001a\u0014\u0012\u000f\u0012\r \u0082\u0004*\u0005\u0018\u00010\u0082\u00010\u0082\u00010\u0081\u00048\u0006¢\u0006\u0010\n\u0006\bû\u0004\u0010\u0084\u0004\u001a\u0006\bü\u0004\u0010\u0086\u0004RF\u0010ý\u0004\u001a,\u0012'\u0012%\u0012\u0004\u0012\u00020i\u0012\u0004\u0012\u00020i \u0082\u0004*\u0011\u0012\u0004\u0012\u00020i\u0012\u0004\u0012\u00020i\u0018\u00010Ð\u00010Ð\u00010\u0081\u00048\u0006¢\u0006\u0010\n\u0006\bý\u0004\u0010\u0084\u0004\u001a\u0006\bþ\u0004\u0010\u0086\u0004R.\u0010ÿ\u0004\u001a\u0014\u0012\u000f\u0012\r \u0082\u0004*\u0005\u0018\u00010\u0082\u00010\u0082\u00010\u0094\u00038\u0006¢\u0006\u0010\n\u0006\bÿ\u0004\u0010\u0088\u0004\u001a\u0006\b\u0080\u0005\u0010\u008a\u0004R*\u0010\u0081\u0005\u001a\u0010\u0012\u000b\u0012\t0\u0082\u0001¢\u0006\u0003\b°\u00040\u0081\u00048\u0006¢\u0006\u0010\n\u0006\b\u0081\u0005\u0010\u0084\u0004\u001a\u0006\b\u0082\u0005\u0010\u0086\u0004R)\u0010\u0083\u0005\u001a\u000f\u0012\n\u0012\b0i¢\u0006\u0003\b°\u00040\u0081\u00048\u0006¢\u0006\u0010\n\u0006\b\u0083\u0005\u0010\u0084\u0004\u001a\u0006\b\u0084\u0005\u0010\u0086\u0004R,\u0010\u0085\u0005\u001a\u0012\u0012\r\u0012\u000b \u0082\u0004*\u0004\u0018\u00010i0i0\u0081\u00048\u0006¢\u0006\u0010\n\u0006\b\u0085\u0005\u0010\u0084\u0004\u001a\u0006\b\u0086\u0005\u0010\u0086\u0004R.\u0010\u0087\u0005\u001a\u0014\u0012\u000f\u0012\r \u0082\u0004*\u0005\u0018\u00010\u0082\u00010\u0082\u00010\u0081\u00048\u0006¢\u0006\u0010\n\u0006\b\u0087\u0005\u0010\u0084\u0004\u001a\u0006\b\u0088\u0005\u0010\u0086\u0004R$\u0010\u0089\u0005\u001a\n\u0012\u0005\u0012\u00030\u0082\u00010\u0081\u00048\u0006¢\u0006\u0010\n\u0006\b\u0089\u0005\u0010\u0084\u0004\u001a\u0006\b\u0089\u0005\u0010\u0086\u0004R6\u0010\u008a\u0005\u001a\u001c\u0012\u0017\u0012\u0015\u0012\u0007\u0012\u0005\u0018\u00010Í\u0002\u0012\u0007\u0012\u0005\u0018\u00010Í\u00020Ð\u00010\u0081\u00048\u0006¢\u0006\u0010\n\u0006\b\u008a\u0005\u0010\u0084\u0004\u001a\u0006\b\u008b\u0005\u0010\u0086\u0004R<\u0010\u008d\u0005\u001a\"\u0012\u001d\u0012\u001b\u0012\u0005\u0012\u00030\u0090\u0001 \u0082\u0004*\f\u0012\u0005\u0012\u00030\u0090\u0001\u0018\u00010\u008c\u00050\u008c\u00050\u0081\u00048\u0006¢\u0006\u0010\n\u0006\b\u008d\u0005\u0010\u0084\u0004\u001a\u0006\b\u008e\u0005\u0010\u0086\u0004R,\u0010\u008f\u0005\u001a\u0012\u0012\r\u0012\u000b \u0082\u0004*\u0004\u0018\u00010d0d0\u0094\u00038\u0006¢\u0006\u0010\n\u0006\b\u008f\u0005\u0010\u0088\u0004\u001a\u0006\b\u0090\u0005\u0010\u008a\u0004R.\u0010\u0092\u0005\u001a\u0014\u0012\u000f\u0012\r \u0082\u0004*\u0005\u0018\u00010\u0091\u00050\u0091\u00050\u0081\u00048\u0006¢\u0006\u0010\n\u0006\b\u0092\u0005\u0010\u0084\u0004\u001a\u0006\b\u0093\u0005\u0010\u0086\u0004R.\u0010\u0094\u0005\u001a\u0014\u0012\u000f\u0012\r \u0082\u0004*\u0005\u0018\u00010\u0082\u00010\u0082\u00010\u0094\u00038\u0006¢\u0006\u0010\n\u0006\b\u0094\u0005\u0010\u0088\u0004\u001a\u0006\b\u0095\u0005\u0010\u008a\u0004R,\u0010\u0096\u0005\u001a\u0012\u0012\r\u0012\u000b \u0082\u0004*\u0004\u0018\u00010d0d0\u0094\u00038\u0006¢\u0006\u0010\n\u0006\b\u0096\u0005\u0010\u0088\u0004\u001a\u0006\b\u0097\u0005\u0010\u008a\u0004R,\u0010\u0098\u0005\u001a\u0012\u0012\r\u0012\u000b \u0082\u0004*\u0004\u0018\u00010d0d0\u0094\u00038\u0006¢\u0006\u0010\n\u0006\b\u0098\u0005\u0010\u0088\u0004\u001a\u0006\b\u0099\u0005\u0010\u008a\u0004R,\u0010\u009a\u0005\u001a\u0012\u0012\r\u0012\u000b \u0082\u0004*\u0004\u0018\u00010d0d0\u0094\u00038\u0006¢\u0006\u0010\n\u0006\b\u009a\u0005\u0010\u0088\u0004\u001a\u0006\b\u009b\u0005\u0010\u008a\u0004R.\u0010\u009d\u0005\u001a\u0014\u0012\u000f\u0012\r \u0082\u0004*\u0005\u0018\u00010\u009c\u00050\u009c\u00050\u0094\u00038\u0006¢\u0006\u0010\n\u0006\b\u009d\u0005\u0010\u0088\u0004\u001a\u0006\b\u009e\u0005\u0010\u008a\u0004R*\u0010\u009f\u0005\u001a\u0010\u0012\u000b\u0012\t0\u0082\u0001¢\u0006\u0003\b°\u00040\u0081\u00048\u0006¢\u0006\u0010\n\u0006\b\u009f\u0005\u0010\u0084\u0004\u001a\u0006\b \u0005\u0010\u0086\u0004R*\u0010¡\u0005\u001a\u0010\u0012\u000b\u0012\t0\u0082\u0001¢\u0006\u0003\b°\u00040\u0081\u00048\u0006¢\u0006\u0010\n\u0006\b¡\u0005\u0010\u0084\u0004\u001a\u0006\b¢\u0005\u0010\u0086\u0004R.\u0010¤\u0005\u001a\u0014\u0012\u000f\u0012\r \u0082\u0004*\u0005\u0018\u00010£\u00050£\u00050\u0094\u00038\u0006¢\u0006\u0010\n\u0006\b¤\u0005\u0010\u0088\u0004\u001a\u0006\b¥\u0005\u0010\u008a\u0004R,\u0010¦\u0005\u001a\u0012\u0012\r\u0012\u000b \u0082\u0004*\u0004\u0018\u00010i0i0\u0081\u00048\u0006¢\u0006\u0010\n\u0006\b¦\u0005\u0010\u0084\u0004\u001a\u0006\b§\u0005\u0010\u0086\u0004R\u001d\u0010¨\u0005\u001a\u00030\u0082\u00018\u0006¢\u0006\u0010\n\u0006\b¨\u0005\u0010©\u0005\u001a\u0006\bª\u0005\u0010\u0095\u0001R,\u0010«\u0005\u001a\u0012\u0012\r\u0012\u000b \u0082\u0004*\u0004\u0018\u00010i0i0\u0094\u00038\u0006¢\u0006\u0010\n\u0006\b«\u0005\u0010\u0088\u0004\u001a\u0006\b¬\u0005\u0010\u008a\u0004R,\u0010\u00ad\u0005\u001a\u0012\u0012\r\u0012\u000b \u0082\u0004*\u0004\u0018\u00010d0d0\u0094\u00038\u0006¢\u0006\u0010\n\u0006\b\u00ad\u0005\u0010\u0088\u0004\u001a\u0006\b®\u0005\u0010\u008a\u0004R.\u0010°\u0005\u001a\u0014\u0012\u000f\u0012\r \u0082\u0004*\u0005\u0018\u00010¯\u00050¯\u00050\u0081\u00048\u0006¢\u0006\u0010\n\u0006\b°\u0005\u0010\u0084\u0004\u001a\u0006\b±\u0005\u0010\u0086\u0004R.\u0010²\u0005\u001a\u0014\u0012\u000f\u0012\r \u0082\u0004*\u0005\u0018\u00010©\u00020©\u00020\u0094\u00038\u0006¢\u0006\u0010\n\u0006\b²\u0005\u0010\u0088\u0004\u001a\u0006\b³\u0005\u0010\u008a\u0004R.\u0010µ\u0005\u001a\u0014\u0012\u000f\u0012\r \u0082\u0004*\u0005\u0018\u00010´\u00050´\u00050\u0094\u00038\u0006¢\u0006\u0010\n\u0006\bµ\u0005\u0010\u0088\u0004\u001a\u0006\b¶\u0005\u0010\u008a\u0004R.\u0010¸\u0005\u001a\u0014\u0012\u000f\u0012\r \u0082\u0004*\u0005\u0018\u00010·\u00050·\u00050\u0094\u00038\u0006¢\u0006\u0010\n\u0006\b¸\u0005\u0010\u0088\u0004\u001a\u0006\b¹\u0005\u0010\u008a\u0004R-\u0010»\u0005\u001a\u0013\u0012\u000e\u0012\f\u0012\u0007\u0012\u0005\u0018\u00010º\u00050\u008c\u00050\u0094\u00038\u0006¢\u0006\u0010\n\u0006\b»\u0005\u0010\u0088\u0004\u001a\u0006\b¼\u0005\u0010\u008a\u0004R$\u0010½\u0005\u001a\n\u0012\u0005\u0012\u00030·\u00050\u0094\u00038\u0006¢\u0006\u0010\n\u0006\b½\u0005\u0010\u0088\u0004\u001a\u0006\b¾\u0005\u0010\u008a\u0004R#\u0010¿\u0005\u001a\t\u0012\u0004\u0012\u00020i0\u0094\u00038\u0006¢\u0006\u0010\n\u0006\b¿\u0005\u0010\u0088\u0004\u001a\u0006\bÀ\u0005\u0010\u008a\u0004R,\u0010Â\u0005\u001a\u0005\u0018\u00010Á\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÂ\u0005\u0010Ã\u0005\u001a\u0006\bÄ\u0005\u0010Å\u0005\"\u0006\bÆ\u0005\u0010Ç\u0005R+\u0010È\u0005\u001a\u0004\u0018\u00010i8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÈ\u0005\u0010É\u0005\u001a\u0006\bÊ\u0005\u0010¡\u0001\"\u0006\bË\u0005\u0010ñ\u0001R,\u0010Í\u0005\u001a\u0005\u0018\u00010Ì\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÍ\u0005\u0010Î\u0005\u001a\u0006\bÏ\u0005\u0010Ð\u0005\"\u0006\bÑ\u0005\u0010Ò\u0005R*\u0010Ó\u0005\u001a\u00030\u0082\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÓ\u0005\u0010©\u0005\u001a\u0006\bÓ\u0005\u0010\u0095\u0001\"\u0006\bÔ\u0005\u0010³\u0001R(\u0010Õ\u0005\u001a\u00020m8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÕ\u0005\u0010Ö\u0005\u001a\u0006\b×\u0005\u0010Å\u0001\"\u0005\bØ\u0005\u0010pR\u001d\u0010Ú\u0005\u001a\u00030Ù\u00058\u0006¢\u0006\u0010\n\u0006\bÚ\u0005\u0010Û\u0005\u001a\u0006\bÜ\u0005\u0010Ý\u0005R\u001d\u0010Þ\u0005\u001a\u00030\u0082\u00018\u0006¢\u0006\u0010\n\u0006\bÞ\u0005\u0010©\u0005\u001a\u0006\bß\u0005\u0010\u0095\u0001R\u001d\u0010à\u0005\u001a\u00030\u0082\u00018\u0006¢\u0006\u0010\n\u0006\bà\u0005\u0010©\u0005\u001a\u0006\bà\u0005\u0010\u0095\u0001R\u001d\u0010á\u0005\u001a\u00030\u0082\u00018\u0006¢\u0006\u0010\n\u0006\bá\u0005\u0010©\u0005\u001a\u0006\bá\u0005\u0010\u0095\u0001R\u001d\u0010â\u0005\u001a\u00030\u0082\u00018\u0006¢\u0006\u0010\n\u0006\bâ\u0005\u0010©\u0005\u001a\u0006\bã\u0005\u0010\u0095\u0001R*\u0010ä\u0005\u001a\u00030\u0082\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bä\u0005\u0010©\u0005\u001a\u0006\bå\u0005\u0010\u0095\u0001\"\u0006\bæ\u0005\u0010³\u0001R*\u0010ç\u0005\u001a\u00030\u0082\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bç\u0005\u0010©\u0005\u001a\u0006\bè\u0005\u0010\u0095\u0001\"\u0006\bé\u0005\u0010³\u0001R\u001a\u0010ê\u0005\u001a\u00030\u0082\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bê\u0005\u0010©\u0005R\u0018\u0010ì\u0005\u001a\u00030ë\u00058\u0002X\u0082\u0004¢\u0006\b\n\u0006\bì\u0005\u0010í\u0005R\u001c\u0010ï\u0005\u001a\u0005\u0018\u00010î\u00058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bï\u0005\u0010ð\u0005R'\u0010ñ\u0005\u001a\u00030î\u00058\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bñ\u0005\u0010ð\u0005\u0012\u0005\bô\u0005\u0010f\u001a\u0006\bò\u0005\u0010ó\u0005RJ\u0010ö\u0005\u001a0\u0012+\u0012)\u0012\u0005\u0012\u00030õ\u0005\u0012\u0005\u0012\u00030\u008a\u0002 \u0082\u0004*\u0013\u0012\u0005\u0012\u00030õ\u0005\u0012\u0005\u0012\u00030\u008a\u0002\u0018\u00010Ð\u00010Ð\u00010\u0094\u00038\u0006¢\u0006\u0010\n\u0006\bö\u0005\u0010\u0088\u0004\u001a\u0006\b÷\u0005\u0010\u008a\u0004RJ\u0010ø\u0005\u001a0\u0012+\u0012)\u0012\u0005\u0012\u00030õ\u0005\u0012\u0005\u0012\u00030\u008a\u0002 \u0082\u0004*\u0013\u0012\u0005\u0012\u00030õ\u0005\u0012\u0005\u0012\u00030\u008a\u0002\u0018\u00010Ð\u00010Ð\u00010\u0094\u00038\u0006¢\u0006\u0010\n\u0006\bø\u0005\u0010\u0088\u0004\u001a\u0006\bù\u0005\u0010\u008a\u0004RJ\u0010ú\u0005\u001a0\u0012+\u0012)\u0012\u0005\u0012\u00030õ\u0005\u0012\u0005\u0012\u00030\u008a\u0002 \u0082\u0004*\u0013\u0012\u0005\u0012\u00030õ\u0005\u0012\u0005\u0012\u00030\u008a\u0002\u0018\u00010Ð\u00010Ð\u00010\u0094\u00038\u0006¢\u0006\u0010\n\u0006\bú\u0005\u0010\u0088\u0004\u001a\u0006\bû\u0005\u0010\u008a\u0004RJ\u0010ü\u0005\u001a0\u0012+\u0012)\u0012\u0005\u0012\u00030õ\u0005\u0012\u0005\u0012\u00030\u008a\u0002 \u0082\u0004*\u0013\u0012\u0005\u0012\u00030õ\u0005\u0012\u0005\u0012\u00030\u008a\u0002\u0018\u00010Ð\u00010Ð\u00010\u0094\u00038\u0006¢\u0006\u0010\n\u0006\bü\u0005\u0010\u0088\u0004\u001a\u0006\bý\u0005\u0010\u008a\u0004RV\u0010\u0080\u0006\u001a<\u00127\u00125\u0012\u0004\u0012\u00020i\u0012\f\u0012\n\u0012\u0005\u0012\u00030ÿ\u00050þ\u0005 \u0082\u0004*\u0019\u0012\u0004\u0012\u00020i\u0012\f\u0012\n\u0012\u0005\u0012\u00030ÿ\u00050þ\u0005\u0018\u00010Ð\u00010Ð\u00010\u0094\u00038\u0006¢\u0006\u0010\n\u0006\b\u0080\u0006\u0010\u0088\u0004\u001a\u0006\b\u0081\u0006\u0010\u008a\u0004R.\u0010\u0082\u0006\u001a\u0014\u0012\u000f\u0012\r \u0082\u0004*\u0005\u0018\u00010\u0087\u00030\u0087\u00030\u0094\u00038\u0006¢\u0006\u0010\n\u0006\b\u0082\u0006\u0010\u0088\u0004\u001a\u0006\b\u0083\u0006\u0010\u008a\u0004Rf\u0010\u0085\u0006\u001aL\u0012G\u0012E\u0012\u0005\u0012\u00030\u0082\u0001\u0012\u0005\u0012\u00030ê\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00020i\u0018\u00010u \u0082\u0004*!\u0012\u0005\u0012\u00030\u0082\u0001\u0012\u0005\u0012\u00030ê\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00020i\u0018\u00010u\u0018\u00010\u0084\u00060\u0084\u00060\u0094\u00038\u0006¢\u0006\u0010\n\u0006\b\u0085\u0006\u0010\u0088\u0004\u001a\u0006\b\u0086\u0006\u0010\u008a\u0004R:\u0010\u0087\u0006\u001a \u0012\u001b\u0012\u0019\u0012\u0005\u0012\u00030Ñ\u0001 \u0082\u0004*\u000b\u0012\u0005\u0012\u00030Ñ\u0001\u0018\u00010u0u0\u0094\u00038\u0006¢\u0006\u0010\n\u0006\b\u0087\u0006\u0010\u0088\u0004\u001a\u0006\b\u0088\u0006\u0010\u008a\u0004R,\u0010\u0089\u0006\u001a\u0005\u0018\u00010\u008b\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0089\u0006\u0010\u008a\u0006\u001a\u0006\b\u008b\u0006\u0010\u008c\u0006\"\u0006\b\u008d\u0006\u0010\u008e\u0006R!\u0010\u0094\u0006\u001a\u00030\u008f\u00068FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0090\u0006\u0010\u0091\u0006\u001a\u0006\b\u0092\u0006\u0010\u0093\u0006R(\u0010\u0095\u0006\u001a\u00020m8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0095\u0006\u0010Ö\u0005\u001a\u0006\b\u0096\u0006\u0010Å\u0001\"\u0005\b\u0097\u0006\u0010pR(\u0010\u0098\u0006\u001a\u00020m8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0098\u0006\u0010Ö\u0005\u001a\u0006\b\u0099\u0006\u0010Å\u0001\"\u0005\b\u009a\u0006\u0010pR,\u0010\u009b\u0006\u001a\u0005\u0018\u00010Ú\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u009b\u0006\u0010\u009c\u0006\u001a\u0006\b\u009d\u0006\u0010\u009e\u0006\"\u0006\b\u009f\u0006\u0010Ý\u0001R,\u0010 \u0006\u001a\u0005\u0018\u00010Ú\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b \u0006\u0010\u009c\u0006\u001a\u0006\b¡\u0006\u0010\u009e\u0006\"\u0006\b¢\u0006\u0010Ý\u0001R4\u0010¥\u0006\u001a\u00030£\u00062\b\u0010¤\u0006\u001a\u00030£\u00068\u0006@GX\u0086.¢\u0006\u0018\n\u0006\b¥\u0006\u0010¦\u0006\u001a\u0006\b§\u0006\u0010¨\u0006\"\u0006\b©\u0006\u0010ª\u0006R!\u0010¬\u0006\u001a\u00030\u0082\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b«\u0006\u0010\u0091\u0006\u001a\u0006\b¬\u0006\u0010\u0095\u0001R\u001d\u0010\u00ad\u0006\u001a\u00030\u0082\u00018\u0006¢\u0006\u0010\n\u0006\b\u00ad\u0006\u0010©\u0005\u001a\u0006\b®\u0006\u0010\u0095\u0001R,\u0010°\u0006\u001a\u0005\u0018\u00010¯\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b°\u0006\u0010±\u0006\u001a\u0006\b²\u0006\u0010³\u0006\"\u0006\b´\u0006\u0010µ\u0006R*\u0010¶\u0006\u001a\u00030\u0082\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¶\u0006\u0010©\u0005\u001a\u0006\b¶\u0006\u0010\u0095\u0001\"\u0006\b·\u0006\u0010³\u0001RD\u0010¸\u0006\u001a\u001d\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010i\u0012\u0007\u0012\u0005\u0018\u00010\u0082\u00010Ð\u0001\u0018\u00010\u0096\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¸\u0006\u0010ó\u0004\u001a\u0006\b¹\u0006\u0010õ\u0004\"\u0006\bº\u0006\u0010»\u0006R.\u0010½\u0006\u001a\u0014\u0012\u000f\u0012\r \u0082\u0004*\u0005\u0018\u00010¼\u00060¼\u00060\u0094\u00038\u0006¢\u0006\u0010\n\u0006\b½\u0006\u0010\u0088\u0004\u001a\u0006\b¾\u0006\u0010\u008a\u0004R,\u0010¿\u0006\u001a\u0012\u0012\r\u0012\u000b \u0082\u0004*\u0004\u0018\u00010d0d0\u0094\u00038\u0006¢\u0006\u0010\n\u0006\b¿\u0006\u0010\u0088\u0004\u001a\u0006\bÀ\u0006\u0010\u008a\u0004R,\u0010Á\u0006\u001a\u0012\u0012\r\u0012\u000b \u0082\u0004*\u0004\u0018\u00010s0s0\u0081\u00048\u0006¢\u0006\u0010\n\u0006\bÁ\u0006\u0010\u0084\u0004\u001a\u0006\bÂ\u0006\u0010\u0086\u0004R#\u0010Ä\u0006\u001a\t\u0012\u0004\u0012\u00020d0Ã\u00068\u0006¢\u0006\u0010\n\u0006\bÄ\u0006\u0010Å\u0006\u001a\u0006\bÆ\u0006\u0010Ç\u0006R\u001d\u0010É\u0006\u001a\u00030È\u00068\u0006¢\u0006\u0010\n\u0006\bÉ\u0006\u0010Ê\u0006\u001a\u0006\bË\u0006\u0010Ì\u0006R$\u0010Í\u0006\u001a\n\u0012\u0005\u0012\u00030\u0082\u00010\u0096\u00038\u0006¢\u0006\u0010\n\u0006\bÍ\u0006\u0010ó\u0004\u001a\u0006\bÎ\u0006\u0010õ\u0004R$\u0010Ï\u0006\u001a\n\u0012\u0005\u0012\u00030\u0082\u00010\u0096\u00038\u0006¢\u0006\u0010\n\u0006\bÏ\u0006\u0010ó\u0004\u001a\u0006\bÐ\u0006\u0010õ\u0004R$\u0010Ñ\u0006\u001a\n\u0012\u0005\u0012\u00030\u0082\u00010\u0096\u00038\u0006¢\u0006\u0010\n\u0006\bÑ\u0006\u0010ó\u0004\u001a\u0006\bÒ\u0006\u0010õ\u0004R$\u0010Ó\u0006\u001a\n\u0012\u0005\u0012\u00030\u0082\u00010\u0096\u00038\u0006¢\u0006\u0010\n\u0006\bÓ\u0006\u0010ó\u0004\u001a\u0006\bÔ\u0006\u0010õ\u0004R$\u0010Õ\u0006\u001a\n\u0012\u0005\u0012\u00030\u0082\u00010\u0096\u00038\u0006¢\u0006\u0010\n\u0006\bÕ\u0006\u0010ó\u0004\u001a\u0006\bÖ\u0006\u0010õ\u0004R.\u0010×\u0006\u001a\u0014\u0012\u000f\u0012\r \u0082\u0004*\u0005\u0018\u00010õ\u00050õ\u00050\u0081\u00048\u0006¢\u0006\u0010\n\u0006\b×\u0006\u0010\u0084\u0004\u001a\u0006\bØ\u0006\u0010\u0086\u0004R#\u0010Ù\u0006\u001a\t\u0012\u0004\u0012\u00020i0\u0096\u00038\u0006¢\u0006\u0010\n\u0006\bÙ\u0006\u0010ó\u0004\u001a\u0006\bÚ\u0006\u0010õ\u0004R$\u0010Û\u0006\u001a\n\u0012\u0005\u0012\u00030\u0082\u00010\u0096\u00038\u0006¢\u0006\u0010\n\u0006\bÛ\u0006\u0010ó\u0004\u001a\u0006\bÜ\u0006\u0010õ\u0004R'\u0010ß\u0006\u001a\n\u0012\u0005\u0012\u00030Þ\u00060Ý\u00068\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bß\u0006\u0010à\u0006\u001a\u0006\bá\u0006\u0010â\u0006R+\u0010ã\u0006\u001a\u0004\u0018\u00010i8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bã\u0006\u0010É\u0005\u001a\u0006\bä\u0006\u0010¡\u0001\"\u0006\bå\u0006\u0010ñ\u0001R!\u0010è\u0006\u001a\u00030\u0082\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bæ\u0006\u0010\u0091\u0006\u001a\u0006\bç\u0006\u0010\u0095\u0001R!\u0010ê\u0006\u001a\u00030\u0082\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bé\u0006\u0010\u0091\u0006\u001a\u0006\bê\u0006\u0010\u0095\u0001R!\u0010ì\u0006\u001a\u00030\u0082\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bë\u0006\u0010\u0091\u0006\u001a\u0006\bì\u0006\u0010\u0095\u0001R\u0019\u0010î\u0006\u001a\u0004\u0018\u00010i8BX\u0082\u0004¢\u0006\b\u001a\u0006\bí\u0006\u0010¡\u0001R!\u0010ð\u0006\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u009c\u00050Ý\u00068&X¦\u0004¢\u0006\b\u001a\u0006\bï\u0006\u0010â\u0006R\u0018\u0010ò\u0006\u001a\u00030\u0082\u00018&X¦\u0004¢\u0006\b\u001a\u0006\bñ\u0006\u0010\u0095\u0001R\u0018\u0010ô\u0006\u001a\u00030\u0082\u00018&X¦\u0004¢\u0006\b\u001a\u0006\bó\u0006\u0010\u0095\u0001R\u001f\u0010ù\u0006\u001a\n\u0012\u0005\u0012\u00030ö\u00060õ\u00068&X¦\u0004¢\u0006\b\u001a\u0006\b÷\u0006\u0010ø\u0006R\u001f\u0010ü\u0006\u001a\n\u0012\u0005\u0012\u00030ú\u00060õ\u00068&X¦\u0004¢\u0006\b\u001a\u0006\bû\u0006\u0010ø\u0006R\u001f\u0010ÿ\u0006\u001a\n\u0012\u0005\u0012\u00030ý\u00060\u0096\u00038&X¦\u0004¢\u0006\b\u001a\u0006\bþ\u0006\u0010õ\u0004R\u0018\u0010\u0080\u0007\u001a\u00030\u0082\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0080\u0007\u0010\u0095\u0001R\u0018\u0010\u0081\u0007\u001a\u00030\u0082\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0081\u0007\u0010\u0095\u0001R\u0018\u0010\u0082\u0007\u001a\u00030\u0082\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0082\u0007\u0010\u0095\u0001R\u0018\u0010\u0083\u0007\u001a\u00030\u0082\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0083\u0007\u0010\u0095\u0001R\u0018\u0010\u0084\u0007\u001a\u00030\u0082\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0084\u0007\u0010\u0095\u0001R\u0017\u0010\u0086\u0007\u001a\u00020i8&X¦\u0004¢\u0006\b\u001a\u0006\b\u0085\u0007\u0010¡\u0001R\u0018\u0010\u0087\u0007\u001a\u00030\u0082\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0087\u0007\u0010\u0095\u0001R\u001e\u0010\u0089\u0007\u001a\t\u0012\u0004\u0012\u00020d0\u0096\u00038&X¦\u0004¢\u0006\b\u001a\u0006\b\u0088\u0007\u0010õ\u0004R\u0017\u0010\u008c\u0007\u001a\u0005\u0018\u00010Í\u00028F¢\u0006\b\u001a\u0006\b\u008a\u0007\u0010\u008b\u0007R\u0017\u0010\u008e\u0007\u001a\u0005\u0018\u00010Í\u00028F¢\u0006\b\u001a\u0006\b\u008d\u0007\u0010\u008b\u0007R\u0017\u0010Ô\u0002\u001a\u0005\u0018\u00010Ó\u00028F¢\u0006\b\u001a\u0006\b\u008f\u0007\u0010\u0090\u0007R\u0015\u0010\u0091\u0007\u001a\u00030\u0082\u00018F¢\u0006\b\u001a\u0006\b\u0091\u0007\u0010\u0095\u0001R\u0017\u0010\u0095\u0007\u001a\u0005\u0018\u00010\u0092\u00078F¢\u0006\b\u001a\u0006\b\u0093\u0007\u0010\u0094\u0007R\u001c\u0010\u0097\u0007\u001a\n\u0012\u0005\u0012\u00030Þ\u00060õ\u00068F¢\u0006\b\u001a\u0006\b\u0096\u0007\u0010ø\u0006¨\u0006\u009b\u0007"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;", "", "Lcom/expedia/hotels/infosite/details/toolbar/HotelInfoToolbarViewModel;", "hotelInfoToolbarViewModel", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "userStateManager", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "resourceSource", "Lcom/expedia/hotels/infosite/widgetManager/InfoSiteWidgetManager;", "infoSiteWidgetManager", "Lcom/expedia/bookings/androidcommon/utils/PhoneCallUtil;", "phoneCallUtilImpl", "Landroid/content/res/AssetManager;", "assetManager", "Lcom/expedia/bookings/utils/LoyaltyUtil;", "loyaltyUtil", "Lcom/expedia/bookings/utils/GuestRatingFormatter;", "guestRatingFormatter", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "calendarRules", "Lcom/expedia/bookings/features/FeatureSource;", "featureProvider", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "namedDrawableFinder", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "posInfoProvider", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lcom/expedia/hotels/tracking/HotelTracking;", "hotelTracking", "Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "appTestingStateSource", "Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactory;", "udsDatePickerFactory", "Lcom/expedia/android/design/component/datepicker/CalendarTracking;", "calendarTracking", "Lcom/expedia/analytics/tracking/stepIndicator/StepIndicatorTracking;", "stepIndicatorTracking", "Lcom/expedia/bookings/androidcommon/travelerselector/utils/HotelConfig;", "hotelConfig", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "productFlavourFeatureConfig", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "Lcom/expedia/bookings/utils/currency/CurrencyCodeProvider;", "currencyCodeProvider", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/bookings/platformfeatures/user/UserLoginClosedListener;", "userLoginStateCloseListener", "Lcom/expedia/bookings/androidcommon/utils/SnackbarProvider;", "snackBarProvider", "Ltj0/c0;", "rumTrackerProvider", "Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;", "growthViewModel", "Lcom/expedia/bookings/androidcommon/socialshare/providers/GrowthMobileProvider;", "growthMobileProvider", "Lcom/expedia/bookings/androidcommon/screenshotdetector/ScreenshotDetector;", "screenshotDetector", "Lcom/expedia/bookings/androidcommon/socialshare/utils/ShareScreenshot;", "shareScreenshot", "Lxv3/o0;", "coroutineScope", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;", "mesoEventCollectorDataSource", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "remoteLogger", "Lcom/expedia/hotels/infosite/performance/PdpKeyComponents;", "pdpKeyComponents", "Lcom/expedia/hotels/infosite/performance/PackagesPDPKeyComponents;", "packagesPDPKeyComponents", "Lcom/expedia/hotels/utils/HotelPDPBannerHelper;", "hotelPDPBannerHelper", "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "hotelLauncher", "Ltv2/f0$a;", "saveSheetData", "Lwb2/l;", "lodgingPriceAlertsViewModel", "Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider;", "shareBannerProvider", "Lcom/expedia/bookings/platformfeatures/data/utils/LocaleProvider;", "localeProvider", "Lcom/expedia/bookings/lodging/LodgingPriceAlertsDataPersistence;", "lodgingPricesAlertsDataPersistence", "Lvb2/f;", "lodgingPriceAlertsActionHandler", "Lzk2/d;", "permissionRequesterHandler", "<init>", "(Lcom/expedia/hotels/infosite/details/toolbar/HotelInfoToolbarViewModel;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;Lcom/expedia/hotels/infosite/widgetManager/InfoSiteWidgetManager;Lcom/expedia/bookings/androidcommon/utils/PhoneCallUtil;Landroid/content/res/AssetManager;Lcom/expedia/bookings/utils/LoyaltyUtil;Lcom/expedia/bookings/utils/GuestRatingFormatter;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;Lcom/expedia/bookings/features/FeatureSource;Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/hotels/tracking/HotelTracking;Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactory;Lcom/expedia/android/design/component/datepicker/CalendarTracking;Lcom/expedia/analytics/tracking/stepIndicator/StepIndicatorTracking;Lcom/expedia/bookings/androidcommon/travelerselector/utils/HotelConfig;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Lcom/expedia/bookings/utils/currency/CurrencyCodeProvider;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/bookings/platformfeatures/user/UserLoginClosedListener;Lcom/expedia/bookings/androidcommon/utils/SnackbarProvider;Ltj0/c0;Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;Lcom/expedia/bookings/androidcommon/socialshare/providers/GrowthMobileProvider;Lcom/expedia/bookings/androidcommon/screenshotdetector/ScreenshotDetector;Lcom/expedia/bookings/androidcommon/socialshare/utils/ShareScreenshot;Lxv3/o0;Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;Lcom/expedia/android/foundation/remotelogger/RemoteLogger;Lcom/expedia/hotels/infosite/performance/PdpKeyComponents;Lcom/expedia/hotels/infosite/performance/PackagesPDPKeyComponents;Lcom/expedia/hotels/utils/HotelPDPBannerHelper;Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;Ltv2/f0$a;Lwb2/l;Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider;Lcom/expedia/bookings/platformfeatures/data/utils/LocaleProvider;Lcom/expedia/bookings/lodging/LodgingPriceAlertsDataPersistence;Lvb2/f;Lzk2/d;)V", "", "logPerformanceMetric", "()V", "", "hotelGuestRating", "", "cleanlinessMessage", "updateGuestRating", "(FLjava/lang/String;)V", "", "totalReviews", "updateTotalReviewCount", "(I)V", "getUserRatingContentDescription", "(FLjava/lang/String;)Ljava/lang/String;", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse;", "hotelOffersResponse", "", "getAllValueAdds", "(Lcom/expedia/bookings/data/hotels/HotelOffersResponse;)Ljava/util/List;", "allValueAdds", "getCommonValueAdds", "(Ljava/util/List;)Ljava/util/List;", "offerResponse", "getPromoText", "(Lcom/expedia/bookings/data/hotels/HotelOffersResponse;)Ljava/lang/String;", "Ljava/util/ArrayList;", "Lcom/expedia/hotels/infosite/details/content/roomOffers/detail/HotelRoomDetailViewModel;", "Lkotlin/collections/ArrayList;", "viewModels", "", "areAllRoomDetailsSoldOut", "(Ljava/util/ArrayList;)Z", "Lcom/expedia/bookings/data/hotels/HotelRate;", "getChargeableRate", "(Lcom/expedia/bookings/data/hotels/HotelOffersResponse;)Lcom/expedia/bookings/data/hotels/HotelRate;", "valueAddsList", "valueAddsToString", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Ljava/util/List;)Ljava/lang/String;", "setUpVipAccessInfo", "(Lcom/expedia/bookings/data/hotels/HotelOffersResponse;)V", "Lcom/expedia/bookings/platformfeatures/user/LoyaltyMembershipTier;", "tier", "brand", "Lcom/expedia/hotels/data/VIPAccessInfo;", "getVipAccessInfo", "(Lcom/expedia/bookings/platformfeatures/user/LoyaltyMembershipTier;Ljava/lang/String;)Lcom/expedia/hotels/data/VIPAccessInfo;", "startPdpPerformanceTracker", "shouldSkipPerformanceTracking", "()Z", "getKeyComponents", "()Ljava/util/List;", "stopPdpPerformanceTracker", "logPageUsableTimeMetric", "rate", "getLobPriceObservable", "(Lcom/expedia/bookings/data/hotels/HotelRate;)V", "getLOBTotalPriceStream", "showPriceMessages", "(Lcom/expedia/bookings/data/hotels/HotelRate;)Z", "pricePerDescriptor", "()Ljava/lang/String;", "getFeeTypeText", "getResortFeeText", "showFeesIncludedNotIncluded", "showFeeType", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "getLOB", "()Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "trackHotelResortFeeInfoClick", "trackHotelRenovationInfoClick", "trackHotelDetailBookPhoneClick", "trackHotelRoomDetailsClick", "trackHotelDetailSelectRoomClick", "trackHotelViewBookClick", "trackHotelDetailMapViewClick", "trackHotelDetailMapPinClick", "isRoomDetails", "trackHotelDetailGalleryClick", "(Z)V", "trackHotelDetailRoomGalleryClick", "isRoomSoldOut", "trackHotelDetailLoad", "trackHotelPdpRendered", "trackAllAmenitiesClick", "trackCleanlinessSeeAllClick", "shouldDisplayDetailedPricePerDescription", "shouldDisplayPriceIncludesTaxMessage", "shouldDisplaySelectRoomOption", "shouldShowStrikeThroughPrice", "getStrikeThroughPrice", "(Lcom/expedia/bookings/data/hotels/HotelRate;)Ljava/lang/String;", "getPriceInfoMsg", "isVisible", "shouldShowPriceInfoIcon", "(Z)Z", "getPriceBannerTextViewScaleSize", "()I", "shouldShowDualPrice", "Lcom/expedia/hotels/infosite/gallery/data/ImageDownloadStatus;", "it", "trackImageLoadLatency", "(Lcom/expedia/hotels/infosite/gallery/data/ImageDownloadStatus;)V", "Lcom/expedia/bookings/androidcommon/banner/UDSBannerWidgetViewModel;", "getProhibitionMessagingViewModel", "()Lcom/expedia/bookings/androidcommon/banner/UDSBannerWidgetViewModel;", "shouldDisplayImprovedRoomSelection", "shouldAddStatusBarToPDP", "Lkotlin/Pair;", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;", "pair", "onRoomSelection", "(Lkotlin/Pair;)V", "Lsy/np;", "propertyUnit", "onAbsSharedUICompleted", "(Lsy/np;)V", "onAbsSharedUIFallback", "", "error", "onAbsSharedUIPropertyOfferError", "(Ljava/lang/Throwable;)V", "onSharedUIPropertySummaryError", "Lqy/s$c;", "propertyInfo", "onSharedUIPropertySummarySuccess", "(Lqy/s$c;)V", "goToSignIn", "goToSignUp", "trackSharedUIPDPMapExposure", "relevantContentBucketValue", "scrollPx", "isDarkModeOn", "onDetailsViewScrollPositionChanged", "(IZ)V", "carouselHeight", "onGalleryCarouselHeightChanged", "isBarTransparent", "updateLodgingStatusBar", "imageUrl", "updateFirstCarouselImage", "(Ljava/lang/String;)V", "Lvc2/b;", "propertyGalleryAnalyticsData", "logImageTrackingEvent", "(Lvc2/b;)V", "Lcom/expedia/bookings/androidcommon/utils/MapSettings;", "getPdpMapSettings", "()Lcom/expedia/bookings/androidcommon/utils/MapSettings;", "url", "Landroid/content/Context;", "context", "handlePropertyLink", "(Ljava/lang/String;Landroid/content/Context;)V", "Llf2/b$f;", "action", "showPriceSummaryBottomSheet", "(Llf2/b$f;)V", "hidePriceSummaryBottomSheet", "reset", "isChangeDatesEnabled", "shouldShowTravelerSelector", "isHotelOffersResponseInitialized", "isSingleUnit", "bottomButtonShouldShowSelectDates", "shouldShowPriceAlertsComponents", "Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel$PropertySharedUiPublish;", "sharedUiPublish", "Lmd0/jx2;", "getProductIdentifierInput", "(Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel$PropertySharedUiPublish;)Lmd0/jx2;", "shouldShowRoomContainer", "isContactHostComponentEnabled", "onDestroy", "makePhoneCall", "(Landroid/content/Context;)V", "roomList", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "groupAndSortRoomList", "(Ljava/util/List;)Ljava/util/LinkedHashMap;", "addViewsAfterTransition", ReqResponseLog.KEY_RESPONSE, "hasEtpOffer", "(Lcom/expedia/bookings/data/hotels/HotelOffersResponse;)Z", "offerReturned", "showStrikeThrough", "getHotelPriceContentDescription", "(Z)Ljava/lang/String;", "Lcom/expedia/bookings/data/hotels/HotelSearchParams$Builder;", "newParamBuilder", "()Lcom/expedia/bookings/data/hotels/HotelSearchParams$Builder;", "setParamsToScreenshotDetector", "getFirstHotelImage", "showHotelFavoriteIcon", "shouldShowBookByPhone", "getTelesalesNumber", "Lp43/c;", "stepIndicatorData", "Lcom/expedia/bookings/androidcommon/commerce/uimodels/cells/stepindicator/ResultTemplateStepIndicatorViewModel;", "stepIndicatorViewModel", "(Lp43/c;)Lcom/expedia/bookings/androidcommon/commerce/uimodels/cells/stepindicator/ResultTemplateStepIndicatorViewModel;", "shouldTrackPartialSoldOut", "Landroid/view/View;", "view", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarViewModel;", "snackbarViewModel", "showSnackBar", "(Landroid/view/View;Lcom/expedia/bookings/androidcommon/snackbar/SnackbarViewModel;)V", "hotelRoomResponse", "rowIndex", "roomCount", "fromRoomDetails", "getRoomDetailViewModel", "(Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;IIZ)Lcom/expedia/hotels/infosite/details/content/roomOffers/detail/HotelRoomDetailViewModel;", "hasValidCoordinates", "isAutomation", "isPriceAvailable", "isLoyaltyEnabled", "Lcom/expedia/android/design/component/datepicker/UDSDatePicker;", "getNewCalendar", "()Lcom/expedia/android/design/component/datepicker/UDSDatePicker;", "Lcom/expedia/bookings/androidcommon/travelerselector/TravelerSelectorFragment;", "getTravelersSelector", "()Lcom/expedia/bookings/androidcommon/travelerselector/TravelerSelectorFragment;", "adultCount", "childrenList", "pets", "changePriceSummaryTravelers", "(ILjava/util/List;Z)V", "onHotelRoomBookClick", "isThreePi", "trackHotelRoomMoreInfoClick", "Lorg/joda/time/LocalDate;", "newStartDate", "newEndDate", "fireUISPrimeCalenderCloseEvent", "onNewCalendarDateChanged", "(Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Z)V", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectionInfo;", "travelerSelectionInfo", "onNewTravelersSelected", "(Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectionInfo;)V", "onOneLoyaltyPointsToggle", "Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;", "getCustomDateTitleProvider", "()Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;", "shouldShowSimilarProperties", "showSponsoredContentPartnerGalleryAd", "beaconUrl", "fireRenderBeacon", "Lcom/expedia/bookings/data/ApiError;", "trackErrorForMeSoDeeplink$hotels_release", "(Lcom/expedia/bookings/data/ApiError;)V", "trackErrorForMeSoDeeplink", "isBatchingEnabled", "isPackageHotel", "caPricingEnabled", "isPriceBlockRedesignEnabled", "isOneKeyLoyaltyEnabled", "shouldShowUnitCardPriceDetails", "etpSelected", "Lsy/qt;", "roomRateDetail", "groundTransfersOfferTokens", "handleReserveButtonClickFromSharedUI", "(ZLsy/qt;Ljava/util/List;)V", "useAvailabilityCalendar", "logSharedUiPdpAATest", "logPackagesPdpAATest", "handleReserveButtonClickFromCategorizedListings", "(Lsy/qt;)V", "logExposureRelevantContent", "logPdpDuetSurvey", "isVrBrand", "isExpediaBrand", "isMuvrTemplate", "isSuvrTemplate", "templateNameOrNull$hotels_release", "templateNameOrNull", "isMuvrEnabled", "shouldShowCategorizedListings", "showPropertyNavigationMenu", "shouldReport", "isInLegacyFallbackDeprecatedExperiment", "Lmd0/ge3;", "getRecentReviewsSecondarySearchCriteria", "()Lmd0/ge3;", "refreshProperty", "shouldHideLodgingPropertyOffers", "Lkotlin/Function1;", "Lyg2/g0;", "propertyOfferExternalLaunch", "()Lkotlin/jvm/functions/Function1;", "Lcom/expedia/performance/tracker/model/ScreenId;", "getScreenId", "()Lcom/expedia/performance/tracker/model/ScreenId;", "startDetectingScreenshot", GrowthMobileProviderImpl.MESSAGE, "logError", "logShowBexEtpBottomSheetFromBottomBar", "Lzg2/w;", "handlePriceSummaryAction", "(Lzg2/w;)V", "Lvt3/b;", "showShareSheet", "Lws3/q;", "setUpShareSheetActionObserver", "(Lvt3/b;)Lws3/q;", "Lcom/expedia/hotels/infosite/details/toolbar/HotelInfoToolbarViewModel;", "getHotelInfoToolbarViewModel", "()Lcom/expedia/hotels/infosite/details/toolbar/HotelInfoToolbarViewModel;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "getAbTestEvaluator", "()Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "getUserStateManager", "()Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "getResourceSource", "()Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "Lcom/expedia/hotels/infosite/widgetManager/InfoSiteWidgetManager;", "Lcom/expedia/bookings/androidcommon/utils/PhoneCallUtil;", "Landroid/content/res/AssetManager;", "Lcom/expedia/bookings/utils/LoyaltyUtil;", "Lcom/expedia/bookings/utils/GuestRatingFormatter;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "getPointOfSaleSource", "()Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "Lcom/expedia/bookings/features/FeatureSource;", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Lcom/expedia/hotels/tracking/HotelTracking;", "getHotelTracking", "()Lcom/expedia/hotels/tracking/HotelTracking;", "Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactory;", "Lcom/expedia/android/design/component/datepicker/CalendarTracking;", "Lcom/expedia/analytics/tracking/stepIndicator/StepIndicatorTracking;", "Lcom/expedia/bookings/androidcommon/travelerselector/utils/HotelConfig;", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "Lcom/expedia/bookings/utils/currency/CurrencyCodeProvider;", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "getUserLoginStateChangeListener", "()Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "Lcom/expedia/bookings/platformfeatures/user/UserLoginClosedListener;", "getUserLoginStateCloseListener", "()Lcom/expedia/bookings/platformfeatures/user/UserLoginClosedListener;", "Lcom/expedia/bookings/androidcommon/utils/SnackbarProvider;", "Ltj0/c0;", "getRumTrackerProvider$hotels_release", "()Ltj0/c0;", "Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;", "getGrowthViewModel", "()Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;", "Lcom/expedia/bookings/androidcommon/socialshare/providers/GrowthMobileProvider;", "getGrowthMobileProvider", "()Lcom/expedia/bookings/androidcommon/socialshare/providers/GrowthMobileProvider;", "Lcom/expedia/bookings/androidcommon/screenshotdetector/ScreenshotDetector;", "getScreenshotDetector", "()Lcom/expedia/bookings/androidcommon/screenshotdetector/ScreenshotDetector;", "Lcom/expedia/bookings/androidcommon/socialshare/utils/ShareScreenshot;", "getShareScreenshot", "()Lcom/expedia/bookings/androidcommon/socialshare/utils/ShareScreenshot;", "Lxv3/o0;", "getCoroutineScope", "()Lxv3/o0;", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;", "getMesoEventCollectorDataSource", "()Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "getRemoteLogger", "()Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "Lcom/expedia/hotels/infosite/performance/PdpKeyComponents;", "getPdpKeyComponents", "()Lcom/expedia/hotels/infosite/performance/PdpKeyComponents;", "Lcom/expedia/hotels/infosite/performance/PackagesPDPKeyComponents;", "getPackagesPDPKeyComponents", "()Lcom/expedia/hotels/infosite/performance/PackagesPDPKeyComponents;", "Lcom/expedia/hotels/utils/HotelPDPBannerHelper;", "getHotelPDPBannerHelper", "()Lcom/expedia/hotels/utils/HotelPDPBannerHelper;", "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "getHotelLauncher", "()Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "Ltv2/f0$a;", "getSaveSheetData", "()Ltv2/f0$a;", "setSaveSheetData", "(Ltv2/f0$a;)V", "Lwb2/l;", "getLodgingPriceAlertsViewModel", "()Lwb2/l;", "Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider;", "getShareBannerProvider", "()Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider;", "Lcom/expedia/bookings/lodging/LodgingPriceAlertsDataPersistence;", "getLodgingPricesAlertsDataPersistence", "()Lcom/expedia/bookings/lodging/LodgingPriceAlertsDataPersistence;", "Lvb2/f;", "getLodgingPriceAlertsActionHandler", "()Lvb2/f;", "Lzk2/d;", "getPermissionRequesterHandler", "()Lzk2/d;", "Lvt3/a;", "kotlin.jvm.PlatformType", "roomPriceOptionSelectedSubject", "Lvt3/a;", "getRoomPriceOptionSelectedSubject", "()Lvt3/a;", "showETPBottomSheetSubject", "Lvt3/b;", "getShowETPBottomSheetSubject", "()Lvt3/b;", "Lcom/expedia/hotels/infosite/pricebreakdown/PriceDetailData;", "showRoomPriceDetailsSubject", "getShowRoomPriceDetailsSubject", "groundTransfersOfferTokenSubject", "getGroundTransfersOfferTokenSubject", "signInSubject", "getSignInSubject", "signUpSubject", "getSignUpSubject", "roomSelectedSubject", "getRoomSelectedSubject", "hotelPriceContentDesc", "getHotelPriceContentDesc", "hotelOffersSubject", "getHotelOffersSubject", "shareSheetCloseSubject", "getShareSheetCloseSubject", "refreshBottomButtonState", "getRefreshBottomButtonState", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse;", "getHotelOffersResponse", "()Lcom/expedia/bookings/data/hotels/HotelOffersResponse;", "setHotelOffersResponse", "etpOffersList", "Ljava/util/ArrayList;", "getEtpOffersList", "()Ljava/util/ArrayList;", "setEtpOffersList", "(Ljava/util/ArrayList;)V", "Lcom/expedia/bookings/data/hotels/ReviewSummary;", "reviewSummarySubject", "getReviewSummarySubject", "Ljava/util/Locale;", C20314k.a.f69542n, "Ljava/util/Locale;", "getLocale", "()Ljava/util/Locale;", "Lkotlin/jvm/internal/EnhancedNullability;", "showBookByPhoneObservable", "getShowBookByPhoneObservable", "Lcom/expedia/bookings/androidcommon/bitmaps/HotelMedia;", "galleryObservable", "getGalleryObservable", "commonAmenityTextObservable", "getCommonAmenityTextObservable", "showInfositeApiErrorSubject", "getShowInfositeApiErrorSubject", "hotelRenovationObservable", "getHotelRenovationObservable", "hotelPayLaterInfoObservable", "getHotelPayLaterInfoObservable", "roomResponseListObservable", "getRoomResponseListObservable", "hotelRoomDetailViewModelsObservable", "getHotelRoomDetailViewModelsObservable", "hotelResortFeeObservable", "getHotelResortFeeObservable", "hotelResortFeeIncludedTextObservable", "getHotelResortFeeIncludedTextObservable", "hotelResortFeeIconVisibilityStream", "getHotelResortFeeIconVisibilityStream", "hotelNameObservable", "getHotelNameObservable", "templateNameObservable", "getTemplateNameObservable", "hotelRatingObservable", "getHotelRatingObservable", "hotelRatingContentDescriptionObservable", "getHotelRatingContentDescriptionObservable", "hotelRatingObservableVisibility", "getHotelRatingObservableVisibility", "onlyShowTotalPrice", "getOnlyShowTotalPrice", "roomPriceToShowCustomer", "getRoomPriceToShowCustomer", "totalPriceObservable", "getTotalPriceObservable", "priceToShowCustomerObservable", "getPriceToShowCustomerObservable", "Lcom/expedia/bookings/data/hotels/HotelRate$LodgingMessage;", "priceMessagesObservable", "getPriceMessagesObservable", "totalPriceMessageStream", "getTotalPriceMessageStream", "searchInfoObservable", "getSearchInfoObservable", "roomAndGuestStringSubject", "getRoomAndGuestStringSubject", "showSelectRoomLayout", "getShowSelectRoomLayout", "showSelectRoomHeading", "getShowSelectRoomHeading", "showCommonAmenityText", "getShowCommonAmenityText", "userRatingObservable", "getUserRatingObservable", "isUserRatingAvailableObservable", "cleanlinessMessageObservable", "getCleanlinessMessageObservable", "userRatingContentDescriptionObservable", "getUserRatingContentDescriptionObservable", "userRatingRecommendationTextObservable", "getUserRatingRecommendationTextObservable", "ratingContainerBackground", "Lws3/q;", "getRatingContainerBackground", "()Lws3/q;", "numberOfReviewsObservable", "getNumberOfReviewsObservable", "", "hotelLatLngObservable", "getHotelLatLngObservable", "mapVisibilitySubject", "getMapVisibilitySubject", "discountPercentageObservable", "getDiscountPercentageObservable", "shopWithPointsObservable", "getShopWithPointsObservable", "hasRegularLoyaltyPointsAppliedObservable", "getHasRegularLoyaltyPointsAppliedObservable", "promoMessageObservable", "getPromoMessageObservable", "earnMessageObservable", "getEarnMessageObservable", "earnMessageVisibilityObservable", "getEarnMessageVisibilityObservable", "isDatelessObservable", "newDatesSelected", "getNewDatesSelected", "Lcom/expedia/util/Optional;", "vipAccessInfoSubject", "getVipAccessInfoSubject", "vipMessagingCardClickSubject", "getVipMessagingCardClickSubject", "", "strikeThroughPriceObservable", "getStrikeThroughPriceObservable", "strikeThroughPriceGreaterThanPriceToShowUsersObservable", "getStrikeThroughPriceGreaterThanPriceToShowUsersObservable", "scrollToRoom", "getScrollToRoom", "scrollToRoomHeading", "getScrollToRoomHeading", "returnToSearchSubject", "getReturnToSearchSubject", "Lcom/expedia/bookings/data/hotels/Hotel;", "hotelSelectedObservable", "getHotelSelectedObservable", "allRoomsSoldOut", "getAllRoomsSoldOut", "drawCircleMarkerSubject", "getDrawCircleMarkerSubject", "Lcom/expedia/bookings/data/hotels/SpaceDetails;", "spaceDetailsSectionSubject", "getSpaceDetailsSectionSubject", "landmarksSearchTextObservable", "getLandmarksSearchTextObservable", "shouldShowCircleForRatings", "Z", "getShouldShowCircleForRatings", "roomStpInfoClickedSubject", "getRoomStpInfoClickedSubject", "vacationRentalChangeSearchHeadingUpdateSubject", "getVacationRentalChangeSearchHeadingUpdateSubject", "Lcom/expedia/bookings/data/hotels/SingleUnitOffer;", "singleUnitOfferSubject", "getSingleUnitOfferSubject", "stepIndicatorDataObservable", "getStepIndicatorDataObservable", "Lcom/eg/shareduicomponents/pricesummary/c;", "priceSummaryDataObservable", "getPriceSummaryDataObservable", "Lkb2/k2;", "tripsViewDataObservable", "getTripsViewDataObservable", "Lcom/expedia/bookings/data/hotels/HotelSearchMessageResult;", "legalMessageObservable", "getLegalMessageObservable", "tripSaveItemSnackbarObservable", "getTripSaveItemSnackbarObservable", "showSnackbarAboveBottomBar", "getShowSnackbarAboveBottomBar", "Lcom/expedia/bookings/deeplink/DeeplinkSourceInfo;", DeeplinkSourceInfoKt.DEEPLINK_SOURCE_INFO, "Lcom/expedia/bookings/deeplink/DeeplinkSourceInfo;", "getDeeplinkSourceInfo", "()Lcom/expedia/bookings/deeplink/DeeplinkSourceInfo;", "setDeeplinkSourceInfo", "(Lcom/expedia/bookings/deeplink/DeeplinkSourceInfo;)V", "hotelId", "Ljava/lang/String;", "getHotelId", "setHotelId", "Lcom/expedia/bookings/data/hotels/HotelFeeType;", "hotelFeeType", "Lcom/expedia/bookings/data/hotels/HotelFeeType;", "getHotelFeeType", "()Lcom/expedia/bookings/data/hotels/HotelFeeType;", "setHotelFeeType", "(Lcom/expedia/bookings/data/hotels/HotelFeeType;)V", "isCurrentLocationSearch", "setCurrentLocationSearch", "selectedRoomIndex", "I", "getSelectedRoomIndex", "setSelectedRoomIndex", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "loadTimeData", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "getLoadTimeData", "()Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "shouldShowShareIcon", "getShouldShowShareIcon", "isPackage", "isPreBundlePackage", "shouldShowPropertyPrice", "getShouldShowPropertyPrice", "offersReady", "getOffersReady", "setOffersReady", "duetSurveyIsLogged", "getDuetSurveyIsLogged", "setDuetSurveyIsLogged", "hasSoldOutRoom", "Lcom/expedia/hotels/utils/HotelResortFeeFormatter;", "resortFeeFormatter", "Lcom/expedia/hotels/utils/HotelResortFeeFormatter;", "Lxs3/b;", "roomSubscriptions", "Lxs3/b;", "compositeDisposable", "getCompositeDisposable", "()Lxs3/b;", "getCompositeDisposable$annotations", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "showSharedUIOfferComponentOnOneKeyToggleStateChange", "getShowSharedUIOfferComponentOnOneKeyToggleStateChange", "showVrbexSharedUIOfferComponentOnOneKeyToggleStateChange", "getShowVrbexSharedUIOfferComponentOnOneKeyToggleStateChange", "showSharedUIOfferComponent", "getShowSharedUIOfferComponent", "showSharedUiInfoComponent", "getShowSharedUiInfoComponent", "Lma/w0;", "Lmd0/w23;", "showSimilarProperties", "getShowSimilarProperties", "propertyOfferExternalLaunchSubject", "getPropertyOfferExternalLaunchSubject", "Lkotlin/Triple;", "absExternalLaunchSubject", "getAbsExternalLaunchSubject", "roomInformationStream", "getRoomInformationStream", "priceDetailsDataForWebView", "Lcom/expedia/hotels/infosite/pricebreakdown/PriceDetailData;", "getPriceDetailsDataForWebView", "()Lcom/expedia/hotels/infosite/pricebreakdown/PriceDetailData;", "setPriceDetailsDataForWebView", "(Lcom/expedia/hotels/infosite/pricebreakdown/PriceDetailData;)V", "Lvj0/d;", "sharedUiSignalProvider$delegate", "Lkotlin/Lazy;", "getSharedUiSignalProvider", "()Lvj0/d;", "sharedUiSignalProvider", "propertyOfferCallbackIteration", "getPropertyOfferCallbackIteration", "setPropertyOfferCallbackIteration", "propertySummaryCallbackIteration", "getPropertySummaryCallbackIteration", "setPropertySummaryCallbackIteration", "propertyOfferError", "Ljava/lang/Throwable;", "getPropertyOfferError", "()Ljava/lang/Throwable;", "setPropertyOfferError", "propertySummaryError", "getPropertySummaryError", "setPropertySummaryError", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "value", "egWebViewLauncher", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "getEgWebViewLauncher", "()Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "setEgWebViewLauncher", "(Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;)V", "isPackageShareOn$delegate", "isPackageShareOn", "shouldUseSocialShareButton", "getShouldUseSocialShareButton", "Lcom/expedia/bookings/data/hotels/SearchOfferData;", "searchOfferData", "Lcom/expedia/bookings/data/hotels/SearchOfferData;", "getSearchOfferData", "()Lcom/expedia/bookings/data/hotels/SearchOfferData;", "setSearchOfferData", "(Lcom/expedia/bookings/data/hotels/SearchOfferData;)V", "isHotelPdpPage", "setHotelPdpPage", "shouldShowShareSheetActionObserver", "getShouldShowShareSheetActionObserver", "setShouldShowShareSheetActionObserver", "(Lws3/q;)V", "Lhy/a$e;", "sharedUiMapClickedSubject", "getSharedUiMapClickedSubject", "searchLocationsClickedSubject", "getSearchLocationsClickedSubject", "reviewsDataObservable", "getReviewsDataObservable", "Lws3/x;", "resortFeeContainerClickObserver", "Lws3/x;", "getResortFeeContainerClickObserver", "()Lws3/x;", "Lcom/expedia/hotels/infosite/details/content/topamenities/HotelDetailTopAmenitiesViewModel;", "hotelDetailTopAmenitiesViewModel", "Lcom/expedia/hotels/infosite/details/content/topamenities/HotelDetailTopAmenitiesViewModel;", "getHotelDetailTopAmenitiesViewModel", "()Lcom/expedia/hotels/infosite/details/content/topamenities/HotelDetailTopAmenitiesViewModel;", "strikeThroughPriceVisibility", "getStrikeThroughPriceVisibility", "perNightVisibility", "getPerNightVisibility", "perNightVariantVisibility", "getPerNightVariantVisibility", "payByPhoneContainerVisibility", "getPayByPhoneContainerVisibility", "hotelMessagingContainerVisibility", "getHotelMessagingContainerVisibility", "paramsSubject", "getParamsSubject", "hotelErrorMessage", "getHotelErrorMessage", "showPriceAndSoldOutContainer", "getShowPriceAndSoldOutContainer", "Law3/e0;", "Lzg2/r;", "internalShowPriceBlockBottomSheet", "Law3/e0;", "getInternalShowPriceBlockBottomSheet$hotels_release", "()Law3/e0;", "regionId", "getRegionId", "setRegionId", "showSponsoredContentPartnerGalleryAdForVrbo$delegate", "getShowSponsoredContentPartnerGalleryAdForVrbo", "showSponsoredContentPartnerGalleryAdForVrbo", "isReviewsOverviewFeatureGateEnabled$delegate", "isReviewsOverviewFeatureGateEnabled", "isAppShellFeatureGateEnabled$delegate", "isAppShellFeatureGateEnabled", "getHeroImageId", Constants.HERO_IMAGE_ID, "getSelectedHotelState", "selectedHotelState", "getShouldShowLegacySearchInfo", "shouldShowLegacySearchInfo", "getShouldShowVipAccessInfo", "shouldShowVipAccessInfo", "Law3/s0;", "Lfm2/d;", "getProductCarouselUiConfigState", "()Law3/s0;", "productCarouselUiConfigState", "Lbc2/d;", "getLodgingStatusBarUiState", "lodgingStatusBarUiState", "Lnd3/x;", "getDetailsToolbarType", "detailsToolbarType", "isSRPToPDPExperienceVariant", "isImageGalleryDefaultGridVariant", "isPdpDuetSurveyVariant", "isEnableQualtricsSdkVariant", "isRecentReviewsVariant", "getBrandName", "brandName", "isGroundTransportationLodgingEnabled", "getFullScreenGalleryObservable", "fullScreenGalleryObservable", "getCheckInDate", "()Lorg/joda/time/LocalDate;", "checkInDate", "getCheckOutDate", "checkOutDate", "getTravelerSelectionInfo", "()Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectionInfo;", "isBrandHCOM", "Lmd0/lc0;", "getCheckInDateRange", "()Lmd0/lc0;", "checkInDateRange", "getShowPriceBlockBottomSheet", "showPriceBlockBottomSheet", "PropertySharedUiPublish", "ScreenshotDetectionEvent", "ShowBexEtpBottomSheetFromBottomBar", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public abstract class BaseHotelDetailViewModel {
    public static final int $stable = 8;

    @NotNull
    private final ABTestEvaluator abTestEvaluator;

    @NotNull
    private final C78332b<Triple<Boolean, RatePlan, List<String>>> absExternalLaunchSubject;

    @NotNull
    private final C78331a<Boolean> allRoomsSoldOut;

    @NotNull
    private final AppTestingStateSource appTestingStateSource;

    @NotNull
    private final AssetManager assetManager;

    @NotNull
    private final BuildConfigProvider buildConfigProvider;

    @NotNull
    private final CalendarRules calendarRules;

    @NotNull
    private final CalendarTracking calendarTracking;

    @NotNull
    private final C78332b<String> cleanlinessMessageObservable;

    @NotNull
    private final C78331a<String> commonAmenityTextObservable;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final InterfaceC84103o0 coroutineScope;

    @NotNull
    private final CurrencyCodeProvider currencyCodeProvider;
    private DeeplinkSourceInfo deeplinkSourceInfo;

    @NotNull
    private final C78331a<Pair<String, String>> discountPercentageObservable;

    @NotNull
    private final C78331a<Boolean> drawCircleMarkerSubject;
    private boolean duetSurveyIsLogged;

    @NotNull
    private final C78331a<String> earnMessageObservable;

    @NotNull
    private final C78331a<Boolean> earnMessageVisibilityObservable;
    public EGWebViewLauncher egWebViewLauncher;

    @NotNull
    private ArrayList<HotelOffersResponse.HotelRoomResponse> etpOffersList;

    @NotNull
    private final FeatureSource featureProvider;

    @NotNull
    private final C78332b<ArrayList<HotelMedia>> galleryObservable;

    @NotNull
    private final C78331a<List<String>> groundTransfersOfferTokenSubject;

    @NotNull
    private final GrowthMobileProvider growthMobileProvider;

    @NotNull
    private final NewGrowthViewModel growthViewModel;

    @NotNull
    private final GuestRatingFormatter guestRatingFormatter;

    @NotNull
    private final C78331a<Boolean> hasRegularLoyaltyPointsAppliedObservable;
    private boolean hasSoldOutRoom;

    @NotNull
    private final HotelConfig hotelConfig;

    @NotNull
    private final HotelDetailTopAmenitiesViewModel hotelDetailTopAmenitiesViewModel;

    @NotNull
    private final AbstractC80849q<String> hotelErrorMessage;
    private HotelFeeType hotelFeeType;
    private String hotelId;

    @NotNull
    private final HotelInfoToolbarViewModel hotelInfoToolbarViewModel;

    @NotNull
    private final C78331a<double[]> hotelLatLngObservable;

    @NotNull
    private final HotelLauncher hotelLauncher;

    @NotNull
    private final AbstractC80849q<Boolean> hotelMessagingContainerVisibility;

    @NotNull
    private final C78331a<String> hotelNameObservable;
    public HotelOffersResponse hotelOffersResponse;

    @NotNull
    private final C78331a<HotelOffersResponse> hotelOffersSubject;

    @NotNull
    private final HotelPDPBannerHelper hotelPDPBannerHelper;

    @NotNull
    private final C78331a<Pair<String, List<HotelOffersResponse.HotelRoomResponse>>> hotelPayLaterInfoObservable;

    @NotNull
    private final C78332b<String> hotelPriceContentDesc;

    @NotNull
    private final C78331a<String> hotelRatingContentDescriptionObservable;

    @NotNull
    private final C78331a<Float> hotelRatingObservable;

    @NotNull
    private final C78331a<Boolean> hotelRatingObservableVisibility;

    @NotNull
    private final C78331a<Pair<String, String>> hotelRenovationObservable;

    @NotNull
    private final C78332b<Boolean> hotelResortFeeIconVisibilityStream;

    @NotNull
    private final C78331a<String> hotelResortFeeIncludedTextObservable;

    @NotNull
    private final C78331a<String> hotelResortFeeObservable;

    @NotNull
    private final C78331a<ArrayList<HotelRoomDetailViewModel>> hotelRoomDetailViewModelsObservable;

    @NotNull
    private final C78332b<Hotel> hotelSelectedObservable;

    @NotNull
    private final HotelTracking hotelTracking;

    @NotNull
    private final InfoSiteWidgetManager infoSiteWidgetManager;

    @NotNull
    private final InterfaceC5597e0<PriceSummaryBottomSheetState> internalShowPriceBlockBottomSheet;

    /* renamed from: isAppShellFeatureGateEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isAppShellFeatureGateEnabled;
    private boolean isCurrentLocationSearch;

    @NotNull
    private final C78331a<Boolean> isDatelessObservable;
    private boolean isHotelPdpPage;
    private final boolean isPackage;

    /* renamed from: isPackageShareOn$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isPackageShareOn;
    private final boolean isPreBundlePackage;

    /* renamed from: isReviewsOverviewFeatureGateEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isReviewsOverviewFeatureGateEnabled;

    @NotNull
    private final C78331a<Boolean> isUserRatingAvailableObservable;

    @NotNull
    private final C78331a<String> landmarksSearchTextObservable;

    @NotNull
    private final C78332b<Optional<HotelSearchMessageResult>> legalMessageObservable;

    @NotNull
    private final PageUsableData loadTimeData;

    @NotNull
    private final Locale locale;

    @NotNull
    private final InterfaceC77553f lodgingPriceAlertsActionHandler;

    @NotNull
    private final InterfaceC79132l lodgingPriceAlertsViewModel;

    @NotNull
    private final LodgingPriceAlertsDataPersistence lodgingPricesAlertsDataPersistence;

    @NotNull
    private final LoyaltyUtil loyaltyUtil;

    @NotNull
    private final C78331a<Boolean> mapVisibilitySubject;

    @NotNull
    private final MesoEventCollectorDataSource mesoEventCollectorDataSource;

    @NotNull
    private final NamedDrawableFinder namedDrawableFinder;

    @NotNull
    private final C78331a<Pair<LocalDate, LocalDate>> newDatesSelected;

    @NotNull
    private final C78331a<String> numberOfReviewsObservable;
    private boolean offersReady;

    @NotNull
    private final C78331a<Boolean> onlyShowTotalPrice;

    @NotNull
    private final PackagesPDPKeyComponents packagesPDPKeyComponents;

    @NotNull
    private final C78331a<HotelSearchParams> paramsSubject;

    @NotNull
    private final AbstractC80849q<Boolean> payByPhoneContainerVisibility;

    @NotNull
    private final PdpKeyComponents pdpKeyComponents;

    @NotNull
    private final AbstractC80849q<Boolean> perNightVariantVisibility;

    @NotNull
    private final AbstractC80849q<Boolean> perNightVisibility;

    @NotNull
    private final InterfaceC87968d permissionRequesterHandler;

    @NotNull
    private final PhoneCallUtil phoneCallUtilImpl;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;
    private PriceDetailData priceDetailsDataForWebView;

    @NotNull
    private final C78331a<List<HotelRate.LodgingMessage>> priceMessagesObservable;

    @NotNull
    private final C78332b<PriceSummaryData> priceSummaryDataObservable;

    @NotNull
    private final C78331a<String> priceToShowCustomerObservable;

    @NotNull
    private final ProductFlavourFeatureConfig productFlavourFeatureConfig;

    @NotNull
    private final C78331a<String> promoMessageObservable;
    private int propertyOfferCallbackIteration;
    private Throwable propertyOfferError;

    @NotNull
    private final C78332b<AbstractC85395g0> propertyOfferExternalLaunchSubject;
    private int propertySummaryCallbackIteration;
    private Throwable propertySummaryError;

    @NotNull
    private final AbstractC80849q<Integer> ratingContainerBackground;

    @NotNull
    private final C78331a<Boolean> refreshBottomButtonState;
    private String regionId;

    @NotNull
    private final RemoteLogger remoteLogger;

    @NotNull
    private final InterfaceC80856x<Unit> resortFeeContainerClickObserver;

    @NotNull
    private final HotelResortFeeFormatter resortFeeFormatter;

    @NotNull
    private final IFetchResources resourceSource;

    @NotNull
    private final C78332b<Unit> returnToSearchSubject;

    @NotNull
    private final C78331a<ReviewSummary> reviewSummarySubject;

    @NotNull
    private final C78331a<HotelOffersResponse> reviewsDataObservable;

    @NotNull
    private final C78332b<String> roomAndGuestStringSubject;

    @NotNull
    private final C78332b<List<HotelOffersResponse.HotelRoomResponse>> roomInformationStream;

    @NotNull
    private final C78331a<Pair<HotelOffersResponse.HotelRoomResponse, Boolean>> roomPriceOptionSelectedSubject;

    @NotNull
    private final C78331a<String> roomPriceToShowCustomer;

    @NotNull
    private final C78331a<List<HotelOffersResponse.HotelRoomResponse>> roomResponseListObservable;

    @NotNull
    private final C78331a<Pair<HotelOffersResponse.HotelRoomResponse, Boolean>> roomSelectedSubject;

    @NotNull
    private final C78332b<String> roomStpInfoClickedSubject;
    private C83961b roomSubscriptions;

    @NotNull
    private final InterfaceC72640c0 rumTrackerProvider;
    private C74237f0.Payload saveSheetData;

    @NotNull
    private final ScreenshotDetector screenshotDetector;

    @NotNull
    private final C78332b<Unit> scrollToRoom;

    @NotNull
    private final C78332b<Unit> scrollToRoomHeading;

    @NotNull
    private final C78331a<String> searchInfoObservable;

    @NotNull
    private final C78332b<Unit> searchLocationsClickedSubject;
    private SearchOfferData searchOfferData;
    private int selectedRoomIndex;

    @NotNull
    private final ShareBannerProvider shareBannerProvider;

    @NotNull
    private final ShareScreenshot shareScreenshot;

    @NotNull
    private final C78331a<String> shareSheetCloseSubject;

    @NotNull
    private final C78332b<PropertyMapQuery.Map> sharedUiMapClickedSubject;

    /* renamed from: sharedUiSignalProvider$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy sharedUiSignalProvider;

    @NotNull
    private final C78332b<Boolean> shopWithPointsObservable;
    private final boolean shouldShowCircleForRatings;
    private final boolean shouldShowPropertyPrice;
    private final boolean shouldShowShareIcon;
    private AbstractC80849q<Pair<String, Boolean>> shouldShowShareSheetActionObserver;
    private final boolean shouldUseSocialShareButton;

    @NotNull
    private final C78331a<Boolean> showBookByPhoneObservable;

    @NotNull
    private final C78332b<Boolean> showCommonAmenityText;

    @NotNull
    private final C78332b<Pair<HotelOffersResponse.HotelRoomResponse, Boolean>> showETPBottomSheetSubject;

    @NotNull
    private final C78331a<String> showInfositeApiErrorSubject;

    @NotNull
    private final AbstractC80849q<Boolean> showPriceAndSoldOutContainer;

    @NotNull
    private final C78332b<PriceDetailData> showRoomPriceDetailsSubject;

    @NotNull
    private final C78332b<Boolean> showSelectRoomHeading;

    @NotNull
    private final C78332b<Boolean> showSelectRoomLayout;

    @NotNull
    private final C78332b<Pair<HotelSearchParams, PropertySharedUiPublish>> showSharedUIOfferComponent;

    @NotNull
    private final C78332b<Pair<HotelSearchParams, PropertySharedUiPublish>> showSharedUIOfferComponentOnOneKeyToggleStateChange;

    @NotNull
    private final C78332b<Pair<HotelSearchParams, PropertySharedUiPublish>> showSharedUiInfoComponent;

    @NotNull
    private final C78332b<Pair<String, AbstractC46506w0<PropertySearchCriteriaInput>>> showSimilarProperties;

    @NotNull
    private final C78332b<String> showSnackbarAboveBottomBar;

    /* renamed from: showSponsoredContentPartnerGalleryAdForVrbo$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy showSponsoredContentPartnerGalleryAdForVrbo;

    @NotNull
    private final C78332b<Pair<HotelSearchParams, PropertySharedUiPublish>> showVrbexSharedUIOfferComponentOnOneKeyToggleStateChange;

    @NotNull
    private final C78332b<Unit> signInSubject;

    @NotNull
    private final C78332b<Unit> signUpSubject;

    @NotNull
    private final C78331a<SingleUnitOffer> singleUnitOfferSubject;

    @NotNull
    private final SnackbarProvider snackBarProvider;

    @NotNull
    private final C78332b<SpaceDetails> spaceDetailsSectionSubject;

    @NotNull
    private final C78332b<StepIndicatorData> stepIndicatorDataObservable;
    private final StepIndicatorTracking stepIndicatorTracking;

    @NotNull
    private final C78332b<Boolean> strikeThroughPriceGreaterThanPriceToShowUsersObservable;

    @NotNull
    private final C78331a<CharSequence> strikeThroughPriceObservable;

    @NotNull
    private final AbstractC80849q<Boolean> strikeThroughPriceVisibility;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    @NotNull
    private final C78331a<String> templateNameObservable;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final C78332b<String> totalPriceMessageStream;

    @NotNull
    private final C78331a<String> totalPriceObservable;

    @NotNull
    private final C78332b<TripsViewData> tripSaveItemSnackbarObservable;

    @NotNull
    private final C78332b<TripsViewData> tripsViewDataObservable;

    @NotNull
    private final UDSDatePickerFactory udsDatePickerFactory;

    @NotNull
    private final UserLoginStateChangeListener userLoginStateChangeListener;

    @NotNull
    private final UserLoginClosedListener userLoginStateCloseListener;

    @NotNull
    private final C78331a<String> userRatingContentDescriptionObservable;

    @NotNull
    private final C78331a<String> userRatingObservable;

    @NotNull
    private final C78331a<String> userRatingRecommendationTextObservable;

    @NotNull
    private final IBaseUserStateManager userStateManager;

    @NotNull
    private final C78332b<Unit> vacationRentalChangeSearchHeadingUpdateSubject;

    @NotNull
    private final C78331a<Optional<VIPAccessInfo>> vipAccessInfoSubject;

    @NotNull
    private final C78332b<Unit> vipMessagingCardClickSubject;

    /* compiled from: BaseHotelDetailViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel$ScreenshotDetectionEvent;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "<init>", "()V", BranchConstants.BRANCH_EVENT_LEVEL, "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "getLevel", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ScreenshotDetectionEvent implements SystemEvent {

        @NotNull
        private final SystemEventLogLevel level = SystemEventLogLevel.ERROR;

        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
        @NotNull
        public SystemEventLogLevel getLevel() {
            return this.level;
        }

        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
        @NotNull
        public String getName() {
            return SystemEvent.DefaultImpls.getName(this);
        }
    }

    /* compiled from: BaseHotelDetailViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel$ShowBexEtpBottomSheetFromBottomBar;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "<init>", "()V", BranchConstants.BRANCH_EVENT_LEVEL, "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "getLevel", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "name", "", "getName", "()Ljava/lang/String;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ShowBexEtpBottomSheetFromBottomBar implements SystemEvent {

        @NotNull
        private final SystemEventLogLevel level = SystemEventLogLevel.INFO;

        @NotNull
        private final String name = "ShowBexEtpBottomSheetFromBottomBar";

        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
        @NotNull
        public SystemEventLogLevel getLevel() {
            return this.level;
        }

        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
        @NotNull
        public String getName() {
            return this.name;
        }
    }

    /* compiled from: BaseHotelDetailViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[LodgingType.values().length];
            try {
                iArr[LodgingType.SINGLE_UNIT_VR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LodgingType.MULTI_UNIT_VR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[LoyaltyMembershipTier.values().length];
            try {
                iArr2[LoyaltyMembershipTier.BASE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[LoyaltyMembershipTier.MIDDLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[LoyaltyMembershipTier.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[LoyaltyMembershipTier.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* compiled from: BaseHotelDetailViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.hotels.infosite.details.BaseHotelDetailViewModel$startDetectingScreenshot$1", m123675f = "BaseHotelDetailViewModel.kt", m123676l = {1710}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.hotels.infosite.details.BaseHotelDetailViewModel$startDetectingScreenshot$1 */
    public static final class C152311 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C152311(Context context, Continuation<? super C152311> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BaseHotelDetailViewModel.this.new C152311(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                ScreenshotDetector screenshotDetector = BaseHotelDetailViewModel.this.getScreenshotDetector();
                ContentResolver contentResolver = this.$context.getContentResolver();
                Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
                screenshotDetector.startDetecting(contentResolver);
                InterfaceC5625s0<Uri> uriScreenshot = BaseHotelDetailViewModel.this.getScreenshotDetector().getUriScreenshot();
                final BaseHotelDetailViewModel baseHotelDetailViewModel = BaseHotelDetailViewModel.this;
                InterfaceC5606j<? super Uri> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.hotels.infosite.details.BaseHotelDetailViewModel.startDetectingScreenshot.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Uri) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Uri uri, Continuation<? super Unit> continuation) {
                        if (!baseHotelDetailViewModel.getIsHotelPdpPage() || baseHotelDetailViewModel.getHotelInfoToolbarViewModel().getAffiliateViewModel().getIsPhotoDownloadable()) {
                            return Unit.f159932a;
                        }
                        if (uri != null) {
                            baseHotelDetailViewModel.getGrowthMobileProvider().generateShareableLink(uri);
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (uriScreenshot.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C152311) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public BaseHotelDetailViewModel(@NotNull HotelInfoToolbarViewModel hotelInfoToolbarViewModel, @NotNull StringSource stringSource, @NotNull ABTestEvaluator abTestEvaluator, @NotNull TnLEvaluator tnLEvaluator, @NotNull IBaseUserStateManager userStateManager, @NotNull IFetchResources resourceSource, @NotNull InfoSiteWidgetManager infoSiteWidgetManager, @NotNull PhoneCallUtil phoneCallUtilImpl, @NotNull AssetManager assetManager, @NotNull LoyaltyUtil loyaltyUtil, @NotNull GuestRatingFormatter guestRatingFormatter, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull CalendarRules calendarRules, @NotNull FeatureSource featureProvider, @NotNull NamedDrawableFinder namedDrawableFinder, @NotNull IPOSInfoProvider posInfoProvider, @NotNull SystemEventLogger systemEventLogger, @NotNull HotelTracking hotelTracking, @NotNull AppTestingStateSource appTestingStateSource, @NotNull UDSDatePickerFactory udsDatePickerFactory, @NotNull CalendarTracking calendarTracking, StepIndicatorTracking stepIndicatorTracking, @NotNull HotelConfig hotelConfig, @NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig, @NotNull BuildConfigProvider buildConfigProvider, @NotNull CurrencyCodeProvider currencyCodeProvider, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull UserLoginClosedListener userLoginStateCloseListener, @NotNull SnackbarProvider snackBarProvider, @NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull NewGrowthViewModel growthViewModel, @NotNull GrowthMobileProvider growthMobileProvider, @NotNull ScreenshotDetector screenshotDetector, @NotNull ShareScreenshot shareScreenshot, @NotNull InterfaceC84103o0 coroutineScope, @NotNull MesoEventCollectorDataSource mesoEventCollectorDataSource, @NotNull RemoteLogger remoteLogger, @NotNull PdpKeyComponents pdpKeyComponents, @NotNull PackagesPDPKeyComponents packagesPDPKeyComponents, @NotNull HotelPDPBannerHelper hotelPDPBannerHelper, @NotNull HotelLauncher hotelLauncher, C74237f0.Payload payload, @NotNull InterfaceC79132l lodgingPriceAlertsViewModel, @NotNull ShareBannerProvider shareBannerProvider, @NotNull LocaleProvider localeProvider, @NotNull LodgingPriceAlertsDataPersistence lodgingPricesAlertsDataPersistence, @NotNull InterfaceC77553f lodgingPriceAlertsActionHandler, @NotNull InterfaceC87968d permissionRequesterHandler) {
        C83961b c83961b;
        C78331a<HotelOffersResponse> c78331a;
        boolean z14;
        boolean zIsVariantOne;
        Intrinsics.checkNotNullParameter(hotelInfoToolbarViewModel, "hotelInfoToolbarViewModel");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(resourceSource, "resourceSource");
        Intrinsics.checkNotNullParameter(infoSiteWidgetManager, "infoSiteWidgetManager");
        Intrinsics.checkNotNullParameter(phoneCallUtilImpl, "phoneCallUtilImpl");
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        Intrinsics.checkNotNullParameter(loyaltyUtil, "loyaltyUtil");
        Intrinsics.checkNotNullParameter(guestRatingFormatter, "guestRatingFormatter");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(calendarRules, "calendarRules");
        Intrinsics.checkNotNullParameter(featureProvider, "featureProvider");
        Intrinsics.checkNotNullParameter(namedDrawableFinder, "namedDrawableFinder");
        Intrinsics.checkNotNullParameter(posInfoProvider, "posInfoProvider");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(hotelTracking, "hotelTracking");
        Intrinsics.checkNotNullParameter(appTestingStateSource, "appTestingStateSource");
        Intrinsics.checkNotNullParameter(udsDatePickerFactory, "udsDatePickerFactory");
        Intrinsics.checkNotNullParameter(calendarTracking, "calendarTracking");
        Intrinsics.checkNotNullParameter(hotelConfig, "hotelConfig");
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        Intrinsics.checkNotNullParameter(currencyCodeProvider, "currencyCodeProvider");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(userLoginStateCloseListener, "userLoginStateCloseListener");
        Intrinsics.checkNotNullParameter(snackBarProvider, "snackBarProvider");
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        Intrinsics.checkNotNullParameter(growthViewModel, "growthViewModel");
        Intrinsics.checkNotNullParameter(growthMobileProvider, "growthMobileProvider");
        Intrinsics.checkNotNullParameter(screenshotDetector, "screenshotDetector");
        Intrinsics.checkNotNullParameter(shareScreenshot, "shareScreenshot");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(mesoEventCollectorDataSource, "mesoEventCollectorDataSource");
        Intrinsics.checkNotNullParameter(remoteLogger, "remoteLogger");
        Intrinsics.checkNotNullParameter(pdpKeyComponents, "pdpKeyComponents");
        Intrinsics.checkNotNullParameter(packagesPDPKeyComponents, "packagesPDPKeyComponents");
        Intrinsics.checkNotNullParameter(hotelPDPBannerHelper, "hotelPDPBannerHelper");
        Intrinsics.checkNotNullParameter(hotelLauncher, "hotelLauncher");
        Intrinsics.checkNotNullParameter(lodgingPriceAlertsViewModel, "lodgingPriceAlertsViewModel");
        Intrinsics.checkNotNullParameter(shareBannerProvider, "shareBannerProvider");
        Intrinsics.checkNotNullParameter(localeProvider, "localeProvider");
        Intrinsics.checkNotNullParameter(lodgingPricesAlertsDataPersistence, "lodgingPricesAlertsDataPersistence");
        Intrinsics.checkNotNullParameter(lodgingPriceAlertsActionHandler, "lodgingPriceAlertsActionHandler");
        Intrinsics.checkNotNullParameter(permissionRequesterHandler, "permissionRequesterHandler");
        this.hotelInfoToolbarViewModel = hotelInfoToolbarViewModel;
        this.stringSource = stringSource;
        this.abTestEvaluator = abTestEvaluator;
        this.tnLEvaluator = tnLEvaluator;
        this.userStateManager = userStateManager;
        this.resourceSource = resourceSource;
        this.infoSiteWidgetManager = infoSiteWidgetManager;
        this.phoneCallUtilImpl = phoneCallUtilImpl;
        this.assetManager = assetManager;
        this.loyaltyUtil = loyaltyUtil;
        this.guestRatingFormatter = guestRatingFormatter;
        this.pointOfSaleSource = pointOfSaleSource;
        this.calendarRules = calendarRules;
        this.featureProvider = featureProvider;
        this.namedDrawableFinder = namedDrawableFinder;
        this.systemEventLogger = systemEventLogger;
        this.hotelTracking = hotelTracking;
        this.appTestingStateSource = appTestingStateSource;
        this.udsDatePickerFactory = udsDatePickerFactory;
        this.calendarTracking = calendarTracking;
        this.stepIndicatorTracking = stepIndicatorTracking;
        this.hotelConfig = hotelConfig;
        this.productFlavourFeatureConfig = productFlavourFeatureConfig;
        this.buildConfigProvider = buildConfigProvider;
        this.currencyCodeProvider = currencyCodeProvider;
        this.userLoginStateChangeListener = userLoginStateChangeListener;
        this.userLoginStateCloseListener = userLoginStateCloseListener;
        this.snackBarProvider = snackBarProvider;
        this.rumTrackerProvider = rumTrackerProvider;
        this.growthViewModel = growthViewModel;
        this.growthMobileProvider = growthMobileProvider;
        this.screenshotDetector = screenshotDetector;
        this.shareScreenshot = shareScreenshot;
        this.coroutineScope = coroutineScope;
        this.mesoEventCollectorDataSource = mesoEventCollectorDataSource;
        this.remoteLogger = remoteLogger;
        this.pdpKeyComponents = pdpKeyComponents;
        this.packagesPDPKeyComponents = packagesPDPKeyComponents;
        this.hotelPDPBannerHelper = hotelPDPBannerHelper;
        this.hotelLauncher = hotelLauncher;
        this.saveSheetData = payload;
        this.lodgingPriceAlertsViewModel = lodgingPriceAlertsViewModel;
        this.shareBannerProvider = shareBannerProvider;
        this.lodgingPricesAlertsDataPersistence = lodgingPricesAlertsDataPersistence;
        this.lodgingPriceAlertsActionHandler = lodgingPriceAlertsActionHandler;
        this.permissionRequesterHandler = permissionRequesterHandler;
        C78331a<Pair<HotelOffersResponse.HotelRoomResponse, Boolean>> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.roomPriceOptionSelectedSubject = c78331aM246046c;
        C78332b<Pair<HotelOffersResponse.HotelRoomResponse, Boolean>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.showETPBottomSheetSubject = c78332bM246056c;
        C78332b<PriceDetailData> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.showRoomPriceDetailsSubject = c78332bM246056c2;
        C78331a<List<String>> c78331aM246046c2 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c2, "create(...)");
        this.groundTransfersOfferTokenSubject = c78331aM246046c2;
        C78332b<Unit> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.signInSubject = c78332bM246056c3;
        C78332b<Unit> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.signUpSubject = c78332bM246056c4;
        C78331a<Pair<HotelOffersResponse.HotelRoomResponse, Boolean>> c78331aM246046c3 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c3, "create(...)");
        this.roomSelectedSubject = c78331aM246046c3;
        C78332b<String> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.hotelPriceContentDesc = c78332bM246056c5;
        C78331a<HotelOffersResponse> c78331aM246046c4 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c4, "create(...)");
        this.hotelOffersSubject = c78331aM246046c4;
        C78331a<String> c78331aM246046c5 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c5, "create(...)");
        this.shareSheetCloseSubject = c78331aM246046c5;
        C78331a<Boolean> c78331aM246046c6 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c6, "create(...)");
        this.refreshBottomButtonState = c78331aM246046c6;
        this.etpOffersList = new ArrayList<>();
        C78331a<ReviewSummary> c78331aM246046c7 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c7, "create(...)");
        this.reviewSummarySubject = c78331aM246046c7;
        this.locale = localeProvider.getLocale();
        Boolean bool = Boolean.FALSE;
        C78331a<Boolean> c78331aM246047d = C78331a.m246047d(bool);
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d, "createDefault(...)");
        this.showBookByPhoneObservable = c78331aM246047d;
        C78332b<ArrayList<HotelMedia>> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.galleryObservable = c78332bM246056c6;
        C78331a<String> c78331aM246046c8 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c8, "create(...)");
        this.commonAmenityTextObservable = c78331aM246046c8;
        C78331a<String> c78331aM246046c9 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c9, "create(...)");
        this.showInfositeApiErrorSubject = c78331aM246046c9;
        C78331a<Pair<String, String>> c78331aM246046c10 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c10, "create(...)");
        this.hotelRenovationObservable = c78331aM246046c10;
        C78331a<Pair<String, List<HotelOffersResponse.HotelRoomResponse>>> c78331aM246046c11 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c11, "create(...)");
        this.hotelPayLaterInfoObservable = c78331aM246046c11;
        C78331a<List<HotelOffersResponse.HotelRoomResponse>> c78331aM246046c12 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c12, "create(...)");
        this.roomResponseListObservable = c78331aM246046c12;
        C78331a<ArrayList<HotelRoomDetailViewModel>> c78331aM246046c13 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c13, "create(...)");
        this.hotelRoomDetailViewModelsObservable = c78331aM246046c13;
        C78331a<String> c78331aM246047d2 = C78331a.m246047d("");
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d2, "createDefault(...)");
        this.hotelResortFeeObservable = c78331aM246047d2;
        C78331a<String> c78331aM246046c14 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c14, "create(...)");
        this.hotelResortFeeIncludedTextObservable = c78331aM246046c14;
        C78332b<Boolean> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.hotelResortFeeIconVisibilityStream = c78332bM246056c7;
        C78331a<String> c78331aM246046c15 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c15, "create(...)");
        this.hotelNameObservable = c78331aM246046c15;
        C78331a<String> c78331aM246046c16 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c16, "create(...)");
        this.templateNameObservable = c78331aM246046c16;
        C78331a<Float> c78331aM246046c17 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c17, "create(...)");
        this.hotelRatingObservable = c78331aM246046c17;
        C78331a<String> c78331aM246046c18 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c18, "create(...)");
        this.hotelRatingContentDescriptionObservable = c78331aM246046c18;
        C78331a<Boolean> c78331aM246046c19 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c19, "create(...)");
        this.hotelRatingObservableVisibility = c78331aM246046c19;
        C78331a<Boolean> c78331aM246047d3 = C78331a.m246047d(bool);
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d3, "createDefault(...)");
        this.onlyShowTotalPrice = c78331aM246047d3;
        C78331a<String> c78331aM246046c20 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c20, "create(...)");
        this.roomPriceToShowCustomer = c78331aM246046c20;
        C78331a<String> c78331aM246046c21 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c21, "create(...)");
        this.totalPriceObservable = c78331aM246046c21;
        C78331a<String> c78331aM246046c22 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c22, "create(...)");
        this.priceToShowCustomerObservable = c78331aM246046c22;
        C78331a<List<HotelRate.LodgingMessage>> c78331aM246046c23 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c23, "create(...)");
        this.priceMessagesObservable = c78331aM246046c23;
        C78332b<String> c78332bM246056c8 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c8, "create(...)");
        this.totalPriceMessageStream = c78332bM246056c8;
        C78331a<String> c78331aM246046c24 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c24, "create(...)");
        this.searchInfoObservable = c78331aM246046c24;
        C78332b<String> c78332bM246056c9 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c9, "create(...)");
        this.roomAndGuestStringSubject = c78332bM246056c9;
        C78332b<Boolean> c78332bM246056c10 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c10, "create(...)");
        this.showSelectRoomLayout = c78332bM246056c10;
        C78332b<Boolean> c78332bM246056c11 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c11, "create(...)");
        this.showSelectRoomHeading = c78332bM246056c11;
        C78332b<Boolean> c78332bM246056c12 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c12, "create(...)");
        this.showCommonAmenityText = c78332bM246056c12;
        C78331a<String> c78331aM246046c25 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c25, "create(...)");
        this.userRatingObservable = c78331aM246046c25;
        C78331a<Boolean> c78331aM246046c26 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c26, "create(...)");
        this.isUserRatingAvailableObservable = c78331aM246046c26;
        C78332b<String> c78332bM246056c13 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c13, "create(...)");
        this.cleanlinessMessageObservable = c78332bM246056c13;
        C78331a<String> c78331aM246046c27 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c27, "create(...)");
        this.userRatingContentDescriptionObservable = c78331aM246046c27;
        C78331a<String> c78331aM246046c28 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c28, "create(...)");
        this.userRatingRecommendationTextObservable = c78331aM246046c28;
        AbstractC80849q map = c78331aM246046c26.map(new InterfaceC88525o() { // from class: com.expedia.hotels.infosite.details.BaseHotelDetailViewModel$ratingContainerBackground$1
            @Override // zs3.InterfaceC88525o
            public final Integer apply(Boolean bool2) {
                return Integer.valueOf(bool2.booleanValue() ? C15181R.drawable.white_back_gray_ripple : C10001R.color.white);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        this.ratingContainerBackground = map;
        C78331a<String> c78331aM246046c29 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c29, "create(...)");
        this.numberOfReviewsObservable = c78331aM246046c29;
        C78331a<double[]> c78331aM246046c30 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c30, "create(...)");
        this.hotelLatLngObservable = c78331aM246046c30;
        C78331a<Boolean> c78331aM246046c31 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c31, "create(...)");
        this.mapVisibilitySubject = c78331aM246046c31;
        C78331a<Pair<String, String>> c78331aM246046c32 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c32, "create(...)");
        this.discountPercentageObservable = c78331aM246046c32;
        C78332b<Boolean> c78332bM246056c14 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c14, "create(...)");
        this.shopWithPointsObservable = c78332bM246056c14;
        C78331a<Boolean> c78331aM246047d4 = C78331a.m246047d(bool);
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d4, "createDefault(...)");
        this.hasRegularLoyaltyPointsAppliedObservable = c78331aM246047d4;
        C78331a<String> c78331aM246047d5 = C78331a.m246047d("");
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d5, "createDefault(...)");
        this.promoMessageObservable = c78331aM246047d5;
        C78331a<String> c78331aM246046c33 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c33, "create(...)");
        this.earnMessageObservable = c78331aM246046c33;
        C78331a<Boolean> c78331aM246046c34 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c34, "create(...)");
        this.earnMessageVisibilityObservable = c78331aM246046c34;
        C78331a<Boolean> c78331aM246046c35 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c35, "create(...)");
        this.isDatelessObservable = c78331aM246046c35;
        C78331a<Pair<LocalDate, LocalDate>> c78331aM246046c36 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c36, "create(...)");
        this.newDatesSelected = c78331aM246046c36;
        C78331a<Optional<VIPAccessInfo>> c78331aM246046c37 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c37, "create(...)");
        this.vipAccessInfoSubject = c78331aM246046c37;
        C78332b<Unit> c78332bM246056c15 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c15, "create(...)");
        this.vipMessagingCardClickSubject = c78332bM246056c15;
        C78331a<CharSequence> c78331aM246046c38 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c38, "create(...)");
        this.strikeThroughPriceObservable = c78331aM246046c38;
        C78332b<Boolean> c78332bM246056c16 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c16, "create(...)");
        this.strikeThroughPriceGreaterThanPriceToShowUsersObservable = c78332bM246056c16;
        C78332b<Unit> c78332bM246056c17 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c17, "create(...)");
        this.scrollToRoom = c78332bM246056c17;
        C78332b<Unit> c78332bM246056c18 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c18, "create(...)");
        this.scrollToRoomHeading = c78332bM246056c18;
        C78332b<Unit> c78332bM246056c19 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c19, "create(...)");
        this.returnToSearchSubject = c78332bM246056c19;
        C78332b<Hotel> c78332bM246056c20 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c20, "create(...)");
        this.hotelSelectedObservable = c78332bM246056c20;
        C78331a<Boolean> c78331aM246047d6 = C78331a.m246047d(bool);
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d6, "createDefault(...)");
        this.allRoomsSoldOut = c78331aM246047d6;
        C78331a<Boolean> c78331aM246047d7 = C78331a.m246047d(bool);
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d7, "createDefault(...)");
        this.drawCircleMarkerSubject = c78331aM246047d7;
        C78332b<SpaceDetails> c78332bM246056c21 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c21, "create(...)");
        this.spaceDetailsSectionSubject = c78332bM246056c21;
        C78331a<String> c78331aM246046c39 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c39, "create(...)");
        this.landmarksSearchTextObservable = c78331aM246046c39;
        this.shouldShowCircleForRatings = posInfoProvider.shouldShowCircleForRatings();
        C78332b<String> c78332bM246056c22 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c22, "create(...)");
        this.roomStpInfoClickedSubject = c78332bM246056c22;
        C78332b<Unit> c78332bM246056c23 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c23, "create(...)");
        this.vacationRentalChangeSearchHeadingUpdateSubject = c78332bM246056c23;
        C78331a<SingleUnitOffer> c78331aM246046c40 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c40, "create(...)");
        this.singleUnitOfferSubject = c78331aM246046c40;
        C78332b<StepIndicatorData> c78332bM246056c24 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c24, "create(...)");
        this.stepIndicatorDataObservable = c78332bM246056c24;
        C78332b<PriceSummaryData> c78332bM246056c25 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c25, "create(...)");
        this.priceSummaryDataObservable = c78332bM246056c25;
        C78332b<TripsViewData> c78332bM246056c26 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c26, "create(...)");
        this.tripsViewDataObservable = c78332bM246056c26;
        C78332b<Optional<HotelSearchMessageResult>> c78332bM246056c27 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c27, "create(...)");
        this.legalMessageObservable = c78332bM246056c27;
        C78332b<TripsViewData> c78332bM246056c28 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c28, "create(...)");
        this.tripSaveItemSnackbarObservable = c78332bM246056c28;
        C78332b<String> c78332bM246056c29 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c29, "create(...)");
        this.showSnackbarAboveBottomBar = c78332bM246056c29;
        this.selectedRoomIndex = -1;
        this.loadTimeData = new PageUsableData();
        this.shouldShowShareIcon = infoSiteWidgetManager.shouldShowShareIcon();
        boolean zIsPackageHotel = infoSiteWidgetManager.isPackageHotel();
        this.isPackage = zIsPackageHotel;
        this.isPreBundlePackage = infoSiteWidgetManager.isPreBundlePackageHotel();
        this.shouldShowPropertyPrice = infoSiteWidgetManager.isPropertyPriceVisible();
        this.resortFeeFormatter = new HotelResortFeeFormatter(currencyCodeProvider);
        C83961b c83961b2 = new C83961b();
        this.compositeDisposable = c83961b2;
        C78332b<Pair<HotelSearchParams, PropertySharedUiPublish>> c78332bM246056c30 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c30, "create(...)");
        this.showSharedUIOfferComponentOnOneKeyToggleStateChange = c78332bM246056c30;
        C78332b<Pair<HotelSearchParams, PropertySharedUiPublish>> c78332bM246056c31 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c31, "create(...)");
        this.showVrbexSharedUIOfferComponentOnOneKeyToggleStateChange = c78332bM246056c31;
        C78332b<Pair<HotelSearchParams, PropertySharedUiPublish>> c78332bM246056c32 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c32, "create(...)");
        this.showSharedUIOfferComponent = c78332bM246056c32;
        C78332b<Pair<HotelSearchParams, PropertySharedUiPublish>> c78332bM246056c33 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c33, "create(...)");
        this.showSharedUiInfoComponent = c78332bM246056c33;
        C78332b<Pair<String, AbstractC46506w0<PropertySearchCriteriaInput>>> c78332bM246056c34 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c34, "create(...)");
        this.showSimilarProperties = c78332bM246056c34;
        C78332b<AbstractC85395g0> c78332bM246056c35 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c35, "create(...)");
        this.propertyOfferExternalLaunchSubject = c78332bM246056c35;
        C78332b<Triple<Boolean, RatePlan, List<String>>> c78332bM246056c36 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c36, "create(...)");
        this.absExternalLaunchSubject = c78332bM246056c36;
        C78332b<List<HotelOffersResponse.HotelRoomResponse>> c78332bM246056c37 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c37, "create(...)");
        this.roomInformationStream = c78332bM246056c37;
        this.sharedUiSignalProvider = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.hotels.infosite.details.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseHotelDetailViewModel.sharedUiSignalProvider_delegate$lambda$0();
            }
        });
        this.isPackageShareOn = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.hotels.infosite.details.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(BaseHotelDetailViewModel.isPackageShareOn_delegate$lambda$1(this.f52625d));
            }
        });
        if (zIsPackageHotel) {
            c83961b = c83961b2;
            c78331a = c78331aM246046c4;
            zIsVariantOne = TnLEvaluator.DefaultImpls.isVariantTwo$default(tnLEvaluator, TnLMVTValue.PACKAGES_SHAREABLE_LINK_HOTEL, false, 2, null);
            z14 = true;
        } else {
            c83961b = c83961b2;
            c78331a = c78331aM246046c4;
            z14 = true;
            zIsVariantOne = tnLEvaluator.isVariantOne(TnLMVTValue.SHARE_BUTTON_HOTEL_PDP, true);
        }
        this.shouldUseSocialShareButton = zIsVariantOne;
        this.isHotelPdpPage = z14;
        C78332b<PropertyMapQuery.Map> c78332bM246056c38 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c38, "create(...)");
        this.sharedUiMapClickedSubject = c78332bM246056c38;
        C78332b<Unit> c78332bM246056c39 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c39, "create(...)");
        this.searchLocationsClickedSubject = c78332bM246056c39;
        C78331a<HotelOffersResponse> c78331aM246046c41 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c41, "create(...)");
        this.reviewsDataObservable = c78331aM246046c41;
        this.resortFeeContainerClickObserver = RxKt.endlessObserver(new Function1() { // from class: com.expedia.hotels.infosite.details.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseHotelDetailViewModel.resortFeeContainerClickObserver$lambda$2(this.f52626d, (Unit) obj);
            }
        });
        HotelDetailTopAmenitiesViewModel hotelDetailTopAmenitiesViewModel = new HotelDetailTopAmenitiesViewModel(stringSource);
        this.hotelDetailTopAmenitiesViewModel = hotelDetailTopAmenitiesViewModel;
        ObservableOld observableOld = ObservableOld.INSTANCE;
        this.strikeThroughPriceVisibility = observableOld.combineLatest(c78332bM246056c16, c78331aM246047d6, c78332bM246056c14, new Function3() { // from class: com.expedia.hotels.infosite.details.p
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return Boolean.valueOf(BaseHotelDetailViewModel.strikeThroughPriceVisibility$lambda$3((Boolean) obj, (Boolean) obj2, (Boolean) obj3));
            }
        });
        this.perNightVisibility = observableOld.combineLatest(c78331aM246047d3, c78331aM246047d6, new Function2() { // from class: com.expedia.hotels.infosite.details.q
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(BaseHotelDetailViewModel.perNightVisibility$lambda$4(this.f52629d, (Boolean) obj, (Boolean) obj2));
            }
        });
        this.perNightVariantVisibility = observableOld.combineLatest(c78331aM246047d3, c78331aM246047d6, c78331aM246046c23, new Function3() { // from class: com.expedia.hotels.infosite.details.r
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return Boolean.valueOf(BaseHotelDetailViewModel.perNightVariantVisibility$lambda$5(this.f52631d, (Boolean) obj, (Boolean) obj2, (List) obj3));
            }
        });
        this.payByPhoneContainerVisibility = observableOld.combineLatest(c78331aM246047d, c78331aM246047d6, new Function2() { // from class: com.expedia.hotels.infosite.details.s
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(BaseHotelDetailViewModel.payByPhoneContainerVisibility$lambda$6((Boolean) obj, (Boolean) obj2));
            }
        });
        this.hotelMessagingContainerVisibility = observableOld.combineLatest(c78331aM246047d5, c78331aM246047d6, c78331aM246047d4, new Function3() { // from class: com.expedia.hotels.infosite.details.b
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return Boolean.valueOf(BaseHotelDetailViewModel.hotelMessagingContainerVisibility$lambda$7((String) obj, (Boolean) obj2, (Boolean) obj3));
            }
        });
        C78331a<HotelSearchParams> c78331aM246046c42 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c42, "create(...)");
        this.paramsSubject = c78331aM246046c42;
        C78331a<HotelOffersResponse> c78331a2 = c78331a;
        this.hotelErrorMessage = observableOld.combineLatest(c78331aM246047d6, c78331a2, new Function2() { // from class: com.expedia.hotels.infosite.details.c
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return BaseHotelDetailViewModel.hotelErrorMessage$lambda$10((Boolean) obj, (HotelOffersResponse) obj2);
            }
        });
        this.showPriceAndSoldOutContainer = observableOld.combineLatest(c78331aM246047d6, c78331a2, c78331aM246046c35, new Function3() { // from class: com.expedia.hotels.infosite.details.d
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return Boolean.valueOf(BaseHotelDetailViewModel.showPriceAndSoldOutContainer$lambda$11((Boolean) obj, (HotelOffersResponse) obj2, (Boolean) obj3));
            }
        });
        this.internalShowPriceBlockBottomSheet = C5629u0.m25784a(new PriceSummaryBottomSheetState(false, null, EnumC73855f.f298398i, 3, null));
        c78331aM246047d3.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.BaseHotelDetailViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean bool2) {
                (bool2.booleanValue() ? BaseHotelDetailViewModel.this.getTotalPriceObservable() : BaseHotelDetailViewModel.this.getPriceToShowCustomerObservable()).subscribe(BaseHotelDetailViewModel.this.getRoomPriceToShowCustomer());
            }
        });
        c78331aM246046c13.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.BaseHotelDetailViewModel.2
            @Override // zs3.InterfaceC88517g
            public final void accept(final ArrayList<HotelRoomDetailViewModel> arrayList) {
                C83961b c83961b3 = BaseHotelDetailViewModel.this.roomSubscriptions;
                if (c83961b3 != null) {
                    c83961b3.dispose();
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                BaseHotelDetailViewModel.this.roomSubscriptions = new C83961b();
                Intrinsics.m123812g(arrayList);
                final BaseHotelDetailViewModel baseHotelDetailViewModel = BaseHotelDetailViewModel.this;
                for (HotelRoomDetailViewModel hotelRoomDetailViewModel : arrayList) {
                    C83961b c83961b4 = baseHotelDetailViewModel.roomSubscriptions;
                    if (c83961b4 != null) {
                        c83961b4.mo25118a(hotelRoomDetailViewModel.getRoomSoldOut().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.BaseHotelDetailViewModel$2$1$1
                            @Override // zs3.InterfaceC88517g
                            public final void accept(Boolean bool2) {
                                BaseHotelDetailViewModel baseHotelDetailViewModel2 = baseHotelDetailViewModel;
                                ArrayList<HotelRoomDetailViewModel> arrayList2 = arrayList;
                                Intrinsics.m123812g(arrayList2);
                                if (baseHotelDetailViewModel2.areAllRoomDetailsSoldOut(arrayList2)) {
                                    baseHotelDetailViewModel.getAllRoomsSoldOut().onNext(Boolean.TRUE);
                                }
                            }
                        }));
                    }
                }
                BaseHotelDetailViewModel.this.getAllRoomsSoldOut().onNext(Boolean.valueOf(BaseHotelDetailViewModel.this.areAllRoomDetailsSoldOut(arrayList)));
            }
        });
        c78332bM246056c20.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.BaseHotelDetailViewModel.3
            @Override // zs3.InterfaceC88517g
            public final void accept(Hotel hotel) {
                if (Intrinsics.m123810e(hotel.getHotelId(), BaseHotelDetailViewModel.this.getHotelId()) && (BaseHotelDetailViewModel.this.getPropertyOfferError() != null || BaseHotelDetailViewModel.this.getPropertySummaryError() != null)) {
                    BaseHotelDetailViewModel.this.refreshProperty();
                }
                BaseHotelDetailViewModel.this.getLoadTimeData().markPageLoadStarted(System.currentTimeMillis());
                BaseHotelDetailViewModel.this.startPdpPerformanceTracker();
            }
        });
        c78331a2.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.BaseHotelDetailViewModel.4
            @Override // zs3.InterfaceC88517g
            public final void accept(HotelOffersResponse hotelOffersResponse) {
                BaseHotelDetailViewModel baseHotelDetailViewModel = BaseHotelDetailViewModel.this;
                Intrinsics.m123812g(hotelOffersResponse);
                baseHotelDetailViewModel.offerReturned(hotelOffersResponse);
            }
        });
        c78331a2.subscribe(hotelDetailTopAmenitiesViewModel.getHotelOffersObserver());
        c78331aM246047d6.subscribe(hotelDetailTopAmenitiesViewModel.getSoldOutObserver());
        C83961b c83961b3 = c83961b;
        c83961b3.mo25118a(c78331aM246046c7.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.BaseHotelDetailViewModel.5
            @Override // zs3.InterfaceC88517g
            public final void accept(ReviewSummary reviewSummary) {
                BaseHotelDetailViewModel.this.getCleanlinessMessageObservable().onNext(reviewSummary.getCleanlinessMessage());
                BaseHotelDetailViewModel.this.updateTotalReviewCount(reviewSummary.getTotalReviewCnt());
                BaseHotelDetailViewModel.this.updateGuestRating(reviewSummary.getAvgOverallRating(), reviewSummary.getCleanlinessMessage());
            }
        }));
        InterfaceC83962c interfaceC83962cSubscribe = hotelDetailTopAmenitiesViewModel.getEtpClickedObserver().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.BaseHotelDetailViewModel$etpClickedDisposable$1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                C78331a<Pair<String, List<HotelOffersResponse.HotelRoomResponse>>> hotelPayLaterInfoObservable = this.this$0.getHotelPayLaterInfoObservable();
                String str = this.this$0.getHotelOffersResponse().hotelCountry;
                if (str == null) {
                    str = "";
                }
                hotelPayLaterInfoObservable.onNext(new Pair<>(str, this.this$0.getHotelOffersResponse().hotelRoomResponse));
                this.this$0.getHotelTracking().trackHotelEtpInfo();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        c83961b3.mo25118a(interfaceC83962cSubscribe);
        c83961b3.mo25118a(c78331aM246046c3.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.BaseHotelDetailViewModel.6
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<? extends HotelOffersResponse.HotelRoomResponse, Boolean> pair) {
                BaseHotelDetailViewModel baseHotelDetailViewModel = BaseHotelDetailViewModel.this;
                Intrinsics.m123812g(pair);
                baseHotelDetailViewModel.onRoomSelection(pair);
            }
        }));
        c83961b3.mo25118a(c78331aM246046c.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.BaseHotelDetailViewModel.7
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<? extends HotelOffersResponse.HotelRoomResponse, Boolean> pair) {
                HotelTracking.PaymentType paymentType = pair.m122970e().isPayLater ? pair.m122970e().depositRequired ? HotelTracking.PaymentType.PAY_LATER_WITH_DEPOSIT : HotelTracking.PaymentType.PAY_LATER : HotelTracking.PaymentType.PAY_NOW;
                if (pair.m122971f().booleanValue()) {
                    BaseHotelDetailViewModel.this.getHotelTracking().trackHotelRoomPriceOptionSelectedFromRoomDetails(paymentType);
                } else {
                    BaseHotelDetailViewModel.this.getHotelTracking().trackHotelRoomPriceOptionSelected(paymentType);
                }
            }
        }));
        if (shouldShowPriceAlertsComponents()) {
            final InterfaceC5604i<Boolean> interfaceC5604iIsAbleToProceed = lodgingPriceAlertsActionHandler.isAbleToProceed();
            C5608k.m25664O(new InterfaceC5604i<Unit>() { // from class: com.expedia.hotels.infosite.details.BaseHotelDetailViewModel$special$$inlined$map$1

                /* compiled from: Emitters.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: com.expedia.hotels.infosite.details.BaseHotelDetailViewModel$special$$inlined$map$1$2 */
                public static final class C152202<T> implements InterfaceC5606j {
                    final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                    final /* synthetic */ BaseHotelDetailViewModel this$0;

                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @DebugMetadata(m123674c = "com.expedia.hotels.infosite.details.BaseHotelDetailViewModel$special$$inlined$map$1$2", m123675f = "BaseHotelDetailViewModel.kt", m123676l = {50}, m123677m = "emit")
                    /* renamed from: com.expedia.hotels.infosite.details.BaseHotelDetailViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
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
                            return C152202.this.emit(null, this);
                        }
                    }

                    public C152202(InterfaceC5606j interfaceC5606j, BaseHotelDetailViewModel baseHotelDetailViewModel) {
                        this.$this_unsafeFlow = interfaceC5606j;
                        this.this$0 = baseHotelDetailViewModel;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                    @Override // aw3.InterfaceC5606j
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                        /*
                            r4 = this;
                            boolean r0 = r6 instanceof com.expedia.hotels.infosite.details.BaseHotelDetailViewModel$special$$inlined$map$1.C152202.AnonymousClass1
                            if (r0 == 0) goto L13
                            r0 = r6
                            com.expedia.hotels.infosite.details.BaseHotelDetailViewModel$special$$inlined$map$1$2$1 r0 = (com.expedia.hotels.infosite.details.BaseHotelDetailViewModel$special$$inlined$map$1.C152202.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L18
                        L13:
                            com.expedia.hotels.infosite.details.BaseHotelDetailViewModel$special$$inlined$map$1$2$1 r0 = new com.expedia.hotels.infosite.details.BaseHotelDetailViewModel$special$$inlined$map$1$2$1
                            r0.<init>(r6)
                        L18:
                            java.lang.Object r6 = r0.result
                            java.lang.Object r1 = du3.C23268a.m68194g()
                            int r2 = r0.label
                            r3 = 1
                            if (r2 == 0) goto L31
                            if (r2 != r3) goto L29
                            kotlin.ResultKt.m122984b(r6)
                            goto L52
                        L29:
                            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                            r4.<init>(r5)
                            throw r4
                        L31:
                            kotlin.ResultKt.m122984b(r6)
                            aw3.j r6 = r4.$this_unsafeFlow
                            java.lang.Boolean r5 = (java.lang.Boolean) r5
                            boolean r5 = r5.booleanValue()
                            if (r5 == 0) goto L47
                            com.expedia.hotels.infosite.details.BaseHotelDetailViewModel r4 = r4.this$0
                            wb2.l r4 = r4.getLodgingPriceAlertsViewModel()
                            r4.onClick()
                        L47:
                            kotlin.Unit r4 = kotlin.Unit.f159932a
                            r0.label = r3
                            java.lang.Object r4 = r6.emit(r4, r0)
                            if (r4 != r1) goto L52
                            return r1
                        L52:
                            kotlin.Unit r4 = kotlin.Unit.f159932a
                            return r4
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.infosite.details.BaseHotelDetailViewModel$special$$inlined$map$1.C152202.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }

                @Override // aw3.InterfaceC5604i
                public Object collect(InterfaceC5606j<? super Unit> interfaceC5606j, Continuation continuation) {
                    Object objCollect = interfaceC5604iIsAbleToProceed.collect(new C152202(interfaceC5606j, this), continuation);
                    return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
                }
            }, coroutineScope);
        }
        this.showSponsoredContentPartnerGalleryAdForVrbo = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.hotels.infosite.details.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(BaseHotelDetailViewModel.showSponsoredContentPartnerGalleryAdForVrbo_delegate$lambda$37(this.f52610d));
            }
        });
        this.isReviewsOverviewFeatureGateEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.hotels.infosite.details.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(BaseHotelDetailViewModel.isReviewsOverviewFeatureGateEnabled_delegate$lambda$38(this.f52611d));
            }
        });
        this.isAppShellFeatureGateEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.hotels.infosite.details.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(BaseHotelDetailViewModel.isAppShellFeatureGateEnabled_delegate$lambda$39(this.f52615d));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean areAllRoomDetailsSoldOut(ArrayList<HotelRoomDetailViewModel> viewModels) {
        if (viewModels != null && viewModels.isEmpty()) {
            return false;
        }
        Iterator<T> it = viewModels.iterator();
        while (it.hasNext()) {
            Boolean boolM246049e = ((HotelRoomDetailViewModel) it.next()).getRoomSoldOut().m246049e();
            if (boolM246049e != null ? boolM246049e.booleanValue() : false) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void changePriceSummaryTravelers$default(BaseHotelDetailViewModel baseHotelDetailViewModel, int i14, List list, boolean z14, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: changePriceSummaryTravelers");
        }
        if ((i15 & 2) != 0) {
            list = null;
        }
        if ((i15 & 4) != 0) {
            z14 = false;
        }
        baseHotelDetailViewModel.changePriceSummaryTravelers(i14, list, z14);
    }

    private final List<List<String>> getAllValueAdds(HotelOffersResponse hotelOffersResponse) {
        List<HotelOffersResponse.HotelRoomResponse> hotelRoomResponse = hotelOffersResponse.hotelRoomResponse;
        Intrinsics.checkNotNullExpressionValue(hotelRoomResponse, "hotelRoomResponse");
        ArrayList arrayList = new ArrayList();
        for (Object obj : hotelRoomResponse) {
            if (((HotelOffersResponse.HotelRoomResponse) obj).valueAdds != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            List<HotelOffersResponse.ValueAdds> valueAdds = ((HotelOffersResponse.HotelRoomResponse) it.next()).valueAdds;
            Intrinsics.checkNotNullExpressionValue(valueAdds, "valueAdds");
            List<HotelOffersResponse.ValueAdds> list = valueAdds;
            ArrayList arrayList3 = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it4 = list.iterator();
            while (it4.hasNext()) {
                arrayList3.add(((HotelOffersResponse.ValueAdds) it4.next()).description);
            }
            arrayList2.add(arrayList3);
        }
        return arrayList2;
    }

    private final HotelRate getChargeableRate(HotelOffersResponse offerResponse) {
        HotelOffersResponse.HotelRoomResponse hotelRoomResponse;
        HotelOffersResponse.RateInfo rateInfo;
        List<HotelOffersResponse.HotelRoomResponse> list = offerResponse.hotelRoomResponse;
        if (list == null || (hotelRoomResponse = (HotelOffersResponse.HotelRoomResponse) CollectionsKt.firstOrNull(list)) == null || (rateInfo = hotelRoomResponse.rateInfo) == null) {
            return null;
        }
        return rateInfo.chargeableRateInfo;
    }

    private final List<String> getCommonValueAdds(List<? extends List<String>> allValueAdds) {
        if (allValueAdds.isEmpty()) {
            return C41063f.m123527n();
        }
        List listM0 = CollectionsKt.m123343m0(allValueAdds, 1);
        List<String> listT1 = CollectionsKt.m123358t1((Collection) CollectionsKt.m123361v0(allValueAdds));
        Iterator it = listM0.iterator();
        while (it.hasNext()) {
            listT1.retainAll((List) it.next());
        }
        return listT1;
    }

    private final String getHeroImageId() {
        HotelSearchParams hotelSearchParamsM246049e = this.paramsSubject.m246049e();
        if (hotelSearchParamsM246049e != null) {
            return hotelSearchParamsM246049e.getHeroImageId();
        }
        return null;
    }

    private final List<String> getKeyComponents() {
        return isPackageHotel() ? this.packagesPDPKeyComponents.getComponentsIds() : this.pdpKeyComponents.getPdpKeyComponentsIds();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit getNewCalendar$lambda$34(Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, BaseHotelDetailViewModel baseHotelDetailViewModel, boolean z14, Object obj) {
        LocalDate localDatePlusDays;
        Intrinsics.m123813h(obj, "null cannot be cast to non-null type androidx.core.util.Pair<*, *>");
        C42822e c42822e = (C42822e) obj;
        Long l14 = (Long) c42822e.f170659a;
        Long l15 = (Long) c42822e.f170660b;
        boolean z15 = false;
        boolean z16 = (l14 == null || l15 == null) ? false : true;
        if (l14 == null && l15 == null) {
            z15 = true;
        }
        if (z16 || z15) {
            LocalDate localDate = l14 != null ? new LocalDate(l14.longValue(), DateTimeZone.UTC) : null;
            LocalDate localDate2 = l15 != null ? new LocalDate(l15.longValue(), DateTimeZone.UTC) : null;
            if (!Intrinsics.m123810e(l14, objectRef.f160328d) || !Intrinsics.m123810e(l15, objectRef2.f160328d)) {
                if (Intrinsics.m123810e(localDate, localDate2)) {
                    localDatePlusDays = localDate2 != null ? localDate2.plusDays(1) : null;
                } else {
                    localDatePlusDays = localDate2;
                }
                baseHotelDetailViewModel.isDatelessObservable.onNext(Boolean.valueOf(z15));
                LocalDate localDate3 = localDate;
                onNewCalendarDateChanged$default(baseHotelDetailViewModel, localDate3, localDatePlusDays, false, 4, null);
                if (z14) {
                    baseHotelDetailViewModel.newDatesSelected.onNext(new Pair<>(localDate3, localDatePlusDays));
                }
            }
        }
        return Unit.f159932a;
    }

    private final String getPromoText(HotelOffersResponse offerResponse) throws NumberFormatException {
        HotelOffersResponse.HotelRoomResponse hotelRoomResponse;
        List<HotelOffersResponse.HotelRoomResponse> list = offerResponse.hotelRoomResponse;
        if (list != null && (hotelRoomResponse = (HotelOffersResponse.HotelRoomResponse) CollectionsKt.firstOrNull(list)) != null) {
            String currentAllotment = hotelRoomResponse.currentAllotment;
            Intrinsics.checkNotNullExpressionValue(currentAllotment, "currentAllotment");
            int i14 = Integer.parseInt(currentAllotment);
            if (1 <= i14 && i14 < 6 && !hotelRoomResponse.isPackage() && !this.pointOfSaleSource.getPointOfSale().supportsRemoveAvailabilityMessage()) {
                return this.stringSource.fetchQuantityString(C15181R.plurals.num_rooms_left_at_this_price, i14, Integer.valueOf(i14));
            }
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getTravelersSelector$lambda$35(BaseHotelDetailViewModel baseHotelDetailViewModel, TravelerSelectionInfo it) {
        Intrinsics.checkNotNullParameter(it, "it");
        baseHotelDetailViewModel.onNewTravelersSelected(it);
        return Unit.f159932a;
    }

    private final String getUserRatingContentDescription(float hotelGuestRating, String cleanlinessMessage) {
        StringBuilder sb4 = new StringBuilder();
        if (Intrinsics.m123810e(this.isUserRatingAvailableObservable.m246049e(), Boolean.TRUE)) {
            String strFetch = this.stringSource.fetch(C15181R.string.accessibility_cont_desc_user_rating);
            String strFetchWithPhrase = this.stringSource.fetchWithPhrase(C10001R.string.hotel_rating_bar_cont_desc_TEMPLATE, C41077t.m123594n(TuplesKt.m122991a("rating", this.guestRatingFormatter.getFormattedRating(hotelGuestRating)), TuplesKt.m122991a("maximum", String.valueOf(this.guestRatingFormatter.getMaxRating()))));
            String recommendedText = this.guestRatingFormatter.getRecommendedText(hotelGuestRating);
            String strFetch2 = this.stringSource.fetch(C10001R.string.accessibility_cont_desc_role_button);
            sb4.append(strFetch + ", " + strFetchWithPhrase + recommendedText);
            if (!StringsKt.m130339n0(cleanlinessMessage)) {
                sb4.append(", " + cleanlinessMessage);
            }
            sb4.append(", " + ((Object) this.numberOfReviewsObservable.m246049e()) + " " + strFetch2);
        } else {
            sb4.append(this.stringSource.fetch(C15181R.string.no_reviews));
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final VIPAccessInfo getVipAccessInfo(LoyaltyMembershipTier tier, String brand) {
        int i14 = WhenMappings.$EnumSwitchMapping$1[tier.ordinal()];
        if (i14 == 1) {
            return new VIPAccessInfo(brand, this.stringSource.fetch(C15181R.string.base_vip_title), this.stringSource.fetch(C15181R.string.base_vip_content));
        }
        if (i14 == 2) {
            return new VIPAccessInfo(brand, this.stringSource.fetch(C15181R.string.middle_vip_title), this.stringSource.fetch(C15181R.string.middle_vip_content));
        }
        if (i14 == 3) {
            return new VIPAccessInfo(brand, this.stringSource.fetch(C15181R.string.top_vip_title), this.stringSource.fetch(C15181R.string.top_vip_content));
        }
        if (i14 == 4) {
            return new VIPAccessInfo(brand, this.stringSource.fetch(C15181R.string.default_vip_title), this.stringSource.fetch(C15181R.string.default_vip_content));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable groupAndSortRoomList$lambda$17(HotelOffersResponse.HotelRoomResponse it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Float.valueOf(it.rateInfo.chargeableRateInfo.priceToShowUsers);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable groupAndSortRoomList$lambda$18(HotelOffersResponse.HotelRoomResponse it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.hasFreeCancellation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable groupAndSortRoomList$lambda$19(HotelOffersResponse.HotelRoomResponse it) {
        int i14;
        Intrinsics.checkNotNullParameter(it, "it");
        List<HotelOffersResponse.ValueAdds> valueAdds = it.valueAdds;
        if (valueAdds != null) {
            Intrinsics.checkNotNullExpressionValue(valueAdds, "valueAdds");
            i14 = -valueAdds.size();
        } else {
            i14 = 0;
        }
        return Integer.valueOf(i14);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void handleReserveButtonClickFromSharedUI$default(BaseHotelDetailViewModel baseHotelDetailViewModel, boolean z14, RatePlan ratePlan, List list, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleReserveButtonClickFromSharedUI");
        }
        if ((i14 & 4) != 0) {
            list = null;
        }
        baseHotelDetailViewModel.handleReserveButtonClickFromSharedUI(z14, ratePlan, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String hotelErrorMessage$lambda$10(Boolean bool, HotelOffersResponse hotelOffersResponse) {
        if (!bool.booleanValue()) {
            return "";
        }
        HotelOfferErrorMessage hotelOfferErrorMessage = hotelOffersResponse.errorMessage;
        String text = hotelOfferErrorMessage != null ? hotelOfferErrorMessage.getText() : null;
        return text == null ? "" : text;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean hotelMessagingContainerVisibility$lambda$7(String str, Boolean bool, Boolean bool2) {
        return (Strings.isNotEmpty(str) || bool2.booleanValue()) && !bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isAppShellFeatureGateEnabled_delegate$lambda$39(BaseHotelDetailViewModel baseHotelDetailViewModel) {
        return baseHotelDetailViewModel.tnLEvaluator.isVariant(TnLMVTValue.APP_SHELL_LODGING_PDP_MARGIN_FEATURE_GATE, true);
    }

    public static /* synthetic */ boolean isInLegacyFallbackDeprecatedExperiment$default(BaseHotelDetailViewModel baseHotelDetailViewModel, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isInLegacyFallbackDeprecatedExperiment");
        }
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        return baseHotelDetailViewModel.isInLegacyFallbackDeprecatedExperiment(z14);
    }

    private final boolean isPackageShareOn() {
        return ((Boolean) this.isPackageShareOn.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isPackageShareOn_delegate$lambda$1(BaseHotelDetailViewModel baseHotelDetailViewModel) {
        return baseHotelDetailViewModel.isPackage && baseHotelDetailViewModel.tnLEvaluator.isVariant(TnLMVTValue.PACKAGES_SHAREABLE_LINK_HOTEL, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isReviewsOverviewFeatureGateEnabled_delegate$lambda$38(BaseHotelDetailViewModel baseHotelDetailViewModel) {
        return baseHotelDetailViewModel.tnLEvaluator.isVariant(TnLMVTValue.PDP_PRODUCT_REVIEWS_OVERVIEW_FEATURE_GATE, true);
    }

    private final void logPageUsableTimeMetric() {
        String loadTimeInSeconds = this.loadTimeData.getLoadTimeInSeconds();
        if (loadTimeInSeconds != null) {
            SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, new PageUsableTimeEvent(), C41077t.m123594n(TuplesKt.m122991a(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_TIME_EVENT_KEY, HotelDetailConstants.LODGING_PDP_LOAD_VIEW_TIME_NAME), TuplesKt.m122991a(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, loadTimeInSeconds)), null, 4, null);
        }
    }

    private final void logPerformanceMetric() {
        this.loadTimeData.markAllViewsLoaded(System.currentTimeMillis());
        logPageUsableTimeMetric();
        stopPdpPerformanceTracker();
    }

    public static /* synthetic */ void onDetailsViewScrollPositionChanged$default(BaseHotelDetailViewModel baseHotelDetailViewModel, int i14, boolean z14, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onDetailsViewScrollPositionChanged");
        }
        if ((i15 & 2) != 0) {
            z14 = false;
        }
        baseHotelDetailViewModel.onDetailsViewScrollPositionChanged(i14, z14);
    }

    public static /* synthetic */ void onNewCalendarDateChanged$default(BaseHotelDetailViewModel baseHotelDetailViewModel, LocalDate localDate, LocalDate localDate2, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onNewCalendarDateChanged");
        }
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        baseHotelDetailViewModel.onNewCalendarDateChanged(localDate, localDate2, z14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean payByPhoneContainerVisibility$lambda$6(Boolean bool, Boolean bool2) {
        return bool.booleanValue() && !bool2.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean perNightVariantVisibility$lambda$5(BaseHotelDetailViewModel baseHotelDetailViewModel, Boolean bool, Boolean bool2, List list) {
        List list2 = list;
        return ((list2 != null && !list2.isEmpty()) || bool.booleanValue() || bool2.booleanValue() || baseHotelDetailViewModel.shouldDisplayDetailedPricePerDescription() || !baseHotelDetailViewModel.shouldShowDualPrice()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean perNightVisibility$lambda$4(BaseHotelDetailViewModel baseHotelDetailViewModel, Boolean bool, Boolean bool2) {
        return (bool.booleanValue() || bool2.booleanValue() || baseHotelDetailViewModel.shouldDisplayDetailedPricePerDescription() || baseHotelDetailViewModel.shouldShowDualPrice()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit propertyOfferExternalLaunch$lambda$43(BaseHotelDetailViewModel baseHotelDetailViewModel, AbstractC85395g0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        baseHotelDetailViewModel.propertyOfferExternalLaunchSubject.onNext(it);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit resortFeeContainerClickObserver$lambda$2(BaseHotelDetailViewModel baseHotelDetailViewModel, Unit it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String strFetch = baseHotelDetailViewModel.stringSource.fetch(C15181R.string.additional_fees);
        HotelOffersResponse.HotelText hotelText = baseHotelDetailViewModel.getHotelOffersResponse().hotelMandatoryFeesText;
        String str = hotelText != null ? hotelText.content : null;
        if (str == null) {
            str = "";
        }
        baseHotelDetailViewModel.hotelRenovationObservable.onNext(new Pair<>(strFetch, str));
        baseHotelDetailViewModel.trackHotelResortFeeInfoClick();
        return Unit.f159932a;
    }

    private final void setUpVipAccessInfo(HotelOffersResponse offerResponse) {
        LoyaltyMembershipTier loyaltyMembershipTier;
        UserLoyaltyMembershipInfo loyaltyMembershipInformation;
        boolean z14 = offerResponse.isVipAccess && this.pointOfSaleSource.getPointOfSale().supportsVipAccess();
        String flavor = this.buildConfigProvider.getFlavor();
        if (!getShouldShowVipAccessInfo() || !z14) {
            this.vipAccessInfoSubject.onNext(new Optional<>(null));
            return;
        }
        if (Intrinsics.m123810e(flavor, "hcom")) {
            this.vipAccessInfoSubject.onNext(new Optional<>(new VIPAccessInfo(flavor, this.stringSource.fetch(C15181R.string.vip_access), "")));
            return;
        }
        IUser user = this.userStateManager.getUserSource().getUser();
        if (user == null || (loyaltyMembershipInformation = user.getLoyaltyMembershipInformation()) == null || (loyaltyMembershipTier = loyaltyMembershipInformation.getLoyaltyMembershipTier()) == null) {
            loyaltyMembershipTier = LoyaltyMembershipTier.NONE;
        }
        this.vipAccessInfoSubject.onNext(new Optional<>(getVipAccessInfo(loyaltyMembershipTier, flavor)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC77835d sharedUiSignalProvider_delegate$lambda$0() {
        return C33416e.f126056a.m99023f();
    }

    private final boolean shouldSkipPerformanceTracking() {
        return LodgingContainerTNLKt.shouldLaunchPDPContainer$default(this.tnLEvaluator, false, 2, null) && getScreenId() == ScreenId.HOTEL_PDP;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean showPriceAndSoldOutContainer$lambda$11(Boolean bool, HotelOffersResponse hotelOffersResponse, Boolean bool2) {
        if (bool2.booleanValue()) {
            return false;
        }
        HotelOfferErrorMessage hotelOfferErrorMessage = hotelOffersResponse.errorMessage;
        String text = hotelOfferErrorMessage != null ? hotelOfferErrorMessage.getText() : null;
        return text == null || text.length() == 0 || !bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean showSponsoredContentPartnerGalleryAdForVrbo_delegate$lambda$37(BaseHotelDetailViewModel baseHotelDetailViewModel) {
        return baseHotelDetailViewModel.tnLEvaluator.isVariant(TnLMVTValue.ENABLE_VRBO_LODGING_PDP_PG, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startPdpPerformanceTracker() {
        if (shouldSkipPerformanceTracking()) {
            return;
        }
        Pair<String, String> performanceTrackerEgtnlAttributePair = EvaluationDataExtensionsKt.toPerformanceTrackerEgtnlAttributePair(TnLEvaluator.DefaultImpls.getEvaluationData$default(this.tnLEvaluator, TnLMVTValue.LEGACY_FALLBACK_DEPRECATED_ON_SUVR, false, 2, null));
        this.rumTrackerProvider.trackEvent(new ViewInit(getScreenId().getId(), getScreenId().getId(), getKeyComponents(), C41076s.m123584f(TuplesKt.m122991a(InterfaceC72669x.a.f293465e, C41076s.m123584f(TuplesKt.m122991a(performanceTrackerEgtnlAttributePair.m122967a(), performanceTrackerEgtnlAttributePair.m122968b()))))));
    }

    private final void stopPdpPerformanceTracker() {
        this.rumTrackerProvider.trackEvent(new ViewUsable(getScreenId().getId(), null, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean strikeThroughPriceVisibility$lambda$3(Boolean bool, Boolean bool2, Boolean bool3) {
        return bool.booleanValue() && !bool2.booleanValue() && bool3.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateGuestRating(float hotelGuestRating, String cleanlinessMessage) {
        this.userRatingObservable.onNext(this.guestRatingFormatter.getFormattedRating(hotelGuestRating));
        this.userRatingRecommendationTextObservable.onNext(GuestRatingFormatter.getOutOfMaximumRecommendText$default(this.guestRatingFormatter, hotelGuestRating, 0, 2, null));
        this.isUserRatingAvailableObservable.onNext(Boolean.valueOf(hotelGuestRating > 0.0f));
        this.userRatingContentDescriptionObservable.onNext(getUserRatingContentDescription(hotelGuestRating, cleanlinessMessage));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateTotalReviewCount(int totalReviews) {
        this.numberOfReviewsObservable.onNext(this.stringSource.fetchQuantityString(C15181R.plurals.hotel_number_of_reviews, totalReviews, HotelUtils.formattedReviewCount(totalReviews)));
    }

    private final String valueAddsToString(StringSource stringSource, List<String> valueAddsList) {
        int size = valueAddsList.size();
        int i14 = 0;
        if (size == 1) {
            return valueAddsList.get(0);
        }
        if (size == 2) {
            String str = valueAddsList.get(0);
            return ((Object) str) + " " + stringSource.fetch(C15181R.string.and) + " " + ((Object) valueAddsList.get(1));
        }
        StringBuilder sb4 = new StringBuilder();
        while (i14 < size) {
            if (i14 > 0) {
                sb4.append(", ");
            }
            int i15 = i14 + 1;
            if (i15 == size) {
                sb4.append(stringSource.fetch(C15181R.string.and) + " ");
            }
            sb4.append(valueAddsList.get(i14));
            i14 = i15;
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void addViewsAfterTransition() {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.infosite.details.BaseHotelDetailViewModel.addViewsAfterTransition():void");
    }

    public final boolean bottomButtonShouldShowSelectDates() {
        HotelSearchParams hotelSearchParamsM246049e = this.paramsSubject.m246049e();
        return Intrinsics.m123810e(hotelSearchParamsM246049e != null ? Boolean.valueOf(hotelSearchParamsM246049e.isDatelessSearch()) : this.isDatelessObservable.m246049e(), Boolean.TRUE);
    }

    public final void changePriceSummaryTravelers(int adultCount, List<Integer> childrenList, boolean pets) {
        List listM123533t = C41063f.m123533t(new StepData(TravelerType.ADULT, adultCount, null, 4, null));
        if (childrenList != null) {
            listM123533t.add(new StepData(TravelerType.CHILD, childrenList.size(), CollectionsKt.m123358t1(childrenList)));
        }
        onNewTravelersSelected(new TravelerSelectionInfo(C41063f.m123533t(new Room(listM123533t)), false, pets, 2, null));
    }

    public final void fireRenderBeacon(String beaconUrl) {
        this.mesoEventCollectorDataSource.fireBeacon(beaconUrl);
    }

    @NotNull
    public final ABTestEvaluator getAbTestEvaluator() {
        return this.abTestEvaluator;
    }

    @NotNull
    public final C78332b<Triple<Boolean, RatePlan, List<String>>> getAbsExternalLaunchSubject() {
        return this.absExternalLaunchSubject;
    }

    @NotNull
    public final C78331a<Boolean> getAllRoomsSoldOut() {
        return this.allRoomsSoldOut;
    }

    @NotNull
    public abstract String getBrandName();

    public final LocalDate getCheckInDate() {
        HotelSearchParams hotelSearchParamsM246049e = this.paramsSubject.m246049e();
        if (hotelSearchParamsM246049e != null) {
            return hotelSearchParamsM246049e.getCheckIn();
        }
        return null;
    }

    public final DateRangeInput getCheckInDateRange() {
        LocalDate checkOutDate;
        LocalDate checkInDate = getCheckInDate();
        if (checkInDate == null || (checkOutDate = getCheckOutDate()) == null) {
            return null;
        }
        return new DateRangeInput(LocalDateGraphQLExtensionKt.toDateInput(checkOutDate), LocalDateGraphQLExtensionKt.toDateInput(checkInDate));
    }

    public final LocalDate getCheckOutDate() {
        HotelSearchParams hotelSearchParamsM246049e = this.paramsSubject.m246049e();
        if (hotelSearchParamsM246049e != null) {
            return hotelSearchParamsM246049e.getCheckOut();
        }
        return null;
    }

    @NotNull
    public final C78332b<String> getCleanlinessMessageObservable() {
        return this.cleanlinessMessageObservable;
    }

    @NotNull
    public final C78331a<String> getCommonAmenityTextObservable() {
        return this.commonAmenityTextObservable;
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @NotNull
    public final InterfaceC84103o0 getCoroutineScope() {
        return this.coroutineScope;
    }

    public CustomDateTitleProvider getCustomDateTitleProvider() {
        return null;
    }

    public final DeeplinkSourceInfo getDeeplinkSourceInfo() {
        return this.deeplinkSourceInfo;
    }

    @NotNull
    public abstract AbstractC80849q<EnumC54975x> getDetailsToolbarType();

    @NotNull
    public final C78331a<Pair<String, String>> getDiscountPercentageObservable() {
        return this.discountPercentageObservable;
    }

    @NotNull
    public final C78331a<Boolean> getDrawCircleMarkerSubject() {
        return this.drawCircleMarkerSubject;
    }

    public final boolean getDuetSurveyIsLogged() {
        return this.duetSurveyIsLogged;
    }

    @NotNull
    public final C78331a<String> getEarnMessageObservable() {
        return this.earnMessageObservable;
    }

    @NotNull
    public final C78331a<Boolean> getEarnMessageVisibilityObservable() {
        return this.earnMessageVisibilityObservable;
    }

    @NotNull
    public final EGWebViewLauncher getEgWebViewLauncher() {
        EGWebViewLauncher eGWebViewLauncher = this.egWebViewLauncher;
        if (eGWebViewLauncher != null) {
            return eGWebViewLauncher;
        }
        Intrinsics.m123828w("egWebViewLauncher");
        return null;
    }

    @NotNull
    public final ArrayList<HotelOffersResponse.HotelRoomResponse> getEtpOffersList() {
        return this.etpOffersList;
    }

    @NotNull
    public abstract String getFeeTypeText();

    @NotNull
    public final String getFirstHotelImage() {
        String firstProductImage = getProductCarouselUiConfigState().getValue().getFirstProductImage();
        return firstProductImage == null ? "" : firstProductImage;
    }

    @NotNull
    public abstract AbstractC80849q<Unit> getFullScreenGalleryObservable();

    @NotNull
    public final C78332b<ArrayList<HotelMedia>> getGalleryObservable() {
        return this.galleryObservable;
    }

    @NotNull
    public final C78331a<List<String>> getGroundTransfersOfferTokenSubject() {
        return this.groundTransfersOfferTokenSubject;
    }

    @NotNull
    public final GrowthMobileProvider getGrowthMobileProvider() {
        return this.growthMobileProvider;
    }

    @NotNull
    public final NewGrowthViewModel getGrowthViewModel() {
        return this.growthViewModel;
    }

    @NotNull
    public final C78331a<Boolean> getHasRegularLoyaltyPointsAppliedObservable() {
        return this.hasRegularLoyaltyPointsAppliedObservable;
    }

    @NotNull
    public final HotelDetailTopAmenitiesViewModel getHotelDetailTopAmenitiesViewModel() {
        return this.hotelDetailTopAmenitiesViewModel;
    }

    @NotNull
    public final AbstractC80849q<String> getHotelErrorMessage() {
        return this.hotelErrorMessage;
    }

    public final HotelFeeType getHotelFeeType() {
        return this.hotelFeeType;
    }

    public final String getHotelId() {
        return this.hotelId;
    }

    @NotNull
    public final HotelInfoToolbarViewModel getHotelInfoToolbarViewModel() {
        return this.hotelInfoToolbarViewModel;
    }

    @NotNull
    public final C78331a<double[]> getHotelLatLngObservable() {
        return this.hotelLatLngObservable;
    }

    @NotNull
    public final HotelLauncher getHotelLauncher() {
        return this.hotelLauncher;
    }

    @NotNull
    public final AbstractC80849q<Boolean> getHotelMessagingContainerVisibility() {
        return this.hotelMessagingContainerVisibility;
    }

    @NotNull
    public final C78331a<String> getHotelNameObservable() {
        return this.hotelNameObservable;
    }

    @NotNull
    public final HotelOffersResponse getHotelOffersResponse() {
        HotelOffersResponse hotelOffersResponse = this.hotelOffersResponse;
        if (hotelOffersResponse != null) {
            return hotelOffersResponse;
        }
        Intrinsics.m123828w("hotelOffersResponse");
        return null;
    }

    @NotNull
    public final C78331a<HotelOffersResponse> getHotelOffersSubject() {
        return this.hotelOffersSubject;
    }

    @NotNull
    public final HotelPDPBannerHelper getHotelPDPBannerHelper() {
        return this.hotelPDPBannerHelper;
    }

    @NotNull
    public final C78331a<Pair<String, List<HotelOffersResponse.HotelRoomResponse>>> getHotelPayLaterInfoObservable() {
        return this.hotelPayLaterInfoObservable;
    }

    @NotNull
    public final C78332b<String> getHotelPriceContentDesc() {
        return this.hotelPriceContentDesc;
    }

    @NotNull
    public String getHotelPriceContentDescription(boolean showStrikeThrough) {
        if (!showStrikeThrough) {
            String strM246049e = this.priceToShowCustomerObservable.m246049e();
            if (strM246049e == null) {
                strM246049e = "";
            }
            return strM246049e + this.stringSource.fetch(C15181R.string.per_night);
        }
        StringSource stringSource = this.stringSource;
        int i14 = C15181R.string.hotel_price_strike_through_discount_percent_cont_desc_TEMPLATE;
        CharSequence charSequenceM246049e = this.strikeThroughPriceObservable.m246049e();
        Intrinsics.m123812g(charSequenceM246049e);
        Pair pairM122991a = TuplesKt.m122991a("strikethroughprice", charSequenceM246049e);
        String strM246049e2 = this.priceToShowCustomerObservable.m246049e();
        Intrinsics.m123812g(strM246049e2);
        Pair pairM122991a2 = TuplesKt.m122991a(AppsFlyerConstants.PRICE, strM246049e2);
        Pair<String, String> pairM246049e = this.discountPercentageObservable.m246049e();
        Intrinsics.m123812g(pairM246049e);
        return stringSource.fetchWithPhrase(i14, C41077t.m123594n(pairM122991a, pairM122991a2, TuplesKt.m122991a("percentage", pairM246049e.m122970e())));
    }

    @NotNull
    public final C78331a<String> getHotelRatingContentDescriptionObservable() {
        return this.hotelRatingContentDescriptionObservable;
    }

    @NotNull
    public final C78331a<Float> getHotelRatingObservable() {
        return this.hotelRatingObservable;
    }

    @NotNull
    public final C78331a<Boolean> getHotelRatingObservableVisibility() {
        return this.hotelRatingObservableVisibility;
    }

    @NotNull
    public final C78331a<Pair<String, String>> getHotelRenovationObservable() {
        return this.hotelRenovationObservable;
    }

    @NotNull
    public final C78332b<Boolean> getHotelResortFeeIconVisibilityStream() {
        return this.hotelResortFeeIconVisibilityStream;
    }

    @NotNull
    public final C78331a<String> getHotelResortFeeIncludedTextObservable() {
        return this.hotelResortFeeIncludedTextObservable;
    }

    @NotNull
    public final C78331a<String> getHotelResortFeeObservable() {
        return this.hotelResortFeeObservable;
    }

    @NotNull
    public final C78331a<ArrayList<HotelRoomDetailViewModel>> getHotelRoomDetailViewModelsObservable() {
        return this.hotelRoomDetailViewModelsObservable;
    }

    @NotNull
    public final C78332b<Hotel> getHotelSelectedObservable() {
        return this.hotelSelectedObservable;
    }

    @NotNull
    public HotelTracking getHotelTracking() {
        return this.hotelTracking;
    }

    @NotNull
    public final InterfaceC5597e0<PriceSummaryBottomSheetState> getInternalShowPriceBlockBottomSheet$hotels_release() {
        return this.internalShowPriceBlockBottomSheet;
    }

    @NotNull
    public abstract LineOfBusiness getLOB();

    public abstract void getLOBTotalPriceStream(@NotNull HotelRate rate);

    @NotNull
    public final C78331a<String> getLandmarksSearchTextObservable() {
        return this.landmarksSearchTextObservable;
    }

    @NotNull
    public final C78332b<Optional<HotelSearchMessageResult>> getLegalMessageObservable() {
        return this.legalMessageObservable;
    }

    @NotNull
    public final PageUsableData getLoadTimeData() {
        return this.loadTimeData;
    }

    public abstract void getLobPriceObservable(@NotNull HotelRate rate);

    @NotNull
    public final Locale getLocale() {
        return this.locale;
    }

    @NotNull
    public final InterfaceC77553f getLodgingPriceAlertsActionHandler() {
        return this.lodgingPriceAlertsActionHandler;
    }

    @NotNull
    public final InterfaceC79132l getLodgingPriceAlertsViewModel() {
        return this.lodgingPriceAlertsViewModel;
    }

    @NotNull
    public final LodgingPriceAlertsDataPersistence getLodgingPricesAlertsDataPersistence() {
        return this.lodgingPricesAlertsDataPersistence;
    }

    @NotNull
    public abstract InterfaceC5625s0<LodgingStatusBarUiState> getLodgingStatusBarUiState();

    @NotNull
    public final C78331a<Boolean> getMapVisibilitySubject() {
        return this.mapVisibilitySubject;
    }

    @NotNull
    public final MesoEventCollectorDataSource getMesoEventCollectorDataSource() {
        return this.mesoEventCollectorDataSource;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final UDSDatePicker<? extends Object> getNewCalendar() {
        DateTime dateTimeAtStartOfDay;
        DateTime dateTimeAtStartOfDay2;
        final boolean zM123810e = Intrinsics.m123810e(this.isDatelessObservable.m246049e(), Boolean.TRUE);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        if (!zM123810e) {
            LocalDate checkInDate = getCheckInDate();
            T tValueOf = 0;
            tValueOf = 0;
            objectRef.f160328d = (checkInDate == null || (dateTimeAtStartOfDay2 = checkInDate.toDateTimeAtStartOfDay(DateTimeZone.UTC)) == null) ? 0 : Long.valueOf(dateTimeAtStartOfDay2.getMillis());
            LocalDate checkOutDate = getCheckOutDate();
            if (checkOutDate != null && (dateTimeAtStartOfDay = checkOutDate.toDateTimeAtStartOfDay(DateTimeZone.UTC)) != null) {
                tValueOf = Long.valueOf(dateTimeAtStartOfDay.getMillis());
            }
            objectRef2.f160328d = tValueOf;
        }
        return this.udsDatePickerFactory.create((Long) objectRef.f160328d, (Long) objectRef2.f160328d, null, this.calendarRules, getCustomDateTitleProvider(), this.calendarTracking, C10001R.string.date_picker_start_date, C10001R.string.date_picker_end_date, new Function1() { // from class: com.expedia.hotels.infosite.details.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseHotelDetailViewModel.getNewCalendar$lambda$34(objectRef, objectRef2, this, zM123810e, obj);
            }
        });
    }

    @NotNull
    public final C78331a<Pair<LocalDate, LocalDate>> getNewDatesSelected() {
        return this.newDatesSelected;
    }

    @NotNull
    public final C78331a<String> getNumberOfReviewsObservable() {
        return this.numberOfReviewsObservable;
    }

    public final boolean getOffersReady() {
        return this.offersReady;
    }

    @NotNull
    public final C78331a<Boolean> getOnlyShowTotalPrice() {
        return this.onlyShowTotalPrice;
    }

    @NotNull
    public final PackagesPDPKeyComponents getPackagesPDPKeyComponents() {
        return this.packagesPDPKeyComponents;
    }

    @NotNull
    public final C78331a<HotelSearchParams> getParamsSubject() {
        return this.paramsSubject;
    }

    @NotNull
    public final AbstractC80849q<Boolean> getPayByPhoneContainerVisibility() {
        return this.payByPhoneContainerVisibility;
    }

    @NotNull
    public final PdpKeyComponents getPdpKeyComponents() {
        return this.pdpKeyComponents;
    }

    @NotNull
    public abstract MapSettings getPdpMapSettings();

    @NotNull
    public final AbstractC80849q<Boolean> getPerNightVariantVisibility() {
        return this.perNightVariantVisibility;
    }

    @NotNull
    public final AbstractC80849q<Boolean> getPerNightVisibility() {
        return this.perNightVisibility;
    }

    @NotNull
    public final InterfaceC87968d getPermissionRequesterHandler() {
        return this.permissionRequesterHandler;
    }

    @NotNull
    public final PointOfSaleSource getPointOfSaleSource() {
        return this.pointOfSaleSource;
    }

    public abstract int getPriceBannerTextViewScaleSize();

    public final PriceDetailData getPriceDetailsDataForWebView() {
        return this.priceDetailsDataForWebView;
    }

    @NotNull
    public abstract String getPriceInfoMsg();

    @NotNull
    public final C78331a<List<HotelRate.LodgingMessage>> getPriceMessagesObservable() {
        return this.priceMessagesObservable;
    }

    @NotNull
    public final C78332b<PriceSummaryData> getPriceSummaryDataObservable() {
        return this.priceSummaryDataObservable;
    }

    @NotNull
    public final C78331a<String> getPriceToShowCustomerObservable() {
        return this.priceToShowCustomerObservable;
    }

    @NotNull
    public abstract InterfaceC5625s0<ProductCarouselConfigState> getProductCarouselUiConfigState();

    /* JADX WARN: Removed duplicated region for block: B:25:0x008b  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final md0.ProductIdentifierInput getProductIdentifierInput(@org.jetbrains.annotations.NotNull com.expedia.hotels.infosite.details.BaseHotelDetailViewModel.PropertySharedUiPublish r13) {
        /*
            r12 = this;
            java.lang.String r0 = "sharedUiPublish"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            ma.w0 r0 = r13.getSearchCriteria()
            if (r0 == 0) goto L8b
            java.lang.Object r0 = r0.m146515a()
            md0.w23 r0 = (md0.PropertySearchCriteriaInput) r0
            if (r0 == 0) goto L8b
            ma.w0 r1 = r0.m161537d()
            java.lang.Object r1 = r1.m146515a()
            java.lang.String r12 = r12.getHeroImageId()
            r2 = 0
            if (r12 == 0) goto L6a
            ma.w0 r3 = r0.m161537d()
            java.lang.Object r3 = r3.m146515a()
            md0.ge3 r3 = (md0.ShoppingSearchCriteriaInput) r3
            if (r3 == 0) goto L50
            ma.w0 r3 = r3.m150482g()
            if (r3 == 0) goto L50
            java.lang.Object r3 = r3.m146515a()
            java.util.List r3 = (java.util.List) r3
            if (r3 == 0) goto L50
            java.util.Collection r3 = (java.util.Collection) r3
            java.util.List r3 = kotlin.collections.CollectionsKt.m123358t1(r3)
            if (r3 == 0) goto L50
            md0.t93 r4 = new md0.t93
            java.lang.String r5 = "heroImageId"
            r4.<init>(r5, r12)
            r3.add(r4)
            goto L51
        L50:
            r3 = r2
        L51:
            r4 = r1
            md0.ge3 r4 = (md0.ShoppingSearchCriteriaInput) r4
            if (r4 == 0) goto L69
            ma.w0$b r12 = ma.AbstractC46506w0.INSTANCE
            ma.w0 r9 = r12.m146519c(r3)
            r10 = 15
            r11 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            md0.ge3 r12 = md0.ShoppingSearchCriteriaInput.m150476b(r4, r5, r6, r7, r8, r9, r10, r11)
            r1 = r12
            goto L6a
        L69:
            r1 = r2
        L6a:
            ma.w0$b r12 = ma.AbstractC46506w0.INSTANCE
            md0.mo3 r3 = new md0.mo3
            ma.w0 r1 = r12.m146519c(r1)
            r4 = 1
            md0.w23 r0 = md0.PropertySearchCriteriaInput.m161534b(r0, r2, r1, r4, r2)
            ma.w0$c r7 = r12.m146518b(r0)
            r8 = 7
            r9 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9)
            ma.w0$c r12 = r12.m146518b(r3)
            if (r12 == 0) goto L8b
        L89:
            r5 = r12
            goto L8e
        L8b:
            ma.w0$a r12 = ma.AbstractC46506w0.a.f186573b
            goto L89
        L8e:
            com.expedia.bookings.data.packages.MultiItemSessionInfo r12 = r13.getMultiItemSession$hotels_release()
            if (r12 == 0) goto La2
            ma.w0$b r0 = ma.AbstractC46506w0.INSTANCE
            md0.db3 r12 = com.expedia.bookings.extensions.HotelGraphQLOfferExtensionsKt.toShoppingContextInput(r12)
            ma.w0$c r12 = r0.m146518b(r12)
            if (r12 == 0) goto La2
        La0:
            r4 = r12
            goto La5
        La2:
            ma.w0$a r12 = ma.AbstractC46506w0.a.f186573b
            goto La0
        La5:
            java.lang.String r1 = r13.getPropertyId()
            ma.w0$b r12 = ma.AbstractC46506w0.INSTANCE
            md0.ox2 r13 = md0.ox2.f197338m
            ma.w0$c r2 = r12.m146518b(r13)
            md0.xh1 r6 = md0.xh1.f206133o
            md0.jx2 r0 = new md0.jx2
            r7 = 4
            r8 = 0
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.infosite.details.BaseHotelDetailViewModel.getProductIdentifierInput(com.expedia.hotels.infosite.details.BaseHotelDetailViewModel$PropertySharedUiPublish):md0.jx2");
    }

    public abstract UDSBannerWidgetViewModel getProhibitionMessagingViewModel();

    @NotNull
    public final C78331a<String> getPromoMessageObservable() {
        return this.promoMessageObservable;
    }

    public final int getPropertyOfferCallbackIteration() {
        return this.propertyOfferCallbackIteration;
    }

    public Throwable getPropertyOfferError() {
        return this.propertyOfferError;
    }

    @NotNull
    public final C78332b<AbstractC85395g0> getPropertyOfferExternalLaunchSubject() {
        return this.propertyOfferExternalLaunchSubject;
    }

    public final int getPropertySummaryCallbackIteration() {
        return this.propertySummaryCallbackIteration;
    }

    public Throwable getPropertySummaryError() {
        return this.propertySummaryError;
    }

    @NotNull
    public final AbstractC80849q<Integer> getRatingContainerBackground() {
        return this.ratingContainerBackground;
    }

    @NotNull
    public final ShoppingSearchCriteriaInput getRecentReviewsSecondarySearchCriteria() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new SelectedValueInput(Constants.HOTEL_RECENT_REVIEWS_SORT_KEY, Constants.HOTEL_RECENT_REVIEWS_SORT_VALUE));
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new ShoppingSearchCriteriaInput(companion.m146518b(C41062e.m123518e(new BooleanValueInput(Constants.HOTEL_RECENT_REVIEWS_BOOLEAN_KEY, true))), null, null, null, companion.m146519c(CollectionsKt.m123352q1(linkedHashSet)), 14, null);
    }

    @NotNull
    public final C78331a<Boolean> getRefreshBottomButtonState() {
        return this.refreshBottomButtonState;
    }

    public final String getRegionId() {
        return this.regionId;
    }

    @NotNull
    public final RemoteLogger getRemoteLogger() {
        return this.remoteLogger;
    }

    @NotNull
    public final InterfaceC80856x<Unit> getResortFeeContainerClickObserver() {
        return this.resortFeeContainerClickObserver;
    }

    @NotNull
    public abstract String getResortFeeText();

    @NotNull
    public final IFetchResources getResourceSource() {
        return this.resourceSource;
    }

    @NotNull
    public final C78332b<Unit> getReturnToSearchSubject() {
        return this.returnToSearchSubject;
    }

    @NotNull
    public final C78331a<ReviewSummary> getReviewSummarySubject() {
        return this.reviewSummarySubject;
    }

    @NotNull
    public final C78331a<HotelOffersResponse> getReviewsDataObservable() {
        return this.reviewsDataObservable;
    }

    @NotNull
    public final C78332b<String> getRoomAndGuestStringSubject() {
        return this.roomAndGuestStringSubject;
    }

    @NotNull
    public final HotelRoomDetailViewModel getRoomDetailViewModel(@NotNull HotelOffersResponse.HotelRoomResponse hotelRoomResponse, int rowIndex, int roomCount, final boolean fromRoomDetails) {
        Intrinsics.checkNotNullParameter(hotelRoomResponse, "hotelRoomResponse");
        String str = getHotelOffersResponse().hotelId;
        Intrinsics.m123812g(str);
        final HotelRoomDetailViewModel hotelRoomDetailViewModel = new HotelRoomDetailViewModel(hotelRoomResponse, str, rowIndex, roomCount, this.userStateManager, this.stringSource, new HotelValueAddMappingImpl(new AssetProvider(this.assetManager), this.namedDrawableFinder), this.loyaltyUtil, this.resourceSource, getHotelTracking(), this.systemEventLogger, this.namedDrawableFinder, this.pointOfSaleSource, null, this.infoSiteWidgetManager, Segment.SIZE, null);
        InterfaceC83962c interfaceC83962cSubscribe = hotelRoomDetailViewModel.getHotelRoomPriceDetailClickSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.BaseHotelDetailViewModel.getRoomDetailViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                if (hotelRoomDetailViewModel.getHotelRoomResponse().rateInfo.chargeableRateInfo.hotelPriceBreakDown == null && hotelRoomDetailViewModel.getHotelRoomResponse().priceDetails == null) {
                    return;
                }
                this.getHotelTracking().trackHotelPriceDetailClick();
                this.getShowRoomPriceDetailsSubject().onNext(new PriceDetailData(hotelRoomDetailViewModel.getHotelRoomResponse(), hotelRoomDetailViewModel.getRowIndex(), hotelRoomDetailViewModel.getHotelId()));
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe2 = hotelRoomDetailViewModel.getHotelRoomRowClickedSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.BaseHotelDetailViewModel.getRoomDetailViewModel.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                BaseHotelDetailViewModel.this.getRoomSelectedSubject().onNext(new Pair<>(hotelRoomDetailViewModel.getHotelRoomResponse(), Boolean.valueOf(fromRoomDetails)));
                BaseHotelDetailViewModel.this.setSelectedRoomIndex(hotelRoomDetailViewModel.getRowIndex());
                BaseHotelDetailViewModel.this.onHotelRoomBookClick();
                HotelRate hotelRate = hotelRoomDetailViewModel.getHotelRoomResponse().rateInfo.chargeableRateInfo;
                if (hotelRate == null || !hotelRate.airAttached) {
                    return;
                }
                BaseHotelDetailViewModel.this.getHotelTracking().trackLinkHotelAirAttachEligible(hotelRoomDetailViewModel.getHotelRoomResponse(), hotelRoomDetailViewModel.getHotelId());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.compositeDisposable);
        hotelRoomDetailViewModel.getHotelStpInfoClickedSubject().subscribe(this.roomStpInfoClickedSubject);
        return hotelRoomDetailViewModel;
    }

    @NotNull
    public final C78332b<List<HotelOffersResponse.HotelRoomResponse>> getRoomInformationStream() {
        return this.roomInformationStream;
    }

    @NotNull
    public final C78331a<Pair<HotelOffersResponse.HotelRoomResponse, Boolean>> getRoomPriceOptionSelectedSubject() {
        return this.roomPriceOptionSelectedSubject;
    }

    @NotNull
    public final C78331a<String> getRoomPriceToShowCustomer() {
        return this.roomPriceToShowCustomer;
    }

    @NotNull
    public final C78331a<List<HotelOffersResponse.HotelRoomResponse>> getRoomResponseListObservable() {
        return this.roomResponseListObservable;
    }

    @NotNull
    public final C78331a<Pair<HotelOffersResponse.HotelRoomResponse, Boolean>> getRoomSelectedSubject() {
        return this.roomSelectedSubject;
    }

    @NotNull
    public final C78332b<String> getRoomStpInfoClickedSubject() {
        return this.roomStpInfoClickedSubject;
    }

    @NotNull
    /* renamed from: getRumTrackerProvider$hotels_release, reason: from getter */
    public final InterfaceC72640c0 getRumTrackerProvider() {
        return this.rumTrackerProvider;
    }

    public final C74237f0.Payload getSaveSheetData() {
        return this.saveSheetData;
    }

    @NotNull
    public final ScreenId getScreenId() {
        return isPackageHotel() ? ScreenId.PACKAGES_PDP : ScreenId.HOTEL_PDP;
    }

    @NotNull
    public final ScreenshotDetector getScreenshotDetector() {
        return this.screenshotDetector;
    }

    @NotNull
    public final C78332b<Unit> getScrollToRoom() {
        return this.scrollToRoom;
    }

    @NotNull
    public final C78332b<Unit> getScrollToRoomHeading() {
        return this.scrollToRoomHeading;
    }

    @NotNull
    public final C78331a<String> getSearchInfoObservable() {
        return this.searchInfoObservable;
    }

    @NotNull
    public final C78332b<Unit> getSearchLocationsClickedSubject() {
        return this.searchLocationsClickedSubject;
    }

    public final SearchOfferData getSearchOfferData() {
        return this.searchOfferData;
    }

    @NotNull
    public abstract InterfaceC5597e0<Hotel> getSelectedHotelState();

    public final int getSelectedRoomIndex() {
        return this.selectedRoomIndex;
    }

    @NotNull
    public final ShareBannerProvider getShareBannerProvider() {
        return this.shareBannerProvider;
    }

    @NotNull
    public final ShareScreenshot getShareScreenshot() {
        return this.shareScreenshot;
    }

    @NotNull
    public final C78331a<String> getShareSheetCloseSubject() {
        return this.shareSheetCloseSubject;
    }

    @NotNull
    public final C78332b<PropertyMapQuery.Map> getSharedUiMapClickedSubject() {
        return this.sharedUiMapClickedSubject;
    }

    @NotNull
    public final InterfaceC77835d getSharedUiSignalProvider() {
        return (InterfaceC77835d) this.sharedUiSignalProvider.getValue();
    }

    @NotNull
    public final C78332b<Boolean> getShopWithPointsObservable() {
        return this.shopWithPointsObservable;
    }

    public final boolean getShouldShowCircleForRatings() {
        return this.shouldShowCircleForRatings;
    }

    public abstract boolean getShouldShowLegacySearchInfo();

    public final boolean getShouldShowPropertyPrice() {
        return this.shouldShowPropertyPrice;
    }

    public final boolean getShouldShowShareIcon() {
        return this.shouldShowShareIcon;
    }

    public final AbstractC80849q<Pair<String, Boolean>> getShouldShowShareSheetActionObserver() {
        return this.shouldShowShareSheetActionObserver;
    }

    public abstract boolean getShouldShowVipAccessInfo();

    public final boolean getShouldUseSocialShareButton() {
        return this.shouldUseSocialShareButton;
    }

    @NotNull
    public final C78331a<Boolean> getShowBookByPhoneObservable() {
        return this.showBookByPhoneObservable;
    }

    @NotNull
    public final C78332b<Boolean> getShowCommonAmenityText() {
        return this.showCommonAmenityText;
    }

    @NotNull
    public final C78332b<Pair<HotelOffersResponse.HotelRoomResponse, Boolean>> getShowETPBottomSheetSubject() {
        return this.showETPBottomSheetSubject;
    }

    @NotNull
    public final C78331a<String> getShowInfositeApiErrorSubject() {
        return this.showInfositeApiErrorSubject;
    }

    @NotNull
    public final AbstractC80849q<Boolean> getShowPriceAndSoldOutContainer() {
        return this.showPriceAndSoldOutContainer;
    }

    @NotNull
    public final InterfaceC5625s0<PriceSummaryBottomSheetState> getShowPriceBlockBottomSheet() {
        return this.internalShowPriceBlockBottomSheet;
    }

    @NotNull
    public final C78332b<PriceDetailData> getShowRoomPriceDetailsSubject() {
        return this.showRoomPriceDetailsSubject;
    }

    @NotNull
    public final C78332b<Boolean> getShowSelectRoomHeading() {
        return this.showSelectRoomHeading;
    }

    @NotNull
    public final C78332b<Boolean> getShowSelectRoomLayout() {
        return this.showSelectRoomLayout;
    }

    @NotNull
    public final C78332b<Pair<HotelSearchParams, PropertySharedUiPublish>> getShowSharedUIOfferComponent() {
        return this.showSharedUIOfferComponent;
    }

    @NotNull
    public final C78332b<Pair<HotelSearchParams, PropertySharedUiPublish>> getShowSharedUIOfferComponentOnOneKeyToggleStateChange() {
        return this.showSharedUIOfferComponentOnOneKeyToggleStateChange;
    }

    @NotNull
    public final C78332b<Pair<HotelSearchParams, PropertySharedUiPublish>> getShowSharedUiInfoComponent() {
        return this.showSharedUiInfoComponent;
    }

    @NotNull
    public final C78332b<Pair<String, AbstractC46506w0<PropertySearchCriteriaInput>>> getShowSimilarProperties() {
        return this.showSimilarProperties;
    }

    @NotNull
    public final C78332b<String> getShowSnackbarAboveBottomBar() {
        return this.showSnackbarAboveBottomBar;
    }

    public final boolean getShowSponsoredContentPartnerGalleryAdForVrbo() {
        return ((Boolean) this.showSponsoredContentPartnerGalleryAdForVrbo.getValue()).booleanValue();
    }

    @NotNull
    public final C78332b<Pair<HotelSearchParams, PropertySharedUiPublish>> getShowVrbexSharedUIOfferComponentOnOneKeyToggleStateChange() {
        return this.showVrbexSharedUIOfferComponentOnOneKeyToggleStateChange;
    }

    @NotNull
    public final C78332b<Unit> getSignInSubject() {
        return this.signInSubject;
    }

    @NotNull
    public final C78332b<Unit> getSignUpSubject() {
        return this.signUpSubject;
    }

    @NotNull
    public final C78331a<SingleUnitOffer> getSingleUnitOfferSubject() {
        return this.singleUnitOfferSubject;
    }

    @NotNull
    public final C78332b<SpaceDetails> getSpaceDetailsSectionSubject() {
        return this.spaceDetailsSectionSubject;
    }

    @NotNull
    public final C78332b<StepIndicatorData> getStepIndicatorDataObservable() {
        return this.stepIndicatorDataObservable;
    }

    @NotNull
    public abstract String getStrikeThroughPrice(HotelRate rate);

    @NotNull
    public final C78332b<Boolean> getStrikeThroughPriceGreaterThanPriceToShowUsersObservable() {
        return this.strikeThroughPriceGreaterThanPriceToShowUsersObservable;
    }

    @NotNull
    public final C78331a<CharSequence> getStrikeThroughPriceObservable() {
        return this.strikeThroughPriceObservable;
    }

    @NotNull
    public final AbstractC80849q<Boolean> getStrikeThroughPriceVisibility() {
        return this.strikeThroughPriceVisibility;
    }

    @NotNull
    public final StringSource getStringSource() {
        return this.stringSource;
    }

    @NotNull
    public final String getTelesalesNumber() {
        String telesalesNumber = getHotelOffersResponse().telesalesNumber;
        Intrinsics.checkNotNullExpressionValue(telesalesNumber, "telesalesNumber");
        return telesalesNumber;
    }

    @NotNull
    public final C78331a<String> getTemplateNameObservable() {
        return this.templateNameObservable;
    }

    @NotNull
    public final TnLEvaluator getTnLEvaluator() {
        return this.tnLEvaluator;
    }

    @NotNull
    public final C78332b<String> getTotalPriceMessageStream() {
        return this.totalPriceMessageStream;
    }

    @NotNull
    public final C78331a<String> getTotalPriceObservable() {
        return this.totalPriceObservable;
    }

    public final TravelerSelectionInfo getTravelerSelectionInfo() {
        HotelSearchParams hotelSearchParamsM246049e = this.paramsSubject.m246049e();
        if (hotelSearchParamsM246049e != null) {
            return HotelTravelerParamsUtilsKt.toTravelerSelectorInfo(hotelSearchParamsM246049e);
        }
        return null;
    }

    @NotNull
    public final TravelerSelectorFragment getTravelersSelector() {
        return new TravelerSelectorFactoryImpl().create(this.hotelConfig.getHotelTravelerSelectorConfig(), getTravelerSelectionInfo(), new HotelTravelerSelectorTracker(), this.productFlavourFeatureConfig, new Function1() { // from class: com.expedia.hotels.infosite.details.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseHotelDetailViewModel.getTravelersSelector$lambda$35(this.f52606d, (TravelerSelectionInfo) obj);
            }
        });
    }

    @NotNull
    public final C78332b<TripsViewData> getTripSaveItemSnackbarObservable() {
        return this.tripSaveItemSnackbarObservable;
    }

    @NotNull
    public final C78332b<TripsViewData> getTripsViewDataObservable() {
        return this.tripsViewDataObservable;
    }

    @NotNull
    public final UserLoginStateChangeListener getUserLoginStateChangeListener() {
        return this.userLoginStateChangeListener;
    }

    @NotNull
    public final UserLoginClosedListener getUserLoginStateCloseListener() {
        return this.userLoginStateCloseListener;
    }

    @NotNull
    public final C78331a<String> getUserRatingContentDescriptionObservable() {
        return this.userRatingContentDescriptionObservable;
    }

    @NotNull
    public final C78331a<String> getUserRatingObservable() {
        return this.userRatingObservable;
    }

    @NotNull
    public final C78331a<String> getUserRatingRecommendationTextObservable() {
        return this.userRatingRecommendationTextObservable;
    }

    @NotNull
    public final IBaseUserStateManager getUserStateManager() {
        return this.userStateManager;
    }

    @NotNull
    public final C78332b<Unit> getVacationRentalChangeSearchHeadingUpdateSubject() {
        return this.vacationRentalChangeSearchHeadingUpdateSubject;
    }

    @NotNull
    public final C78331a<Optional<VIPAccessInfo>> getVipAccessInfoSubject() {
        return this.vipAccessInfoSubject;
    }

    @NotNull
    public final C78332b<Unit> getVipMessagingCardClickSubject() {
        return this.vipMessagingCardClickSubject;
    }

    public abstract void goToSignIn();

    public abstract void goToSignUp();

    @NotNull
    public final LinkedHashMap<String, ArrayList<HotelOffersResponse.HotelRoomResponse>> groupAndSortRoomList(@NotNull List<? extends HotelOffersResponse.HotelRoomResponse> roomList) {
        Intrinsics.checkNotNullParameter(roomList, "roomList");
        LinkedHashMap<String, ArrayList<HotelOffersResponse.HotelRoomResponse>> linkedHashMap = new LinkedHashMap<>();
        for (HotelOffersResponse.HotelRoomResponse hotelRoomResponse : CollectionsKt.m123330f1(roomList, C20691b.m60629b(new Function1() { // from class: com.expedia.hotels.infosite.details.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseHotelDetailViewModel.groupAndSortRoomList$lambda$17((HotelOffersResponse.HotelRoomResponse) obj);
            }
        }, new Function1() { // from class: com.expedia.hotels.infosite.details.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseHotelDetailViewModel.groupAndSortRoomList$lambda$18((HotelOffersResponse.HotelRoomResponse) obj);
            }
        }, new Function1() { // from class: com.expedia.hotels.infosite.details.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseHotelDetailViewModel.groupAndSortRoomList$lambda$19((HotelOffersResponse.HotelRoomResponse) obj);
            }
        }))) {
            String strRoomGroupingKey = hotelRoomResponse.roomGroupingKey();
            if (strRoomGroupingKey != null) {
                if (linkedHashMap.get(strRoomGroupingKey) == null) {
                    linkedHashMap.put(strRoomGroupingKey, new ArrayList<>());
                }
                ArrayList<HotelOffersResponse.HotelRoomResponse> arrayList = linkedHashMap.get(strRoomGroupingKey);
                if (arrayList != null) {
                    arrayList.add(hotelRoomResponse);
                }
            }
        }
        return linkedHashMap;
    }

    public final void handlePriceSummaryAction(@NotNull AbstractC87321w action) {
        DateInput end;
        DateInput start;
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof AbstractC87321w.TravelersSelected) {
            AbstractC87321w.TravelersSelected travelersSelected = (AbstractC87321w.TravelersSelected) action;
            changePriceSummaryTravelers(travelersSelected.getAdults(), travelersSelected.m274300b(), travelersSelected.getPets());
            return;
        }
        if (action instanceof AbstractC87321w.DatesChanged) {
            AbstractC87321w.DatesChanged datesChanged = (AbstractC87321w.DatesChanged) action;
            DateRangeInput input = datesChanged.getInput();
            LocalDate localDate = (input == null || (start = input.getStart()) == null) ? null : new LocalDate(start.getYear(), start.getMonth(), start.getDay());
            DateRangeInput input2 = datesChanged.getInput();
            if (input2 != null && (end = input2.getEnd()) != null) {
                endDate = new LocalDate(end.getYear(), end.getMonth(), end.getDay());
            }
            onNewCalendarDateChanged$default(this, localDate, endDate, false, 4, null);
            return;
        }
        if (action instanceof AbstractC87321w.ReserveButtonPressed) {
            handleReserveButtonClickFromSharedUI$default(this, false, ((AbstractC87321w.ReserveButtonPressed) action).getRatePlan(), null, 4, null);
            return;
        }
        if (action instanceof AbstractC87321w.LoyaltyPointsSwitchChanged) {
            onOneLoyaltyPointsToggle();
            return;
        }
        if (action instanceof AbstractC87321w.UpsellBannerNewEndDate) {
            C78332b<String> c78332b = this.showSnackbarAboveBottomBar;
            AbstractC87321w.UpsellBannerNewEndDate upsellBannerNewEndDate = (AbstractC87321w.UpsellBannerNewEndDate) action;
            String toastMessage = upsellBannerNewEndDate.getToastMessage();
            if (toastMessage == null) {
                toastMessage = "";
            }
            c78332b.onNext(toastMessage);
            HotelSearchParams hotelSearchParamsM246049e = this.paramsSubject.m246049e();
            LocalDate startDate = hotelSearchParamsM246049e != null ? hotelSearchParamsM246049e.getStartDate() : null;
            HotelSearchParams hotelSearchParamsM246049e2 = this.paramsSubject.m246049e();
            endDate = hotelSearchParamsM246049e2 != null ? hotelSearchParamsM246049e2.getEndDate() : null;
            if (startDate == null || endDate == null) {
                return;
            }
            onNewCalendarDateChanged$default(this, startDate, endDate.plusDays(upsellBannerNewEndDate.getDaysToAdd()), false, 4, null);
        }
    }

    public abstract void handlePropertyLink(@NotNull String url, @NotNull Context context);

    public final void handleReserveButtonClickFromCategorizedListings(RatePlan roomRateDetail) {
        HotelOffersResponse.HotelRoomResponse hotelRoomResponse;
        if (roomRateDetail != null) {
            HotelOffersResponse.HotelRoomResponse hotelRoomResponse2 = new HotelOffersResponse.HotelRoomResponse();
            HotelOffersResponse.HotelRoomResponse hotelRoomResponse3 = new HotelOffersResponse.HotelRoomResponse();
            HotelSearchParams hotelSearchParamsM246049e = this.paramsSubject.m246049e();
            hotelRoomResponse = HotelGraphQLOfferExtensionsKt.toHotelRoomResponse(roomRateDetail, hotelRoomResponse2, hotelRoomResponse3, hotelSearchParamsM246049e != null ? hotelSearchParamsM246049e.getShopWithPoints() : false);
        } else {
            hotelRoomResponse = null;
        }
        if (hotelRoomResponse != null) {
            onRoomSelection(new Pair<>(hotelRoomResponse, Boolean.FALSE));
        }
    }

    public final void handleReserveButtonClickFromSharedUI(boolean etpSelected, @NotNull RatePlan roomRateDetail, List<String> groundTransfersOfferTokens) {
        Intrinsics.checkNotNullParameter(roomRateDetail, "roomRateDetail");
        HotelOffersResponse.HotelRoomResponse hotelRoomResponse = new HotelOffersResponse.HotelRoomResponse();
        HotelOffersResponse.HotelRoomResponse hotelRoomResponse2 = new HotelOffersResponse.HotelRoomResponse();
        HotelSearchParams hotelSearchParamsM246049e = this.paramsSubject.m246049e();
        HotelOffersResponse.HotelRoomResponse hotelRoomResponse3 = HotelGraphQLOfferExtensionsKt.toHotelRoomResponse(roomRateDetail, hotelRoomResponse, hotelRoomResponse2, hotelSearchParamsM246049e != null ? hotelSearchParamsM246049e.getShopWithPoints() : false);
        C78331a<List<String>> c78331a = this.groundTransfersOfferTokenSubject;
        if (groundTransfersOfferTokens == null) {
            groundTransfersOfferTokens = C41063f.m123527n();
        }
        c78331a.onNext(groundTransfersOfferTokens);
        if (hotelRoomResponse3 != null) {
            if (hotelRoomResponse3.payLaterOffer != null) {
                getHotelTracking().trackLinkHotelRoomSelected();
                getHotelTracking().trackHotelEtp();
            }
            C78331a<Pair<HotelOffersResponse.HotelRoomResponse, Boolean>> c78331a2 = this.roomPriceOptionSelectedSubject;
            if (!etpSelected) {
                hotelRoomResponse2 = hotelRoomResponse3;
            }
            c78331a2.onNext(new Pair<>(hotelRoomResponse2, Boolean.FALSE));
        }
    }

    public final boolean hasEtpOffer(@NotNull HotelOffersResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (!CollectionUtils.isNotEmpty(response.hotelRoomResponse)) {
            return false;
        }
        List<HotelOffersResponse.HotelRoomResponse> hotelRoomResponse = response.hotelRoomResponse;
        Intrinsics.checkNotNullExpressionValue(hotelRoomResponse, "hotelRoomResponse");
        List<HotelOffersResponse.HotelRoomResponse> list = hotelRoomResponse;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((HotelOffersResponse.HotelRoomResponse) it.next()).payLaterOffer != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean hasValidCoordinates() {
        return (getHotelOffersResponse().latitude == MapConstants.DEFAULT_COORDINATE && getHotelOffersResponse().longitude == MapConstants.DEFAULT_COORDINATE) ? false : true;
    }

    public final void hidePriceSummaryBottomSheet() {
        this.internalShowPriceBlockBottomSheet.setValue(new PriceSummaryBottomSheetState(false, null, EnumC73855f.f298398i, 2, null));
    }

    public final boolean isAppShellFeatureGateEnabled() {
        return ((Boolean) this.isAppShellFeatureGateEnabled.getValue()).booleanValue();
    }

    public final boolean isAutomation() {
        return this.appTestingStateSource.isAutomation();
    }

    public final boolean isBatchingEnabled() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.SHARED_UI_BATCHING_PDP, false, 2, null);
    }

    public final boolean isBrandHCOM() {
        return Intrinsics.m123810e(this.buildConfigProvider.getFlavor(), "hcom");
    }

    public final boolean isChangeDatesEnabled() {
        return this.infoSiteWidgetManager.isChangeDatesEnabled();
    }

    public final boolean isContactHostComponentEnabled() {
        return Intrinsics.m123810e(this.buildConfigProvider.getFlavor(), "vrbo") || Intrinsics.m123810e(this.buildConfigProvider.getFlavor(), Constants.HOMEAWAY_FLAVOR);
    }

    /* renamed from: isCurrentLocationSearch, reason: from getter */
    public final boolean getIsCurrentLocationSearch() {
        return this.isCurrentLocationSearch;
    }

    @NotNull
    public final C78331a<Boolean> isDatelessObservable() {
        return this.isDatelessObservable;
    }

    public abstract boolean isEnableQualtricsSdkVariant();

    public final boolean isExpediaBrand() {
        return this.productFlavourFeatureConfig.isExpediaBrand();
    }

    public abstract boolean isGroundTransportationLodgingEnabled();

    public final boolean isHotelOffersResponseInitialized() {
        return this.hotelOffersResponse != null;
    }

    /* renamed from: isHotelPdpPage, reason: from getter */
    public final boolean getIsHotelPdpPage() {
        return this.isHotelPdpPage;
    }

    /* renamed from: isImageGalleryDefaultGridVariant */
    public abstract boolean getIsImageGalleryDefaultGridVariant();

    public final boolean isInLegacyFallbackDeprecatedExperiment(boolean shouldReport) {
        return this.tnLEvaluator.isVariant(TnLMVTValue.LEGACY_FALLBACK_DEPRECATED_ON_SUVR, shouldReport);
    }

    public final boolean isLoyaltyEnabled() {
        return this.infoSiteWidgetManager.shouldShowLoyalty();
    }

    public final boolean isMuvrEnabled() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.VrboMultiUnitFeatureGate, false, 2, null);
    }

    public final boolean isMuvrTemplate() {
        return !isSingleUnit() && (this.hotelOffersResponse != null && getHotelOffersResponse().getTemplateType() == LodgingType.MULTI_UNIT_VR);
    }

    public final boolean isOneKeyLoyaltyEnabled() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null);
    }

    /* renamed from: isPackage, reason: from getter */
    public final boolean getIsPackage() {
        return this.isPackage;
    }

    public final boolean isPackageHotel() {
        return this.infoSiteWidgetManager.isPackageHotel();
    }

    /* renamed from: isPdpDuetSurveyVariant */
    public abstract boolean getIsPdpDuetSurveyVariant();

    /* renamed from: isPreBundlePackage, reason: from getter */
    public final boolean getIsPreBundlePackage() {
        return this.isPreBundlePackage;
    }

    public final boolean isPriceAvailable() {
        PriceSummary priceSummary;
        if (this.infoSiteWidgetManager.shouldShowPriceSummary()) {
            List<HotelOffersResponse.HotelRoomResponse> list = getHotelOffersResponse().hotelRoomResponse;
            HotelOffersResponse.HotelRoomResponse hotelRoomResponse = list != null ? (HotelOffersResponse.HotelRoomResponse) CollectionsKt.firstOrNull(list) : null;
            if (hotelRoomResponse != null && (priceSummary = hotelRoomResponse.priceSummary) != null) {
                return priceSummary.isPriceAvailable();
            }
        }
        return false;
    }

    public final boolean isPriceBlockRedesignEnabled(boolean caPricingEnabled) {
        return isVrBrand() && this.tnLEvaluator.isVariant(TnLMVTValue.VRBO_PRICE_BLOCK_REDESIGN, true) && !caPricingEnabled;
    }

    public abstract boolean isRecentReviewsVariant();

    public final boolean isReviewsOverviewFeatureGateEnabled() {
        return ((Boolean) this.isReviewsOverviewFeatureGateEnabled.getValue()).booleanValue();
    }

    /* renamed from: isSRPToPDPExperienceVariant */
    public abstract boolean getIsSRPToPDPExperienceVariant();

    public final boolean isSingleUnit() {
        return isHotelOffersResponseInitialized() && getHotelOffersResponse().singleUnitOffer != null;
    }

    public final boolean isSuvrTemplate() {
        return isSingleUnit() && (this.hotelOffersResponse != null && getHotelOffersResponse().getTemplateType() == LodgingType.SINGLE_UNIT_VR);
    }

    @NotNull
    public final C78331a<Boolean> isUserRatingAvailableObservable() {
        return this.isUserRatingAvailableObservable;
    }

    public final boolean isVrBrand() {
        return this.productFlavourFeatureConfig.isVrBrand();
    }

    public final void logError(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, new ScreenshotDetectionEvent(), C41076s.m123584f(new Pair(Constants.SCREEN_SHOT_DETECTION_ERROR, message)), null, 4, null);
    }

    public final void logExposureRelevantContent() {
        this.tnLEvaluator.report(TnLMVTValue.RELEVANT_CONTENT_DETAIL_DISPLAY);
    }

    public abstract void logImageTrackingEvent(@NotNull PropertyGalleryAnalyticsData propertyGalleryAnalyticsData);

    public final void logPackagesPdpAATest() {
        this.tnLEvaluator.getEvaluationData(TnLMVTValue.PACKAGES_PDP_AA_TEST, true);
    }

    public final void logPdpDuetSurvey() {
        this.tnLEvaluator.report(isVrBrand() ? TnLMVTValue.PDP_DUET_VRBO_INTEGRATION : TnLMVTValue.PDP_DUET_INTEGRATION);
    }

    public final void logSharedUiPdpAATest() {
        this.tnLEvaluator.getEvaluationData(TnLMVTValue.PDP_AA_TEST, true);
    }

    public final void logShowBexEtpBottomSheetFromBottomBar() {
        HotelOffersResponse hotelOffersResponseM246049e = this.hotelOffersSubject.m246049e();
        SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, new ShowBexEtpBottomSheetFromBottomBar(), C41077t.m123594n(new Pair("hotelId", String.valueOf(hotelOffersResponseM246049e != null ? hotelOffersResponseM246049e.hotelId : null)), new Pair("checkInDate", String.valueOf(hotelOffersResponseM246049e != null ? hotelOffersResponseM246049e.checkInDate : null)), new Pair("checkOutDate", String.valueOf(hotelOffersResponseM246049e != null ? hotelOffersResponseM246049e.checkOutDate : null))), null, 4, null);
    }

    public final void makePhoneCall(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i14 = WhenMappings.$EnumSwitchMapping$1[this.userStateManager.getCurrentUserLoyaltyTier().ordinal()];
        String telesalesNumber = i14 != 1 ? i14 != 2 ? i14 != 3 ? getTelesalesNumber() : this.pointOfSaleSource.getPointOfSale().getSupportPhoneNumberTopTier() : this.pointOfSaleSource.getPointOfSale().getSupportPhoneNumberMiddleTier() : this.pointOfSaleSource.getPointOfSale().getSupportPhoneNumberBaseTier();
        if (telesalesNumber == null) {
            telesalesNumber = this.pointOfSaleSource.getPointOfSale().getDefaultSupportPhoneNumber();
        }
        PhoneCallUtil phoneCallUtil = this.phoneCallUtilImpl;
        Intrinsics.m123812g(telesalesNumber);
        phoneCallUtil.makePhoneCall(context, telesalesNumber);
        trackHotelDetailBookPhoneClick();
    }

    @NotNull
    public final HotelSearchParams.Builder newParamBuilder() {
        return new HotelSearchParams.Builder(this.calendarRules.getMaxDuration(), this.calendarRules.getMaxRangeFromToday());
    }

    public void offerReturned(@NotNull HotelOffersResponse offerResponse) {
        PriceSummaryData priceSummaryData;
        HotelOffersResponse hotelOffersResponse;
        HotelOffersResponse.HotelRoomResponse hotelRoomResponse;
        LoyaltyEarnInfo loyaltyEarnInfo;
        PriceSummary priceSummary;
        Intrinsics.checkNotNullParameter(offerResponse, "offerResponse");
        setHotelOffersResponse(offerResponse);
        getHotelOffersResponse().isPackage = this.isPackage;
        C78331a<String> c78331a = this.hotelNameObservable;
        String str = offerResponse.hotelName;
        if (str == null) {
            str = "";
        }
        c78331a.onNext(str);
        this.templateNameObservable.onNext(offerResponse.getTemplateType().getRawValue());
        this.hotelRatingObservable.onNext(Float.valueOf((float) offerResponse.hotelStarRating));
        this.hotelRatingObservableVisibility.onNext(Boolean.valueOf(offerResponse.hotelStarRating > MapConstants.DEFAULT_COORDINATE));
        this.hotelRatingContentDescriptionObservable.onNext(HotelsV2DataUtil.INSTANCE.getHotelRatingContentDescription(this.stringSource, offerResponse.hotelStarRating, this.hotelInfoToolbarViewModel.getPosInfoProvider()));
        List<HotelOffersResponse.HotelRoomResponse> list = offerResponse.hotelRoomResponse;
        HotelOffersResponse.HotelRoomResponse hotelRoomResponse2 = list != null ? (HotelOffersResponse.HotelRoomResponse) CollectionsKt.firstOrNull(list) : null;
        if (hotelRoomResponse2 != null) {
            HotelRate hotelRate = hotelRoomResponse2.rateInfo.chargeableRateInfo;
            this.onlyShowTotalPrice.onNext(Boolean.valueOf(hotelRate.getUserPriceType() == HotelRate.UserPriceType.RATE_FOR_WHOLE_STAY_WITH_TAXES));
            Intrinsics.m123812g(hotelRate);
            getLobPriceObservable(hotelRate);
            getLOBTotalPriceStream(hotelRate);
            this.totalPriceObservable.onNext(new Money(hotelRate.priceToShowUsers, hotelRate.currencyCode, hotelRate.currencySymbol).getFormattedMoneyUsingCurrencySymbol(false));
        }
        if (hotelRoomResponse2 == null || (priceSummary = hotelRoomResponse2.priceSummary) == null || (priceSummaryData = PriceDataModelsToSharedUIConvertExtensionsKt.toPriceSummaryData(priceSummary)) == null) {
            priceSummaryData = new PriceSummaryData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 1048575, null);
        }
        this.priceSummaryDataObservable.onNext(priceSummaryData);
        HotelRate chargeableRate = getChargeableRate(offerResponse);
        boolean z14 = offerResponse.doesAnyRoomHaveBurnApplied;
        Integer numValueOf = chargeableRate != null ? Integer.valueOf(Math.abs((int) chargeableRate.discountPercent)) : null;
        this.discountPercentageObservable.onNext(new Pair<>(this.stringSource.fetchWithPhrase(C10001R.string.discount__badge_label_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("discount", String.valueOf(numValueOf != null ? numValueOf.intValue() : 0)))), this.stringSource.fetchWithPhrase(C15181R.string.hotel_discount_cont_desc_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("percent", String.valueOf(Math.abs(numValueOf != null ? numValueOf.intValue() : 0)))))));
        this.shopWithPointsObservable.onNext(Boolean.valueOf(z14));
        this.promoMessageObservable.onNext(getPromoText(offerResponse));
        List<HotelOffersResponse.HotelRoomResponse> list2 = offerResponse.hotelRoomResponse;
        String earnMessage = (list2 == null || (hotelRoomResponse = (HotelOffersResponse.HotelRoomResponse) CollectionsKt.firstOrNull(list2)) == null || (loyaltyEarnInfo = hotelRoomResponse.getLoyaltyEarnInfo()) == null) ? null : LoyaltyEarnInfoExtensionsKt.getEarnMessage(loyaltyEarnInfo, this.stringSource, false);
        String str2 = earnMessage != null ? earnMessage : "";
        boolean zShouldShowEarnMessage = this.loyaltyUtil.shouldShowEarnMessage(str2);
        this.earnMessageObservable.onNext(str2);
        this.earnMessageVisibilityObservable.onNext(Boolean.valueOf(zShouldShowEarnMessage));
        boolean zShouldShowStrikeThroughPrice = shouldShowStrikeThroughPrice(chargeableRate);
        if (zShouldShowStrikeThroughPrice) {
            this.strikeThroughPriceObservable.onNext(getStrikeThroughPrice(chargeableRate));
        }
        this.strikeThroughPriceGreaterThanPriceToShowUsersObservable.onNext(Boolean.valueOf(zShouldShowStrikeThroughPrice));
        this.hotelPriceContentDesc.onNext(getHotelPriceContentDescription(zShouldShowStrikeThroughPrice));
        this.drawCircleMarkerSubject.onNext(Boolean.valueOf(offerResponse.inventoryType == ax1.f188161u));
        this.hotelLatLngObservable.onNext(new double[]{offerResponse.latitude, offerResponse.longitude});
        this.mapVisibilitySubject.onNext(Boolean.valueOf(hasValidCoordinates()));
        String firstHotelImage = getFirstHotelImage();
        HotelInfoToolbarViewModel hotelInfoToolbarViewModel = this.hotelInfoToolbarViewModel;
        boolean zShouldShowShareIcon = this.infoSiteWidgetManager.shouldShowShareIcon();
        HotelSearchParams hotelSearchParamsM246049e = this.paramsSubject.m246049e();
        Map<Integer, Integer> multiRoomAdults = hotelSearchParamsM246049e != null ? hotelSearchParamsM246049e.getMultiRoomAdults() : null;
        HotelSearchParams hotelSearchParamsM246049e2 = this.paramsSubject.m246049e();
        hotelInfoToolbarViewModel.bind(offerResponse, zShouldShowShareIcon, firstHotelImage, multiRoomAdults, hotelSearchParamsM246049e2 != null ? hotelSearchParamsM246049e2.getMultiRoomChildren() : null);
        if (isPackageShareOn() || this.shouldUseSocialShareButton) {
            NewGrowthViewModel newGrowthViewModel = this.growthViewModel;
            InfoSiteWidgetManager infoSiteWidgetManager = this.infoSiteWidgetManager;
            String bucketId = this.hotelInfoToolbarViewModel.getBucketId();
            String str3 = this.regionId;
            HotelSearchParams hotelSearchParamsM246049e3 = this.paramsSubject.m246049e();
            Map<Integer, Integer> multiRoomAdults2 = hotelSearchParamsM246049e3 != null ? hotelSearchParamsM246049e3.getMultiRoomAdults() : null;
            HotelSearchParams hotelSearchParamsM246049e4 = this.paramsSubject.m246049e();
            Map<Integer, Integer> map = multiRoomAdults2;
            hotelOffersResponse = offerResponse;
            newGrowthViewModel.shareData(infoSiteWidgetManager.getShareData(hotelOffersResponse, null, bucketId, false, str3, map, hotelSearchParamsM246049e4 != null ? hotelSearchParamsM246049e4.getMultiRoomChildren() : null));
        } else {
            hotelOffersResponse = offerResponse;
        }
        setParamsToScreenshotDetector(offerResponse);
        this.legalMessageObservable.onNext(new Optional<>(hotelOffersResponse.legalBanner));
        if (getHotelOffersResponse().singleUnitOffer != null) {
            this.vacationRentalChangeSearchHeadingUpdateSubject.onNext(Unit.f159932a);
        }
        SpaceDetails spaceDetails = getHotelOffersResponse().spaceDetails;
        if (spaceDetails != null) {
            this.spaceDetailsSectionSubject.onNext(spaceDetails);
        }
        this.landmarksSearchTextObservable.onNext(this.stringSource.fetch(C15181R.string.search_landmarks_around_property));
        SingleUnitOffer singleUnitOffer = getHotelOffersResponse().singleUnitOffer;
        if (singleUnitOffer != null) {
            this.singleUnitOfferSubject.onNext(singleUnitOffer);
        }
        setUpVipAccessInfo(offerResponse);
    }

    public abstract void onAbsSharedUICompleted(@NotNull PropertyUnitCategorization propertyUnit);

    public abstract void onAbsSharedUIFallback(@NotNull PropertyUnitCategorization propertyUnit);

    public abstract void onAbsSharedUIPropertyOfferError(@NotNull Throwable error);

    public void onDestroy() {
        this.hotelDetailTopAmenitiesViewModel.onDestroy();
        this.compositeDisposable.m264282e();
        this.hotelInfoToolbarViewModel.onDestroy();
        if (this.hotelPDPBannerHelper.isEnableScreenshotSharingHotelDetails() || this.hotelPDPBannerHelper.isEnableScreenShotSharingBannerPDP()) {
            C84107p0.m264717d(this.coroutineScope, null, 1, null);
            this.screenshotDetector.stopDetecting();
            this.growthMobileProvider.onClear();
        }
    }

    public abstract void onDetailsViewScrollPositionChanged(int scrollPx, boolean isDarkModeOn);

    public abstract void onGalleryCarouselHeightChanged(int carouselHeight);

    public void onNewTravelersSelected(@NotNull TravelerSelectionInfo travelerSelectionInfo) {
        Intrinsics.checkNotNullParameter(travelerSelectionInfo, "travelerSelectionInfo");
    }

    public abstract void onRoomSelection(@NotNull Pair<? extends HotelOffersResponse.HotelRoomResponse, Boolean> pair);

    public abstract void onSharedUIPropertySummaryError(@NotNull Throwable error);

    public abstract void onSharedUIPropertySummarySuccess(@NotNull PropertySummaryQuery.PropertyInfo propertyInfo);

    @NotNull
    public abstract String pricePerDescriptor();

    @NotNull
    public final Function1<AbstractC85395g0, Unit> propertyOfferExternalLaunch() {
        return new Function1() { // from class: com.expedia.hotels.infosite.details.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseHotelDetailViewModel.propertyOfferExternalLaunch$lambda$43(this.f52608d, (AbstractC85395g0) obj);
            }
        };
    }

    public final void refreshProperty() {
        this.propertyOfferCallbackIteration = 0;
        this.propertySummaryCallbackIteration = 0;
        getSharedUiSignalProvider().publish(C53095d.f212923a);
        setPropertyOfferError(null);
        setPropertySummaryError(null);
    }

    public abstract int relevantContentBucketValue();

    public final void reset() {
        this.isUserRatingAvailableObservable.onNext(Boolean.FALSE);
    }

    public final void setCurrentLocationSearch(boolean z14) {
        this.isCurrentLocationSearch = z14;
    }

    public final void setDeeplinkSourceInfo(DeeplinkSourceInfo deeplinkSourceInfo) {
        this.deeplinkSourceInfo = deeplinkSourceInfo;
    }

    public final void setDuetSurveyIsLogged(boolean z14) {
        this.duetSurveyIsLogged = z14;
    }

    public final void setEgWebViewLauncher(@NotNull EGWebViewLauncher eGWebViewLauncher) {
        Intrinsics.checkNotNullParameter(eGWebViewLauncher, "<set-?>");
        this.egWebViewLauncher = eGWebViewLauncher;
    }

    public final void setEtpOffersList(@NotNull ArrayList<HotelOffersResponse.HotelRoomResponse> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.etpOffersList = arrayList;
    }

    public final void setHotelFeeType(HotelFeeType hotelFeeType) {
        this.hotelFeeType = hotelFeeType;
    }

    public final void setHotelId(String str) {
        this.hotelId = str;
    }

    public final void setHotelOffersResponse(@NotNull HotelOffersResponse hotelOffersResponse) {
        Intrinsics.checkNotNullParameter(hotelOffersResponse, "<set-?>");
        this.hotelOffersResponse = hotelOffersResponse;
    }

    public final void setHotelPdpPage(boolean z14) {
        this.isHotelPdpPage = z14;
    }

    public final void setOffersReady(boolean z14) {
        this.offersReady = z14;
    }

    public final void setParamsToScreenshotDetector(@NotNull HotelOffersResponse offerResponse) {
        Intrinsics.checkNotNullParameter(offerResponse, "offerResponse");
        if (this.hotelPDPBannerHelper.isEnableScreenshotSharingHotelDetails() || this.hotelPDPBannerHelper.isEnableScreenShotSharingBannerPDP()) {
            String firstHotelImage = getFirstHotelImage();
            InfoSiteWidgetManager infoSiteWidgetManager = this.infoSiteWidgetManager;
            String bucketId = this.hotelInfoToolbarViewModel.getBucketId();
            String str = this.regionId;
            HotelSearchParams hotelSearchParamsM246049e = this.paramsSubject.m246049e();
            Map<Integer, Integer> multiRoomAdults = hotelSearchParamsM246049e != null ? hotelSearchParamsM246049e.getMultiRoomAdults() : null;
            HotelSearchParams hotelSearchParamsM246049e2 = this.paramsSubject.m246049e();
            ShareData shareData = infoSiteWidgetManager.getShareData(offerResponse, firstHotelImage, bucketId, true, str, multiRoomAdults, hotelSearchParamsM246049e2 != null ? hotelSearchParamsM246049e2.getMultiRoomChildren() : null);
            this.growthMobileProvider.setShareData(shareData);
            this.growthViewModel.shareData(shareData);
        }
    }

    public final void setPriceDetailsDataForWebView(PriceDetailData priceDetailData) {
        this.priceDetailsDataForWebView = priceDetailData;
    }

    public final void setPropertyOfferCallbackIteration(int i14) {
        this.propertyOfferCallbackIteration = i14;
    }

    public void setPropertyOfferError(Throwable th4) {
        this.propertyOfferError = th4;
    }

    public final void setPropertySummaryCallbackIteration(int i14) {
        this.propertySummaryCallbackIteration = i14;
    }

    public void setPropertySummaryError(Throwable th4) {
        this.propertySummaryError = th4;
    }

    public final void setRegionId(String str) {
        this.regionId = str;
    }

    public final void setSaveSheetData(C74237f0.Payload payload) {
        this.saveSheetData = payload;
    }

    public final void setSearchOfferData(SearchOfferData searchOfferData) {
        this.searchOfferData = searchOfferData;
    }

    public final void setSelectedRoomIndex(int i14) {
        this.selectedRoomIndex = i14;
    }

    public final void setShouldShowShareSheetActionObserver(AbstractC80849q<Pair<String, Boolean>> abstractC80849q) {
        this.shouldShowShareSheetActionObserver = abstractC80849q;
    }

    public final AbstractC80849q<Pair<String, Boolean>> setUpShareSheetActionObserver(@NotNull C78332b<Boolean> showShareSheet) {
        Intrinsics.checkNotNullParameter(showShareSheet, "showShareSheet");
        AbstractC80849q<Pair<String, Boolean>> abstractC80849qCombineLatest = AbstractC80849q.combineLatest(this.showSharedUiInfoComponent, showShareSheet, new InterfaceC88513c() { // from class: com.expedia.hotels.infosite.details.BaseHotelDetailViewModel.setUpShareSheetActionObserver.1
            @Override // zs3.InterfaceC88513c
            public final Pair<String, Boolean> apply(Pair<? extends HotelSearchParams, PropertySharedUiPublish> pair, Boolean bool) {
                return new Pair<>(pair.m122970e().getSuggestion().gaiaId, Boolean.valueOf(BoolExtensionsKt.orFalse(bool)));
            }
        });
        this.shouldShowShareSheetActionObserver = abstractC80849qCombineLatest;
        return abstractC80849qCombineLatest;
    }

    public abstract boolean shouldAddStatusBarToPDP();

    public abstract boolean shouldDisplayDetailedPricePerDescription();

    public abstract boolean shouldDisplayImprovedRoomSelection();

    public abstract boolean shouldDisplayPriceIncludesTaxMessage();

    public abstract boolean shouldDisplaySelectRoomOption();

    public final boolean shouldHideLodgingPropertyOffers() {
        return isVrBrand() && TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.HIDE_LODGING_PROPERTY_OFFERS_ON_VRBO, false, 2, null);
    }

    public final boolean shouldShowBookByPhone() {
        return Strings.isNotEmpty(getHotelOffersResponse().telesalesNumber);
    }

    public final boolean shouldShowCategorizedListings() {
        return !isVrBrand() || isMuvrTemplate();
    }

    public abstract boolean shouldShowDualPrice();

    public final boolean shouldShowPriceAlertsComponents() {
        return LodgingContainerTNLKt.shouldLaunchLegacyLodgingPriceAlerts(this.tnLEvaluator);
    }

    public abstract boolean shouldShowPriceInfoIcon(boolean isVisible);

    public final boolean shouldShowRoomContainer() {
        List<PropertyUnitCategorization.CategorizedListing> list;
        if (isVrBrand()) {
            int i14 = WhenMappings.$EnumSwitchMapping$0[getHotelOffersResponse().getTemplateType().ordinal()];
            return (i14 == 1 || i14 == 2 || !isHotelOffersResponseInitialized() || isSingleUnit() || BoolExtensionsKt.orFalse(this.allRoomsSoldOut.m246049e())) ? false : true;
        }
        List<PropertyUnitCategorization.Unit> list2 = getHotelOffersResponse().units;
        return !BoolExtensionsKt.orFalse(this.allRoomsSoldOut.m246049e()) && (list2 != null && (list2.isEmpty() ^ true) && (((list = getHotelOffersResponse().categorizedListings) == null || list.isEmpty()) && isHotelOffersResponseInitialized()));
    }

    public final boolean shouldShowSimilarProperties() {
        return false;
    }

    public abstract boolean shouldShowStrikeThroughPrice(HotelRate rate);

    public final boolean shouldShowTravelerSelector() {
        return this.featureProvider.isFeatureEnabled(Features.INSTANCE.getAll().getShowPDPTravelerSelector());
    }

    public final boolean shouldShowUnitCardPriceDetails() {
        return this.infoSiteWidgetManager.shouldShowPriceDetails();
    }

    public final boolean shouldTrackPartialSoldOut() {
        return this.hasSoldOutRoom && !Intrinsics.m123810e(this.allRoomsSoldOut.m246049e(), Boolean.TRUE);
    }

    public abstract boolean showFeeType();

    public abstract boolean showFeesIncludedNotIncluded();

    public final boolean showHotelFavoriteIcon() {
        return this.infoSiteWidgetManager.showHotelFavoriteIcon();
    }

    public abstract boolean showPriceMessages(@NotNull HotelRate rate);

    public final void showPriceSummaryBottomSheet(@NotNull AbstractC43754b.f action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.internalShowPriceBlockBottomSheet.setValue(new PriceSummaryBottomSheetState(true, action.getRatePlan(), action.getLodgingTemplate()));
    }

    public final boolean showPropertyNavigationMenu() {
        return this.tnLEvaluator.getEvaluationData(TnLMVTValue.PROPERTY_NAVIGATION_BAR_FT, true).getBucketValue() != 0;
    }

    public final void showSnackBar(@NotNull View view, @NotNull SnackbarViewModel snackbarViewModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(snackbarViewModel, "snackbarViewModel");
        Snackbar snackbarMake = this.snackBarProvider.make(view, snackbarViewModel);
        if (snackbarMake != null) {
            snackbarMake.mo51544a0();
        }
    }

    public final boolean showSponsoredContentPartnerGalleryAd() {
        if (isVrBrand()) {
            return getShowSponsoredContentPartnerGalleryAdForVrbo();
        }
        return true;
    }

    public final void startDetectingScreenshot(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C84086k.m264625d(this.coroutineScope, null, null, new C152311(context, null), 3, null);
    }

    @NotNull
    public final ResultTemplateStepIndicatorViewModel stepIndicatorViewModel(@NotNull final StepIndicatorData stepIndicatorData) {
        Intrinsics.checkNotNullParameter(stepIndicatorData, "stepIndicatorData");
        return new ResultTemplateStepIndicatorViewModel(stepIndicatorData.m186023c(), 0, 0, stepIndicatorData.getPriceLockUp(), new InterfaceC53684c() { // from class: com.expedia.hotels.infosite.details.BaseHotelDetailViewModel.stepIndicatorViewModel.1
            @Override // n43.InterfaceC53684c
            public void onStepIndicatorItemClick(int legNumber) {
                StepIndicatorTracking stepIndicatorTracking;
                InterfaceViewOnClickListenerC59475d interfaceViewOnClickListenerC59475d = stepIndicatorData.m186023c().get(legNumber);
                if (interfaceViewOnClickListenerC59475d instanceof ResultTemplateStepIndicatorItemData) {
                    ResultTemplateStepIndicatorItemData resultTemplateStepIndicatorItemData = (ResultTemplateStepIndicatorItemData) interfaceViewOnClickListenerC59475d;
                    if (resultTemplateStepIndicatorItemData.getAction() != null) {
                        ResultsTemplateActions action = resultTemplateStepIndicatorItemData.getAction();
                        InfoSiteWidgetManager infoSiteWidgetManager = this.infoSiteWidgetManager;
                        ResultsTemplateActions action2 = resultTemplateStepIndicatorItemData.getAction();
                        Intrinsics.m123813h(action2, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.commerce.action.ResultsTemplateActions");
                        infoSiteWidgetManager.changeAction(action2);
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

    public final String templateNameOrNull$hotels_release() {
        if (this.hotelOffersResponse != null) {
            return getHotelOffersResponse().templateName;
        }
        return null;
    }

    public abstract void trackAllAmenitiesClick();

    public abstract void trackCleanlinessSeeAllClick();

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
        MeSoRumUtilsKt.addMeSoRumAttributes(linkedHashMap, deeplinkSourceInfo, getScreenId().getId());
        this.rumTrackerProvider.trackEvent(new Error(getScreenId().getId(), C41076s.m123584f(TuplesKt.m122991a(InterfaceC72669x.a.f293467g, linkedHashMap)), MeSoRumUtilsKt.getMeSoErrorMessage(deeplinkSourceInfo), EnumC72667v.f293448d, error));
    }

    public abstract void trackHotelDetailBookPhoneClick();

    public abstract void trackHotelDetailGalleryClick(boolean isRoomDetails);

    public abstract void trackHotelDetailLoad(boolean isRoomSoldOut);

    public abstract void trackHotelDetailMapPinClick();

    public abstract void trackHotelDetailMapViewClick();

    public abstract void trackHotelDetailRoomGalleryClick();

    public abstract void trackHotelDetailSelectRoomClick();

    public abstract void trackHotelPdpRendered();

    public abstract void trackHotelRenovationInfoClick();

    public abstract void trackHotelResortFeeInfoClick();

    public abstract void trackHotelRoomDetailsClick();

    public abstract void trackHotelViewBookClick();

    public abstract void trackImageLoadLatency(ImageDownloadStatus it);

    public abstract void trackSharedUIPDPMapExposure();

    public abstract void updateFirstCarouselImage(@NotNull String imageUrl);

    public abstract void updateLodgingStatusBar(boolean isBarTransparent);

    public final boolean useAvailabilityCalendar() {
        return !isVrBrand();
    }

    /* compiled from: BaseHotelDetailViewModel.kt */
    @Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\nHÂ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0004¢\u0006\u0004\b\t\u0010\u0014J\u0013\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0014J\u0013\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0004¢\u0006\u0004\b\u0016\u0010\u0014J\u0013\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00170\u0004¢\u0006\u0004\b\u000b\u0010\u0014J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0014J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0019J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010 \u001a\u0004\u0018\u00010\fHÀ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010!\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b!\u0010\"Jh\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010\u0019J\u0010\u0010&\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010\u0019R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010.\u001a\u0004\b/\u0010\u0014R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010,\u001a\u0004\b0\u0010\u0019R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u00101\u001a\u0004\b2\u0010\u001dR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00103R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u00104\u001a\u0004\b5\u0010\u001fR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u00106\u001a\u0004\b7\u0010\"¨\u00068"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel$PropertySharedUiPublish;", "", "", "propertyId", "Lma/w0;", "Lmd0/w23;", "searchCriteria", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "", ShoppingDeeplinkValues.PARAMS_MCTC, "Loy/tb;", Constants.TRACKING_INFO, "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "multiItemSession", "Lcom/expedia/bookings/data/hotels/SearchOfferData;", "searchOfferData", "<init>", "(Ljava/lang/String;Lma/w0;Ljava/lang/String;Ljava/lang/Integer;Loy/tb;Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;Lcom/expedia/bookings/data/hotels/SearchOfferData;)V", "component5", "()Loy/tb;", "()Lma/w0;", "Lmd0/k03;", "dateRange", "Lmd0/m33;", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/lang/Integer;", "component6$hotels_release", "()Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "component6", "component7", "()Lcom/expedia/bookings/data/hotels/SearchOfferData;", "copy", "(Ljava/lang/String;Lma/w0;Ljava/lang/String;Ljava/lang/Integer;Loy/tb;Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;Lcom/expedia/bookings/data/hotels/SearchOfferData;)Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel$PropertySharedUiPublish;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPropertyId", "Lma/w0;", "getSearchCriteria", "getReferrerId", "Ljava/lang/Integer;", "getMctc", "Loy/tb;", "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "getMultiItemSession$hotels_release", "Lcom/expedia/bookings/data/hotels/SearchOfferData;", "getSearchOfferData", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class PropertySharedUiPublish {
        public static final int $stable = 8;
        private final Integer mctc;
        private final MultiItemSessionInfo multiItemSession;

        @NotNull
        private final String propertyId;
        private final String referrerId;
        private final AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria;
        private final SearchOfferData searchOfferData;
        private final TrackingInfo trackingInfo;

        public PropertySharedUiPublish(@NotNull String propertyId, AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0, String str, Integer num, TrackingInfo trackingInfo, MultiItemSessionInfo multiItemSessionInfo, SearchOfferData searchOfferData) {
            Intrinsics.checkNotNullParameter(propertyId, "propertyId");
            this.propertyId = propertyId;
            this.searchCriteria = abstractC46506w0;
            this.referrerId = str;
            this.mctc = num;
            this.trackingInfo = trackingInfo;
            this.multiItemSession = multiItemSessionInfo;
            this.searchOfferData = searchOfferData;
        }

        /* renamed from: component5, reason: from getter */
        private final TrackingInfo getTrackingInfo() {
            return this.trackingInfo;
        }

        public static /* synthetic */ PropertySharedUiPublish copy$default(PropertySharedUiPublish propertySharedUiPublish, String str, AbstractC46506w0 abstractC46506w0, String str2, Integer num, TrackingInfo trackingInfo, MultiItemSessionInfo multiItemSessionInfo, SearchOfferData searchOfferData, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = propertySharedUiPublish.propertyId;
            }
            if ((i14 & 2) != 0) {
                abstractC46506w0 = propertySharedUiPublish.searchCriteria;
            }
            if ((i14 & 4) != 0) {
                str2 = propertySharedUiPublish.referrerId;
            }
            if ((i14 & 8) != 0) {
                num = propertySharedUiPublish.mctc;
            }
            if ((i14 & 16) != 0) {
                trackingInfo = propertySharedUiPublish.trackingInfo;
            }
            if ((i14 & 32) != 0) {
                multiItemSessionInfo = propertySharedUiPublish.multiItemSession;
            }
            if ((i14 & 64) != 0) {
                searchOfferData = propertySharedUiPublish.searchOfferData;
            }
            MultiItemSessionInfo multiItemSessionInfo2 = multiItemSessionInfo;
            SearchOfferData searchOfferData2 = searchOfferData;
            TrackingInfo trackingInfo2 = trackingInfo;
            String str3 = str2;
            return propertySharedUiPublish.copy(str, abstractC46506w0, str3, num, trackingInfo2, multiItemSessionInfo2, searchOfferData2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getPropertyId() {
            return this.propertyId;
        }

        public final AbstractC46506w0<PropertySearchCriteriaInput> component2() {
            return this.searchCriteria;
        }

        /* renamed from: component3, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
        }

        /* renamed from: component4, reason: from getter */
        public final Integer getMctc() {
            return this.mctc;
        }

        /* renamed from: component6$hotels_release, reason: from getter */
        public final MultiItemSessionInfo getMultiItemSession() {
            return this.multiItemSession;
        }

        /* renamed from: component7, reason: from getter */
        public final SearchOfferData getSearchOfferData() {
            return this.searchOfferData;
        }

        @NotNull
        public final PropertySharedUiPublish copy(@NotNull String propertyId, AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria, String referrerId, Integer mctc, TrackingInfo trackingInfo, MultiItemSessionInfo multiItemSession, SearchOfferData searchOfferData) {
            Intrinsics.checkNotNullParameter(propertyId, "propertyId");
            return new PropertySharedUiPublish(propertyId, searchCriteria, referrerId, mctc, trackingInfo, multiItemSession, searchOfferData);
        }

        @NotNull
        public final AbstractC46506w0<PropertyDateRangeInput> dateRange() {
            PropertySearchCriteriaInput propertySearchCriteriaInputM146515a;
            PrimaryPropertyCriteriaInput primary;
            AbstractC46506w0<PropertyDateRangeInput> abstractC46506w0M153515c;
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0 = this.searchCriteria;
            return companion.m146519c((abstractC46506w0 == null || (propertySearchCriteriaInputM146515a = abstractC46506w0.m146515a()) == null || (primary = propertySearchCriteriaInputM146515a.getPrimary()) == null || (abstractC46506w0M153515c = primary.m153515c()) == null) ? null : abstractC46506w0M153515c.m146515a());
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PropertySharedUiPublish)) {
                return false;
            }
            PropertySharedUiPublish propertySharedUiPublish = (PropertySharedUiPublish) other;
            return Intrinsics.m123810e(this.propertyId, propertySharedUiPublish.propertyId) && Intrinsics.m123810e(this.searchCriteria, propertySharedUiPublish.searchCriteria) && Intrinsics.m123810e(this.referrerId, propertySharedUiPublish.referrerId) && Intrinsics.m123810e(this.mctc, propertySharedUiPublish.mctc) && Intrinsics.m123810e(this.trackingInfo, propertySharedUiPublish.trackingInfo) && Intrinsics.m123810e(this.multiItemSession, propertySharedUiPublish.multiItemSession) && Intrinsics.m123810e(this.searchOfferData, propertySharedUiPublish.searchOfferData);
        }

        public final Integer getMctc() {
            return this.mctc;
        }

        public final MultiItemSessionInfo getMultiItemSession$hotels_release() {
            return this.multiItemSession;
        }

        @NotNull
        public final String getPropertyId() {
            return this.propertyId;
        }

        public final String getReferrerId() {
            return this.referrerId;
        }

        public final AbstractC46506w0<PropertySearchCriteriaInput> getSearchCriteria() {
            return this.searchCriteria;
        }

        public final SearchOfferData getSearchOfferData() {
            return this.searchOfferData;
        }

        public int hashCode() {
            int iHashCode = this.propertyId.hashCode() * 31;
            AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0 = this.searchCriteria;
            int iHashCode2 = (iHashCode + (abstractC46506w0 == null ? 0 : abstractC46506w0.hashCode())) * 31;
            String str = this.referrerId;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            Integer num = this.mctc;
            int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
            TrackingInfo trackingInfo = this.trackingInfo;
            int iHashCode5 = (iHashCode4 + (trackingInfo == null ? 0 : trackingInfo.hashCode())) * 31;
            MultiItemSessionInfo multiItemSessionInfo = this.multiItemSession;
            int iHashCode6 = (iHashCode5 + (multiItemSessionInfo == null ? 0 : multiItemSessionInfo.hashCode())) * 31;
            SearchOfferData searchOfferData = this.searchOfferData;
            return iHashCode6 + (searchOfferData != null ? searchOfferData.hashCode() : 0);
        }

        @NotNull
        public final AbstractC46506w0<Integer> mctc() {
            return AbstractC46506w0.INSTANCE.m146519c(this.mctc);
        }

        @NotNull
        public final AbstractC46506w0<String> referrerId() {
            return AbstractC46506w0.INSTANCE.m146519c(this.referrerId);
        }

        @NotNull
        public String toString() {
            return "PropertySharedUiPublish(propertyId=" + this.propertyId + ", searchCriteria=" + this.searchCriteria + ", referrerId=" + this.referrerId + ", mctc=" + this.mctc + ", trackingInfo=" + this.trackingInfo + ", multiItemSession=" + this.multiItemSession + ", searchOfferData=" + this.searchOfferData + ")";
        }

        @NotNull
        public final AbstractC46506w0<PropertyTravelAdTrackingInfoInput> trackingInfo() {
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            TrackingInfo trackingInfo = this.trackingInfo;
            return companion.m146519c(trackingInfo != null ? HotelGraphQLOfferExtensionsKt.toTrackingInfoInput(trackingInfo) : null);
        }

        public /* synthetic */ PropertySharedUiPublish(String str, AbstractC46506w0 abstractC46506w0, String str2, Integer num, TrackingInfo trackingInfo, MultiItemSessionInfo multiItemSessionInfo, SearchOfferData searchOfferData, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, abstractC46506w0, str2, num, trackingInfo, (i14 & 32) != 0 ? null : multiItemSessionInfo, (i14 & 64) != 0 ? null : searchOfferData);
        }
    }

    public static /* synthetic */ void getCompositeDisposable$annotations() {
    }

    public void onHotelRoomBookClick() {
    }

    public void onOneLoyaltyPointsToggle() {
    }

    public void trackHotelRoomMoreInfoClick(boolean isThreePi) {
    }

    public void onNewCalendarDateChanged(LocalDate newStartDate, LocalDate newEndDate, boolean fireUISPrimeCalenderCloseEvent) {
    }

    public /* synthetic */ BaseHotelDetailViewModel(HotelInfoToolbarViewModel hotelInfoToolbarViewModel, StringSource stringSource, ABTestEvaluator aBTestEvaluator, TnLEvaluator tnLEvaluator, IBaseUserStateManager iBaseUserStateManager, IFetchResources iFetchResources, InfoSiteWidgetManager infoSiteWidgetManager, PhoneCallUtil phoneCallUtil, AssetManager assetManager, LoyaltyUtil loyaltyUtil, GuestRatingFormatter guestRatingFormatter, PointOfSaleSource pointOfSaleSource, CalendarRules calendarRules, FeatureSource featureSource, NamedDrawableFinder namedDrawableFinder, IPOSInfoProvider iPOSInfoProvider, SystemEventLogger systemEventLogger, HotelTracking hotelTracking, AppTestingStateSource appTestingStateSource, UDSDatePickerFactory uDSDatePickerFactory, CalendarTracking calendarTracking, StepIndicatorTracking stepIndicatorTracking, HotelConfig hotelConfig, ProductFlavourFeatureConfig productFlavourFeatureConfig, BuildConfigProvider buildConfigProvider, CurrencyCodeProvider currencyCodeProvider, UserLoginStateChangeListener userLoginStateChangeListener, UserLoginClosedListener userLoginClosedListener, SnackbarProvider snackbarProvider, InterfaceC72640c0 interfaceC72640c0, NewGrowthViewModel newGrowthViewModel, GrowthMobileProvider growthMobileProvider, ScreenshotDetector screenshotDetector, ShareScreenshot shareScreenshot, InterfaceC84103o0 interfaceC84103o0, MesoEventCollectorDataSource mesoEventCollectorDataSource, RemoteLogger remoteLogger, PdpKeyComponents pdpKeyComponents, PackagesPDPKeyComponents packagesPDPKeyComponents, HotelPDPBannerHelper hotelPDPBannerHelper, HotelLauncher hotelLauncher, C74237f0.Payload payload, InterfaceC79132l interfaceC79132l, ShareBannerProvider shareBannerProvider, LocaleProvider localeProvider, LodgingPriceAlertsDataPersistence lodgingPriceAlertsDataPersistence, InterfaceC77553f interfaceC77553f, InterfaceC87968d interfaceC87968d, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(hotelInfoToolbarViewModel, stringSource, aBTestEvaluator, tnLEvaluator, iBaseUserStateManager, iFetchResources, infoSiteWidgetManager, phoneCallUtil, assetManager, loyaltyUtil, guestRatingFormatter, pointOfSaleSource, calendarRules, featureSource, namedDrawableFinder, iPOSInfoProvider, systemEventLogger, hotelTracking, appTestingStateSource, uDSDatePickerFactory, calendarTracking, (i14 & 2097152) != 0 ? null : stepIndicatorTracking, hotelConfig, productFlavourFeatureConfig, buildConfigProvider, currencyCodeProvider, userLoginStateChangeListener, userLoginClosedListener, snackbarProvider, interfaceC72640c0, newGrowthViewModel, growthMobileProvider, screenshotDetector, shareScreenshot, interfaceC84103o0, mesoEventCollectorDataSource, remoteLogger, pdpKeyComponents, packagesPDPKeyComponents, hotelPDPBannerHelper, hotelLauncher, payload, interfaceC79132l, shareBannerProvider, localeProvider, lodgingPriceAlertsDataPersistence, interfaceC77553f, interfaceC87968d);
    }
}
