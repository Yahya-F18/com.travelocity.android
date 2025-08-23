package com.expedia.bookings.deeplink;

import android.content.Context;
import com.expedia.bookings.utils.navigation.NavUtilsWrapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MerchandisingCampaignDeepLinkRouter.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/MerchandisingCampaignDeepLinkRouter;", "", "navUtilsWrapper", "Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;", "<init>", "(Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;)V", "handle", "", "context", "Landroid/content/Context;", "campaignId", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class MerchandisingCampaignDeepLinkRouter {
    public static final int $stable = 0;

    @NotNull
    private final NavUtilsWrapper navUtilsWrapper;

    public MerchandisingCampaignDeepLinkRouter(@NotNull NavUtilsWrapper navUtilsWrapper) {
        Intrinsics.checkNotNullParameter(navUtilsWrapper, "navUtilsWrapper");
        this.navUtilsWrapper = navUtilsWrapper;
    }

    public final void handle(@NotNull Context context, @NotNull String campaignId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        this.navUtilsWrapper.goToMerchandisingOffersScreen(context, campaignId);
    }
}
