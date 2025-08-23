package com.expedia.bookings.p076di;

import kotlin.Metadata;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: RAFProviderSource.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0006H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\r\u001a\u00020\u0006H&J\b\u0010\u000e\u001a\u00020\u0006H&J\u0010\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u0010H&R\u0012\u0010\n\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/di/RAFProviderSource;", "", "fetchRafCodeFromBranch", "", "deeplink", "shouldRouteToShortJourney", "", "shouldRouteToShortJourneySignInClosed", "clearScenarioPref", "", "shouldLaunchRafShortJourney", "getShouldLaunchRafShortJourney", "()Z", "isBucketedToV2Onboarding", "shouldRouteToShortJourneyV2", "isRafDeepLink", "Lokhttp3/HttpUrl;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface RAFProviderSource {
    void clearScenarioPref();

    String fetchRafCodeFromBranch(@NotNull String deeplink);

    boolean getShouldLaunchRafShortJourney();

    boolean isBucketedToV2Onboarding();

    boolean isRafDeepLink(@NotNull HttpUrl deeplink);

    boolean shouldRouteToShortJourney();

    boolean shouldRouteToShortJourneySignInClosed();

    boolean shouldRouteToShortJourneyV2();
}
