package com.expedia.bookings.itin.utils;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.utils.ChatBotWebViewLauncher;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.androidcommon.utils.WebViewLauncher;
import com.expedia.bookings.car.utils.CarsIntentProvider;
import com.expedia.bookings.utils.IToaster;
import com.expedia.bookings.utils.intent.IntentFactory;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WebViewLauncherImpl.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B;\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ2\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0016JB\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u0019H\u0016JJ\u0010 \u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u0019H\u0016J\u0010\u0010\"\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J:\u0010#\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010$\u001a\u00020\u0019H\u0016J\u0010\u0010%\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J \u0010&\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u00152\u0006\u0010(\u001a\u00020\u0015H\u0016J\u001a\u0010)\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/WebViewLauncherImpl;", "Lcom/expedia/bookings/androidcommon/utils/WebViewLauncher;", "context", "Landroid/content/Context;", "egWebViewLauncher", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "chatBotWebViewLauncher", "Lcom/expedia/bookings/androidcommon/utils/ChatBotWebViewLauncher;", "carsIntentProvider", "Lcom/expedia/bookings/car/utils/CarsIntentProvider;", "intentFactory", "Lcom/expedia/bookings/utils/intent/IntentFactory;", "toaster", "Lcom/expedia/bookings/utils/IToaster;", "<init>", "(Landroid/content/Context;Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;Lcom/expedia/bookings/androidcommon/utils/ChatBotWebViewLauncher;Lcom/expedia/bookings/car/utils/CarsIntentProvider;Lcom/expedia/bookings/utils/intent/IntentFactory;Lcom/expedia/bookings/utils/IToaster;)V", "getContext", "()Landroid/content/Context;", "launchWebViewSharableActivity", "", "title", "", "url", "anchor", "isGuest", "", "isDomEnabled", "launchWebViewActivity", "titleResId", "", "scrapeTitle", "useWideViewPort", "launchWebViewActivityWithStringTitle", "shouldHideWebViewLoader", "launchBrowserWithURL", "launchWebViewWithoutToolbarActivity", "hideToolbar", "launchCarWebViewActivity", "launchChatBotWebView", "pageName", "trackingPageName", "launchMerchWebView", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class WebViewLauncherImpl implements WebViewLauncher {
    public static final int $stable = 8;

    @NotNull
    private final CarsIntentProvider carsIntentProvider;

    @NotNull
    private final ChatBotWebViewLauncher chatBotWebViewLauncher;

    @NotNull
    private final Context context;

    @NotNull
    private final EGWebViewLauncher egWebViewLauncher;

    @NotNull
    private final IntentFactory intentFactory;

    @NotNull
    private final IToaster toaster;

    public WebViewLauncherImpl(@NotNull Context context, @NotNull EGWebViewLauncher egWebViewLauncher, @NotNull ChatBotWebViewLauncher chatBotWebViewLauncher, @NotNull CarsIntentProvider carsIntentProvider, @NotNull IntentFactory intentFactory, @NotNull IToaster toaster) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(egWebViewLauncher, "egWebViewLauncher");
        Intrinsics.checkNotNullParameter(chatBotWebViewLauncher, "chatBotWebViewLauncher");
        Intrinsics.checkNotNullParameter(carsIntentProvider, "carsIntentProvider");
        Intrinsics.checkNotNullParameter(intentFactory, "intentFactory");
        Intrinsics.checkNotNullParameter(toaster, "toaster");
        this.context = context;
        this.egWebViewLauncher = egWebViewLauncher;
        this.chatBotWebViewLauncher = chatBotWebViewLauncher;
        this.carsIntentProvider = carsIntentProvider;
        this.intentFactory = intentFactory;
        this.toaster = toaster;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Override // com.expedia.bookings.androidcommon.utils.WebViewLauncher
    public void launchBrowserWithURL(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intent intentCreateIntent = this.intentFactory.createIntent("android.intent.action.VIEW", url);
        if (intentCreateIntent.resolveActivity(this.context.getPackageManager()) == null) {
            this.toaster.toast(C9869R.string.trip_folder_find_trip_no_app_available_toast);
        } else {
            intentCreateIntent.putExtra("shouldPlayAnimation", false);
            this.context.startActivity(intentCreateIntent);
        }
    }

    @Override // com.expedia.bookings.androidcommon.utils.WebViewLauncher
    public void launchCarWebViewActivity(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Context context = this.context;
        context.startActivity(this.carsIntentProvider.getSearchResultIntent(context, url));
    }

    @Override // com.expedia.bookings.androidcommon.utils.WebViewLauncher
    public void launchChatBotWebView(@NotNull String url, @NotNull String pageName, @NotNull String trackingPageName) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(trackingPageName, "trackingPageName");
        ChatBotWebViewLauncher chatBotWebViewLauncher = this.chatBotWebViewLauncher;
        Context context = this.context;
        Intrinsics.m123813h(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        chatBotWebViewLauncher.launchChatBotWebView((FragmentActivity) context, url, " ", pageName, trackingPageName);
    }

    @Override // com.expedia.bookings.androidcommon.utils.WebViewLauncher
    public void launchMerchWebView(@NotNull String title, String url) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.egWebViewLauncher.launchMerchWebView(this.context, title, url);
    }

    @Override // com.expedia.bookings.androidcommon.utils.WebViewLauncher
    public void launchWebViewActivity(int titleResId, @NotNull String url, String anchor, boolean scrapeTitle, boolean isGuest, boolean isDomEnabled, boolean useWideViewPort) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.egWebViewLauncher.launchWebViewActivity(this.context, titleResId, url, anchor, scrapeTitle, isGuest, isDomEnabled, useWideViewPort);
    }

    @Override // com.expedia.bookings.androidcommon.utils.WebViewLauncher
    public void launchWebViewActivityWithStringTitle(@NotNull String title, @NotNull String url, String anchor, boolean scrapeTitle, boolean isGuest, boolean isDomEnabled, boolean useWideViewPort, boolean shouldHideWebViewLoader) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(url, "url");
        EGWebViewLauncher.DefaultImpls.launchWebViewActivityWithStringTitle$default(this.egWebViewLauncher, this.context, title, url, anchor, scrapeTitle, isGuest, isDomEnabled, useWideViewPort, false, shouldHideWebViewLoader, 256, null);
    }

    @Override // com.expedia.bookings.androidcommon.utils.WebViewLauncher
    public void launchWebViewSharableActivity(@NotNull String title, @NotNull String url, String anchor, boolean isGuest, boolean isDomEnabled) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(url, "url");
        this.egWebViewLauncher.launchWebViewSharableActivity(this.context, title, url, anchor, isGuest, isDomEnabled);
    }

    @Override // com.expedia.bookings.androidcommon.utils.WebViewLauncher
    public void launchWebViewWithoutToolbarActivity(@NotNull String url, String anchor, boolean isGuest, boolean isDomEnabled, boolean useWideViewPort, boolean hideToolbar) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.egWebViewLauncher.launchWebViewWithoutToolbarActivity(this.context, url, anchor, isGuest, isDomEnabled, useWideViewPort, hideToolbar);
    }
}
