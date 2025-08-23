package com.expedia.bookings.car.p072vm;

import android.app.Activity;
import com.expedia.bookings.car.activity.CarWebViewActivity;
import com.expedia.cars.webView.NativeCarsWebRouter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NativeCarsWebRouter.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/car/vm/NativeCarsWebRouterImpl;", "Lcom/expedia/cars/webView/NativeCarsWebRouter;", "<init>", "()V", "navigateToWebView", "", "activity", "Landroid/app/Activity;", "url", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class NativeCarsWebRouterImpl implements NativeCarsWebRouter {
    public static final int $stable = 0;

    @Override // com.expedia.cars.webView.NativeCarsWebRouter
    public void navigateToWebView(@NotNull Activity activity, String url) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activity.startActivity(CarWebViewActivity.INSTANCE.createIntent(activity, url));
    }
}
