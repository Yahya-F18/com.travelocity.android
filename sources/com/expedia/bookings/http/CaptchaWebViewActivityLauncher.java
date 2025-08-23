package com.expedia.bookings.http;

import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.captcha.CaptchaWebViewActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CaptchaWebViewActivityLauncher.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/http/CaptchaWebViewActivityLauncher;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getCaptchaIntent", "Landroid/content/Intent;", "url", "", "startCaptchaWebViewActivity", "", CancelUrlParams.intent, "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CaptchaWebViewActivityLauncher {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    public CaptchaWebViewActivityLauncher(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @NotNull
    public final Intent getCaptchaIntent(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intent intent = new CaptchaWebViewActivity.CaptchaIntentBuilder(this.context, url).getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        return intent;
    }

    public final void startCaptchaWebViewActivity(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        CaptchaWebViewActivity.INSTANCE.startActivity(this.context, intent);
    }
}
