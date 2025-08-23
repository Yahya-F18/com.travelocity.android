package com.expedia.packages.psr.common.sharedUI.compose.map;

import java.util.List;
import ke.EgdsBasicMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapWrapper.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\b¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/packages/psr/common/sharedUI/compose/map/DynamicMapMarkers;", "", "", "Lke/n0$g;", "markers", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lcom/expedia/packages/psr/common/sharedUI/compose/map/DynamicMapMarkers;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getMarkers", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class DynamicMapMarkers {
    public static final int $stable = 0;

    @NotNull
    private final List<EgdsBasicMap.Marker> markers;

    public DynamicMapMarkers(@NotNull List<EgdsBasicMap.Marker> markers) {
        Intrinsics.checkNotNullParameter(markers, "markers");
        this.markers = markers;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DynamicMapMarkers copy$default(DynamicMapMarkers dynamicMapMarkers, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = dynamicMapMarkers.markers;
        }
        return dynamicMapMarkers.copy(list);
    }

    @NotNull
    public final List<EgdsBasicMap.Marker> component1() {
        return this.markers;
    }

    @NotNull
    public final DynamicMapMarkers copy(@NotNull List<EgdsBasicMap.Marker> markers) {
        Intrinsics.checkNotNullParameter(markers, "markers");
        return new DynamicMapMarkers(markers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DynamicMapMarkers) && Intrinsics.m123810e(this.markers, ((DynamicMapMarkers) other).markers);
    }

    @NotNull
    public final List<EgdsBasicMap.Marker> getMarkers() {
        return this.markers;
    }

    public int hashCode() {
        return this.markers.hashCode();
    }

    @NotNull
    public String toString() {
        return "DynamicMapMarkers(markers=" + this.markers + ")";
    }
}
