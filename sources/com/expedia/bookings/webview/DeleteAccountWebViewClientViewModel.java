package com.expedia.bookings.webview;

import android.app.Activity;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.expedia.account.user.IUserStateManager;
import com.expedia.android.design.extensions.ViewExtensionsKt;
import com.expedia.bookings.activity.WebViewActivity;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.UriProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationLauncher;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.DebugInfoUtilsWrapper;
import com.expedia.bookings.utils.SocialUtilsWrapper;
import com.expedia.bookings.utils.navigation.NavUtils;
import com.expedia.bookings.utils.navigation.NavUtilsWrapper;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.p148vm.WebViewConfirmationUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import tj0.InterfaceC72640c0;

/* compiled from: DeleteAccountWebViewClientViewModel.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b!\u0010 J\u0017\u0010$\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b-\u0010.J!\u0010/\u001a\u0004\u0018\u00010\u001e2\u0006\u0010+\u001a\u00020*2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b/\u00100J\u001f\u00102\u001a\u00020,2\u0006\u0010+\u001a\u00020*2\u0006\u00101\u001a\u00020&H\u0016¢\u0006\u0004\b2\u00103R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00104¨\u00065"}, m122960d2 = {"Lcom/expedia/bookings/webview/DeleteAccountWebViewClientViewModel;", "Lcom/expedia/bookings/webview/BaseWebViewClientViewModelImpl;", "Lcom/expedia/bookings/utils/SocialUtilsWrapper;", "socialUtilsWrapper", "Lcom/expedia/bookings/utils/DebugInfoUtilsWrapper;", "debugInfoUtilsWrapper", "Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;", "navUtilsWrapper", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/vm/WebViewConfirmationUtils;", "webViewConfirmationUtils", "Lcom/expedia/bookings/androidcommon/utils/UriProvider;", "uriProvider", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationLauncher;", "itinConfirmationLauncher", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "productFlavourFeatureConfig", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Ltj0/c0;", "rumTrackerProvider", "<init>", "(Lcom/expedia/bookings/utils/SocialUtilsWrapper;Lcom/expedia/bookings/utils/DebugInfoUtilsWrapper;Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/vm/WebViewConfirmationUtils;Lcom/expedia/bookings/androidcommon/utils/UriProvider;Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationLauncher;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/tnl/TnLEvaluator;Ltj0/c0;)V", "Landroid/app/Activity;", "activity", "", "handleLogoutCase", "(Landroid/app/Activity;)Z", "handleActivityFinish", "Landroid/webkit/WebResourceRequest;", ReqResponseLog.KEY_REQUEST, "shouldLogoutUser", "(Landroid/webkit/WebResourceRequest;)Z", "", "urlString", "shouldCallFinish", "(Ljava/lang/String;)Z", "Landroid/webkit/WebView;", "view", "", "handleDeleteAccountTripFoundClick", "(Landroid/webkit/WebView;)V", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Ljava/lang/Boolean;", "url", "onPageFinished", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "Lcom/expedia/account/user/IUserStateManager;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DeleteAccountWebViewClientViewModel extends BaseWebViewClientViewModelImpl {
    public static final int $stable = 8;

    @NotNull
    private final IUserStateManager userStateManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeleteAccountWebViewClientViewModel(@NotNull SocialUtilsWrapper socialUtilsWrapper, @NotNull DebugInfoUtilsWrapper debugInfoUtilsWrapper, @NotNull NavUtilsWrapper navUtilsWrapper, @NotNull StringSource stringSource, @NotNull WebViewConfirmationUtils webViewConfirmationUtils, @NotNull UriProvider uriProvider, @NotNull ItinConfirmationLauncher itinConfirmationLauncher, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig, @NotNull IUserStateManager userStateManager, @NotNull TnLEvaluator tnLEvaluator, @NotNull InterfaceC72640c0 rumTrackerProvider) {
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
        this.userStateManager = userStateManager;
    }

    private final boolean handleActivityFinish(Activity activity) {
        activity.finish();
        return true;
    }

    private final void handleDeleteAccountTripFoundClick(WebView view) {
        view.loadUrl("javascript:(function(){\n                document.querySelector('#app-layer-delete-account-trip-founded button')?.addEventListener(\"click\",\n                function() {\n                    ANDROID.closeWebView();\n                });\n                })()");
    }

    private final boolean handleLogoutCase(Activity activity) {
        this.userStateManager.signOut("DeleteAccountWebViewClientViewModel handleLogoutCase");
        NavUtils.startActivityForAccount(activity, true);
        return true;
    }

    private final boolean shouldCallFinish(String urlString) {
        return StringsKt.m130301U(urlString, "/account/settings", false, 2, null);
    }

    private final boolean shouldLogoutUser(WebResourceRequest request) {
        return request.getUrl().getPathSegments().isEmpty();
    }

    @Override // com.expedia.bookings.webview.BaseWebViewClientViewModelImpl, com.expedia.bookings.webview.BaseWebViewClientViewModel
    public void onPageFinished(@NotNull WebView view, @NotNull String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        handleDeleteAccountTripFoundClick(view);
        super.onPageFinished(view, url);
    }

    @Override // com.expedia.bookings.webview.BaseWebViewClientViewModelImpl, com.expedia.bookings.webview.BaseWebViewClientViewModel
    public Boolean shouldOverrideUrlLoading(@NotNull WebView view, @NotNull WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(request, "request");
        String string = request.getUrl().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        WebViewActivity webViewActivity = (WebViewActivity) ViewExtensionsKt.getParentActivity(view);
        return webViewActivity == null ? Boolean.FALSE : shouldCallFinish(string) ? Boolean.valueOf(handleActivityFinish(webViewActivity)) : shouldLogoutUser(request) ? Boolean.valueOf(handleLogoutCase(webViewActivity)) : super.shouldOverrideUrlLoading(view, request);
    }
}
