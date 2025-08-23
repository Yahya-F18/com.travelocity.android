package com.expedia.hotels.checkout;

import android.net.Uri;
import com.expedia.account.user.IUserStateManager;
import com.expedia.analytics.legacy.carnival.CarnivalTracking;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.android.foundation.remotelogger.model.Log;
import com.expedia.bookings.androidcommon.checkout.CheckoutIdentifiers;
import com.expedia.bookings.androidcommon.checkout.CheckoutLoggingEvent;
import com.expedia.bookings.androidcommon.checkout.WebCheckoutCookieManager;
import com.expedia.bookings.androidcommon.checkout.WebCheckoutViewViewModel;
import com.expedia.bookings.androidcommon.checkout.WebViewHeaderProvider;
import com.expedia.bookings.androidcommon.cookiemanagement.EGCookieHandler;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource;
import com.expedia.bookings.androidcommon.utils.WebViewCookieHandler;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.ApiError;
import com.expedia.bookings.data.hotels.GraphQLHotelCreateTripParams;
import com.expedia.bookings.data.hotels.HotelOffersResponse;
import com.expedia.bookings.data.hotels.HotelRate;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.data.hotels.IHotelCreateTripParams;
import com.expedia.bookings.data.hotels.IHotelCreateTripResponse;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.deeplink.MarketingDeepLinkData;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.INoOpAccountRefresher;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.tnl.EvaluationDataExtensionsKt;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.packages.data.PackagesConstants;
import com.expedia.util.NotNullObservableProperty;
import com.p063eg.shareduicomponents.common.preparecheckout.LodgingNavigateToCheckoutData;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import md0.xx1;
import okhttp3.Cookie;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import sy.LodgingPrepareCheckoutAction;
import sy.Offer;
import vt3.C78331a;
import vt3.C78332b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;

/* compiled from: HotelWebCheckoutViewViewModel.kt */
@Metadata(m122959d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 }2\u00020\u0001:\u0001}B\u0089\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b(\u0010)JS\u00102\u001a\u0002012\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010+\u001a\u00020*2\b\u0010,\u001a\u0004\u0018\u00010*2\b\u0010-\u001a\u0004\u0018\u00010*2\b\u0010.\u001a\u0004\u0018\u00010*2\b\u0010/\u001a\u0004\u0018\u00010*2\n\b\u0002\u00100\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b2\u00103J[\u0010=\u001a\u0002012\b\u00104\u001a\u0004\u0018\u00010*2\u0006\u0010+\u001a\u00020*2\b\u0010/\u001a\u0004\u0018\u00010*2\u0006\u00105\u001a\u00020*2\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u0002082\u0006\u0010;\u001a\u0002082\u0006\u0010<\u001a\u000208H\u0002¢\u0006\u0004\b=\u0010>Jc\u0010@\u001a\u0002012\u0006\u00104\u001a\u00020*2\u0006\u00105\u001a\u00020*2\b\u0010/\u001a\u0004\u0018\u00010*2\u0006\u0010+\u001a\u00020*2\b\u0010,\u001a\u0004\u0018\u00010*2\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u0002082\u0006\u0010;\u001a\u0002082\u0006\u0010<\u001a\u0002082\u0006\u0010?\u001a\u000206H\u0002¢\u0006\u0004\b@\u0010AJ7\u0010C\u001a\u0002012\b\u0010.\u001a\u0004\u0018\u00010*2\b\u0010-\u001a\u0004\u0018\u00010*2\b\u0010B\u001a\u0004\u0018\u00010*2\b\u0010/\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u000201H\u0016¢\u0006\u0004\bE\u0010FR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010G\u001a\u0004\bH\u0010IR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010JR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010KR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010LR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010MR\u0017\u0010!\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b!\u0010N\u001a\u0004\bO\u0010PR(\u0010S\u001a\b\u0012\u0004\u0012\u00020R0Q8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR(\u0010Z\u001a\b\u0012\u0004\u0012\u00020Y0Q8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010T\u001a\u0004\b[\u0010V\"\u0004\b\\\u0010XR.\u0010]\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0&0Q8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010T\u001a\u0004\b^\u0010V\"\u0004\b_\u0010XR\u001d\u0010`\u001a\b\u0012\u0004\u0012\u00020*0Q8\u0006¢\u0006\f\n\u0004\b`\u0010T\u001a\u0004\ba\u0010VR\u001d\u0010c\u001a\b\u0012\u0004\u0012\u00020b0Q8\u0006¢\u0006\f\n\u0004\bc\u0010T\u001a\u0004\bd\u0010VR\u001d\u0010f\u001a\b\u0012\u0004\u0012\u00020b0e8\u0006¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bh\u0010iR\u001d\u0010j\u001a\b\u0012\u0004\u0012\u0002010e8\u0006¢\u0006\f\n\u0004\bj\u0010g\u001a\u0004\bk\u0010iR\u001d\u0010l\u001a\b\u0012\u0004\u0012\u0002010e8\u0006¢\u0006\f\n\u0004\bl\u0010g\u001a\u0004\bm\u0010iR*\u0010n\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR+\u0010|\u001a\u00020t2\u0006\u0010u\u001a\u00020t8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{¨\u0006~"}, m122960d2 = {"Lcom/expedia/hotels/checkout/HotelWebCheckoutViewViewModel;", "Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutViewViewModel;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProvider", "Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "appTestingStateSource", "Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;", "webViewHeaderProvider", "Lcom/expedia/analytics/legacy/carnival/CarnivalTracking;", "carnivalTracking", "Lcom/expedia/bookings/platformfeatures/user/INoOpAccountRefresher;", "noOpAccountRefresher", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lcom/expedia/bookings/androidcommon/utils/WebViewConfirmationUtilsSource;", "webViewConfirmationUtils", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/androidcommon/utils/WebViewCookieHandler;", "webViewCookieHandler", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "remoteLogger", "Lcom/expedia/bookings/deeplink/MarketingDeepLinkData;", "couponDeepLinkData", "Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieHandler;", "egCookieHandler", "Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutCookieManager;", "webCheckoutCookieManager", "<init>", "(Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;Lcom/expedia/analytics/legacy/carnival/CarnivalTracking;Lcom/expedia/bookings/platformfeatures/user/INoOpAccountRefresher;Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/androidcommon/utils/WebViewConfirmationUtilsSource;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/androidcommon/utils/WebViewCookieHandler;Lcom/expedia/android/foundation/remotelogger/RemoteLogger;Lcom/expedia/bookings/deeplink/MarketingDeepLinkData;Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieHandler;Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutCookieManager;)V", "Lcom/eg/shareduicomponents/common/preparecheckout/LodgingNavigateToCheckoutData;", "data", "", "Lsy/b8$d;", "buildUpsellOptionList", "(Lcom/eg/shareduicomponents/common/preparecheckout/LodgingNavigateToCheckoutData;)Ljava/util/List;", "", PackagesConstants.PACKAGES_CHECKOUT_URL, "checkoutToken", "sessionId", "errorToken", "tripId", Constants.HOTEL_FILTER_HOTEL_NAME, "", "openCheckout", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "checkoutSessionId", "ckoEndPointUrl", "", "appendReferrerQueryParams", "", "nativeCheckoutControllerBucket", "serverSideAATest", "serverSideABTest", "nativeCheckoutClientSideAbTest", "openWebviewCheckout", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZIIII)V", "isBigBatchEnabled", "openNativeHybridCheckout", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIZ)V", "sessionToken", "triggerCheckoutErrorToken", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "doCreateTrip", "()V", "Lcom/expedia/analytics/legacy/carnival/CarnivalTracking;", "getCarnivalTracking", "()Lcom/expedia/analytics/legacy/carnival/CarnivalTracking;", "Lcom/expedia/account/user/IUserStateManager;", "Lcom/expedia/bookings/androidcommon/utils/WebViewCookieHandler;", "Lcom/expedia/bookings/deeplink/MarketingDeepLinkData;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieHandler;", "Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutCookieManager;", "getWebCheckoutCookieManager", "()Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutCookieManager;", "Lvt3/a;", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "hotelSearchParamsObservable", "Lvt3/a;", "getHotelSearchParamsObservable", "()Lvt3/a;", "setHotelSearchParamsObservable", "(Lvt3/a;)V", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;", "roomOfferObservable", "getRoomOfferObservable", "setRoomOfferObservable", "groundTransfersOfferObservable", "getGroundTransfersOfferObservable", "setGroundTransfersOfferObservable", "hotelNameObservable", "getHotelNameObservable", "Lcom/expedia/bookings/androidcommon/checkout/CheckoutIdentifiers;", "nativeCheckoutTrigger", "getNativeCheckoutTrigger", "Lvt3/b;", "checkoutErrorTokenTrigger", "Lvt3/b;", "getCheckoutErrorTokenTrigger", "()Lvt3/b;", "showWebViewTrigger", "getShowWebViewTrigger", "fireCreateTripObservable", "getFireCreateTripObservable", "checkoutOptions", "Ljava/util/List;", "getCheckoutOptions", "()Ljava/util/List;", "setCheckoutOptions", "(Ljava/util/List;)V", "Lcom/expedia/hotels/checkout/HotelCreateTripViewModel;", "<set-?>", "createTripViewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getCreateTripViewModel", "()Lcom/expedia/hotels/checkout/HotelCreateTripViewModel;", "setCreateTripViewModel", "(Lcom/expedia/hotels/checkout/HotelCreateTripViewModel;)V", "createTripViewModel", "Companion", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelWebCheckoutViewViewModel extends WebCheckoutViewViewModel {

    @NotNull
    private static final String DEFAULT_HOTEL_NAME = "Unknown";

    @NotNull
    private final CarnivalTracking carnivalTracking;

    @NotNull
    private final C78332b<CheckoutIdentifiers> checkoutErrorTokenTrigger;
    private List<LodgingPrepareCheckoutAction.CheckoutOption> checkoutOptions;

    @NotNull
    private final MarketingDeepLinkData couponDeepLinkData;

    /* renamed from: createTripViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty createTripViewModel;

    @NotNull
    private final EGCookieHandler egCookieHandler;

    @NotNull
    private final C78332b<Unit> fireCreateTripObservable;

    @NotNull
    private C78331a<List<String>> groundTransfersOfferObservable;

    @NotNull
    private final C78331a<String> hotelNameObservable;

    @NotNull
    private C78331a<HotelSearchParams> hotelSearchParamsObservable;

    @NotNull
    private final C78331a<CheckoutIdentifiers> nativeCheckoutTrigger;

    @NotNull
    private C78331a<HotelOffersResponse.HotelRoomResponse> roomOfferObservable;

    @NotNull
    private final C78332b<Unit> showWebViewTrigger;

    @NotNull
    private final IUserStateManager userStateManager;

    @NotNull
    private final WebCheckoutCookieManager webCheckoutCookieManager;

    @NotNull
    private final WebViewCookieHandler webViewCookieHandler;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(HotelWebCheckoutViewViewModel.class, "createTripViewModel", "getCreateTripViewModel()Lcom/expedia/hotels/checkout/HotelCreateTripViewModel;", 0))};
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelWebCheckoutViewViewModel(@NotNull EndpointProviderInterface endpointProvider, @NotNull AppTestingStateSource appTestingStateSource, @NotNull WebViewHeaderProvider webViewHeaderProvider, @NotNull CarnivalTracking carnivalTracking, @NotNull INoOpAccountRefresher noOpAccountRefresher, @NotNull IUserStateManager userStateManager, @NotNull StringSource stringSource, @NotNull SystemEventLogger systemEventLogger, @NotNull final WebViewConfirmationUtilsSource webViewConfirmationUtils, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull final TnLEvaluator tnLEvaluator, @NotNull WebViewCookieHandler webViewCookieHandler, @NotNull RemoteLogger remoteLogger, @NotNull MarketingDeepLinkData couponDeepLinkData, @NotNull EGCookieHandler egCookieHandler, @NotNull WebCheckoutCookieManager webCheckoutCookieManager) {
        super(noOpAccountRefresher, userStateManager, stringSource, endpointProvider, appTestingStateSource, webViewHeaderProvider, systemEventLogger, webViewConfirmationUtils, userLoginStateChangeListener, remoteLogger, LineOfBusiness.HOTELS, webCheckoutCookieManager, EvaluationDataExtensionsKt.isVariant(tnLEvaluator.evaluateAndLog(TnLMVTValue.CHECKOUT_WEBVIEW_TO_NATIVE_COOKIE_SYNC.getExperimentId())));
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(appTestingStateSource, "appTestingStateSource");
        Intrinsics.checkNotNullParameter(webViewHeaderProvider, "webViewHeaderProvider");
        Intrinsics.checkNotNullParameter(carnivalTracking, "carnivalTracking");
        Intrinsics.checkNotNullParameter(noOpAccountRefresher, "noOpAccountRefresher");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(webViewConfirmationUtils, "webViewConfirmationUtils");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(webViewCookieHandler, "webViewCookieHandler");
        Intrinsics.checkNotNullParameter(remoteLogger, "remoteLogger");
        Intrinsics.checkNotNullParameter(couponDeepLinkData, "couponDeepLinkData");
        Intrinsics.checkNotNullParameter(egCookieHandler, "egCookieHandler");
        Intrinsics.checkNotNullParameter(webCheckoutCookieManager, "webCheckoutCookieManager");
        this.carnivalTracking = carnivalTracking;
        this.userStateManager = userStateManager;
        this.webViewCookieHandler = webViewCookieHandler;
        this.couponDeepLinkData = couponDeepLinkData;
        this.egCookieHandler = egCookieHandler;
        this.webCheckoutCookieManager = webCheckoutCookieManager;
        C78331a<HotelSearchParams> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.hotelSearchParamsObservable = c78331aM246046c;
        C78331a<HotelOffersResponse.HotelRoomResponse> c78331aM246046c2 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c2, "create(...)");
        this.roomOfferObservable = c78331aM246046c2;
        C78331a<List<String>> c78331aM246046c3 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c3, "create(...)");
        this.groundTransfersOfferObservable = c78331aM246046c3;
        C78331a<String> c78331aM246046c4 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c4, "create(...)");
        this.hotelNameObservable = c78331aM246046c4;
        C78331a<CheckoutIdentifiers> c78331aM246046c5 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c5, "create(...)");
        this.nativeCheckoutTrigger = c78331aM246046c5;
        C78332b<CheckoutIdentifiers> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.checkoutErrorTokenTrigger = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.showWebViewTrigger = c78332bM246056c2;
        C78332b<Unit> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.fireCreateTripObservable = c78332bM246056c3;
        this.createTripViewModel = new NotNullObservableProperty<HotelCreateTripViewModel>() { // from class: com.expedia.hotels.checkout.HotelWebCheckoutViewViewModel$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(HotelCreateTripViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                HotelCreateTripViewModel hotelCreateTripViewModel = newValue;
                C78331a<String> ckoDeeplinkObservable = hotelCreateTripViewModel.getCkoDeeplinkObservable();
                final HotelWebCheckoutViewViewModel hotelWebCheckoutViewViewModel = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe = ckoDeeplinkObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.checkout.HotelWebCheckoutViewViewModel$createTripViewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        WebViewCookieHandler.DefaultImpls.loadNativeAppCookieToCookieManagerIfEnabled$default(hotelWebCheckoutViewViewModel.webViewCookieHandler, false, 1, null);
                        HotelWebCheckoutViewViewModel hotelWebCheckoutViewViewModel2 = hotelWebCheckoutViewViewModel;
                        Intrinsics.m123812g(str);
                        hotelWebCheckoutViewViewModel2.postUrl(str);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.this$0.getCompositeDisposable());
                C78331a<IHotelCreateTripResponse> tripResponseObservable = hotelCreateTripViewModel.getTripResponseObservable();
                final HotelWebCheckoutViewViewModel hotelWebCheckoutViewViewModel2 = this.this$0;
                final TnLEvaluator tnLEvaluator2 = tnLEvaluator;
                InterfaceC83962c interfaceC83962cSubscribe2 = tripResponseObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.checkout.HotelWebCheckoutViewViewModel$createTripViewModel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(IHotelCreateTripResponse iHotelCreateTripResponse) throws JSONException {
                        String checkoutUrl = iHotelCreateTripResponse.getCheckoutUrl();
                        if (checkoutUrl != null) {
                            hotelWebCheckoutViewViewModel2.openCheckout(tnLEvaluator2, checkoutUrl, iHotelCreateTripResponse.getCheckoutToken(), iHotelCreateTripResponse.getCheckoutSessionId(), iHotelCreateTripResponse.getCheckoutErrorToken(), iHotelCreateTripResponse.getCheckoutTripId(), iHotelCreateTripResponse.getHotelName());
                        }
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.this$0.getCompositeDisposable());
                C78332b<LodgingNavigateToCheckoutData> checkoutContainerData = hotelCreateTripViewModel.getCheckoutContainerData();
                final HotelWebCheckoutViewViewModel hotelWebCheckoutViewViewModel3 = this.this$0;
                final TnLEvaluator tnLEvaluator3 = tnLEvaluator;
                InterfaceC83962c interfaceC83962cSubscribe3 = checkoutContainerData.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.checkout.HotelWebCheckoutViewViewModel$createTripViewModel$2$3
                    @Override // zs3.InterfaceC88517g
                    public final void accept(LodgingNavigateToCheckoutData lodgingNavigateToCheckoutData) throws JSONException {
                        HotelWebCheckoutViewViewModel hotelWebCheckoutViewViewModel4 = hotelWebCheckoutViewViewModel3;
                        Intrinsics.m123812g(lodgingNavigateToCheckoutData);
                        hotelWebCheckoutViewViewModel4.setCheckoutOptions(hotelWebCheckoutViewViewModel4.buildUpsellOptionList(lodgingNavigateToCheckoutData));
                        String checkoutUrl = lodgingNavigateToCheckoutData.getCheckoutUrl();
                        if (checkoutUrl == null) {
                            checkoutUrl = "";
                        }
                        String checkoutSessionId = lodgingNavigateToCheckoutData.getCheckoutSessionId();
                        String checkoutSessionToken = lodgingNavigateToCheckoutData.getCheckoutSessionToken();
                        String checkoutErrorToken = lodgingNavigateToCheckoutData.getCheckoutErrorToken();
                        String tripId = lodgingNavigateToCheckoutData.getTripId();
                        hotelWebCheckoutViewViewModel3.openCheckout(tnLEvaluator3, checkoutUrl, checkoutSessionToken, checkoutSessionId, checkoutErrorToken, tripId, (64 & 64) != 0 ? null : null);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, this.this$0.getCompositeDisposable());
            }
        };
        setup();
        InterfaceC83962c interfaceC83962cSubscribe = c78332bM246056c3.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.checkout.HotelWebCheckoutViewViewModel$fireCreateTripDisposable$1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                this.this$0.doCreateTrip();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        getCompositeDisposable().mo25118a(interfaceC83962cSubscribe);
        this.roomOfferObservable.map(new InterfaceC88525o() { // from class: com.expedia.hotels.checkout.HotelWebCheckoutViewViewModel.1
            public final void apply(HotelOffersResponse.HotelRoomResponse hotelRoomResponse) {
            }

            @Override // zs3.InterfaceC88525o
            public /* bridge */ /* synthetic */ Object apply(Object obj) {
                apply((HotelOffersResponse.HotelRoomResponse) obj);
                return Unit.f159932a;
            }
        }).subscribe(c78332bM246056c3);
        InterfaceC83962c interfaceC83962cSubscribe2 = getFetchItinObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.checkout.HotelWebCheckoutViewViewModel.2
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                if (webViewConfirmationUtils.getWebConfirmationShown()) {
                    return;
                }
                this.getItinCheckoutObservable().onNext(str);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, getCompositeDisposable());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<LodgingPrepareCheckoutAction.CheckoutOption> buildUpsellOptionList(LodgingNavigateToCheckoutData data) {
        List listM123516c = C41062e.m123516c();
        Boolean rateUpsell = data.getRateUpsell();
        if (rateUpsell != null) {
            listM123516c.add(new LodgingPrepareCheckoutAction.CheckoutOption("RATE_UPSELL", String.valueOf(rateUpsell.booleanValue())));
        }
        Boolean rateUpgradeEligible = data.getRateUpgradeEligible();
        if (rateUpgradeEligible != null) {
            listM123516c.add(new LodgingPrepareCheckoutAction.CheckoutOption("RATE_UPGRADE_ELIGIBLE", String.valueOf(rateUpgradeEligible.booleanValue())));
        }
        Boolean roomUpsell = data.getRoomUpsell();
        if (roomUpsell != null) {
            listM123516c.add(new LodgingPrepareCheckoutAction.CheckoutOption("ROOM_UPSELL", String.valueOf(roomUpsell.booleanValue())));
        }
        Boolean roomUpgradeEligible = data.getRoomUpgradeEligible();
        if (roomUpgradeEligible != null) {
            listM123516c.add(new LodgingPrepareCheckoutAction.CheckoutOption("ROOM_UPGRADE_ELIGIBLE", String.valueOf(roomUpgradeEligible.booleanValue())));
        }
        Long rateUpsellAmount = data.getRateUpsellAmount();
        if (rateUpsellAmount != null) {
            listM123516c.add(new LodgingPrepareCheckoutAction.CheckoutOption("RATE_UPSELL_AMOUNT", String.valueOf(rateUpsellAmount.longValue())));
        }
        Long propertyUpsellAmount = data.getPropertyUpsellAmount();
        if (propertyUpsellAmount != null) {
            listM123516c.add(new LodgingPrepareCheckoutAction.CheckoutOption("PROPERTY_UPSELL_AMOUNT", String.valueOf(propertyUpsellAmount.longValue())));
        }
        return C41062e.m123514a(listM123516c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openCheckout(TnLEvaluator tnLEvaluator, String checkoutUrl, String checkoutToken, String sessionId, String errorToken, String tripId, String hotelName) throws JSONException {
        HotelWebCheckoutViewViewModel hotelWebCheckoutViewViewModel;
        WebViewCookieHandler.DefaultImpls.loadNativeAppCookieToCookieManagerIfEnabled$default(this.webViewCookieHandler, false, 1, null);
        TnLMVTValue tnLMVTValue = TnLMVTValue.HYBRID_CHECKOUT_TRAFFIC_CONTROLLER;
        int bucketValue = TnLEvaluator.DefaultImpls.getEvaluationData$default(tnLEvaluator, tnLMVTValue, false, 2, null).getBucketValue();
        int bucketValue2 = TnLEvaluator.DefaultImpls.getEvaluationData$default(tnLEvaluator, TnLMVTValue.HYBRID_CHECKOUT_NATIVE_CHECKOUT_AA, false, 2, null).getBucketValue();
        int bucketValue3 = TnLEvaluator.DefaultImpls.getEvaluationData$default(tnLEvaluator, TnLMVTValue.HYBRID_CHECKOUT_NATIVE_CHECKOUT_AB, false, 2, null).getBucketValue();
        TnLMVTValue tnLMVTValue2 = TnLMVTValue.NATIVE_CHECKOUT_EXPERIENCE;
        int bucketValue4 = TnLEvaluator.DefaultImpls.getEvaluationData$default(tnLEvaluator, tnLMVTValue2, false, 2, null).getBucketValue();
        if (sessionId == null || sessionId.length() == 0) {
            hotelWebCheckoutViewViewModel = this;
            hotelWebCheckoutViewViewModel.openWebviewCheckout(sessionId, checkoutUrl, tripId, checkoutUrl, TnLEvaluator.DefaultImpls.isVariant$default(tnLEvaluator, TnLMVTValue.HCOM_COUPON_DEEPLINK, false, 2, null), bucketValue, bucketValue2, bucketValue3, bucketValue4);
        } else {
            triggerCheckoutErrorToken(errorToken, sessionId, checkoutToken, tripId);
            boolean zIsVariantTwo$default = TnLEvaluator.DefaultImpls.isVariantTwo$default(tnLEvaluator, TnLMVTValue.CHECKOUT_BIG_BATCH_TEST, false, 2, null);
            if (TnLEvaluator.DefaultImpls.isVariantOne$default(tnLEvaluator, tnLMVTValue, false, 2, null)) {
                openNativeHybridCheckout(sessionId, checkoutUrl, tripId, checkoutUrl, checkoutToken, bucketValue, bucketValue2, bucketValue3, bucketValue4, zIsVariantTwo$default);
                hotelWebCheckoutViewViewModel = this;
            } else if (tnLEvaluator.isVariantOne(tnLMVTValue2, true)) {
                hotelWebCheckoutViewViewModel = this;
                hotelWebCheckoutViewViewModel.openNativeHybridCheckout(sessionId, checkoutUrl, tripId, checkoutUrl, checkoutToken, bucketValue, bucketValue2, bucketValue3, bucketValue4, zIsVariantTwo$default);
            } else {
                hotelWebCheckoutViewViewModel = this;
                hotelWebCheckoutViewViewModel.openWebviewCheckout(sessionId, checkoutUrl, tripId, checkoutUrl, TnLEvaluator.DefaultImpls.isVariant$default(tnLEvaluator, TnLMVTValue.HCOM_COUPON_DEEPLINK, false, 2, null), bucketValue, bucketValue2, bucketValue3, bucketValue4);
            }
        }
        HotelSearchParams hotelSearchParamsM246049e = hotelWebCheckoutViewViewModel.hotelSearchParamsObservable.m246049e();
        if (hotelSearchParamsM246049e != null) {
            hotelWebCheckoutViewViewModel.carnivalTracking.trackHotelCheckoutStart(hotelName == null ? DEFAULT_HOTEL_NAME : hotelName, hotelSearchParamsM246049e);
        }
    }

    private final void openNativeHybridCheckout(String checkoutSessionId, String ckoEndPointUrl, String tripId, String checkoutUrl, String checkoutToken, int nativeCheckoutControllerBucket, int serverSideAATest, int serverSideABTest, int nativeCheckoutClientSideAbTest, boolean isBigBatchEnabled) throws JSONException {
        Log.Level level = Log.Level.INFO;
        log(level, new CheckoutLoggingEvent.CheckoutInitiated(true, false, checkoutSessionId, getLOBString(), tripId, ckoEndPointUrl, Boolean.valueOf(this.userStateManager.isUserAuthenticated()), nativeCheckoutControllerBucket, serverSideAATest, serverSideABTest, nativeCheckoutClientSideAbTest, isBigBatchEnabled));
        String lOBString = getLOBString();
        Cookie cookie = (Cookie) CollectionsKt.firstOrNull(this.egCookieHandler.getCookie("EG_SESSIONTOKEN"));
        log(level, new CheckoutLoggingEvent.SessionTokenLogEvent(true, false, checkoutSessionId, lOBString, String.valueOf(cookie != null ? cookie.value() : null), "Post_PrepareCheckout_Mutation"));
        String queryParameter = Uri.parse(checkoutUrl).getQueryParameter("legacyUrl");
        this.nativeCheckoutTrigger.onNext(new CheckoutIdentifiers(checkoutSessionId, checkoutToken == null ? "" : checkoutToken, tripId == null ? "" : tripId, queryParameter != null ? getEndpointProvider().getE3EndpointUrlWithPath(queryParameter) : null, null, checkoutUrl, xx1.f206408l, Constants.LODGING_LOB_SURVEY, null, 272, null));
    }

    private final void openWebviewCheckout(String checkoutSessionId, String checkoutUrl, String tripId, String ckoEndPointUrl, boolean appendReferrerQueryParams, int nativeCheckoutControllerBucket, int serverSideAATest, int serverSideABTest, int nativeCheckoutClientSideAbTest) throws JSONException {
        String str;
        log(Log.Level.INFO, new CheckoutLoggingEvent.CheckoutInitiated(!(checkoutSessionId == null || checkoutSessionId.length() == 0), true, checkoutSessionId == null ? "" : checkoutSessionId, getLOBString(), tripId, ckoEndPointUrl, Boolean.valueOf(this.userStateManager.isUserAuthenticated()), nativeCheckoutControllerBucket, serverSideAATest, serverSideABTest, nativeCheckoutClientSideAbTest, false, 2048, null));
        this.showWebViewTrigger.onNext(Unit.f159932a);
        if (appendReferrerQueryParams) {
            str = checkoutUrl + this.couponDeepLinkData.getReferrerQueryParams();
        } else {
            str = checkoutUrl;
        }
        postUrl(str);
    }

    private final void triggerCheckoutErrorToken(String errorToken, String sessionId, String sessionToken, String tripId) {
        if (errorToken != null) {
            C78332b<CheckoutIdentifiers> c78332b = this.checkoutErrorTokenTrigger;
            if (sessionId == null) {
                sessionId = "";
            }
            c78332b.onNext(new CheckoutIdentifiers(sessionId, sessionToken == null ? "" : sessionToken, tripId == null ? "" : tripId, null, errorToken, null, xx1.f206408l, null, null, 416, null));
        }
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebCheckoutViewViewModel
    public void doCreateTrip() {
        HotelOffersResponse.RateInfo rateInfo;
        getShowLoadingObservable().onNext(Unit.f159932a);
        HotelOffersResponse.HotelRoomResponse hotelRoomResponseM246049e = this.roomOfferObservable.m246049e();
        List<Offer.PropertyNaturalKey> list = hotelRoomResponseM246049e != null ? hotelRoomResponseM246049e.propertyNaturalKeys : null;
        if (list == null || list.isEmpty()) {
            getCreateTripViewModel().getErrorObservable().onNext(ApiError.Code.GRAPHQL_CREATE_TRIP_ERROR);
            return;
        }
        HotelOffersResponse.HotelRoomResponse hotelRoomResponseM246049e2 = this.roomOfferObservable.m246049e();
        HotelRate hotelRate = (hotelRoomResponseM246049e2 == null || (rateInfo = hotelRoomResponseM246049e2.rateInfo) == null) ? null : rateInfo.chargeableRateInfo;
        C78332b<IHotelCreateTripParams> tripParams = getCreateTripViewModel().getTripParams();
        HotelOffersResponse.HotelRoomResponse hotelRoomResponseM246049e3 = this.roomOfferObservable.m246049e();
        List<Offer.PropertyNaturalKey> list2 = hotelRoomResponseM246049e3 != null ? hotelRoomResponseM246049e3.propertyNaturalKeys : null;
        Intrinsics.m123812g(list2);
        String strM246049e = this.hotelNameObservable.m246049e();
        if (strM246049e == null) {
            strM246049e = "";
        }
        HotelOffersResponse.HotelRoomResponse hotelRoomResponseM246049e4 = this.roomOfferObservable.m246049e();
        List<LodgingPrepareCheckoutAction.OfferToken> list3 = hotelRoomResponseM246049e4 != null ? hotelRoomResponseM246049e4.offerTokens : null;
        Intrinsics.m123813h(list3, "null cannot be cast to non-null type kotlin.collections.List<com.bex.graphqlmodels.spinner.property.info.fragment.LodgingPrepareCheckoutAction.OfferToken>");
        HotelOffersResponse.HotelRoomResponse hotelRoomResponseM246049e5 = this.roomOfferObservable.m246049e();
        List<LodgingPrepareCheckoutAction.CheckoutOption> list4 = hotelRoomResponseM246049e5 != null ? hotelRoomResponseM246049e5.checkoutOptions : null;
        HotelOffersResponse.HotelRoomResponse hotelRoomResponseM246049e6 = this.roomOfferObservable.m246049e();
        LodgingPrepareCheckoutAction.TotalPrice totalPrice = hotelRoomResponseM246049e6 != null ? hotelRoomResponseM246049e6.totalPrice : null;
        Double d14 = hotelRate != null ? hotelRate.totalForWebCheckoutPriceChange : null;
        String str = hotelRate != null ? hotelRate.currencyCode : null;
        String str2 = hotelRate != null ? hotelRate.fencingAttributes : null;
        HotelSearchParams hotelSearchParamsM246049e = this.hotelSearchParamsObservable.m246049e();
        tripParams.onNext(new GraphQLHotelCreateTripParams(list2, strM246049e, list3, list4, totalPrice, d14, str, str2, hotelSearchParamsM246049e != null ? hotelSearchParamsM246049e.getShopWithPoints() : false, this.groundTransfersOfferObservable.m246049e()));
    }

    @NotNull
    public final CarnivalTracking getCarnivalTracking() {
        return this.carnivalTracking;
    }

    @NotNull
    public final C78332b<CheckoutIdentifiers> getCheckoutErrorTokenTrigger() {
        return this.checkoutErrorTokenTrigger;
    }

    public final List<LodgingPrepareCheckoutAction.CheckoutOption> getCheckoutOptions() {
        return this.checkoutOptions;
    }

    @NotNull
    public final HotelCreateTripViewModel getCreateTripViewModel() {
        return (HotelCreateTripViewModel) this.createTripViewModel.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final C78332b<Unit> getFireCreateTripObservable() {
        return this.fireCreateTripObservable;
    }

    @NotNull
    public final C78331a<List<String>> getGroundTransfersOfferObservable() {
        return this.groundTransfersOfferObservable;
    }

    @NotNull
    public final C78331a<String> getHotelNameObservable() {
        return this.hotelNameObservable;
    }

    @NotNull
    public final C78331a<HotelSearchParams> getHotelSearchParamsObservable() {
        return this.hotelSearchParamsObservable;
    }

    @NotNull
    public final C78331a<CheckoutIdentifiers> getNativeCheckoutTrigger() {
        return this.nativeCheckoutTrigger;
    }

    @NotNull
    public final C78331a<HotelOffersResponse.HotelRoomResponse> getRoomOfferObservable() {
        return this.roomOfferObservable;
    }

    @NotNull
    public final C78332b<Unit> getShowWebViewTrigger() {
        return this.showWebViewTrigger;
    }

    @NotNull
    public final WebCheckoutCookieManager getWebCheckoutCookieManager() {
        return this.webCheckoutCookieManager;
    }

    public final void setCheckoutOptions(List<LodgingPrepareCheckoutAction.CheckoutOption> list) {
        this.checkoutOptions = list;
    }

    public final void setCreateTripViewModel(@NotNull HotelCreateTripViewModel hotelCreateTripViewModel) {
        Intrinsics.checkNotNullParameter(hotelCreateTripViewModel, "<set-?>");
        this.createTripViewModel.setValue(this, $$delegatedProperties[0], hotelCreateTripViewModel);
    }

    public final void setGroundTransfersOfferObservable(@NotNull C78331a<List<String>> c78331a) {
        Intrinsics.checkNotNullParameter(c78331a, "<set-?>");
        this.groundTransfersOfferObservable = c78331a;
    }

    public final void setHotelSearchParamsObservable(@NotNull C78331a<HotelSearchParams> c78331a) {
        Intrinsics.checkNotNullParameter(c78331a, "<set-?>");
        this.hotelSearchParamsObservable = c78331a;
    }

    public final void setRoomOfferObservable(@NotNull C78331a<HotelOffersResponse.HotelRoomResponse> c78331a) {
        Intrinsics.checkNotNullParameter(c78331a, "<set-?>");
        this.roomOfferObservable = c78331a;
    }
}
