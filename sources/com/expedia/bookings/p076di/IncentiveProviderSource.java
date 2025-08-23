package com.expedia.bookings.p076di;

import kotlin.Metadata;

/* compiled from: IncentiveProviderSource.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/di/IncentiveProviderSource;", "", "shouldLaunchIncentivesScreen", "", "customerPlacementId", "", "shouldRouteToIncentivesConfirmationScreen", "clearScenarioPref", "", "isIncentivesFlowLaunched", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface IncentiveProviderSource {
    void clearScenarioPref();

    boolean isIncentivesFlowLaunched();

    boolean shouldLaunchIncentivesScreen(String customerPlacementId);

    boolean shouldRouteToIncentivesConfirmationScreen();
}
