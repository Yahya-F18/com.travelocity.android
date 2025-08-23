package com.expedia.bookings.notification;

import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: AirLineCheckInIntervals.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0007R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/notification/AirLineCheckInIntervals;", "", "assetToMapUtil", "Lcom/expedia/bookings/notification/AssetToMapUtil;", "<init>", "(Lcom/expedia/bookings/notification/AssetToMapUtil;)V", "ASSET_FILENAME", "", "sIntervals", "", "", "getMillis", "", "airline", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class AirLineCheckInIntervals {
    public static final int $stable = 8;

    @NotNull
    private final String ASSET_FILENAME;

    @NotNull
    private final Map<String, Number> sIntervals;

    public AirLineCheckInIntervals(@NotNull AssetToMapUtil assetToMapUtil) {
        Intrinsics.checkNotNullParameter(assetToMapUtil, "assetToMapUtil");
        this.ASSET_FILENAME = "ExpediaSharedData/Sources/ExpediaSharedData/Resources/AirlineCheckInIntervals.json";
        this.sIntervals = assetToMapUtil.getMap("ExpediaSharedData/Sources/ExpediaSharedData/Resources/AirlineCheckInIntervals.json");
    }

    public final long getMillis(@NotNull String airline) {
        Intrinsics.checkNotNullParameter(airline, "airline");
        Number numberValueOf = this.sIntervals.get(airline);
        if (numberValueOf == null) {
            numberValueOf = Integer.valueOf((int) TimeUnit.DAYS.toSeconds(1L));
        }
        return TimeUnit.SECONDS.toMillis(numberValueOf.longValue());
    }
}
