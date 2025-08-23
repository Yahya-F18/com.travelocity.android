package com.expedia.p147ui;

import android.content.Context;
import android.content.Intent;
import android.webkit.WebBackForwardList;
import com.expedia.bookings.activity.WebViewActivity;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.fragment.WebViewFragment;
import com.expedia.bookings.webview.WebViewConstants;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesWebViewActivity.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0017J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\bH\u0002¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/ui/PackagesWebViewActivity;", "Lcom/expedia/ui/LOBWebViewActivity;", "<init>", "()V", "onBackPressed", "", "setScrapedTitle", "title", "", "ifPackageHotelSearch", "", "checkAndGoToScreenInBackStackHistory", "screenName", "IntentBuilder", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesWebViewActivity extends LOBWebViewActivity {
    public static final int $stable = 0;

    /* compiled from: PackagesWebViewActivity.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/ui/PackagesWebViewActivity$IntentBuilder;", "Lcom/expedia/bookings/activity/WebViewActivity$IntentBuilder;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class IntentBuilder extends WebViewActivity.IntentBuilder {
        public static final int $stable = 0;

        public IntentBuilder(Context context) {
            super(context);
            Intent intent = getIntent();
            Intrinsics.m123812g(context);
            intent.setClass(context, PackagesWebViewActivity.class);
            setDomStorage(true);
        }
    }

    private final boolean checkAndGoToScreenInBackStackHistory(String screenName) {
        WebBackForwardList currentBackstackHistory = this.webViewFragment.getCurrentBackstackHistory();
        if (currentBackstackHistory != null && currentBackstackHistory.getSize() > 0) {
            int currentIndex = currentBackstackHistory.getCurrentIndex();
            for (int size = currentBackstackHistory.getSize() - 1; -1 < size; size--) {
                String url = currentBackstackHistory.getItemAtIndex(size).getUrl();
                Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
                if (StringsKt.m130301U(url, screenName, false, 2, null)) {
                    this.webViewFragment.goBackOrForwardAtIndex(size - currentIndex);
                    return true;
                }
            }
        }
        return false;
    }

    private final boolean ifPackageHotelSearch() {
        String currentURL;
        WebViewFragment webViewFragment = this.webViewFragment;
        if (webViewFragment == null || (currentURL = webViewFragment.getCurrentURL()) == null || !StringsKt.m130301U(currentURL, WebViewConstants.PHS_URL, false, 2, null)) {
            return false;
        }
        return checkAndGoToScreenInBackStackHistory(WebViewConstants.PDP_URL);
    }

    @Override // com.expedia.p147ui.LOBWebViewActivity, com.expedia.bookings.activity.WebViewActivity, androidx.view.ComponentActivity, android.app.Activity
    @Deprecated
    public void onBackPressed() {
        if (ifPackageHotelSearch()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.expedia.bookings.activity.WebViewActivity, com.expedia.bookings.fragment.WebViewFragment.WebViewFragmentListener
    public void setScrapedTitle(@NotNull String title) {
        String currentURL;
        Intrinsics.checkNotNullParameter(title, "title");
        if (this.useOriginalTitle) {
            if (StringsKt.m130301U(title, CarSearchUrlQueryParams.SCHEME_HTTPS, false, 2, null)) {
                super.setScrapedTitle("");
                return;
            }
            WebViewFragment webViewFragment = this.webViewFragment;
            if (webViewFragment == null || (currentURL = webViewFragment.getCurrentURL()) == null || !StringsKt.m130301U(currentURL, WebViewConstants.CHECKOUT_URL, false, 2, null)) {
                super.setScrapedTitle(title);
            } else {
                super.setScrapedTitle(getString(C10001R.string.secure_checkout));
            }
        }
    }
}
