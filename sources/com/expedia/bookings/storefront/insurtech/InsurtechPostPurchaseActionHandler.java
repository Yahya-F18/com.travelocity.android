package com.expedia.bookings.storefront.insurtech;

import android.content.Context;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsurtechPostPurchaseActionHandler.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH&¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/storefront/insurtech/InsurtechPostPurchaseActionHandler;", "", "onCardClicked", "", "context", "Landroid/content/Context;", "link", "", "clickAnalytics", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface InsurtechPostPurchaseActionHandler {
    void onCardClicked(@NotNull Context context, @NotNull String link, SDUIAnalytics clickAnalytics);
}
