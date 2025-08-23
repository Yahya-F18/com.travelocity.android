package com.expedia.bookings.androidcommon.checkout;

import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.androidcommon.tracking.WebCheckoutSystemEvent;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.platformfeatures.user.INoOpAccountRefresher;
import com.expedia.bookings.platformfeatures.user.IUserAccountRefreshListener;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.cars.utils.CarConstants;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88527q;

/* compiled from: WebCheckoutViewViewModel.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\b'\u0018\u00002\u00020\u00012\u00020\u0002Bq\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u0006\u0010'\u001a\u00020(J\b\u0010)\u001a\u00020(H&J\b\u0010*\u001a\u00020(H\u0016J\b\u0010+\u001a\u00020(H\u0016J\u0012\u0010,\u001a\u00020(2\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J\u000e\u0010/\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020.J\u000e\u00100\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020.J\b\u00101\u001a\u00020(H\u0016J\u000e\u00102\u001a\u00020(2\u0006\u00103\u001a\u00020.J\u0006\u00104\u001a\u00020(J\b\u0010\u001b\u001a\u00020\u001cH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00065"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutViewViewModel;", "Lcom/expedia/bookings/androidcommon/checkout/WebViewViewModelImpl;", "Lcom/expedia/bookings/platformfeatures/user/IUserAccountRefreshListener;", "noOpAccountRefresher", "Lcom/expedia/bookings/platformfeatures/user/INoOpAccountRefresher;", "userStateManager", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "endpointProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "appTestingStateSource", "Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "webViewHeaderProvider", "Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;", "systemEventLogger", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "webViewConfirmationUtils", "Lcom/expedia/bookings/androidcommon/utils/WebViewConfirmationUtilsSource;", "userLoginStateChangeListener", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "remoteLogger", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", CarConstants.KEY_LINE_OF_BUSINESS, "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "webCheckoutCookieManager", "Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutCookieManager;", "isWebViewToNativeCookieSyncEnabled", "", "<init>", "(Lcom/expedia/bookings/platformfeatures/user/INoOpAccountRefresher;Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/androidcommon/utils/WebViewConfirmationUtilsSource;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/android/foundation/remotelogger/RemoteLogger;Lcom/expedia/bookings/platformfeatures/LineOfBusiness;Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutCookieManager;Z)V", "getNoOpAccountRefresher", "()Lcom/expedia/bookings/platformfeatures/user/INoOpAccountRefresher;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getEndpointProvider", "()Lcom/expedia/bookings/server/EndpointProviderInterface;", "getWebViewConfirmationUtils", "()Lcom/expedia/bookings/androidcommon/utils/WebViewConfirmationUtilsSource;", "setup", "", "doCreateTrip", "onUserAccountRefreshed", "onUserAccountRefreshFailed", "syncWebCookiesWithNative", "url", "", "shouldShowNativeConfirmation", "isConfirmationUrl", "clearResources", "logTripIdObtainedSystemEvent", "tripId", "logTripIdUnavailableSystemEvent", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class WebCheckoutViewViewModel extends WebViewViewModelImpl implements IUserAccountRefreshListener {
    public static final int $stable = 8;

    @NotNull
    private final EndpointProviderInterface endpointProvider;
    private final boolean isWebViewToNativeCookieSyncEnabled;

    @NotNull
    private final INoOpAccountRefresher noOpAccountRefresher;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    @NotNull
    private final UserLoginStateChangeListener userLoginStateChangeListener;

    @NotNull
    private final IBaseUserStateManager userStateManager;

    @NotNull
    private final WebCheckoutCookieManager webCheckoutCookieManager;

    @NotNull
    private final WebViewConfirmationUtilsSource webViewConfirmationUtils;

    public /* synthetic */ WebCheckoutViewViewModel(INoOpAccountRefresher iNoOpAccountRefresher, IBaseUserStateManager iBaseUserStateManager, StringSource stringSource, EndpointProviderInterface endpointProviderInterface, AppTestingStateSource appTestingStateSource, WebViewHeaderProvider webViewHeaderProvider, SystemEventLogger systemEventLogger, WebViewConfirmationUtilsSource webViewConfirmationUtilsSource, UserLoginStateChangeListener userLoginStateChangeListener, RemoteLogger remoteLogger, LineOfBusiness lineOfBusiness, WebCheckoutCookieManager webCheckoutCookieManager, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(iNoOpAccountRefresher, iBaseUserStateManager, stringSource, endpointProviderInterface, appTestingStateSource, webViewHeaderProvider, systemEventLogger, webViewConfirmationUtilsSource, userLoginStateChangeListener, remoteLogger, lineOfBusiness, webCheckoutCookieManager, (i14 & 4096) != 0 ? false : z14);
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewViewModelImpl, com.expedia.bookings.androidcommon.checkout.WebViewViewModel
    public void clearResources() {
        super.clearResources();
        this.noOpAccountRefresher.setUserAccountRefreshListener(null);
    }

    public abstract void doCreateTrip();

    @NotNull
    public final EndpointProviderInterface getEndpointProvider() {
        return this.endpointProvider;
    }

    @NotNull
    public final INoOpAccountRefresher getNoOpAccountRefresher() {
        return this.noOpAccountRefresher;
    }

    @NotNull
    public final StringSource getStringSource() {
        return this.stringSource;
    }

    @NotNull
    public final WebViewConfirmationUtilsSource getWebViewConfirmationUtils() {
        return this.webViewConfirmationUtils;
    }

    public final boolean isConfirmationUrl(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return this.webViewConfirmationUtils.isUrlForConfirmation(url);
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewViewModelImpl, com.expedia.bookings.androidcommon.checkout.WebViewViewModel
    /* renamed from: isWebViewToNativeCookieSyncEnabled, reason: from getter */
    public boolean getIsWebViewToNativeCookieSyncEnabled() {
        return this.isWebViewToNativeCookieSyncEnabled;
    }

    public final void logTripIdObtainedSystemEvent(@NotNull String tripId) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, new WebCheckoutSystemEvent(), C41077t.m123594n(TuplesKt.m122991a("status", ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS), TuplesKt.m122991a("tripid", tripId)), null, 4, null);
    }

    public final void logTripIdUnavailableSystemEvent() {
        SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, new WebCheckoutSystemEvent(), C41076s.m123584f(TuplesKt.m122991a("status", "FAILURE")), null, 4, null);
    }

    @Override // com.expedia.bookings.platformfeatures.user.IUserAccountRefreshListener
    public void onUserAccountRefreshed() {
        IBaseUserStateManager iBaseUserStateManager = this.userStateManager;
        iBaseUserStateManager.addUserToAccountManager(iBaseUserStateManager.getUserSource().getUser());
    }

    public final void setup() {
        InterfaceC83962c interfaceC83962cSubscribe = this.userLoginStateChangeListener.getUserLoginStateChanged().distinctUntilChanged().filter(new InterfaceC88527q() { // from class: com.expedia.bookings.androidcommon.checkout.WebCheckoutViewViewModel$setup$userLoginStateChangedDisposable$1
            @Override // zs3.InterfaceC88527q
            public final boolean test(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.booleanValue() && this.this$0.userStateManager.isUserAuthenticated();
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.checkout.WebCheckoutViewViewModel$setup$userLoginStateChangedDisposable$2
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.getReloadUrlObservable().onNext(String.valueOf(this.this$0.userStateManager.isUserAuthenticated()));
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        getCompositeDisposable().mo25118a(interfaceC83962cSubscribe);
        this.noOpAccountRefresher.setUserAccountRefreshListener(this);
    }

    public final boolean shouldShowNativeConfirmation(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return this.webViewConfirmationUtils.shouldShowNativeConfirmation(url);
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewViewModelImpl, com.expedia.bookings.androidcommon.checkout.WebViewViewModel
    public void syncWebCookiesWithNative(String url) {
        this.webCheckoutCookieManager.syncWebCookiesWithNative(url);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebCheckoutViewViewModel(@NotNull INoOpAccountRefresher noOpAccountRefresher, @NotNull IBaseUserStateManager userStateManager, @NotNull StringSource stringSource, @NotNull EndpointProviderInterface endpointProvider, @NotNull AppTestingStateSource appTestingStateSource, @NotNull WebViewHeaderProvider webViewHeaderProvider, @NotNull SystemEventLogger systemEventLogger, @NotNull WebViewConfirmationUtilsSource webViewConfirmationUtils, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull RemoteLogger remoteLogger, @NotNull LineOfBusiness lineOfBusiness, @NotNull WebCheckoutCookieManager webCheckoutCookieManager, boolean z14) {
        super(webViewConfirmationUtils, endpointProvider, appTestingStateSource, webViewHeaderProvider, remoteLogger, lineOfBusiness, webCheckoutCookieManager);
        Intrinsics.checkNotNullParameter(noOpAccountRefresher, "noOpAccountRefresher");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(appTestingStateSource, "appTestingStateSource");
        Intrinsics.checkNotNullParameter(webViewHeaderProvider, "webViewHeaderProvider");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(webViewConfirmationUtils, "webViewConfirmationUtils");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(remoteLogger, "remoteLogger");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(webCheckoutCookieManager, "webCheckoutCookieManager");
        this.noOpAccountRefresher = noOpAccountRefresher;
        this.userStateManager = userStateManager;
        this.stringSource = stringSource;
        this.endpointProvider = endpointProvider;
        this.systemEventLogger = systemEventLogger;
        this.webViewConfirmationUtils = webViewConfirmationUtils;
        this.userLoginStateChangeListener = userLoginStateChangeListener;
        this.webCheckoutCookieManager = webCheckoutCookieManager;
        this.isWebViewToNativeCookieSyncEnabled = z14;
        getCompositeDisposable().mo25118a(getBookedTripIDObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.checkout.WebCheckoutViewViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                Intrinsics.m123812g(str);
                if (str.length() > 0) {
                    WebCheckoutViewViewModel.this.getFetchItinObservable().onNext(str);
                    WebCheckoutViewViewModel.this.logTripIdObtainedSystemEvent(str);
                } else {
                    WebCheckoutViewViewModel.this.getCloseView().onNext(Unit.f159932a);
                    WebCheckoutViewViewModel.this.logTripIdUnavailableSystemEvent();
                }
            }
        }));
    }

    @Override // com.expedia.bookings.platformfeatures.user.IUserAccountRefreshListener
    public void onUserAccountRefreshFailed() {
    }
}
