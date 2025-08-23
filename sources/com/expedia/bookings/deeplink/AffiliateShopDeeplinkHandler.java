package com.expedia.bookings.deeplink;

import android.content.Context;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliateShopDeeplinkHandler.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/AffiliateShopDeeplinkHandler;", "", "handleAffiliateViewMoreShopsDeepLink", "", "context", "Landroid/content/Context;", "isAffiliateViewMoreShopsEGTnlEnabled", "", "affiliateViewMoreShopsDeepLink", "Lcom/expedia/bookings/deeplink/AffiliateViewMoreShopsDeepLink;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface AffiliateShopDeeplinkHandler {
    void handleAffiliateViewMoreShopsDeepLink(@NotNull Context context);

    void handleAffiliateViewMoreShopsDeepLink(@NotNull Context context, @NotNull AffiliateViewMoreShopsDeepLink affiliateViewMoreShopsDeepLink);

    boolean isAffiliateViewMoreShopsEGTnlEnabled();
}
