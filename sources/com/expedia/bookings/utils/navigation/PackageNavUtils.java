package com.expedia.bookings.utils.navigation;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.C3733c;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.pos.IPointOfSale;
import com.expedia.bookings.data.pos.PointOfSale;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationRouterActivity;
import com.expedia.bookings.packages.activity.PackageActivityV2;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.platformfeatures.utils.ItinConfirmationType;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.WebViewIntentBuilderUtil;
import com.expedia.bookings.webview.WebViewConstants;
import com.expedia.creditcard.application.data.model.CreditCardApplicationEvent;
import com.expedia.legacy.utils.PackagesWebViewNavUtils;
import com.expedia.p147ui.LOBWebViewActivity;
import com.expedia.p147ui.PackagesWebViewActivity;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageNavUtils.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J,\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\rJ\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fJ\"\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\"\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\"\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J2\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J8\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u00122\b\u0010\u001c\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007J\b\u0010\u001d\u001a\u00020\u0018H\u0002J,\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010 \u001a\u00020\u0018H\u0002J4\u0010!\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookings/utils/navigation/PackageNavUtils;", "Lcom/expedia/bookings/utils/navigation/NavUtils;", "Lcom/expedia/legacy/utils/PackagesWebViewNavUtils;", "<init>", "()V", "goToPackages", "", "context", "Landroid/content/Context;", "data", "Landroid/os/Bundle;", "animOptions", "expediaFlags", "", "packageActivityIntent", "Landroid/content/Intent;", "goToPackagesFCWebView", "url", "", CreditCardApplicationEvent.Navigate.WEB_VIEW_TITLE, "goToPackagesHCWebView", "goToPackagesFHCWebView", "goToPSRWebView", "useDefaultTitle", "", "showDarkMode", "goToPackageConfirmation", "bookedTripID", "errorId", "showPackageDisabledMessage", "setupBuilder", "Lcom/expedia/ui/LOBWebViewActivity$IntentBuilder;", "shouldHideWebviewLoader", "goToPackagesPSRWebView", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PackageNavUtils extends NavUtils implements PackagesWebViewNavUtils {
    public static final int $stable = 0;

    @NotNull
    public static final PackageNavUtils INSTANCE = new PackageNavUtils();

    private PackageNavUtils() {
    }

    @JvmStatic
    public static final void goToPackageConfirmation(@NotNull Context context, @NotNull String bookedTripID, String errorId, Bundle animOptions, int expediaFlags) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bookedTripID, "bookedTripID");
        if (INSTANCE.showPackageDisabledMessage()) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) ItinConfirmationRouterActivity.class);
        intent.putExtra("ITIN_CONFIRMATION_TYPE", ItinConfirmationType.BUNDLE);
        intent.putExtra("ITIN_ERROR_ID", errorId);
        intent.putExtra("tripId", bookedTripID);
        BaseNavUtils.startActivity(context, intent, animOptions);
        BaseNavUtils.finishIfFlagged(context, expediaFlags);
    }

    public static /* synthetic */ void goToPackageConfirmation$default(Context context, String str, String str2, Bundle bundle, int i14, int i15, Object obj) {
        if ((i15 & 8) != 0) {
            bundle = null;
        }
        if ((i15 & 16) != 0) {
            i14 = 0;
        }
        goToPackageConfirmation(context, str, str2, bundle, i14);
    }

    public static /* synthetic */ void goToPackages$default(PackageNavUtils packageNavUtils, Context context, Bundle bundle, Bundle bundle2, int i14, int i15, Object obj) {
        if ((i15 & 8) != 0) {
            i14 = 0;
        }
        packageNavUtils.goToPackages(context, bundle, bundle2, i14);
    }

    private final void goToPackagesPSRWebView(Context context, String url, String webViewTitle, boolean useDefaultTitle, boolean showDarkMode) {
        PackagesWebViewActivity.IntentBuilder defaultWebViewIntentProperties = WebViewIntentBuilderUtil.setDefaultWebViewIntentProperties(new PackagesWebViewActivity.IntentBuilder(context));
        defaultWebViewIntentProperties.setUrl(url);
        defaultWebViewIntentProperties.setTitle(webViewTitle);
        defaultWebViewIntentProperties.getIntent().putExtra(WebViewConstants.PACKAGE_SEARCH_RESULTS, true);
        defaultWebViewIntentProperties.getIntent().putExtra(Constants.ARG_USE_WEB_VIEW_TITLE, useDefaultTitle);
        defaultWebViewIntentProperties.setWebPageHeader(true);
        defaultWebViewIntentProperties.setTrackingName("PackageSearch");
        defaultWebViewIntentProperties.setWebPageLoader(true);
        defaultWebViewIntentProperties.setDarkMode(showDarkMode);
        context.startActivity(defaultWebViewIntentProperties.getIntent());
        BaseNavUtils.finishIfFlagged(context, 0);
    }

    public static /* synthetic */ void goToPackagesPSRWebView$default(PackageNavUtils packageNavUtils, Context context, String str, String str2, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            z14 = false;
        }
        packageNavUtils.goToPackagesPSRWebView(context, str, str2, z14, z15);
    }

    private final LOBWebViewActivity.IntentBuilder setupBuilder(Context context, String url, String webViewTitle, boolean shouldHideWebviewLoader) {
        LOBWebViewActivity.IntentBuilder defaultWebViewIntentProperties = WebViewIntentBuilderUtil.setDefaultWebViewIntentProperties(new LOBWebViewActivity.IntentBuilder(context));
        defaultWebViewIntentProperties.setUrl(url);
        defaultWebViewIntentProperties.setTitle(webViewTitle);
        defaultWebViewIntentProperties.setWebPageHeader(true);
        defaultWebViewIntentProperties.setWebPageLoader(shouldHideWebviewLoader);
        return defaultWebViewIntentProperties;
    }

    public static /* synthetic */ LOBWebViewActivity.IntentBuilder setupBuilder$default(PackageNavUtils packageNavUtils, Context context, String str, String str2, boolean z14, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            z14 = true;
        }
        return packageNavUtils.setupBuilder(context, str, str2, z14);
    }

    private final boolean showPackageDisabledMessage() {
        return false;
    }

    @Override // com.expedia.legacy.utils.PackagesWebViewNavUtils
    public void goToPSRWebView(@NotNull Context context, String url, @NotNull String webViewTitle, boolean useDefaultTitle, boolean showDarkMode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(webViewTitle, "webViewTitle");
        goToPackagesPSRWebView(context, url, webViewTitle, useDefaultTitle, showDarkMode);
    }

    public final void goToPackages(@NotNull Context context, Bundle data, Bundle animOptions, int expediaFlags) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (showPackageDisabledMessage()) {
            return;
        }
        IPointOfSale pointOfSale = PointOfSale.getPointOfSale(context);
        LineOfBusiness lineOfBusiness = LineOfBusiness.PACKAGES;
        if (!pointOfSale.supports(lineOfBusiness)) {
            NavUtils.goToLaunchScreen(context, false, lineOfBusiness);
            return;
        }
        BaseNavUtils.sendKillActivityBroadcast(context);
        Intent intent = new Intent(context, (Class<?>) PackageActivityV2.class);
        if (data != null) {
            intent.putExtras(data);
        }
        BaseNavUtils.startActivity(context, intent, animOptions);
        BaseNavUtils.finishIfFlagged(context, expediaFlags);
    }

    @Override // com.expedia.legacy.utils.PackagesWebViewNavUtils
    public void goToPackagesFCWebView(@NotNull Context context, String url, @NotNull String webViewTitle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(webViewTitle, "webViewTitle");
        LOBWebViewActivity.IntentBuilder intentBuilder = setupBuilder$default(this, context, url, webViewTitle, false, 8, null);
        intentBuilder.getIntent().putExtra(WebViewConstants.FLIGHT_CAR, true);
        context.startActivity(intentBuilder.getIntent(), C3733c.m16230a(context, C10001R.anim.slide_up_partially, 0).mo16232c());
        BaseNavUtils.finishIfFlagged(context, 0);
    }

    @Override // com.expedia.legacy.utils.PackagesWebViewNavUtils
    public void goToPackagesFHCWebView(@NotNull Context context, String url, @NotNull String webViewTitle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(webViewTitle, "webViewTitle");
        LOBWebViewActivity.IntentBuilder intentBuilder = setupBuilder$default(this, context, url, webViewTitle, false, 8, null);
        intentBuilder.getIntent().putExtra(WebViewConstants.FLIGHT_HOTEL_CAR, true);
        context.startActivity(intentBuilder.getIntent(), C3733c.m16230a(context, C10001R.anim.slide_up_partially, 0).mo16232c());
        BaseNavUtils.finishIfFlagged(context, 0);
    }

    @Override // com.expedia.legacy.utils.PackagesWebViewNavUtils
    public void goToPackagesHCWebView(@NotNull Context context, String url, @NotNull String webViewTitle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(webViewTitle, "webViewTitle");
        LOBWebViewActivity.IntentBuilder intentBuilder = setupBuilder$default(this, context, url, webViewTitle, false, 8, null);
        intentBuilder.getIntent().putExtra(WebViewConstants.HOTEL_CAR, true);
        context.startActivity(intentBuilder.getIntent(), C3733c.m16230a(context, C10001R.anim.slide_up_partially, 0).mo16232c());
        BaseNavUtils.finishIfFlagged(context, 0);
    }

    public final void goToPackages(@NotNull Context context, @NotNull Intent packageActivityIntent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageActivityIntent, "packageActivityIntent");
        if (showPackageDisabledMessage()) {
            return;
        }
        BaseNavUtils.startActivity(context, packageActivityIntent, null);
    }
}
