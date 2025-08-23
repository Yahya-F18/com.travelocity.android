package com.expedia.bookings.utils;

import com.expedia.analytics.legacy.carnival.model.CarnivalConstants;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentRefreshHelper;
import java.util.concurrent.RejectedExecutionException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeviceUserAgentRefreshHelperImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/utils/DeviceUserAgentRefreshHelperImpl;", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentRefreshHelper;", "<init>", "()V", "duaidDebugException", "", "refreshDuaid", CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_DUAID, "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DeviceUserAgentRefreshHelperImpl implements DeviceUserAgentRefreshHelper {
    public static final int $stable = 0;

    @NotNull
    private final String duaidDebugException = "DUAID refresh is for Debug environment.It should not be called in production.";

    @Override // com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentRefreshHelper
    @NotNull
    public String refreshDuaid(@NotNull String duaid) {
        Intrinsics.checkNotNullParameter(duaid, "duaid");
        throw new RejectedExecutionException(this.duaidDebugException);
    }
}
