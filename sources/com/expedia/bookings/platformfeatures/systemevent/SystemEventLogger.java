package com.expedia.bookings.platformfeatures.systemevent;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import org.jetbrains.annotations.NotNull;

/* compiled from: SystemEventLogger.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\bf\u0018\u00002\u00020\u0001J2\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH&¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "", "log", "", "event", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "data", "", "", "error", "", "PlatformFeatures_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface SystemEventLogger {

    /* compiled from: SystemEventLogger.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void log$default(SystemEventLogger systemEventLogger, SystemEvent systemEvent, Map map, Throwable th4, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
            }
            if ((i14 & 2) != 0) {
                map = C41077t.m123590j();
            }
            if ((i14 & 4) != 0) {
                th4 = null;
            }
            systemEventLogger.log(systemEvent, map, th4);
        }
    }

    void log(@NotNull SystemEvent event, @NotNull Map<String, String> data, Throwable error);
}
