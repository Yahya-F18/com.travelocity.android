package com.expedia.bookings.storefront.loyalty;

import android.content.Context;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneKeyLoyaltyBannerActionHandler.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/storefront/loyalty/OneKeyLoyaltyBannerActionHandler;", "", "onButtonClicked", "", "link", "", "context", "Landroid/content/Context;", "onLinkClicked", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface OneKeyLoyaltyBannerActionHandler {
    void onButtonClicked(String link, @NotNull Context context);

    void onLinkClicked(@NotNull String link, @NotNull Context context);
}
