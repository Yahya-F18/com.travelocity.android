package com.expedia.bookings.launch.recentsearches;

import com.expedia.bookings.androidcommon.action.DeepLinkAction;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecentSearchesCarouselActionHandler.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/launch/recentsearches/RecentSearchesCarouselActionHandlerImpl;", "Lcom/expedia/bookings/launch/recentsearches/RecentSearchesCarouselActionHandler;", "<init>", "()V", "onCardClick", "Lcom/expedia/bookings/androidcommon/action/DeepLinkAction;", "url", "", "analytics", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class RecentSearchesCarouselActionHandlerImpl implements RecentSearchesCarouselActionHandler {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.launch.recentsearches.RecentSearchesCarouselActionHandler
    @NotNull
    public DeepLinkAction onCardClick(@NotNull String url, @NotNull SDUIAnalytics analytics) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        return new DeepLinkAction(url, analytics);
    }
}
