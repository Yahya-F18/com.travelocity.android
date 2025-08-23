package com.expedia.bookings.sharedui;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogLevel;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74589u;
import yz2.EnumC86408b;
import yz2.SystemEvent;

/* compiled from: SharedUITelemetryProvider.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J=\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/sharedui/SharedUITelemetryProvider;", "Ltz2/u;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "<init>", "(Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "Lyz2/a;", "event", "", "", "data", GrowthMobileProviderImpl.MESSAGE, "", "throwable", "", "log", "(Lyz2/a;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Throwable;)V", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class SharedUITelemetryProvider implements InterfaceC74589u {
    public static final int $stable = 8;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    /* compiled from: SharedUITelemetryProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnumC86408b.values().length];
            try {
                iArr[EnumC86408b.f356599d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC86408b.f356600e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC86408b.f356601f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC86408b.f356602g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public SharedUITelemetryProvider(@NotNull SystemEventLogger systemEventLogger) {
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        this.systemEventLogger = systemEventLogger;
    }

    @Override // tz2.InterfaceC74589u
    public void log(@NotNull SystemEvent systemEvent, Object obj, @NotNull String str, Throwable th4) {
        InterfaceC74589u.a.m234664a(this, systemEvent, obj, str, th4);
    }

    @Override // tz2.InterfaceC74589u
    public void log(@NotNull SystemEvent event, @NotNull Map<String, String> data, @NotNull String message, Throwable throwable) {
        SystemEventLogLevel systemEventLogLevel;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(message, "message");
        int i14 = WhenMappings.$EnumSwitchMapping$0[event.getLevel().ordinal()];
        if (i14 == 1) {
            systemEventLogLevel = SystemEventLogLevel.DEBUG;
        } else if (i14 == 2) {
            systemEventLogLevel = SystemEventLogLevel.INFO;
        } else if (i14 == 3) {
            systemEventLogLevel = SystemEventLogLevel.WARN;
        } else {
            if (i14 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            systemEventLogLevel = SystemEventLogLevel.ERROR;
        }
        this.systemEventLogger.log(new SharedUIEvent(event.getName(), systemEventLogLevel), data, throwable);
    }
}
