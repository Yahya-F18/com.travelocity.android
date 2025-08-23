package com.expedia.bookings.dagger;

import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.androidcommon.checkout.WebCheckoutCookieManager;
import com.expedia.bookings.androidcommon.checkout.WebViewHeaderProvider;
import com.expedia.bookings.androidcommon.checkout.WebViewViewModel;
import com.expedia.bookings.androidcommon.checkout.WebViewViewModelImpl;
import com.expedia.bookings.androidcommon.dagger.FragmentScope;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.loyalty.LoyaltyPillarUrlProvider;
import com.expedia.bookings.loyalty.LoyaltyPillarUrlProviderImpl;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.p148vm.NoOpWebViewConfirmationUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoyaltyPillarModule.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0007¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/dagger/LoyaltyPillarModule;", "", "<init>", "()V", "provideWebViewViewModel", "Lcom/expedia/bookings/androidcommon/checkout/WebViewViewModel;", "endPointProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "appTestingStateInterface", "Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "webViewHeaderProvider", "Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;", "remoteLogger", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "webCheckoutCookieManager", "Lcom/expedia/bookings/androidcommon/checkout/WebCheckoutCookieManager;", "provideLoyaltyPillarUrlProvider", "Lcom/expedia/bookings/loyalty/LoyaltyPillarUrlProvider;", "impl", "Lcom/expedia/bookings/loyalty/LoyaltyPillarUrlProviderImpl;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LoyaltyPillarModule {
    public static final int $stable = 0;

    @FragmentScope
    @NotNull
    public final LoyaltyPillarUrlProvider provideLoyaltyPillarUrlProvider(@NotNull LoyaltyPillarUrlProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @FragmentScope
    @NotNull
    public final WebViewViewModel provideWebViewViewModel(@NotNull EndpointProviderInterface endPointProvider, @NotNull AppTestingStateSource appTestingStateInterface, @NotNull WebViewHeaderProvider webViewHeaderProvider, @NotNull RemoteLogger remoteLogger, @NotNull WebCheckoutCookieManager webCheckoutCookieManager) {
        Intrinsics.checkNotNullParameter(endPointProvider, "endPointProvider");
        Intrinsics.checkNotNullParameter(appTestingStateInterface, "appTestingStateInterface");
        Intrinsics.checkNotNullParameter(webViewHeaderProvider, "webViewHeaderProvider");
        Intrinsics.checkNotNullParameter(remoteLogger, "remoteLogger");
        Intrinsics.checkNotNullParameter(webCheckoutCookieManager, "webCheckoutCookieManager");
        return new WebViewViewModelImpl(new NoOpWebViewConfirmationUtils(), endPointProvider, appTestingStateInterface, webViewHeaderProvider, remoteLogger, LineOfBusiness.NONE, webCheckoutCookieManager);
    }
}
