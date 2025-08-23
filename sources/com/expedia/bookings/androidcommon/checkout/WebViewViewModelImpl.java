package com.expedia.bookings.androidcommon.checkout;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.activeandroid.annotation.Table;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.android.foundation.remotelogger.model.Log;
import com.expedia.bookings.androidcommon.checkout.WebViewViewModel;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.analytics.Analytics;
import com.expedia.cars.utils.CarConstants;
import com.google.gson.C19427e;
import io.ably.lib.util.AgentHeaderCreator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import vt3.C78331a;
import vt3.C78332b;
import ws3.AbstractC80849q;
import xs3.C83961b;

/* compiled from: WebViewViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u00020\u001b2\b\u0010 \u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b!\u0010\u001dJ\u0017\u0010\"\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\"\u0010\u001dJ\u0017\u0010$\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\u0012H\u0016¢\u0006\u0004\b$\u0010\u0019J\u001f\u0010)\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0012H\u0016¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u00020\u001b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b-\u0010\u001dJ\u000f\u0010.\u001a\u00020\u0014H\u0016¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00102R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u00103\u001a\u0004\b4\u00105R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00106R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00107R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00108R\u001a\u00109\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b9\u00101\u001a\u0004\b:\u0010;R\u001a\u0010<\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b<\u00102\u001a\u0004\b=\u0010>R\u001a\u0010?\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b?\u00100\u001a\u0004\b@\u0010AR\"\u0010D\u001a\u0010\u0012\f\u0012\n C*\u0004\u0018\u00010\u00120\u00120B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER \u0010G\u001a\b\u0012\u0004\u0012\u00020\u00120F8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR \u0010K\u001a\b\u0012\u0004\u0012\u00020\u001b0B8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bK\u0010E\u001a\u0004\bL\u0010MR \u0010N\u001a\b\u0012\u0004\u0012\u00020\u001b0B8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bN\u0010E\u001a\u0004\bO\u0010MR \u0010P\u001a\b\u0012\u0004\u0012\u00020\u001b0B8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bP\u0010E\u001a\u0004\bQ\u0010MR \u0010R\u001a\b\u0012\u0004\u0012\u00020\u00120B8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bR\u0010E\u001a\u0004\bS\u0010MR\u001d\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00120T8\u0006¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR \u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00120B8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bY\u0010E\u001a\u0004\bZ\u0010MR \u0010[\u001a\b\u0012\u0004\u0012\u00020\u00120B8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b[\u0010E\u001a\u0004\b\\\u0010MR \u0010]\u001a\b\u0012\u0004\u0012\u00020\u001b0B8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b]\u0010E\u001a\u0004\b^\u0010MR \u0010_\u001a\b\u0012\u0004\u0012\u00020\u001b0B8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b_\u0010E\u001a\u0004\b`\u0010MR \u0010a\u001a\b\u0012\u0004\u0012\u00020\u00120B8\u0016X\u0096\u0004¢\u0006\f\n\u0004\ba\u0010E\u001a\u0004\bb\u0010MR\u0017\u0010d\u001a\u00020c8\u0006¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR \u0010h\u001a\b\u0012\u0004\u0012\u00020\u00120B8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bh\u0010E\u001a\u0004\bi\u0010MR \u0010j\u001a\b\u0012\u0004\u0012\u00020\u001b0B8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bj\u0010E\u001a\u0004\bk\u0010MR$\u0010l\u001a\u0004\u0018\u00010\u00128\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010,\"\u0004\bo\u0010\u001dR\u001e\u0010q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u001c\u0010s\u001a\b\u0012\u0004\u0012\u00020\u00140p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010rR(\u0010u\u001a\b\u0012\u0004\u0012\u00020\u00140t8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bu\u0010w\"\u0004\bx\u0010yR\u001c\u0010{\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bz\u0010w¨\u0006|"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/checkout/WebViewViewModelImpl;", "Lcom/expedia/bookings/androidcommon/checkout/WebViewViewModel;", "Lcom/expedia/bookings/androidcommon/utils/WebViewConfirmationUtilsSource;", "webViewConfirmationUtils", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endPointProvider", "Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "appTestingStateInterface", "Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;", "webViewHeaderProvider", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "remoteLogger", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", CarConstants.KEY_LINE_OF_BUSINESS, "Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutCookieManager;", "webCheckoutCookieManager", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/WebViewConfirmationUtilsSource;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;Lcom/expedia/android/foundation/remotelogger/RemoteLogger;Lcom/expedia/bookings/platformfeatures/LineOfBusiness;Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutCookieManager;)V", "", "url", "", "isNotHybridConfirmationUrl", "(Ljava/lang/String;)Z", "isHybridConfirmationUrl", "getTripIdForNoHybridItinConfirmationUrl", "(Ljava/lang/String;)Ljava/lang/String;", "getOrderIdFromHybridCKO", "", "postUrl", "(Ljava/lang/String;)V", "clearResources", "()V", "value", "setTripId", "isItinConfirmationUrl", "uri", "replaceWithBrandName", "Lcom/expedia/android/foundation/remotelogger/model/Log$Level;", BranchConstants.BRANCH_EVENT_LEVEL, "Lcom/expedia/bookings/androidcommon/checkout/CheckoutLoggingEvent;", "event", "log", "(Lcom/expedia/android/foundation/remotelogger/model/Log$Level;Lcom/expedia/bookings/androidcommon/checkout/CheckoutLoggingEvent;)V", "getLOBString", "()Ljava/lang/String;", "syncWebCookiesWithNative", "isWebViewToNativeCookieSyncEnabled", "()Z", "Lcom/expedia/bookings/androidcommon/utils/WebViewConfirmationUtilsSource;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;", "getWebViewHeaderProvider", "()Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutCookieManager;", "endPointProviderInterface", "getEndPointProviderInterface", "()Lcom/expedia/bookings/server/EndpointProviderInterface;", "appTestingStateSource", "getAppTestingStateSource", "()Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "webViewConfirmUtils", "getWebViewConfirmUtils", "()Lcom/expedia/bookings/androidcommon/utils/WebViewConfirmationUtilsSource;", "Lvt3/b;", "kotlin.jvm.PlatformType", "webViewURLSubject", "Lvt3/b;", "Lws3/q;", "webViewURLObservable", "Lws3/q;", "getWebViewURLObservable", "()Lws3/q;", "blankViewObservable", "getBlankViewObservable", "()Lvt3/b;", "backObservable", "getBackObservable", "showNativeSearchObservable", "getShowNativeSearchObservable", "webViewPageLoaded", "getWebViewPageLoaded", "Lvt3/a;", "bookedTripIDObservable", "Lvt3/a;", "getBookedTripIDObservable", "()Lvt3/a;", "fetchItinObservable", "getFetchItinObservable", "itinCheckoutObservable", "getItinCheckoutObservable", "closeView", "getCloseView", "showLoadingObservable", "getShowLoadingObservable", "reloadUrlObservable", "getReloadUrlObservable", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "confirmationTripIdObservable", "getConfirmationTripIdObservable", "finishActivitySubject", "getFinishActivitySubject", "tripErrorId", "Ljava/lang/String;", "getTripErrorId", "setTripErrorId", "Law3/e0;", "_tripId", "Law3/e0;", "_isHybridCko", "Law3/s0;", "isHybridCko", "Law3/s0;", "()Law3/s0;", "setHybridCko", "(Law3/s0;)V", "getTripIdFromUrl", "tripIdFromUrl", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public class WebViewViewModelImpl implements WebViewViewModel {
    public static final int $stable = 8;

    @NotNull
    private InterfaceC5597e0<Boolean> _isHybridCko;

    @NotNull
    private InterfaceC5597e0<String> _tripId;

    @NotNull
    private final AppTestingStateSource appTestingStateInterface;

    @NotNull
    private final AppTestingStateSource appTestingStateSource;

    @NotNull
    private final C78332b<Unit> backObservable;

    @NotNull
    private final C78332b<Unit> blankViewObservable;

    @NotNull
    private final C78331a<String> bookedTripIDObservable;

    @NotNull
    private final C78332b<Unit> closeView;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final C78332b<String> confirmationTripIdObservable;

    @NotNull
    private final EndpointProviderInterface endPointProvider;

    @NotNull
    private final EndpointProviderInterface endPointProviderInterface;

    @NotNull
    private final C78332b<String> fetchItinObservable;

    @NotNull
    private final C78332b<Unit> finishActivitySubject;

    @NotNull
    private InterfaceC5625s0<Boolean> isHybridCko;

    @NotNull
    private final C78332b<String> itinCheckoutObservable;

    @NotNull
    private final LineOfBusiness lineOfBusiness;

    @NotNull
    private final C78332b<String> reloadUrlObservable;

    @NotNull
    private final RemoteLogger remoteLogger;

    @NotNull
    private final C78332b<Unit> showLoadingObservable;

    @NotNull
    private final C78332b<Unit> showNativeSearchObservable;
    private String tripErrorId;

    @NotNull
    private final WebCheckoutCookieManager webCheckoutCookieManager;

    @NotNull
    private final WebViewConfirmationUtilsSource webViewConfirmUtils;

    @NotNull
    private final WebViewConfirmationUtilsSource webViewConfirmationUtils;

    @NotNull
    private final WebViewHeaderProvider webViewHeaderProvider;

    @NotNull
    private final C78332b<String> webViewPageLoaded;

    @NotNull
    private final AbstractC80849q<String> webViewURLObservable;

    @NotNull
    private final C78332b<String> webViewURLSubject;

    /* compiled from: WebViewViewModelImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LineOfBusiness.values().length];
            try {
                iArr[LineOfBusiness.FLIGHTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LineOfBusiness.HOTELS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LineOfBusiness.CARS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LineOfBusiness.f48938LX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LineOfBusiness.PACKAGES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[LineOfBusiness.NONE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public WebViewViewModelImpl(@NotNull WebViewConfirmationUtilsSource webViewConfirmationUtils, @NotNull EndpointProviderInterface endPointProvider, @NotNull AppTestingStateSource appTestingStateInterface, @NotNull WebViewHeaderProvider webViewHeaderProvider, @NotNull RemoteLogger remoteLogger, @NotNull LineOfBusiness lineOfBusiness, @NotNull WebCheckoutCookieManager webCheckoutCookieManager) {
        Intrinsics.checkNotNullParameter(webViewConfirmationUtils, "webViewConfirmationUtils");
        Intrinsics.checkNotNullParameter(endPointProvider, "endPointProvider");
        Intrinsics.checkNotNullParameter(appTestingStateInterface, "appTestingStateInterface");
        Intrinsics.checkNotNullParameter(webViewHeaderProvider, "webViewHeaderProvider");
        Intrinsics.checkNotNullParameter(remoteLogger, "remoteLogger");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(webCheckoutCookieManager, "webCheckoutCookieManager");
        this.webViewConfirmationUtils = webViewConfirmationUtils;
        this.endPointProvider = endPointProvider;
        this.appTestingStateInterface = appTestingStateInterface;
        this.webViewHeaderProvider = webViewHeaderProvider;
        this.remoteLogger = remoteLogger;
        this.lineOfBusiness = lineOfBusiness;
        this.webCheckoutCookieManager = webCheckoutCookieManager;
        this.endPointProviderInterface = endPointProvider;
        this.appTestingStateSource = appTestingStateInterface;
        this.webViewConfirmUtils = webViewConfirmationUtils;
        C78332b<String> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.webViewURLSubject = c78332bM246056c;
        this.webViewURLObservable = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.blankViewObservable = c78332bM246056c2;
        C78332b<Unit> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.backObservable = c78332bM246056c3;
        C78332b<Unit> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.showNativeSearchObservable = c78332bM246056c4;
        C78332b<String> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.webViewPageLoaded = c78332bM246056c5;
        C78331a<String> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.bookedTripIDObservable = c78331aM246046c;
        C78332b<String> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.fetchItinObservable = c78332bM246056c6;
        C78332b<String> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.itinCheckoutObservable = c78332bM246056c7;
        C78332b<Unit> c78332bM246056c8 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c8, "create(...)");
        this.closeView = c78332bM246056c8;
        C78332b<Unit> c78332bM246056c9 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c9, "create(...)");
        this.showLoadingObservable = c78332bM246056c9;
        C78332b<String> c78332bM246056c10 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c10, "create(...)");
        this.reloadUrlObservable = c78332bM246056c10;
        this.compositeDisposable = new C83961b();
        C78332b<String> c78332bM246056c11 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c11, "create(...)");
        this.confirmationTripIdObservable = c78332bM246056c11;
        C78332b<Unit> c78332bM246056c12 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c12, "create(...)");
        this.finishActivitySubject = c78332bM246056c12;
        this._tripId = C5629u0.m25784a(null);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(Boolean.FALSE);
        this._isHybridCko = interfaceC5597e0M25784a;
        this.isHybridCko = interfaceC5597e0M25784a;
    }

    private final String getOrderIdFromHybridCKO(String url) {
        return StringsKt.m130338m1(StringsKt.m130330i1(url, AgentHeaderCreator.AGENT_DIVIDER, null, 2, null), "?", null, 2, null);
    }

    private final String getTripIdForNoHybridItinConfirmationUrl(String url) {
        String strQueryParameter;
        HttpUrl.Companion companion = HttpUrl.INSTANCE;
        HttpUrl httpUrl = companion.parse(url);
        if (httpUrl != null && (strQueryParameter = httpUrl.queryParameter("id")) != null) {
            return strQueryParameter;
        }
        HttpUrl httpUrl2 = companion.parse(url);
        String strQueryParameter2 = httpUrl2 != null ? httpUrl2.queryParameter(Table.DEFAULT_ID_NAME) : null;
        if (strQueryParameter2 == null) {
            HttpUrl httpUrl3 = companion.parse(url);
            strQueryParameter2 = httpUrl3 != null ? httpUrl3.queryParameter("tripId") : null;
            if (strQueryParameter2 == null) {
                HttpUrl httpUrl4 = companion.parse(url);
                if (httpUrl4 != null) {
                    return httpUrl4.queryParameter("tripid");
                }
                return null;
            }
        }
        return strQueryParameter2;
    }

    private final boolean isHybridConfirmationUrl(String url) {
        return StringsKt.m130301U(url, "/confirmation/", false, 2, null);
    }

    private final boolean isNotHybridConfirmationUrl(String url) {
        return StringsKt.m130301U(url, "confirmation.html", false, 2, null) || StringsKt.m130301U(url, "traveler/th/confirmation", false, 2, null);
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewViewModel
    public void clearResources() {
        this.compositeDisposable.m264282e();
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewViewModel
    @NotNull
    public AppTestingStateSource getAppTestingStateSource() {
        return this.appTestingStateSource;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewViewModel
    @NotNull
    public C78332b<Unit> getBackObservable() {
        return this.backObservable;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewViewModel
    @NotNull
    public C78332b<Unit> getBlankViewObservable() {
        return this.blankViewObservable;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewViewModel
    @NotNull
    public final C78331a<String> getBookedTripIDObservable() {
        return this.bookedTripIDObservable;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewViewModel
    @NotNull
    public C78332b<Unit> getCloseView() {
        return this.closeView;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewViewModel
    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewViewModel
    @NotNull
    public C78332b<String> getConfirmationTripIdObservable() {
        return this.confirmationTripIdObservable;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewViewModel
    @NotNull
    public EndpointProviderInterface getEndPointProviderInterface() {
        return this.endPointProviderInterface;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewViewModel
    @NotNull
    public C78332b<String> getFetchItinObservable() {
        return this.fetchItinObservable;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewViewModel
    @NotNull
    public C78332b<Unit> getFinishActivitySubject() {
        return this.finishActivitySubject;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewViewModel
    @NotNull
    public C78332b<String> getItinCheckoutObservable() {
        return this.itinCheckoutObservable;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewViewModel
    @NotNull
    public String getLOBString() {
        switch (WhenMappings.$EnumSwitchMapping$0[this.lineOfBusiness.ordinal()]) {
            case 1:
                return "FLIGHTS";
            case 2:
                return Constants.LODGING_LOB_SURVEY;
            case 3:
                return Analytics.CARS_LOB;
            case 4:
                return "ACTIVITIES";
            case 5:
                return Constants.PACKAGES_LOB_SURVEY;
            case 6:
                return ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE;
            default:
                return "UNKNOWN";
        }
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewViewModel
    @NotNull
    public C78332b<String> getReloadUrlObservable() {
        return this.reloadUrlObservable;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewViewModel
    @NotNull
    public C78332b<Unit> getShowLoadingObservable() {
        return this.showLoadingObservable;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewViewModel
    @NotNull
    public C78332b<Unit> getShowNativeSearchObservable() {
        return this.showNativeSearchObservable;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewViewModel
    public String getTripErrorId() {
        return this.tripErrorId;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewViewModel
    @NotNull
    public InterfaceC5625s0<String> getTripIdFromUrl() {
        return this._tripId;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewViewModel
    @NotNull
    public WebViewConfirmationUtilsSource getWebViewConfirmUtils() {
        return this.webViewConfirmUtils;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewViewModel
    @NotNull
    public WebViewHeaderProvider getWebViewHeaderProvider() {
        return this.webViewHeaderProvider;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewViewModel
    @NotNull
    public C78332b<String> getWebViewPageLoaded() {
        return this.webViewPageLoaded;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewViewModel
    @NotNull
    public AbstractC80849q<String> getWebViewURLObservable() {
        return this.webViewURLObservable;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewViewModel
    @NotNull
    public InterfaceC5625s0<Boolean> isHybridCko() {
        return this.isHybridCko;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewViewModel
    public void isItinConfirmationUrl(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (isNotHybridConfirmationUrl(url)) {
            setTripId(getTripIdForNoHybridItinConfirmationUrl(url));
        } else if (isHybridConfirmationUrl(url)) {
            this._isHybridCko.setValue(Boolean.TRUE);
            setTripId(getOrderIdFromHybridCKO(url));
        }
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewViewModel
    /* renamed from: isWebViewToNativeCookieSyncEnabled */
    public boolean getIsWebViewToNativeCookieSyncEnabled() {
        return false;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewViewModel
    public void log(@NotNull Log.Level level, @NotNull CheckoutLoggingEvent event) throws JSONException {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(event, "event");
        JSONObject jSONObject = new JSONObject(new C19427e().m53917x(event));
        RemoteLogger remoteLogger = this.remoteLogger;
        String simpleName = event.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("event", jSONObject);
        Unit unit = Unit.f159932a;
        remoteLogger.log(level, simpleName, jSONObject2);
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewViewModel
    public void postUrl(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.webViewURLSubject.onNext(url);
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewViewModel
    @NotNull
    public String replaceWithBrandName(@NotNull String uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return C41405k.m130407J(uri, "{brand_scheme}", this.endPointProvider.getDeepLinkScheme(), false, 4, null);
    }

    public void setHybridCko(@NotNull InterfaceC5625s0<Boolean> interfaceC5625s0) {
        Intrinsics.checkNotNullParameter(interfaceC5625s0, "<set-?>");
        this.isHybridCko = interfaceC5625s0;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewViewModel
    public void setTripErrorId(String str) {
        this.tripErrorId = str;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewViewModel
    public void setTripId(String value) {
        this._tripId.setValue(value);
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewViewModel
    public boolean showToolbar() {
        return WebViewViewModel.DefaultImpls.showToolbar(this);
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewViewModel
    public void syncWebCookiesWithNative(String url) {
    }
}
