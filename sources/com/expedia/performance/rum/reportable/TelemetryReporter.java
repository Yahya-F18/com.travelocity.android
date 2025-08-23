package com.expedia.performance.rum.reportable;

import com.expedia.bookings.services.telemetry.ExternalTelemetryService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xt3.InterfaceC83974a;

/* compiled from: TelemetryReporter.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/performance/rum/reportable/TelemetryReporter;", "Lcom/expedia/performance/rum/reportable/Reportable;", "Lxt3/a;", "Lcom/expedia/bookings/services/telemetry/ExternalTelemetryService;", "telemetryService", "<init>", "(Lxt3/a;)V", "Lcom/expedia/performance/rum/reportable/ReporterContext;", "context", "", "report", "(Lcom/expedia/performance/rum/reportable/ReporterContext;)V", "Lxt3/a;", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TelemetryReporter implements Reportable {

    @NotNull
    private final InterfaceC83974a<ExternalTelemetryService> telemetryService;

    public TelemetryReporter(@NotNull InterfaceC83974a<ExternalTelemetryService> telemetryService) {
        Intrinsics.checkNotNullParameter(telemetryService, "telemetryService");
        this.telemetryService = telemetryService;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005e  */
    @Override // com.expedia.performance.rum.reportable.Reportable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void report(@org.jetbrains.annotations.NotNull com.expedia.performance.rum.reportable.ReporterContext r8) {
        /*
            r7 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            xt3.a<com.expedia.bookings.services.telemetry.ExternalTelemetryService> r7 = r7.telemetryService
            java.lang.Object r7 = r7.get()
            r0 = r7
            com.expedia.bookings.services.telemetry.ExternalTelemetryService r0 = (com.expedia.bookings.services.telemetry.ExternalTelemetryService) r0
            java.lang.String r1 = r8.getMetricName()
            java.lang.Number r7 = r8.getValue()
            java.lang.String r2 = r7.toString()
            java.util.Map r7 = r8.getAttributes()
            r8 = 0
            if (r7 == 0) goto L5e
            java.util.Set r7 = r7.entrySet()
            if (r7 == 0) goto L5e
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 10
            int r4 = kotlin.collections.C41064g.m123540y(r7, r4)
            r3.<init>(r4)
            java.util.Iterator r7 = r7.iterator()
        L38:
            boolean r4 = r7.hasNext()
            if (r4 == 0) goto L54
            java.lang.Object r4 = r7.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            java.lang.Object r4 = r4.getValue()
            kotlin.Pair r4 = kotlin.TuplesKt.m122991a(r5, r4)
            r3.add(r4)
            goto L38
        L54:
            kotlin.Pair[] r7 = new kotlin.Pair[r8]
            java.lang.Object[] r7 = r3.toArray(r7)
            kotlin.Pair[] r7 = (kotlin.Pair[]) r7
            if (r7 != 0) goto L60
        L5e:
            kotlin.Pair[] r7 = new kotlin.Pair[r8]
        L60:
            int r8 = r7.length
            java.lang.Object[] r7 = java.util.Arrays.copyOf(r7, r8)
            r4 = r7
            kotlin.Pair[] r4 = (kotlin.Pair[]) r4
            r5 = 4
            r6 = 0
            r3 = 0
            com.expedia.bookings.services.telemetry.ExternalTelemetryService.DefaultImpls.reportMetric$default(r0, r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.performance.rum.reportable.TelemetryReporter.report(com.expedia.performance.rum.reportable.ReporterContext):void");
    }
}
