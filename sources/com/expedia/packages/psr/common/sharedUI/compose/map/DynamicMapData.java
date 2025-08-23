package com.expedia.packages.psr.common.sharedUI.compose.map;

import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import ke.EgdsBasicMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.on0;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapWrapper.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b+\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b\"\u0010#Jj\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010HÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b&\u0010!J\u0010\u0010'\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010*\u001a\u00020\u00102\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b/\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00100\u001a\u0004\b1\u0010\u0019R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u00102\u001a\u0004\b3\u0010\u001bR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00104\u001a\u0004\b5\u0010\u001dR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u00106\u001a\u0004\b7\u0010\u001fR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u00108\u001a\u0004\b9\u0010!R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010:\u001a\u0004\b\u0011\u0010#¨\u0006;"}, m122960d2 = {"Lcom/expedia/packages/psr/common/sharedUI/compose/map/DynamicMapData;", "", "Lke/n0$a;", "bounds", "Lke/n0$b;", "center", "Lmd0/on0;", "initialViewport", "", "zoom", "Lcom/expedia/packages/psr/common/sharedUI/compose/map/DynamicMapMarkers;", "markerList", "Lke/n0$e;", "config", "", PillElement.JSON_PROPERTY_LABEL, "", "isMapStatic", "<init>", "(Lke/n0$a;Lke/n0$b;Lmd0/on0;Ljava/lang/Integer;Lcom/expedia/packages/psr/common/sharedUI/compose/map/DynamicMapMarkers;Lke/n0$e;Ljava/lang/String;Z)V", "component1", "()Lke/n0$a;", "component2", "()Lke/n0$b;", "component3", "()Lmd0/on0;", "component4", "()Ljava/lang/Integer;", "component5", "()Lcom/expedia/packages/psr/common/sharedUI/compose/map/DynamicMapMarkers;", "component6", "()Lke/n0$e;", "component7", "()Ljava/lang/String;", "component8", "()Z", "copy", "(Lke/n0$a;Lke/n0$b;Lmd0/on0;Ljava/lang/Integer;Lcom/expedia/packages/psr/common/sharedUI/compose/map/DynamicMapMarkers;Lke/n0$e;Ljava/lang/String;Z)Lcom/expedia/packages/psr/common/sharedUI/compose/map/DynamicMapData;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lke/n0$a;", "getBounds", "Lke/n0$b;", "getCenter", "Lmd0/on0;", "getInitialViewport", "Ljava/lang/Integer;", "getZoom", "Lcom/expedia/packages/psr/common/sharedUI/compose/map/DynamicMapMarkers;", "getMarkerList", "Lke/n0$e;", "getConfig", "Ljava/lang/String;", "getLabel", "Z", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class DynamicMapData {
    public static final int $stable = 0;
    private final EgdsBasicMap.Bounds bounds;
    private final EgdsBasicMap.Center center;

    @NotNull
    private final EgdsBasicMap.Config config;
    private final on0 initialViewport;
    private final boolean isMapStatic;
    private final String label;

    @NotNull
    private final DynamicMapMarkers markerList;
    private final Integer zoom;

    public DynamicMapData(EgdsBasicMap.Bounds bounds, EgdsBasicMap.Center center, on0 on0Var, Integer num, @NotNull DynamicMapMarkers markerList, @NotNull EgdsBasicMap.Config config, String str, boolean z14) {
        Intrinsics.checkNotNullParameter(markerList, "markerList");
        Intrinsics.checkNotNullParameter(config, "config");
        this.bounds = bounds;
        this.center = center;
        this.initialViewport = on0Var;
        this.zoom = num;
        this.markerList = markerList;
        this.config = config;
        this.label = str;
        this.isMapStatic = z14;
    }

    public static /* synthetic */ DynamicMapData copy$default(DynamicMapData dynamicMapData, EgdsBasicMap.Bounds bounds, EgdsBasicMap.Center center, on0 on0Var, Integer num, DynamicMapMarkers dynamicMapMarkers, EgdsBasicMap.Config config, String str, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            bounds = dynamicMapData.bounds;
        }
        if ((i14 & 2) != 0) {
            center = dynamicMapData.center;
        }
        if ((i14 & 4) != 0) {
            on0Var = dynamicMapData.initialViewport;
        }
        if ((i14 & 8) != 0) {
            num = dynamicMapData.zoom;
        }
        if ((i14 & 16) != 0) {
            dynamicMapMarkers = dynamicMapData.markerList;
        }
        if ((i14 & 32) != 0) {
            config = dynamicMapData.config;
        }
        if ((i14 & 64) != 0) {
            str = dynamicMapData.label;
        }
        if ((i14 & 128) != 0) {
            z14 = dynamicMapData.isMapStatic;
        }
        String str2 = str;
        boolean z15 = z14;
        DynamicMapMarkers dynamicMapMarkers2 = dynamicMapMarkers;
        EgdsBasicMap.Config config2 = config;
        return dynamicMapData.copy(bounds, center, on0Var, num, dynamicMapMarkers2, config2, str2, z15);
    }

    /* renamed from: component1, reason: from getter */
    public final EgdsBasicMap.Bounds getBounds() {
        return this.bounds;
    }

    /* renamed from: component2, reason: from getter */
    public final EgdsBasicMap.Center getCenter() {
        return this.center;
    }

    /* renamed from: component3, reason: from getter */
    public final on0 getInitialViewport() {
        return this.initialViewport;
    }

    /* renamed from: component4, reason: from getter */
    public final Integer getZoom() {
        return this.zoom;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final DynamicMapMarkers getMarkerList() {
        return this.markerList;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final EgdsBasicMap.Config getConfig() {
        return this.config;
    }

    /* renamed from: component7, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getIsMapStatic() {
        return this.isMapStatic;
    }

    @NotNull
    public final DynamicMapData copy(EgdsBasicMap.Bounds bounds, EgdsBasicMap.Center center, on0 initialViewport, Integer zoom, @NotNull DynamicMapMarkers markerList, @NotNull EgdsBasicMap.Config config, String label, boolean isMapStatic) {
        Intrinsics.checkNotNullParameter(markerList, "markerList");
        Intrinsics.checkNotNullParameter(config, "config");
        return new DynamicMapData(bounds, center, initialViewport, zoom, markerList, config, label, isMapStatic);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DynamicMapData)) {
            return false;
        }
        DynamicMapData dynamicMapData = (DynamicMapData) other;
        return Intrinsics.m123810e(this.bounds, dynamicMapData.bounds) && Intrinsics.m123810e(this.center, dynamicMapData.center) && this.initialViewport == dynamicMapData.initialViewport && Intrinsics.m123810e(this.zoom, dynamicMapData.zoom) && Intrinsics.m123810e(this.markerList, dynamicMapData.markerList) && Intrinsics.m123810e(this.config, dynamicMapData.config) && Intrinsics.m123810e(this.label, dynamicMapData.label) && this.isMapStatic == dynamicMapData.isMapStatic;
    }

    public final EgdsBasicMap.Bounds getBounds() {
        return this.bounds;
    }

    public final EgdsBasicMap.Center getCenter() {
        return this.center;
    }

    @NotNull
    public final EgdsBasicMap.Config getConfig() {
        return this.config;
    }

    public final on0 getInitialViewport() {
        return this.initialViewport;
    }

    public final String getLabel() {
        return this.label;
    }

    @NotNull
    public final DynamicMapMarkers getMarkerList() {
        return this.markerList;
    }

    public final Integer getZoom() {
        return this.zoom;
    }

    public int hashCode() {
        EgdsBasicMap.Bounds bounds = this.bounds;
        int iHashCode = (bounds == null ? 0 : bounds.hashCode()) * 31;
        EgdsBasicMap.Center center = this.center;
        int iHashCode2 = (iHashCode + (center == null ? 0 : center.hashCode())) * 31;
        on0 on0Var = this.initialViewport;
        int iHashCode3 = (iHashCode2 + (on0Var == null ? 0 : on0Var.hashCode())) * 31;
        Integer num = this.zoom;
        int iHashCode4 = (((((iHashCode3 + (num == null ? 0 : num.hashCode())) * 31) + this.markerList.hashCode()) * 31) + this.config.hashCode()) * 31;
        String str = this.label;
        return ((iHashCode4 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.isMapStatic);
    }

    public final boolean isMapStatic() {
        return this.isMapStatic;
    }

    @NotNull
    public String toString() {
        return "DynamicMapData(bounds=" + this.bounds + ", center=" + this.center + ", initialViewport=" + this.initialViewport + ", zoom=" + this.zoom + ", markerList=" + this.markerList + ", config=" + this.config + ", label=" + this.label + ", isMapStatic=" + this.isMapStatic + ")";
    }

    public /* synthetic */ DynamicMapData(EgdsBasicMap.Bounds bounds, EgdsBasicMap.Center center, on0 on0Var, Integer num, DynamicMapMarkers dynamicMapMarkers, EgdsBasicMap.Config config, String str, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : bounds, (i14 & 2) != 0 ? null : center, (i14 & 4) != 0 ? null : on0Var, (i14 & 8) != 0 ? null : num, dynamicMapMarkers, config, str, (i14 & 128) != 0 ? false : z14);
    }
}
