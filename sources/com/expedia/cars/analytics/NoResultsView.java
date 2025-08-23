package com.expedia.cars.analytics;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnalyticsConstants.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, m122960d2 = {"Lcom/expedia/cars/analytics/NoResultsView;", "", "<init>", "()V", "LINK_NAME", "", "REFERRER_ID", "ACTION_LINK_NAME", "ACTION_REFERRER_ID", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class NoResultsView {
    public static final int $stable = 0;

    @NotNull
    public static final String ACTION_LINK_NAME = "no-result-for-search";

    @NotNull
    public static final String ACTION_REFERRER_ID = "CAR.SR.native.NoResults";

    @NotNull
    public static final NoResultsView INSTANCE = new NoResultsView();

    @NotNull
    public static final String LINK_NAME = "no-result-recommendations";

    @NotNull
    public static final String REFERRER_ID = "CAR.SR.NoResults.Recommendations.Displayed";

    private NoResultsView() {
    }
}
