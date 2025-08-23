package com.expedia.bookings.launch;

import com.expedia.bookings.analytics.PageData;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: LaunchScreenTracking.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\t\u001a\u00020\u0003H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0007H&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0007H&J\b\u0010\u000e\u001a\u00020\u0003H&J \u0010\u000f\u001a\u00020\u00032\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\u0014H&¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/launch/LaunchScreenTracking;", "", "trackMerchandisingTileClick", "", "position", "", CarSearchUrlQueryParams.PARAM_MICID, "", "trackMegaHeroCardClick", "trackAirAttachTileClick", "trackCarsCrossSellTileClick", "carType", "trackLXCrossSellTileClick", "category", "trackSimplifiedSearchEntryClick", "trackPageLoadLaunchScreen", "pageEvents", "", "Lcom/expedia/bookings/launch/PageEvent;", "pageData", "Lcom/expedia/bookings/analytics/PageData;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface LaunchScreenTracking {
    void trackAirAttachTileClick();

    void trackCarsCrossSellTileClick(@NotNull String carType);

    void trackLXCrossSellTileClick(@NotNull String category);

    void trackMegaHeroCardClick(@NotNull String mcicid);

    void trackMerchandisingTileClick(int position, @NotNull String mcicid);

    void trackPageLoadLaunchScreen(List<? extends PageEvent> pageEvents, @NotNull PageData pageData);

    void trackSimplifiedSearchEntryClick();
}
