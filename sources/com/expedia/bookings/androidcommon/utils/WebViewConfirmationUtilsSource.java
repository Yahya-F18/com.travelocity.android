package com.expedia.bookings.androidcommon.utils;

import android.content.Context;
import kotlin.Metadata;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: WebViewConfirmationUtilsSource.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\tH&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\tH&J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H&J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH&R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u0004\u0018\u00010\tX¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u0004\u0018\u00010\tX¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\r¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/WebViewConfirmationUtilsSource;", "", "webConfirmationShown", "", "getWebConfirmationShown", "()Z", "setWebConfirmationShown", "(Z)V", "confirmationTripId", "", "getConfirmationTripId", "()Ljava/lang/String;", "setConfirmationTripId", "(Ljava/lang/String;)V", "confirmationErrorId", "getConfirmationErrorId", "setConfirmationErrorId", "shouldShowNativeConfirmation", "url", "isUrlForConfirmation", "parseConfirmation", "", "httpUrl", "Lokhttp3/HttpUrl;", "navigateToItin", "context", "Landroid/content/Context;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface WebViewConfirmationUtilsSource {
    String getConfirmationErrorId();

    String getConfirmationTripId();

    boolean getWebConfirmationShown();

    boolean isUrlForConfirmation(@NotNull String url);

    void navigateToItin(@NotNull Context context);

    void parseConfirmation(@NotNull HttpUrl httpUrl);

    void setConfirmationErrorId(String str);

    void setConfirmationTripId(String str);

    void setWebConfirmationShown(boolean z14);

    boolean shouldShowNativeConfirmation(@NotNull String url);
}
