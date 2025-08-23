package com.expedia.bookings.p082lx.deeplinkrouter;

import android.content.Context;
import com.expedia.bookings.deeplink.ActivityDeepLink;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXDeepLinkRouter.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/lx/deeplinkrouter/LXDeepLinkRouter;", "", "routeToScreen", "", "context", "Landroid/content/Context;", "activityDeepLink", "Lcom/expedia/bookings/deeplink/ActivityDeepLink;", "lxToolbarCloseBtn", "", "trackDeeplink", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface LXDeepLinkRouter {
    void routeToScreen(@NotNull Context context, @NotNull ActivityDeepLink activityDeepLink, boolean lxToolbarCloseBtn);

    void trackDeeplink(@NotNull ActivityDeepLink activityDeepLink);
}
