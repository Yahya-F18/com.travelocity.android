package com.expedia.performance.rum.reportable;

import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Reportable.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010$\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\u0017\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003JK\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001f\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, m122960d2 = {"Lcom/expedia/performance/rum/reportable/ReporterContext;", "", "viewId", "", "viewName", "metricName", "value", "", C20314k.a.f69536h, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/util/Map;)V", "getViewId", "()Ljava/lang/String;", "getViewName", "getMetricName", "getValue", "()Ljava/lang/Number;", "getAttributes", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class ReporterContext {
    private final Map<String, String> attributes;

    @NotNull
    private final String metricName;

    @NotNull
    private final Number value;

    @NotNull
    private final String viewId;
    private final String viewName;

    public ReporterContext(@NotNull String viewId, String str, @NotNull String metricName, @NotNull Number value, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        Intrinsics.checkNotNullParameter(value, "value");
        this.viewId = viewId;
        this.viewName = str;
        this.metricName = metricName;
        this.value = value;
        this.attributes = map;
    }

    public static /* synthetic */ ReporterContext copy$default(ReporterContext reporterContext, String str, String str2, String str3, Number number, Map map, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = reporterContext.viewId;
        }
        if ((i14 & 2) != 0) {
            str2 = reporterContext.viewName;
        }
        if ((i14 & 4) != 0) {
            str3 = reporterContext.metricName;
        }
        if ((i14 & 8) != 0) {
            number = reporterContext.value;
        }
        if ((i14 & 16) != 0) {
            map = reporterContext.attributes;
        }
        Map map2 = map;
        String str4 = str3;
        return reporterContext.copy(str, str2, str4, number, map2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getViewId() {
        return this.viewId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getViewName() {
        return this.viewName;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getMetricName() {
        return this.metricName;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final Number getValue() {
        return this.value;
    }

    public final Map<String, String> component5() {
        return this.attributes;
    }

    @NotNull
    public final ReporterContext copy(@NotNull String viewId, String viewName, @NotNull String metricName, @NotNull Number value, Map<String, String> attributes) {
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        Intrinsics.checkNotNullParameter(value, "value");
        return new ReporterContext(viewId, viewName, metricName, value, attributes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReporterContext)) {
            return false;
        }
        ReporterContext reporterContext = (ReporterContext) other;
        return Intrinsics.m123810e(this.viewId, reporterContext.viewId) && Intrinsics.m123810e(this.viewName, reporterContext.viewName) && Intrinsics.m123810e(this.metricName, reporterContext.metricName) && Intrinsics.m123810e(this.value, reporterContext.value) && Intrinsics.m123810e(this.attributes, reporterContext.attributes);
    }

    public final Map<String, String> getAttributes() {
        return this.attributes;
    }

    @NotNull
    public final String getMetricName() {
        return this.metricName;
    }

    @NotNull
    public final Number getValue() {
        return this.value;
    }

    @NotNull
    public final String getViewId() {
        return this.viewId;
    }

    public final String getViewName() {
        return this.viewName;
    }

    public int hashCode() {
        int iHashCode = this.viewId.hashCode() * 31;
        String str = this.viewName;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.metricName.hashCode()) * 31) + this.value.hashCode()) * 31;
        Map<String, String> map = this.attributes;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ReporterContext(viewId=" + this.viewId + ", viewName=" + this.viewName + ", metricName=" + this.metricName + ", value=" + this.value + ", attributes=" + this.attributes + ")";
    }

    public /* synthetic */ ReporterContext(String str, String str2, String str3, Number number, Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, number, (i14 & 16) != 0 ? null : map);
    }
}
