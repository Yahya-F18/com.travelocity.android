package com.expedia.legacy.utils;

import android.content.Context;
import com.expedia.creditcard.application.data.model.CreditCardApplicationEvent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesWebViewNavUtils.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0007H&J\"\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0007H&J\"\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0007H&J4\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rH&¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/legacy/utils/PackagesWebViewNavUtils;", "", "goToPackagesFCWebView", "", "context", "Landroid/content/Context;", "url", "", CreditCardApplicationEvent.Navigate.WEB_VIEW_TITLE, "goToPackagesHCWebView", "goToPackagesFHCWebView", "goToPSRWebView", "useDefaultTitle", "", "showDarkMode", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface PackagesWebViewNavUtils {

    /* compiled from: PackagesWebViewNavUtils.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void goToPSRWebView$default(PackagesWebViewNavUtils packagesWebViewNavUtils, Context context, String str, String str2, boolean z14, boolean z15, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: goToPSRWebView");
            }
            if ((i14 & 16) != 0) {
                z15 = false;
            }
            packagesWebViewNavUtils.goToPSRWebView(context, str, str2, z14, z15);
        }
    }

    void goToPSRWebView(@NotNull Context context, String url, @NotNull String webViewTitle, boolean useDefaultTitle, boolean showDarkMode);

    void goToPackagesFCWebView(@NotNull Context context, String url, @NotNull String webViewTitle);

    void goToPackagesFHCWebView(@NotNull Context context, String url, @NotNull String webViewTitle);

    void goToPackagesHCWebView(@NotNull Context context, String url, @NotNull String webViewTitle);
}
