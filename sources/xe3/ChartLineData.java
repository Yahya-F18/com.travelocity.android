package xe3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ChartLineData.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001B¥\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0002\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0002\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u001f\u0010'R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b!\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b,\u0010*R%\u0010\u000b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0002\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010 \u001a\u0004\b-\u0010\"R%\u0010\f\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0002\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010 \u001a\u0004\b%\u0010\"R\u0019\u0010\r\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b+\u0010/R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u0010\u001aR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b0\u00104R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b$\u00105\u001a\u0004\b#\u00106¨\u00067"}, m122960d2 = {"Lxe3/a;", "", "", "Lxe3/d;", "horizontalLegends", "verticalLegends", "averagePriceLegend", "Lxe3/f;", "shadingSolid", "shadingHatch", "Lxe3/j;", "solidLinePoints", "dottedLinePoints", "markerPoint", "", "totalHorizontalPoints", "Lxe3/c;", "textMessage", "Lxe3/g;", "avgPriceLabel", "<init>", "(Ljava/util/List;Ljava/util/List;Lxe3/d;Lxe3/f;Lxe3/f;Ljava/util/List;Ljava/util/List;Lxe3/j;ILxe3/c;Lxe3/g;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "d", "()Ljava/util/List;", "b", "k", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lxe3/d;", "()Lxe3/d;", "Lxe3/f;", "g", "()Lxe3/f;", "e", PhoneLaunchActivity.TAG, "h", "Lxe3/j;", "()Lxe3/j;", "i", "I", "j", "Lxe3/c;", "()Lxe3/c;", "Lxe3/g;", "()Lxe3/g;", "price-tracking-and-predictions_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: xe3.a, reason: from toString */
/* loaded from: classes9.dex */
public final /* data */ class ChartLineData {

    /* renamed from: l */
    public static final int f341199l = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Legend> horizontalLegends;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Legend> verticalLegends;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Legend averagePriceLegend;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final TimeSeriesGraphArea shadingSolid;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final TimeSeriesGraphArea shadingHatch;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<List<TimeSeriesGraphPoint>> solidLinePoints;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<List<TimeSeriesGraphPoint>> dottedLinePoints;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final TimeSeriesGraphPoint markerPoint;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final int totalHorizontalPoints;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final IconTextMessage textMessage;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final TimeSeriesGraphBubble avgPriceLabel;

    /* JADX WARN: Multi-variable type inference failed */
    public ChartLineData(@NotNull List<Legend> horizontalLegends, @NotNull List<Legend> verticalLegends, Legend legend, TimeSeriesGraphArea timeSeriesGraphArea, TimeSeriesGraphArea timeSeriesGraphArea2, List<? extends List<TimeSeriesGraphPoint>> list, List<? extends List<TimeSeriesGraphPoint>> list2, TimeSeriesGraphPoint timeSeriesGraphPoint, int i14, IconTextMessage iconTextMessage, TimeSeriesGraphBubble timeSeriesGraphBubble) {
        Intrinsics.checkNotNullParameter(horizontalLegends, "horizontalLegends");
        Intrinsics.checkNotNullParameter(verticalLegends, "verticalLegends");
        this.horizontalLegends = horizontalLegends;
        this.verticalLegends = verticalLegends;
        this.averagePriceLegend = legend;
        this.shadingSolid = timeSeriesGraphArea;
        this.shadingHatch = timeSeriesGraphArea2;
        this.solidLinePoints = list;
        this.dottedLinePoints = list2;
        this.markerPoint = timeSeriesGraphPoint;
        this.totalHorizontalPoints = i14;
        this.textMessage = iconTextMessage;
        this.avgPriceLabel = timeSeriesGraphBubble;
    }

    /* renamed from: a, reason: from getter */
    public final Legend getAveragePriceLegend() {
        return this.averagePriceLegend;
    }

    /* renamed from: b, reason: from getter */
    public final TimeSeriesGraphBubble getAvgPriceLabel() {
        return this.avgPriceLabel;
    }

    /* renamed from: c */
    public final List<List<TimeSeriesGraphPoint>> m261063c() {
        return this.dottedLinePoints;
    }

    @NotNull
    /* renamed from: d */
    public final List<Legend> m261064d() {
        return this.horizontalLegends;
    }

    /* renamed from: e, reason: from getter */
    public final TimeSeriesGraphPoint getMarkerPoint() {
        return this.markerPoint;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChartLineData)) {
            return false;
        }
        ChartLineData chartLineData = (ChartLineData) other;
        return Intrinsics.m123810e(this.horizontalLegends, chartLineData.horizontalLegends) && Intrinsics.m123810e(this.verticalLegends, chartLineData.verticalLegends) && Intrinsics.m123810e(this.averagePriceLegend, chartLineData.averagePriceLegend) && Intrinsics.m123810e(this.shadingSolid, chartLineData.shadingSolid) && Intrinsics.m123810e(this.shadingHatch, chartLineData.shadingHatch) && Intrinsics.m123810e(this.solidLinePoints, chartLineData.solidLinePoints) && Intrinsics.m123810e(this.dottedLinePoints, chartLineData.dottedLinePoints) && Intrinsics.m123810e(this.markerPoint, chartLineData.markerPoint) && this.totalHorizontalPoints == chartLineData.totalHorizontalPoints && Intrinsics.m123810e(this.textMessage, chartLineData.textMessage) && Intrinsics.m123810e(this.avgPriceLabel, chartLineData.avgPriceLabel);
    }

    /* renamed from: f, reason: from getter */
    public final TimeSeriesGraphArea getShadingHatch() {
        return this.shadingHatch;
    }

    /* renamed from: g, reason: from getter */
    public final TimeSeriesGraphArea getShadingSolid() {
        return this.shadingSolid;
    }

    /* renamed from: h */
    public final List<List<TimeSeriesGraphPoint>> m261068h() {
        return this.solidLinePoints;
    }

    public int hashCode() {
        int iHashCode = ((this.horizontalLegends.hashCode() * 31) + this.verticalLegends.hashCode()) * 31;
        Legend legend = this.averagePriceLegend;
        int iHashCode2 = (iHashCode + (legend == null ? 0 : legend.hashCode())) * 31;
        TimeSeriesGraphArea timeSeriesGraphArea = this.shadingSolid;
        int iHashCode3 = (iHashCode2 + (timeSeriesGraphArea == null ? 0 : timeSeriesGraphArea.hashCode())) * 31;
        TimeSeriesGraphArea timeSeriesGraphArea2 = this.shadingHatch;
        int iHashCode4 = (iHashCode3 + (timeSeriesGraphArea2 == null ? 0 : timeSeriesGraphArea2.hashCode())) * 31;
        List<List<TimeSeriesGraphPoint>> list = this.solidLinePoints;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<List<TimeSeriesGraphPoint>> list2 = this.dottedLinePoints;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        TimeSeriesGraphPoint timeSeriesGraphPoint = this.markerPoint;
        int iHashCode7 = (((iHashCode6 + (timeSeriesGraphPoint == null ? 0 : timeSeriesGraphPoint.hashCode())) * 31) + Integer.hashCode(this.totalHorizontalPoints)) * 31;
        IconTextMessage iconTextMessage = this.textMessage;
        int iHashCode8 = (iHashCode7 + (iconTextMessage == null ? 0 : iconTextMessage.hashCode())) * 31;
        TimeSeriesGraphBubble timeSeriesGraphBubble = this.avgPriceLabel;
        return iHashCode8 + (timeSeriesGraphBubble != null ? timeSeriesGraphBubble.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final IconTextMessage getTextMessage() {
        return this.textMessage;
    }

    /* renamed from: j, reason: from getter */
    public final int getTotalHorizontalPoints() {
        return this.totalHorizontalPoints;
    }

    @NotNull
    /* renamed from: k */
    public final List<Legend> m261071k() {
        return this.verticalLegends;
    }

    @NotNull
    public String toString() {
        return "ChartLineData(horizontalLegends=" + this.horizontalLegends + ", verticalLegends=" + this.verticalLegends + ", averagePriceLegend=" + this.averagePriceLegend + ", shadingSolid=" + this.shadingSolid + ", shadingHatch=" + this.shadingHatch + ", solidLinePoints=" + this.solidLinePoints + ", dottedLinePoints=" + this.dottedLinePoints + ", markerPoint=" + this.markerPoint + ", totalHorizontalPoints=" + this.totalHorizontalPoints + ", textMessage=" + this.textMessage + ", avgPriceLabel=" + this.avgPriceLabel + ")";
    }

    public /* synthetic */ ChartLineData(List list, List list2, Legend legend, TimeSeriesGraphArea timeSeriesGraphArea, TimeSeriesGraphArea timeSeriesGraphArea2, List list3, List list4, TimeSeriesGraphPoint timeSeriesGraphPoint, int i14, IconTextMessage iconTextMessage, TimeSeriesGraphBubble timeSeriesGraphBubble, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, (i15 & 4) != 0 ? null : legend, (i15 & 8) != 0 ? null : timeSeriesGraphArea, (i15 & 16) != 0 ? null : timeSeriesGraphArea2, (i15 & 32) != 0 ? null : list3, (i15 & 64) != 0 ? null : list4, (i15 & 128) != 0 ? null : timeSeriesGraphPoint, (i15 & 256) != 0 ? 0 : i14, (i15 & 512) != 0 ? null : iconTextMessage, (i15 & 1024) != 0 ? null : timeSeriesGraphBubble);
    }
}
