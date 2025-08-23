package com.expedia.bookings.androidcommon.utils;

import android.content.Context;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGWebViewLauncher.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\bf\u0018\u00002\u00020\u0001JT\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\fH&Jf\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0012\u001a\u00020\f2\b\b\u0002\u0010\u0013\u001a\u00020\fH&J>\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\fH&J\"\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\tH&J\"\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\tH&JJ\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0018\u001a\u00020\fH&J\"\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\tH&¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "", "launchWebViewActivity", "", "context", "Landroid/content/Context;", "titleResId", "", "url", "", "anchor", "scrapeTitle", "", "isGuest", "isDomEnabled", "useWideViewPort", "launchWebViewActivityWithStringTitle", "title", "shouldHideWebViewToolbar", "shouldHideWebViewLoader", "launchWebViewSharableActivity", "launchMerchWebView", "launchMerchWebViewWithInterceptor", "launchWebViewWithoutToolbarActivity", "hideToolbar", "launchOnboardingStaticWebView", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface EGWebViewLauncher {

    /* compiled from: EGWebViewLauncher.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void launchWebViewActivity$default(EGWebViewLauncher eGWebViewLauncher, Context context, int i14, String str, String str2, boolean z14, boolean z15, boolean z16, boolean z17, int i15, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchWebViewActivity");
            }
            if ((i15 & 16) != 0) {
                z14 = false;
            }
            if ((i15 & 32) != 0) {
                z15 = false;
            }
            if ((i15 & 64) != 0) {
                z16 = true;
            }
            if ((i15 & 128) != 0) {
                z17 = true;
            }
            eGWebViewLauncher.launchWebViewActivity(context, i14, str, str2, z14, z15, z16, z17);
        }

        public static /* synthetic */ void launchWebViewActivityWithStringTitle$default(EGWebViewLauncher eGWebViewLauncher, Context context, String str, String str2, String str3, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchWebViewActivityWithStringTitle");
            }
            if ((i14 & 16) != 0) {
                z14 = false;
            }
            if ((i14 & 32) != 0) {
                z15 = false;
            }
            if ((i14 & 64) != 0) {
                z16 = true;
            }
            if ((i14 & 128) != 0) {
                z17 = true;
            }
            if ((i14 & 256) != 0) {
                z18 = false;
            }
            if ((i14 & 512) != 0) {
                z19 = false;
            }
            eGWebViewLauncher.launchWebViewActivityWithStringTitle(context, str, str2, str3, z14, z15, z16, z17, z18, z19);
        }

        public static /* synthetic */ void launchWebViewSharableActivity$default(EGWebViewLauncher eGWebViewLauncher, Context context, String str, String str2, String str3, boolean z14, boolean z15, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchWebViewSharableActivity");
            }
            if ((i14 & 16) != 0) {
                z14 = false;
            }
            boolean z16 = z14;
            if ((i14 & 32) != 0) {
                z15 = true;
            }
            eGWebViewLauncher.launchWebViewSharableActivity(context, str, str2, str3, z16, z15);
        }

        public static /* synthetic */ void launchWebViewWithoutToolbarActivity$default(EGWebViewLauncher eGWebViewLauncher, Context context, String str, String str2, boolean z14, boolean z15, boolean z16, boolean z17, int i14, Object obj) {
            boolean z18;
            EGWebViewLauncher eGWebViewLauncher2;
            Context context2;
            String str3;
            String str4;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchWebViewWithoutToolbarActivity");
            }
            if ((i14 & 8) != 0) {
                z14 = false;
            }
            boolean z19 = z14;
            boolean z24 = (i14 & 16) != 0 ? true : z15;
            boolean z25 = (i14 & 32) != 0 ? true : z16;
            if ((i14 & 64) != 0) {
                z18 = true;
                context2 = context;
                str3 = str;
                str4 = str2;
                eGWebViewLauncher2 = eGWebViewLauncher;
            } else {
                z18 = z17;
                eGWebViewLauncher2 = eGWebViewLauncher;
                context2 = context;
                str3 = str;
                str4 = str2;
            }
            eGWebViewLauncher2.launchWebViewWithoutToolbarActivity(context2, str3, str4, z19, z24, z25, z18);
        }
    }

    void launchMerchWebView(@NotNull Context context, @NotNull String title, String url);

    void launchMerchWebViewWithInterceptor(@NotNull Context context, @NotNull String title, String url);

    void launchOnboardingStaticWebView(@NotNull Context context, @NotNull String title, String url);

    void launchWebViewActivity(@NotNull Context context, int titleResId, @NotNull String url, String anchor, boolean scrapeTitle, boolean isGuest, boolean isDomEnabled, boolean useWideViewPort);

    void launchWebViewActivityWithStringTitle(@NotNull Context context, @NotNull String title, @NotNull String url, String anchor, boolean scrapeTitle, boolean isGuest, boolean isDomEnabled, boolean useWideViewPort, boolean shouldHideWebViewToolbar, boolean shouldHideWebViewLoader);

    void launchWebViewSharableActivity(@NotNull Context context, @NotNull String title, @NotNull String url, String anchor, boolean isGuest, boolean isDomEnabled);

    void launchWebViewWithoutToolbarActivity(@NotNull Context context, @NotNull String url, String anchor, boolean isGuest, boolean isDomEnabled, boolean useWideViewPort, boolean hideToolbar);
}
