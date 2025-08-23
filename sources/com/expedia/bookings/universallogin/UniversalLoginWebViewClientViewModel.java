package com.expedia.bookings.universallogin;

import android.content.Intent;
import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import com.expedia.account.user.IUserStateManager;
import com.expedia.android.design.extensions.ViewExtensionsKt;
import com.expedia.bookings.activity.WebViewActivity;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.extensions.BoolExtensionsKt;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.UriProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationLauncher;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.DebugInfoUtilsWrapper;
import com.expedia.bookings.utils.SocialUtilsWrapper;
import com.expedia.bookings.utils.navigation.NavUtilsWrapper;
import com.expedia.bookings.webview.BaseWebViewClientViewModelImpl;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.p148vm.WebViewConfirmationUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import tj0.InterfaceC72640c0;

/* compiled from: UniversalLoginWebViewClientViewModel.kt */
@Metadata(m122959d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001,Bi\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b$\u0010%J!\u0010*\u001a\u0004\u0018\u00010\u001e2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+¨\u0006-"}, m122960d2 = {"Lcom/expedia/bookings/universallogin/UniversalLoginWebViewClientViewModel;", "Lcom/expedia/bookings/webview/BaseWebViewClientViewModelImpl;", "Lcom/expedia/bookings/utils/SocialUtilsWrapper;", "socialUtilsWrapper", "Lcom/expedia/bookings/utils/DebugInfoUtilsWrapper;", "debugInfoUtilsWrapper", "Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;", "navUtilsWrapper", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/vm/WebViewConfirmationUtils;", "webViewConfirmationUtils", "Lcom/expedia/bookings/androidcommon/utils/UriProvider;", "uriProvider", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationLauncher;", "itinConfirmationLauncher", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "productFlavourFeatureConfig", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Ltj0/c0;", "rumTrackerProvider", "<init>", "(Lcom/expedia/bookings/utils/SocialUtilsWrapper;Lcom/expedia/bookings/utils/DebugInfoUtilsWrapper;Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/vm/WebViewConfirmationUtils;Lcom/expedia/bookings/androidcommon/utils/UriProvider;Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationLauncher;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/tnl/TnLEvaluator;Ltj0/c0;)V", "Landroid/net/Uri;", "uri", "", "shouldInterceptOidcAuthenticateCallback", "(Landroid/net/Uri;)Z", "Lcom/expedia/bookings/activity/WebViewActivity;", "activity", "", "handleOidcAuthenticateCallback", "(Lcom/expedia/bookings/activity/WebViewActivity;Landroid/net/Uri;)V", "Landroid/webkit/WebView;", "view", "Landroid/webkit/WebResourceRequest;", ReqResponseLog.KEY_REQUEST, "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Ljava/lang/Boolean;", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class UniversalLoginWebViewClientViewModel extends BaseWebViewClientViewModelImpl {
    public static final int $stable = 0;

    @NotNull
    public static final String PARAM_KEY_CODE = "code";

    @NotNull
    public static final String PARAM_KEY_ERROR = "error";

    @NotNull
    public static final String PARAM_KEY_ERROR_DESCRIPTION = "error_description";

    @NotNull
    public static final String PARAM_KEY_LOGIN_TYPE = "login_type";

    @NotNull
    public static final String PARAM_KEY_STATE = "state";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UniversalLoginWebViewClientViewModel(@NotNull SocialUtilsWrapper socialUtilsWrapper, @NotNull DebugInfoUtilsWrapper debugInfoUtilsWrapper, @NotNull NavUtilsWrapper navUtilsWrapper, @NotNull StringSource stringSource, @NotNull WebViewConfirmationUtils webViewConfirmationUtils, @NotNull UriProvider uriProvider, @NotNull ItinConfirmationLauncher itinConfirmationLauncher, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig, @NotNull IUserStateManager userStateManager, @NotNull TnLEvaluator tnLEvaluator, @NotNull InterfaceC72640c0 rumTrackerProvider) {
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
    }

    private final void handleOidcAuthenticateCallback(WebViewActivity activity, Uri uri) {
        String queryParameter = uri.getQueryParameter(PARAM_KEY_CODE);
        String queryParameter2 = uri.getQueryParameter("state");
        String queryParameter3 = uri.getQueryParameter("error");
        String queryParameter4 = uri.getQueryParameter("error_description");
        String queryParameter5 = uri.getQueryParameter(PARAM_KEY_LOGIN_TYPE);
        Intent intent = new Intent();
        intent.putExtra(PARAM_KEY_CODE, queryParameter);
        intent.putExtra("state", queryParameter2);
        intent.putExtra(PARAM_KEY_LOGIN_TYPE, queryParameter5);
        if (queryParameter3 != null) {
            intent.putExtra("error", queryParameter3);
            intent.putExtra("error_description", queryParameter4);
        }
        Unit unit = Unit.f159932a;
        activity.setResult(-1, intent);
        activity.finish();
    }

    private final boolean shouldInterceptOidcAuthenticateCallback(Uri uri) {
        String path = uri.getPath();
        return BoolExtensionsKt.orFalse(path != null ? Boolean.valueOf(StringsKt.m130301U(path, "/user/oidc/authenticate", false, 2, null)) : null);
    }

    @Override // com.expedia.bookings.webview.BaseWebViewClientViewModelImpl, com.expedia.bookings.webview.BaseWebViewClientViewModel
    public Boolean shouldOverrideUrlLoading(@NotNull WebView view, @NotNull WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(request, "request");
        Uri url = request.getUrl();
        FragmentActivity parentActivity = ViewExtensionsKt.getParentActivity(view);
        WebViewActivity webViewActivity = parentActivity instanceof WebViewActivity ? (WebViewActivity) parentActivity : null;
        if (webViewActivity == null) {
            return Boolean.FALSE;
        }
        Intrinsics.m123812g(url);
        if (!shouldInterceptOidcAuthenticateCallback(url)) {
            return super.shouldOverrideUrlLoading(view, request);
        }
        handleOidcAuthenticateCallback(webViewActivity, url);
        return Boolean.TRUE;
    }
}
