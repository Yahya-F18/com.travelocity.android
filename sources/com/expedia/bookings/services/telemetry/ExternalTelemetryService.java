package com.expedia.bookings.services.telemetry;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogLevel;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.utils.BranchConstants;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* compiled from: ExternalTelemetryService.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001JU\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2,\b\u0002\u0010\t\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000b0\n\"\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000bH&¢\u0006\u0002\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/services/telemetry/ExternalTelemetryService;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "reportMetric", "", "metricName", "", "metricValue", BranchConstants.BRANCH_EVENT_LEVEL, "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", C20314k.a.f69535g, "", "Lkotlin/Pair;", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;[Lkotlin/Pair;)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface ExternalTelemetryService extends SystemEventLogger {

    /* compiled from: ExternalTelemetryService.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void reportMetric$default(ExternalTelemetryService externalTelemetryService, String str, String str2, SystemEventLogLevel systemEventLogLevel, Pair[] pairArr, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reportMetric");
            }
            if ((i14 & 4) != 0) {
                systemEventLogLevel = SystemEventLogLevel.INFO;
            }
            if ((i14 & 8) != 0) {
                pairArr = new Pair[0];
            }
            externalTelemetryService.reportMetric(str, str2, systemEventLogLevel, pairArr);
        }
    }

    void reportMetric(@NotNull String metricName, @NotNull String metricValue, @NotNull SystemEventLogLevel level, @NotNull Pair<String, String>... tags);
}
