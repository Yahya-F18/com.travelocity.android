package com.expedia.cars.p105di;

import com.expedia.cars.analytics.clickstream.CarsMapAnalyticsTracking;
import com.expedia.cars.analytics.clickstream.CarsMapClickstreamTracking;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarsModule.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'¨\u0006\b"}, m122960d2 = {"Lcom/expedia/cars/di/CarsModule;", "", "<init>", "()V", "bindsClickstreamTracking", "Lcom/expedia/cars/analytics/clickstream/CarsMapAnalyticsTracking;", "tracking", "Lcom/expedia/cars/analytics/clickstream/CarsMapClickstreamTracking;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class CarsModule {
    public static final int $stable = 0;

    @NotNull
    public abstract CarsMapAnalyticsTracking bindsClickstreamTracking(@NotNull CarsMapClickstreamTracking tracking);
}
