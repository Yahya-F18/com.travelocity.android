package com.expedia.performance.rum.reportable;

import com.expedia.performance.analytics.collector.p136v2.service.DataStreamCollectorServiceV2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mr3.InterfaceC53109a;
import org.jetbrains.annotations.NotNull;

/* compiled from: DataStreamCollectorReporterV2.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/performance/rum/reportable/DataStreamCollectorReporterV2;", "Lcom/expedia/performance/rum/reportable/Reportable;", "Lmr3/a;", "Lcom/expedia/performance/analytics/collector/v2/service/DataStreamCollectorServiceV2;", "dataStreamCollectorService", "<init>", "(Lmr3/a;)V", "Lcom/expedia/performance/rum/reportable/ReporterContext;", "context", "", "report", "(Lcom/expedia/performance/rum/reportable/ReporterContext;)V", "Lmr3/a;", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class DataStreamCollectorReporterV2 implements Reportable {

    @NotNull
    private final InterfaceC53109a<DataStreamCollectorServiceV2> dataStreamCollectorService;

    public DataStreamCollectorReporterV2(@NotNull InterfaceC53109a<DataStreamCollectorServiceV2> dataStreamCollectorService) {
        Intrinsics.checkNotNullParameter(dataStreamCollectorService, "dataStreamCollectorService");
        this.dataStreamCollectorService = dataStreamCollectorService;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0063  */
    @Override // com.expedia.performance.rum.reportable.Reportable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void report(@org.jetbrains.annotations.NotNull com.expedia.performance.rum.reportable.ReporterContext r9) {
        /*
            r8 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = r9.getMetricName()
            int r1 = r0.hashCode()
            r2 = 111375(0x1b30f, float:1.5607E-40)
            if (r1 == r2) goto L5b
            r2 = 3392187(0x33c2bb, float:4.753466E-39)
            if (r1 == r2) goto L3c
            r2 = 3570595(0x367ba3, float:5.003469E-39)
            if (r1 == r2) goto L1d
            goto L63
        L1d:
            java.lang.String r1 = "ttil"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L26
            goto L63
        L26:
            com.expedia.performance.analytics.collector.v2.model.DataStreamCollectorPerformanceMetricsV2 r1 = new com.expedia.performance.analytics.collector.v2.model.DataStreamCollectorPerformanceMetricsV2
            java.lang.Number r0 = r9.getValue()
            float r0 = r0.floatValue()
            java.lang.Float r3 = java.lang.Float.valueOf(r0)
            r5 = 5
            r6 = 0
            r2 = 0
            r4 = 0
            r1.<init>(r2, r3, r4, r5, r6)
            goto L7b
        L3c:
            java.lang.String r1 = "ntti"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L45
            goto L63
        L45:
            com.expedia.performance.analytics.collector.v2.model.DataStreamCollectorPerformanceMetricsV2 r1 = new com.expedia.performance.analytics.collector.v2.model.DataStreamCollectorPerformanceMetricsV2
            java.lang.Number r0 = r9.getValue()
            float r0 = r0.floatValue()
            java.lang.Float r2 = java.lang.Float.valueOf(r0)
            r5 = 6
            r6 = 0
            r3 = 0
            r4 = 0
            r1.<init>(r2, r3, r4, r5, r6)
            goto L7b
        L5b:
            java.lang.String r1 = "put"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L65
        L63:
            r1 = 0
            goto L7b
        L65:
            com.expedia.performance.analytics.collector.v2.model.DataStreamCollectorPerformanceMetricsV2 r2 = new com.expedia.performance.analytics.collector.v2.model.DataStreamCollectorPerformanceMetricsV2
            java.lang.Number r0 = r9.getValue()
            float r0 = r0.floatValue()
            java.lang.Float r5 = java.lang.Float.valueOf(r0)
            r6 = 3
            r7 = 0
            r3 = 0
            r4 = 0
            r2.<init>(r3, r4, r5, r6, r7)
            r1 = r2
        L7b:
            if (r1 == 0) goto L90
            mr3.a<com.expedia.performance.analytics.collector.v2.service.DataStreamCollectorServiceV2> r8 = r8.dataStreamCollectorService
            java.lang.Object r8 = r8.get()
            com.expedia.performance.analytics.collector.v2.service.DataStreamCollectorServiceV2 r8 = (com.expedia.performance.analytics.collector.p136v2.service.DataStreamCollectorServiceV2) r8
            java.lang.String r0 = r9.getViewId()
            java.lang.String r9 = r9.getViewName()
            r8.collectNativePerformanceMetrics(r0, r9, r1)
        L90:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.performance.rum.reportable.DataStreamCollectorReporterV2.report(com.expedia.performance.rum.reportable.ReporterContext):void");
    }
}
