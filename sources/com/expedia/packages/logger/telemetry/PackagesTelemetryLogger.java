package com.expedia.packages.logger.telemetry;

import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.cars.utils.Navigation;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesTelemetryLogger.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H&J2\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH&¨\u0006\r"}, m122960d2 = {"Lcom/expedia/packages/logger/telemetry/PackagesTelemetryLogger;", "", "logGenericData", "", Navigation.CAR_SEARCH_PARAMS, "log", "event", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "data", "", "", "error", "", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PackagesTelemetryLogger {

    /* compiled from: PackagesTelemetryLogger.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void log$default(PackagesTelemetryLogger packagesTelemetryLogger, SystemEvent systemEvent, Map map, Throwable th4, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
            }
            if ((i14 & 2) != 0) {
                map = C41077t.m123590j();
            }
            if ((i14 & 4) != 0) {
                th4 = null;
            }
            packagesTelemetryLogger.log(systemEvent, map, th4);
        }
    }

    void log(@NotNull SystemEvent event, @NotNull Map<String, String> data, Throwable error);

    void logGenericData(Object params);
}
