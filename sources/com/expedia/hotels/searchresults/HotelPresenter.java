package com.expedia.hotels.searchresults;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewStub;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.webkit.WebHistoryItem;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.view.AbstractC4128r;
import androidx.view.C4151y;
import androidx.view.InterfaceC4149x;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.account.user.IUserStateManager;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.checkout.CheckoutIdentifiers;
import com.expedia.bookings.androidcommon.checkout.WebCheckoutCookieManager;
import com.expedia.bookings.androidcommon.checkout.WebCheckoutView;
import com.expedia.bookings.androidcommon.checkout.WebViewHeaderProvider;
import com.expedia.bookings.androidcommon.checkout.WebViewViewModel;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.dialog.DialogFactory;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.loading.LoadingOverlayWidget;
import com.expedia.bookings.androidcommon.navigation.HotelLauncher;
import com.expedia.bookings.androidcommon.presenter.Presenter;
import com.expedia.bookings.androidcommon.presenter.transition.LeftToRightTransition;
import com.expedia.bookings.androidcommon.presenter.transition.ScaleTransition;
import com.expedia.bookings.androidcommon.screenshotdetector.ScreenshotSharingProviderConfirmation;
import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModel;
import com.expedia.bookings.androidcommon.socialshare.ShareBannerProvider;
import com.expedia.bookings.androidcommon.socialshare.ShareParams;
import com.expedia.bookings.androidcommon.socialshare.StateShareParams;
import com.expedia.bookings.androidcommon.tracking.EGMapMemoryLogger;
import com.expedia.bookings.androidcommon.trips.TripsViewDataHandler;
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.androidcommon.utils.AffiliateTokenSource;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.apollographql.type.InteractionEventName;
import com.expedia.bookings.data.ApiError;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.hotels.Hotel;
import com.expedia.bookings.data.hotels.HotelKt;
import com.expedia.bookings.data.hotels.HotelOffersResponse;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.data.hotels.HotelTrackingInfo;
import com.expedia.bookings.data.hotels.ReservationDates;
import com.expedia.bookings.data.hotels.RoomParamsData;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.deeplink.DeeplinkSourceInfo;
import com.expedia.bookings.deeplink.DeeplinkSourceInfoKt;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.extensions.UrlExtensionsKt;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.platformfeatures.utils.ItinConfirmationType;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.survey.QualtricsSurvey;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.RxKt;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import com.expedia.bookings.utils.navigation.ItinCheckoutUtil;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.Navigation;
import com.expedia.flights.pricedrop.dialog.PriceDropProtectionTermsFragment;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.checkout.HotelCreateTripViewModel;
import com.expedia.hotels.checkout.HotelWebCheckoutViewViewModel;
import com.expedia.hotels.checkout.HotelWebCheckoutViewViewModelKt;
import com.expedia.hotels.dagger.HotelViewInjector;
import com.expedia.hotels.deeplink.HotelDeepLinkHandler;
import com.expedia.hotels.deeplink.HotelExtras;
import com.expedia.hotels.deeplink.HotelLandingPage;
import com.expedia.hotels.error.HotelErrorPresenter;
import com.expedia.hotels.infosite.HotelDetailPresenter;
import com.expedia.hotels.infosite.HotelDetailPresenterViewModel;
import com.expedia.hotels.infosite.details.BaseHotelDetailViewModel;
import com.expedia.hotels.infosite.details.duetSurvey.ToolbarDuetSurveyImpl;
import com.expedia.hotels.infosite.details.map.BaseHotelMapViewModel;
import com.expedia.hotels.infosite.details.toolbar.HotelDetailsLodgingToolbar;
import com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel;
import com.expedia.hotels.main.HotelActivity;
import com.expedia.hotels.main.HotelPresenterViewModel;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.expedia.hotels.searchresults.tracking.AnalyticsDataKt;
import com.expedia.hotels.searchresults.tracking.RecentActivitiesAnalyticsHandler;
import com.expedia.hotels.tracking.HotelTracking;
import com.expedia.hotels.utils.HotelEventsUtil;
import com.expedia.hotels.utils.HotelExposureInputs;
import com.expedia.hotels.utils.HotelSuggestionManager;
import com.expedia.hotels.utils.LodgingContainerTNLKt;
import com.expedia.performance.tracker.model.ScreenId;
import com.expedia.search.utils.SearchFormHelper;
import com.expedia.search.utils.SearchFormLogHelper;
import com.p063eg.checkout.C8905a;
import com.p063eg.shareduicomponents.common.preparecheckout.LodgingNavigateToCheckoutData;
import com.p063eg.shareduicomponents.trips.C9483R;
import du3.C23268a;
import java.util.List;
import java.util.Map;
import kb2.TripsViewData;
import ke.ClientSideImpressionEventAnalytics;
import kk0.PublishInteractionAttributes;
import kk1.C40649n;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import md0.n22;
import md0.r22;
import nk0.C55361h;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import rk0.C65649d;
import s72.C68042r;
import sy.LodgingPrepareCheckoutAction;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;
import vb2.AlertMessageAnalytics;
import vb2.LodgingPriceAlertsState;
import vb2.PriceAlertsAnalytics;
import vt3.C78332b;
import wb2.InterfaceC79132l;
import ws3.InterfaceC80856x;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;
import zs3.InterfaceC88527q;

/* compiled from: HotelPresenter.kt */
@Metadata(m122959d1 = {"\u0000ä\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u0000 \u0080\u00042\u00020\u0001:\u0002\u0080\u0004B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u0016J\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010\u0016J\u0017\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J'\u0010)\u001a\u00020\n2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020 2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\u00020\n2\u0006\u0010+\u001a\u00020 ¢\u0006\u0004\b,\u0010#J\u0015\u0010/\u001a\u00020\n2\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b/\u00100J\u0015\u00103\u001a\u00020\n2\u0006\u00102\u001a\u000201¢\u0006\u0004\b3\u00104J)\u00108\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u00106\u001a\u0004\u0018\u0001052\u0006\u00107\u001a\u00020 ¢\u0006\u0004\b8\u00109J!\u0010<\u001a\u00020\n2\b\u0010:\u001a\u0004\u0018\u00010'2\b\b\u0002\u0010;\u001a\u00020 ¢\u0006\u0004\b<\u0010=J\u001f\u0010@\u001a\u00020\n2\u0006\u0010?\u001a\u00020>2\b\b\u0002\u0010;\u001a\u00020 ¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\nH\u0014¢\u0006\u0004\bB\u0010\u0016J\r\u0010C\u001a\u00020\n¢\u0006\u0004\bC\u0010\u0016J)\u0010H\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010E\u001a\u00020D2\b\b\u0002\u0010G\u001a\u00020F¢\u0006\u0004\bH\u0010IJ\u001f\u0010M\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010J\u001a\u00020 H\u0001¢\u0006\u0004\bK\u0010LJ\u000f\u0010O\u001a\u00020\nH\u0001¢\u0006\u0004\bN\u0010\u0016J\u0015\u0010R\u001a\u00020\n2\u0006\u0010Q\u001a\u00020P¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020 H\u0016¢\u0006\u0004\bT\u0010UJ\r\u0010V\u001a\u00020\n¢\u0006\u0004\bV\u0010\u0016J\u000f\u0010X\u001a\u0004\u0018\u00010W¢\u0006\u0004\bX\u0010YJ\u0017\u0010\\\u001a\u00020\n2\b\u0010[\u001a\u0004\u0018\u00010Z¢\u0006\u0004\b\\\u0010]R*\u0010`\u001a\u00020^2\u0006\u0010_\u001a\u00020^8\u0006@GX\u0086.¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR*\u0010g\u001a\u00020f2\u0006\u0010_\u001a\u00020f8\u0006@GX\u0086.¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR*\u0010n\u001a\u00020m2\u0006\u0010_\u001a\u00020m8\u0006@GX\u0086.¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR*\u0010u\u001a\u00020t2\u0006\u0010_\u001a\u00020t8\u0006@GX\u0086.¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR,\u0010|\u001a\u00020{2\u0006\u0010_\u001a\u00020{8\u0006@GX\u0086.¢\u0006\u0014\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R3\u0010\u0083\u0001\u001a\u00030\u0082\u00012\u0007\u0010_\u001a\u00030\u0082\u00018\u0006@GX\u0086.¢\u0006\u0018\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R3\u0010\u008a\u0001\u001a\u00030\u0089\u00012\u0007\u0010_\u001a\u00030\u0089\u00018\u0006@GX\u0086.¢\u0006\u0018\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"\u0006\b\u008e\u0001\u0010\u008f\u0001R3\u0010\u0091\u0001\u001a\u00030\u0090\u00012\u0007\u0010_\u001a\u00030\u0090\u00018\u0006@GX\u0086.¢\u0006\u0018\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R3\u0010\u0098\u0001\u001a\u00030\u0097\u00012\u0007\u0010_\u001a\u00030\u0097\u00018\u0006@GX\u0086.¢\u0006\u0018\n\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001\"\u0006\b\u009c\u0001\u0010\u009d\u0001R3\u0010\u009f\u0001\u001a\u00030\u009e\u00012\u0007\u0010_\u001a\u00030\u009e\u00018\u0006@GX\u0086.¢\u0006\u0018\n\u0006\b\u009f\u0001\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001\"\u0006\b£\u0001\u0010¤\u0001R3\u0010¦\u0001\u001a\u00030¥\u00012\u0007\u0010_\u001a\u00030¥\u00018\u0006@GX\u0086.¢\u0006\u0018\n\u0006\b¦\u0001\u0010§\u0001\u001a\u0006\b¨\u0001\u0010©\u0001\"\u0006\bª\u0001\u0010«\u0001R3\u0010\u00ad\u0001\u001a\u00030¬\u00012\u0007\u0010_\u001a\u00030¬\u00018\u0006@GX\u0086.¢\u0006\u0018\n\u0006\b\u00ad\u0001\u0010®\u0001\u001a\u0006\b¯\u0001\u0010°\u0001\"\u0006\b±\u0001\u0010²\u0001R3\u0010´\u0001\u001a\u00030³\u00012\u0007\u0010_\u001a\u00030³\u00018\u0006@GX\u0086.¢\u0006\u0018\n\u0006\b´\u0001\u0010µ\u0001\u001a\u0006\b¶\u0001\u0010·\u0001\"\u0006\b¸\u0001\u0010¹\u0001R3\u0010»\u0001\u001a\u00030º\u00012\u0007\u0010_\u001a\u00030º\u00018\u0006@GX\u0086.¢\u0006\u0018\n\u0006\b»\u0001\u0010¼\u0001\u001a\u0006\b½\u0001\u0010¾\u0001\"\u0006\b¿\u0001\u0010À\u0001R3\u0010Â\u0001\u001a\u00030Á\u00012\u0007\u0010_\u001a\u00030Á\u00018\u0006@GX\u0086.¢\u0006\u0018\n\u0006\bÂ\u0001\u0010Ã\u0001\u001a\u0006\bÄ\u0001\u0010Å\u0001\"\u0006\bÆ\u0001\u0010Ç\u0001R3\u0010É\u0001\u001a\u00030È\u00012\u0007\u0010_\u001a\u00030È\u00018\u0006@GX\u0086.¢\u0006\u0018\n\u0006\bÉ\u0001\u0010Ê\u0001\u001a\u0006\bË\u0001\u0010Ì\u0001\"\u0006\bÍ\u0001\u0010Î\u0001R3\u0010Ð\u0001\u001a\u00030Ï\u00012\u0007\u0010_\u001a\u00030Ï\u00018\u0006@GX\u0086.¢\u0006\u0018\n\u0006\bÐ\u0001\u0010Ñ\u0001\u001a\u0006\bÒ\u0001\u0010Ó\u0001\"\u0006\bÔ\u0001\u0010Õ\u0001R3\u0010×\u0001\u001a\u00030Ö\u00012\u0007\u0010_\u001a\u00030Ö\u00018\u0006@GX\u0086.¢\u0006\u0018\n\u0006\b×\u0001\u0010Ø\u0001\u001a\u0006\bÙ\u0001\u0010Ú\u0001\"\u0006\bÛ\u0001\u0010Ü\u0001R3\u0010Þ\u0001\u001a\u00030Ý\u00012\u0007\u0010_\u001a\u00030Ý\u00018\u0006@GX\u0086.¢\u0006\u0018\n\u0006\bÞ\u0001\u0010ß\u0001\u001a\u0006\bà\u0001\u0010á\u0001\"\u0006\bâ\u0001\u0010ã\u0001R3\u0010å\u0001\u001a\u00030ä\u00012\u0007\u0010_\u001a\u00030ä\u00018\u0006@GX\u0086.¢\u0006\u0018\n\u0006\bå\u0001\u0010æ\u0001\u001a\u0006\bç\u0001\u0010è\u0001\"\u0006\bé\u0001\u0010ê\u0001R3\u0010ì\u0001\u001a\u00030ë\u00012\u0007\u0010_\u001a\u00030ë\u00018\u0006@GX\u0086.¢\u0006\u0018\n\u0006\bì\u0001\u0010í\u0001\u001a\u0006\bî\u0001\u0010ï\u0001\"\u0006\bð\u0001\u0010ñ\u0001R3\u0010ó\u0001\u001a\u00030ò\u00012\u0007\u0010_\u001a\u00030ò\u00018\u0006@GX\u0086.¢\u0006\u0018\n\u0006\bó\u0001\u0010ô\u0001\u001a\u0006\bõ\u0001\u0010ö\u0001\"\u0006\b÷\u0001\u0010ø\u0001R3\u0010ú\u0001\u001a\u00030ù\u00012\u0007\u0010_\u001a\u00030ù\u00018\u0006@GX\u0086.¢\u0006\u0018\n\u0006\bú\u0001\u0010û\u0001\u001a\u0006\bü\u0001\u0010ý\u0001\"\u0006\bþ\u0001\u0010ÿ\u0001R3\u0010\u0081\u0002\u001a\u00030\u0080\u00022\u0007\u0010_\u001a\u00030\u0080\u00028\u0006@GX\u0086.¢\u0006\u0018\n\u0006\b\u0081\u0002\u0010\u0082\u0002\u001a\u0006\b\u0083\u0002\u0010\u0084\u0002\"\u0006\b\u0085\u0002\u0010\u0086\u0002R3\u0010\u0088\u0002\u001a\u00030\u0087\u00022\u0007\u0010_\u001a\u00030\u0087\u00028\u0006@GX\u0086.¢\u0006\u0018\n\u0006\b\u0088\u0002\u0010\u0089\u0002\u001a\u0006\b\u008a\u0002\u0010\u008b\u0002\"\u0006\b\u008c\u0002\u0010\u008d\u0002R3\u0010\u008f\u0002\u001a\u00030\u008e\u00022\u0007\u0010_\u001a\u00030\u008e\u00028\u0006@GX\u0086.¢\u0006\u0018\n\u0006\b\u008f\u0002\u0010\u0090\u0002\u001a\u0006\b\u0091\u0002\u0010\u0092\u0002\"\u0006\b\u0093\u0002\u0010\u0094\u0002R3\u0010\u0096\u0002\u001a\u00030\u0095\u00022\u0007\u0010_\u001a\u00030\u0095\u00028\u0006@GX\u0086.¢\u0006\u0018\n\u0006\b\u0096\u0002\u0010\u0097\u0002\u001a\u0006\b\u0098\u0002\u0010\u0099\u0002\"\u0006\b\u009a\u0002\u0010\u009b\u0002R3\u0010\u009d\u0002\u001a\u00030\u009c\u00022\u0007\u0010_\u001a\u00030\u009c\u00028\u0006@GX\u0086.¢\u0006\u0018\n\u0006\b\u009d\u0002\u0010\u009e\u0002\u001a\u0006\b\u009f\u0002\u0010 \u0002\"\u0006\b¡\u0002\u0010¢\u0002R3\u0010¤\u0002\u001a\u00030£\u00022\u0007\u0010_\u001a\u00030£\u00028\u0006@GX\u0086.¢\u0006\u0018\n\u0006\b¤\u0002\u0010¥\u0002\u001a\u0006\b¦\u0002\u0010§\u0002\"\u0006\b¨\u0002\u0010©\u0002R3\u0010«\u0002\u001a\u00030ª\u00022\u0007\u0010_\u001a\u00030ª\u00028\u0006@GX\u0086.¢\u0006\u0018\n\u0006\b«\u0002\u0010¬\u0002\u001a\u0006\b\u00ad\u0002\u0010®\u0002\"\u0006\b¯\u0002\u0010°\u0002R3\u0010²\u0002\u001a\u00030±\u00022\u0007\u0010_\u001a\u00030±\u00028\u0006@GX\u0086.¢\u0006\u0018\n\u0006\b²\u0002\u0010³\u0002\u001a\u0006\b´\u0002\u0010µ\u0002\"\u0006\b¶\u0002\u0010·\u0002R3\u0010¹\u0002\u001a\u00030¸\u00022\u0007\u0010_\u001a\u00030¸\u00028\u0006@GX\u0086.¢\u0006\u0018\n\u0006\b¹\u0002\u0010º\u0002\u001a\u0006\b»\u0002\u0010¼\u0002\"\u0006\b½\u0002\u0010¾\u0002R3\u0010À\u0002\u001a\u00030¿\u00022\u0007\u0010_\u001a\u00030¿\u00028\u0006@GX\u0086.¢\u0006\u0018\n\u0006\bÀ\u0002\u0010Á\u0002\u001a\u0006\bÂ\u0002\u0010Ã\u0002\"\u0006\bÄ\u0002\u0010Å\u0002R3\u0010Ç\u0002\u001a\u00030Æ\u00022\u0007\u0010_\u001a\u00030Æ\u00028\u0006@GX\u0086.¢\u0006\u0018\n\u0006\bÇ\u0002\u0010È\u0002\u001a\u0006\bÉ\u0002\u0010Ê\u0002\"\u0006\bË\u0002\u0010Ì\u0002R3\u0010Î\u0002\u001a\u00030Í\u00022\u0007\u0010_\u001a\u00030Í\u00028\u0006@GX\u0086.¢\u0006\u0018\n\u0006\bÎ\u0002\u0010Ï\u0002\u001a\u0006\bÐ\u0002\u0010Ñ\u0002\"\u0006\bÒ\u0002\u0010Ó\u0002R3\u0010Õ\u0002\u001a\u00030Ô\u00022\u0007\u0010_\u001a\u00030Ô\u00028\u0006@GX\u0086.¢\u0006\u0018\n\u0006\bÕ\u0002\u0010Ö\u0002\u001a\u0006\b×\u0002\u0010Ø\u0002\"\u0006\bÙ\u0002\u0010Ú\u0002R3\u0010Ü\u0002\u001a\u00030Û\u00022\u0007\u0010_\u001a\u00030Û\u00028\u0006@GX\u0086.¢\u0006\u0018\n\u0006\bÜ\u0002\u0010Ý\u0002\u001a\u0006\bÞ\u0002\u0010ß\u0002\"\u0006\bà\u0002\u0010á\u0002R3\u0010ã\u0002\u001a\u00030â\u00022\u0007\u0010_\u001a\u00030â\u00028\u0006@GX\u0086.¢\u0006\u0018\n\u0006\bã\u0002\u0010ä\u0002\u001a\u0006\bå\u0002\u0010æ\u0002\"\u0006\bç\u0002\u0010è\u0002R3\u0010ê\u0002\u001a\u00030é\u00022\u0007\u0010_\u001a\u00030é\u00028\u0006@GX\u0086.¢\u0006\u0018\n\u0006\bê\u0002\u0010ë\u0002\u001a\u0006\bì\u0002\u0010í\u0002\"\u0006\bî\u0002\u0010ï\u0002R3\u0010ñ\u0002\u001a\u00030ð\u00022\u0007\u0010_\u001a\u00030ð\u00028\u0006@GX\u0086.¢\u0006\u0018\n\u0006\bñ\u0002\u0010ò\u0002\u001a\u0006\bó\u0002\u0010ô\u0002\"\u0006\bõ\u0002\u0010ö\u0002R3\u0010ø\u0002\u001a\u00030÷\u00022\u0007\u0010_\u001a\u00030÷\u00028\u0006@GX\u0086.¢\u0006\u0018\n\u0006\bø\u0002\u0010ù\u0002\u001a\u0006\bú\u0002\u0010û\u0002\"\u0006\bü\u0002\u0010ý\u0002R3\u0010ÿ\u0002\u001a\u00030þ\u00022\u0007\u0010_\u001a\u00030þ\u00028\u0006@GX\u0086.¢\u0006\u0018\n\u0006\bÿ\u0002\u0010\u0080\u0003\u001a\u0006\b\u0081\u0003\u0010\u0082\u0003\"\u0006\b\u0083\u0003\u0010\u0084\u0003R,\u0010\u0086\u0003\u001a\u0005\u0018\u00010\u0085\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0086\u0003\u0010\u0087\u0003\u001a\u0006\b\u0088\u0003\u0010\u0089\u0003\"\u0006\b\u008a\u0003\u0010\u008b\u0003R'\u0010\u008c\u0003\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u008c\u0003\u0010\u008d\u0003\u001a\u0005\b\u008e\u0003\u0010U\"\u0005\b\u008f\u0003\u0010#R*\u0010\u0090\u0003\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0090\u0003\u0010\u0091\u0003\u001a\u0006\b\u0092\u0003\u0010\u0093\u0003\"\u0005\b\u0094\u0003\u0010\u001aR*\u0010\u0095\u0003\u001a\u0004\u0018\u00010P8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0095\u0003\u0010\u0096\u0003\u001a\u0006\b\u0097\u0003\u0010\u0098\u0003\"\u0005\b\u0099\u0003\u0010SR\u0019\u0010\u009a\u0003\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0003\u0010\u008d\u0003R.\u0010\u009b\u0003\u001a\u00020 8\u0006@\u0006X\u0087\u000e¢\u0006\u001d\n\u0006\b\u009b\u0003\u0010\u008d\u0003\u0012\u0005\b\u009e\u0003\u0010\u0016\u001a\u0005\b\u009c\u0003\u0010U\"\u0005\b\u009d\u0003\u0010#R!\u0010¤\u0003\u001a\u00030\u009f\u00038BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b \u0003\u0010¡\u0003\u001a\u0006\b¢\u0003\u0010£\u0003R\u0018\u0010¦\u0003\u001a\u00030¥\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¦\u0003\u0010§\u0003R\u0017\u0010.\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b.\u0010¨\u0003R(\u0010®\u0003\u001a\u00030©\u00038FX\u0087\u0084\u0002¢\u0006\u0017\n\u0006\bª\u0003\u0010¡\u0003\u0012\u0005\b\u00ad\u0003\u0010\u0016\u001a\u0006\b«\u0003\u0010¬\u0003R\u0017\u0010¯\u0003\u001a\u00020D8\u0002X\u0082D¢\u0006\b\n\u0006\b¯\u0003\u0010°\u0003R\u001f\u0010³\u0003\u001a\n\u0012\u0005\u0012\u00030²\u00030±\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0003\u0010´\u0003R!\u0010¹\u0003\u001a\u00030µ\u00038BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¶\u0003\u0010¡\u0003\u001a\u0006\b·\u0003\u0010¸\u0003R!\u0010¼\u0003\u001a\u00030\u009f\u00038BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bº\u0003\u0010¡\u0003\u001a\u0006\b»\u0003\u0010£\u0003R\u001f\u0010¾\u0003\u001a\n\u0012\u0005\u0012\u00030½\u00030±\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¾\u0003\u0010´\u0003R!\u0010Á\u0003\u001a\u00030\u009f\u00038BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¿\u0003\u0010¡\u0003\u001a\u0006\bÀ\u0003\u0010£\u0003R\u001f\u0010Ã\u0003\u001a\n\u0012\u0005\u0012\u00030Â\u00030±\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÃ\u0003\u0010´\u0003R'\u0010Å\u0003\u001a\u00030Ä\u00038\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bÅ\u0003\u0010Æ\u0003\u0012\u0005\bÉ\u0003\u0010\u0016\u001a\u0006\bÇ\u0003\u0010È\u0003R'\u0010Ê\u0003\u001a\u00030Ä\u00038\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bÊ\u0003\u0010Æ\u0003\u0012\u0005\bÌ\u0003\u0010\u0016\u001a\u0006\bË\u0003\u0010È\u0003R\u001d\u0010Í\u0003\u001a\u00030Ä\u00038\u0006¢\u0006\u0010\n\u0006\bÍ\u0003\u0010Æ\u0003\u001a\u0006\bÎ\u0003\u0010È\u0003R'\u0010Ð\u0003\u001a\u00030Ï\u00038\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bÐ\u0003\u0010Ñ\u0003\u0012\u0005\bÔ\u0003\u0010\u0016\u001a\u0006\bÒ\u0003\u0010Ó\u0003R'\u0010Ö\u0003\u001a\u00030Õ\u00038\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bÖ\u0003\u0010×\u0003\u0012\u0005\bÚ\u0003\u0010\u0016\u001a\u0006\bØ\u0003\u0010Ù\u0003R'\u0010Û\u0003\u001a\u00030Ï\u00038\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bÛ\u0003\u0010Ñ\u0003\u0012\u0005\bÝ\u0003\u0010\u0016\u001a\u0006\bÜ\u0003\u0010Ó\u0003R'\u0010Þ\u0003\u001a\u00030Ï\u00038\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bÞ\u0003\u0010Ñ\u0003\u0012\u0005\bà\u0003\u0010\u0016\u001a\u0006\bß\u0003\u0010Ó\u0003R\u0018\u0010â\u0003\u001a\u00030á\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bâ\u0003\u0010ã\u0003R'\u0010ä\u0003\u001a\u00030á\u00038\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bä\u0003\u0010ã\u0003\u0012\u0005\bç\u0003\u0010\u0016\u001a\u0006\bå\u0003\u0010æ\u0003R&\u0010é\u0003\u001a\t\u0012\u0004\u0012\u00020P0è\u00038\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bé\u0003\u0010ê\u0003\u001a\u0006\bë\u0003\u0010ì\u0003R\u001f\u0010î\u0003\u001a\n\u0012\u0005\u0012\u00030í\u00030±\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bî\u0003\u0010´\u0003R!\u0010ó\u0003\u001a\u00030²\u00038BX\u0082\u0084\u0002¢\u0006\u0010\u001a\u0006\bï\u0003\u0010ð\u0003*\u0006\bñ\u0003\u0010ò\u0003R \u0010\u0012\u001a\u00030½\u00038BX\u0082\u0084\u0002¢\u0006\u0010\u001a\u0006\bô\u0003\u0010õ\u0003*\u0006\bö\u0003\u0010ò\u0003R!\u0010ú\u0003\u001a\u00030Â\u00038BX\u0082\u0084\u0002¢\u0006\u0010\u001a\u0006\b÷\u0003\u0010ø\u0003*\u0006\bù\u0003\u0010ò\u0003R!\u0010þ\u0003\u001a\u00030í\u00038BX\u0082\u0084\u0002¢\u0006\u0010\u001a\u0006\bû\u0003\u0010ü\u0003*\u0006\bý\u0003\u0010ò\u0003R\u0013\u0010ÿ\u0003\u001a\u00020 8F¢\u0006\u0007\u001a\u0005\bÿ\u0003\u0010U¨\u0006\u0081\u0004"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/HotelPresenter;", "Lcom/expedia/bookings/androidcommon/presenter/Presenter;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/expedia/hotels/checkout/HotelCreateTripViewModel;", "createTripViewModel", "", "setUpCreateTripErrorHandling", "(Lcom/expedia/hotels/checkout/HotelCreateTripViewModel;)V", "Lcom/expedia/bookings/data/ApiError$Code;", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "createErrorDialog", "(Lcom/expedia/bookings/data/ApiError$Code;)V", "Lcom/expedia/hotels/searchresults/BaseHotelResultsPresenter;", "resultsPresenter", "initResultsView", "(Lcom/expedia/hotels/searchresults/BaseHotelResultsPresenter;)V", "setUpErrorPresenter", "()V", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", Navigation.CAR_SEARCH_PARAMS, "updateSearchParams", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;)V", "screenshotSharingItinConfirmationWebView", "Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;", "showShareBanner", "(Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;)V", "startCheckoutPerformanceTracker", "", "shouldShow", "toggleFloatingLoaderVisibility", "(Z)V", "Lcom/expedia/hotels/infosite/details/viewModel/HotelDetailViewModel;", "hotelDetailViewModel", "isDeeplinkNavigation", "", "hotelId", "startPriceAlertsProcess", "(Lcom/expedia/hotels/infosite/details/viewModel/HotelDetailViewModel;ZLjava/lang/String;)V", "showMapView", "switchViews", "Lcom/expedia/hotels/dagger/HotelViewInjector;", "hotelViewInjector", "setUp", "(Lcom/expedia/hotels/dagger/HotelViewInjector;)V", "Lcom/expedia/hotels/main/HotelActivity$Screen;", "screen", "setDefaultTransition", "(Lcom/expedia/hotels/main/HotelActivity$Screen;)V", "Lcom/expedia/hotels/deeplink/HotelLandingPage;", "landingPage", "openSearchWizard", "handleDeepLink", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;Lcom/expedia/hotels/deeplink/HotelLandingPage;Z)V", "url", "navigateToBack", "handleCKODeepLink", "(Ljava/lang/String;Z)V", "Lcom/eg/shareduicomponents/common/preparecheckout/LodgingNavigateToCheckoutData;", "data", "handleCheckoutContainerData", "(Lcom/eg/shareduicomponents/common/preparecheckout/LodgingNavigateToCheckoutData;Z)V", "onFinishInflate", "onDestroy", "", "flags", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", CarConstants.KEY_LINE_OF_BUSINESS, "handleGenericSearch", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;ILcom/expedia/bookings/platformfeatures/LineOfBusiness;)V", "goToResults", "handleHotelIdSearch$hotels_release", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;Z)V", "handleHotelIdSearch", "initDetailViewModel$hotels_release", "initDetailViewModel", "Lcom/expedia/bookings/data/hotels/Hotel;", Constants.PRODUCT_HOTEL, "showDetails", "(Lcom/expedia/bookings/data/hotels/Hotel;)V", PriceDropProtectionTermsFragment.KEY_EXIT_FULLY_ON_BACK, "()Z", "goBackToSearchForm", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarViewModel;", "makeSaveTripSnackBar", "()Lcom/expedia/bookings/androidcommon/snackbar/SnackbarViewModel;", "Landroid/content/Intent;", CancelUrlParams.intent, "handleBackFromPDPContainer", "(Landroid/content/Intent;)V", "Lcom/expedia/bookings/features/FeatureSource;", "value", "featureSource", "Lcom/expedia/bookings/features/FeatureSource;", "getFeatureSource", "()Lcom/expedia/bookings/features/FeatureSource;", "setFeatureSource", "(Lcom/expedia/bookings/features/FeatureSource;)V", "Lcom/expedia/hotels/main/HotelPresenterViewModel;", "hotelPresenterViewModel", "Lcom/expedia/hotels/main/HotelPresenterViewModel;", "getHotelPresenterViewModel", "()Lcom/expedia/hotels/main/HotelPresenterViewModel;", "setHotelPresenterViewModel", "(Lcom/expedia/hotels/main/HotelPresenterViewModel;)V", "Lcom/expedia/hotels/checkout/HotelWebCheckoutViewViewModel;", "hotelWebCheckoutViewViewModel", "Lcom/expedia/hotels/checkout/HotelWebCheckoutViewViewModel;", "getHotelWebCheckoutViewViewModel", "()Lcom/expedia/hotels/checkout/HotelWebCheckoutViewViewModel;", "setHotelWebCheckoutViewViewModel", "(Lcom/expedia/hotels/checkout/HotelWebCheckoutViewViewModel;)V", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "logger", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "getLogger", "()Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "setLogger", "(Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;)V", "Lcom/expedia/bookings/utils/navigation/ItinCheckoutUtil;", "itinCheckoutUtil", "Lcom/expedia/bookings/utils/navigation/ItinCheckoutUtil;", "getItinCheckoutUtil", "()Lcom/expedia/bookings/utils/navigation/ItinCheckoutUtil;", "setItinCheckoutUtil", "(Lcom/expedia/bookings/utils/navigation/ItinCheckoutUtil;)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "setTnLEvaluator", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lcom/eg/checkout/a;", "checkoutNavigator", "Lcom/eg/checkout/a;", "getCheckoutNavigator", "()Lcom/eg/checkout/a;", "setCheckoutNavigator", "(Lcom/eg/checkout/a;)V", "Lnk0/h;", "publishInteractionUseCase", "Lnk0/h;", "getPublishInteractionUseCase", "()Lnk0/h;", "setPublishInteractionUseCase", "(Lnk0/h;)V", "Ltj0/c0;", "rumTrackerProvider", "Ltj0/c0;", "getRumTrackerProvider", "()Ltj0/c0;", "setRumTrackerProvider", "(Ltj0/c0;)V", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "getAbTestEvaluator", "()Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "setAbTestEvaluator", "(Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;)V", "Lxv3/o0;", "coroutineScope", "Lxv3/o0;", "getCoroutineScope", "()Lxv3/o0;", "setCoroutineScope", "(Lxv3/o0;)V", "Lcom/expedia/bookings/androidcommon/screenshotdetector/ScreenshotSharingProviderConfirmation;", "screenshotSharingProviderConfirmation", "Lcom/expedia/bookings/androidcommon/screenshotdetector/ScreenshotSharingProviderConfirmation;", "getScreenshotSharingProviderConfirmation", "()Lcom/expedia/bookings/androidcommon/screenshotdetector/ScreenshotSharingProviderConfirmation;", "setScreenshotSharingProviderConfirmation", "(Lcom/expedia/bookings/androidcommon/screenshotdetector/ScreenshotSharingProviderConfirmation;)V", "Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider;", "shareBannerProvider", "Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider;", "getShareBannerProvider", "()Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider;", "setShareBannerProvider", "(Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider;)V", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "getBuildConfigProvider", "()Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "setBuildConfigProvider", "(Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;)V", "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "hotelLauncher", "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "getHotelLauncher", "()Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "setHotelLauncher", "(Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;)V", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "getUserLoginStateChangeListener", "()Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "setUserLoginStateChangeListener", "(Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;)V", "Lcom/expedia/hotels/infosite/HotelDetailPresenterViewModel;", "hotelDetailPresenterViewModel", "Lcom/expedia/hotels/infosite/HotelDetailPresenterViewModel;", "getHotelDetailPresenterViewModel", "()Lcom/expedia/hotels/infosite/HotelDetailPresenterViewModel;", "setHotelDetailPresenterViewModel", "(Lcom/expedia/hotels/infosite/HotelDetailPresenterViewModel;)V", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "productFlavourFeatureConfig", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "getProductFlavourFeatureConfig", "()Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "setProductFlavourFeatureConfig", "(Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;)V", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "brandNameSource", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "getBrandNameSource", "()Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "setBrandNameSource", "(Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;)V", "Lcom/expedia/hotels/infosite/details/duetSurvey/ToolbarDuetSurveyImpl;", "toolbarDuetSurveyImpl", "Lcom/expedia/hotels/infosite/details/duetSurvey/ToolbarDuetSurveyImpl;", "getToolbarDuetSurveyImpl", "()Lcom/expedia/hotels/infosite/details/duetSurvey/ToolbarDuetSurveyImpl;", "setToolbarDuetSurveyImpl", "(Lcom/expedia/hotels/infosite/details/duetSurvey/ToolbarDuetSurveyImpl;)V", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "tripsViewDataHandler", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "getTripsViewDataHandler", "()Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "setTripsViewDataHandler", "(Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;)V", "Lcom/expedia/bookings/survey/QualtricsSurvey;", "qualtrics", "Lcom/expedia/bookings/survey/QualtricsSurvey;", "getQualtrics", "()Lcom/expedia/bookings/survey/QualtricsSurvey;", "setQualtrics", "(Lcom/expedia/bookings/survey/QualtricsSurvey;)V", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "getUserState", "()Lcom/expedia/bookings/platformfeatures/user/UserState;", "setUserState", "(Lcom/expedia/bookings/platformfeatures/user/UserState;)V", "Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;", "baseHotelDetailViewModel", "Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;", "getBaseHotelDetailViewModel", "()Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;", "setBaseHotelDetailViewModel", "(Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;)V", "Lcom/expedia/hotels/infosite/details/map/BaseHotelMapViewModel;", "hotelMapViewModel", "Lcom/expedia/hotels/infosite/details/map/BaseHotelMapViewModel;", "getHotelMapViewModel", "()Lcom/expedia/hotels/infosite/details/map/BaseHotelMapViewModel;", "setHotelMapViewModel", "(Lcom/expedia/hotels/infosite/details/map/BaseHotelMapViewModel;)V", "Lcom/expedia/hotels/tracking/HotelTracking;", "hotelTracking", "Lcom/expedia/hotels/tracking/HotelTracking;", "getHotelTracking", "()Lcom/expedia/hotels/tracking/HotelTracking;", "setHotelTracking", "(Lcom/expedia/hotels/tracking/HotelTracking;)V", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "remoteLogger", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "getRemoteLogger", "()Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "setRemoteLogger", "(Lcom/expedia/android/foundation/remotelogger/RemoteLogger;)V", "Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutCookieManager;", "webCheckoutCookieManager", "Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutCookieManager;", "getWebCheckoutCookieManager", "()Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutCookieManager;", "setWebCheckoutCookieManager", "(Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutCookieManager;)V", "Lcom/expedia/hotels/searchresults/HotelResultsViewModel;", "hotelResultsViewModel", "Lcom/expedia/hotels/searchresults/HotelResultsViewModel;", "getHotelResultsViewModel", "()Lcom/expedia/hotels/searchresults/HotelResultsViewModel;", "setHotelResultsViewModel", "(Lcom/expedia/hotels/searchresults/HotelResultsViewModel;)V", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "getContextInputProvider", "()Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "setContextInputProvider", "(Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "Lcom/expedia/hotels/utils/HotelExposureInputs;", "hotelExposureInputs", "Lcom/expedia/hotels/utils/HotelExposureInputs;", "getHotelExposureInputs", "()Lcom/expedia/hotels/utils/HotelExposureInputs;", "setHotelExposureInputs", "(Lcom/expedia/hotels/utils/HotelExposureInputs;)V", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/account/user/IUserStateManager;", "getUserStateManager", "()Lcom/expedia/account/user/IUserStateManager;", "setUserStateManager", "(Lcom/expedia/account/user/IUserStateManager;)V", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "egWebViewLauncher", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "getEgWebViewLauncher", "()Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "setEgWebViewLauncher", "(Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;)V", "Lcom/expedia/hotels/searchresults/tracking/RecentActivitiesAnalyticsHandler;", "recentActivitiesAnalyticsHandler", "Lcom/expedia/hotels/searchresults/tracking/RecentActivitiesAnalyticsHandler;", "getRecentActivitiesAnalyticsHandler", "()Lcom/expedia/hotels/searchresults/tracking/RecentActivitiesAnalyticsHandler;", "setRecentActivitiesAnalyticsHandler", "(Lcom/expedia/hotels/searchresults/tracking/RecentActivitiesAnalyticsHandler;)V", "Lcom/expedia/search/utils/SearchFormHelper;", "searchFormHelper", "Lcom/expedia/search/utils/SearchFormHelper;", "getSearchFormHelper", "()Lcom/expedia/search/utils/SearchFormHelper;", "setSearchFormHelper", "(Lcom/expedia/search/utils/SearchFormHelper;)V", "Lcom/expedia/search/utils/SearchFormLogHelper;", "searchFormLogHelper", "Lcom/expedia/search/utils/SearchFormLogHelper;", "getSearchFormLogHelper", "()Lcom/expedia/search/utils/SearchFormLogHelper;", "setSearchFormLogHelper", "(Lcom/expedia/search/utils/SearchFormLogHelper;)V", "Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;", "webViewHeaderProvider", "Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;", "getWebViewHeaderProvider", "()Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;", "setWebViewHeaderProvider", "(Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;)V", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "posProvider", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "getPosProvider", "()Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "setPosProvider", "(Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;)V", "Lcom/expedia/bookings/services/NonFatalLogger;", "nonFatalLogger", "Lcom/expedia/bookings/services/NonFatalLogger;", "getNonFatalLogger", "()Lcom/expedia/bookings/services/NonFatalLogger;", "setNonFatalLogger", "(Lcom/expedia/bookings/services/NonFatalLogger;)V", "Lcom/expedia/hotels/utils/HotelEventsUtil;", "hotelEventUtil", "Lcom/expedia/hotels/utils/HotelEventsUtil;", "getHotelEventUtil", "()Lcom/expedia/hotels/utils/HotelEventsUtil;", "setHotelEventUtil", "(Lcom/expedia/hotels/utils/HotelEventsUtil;)V", "Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;", "egMapMemoryLogger", "Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;", "getEgMapMemoryLogger", "()Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;", "setEgMapMemoryLogger", "(Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;)V", "Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;", "affiliateTokenSource", "Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;", "getAffiliateTokenSource", "()Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;", "setAffiliateTokenSource", "(Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;)V", "Lcom/expedia/bookings/deeplink/DeeplinkSourceInfo;", DeeplinkSourceInfoKt.DEEPLINK_SOURCE_INFO, "Lcom/expedia/bookings/deeplink/DeeplinkSourceInfo;", "getDeeplinkSourceInfo", "()Lcom/expedia/bookings/deeplink/DeeplinkSourceInfo;", "setDeeplinkSourceInfo", "(Lcom/expedia/bookings/deeplink/DeeplinkSourceInfo;)V", "openedFromDeeplink", "Z", "getOpenedFromDeeplink", "setOpenedFromDeeplink", HotelExtras.EXTRA_HOTEL_SEARCH_PARAMS, "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "getHotelSearchParams", "()Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "setHotelSearchParams", "currentSelectedHotel", "Lcom/expedia/bookings/data/hotels/Hotel;", "getCurrentSelectedHotel$hotels_release", "()Lcom/expedia/bookings/data/hotels/Hotel;", "setCurrentSelectedHotel$hotels_release", "shouldRefreshOnDetailPageOnBack", "navigateToPreviousScreen", "getNavigateToPreviousScreen", "setNavigateToPreviousScreen", "getNavigateToPreviousScreen$annotations", "Landroid/view/ViewStub;", "webCheckoutViewStub$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getWebCheckoutViewStub", "()Landroid/view/ViewStub;", "webCheckoutViewStub", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Lcom/expedia/hotels/dagger/HotelViewInjector;", "Lcom/expedia/bookings/androidcommon/loading/LoadingOverlayWidget;", "loadingOverlay$delegate", "getLoadingOverlay", "()Lcom/expedia/bookings/androidcommon/loading/LoadingOverlayWidget;", "getLoadingOverlay$annotations", "loadingOverlay", "animationDuration", "I", "Lkotlin/Lazy;", "Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutView;", "webCheckoutViewDelegate", "Lkotlin/Lazy;", "Lcom/expedia/hotels/error/HotelErrorPresenter;", "errorPresenter$delegate", "getErrorPresenter", "()Lcom/expedia/hotels/error/HotelErrorPresenter;", "errorPresenter", "resultsStub$delegate", "getResultsStub", "resultsStub", "Lcom/expedia/hotels/searchresults/HotelResultsPresenter;", "resultsPresenterDelegate", "detailsStub$delegate", "getDetailsStub", "detailsStub", "Lcom/expedia/hotels/infosite/HotelDetailPresenter;", "detailPresenterDelegate", "Lcom/expedia/bookings/androidcommon/presenter/Presenter$DefaultTransition;", "defaultDetailsTransition", "Lcom/expedia/bookings/androidcommon/presenter/Presenter$DefaultTransition;", "getDefaultDetailsTransition", "()Lcom/expedia/bookings/androidcommon/presenter/Presenter$DefaultTransition;", "getDefaultDetailsTransition$annotations", "defaultResultsTransition", "getDefaultResultsTransition", "getDefaultResultsTransition$annotations", "defaultCKOTransition", "getDefaultCKOTransition", "Lcom/expedia/bookings/androidcommon/presenter/Presenter$Transition;", "webCheckoutViewToResults", "Lcom/expedia/bookings/androidcommon/presenter/Presenter$Transition;", "getWebCheckoutViewToResults", "()Lcom/expedia/bookings/androidcommon/presenter/Presenter$Transition;", "getWebCheckoutViewToResults$annotations", "Lcom/expedia/bookings/androidcommon/presenter/transition/LeftToRightTransition;", "resultsToDetail", "Lcom/expedia/bookings/androidcommon/presenter/transition/LeftToRightTransition;", "getResultsToDetail", "()Lcom/expedia/bookings/androidcommon/presenter/transition/LeftToRightTransition;", "getResultsToDetail$annotations", "webCheckoutViewToError", "getWebCheckoutViewToError", "getWebCheckoutViewToError$annotations", "detailsToWebCheckoutView", "getDetailsToWebCheckoutView", "getDetailsToWebCheckoutView$annotations", "Lcom/expedia/bookings/androidcommon/presenter/transition/ScaleTransition;", "resultsToError", "Lcom/expedia/bookings/androidcommon/presenter/transition/ScaleTransition;", "detailsToError", "getDetailsToError", "()Lcom/expedia/bookings/androidcommon/presenter/transition/ScaleTransition;", "getDetailsToError$annotations", "Lws3/x;", "hotelSelectedObserver", "Lws3/x;", "getHotelSelectedObserver$hotels_release", "()Lws3/x;", "Lcom/expedia/hotels/deeplink/HotelDeepLinkHandler;", "deepLinkHandlerDelegate", "getWebCheckoutView", "()Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutView;", "getWebCheckoutView$delegate", "(Lcom/expedia/hotels/searchresults/HotelPresenter;)Ljava/lang/Object;", "webCheckoutView", "getResultsPresenter", "()Lcom/expedia/hotels/searchresults/HotelResultsPresenter;", "getResultsPresenter$delegate", "getDetailPresenter", "()Lcom/expedia/hotels/infosite/HotelDetailPresenter;", "getDetailPresenter$delegate", "detailPresenter", "getDeepLinkHandler", "()Lcom/expedia/hotels/deeplink/HotelDeepLinkHandler;", "getDeepLinkHandler$delegate", "deepLinkHandler", "isMapVisible", "Companion", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelPresenter extends Presenter {
    private static boolean pdpIsLoaded;
    public ABTestEvaluator abTestEvaluator;
    public AffiliateTokenSource affiliateTokenSource;
    private final int animationDuration;
    public BaseHotelDetailViewModel baseHotelDetailViewModel;
    public BrandNameSource brandNameSource;
    public BuildConfigProvider buildConfigProvider;
    public C8905a checkoutNavigator;

    @NotNull
    private final C83961b compositeDisposable;
    public BexApiContextInputProvider contextInputProvider;
    public InterfaceC84103o0 coroutineScope;
    private Hotel currentSelectedHotel;

    @NotNull
    private final Lazy<HotelDeepLinkHandler> deepLinkHandlerDelegate;
    private DeeplinkSourceInfo deeplinkSourceInfo;

    @NotNull
    private final Presenter.DefaultTransition defaultCKOTransition;

    @NotNull
    private final Presenter.DefaultTransition defaultDetailsTransition;

    @NotNull
    private final Presenter.DefaultTransition defaultResultsTransition;

    @NotNull
    private final Lazy<HotelDetailPresenter> detailPresenterDelegate;

    /* renamed from: detailsStub$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty detailsStub;

    @NotNull
    private final ScaleTransition detailsToError;

    @NotNull
    private final Presenter.Transition detailsToWebCheckoutView;
    public EGMapMemoryLogger egMapMemoryLogger;
    public EGWebViewLauncher egWebViewLauncher;

    /* renamed from: errorPresenter$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty errorPresenter;
    public FeatureSource featureSource;
    public HotelDetailPresenterViewModel hotelDetailPresenterViewModel;
    public HotelEventsUtil hotelEventUtil;
    public HotelExposureInputs hotelExposureInputs;
    public HotelLauncher hotelLauncher;
    public BaseHotelMapViewModel hotelMapViewModel;
    public HotelPresenterViewModel hotelPresenterViewModel;
    public HotelResultsViewModel hotelResultsViewModel;
    private HotelSearchParams hotelSearchParams;

    @NotNull
    private final InterfaceC80856x<Hotel> hotelSelectedObserver;
    public HotelTracking hotelTracking;
    private HotelViewInjector hotelViewInjector;
    public HotelWebCheckoutViewViewModel hotelWebCheckoutViewViewModel;
    public ItinCheckoutUtil itinCheckoutUtil;

    /* renamed from: loadingOverlay$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty loadingOverlay;
    public FirebaseCrashlyticsLogger logger;
    private boolean navigateToPreviousScreen;
    public NonFatalLogger nonFatalLogger;
    private boolean openedFromDeeplink;
    public IPOSInfoProvider posProvider;
    public ProductFlavourFeatureConfig productFlavourFeatureConfig;
    public C55361h publishInteractionUseCase;
    public QualtricsSurvey qualtrics;
    public RecentActivitiesAnalyticsHandler recentActivitiesAnalyticsHandler;
    public RemoteLogger remoteLogger;

    @NotNull
    private final Lazy<HotelResultsPresenter> resultsPresenterDelegate;

    /* renamed from: resultsStub$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty resultsStub;

    @NotNull
    private final LeftToRightTransition resultsToDetail;

    @NotNull
    private final ScaleTransition resultsToError;
    public InterfaceC72640c0 rumTrackerProvider;
    public ScreenshotSharingProviderConfirmation screenshotSharingProviderConfirmation;
    public SearchFormHelper searchFormHelper;
    public SearchFormLogHelper searchFormLogHelper;
    public ShareBannerProvider shareBannerProvider;
    private boolean shouldRefreshOnDetailPageOnBack;
    public TnLEvaluator tnLEvaluator;
    public ToolbarDuetSurveyImpl toolbarDuetSurveyImpl;
    public TripsViewDataHandler tripsViewDataHandler;
    public UserLoginStateChangeListener userLoginStateChangeListener;
    public UserState userState;
    public IUserStateManager userStateManager;
    public WebCheckoutCookieManager webCheckoutCookieManager;

    @NotNull
    private final Lazy<WebCheckoutView> webCheckoutViewDelegate;

    /* renamed from: webCheckoutViewStub$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty webCheckoutViewStub;

    @NotNull
    private final Presenter.Transition webCheckoutViewToError;

    @NotNull
    private final Presenter.Transition webCheckoutViewToResults;
    public WebViewHeaderProvider webViewHeaderProvider;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(HotelPresenter.class, "webCheckoutViewStub", "getWebCheckoutViewStub()Landroid/view/ViewStub;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelPresenter.class, "loadingOverlay", "getLoadingOverlay()Lcom/expedia/bookings/androidcommon/loading/LoadingOverlayWidget;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelPresenter.class, "errorPresenter", "getErrorPresenter()Lcom/expedia/hotels/error/HotelErrorPresenter;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelPresenter.class, "resultsStub", "getResultsStub()Landroid/view/ViewStub;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelPresenter.class, "detailsStub", "getDetailsStub()Landroid/view/ViewStub;", 0))};

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: HotelPresenter.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/HotelPresenter$Companion;", "", "<init>", "()V", "pdpIsLoaded", "", "getPdpIsLoaded", "()Z", "setPdpIsLoaded", "(Z)V", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean getPdpIsLoaded() {
            return HotelPresenter.pdpIsLoaded;
        }

        public final void setPdpIsLoaded(boolean z14) {
            HotelPresenter.pdpIsLoaded = z14;
        }

        private Companion() {
        }
    }

    /* compiled from: HotelPresenter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HotelActivity.Screen.values().length];
            try {
                iArr[HotelActivity.Screen.DETAILS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HotelActivity.Screen.RESULTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HotelActivity.Screen.CKO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: HotelPresenter.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.hotels.searchresults.HotelPresenter$screenshotSharingItinConfirmationWebView$1", m123675f = "HotelPresenter.kt", m123676l = {844}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.hotels.searchresults.HotelPresenter$screenshotSharingItinConfirmationWebView$1 */
    public static final class C156011 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<String> $tripId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C156011(Ref.ObjectRef<String> objectRef, Continuation<? super C156011> continuation) {
            super(2, continuation);
            this.$tripId = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HotelPresenter.this.new C156011(this.$tripId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<String> tripIdFromUrl = HotelPresenter.this.getHotelWebCheckoutViewViewModel().getTripIdFromUrl();
                final HotelPresenter hotelPresenter = HotelPresenter.this;
                final Ref.ObjectRef<String> objectRef = this.$tripId;
                InterfaceC5606j<? super String> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.hotels.searchresults.HotelPresenter.screenshotSharingItinConfirmationWebView.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((String) obj2, (Continuation<? super Unit>) continuation);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public final Object emit(String str, Continuation<? super Unit> continuation) {
                        if (str != 0) {
                            HotelPresenter hotelPresenter2 = hotelPresenter;
                            Ref.ObjectRef<String> objectRef2 = objectRef;
                            ScreenshotSharingProviderConfirmation screenshotSharingProviderConfirmation = hotelPresenter2.getScreenshotSharingProviderConfirmation();
                            ContentResolver contentResolver = hotelPresenter2.getContext().getContentResolver();
                            Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
                            screenshotSharingProviderConfirmation.startScreenshotDetector(contentResolver);
                            objectRef2.f160328d = str;
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (tripIdFromUrl.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C156011) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: HotelPresenter.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.hotels.searchresults.HotelPresenter$screenshotSharingItinConfirmationWebView$2", m123675f = "HotelPresenter.kt", m123676l = {855}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.hotels.searchresults.HotelPresenter$screenshotSharingItinConfirmationWebView$2 */
    public static final class C156022 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<String> $tripId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C156022(Ref.ObjectRef<String> objectRef, Continuation<? super C156022> continuation) {
            super(2, continuation);
            this.$tripId = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HotelPresenter.this.new C156022(this.$tripId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<Uri> interfaceC5625s0 = HotelPresenter.this.getScreenshotSharingProviderConfirmation().getflowUriDetected();
                final Ref.ObjectRef<String> objectRef = this.$tripId;
                final HotelPresenter hotelPresenter = HotelPresenter.this;
                InterfaceC5606j<? super Uri> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.hotels.searchresults.HotelPresenter.screenshotSharingItinConfirmationWebView.2.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Uri) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Uri uri, Continuation<? super Unit> continuation) {
                        if (uri != null) {
                            Ref.ObjectRef<String> objectRef2 = objectRef;
                            HotelPresenter hotelPresenter2 = hotelPresenter;
                            String str = objectRef2.f160328d;
                            if (str != null) {
                                ScreenshotSharingProviderConfirmation screenshotSharingProviderConfirmation = hotelPresenter2.getScreenshotSharingProviderConfirmation();
                                Context context = hotelPresenter2.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                Object objCallServiceToGetShareParams = screenshotSharingProviderConfirmation.callServiceToGetShareParams(str, context, Constants.PAGE_NAME_ITIN_CONFIRMATION, hotelPresenter2.getHotelWebCheckoutViewViewModel().isHybridCko().getValue().booleanValue(), continuation);
                                if (objCallServiceToGetShareParams == C23268a.m68194g()) {
                                    return objCallServiceToGetShareParams;
                                }
                            }
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5625s0.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C156022) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: HotelPresenter.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.hotels.searchresults.HotelPresenter$screenshotSharingItinConfirmationWebView$3", m123675f = "HotelPresenter.kt", m123676l = {871}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.hotels.searchresults.HotelPresenter$screenshotSharingItinConfirmationWebView$3 */
    public static final class C156033 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C156033(Continuation<? super C156033> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C156033 c156033 = HotelPresenter.this.new C156033(continuation);
            c156033.L$0 = obj;
            return c156033;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.L$0;
                InterfaceC5605i0<StateShareParams> stateShareParams = HotelPresenter.this.getScreenshotSharingProviderConfirmation().getStateShareParams();
                final HotelPresenter hotelPresenter = HotelPresenter.this;
                InterfaceC5606j<? super StateShareParams> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.hotels.searchresults.HotelPresenter.screenshotSharingItinConfirmationWebView.3.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((StateShareParams) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(StateShareParams stateShareParams2, Continuation<? super Unit> continuation) {
                        String string;
                        ShareParams shareParams = stateShareParams2.getShareParams();
                        if (shareParams != null) {
                            HotelPresenter hotelPresenter2 = hotelPresenter;
                            if (hotelPresenter2.getScreenshotSharingProviderConfirmation().isVariant1()) {
                                ScreenshotSharingProviderConfirmation screenshotSharingProviderConfirmation = hotelPresenter2.getScreenshotSharingProviderConfirmation();
                                Context context = hotelPresenter2.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                screenshotSharingProviderConfirmation.showIntentWithText(context, shareParams, Constants.ITIN_CONFIRMATION_HOTEL_LOB);
                            } else if (hotelPresenter2.getScreenshotSharingProviderConfirmation().isVariant2()) {
                                hotelPresenter2.showShareBanner(shareParams);
                            }
                        } else {
                            HotelPresenter hotelPresenter3 = hotelPresenter;
                            Exception error = stateShareParams2.getError();
                            if (error == null || (string = error.getMessage()) == null) {
                                Context context2 = hotelPresenter3.getContext();
                                string = context2 != null ? context2.getString(C9483R.string.error_message) : null;
                                if (string == null) {
                                    string = "";
                                }
                            }
                            ScreenshotSharingProviderConfirmation screenshotSharingProviderConfirmation2 = hotelPresenter3.getScreenshotSharingProviderConfirmation();
                            Context context3 = hotelPresenter3.getContext();
                            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                            screenshotSharingProviderConfirmation2.showInfoSnackBar(string, context3);
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (stateShareParams.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C156033) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelPresenter(@NotNull final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.webCheckoutViewStub = KotterKnifeKt.bindView(this, C15181R.id.web_checkout_view_stub);
        this.compositeDisposable = new C83961b();
        this.loadingOverlay = KotterKnifeKt.bindView(this, C15181R.id.details_loading_overlay);
        final int i14 = 400;
        this.animationDuration = 400;
        this.webCheckoutViewDelegate = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.hotels.searchresults.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HotelPresenter.webCheckoutViewDelegate$lambda$0(this.f52798d, context);
            }
        });
        this.errorPresenter = KotterKnifeKt.bindView(this, C15181R.id.widget_hotel_errors);
        this.resultsStub = KotterKnifeKt.bindView(this, C15181R.id.results_stub);
        this.resultsPresenterDelegate = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.hotels.searchresults.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HotelPresenter.resultsPresenterDelegate$lambda$1(this.f52805d);
            }
        });
        this.detailsStub = KotterKnifeKt.bindView(this, C15181R.id.details_stub);
        this.detailPresenterDelegate = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.hotels.searchresults.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HotelPresenter.detailPresenterDelegate$lambda$2(this.f52809d);
            }
        });
        final Class<HotelDetailPresenter> cls = HotelDetailPresenter.class;
        final String name = HotelDetailPresenter.class.getName();
        this.defaultDetailsTransition = new Presenter.DefaultTransition(name) { // from class: com.expedia.hotels.searchresults.HotelPresenter$defaultDetailsTransition$1
            @Override // com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void endTransition(boolean forward) {
                super.endTransition(forward);
                this.this$0.getLoadingOverlay().setVisibility(8);
                this.this$0.getDetailPresenter().setVisibility(0);
                if (forward) {
                    this.this$0.getDetailPresenter().getHotelDetailView().refresh();
                    this.this$0.getDetailPresenter().getHotelDetailView().getViewmodel().addViewsAfterTransition();
                }
            }
        };
        final Class<HotelResultsPresenter> cls2 = HotelResultsPresenter.class;
        final String name2 = HotelResultsPresenter.class.getName();
        this.defaultResultsTransition = new Presenter.DefaultTransition(name2) { // from class: com.expedia.hotels.searchresults.HotelPresenter$defaultResultsTransition$1
            @Override // com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void endTransition(boolean forward) {
                super.endTransition(forward);
                this.this$0.getResultsPresenter().setVisibility(forward ? 0 : 8);
            }

            @Override // com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void startTransition(boolean forward) {
                super.startTransition(forward);
                this.this$0.getLoadingOverlay().setVisibility(8);
                this.this$0.getResultsPresenter().setVisibility(0);
                this.this$0.getResultsPresenter().animationStart();
            }

            @Override // com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void updateTransition(float f14, boolean forward) {
                super.updateTransition(f14, forward);
                this.this$0.getResultsPresenter().animationUpdate(f14, !forward);
            }
        };
        final String name3 = WebCheckoutView.class.getName();
        this.defaultCKOTransition = new Presenter.DefaultTransition(name3) { // from class: com.expedia.hotels.searchresults.HotelPresenter$defaultCKOTransition$1
            @Override // com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void endTransition(boolean forward) {
                super.endTransition(forward);
                this.this$0.getLoadingOverlay().setVisibility(8);
                this.this$0.getWebCheckoutView().setVisibility(forward ? 0 : 8);
                this.this$0.getBackStack().push(this.this$0.getWebCheckoutView());
            }
        };
        final String name4 = WebCheckoutView.class.getName();
        final String name5 = HotelResultsPresenter.class.getName();
        final AccelerateDecelerateInterpolator accelerateDecelerateInterpolator = new AccelerateDecelerateInterpolator();
        this.webCheckoutViewToResults = new Presenter.Transition(name4, name5, accelerateDecelerateInterpolator) { // from class: com.expedia.hotels.searchresults.HotelPresenter$webCheckoutViewToResults$1
            @Override // com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void endTransition(boolean forward) {
                super.endTransition(forward);
                ViewExtensionsKt.setInverseVisibility(this.this$0.getWebCheckoutView().getToolbar(), forward);
                ViewExtensionsKt.setInverseVisibility(this.this$0.getWebCheckoutView(), forward);
                this.this$0.getResultsPresenter().setVisibility(forward ? 0 : 8);
                this.this$0.getResultsPresenter().animationFinalize();
            }

            @Override // com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void startTransition(boolean forward) {
                super.startTransition(forward);
                this.this$0.getWebCheckoutView().setVisibility(0);
                this.this$0.getResultsPresenter().setVisibility(0);
                this.this$0.getResultsPresenter().animationStart();
            }

            @Override // com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void updateTransition(float f14, boolean forward) {
                super.updateTransition(f14, forward);
                this.this$0.getResultsPresenter().animationUpdate(f14, !forward);
            }
        };
        this.resultsToDetail = new LeftToRightTransition(cls2, cls) { // from class: com.expedia.hotels.searchresults.HotelPresenter$resultsToDetail$1
            @Override // com.expedia.bookings.androidcommon.presenter.transition.LeftToRightTransition, com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void endTransition(boolean forward) {
                super.endTransition(forward);
                this.this$0.getDetailPresenter().animationFinalize(forward);
                this.this$0.getResultsPresenter().animationFinalize();
                if (!forward) {
                    this.this$0.getDetailPresenter().getHotelDetailView().resetViews();
                    this.this$0.getResultsPresenter().getBaseViewModel().getSearchTrackingHelper().trackHotelSearch();
                    this.this$0.getResultsPresenter().setDetailToResultTransition(false);
                }
                HotelPresenter.INSTANCE.setPdpIsLoaded(true);
            }

            @Override // com.expedia.bookings.androidcommon.presenter.transition.LeftToRightTransition, com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void startTransition(boolean forward) {
                HotelSearchParams hotelSearchParams;
                if (forward) {
                    this.this$0.getDetailPresenter().getHotelDetailView().refresh();
                    BaseHotelDetailViewModel viewmodel = this.this$0.getDetailPresenter().getHotelDetailView().getViewmodel();
                    Intrinsics.m123813h(viewmodel, "null cannot be cast to non-null type com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel");
                    ((HotelDetailViewModel) viewmodel).setSearchParamsChanged(false);
                } else {
                    this.this$0.getResultsPresenter().setDetailToResultTransition(true);
                    this.this$0.getResultsPresenter().getReDrawComparableDialog().onNext(Unit.f159932a);
                    BaseHotelDetailViewModel viewmodel2 = this.this$0.getDetailPresenter().getHotelDetailView().getViewmodel();
                    Intrinsics.m123813h(viewmodel2, "null cannot be cast to non-null type com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel");
                    HotelSearchParams changeSearchParams = ((HotelDetailViewModel) viewmodel2).getChangeSearchParams();
                    BaseHotelDetailViewModel viewmodel3 = this.this$0.getDetailPresenter().getHotelDetailView().getViewmodel();
                    Intrinsics.m123813h(viewmodel3, "null cannot be cast to non-null type com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel");
                    if (((HotelDetailViewModel) viewmodel3).getSearchParamsChanged() && changeSearchParams != null && (hotelSearchParams = this.this$0.getHotelSearchParams()) != null && hotelSearchParams.isExactSearch()) {
                        this.this$0.getResultsPresenter().getViewModel().searchParamsWasChangedOnDetailPage();
                        this.this$0.updateSearchParams(changeSearchParams);
                        this.this$0.getResultsPresenter().getBaseViewModel().getParamsSubject().onNext(changeSearchParams);
                    }
                }
                super.startTransition(forward);
            }
        };
        final String name6 = WebCheckoutView.class.getName();
        final Class<HotelErrorPresenter> cls3 = HotelErrorPresenter.class;
        final String name7 = HotelErrorPresenter.class.getName();
        final DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
        this.webCheckoutViewToError = new Presenter.Transition(name6, name7, decelerateInterpolator, i14) { // from class: com.expedia.hotels.searchresults.HotelPresenter$webCheckoutViewToError$1
            @Override // com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void endTransition(boolean forward) {
                super.endTransition(forward);
                ViewExtensionsKt.setInverseVisibility(this.this$0.getWebCheckoutView(), forward);
                this.this$0.getErrorPresenter().setVisibility(forward ? 0 : 8);
                this.this$0.getErrorPresenter().animationFinalize();
            }

            @Override // com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void startTransition(boolean forward) {
                super.startTransition(forward);
                this.this$0.getWebCheckoutView().setVisibility(0);
                this.this$0.getErrorPresenter().setVisibility(0);
            }

            @Override // com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void updateTransition(float f14, boolean forward) {
                super.updateTransition(f14, forward);
                this.this$0.getErrorPresenter().animationUpdate(f14, !forward);
            }
        };
        final DecelerateInterpolator decelerateInterpolator2 = new DecelerateInterpolator();
        final Class<HotelDetailPresenter> cls4 = HotelDetailPresenter.class;
        final Class<WebCheckoutView> cls5 = WebCheckoutView.class;
        this.detailsToWebCheckoutView = new Presenter.Transition(cls4, cls5, decelerateInterpolator2, i14) { // from class: com.expedia.hotels.searchresults.HotelPresenter$detailsToWebCheckoutView$1
            @Override // com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void endTransition(boolean forward) {
                super.endTransition(forward);
                ViewExtensionsKt.setInverseVisibility(this.this$0.getDetailPresenter(), forward);
                this.this$0.getWebCheckoutView().setVisibility(forward ? 0 : 8);
                AccessibilityUtil.setFocusToToolbarNavigationIcon(this.this$0.getWebCheckoutView().getToolbar());
                if (forward) {
                    return;
                }
                this.this$0.getDetailPresenter().getHotelDetailView().getViewmodel().trackHotelDetailLoad(this.this$0.getDetailPresenter().getHotelDetailView().getViewmodel().shouldTrackPartialSoldOut());
            }
        };
        this.resultsToError = new ScaleTransition(this, (Class<?>) HotelResultsPresenter.class, (Class<?>) HotelErrorPresenter.class);
        this.detailsToError = new ScaleTransition(cls, cls3) { // from class: com.expedia.hotels.searchresults.HotelPresenter$detailsToError$1
            @Override // com.expedia.bookings.androidcommon.presenter.transition.ScaleTransition, com.expedia.bookings.androidcommon.presenter.Presenter.Transition
            public void endTransition(boolean forward) {
                super.endTransition(forward);
                if (forward) {
                    return;
                }
                this.this$0.getDetailPresenter().getHotelDetailView().getViewmodel().trackHotelDetailLoad(this.this$0.getDetailPresenter().getHotelDetailView().getViewmodel().shouldTrackPartialSoldOut());
            }
        };
        this.hotelSelectedObserver = RxKt.endlessObserver(new Function1() { // from class: com.expedia.hotels.searchresults.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HotelPresenter.hotelSelectedObserver$lambda$5(this.f52821d, (Hotel) obj);
            }
        });
        this.deepLinkHandlerDelegate = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.hotels.searchresults.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HotelPresenter.deepLinkHandlerDelegate$lambda$15(this.f52827d, context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createErrorDialog(ApiError.Code code) throws Resources.NotFoundException {
        Function0<Unit> function0 = new Function0() { // from class: com.expedia.hotels.searchresults.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HotelPresenter.createErrorDialog$lambda$3(this.f52761d);
            }
        };
        if (code == ApiError.Code.CREATE_TRIP_NETWORK_ERROR) {
            DialogFactory.Companion companion = DialogFactory.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            companion.showNoInternetRetryDialog(context, new Function0() { // from class: com.expedia.hotels.searchresults.h
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HotelPresenter.createErrorDialog$lambda$4(this.f52766d);
                }
            }, function0);
            return;
        }
        DialogFactory.Companion companion2 = DialogFactory.INSTANCE;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        companion2.createErrorDialog(context2, function0, getHotelPresenterViewModel().getStringSource().fetch(C10001R.string.create_trip_error_fallback)).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createErrorDialog$lambda$3(HotelPresenter hotelPresenter) {
        hotelPresenter.back();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createErrorDialog$lambda$4(HotelPresenter hotelPresenter) {
        WebViewViewModel viewModel = hotelPresenter.getWebCheckoutView().getViewModel();
        Intrinsics.m123813h(viewModel, "null cannot be cast to non-null type com.expedia.hotels.checkout.HotelWebCheckoutViewViewModel");
        C78332b<Unit> fireCreateTripObservable = ((HotelWebCheckoutViewViewModel) viewModel).getFireCreateTripObservable();
        Unit unit = Unit.f159932a;
        fireCreateTripObservable.onNext(unit);
        return unit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HotelDeepLinkHandler deepLinkHandlerDelegate$lambda$15(final HotelPresenter hotelPresenter, Context context) {
        HotelDeepLinkHandler hotelDeepLinkHandler = new HotelDeepLinkHandler(context, new HotelSuggestionManager(hotelPresenter.getHotelPresenterViewModel().getSuggestionServices()), null, 4, null);
        InterfaceC83962c interfaceC83962cSubscribe = hotelDeepLinkHandler.getHotelSearchDeepLinkSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelPresenter$deepLinkHandlerDelegate$1$1
            @Override // zs3.InterfaceC88517g
            public final void accept(HotelSearchParams hotelSearchParams) {
                this.this$0.setDefaultTransition(HotelActivity.Screen.RESULTS);
                HotelPresenter hotelPresenter2 = this.this$0;
                Intrinsics.m123812g(hotelSearchParams);
                HotelPresenter.handleGenericSearch$default(hotelPresenter2, hotelSearchParams, 0, null, 6, null);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, hotelPresenter.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe2 = hotelDeepLinkHandler.getHotelIdToResultsSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelPresenter$deepLinkHandlerDelegate$1$2
            @Override // zs3.InterfaceC88517g
            public final void accept(HotelSearchParams hotelSearchParams) {
                HotelPresenter hotelPresenter2 = this.this$0;
                Intrinsics.m123812g(hotelSearchParams);
                hotelPresenter2.handleHotelIdSearch$hotels_release(hotelSearchParams, true);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, hotelPresenter.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe3 = hotelDeepLinkHandler.getDeeplinkCkoSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelPresenter$deepLinkHandlerDelegate$1$3
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                this.this$0.setDefaultTransition(HotelActivity.Screen.CKO);
                HotelPresenter hotelPresenter2 = this.this$0;
                hotelPresenter2.show(hotelPresenter2.getWebCheckoutView());
                this.this$0.getHotelWebCheckoutViewViewModel().getCreateTripViewModel().getCkoDeeplink().onNext(str);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, hotelPresenter.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe4 = hotelDeepLinkHandler.getHotelIdToDetailsSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelPresenter$deepLinkHandlerDelegate$1$4
            @Override // zs3.InterfaceC88517g
            public final void accept(HotelSearchParams hotelSearchParams) {
                HotelPresenter hotelPresenter2 = this.this$0;
                Intrinsics.m123812g(hotelSearchParams);
                hotelPresenter2.handleHotelIdSearch$hotels_release(hotelSearchParams, false);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe4, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe4, hotelPresenter.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe5 = hotelDeepLinkHandler.getDeepLinkOpenSearchSEO().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelPresenter$deepLinkHandlerDelegate$1$5
            @Override // zs3.InterfaceC88517g
            public final void accept(HotelSearchParams hotelSearchParams) {
                this.this$0.setHotelSearchParams(hotelSearchParams);
                this.this$0.setDefaultTransition(HotelActivity.Screen.SEARCH);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe5, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe5, hotelPresenter.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe6 = hotelDeepLinkHandler.getDeepLinkInvalidSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelPresenter$deepLinkHandlerDelegate$1$6
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                this.this$0.setDefaultTransition(HotelActivity.Screen.SEARCH);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe6, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe6, hotelPresenter.compositeDisposable);
        return hotelDeepLinkHandler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HotelDetailPresenter detailPresenterDelegate$lambda$2(final HotelPresenter hotelPresenter) {
        View viewInflate = hotelPresenter.getDetailsStub().inflate();
        Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.hotels.infosite.HotelDetailPresenter");
        HotelDetailPresenter hotelDetailPresenter = (HotelDetailPresenter) viewInflate;
        hotelDetailPresenter.initHotelDetailPresenter(hotelPresenter.getHotelDetailPresenterViewModel(), hotelPresenter.getProductFlavourFeatureConfig(), hotelPresenter.getBrandNameSource(), hotelPresenter.getToolbarDuetSurveyImpl(), hotelPresenter.getTnLEvaluator(), hotelPresenter.getHotelLauncher(), hotelPresenter.getTripsViewDataHandler(), hotelPresenter.getQualtrics(), hotelPresenter.getUserState(), hotelPresenter.getBaseHotelDetailViewModel(), hotelPresenter.getHotelMapViewModel(), hotelPresenter.getHotelTracking(), hotelPresenter.getLogger(), hotelPresenter.getEgMapMemoryLogger(), hotelPresenter.getBuildConfigProvider());
        InterfaceC83962c interfaceC83962cSubscribe = hotelDetailPresenter.getHotelDetailView().getViewmodel().getReturnToSearchSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelPresenter$detailPresenterDelegate$1$1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                this.this$0.goBackToSearchForm();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, hotelPresenter.compositeDisposable);
        return hotelDetailPresenter;
    }

    private final HotelDeepLinkHandler getDeepLinkHandler() {
        return this.deepLinkHandlerDelegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HotelDetailPresenter getDetailPresenter() {
        return this.detailPresenterDelegate.getValue();
    }

    private final ViewStub getDetailsStub() {
        return (ViewStub) this.detailsStub.getValue(this, $$delegatedProperties[4]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HotelErrorPresenter getErrorPresenter() {
        return (HotelErrorPresenter) this.errorPresenter.getValue(this, $$delegatedProperties[2]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HotelResultsPresenter getResultsPresenter() {
        return this.resultsPresenterDelegate.getValue();
    }

    private final ViewStub getResultsStub() {
        return (ViewStub) this.resultsStub.getValue(this, $$delegatedProperties[3]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WebCheckoutView getWebCheckoutView() {
        return this.webCheckoutViewDelegate.getValue();
    }

    private final ViewStub getWebCheckoutViewStub() {
        return (ViewStub) this.webCheckoutViewStub.getValue(this, $$delegatedProperties[0]);
    }

    public static /* synthetic */ void handleCKODeepLink$default(HotelPresenter hotelPresenter, String str, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        hotelPresenter.handleCKODeepLink(str, z14);
    }

    public static /* synthetic */ void handleCheckoutContainerData$default(HotelPresenter hotelPresenter, LodgingNavigateToCheckoutData lodgingNavigateToCheckoutData, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        hotelPresenter.handleCheckoutContainerData(lodgingNavigateToCheckoutData, z14);
    }

    public static /* synthetic */ void handleGenericSearch$default(HotelPresenter hotelPresenter, HotelSearchParams hotelSearchParams, int i14, LineOfBusiness lineOfBusiness, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            i14 = 67108864;
        }
        if ((i15 & 4) != 0) {
            lineOfBusiness = LineOfBusiness.HOTELS;
        }
        hotelPresenter.handleGenericSearch(hotelSearchParams, i14, lineOfBusiness);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit hotelSelectedObserver$lambda$5(HotelPresenter hotelPresenter, Hotel hotel) {
        Intrinsics.checkNotNullParameter(hotel, "hotel");
        hotelPresenter.currentSelectedHotel = hotel;
        if (hotel.getIsHotelPinned()) {
            hotelPresenter.getHotelPresenterViewModel().trackHisWithPinnedResult();
        }
        BaseHotelDetailViewModel viewmodel = hotelPresenter.getDetailPresenter().getHotelDetailView().getViewmodel();
        Intrinsics.m123813h(viewmodel, "null cannot be cast to non-null type com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel");
        ((HotelDetailViewModel) viewmodel).setDeeplinkSourceInfo(null);
        hotelPresenter.showDetails(hotel);
        return Unit.f159932a;
    }

    private final void initResultsView(BaseHotelResultsPresenter resultsPresenter) {
        InterfaceC83962c interfaceC83962cSubscribe = resultsPresenter.getBaseViewModel().getSearchApiErrorObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelPresenter$initResultsView$searchApiErrorDisposable$1
            @Override // zs3.InterfaceC88517g
            public final void accept(ApiError apiError) {
                this.this$0.getErrorPresenter().getViewmodel().getSearchApiErrorObserver().onNext(apiError);
                HotelPresenter hotelPresenter = this.this$0;
                hotelPresenter.show(hotelPresenter.getErrorPresenter());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        InterfaceC83962c interfaceC83962cSubscribe2 = resultsPresenter.getBaseViewModel().getShowHotelSearchViewObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelPresenter$initResultsView$showHotelSearchViewDisposable$1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                this.this$0.goBackToSearchForm();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        this.compositeDisposable.m264281d(interfaceC83962cSubscribe, interfaceC83962cSubscribe2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HotelResultsPresenter resultsPresenterDelegate$lambda$1(final HotelPresenter hotelPresenter) {
        View viewInflate = hotelPresenter.getResultsStub().inflate();
        Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.hotels.searchresults.HotelResultsPresenter");
        final HotelResultsPresenter hotelResultsPresenter = (HotelResultsPresenter) viewInflate;
        BaseHotelResultsPresenter.setUp$default(hotelResultsPresenter, hotelPresenter.getRemoteLogger(), hotelPresenter.getWebCheckoutCookieManager(), hotelPresenter.getHotelResultsViewModel(), hotelPresenter.getAbTestEvaluator(), hotelPresenter.getTnLEvaluator(), hotelPresenter.getContextInputProvider(), hotelPresenter.getHotelExposureInputs(), hotelPresenter.getHotelLauncher(), hotelPresenter.getUserStateManager(), hotelPresenter.getEgWebViewLauncher(), hotelPresenter.getRecentActivitiesAnalyticsHandler(), hotelPresenter.getLogger(), hotelPresenter.getEgMapMemoryLogger(), hotelPresenter.getBuildConfigProvider(), hotelPresenter.getSearchFormHelper(), hotelPresenter.getSearchFormLogHelper(), hotelPresenter.getWebViewHeaderProvider(), hotelPresenter.getPosProvider(), hotelPresenter.getNonFatalLogger(), hotelPresenter.getProductFlavourFeatureConfig(), hotelPresenter.getHotelEventUtil(), hotelPresenter.hotelSearchParams, null, hotelPresenter.openedFromDeeplink, 4194304, null);
        hotelPresenter.initResultsView(hotelResultsPresenter);
        InterfaceC83962c interfaceC83962cSubscribe = hotelResultsPresenter.getHotelSelectedSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelPresenter$resultsPresenterDelegate$1$1
            @Override // zs3.InterfaceC88517g
            public final void accept(Hotel hotel) {
                this.this$0.getHotelSelectedObserver$hotels_release().onNext(hotel);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, hotelPresenter.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe2 = hotelResultsPresenter.getViewModel().getHotelSearchManager().getBatchSearchSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelPresenter$resultsPresenterDelegate$1$2
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<? extends HotelSearchParams, MultiItemSessionInfo> pair) {
                HotelSearchParams hotelSearchParamsM122970e = pair.m122970e();
                this.this$0.updateSearchParams(hotelSearchParamsM122970e);
                hotelResultsPresenter.refreshSearch(hotelSearchParamsM122970e);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, hotelPresenter.compositeDisposable);
        hotelResultsPresenter.showDefault();
        return hotelResultsPresenter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void screenshotSharingItinConfirmationWebView() {
        if (getScreenshotSharingProviderConfirmation().isEnableScreenshotSharing()) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            C84086k.m264625d(getCoroutineScope(), null, null, new C156011(objectRef, null), 3, null);
            C84086k.m264625d(getCoroutineScope(), null, null, new C156022(objectRef, null), 3, null);
            C84086k.m264625d(getCoroutineScope(), null, null, new C156033(null), 3, null);
        }
    }

    private final void setUpCreateTripErrorHandling(HotelCreateTripViewModel createTripViewModel) {
        InterfaceC83962c interfaceC83962cSubscribe = createTripViewModel.getErrorObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelPresenter.setUpCreateTripErrorHandling.1
            @Override // zs3.InterfaceC88517g
            public final void accept(ApiError.Code code) throws Resources.NotFoundException {
                HotelPresenter.this.toggleFloatingLoaderVisibility(false);
                HotelPresenter.this.getHotelPresenterViewModel().trackCreateTripError();
                HotelPresenter hotelPresenter = HotelPresenter.this;
                Intrinsics.m123812g(code);
                hotelPresenter.createErrorDialog(code);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    private final void setUpErrorPresenter() {
        HotelErrorPresenter errorPresenter = getErrorPresenter();
        BaseHotelDetailViewModel viewmodel = getDetailPresenter().getHotelDetailView().getViewmodel();
        Intrinsics.m123813h(viewmodel, "null cannot be cast to non-null type com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel");
        errorPresenter.setHotelDetailViewModel((HotelDetailViewModel) viewmodel);
        HotelErrorPresenter errorPresenter2 = getErrorPresenter();
        HotelViewInjector hotelViewInjector = this.hotelViewInjector;
        if (hotelViewInjector == null) {
            Intrinsics.m123828w("hotelViewInjector");
            hotelViewInjector = null;
        }
        errorPresenter2.setUp(hotelViewInjector);
        InterfaceC83962c interfaceC83962cSubscribe = getErrorPresenter().getViewmodel().getSearchErrorObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelPresenter$setUpErrorPresenter$searchErrorDisposable$1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                this.this$0.goBackToSearchForm();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        InterfaceC83962c interfaceC83962cSubscribe2 = getErrorPresenter().getViewmodel().getDefaultErrorObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelPresenter$setUpErrorPresenter$defaultErrorDisposable$1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                this.this$0.goBackToSearchForm();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        InterfaceC83962c interfaceC83962cSubscribe3 = getErrorPresenter().getViewmodel().getFilterNoResultsObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelPresenter$setUpErrorPresenter$filterNoResultsDisposable$1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                this.this$0.getResultsPresenter().showUnfilteredResults();
                HotelPresenter hotelPresenter = this.this$0;
                hotelPresenter.show(hotelPresenter.getResultsPresenter(), 67108864);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
        InterfaceC83962c interfaceC83962cSubscribe4 = getErrorPresenter().getViewmodel().getCheckoutAlreadyBookedObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelPresenter$setUpErrorPresenter$checkoutAlreadyBookedDisposable$1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                INavUtilsWrapper navUtils = this.this$0.getHotelPresenterViewModel().getNavUtils();
                Context context = this.this$0.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                navUtils.goToItinFromConfirmation(context);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe4, "subscribe(...)");
        InterfaceC83962c interfaceC83962cSubscribe5 = getErrorPresenter().getViewmodel().getSessionTimeOutObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelPresenter$setUpErrorPresenter$sessionTimeOutDisposable$1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                this.this$0.goBackToSearchForm();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe5, "subscribe(...)");
        this.compositeDisposable.m264281d(interfaceC83962cSubscribe, interfaceC83962cSubscribe2, interfaceC83962cSubscribe3, interfaceC83962cSubscribe4, interfaceC83962cSubscribe5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showShareBanner(final ShareParams params) {
        Context context = getContext();
        Intrinsics.m123813h(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).runOnUiThread(new Runnable() { // from class: com.expedia.hotels.searchresults.o
            @Override // java.lang.Runnable
            public final void run() {
                HotelPresenter.showShareBanner$lambda$7(this.f52836d, params);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showShareBanner$lambda$7(HotelPresenter hotelPresenter, ShareParams shareParams) {
        hotelPresenter.getWebCheckoutView().setVisibleShareBanner(hotelPresenter.getShareBannerProvider(), hotelPresenter.getScreenshotSharingProviderConfirmation(), shareParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startCheckoutPerformanceTracker() {
        InterfaceC72640c0 rumTrackerProvider = getRumTrackerProvider();
        ScreenId screenId = ScreenId.CHECKOUT_NATIVE;
        rumTrackerProvider.trackEvent(new ViewInit(screenId.getId(), screenId.getId(), C65649d.m205272a(getTnLEvaluator()), null, 8, null));
    }

    private final void startPriceAlertsProcess(HotelDetailViewModel hotelDetailViewModel, boolean isDeeplinkNavigation, String hotelId) {
        if (hotelDetailViewModel.shouldShowPriceAlertsComponents()) {
            final InterfaceC79132l lodgingPriceAlertsViewModel = hotelDetailViewModel.getLodgingPriceAlertsViewModel();
            lodgingPriceAlertsViewModel.mo249437U2(hotelId);
            lodgingPriceAlertsViewModel.mo249440X0(new Function2() { // from class: com.expedia.hotels.searchresults.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HotelPresenter.startPriceAlertsProcess$lambda$14$lambda$13(lodgingPriceAlertsViewModel, this, (r22) obj, (n22) obj2);
                }
            });
            if (isDeeplinkNavigation) {
                lodgingPriceAlertsViewModel.mo249441f();
            } else {
                lodgingPriceAlertsViewModel.mo249438V0();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startPriceAlertsProcess$lambda$14$lambda$13(InterfaceC79132l interfaceC79132l, HotelPresenter hotelPresenter, r22 subscriptionStatusType, n22 trackingToastType) {
        PriceAlertsAnalytics analytics;
        Map<r22, Map<n22, AlertMessageAnalytics>> mapM243400a;
        Map<n22, AlertMessageAnalytics> map;
        AlertMessageAnalytics alertMessageAnalytics;
        ClientSideImpressionEventAnalytics impression;
        Intrinsics.checkNotNullParameter(subscriptionStatusType, "subscriptionStatusType");
        Intrinsics.checkNotNullParameter(trackingToastType, "trackingToastType");
        LodgingPriceAlertsState lodgingPriceAlertsStateMo240752a = interfaceC79132l.mo249442v2().getValue().mo240752a();
        if (lodgingPriceAlertsStateMo240752a != null && (analytics = lodgingPriceAlertsStateMo240752a.getAnalytics()) != null && (mapM243400a = analytics.m243400a()) != null && (map = mapM243400a.get(subscriptionStatusType)) != null && (alertMessageAnalytics = map.get(trackingToastType)) != null && (impression = alertMessageAnalytics.getImpression()) != null) {
            C68042r.m213551n(hotelPresenter.getHotelPresenterViewModel().getTrackingProvider().getTracking(), impression);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toggleFloatingLoaderVisibility(boolean shouldShow) {
        C78332b<Boolean> showLoaderSubject;
        HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar = getDetailPresenter().getHotelDetailView().getHotelDetailsLodgingToolbar();
        if (hotelDetailsLodgingToolbar == null || (showLoaderSubject = hotelDetailsLodgingToolbar.getShowLoaderSubject()) == null) {
            return;
        }
        showLoaderSubject.onNext(Boolean.valueOf(shouldShow));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateSearchParams(HotelSearchParams params) {
        this.hotelSearchParams = params;
        getErrorPresenter().getViewmodel().getParamsSubject().onNext(params);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebCheckoutView webCheckoutViewDelegate$lambda$0(final HotelPresenter hotelPresenter, final Context context) {
        View viewInflate = hotelPresenter.getWebCheckoutViewStub().inflate();
        Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.checkout.WebCheckoutView");
        final WebCheckoutView webCheckoutView = (WebCheckoutView) viewInflate;
        hotelPresenter.getHotelWebCheckoutViewViewModel().setCreateTripViewModel(hotelPresenter.getHotelPresenterViewModel().getCreateTripViewModel());
        hotelPresenter.setUpCreateTripErrorHandling(hotelPresenter.getHotelWebCheckoutViewViewModel().getCreateTripViewModel());
        webCheckoutView.setViewModel(hotelPresenter.getHotelWebCheckoutViewViewModel());
        InterfaceC83962c interfaceC83962cSubscribe = hotelPresenter.getHotelWebCheckoutViewViewModel().getCloseView().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelPresenter$webCheckoutViewDelegate$1$1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                webCheckoutView.clearHistory();
                HotelWebCheckoutViewViewModel hotelWebCheckoutViewViewModel = hotelPresenter.getHotelWebCheckoutViewViewModel();
                String string = context.getString(C10001R.string.clear_webview_url);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                hotelWebCheckoutViewViewModel.postUrl(string);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, hotelPresenter.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe2 = hotelPresenter.getHotelWebCheckoutViewViewModel().getBackObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelPresenter$webCheckoutViewDelegate$1$2
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                this.this$0.back();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, hotelPresenter.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe3 = hotelPresenter.getHotelWebCheckoutViewViewModel().getBlankViewObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelPresenter$webCheckoutViewDelegate$1$3
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                if (webCheckoutView.getVisibility() == 0) {
                    super/*com.expedia.bookings.androidcommon.presenter.Presenter*/.back();
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, hotelPresenter.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe4 = hotelPresenter.getHotelWebCheckoutViewViewModel().getFinishActivitySubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelPresenter$webCheckoutViewDelegate$1$4
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                Context context2 = context;
                Intrinsics.m123813h(context2, "null cannot be cast to non-null type com.expedia.hotels.main.HotelActivity");
                ((HotelActivity) context2).getViewModel().finishHotelActivity();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe4, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe4, hotelPresenter.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe5 = hotelPresenter.getHotelWebCheckoutViewViewModel().getShowNativeSearchObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelPresenter$webCheckoutViewDelegate$1$5
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                this.this$0.goBackToSearchForm();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe5, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe5, hotelPresenter.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe6 = hotelPresenter.getHotelWebCheckoutViewViewModel().getItinCheckoutObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelPresenter$webCheckoutViewDelegate$1$6
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                List<LodgingPrepareCheckoutAction.CheckoutOption> checkoutOptions;
                ItinCheckoutUtil itinCheckoutUtil = this.this$0.getItinCheckoutUtil();
                Context context2 = context;
                Intrinsics.m123812g(str);
                String tripErrorId = this.this$0.getHotelWebCheckoutViewViewModel().getTripErrorId();
                ItinConfirmationType itinConfirmationType = ItinConfirmationType.HOTEL;
                HotelOffersResponse.HotelRoomResponse hotelRoomResponseM246049e = this.this$0.getHotelWebCheckoutViewViewModel().getRoomOfferObservable().m246049e();
                if (hotelRoomResponseM246049e == null || (checkoutOptions = hotelRoomResponseM246049e.checkoutOptions) == null) {
                    checkoutOptions = this.this$0.getHotelWebCheckoutViewViewModel().getCheckoutOptions();
                }
                ItinCheckoutUtil.DefaultImpls.launchConfirmationWithTripId$default(itinCheckoutUtil, context2, str, tripErrorId, itinConfirmationType, null, false, null, checkoutOptions, 112, null);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe6, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe6, hotelPresenter.compositeDisposable);
        return webCheckoutView;
    }

    @Override // com.expedia.bookings.androidcommon.presenter.Presenter
    public boolean back() {
        if (Intrinsics.m123810e(getCurrentState(), HotelDetailPresenter.class.getName())) {
            getHotelPresenterViewModel().resumeLodgingSRPVideoAdPlayback();
            Context context = getContext();
            if (context instanceof FragmentActivity) {
                FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                if (supportFragmentManager.m18199w0() > 0) {
                    supportFragmentManager.m18159g1();
                    return true;
                }
            }
        }
        if (!Intrinsics.m123810e(getCurrentState(), WebCheckoutView.class.getName())) {
            if ((Intrinsics.m123810e(getCurrentState(), HotelErrorPresenter.class.getName()) && getErrorPresenter().back()) || getLoadingOverlay().getVisibility() == 0) {
                return true;
            }
            return super.back();
        }
        getWebCheckoutView().back();
        BaseHotelDetailViewModel viewmodel = getDetailPresenter().getHotelDetailView().getViewmodel();
        Intrinsics.m123813h(viewmodel, "null cannot be cast to non-null type com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel");
        HotelDetailViewModel hotelDetailViewModel = (HotelDetailViewModel) viewmodel;
        if (this.shouldRefreshOnDetailPageOnBack) {
            hotelDetailViewModel.refresh();
            this.shouldRefreshOnDetailPageOnBack = false;
        }
        WebHistoryItem currentItem = getWebCheckoutView().getWebView().copyBackForwardList().getCurrentItem();
        boolean z14 = ((currentItem != null ? currentItem.getUrl() : null) == null) && LodgingContainerTNLKt.shouldLaunchPDPContainer(getTnLEvaluator(), getAffiliateTokenSource().isAnAffiliate());
        if (this.navigateToPreviousScreen || getBackStack().size() == 0 || z14) {
            FragmentActivity parentActivity = ViewExtensionsKt.getParentActivity(this);
            if (parentActivity != null) {
                parentActivity.finish();
            }
            this.navigateToPreviousScreen = false;
        }
        return true;
    }

    @NotNull
    public final ABTestEvaluator getAbTestEvaluator() {
        ABTestEvaluator aBTestEvaluator = this.abTestEvaluator;
        if (aBTestEvaluator != null) {
            return aBTestEvaluator;
        }
        Intrinsics.m123828w("abTestEvaluator");
        return null;
    }

    @NotNull
    public final AffiliateTokenSource getAffiliateTokenSource() {
        AffiliateTokenSource affiliateTokenSource = this.affiliateTokenSource;
        if (affiliateTokenSource != null) {
            return affiliateTokenSource;
        }
        Intrinsics.m123828w("affiliateTokenSource");
        return null;
    }

    @NotNull
    public final BaseHotelDetailViewModel getBaseHotelDetailViewModel() {
        BaseHotelDetailViewModel baseHotelDetailViewModel = this.baseHotelDetailViewModel;
        if (baseHotelDetailViewModel != null) {
            return baseHotelDetailViewModel;
        }
        Intrinsics.m123828w("baseHotelDetailViewModel");
        return null;
    }

    @NotNull
    public final BrandNameSource getBrandNameSource() {
        BrandNameSource brandNameSource = this.brandNameSource;
        if (brandNameSource != null) {
            return brandNameSource;
        }
        Intrinsics.m123828w("brandNameSource");
        return null;
    }

    @NotNull
    public final BuildConfigProvider getBuildConfigProvider() {
        BuildConfigProvider buildConfigProvider = this.buildConfigProvider;
        if (buildConfigProvider != null) {
            return buildConfigProvider;
        }
        Intrinsics.m123828w("buildConfigProvider");
        return null;
    }

    @NotNull
    public final C8905a getCheckoutNavigator() {
        C8905a c8905a = this.checkoutNavigator;
        if (c8905a != null) {
            return c8905a;
        }
        Intrinsics.m123828w("checkoutNavigator");
        return null;
    }

    @NotNull
    public final BexApiContextInputProvider getContextInputProvider() {
        BexApiContextInputProvider bexApiContextInputProvider = this.contextInputProvider;
        if (bexApiContextInputProvider != null) {
            return bexApiContextInputProvider;
        }
        Intrinsics.m123828w("contextInputProvider");
        return null;
    }

    @NotNull
    public final InterfaceC84103o0 getCoroutineScope() {
        InterfaceC84103o0 interfaceC84103o0 = this.coroutineScope;
        if (interfaceC84103o0 != null) {
            return interfaceC84103o0;
        }
        Intrinsics.m123828w("coroutineScope");
        return null;
    }

    /* renamed from: getCurrentSelectedHotel$hotels_release, reason: from getter */
    public final Hotel getCurrentSelectedHotel() {
        return this.currentSelectedHotel;
    }

    public final DeeplinkSourceInfo getDeeplinkSourceInfo() {
        return this.deeplinkSourceInfo;
    }

    @NotNull
    public final Presenter.DefaultTransition getDefaultCKOTransition() {
        return this.defaultCKOTransition;
    }

    @NotNull
    public final Presenter.DefaultTransition getDefaultDetailsTransition() {
        return this.defaultDetailsTransition;
    }

    @NotNull
    public final Presenter.DefaultTransition getDefaultResultsTransition() {
        return this.defaultResultsTransition;
    }

    @NotNull
    public final ScaleTransition getDetailsToError() {
        return this.detailsToError;
    }

    @NotNull
    public final Presenter.Transition getDetailsToWebCheckoutView() {
        return this.detailsToWebCheckoutView;
    }

    @NotNull
    public final EGMapMemoryLogger getEgMapMemoryLogger() {
        EGMapMemoryLogger eGMapMemoryLogger = this.egMapMemoryLogger;
        if (eGMapMemoryLogger != null) {
            return eGMapMemoryLogger;
        }
        Intrinsics.m123828w("egMapMemoryLogger");
        return null;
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
    public final FeatureSource getFeatureSource() {
        FeatureSource featureSource = this.featureSource;
        if (featureSource != null) {
            return featureSource;
        }
        Intrinsics.m123828w("featureSource");
        return null;
    }

    @NotNull
    public final HotelDetailPresenterViewModel getHotelDetailPresenterViewModel() {
        HotelDetailPresenterViewModel hotelDetailPresenterViewModel = this.hotelDetailPresenterViewModel;
        if (hotelDetailPresenterViewModel != null) {
            return hotelDetailPresenterViewModel;
        }
        Intrinsics.m123828w("hotelDetailPresenterViewModel");
        return null;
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
    public final HotelExposureInputs getHotelExposureInputs() {
        HotelExposureInputs hotelExposureInputs = this.hotelExposureInputs;
        if (hotelExposureInputs != null) {
            return hotelExposureInputs;
        }
        Intrinsics.m123828w("hotelExposureInputs");
        return null;
    }

    @NotNull
    public final HotelLauncher getHotelLauncher() {
        HotelLauncher hotelLauncher = this.hotelLauncher;
        if (hotelLauncher != null) {
            return hotelLauncher;
        }
        Intrinsics.m123828w("hotelLauncher");
        return null;
    }

    @NotNull
    public final BaseHotelMapViewModel getHotelMapViewModel() {
        BaseHotelMapViewModel baseHotelMapViewModel = this.hotelMapViewModel;
        if (baseHotelMapViewModel != null) {
            return baseHotelMapViewModel;
        }
        Intrinsics.m123828w("hotelMapViewModel");
        return null;
    }

    @NotNull
    public final HotelPresenterViewModel getHotelPresenterViewModel() {
        HotelPresenterViewModel hotelPresenterViewModel = this.hotelPresenterViewModel;
        if (hotelPresenterViewModel != null) {
            return hotelPresenterViewModel;
        }
        Intrinsics.m123828w("hotelPresenterViewModel");
        return null;
    }

    @NotNull
    public final HotelResultsViewModel getHotelResultsViewModel() {
        HotelResultsViewModel hotelResultsViewModel = this.hotelResultsViewModel;
        if (hotelResultsViewModel != null) {
            return hotelResultsViewModel;
        }
        Intrinsics.m123828w("hotelResultsViewModel");
        return null;
    }

    public final HotelSearchParams getHotelSearchParams() {
        return this.hotelSearchParams;
    }

    @NotNull
    public final InterfaceC80856x<Hotel> getHotelSelectedObserver$hotels_release() {
        return this.hotelSelectedObserver;
    }

    @NotNull
    public final HotelTracking getHotelTracking() {
        HotelTracking hotelTracking = this.hotelTracking;
        if (hotelTracking != null) {
            return hotelTracking;
        }
        Intrinsics.m123828w("hotelTracking");
        return null;
    }

    @NotNull
    public final HotelWebCheckoutViewViewModel getHotelWebCheckoutViewViewModel() {
        HotelWebCheckoutViewViewModel hotelWebCheckoutViewViewModel = this.hotelWebCheckoutViewViewModel;
        if (hotelWebCheckoutViewViewModel != null) {
            return hotelWebCheckoutViewViewModel;
        }
        Intrinsics.m123828w("hotelWebCheckoutViewViewModel");
        return null;
    }

    @NotNull
    public final ItinCheckoutUtil getItinCheckoutUtil() {
        ItinCheckoutUtil itinCheckoutUtil = this.itinCheckoutUtil;
        if (itinCheckoutUtil != null) {
            return itinCheckoutUtil;
        }
        Intrinsics.m123828w("itinCheckoutUtil");
        return null;
    }

    @NotNull
    public final LoadingOverlayWidget getLoadingOverlay() {
        return (LoadingOverlayWidget) this.loadingOverlay.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final FirebaseCrashlyticsLogger getLogger() {
        FirebaseCrashlyticsLogger firebaseCrashlyticsLogger = this.logger;
        if (firebaseCrashlyticsLogger != null) {
            return firebaseCrashlyticsLogger;
        }
        Intrinsics.m123828w("logger");
        return null;
    }

    public final boolean getNavigateToPreviousScreen() {
        return this.navigateToPreviousScreen;
    }

    @NotNull
    public final NonFatalLogger getNonFatalLogger() {
        NonFatalLogger nonFatalLogger = this.nonFatalLogger;
        if (nonFatalLogger != null) {
            return nonFatalLogger;
        }
        Intrinsics.m123828w("nonFatalLogger");
        return null;
    }

    public final boolean getOpenedFromDeeplink() {
        return this.openedFromDeeplink;
    }

    @NotNull
    public final IPOSInfoProvider getPosProvider() {
        IPOSInfoProvider iPOSInfoProvider = this.posProvider;
        if (iPOSInfoProvider != null) {
            return iPOSInfoProvider;
        }
        Intrinsics.m123828w("posProvider");
        return null;
    }

    @NotNull
    public final ProductFlavourFeatureConfig getProductFlavourFeatureConfig() {
        ProductFlavourFeatureConfig productFlavourFeatureConfig = this.productFlavourFeatureConfig;
        if (productFlavourFeatureConfig != null) {
            return productFlavourFeatureConfig;
        }
        Intrinsics.m123828w("productFlavourFeatureConfig");
        return null;
    }

    @NotNull
    public final C55361h getPublishInteractionUseCase() {
        C55361h c55361h = this.publishInteractionUseCase;
        if (c55361h != null) {
            return c55361h;
        }
        Intrinsics.m123828w("publishInteractionUseCase");
        return null;
    }

    @NotNull
    public final QualtricsSurvey getQualtrics() {
        QualtricsSurvey qualtricsSurvey = this.qualtrics;
        if (qualtricsSurvey != null) {
            return qualtricsSurvey;
        }
        Intrinsics.m123828w("qualtrics");
        return null;
    }

    @NotNull
    public final RecentActivitiesAnalyticsHandler getRecentActivitiesAnalyticsHandler() {
        RecentActivitiesAnalyticsHandler recentActivitiesAnalyticsHandler = this.recentActivitiesAnalyticsHandler;
        if (recentActivitiesAnalyticsHandler != null) {
            return recentActivitiesAnalyticsHandler;
        }
        Intrinsics.m123828w("recentActivitiesAnalyticsHandler");
        return null;
    }

    @NotNull
    public final RemoteLogger getRemoteLogger() {
        RemoteLogger remoteLogger = this.remoteLogger;
        if (remoteLogger != null) {
            return remoteLogger;
        }
        Intrinsics.m123828w("remoteLogger");
        return null;
    }

    @NotNull
    public final LeftToRightTransition getResultsToDetail() {
        return this.resultsToDetail;
    }

    @NotNull
    public final InterfaceC72640c0 getRumTrackerProvider() {
        InterfaceC72640c0 interfaceC72640c0 = this.rumTrackerProvider;
        if (interfaceC72640c0 != null) {
            return interfaceC72640c0;
        }
        Intrinsics.m123828w("rumTrackerProvider");
        return null;
    }

    @NotNull
    public final ScreenshotSharingProviderConfirmation getScreenshotSharingProviderConfirmation() {
        ScreenshotSharingProviderConfirmation screenshotSharingProviderConfirmation = this.screenshotSharingProviderConfirmation;
        if (screenshotSharingProviderConfirmation != null) {
            return screenshotSharingProviderConfirmation;
        }
        Intrinsics.m123828w("screenshotSharingProviderConfirmation");
        return null;
    }

    @NotNull
    public final SearchFormHelper getSearchFormHelper() {
        SearchFormHelper searchFormHelper = this.searchFormHelper;
        if (searchFormHelper != null) {
            return searchFormHelper;
        }
        Intrinsics.m123828w("searchFormHelper");
        return null;
    }

    @NotNull
    public final SearchFormLogHelper getSearchFormLogHelper() {
        SearchFormLogHelper searchFormLogHelper = this.searchFormLogHelper;
        if (searchFormLogHelper != null) {
            return searchFormLogHelper;
        }
        Intrinsics.m123828w("searchFormLogHelper");
        return null;
    }

    @NotNull
    public final ShareBannerProvider getShareBannerProvider() {
        ShareBannerProvider shareBannerProvider = this.shareBannerProvider;
        if (shareBannerProvider != null) {
            return shareBannerProvider;
        }
        Intrinsics.m123828w("shareBannerProvider");
        return null;
    }

    @NotNull
    public final TnLEvaluator getTnLEvaluator() {
        TnLEvaluator tnLEvaluator = this.tnLEvaluator;
        if (tnLEvaluator != null) {
            return tnLEvaluator;
        }
        Intrinsics.m123828w("tnLEvaluator");
        return null;
    }

    @NotNull
    public final ToolbarDuetSurveyImpl getToolbarDuetSurveyImpl() {
        ToolbarDuetSurveyImpl toolbarDuetSurveyImpl = this.toolbarDuetSurveyImpl;
        if (toolbarDuetSurveyImpl != null) {
            return toolbarDuetSurveyImpl;
        }
        Intrinsics.m123828w("toolbarDuetSurveyImpl");
        return null;
    }

    @NotNull
    public final TripsViewDataHandler getTripsViewDataHandler() {
        TripsViewDataHandler tripsViewDataHandler = this.tripsViewDataHandler;
        if (tripsViewDataHandler != null) {
            return tripsViewDataHandler;
        }
        Intrinsics.m123828w("tripsViewDataHandler");
        return null;
    }

    @NotNull
    public final UserLoginStateChangeListener getUserLoginStateChangeListener() {
        UserLoginStateChangeListener userLoginStateChangeListener = this.userLoginStateChangeListener;
        if (userLoginStateChangeListener != null) {
            return userLoginStateChangeListener;
        }
        Intrinsics.m123828w("userLoginStateChangeListener");
        return null;
    }

    @NotNull
    public final UserState getUserState() {
        UserState userState = this.userState;
        if (userState != null) {
            return userState;
        }
        Intrinsics.m123828w("userState");
        return null;
    }

    @NotNull
    public final IUserStateManager getUserStateManager() {
        IUserStateManager iUserStateManager = this.userStateManager;
        if (iUserStateManager != null) {
            return iUserStateManager;
        }
        Intrinsics.m123828w("userStateManager");
        return null;
    }

    @NotNull
    public final WebCheckoutCookieManager getWebCheckoutCookieManager() {
        WebCheckoutCookieManager webCheckoutCookieManager = this.webCheckoutCookieManager;
        if (webCheckoutCookieManager != null) {
            return webCheckoutCookieManager;
        }
        Intrinsics.m123828w("webCheckoutCookieManager");
        return null;
    }

    @NotNull
    public final Presenter.Transition getWebCheckoutViewToError() {
        return this.webCheckoutViewToError;
    }

    @NotNull
    public final Presenter.Transition getWebCheckoutViewToResults() {
        return this.webCheckoutViewToResults;
    }

    @NotNull
    public final WebViewHeaderProvider getWebViewHeaderProvider() {
        WebViewHeaderProvider webViewHeaderProvider = this.webViewHeaderProvider;
        if (webViewHeaderProvider != null) {
            return webViewHeaderProvider;
        }
        Intrinsics.m123828w("webViewHeaderProvider");
        return null;
    }

    public final void goBackToSearchForm() {
        FragmentActivity parentActivity = ViewExtensionsKt.getParentActivity(this);
        if (parentActivity != null) {
            parentActivity.finish();
        }
    }

    public final void handleBackFromPDPContainer(Intent intent) {
        HotelPresenter hotelPresenter;
        HotelSearchParams hotelSearchParams = this.hotelSearchParams;
        if (intent == null || hotelSearchParams == null) {
            return;
        }
        HotelSearchParams hotelSearchParamsBackFromPDPContainer = getHotelLauncher().backFromPDPContainer(intent, hotelSearchParams);
        if (hotelSearchParams.isUpdatedWith(hotelSearchParamsBackFromPDPContainer)) {
            getResultsPresenter().getViewModel().searchParamsWasChangedOnDetailPage();
            hotelPresenter = this;
            handleGenericSearch$default(hotelPresenter, hotelSearchParamsBackFromPDPContainer, 0, null, 6, null);
        } else {
            hotelPresenter = this;
        }
        hotelPresenter.getResultsPresenter().getReDrawComparableDialog().onNext(Unit.f159932a);
    }

    public final void handleCKODeepLink(String url, boolean navigateToBack) {
        this.navigateToPreviousScreen = navigateToBack;
        getDeepLinkHandler().handleCKONavigationViaDeepLink(url);
    }

    public final void handleCheckoutContainerData(@NotNull LodgingNavigateToCheckoutData data, boolean navigateToBack) {
        HotelCreateTripViewModel createTripViewModel;
        C78332b<LodgingNavigateToCheckoutData> checkoutContainerData;
        Intrinsics.checkNotNullParameter(data, "data");
        this.navigateToPreviousScreen = navigateToBack;
        WebViewViewModel viewModel = getWebCheckoutView().getViewModel();
        HotelWebCheckoutViewViewModel hotelWebCheckoutViewViewModel = viewModel instanceof HotelWebCheckoutViewViewModel ? (HotelWebCheckoutViewViewModel) viewModel : null;
        String checkoutUrl = data.getCheckoutUrl();
        HttpUrl httpUrl = checkoutUrl != null ? HttpUrl.INSTANCE.parse(checkoutUrl) : null;
        boolean z14 = httpUrl != null && UrlExtensionsKt.pathMatches(httpUrl, HotelWebCheckoutViewViewModelKt.HYBRID_CHECKOUT_URL_PATH_PATTERN);
        if ((TnLEvaluator.DefaultImpls.isVariantOne$default(getTnLEvaluator(), TnLMVTValue.HYBRID_CHECKOUT_TRAFFIC_CONTROLLER, false, 2, null) || TnLEvaluator.DefaultImpls.isVariantOne$default(getTnLEvaluator(), TnLMVTValue.NATIVE_CHECKOUT_EXPERIENCE, false, 2, null)) && z14) {
            toggleFloatingLoaderVisibility(true);
        } else {
            setDefaultTransition(HotelActivity.Screen.CKO);
        }
        if (hotelWebCheckoutViewViewModel == null || (createTripViewModel = hotelWebCheckoutViewViewModel.getCreateTripViewModel()) == null || (checkoutContainerData = createTripViewModel.getCheckoutContainerData()) == null) {
            return;
        }
        checkoutContainerData.onNext(data);
    }

    public final void handleDeepLink(HotelSearchParams params, HotelLandingPage landingPage, boolean openSearchWizard) {
        getDeepLinkHandler().handleNavigationViaDeepLink(params, landingPage, openSearchWizard);
    }

    public final void handleGenericSearch(@NotNull HotelSearchParams params, int flags, @NotNull LineOfBusiness lineOfBusiness) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        updateSearchParams(params);
        getResultsPresenter().getBaseViewModel().setLineOfBusiness(lineOfBusiness);
        show(getResultsPresenter(), flags);
        getResultsPresenter().getBaseViewModel().getParamsSubject().onNext(params);
        getResultsPresenter().getViewModel().showCloseIconToolbarBtn(params.getShowCloseIconOnToolbar());
        getResultsPresenter().getViewModel().setDeeplinkSourceInfo(this.deeplinkSourceInfo);
    }

    public final void handleHotelIdSearch$hotels_release(@NotNull HotelSearchParams params, boolean goToResults) {
        Intrinsics.checkNotNullParameter(params, "params");
        updateSearchParams(params);
        if (goToResults) {
            setDefaultTransition(HotelActivity.Screen.RESULTS);
            show(getResultsPresenter(), 67108864);
            getResultsPresenter().getBaseViewModel().getParamsSubject().onNext(params);
            getResultsPresenter().getViewModel().showCloseIconToolbarBtn(params.getShowCloseIconOnToolbar());
            return;
        }
        BaseHotelDetailViewModel viewmodel = getDetailPresenter().getHotelDetailView().getViewmodel();
        Intrinsics.m123813h(viewmodel, "null cannot be cast to non-null type com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel");
        HotelDetailViewModel hotelDetailViewModel = (HotelDetailViewModel) viewmodel;
        hotelDetailViewModel.setDeeplinkSourceInfo(this.deeplinkSourceInfo);
        hotelDetailViewModel.updateFirstCarouselImage("");
        setDefaultTransition(HotelActivity.Screen.DETAILS);
        getResultsPresenter().getBaseViewModel().setFromHotelPDPDeepLink(true);
        Hotel hotel = new Hotel();
        hotel.setHotelId(params.getSuggestion().hotelId);
        showDetails(hotel);
    }

    public final void initDetailViewModel$hotels_release() {
        BaseHotelDetailViewModel viewmodel = getDetailPresenter().getHotelDetailView().getViewmodel();
        Intrinsics.m123813h(viewmodel, "null cannot be cast to non-null type com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel");
        final HotelDetailViewModel hotelDetailViewModel = (HotelDetailViewModel) viewmodel;
        if (TnLEvaluator.DefaultImpls.isVariant$default(getTnLEvaluator(), TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null)) {
            InterfaceC83962c interfaceC83962cSubscribe = getUserLoginStateChangeListener().getUserLoginStateChanged().distinct().filter(new InterfaceC88527q() { // from class: com.expedia.hotels.searchresults.HotelPresenter$initDetailViewModel$1
                @Override // zs3.InterfaceC88527q
                public final boolean test(Boolean it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return it.booleanValue();
                }
            }).subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelPresenter$initDetailViewModel$2
                @Override // zs3.InterfaceC88517g
                public final void accept(Boolean it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (Intrinsics.m123810e(this.this$0.getCurrentState(), WebCheckoutView.class.getName())) {
                        this.this$0.shouldRefreshOnDetailPageOnBack = true;
                    } else {
                        hotelDetailViewModel.refresh();
                    }
                }
            });
            Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        }
        InterfaceC83962c interfaceC83962cSubscribe2 = hotelDetailViewModel.getFetchInProgressSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelPresenter$initDetailViewModel$fetchInProgressDisposable$1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                if (this.this$0.getHotelPresenterViewModel().getIsSRPToPDPExperienceVariant()) {
                    this.this$0.getLoadingOverlay().setVisibility(8);
                } else {
                    this.this$0.getDetailPresenter().getViewModel().getShowScreenLoader().onNext(Unit.f159932a);
                    this.this$0.getLoadingOverlay().setVisibility(0);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        InterfaceC83962c interfaceC83962cSubscribe3 = hotelDetailViewModel.getFetchCancelledSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelPresenter$initDetailViewModel$fetchCancelledDisposable$1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                this.this$0.getLoadingOverlay().setVisibility(8);
                C78332b<Boolean> hideScreenLoader = this.this$0.getDetailPresenter().getViewModel().getHideScreenLoader();
                Boolean bool = Boolean.FALSE;
                hideScreenLoader.onNext(bool);
                this.this$0.getResultsPresenter().getComparableDetailSubject().onNext(bool);
                this.this$0.goBackToSearchForm();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
        InterfaceC83962c interfaceC83962cSubscribe4 = hotelDetailViewModel.getStopLoadingDetailSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelPresenter$initDetailViewModel$stopLoadingDetailDisposable$1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                this.this$0.getLoadingOverlay().setVisibility(8);
                C78332b<Boolean> hideScreenLoader = this.this$0.getDetailPresenter().getViewModel().getHideScreenLoader();
                Boolean bool = Boolean.FALSE;
                hideScreenLoader.onNext(bool);
                this.this$0.getResultsPresenter().getComparableDetailSubject().onNext(bool);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe4, "subscribe(...)");
        InterfaceC83962c interfaceC83962cSubscribe5 = getDetailPresenter().getHotelDetailView().getViewmodel().getHotelOffersSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelPresenter$initDetailViewModel$hotelOfferDisposable$1
            @Override // zs3.InterfaceC88517g
            public final void accept(HotelOffersResponse hotelOffersResponse) {
                this.this$0.getLoadingOverlay().setVisibility(8);
                this.this$0.getDetailPresenter().getViewModel().getHideScreenLoader().onNext(Boolean.FALSE);
                if (this.this$0.getHotelPresenterViewModel().getIsSRPToPDPExperienceVariant()) {
                    return;
                }
                if (Intrinsics.m123810e(this.this$0.getCurrentState(), this.this$0.getDetailPresenter().getClass().getName())) {
                    this.this$0.getDetailPresenter().getHotelDetailView().getViewmodel().addViewsAfterTransition();
                } else {
                    HotelPresenter hotelPresenter = this.this$0;
                    hotelPresenter.show(hotelPresenter.getDetailPresenter());
                    this.this$0.getDetailPresenter().showDefault();
                }
                this.this$0.getResultsPresenter().getComparableDetailSubject().onNext(Boolean.TRUE);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe5, "subscribe(...)");
        InterfaceC83962c interfaceC83962cSubscribe6 = getDetailPresenter().getHotelDetailView().getViewmodel().getGroundTransfersOfferTokenSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelPresenter$initDetailViewModel$groundTransfersSelectedDisposable$1
            @Override // zs3.InterfaceC88517g
            public final void accept(List<String> list) {
                WebViewViewModel viewModel = this.this$0.getWebCheckoutView().getViewModel();
                Intrinsics.m123813h(viewModel, "null cannot be cast to non-null type com.expedia.hotels.checkout.HotelWebCheckoutViewViewModel");
                ((HotelWebCheckoutViewViewModel) viewModel).getGroundTransfersOfferObservable().onNext(list);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe6, "subscribe(...)");
        InterfaceC83962c interfaceC83962cSubscribe7 = getDetailPresenter().getHotelDetailView().getViewmodel().getRoomPriceOptionSelectedSubject().map(new InterfaceC88525o() { // from class: com.expedia.hotels.searchresults.HotelPresenter$initDetailViewModel$roomSelectedDisposable$1
            @Override // zs3.InterfaceC88525o
            public final HotelOffersResponse.HotelRoomResponse apply(Pair<? extends HotelOffersResponse.HotelRoomResponse, Boolean> pair) {
                return pair.m122970e();
            }
        }).subscribe((InterfaceC88517g<? super R>) new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelPresenter$initDetailViewModel$roomSelectedDisposable$2
            @Override // zs3.InterfaceC88517g
            public final void accept(HotelOffersResponse.HotelRoomResponse roomOffer) {
                Intrinsics.checkNotNullParameter(roomOffer, "roomOffer");
                WebViewViewModel viewModel = this.this$0.getWebCheckoutView().getViewModel();
                Intrinsics.m123813h(viewModel, "null cannot be cast to non-null type com.expedia.hotels.checkout.HotelWebCheckoutViewViewModel");
                HotelWebCheckoutViewViewModel hotelWebCheckoutViewViewModel = (HotelWebCheckoutViewViewModel) viewModel;
                hotelWebCheckoutViewViewModel.getHotelSearchParamsObservable().onNext(this.this$0.getHotelSearchParams());
                hotelWebCheckoutViewViewModel.getRoomOfferObservable().onNext(roomOffer);
                this.this$0.getDetailPresenter().getHotelDetailView().getViewmodel().setHotelPdpPage(false);
                if (TnLEvaluator.DefaultImpls.isVariantOne$default(this.this$0.getTnLEvaluator(), TnLMVTValue.HYBRID_CHECKOUT_TRAFFIC_CONTROLLER, false, 2, null) || TnLEvaluator.DefaultImpls.isVariantOne$default(this.this$0.getTnLEvaluator(), TnLMVTValue.NATIVE_CHECKOUT_EXPERIENCE, false, 2, null)) {
                    this.this$0.toggleFloatingLoaderVisibility(true);
                } else {
                    HotelPresenter hotelPresenter = this.this$0;
                    hotelPresenter.show(hotelPresenter.getWebCheckoutView());
                }
                this.this$0.screenshotSharingItinConfirmationWebView();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe7, "subscribe(...)");
        InterfaceC83962c interfaceC83962cSubscribe8 = getHotelWebCheckoutViewViewModel().getShowWebViewTrigger().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelPresenter$initDetailViewModel$3
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                this.this$0.toggleFloatingLoaderVisibility(false);
                HotelPresenter hotelPresenter = this.this$0;
                hotelPresenter.show(hotelPresenter.getWebCheckoutView());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe8, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe8, this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe9 = hotelDetailViewModel.getParamsSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelPresenter$initDetailViewModel$swpParamsChangedDisposable$1
            @Override // zs3.InterfaceC88517g
            public final void accept(HotelSearchParams hotelSearchParams) {
                if (hotelSearchParams.isExactSearch()) {
                    HotelPresenter hotelPresenter = this.this$0;
                    Intrinsics.m123812g(hotelSearchParams);
                    hotelPresenter.updateSearchParams(hotelSearchParams);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe9, "subscribe(...)");
        InterfaceC83962c interfaceC83962cSubscribe10 = getDetailPresenter().getHotelDetailView().getViewmodel().getHotelNameObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelPresenter$initDetailViewModel$4
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                this.this$0.getHotelWebCheckoutViewViewModel().getHotelNameObservable().onNext(str);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe10, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe10, this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe11 = getHotelWebCheckoutViewViewModel().getNativeCheckoutTrigger().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelPresenter$initDetailViewModel$5
            @Override // zs3.InterfaceC88517g
            public final void accept(CheckoutIdentifiers checkoutIdentifiers) {
                this.this$0.toggleFloatingLoaderVisibility(false);
                this.this$0.startCheckoutPerformanceTracker();
                if (LodgingContainerTNLKt.shouldLaunchPDPContainer(this.this$0.getTnLEvaluator(), this.this$0.getAffiliateTokenSource().isAnAffiliate())) {
                    Context context = this.this$0.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    Activity activityM122121a = C40649n.m122121a(context);
                    if (activityM122121a != null) {
                        activityM122121a.finish();
                    }
                }
                C8905a checkoutNavigator = this.this$0.getCheckoutNavigator();
                Context context2 = this.this$0.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                Intrinsics.m123812g(checkoutIdentifiers);
                checkoutNavigator.m35595e(context2, checkoutIdentifiers);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe11, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe11, this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe12 = getHotelWebCheckoutViewViewModel().getCheckoutErrorTokenTrigger().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelPresenter$initDetailViewModel$6

            /* compiled from: HotelPresenter.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.expedia.hotels.searchresults.HotelPresenter$initDetailViewModel$6$1", m123675f = "HotelPresenter.kt", m123676l = {819}, m123677m = "invokeSuspend")
            /* renamed from: com.expedia.hotels.searchresults.HotelPresenter$initDetailViewModel$6$1 */
            public static final class C155991 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
                final /* synthetic */ CheckoutIdentifiers $identifier;
                int label;
                final /* synthetic */ HotelPresenter this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C155991(HotelPresenter hotelPresenter, CheckoutIdentifiers checkoutIdentifiers, Continuation<? super C155991> continuation) {
                    super(2, continuation);
                    this.this$0 = hotelPresenter;
                    this.$identifier = checkoutIdentifiers;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C155991(this.this$0, this.$identifier, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.label;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        C55361h publishInteractionUseCase = this.this$0.getPublishInteractionUseCase();
                        String sessionId = this.$identifier.getSessionId();
                        if (sessionId == null) {
                            sessionId = "";
                        }
                        PublishInteractionAttributes publishInteractionAttributes = new PublishInteractionAttributes(sessionId, InteractionEventName.CHECKOUT_PAGE_LOAD, AnalyticsDataKt.VALUE_X_PAGE_ID_CHECKOUT, null, this.$identifier.getCheckoutErrorToken(), this.$identifier.getTripId(), 8, null);
                        this.label = 1;
                        if (publishInteractionUseCase.m172449b(publishInteractionAttributes, this) == objM68194g) {
                            return objM68194g;
                        }
                    } else {
                        if (i14 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m122984b(obj);
                    }
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((C155991) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            @Override // zs3.InterfaceC88517g
            public final void accept(CheckoutIdentifiers checkoutIdentifiers) {
                AbstractC4128r abstractC4128rM18797a;
                Object context = this.this$0.getContext();
                InterfaceC4149x interfaceC4149x = context instanceof InterfaceC4149x ? (InterfaceC4149x) context : null;
                if (interfaceC4149x == null || (abstractC4128rM18797a = C4151y.m18797a(interfaceC4149x)) == null) {
                    return;
                }
                C84086k.m264625d(abstractC4128rM18797a, null, null, new C155991(this.this$0, checkoutIdentifiers, null), 3, null);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe12, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe12, this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe13 = getDetailPresenter().getHotelDetailView().getViewmodel().getTripsViewDataObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.HotelPresenter$initDetailViewModel$7
            @Override // zs3.InterfaceC88517g
            public final void accept(TripsViewData tripsViewData) {
                this.this$0.getResultsPresenter().getTripsViewDataObservable().onNext(tripsViewData);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe13, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe13, this.compositeDisposable);
        this.compositeDisposable.m264281d(interfaceC83962cSubscribe2, interfaceC83962cSubscribe3, interfaceC83962cSubscribe4, interfaceC83962cSubscribe5, interfaceC83962cSubscribe6, interfaceC83962cSubscribe7, interfaceC83962cSubscribe9);
    }

    public final boolean isMapVisible() {
        return getResultsPresenter().isMapVisible();
    }

    public final SnackbarViewModel makeSaveTripSnackBar() {
        String hotelId;
        SuggestionV4 suggestion;
        Hotel hotel = this.currentSelectedHotel;
        if (hotel == null || (hotelId = hotel.getHotelId()) == null) {
            HotelSearchParams hotelSearchParams = this.hotelSearchParams;
            hotelId = (hotelSearchParams == null || (suggestion = hotelSearchParams.getSuggestion()) == null) ? null : suggestion.hotelId;
        }
        if (hotelId != null) {
            return getDetailPresenter().makeSaveTripSnackBar(hotelId);
        }
        return null;
    }

    public final void onDestroy() {
        getErrorPresenter().onDestroy();
        if (this.resultsPresenterDelegate.isInitialized()) {
            getResultsPresenter().onDestroy();
        }
        if (this.detailPresenterDelegate.isInitialized()) {
            getDetailPresenter().onDestroy();
        }
        if (this.deepLinkHandlerDelegate.isInitialized()) {
            getDeepLinkHandler().onDestroy();
        }
        if (this.webCheckoutViewDelegate.isInitialized()) {
            getWebCheckoutView().onDestroy();
        }
        if (getScreenshotSharingProviderConfirmation().isEnableScreenshotSharing()) {
            getScreenshotSharingProviderConfirmation().clearObservers();
        }
        getHotelWebCheckoutViewViewModel().clearResources();
        this.compositeDisposable.dispose();
        C84107p0.m264717d(getCoroutineScope(), null, 1, null);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        addTransition(this.resultsToDetail);
        addTransition(this.resultsToError);
        addTransition(this.detailsToError);
        addTransition(this.detailsToWebCheckoutView);
        addTransition(this.webCheckoutViewToError);
        addTransition(this.webCheckoutViewToResults);
    }

    public final void setAbTestEvaluator(@NotNull ABTestEvaluator aBTestEvaluator) {
        Intrinsics.checkNotNullParameter(aBTestEvaluator, "<set-?>");
        this.abTestEvaluator = aBTestEvaluator;
    }

    public final void setAffiliateTokenSource(@NotNull AffiliateTokenSource affiliateTokenSource) {
        Intrinsics.checkNotNullParameter(affiliateTokenSource, "<set-?>");
        this.affiliateTokenSource = affiliateTokenSource;
    }

    public final void setBaseHotelDetailViewModel(@NotNull BaseHotelDetailViewModel baseHotelDetailViewModel) {
        Intrinsics.checkNotNullParameter(baseHotelDetailViewModel, "<set-?>");
        this.baseHotelDetailViewModel = baseHotelDetailViewModel;
    }

    public final void setBrandNameSource(@NotNull BrandNameSource brandNameSource) {
        Intrinsics.checkNotNullParameter(brandNameSource, "<set-?>");
        this.brandNameSource = brandNameSource;
    }

    public final void setBuildConfigProvider(@NotNull BuildConfigProvider buildConfigProvider) {
        Intrinsics.checkNotNullParameter(buildConfigProvider, "<set-?>");
        this.buildConfigProvider = buildConfigProvider;
    }

    public final void setCheckoutNavigator(@NotNull C8905a c8905a) {
        Intrinsics.checkNotNullParameter(c8905a, "<set-?>");
        this.checkoutNavigator = c8905a;
    }

    public final void setContextInputProvider(@NotNull BexApiContextInputProvider bexApiContextInputProvider) {
        Intrinsics.checkNotNullParameter(bexApiContextInputProvider, "<set-?>");
        this.contextInputProvider = bexApiContextInputProvider;
    }

    public final void setCoroutineScope(@NotNull InterfaceC84103o0 interfaceC84103o0) {
        Intrinsics.checkNotNullParameter(interfaceC84103o0, "<set-?>");
        this.coroutineScope = interfaceC84103o0;
    }

    public final void setCurrentSelectedHotel$hotels_release(Hotel hotel) {
        this.currentSelectedHotel = hotel;
    }

    public final void setDeeplinkSourceInfo(DeeplinkSourceInfo deeplinkSourceInfo) {
        this.deeplinkSourceInfo = deeplinkSourceInfo;
    }

    public final void setDefaultTransition(@NotNull HotelActivity.Screen screen) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        int i14 = WhenMappings.$EnumSwitchMapping$0[screen.ordinal()];
        Presenter.DefaultTransition defaultTransition = i14 != 1 ? i14 != 2 ? i14 != 3 ? null : this.defaultCKOTransition : this.defaultResultsTransition : this.defaultDetailsTransition;
        if (defaultTransition == null || hasDefaultTransition()) {
            Log.m40568w("You can only set defaultTransition once. (default transition:" + getDefaultTransition() + ")");
        } else {
            addDefaultTransition(defaultTransition);
        }
        if (screen == HotelActivity.Screen.DETAILS || screen == HotelActivity.Screen.RESULTS || screen == HotelActivity.Screen.CKO) {
            return;
        }
        goBackToSearchForm();
    }

    public final void setEgMapMemoryLogger(@NotNull EGMapMemoryLogger eGMapMemoryLogger) {
        Intrinsics.checkNotNullParameter(eGMapMemoryLogger, "<set-?>");
        this.egMapMemoryLogger = eGMapMemoryLogger;
    }

    public final void setEgWebViewLauncher(@NotNull EGWebViewLauncher eGWebViewLauncher) {
        Intrinsics.checkNotNullParameter(eGWebViewLauncher, "<set-?>");
        this.egWebViewLauncher = eGWebViewLauncher;
    }

    public final void setFeatureSource(@NotNull FeatureSource featureSource) {
        Intrinsics.checkNotNullParameter(featureSource, "<set-?>");
        this.featureSource = featureSource;
    }

    public final void setHotelDetailPresenterViewModel(@NotNull HotelDetailPresenterViewModel hotelDetailPresenterViewModel) {
        Intrinsics.checkNotNullParameter(hotelDetailPresenterViewModel, "<set-?>");
        this.hotelDetailPresenterViewModel = hotelDetailPresenterViewModel;
    }

    public final void setHotelEventUtil(@NotNull HotelEventsUtil hotelEventsUtil) {
        Intrinsics.checkNotNullParameter(hotelEventsUtil, "<set-?>");
        this.hotelEventUtil = hotelEventsUtil;
    }

    public final void setHotelExposureInputs(@NotNull HotelExposureInputs hotelExposureInputs) {
        Intrinsics.checkNotNullParameter(hotelExposureInputs, "<set-?>");
        this.hotelExposureInputs = hotelExposureInputs;
    }

    public final void setHotelLauncher(@NotNull HotelLauncher hotelLauncher) {
        Intrinsics.checkNotNullParameter(hotelLauncher, "<set-?>");
        this.hotelLauncher = hotelLauncher;
    }

    public final void setHotelMapViewModel(@NotNull BaseHotelMapViewModel baseHotelMapViewModel) {
        Intrinsics.checkNotNullParameter(baseHotelMapViewModel, "<set-?>");
        this.hotelMapViewModel = baseHotelMapViewModel;
    }

    public final void setHotelPresenterViewModel(@NotNull HotelPresenterViewModel hotelPresenterViewModel) {
        Intrinsics.checkNotNullParameter(hotelPresenterViewModel, "<set-?>");
        this.hotelPresenterViewModel = hotelPresenterViewModel;
    }

    public final void setHotelResultsViewModel(@NotNull HotelResultsViewModel hotelResultsViewModel) {
        Intrinsics.checkNotNullParameter(hotelResultsViewModel, "<set-?>");
        this.hotelResultsViewModel = hotelResultsViewModel;
    }

    public final void setHotelSearchParams(HotelSearchParams hotelSearchParams) {
        this.hotelSearchParams = hotelSearchParams;
    }

    public final void setHotelTracking(@NotNull HotelTracking hotelTracking) {
        Intrinsics.checkNotNullParameter(hotelTracking, "<set-?>");
        this.hotelTracking = hotelTracking;
    }

    public final void setHotelWebCheckoutViewViewModel(@NotNull HotelWebCheckoutViewViewModel hotelWebCheckoutViewViewModel) {
        Intrinsics.checkNotNullParameter(hotelWebCheckoutViewViewModel, "<set-?>");
        this.hotelWebCheckoutViewViewModel = hotelWebCheckoutViewViewModel;
    }

    public final void setItinCheckoutUtil(@NotNull ItinCheckoutUtil itinCheckoutUtil) {
        Intrinsics.checkNotNullParameter(itinCheckoutUtil, "<set-?>");
        this.itinCheckoutUtil = itinCheckoutUtil;
    }

    public final void setLogger(@NotNull FirebaseCrashlyticsLogger firebaseCrashlyticsLogger) {
        Intrinsics.checkNotNullParameter(firebaseCrashlyticsLogger, "<set-?>");
        this.logger = firebaseCrashlyticsLogger;
    }

    public final void setNavigateToPreviousScreen(boolean z14) {
        this.navigateToPreviousScreen = z14;
    }

    public final void setNonFatalLogger(@NotNull NonFatalLogger nonFatalLogger) {
        Intrinsics.checkNotNullParameter(nonFatalLogger, "<set-?>");
        this.nonFatalLogger = nonFatalLogger;
    }

    public final void setOpenedFromDeeplink(boolean z14) {
        this.openedFromDeeplink = z14;
    }

    public final void setPosProvider(@NotNull IPOSInfoProvider iPOSInfoProvider) {
        Intrinsics.checkNotNullParameter(iPOSInfoProvider, "<set-?>");
        this.posProvider = iPOSInfoProvider;
    }

    public final void setProductFlavourFeatureConfig(@NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "<set-?>");
        this.productFlavourFeatureConfig = productFlavourFeatureConfig;
    }

    public final void setPublishInteractionUseCase(@NotNull C55361h c55361h) {
        Intrinsics.checkNotNullParameter(c55361h, "<set-?>");
        this.publishInteractionUseCase = c55361h;
    }

    public final void setQualtrics(@NotNull QualtricsSurvey qualtricsSurvey) {
        Intrinsics.checkNotNullParameter(qualtricsSurvey, "<set-?>");
        this.qualtrics = qualtricsSurvey;
    }

    public final void setRecentActivitiesAnalyticsHandler(@NotNull RecentActivitiesAnalyticsHandler recentActivitiesAnalyticsHandler) {
        Intrinsics.checkNotNullParameter(recentActivitiesAnalyticsHandler, "<set-?>");
        this.recentActivitiesAnalyticsHandler = recentActivitiesAnalyticsHandler;
    }

    public final void setRemoteLogger(@NotNull RemoteLogger remoteLogger) {
        Intrinsics.checkNotNullParameter(remoteLogger, "<set-?>");
        this.remoteLogger = remoteLogger;
    }

    public final void setRumTrackerProvider(@NotNull InterfaceC72640c0 interfaceC72640c0) {
        Intrinsics.checkNotNullParameter(interfaceC72640c0, "<set-?>");
        this.rumTrackerProvider = interfaceC72640c0;
    }

    public final void setScreenshotSharingProviderConfirmation(@NotNull ScreenshotSharingProviderConfirmation screenshotSharingProviderConfirmation) {
        Intrinsics.checkNotNullParameter(screenshotSharingProviderConfirmation, "<set-?>");
        this.screenshotSharingProviderConfirmation = screenshotSharingProviderConfirmation;
    }

    public final void setSearchFormHelper(@NotNull SearchFormHelper searchFormHelper) {
        Intrinsics.checkNotNullParameter(searchFormHelper, "<set-?>");
        this.searchFormHelper = searchFormHelper;
    }

    public final void setSearchFormLogHelper(@NotNull SearchFormLogHelper searchFormLogHelper) {
        Intrinsics.checkNotNullParameter(searchFormLogHelper, "<set-?>");
        this.searchFormLogHelper = searchFormLogHelper;
    }

    public final void setShareBannerProvider(@NotNull ShareBannerProvider shareBannerProvider) {
        Intrinsics.checkNotNullParameter(shareBannerProvider, "<set-?>");
        this.shareBannerProvider = shareBannerProvider;
    }

    public final void setTnLEvaluator(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "<set-?>");
        this.tnLEvaluator = tnLEvaluator;
    }

    public final void setToolbarDuetSurveyImpl(@NotNull ToolbarDuetSurveyImpl toolbarDuetSurveyImpl) {
        Intrinsics.checkNotNullParameter(toolbarDuetSurveyImpl, "<set-?>");
        this.toolbarDuetSurveyImpl = toolbarDuetSurveyImpl;
    }

    public final void setTripsViewDataHandler(@NotNull TripsViewDataHandler tripsViewDataHandler) {
        Intrinsics.checkNotNullParameter(tripsViewDataHandler, "<set-?>");
        this.tripsViewDataHandler = tripsViewDataHandler;
    }

    public final void setUp(@NotNull HotelViewInjector hotelViewInjector) {
        Intrinsics.checkNotNullParameter(hotelViewInjector, "hotelViewInjector");
        this.hotelViewInjector = hotelViewInjector;
        hotelViewInjector.injectView(this);
        initDetailViewModel$hotels_release();
        setUpErrorPresenter();
        if (getHotelPresenterViewModel().getIsSRPToPDPExperienceVariant()) {
            this.resultsToDetail.setAnimationDuration(TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
        }
    }

    public final void setUserLoginStateChangeListener(@NotNull UserLoginStateChangeListener userLoginStateChangeListener) {
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "<set-?>");
        this.userLoginStateChangeListener = userLoginStateChangeListener;
    }

    public final void setUserState(@NotNull UserState userState) {
        Intrinsics.checkNotNullParameter(userState, "<set-?>");
        this.userState = userState;
    }

    public final void setUserStateManager(@NotNull IUserStateManager iUserStateManager) {
        Intrinsics.checkNotNullParameter(iUserStateManager, "<set-?>");
        this.userStateManager = iUserStateManager;
    }

    public final void setWebCheckoutCookieManager(@NotNull WebCheckoutCookieManager webCheckoutCookieManager) {
        Intrinsics.checkNotNullParameter(webCheckoutCookieManager, "<set-?>");
        this.webCheckoutCookieManager = webCheckoutCookieManager;
    }

    public final void setWebViewHeaderProvider(@NotNull WebViewHeaderProvider webViewHeaderProvider) {
        Intrinsics.checkNotNullParameter(webViewHeaderProvider, "<set-?>");
        this.webViewHeaderProvider = webViewHeaderProvider;
    }

    public final void showDetails(@NotNull Hotel hotel) {
        Intrinsics.checkNotNullParameter(hotel, "hotel");
        HotelSearchParams hotelSearchParams = this.hotelSearchParams;
        if (hotelSearchParams == null) {
            getLogger().logMessage("HotelPresenter.showDetails hotelSearchParams is null");
            return;
        }
        HotelSearchParams hotelSearchParamsCopy$default = HotelSearchParams.copy$default(hotelSearchParams, null, null, null, null, 0, null, false, null, null, null, false, false, null, false, false, null, null, null, 0, null, 1048575, null);
        ReservationDates reservationDates = hotel.getReservationDates();
        RoomParamsData roomParamsData = hotel.getRoomParamsData();
        if (roomParamsData != null) {
            hotelSearchParamsCopy$default.setAdults(roomParamsData.getAdults());
            hotelSearchParamsCopy$default.setChildren(roomParamsData.getChildren());
            hotelSearchParamsCopy$default.setMultiRoomChildren(roomParamsData.getMultiRoomChildren());
            hotelSearchParamsCopy$default.setMultiRoomAdults(roomParamsData.getMultiRoomAdults());
        }
        if (reservationDates != null) {
            hotelSearchParamsCopy$default.setCheckIn(reservationDates.getCheckIn());
            hotelSearchParamsCopy$default.setCheckOut(reservationDates.getCheckOut());
        }
        boolean zIsDatelessSearch = hotelSearchParams.isDatelessSearch();
        BaseHotelDetailViewModel viewmodel = getDetailPresenter().getHotelDetailView().getViewmodel();
        Intrinsics.m123813h(viewmodel, "null cannot be cast to non-null type com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel");
        HotelDetailViewModel hotelDetailViewModel = (HotelDetailViewModel) viewmodel;
        HotelTrackingInfo trackingInfo = hotel.getTrackingInfo();
        hotelSearchParams.setAdTrackingInfo(trackingInfo != null ? HotelKt.toPropertyTrackingInfo(trackingInfo) : null);
        hotelDetailViewModel.isDatelessObservable().onNext(Boolean.valueOf(zIsDatelessSearch));
        hotelDetailViewModel.getHotelSelectedObservable().onNext(hotel);
        startPriceAlertsProcess(hotelDetailViewModel, hotelSearchParamsCopy$default.getTurnPriceAlerts() != null, hotel.getHotelId());
        HotelSearchParams hotelSearchParams2 = this.hotelSearchParams;
        if (hotelSearchParams2 != null) {
            boolean showCloseIconOnToolbar = hotelSearchParams2.getShowCloseIconOnToolbar();
            HotelDetailsLodgingToolbar hotelDetailsLodgingToolbar = getDetailPresenter().getHotelDetailView().getHotelDetailsLodgingToolbar();
            if (hotelDetailsLodgingToolbar != null) {
                hotelDetailsLodgingToolbar.showCloseIconToolbarBtn(showCloseIconOnToolbar);
            }
        }
        if (LodgingContainerTNLKt.shouldLaunchPDPContainer(getTnLEvaluator(), getAffiliateTokenSource().isAnAffiliate())) {
            HotelLauncher hotelLauncher = getHotelLauncher();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            hotelLauncher.startPDPContainer(context, hotelSearchParamsCopy$default, null, hotel);
            return;
        }
        if (getHotelPresenterViewModel().getIsSRPToPDPExperienceVariant()) {
            show(getDetailPresenter());
            getDetailPresenter().showDefault();
            getResultsPresenter().getComparableDetailSubject().onNext(Boolean.TRUE);
        }
        if (zIsDatelessSearch) {
            hotelDetailViewModel.fetchDatelessInfo(hotelSearchParamsCopy$default, hotel.getHotelId(), hotel.getFeeType());
        } else {
            hotelDetailViewModel.fetchOffers(hotelSearchParamsCopy$default, hotel.getHotelId(), null, hotel.getFeeType(), hotel.getSearchOfferData());
        }
    }

    public final void switchViews(boolean showMapView) {
        getResultsPresenter().switchViews(showMapView);
    }

    public static /* synthetic */ void getDefaultDetailsTransition$annotations() {
    }

    public static /* synthetic */ void getDefaultResultsTransition$annotations() {
    }

    public static /* synthetic */ void getDetailsToError$annotations() {
    }

    public static /* synthetic */ void getDetailsToWebCheckoutView$annotations() {
    }

    public static /* synthetic */ void getLoadingOverlay$annotations() {
    }

    public static /* synthetic */ void getNavigateToPreviousScreen$annotations() {
    }

    public static /* synthetic */ void getResultsToDetail$annotations() {
    }

    public static /* synthetic */ void getWebCheckoutViewToError$annotations() {
    }

    public static /* synthetic */ void getWebCheckoutViewToResults$annotations() {
    }
}
