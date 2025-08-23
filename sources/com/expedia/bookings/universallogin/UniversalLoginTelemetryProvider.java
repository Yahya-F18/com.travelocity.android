package com.expedia.bookings.universallogin;

import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogLevel;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mr3.InterfaceC53109a;
import org.jetbrains.annotations.NotNull;
import v03.InterfaceC77005k;
import v03.InterfaceC77012r;

/* compiled from: UniversalLoginTelemetryProvider.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J5\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/universallogin/UniversalLoginTelemetryProvider;", "Lv03/r;", "Lmr3/a;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "<init>", "(Lmr3/a;)V", "Lv03/k;", "event", "", "", "data", "", "error", "", "log", "(Lv03/k;Ljava/util/Map;Ljava/lang/Throwable;)V", "Lmr3/a;", "getLogger", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "logger", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class UniversalLoginTelemetryProvider implements InterfaceC77012r {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC53109a<SystemEventLogger> systemEventLogger;

    public UniversalLoginTelemetryProvider(@NotNull InterfaceC53109a<SystemEventLogger> systemEventLogger) {
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        this.systemEventLogger = systemEventLogger;
    }

    @NotNull
    public final SystemEventLogger getLogger() {
        SystemEventLogger systemEventLogger = this.systemEventLogger.get();
        Intrinsics.checkNotNullExpressionValue(systemEventLogger, "get(...)");
        return systemEventLogger;
    }

    @Override // v03.InterfaceC77012r
    public void log(@NotNull InterfaceC77005k event, @NotNull Map<String, String> data, Throwable error) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        getLogger().log(new SystemEvent(event) { // from class: com.expedia.bookings.universallogin.UniversalLoginTelemetryProvider.log.1
            private final SystemEventLogLevel level;
            private final String name;

            {
                this.name = event.getEventName();
                this.level = SystemEventLogLevel.valueOf(event.getLevel().name());
            }

            @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
            public SystemEventLogLevel getLevel() {
                return this.level;
            }

            @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
            public String getName() {
                return this.name;
            }
        }, data, error);
    }
}
