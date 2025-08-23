package com.expedia.bookings.car.tracking;

import com.expedia.analytics.tracking.CalendarTrackingImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarCalendarTracking.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/car/tracking/CarCalendarTracking;", "Lcom/expedia/analytics/tracking/CalendarTrackingImpl;", "<init>", "()V", "rfrrId", "", "getRfrrId", "()Ljava/lang/String;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CarCalendarTracking extends CalendarTrackingImpl {
    public static final int $stable = 0;

    @NotNull
    private final String rfrrId = "App.Cars.Calendar";

    @Override // com.expedia.analytics.tracking.CalendarTrackingImpl
    @NotNull
    public String getRfrrId() {
        return this.rfrrId;
    }
}
