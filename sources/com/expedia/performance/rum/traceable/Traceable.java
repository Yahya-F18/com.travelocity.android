package com.expedia.performance.rum.traceable;

import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tj0.InterfaceC72669x;

/* compiled from: Traceable.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0004\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001JA\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\n\u0010\u000bJA\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018JM\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00022 \u0010\u001b\u001a\u001c\u0012\u0004\u0012\u00020\u001a\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00190\u0019H&¢\u0006\u0004\b\u001c\u0010\u001dJ1\u0010\u001c\u001a\u00020\t2 \u0010\u001b\u001a\u001c\u0012\u0004\u0012\u00020\u001a\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00190\u0019H&¢\u0006\u0004\b\u001c\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/performance/rum/traceable/Traceable;", "", "", "viewId", "parentChildName", "viewName", "metricName", "", "millisSinceEpoch", "", "start", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "", "isError", "stop", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Z)V", "drop", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "extendParentSpanTimeout", "(Ljava/lang/String;)V", "customMetricName", "", "value", "addCustomMetric", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;)V", "", "Ltj0/x$a;", C20314k.a.f69536h, "addAttributes", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "(Ljava/util/Map;)V", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface Traceable {

    /* compiled from: Traceable.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void addAttributes$default(Traceable traceable, String str, String str2, String str3, Map map, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addAttributes");
            }
            if ((i14 & 2) != 0) {
                str2 = null;
            }
            traceable.addAttributes(str, str2, str3, map);
        }

        public static void addCustomMetric(@NotNull Traceable traceable, @NotNull String viewId, @NotNull String metricName, @NotNull String customMetricName, @NotNull Number value) {
            Intrinsics.checkNotNullParameter(viewId, "viewId");
            Intrinsics.checkNotNullParameter(metricName, "metricName");
            Intrinsics.checkNotNullParameter(customMetricName, "customMetricName");
            Intrinsics.checkNotNullParameter(value, "value");
        }

        public static /* synthetic */ void drop$default(Traceable traceable, String str, String str2, String str3, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drop");
            }
            if ((i14 & 2) != 0) {
                str2 = null;
            }
            traceable.drop(str, str2, str3);
        }

        public static void extendParentSpanTimeout(@NotNull Traceable traceable, @NotNull String viewId) {
            Intrinsics.checkNotNullParameter(viewId, "viewId");
        }

        public static /* synthetic */ void start$default(Traceable traceable, String str, String str2, String str3, String str4, Long l14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: start");
            }
            if ((i14 & 2) != 0) {
                str2 = null;
            }
            if ((i14 & 16) != 0) {
                l14 = null;
            }
            traceable.start(str, str2, str3, str4, l14);
        }

        public static /* synthetic */ void stop$default(Traceable traceable, String str, String str2, String str3, Long l14, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stop");
            }
            if ((i14 & 2) != 0) {
                str2 = null;
            }
            if ((i14 & 8) != 0) {
                l14 = null;
            }
            if ((i14 & 16) != 0) {
                z14 = false;
            }
            traceable.stop(str, str2, str3, l14, z14);
        }
    }

    void addAttributes(@NotNull String viewId, String parentChildName, @NotNull String metricName, @NotNull Map<InterfaceC72669x.a, ? extends Map<String, ? extends Object>> attributes);

    void addAttributes(@NotNull Map<InterfaceC72669x.a, ? extends Map<String, ? extends Object>> attributes);

    void addCustomMetric(@NotNull String viewId, @NotNull String metricName, @NotNull String customMetricName, @NotNull Number value);

    void drop(@NotNull String viewId, String parentChildName, @NotNull String metricName);

    void extendParentSpanTimeout(@NotNull String viewId);

    void start(@NotNull String viewId, String parentChildName, String viewName, @NotNull String metricName, Long millisSinceEpoch);

    void stop(@NotNull String viewId, String parentChildName, @NotNull String metricName, Long millisSinceEpoch, boolean isError);
}
