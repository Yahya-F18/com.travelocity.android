package com.expedia.shoppingnavigation.navigation;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.expedia.bookings.androidcommon.action.NavigateToURLAction;
import com.expedia.bookings.androidcommon.searchentry.GlobalNavActionHandler;
import com.expedia.bookings.androidcommon.signin.AccountTab;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.signin.SignInOptions;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.data.Codes;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.utils.Constants;
import com.expedia.navigation.ShoppingNavAction;
import com.expedia.shoppingnavigation.ShoppingNavigationActivity;
import com.expedia.utils.SystemLoggerUtilsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingActionRouter.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014J\u0016\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0016J\u001e\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\u000fJ6\u0010\u001b\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u001fJ\u001e\u0010#\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011J\u001e\u0010%\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011J\f\u0010&\u001a\u00020\u001f*\u00020\u0011H\u0002J\f\u0010'\u001a\u00020\u001f*\u00020\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, m122960d2 = {"Lcom/expedia/shoppingnavigation/navigation/ShoppingActionRouter;", "", "lob", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "navActionHandler", "Lcom/expedia/bookings/androidcommon/searchentry/GlobalNavActionHandler;", "systemLogger", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "egWebViewLauncher", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "<init>", "(Lcom/expedia/bookings/platformfeatures/LineOfBusiness;Lcom/expedia/bookings/androidcommon/searchentry/GlobalNavActionHandler;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;)V", "handleLinkAction", "", "context", "Landroid/content/Context;", "url", "", "handleNavigateToProductDetailsFromPDP", "shoppingNavAction", "Lcom/expedia/navigation/ShoppingNavAction$NavigateToProductDetailsFromPDP;", "handleNavigateToCheckout", "Lcom/expedia/navigation/ShoppingNavAction$NavigateToCheckout;", "handleNavigationToSignIn", "Lcom/expedia/navigation/ShoppingNavAction$NavigateToSignInSignUp;", "signInLauncher", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "handleNavigationToDeeplink", "uri", "Landroid/net/Uri;", "shouldPlayAnimation", "", Constants.OPEN_LAUNCH_SCREEN_ON_BACK, Constants.SAVE_PREVIOUS_HOTEL_PAGE, "isInternalDeepLink", "handleNavigationToMerchWebView", "title", "handleNavigationToWebViewWithStringTitle", "containsSignIn", "containsCreateAccount", "Companion", "shopping-navigation_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ShoppingActionRouter {

    @NotNull
    private static final String DEEPLINK_ROUTING_ACTIVITY_CLASS_PATH = "com.expedia.bookings.activity.DeepLinkRouterActivity";

    @NotNull
    private static final String HOTEL_ACTIVITY_CLASS_PATH = "com.expedia.hotels.main.HotelActivity";

    @NotNull
    private final EGWebViewLauncher egWebViewLauncher;

    @NotNull
    private final LineOfBusiness lob;

    @NotNull
    private final GlobalNavActionHandler navActionHandler;

    @NotNull
    private final SystemEventLogger systemLogger;
    public static final int $stable = 8;

    public ShoppingActionRouter(@NotNull LineOfBusiness lob, @NotNull GlobalNavActionHandler navActionHandler, @NotNull SystemEventLogger systemLogger, @NotNull EGWebViewLauncher egWebViewLauncher) {
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(navActionHandler, "navActionHandler");
        Intrinsics.checkNotNullParameter(systemLogger, "systemLogger");
        Intrinsics.checkNotNullParameter(egWebViewLauncher, "egWebViewLauncher");
        this.lob = lob;
        this.navActionHandler = navActionHandler;
        this.systemLogger = systemLogger;
        this.egWebViewLauncher = egWebViewLauncher;
    }

    private final boolean containsCreateAccount(String str) {
        return StringsKt.m130297S(str, "/signup", true) || StringsKt.m130297S(str, "/createaccount", true);
    }

    private final boolean containsSignIn(String str) {
        return StringsKt.m130297S(str, "/signin", true) || StringsKt.m130297S(str, "/login", true);
    }

    public final void handleLinkAction(@NotNull Context context, @NotNull String url) {
        String str;
        IllegalArgumentException illegalArgumentException;
        ActivityNotFoundException activityNotFoundException;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            str = null;
            if (StringsKt.m130301U(url, "tel:", false, 2, null)) {
                try {
                    Intent data = new Intent("android.intent.action.DIAL").setData(Uri.parse(url));
                    Intrinsics.checkNotNullExpressionValue(data, "setData(...)");
                    context.startActivity(data);
                    return;
                } catch (ActivityNotFoundException e14) {
                    activityNotFoundException = e14;
                    str = url;
                    SystemLoggerUtilsKt.logDeepLinkFailure(this.systemLogger, this.lob.name(), str, String.valueOf(activityNotFoundException.getMessage()));
                } catch (IllegalArgumentException e15) {
                    illegalArgumentException = e15;
                    str = url;
                    SystemLoggerUtilsKt.logDeepLinkFailure(this.systemLogger, this.lob.name(), str, String.valueOf(illegalArgumentException.getMessage()));
                }
            }
            try {
                if (C41405k.m130413P(url, "http:", false, 2, null) || C41405k.m130413P(url, "https:", false, 2, null)) {
                    this.navActionHandler.handleGlobalNavAction(new NavigateToURLAction(this.lob, url), context);
                } else {
                    SystemLoggerUtilsKt.logDeepLinkFailure$default(this.systemLogger, this.lob.name(), url, null, 8, null);
                }
            } catch (ActivityNotFoundException e16) {
                e = e16;
                activityNotFoundException = e;
                SystemLoggerUtilsKt.logDeepLinkFailure(this.systemLogger, this.lob.name(), str, String.valueOf(activityNotFoundException.getMessage()));
            } catch (IllegalArgumentException e17) {
                e = e17;
                illegalArgumentException = e;
                SystemLoggerUtilsKt.logDeepLinkFailure(this.systemLogger, this.lob.name(), str, String.valueOf(illegalArgumentException.getMessage()));
            }
        } catch (ActivityNotFoundException e18) {
            e = e18;
            str = url;
        } catch (IllegalArgumentException e19) {
            e = e19;
            str = url;
        }
    }

    public final void handleNavigateToCheckout(@NotNull Context context, @NotNull ShoppingNavAction.NavigateToCheckout shoppingNavAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shoppingNavAction, "shoppingNavAction");
        Intent intent = new Intent();
        intent.setClassName(context, HOTEL_ACTIVITY_CLASS_PATH);
        intent.putExtra(Codes.NAVIGATE_TO_CHECKOUT_DATA, shoppingNavAction.getLodgingNavigateToCheckoutData());
        intent.putExtra(Codes.LIMIT_HOTEL_COMPONENT_RECREATION_CONTAINER, true);
        context.startActivity(intent);
    }

    public final void handleNavigateToProductDetailsFromPDP(@NotNull Context context, @NotNull ShoppingNavAction.NavigateToProductDetailsFromPDP shoppingNavAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shoppingNavAction, "shoppingNavAction");
        Intent intent = new Intent();
        intent.setClass(context, ShoppingNavigationActivity.class);
        intent.putExtra(ShoppingNavigationActivity.PRODUCT_GRAPH_SHOPPING_KEY_DEEPLINK, shoppingNavAction.getUrl());
        intent.putExtra(ShoppingNavigationActivity.PRODUCT_GRAPH_SHOPPING_KEY_IMAGE_URL, shoppingNavAction.getImageUrl());
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    public final void handleNavigationToDeeplink(@NotNull Context context, @NotNull Uri uri, boolean shouldPlayAnimation, boolean openLaunchScreenOnBack, boolean savePreviousHotelPage, boolean isInternalDeepLink) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intent intent = new Intent();
        intent.setClassName(context, DEEPLINK_ROUTING_ACTIVITY_CLASS_PATH);
        intent.putExtra("shouldPlayAnimation", shouldPlayAnimation);
        intent.putExtra(Constants.OPEN_LAUNCH_SCREEN_ON_BACK, openLaunchScreenOnBack);
        intent.putExtra(Constants.SAVE_PREVIOUS_HOTEL_PAGE, savePreviousHotelPage);
        intent.putExtra("isInternalDeepLink", isInternalDeepLink);
        intent.setData(uri);
        context.startActivity(intent);
    }

    public final void handleNavigationToMerchWebView(@NotNull Context context, @NotNull String title, @NotNull String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(url, "url");
        this.egWebViewLauncher.launchMerchWebViewWithInterceptor(context, title, url);
    }

    public final void handleNavigationToSignIn(@NotNull ShoppingNavAction.NavigateToSignInSignUp shoppingNavAction, @NotNull SignInLauncher signInLauncher, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(shoppingNavAction, "shoppingNavAction");
        Intrinsics.checkNotNullParameter(signInLauncher, "signInLauncher");
        Intrinsics.checkNotNullParameter(context, "context");
        String uri = shoppingNavAction.getUri();
        AccountTab accountTab = containsSignIn(uri) ? AccountTab.SIGN_IN : containsCreateAccount(uri) ? AccountTab.CREATE_ACCOUNT : null;
        if (accountTab != null) {
            signInLauncher.goToSignIn(context, new SignInOptions(false, false, accountTab, false, null, null, 48, null));
        }
    }

    public final void handleNavigationToWebViewWithStringTitle(@NotNull Context context, @NotNull String title, @NotNull String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(url, "url");
        EGWebViewLauncher.DefaultImpls.launchWebViewActivityWithStringTitle$default(this.egWebViewLauncher, context, title, url, null, false, false, false, false, false, false, 1008, null);
    }
}
