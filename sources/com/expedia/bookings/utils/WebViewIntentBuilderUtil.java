package com.expedia.bookings.utils;

import com.expedia.p147ui.LOBWebViewActivity;
import com.expedia.p147ui.PackagesWebViewActivity;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WebViewIntentBuilderUtil.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0007J\u0010\u0010\u0004\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/utils/WebViewIntentBuilderUtil;", "", "<init>", "()V", "setDefaultWebViewIntentProperties", "Lcom/expedia/ui/LOBWebViewActivity$IntentBuilder;", "intentBuilder", "Lcom/expedia/ui/PackagesWebViewActivity$IntentBuilder;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class WebViewIntentBuilderUtil {
    public static final int $stable = 0;

    @NotNull
    public static final WebViewIntentBuilderUtil INSTANCE = new WebViewIntentBuilderUtil();

    private WebViewIntentBuilderUtil() {
    }

    @JvmStatic
    @NotNull
    public static final LOBWebViewActivity.IntentBuilder setDefaultWebViewIntentProperties(@NotNull LOBWebViewActivity.IntentBuilder intentBuilder) {
        Intrinsics.checkNotNullParameter(intentBuilder, "intentBuilder");
        intentBuilder.setAllowMobileRedirects(true);
        intentBuilder.setHandleBack(true);
        intentBuilder.setRetryOnFailure(true);
        return intentBuilder;
    }

    @JvmStatic
    @NotNull
    public static final PackagesWebViewActivity.IntentBuilder setDefaultWebViewIntentProperties(@NotNull PackagesWebViewActivity.IntentBuilder intentBuilder) {
        Intrinsics.checkNotNullParameter(intentBuilder, "intentBuilder");
        intentBuilder.setAllowMobileRedirects(true);
        intentBuilder.setHandleBack(true);
        intentBuilder.setRetryOnFailure(true);
        return intentBuilder;
    }
}
