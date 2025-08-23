package com.expedia.p148vm;

import android.content.Context;
import com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: NoOpWebViewConfirmationUtils.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u000bH\u0016J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u000bH\u0016J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001cH\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000f¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/vm/NoOpWebViewConfirmationUtils;", "Lcom/expedia/bookings/androidcommon/utils/WebViewConfirmationUtilsSource;", "<init>", "()V", "webConfirmationShown", "", "getWebConfirmationShown", "()Z", "setWebConfirmationShown", "(Z)V", "confirmationTripId", "", "getConfirmationTripId", "()Ljava/lang/String;", "setConfirmationTripId", "(Ljava/lang/String;)V", "confirmationErrorId", "getConfirmationErrorId", "setConfirmationErrorId", "shouldShowNativeConfirmation", "url", "isUrlForConfirmation", "parseConfirmation", "", "httpUrl", "Lokhttp3/HttpUrl;", "navigateToItin", "context", "Landroid/content/Context;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class NoOpWebViewConfirmationUtils implements WebViewConfirmationUtilsSource {
    public static final int $stable = 8;
    private String confirmationErrorId;
    private String confirmationTripId;
    private boolean webConfirmationShown;

    @Override // com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource
    public String getConfirmationErrorId() {
        return this.confirmationErrorId;
    }

    @Override // com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource
    public String getConfirmationTripId() {
        return this.confirmationTripId;
    }

    @Override // com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource
    public boolean getWebConfirmationShown() {
        return this.webConfirmationShown;
    }

    @Override // com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource
    public boolean isUrlForConfirmation(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return false;
    }

    @Override // com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource
    public void navigateToItin(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        throw new IllegalStateException("Should not be called with this implementation of WebViewConfirmationUtilsSource");
    }

    @Override // com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource
    public void parseConfirmation(@NotNull HttpUrl httpUrl) {
        Intrinsics.checkNotNullParameter(httpUrl, "httpUrl");
        throw new IllegalStateException("Should not be called with this implementation of WebViewConfirmationUtilsSource");
    }

    @Override // com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource
    public void setConfirmationErrorId(String str) {
        this.confirmationErrorId = str;
    }

    @Override // com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource
    public void setConfirmationTripId(String str) {
        this.confirmationTripId = str;
    }

    @Override // com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource
    public void setWebConfirmationShown(boolean z14) {
        this.webConfirmationShown = z14;
    }

    @Override // com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource
    public boolean shouldShowNativeConfirmation(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return false;
    }
}
