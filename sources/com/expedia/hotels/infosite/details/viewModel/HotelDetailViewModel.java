package com.expedia.hotels.infosite.details.viewModel;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import bc2.LodgingStatusBarUiState;
import bg.InlineNotification;
import com.expedia.account.user.IUserStateManager;
import com.expedia.analytics.appsflyer.AppsFlyerTracking;
import com.expedia.analytics.legacy.carnival.CarnivalTracking;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.stepIndicator.StepIndicatorTracking;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.android.design.component.datepicker.CalendarTracking;
import com.expedia.android.design.component.datepicker.CustomDateTitleProvider;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.banner.UDSBannerWidgetViewModel;
import com.expedia.bookings.androidcommon.calendar.CalendarRules;
import com.expedia.bookings.androidcommon.calendar.UDSDatePickerFactory;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.navigation.HotelLauncher;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.screenshotdetector.ScreenshotDetector;
import com.expedia.bookings.androidcommon.socialshare.NewGrowthViewModel;
import com.expedia.bookings.androidcommon.socialshare.ShareBannerProvider;
import com.expedia.bookings.androidcommon.socialshare.providers.GrowthMobileProvider;
import com.expedia.bookings.androidcommon.socialshare.utils.ShareScreenshot;
import com.expedia.bookings.androidcommon.sponsoredcontent.MesoEventCollectorDataSource;
import com.expedia.bookings.androidcommon.stepIndicator.StepIndicatorResponseAdapter;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.Room;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.TravelerSelectionInfo;
import com.expedia.bookings.androidcommon.travelerselector.utils.HotelConfig;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.DeviceTypeProvider;
import com.expedia.bookings.androidcommon.utils.MapSettings;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.androidcommon.utils.PhoneCallUtil;
import com.expedia.bookings.androidcommon.utils.SnackbarProvider;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.ApiError;
import com.expedia.bookings.data.BaseHotelFilterOptions;
import com.expedia.bookings.data.LodgingType;
import com.expedia.bookings.data.hotels.Hotel;
import com.expedia.bookings.data.hotels.HotelFeeType;
import com.expedia.bookings.data.hotels.HotelFilterOptions;
import com.expedia.bookings.data.hotels.HotelOffersResponse;
import com.expedia.bookings.data.hotels.HotelRate;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.data.hotels.SearchOfferData;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.bookings.data.packages.PackagesErrorAction;
import com.expedia.bookings.data.packages.PackagesErrorData;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.extensions.HotelGraphQLInfoExtensionsKt;
import com.expedia.bookings.extensions.HotelGraphQLOfferExtensionsKt;
import com.expedia.bookings.extensions.HotelSearchParamsGraphQLExtensionsKt;
import com.expedia.bookings.extensions.ObservableExtensionsKt;
import com.expedia.bookings.extensions.ObserverExtensionsKt;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.lodging.LodgingPriceAlertsDataPersistence;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.platformfeatures.Money;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.data.utils.LocaleProvider;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.UserLoginClosedListener;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.services.stepIndicator.StepIndicatorRepository;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.GuestRatingFormatter;
import com.expedia.bookings.utils.LoyaltyUtil;
import com.expedia.bookings.utils.NetworkError;
import com.expedia.bookings.utils.RetrofitUtils;
import com.expedia.bookings.utils.currency.CurrencyCodeProvider;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatUtils;
import com.expedia.cars.utils.Logger;
import com.expedia.cars.utils.Navigation;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.extensions.HotelRateExtensionsKt;
import com.expedia.hotels.extensions.HotelSearchParamsExtensionKt;
import com.expedia.hotels.infosite.details.BaseHotelDetailViewModel;
import com.expedia.hotels.infosite.details.HotelOfferRequestErrorEvent;
import com.expedia.hotels.infosite.details.toolbar.HotelInfoToolbarViewModel;
import com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel;
import com.expedia.hotels.infosite.gallery.data.ImageDownloadStatus;
import com.expedia.hotels.infosite.performance.PackagesPDPKeyComponents;
import com.expedia.hotels.infosite.performance.PdpKeyComponents;
import com.expedia.hotels.infosite.pricebreakdown.PriceDetailData;
import com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager;
import com.expedia.hotels.tracking.HotelErrorTracking;
import com.expedia.hotels.tracking.HotelTracking;
import com.expedia.hotels.utils.GalleryAnalyticsName;
import com.expedia.hotels.utils.HotelAnalyticsEvent;
import com.expedia.hotels.utils.HotelCalendarDirections;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.expedia.hotels.utils.HotelEventsUtil;
import com.expedia.hotels.utils.HotelInfoManager;
import com.expedia.hotels.utils.HotelPDPBannerHelper;
import com.expedia.hotels.utils.HotelSearchManager;
import com.expedia.hotels.utils.HotelTravelerParamsUtilsKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.google.gson.C19427e;
import e30.AndroidMultiItemStepIndicatorQuery;
import fm2.ProductCarouselConfigState;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ke.Image;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmSuppressWildcards;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import ma.C46469e;
import md0.PropertySearchCriteriaInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import md0.xx1;
import nd3.EnumC54975x;
import nq1.CarouselImageTrackingData;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import p43.StepIndicatorData;
import p556qy.PropertySummaryQuery;
import sy.PropertyUnitCategorization;
import tj0.InterfaceC72640c0;
import vb2.InterfaceC77553f;
import vc2.PropertyGalleryAnalyticsData;
import vt3.C78331a;
import vt3.C78332b;
import wb2.InterfaceC79132l;
import ws3.AbstractC80849q;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.InterfaceC84103o0;
import zk2.InterfaceC87968d;
import zs3.InterfaceC88517g;

/* compiled from: HotelDetailViewModel.kt */
@Metadata(m122959d1 = {"\u0000ò\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B¾\u0004\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\b\b\u0001\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200\u0012\u000e\b\u0001\u00104\u001a\b\u0012\u0004\u0012\u00020302\u0012\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020705\u0012\u0006\u0010:\u001a\u000209\u0012\u0006\u0010<\u001a\u00020;\u0012\u0006\u0010>\u001a\u00020=\u0012\u0006\u0010@\u001a\u00020?\u0012\u0006\u0010B\u001a\u00020A\u0012\u0006\u0010D\u001a\u00020C\u0012$\b\u0001\u0010J\u001a\u001e\u0012\u0004\u0012\u00020F\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020H\u0012\u0006\u0012\u0004\u0018\u00010I\u0018\u00010G0E\u0012\n\b\u0002\u0010L\u001a\u0004\u0018\u00010K\u0012\n\b\u0002\u0010N\u001a\u0004\u0018\u00010M\u0012\u0006\u0010P\u001a\u00020O\u0012\u0006\u0010R\u001a\u00020Q\u0012\u0006\u0010T\u001a\u00020S\u0012\u0006\u0010V\u001a\u00020U\u0012\u0006\u0010X\u001a\u00020W\u0012\u0006\u0010Z\u001a\u00020Y\u0012\u0006\u0010\\\u001a\u00020[\u0012\u0006\u0010^\u001a\u00020]\u0012\u0006\u0010`\u001a\u00020_\u0012\u0006\u0010b\u001a\u00020a\u0012\u0006\u0010d\u001a\u00020c\u0012\u0006\u0010f\u001a\u00020e\u0012\u0006\u0010h\u001a\u00020g\u0012\u0006\u0010j\u001a\u00020i\u0012\u0006\u0010l\u001a\u00020k\u0012\u0006\u0010n\u001a\u00020m\u0012\u0006\u0010p\u001a\u00020o\u0012\u0006\u0010r\u001a\u00020q\u0012\u0006\u0010t\u001a\u00020s\u0012\u0006\u0010v\u001a\u00020u\u0012\u0006\u0010x\u001a\u00020w\u0012\b\b\u0001\u0010z\u001a\u00020y\u0012\u0006\u0010|\u001a\u00020{\u0012\u0006\u0010~\u001a\u00020}\u0012\u0007\u0010\u0080\u0001\u001a\u00020\u007f\u0012\b\u0010\u0082\u0001\u001a\u00030\u0081\u0001\u0012\b\u0010\u0084\u0001\u001a\u00030\u0083\u0001¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u001d\u0010\u008a\u0001\u001a\u00030\u0089\u00012\b\u0010\u0088\u0001\u001a\u00030\u0087\u0001H\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u001e\u0010\u008d\u0001\u001a\u00030\u0089\u00012\t\u0010\u008c\u0001\u001a\u0004\u0018\u00010HH\u0002¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u0013\u0010\u008f\u0001\u001a\u00030\u0089\u0001H\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u001d\u0010\u0093\u0001\u001a\u00030\u0089\u00012\b\u0010\u0092\u0001\u001a\u00030\u0091\u0001H\u0002¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J.\u0010\u0098\u0001\u001a\u00030\u0089\u00012\b\u0010\u0092\u0001\u001a\u00030\u0095\u00012\u000f\u0010\u0097\u0001\u001a\n\u0012\u0005\u0012\u00030\u0089\u00010\u0096\u0001H\u0002¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J$\u0010\u009a\u0001\u001a\u00030\u0089\u00012\u000f\u0010\u0097\u0001\u001a\n\u0012\u0005\u0012\u00030\u0089\u00010\u0096\u0001H\u0002¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J$\u0010\u009c\u0001\u001a\u00030\u0089\u00012\u000f\u0010\u0097\u0001\u001a\n\u0012\u0005\u0012\u00030\u0089\u00010\u0096\u0001H\u0002¢\u0006\u0006\b\u009c\u0001\u0010\u009b\u0001J\u001d\u0010\u009f\u0001\u001a\u00030\u0089\u00012\b\u0010\u009e\u0001\u001a\u00030\u009d\u0001H\u0002¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u001d\u0010£\u0001\u001a\u00030\u0089\u00012\b\u0010¢\u0001\u001a\u00030¡\u0001H\u0002¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u0013\u0010¦\u0001\u001a\u00030¥\u0001H\u0002¢\u0006\u0006\b¦\u0001\u0010§\u0001J\u001d\u0010«\u0001\u001a\u00030ª\u00012\b\u0010©\u0001\u001a\u00030¨\u0001H\u0002¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u0011\u0010\u00ad\u0001\u001a\u00030\u0089\u0001¢\u0006\u0006\b\u00ad\u0001\u0010\u0090\u0001JI\u0010¶\u0001\u001a\u00030\u0089\u00012\b\u0010¯\u0001\u001a\u00030®\u00012\u0007\u0010°\u0001\u001a\u00020H2\t\u0010±\u0001\u001a\u0004\u0018\u00010H2\n\u0010³\u0001\u001a\u0005\u0018\u00010²\u00012\f\b\u0002\u0010µ\u0001\u001a\u0005\u0018\u00010´\u0001¢\u0006\u0006\b¶\u0001\u0010·\u0001JI\u0010¸\u0001\u001a\u00030\u0089\u00012\b\u0010¯\u0001\u001a\u00030®\u00012\u0007\u0010°\u0001\u001a\u00020H2\t\u0010±\u0001\u001a\u0004\u0018\u00010H2\n\u0010³\u0001\u001a\u0005\u0018\u00010²\u00012\f\b\u0002\u0010µ\u0001\u001a\u0005\u0018\u00010´\u0001¢\u0006\u0006\b¸\u0001\u0010·\u0001J0\u0010¹\u0001\u001a\u00030\u0089\u00012\b\u0010¯\u0001\u001a\u00030®\u00012\u0007\u0010°\u0001\u001a\u00020H2\n\u0010³\u0001\u001a\u0005\u0018\u00010²\u0001¢\u0006\u0006\b¹\u0001\u0010º\u0001J)\u0010¾\u0001\u001a\u00030\u0089\u00012\n\u0010¼\u0001\u001a\u0005\u0018\u00010»\u00012\n\u0010½\u0001\u001a\u0005\u0018\u00010»\u0001¢\u0006\u0006\b¾\u0001\u0010¿\u0001J\u001b\u0010Â\u0001\u001a\u00030\u0089\u00012\b\u0010Á\u0001\u001a\u00030À\u0001¢\u0006\u0006\bÂ\u0001\u0010Ã\u0001J\u0011\u0010Ä\u0001\u001a\u00030\u0089\u0001¢\u0006\u0006\bÄ\u0001\u0010\u0090\u0001J\u0013\u0010Å\u0001\u001a\u00030\u0089\u0001H\u0016¢\u0006\u0006\bÅ\u0001\u0010\u0090\u0001J\u0013\u0010Æ\u0001\u001a\u00030\u0089\u0001H\u0016¢\u0006\u0006\bÆ\u0001\u0010\u0090\u0001J\u001d\u0010É\u0001\u001a\u00030\u0089\u00012\b\u0010È\u0001\u001a\u00030Ç\u0001H\u0014¢\u0006\u0006\bÉ\u0001\u0010Ê\u0001J\u001d\u0010Í\u0001\u001a\u00030\u0089\u00012\b\u0010Ì\u0001\u001a\u00030Ë\u0001H\u0016¢\u0006\u0006\bÍ\u0001\u0010Î\u0001J\u001d\u0010Ï\u0001\u001a\u00030\u0089\u00012\b\u0010Ì\u0001\u001a\u00030Ë\u0001H\u0016¢\u0006\u0006\bÏ\u0001\u0010Î\u0001J'\u0010Ñ\u0001\u001a\u00030\u0089\u00012\b\u0010Ð\u0001\u001a\u00030\u0087\u00012\b\u0010È\u0001\u001a\u00030Ç\u0001H\u0007¢\u0006\u0006\bÑ\u0001\u0010Ò\u0001J\u001d\u0010Ô\u0001\u001a\u00030\u0089\u00012\b\u0010\u0092\u0001\u001a\u00030Ó\u0001H\u0016¢\u0006\u0006\bÔ\u0001\u0010Õ\u0001J\u001d\u0010Ö\u0001\u001a\u00030\u0089\u00012\b\u0010\u0092\u0001\u001a\u00030Ó\u0001H\u0016¢\u0006\u0006\bÖ\u0001\u0010Õ\u0001J\u001d\u0010Ù\u0001\u001a\u00030\u0089\u00012\b\u0010Ø\u0001\u001a\u00030×\u0001H\u0016¢\u0006\u0006\bÙ\u0001\u0010Ú\u0001J\u0013\u0010Û\u0001\u001a\u00030\u0089\u0001H\u0016¢\u0006\u0006\bÛ\u0001\u0010\u0090\u0001J\u0013\u0010Ü\u0001\u001a\u00030\u0089\u0001H\u0016¢\u0006\u0006\bÜ\u0001\u0010\u0090\u0001J\u0013\u0010Ý\u0001\u001a\u00030\u0089\u0001H\u0016¢\u0006\u0006\bÝ\u0001\u0010\u0090\u0001J\u0013\u0010Þ\u0001\u001a\u00030\u009d\u0001H\u0016¢\u0006\u0006\bÞ\u0001\u0010ß\u0001J\u0012\u0010à\u0001\u001a\u00020HH\u0016¢\u0006\u0006\bà\u0001\u0010á\u0001J\u0013\u0010â\u0001\u001a\u00030\u0087\u0001H\u0016¢\u0006\u0006\bâ\u0001\u0010ã\u0001J\u0013\u0010ä\u0001\u001a\u00030\u0087\u0001H\u0016¢\u0006\u0006\bä\u0001\u0010ã\u0001J\u001d\u0010ç\u0001\u001a\u00030\u0089\u00012\b\u0010æ\u0001\u001a\u00030å\u0001H\u0016¢\u0006\u0006\bç\u0001\u0010è\u0001J\u001d\u0010é\u0001\u001a\u00030\u0089\u00012\b\u0010æ\u0001\u001a\u00030å\u0001H\u0016¢\u0006\u0006\bé\u0001\u0010è\u0001J\u001d\u0010ê\u0001\u001a\u00030\u0087\u00012\b\u0010æ\u0001\u001a\u00030å\u0001H\u0016¢\u0006\u0006\bê\u0001\u0010ë\u0001J\u0013\u0010ì\u0001\u001a\u00030\u0087\u0001H\u0016¢\u0006\u0006\bì\u0001\u0010ã\u0001J\u0012\u0010í\u0001\u001a\u00020HH\u0016¢\u0006\u0006\bí\u0001\u0010á\u0001J\u0013\u0010î\u0001\u001a\u00030\u0087\u0001H\u0016¢\u0006\u0006\bî\u0001\u0010ã\u0001J\u0012\u0010ï\u0001\u001a\u00020HH\u0016¢\u0006\u0006\bï\u0001\u0010á\u0001J\u001d\u0010ñ\u0001\u001a\u00030\u0089\u00012\b\u0010ð\u0001\u001a\u00030\u0087\u0001H\u0016¢\u0006\u0006\bñ\u0001\u0010\u008b\u0001J\u0013\u0010ò\u0001\u001a\u00030\u0089\u0001H\u0016¢\u0006\u0006\bò\u0001\u0010\u0090\u0001J\u0013\u0010ó\u0001\u001a\u00030\u0089\u0001H\u0016¢\u0006\u0006\bó\u0001\u0010\u0090\u0001J\u0013\u0010ô\u0001\u001a\u00030\u0089\u0001H\u0016¢\u0006\u0006\bô\u0001\u0010\u0090\u0001J\u0013\u0010ö\u0001\u001a\u00030õ\u0001H\u0016¢\u0006\u0006\bö\u0001\u0010÷\u0001J\u0013\u0010ø\u0001\u001a\u00030\u0089\u0001H\u0016¢\u0006\u0006\bø\u0001\u0010\u0090\u0001J\u0013\u0010ù\u0001\u001a\u00030\u0089\u0001H\u0016¢\u0006\u0006\bù\u0001\u0010\u0090\u0001J\u0013\u0010ú\u0001\u001a\u00030\u0089\u0001H\u0016¢\u0006\u0006\bú\u0001\u0010\u0090\u0001J\u0013\u0010û\u0001\u001a\u00030\u0089\u0001H\u0016¢\u0006\u0006\bû\u0001\u0010\u0090\u0001J\u0013\u0010ü\u0001\u001a\u00030\u0089\u0001H\u0016¢\u0006\u0006\bü\u0001\u0010\u0090\u0001J\u0013\u0010ý\u0001\u001a\u00030\u0089\u0001H\u0016¢\u0006\u0006\bý\u0001\u0010\u0090\u0001J\u0013\u0010þ\u0001\u001a\u00030\u0089\u0001H\u0016¢\u0006\u0006\bþ\u0001\u0010\u0090\u0001J\u0013\u0010ÿ\u0001\u001a\u00030\u0089\u0001H\u0016¢\u0006\u0006\bÿ\u0001\u0010\u0090\u0001J\u001d\u0010\u0081\u0002\u001a\u00030\u0089\u00012\b\u0010\u0080\u0002\u001a\u00030\u0087\u0001H\u0016¢\u0006\u0006\b\u0081\u0002\u0010\u008b\u0001J\u0013\u0010\u0082\u0002\u001a\u00030\u0089\u0001H\u0016¢\u0006\u0006\b\u0082\u0002\u0010\u0090\u0001J\u001f\u0010\u0085\u0002\u001a\u00030\u0089\u00012\n\u0010\u0084\u0002\u001a\u0005\u0018\u00010\u0083\u0002H\u0016¢\u0006\u0006\b\u0085\u0002\u0010\u0086\u0002J\u0014\u0010\u0087\u0002\u001a\u0004\u0018\u000107H\u0016¢\u0006\u0006\b\u0087\u0002\u0010\u0088\u0002J\u0013\u0010\u0089\u0002\u001a\u00030\u0087\u0001H\u0016¢\u0006\u0006\b\u0089\u0002\u0010ã\u0001J\u001f\u0010\u008a\u0002\u001a\u00030\u0087\u00012\n\u0010æ\u0001\u001a\u0005\u0018\u00010å\u0001H\u0016¢\u0006\u0006\b\u008a\u0002\u0010ë\u0001J\u001e\u0010\u008b\u0002\u001a\u00020H2\n\u0010æ\u0001\u001a\u0005\u0018\u00010å\u0001H\u0016¢\u0006\u0006\b\u008b\u0002\u0010\u008c\u0002J\u0012\u0010\u008d\u0002\u001a\u00020HH\u0016¢\u0006\u0006\b\u008d\u0002\u0010á\u0001J\u001d\u0010\u008f\u0002\u001a\u00030\u0087\u00012\b\u0010\u008e\u0002\u001a\u00030\u0087\u0001H\u0016¢\u0006\u0006\b\u008f\u0002\u0010\u0090\u0002J\u0013\u0010\u0091\u0002\u001a\u00030\u009d\u0001H\u0016¢\u0006\u0006\b\u0091\u0002\u0010ß\u0001J\u0013\u0010\u0092\u0002\u001a\u00030\u0087\u0001H\u0016¢\u0006\u0006\b\u0092\u0002\u0010ã\u0001J\u0013\u0010\u0093\u0002\u001a\u00030\u0087\u0001H\u0016¢\u0006\u0006\b\u0093\u0002\u0010ã\u0001J+\u0010\u0097\u0002\u001a\u00030\u0089\u00012\u0016\u0010\u0096\u0002\u001a\u0011\u0012\u0005\u0012\u00030\u0095\u0002\u0012\u0005\u0012\u00030\u0087\u00010\u0094\u0002H\u0016¢\u0006\u0006\b\u0097\u0002\u0010\u0098\u0002J5\u0010\u009a\u0002\u001a\u00030\u0089\u00012\n\u0010¼\u0001\u001a\u0005\u0018\u00010»\u00012\n\u0010½\u0001\u001a\u0005\u0018\u00010»\u00012\b\u0010\u0099\u0002\u001a\u00030\u0087\u0001H\u0016¢\u0006\u0006\b\u009a\u0002\u0010\u009b\u0002J\u001d\u0010\u009c\u0002\u001a\u00030\u0089\u00012\b\u0010Á\u0001\u001a\u00030À\u0001H\u0016¢\u0006\u0006\b\u009c\u0002\u0010Ã\u0001J\u0012\u0010\u009d\u0002\u001a\u00020AH\u0016¢\u0006\u0006\b\u009d\u0002\u0010\u009e\u0002J\u0013\u0010\u009f\u0002\u001a\u00030\u0087\u0001H\u0016¢\u0006\u0006\b\u009f\u0002\u0010ã\u0001J'\u0010¡\u0002\u001a\u00030\u0089\u00012\b\u0010\u009e\u0001\u001a\u00030\u009d\u00012\b\u0010 \u0002\u001a\u00030\u0087\u0001H\u0016¢\u0006\u0006\b¡\u0002\u0010¢\u0002J\u001d\u0010¤\u0002\u001a\u00030\u0089\u00012\b\u0010£\u0002\u001a\u00030\u009d\u0001H\u0016¢\u0006\u0006\b¤\u0002\u0010 \u0001J\u001d\u0010¦\u0002\u001a\u00030\u0089\u00012\b\u0010¥\u0002\u001a\u00030\u0087\u0001H\u0016¢\u0006\u0006\b¦\u0002\u0010\u008b\u0001J\u001c\u0010¨\u0002\u001a\u00030\u0089\u00012\u0007\u0010§\u0002\u001a\u00020HH\u0016¢\u0006\u0006\b¨\u0002\u0010\u008e\u0001J\u001d\u0010©\u0002\u001a\u00030\u0089\u00012\b\u0010©\u0001\u001a\u00030¨\u0001H\u0016¢\u0006\u0006\b©\u0002\u0010ª\u0002J\u0013\u0010¬\u0002\u001a\u00030«\u0002H\u0016¢\u0006\u0006\b¬\u0002\u0010\u00ad\u0002J&\u0010±\u0002\u001a\u00030\u0089\u00012\u0007\u0010®\u0002\u001a\u00020H2\b\u0010°\u0002\u001a\u00030¯\u0002H\u0016¢\u0006\u0006\b±\u0002\u0010²\u0002J'\u0010·\u0002\u001a\u00030\u0089\u00012\b\u0010´\u0002\u001a\u00030³\u00022\b\u0010©\u0001\u001a\u00030¨\u0001H\u0000¢\u0006\u0006\bµ\u0002\u0010¶\u0002JD\u0010¼\u0002\u001a\u00030\u0089\u00012\b\u0010©\u0001\u001a\u00030¨\u00012\u001b\u0010¹\u0002\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020H0\u0094\u00020¸\u00022\b\u0010´\u0002\u001a\u00030³\u0002H\u0000¢\u0006\u0006\bº\u0002\u0010»\u0002J*\u0010Ã\u0002\u001a\u00030À\u00022\t\u0010½\u0002\u001a\u0004\u0018\u00010H2\n\u0010¿\u0002\u001a\u0005\u0018\u00010¾\u0002H\u0000¢\u0006\u0006\bÁ\u0002\u0010Â\u0002J'\u0010Ç\u0002\u001a\u00030Ä\u00022\b\u0010´\u0002\u001a\u00030³\u00022\b\u0010©\u0001\u001a\u00030¨\u0001H\u0000¢\u0006\u0006\bÅ\u0002\u0010Æ\u0002J\u001c\u0010Ì\u0002\u001a\u00020H2\b\u0010É\u0002\u001a\u00030È\u0002H\u0000¢\u0006\u0006\bÊ\u0002\u0010Ë\u0002J\u001d\u0010Ð\u0002\u001a\u00030³\u00022\b\u0010Í\u0002\u001a\u00030È\u0002H\u0000¢\u0006\u0006\bÎ\u0002\u0010Ï\u0002R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010Ñ\u0002R\u001a\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\u000f\n\u0005\b\u001b\u0010Ò\u0002\u001a\u0006\bÓ\u0002\u0010Ô\u0002R\u0015\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001d\u0010Õ\u0002R\u0015\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001f\u0010Ö\u0002R\u0015\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b!\u0010×\u0002R\u0015\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b#\u0010Ø\u0002R\u0015\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b%\u0010Ù\u0002R\u0015\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b'\u0010Ú\u0002R\u0015\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b)\u0010Û\u0002R\u0015\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b+\u0010Ü\u0002R\u001d\u0010-\u001a\u00020,8\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b-\u0010Ý\u0002\u001a\u0006\bÞ\u0002\u0010ß\u0002R\u001a\u00101\u001a\u0002008\u0006¢\u0006\u000f\n\u0005\b1\u0010à\u0002\u001a\u0006\bá\u0002\u0010â\u0002R\u001b\u00104\u001a\b\u0012\u0004\u0012\u000203028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b4\u0010ã\u0002R!\u00108\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u000207058\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b8\u0010ä\u0002R\u0015\u0010:\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b:\u0010å\u0002R\u0015\u0010<\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b<\u0010æ\u0002R\u0015\u0010B\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bB\u0010ç\u0002R1\u0010J\u001a\u001e\u0012\u0004\u0012\u00020F\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020H\u0012\u0006\u0012\u0004\u0018\u00010I\u0018\u00010G0E8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bJ\u0010è\u0002R\u0017\u0010L\u001a\u0004\u0018\u00010K8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bL\u0010é\u0002R\u0015\u0010R\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bR\u0010ê\u0002R\u0015\u0010|\u001a\u00020{8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b|\u0010ë\u0002R\u001a\u0010ì\u0002\u001a\u00030\u009d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0002\u0010í\u0002R)\u0010ð\u0002\u001a\u0014\u0012\u000f\u0012\r ï\u0002*\u0005\u0018\u00010¡\u00010¡\u00010î\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bð\u0002\u0010ñ\u0002R\u001f\u0010ô\u0002\u001a\n\u0012\u0005\u0012\u00030ó\u00020ò\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bô\u0002\u0010õ\u0002R\u001f\u0010÷\u0002\u001a\n\u0012\u0005\u0012\u00030ö\u00020ò\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b÷\u0002\u0010õ\u0002R)\u0010ø\u0002\u001a\u0014\u0012\u000f\u0012\r ï\u0002*\u0005\u0018\u00010\u0089\u00010\u0089\u00010î\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bø\u0002\u0010ñ\u0002R)\u0010ú\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010ù\u00020ò\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bú\u0002\u0010õ\u0002\u001a\u0006\bû\u0002\u0010ü\u0002R \u0010ý\u0002\u001a\u00030\u0087\u00018\u0016X\u0096D¢\u0006\u0010\n\u0006\bý\u0002\u0010þ\u0002\u001a\u0006\bÿ\u0002\u0010ã\u0001R \u0010\u0080\u0003\u001a\u00030\u0087\u00018\u0016X\u0096D¢\u0006\u0010\n\u0006\b\u0080\u0003\u0010þ\u0002\u001a\u0006\b\u0081\u0003\u0010ã\u0001R \u0010\u0082\u0003\u001a\u00030\u0087\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0082\u0003\u0010þ\u0002\u001a\u0006\b\u0082\u0003\u0010ã\u0001R \u0010\u0083\u0003\u001a\u00030\u0087\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0083\u0003\u0010þ\u0002\u001a\u0006\b\u0083\u0003\u0010ã\u0001R \u0010\u0084\u0003\u001a\u00030\u0087\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0084\u0003\u0010þ\u0002\u001a\u0006\b\u0084\u0003\u0010ã\u0001R-\u0010\u0085\u0003\u001a\u0013\u0012\u000f\u0012\r ï\u0002*\u0005\u0018\u00010\u0089\u00010\u0089\u0001028\u0006¢\u0006\u0010\n\u0006\b\u0085\u0003\u0010ã\u0002\u001a\u0006\b\u0086\u0003\u0010\u0087\u0003R-\u0010\u0088\u0003\u001a\u0013\u0012\u000f\u0012\r ï\u0002*\u0005\u0018\u00010\u0089\u00010\u0089\u0001028\u0006¢\u0006\u0010\n\u0006\b\u0088\u0003\u0010ã\u0002\u001a\u0006\b\u0089\u0003\u0010\u0087\u0003R-\u0010\u008a\u0003\u001a\u0013\u0012\u000f\u0012\r ï\u0002*\u0005\u0018\u00010\u0089\u00010\u0089\u0001028\u0006¢\u0006\u0010\n\u0006\b\u008a\u0003\u0010ã\u0002\u001a\u0006\b\u008b\u0003\u0010\u0087\u0003R-\u0010\u008c\u0003\u001a\u0013\u0012\u000f\u0012\r ï\u0002*\u0005\u0018\u00010\u0089\u00010\u0089\u0001028\u0006¢\u0006\u0010\n\u0006\b\u008c\u0003\u0010ã\u0002\u001a\u0006\b\u008d\u0003\u0010\u0087\u0003Re\u0010\u008e\u0003\u001aK\u0012G\u0012E\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0089\u00010\u0096\u0001\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0089\u00010\u0096\u0001 ï\u0002*!\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0089\u00010\u0096\u0001\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0089\u00010\u0096\u0001\u0018\u00010\u0094\u00020\u0094\u0002028\u0006¢\u0006\u0010\n\u0006\b\u008e\u0003\u0010ã\u0002\u001a\u0006\b\u008f\u0003\u0010\u0087\u0003Re\u0010\u0090\u0003\u001aK\u0012G\u0012E\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0089\u00010\u0096\u0001\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0089\u00010\u0096\u0001 ï\u0002*!\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0089\u00010\u0096\u0001\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0089\u00010\u0096\u0001\u0018\u00010\u0094\u00020\u0094\u0002028\u0006¢\u0006\u0010\n\u0006\b\u0090\u0003\u0010ã\u0002\u001a\u0006\b\u0091\u0003\u0010\u0087\u0003R*\u0010\u0092\u0003\u001a\u00030\u0087\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0092\u0003\u0010þ\u0002\u001a\u0006\b\u0093\u0003\u0010ã\u0001\"\u0006\b\u0094\u0003\u0010\u008b\u0001R0\u0010\u0096\u0003\u001a\u0005\u0018\u00010®\u00012\n\u0010\u0095\u0003\u001a\u0005\u0018\u00010®\u00018\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u0096\u0003\u0010\u0097\u0003\u001a\u0006\b\u0098\u0003\u0010\u0099\u0003R\u001a\u0010\u009a\u0003\u001a\u00030\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0003\u0010þ\u0002R\u001c\u0010\u009b\u0003\u001a\u0005\u0018\u00010®\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0003\u0010\u0097\u0003R2\u0010\u009d\u0003\u001a\u00030\u009c\u00038\u0006@\u0006X\u0087\u000e¢\u0006 \n\u0006\b\u009d\u0003\u0010\u009e\u0003\u0012\u0006\b£\u0003\u0010\u0090\u0001\u001a\u0006\b\u009f\u0003\u0010 \u0003\"\u0006\b¡\u0003\u0010¢\u0003R,\u0010¥\u0003\u001a\u0005\u0018\u00010¤\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¥\u0003\u0010¦\u0003\u001a\u0006\b§\u0003\u0010¨\u0003\"\u0006\b©\u0003\u0010ª\u0003R*\u0010¬\u0003\u001a\u00030«\u00038\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¬\u0003\u0010\u00ad\u0003\u001a\u0006\b®\u0003\u0010¯\u0003\"\u0006\b°\u0003\u0010±\u0003R\u0018\u0010³\u0003\u001a\u00030²\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0003\u0010´\u0003R*\u0010¶\u0003\u001a\u00030µ\u00038\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¶\u0003\u0010·\u0003\u001a\u0006\b¸\u0003\u0010¹\u0003\"\u0006\bº\u0003\u0010»\u0003R)\u0010¾\u0003\u001a\u0014\u0012\u0004\u0012\u00020H0¼\u0003j\t\u0012\u0004\u0012\u00020H`½\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¾\u0003\u0010¿\u0003R)\u0010À\u0003\u001a\u0014\u0012\u0004\u0012\u00020H0¼\u0003j\t\u0012\u0004\u0012\u00020H`½\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÀ\u0003\u0010¿\u0003R)\u0010Á\u0003\u001a\u0014\u0012\u0004\u0012\u00020H0¼\u0003j\t\u0012\u0004\u0012\u00020H`½\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÁ\u0003\u0010¿\u0003R$\u0010Â\u0003\u001a\n\u0012\u0005\u0012\u00030\u0089\u00010\u0096\u00018\u0006¢\u0006\u0010\n\u0006\bÂ\u0003\u0010Ã\u0003\u001a\u0006\bÄ\u0003\u0010Å\u0003R\u0018\u0010Æ\u0003\u001a\u00030\u0087\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÆ\u0003\u0010ã\u0001R\u0018\u0010Ç\u0003\u001a\u00030\u0087\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÇ\u0003\u0010ã\u0001R\u001f\u0010Ë\u0003\u001a\n\u0012\u0005\u0012\u00030ó\u00020È\u00038VX\u0096\u0004¢\u0006\b\u001a\u0006\bÉ\u0003\u0010Ê\u0003R\u001f\u0010Í\u0003\u001a\n\u0012\u0005\u0012\u00030ö\u00020È\u00038VX\u0096\u0004¢\u0006\b\u001a\u0006\bÌ\u0003\u0010Ê\u0003R\u001f\u0010Ñ\u0003\u001a\n\u0012\u0005\u0012\u00030¡\u00010Î\u00038VX\u0096\u0004¢\u0006\b\u001a\u0006\bÏ\u0003\u0010Ð\u0003R\u001f\u0010Ó\u0003\u001a\n\u0012\u0005\u0012\u00030\u0089\u00010Î\u00038VX\u0096\u0004¢\u0006\b\u001a\u0006\bÒ\u0003\u0010Ð\u0003R\u0017\u0010Õ\u0003\u001a\u00020H8VX\u0096\u0004¢\u0006\b\u001a\u0006\bÔ\u0003\u0010á\u0001R\u0018\u0010Ö\u0003\u001a\u00030\u0087\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÖ\u0003\u0010ã\u0001¨\u0006×\u0003"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/viewModel/HotelDetailViewModel;", "Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "brandNameSource", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/bookings/androidcommon/utils/PhoneCallUtil;", "phoneCallUtilImpl", "Landroid/content/res/AssetManager;", "assetManager", "Lcom/expedia/bookings/utils/LoyaltyUtil;", "loyaltyUtil", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "resourceSource", "Lcom/expedia/hotels/infosite/details/toolbar/HotelInfoToolbarViewModel;", "hotelInfoToolbarViewModel", "Lcom/expedia/hotels/utils/HotelCalendarDirections;", "hotelCalendarDirections", "Lcom/expedia/hotels/infosite/widgetManager/InfoSiteWidgetManager;", "infoSiteWidgetManager", "Lcom/expedia/hotels/utils/HotelInfoManager;", "hotelInfoManager", "Lcom/expedia/hotels/utils/HotelSearchManager;", "hotelSearchManager", "Lcom/expedia/hotels/tracking/HotelErrorTracking;", "errorTracking", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "calendarRules", "Lcom/expedia/analytics/legacy/carnival/CarnivalTracking;", "carnivalTracking", "Lcom/expedia/analytics/appsflyer/AppsFlyerTracking;", "appsFlyerTracking", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lcom/expedia/bookings/features/FeatureSource;", "featureSource", "Lcom/expedia/hotels/tracking/HotelTracking;", "hotelTracking", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "namedDrawableFinder", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "posInfoProvider", "Lvt3/b;", "Lcom/expedia/hotels/infosite/pricebreakdown/PriceDetailData;", "roomOptionSelectedSubject", "Lkotlin/Function1;", "Lbg/a;", "Lcom/expedia/bookings/androidcommon/banner/UDSBannerWidgetViewModel;", "udsBannerWidgetViewModelFactory", "Lcom/expedia/bookings/services/stepIndicator/StepIndicatorRepository;", "stepIndicatorRepository", "Lcom/expedia/bookings/androidcommon/stepIndicator/StepIndicatorResponseAdapter;", "stepIndicatorAdapter", "Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "appTestingStateSource", "Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactory;", "udsDatePickerFactory", "Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;", "customDateTitleProvider", "Lcom/expedia/android/design/component/datepicker/CalendarTracking;", "calendarTracking", "", "Lcom/expedia/analytics/tracking/uisPrime/Component;", "", "", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "extensionProvider", "Lcom/expedia/analytics/tracking/stepIndicator/StepIndicatorTracking;", "stepIndicatorTracking", "Lcom/expedia/bookings/androidcommon/travelerselector/utils/HotelConfig;", "hotelConfig", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "productFlavourFeatureConfig", "Lcom/expedia/bookings/utils/GuestRatingFormatter;", "guestRatingFormatter", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "Lcom/expedia/bookings/utils/currency/CurrencyCodeProvider;", "currencyCodeProvider", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/bookings/platformfeatures/user/UserLoginClosedListener;", "userLoginStateCloseListener", "Lcom/expedia/bookings/androidcommon/utils/SnackbarProvider;", "snackBarProvider", "Ltj0/c0;", "rumTrackerProvider", "Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;", "growthViewModel", "Lcom/expedia/bookings/androidcommon/socialshare/providers/GrowthMobileProvider;", "growthMobileProvider", "Lcom/expedia/bookings/androidcommon/screenshotdetector/ScreenshotDetector;", "screenshotDetector", "Lcom/expedia/bookings/androidcommon/socialshare/utils/ShareScreenshot;", "shareScreenshot", "Lxv3/o0;", "coroutineScope", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;", "mesoEventCollectorDataSource", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "remoteLogger", "Lcom/expedia/hotels/infosite/performance/PdpKeyComponents;", "pdpKeyComponents", "Lcom/expedia/hotels/infosite/performance/PackagesPDPKeyComponents;", "packagesPDPKeyComponents", "Lcom/expedia/hotels/utils/HotelPDPBannerHelper;", "hotelPDPBannerHelper", "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "hotelLauncher", "Lwb2/l;", "lodgingPriceAlertsViewModel", "Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider;", "shareBannerProvider", "Lcom/expedia/bookings/androidcommon/utils/DeviceTypeProvider;", "deviceTypeProvider", "Lcom/expedia/bookings/platformfeatures/data/utils/LocaleProvider;", "localeProvider", "Lcom/expedia/bookings/lodging/LodgingPriceAlertsDataPersistence;", "lodgingPricesAlertsDataPersistence", "Lvb2/f;", "lodgingPriceAlertsActionHandler", "Lzk2/d;", "permissionRequesterHandler", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/androidcommon/utils/PhoneCallUtil;Landroid/content/res/AssetManager;Lcom/expedia/bookings/utils/LoyaltyUtil;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;Lcom/expedia/hotels/infosite/details/toolbar/HotelInfoToolbarViewModel;Lcom/expedia/hotels/utils/HotelCalendarDirections;Lcom/expedia/hotels/infosite/widgetManager/InfoSiteWidgetManager;Lcom/expedia/hotels/utils/HotelInfoManager;Lcom/expedia/hotels/utils/HotelSearchManager;Lcom/expedia/hotels/tracking/HotelErrorTracking;Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;Lcom/expedia/analytics/legacy/carnival/CarnivalTracking;Lcom/expedia/analytics/appsflyer/AppsFlyerTracking;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/features/FeatureSource;Lcom/expedia/hotels/tracking/HotelTracking;Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;Lvt3/b;Lkotlin/jvm/functions/Function1;Lcom/expedia/bookings/services/stepIndicator/StepIndicatorRepository;Lcom/expedia/bookings/androidcommon/stepIndicator/StepIndicatorResponseAdapter;Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactory;Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;Lcom/expedia/android/design/component/datepicker/CalendarTracking;Ljava/util/Map;Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;Lcom/expedia/analytics/tracking/stepIndicator/StepIndicatorTracking;Lcom/expedia/bookings/androidcommon/travelerselector/utils/HotelConfig;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;Lcom/expedia/bookings/utils/GuestRatingFormatter;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Lcom/expedia/bookings/utils/currency/CurrencyCodeProvider;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/bookings/platformfeatures/user/UserLoginClosedListener;Lcom/expedia/bookings/androidcommon/utils/SnackbarProvider;Ltj0/c0;Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;Lcom/expedia/bookings/androidcommon/socialshare/providers/GrowthMobileProvider;Lcom/expedia/bookings/androidcommon/screenshotdetector/ScreenshotDetector;Lcom/expedia/bookings/androidcommon/socialshare/utils/ShareScreenshot;Lxv3/o0;Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;Lcom/expedia/android/foundation/remotelogger/RemoteLogger;Lcom/expedia/hotels/infosite/performance/PdpKeyComponents;Lcom/expedia/hotels/infosite/performance/PackagesPDPKeyComponents;Lcom/expedia/hotels/utils/HotelPDPBannerHelper;Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;Lwb2/l;Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider;Lcom/expedia/bookings/androidcommon/utils/DeviceTypeProvider;Lcom/expedia/bookings/platformfeatures/data/utils/LocaleProvider;Lcom/expedia/bookings/lodging/LodgingPriceAlertsDataPersistence;Lvb2/f;Lzk2/d;)V", "", "isMESOAd", "", "updateIsMESOAdOnCarousel", "(Z)V", GrowthMobileProviderImpl.MESSAGE, "onAbsSharedUIPropertyOfferFallbackError", "(Ljava/lang/String;)V", "registerErrorSubscriptions", "()V", "Lcom/expedia/bookings/data/ApiError;", "error", "handleApiError", "(Lcom/expedia/bookings/data/ApiError;)V", "Lcom/expedia/bookings/utils/NetworkError;", "Lkotlin/Function0;", "retryFun", "handleRetrofitError", "(Lcom/expedia/bookings/utils/NetworkError;Lkotlin/jvm/functions/Function0;)V", "handleNoInternet", "(Lkotlin/jvm/functions/Function0;)V", "handleTimeOut", "", "scrollPx", "updateCarouselScrollPosition", "(I)V", "Lnd3/x;", "type", "updateLodgingToolbarType", "(Lnd3/x;)V", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "getPageIdentityTrackingObject", "()Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "Lvc2/b;", "propertyGalleryAnalyticsData", "Lcom/expedia/hotels/utils/GalleryAnalyticsName;", "getGalleryName", "(Lvc2/b;)Lcom/expedia/hotels/utils/GalleryAnalyticsName;", "refresh", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", Navigation.CAR_SEARCH_PARAMS, "hotelId", "referrer", "Lcom/expedia/bookings/data/hotels/HotelFeeType;", "hotelFeeType", "Lcom/expedia/bookings/data/hotels/SearchOfferData;", "searchOfferData", "fetchOffers", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/hotels/HotelFeeType;Lcom/expedia/bookings/data/hotels/SearchOfferData;)V", "fetchOffersOnOneKeyToggleStateChange", "fetchDatelessInfo", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;Ljava/lang/String;Lcom/expedia/bookings/data/hotels/HotelFeeType;)V", "Lorg/joda/time/LocalDate;", "newStartDate", "newEndDate", "changeDates", "(Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;)V", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectionInfo;", "travelerSelectionInfo", "changeTravelers", "(Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectionInfo;)V", "makeStepIndicatorCall", "onDestroy", "onOneLoyaltyPointsToggle", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse;", "offerResponse", "offerReturned", "(Lcom/expedia/bookings/data/hotels/HotelOffersResponse;)V", "Lsy/np;", "propertyUnit", "onAbsSharedUICompleted", "(Lsy/np;)V", "onAbsSharedUIFallback", "absInSharedUI", "updatePropertyOffer", "(ZLcom/expedia/bookings/data/hotels/HotelOffersResponse;)V", "", "onAbsSharedUIPropertyOfferError", "(Ljava/lang/Throwable;)V", "onSharedUIPropertySummaryError", "Lqy/s$c;", "propertyInfo", "onSharedUIPropertySummarySuccess", "(Lqy/s$c;)V", "goToSignIn", "goToSignUp", "trackSharedUIPDPMapExposure", "relevantContentBucketValue", "()I", "pricePerDescriptor", "()Ljava/lang/String;", "shouldDisplayDetailedPricePerDescription", "()Z", "shouldDisplayPriceIncludesTaxMessage", "Lcom/expedia/bookings/data/hotels/HotelRate;", "rate", "getLobPriceObservable", "(Lcom/expedia/bookings/data/hotels/HotelRate;)V", "getLOBTotalPriceStream", "showPriceMessages", "(Lcom/expedia/bookings/data/hotels/HotelRate;)Z", "showFeeType", "getFeeTypeText", "showFeesIncludedNotIncluded", "getResortFeeText", "isRoomSoldOut", "trackHotelDetailLoad", "trackHotelPdpRendered", "trackAllAmenitiesClick", "trackCleanlinessSeeAllClick", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "getLOB", "()Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "trackHotelResortFeeInfoClick", "trackHotelRenovationInfoClick", "trackHotelDetailBookPhoneClick", "trackHotelRoomDetailsClick", "trackHotelDetailSelectRoomClick", "trackHotelViewBookClick", "trackHotelDetailMapViewClick", "trackHotelDetailMapPinClick", "isRoomDetails", "trackHotelDetailGalleryClick", "trackHotelDetailRoomGalleryClick", "Lcom/expedia/hotels/infosite/gallery/data/ImageDownloadStatus;", "it", "trackImageLoadLatency", "(Lcom/expedia/hotels/infosite/gallery/data/ImageDownloadStatus;)V", "getProhibitionMessagingViewModel", "()Lcom/expedia/bookings/androidcommon/banner/UDSBannerWidgetViewModel;", "shouldDisplaySelectRoomOption", "shouldShowStrikeThroughPrice", "getStrikeThroughPrice", "(Lcom/expedia/bookings/data/hotels/HotelRate;)Ljava/lang/String;", "getPriceInfoMsg", "isVisible", "shouldShowPriceInfoIcon", "(Z)Z", "getPriceBannerTextViewScaleSize", "shouldShowDualPrice", "shouldDisplayImprovedRoomSelection", "Lkotlin/Pair;", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;", "pair", "onRoomSelection", "(Lkotlin/Pair;)V", "fireUISPrimeCalenderCloseEvent", "onNewCalendarDateChanged", "(Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Z)V", "onNewTravelersSelected", "getCustomDateTitleProvider", "()Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;", "shouldAddStatusBarToPDP", "isDarkModeOn", "onDetailsViewScrollPositionChanged", "(IZ)V", "carouselHeight", "onGalleryCarouselHeightChanged", "isBarTransparent", "updateLodgingStatusBar", "imageUrl", "updateFirstCarouselImage", "logImageTrackingEvent", "(Lvc2/b;)V", "Lcom/expedia/bookings/androidcommon/utils/MapSettings;", "getPdpMapSettings", "()Lcom/expedia/bookings/androidcommon/utils/MapSettings;", "url", "Landroid/content/Context;", "context", "handlePropertyLink", "(Ljava/lang/String;Landroid/content/Context;)V", "Lcom/expedia/hotels/utils/HotelAnalyticsEvent;", "analyticsType", "logImageAnalytics$hotels_release", "(Lcom/expedia/hotels/utils/HotelAnalyticsEvent;Lvc2/b;)V", "logImageAnalytics", "", "customUisPrimeMessageList", "logTrackingForImage$hotels_release", "(Lvc2/b;Ljava/util/List;Lcom/expedia/hotels/utils/HotelAnalyticsEvent;)V", "logTrackingForImage", "productId", "Lnq1/a;", "imageData", "Lcom/expedia/analytics/tracking/data/UISPrimeData$UISPrimeHotelProducts;", "getUisPrimeAllHotelProductsForAnalytics$hotels_release", "(Ljava/lang/String;Lnq1/a;)Lcom/expedia/analytics/tracking/data/UISPrimeData$UISPrimeHotelProducts;", "getUisPrimeAllHotelProductsForAnalytics", "Lcom/expedia/analytics/tracking/data/UISPrimeData$ImageTracking;", "getImageTrackingObject$hotels_release", "(Lcom/expedia/hotels/utils/HotelAnalyticsEvent;Lvc2/b;)Lcom/expedia/analytics/tracking/data/UISPrimeData$ImageTracking;", "getImageTrackingObject", "Lvc2/b$a;", "interactionType", "getGalleryType$hotels_release", "(Lvc2/b$a;)Ljava/lang/String;", "getGalleryType", "interaction", "getAnalyticsEventFromPDPInteractionType$hotels_release", "(Lvc2/b$a;)Lcom/expedia/hotels/utils/HotelAnalyticsEvent;", "getAnalyticsEventFromPDPInteractionType", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "Lcom/expedia/hotels/infosite/widgetManager/InfoSiteWidgetManager;", "getInfoSiteWidgetManager", "()Lcom/expedia/hotels/infosite/widgetManager/InfoSiteWidgetManager;", "Lcom/expedia/hotels/utils/HotelInfoManager;", "Lcom/expedia/hotels/utils/HotelSearchManager;", "Lcom/expedia/hotels/tracking/HotelErrorTracking;", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "Lcom/expedia/analytics/legacy/carnival/CarnivalTracking;", "Lcom/expedia/analytics/appsflyer/AppsFlyerTracking;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Lcom/expedia/bookings/features/FeatureSource;", "Lcom/expedia/hotels/tracking/HotelTracking;", "getHotelTracking", "()Lcom/expedia/hotels/tracking/HotelTracking;", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "getPosInfoProvider", "()Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "Lvt3/b;", "Lkotlin/jvm/functions/Function1;", "Lcom/expedia/bookings/services/stepIndicator/StepIndicatorRepository;", "Lcom/expedia/bookings/androidcommon/stepIndicator/StepIndicatorResponseAdapter;", "Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;", "Ljava/util/Map;", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "Lcom/expedia/bookings/androidcommon/utils/DeviceTypeProvider;", "galleryCarouselHeight", "I", "Lvt3/a;", "kotlin.jvm.PlatformType", "_detailsToolbarType", "Lvt3/a;", "Law3/e0;", "Lfm2/d;", "_productCarouselUiConfigState", "Law3/e0;", "Lbc2/d;", "_statusBarState", "_fullScreenGallerySubject", "Lcom/expedia/bookings/data/hotels/Hotel;", "selectedHotelState", "getSelectedHotelState", "()Law3/e0;", "shouldShowLegacySearchInfo", "Z", "getShouldShowLegacySearchInfo", "shouldShowVipAccessInfo", "getShouldShowVipAccessInfo", "isSRPToPDPExperienceVariant", "isPdpDuetSurveyVariant", "isImageGalleryDefaultGridVariant", "fetchInProgressSubject", "getFetchInProgressSubject", "()Lvt3/b;", "fetchCancelledSubject", "getFetchCancelledSubject", "stopLoadingDetailSubject", "getStopLoadingDetailSubject", "retryReviewAndStepIndicatorCallSubject", "getRetryReviewAndStepIndicatorCallSubject", "noInternetErrorSubject", "getNoInternetErrorSubject", "timeoutErrorSubject", "getTimeoutErrorSubject", "searchParamsChanged", "getSearchParamsChanged", "setSearchParamsChanged", "value", "changeSearchParams", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "getChangeSearchParams", "()Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "swpEnabled", "cachedParams", "Lxs3/b;", "apiSubscriptions", "Lxs3/b;", "getApiSubscriptions", "()Lxs3/b;", "setApiSubscriptions", "(Lxs3/b;)V", "getApiSubscriptions$annotations", "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "multiItemSession", "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "getMultiItemSession", "()Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "setMultiItemSession", "(Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;)V", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "analyticsLogger", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "getAnalyticsLogger", "()Lcom/expedia/bookings/analytics/AnalyticsLogger;", "setAnalyticsLogger", "(Lcom/expedia/bookings/analytics/AnalyticsLogger;)V", "Lcom/google/gson/e;", "gson", "Lcom/google/gson/e;", "Lcom/expedia/hotels/utils/HotelEventsUtil;", "hotelEventUtil", "Lcom/expedia/hotels/utils/HotelEventsUtil;", "getHotelEventUtil", "()Lcom/expedia/hotels/utils/HotelEventsUtil;", "setHotelEventUtil", "(Lcom/expedia/hotels/utils/HotelEventsUtil;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "itemClickHotelIdList", "Ljava/util/ArrayList;", "impressionHotelIdList", "galleryImpressionHotelIdList", "toggleSWPonPDP", "Lkotlin/jvm/functions/Function0;", "getToggleSWPonPDP", "()Lkotlin/jvm/functions/Function0;", "isRecentReviewsVariant", "isEnableQualtricsSdkVariant", "Law3/s0;", "getProductCarouselUiConfigState", "()Law3/s0;", "productCarouselUiConfigState", "getLodgingStatusBarUiState", "lodgingStatusBarUiState", "Lws3/q;", "getDetailsToolbarType", "()Lws3/q;", "detailsToolbarType", "getFullScreenGalleryObservable", "fullScreenGalleryObservable", "getBrandName", "brandName", "isGroundTransportationLodgingEnabled", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@JvmSuppressWildcards
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelDetailViewModel extends BaseHotelDetailViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78331a<EnumC54975x> _detailsToolbarType;

    @NotNull
    private final C78331a<Unit> _fullScreenGallerySubject;

    @NotNull
    private final InterfaceC5597e0<ProductCarouselConfigState> _productCarouselUiConfigState;

    @NotNull
    private final InterfaceC5597e0<LodgingStatusBarUiState> _statusBarState;
    public AnalyticsLogger analyticsLogger;

    @NotNull
    private C83961b apiSubscriptions;

    @NotNull
    private final AppsFlyerTracking appsFlyerTracking;

    @NotNull
    private final BrandNameSource brandNameSource;
    private HotelSearchParams cachedParams;

    @NotNull
    private final CalendarRules calendarRules;

    @NotNull
    private final CarnivalTracking carnivalTracking;
    private HotelSearchParams changeSearchParams;

    @NotNull
    private final CustomDateTitleProvider customDateTitleProvider;

    @NotNull
    private final DeviceTypeProvider deviceTypeProvider;

    @NotNull
    private final HotelErrorTracking errorTracking;
    private final ExtensionProvider extensionProvider;

    @NotNull
    private final Map<Component, Map<String, Object>> extensions;

    @NotNull
    private final FeatureSource featureSource;

    @NotNull
    private final C78332b<Unit> fetchCancelledSubject;

    @NotNull
    private final C78332b<Unit> fetchInProgressSubject;
    private int galleryCarouselHeight;

    @NotNull
    private final ArrayList<String> galleryImpressionHotelIdList;

    @NotNull
    private final C19427e gson;
    public HotelEventsUtil hotelEventUtil;

    @NotNull
    private final HotelInfoManager hotelInfoManager;

    @NotNull
    private final HotelSearchManager hotelSearchManager;

    @NotNull
    private final HotelTracking hotelTracking;

    @NotNull
    private final ArrayList<String> impressionHotelIdList;

    @NotNull
    private final InfoSiteWidgetManager infoSiteWidgetManager;
    private final boolean isImageGalleryDefaultGridVariant;
    private final boolean isPdpDuetSurveyVariant;
    private final boolean isSRPToPDPExperienceVariant;

    @NotNull
    private final ArrayList<String> itemClickHotelIdList;
    private MultiItemSessionInfo multiItemSession;

    @NotNull
    private final C78332b<Pair<Function0<Unit>, Function0<Unit>>> noInternetErrorSubject;

    @NotNull
    private final IPOSInfoProvider posInfoProvider;

    @NotNull
    private final ProductFlavourFeatureConfig productFlavourFeatureConfig;

    @NotNull
    private final C78332b<Unit> retryReviewAndStepIndicatorCallSubject;

    @NotNull
    private final C78332b<PriceDetailData> roomOptionSelectedSubject;
    private boolean searchParamsChanged;

    @NotNull
    private final InterfaceC5597e0<Hotel> selectedHotelState;
    private final boolean shouldShowLegacySearchInfo;
    private final boolean shouldShowVipAccessInfo;

    @NotNull
    private final StepIndicatorResponseAdapter stepIndicatorAdapter;

    @NotNull
    private final StepIndicatorRepository stepIndicatorRepository;

    @NotNull
    private final C78332b<Unit> stopLoadingDetailSubject;
    private boolean swpEnabled;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    @NotNull
    private final C78332b<Pair<Function0<Unit>, Function0<Unit>>> timeoutErrorSubject;

    @NotNull
    private final Function0<Unit> toggleSWPonPDP;

    @NotNull
    private final Function1<InlineNotification, UDSBannerWidgetViewModel> udsBannerWidgetViewModelFactory;

    /* compiled from: HotelDetailViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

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
            int[] iArr2 = new int[PropertyGalleryAnalyticsData.a.values().length];
            try {
                iArr2[PropertyGalleryAnalyticsData.a.f316602d.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[PropertyGalleryAnalyticsData.a.f316608j.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[PropertyGalleryAnalyticsData.a.f316606h.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[PropertyGalleryAnalyticsData.a.f316612n.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[PropertyGalleryAnalyticsData.a.f316609k.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[PropertyGalleryAnalyticsData.a.f316610l.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[PropertyGalleryAnalyticsData.a.f316607i.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[PropertyGalleryAnalyticsData.a.f316603e.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[PropertyGalleryAnalyticsData.a.f316605g.ordinal()] = 9;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[PropertyGalleryAnalyticsData.a.f316618t.ordinal()] = 10;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[PropertyGalleryAnalyticsData.a.f316604f.ordinal()] = 11;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[PropertyGalleryAnalyticsData.a.f316615q.ordinal()] = 12;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[PropertyGalleryAnalyticsData.a.f316613o.ordinal()] = 13;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[PropertyGalleryAnalyticsData.a.f316616r.ordinal()] = 14;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[PropertyGalleryAnalyticsData.a.f316617s.ordinal()] = 15;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[PropertyGalleryAnalyticsData.a.f316611m.ordinal()] = 16;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[PropertyGalleryAnalyticsData.a.f316614p.ordinal()] = 17;
            } catch (NoSuchFieldError unused19) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[HotelAnalyticsEvent.values().length];
            try {
                iArr3[HotelAnalyticsEvent.THUMBNAIL_CLICK.ordinal()] = 1;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr3[HotelAnalyticsEvent.CAROUSEL_SWIPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr3[HotelAnalyticsEvent.LIST_IMPRESSION.ordinal()] = 3;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr3[HotelAnalyticsEvent.GALLERY_LIST_IMPRESSION.ordinal()] = 4;
            } catch (NoSuchFieldError unused23) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* compiled from: HotelDetailViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel$registerErrorSubscriptions$2 */
    public static final class C154802<T> implements InterfaceC88517g {
        public C154802() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit accept$lambda$1$lambda$0(HotelDetailViewModel hotelDetailViewModel) {
            hotelDetailViewModel.refreshProperty();
            C78332b<Unit> retryReviewAndStepIndicatorCallSubject = hotelDetailViewModel.getRetryReviewAndStepIndicatorCallSubject();
            Unit unit = Unit.f159932a;
            retryReviewAndStepIndicatorCallSubject.onNext(unit);
            return unit;
        }

        @Override // zs3.InterfaceC88517g
        public final void accept(NetworkError networkError) {
            if (HotelDetailViewModel.this.getHotelId() != null) {
                final HotelDetailViewModel hotelDetailViewModel = HotelDetailViewModel.this;
                Function0 function0 = new Function0() { // from class: com.expedia.hotels.infosite.details.viewModel.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HotelDetailViewModel.C154802.accept$lambda$1$lambda$0(hotelDetailViewModel);
                    }
                };
                Intrinsics.m123812g(networkError);
                hotelDetailViewModel.handleRetrofitError(networkError, function0);
            }
        }
    }

    /* compiled from: HotelDetailViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel$registerErrorSubscriptions$3 */
    public static final class C154813<T> implements InterfaceC88517g {
        public C154813() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit accept$lambda$1$lambda$0(HotelDetailViewModel hotelDetailViewModel) {
            hotelDetailViewModel.refreshProperty();
            C78332b<Unit> retryReviewAndStepIndicatorCallSubject = hotelDetailViewModel.getRetryReviewAndStepIndicatorCallSubject();
            Unit unit = Unit.f159932a;
            retryReviewAndStepIndicatorCallSubject.onNext(unit);
            return unit;
        }

        @Override // zs3.InterfaceC88517g
        public final void accept(NetworkError networkError) {
            if (HotelDetailViewModel.this.getHotelId() != null) {
                final HotelDetailViewModel hotelDetailViewModel = HotelDetailViewModel.this;
                Function0 function0 = new Function0() { // from class: com.expedia.hotels.infosite.details.viewModel.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HotelDetailViewModel.C154813.accept$lambda$1$lambda$0(hotelDetailViewModel);
                    }
                };
                Intrinsics.m123812g(networkError);
                hotelDetailViewModel.handleRetrofitError(networkError, function0);
            }
        }
    }

    public /* synthetic */ HotelDetailViewModel(StringSource stringSource, BrandNameSource brandNameSource, ABTestEvaluator aBTestEvaluator, TnLEvaluator tnLEvaluator, IUserStateManager iUserStateManager, PhoneCallUtil phoneCallUtil, AssetManager assetManager, LoyaltyUtil loyaltyUtil, PointOfSaleSource pointOfSaleSource, IFetchResources iFetchResources, HotelInfoToolbarViewModel hotelInfoToolbarViewModel, HotelCalendarDirections hotelCalendarDirections, InfoSiteWidgetManager infoSiteWidgetManager, HotelInfoManager hotelInfoManager, HotelSearchManager hotelSearchManager, HotelErrorTracking hotelErrorTracking, CalendarRules calendarRules, CarnivalTracking carnivalTracking, AppsFlyerTracking appsFlyerTracking, SystemEventLogger systemEventLogger, FeatureSource featureSource, HotelTracking hotelTracking, NamedDrawableFinder namedDrawableFinder, IPOSInfoProvider iPOSInfoProvider, C78332b c78332b, Function1 function1, StepIndicatorRepository stepIndicatorRepository, StepIndicatorResponseAdapter stepIndicatorResponseAdapter, AppTestingStateSource appTestingStateSource, UDSDatePickerFactory uDSDatePickerFactory, CustomDateTitleProvider customDateTitleProvider, CalendarTracking calendarTracking, Map map, ExtensionProvider extensionProvider, StepIndicatorTracking stepIndicatorTracking, HotelConfig hotelConfig, ProductFlavourFeatureConfig productFlavourFeatureConfig, GuestRatingFormatter guestRatingFormatter, BuildConfigProvider buildConfigProvider, CurrencyCodeProvider currencyCodeProvider, UserLoginStateChangeListener userLoginStateChangeListener, UserLoginClosedListener userLoginClosedListener, SnackbarProvider snackbarProvider, InterfaceC72640c0 interfaceC72640c0, NewGrowthViewModel newGrowthViewModel, GrowthMobileProvider growthMobileProvider, ScreenshotDetector screenshotDetector, ShareScreenshot shareScreenshot, InterfaceC84103o0 interfaceC84103o0, MesoEventCollectorDataSource mesoEventCollectorDataSource, RemoteLogger remoteLogger, PdpKeyComponents pdpKeyComponents, PackagesPDPKeyComponents packagesPDPKeyComponents, HotelPDPBannerHelper hotelPDPBannerHelper, HotelLauncher hotelLauncher, InterfaceC79132l interfaceC79132l, ShareBannerProvider shareBannerProvider, DeviceTypeProvider deviceTypeProvider, LocaleProvider localeProvider, LodgingPriceAlertsDataPersistence lodgingPriceAlertsDataPersistence, InterfaceC77553f interfaceC77553f, InterfaceC87968d interfaceC87968d, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(stringSource, brandNameSource, aBTestEvaluator, tnLEvaluator, iUserStateManager, phoneCallUtil, assetManager, loyaltyUtil, pointOfSaleSource, iFetchResources, hotelInfoToolbarViewModel, hotelCalendarDirections, infoSiteWidgetManager, hotelInfoManager, hotelSearchManager, hotelErrorTracking, calendarRules, carnivalTracking, appsFlyerTracking, systemEventLogger, featureSource, hotelTracking, namedDrawableFinder, iPOSInfoProvider, c78332b, function1, stepIndicatorRepository, stepIndicatorResponseAdapter, appTestingStateSource, uDSDatePickerFactory, customDateTitleProvider, calendarTracking, map, (i15 & 2) != 0 ? null : extensionProvider, (i15 & 4) != 0 ? null : stepIndicatorTracking, hotelConfig, productFlavourFeatureConfig, guestRatingFormatter, buildConfigProvider, currencyCodeProvider, userLoginStateChangeListener, userLoginClosedListener, snackbarProvider, interfaceC72640c0, newGrowthViewModel, growthMobileProvider, screenshotDetector, shareScreenshot, interfaceC84103o0, mesoEventCollectorDataSource, remoteLogger, pdpKeyComponents, packagesPDPKeyComponents, hotelPDPBannerHelper, hotelLauncher, interfaceC79132l, shareBannerProvider, deviceTypeProvider, localeProvider, lodgingPriceAlertsDataPersistence, interfaceC77553f, interfaceC87968d);
    }

    public static /* synthetic */ void fetchOffers$default(HotelDetailViewModel hotelDetailViewModel, HotelSearchParams hotelSearchParams, String str, String str2, HotelFeeType hotelFeeType, SearchOfferData searchOfferData, int i14, Object obj) {
        if ((i14 & 16) != 0) {
            searchOfferData = null;
        }
        hotelDetailViewModel.fetchOffers(hotelSearchParams, str, str2, hotelFeeType, searchOfferData);
    }

    public static /* synthetic */ void fetchOffersOnOneKeyToggleStateChange$default(HotelDetailViewModel hotelDetailViewModel, HotelSearchParams hotelSearchParams, String str, String str2, HotelFeeType hotelFeeType, SearchOfferData searchOfferData, int i14, Object obj) {
        if ((i14 & 16) != 0) {
            searchOfferData = null;
        }
        hotelDetailViewModel.fetchOffersOnOneKeyToggleStateChange(hotelSearchParams, str, str2, hotelFeeType, searchOfferData);
    }

    private final GalleryAnalyticsName getGalleryName(PropertyGalleryAnalyticsData propertyGalleryAnalyticsData) {
        return propertyGalleryAnalyticsData.getIsFullScreenGalleryAnalytics() ? GalleryAnalyticsName.PDP_FULL_SCREEN_IMAGE_GALLERY : propertyGalleryAnalyticsData.getIsMainGalleryAnalytics() ? GalleryAnalyticsName.PDP_FULL_IMAGE_GALLERY : propertyGalleryAnalyticsData.getIsRoomsAndRatesAnalytics() ? GalleryAnalyticsName.ROOMS_AND_RATES_SECTION : propertyGalleryAnalyticsData.getIsRoomDialogGalleryAnalytics() ? GalleryAnalyticsName.PDP_ROOM_DIALOG_INFO : GalleryAnalyticsName.PDP_MOSAIC;
    }

    private final UISPrimeData.PageIdentity getPageIdentityTrackingObject() {
        return new UISPrimeData.PageIdentity(30, "H", HotelDetailConstants.PDP_PAGE_IDENTITY_PAGE_IDENTIFIER_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleApiError(ApiError error) {
        String strName;
        String str;
        ApiError.Code errorCode = error.getErrorCode();
        if (errorCode == null || (strName = errorCode.name()) == null) {
            strName = "UNMAPPED_ERROR";
        }
        String apiErrorMessage = error.getApiErrorMessage();
        if (apiErrorMessage == null) {
            apiErrorMessage = "";
        }
        Pair pairM122991a = TuplesKt.m122991a("serverErrorMessage", apiErrorMessage);
        ApiError.ErrorInfo errorInfo = error.errorInfo;
        if (errorInfo == null || (str = errorInfo.field) == null) {
            str = "";
        }
        this.systemEventLogger.log(new HotelOfferRequestErrorEvent(), C41077t.m123595o(pairM122991a, TuplesKt.m122991a(Logger.ERROR_INFO, str)), error);
        this.errorTracking.trackHotelDetailError(strName);
        this.stopLoadingDetailSubject.onNext(Unit.f159932a);
        if (this.infoSiteWidgetManager.showPackagesNewPathErrorScreen()) {
            InfoSiteWidgetManager infoSiteWidgetManager = this.infoSiteWidgetManager;
            String str2 = error.message;
            infoSiteWidgetManager.navigateFromHotelDetailsToErrorScreen(new PackagesErrorData("", str2 == null ? "" : str2, null, getStringSource().fetch(C10001R.string.back_to_search), null, null, null, C41077t.m123590j(), PackagesErrorAction.GO_TO_SEARCH));
        } else {
            C78331a<String> showInfositeApiErrorSubject = getShowInfositeApiErrorSubject();
            String str3 = error.message;
            showInfositeApiErrorSubject.onNext(str3 != null ? str3 : "");
        }
    }

    private final void handleNoInternet(Function0<Unit> retryFun) {
        this.noInternetErrorSubject.onNext(new Pair<>(retryFun, new Function0() { // from class: com.expedia.hotels.infosite.details.viewModel.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HotelDetailViewModel.handleNoInternet$lambda$15(this.f52676d);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleNoInternet$lambda$15(HotelDetailViewModel hotelDetailViewModel) {
        hotelDetailViewModel.infoSiteWidgetManager.navigateToPackagesSearchScreen();
        C78332b<Unit> c78332b = hotelDetailViewModel.fetchCancelledSubject;
        Unit unit = Unit.f159932a;
        c78332b.onNext(unit);
        return unit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleRetrofitError(NetworkError error, Function0<Unit> retryFun) {
        this.errorTracking.trackHotelDetailError(error.getTrackingName());
        if (this.cachedParams == null) {
            this.infoSiteWidgetManager.navigateToPackagesSearchScreen();
            this.fetchCancelledSubject.onNext(Unit.f159932a);
        } else {
            if (error instanceof NetworkError.NoInternet) {
                handleNoInternet(retryFun);
                return;
            }
            if (error instanceof NetworkError.Timeout) {
                handleTimeOut(retryFun);
            } else {
                if (!(error instanceof NetworkError.Unknown)) {
                    throw new NoWhenBranchMatchedException();
                }
                this.infoSiteWidgetManager.navigateToPackagesSearchScreen();
                this.fetchCancelledSubject.onNext(Unit.f159932a);
            }
        }
    }

    private final void handleTimeOut(Function0<Unit> retryFun) {
        this.timeoutErrorSubject.onNext(new Pair<>(retryFun, new Function0() { // from class: com.expedia.hotels.infosite.details.viewModel.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HotelDetailViewModel.handleTimeOut$lambda$16(this.f52677d);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleTimeOut$lambda$16(HotelDetailViewModel hotelDetailViewModel) {
        hotelDetailViewModel.infoSiteWidgetManager.navigateToPackagesSearchScreen();
        C78332b<Unit> c78332b = hotelDetailViewModel.fetchCancelledSubject;
        Unit unit = Unit.f159932a;
        c78332b.onNext(unit);
        return unit;
    }

    private final void onAbsSharedUIPropertyOfferFallbackError(String message) {
        setPropertyOfferError(message != null ? new IOException(message) : new IOException());
        ApiError apiError = new ApiError(ApiError.Code.GRAPHQL_OFFER_ERROR);
        apiError.setMessage(message);
        this.hotelInfoManager.getApiErrorSubject().onNext(apiError);
    }

    private final void registerErrorSubscriptions() {
        this.apiSubscriptions.mo25118a(this.hotelInfoManager.getApiErrorSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel.registerErrorSubscriptions.1
            @Override // zs3.InterfaceC88517g
            public final void accept(ApiError apiError) {
                HotelDetailViewModel hotelDetailViewModel = HotelDetailViewModel.this;
                Intrinsics.m123812g(apiError);
                hotelDetailViewModel.handleApiError(apiError);
                HotelDetailViewModel.this.trackErrorForMeSoDeeplink$hotels_release(apiError);
            }
        }));
        this.apiSubscriptions.mo25118a(this.hotelInfoManager.getAbsOfferErrorSubject().subscribe(new C154802()));
        this.apiSubscriptions.mo25118a(this.hotelInfoManager.getSummaryErrorSubject().subscribe(new C154813()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toggleSWPonPDP$lambda$10(HotelDetailViewModel hotelDetailViewModel) throws IllegalArgumentException {
        String hotelId;
        HotelSearchParams hotelSearchParams = hotelDetailViewModel.cachedParams;
        if (hotelSearchParams != null && (hotelId = hotelDetailViewModel.getHotelId()) != null) {
            HotelSearchParams.Builder builderNewParamBuilder = hotelDetailViewModel.newParamBuilder();
            HotelSearchParams.Builder.from$default(builderNewParamBuilder, hotelSearchParams, false, 2, null).shopWithPoints(!hotelSearchParams.getShopWithPoints());
            HotelSearchParams hotelSearchParamsBuild = builderNewParamBuilder.build();
            fetchOffersOnOneKeyToggleStateChange$default(hotelDetailViewModel, hotelSearchParamsBuild, hotelId, null, hotelDetailViewModel.getHotelFeeType(), null, 16, null);
            hotelDetailViewModel.hotelSearchManager.prefetchSearch(hotelSearchParamsBuild);
            hotelDetailViewModel.searchParamsChanged = true;
            hotelDetailViewModel.changeSearchParams = hotelSearchParamsBuild;
        }
        return Unit.f159932a;
    }

    private final void updateCarouselScrollPosition(int scrollPx) {
        InterfaceC5597e0<ProductCarouselConfigState> interfaceC5597e0 = this._productCarouselUiConfigState;
        while (true) {
            ProductCarouselConfigState value = interfaceC5597e0.getValue();
            int i14 = scrollPx;
            if (interfaceC5597e0.compareAndSet(value, ProductCarouselConfigState.m81931b(value, null, i14, false, null, false, false, 61, null))) {
                return;
            } else {
                scrollPx = i14;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateIsMESOAdOnCarousel(boolean isMESOAd) {
        InterfaceC5597e0<ProductCarouselConfigState> interfaceC5597e0 = this._productCarouselUiConfigState;
        while (true) {
            ProductCarouselConfigState value = interfaceC5597e0.getValue();
            boolean z14 = isMESOAd;
            if (interfaceC5597e0.compareAndSet(value, ProductCarouselConfigState.m81931b(value, null, 0, false, null, z14, false, 47, null))) {
                return;
            } else {
                isMESOAd = z14;
            }
        }
    }

    private final void updateLodgingToolbarType(EnumC54975x type) {
        this._detailsToolbarType.onNext(type);
    }

    public final void changeDates(LocalDate newStartDate, LocalDate newEndDate) throws IllegalArgumentException {
        String hotelId;
        HotelDetailViewModel hotelDetailViewModel;
        HotelSearchParams hotelSearchParams = this.cachedParams;
        if (hotelSearchParams != null) {
            if ((Intrinsics.m123810e(hotelSearchParams.getCheckIn(), newStartDate) && Intrinsics.m123810e(hotelSearchParams.getCheckOut(), newEndDate)) || (hotelId = getHotelId()) == null) {
                return;
            }
            HotelSearchParams.Builder builder = new HotelSearchParams.Builder(this.calendarRules.getMaxDuration(), this.calendarRules.getMaxRangeFromToday());
            HotelSearchParams.Builder.from$default(builder, hotelSearchParams, false, 2, null).isDatelessSearchAllowed(this.productFlavourFeatureConfig.shouldAllowDateless()).startDate(newStartDate).endDate(newEndDate);
            HotelSearchParams hotelSearchParamsBuild = builder.build();
            if (hotelSearchParamsBuild.isDatelessSearch() && hotelSearchParamsBuild.getIsDatelessSearchAllowed()) {
                isDatelessObservable().onNext(Boolean.TRUE);
                getAllRoomsSoldOut().onNext(Boolean.FALSE);
                fetchDatelessInfo(hotelSearchParamsBuild, hotelId, getHotelFeeType());
                hotelDetailViewModel = this;
            } else {
                isDatelessObservable().onNext(Boolean.FALSE);
                hotelDetailViewModel = this;
                fetchOffers$default(hotelDetailViewModel, hotelSearchParamsBuild, hotelId, null, getHotelFeeType(), null, 16, null);
            }
            hotelDetailViewModel.hotelSearchManager.prefetchSearch(hotelSearchParamsBuild);
            hotelDetailViewModel.searchParamsChanged = true;
            hotelDetailViewModel.changeSearchParams = hotelSearchParamsBuild;
        }
    }

    public final void changeTravelers(@NotNull TravelerSelectionInfo travelerSelectionInfo) throws IllegalArgumentException {
        String hotelId;
        HashSet<String> amenities;
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
        List<SelectedValueInput> listM146515a;
        HotelSearchParams hotelSearchParams;
        List<SelectedValueInput> listM123527n;
        HashSet<String> amenities2;
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g2;
        Intrinsics.checkNotNullParameter(travelerSelectionInfo, "travelerSelectionInfo");
        HotelSearchParams hotelSearchParams2 = this.cachedParams;
        if (hotelSearchParams2 == null || (hotelId = getHotelId()) == null) {
            return;
        }
        HotelSearchParams.Builder builder = new HotelSearchParams.Builder(this.calendarRules.getMaxDuration(), this.calendarRules.getMaxRangeFromToday());
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM150476b = null;
        arrayList = null;
        arrayList = null;
        ArrayList arrayList = null;
        HotelSearchParams.Builder.from$default(builder, hotelSearchParams2, false, 2, null);
        List<Room> rooms = travelerSelectionInfo.getRooms();
        if (rooms != null) {
            builder.multiRoomAdults(HotelTravelerParamsUtilsKt.toMultiRoomAdults(rooms));
            builder.multiRoomChildren(HotelTravelerParamsUtilsKt.toMultiRoomChildren(rooms));
            builder.adults(HotelTravelerParamsUtilsKt.toAdultCount(rooms));
            builder.children(HotelTravelerParamsUtilsKt.toChildrenCount(rooms));
        }
        HotelSearchParams hotelSearchParamsBuild = builder.build();
        SelectedValueInput item = BaseHotelFilterOptions.Selections.HOUSE_RULES_GROUP_PETS_ALLOWED.getItem();
        if (travelerSelectionInfo.getPets()) {
            Set setM123632h = C41081x.m123632h(item);
            ShoppingSearchCriteriaInput filterCriteria = hotelSearchParamsBuild.getFilterCriteria();
            if (filterCriteria == null || (abstractC46506w0M150482g2 = filterCriteria.m150482g()) == null || (listM123527n = abstractC46506w0M150482g2.m146515a()) == null) {
                listM123527n = C41063f.m123527n();
            }
            setM123632h.addAll(listM123527n);
            if (hotelSearchParamsBuild.getFilterCriteria() == null) {
                hotelSearchParamsBuild.setFilterCriteria(new ShoppingSearchCriteriaInput(null, null, null, null, null, 31, null));
            }
            ShoppingSearchCriteriaInput filterCriteria2 = hotelSearchParamsBuild.getFilterCriteria();
            hotelSearchParamsBuild.setFilterCriteria(filterCriteria2 != null ? ShoppingSearchCriteriaInput.m150476b(filterCriteria2, null, null, null, null, AbstractC46506w0.INSTANCE.m146519c(CollectionsKt.m123352q1(setM123632h)), 15, null) : null);
            if (hotelSearchParamsBuild.getFilterOptions() == null) {
                hotelSearchParamsBuild.setFilterOptions(new HotelFilterOptions());
            }
            HotelFilterOptions filterOptions = hotelSearchParamsBuild.getFilterOptions();
            if (filterOptions != null && (amenities2 = filterOptions.getAmenities()) != null) {
                amenities2.add("PETS");
            }
        } else {
            ShoppingSearchCriteriaInput filterCriteria3 = hotelSearchParamsBuild.getFilterCriteria();
            if (filterCriteria3 != null) {
                AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                ShoppingSearchCriteriaInput filterCriteria4 = hotelSearchParamsBuild.getFilterCriteria();
                if (filterCriteria4 != null && (abstractC46506w0M150482g = filterCriteria4.m150482g()) != null && (listM146515a = abstractC46506w0M150482g.m146515a()) != null) {
                    arrayList = new ArrayList();
                    for (Object obj : listM146515a) {
                        SelectedValueInput selectedValueInput = (SelectedValueInput) obj;
                        if (!Intrinsics.m123810e(selectedValueInput.getId(), item.getId()) && !Intrinsics.m123810e(selectedValueInput.getValue(), item.getValue())) {
                            arrayList.add(obj);
                        }
                    }
                }
                shoppingSearchCriteriaInputM150476b = ShoppingSearchCriteriaInput.m150476b(filterCriteria3, null, null, null, null, companion.m146519c(arrayList), 15, null);
            }
            hotelSearchParamsBuild.setFilterCriteria(shoppingSearchCriteriaInputM150476b);
            HotelFilterOptions filterOptions2 = hotelSearchParamsBuild.getFilterOptions();
            if (filterOptions2 != null && (amenities = filterOptions2.getAmenities()) != null) {
                amenities.remove("PETS");
            }
        }
        if (hotelSearchParams2.equalIgnoringFilter(hotelSearchParamsBuild)) {
            return;
        }
        if (hotelSearchParamsBuild.isDatelessSearch() && hotelSearchParamsBuild.getIsDatelessSearchAllowed()) {
            fetchDatelessInfo(hotelSearchParamsBuild, hotelId, getHotelFeeType());
            hotelSearchParams = hotelSearchParamsBuild;
        } else {
            hotelSearchParams = hotelSearchParamsBuild;
            fetchOffers$default(this, hotelSearchParams, hotelId, null, getHotelFeeType(), null, 16, null);
        }
        this.hotelSearchManager.prefetchSearch(hotelSearchParams);
        this.searchParamsChanged = true;
        this.changeSearchParams = hotelSearchParams;
    }

    public final void fetchDatelessInfo(@NotNull HotelSearchParams params, @NotNull String hotelId, HotelFeeType hotelFeeType) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(hotelId, "hotelId");
        setHotelId(hotelId);
        setHotelFeeType(hotelFeeType);
        getParamsSubject().onNext(params);
        this.fetchInProgressSubject.onNext(Unit.f159932a);
        if (isMuvrEnabled()) {
            this.hotelInfoManager.fetchMuvrTnLDatelessInfo(params, hotelId, null, this.multiItemSession);
        } else {
            this.hotelInfoManager.fetchDatelessInfo(params, hotelId, null, this.multiItemSession);
        }
        setPropertySummaryError(null);
    }

    public final void fetchOffers(@NotNull HotelSearchParams params, @NotNull String hotelId, String referrer, HotelFeeType hotelFeeType, SearchOfferData searchOfferData) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(hotelId, "hotelId");
        setHotelId(hotelId);
        setHotelFeeType(hotelFeeType);
        setSearchOfferData(searchOfferData);
        getParamsSubject().onNext(params);
        this.fetchInProgressSubject.onNext(Unit.f159932a);
        if (isMuvrEnabled()) {
            this.hotelInfoManager.fetchMuvrTnLDatedInfo(params, hotelId, referrer, hotelFeeType, this.multiItemSession, shouldShowUnitCardPriceDetails(), searchOfferData);
        } else {
            this.hotelInfoManager.fetchOffers(params, hotelId, referrer, hotelFeeType, this.multiItemSession, shouldShowUnitCardPriceDetails(), searchOfferData);
        }
        setPropertyOfferError(null);
        setPropertySummaryError(null);
    }

    public final void fetchOffersOnOneKeyToggleStateChange(@NotNull HotelSearchParams params, @NotNull String hotelId, String referrer, HotelFeeType hotelFeeType, SearchOfferData searchOfferData) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(hotelId, "hotelId");
        setHotelId(hotelId);
        setHotelFeeType(hotelFeeType);
        setSearchOfferData(searchOfferData);
        getParamsSubject().onNext(params);
        if (isMuvrEnabled()) {
            this.hotelInfoManager.fetchMuvrTnLDatedInfoOnToggleStateChange(params, hotelId, referrer, this.multiItemSession, searchOfferData);
        } else {
            this.hotelInfoManager.fetchOffersOnOneKeyToggleStateChange(params, hotelId, referrer, this.multiItemSession, searchOfferData);
        }
        setPropertyOfferError(null);
        setPropertySummaryError(null);
    }

    @NotNull
    public final HotelAnalyticsEvent getAnalyticsEventFromPDPInteractionType$hotels_release(@NotNull PropertyGalleryAnalyticsData.a interaction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        switch (WhenMappings.$EnumSwitchMapping$1[interaction.ordinal()]) {
            case 1:
            case 4:
            case 5:
            case 11:
                return HotelAnalyticsEvent.LIST_IMPRESSION;
            case 2:
            case 14:
            case 15:
            case 16:
            case 17:
                return HotelAnalyticsEvent.THUMBNAIL_CLICK;
            case 3:
            case 6:
            case 8:
            case 9:
            case 10:
                return HotelAnalyticsEvent.CAROUSEL_SWIPE;
            case 7:
                return HotelAnalyticsEvent.CHEVRON_ICON_CLICK;
            case 12:
                return HotelAnalyticsEvent.GALLERY_LIST_TYPE_CHANGE;
            case 13:
                return HotelAnalyticsEvent.GALLERY_FILTER_CLICK;
            default:
                return HotelAnalyticsEvent.UNKNOWN;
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

    @NotNull
    public final C83961b getApiSubscriptions() {
        return this.apiSubscriptions;
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    @NotNull
    public String getBrandName() {
        return this.brandNameSource.getBrandName();
    }

    public final HotelSearchParams getChangeSearchParams() {
        return this.changeSearchParams;
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    @NotNull
    public CustomDateTitleProvider getCustomDateTitleProvider() {
        return this.customDateTitleProvider;
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    @NotNull
    public AbstractC80849q<EnumC54975x> getDetailsToolbarType() {
        AbstractC80849q<EnumC54975x> abstractC80849qHide = this._detailsToolbarType.hide();
        Intrinsics.checkNotNullExpressionValue(abstractC80849qHide, "hide(...)");
        return abstractC80849qHide;
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    @NotNull
    public String getFeeTypeText() {
        return getStringSource().fetch(C15181R.string.total_fee);
    }

    @NotNull
    public final C78332b<Unit> getFetchCancelledSubject() {
        return this.fetchCancelledSubject;
    }

    @NotNull
    public final C78332b<Unit> getFetchInProgressSubject() {
        return this.fetchInProgressSubject;
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    @NotNull
    public AbstractC80849q<Unit> getFullScreenGalleryObservable() {
        AbstractC80849q<Unit> abstractC80849qHide = this._fullScreenGallerySubject.hide();
        Intrinsics.checkNotNullExpressionValue(abstractC80849qHide, "hide(...)");
        return abstractC80849qHide;
    }

    @NotNull
    public final String getGalleryType$hotels_release(@NotNull PropertyGalleryAnalyticsData.a interactionType) {
        Intrinsics.checkNotNullParameter(interactionType, "interactionType");
        int i14 = WhenMappings.$EnumSwitchMapping$1[interactionType.ordinal()];
        return (i14 == 5 || i14 == 6) ? HotelDetailConstants.PDP_ANALYTICS_GALLERY_TYPE_REPEATED_VALUE : HotelDetailConstants.PDP_ANALYTICS_GALLERY_TYPE_SINGLE_VALUE;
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

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    @NotNull
    public HotelTracking getHotelTracking() {
        return this.hotelTracking;
    }

    @NotNull
    public final UISPrimeData.ImageTracking getImageTrackingObject$hotels_release(@NotNull HotelAnalyticsEvent analyticsType, @NotNull PropertyGalleryAnalyticsData propertyGalleryAnalyticsData) {
        Intrinsics.checkNotNullParameter(analyticsType, "analyticsType");
        Intrinsics.checkNotNullParameter(propertyGalleryAnalyticsData, "propertyGalleryAnalyticsData");
        String value = getGalleryName(propertyGalleryAnalyticsData).getValue();
        String galleryType$hotels_release = getGalleryType$hotels_release(propertyGalleryAnalyticsData.getInteraction());
        Integer imageListSize = propertyGalleryAnalyticsData.getImageListSize();
        List listM123516c = C41062e.m123516c();
        listM123516c.add(new UISPrimeData.ImageGalleryMetaTags(String.valueOf(System.currentTimeMillis()), HotelDetailConstants.DEVICE_TIME_STAMP));
        if (analyticsType == HotelAnalyticsEvent.GALLERY_LIST_IMPRESSION) {
            listM123516c.add(new UISPrimeData.ImageGalleryMetaTags(propertyGalleryAnalyticsData.getFilterSelection(), HotelDetailConstants.GALLERY_FILTER));
        }
        Unit unit = Unit.f159932a;
        return new UISPrimeData.ImageTracking(value, galleryType$hotels_release, imageListSize, C41062e.m123514a(listM123516c), propertyGalleryAnalyticsData.getImageIndex(), null);
    }

    @NotNull
    public final InfoSiteWidgetManager getInfoSiteWidgetManager() {
        return this.infoSiteWidgetManager;
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    @NotNull
    public LineOfBusiness getLOB() {
        return LineOfBusiness.HOTELS;
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void getLOBTotalPriceStream(@NotNull HotelRate rate) {
        Intrinsics.checkNotNullParameter(rate, "rate");
        if (showPriceMessages(rate)) {
            getPriceMessagesObservable().onNext(rate.priceMessages);
            return;
        }
        C78332b<String> totalPriceMessageStream = getTotalPriceMessageStream();
        String str = rate.totalPriceMessage;
        if (str == null) {
            str = "";
        }
        ObserverExtensionsKt.safeOnNext(totalPriceMessageStream, str);
        getPriceMessagesObservable().onNext(C41063f.m123527n());
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void getLobPriceObservable(@NotNull HotelRate rate) {
        Intrinsics.checkNotNullParameter(rate, "rate");
        getPriceToShowCustomerObservable().onNext(new Money(rate.averageRate, rate.currencyCode, rate.currencySymbol).getFormattedMoneyUsingCurrencySymbol(false));
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    @NotNull
    public InterfaceC5625s0<LodgingStatusBarUiState> getLodgingStatusBarUiState() {
        return C5608k.m25678b(this._statusBarState);
    }

    public final MultiItemSessionInfo getMultiItemSession() {
        return this.multiItemSession;
    }

    @NotNull
    public final C78332b<Pair<Function0<Unit>, Function0<Unit>>> getNoInternetErrorSubject() {
        return this.noInternetErrorSubject;
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    @NotNull
    public MapSettings getPdpMapSettings() {
        return this.productFlavourFeatureConfig.hotelSettingsProvider(getTnLEvaluator(), this.deviceTypeProvider).getPdpMapSettings();
    }

    @NotNull
    public final IPOSInfoProvider getPosInfoProvider() {
        return this.posInfoProvider;
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public int getPriceBannerTextViewScaleSize() {
        return C18515R.dimen.font__size__600;
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    @NotNull
    public String getPriceInfoMsg() {
        HotelOffersResponse.HotelRoomResponse hotelRoomResponse;
        HotelOffersResponse.RateInfo rateInfo;
        HotelRate hotelRate;
        String str;
        List<HotelOffersResponse.HotelRoomResponse> list = getHotelOffersResponse().hotelRoomResponse;
        return (list == null || (hotelRoomResponse = (HotelOffersResponse.HotelRoomResponse) CollectionsKt.firstOrNull(list)) == null || (rateInfo = hotelRoomResponse.rateInfo) == null || (hotelRate = rateInfo.chargeableRateInfo) == null || (str = hotelRate.priceDisclaimer) == null) ? "" : str;
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    @NotNull
    public InterfaceC5625s0<ProductCarouselConfigState> getProductCarouselUiConfigState() {
        return C5608k.m25678b(this._productCarouselUiConfigState);
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public UDSBannerWidgetViewModel getProhibitionMessagingViewModel() {
        InlineNotification prohibitionMessagingOnHIS = this.hotelInfoManager.getProhibitionMessagingOnHIS();
        if (prohibitionMessagingOnHIS == null) {
            return null;
        }
        UDSBannerWidgetViewModel uDSBannerWidgetViewModelInvoke = this.udsBannerWidgetViewModelFactory.invoke(prohibitionMessagingOnHIS);
        uDSBannerWidgetViewModelInvoke.setLOB(xx1.f206408l);
        return uDSBannerWidgetViewModelInvoke;
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    @NotNull
    public String getResortFeeText() {
        return getStringSource().fetch(C15181R.string.property_fees_for_this_stay);
    }

    @NotNull
    public final C78332b<Unit> getRetryReviewAndStepIndicatorCallSubject() {
        return this.retryReviewAndStepIndicatorCallSubject;
    }

    public final boolean getSearchParamsChanged() {
        return this.searchParamsChanged;
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    @NotNull
    public InterfaceC5597e0<Hotel> getSelectedHotelState() {
        return this.selectedHotelState;
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public boolean getShouldShowLegacySearchInfo() {
        return this.shouldShowLegacySearchInfo;
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public boolean getShouldShowVipAccessInfo() {
        return this.shouldShowVipAccessInfo;
    }

    @NotNull
    public final C78332b<Unit> getStopLoadingDetailSubject() {
        return this.stopLoadingDetailSubject;
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    @NotNull
    public String getStrikeThroughPrice(HotelRate rate) {
        return HotelRateExtensionsKt.formattedStrikethroughPrice(rate);
    }

    @NotNull
    public final C78332b<Pair<Function0<Unit>, Function0<Unit>>> getTimeoutErrorSubject() {
        return this.timeoutErrorSubject;
    }

    @NotNull
    public final Function0<Unit> getToggleSWPonPDP() {
        return this.toggleSWPonPDP;
    }

    @NotNull
    public final UISPrimeData.UISPrimeHotelProducts getUisPrimeAllHotelProductsForAnalytics$hotels_release(String productId, CarouselImageTrackingData imageData) {
        String imageId;
        return new UISPrimeData.UISPrimeHotelProducts(null, C41062e.m123518e(new UISPrimeData.UISHotelProduct(productId != null ? Integer.valueOf(Integer.parseInt(productId)) : null, (imageData == null || (imageId = imageData.getImageId()) == null) ? null : StringsKt.toIntOrNull(imageId), imageData != null ? imageData.getTrackingId() : null, null, new UISPrimeData.ImageGalleryAlgorithm(HotelDetailConstants.PDP_ANALYTICS_IMAGE_GALLERY_ALGOTHIM_CHANGE), null, null, null, 232, null)), 1, null);
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void goToSignIn() {
        getSignInSubject().onNext(Unit.f159932a);
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void goToSignUp() {
        getSignUpSubject().onNext(Unit.f159932a);
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void handlePropertyLink(@NotNull String url, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(context, "context");
        HotelLauncher hotelLauncher = getHotelLauncher();
        Uri uri = Uri.parse(url);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        HotelLauncher.DefaultImpls.startActivity$default(hotelLauncher, context, uri, true, true, true, false, 32, null);
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public boolean isEnableQualtricsSdkVariant() {
        return getTnLEvaluator().isVariant(TnLMVTValue.QUALTRICS_SDK_INIT, true);
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public boolean isGroundTransportationLodgingEnabled() {
        return TnLEvaluator.DefaultImpls.isVariant$default(getTnLEvaluator(), TnLMVTValue.GroundTransportationLodgingFeatureGate, false, 2, null) && !getIsPackage();
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    /* renamed from: isImageGalleryDefaultGridVariant, reason: from getter */
    public boolean getIsImageGalleryDefaultGridVariant() {
        return this.isImageGalleryDefaultGridVariant;
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    /* renamed from: isPdpDuetSurveyVariant, reason: from getter */
    public boolean getIsPdpDuetSurveyVariant() {
        return this.isPdpDuetSurveyVariant;
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public boolean isRecentReviewsVariant() {
        return getTnLEvaluator().isVariant(TnLMVTValue.PDP_RECENT_REVIEWS, true);
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    /* renamed from: isSRPToPDPExperienceVariant, reason: from getter */
    public boolean getIsSRPToPDPExperienceVariant() {
        return this.isSRPToPDPExperienceVariant;
    }

    public final void logImageAnalytics$hotels_release(@NotNull HotelAnalyticsEvent analyticsType, @NotNull PropertyGalleryAnalyticsData propertyGalleryAnalyticsData) {
        Intrinsics.checkNotNullParameter(analyticsType, "analyticsType");
        Intrinsics.checkNotNullParameter(propertyGalleryAnalyticsData, "propertyGalleryAnalyticsData");
        int i14 = WhenMappings.$EnumSwitchMapping$2[analyticsType.ordinal()];
        Pair pair = (i14 == 1 || i14 == 2 || i14 == 3 || i14 == 4) ? new Pair(getUisPrimeAllHotelProductsForAnalytics$hotels_release(propertyGalleryAnalyticsData.getPropertyId(), propertyGalleryAnalyticsData.getCarouselImageAnalyticsData()), getImageTrackingObject$hotels_release(analyticsType, propertyGalleryAnalyticsData)) : new Pair(null, null);
        UISPrimeData.UISPrimeHotelProducts uISPrimeHotelProducts = (UISPrimeData.UISPrimeHotelProducts) pair.m122967a();
        UISPrimeData.ImageTracking imageTracking = (UISPrimeData.ImageTracking) pair.m122968b();
        logTrackingForImage$hotels_release(propertyGalleryAnalyticsData, CollectionsKt.m123358t1(C41063f.m123532s(uISPrimeHotelProducts != null ? TuplesKt.m122991a(uISPrimeHotelProducts.getSchemaName(), this.gson.m53917x(uISPrimeHotelProducts)) : null, imageTracking != null ? TuplesKt.m122991a(imageTracking.getSchemaName(), this.gson.m53917x(imageTracking)) : null, TuplesKt.m122991a(getPageIdentityTrackingObject().getSchemaName(), this.gson.m53917x(getPageIdentityTrackingObject())))), analyticsType);
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void logImageTrackingEvent(@NotNull PropertyGalleryAnalyticsData propertyGalleryAnalyticsData) {
        Intrinsics.checkNotNullParameter(propertyGalleryAnalyticsData, "propertyGalleryAnalyticsData");
        HotelAnalyticsEvent analyticsEventFromPDPInteractionType$hotels_release = getAnalyticsEventFromPDPInteractionType$hotels_release(propertyGalleryAnalyticsData.getInteraction());
        String propertyId = propertyGalleryAnalyticsData.getPropertyId();
        if (propertyId != null) {
            int i14 = WhenMappings.$EnumSwitchMapping$1[propertyGalleryAnalyticsData.getInteraction().ordinal()];
            if (i14 == 1) {
                if (this.impressionHotelIdList.contains(propertyId)) {
                    return;
                }
                logImageAnalytics$hotels_release(analyticsEventFromPDPInteractionType$hotels_release, propertyGalleryAnalyticsData);
                this.impressionHotelIdList.add(propertyId);
                return;
            }
            if (i14 == 2) {
                if (this.itemClickHotelIdList.contains(propertyId + FlightsConstants.MINUS_OPERATOR + propertyGalleryAnalyticsData.getImageIndex())) {
                    return;
                }
                logImageAnalytics$hotels_release(analyticsEventFromPDPInteractionType$hotels_release, propertyGalleryAnalyticsData);
                this.itemClickHotelIdList.add(propertyId + FlightsConstants.MINUS_OPERATOR + propertyGalleryAnalyticsData.getImageIndex());
                return;
            }
            if (i14 == 3) {
                logImageAnalytics$hotels_release(analyticsEventFromPDPInteractionType$hotels_release, propertyGalleryAnalyticsData);
                return;
            }
            if (i14 != 4) {
                logImageAnalytics$hotels_release(analyticsEventFromPDPInteractionType$hotels_release, propertyGalleryAnalyticsData);
                return;
            }
            ArrayList<String> arrayList = this.galleryImpressionHotelIdList;
            CarouselImageTrackingData carouselImageAnalyticsData = propertyGalleryAnalyticsData.getCarouselImageAnalyticsData();
            if (arrayList.contains(propertyId + FlightsConstants.MINUS_OPERATOR + (carouselImageAnalyticsData != null ? carouselImageAnalyticsData.getImageId() : null))) {
                return;
            }
            logImageAnalytics$hotels_release(analyticsEventFromPDPInteractionType$hotels_release, propertyGalleryAnalyticsData);
            ArrayList<String> arrayList2 = this.galleryImpressionHotelIdList;
            CarouselImageTrackingData carouselImageAnalyticsData2 = propertyGalleryAnalyticsData.getCarouselImageAnalyticsData();
            arrayList2.add(propertyId + FlightsConstants.MINUS_OPERATOR + (carouselImageAnalyticsData2 != null ? carouselImageAnalyticsData2.getImageId() : null));
        }
    }

    public final void logTrackingForImage$hotels_release(@NotNull PropertyGalleryAnalyticsData propertyGalleryAnalyticsData, @NotNull List<Pair<String, String>> customUisPrimeMessageList, @NotNull HotelAnalyticsEvent analyticsType) {
        Intrinsics.checkNotNullParameter(propertyGalleryAnalyticsData, "propertyGalleryAnalyticsData");
        Intrinsics.checkNotNullParameter(customUisPrimeMessageList, "customUisPrimeMessageList");
        Intrinsics.checkNotNullParameter(analyticsType, "analyticsType");
        getHotelEventUtil().logAnalyticsEvent$hotels_release(propertyGalleryAnalyticsData.getLinkName(), propertyGalleryAnalyticsData.getReferrerId(), customUisPrimeMessageList, analyticsType);
    }

    public final void makeStepIndicatorCall() {
        MultiItemSessionInfo multiItemSessionInfo = this.multiItemSession;
        if (multiItemSessionInfo == null) {
            return;
        }
        InterfaceC83962c interfaceC83962cSubscribe = StepIndicatorRepository.DefaultImpls.stepIndicator$default(this.stepIndicatorRepository, 0, "App.Package.Hotels.Info", null, AbstractC46506w0.INSTANCE.m146519c(multiItemSessionInfo != null ? multiItemSessionInfo.getSessionId() : null), null, null, 52, null).subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel.makeStepIndicatorCall.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<Integer, EGResult<C46469e<AndroidMultiItemStepIndicatorQuery.Data>>> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                C46469e<AndroidMultiItemStepIndicatorQuery.Data> data = it.m122971f().getData();
                if ((data != null ? (AndroidMultiItemStepIndicatorQuery.Data) data.data : null) != null) {
                    Map map = HotelDetailViewModel.this.extensions;
                    Component.StepIndicator stepIndicator = Component.StepIndicator.INSTANCE;
                    C46469e<AndroidMultiItemStepIndicatorQuery.Data> data2 = it.m122971f().getData();
                    map.put(stepIndicator, data2 != null ? data2.extensions : null);
                    StepIndicatorResponseAdapter stepIndicatorResponseAdapter = HotelDetailViewModel.this.stepIndicatorAdapter;
                    C46469e<AndroidMultiItemStepIndicatorQuery.Data> data3 = it.m122971f().getData();
                    Intrinsics.m123813h(data3, "null cannot be cast to non-null type com.apollographql.apollo.api.ApolloResponse<com.bex.graphqlmodels.spinner.stepIndicator.AndroidMultiItemStepIndicatorQuery.Data>");
                    C46469e<AndroidMultiItemStepIndicatorQuery.Data> c46469e = data3;
                    ExtensionProvider extensionProvider = HotelDetailViewModel.this.extensionProvider;
                    StepIndicatorData mapped$default = StepIndicatorResponseAdapter.DefaultImpls.toMapped$default(stepIndicatorResponseAdapter, c46469e, extensionProvider != null ? extensionProvider.getExtension(stepIndicator) : null, false, 4, null);
                    if (mapped$default != null) {
                        HotelDetailViewModel.this.getStepIndicatorDataObservable().onNext(mapped$default);
                    }
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void offerReturned(@NotNull HotelOffersResponse offerResponse) {
        Intrinsics.checkNotNullParameter(offerResponse, "offerResponse");
        super.offerReturned(offerResponse);
        if (isVrBrand()) {
            getShowSelectRoomLayout().onNext(Boolean.FALSE);
        } else {
            getShowSelectRoomLayout().onNext(Boolean.TRUE);
        }
        int i14 = WhenMappings.$EnumSwitchMapping$0[offerResponse.getTemplateType().ordinal()];
        if (i14 == 1 || i14 == 2) {
            C78332b<Boolean> showSelectRoomHeading = getShowSelectRoomHeading();
            Boolean bool = Boolean.FALSE;
            showSelectRoomHeading.onNext(bool);
            getShowCommonAmenityText().onNext(bool);
            return;
        }
        C78332b<Boolean> showSelectRoomHeading2 = getShowSelectRoomHeading();
        Boolean bool2 = Boolean.TRUE;
        showSelectRoomHeading2.onNext(bool2);
        getShowCommonAmenityText().onNext(bool2);
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void onAbsSharedUICompleted(@NotNull PropertyUnitCategorization propertyUnit) {
        PropertyUnitCategorization.Title1 title;
        Intrinsics.checkNotNullParameter(propertyUnit, "propertyUnit");
        HotelSearchParams hotelSearchParams = this.cachedParams;
        if (hotelSearchParams == null) {
            PropertyUnitCategorization.ErrorMessage errorMessage = propertyUnit.getErrorMessage();
            onAbsSharedUIPropertyOfferFallbackError((errorMessage == null || (title = errorMessage.getTitle()) == null) ? null : title.getText());
            return;
        }
        HotelOffersResponse hotelOffersResponse = new HotelOffersResponse();
        HotelGraphQLOfferExtensionsKt.toHotelOffersResponse(propertyUnit, hotelSearchParams.getShopWithPoints(), hotelOffersResponse);
        HotelGraphQLInfoExtensionsKt.populateCheckInCheckOut(hotelOffersResponse, hotelSearchParams.getCheckIn(), hotelSearchParams.getCheckOut());
        hotelOffersResponse.hotelId = propertyUnit.getId();
        updatePropertyOffer(true, hotelOffersResponse);
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void onAbsSharedUIFallback(@NotNull PropertyUnitCategorization propertyUnit) {
        PropertyUnitCategorization.Title1 title;
        PropertyUnitCategorization.Title1 title2;
        Intrinsics.checkNotNullParameter(propertyUnit, "propertyUnit");
        HotelSearchParams hotelSearchParams = this.cachedParams;
        String text = null;
        if (hotelSearchParams == null) {
            PropertyUnitCategorization.ErrorMessage errorMessage = propertyUnit.getErrorMessage();
            if (errorMessage != null && (title = errorMessage.getTitle()) != null) {
                text = title.getText();
            }
            onAbsSharedUIPropertyOfferFallbackError(text);
            return;
        }
        HotelOffersResponse hotelOffersResponse = new HotelOffersResponse();
        HotelGraphQLOfferExtensionsKt.toHotelOffersResponse(propertyUnit, hotelSearchParams.getShopWithPoints(), hotelOffersResponse);
        HotelGraphQLInfoExtensionsKt.populateCheckInCheckOut(hotelOffersResponse, hotelSearchParams.getCheckIn(), hotelSearchParams.getCheckOut());
        hotelOffersResponse.hotelId = propertyUnit.getId();
        updatePropertyOffer(false, hotelOffersResponse);
        List<PropertyUnitCategorization.Unit> listM221112y = propertyUnit.m221112y();
        if (listM221112y == null || listM221112y.isEmpty()) {
            PropertyUnitCategorization.ErrorMessage errorMessage2 = propertyUnit.getErrorMessage();
            if (errorMessage2 != null && (title2 = errorMessage2.getTitle()) != null) {
                text = title2.getText();
            }
            onAbsSharedUIPropertyOfferFallbackError(text);
        }
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void onAbsSharedUIPropertyOfferError(@NotNull Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        setPropertyOfferError(error);
        this.hotelInfoManager.getThrowableErrorSubject().onNext(error);
        if (!RetrofitUtils.isNetworkError(error)) {
            this.hotelInfoManager.getApiErrorSubject().onNext(new ApiError(ApiError.Code.GRAPHQL_OFFER_ERROR, error));
        } else {
            this.hotelInfoManager.getAbsOfferErrorSubject().onNext(RetrofitUtils.getNetworkError(error));
        }
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void onDestroy() {
        super.onDestroy();
        this.hotelInfoManager.onDestroy();
        this.extensions.remove(Component.StepIndicator.INSTANCE);
        this.apiSubscriptions.m264282e();
        getCompositeDisposable().m264282e();
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void onDetailsViewScrollPositionChanged(int scrollPx, boolean isDarkModeOn) {
        updateCarouselScrollPosition(scrollPx);
        if (scrollPx > this.galleryCarouselHeight * 0.6d) {
            updateLodgingStatusBar(false);
            updateLodgingToolbarType(isDarkModeOn ? EnumC54975x.f217496e : EnumC54975x.f217497f);
        } else {
            updateLodgingStatusBar(true);
            updateLodgingToolbarType(EnumC54975x.f217499h);
        }
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void onGalleryCarouselHeightChanged(int carouselHeight) {
        if (this.galleryCarouselHeight == 0) {
            this.galleryCarouselHeight = carouselHeight;
        }
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void onNewCalendarDateChanged(LocalDate newStartDate, LocalDate newEndDate, boolean fireUISPrimeCalenderCloseEvent) throws IllegalArgumentException {
        super.onNewCalendarDateChanged(newStartDate, newEndDate, fireUISPrimeCalenderCloseEvent);
        if (fireUISPrimeCalenderCloseEvent) {
            getHotelTracking().trackAvailabilityCalendarDoneClick();
        }
        changeDates(newStartDate, newEndDate);
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void onNewTravelersSelected(@NotNull TravelerSelectionInfo travelerSelectionInfo) throws IllegalArgumentException {
        Intrinsics.checkNotNullParameter(travelerSelectionInfo, "travelerSelectionInfo");
        super.onNewTravelersSelected(travelerSelectionInfo);
        changeTravelers(travelerSelectionInfo);
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void onOneLoyaltyPointsToggle() {
        super.onOneLoyaltyPointsToggle();
        this.toggleSWPonPDP.invoke();
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void onRoomSelection(@NotNull Pair<HotelOffersResponse.HotelRoomResponse, Boolean> pair) {
        Intrinsics.checkNotNullParameter(pair, "pair");
        if (pair.m122970e().payLaterOffer == null) {
            getRoomPriceOptionSelectedSubject().onNext(pair);
            return;
        }
        if (pair.m122971f().booleanValue()) {
            getHotelTracking().trackHotelRoomSelectedFromRoomDetails();
        } else {
            getHotelTracking().trackLinkHotelRoomSelected();
        }
        getHotelTracking().trackHotelEtp();
        getShowETPBottomSheetSubject().onNext(pair);
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void onSharedUIPropertySummaryError(@NotNull Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        setPropertySummaryError(error);
        this.hotelInfoManager.getThrowableErrorSubject().onNext(error);
        if (!RetrofitUtils.isNetworkError(error)) {
            this.hotelInfoManager.getApiErrorSubject().onNext(new ApiError(ApiError.Code.HOTEL_INFO_RETROFIT_ERROR, error));
        } else {
            this.hotelInfoManager.getSummaryErrorSubject().onNext(RetrofitUtils.getNetworkError(error));
        }
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void onSharedUIPropertySummarySuccess(@NotNull PropertySummaryQuery.PropertyInfo propertyInfo) {
        Intrinsics.checkNotNullParameter(propertyInfo, "propertyInfo");
        this.hotelInfoManager.getPropertyInfoSubject().onNext(propertyInfo);
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    @NotNull
    public String pricePerDescriptor() {
        return getStringSource().fetch(C15181R.string.per_night_per_room);
    }

    public final void refresh() {
        String hotelId;
        HotelDetailViewModel hotelDetailViewModel;
        HotelSearchParams hotelSearchParams = this.cachedParams;
        if (hotelSearchParams == null || (hotelId = getHotelId()) == null) {
            return;
        }
        HotelSearchParams.Builder builderNewParamBuilder = newParamBuilder();
        HotelSearchParams.Builder.from$default(builderNewParamBuilder, hotelSearchParams, false, 2, null).shopWithPoints(!TnLEvaluator.DefaultImpls.isVariant$default(getTnLEvaluator(), TnLMVTValue.ONE_KEY_LOYALTY_LODGING_DEFAULT_TOGGLE_OFF, false, 2, null));
        HotelSearchParams hotelSearchParamsBuild = builderNewParamBuilder.build();
        if (hotelSearchParamsBuild.isDatelessSearch()) {
            fetchDatelessInfo(hotelSearchParamsBuild, hotelId, getHotelFeeType());
            hotelDetailViewModel = this;
        } else {
            hotelDetailViewModel = this;
            hotelDetailViewModel.fetchOffers(hotelSearchParamsBuild, hotelId, null, getHotelFeeType(), getSearchOfferData());
        }
        hotelDetailViewModel.refreshProperty();
        hotelDetailViewModel.hotelSearchManager.prefetchSearch(hotelSearchParamsBuild);
        hotelDetailViewModel.searchParamsChanged = true;
        hotelDetailViewModel.changeSearchParams = hotelSearchParamsBuild;
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public int relevantContentBucketValue() {
        return TnLEvaluator.DefaultImpls.getEvaluationData$default(getTnLEvaluator(), TnLMVTValue.RELEVANT_CONTENT_DETAIL_DISPLAY, false, 2, null).getBucketValue();
    }

    public final void setAnalyticsLogger(@NotNull AnalyticsLogger analyticsLogger) {
        Intrinsics.checkNotNullParameter(analyticsLogger, "<set-?>");
        this.analyticsLogger = analyticsLogger;
    }

    public final void setApiSubscriptions(@NotNull C83961b c83961b) {
        Intrinsics.checkNotNullParameter(c83961b, "<set-?>");
        this.apiSubscriptions = c83961b;
    }

    public final void setHotelEventUtil(@NotNull HotelEventsUtil hotelEventsUtil) {
        Intrinsics.checkNotNullParameter(hotelEventsUtil, "<set-?>");
        this.hotelEventUtil = hotelEventsUtil;
    }

    public final void setMultiItemSession(MultiItemSessionInfo multiItemSessionInfo) {
        this.multiItemSession = multiItemSessionInfo;
    }

    public final void setSearchParamsChanged(boolean z14) {
        this.searchParamsChanged = z14;
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public boolean shouldAddStatusBarToPDP() {
        return this.productFlavourFeatureConfig.shouldAddStatusBarToPDP();
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public boolean shouldDisplayDetailedPricePerDescription() {
        return false;
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public boolean shouldDisplayImprovedRoomSelection() {
        return true;
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public boolean shouldDisplayPriceIncludesTaxMessage() {
        return false;
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public boolean shouldDisplaySelectRoomOption() {
        return false;
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public boolean shouldShowDualPrice() {
        return true;
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public boolean shouldShowPriceInfoIcon(boolean isVisible) {
        return !StringsKt.m130339n0(getPriceInfoMsg());
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public boolean shouldShowStrikeThroughPrice(HotelRate rate) {
        return (rate != null ? rate.priceToShowUsers : 0.0f) < (rate != null ? rate.strikethroughPrice : 0.0f);
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public boolean showFeeType() {
        return false;
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public boolean showFeesIncludedNotIncluded() {
        return true;
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public boolean showPriceMessages(@NotNull HotelRate rate) {
        Intrinsics.checkNotNullParameter(rate, "rate");
        List<HotelRate.LodgingMessage> list = rate.priceMessages;
        return !(list == null || list.isEmpty());
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void trackAllAmenitiesClick() {
        getHotelTracking().trackAllAmenitiesClick();
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void trackCleanlinessSeeAllClick() {
        getHotelTracking().trackCleanlinessSeeAllClick();
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void trackHotelDetailBookPhoneClick() {
        getHotelTracking().trackLinkHotelDetailBookPhoneClick();
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void trackHotelDetailGalleryClick(boolean isRoomDetails) {
        if (isRoomDetails) {
            getHotelTracking().trackHotelGalleryClickFromRoomDetails();
        } else {
            getHotelTracking().trackDetailGalleryClick();
        }
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void trackHotelDetailLoad(boolean isRoomSoldOut) {
        HotelSearchParams hotelSearchParamsM246049e = getParamsSubject().m246049e();
        if (hotelSearchParamsM246049e != null) {
            boolean zIsDatelessSearch = hotelSearchParamsM246049e.isDatelessSearch();
            HotelTracking hotelTracking = getHotelTracking();
            HotelOffersResponse hotelOffersResponse = getHotelOffersResponse();
            boolean zHasEtpOffer = hasEtpOffer(getHotelOffersResponse());
            boolean isCurrentLocationSearch = getIsCurrentLocationSearch();
            Boolean boolM246049e = getAllRoomsSoldOut().m246049e();
            hotelTracking.trackPageLoadHotelInfosite(hotelOffersResponse, hotelSearchParamsM246049e, zHasEtpOffer, isCurrentLocationSearch, boolM246049e != null ? boolM246049e.booleanValue() : false, isRoomSoldOut, getLoadTimeData(), this.swpEnabled, zIsDatelessSearch, !zIsDatelessSearch, false, this.carnivalTracking, this.appsFlyerTracking);
        }
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void trackHotelDetailMapPinClick() {
        getHotelTracking().trackInfositeSharedUIMapPinClick();
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void trackHotelDetailMapViewClick() {
        getHotelTracking().trackHotelDetailMapView();
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void trackHotelDetailRoomGalleryClick() {
        getHotelTracking().trackHotelDetailRoomGalleryClick();
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void trackHotelDetailSelectRoomClick() {
        getHotelTracking().trackLinkHotelDetailSelectRoom();
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void trackHotelPdpRendered() {
        if (getTnLEvaluator().isVariant(TnLMVTValue.RENDERING_TRACKING_ON_PDP_HOTEL_DETAILS, true)) {
            HotelEventsUtil.logAnalyticsEvent$hotels_release$default(getHotelEventUtil(), HotelDetailConstants.HOTELS_PDP_RENDERED_LINK_NAME, HotelDetailConstants.HOTELS_PDP_RENDERED, null, 4, null);
        }
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void trackHotelRenovationInfoClick() {
        getHotelTracking().trackHotelRenovationInfo();
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void trackHotelResortFeeInfoClick() {
        getHotelTracking().trackHotelResortFeeInfo();
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void trackHotelRoomDetailsClick() {
        getHotelTracking().trackRoomDetailsClick();
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void trackHotelViewBookClick() {
        getHotelTracking().trackLinkHotelViewRoomClick();
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void trackImageLoadLatency(ImageDownloadStatus it) {
        if (it == null || !it.getSucceeded()) {
            return;
        }
        getHotelTracking().trackImageLoadLatency(it.getDownloadTimeInSec());
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void trackSharedUIPDPMapExposure() {
        getHotelTracking().trackSharedUIHotelDetailMapView();
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void updateFirstCarouselImage(@NotNull String imageUrl) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        InterfaceC5597e0<ProductCarouselConfigState> interfaceC5597e0 = this._productCarouselUiConfigState;
        while (true) {
            ProductCarouselConfigState value = interfaceC5597e0.getValue();
            String str = imageUrl;
            if (interfaceC5597e0.compareAndSet(value, ProductCarouselConfigState.m81931b(value, null, 0, false, str, false, false, 55, null))) {
                return;
            } else {
                imageUrl = str;
            }
        }
    }

    @Override // com.expedia.hotels.infosite.details.BaseHotelDetailViewModel
    public void updateLodgingStatusBar(boolean isBarTransparent) {
        InterfaceC5597e0<LodgingStatusBarUiState> interfaceC5597e0 = this._statusBarState;
        interfaceC5597e0.mo25601h(interfaceC5597e0.getValue().m27718a(isBarTransparent));
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updatePropertyOffer(boolean r5, @org.jetbrains.annotations.NotNull com.expedia.bookings.data.hotels.HotelOffersResponse r6) {
        /*
            r4 = this;
            java.lang.String r0 = "offerResponse"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r6.absSharedUIReady = r5
            r0 = 1
            r1 = 0
            if (r5 == 0) goto Ld
        Lb:
            r5 = r1
            goto L2c
        Ld:
            java.util.List<com.expedia.bookings.data.hotels.HotelOffersResponse$HotelRoomResponse> r5 = r6.hotelRoomResponse
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = com.expedia.bookings.utils.CollectionUtils.isEmpty(r5)
            if (r5 == 0) goto Lb
            vt3.a r5 = r4.getParamsSubject()
            java.lang.Object r5 = r5.m246049e()
            com.expedia.bookings.data.hotels.HotelSearchParams r5 = (com.expedia.bookings.data.hotels.HotelSearchParams) r5
            if (r5 == 0) goto L28
            boolean r5 = r5.isDatelessSearch()
            goto L29
        L28:
            r5 = r1
        L29:
            if (r5 != 0) goto Lb
            r5 = r0
        L2c:
            vt3.a r2 = r4.getAllRoomsSoldOut()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r5)
            r2.onNext(r3)
            if (r5 == 0) goto L42
            vt3.b r5 = r4.getTotalPriceMessageStream()
            java.lang.String r2 = ""
            r5.onNext(r2)
        L42:
            vt3.a r5 = r4.getParamsSubject()
            java.lang.Object r5 = r5.m246049e()
            com.expedia.bookings.data.hotels.HotelSearchParams r5 = (com.expedia.bookings.data.hotels.HotelSearchParams) r5
            r2 = 0
            if (r5 == 0) goto L54
            r3 = 3
            ma.w0 r2 = com.expedia.bookings.extensions.HotelSearchParamsGraphQLExtensionsKt.toCriteria$default(r5, r2, r1, r3, r2)
        L54:
            if (r2 == 0) goto L68
            java.lang.String r5 = r4.getHotelId()
            if (r5 == 0) goto L68
            vt3.b r1 = r4.getShowSimilarProperties()
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r5, r2)
            r1.onNext(r3)
        L68:
            r4.setOffersReady(r0)
            com.expedia.hotels.utils.HotelInfoManager r4 = r4.hotelInfoManager
            vt3.b r4 = r4.getPropertyOffersSubject()
            r4.onNext(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel.updatePropertyOffer(boolean, com.expedia.bookings.data.hotels.HotelOffersResponse):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelDetailViewModel(@NotNull final StringSource stringSource, @NotNull BrandNameSource brandNameSource, @NotNull ABTestEvaluator abTestEvaluator, @NotNull TnLEvaluator tnLEvaluator, @NotNull IUserStateManager userStateManager, @NotNull PhoneCallUtil phoneCallUtilImpl, @NotNull AssetManager assetManager, @NotNull LoyaltyUtil loyaltyUtil, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull IFetchResources resourceSource, @NotNull HotelInfoToolbarViewModel hotelInfoToolbarViewModel, @NotNull final HotelCalendarDirections hotelCalendarDirections, @NotNull InfoSiteWidgetManager infoSiteWidgetManager, @NotNull HotelInfoManager hotelInfoManager, @NotNull HotelSearchManager hotelSearchManager, @NotNull HotelErrorTracking errorTracking, @NotNull CalendarRules calendarRules, @NotNull CarnivalTracking carnivalTracking, @NotNull AppsFlyerTracking appsFlyerTracking, @NotNull SystemEventLogger systemEventLogger, @NotNull FeatureSource featureSource, @NotNull HotelTracking hotelTracking, @NotNull NamedDrawableFinder namedDrawableFinder, @NotNull IPOSInfoProvider posInfoProvider, @NotNull C78332b<PriceDetailData> roomOptionSelectedSubject, @NotNull Function1<InlineNotification, UDSBannerWidgetViewModel> udsBannerWidgetViewModelFactory, @NotNull StepIndicatorRepository stepIndicatorRepository, @NotNull StepIndicatorResponseAdapter stepIndicatorAdapter, @NotNull AppTestingStateSource appTestingStateSource, @NotNull UDSDatePickerFactory udsDatePickerFactory, @NotNull CustomDateTitleProvider customDateTitleProvider, @NotNull CalendarTracking calendarTracking, @NotNull Map<Component, Map<String, Object>> extensions, ExtensionProvider extensionProvider, StepIndicatorTracking stepIndicatorTracking, @NotNull HotelConfig hotelConfig, @NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig, @NotNull GuestRatingFormatter guestRatingFormatter, @NotNull BuildConfigProvider buildConfigProvider, @NotNull CurrencyCodeProvider currencyCodeProvider, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull UserLoginClosedListener userLoginStateCloseListener, @NotNull SnackbarProvider snackBarProvider, @NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull NewGrowthViewModel growthViewModel, @NotNull GrowthMobileProvider growthMobileProvider, @NotNull ScreenshotDetector screenshotDetector, @NotNull ShareScreenshot shareScreenshot, @NotNull InterfaceC84103o0 coroutineScope, @NotNull MesoEventCollectorDataSource mesoEventCollectorDataSource, @NotNull RemoteLogger remoteLogger, @NotNull PdpKeyComponents pdpKeyComponents, @NotNull PackagesPDPKeyComponents packagesPDPKeyComponents, @NotNull HotelPDPBannerHelper hotelPDPBannerHelper, @NotNull HotelLauncher hotelLauncher, @NotNull final InterfaceC79132l lodgingPriceAlertsViewModel, @NotNull ShareBannerProvider shareBannerProvider, @NotNull DeviceTypeProvider deviceTypeProvider, @NotNull LocaleProvider localeProvider, @NotNull final LodgingPriceAlertsDataPersistence lodgingPricesAlertsDataPersistence, @NotNull InterfaceC77553f lodgingPriceAlertsActionHandler, @NotNull InterfaceC87968d permissionRequesterHandler) {
        super(hotelInfoToolbarViewModel, stringSource, abTestEvaluator, tnLEvaluator, userStateManager, resourceSource, infoSiteWidgetManager, phoneCallUtilImpl, assetManager, loyaltyUtil, guestRatingFormatter, pointOfSaleSource, calendarRules, featureSource, namedDrawableFinder, posInfoProvider, systemEventLogger, hotelTracking, appTestingStateSource, udsDatePickerFactory, calendarTracking, stepIndicatorTracking, hotelConfig, productFlavourFeatureConfig, buildConfigProvider, currencyCodeProvider, userLoginStateChangeListener, userLoginStateCloseListener, snackBarProvider, rumTrackerProvider, growthViewModel, growthMobileProvider, screenshotDetector, shareScreenshot, coroutineScope, mesoEventCollectorDataSource, remoteLogger, pdpKeyComponents, packagesPDPKeyComponents, hotelPDPBannerHelper, hotelLauncher, null, lodgingPriceAlertsViewModel, shareBannerProvider, localeProvider, lodgingPricesAlertsDataPersistence, lodgingPriceAlertsActionHandler, permissionRequesterHandler);
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(brandNameSource, "brandNameSource");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(phoneCallUtilImpl, "phoneCallUtilImpl");
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        Intrinsics.checkNotNullParameter(loyaltyUtil, "loyaltyUtil");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(resourceSource, "resourceSource");
        Intrinsics.checkNotNullParameter(hotelInfoToolbarViewModel, "hotelInfoToolbarViewModel");
        Intrinsics.checkNotNullParameter(hotelCalendarDirections, "hotelCalendarDirections");
        Intrinsics.checkNotNullParameter(infoSiteWidgetManager, "infoSiteWidgetManager");
        Intrinsics.checkNotNullParameter(hotelInfoManager, "hotelInfoManager");
        Intrinsics.checkNotNullParameter(hotelSearchManager, "hotelSearchManager");
        Intrinsics.checkNotNullParameter(errorTracking, "errorTracking");
        Intrinsics.checkNotNullParameter(calendarRules, "calendarRules");
        Intrinsics.checkNotNullParameter(carnivalTracking, "carnivalTracking");
        Intrinsics.checkNotNullParameter(appsFlyerTracking, "appsFlyerTracking");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        Intrinsics.checkNotNullParameter(hotelTracking, "hotelTracking");
        Intrinsics.checkNotNullParameter(namedDrawableFinder, "namedDrawableFinder");
        Intrinsics.checkNotNullParameter(posInfoProvider, "posInfoProvider");
        Intrinsics.checkNotNullParameter(roomOptionSelectedSubject, "roomOptionSelectedSubject");
        Intrinsics.checkNotNullParameter(udsBannerWidgetViewModelFactory, "udsBannerWidgetViewModelFactory");
        Intrinsics.checkNotNullParameter(stepIndicatorRepository, "stepIndicatorRepository");
        Intrinsics.checkNotNullParameter(stepIndicatorAdapter, "stepIndicatorAdapter");
        Intrinsics.checkNotNullParameter(appTestingStateSource, "appTestingStateSource");
        Intrinsics.checkNotNullParameter(udsDatePickerFactory, "udsDatePickerFactory");
        Intrinsics.checkNotNullParameter(customDateTitleProvider, "customDateTitleProvider");
        Intrinsics.checkNotNullParameter(calendarTracking, "calendarTracking");
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        Intrinsics.checkNotNullParameter(hotelConfig, "hotelConfig");
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        Intrinsics.checkNotNullParameter(guestRatingFormatter, "guestRatingFormatter");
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
        Intrinsics.checkNotNullParameter(deviceTypeProvider, "deviceTypeProvider");
        Intrinsics.checkNotNullParameter(localeProvider, "localeProvider");
        Intrinsics.checkNotNullParameter(lodgingPricesAlertsDataPersistence, "lodgingPricesAlertsDataPersistence");
        Intrinsics.checkNotNullParameter(lodgingPriceAlertsActionHandler, "lodgingPriceAlertsActionHandler");
        Intrinsics.checkNotNullParameter(permissionRequesterHandler, "permissionRequesterHandler");
        this.brandNameSource = brandNameSource;
        this.infoSiteWidgetManager = infoSiteWidgetManager;
        this.hotelInfoManager = hotelInfoManager;
        this.hotelSearchManager = hotelSearchManager;
        this.errorTracking = errorTracking;
        this.calendarRules = calendarRules;
        this.carnivalTracking = carnivalTracking;
        this.appsFlyerTracking = appsFlyerTracking;
        this.systemEventLogger = systemEventLogger;
        this.featureSource = featureSource;
        this.hotelTracking = hotelTracking;
        this.posInfoProvider = posInfoProvider;
        this.roomOptionSelectedSubject = roomOptionSelectedSubject;
        this.udsBannerWidgetViewModelFactory = udsBannerWidgetViewModelFactory;
        this.stepIndicatorRepository = stepIndicatorRepository;
        this.stepIndicatorAdapter = stepIndicatorAdapter;
        this.customDateTitleProvider = customDateTitleProvider;
        this.extensions = extensions;
        this.extensionProvider = extensionProvider;
        this.productFlavourFeatureConfig = productFlavourFeatureConfig;
        this.deviceTypeProvider = deviceTypeProvider;
        C78331a<EnumC54975x> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this._detailsToolbarType = c78331aM246046c;
        this._productCarouselUiConfigState = C5629u0.m25784a(new ProductCarouselConfigState(null, 0, false, null, false, false, 63, null));
        boolean z14 = true;
        this._statusBarState = C5629u0.m25784a(new LodgingStatusBarUiState(false, 1, null));
        C78331a<Unit> c78331aM246046c2 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c2, "create(...)");
        this._fullScreenGallerySubject = c78331aM246046c2;
        this.selectedHotelState = C5629u0.m25784a(null);
        this.shouldShowVipAccessInfo = true;
        this.isSRPToPDPExperienceVariant = TnLEvaluator.DefaultImpls.isVariant$default(tnLEvaluator, TnLMVTValue.SRP_TO_PDP_NAVIGATION_EXPERIENCE, false, 2, null);
        if (!TnLEvaluator.DefaultImpls.isVariant$default(tnLEvaluator, TnLMVTValue.PDP_DUET_INTEGRATION, false, 2, null) && !TnLEvaluator.DefaultImpls.isVariant$default(tnLEvaluator, TnLMVTValue.PDP_DUET_VRBO_INTEGRATION, false, 2, null)) {
            z14 = false;
        }
        this.isPdpDuetSurveyVariant = z14;
        this.isImageGalleryDefaultGridVariant = tnLEvaluator.isVariant(TnLMVTValue.IMAGE_GALLERY_DEFAULT_GRID, false);
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.fetchInProgressSubject = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.fetchCancelledSubject = c78332bM246056c2;
        C78332b<Unit> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.stopLoadingDetailSubject = c78332bM246056c3;
        C78332b<Unit> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.retryReviewAndStepIndicatorCallSubject = c78332bM246056c4;
        C78332b<Pair<Function0<Unit>, Function0<Unit>>> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.noInternetErrorSubject = c78332bM246056c5;
        C78332b<Pair<Function0<Unit>, Function0<Unit>>> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.timeoutErrorSubject = c78332bM246056c6;
        this.apiSubscriptions = new C83961b();
        this.gson = new C19427e();
        this.itemClickHotelIdList = new ArrayList<>();
        this.impressionHotelIdList = new ArrayList<>();
        this.galleryImpressionHotelIdList = new ArrayList<>();
        hotelInfoManager.init(this);
        InterfaceC83962c interfaceC83962cSubscribe = getParamsSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(HotelSearchParams hotelSearchParams) {
                String travelerAndRoomString;
                HotelDetailViewModel.this.cachedParams = hotelSearchParams;
                LocalDate checkIn = hotelSearchParams.getCheckIn();
                LocalDate checkOut = hotelSearchParams.getCheckOut();
                HotelDetailViewModel.this.getSearchInfoObservable().onNext((checkIn == null || checkOut == null || !Intrinsics.m123810e(HotelDetailViewModel.this.isDatelessObservable().m246049e(), Boolean.FALSE)) ? stringSource.fetch(C15181R.string.hotel_results_select_dates_button) : stringSource.fetchWithPhrase(C10001R.string.start_dash_end_date_range_TEMPLATE, C41077t.m123594n(TuplesKt.m122991a("startdate", hotelCalendarDirections.getStartDateString(checkIn)), TuplesKt.m122991a("enddate", LocaleBasedDateFormatUtils.formatLocalDateToMMMd(checkOut)))));
                C78332b<String> roomAndGuestStringSubject = HotelDetailViewModel.this.getRoomAndGuestStringSubject();
                if (HotelDetailViewModel.this.productFlavourFeatureConfig.shouldRemoveRoomsTexts()) {
                    Intrinsics.m123812g(hotelSearchParams);
                    travelerAndRoomString = HotelSearchParamsExtensionKt.getTravelerString(hotelSearchParams, stringSource);
                } else {
                    Intrinsics.m123812g(hotelSearchParams);
                    travelerAndRoomString = HotelSearchParamsExtensionKt.getTravelerAndRoomString(hotelSearchParams, stringSource);
                }
                roomAndGuestStringSubject.onNext(travelerAndRoomString);
                HotelDetailViewModel.this.setCurrentLocationSearch(hotelSearchParams.getSuggestion().isCurrentLocationSearch());
                HotelDetailViewModel.this.swpEnabled = hotelSearchParams.getShopWithPoints();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
        this.apiSubscriptions.mo25118a(ObservableExtensionsKt.subscribeObserver(hotelInfoManager.getCombinedOfferSuccessSubject(), getHotelOffersSubject()));
        this.apiSubscriptions.mo25118a(hotelInfoManager.getInfoSuccessSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel.2
            @Override // zs3.InterfaceC88517g
            public final void accept(HotelOffersResponse hotelOffersResponse) {
                HotelDetailViewModel.this.getHotelOffersSubject().onNext(hotelOffersResponse);
            }
        }));
        this.apiSubscriptions.mo25118a(hotelInfoManager.getCombinedOfferSuccessSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel.3
            @Override // zs3.InterfaceC88517g
            public final void accept(HotelOffersResponse hotelOffersResponse) {
                HotelDetailViewModel.this.isDatelessObservable().onNext(Boolean.valueOf(hotelOffersResponse.checkInDate == null && hotelOffersResponse.checkOutDate == null));
            }
        }));
        InterfaceC83962c interfaceC83962cSubscribe2 = roomOptionSelectedSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel.4
            @Override // zs3.InterfaceC88517g
            public final void accept(PriceDetailData priceDetailData) {
                PriceDetailData priceDetailsDataForWebView = HotelDetailViewModel.this.getPriceDetailsDataForWebView();
                if (priceDetailsDataForWebView != null) {
                    HotelOffersResponse.HotelRoomResponse hotelRoomResponse = priceDetailData.getHotelRoomResponse().isPayLater ? priceDetailsDataForWebView.getHotelRoomResponse().payLaterOffer : priceDetailsDataForWebView.getHotelRoomResponse();
                    Intrinsics.m123812g(hotelRoomResponse);
                    priceDetailData = new PriceDetailData(hotelRoomResponse, priceDetailsDataForWebView.getRoomIndex(), priceDetailsDataForWebView.getHotelId());
                }
                HotelDetailViewModel.this.setSelectedRoomIndex(priceDetailData.getRoomIndex());
                HotelDetailViewModel.this.getRoomPriceOptionSelectedSubject().onNext(new Pair<>(priceDetailData.getHotelRoomResponse(), Boolean.FALSE));
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, getCompositeDisposable());
        InterfaceC83962c interfaceC83962cSubscribe3 = getVipMessagingCardClickSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel.5
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                HotelDetailViewModel.this.getHotelTracking().trackVIPMessagingCardClickOnHIS();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, getCompositeDisposable());
        InterfaceC83962c interfaceC83962cSubscribe4 = getHotelSelectedObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel.6
            @Override // zs3.InterfaceC88517g
            public final void accept(Hotel hotel) {
                Image image;
                HotelDetailViewModel.this.getSelectedHotelState().mo25601h(hotel);
                HotelDetailViewModel.this.updateIsMESOAdOnCarousel(hotel.getIsMESOAd());
                List<Image> hotelImageList = hotel.getHotelImageList();
                if (hotelImageList == null || (image = (Image) CollectionsKt.firstOrNull(hotelImageList)) == null) {
                    return;
                }
                HotelDetailViewModel.this.updateFirstCarouselImage(image.m120543g());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe4, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe4, getCompositeDisposable());
        registerErrorSubscriptions();
        if (shouldShowPriceAlertsComponents()) {
            InterfaceC83962c interfaceC83962cSubscribe5 = getParamsSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel.7
                @Override // zs3.InterfaceC88517g
                public final void accept(HotelSearchParams hotelSearchParams) {
                    Intrinsics.m123812g(hotelSearchParams);
                    AbstractC46506w0 criteria$default = HotelSearchParamsGraphQLExtensionsKt.toCriteria$default(hotelSearchParams, null, false, 3, null);
                    String hotelId = HotelDetailViewModel.this.getHotelId();
                    if (hotelId == null) {
                        return;
                    }
                    lodgingPriceAlertsViewModel.mo249439X(lodgingPricesAlertsDataPersistence.isHotelPriceAlertsSheetFirstTime());
                    lodgingPriceAlertsViewModel.mo249435N0((PropertySearchCriteriaInput) criteria$default.m146515a());
                    lodgingPriceAlertsViewModel.mo249433E1(hotelId);
                }
            });
            Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe5, "subscribe(...)");
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe5, getCompositeDisposable());
        }
        this.toggleSWPonPDP = new Function0() { // from class: com.expedia.hotels.infosite.details.viewModel.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HotelDetailViewModel.toggleSWPonPDP$lambda$10(this.f52678d);
            }
        };
    }

    public static /* synthetic */ void getApiSubscriptions$annotations() {
    }
}
