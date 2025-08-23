package com.expedia.bookings.platformfeatures.duaid;

import com.expedia.analytics.legacy.carnival.model.CarnivalConstants;
import com.expedia.bookings.platformfeatures.ForOkHttpUseOnly;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeviceUserAgentIdProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0003H'R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "", CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_DUAID, "", "getDuaid", "()Ljava/lang/String;", "guid", "getGuid", "refreshDuaid", "", "updateDuaidFromHttpResponse", "headerDuaid", "PlatformFeatures_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface DeviceUserAgentIdProvider {
    @NotNull
    String getDuaid();

    @NotNull
    String getGuid();

    void refreshDuaid();

    @ForOkHttpUseOnly
    void updateDuaidFromHttpResponse(@NotNull String headerDuaid);
}
