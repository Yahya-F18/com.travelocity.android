package com.expedia.bookings.platformfeatures.duaid;

import com.expedia.analytics.legacy.carnival.model.CarnivalConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeviceUserAgentRefreshHelper.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentRefreshHelper;", "", "refreshDuaid", "", CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_DUAID, "PlatformFeatures_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface DeviceUserAgentRefreshHelper {
    @NotNull
    String refreshDuaid(@NotNull String duaid);
}
