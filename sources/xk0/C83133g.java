package xk0;

import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.androidcommon.checkout.WebCheckoutCookieManager;
import com.expedia.bookings.androidcommon.checkout.WebCheckoutViewViewModel;
import com.expedia.bookings.androidcommon.checkout.WebViewHeaderProvider;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.platformfeatures.user.INoOpAccountRefresher;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.server.EndpointProviderInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: CheckoutWebViewViewModel.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001Ba\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lxk0/g;", "Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutViewViewModel;", "Lcom/expedia/bookings/platformfeatures/user/INoOpAccountRefresher;", "noOpAccountRefresher", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "userStateManager", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProvider", "Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "appTestingStateSource", "Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;", "webViewHeaderProvider", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lcom/expedia/bookings/androidcommon/utils/WebViewConfirmationUtilsSource;", "webViewConfirmationUtils", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "remoteLogger", "Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutCookieManager;", "webCheckoutCookieManager", "<init>", "(Lcom/expedia/bookings/platformfeatures/user/INoOpAccountRefresher;Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/androidcommon/utils/WebViewConfirmationUtilsSource;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/android/foundation/remotelogger/RemoteLogger;Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutCookieManager;)V", "", "doCreateTrip", "()V", "", "showToolbar", "()Z", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xk0.g */
/* loaded from: classes17.dex */
public final class C83133g extends WebCheckoutViewViewModel {

    /* compiled from: CheckoutWebViewViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xk0.g$a */
    public static final class a<T> implements InterfaceC88517g {

        /* renamed from: d */
        public final /* synthetic */ WebViewConfirmationUtilsSource f343185d;

        /* renamed from: e */
        public final /* synthetic */ C83133g f343186e;

        public a(WebViewConfirmationUtilsSource webViewConfirmationUtilsSource, C83133g c83133g) {
            this.f343185d = webViewConfirmationUtilsSource;
            this.f343186e = c83133g;
        }

        @Override // zs3.InterfaceC88517g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(String str) {
            if (this.f343185d.getWebConfirmationShown()) {
                return;
            }
            this.f343186e.getItinCheckoutObservable().onNext(str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C83133g(@NotNull INoOpAccountRefresher noOpAccountRefresher, @NotNull IBaseUserStateManager userStateManager, @NotNull StringSource stringSource, @NotNull EndpointProviderInterface endpointProvider, @NotNull AppTestingStateSource appTestingStateSource, @NotNull WebViewHeaderProvider webViewHeaderProvider, @NotNull SystemEventLogger systemEventLogger, @NotNull WebViewConfirmationUtilsSource webViewConfirmationUtils, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull RemoteLogger remoteLogger, @NotNull WebCheckoutCookieManager webCheckoutCookieManager) {
        super(noOpAccountRefresher, userStateManager, stringSource, endpointProvider, appTestingStateSource, webViewHeaderProvider, systemEventLogger, webViewConfirmationUtils, userLoginStateChangeListener, remoteLogger, LineOfBusiness.HOTELS, webCheckoutCookieManager, false, 4096, null);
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
        Intrinsics.checkNotNullParameter(webCheckoutCookieManager, "webCheckoutCookieManager");
        setup();
        InterfaceC83962c interfaceC83962cSubscribe = getFetchItinObservable().subscribe(new a(webViewConfirmationUtils, this));
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewViewModelImpl, com.expedia.bookings.androidcommon.checkout.WebViewViewModel
    public boolean showToolbar() {
        return false;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebCheckoutViewViewModel
    public void doCreateTrip() {
    }
}
