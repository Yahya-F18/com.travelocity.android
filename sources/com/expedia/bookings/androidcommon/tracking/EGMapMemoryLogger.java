package com.expedia.bookings.androidcommon.tracking;

import com.expedia.android.maps.api.EGMapLogger;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGMapMemoryLogger.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;", "Lcom/expedia/android/maps/api/EGMapLogger;", "telemetryService", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "logger", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "<init>", "(Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;)V", "log", "", GrowthMobileProviderImpl.MESSAGE, "", "eventData", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class EGMapMemoryLogger implements EGMapLogger {
    public static final int $stable = 8;

    @NotNull
    private final FirebaseCrashlyticsLogger logger;

    @NotNull
    private final SystemEventLogger telemetryService;

    public EGMapMemoryLogger(@NotNull SystemEventLogger telemetryService, @NotNull FirebaseCrashlyticsLogger logger) {
        Intrinsics.checkNotNullParameter(telemetryService, "telemetryService");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.telemetryService = telemetryService;
        this.logger = logger;
    }

    @Override // com.expedia.android.maps.api.EGMapLogger
    public void log(@NotNull String message, Map<String, String> eventData) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (eventData != null) {
            SystemEventLogger.DefaultImpls.log$default(this.telemetryService, new EGMapMemoryEvent(), eventData, null, 4, null);
        } else {
            this.logger.logMessage(message);
        }
    }
}
