package com.expedia.packages.psr.common.tracking.telemetry;

import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.cars.utils.Navigation;
import com.expedia.packages.psr.common.Logger;
import defpackage.C84422y;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PSRTelemetryLoggerImpl.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J.\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/packages/psr/common/tracking/telemetry/PSRTelemetryLoggerImpl;", "Lcom/expedia/packages/psr/common/tracking/telemetry/PSRTelemetryLogger;", "systemEventLogger", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "<init>", "(Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "getSystemEventLogger", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "logGenericData", "", Navigation.CAR_SEARCH_PARAMS, "", "log", "event", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "data", "", "", "error", "", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PSRTelemetryLoggerImpl implements PSRTelemetryLogger {
    public static final int $stable = 8;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    public PSRTelemetryLoggerImpl(@NotNull SystemEventLogger systemEventLogger) {
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        this.systemEventLogger = systemEventLogger;
    }

    @NotNull
    public final SystemEventLogger getSystemEventLogger() {
        return this.systemEventLogger;
    }

    @Override // com.expedia.packages.psr.common.tracking.telemetry.PSRTelemetryLogger
    public void log(@NotNull SystemEvent event, @NotNull Map<String, String> data, Throwable error) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        this.systemEventLogger.log(event, data, error);
    }

    @Override // com.expedia.packages.psr.common.tracking.telemetry.PSRTelemetryLogger
    public void logGenericData(Object params) {
        Pair pairM122991a = TuplesKt.m122991a(Logger.LOGGING_CLASS_NAME, String.valueOf(params != null ? params.getClass() : null));
        String strM265625a = params != null ? C84422y.m265625a(params) : null;
        if (strM265625a == null) {
            strM265625a = "";
        }
        SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, new GenericDataEvent(), C41077t.m123594n(pairM122991a, TuplesKt.m122991a(Logger.LOGGING_CLASS_DATA, strM265625a)), null, 4, null);
    }
}
