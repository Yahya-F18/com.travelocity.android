package com.expedia.performance.rum.traceable;

import com.expedia.bookings.androidcommon.connectivity.AndroidNetworkConnectivity;
import com.expedia.bookings.androidcommon.extensions.GenericExtensionKt;
import com.expedia.performance.rum.providers.DatadogRumTraceProvider;
import com.expedia.performance.rum.providers.DefaultDatadogRumTraceProvider;
import com.expedia.performance.rum.traceable.Traceable;
import com.expedia.performance.rum.utils.GeoLocationResult;
import com.expedia.performance.rum.utils.GeoLocator;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tj0.InterfaceC72669x;

/* compiled from: DatadogPerformanceTracer.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ=\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J;\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJK\u0010 \u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\n2 \u0010\u001f\u001a\u001c\u0012\u0004\u0012\u00020\u001d\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001c0\u001cH\u0016¢\u0006\u0004\b \u0010!J1\u0010 \u001a\u00020\u00112 \u0010\u001f\u001a\u001c\u0012\u0004\u0012\u00020\u001d\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001c0\u001cH\u0016¢\u0006\u0004\b \u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010%¨\u0006&"}, m122960d2 = {"Lcom/expedia/performance/rum/traceable/DatadogPerformanceTracer;", "Lcom/expedia/performance/rum/traceable/Traceable;", "Lcom/expedia/performance/rum/providers/DatadogRumTraceProvider;", "datadogRumTraceProvider", "Lcom/expedia/performance/rum/utils/GeoLocator;", "geoLocator", "Lcom/expedia/bookings/androidcommon/connectivity/AndroidNetworkConnectivity;", "androidNetworkConnectivity", "<init>", "(Lcom/expedia/performance/rum/providers/DatadogRumTraceProvider;Lcom/expedia/performance/rum/utils/GeoLocator;Lcom/expedia/bookings/androidcommon/connectivity/AndroidNetworkConnectivity;)V", "", "viewId", "parentChildName", "viewName", "metricName", "", "millisSinceEpoch", "", "start", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "", "isError", "stop", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Z)V", "drop", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "extendParentSpanTimeout", "(Ljava/lang/String;)V", "", "Ltj0/x$a;", "", C20314k.a.f69536h, "addAttributes", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "(Ljava/util/Map;)V", "Lcom/expedia/performance/rum/providers/DatadogRumTraceProvider;", "Lcom/expedia/performance/rum/utils/GeoLocator;", "Lcom/expedia/bookings/androidcommon/connectivity/AndroidNetworkConnectivity;", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class DatadogPerformanceTracer implements Traceable {

    @NotNull
    private final AndroidNetworkConnectivity androidNetworkConnectivity;

    @NotNull
    private final DatadogRumTraceProvider datadogRumTraceProvider;

    @NotNull
    private final GeoLocator geoLocator;

    public DatadogPerformanceTracer(@NotNull DatadogRumTraceProvider datadogRumTraceProvider, @NotNull GeoLocator geoLocator, @NotNull AndroidNetworkConnectivity androidNetworkConnectivity) {
        Intrinsics.checkNotNullParameter(datadogRumTraceProvider, "datadogRumTraceProvider");
        Intrinsics.checkNotNullParameter(geoLocator, "geoLocator");
        Intrinsics.checkNotNullParameter(androidNetworkConnectivity, "androidNetworkConnectivity");
        this.datadogRumTraceProvider = datadogRumTraceProvider;
        this.geoLocator = geoLocator;
        this.androidNetworkConnectivity = androidNetworkConnectivity;
    }

    @Override // com.expedia.performance.rum.traceable.Traceable
    public void addAttributes(@NotNull String viewId, String parentChildName, @NotNull String metricName, @NotNull Map<InterfaceC72669x.a, ? extends Map<String, ? extends Object>> attributes) {
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Map<String, ? extends Object> mapM123590j = attributes.get(InterfaceC72669x.a.f293464d);
        if (mapM123590j == null) {
            mapM123590j = C41077t.m123590j();
        }
        Map<String, ? extends Object> mapM123590j2 = attributes.get(InterfaceC72669x.a.f293467g);
        if (mapM123590j2 == null) {
            mapM123590j2 = C41077t.m123590j();
        }
        Map mapM123597q = C41077t.m123597q(mapM123590j, mapM123590j2);
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41076s.m123583e(mapM123597q.size()));
        for (Map.Entry entry : mapM123597q.entrySet()) {
            linkedHashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
        }
        DatadogRumTraceProvider datadogRumTraceProvider = this.datadogRumTraceProvider;
        DefaultDatadogRumTraceProvider defaultDatadogRumTraceProvider = datadogRumTraceProvider instanceof DefaultDatadogRumTraceProvider ? (DefaultDatadogRumTraceProvider) datadogRumTraceProvider : null;
        if (defaultDatadogRumTraceProvider != null) {
            defaultDatadogRumTraceProvider.setChildSpanTags(viewId, parentChildName, metricName, linkedHashMap);
        }
    }

    @Override // com.expedia.performance.rum.traceable.Traceable
    public void addCustomMetric(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Number number) {
        Traceable.DefaultImpls.addCustomMetric(this, str, str2, str3, number);
    }

    @Override // com.expedia.performance.rum.traceable.Traceable
    public void drop(@NotNull String viewId, String parentChildName, @NotNull String metricName) {
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        DatadogRumTraceProvider datadogRumTraceProvider = this.datadogRumTraceProvider;
        DefaultDatadogRumTraceProvider defaultDatadogRumTraceProvider = datadogRumTraceProvider instanceof DefaultDatadogRumTraceProvider ? (DefaultDatadogRumTraceProvider) datadogRumTraceProvider : null;
        if (defaultDatadogRumTraceProvider != null) {
            defaultDatadogRumTraceProvider.dropChildSpan(viewId, parentChildName, metricName);
        }
    }

    @Override // com.expedia.performance.rum.traceable.Traceable
    public void extendParentSpanTimeout(@NotNull String viewId) {
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        DatadogRumTraceProvider datadogRumTraceProvider = this.datadogRumTraceProvider;
        DefaultDatadogRumTraceProvider defaultDatadogRumTraceProvider = datadogRumTraceProvider instanceof DefaultDatadogRumTraceProvider ? (DefaultDatadogRumTraceProvider) datadogRumTraceProvider : null;
        if (defaultDatadogRumTraceProvider != null) {
            defaultDatadogRumTraceProvider.extendParentSpanTimeout(viewId);
        }
    }

    @Override // com.expedia.performance.rum.traceable.Traceable
    public void start(@NotNull String viewId, String parentChildName, String viewName, @NotNull String metricName, Long millisSinceEpoch) {
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        DatadogRumTraceProvider datadogRumTraceProvider = this.datadogRumTraceProvider;
        DefaultDatadogRumTraceProvider defaultDatadogRumTraceProvider = datadogRumTraceProvider instanceof DefaultDatadogRumTraceProvider ? (DefaultDatadogRumTraceProvider) datadogRumTraceProvider : null;
        if (defaultDatadogRumTraceProvider != null) {
            GeoLocationResult lastLocation = this.geoLocator.getLastLocation();
            Pair pairM122991a = TuplesKt.m122991a("geo.country_iso_code", lastLocation != null ? lastLocation.getCountryCode() : null);
            GeoLocationResult lastLocation2 = this.geoLocator.getLastLocation();
            Pair pairM122991a2 = TuplesKt.m122991a("geo.postal_code", lastLocation2 != null ? lastLocation2.getPostalCode() : null);
            GeoLocationResult lastLocation3 = this.geoLocator.getLastLocation();
            Map mapM123594n = C41077t.m123594n(pairM122991a, pairM122991a2, TuplesKt.m122991a("geo.continent", lastLocation3 != null ? lastLocation3.getContinent() : null), TuplesKt.m122991a("networkType", this.androidNetworkConnectivity.connectionType().name()), TuplesKt.m122991a("screen_id", viewName));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : mapM123594n.entrySet()) {
                if (GenericExtensionKt.isNotNull((String) entry.getValue())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(C41076s.m123583e(linkedHashMap.size()));
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                Object key = entry2.getKey();
                Object value = entry2.getValue();
                Intrinsics.m123812g(value);
                linkedHashMap2.put(key, (String) value);
            }
            defaultDatadogRumTraceProvider.startChildSpan(viewId, parentChildName, metricName, linkedHashMap2, millisSinceEpoch);
        }
    }

    @Override // com.expedia.performance.rum.traceable.Traceable
    public void stop(@NotNull String viewId, String parentChildName, @NotNull String metricName, Long millisSinceEpoch, boolean isError) {
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        DatadogRumTraceProvider datadogRumTraceProvider = this.datadogRumTraceProvider;
        DefaultDatadogRumTraceProvider defaultDatadogRumTraceProvider = datadogRumTraceProvider instanceof DefaultDatadogRumTraceProvider ? (DefaultDatadogRumTraceProvider) datadogRumTraceProvider : null;
        if (defaultDatadogRumTraceProvider != null) {
            defaultDatadogRumTraceProvider.stopChildSpan(viewId, parentChildName, metricName, millisSinceEpoch, isError);
        }
    }

    @Override // com.expedia.performance.rum.traceable.Traceable
    public void addAttributes(@NotNull Map<InterfaceC72669x.a, ? extends Map<String, ? extends Object>> attributes) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Map<String, ? extends Object> mapM123590j = attributes.get(InterfaceC72669x.a.f293464d);
        if (mapM123590j == null) {
            mapM123590j = C41077t.m123590j();
        }
        Map<String, ? extends Object> mapM123590j2 = attributes.get(InterfaceC72669x.a.f293467g);
        if (mapM123590j2 == null) {
            mapM123590j2 = C41077t.m123590j();
        }
        Map<String, ? extends Object> mapM123597q = C41077t.m123597q(mapM123590j, mapM123590j2);
        DatadogRumTraceProvider datadogRumTraceProvider = this.datadogRumTraceProvider;
        DefaultDatadogRumTraceProvider defaultDatadogRumTraceProvider = datadogRumTraceProvider instanceof DefaultDatadogRumTraceProvider ? (DefaultDatadogRumTraceProvider) datadogRumTraceProvider : null;
        if (defaultDatadogRumTraceProvider != null) {
            defaultDatadogRumTraceProvider.setSpanTags(mapM123597q);
        }
    }
}
