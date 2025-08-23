package com.expedia.bookings.services.telemetry;

import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SystemEventLoggerImpl.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0001\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007J.\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/services/telemetry/SystemEventLoggerImpl;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "featureCheck", "Lcom/expedia/bookings/services/telemetry/TelemetryFeatureCheck;", "telemetrySystemEventLogger", "bufferedExternalTelemetryService", "<init>", "(Lcom/expedia/bookings/services/telemetry/TelemetryFeatureCheck;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "shouldLogToBatchedEndpoint", "", "getShouldLogToBatchedEndpoint", "()Z", "shouldLogToBatchedEndpoint$delegate", "Lkotlin/Lazy;", "log", "", "event", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "data", "", "", "error", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class SystemEventLoggerImpl implements SystemEventLogger {

    @NotNull
    private final SystemEventLogger bufferedExternalTelemetryService;

    @NotNull
    private final TelemetryFeatureCheck featureCheck;

    /* renamed from: shouldLogToBatchedEndpoint$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy shouldLogToBatchedEndpoint;

    @NotNull
    private final SystemEventLogger telemetrySystemEventLogger;

    public SystemEventLoggerImpl(@NotNull TelemetryFeatureCheck featureCheck, @NotNull SystemEventLogger telemetrySystemEventLogger, @NotNull SystemEventLogger bufferedExternalTelemetryService) {
        Intrinsics.checkNotNullParameter(featureCheck, "featureCheck");
        Intrinsics.checkNotNullParameter(telemetrySystemEventLogger, "telemetrySystemEventLogger");
        Intrinsics.checkNotNullParameter(bufferedExternalTelemetryService, "bufferedExternalTelemetryService");
        this.featureCheck = featureCheck;
        this.telemetrySystemEventLogger = telemetrySystemEventLogger;
        this.bufferedExternalTelemetryService = bufferedExternalTelemetryService;
        this.shouldLogToBatchedEndpoint = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.services.telemetry.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(SystemEventLoggerImpl.shouldLogToBatchedEndpoint_delegate$lambda$0(this.f49194d));
            }
        });
    }

    private final boolean getShouldLogToBatchedEndpoint() {
        return ((Boolean) this.shouldLogToBatchedEndpoint.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean shouldLogToBatchedEndpoint_delegate$lambda$0(SystemEventLoggerImpl systemEventLoggerImpl) {
        return systemEventLoggerImpl.featureCheck.shouldLogToBatchedEndpoint();
    }

    @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger
    public void log(@NotNull SystemEvent event, @NotNull Map<String, String> data, Throwable error) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        if (getShouldLogToBatchedEndpoint()) {
            this.bufferedExternalTelemetryService.log(event, data, error);
        } else {
            this.telemetrySystemEventLogger.log(event, data, error);
        }
    }
}
