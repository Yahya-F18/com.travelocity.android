package com.expedia.flights.flightsInfoSite.data;

import h42.FlightsInfoSiteErrorModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsInfoSiteLoadingData.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J8\u0010\u0011\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010\u0010¨\u0006!"}, m122960d2 = {"Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteLoadingData;", "", "", "Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteToolbarData;", "toolbarData", "", "journeyContinuationId", "Lh42/c;", "flightsInfoSiteErrorModel", "<init>", "(Ljava/util/List;Ljava/lang/String;Lh42/c;)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "component3", "()Lh42/c;", "copy", "(Ljava/util/List;Ljava/lang/String;Lh42/c;)Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteLoadingData;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getToolbarData", "Ljava/lang/String;", "getJourneyContinuationId", "Lh42/c;", "getFlightsInfoSiteErrorModel", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FlightsInfoSiteLoadingData {
    public static final int $stable = 8;
    private final FlightsInfoSiteErrorModel flightsInfoSiteErrorModel;

    @NotNull
    private final String journeyContinuationId;
    private final List<FlightsInfoSiteToolbarData> toolbarData;

    public FlightsInfoSiteLoadingData(List<FlightsInfoSiteToolbarData> list, @NotNull String journeyContinuationId, FlightsInfoSiteErrorModel flightsInfoSiteErrorModel) {
        Intrinsics.checkNotNullParameter(journeyContinuationId, "journeyContinuationId");
        this.toolbarData = list;
        this.journeyContinuationId = journeyContinuationId;
        this.flightsInfoSiteErrorModel = flightsInfoSiteErrorModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FlightsInfoSiteLoadingData copy$default(FlightsInfoSiteLoadingData flightsInfoSiteLoadingData, List list, String str, FlightsInfoSiteErrorModel flightsInfoSiteErrorModel, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = flightsInfoSiteLoadingData.toolbarData;
        }
        if ((i14 & 2) != 0) {
            str = flightsInfoSiteLoadingData.journeyContinuationId;
        }
        if ((i14 & 4) != 0) {
            flightsInfoSiteErrorModel = flightsInfoSiteLoadingData.flightsInfoSiteErrorModel;
        }
        return flightsInfoSiteLoadingData.copy(list, str, flightsInfoSiteErrorModel);
    }

    public final List<FlightsInfoSiteToolbarData> component1() {
        return this.toolbarData;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getJourneyContinuationId() {
        return this.journeyContinuationId;
    }

    /* renamed from: component3, reason: from getter */
    public final FlightsInfoSiteErrorModel getFlightsInfoSiteErrorModel() {
        return this.flightsInfoSiteErrorModel;
    }

    @NotNull
    public final FlightsInfoSiteLoadingData copy(List<FlightsInfoSiteToolbarData> toolbarData, @NotNull String journeyContinuationId, FlightsInfoSiteErrorModel flightsInfoSiteErrorModel) {
        Intrinsics.checkNotNullParameter(journeyContinuationId, "journeyContinuationId");
        return new FlightsInfoSiteLoadingData(toolbarData, journeyContinuationId, flightsInfoSiteErrorModel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsInfoSiteLoadingData)) {
            return false;
        }
        FlightsInfoSiteLoadingData flightsInfoSiteLoadingData = (FlightsInfoSiteLoadingData) other;
        return Intrinsics.m123810e(this.toolbarData, flightsInfoSiteLoadingData.toolbarData) && Intrinsics.m123810e(this.journeyContinuationId, flightsInfoSiteLoadingData.journeyContinuationId) && Intrinsics.m123810e(this.flightsInfoSiteErrorModel, flightsInfoSiteLoadingData.flightsInfoSiteErrorModel);
    }

    public final FlightsInfoSiteErrorModel getFlightsInfoSiteErrorModel() {
        return this.flightsInfoSiteErrorModel;
    }

    @NotNull
    public final String getJourneyContinuationId() {
        return this.journeyContinuationId;
    }

    public final List<FlightsInfoSiteToolbarData> getToolbarData() {
        return this.toolbarData;
    }

    public int hashCode() {
        List<FlightsInfoSiteToolbarData> list = this.toolbarData;
        int iHashCode = (((list == null ? 0 : list.hashCode()) * 31) + this.journeyContinuationId.hashCode()) * 31;
        FlightsInfoSiteErrorModel flightsInfoSiteErrorModel = this.flightsInfoSiteErrorModel;
        return iHashCode + (flightsInfoSiteErrorModel != null ? flightsInfoSiteErrorModel.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsInfoSiteLoadingData(toolbarData=" + this.toolbarData + ", journeyContinuationId=" + this.journeyContinuationId + ", flightsInfoSiteErrorModel=" + this.flightsInfoSiteErrorModel + ")";
    }

    public /* synthetic */ FlightsInfoSiteLoadingData(List list, String str, FlightsInfoSiteErrorModel flightsInfoSiteErrorModel, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? C41063f.m123527n() : list, str, flightsInfoSiteErrorModel);
    }
}
