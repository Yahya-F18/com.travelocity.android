package com.expedia.bookings.webview;

import android.app.Activity;
import android.content.DialogInterface;
import android.webkit.WebView;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.UriProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationLauncher;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.tracking.CarWebViewTracking;
import com.expedia.bookings.utils.DebugInfoUtilsWrapper;
import com.expedia.bookings.utils.SocialUtilsWrapper;
import com.expedia.bookings.utils.navigation.NavUtilsWrapper;
import com.expedia.p148vm.WebViewConfirmationUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tj0.InterfaceC72640c0;

/* compiled from: CarWebViewClientViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b#\u0010\"J\u0017\u0010$\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b$\u0010\"J)\u0010,\u001a\u00020+2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010)H\u0014¢\u0006\u0004\b,\u0010-R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010.¨\u0006/"}, m122960d2 = {"Lcom/expedia/bookings/webview/CarWebViewClientViewModel;", "Lcom/expedia/bookings/webview/BaseWebViewClientViewModelImpl;", "Lcom/expedia/bookings/utils/SocialUtilsWrapper;", "socialUtilsWrapper", "Lcom/expedia/bookings/utils/DebugInfoUtilsWrapper;", "debugInfoUtilsWrapper", "Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;", "navUtilsWrapper", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/vm/WebViewConfirmationUtils;", "webViewConfirmationUtils", "Lcom/expedia/bookings/androidcommon/utils/UriProvider;", "uriProvider", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationLauncher;", "itinConfirmationLauncher", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "productFlavourFeatureConfig", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Ltj0/c0;", "rumTrackerProvider", "Lcom/expedia/bookings/tracking/CarWebViewTracking;", "carWebViewTracking", "<init>", "(Lcom/expedia/bookings/utils/SocialUtilsWrapper;Lcom/expedia/bookings/utils/DebugInfoUtilsWrapper;Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/vm/WebViewConfirmationUtils;Lcom/expedia/bookings/androidcommon/utils/UriProvider;Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationLauncher;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/tnl/TnLEvaluator;Ltj0/c0;Lcom/expedia/bookings/tracking/CarWebViewTracking;)V", "Landroid/app/Activity;", "activity", "", "handleShouldOverrideSignInUrl", "(Landroid/app/Activity;)Z", "handleShouldOverrideCreateAccountUrl", "handleShouldOverrideLogoutUrl", "Landroid/content/DialogInterface;", "dialog", "Landroid/webkit/WebView;", "view", "", "retryUrl", "", "errorDialogRetryClick", "(Landroid/content/DialogInterface;Landroid/webkit/WebView;Ljava/lang/String;)V", "Lcom/expedia/bookings/tracking/CarWebViewTracking;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarWebViewClientViewModel extends BaseWebViewClientViewModelImpl {
    public static final int $stable = 0;

    @NotNull
    private final CarWebViewTracking carWebViewTracking;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarWebViewClientViewModel(@NotNull SocialUtilsWrapper socialUtilsWrapper, @NotNull DebugInfoUtilsWrapper debugInfoUtilsWrapper, @NotNull NavUtilsWrapper navUtilsWrapper, @NotNull StringSource stringSource, @NotNull WebViewConfirmationUtils webViewConfirmationUtils, @NotNull UriProvider uriProvider, @NotNull ItinConfirmationLauncher itinConfirmationLauncher, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig, @NotNull IUserStateManager userStateManager, @NotNull TnLEvaluator tnLEvaluator, @NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull CarWebViewTracking carWebViewTracking) {
        super(socialUtilsWrapper, debugInfoUtilsWrapper, navUtilsWrapper, stringSource, webViewConfirmationUtils, uriProvider, itinConfirmationLauncher, pointOfSaleSource, productFlavourFeatureConfig, userStateManager, tnLEvaluator, rumTrackerProvider);
        Intrinsics.checkNotNullParameter(socialUtilsWrapper, "socialUtilsWrapper");
        Intrinsics.checkNotNullParameter(debugInfoUtilsWrapper, "debugInfoUtilsWrapper");
        Intrinsics.checkNotNullParameter(navUtilsWrapper, "navUtilsWrapper");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(webViewConfirmationUtils, "webViewConfirmationUtils");
        Intrinsics.checkNotNullParameter(uriProvider, "uriProvider");
        Intrinsics.checkNotNullParameter(itinConfirmationLauncher, "itinConfirmationLauncher");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        Intrinsics.checkNotNullParameter(carWebViewTracking, "carWebViewTracking");
        this.carWebViewTracking = carWebViewTracking;
    }

    @Override // com.expedia.bookings.webview.BaseWebViewClientViewModelImpl
    public void errorDialogRetryClick(@NotNull DialogInterface dialog, @NotNull WebView view, String retryUrl) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(view, "view");
        this.carWebViewTracking.trackAppCarWebViewRetry();
        super.errorDialogRetryClick(dialog, view, retryUrl);
    }

    @Override // com.expedia.bookings.webview.BaseWebViewClientViewModelImpl
    public boolean handleShouldOverrideCreateAccountUrl(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.carWebViewTracking.trackAppCarWebViewSignIn();
        return super.handleShouldOverrideCreateAccountUrl(activity);
    }

    @Override // com.expedia.bookings.webview.BaseWebViewClientViewModelImpl
    public boolean handleShouldOverrideLogoutUrl(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.carWebViewTracking.trackAppCarWebViewLogOut();
        return super.handleShouldOverrideLogoutUrl(activity);
    }

    @Override // com.expedia.bookings.webview.BaseWebViewClientViewModelImpl
    public boolean handleShouldOverrideSignInUrl(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.carWebViewTracking.trackAppCarWebViewSignIn();
        return super.handleShouldOverrideSignInUrl(activity);
    }
}
