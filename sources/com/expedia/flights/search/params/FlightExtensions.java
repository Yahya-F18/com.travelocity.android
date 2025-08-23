package com.expedia.flights.search.params;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsSearchResultsData.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003\u0012\u001a\u0010\u0005\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00030\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003J\u0019\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00030\u0006HÆ\u0003JA\u0010\u0010\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00032\u001c\b\u0002\u0010\u0005\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00030\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001R!\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR%\u0010\u0005\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/flights/search/params/FlightExtensions;", "", "resultTrackExtension", "", "", "extensionList", "", "<init>", "(Ljava/util/Map;Ljava/util/List;)V", "getResultTrackExtension", "()Ljava/util/Map;", "getExtensionList", "()Ljava/util/List;", "getLatestExtensionOrNull", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FlightExtensions {
    public static final int $stable = 8;

    @NotNull
    private final List<Map<String, Object>> extensionList;
    private final Map<String, Object> resultTrackExtension;

    /* JADX WARN: Multi-variable type inference failed */
    public FlightExtensions(Map<String, ? extends Object> map, @NotNull List<? extends Map<String, ? extends Object>> extensionList) {
        Intrinsics.checkNotNullParameter(extensionList, "extensionList");
        this.resultTrackExtension = map;
        this.extensionList = extensionList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FlightExtensions copy$default(FlightExtensions flightExtensions, Map map, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            map = flightExtensions.resultTrackExtension;
        }
        if ((i14 & 2) != 0) {
            list = flightExtensions.extensionList;
        }
        return flightExtensions.copy(map, list);
    }

    public final Map<String, Object> component1() {
        return this.resultTrackExtension;
    }

    @NotNull
    public final List<Map<String, Object>> component2() {
        return this.extensionList;
    }

    @NotNull
    public final FlightExtensions copy(Map<String, ? extends Object> resultTrackExtension, @NotNull List<? extends Map<String, ? extends Object>> extensionList) {
        Intrinsics.checkNotNullParameter(extensionList, "extensionList");
        return new FlightExtensions(resultTrackExtension, extensionList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightExtensions)) {
            return false;
        }
        FlightExtensions flightExtensions = (FlightExtensions) other;
        return Intrinsics.m123810e(this.resultTrackExtension, flightExtensions.resultTrackExtension) && Intrinsics.m123810e(this.extensionList, flightExtensions.extensionList);
    }

    @NotNull
    public final List<Map<String, Object>> getExtensionList() {
        return this.extensionList;
    }

    public final Map<String, Object> getLatestExtensionOrNull() {
        return (Map) CollectionsKt.m123306I0(this.extensionList);
    }

    public final Map<String, Object> getResultTrackExtension() {
        return this.resultTrackExtension;
    }

    public int hashCode() {
        Map<String, Object> map = this.resultTrackExtension;
        return ((map == null ? 0 : map.hashCode()) * 31) + this.extensionList.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightExtensions(resultTrackExtension=" + this.resultTrackExtension + ", extensionList=" + this.extensionList + ")";
    }
}
