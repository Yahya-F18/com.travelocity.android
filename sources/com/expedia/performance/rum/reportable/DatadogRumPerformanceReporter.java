package com.expedia.performance.rum.reportable;

import com.expedia.bookings.androidcommon.connectivity.AndroidNetworkConnectivity;
import com.expedia.bookings.androidcommon.utils.Log;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import zg0.C87222a;
import zg0.EnumC87224c;
import zg0.InterfaceC87227f;

/* compiled from: DatadogRumPerformanceReporter.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/performance/rum/reportable/DatadogRumPerformanceReporter;", "Lcom/expedia/performance/rum/reportable/Reportable;", "androidNetworkConnectivity", "Lcom/expedia/bookings/androidcommon/connectivity/AndroidNetworkConnectivity;", "<init>", "(Lcom/expedia/bookings/androidcommon/connectivity/AndroidNetworkConnectivity;)V", "report", "", "context", "Lcom/expedia/performance/rum/reportable/ReporterContext;", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class DatadogRumPerformanceReporter implements Reportable {

    @NotNull
    private final AndroidNetworkConnectivity androidNetworkConnectivity;

    public DatadogRumPerformanceReporter(@NotNull AndroidNetworkConnectivity androidNetworkConnectivity) {
        Intrinsics.checkNotNullParameter(androidNetworkConnectivity, "androidNetworkConnectivity");
        this.androidNetworkConnectivity = androidNetworkConnectivity;
    }

    @Override // com.expedia.performance.rum.reportable.Reportable
    public void report(@NotNull ReporterContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String viewName = context.getViewName();
        if (viewName == null || StringsKt.m130339n0(viewName)) {
            Log.m40552d("DatadogRumPerformanceReporter", "View name is empty, skipping report");
            return;
        }
        Map mapM123594n = C41077t.m123594n(TuplesKt.m122991a(context.getMetricName(), context.getValue()), TuplesKt.m122991a("networkType", this.androidNetworkConnectivity.connectionType().name()));
        InterfaceC87227f interfaceC87227fM274016b = C87222a.m274016b(null, 1, null);
        EnumC87224c enumC87224c = EnumC87224c.CUSTOM;
        String str = context.getViewName() + "_" + context.getMetricName();
        Map<String, String> attributes = context.getAttributes();
        if (attributes == null) {
            attributes = C41077t.m123590j();
        }
        interfaceC87227fM274016b.mo171573y(enumC87224c, str, C41077t.m123597q(attributes, mapM123594n));
    }
}
