package com.expedia.bookings.androidcommon.utils;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: WebViewLauncher.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\bf\u0018\u00002\u00020\u0001JL\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\nH&JT\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u0010\u001a\u00020\nH&J6\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\nH&JB\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u0013\u001a\u00020\nH&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J \u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0007H&J\u001a\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/WebViewLauncher;", "", "launchWebViewActivity", "", "titleResId", "", "url", "", "anchor", "scrapeTitle", "", "isGuest", "isDomEnabled", "useWideViewPort", "launchWebViewActivityWithStringTitle", "title", "shouldHideWebViewLoader", "launchWebViewSharableActivity", "launchWebViewWithoutToolbarActivity", "hideToolbar", "launchBrowserWithURL", "launchCarWebViewActivity", "launchChatBotWebView", "pageName", "trackingPageName", "launchMerchWebView", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface WebViewLauncher {

    /* compiled from: WebViewLauncher.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void launchWebViewActivity$default(WebViewLauncher webViewLauncher, int i14, String str, String str2, boolean z14, boolean z15, boolean z16, boolean z17, int i15, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchWebViewActivity");
            }
            if ((i15 & 8) != 0) {
                z14 = false;
            }
            if ((i15 & 16) != 0) {
                z15 = false;
            }
            if ((i15 & 32) != 0) {
                z16 = true;
            }
            if ((i15 & 64) != 0) {
                z17 = true;
            }
            webViewLauncher.launchWebViewActivity(i14, str, str2, z14, z15, z16, z17);
        }

        public static /* synthetic */ void launchWebViewActivityWithStringTitle$default(WebViewLauncher webViewLauncher, String str, String str2, String str3, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchWebViewActivityWithStringTitle");
            }
            if ((i14 & 8) != 0) {
                z14 = false;
            }
            if ((i14 & 16) != 0) {
                z15 = false;
            }
            if ((i14 & 32) != 0) {
                z16 = true;
            }
            if ((i14 & 64) != 0) {
                z17 = true;
            }
            if ((i14 & 128) != 0) {
                z18 = false;
            }
            webViewLauncher.launchWebViewActivityWithStringTitle(str, str2, str3, z14, z15, z16, z17, z18);
        }

        public static /* synthetic */ void launchWebViewSharableActivity$default(WebViewLauncher webViewLauncher, String str, String str2, String str3, boolean z14, boolean z15, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchWebViewSharableActivity");
            }
            if ((i14 & 8) != 0) {
                z14 = false;
            }
            boolean z16 = z14;
            if ((i14 & 16) != 0) {
                z15 = true;
            }
            webViewLauncher.launchWebViewSharableActivity(str, str2, str3, z16, z15);
        }

        public static /* synthetic */ void launchWebViewWithoutToolbarActivity$default(WebViewLauncher webViewLauncher, String str, String str2, boolean z14, boolean z15, boolean z16, boolean z17, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchWebViewWithoutToolbarActivity");
            }
            if ((i14 & 4) != 0) {
                z14 = false;
            }
            webViewLauncher.launchWebViewWithoutToolbarActivity(str, str2, z14, (i14 & 8) != 0 ? true : z15, (i14 & 16) != 0 ? true : z16, (i14 & 32) != 0 ? true : z17);
        }
    }

    void launchBrowserWithURL(@NotNull String url);

    void launchCarWebViewActivity(@NotNull String url);

    void launchChatBotWebView(@NotNull String url, @NotNull String pageName, @NotNull String trackingPageName);

    void launchMerchWebView(@NotNull String title, String url);

    void launchWebViewActivity(int titleResId, @NotNull String url, String anchor, boolean scrapeTitle, boolean isGuest, boolean isDomEnabled, boolean useWideViewPort);

    void launchWebViewActivityWithStringTitle(@NotNull String title, @NotNull String url, String anchor, boolean scrapeTitle, boolean isGuest, boolean isDomEnabled, boolean useWideViewPort, boolean shouldHideWebViewLoader);

    void launchWebViewSharableActivity(@NotNull String title, @NotNull String url, String anchor, boolean isGuest, boolean isDomEnabled);

    void launchWebViewWithoutToolbarActivity(@NotNull String url, String anchor, boolean isGuest, boolean isDomEnabled, boolean useWideViewPort, boolean hideToolbar);
}
