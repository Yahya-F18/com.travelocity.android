package com.expedia.bookings.activity;

import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.activity.AboutWebViewActivity;
import com.expedia.bookings.androidcommon.utils.HtmlUtils;
import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import com.expedia.profile.webview.WebviewBuilderSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WebiewActivityIntentProvider.kt */
@NoTestCoverageGenerated
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J0\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0016J\u0012\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u000f\u001a\u00020\u0010H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/activity/WebiewActivityIntentProvider;", "Lcom/expedia/profile/webview/WebviewBuilderSource;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "provide", "Landroid/content/Intent;", "url", "", "hideWebviewToolbar", "", "useOriginalWebViewTitle", "customJs", "trackingName", "htmlStringResource", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class WebiewActivityIntentProvider implements WebviewBuilderSource {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    public WebiewActivityIntentProvider(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.expedia.profile.webview.WebviewBuilderSource
    @NotNull
    public Intent provide(@NotNull String url, boolean hideWebviewToolbar, boolean useOriginalWebViewTitle, @NotNull String customJs, @NotNull String trackingName) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(customJs, "customJs");
        Intrinsics.checkNotNullParameter(trackingName, "trackingName");
        Intent intent = new AboutWebViewActivity.IntentBuilder(this.context).setUrl(url).setUitkWebPageHeader(hideWebviewToolbar).setOriginalWebViewTitle(Boolean.valueOf(useOriginalWebViewTitle)).setCustomJs(customJs).setTrackingName(trackingName).setHandleBack(false).getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        return intent;
    }

    @Override // com.expedia.profile.webview.WebviewBuilderSource
    @NotNull
    public Intent provide(int htmlStringResource) {
        AboutWebViewActivity.IntentBuilder intentBuilder = new AboutWebViewActivity.IntentBuilder(this.context);
        intentBuilder.setHandleBack(false);
        try {
            intentBuilder.setHtmlData(HtmlUtils.wrapInHeadAndBody(this.context.getString(htmlStringResource)));
        } catch (Exception e14) {
            e14.printStackTrace();
        }
        Intent intent = intentBuilder.getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        return intent;
    }
}
