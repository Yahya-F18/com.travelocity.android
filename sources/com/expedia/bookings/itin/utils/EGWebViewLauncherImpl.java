package com.expedia.bookings.itin.utils;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.app.C3733c;
import com.expedia.android.design.extensions.ContextExtensionsKt;
import com.expedia.bookings.activity.DeepLinkWebViewActivity;
import com.expedia.bookings.activity.WebViewActivity;
import com.expedia.bookings.activity.WebViewActivityWithToolbar;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGWebViewLauncherImpl.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003JJ\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0016JZ\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000eH\u0016J:\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0016J\"\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\"\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\"\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016JB\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000eH\u0016J:\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002J^\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0014\u001a\u00020\u000e2\b\b\u0002\u0010\u0015\u001a\u00020\u000eH\u0002J\u0018\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u001dH\u0002JB\u0010!\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000eH\u0002J\"\u0010\"\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\"\u0010#\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\"\u0010$\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/EGWebViewLauncherImpl;", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "<init>", "()V", "launchWebViewActivity", "", "context", "Landroid/content/Context;", "titleResId", "", "url", "", "anchor", "scrapeTitle", "", "isGuest", "isDomEnabled", "useWideViewPort", "launchWebViewActivityWithStringTitle", "title", "shouldHideWebViewToolbar", "shouldHideWebViewLoader", "launchWebViewSharableActivity", "launchMerchWebView", "launchMerchWebViewWithInterceptor", "launchOnboardingStaticWebView", "launchWebViewWithoutToolbarActivity", "hideToolbar", "buildSharableWebViewIntent", "Landroid/content/Intent;", "buildWebViewIntent", "startActivityWithDefaultAnimation", CancelUrlParams.intent, "buildWebViewWithoutToolbarIntent", "buildMerchWebViewIntent", "buildWebViewIntentWithCloseInterceptor", "buildStaticWebView", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class EGWebViewLauncherImpl implements EGWebViewLauncher {
    public static final int $stable = 0;

    private final Intent buildMerchWebViewIntent(Context context, String title, String url) {
        Intent intent = new WebViewActivity.IntentBuilder(context).setUrl(url).setTitle(title).setHandleBack(true).setRetryOnFailure(true).getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        return intent;
    }

    private final Intent buildSharableWebViewIntent(Context context, String title, String url, String anchor, boolean isGuest, boolean isDomEnabled) {
        if (isGuest) {
            return new Intent("android.intent.action.VIEW", Uri.parse(url));
        }
        WebViewActivityWithToolbar.IntentBuilder intentBuilder = new WebViewActivityWithToolbar.IntentBuilder(context);
        if (anchor != null) {
            intentBuilder.setUrlWithAnchor(url, anchor);
        } else {
            intentBuilder.setUrl(url);
        }
        intentBuilder.setTitle(title);
        intentBuilder.setAllowMobileRedirects(false);
        intentBuilder.setItinRefreshOnExit();
        intentBuilder.setDomStorage(isDomEnabled);
        Intent intent = intentBuilder.getIntent();
        Intrinsics.m123812g(intent);
        return intent;
    }

    private final Intent buildStaticWebView(Context context, String title, String url) {
        Intent intent = new DeepLinkWebViewActivity.StaticWebViewIntentBuilder(context).setUrl(url).setTitle(title).setHandleBack(true).setRetryOnFailure(true).getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        return intent;
    }

    private final Intent buildWebViewIntent(Context context, String title, String url, String anchor, boolean scrapeTitle, boolean isGuest, boolean isDomEnabled, boolean useWideViewPort, boolean shouldHideWebViewToolbar, boolean shouldHideWebViewLoader) {
        if (isGuest) {
            return new Intent("android.intent.action.VIEW", Uri.parse(url));
        }
        WebViewActivity.IntentBuilder intentBuilder = new WebViewActivity.IntentBuilder(context);
        if (anchor != null) {
            intentBuilder.setUrlWithAnchor(url, anchor);
        } else {
            intentBuilder.setUrl(url);
        }
        intentBuilder.setTitle(title);
        intentBuilder.setUitkWebPageHeader(shouldHideWebViewToolbar);
        intentBuilder.setAllowMobileRedirects(false);
        intentBuilder.setOriginalWebViewTitle(Boolean.valueOf(scrapeTitle));
        intentBuilder.setItinRefreshOnExit();
        intentBuilder.setDomStorage(isDomEnabled);
        intentBuilder.setUseWideViewPort(useWideViewPort);
        intentBuilder.setWebPageLoader(shouldHideWebViewLoader);
        Intent intent = intentBuilder.getIntent();
        Intrinsics.m123812g(intent);
        return intent;
    }

    public static /* synthetic */ Intent buildWebViewIntent$default(EGWebViewLauncherImpl eGWebViewLauncherImpl, Context context, String str, String str2, String str3, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, int i14, Object obj) {
        if ((i14 & 256) != 0) {
            z18 = false;
        }
        if ((i14 & 512) != 0) {
            z19 = false;
        }
        return eGWebViewLauncherImpl.buildWebViewIntent(context, str, str2, str3, z14, z15, z16, z17, z18, z19);
    }

    private final Intent buildWebViewIntentWithCloseInterceptor(Context context, String title, String url) {
        Intent intent = new DeepLinkWebViewActivity.WebViewIntentBuilderWithCloseAfterIntercept(context).setUrl(url).setTitle(title).setHandleBack(true).setRetryOnFailure(true).getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        return intent;
    }

    private final Intent buildWebViewWithoutToolbarIntent(Context context, String url, String anchor, boolean isGuest, boolean isDomEnabled, boolean useWideViewPort, boolean hideToolbar) {
        if (isGuest) {
            return new Intent("android.intent.action.VIEW", Uri.parse(url));
        }
        WebViewActivity.IntentBuilder intentBuilder = new WebViewActivity.IntentBuilder(context);
        if (anchor != null) {
            intentBuilder.setUrlWithAnchor(url, anchor);
        } else {
            intentBuilder.setUrl(url);
        }
        intentBuilder.setAllowMobileRedirects(false);
        intentBuilder.setItinRefreshOnExit();
        intentBuilder.setDomStorage(isDomEnabled);
        intentBuilder.setUseWideViewPort(useWideViewPort);
        intentBuilder.setHideToolbar(hideToolbar);
        Intent intent = intentBuilder.getIntent();
        Intrinsics.m123812g(intent);
        return intent;
    }

    private final void startActivityWithDefaultAnimation(Context context, Intent intent) {
        ContextExtensionsKt.getParentActivity(context).startActivity(intent, C3733c.m16230a(context, C10001R.anim.app_shell_slide_in_right, C10001R.anim.app_shell_slide_out_right).mo16232c());
    }

    @Override // com.expedia.bookings.androidcommon.utils.EGWebViewLauncher
    public void launchMerchWebView(@NotNull Context context, @NotNull String title, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        startActivityWithDefaultAnimation(context, buildMerchWebViewIntent(context, title, url));
    }

    @Override // com.expedia.bookings.androidcommon.utils.EGWebViewLauncher
    public void launchMerchWebViewWithInterceptor(@NotNull Context context, @NotNull String title, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        startActivityWithDefaultAnimation(context, buildWebViewIntentWithCloseInterceptor(context, title, url));
    }

    @Override // com.expedia.bookings.androidcommon.utils.EGWebViewLauncher
    public void launchOnboardingStaticWebView(@NotNull Context context, @NotNull String title, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        startActivityWithDefaultAnimation(context, buildStaticWebView(context, title, url));
    }

    @Override // com.expedia.bookings.androidcommon.utils.EGWebViewLauncher
    public void launchWebViewActivity(@NotNull Context context, int titleResId, @NotNull String url, String anchor, boolean scrapeTitle, boolean isGuest, boolean isDomEnabled, boolean useWideViewPort) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        String string = context.getString(titleResId);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        EGWebViewLauncher.DefaultImpls.launchWebViewActivityWithStringTitle$default(this, context, string, url, anchor, scrapeTitle, isGuest, isDomEnabled, useWideViewPort, false, false, 768, null);
    }

    @Override // com.expedia.bookings.androidcommon.utils.EGWebViewLauncher
    public void launchWebViewActivityWithStringTitle(@NotNull Context context, @NotNull String title, @NotNull String url, String anchor, boolean scrapeTitle, boolean isGuest, boolean isDomEnabled, boolean useWideViewPort, boolean shouldHideWebViewToolbar, boolean shouldHideWebViewLoader) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(url, "url");
        startActivityWithDefaultAnimation(context, buildWebViewIntent(context, title, url, anchor, scrapeTitle, isGuest, isDomEnabled, useWideViewPort, shouldHideWebViewToolbar, shouldHideWebViewLoader));
    }

    @Override // com.expedia.bookings.androidcommon.utils.EGWebViewLauncher
    public void launchWebViewSharableActivity(@NotNull Context context, @NotNull String title, @NotNull String url, String anchor, boolean isGuest, boolean isDomEnabled) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(url, "url");
        startActivityWithDefaultAnimation(context, buildSharableWebViewIntent(context, title, url, anchor, isGuest, isDomEnabled));
    }

    @Override // com.expedia.bookings.androidcommon.utils.EGWebViewLauncher
    public void launchWebViewWithoutToolbarActivity(@NotNull Context context, @NotNull String url, String anchor, boolean isGuest, boolean isDomEnabled, boolean useWideViewPort, boolean hideToolbar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        startActivityWithDefaultAnimation(context, buildWebViewWithoutToolbarIntent(context, url, anchor, isGuest, isDomEnabled, useWideViewPort, hideToolbar));
    }
}
