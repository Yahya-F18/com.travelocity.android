package com.expedia.bookings.itin.utils;

import android.content.Context;
import android.content.Intent;
import androidx.core.app.C3733c;
import androidx.fragment.app.FragmentActivity;
import com.expedia.bookings.activity.ChatBotWebViewActivity;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.ChatBotWebViewLauncher;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: ChatBotWebViewLauncherImpl.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0016J2\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0002¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/ChatBotWebViewLauncherImpl;", "Lcom/expedia/bookings/androidcommon/utils/ChatBotWebViewLauncher;", "<init>", "()V", "launchChatBotWebView", "", "activity", "Landroidx/fragment/app/FragmentActivity;", "url", "", "title", "pageName", "trackingPageName", "buildChatBotWebViewIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ChatBotWebViewLauncherImpl implements ChatBotWebViewLauncher {
    public static final int $stable = 0;

    private final Intent buildChatBotWebViewIntent(Context context, String url, String title, String pageName, String trackingPageName) {
        ChatBotWebViewActivity.IntentBuilder intentBuilder = new ChatBotWebViewActivity.IntentBuilder(context);
        intentBuilder.setUrl(url);
        intentBuilder.setTitle(title);
        intentBuilder.setAllowMobileRedirects(false);
        intentBuilder.setItinRefreshOnExit();
        intentBuilder.setDomStorage(true);
        intentBuilder.setUseWideViewPort(true);
        if (!StringsKt.m130339n0(pageName)) {
            intentBuilder.setPageName(pageName);
        }
        if (trackingPageName != null && !StringsKt.m130339n0(trackingPageName)) {
            intentBuilder.setTrackingPageName(trackingPageName);
        }
        Intent intent = intentBuilder.getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        return intent;
    }

    @Override // com.expedia.bookings.androidcommon.utils.ChatBotWebViewLauncher
    public void launchChatBotWebView(@NotNull FragmentActivity activity, @NotNull String url, @NotNull String title, @NotNull String pageName, String trackingPageName) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        activity.startActivity(buildChatBotWebViewIntent(activity, url, title, pageName, trackingPageName), C3733c.m16230a(activity, C10001R.anim.slide_up_partially, C10001R.anim.slide_down_partially).mo16232c());
    }
}
