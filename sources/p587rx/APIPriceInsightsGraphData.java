package p587rx;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: APIPriceInsightsGraphData.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lrx/o3;", "Lma/m0;", "", "__typename", "Lrx/p3;", "aPIPriceInsightsGraphDataDottedLine", "Lrx/w3;", "aPIPriceInsightsGraphDataSolidLine", "Lrx/t3;", "aPIPriceInsightsGraphDataMarker", "<init>", "(Ljava/lang/String;Lrx/p3;Lrx/w3;Lrx/t3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lrx/p3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lrx/p3;", PhoneLaunchActivity.TAG, "Lrx/w3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lrx/w3;", "g", "Lrx/t3;", "b", "()Lrx/t3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rx.o3, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class APIPriceInsightsGraphData implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final APIPriceInsightsGraphDataDottedLine aPIPriceInsightsGraphDataDottedLine;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final APIPriceInsightsGraphDataSolidLine aPIPriceInsightsGraphDataSolidLine;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final APIPriceInsightsGraphDataMarker aPIPriceInsightsGraphDataMarker;

    public APIPriceInsightsGraphData(@NotNull String __typename, APIPriceInsightsGraphDataDottedLine aPIPriceInsightsGraphDataDottedLine, APIPriceInsightsGraphDataSolidLine aPIPriceInsightsGraphDataSolidLine, APIPriceInsightsGraphDataMarker aPIPriceInsightsGraphDataMarker) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.aPIPriceInsightsGraphDataDottedLine = aPIPriceInsightsGraphDataDottedLine;
        this.aPIPriceInsightsGraphDataSolidLine = aPIPriceInsightsGraphDataSolidLine;
        this.aPIPriceInsightsGraphDataMarker = aPIPriceInsightsGraphDataMarker;
    }

    /* renamed from: a, reason: from getter */
    public final APIPriceInsightsGraphDataDottedLine getAPIPriceInsightsGraphDataDottedLine() {
        return this.aPIPriceInsightsGraphDataDottedLine;
    }

    /* renamed from: b, reason: from getter */
    public final APIPriceInsightsGraphDataMarker getAPIPriceInsightsGraphDataMarker() {
        return this.aPIPriceInsightsGraphDataMarker;
    }

    /* renamed from: c, reason: from getter */
    public final APIPriceInsightsGraphDataSolidLine getAPIPriceInsightsGraphDataSolidLine() {
        return this.aPIPriceInsightsGraphDataSolidLine;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof APIPriceInsightsGraphData)) {
            return false;
        }
        APIPriceInsightsGraphData aPIPriceInsightsGraphData = (APIPriceInsightsGraphData) other;
        return Intrinsics.m123810e(this.__typename, aPIPriceInsightsGraphData.__typename) && Intrinsics.m123810e(this.aPIPriceInsightsGraphDataDottedLine, aPIPriceInsightsGraphData.aPIPriceInsightsGraphDataDottedLine) && Intrinsics.m123810e(this.aPIPriceInsightsGraphDataSolidLine, aPIPriceInsightsGraphData.aPIPriceInsightsGraphDataSolidLine) && Intrinsics.m123810e(this.aPIPriceInsightsGraphDataMarker, aPIPriceInsightsGraphData.aPIPriceInsightsGraphDataMarker);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        APIPriceInsightsGraphDataDottedLine aPIPriceInsightsGraphDataDottedLine = this.aPIPriceInsightsGraphDataDottedLine;
        int iHashCode2 = (iHashCode + (aPIPriceInsightsGraphDataDottedLine == null ? 0 : aPIPriceInsightsGraphDataDottedLine.hashCode())) * 31;
        APIPriceInsightsGraphDataSolidLine aPIPriceInsightsGraphDataSolidLine = this.aPIPriceInsightsGraphDataSolidLine;
        int iHashCode3 = (iHashCode2 + (aPIPriceInsightsGraphDataSolidLine == null ? 0 : aPIPriceInsightsGraphDataSolidLine.hashCode())) * 31;
        APIPriceInsightsGraphDataMarker aPIPriceInsightsGraphDataMarker = this.aPIPriceInsightsGraphDataMarker;
        return iHashCode3 + (aPIPriceInsightsGraphDataMarker != null ? aPIPriceInsightsGraphDataMarker.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "APIPriceInsightsGraphData(__typename=" + this.__typename + ", aPIPriceInsightsGraphDataDottedLine=" + this.aPIPriceInsightsGraphDataDottedLine + ", aPIPriceInsightsGraphDataSolidLine=" + this.aPIPriceInsightsGraphDataSolidLine + ", aPIPriceInsightsGraphDataMarker=" + this.aPIPriceInsightsGraphDataMarker + ")";
    }
}
