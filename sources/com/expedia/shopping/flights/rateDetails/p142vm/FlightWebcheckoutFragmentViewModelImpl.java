package com.expedia.shopping.flights.rateDetails.p142vm;

import com.expedia.account.user.IUserStateManager;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.androidcommon.checkout.WebCheckoutCookieManager;
import com.expedia.bookings.androidcommon.checkout.WebViewHeaderProvider;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.INoOpAccountRefresher;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.p148vm.WebViewConfirmationUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zs3.InterfaceC88517g;

/* compiled from: FlightWebcheckoutFragmentViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001Ba\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010 \u001a\u00020\u001bH\u0016R\u001b\u0010\u001a\u001a\u00020\u001b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001d¨\u0006!"}, m122960d2 = {"Lcom/expedia/shopping/flights/rateDetails/vm/FlightWebcheckoutFragmentViewModelImpl;", "Lcom/expedia/shopping/flights/rateDetails/vm/FlightWebcheckoutFragmentViewModel;", "noOpAccountRefresher", "Lcom/expedia/bookings/platformfeatures/user/INoOpAccountRefresher;", "userStateManager", "Lcom/expedia/account/user/IUserStateManager;", "appTestingStateSource", "Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "webViewHeaderProvider", "Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "endpointProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "systemEventLogger", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "webViewConfirmationUtils", "Lcom/expedia/vm/WebViewConfirmationUtils;", "userLoginStateChangeListener", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "remoteLogger", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "webCheckoutCookieManager", "Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutCookieManager;", "<init>", "(Lcom/expedia/bookings/platformfeatures/user/INoOpAccountRefresher;Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/vm/WebViewConfirmationUtils;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/android/foundation/remotelogger/RemoteLogger;Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutCookieManager;)V", "webCkoViewVM", "Lcom/expedia/shopping/flights/rateDetails/vm/FlightWebCheckoutViewViewModel;", "getWebCkoViewVM", "()Lcom/expedia/shopping/flights/rateDetails/vm/FlightWebCheckoutViewViewModel;", "webCkoViewVM$delegate", "Lkotlin/Lazy;", "getFlightWebCheckoutViewViewModel", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class FlightWebcheckoutFragmentViewModelImpl implements FlightWebcheckoutFragmentViewModel {
    public static final int $stable = 8;

    /* renamed from: webCkoViewVM$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy webCkoViewVM;

    public FlightWebcheckoutFragmentViewModelImpl(@NotNull final INoOpAccountRefresher noOpAccountRefresher, @NotNull final IUserStateManager userStateManager, @NotNull final AppTestingStateSource appTestingStateSource, @NotNull final WebViewHeaderProvider webViewHeaderProvider, @NotNull final StringSource stringSource, @NotNull final EndpointProviderInterface endpointProvider, @NotNull final SystemEventLogger systemEventLogger, @NotNull final WebViewConfirmationUtils webViewConfirmationUtils, @NotNull final UserLoginStateChangeListener userLoginStateChangeListener, @NotNull final RemoteLogger remoteLogger, @NotNull final WebCheckoutCookieManager webCheckoutCookieManager) {
        Intrinsics.checkNotNullParameter(noOpAccountRefresher, "noOpAccountRefresher");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(appTestingStateSource, "appTestingStateSource");
        Intrinsics.checkNotNullParameter(webViewHeaderProvider, "webViewHeaderProvider");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(webViewConfirmationUtils, "webViewConfirmationUtils");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(remoteLogger, "remoteLogger");
        Intrinsics.checkNotNullParameter(webCheckoutCookieManager, "webCheckoutCookieManager");
        this.webCkoViewVM = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.shopping.flights.rateDetails.vm.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightWebcheckoutFragmentViewModelImpl.webCkoViewVM_delegate$lambda$1(noOpAccountRefresher, userStateManager, stringSource, endpointProvider, appTestingStateSource, webViewHeaderProvider, systemEventLogger, webViewConfirmationUtils, userLoginStateChangeListener, remoteLogger, webCheckoutCookieManager);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FlightWebCheckoutViewViewModel webCkoViewVM_delegate$lambda$1(INoOpAccountRefresher iNoOpAccountRefresher, IUserStateManager iUserStateManager, StringSource stringSource, EndpointProviderInterface endpointProviderInterface, AppTestingStateSource appTestingStateSource, WebViewHeaderProvider webViewHeaderProvider, SystemEventLogger systemEventLogger, final WebViewConfirmationUtils webViewConfirmationUtils, UserLoginStateChangeListener userLoginStateChangeListener, RemoteLogger remoteLogger, WebCheckoutCookieManager webCheckoutCookieManager) {
        final FlightWebCheckoutViewViewModel flightWebCheckoutViewViewModel = new FlightWebCheckoutViewViewModel(iNoOpAccountRefresher, iUserStateManager, stringSource, endpointProviderInterface, appTestingStateSource, webViewHeaderProvider, systemEventLogger, webViewConfirmationUtils, userLoginStateChangeListener, remoteLogger, webCheckoutCookieManager);
        flightWebCheckoutViewViewModel.setup();
        flightWebCheckoutViewViewModel.getFetchItinObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.rateDetails.vm.FlightWebcheckoutFragmentViewModelImpl$webCkoViewVM$2$1$1
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                if (webViewConfirmationUtils.getWebConfirmationShown()) {
                    return;
                }
                flightWebCheckoutViewViewModel.getItinCheckoutObservable().onNext(str);
            }
        });
        return flightWebCheckoutViewViewModel;
    }

    @Override // com.expedia.shopping.flights.rateDetails.p142vm.FlightWebcheckoutFragmentViewModel
    @NotNull
    public FlightWebCheckoutViewViewModel getFlightWebCheckoutViewViewModel() {
        return getWebCkoViewVM();
    }

    @NotNull
    public final FlightWebCheckoutViewViewModel getWebCkoViewVM() {
        return (FlightWebCheckoutViewViewModel) this.webCkoViewVM.getValue();
    }
}
