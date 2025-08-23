package com.expedia.cars.telemetry;

import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.cars.utils.GsonExtensionsKt;
import com.expedia.cars.utils.Logger;
import com.expedia.cars.utils.Navigation;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarsTelemetryLoggerImpl.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J$\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/cars/telemetry/CarsTelemetryLoggerImpl;", "Lcom/expedia/cars/telemetry/CarsTelemetryLogger;", "systemEventLogger", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "<init>", "(Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "getSystemEventLogger", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "logGenericData", "", Navigation.CAR_SEARCH_PARAMS, "", "log", "event", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "data", "", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarsTelemetryLoggerImpl implements CarsTelemetryLogger {
    public static final int $stable = 8;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    public CarsTelemetryLoggerImpl(@NotNull SystemEventLogger systemEventLogger) {
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        this.systemEventLogger = systemEventLogger;
    }

    @NotNull
    public final SystemEventLogger getSystemEventLogger() {
        return this.systemEventLogger;
    }

    @Override // com.expedia.cars.telemetry.CarsTelemetryLogger
    public void log(@NotNull SystemEvent event, @NotNull Map<String, String> data) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, event, data, null, 4, null);
    }

    @Override // com.expedia.cars.telemetry.CarsTelemetryLogger
    public void logGenericData(Object params) {
        SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, new GenericDataEvent(), C41077t.m123594n(TuplesKt.m122991a(Logger.LOGGING_CLASS_NAME, String.valueOf(params != null ? params.getClass() : null)), TuplesKt.m122991a(Logger.LOGGING_CLASS_DATA, GsonExtensionsKt.toJsonString(params))), null, 4, null);
    }
}
