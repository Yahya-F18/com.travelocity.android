package com.expedia.bookings.utils;

import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogLevel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivityTelemetryEvent.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/utils/ActivityTelemetryEvent;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "<init>", "()V", BranchConstants.BRANCH_EVENT_LEVEL, "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "getLevel", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "name", "", "getName", "()Ljava/lang/String;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ActivityTelemetryEvent implements SystemEvent {
    public static final int $stable = 0;

    @NotNull
    private final SystemEventLogLevel level = SystemEventLogLevel.INFO;

    @NotNull
    private final String name = "NotificationCenterButtonClickAction";

    @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
    @NotNull
    public SystemEventLogLevel getLevel() {
        return this.level;
    }

    @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
    @NotNull
    public String getName() {
        return this.name;
    }
}
