package com.expedia.bookings.services.telemetry;

import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MetricEvent.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u001b\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00070\u0006HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR#\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/services/telemetry/MetricEvent;", "", "metricName", "", "metricValue", C20314k.a.f69535g, "", "Lkotlin/Pair;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getMetricName", "()Ljava/lang/String;", "getMetricValue", "getTags", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class MetricEvent {

    @NotNull
    private final String metricName;

    @NotNull
    private final String metricValue;

    @NotNull
    private final List<Pair<String, String>> tags;

    public MetricEvent(@NotNull String metricName, @NotNull String metricValue, @NotNull List<Pair<String, String>> tags) {
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        Intrinsics.checkNotNullParameter(metricValue, "metricValue");
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.metricName = metricName;
        this.metricValue = metricValue;
        this.tags = tags;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MetricEvent copy$default(MetricEvent metricEvent, String str, String str2, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = metricEvent.metricName;
        }
        if ((i14 & 2) != 0) {
            str2 = metricEvent.metricValue;
        }
        if ((i14 & 4) != 0) {
            list = metricEvent.tags;
        }
        return metricEvent.copy(str, str2, list);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getMetricName() {
        return this.metricName;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getMetricValue() {
        return this.metricValue;
    }

    @NotNull
    public final List<Pair<String, String>> component3() {
        return this.tags;
    }

    @NotNull
    public final MetricEvent copy(@NotNull String metricName, @NotNull String metricValue, @NotNull List<Pair<String, String>> tags) {
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        Intrinsics.checkNotNullParameter(metricValue, "metricValue");
        Intrinsics.checkNotNullParameter(tags, "tags");
        return new MetricEvent(metricName, metricValue, tags);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetricEvent)) {
            return false;
        }
        MetricEvent metricEvent = (MetricEvent) other;
        return Intrinsics.m123810e(this.metricName, metricEvent.metricName) && Intrinsics.m123810e(this.metricValue, metricEvent.metricValue) && Intrinsics.m123810e(this.tags, metricEvent.tags);
    }

    @NotNull
    public final String getMetricName() {
        return this.metricName;
    }

    @NotNull
    public final String getMetricValue() {
        return this.metricValue;
    }

    @NotNull
    public final List<Pair<String, String>> getTags() {
        return this.tags;
    }

    public int hashCode() {
        return (((this.metricName.hashCode() * 31) + this.metricValue.hashCode()) * 31) + this.tags.hashCode();
    }

    @NotNull
    public String toString() {
        return "MetricEvent(metricName=" + this.metricName + ", metricValue=" + this.metricValue + ", tags=" + this.tags + ")";
    }

    public /* synthetic */ MetricEvent(String str, String str2, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? C41063f.m123527n() : list);
    }
}
