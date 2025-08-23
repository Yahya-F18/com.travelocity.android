package com.expedia.bookings.car.p072vm;

import com.expedia.account.user.IUserStateManager;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.androidcommon.checkout.WebCheckoutCookieManager;
import com.expedia.bookings.androidcommon.checkout.WebViewHeaderProvider;
import com.expedia.bookings.androidcommon.checkout.WebViewViewModelImpl;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationActivityLauncher;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.platformfeatures.user.INoOpAccountRefresher;
import com.expedia.bookings.platformfeatures.user.IUserAccountRefreshListener;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.platformfeatures.utils.ItinConfirmationType;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.webview.WebViewConstants;
import com.expedia.p148vm.WebViewConfirmationUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88527q;

/* compiled from: CarWebViewViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B_\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010*\u001a\u00020\u001dH\u0016J\u0010\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u001dH\u0016J\u0010\u0010.\u001a\u00020,2\u0006\u0010-\u001a\u00020\u001dH\u0016J\u0010\u0010/\u001a\u00020,2\u0006\u0010-\u001a\u00020\u001dH\u0016J\u0010\u00100\u001a\u00020,2\u0006\u0010-\u001a\u00020\u001dH\u0016J\u0010\u00101\u001a\u00020,2\u0006\u0010-\u001a\u00020\u001dH\u0016J\u0010\u00102\u001a\u00020,2\u0006\u0010-\u001a\u00020\u001dH\u0016J\u0010\u00103\u001a\u00020,2\u0006\u0010-\u001a\u00020\u001dH\u0016J\u001a\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u001d2\b\u00107\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u00108\u001a\u000205H\u0016J\b\u00109\u001a\u000205H\u0016J\b\u0010:\u001a\u000205H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\u00020\u001dX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u001dX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0014\u0010\"\u001a\u00020\u001dX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001fR\u0014\u0010$\u001a\u00020\u001dX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001fR\u001a\u0010&\u001a\u00020\u001dX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001f\"\u0004\b(\u0010)¨\u0006;"}, m122960d2 = {"Lcom/expedia/bookings/car/vm/CarWebViewViewModelImpl;", "Lcom/expedia/bookings/androidcommon/checkout/WebViewViewModelImpl;", "Lcom/expedia/bookings/platformfeatures/user/IUserAccountRefreshListener;", "Lcom/expedia/bookings/car/vm/CarWebViewViewModel;", "noOpAccountRefresher", "Lcom/expedia/bookings/platformfeatures/user/INoOpAccountRefresher;", "userStateManager", "Lcom/expedia/account/user/IUserStateManager;", "pointOfSale", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "itinConfirmationActivityLauncher", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationActivityLauncher;", "webViewConfirmationUtils", "Lcom/expedia/vm/WebViewConfirmationUtils;", "userLoginStateChangeListener", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "endpointProviderInterface", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "appTestingStateSource", "Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "webViewHeaderProvider", "Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;", "remoteLogger", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "webCheckoutCookieManager", "Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutCookieManager;", "<init>", "(Lcom/expedia/bookings/platformfeatures/user/INoOpAccountRefresher;Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationActivityLauncher;Lcom/expedia/vm/WebViewConfirmationUtils;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;Lcom/expedia/android/foundation/remotelogger/RemoteLogger;Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutCookieManager;)V", "nativeAppDownloadScript", "", "getNativeAppDownloadScript", "()Ljava/lang/String;", "storefrontNavigationHeaderScript", "getStorefrontNavigationHeaderScript", "hidePrintButtonScript", "getHidePrintButtonScript", "hideCloseButtonScript", "getHideCloseButtonScript", "createTripUrl", "getCreateTripUrl", "setCreateTripUrl", "(Ljava/lang/String;)V", "getUrl", "isConfirmationPage", "", "url", "shouldShowNativeConfirmation", "isItinPageUrl", "isErrorPageUrl", "isRulesAndRestrictionPage", "isCheckoutPage", "isCarCreateTrip", "goToNativeConfirmation", "", "tripId", "errorId", "onUserAccountRefreshed", "onUserAccountRefreshFailed", "onDestroy", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CarWebViewViewModelImpl extends WebViewViewModelImpl implements IUserAccountRefreshListener, CarWebViewViewModel {
    public static final int $stable = 8;

    @NotNull
    private String createTripUrl;

    @NotNull
    private final String hideCloseButtonScript;

    @NotNull
    private final String hidePrintButtonScript;

    @NotNull
    private final ItinConfirmationActivityLauncher itinConfirmationActivityLauncher;

    @NotNull
    private final String nativeAppDownloadScript;

    @NotNull
    private final PointOfSaleSource pointOfSale;

    @NotNull
    private final String storefrontNavigationHeaderScript;

    @NotNull
    private final IUserStateManager userStateManager;

    @NotNull
    private final WebViewConfirmationUtils webViewConfirmationUtils;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarWebViewViewModelImpl(@NotNull INoOpAccountRefresher noOpAccountRefresher, @NotNull IUserStateManager userStateManager, @NotNull PointOfSaleSource pointOfSale, @NotNull ItinConfirmationActivityLauncher itinConfirmationActivityLauncher, @NotNull WebViewConfirmationUtils webViewConfirmationUtils, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull EndpointProviderInterface endpointProviderInterface, @NotNull AppTestingStateSource appTestingStateSource, @NotNull WebViewHeaderProvider webViewHeaderProvider, @NotNull RemoteLogger remoteLogger, @NotNull WebCheckoutCookieManager webCheckoutCookieManager) {
        super(webViewConfirmationUtils, endpointProviderInterface, appTestingStateSource, webViewHeaderProvider, remoteLogger, LineOfBusiness.CARS, webCheckoutCookieManager);
        Intrinsics.checkNotNullParameter(noOpAccountRefresher, "noOpAccountRefresher");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(pointOfSale, "pointOfSale");
        Intrinsics.checkNotNullParameter(itinConfirmationActivityLauncher, "itinConfirmationActivityLauncher");
        Intrinsics.checkNotNullParameter(webViewConfirmationUtils, "webViewConfirmationUtils");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(endpointProviderInterface, "endpointProviderInterface");
        Intrinsics.checkNotNullParameter(appTestingStateSource, "appTestingStateSource");
        Intrinsics.checkNotNullParameter(webViewHeaderProvider, "webViewHeaderProvider");
        Intrinsics.checkNotNullParameter(remoteLogger, "remoteLogger");
        Intrinsics.checkNotNullParameter(webCheckoutCookieManager, "webCheckoutCookieManager");
        this.userStateManager = userStateManager;
        this.pointOfSale = pointOfSale;
        this.itinConfirmationActivityLauncher = itinConfirmationActivityLauncher;
        this.webViewConfirmationUtils = webViewConfirmationUtils;
        this.nativeAppDownloadScript = "javascript:(function() { document.getElementById('SmartBanner').style.display='none'; })()";
        this.storefrontNavigationHeaderScript = "javascript:(function() { if (header = document.getElementsByClassName('site-header-primary')[0]) {header.parentElement.removeChild(header);}})()";
        this.hidePrintButtonScript = "javascript:(function() { document.querySelector('button.print-link').style.display='none'; })()";
        this.hideCloseButtonScript = "javascript:(function() { document.querySelector('button.close-button').style.display='none'; })()";
        this.createTripUrl = "about:blank";
        InterfaceC83962c interfaceC83962cSubscribe = userLoginStateChangeListener.getUserLoginStateChanged().distinctUntilChanged().filter(new InterfaceC88527q() { // from class: com.expedia.bookings.car.vm.CarWebViewViewModelImpl$userLoginStateChangedDisposable$1
            @Override // zs3.InterfaceC88527q
            public final boolean test(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.booleanValue() && this.this$0.userStateManager.isUserAuthenticated();
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.car.vm.CarWebViewViewModelImpl$userLoginStateChangedDisposable$2
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.getReloadUrlObservable().onNext(this.this$0.getCreateTripUrl());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        getCompositeDisposable().mo25118a(interfaceC83962cSubscribe);
        noOpAccountRefresher.setUserAccountRefreshListener(this);
    }

    @Override // com.expedia.bookings.car.p072vm.CarWebViewViewModel
    @NotNull
    public String getCreateTripUrl() {
        return this.createTripUrl;
    }

    @Override // com.expedia.bookings.car.p072vm.CarWebViewViewModel
    @NotNull
    public String getHideCloseButtonScript() {
        return this.hideCloseButtonScript;
    }

    @Override // com.expedia.bookings.car.p072vm.CarWebViewViewModel
    @NotNull
    public String getHidePrintButtonScript() {
        return this.hidePrintButtonScript;
    }

    @Override // com.expedia.bookings.car.p072vm.CarWebViewViewModel
    @NotNull
    public String getNativeAppDownloadScript() {
        return this.nativeAppDownloadScript;
    }

    @Override // com.expedia.bookings.car.p072vm.CarWebViewViewModel
    @NotNull
    public String getStorefrontNavigationHeaderScript() {
        return this.storefrontNavigationHeaderScript;
    }

    @Override // com.expedia.bookings.car.p072vm.CarWebViewViewModel
    @NotNull
    public String getUrl() {
        String carsTabWebViewURL = this.pointOfSale.getPointOfSale().getCarsTabWebViewURL();
        Intrinsics.checkNotNullExpressionValue(carsTabWebViewURL, "getCarsTabWebViewURL(...)");
        return carsTabWebViewURL;
    }

    @Override // com.expedia.bookings.car.p072vm.CarWebViewViewModel
    public void goToNativeConfirmation(@NotNull String tripId, String errorId) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        this.itinConfirmationActivityLauncher.launchConfirmation(tripId, errorId, ItinConfirmationType.CAR);
    }

    @Override // com.expedia.bookings.car.p072vm.CarWebViewViewModel
    public boolean isCarCreateTrip(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return StringsKt.m130301U(url, WebViewConstants.CAR_CREATE_TRIP, false, 2, null);
    }

    @Override // com.expedia.bookings.car.p072vm.CarWebViewViewModel
    public boolean isCheckoutPage(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return StringsKt.m130301U(url, WebViewConstants.CHECKOUT_URL, false, 2, null);
    }

    @Override // com.expedia.bookings.car.p072vm.CarWebViewViewModel
    public boolean isConfirmationPage(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return StringsKt.m130301U(url, WebViewConstants.CONFIRMATION_URL, false, 2, null) || StringsKt.m130301U(url, WebViewConstants.SKINNY_CONFIRMATION_URL, false, 2, null);
    }

    @Override // com.expedia.bookings.car.p072vm.CarWebViewViewModel
    public boolean isErrorPageUrl(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return StringsKt.m130301U(url, WebViewConstants.ERROR_TRIP_URL, false, 2, null);
    }

    @Override // com.expedia.bookings.car.p072vm.CarWebViewViewModel
    public boolean isItinPageUrl(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return StringsKt.m130301U(url, WebViewConstants.ITIN_URL, false, 2, null);
    }

    @Override // com.expedia.bookings.car.p072vm.CarWebViewViewModel
    public boolean isRulesAndRestrictionPage(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return StringsKt.m130301U(url, WebViewConstants.RULE_AND_RESTRICTION_URL, false, 2, null);
    }

    @Override // com.expedia.bookings.car.p072vm.CarWebViewViewModel
    public void onDestroy() {
        getCompositeDisposable().dispose();
    }

    @Override // com.expedia.bookings.platformfeatures.user.IUserAccountRefreshListener
    public void onUserAccountRefreshed() {
        this.userStateManager.addUserToAccountManager(this.userStateManager.getUserSource().getUser());
    }

    @Override // com.expedia.bookings.car.p072vm.CarWebViewViewModel
    public void setCreateTripUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.createTripUrl = str;
    }

    @Override // com.expedia.bookings.car.p072vm.CarWebViewViewModel
    public boolean shouldShowNativeConfirmation(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return this.webViewConfirmationUtils.shouldShowNativeConfirmation(url);
    }

    @Override // com.expedia.bookings.platformfeatures.user.IUserAccountRefreshListener
    public void onUserAccountRefreshFailed() {
    }
}
