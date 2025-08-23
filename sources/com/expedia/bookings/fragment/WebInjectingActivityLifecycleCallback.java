package com.expedia.bookings.fragment;

import android.app.Activity;
import android.os.Bundle;
import com.expedia.bookings.activity.WebViewActivity;
import com.expedia.bookings.androidcommon.dagger.NoopActivityLifecycleCallbacks;
import com.expedia.bookings.dagger.WebViewFragmentComponent;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WebInjectingActivityLifecycleCallback.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/fragment/WebInjectingActivityLifecycleCallback;", "Lcom/expedia/bookings/androidcommon/dagger/NoopActivityLifecycleCallbacks;", "webViewComponent", "Lcom/expedia/bookings/dagger/WebViewFragmentComponent;", "<init>", "(Lcom/expedia/bookings/dagger/WebViewFragmentComponent;)V", "onActivityCreated", "", "activity", "Landroid/app/Activity;", "savedInstanceState", "Landroid/os/Bundle;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class WebInjectingActivityLifecycleCallback extends NoopActivityLifecycleCallbacks {
    public static final int $stable = 8;

    @NotNull
    private final WebViewFragmentComponent webViewComponent;

    public WebInjectingActivityLifecycleCallback(@NotNull WebViewFragmentComponent webViewComponent) {
        Intrinsics.checkNotNullParameter(webViewComponent, "webViewComponent");
        this.webViewComponent = webViewComponent;
    }

    @Override // com.expedia.bookings.androidcommon.dagger.NoopActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NotNull Activity activity, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!(activity instanceof WebViewActivity)) {
            if (activity instanceof PhoneLaunchActivity) {
                ((PhoneLaunchActivity) activity).getSupportFragmentManager().m18183q1(new WebFragmentLifecycleCallbacks(this.webViewComponent), true);
            }
        } else {
            WebViewActivity webViewActivity = (WebViewActivity) activity;
            webViewActivity.navUtilsWrapper = this.webViewComponent.navUtilsWrapper();
            webViewActivity.webViewConfirmationUtils = this.webViewComponent.webViewConfirmationUtils();
            webViewActivity.getSupportFragmentManager().m18183q1(new WebFragmentLifecycleCallbacks(this.webViewComponent), true);
        }
    }
}
