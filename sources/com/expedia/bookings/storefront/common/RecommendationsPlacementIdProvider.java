package com.expedia.bookings.storefront.common;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecommendationsPlacementIdProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/bookings/storefront/common/RecommendationsPlacementIdProvider;", "", "retrieveDestinationRecsPlacementId", "", "retrieveActivityRecsPlacementId", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface RecommendationsPlacementIdProvider {
    @NotNull
    String retrieveActivityRecsPlacementId();

    @NotNull
    String retrieveDestinationRecsPlacementId();
}
