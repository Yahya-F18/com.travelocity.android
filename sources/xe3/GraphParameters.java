package xe3;

import androidx.compose.p019ui.graphics.Color;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: ChartLineData.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001BÈ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010)\u001a\u0004\b-\u0010+R \u0010\u0006\u001a\u00020\u00058\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b.\u0010)\u001a\u0004\b/\u0010+R \u0010\u0007\u001a\u00020\u00058\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b0\u0010)\u001a\u0004\b0\u0010+R \u0010\t\u001a\u00020\b8\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b-\u00101\u001a\u0004\b2\u00103R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b2\u0010)\u001a\u0004\b4\u0010+R \u0010\u000b\u001a\u00020\b8\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b4\u00101\u001a\u0004\b5\u00103R \u0010\f\u001a\u00020\b8\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b6\u00101\u001a\u0004\b7\u00103R \u0010\r\u001a\u00020\b8\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b8\u00101\u001a\u0004\b(\u00103R \u0010\u000e\u001a\u00020\b8\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b9\u00101\u001a\u0004\b.\u00103R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b:\u0010)\u001a\u0004\b:\u0010+R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b;\u0010)\u001a\u0004\b,\u0010+R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b5\u0010<\u001a\u0004\b;\u0010=R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b>\u0010)\u001a\u0004\b?\u0010+R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b@\u0010)\u001a\u0004\bA\u0010+R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bB\u0010)\u001a\u0004\b>\u0010+R\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bC\u0010)\u001a\u0004\b6\u0010+R\"\u0010\u0017\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010)\u001a\u0004\b9\u0010+\"\u0004\bD\u0010ER\"\u0010\u0018\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010)\u001a\u0004\b8\u0010+\"\u0004\bF\u0010ER\u0017\u0010\u0019\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b7\u0010)\u001a\u0004\bB\u0010+R\u0017\u0010\u001a\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bF\u0010)\u001a\u0004\b@\u0010+R\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bD\u0010)\u001a\u0004\bC\u0010+\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006G"}, m122960d2 = {"Lxe3/b;", "", "", "tierHeight", "graphHeight", "Ll2/h;", "tierMarginTopBottomDp", "graphBoxHeightDp", "Landroidx/compose/ui/graphics/Color;", "graphLineColor", "graphLineWidth", "markerLineColor", "verticalLegendLineColor", "averageLegendLineColor", "averageShadeColor", "legendLineHeight", "averageLineHeight", "Lxe3/i;", "marker", "avgLabelFontSize", "bubbleCorner", "pinX", "graphStartX", "horizontalRatio", "graphViewWidth", "predictionDashIntervalStart", "predictionDashIntervalEnd", "shadeAreaAlpha", "<init>", "(FFFFJFJJJJFFLxe3/i;FFFFFFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "r", "()F", "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "s", "d", "J", PhoneLaunchActivity.TAG, "()J", "g", "m", "h", "t", "i", "j", "k", "l", "Lxe3/i;", "()Lxe3/i;", "n", "getAvgLabelFontSize", "o", "getBubbleCorner", "p", "q", Defaults.ABLY_VERSION_PARAM, "(F)V", "u", "price-tracking-and-predictions_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: xe3.b, reason: from toString */
/* loaded from: classes9.dex */
public final /* data */ class GraphParameters {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float tierHeight;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float graphHeight;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float tierMarginTopBottomDp;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final float graphBoxHeightDp;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final long graphLineColor;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final float graphLineWidth;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final long markerLineColor;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final long verticalLegendLineColor;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final long averageLegendLineColor;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final long averageShadeColor;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final float legendLineHeight;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final float averageLineHeight;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final TimeSeriesGraphMarker marker;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final float avgLabelFontSize;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final float bubbleCorner;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final float pinX;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final float graphStartX;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    public float horizontalRatio;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    public float graphViewWidth;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    public final float predictionDashIntervalStart;

    /* renamed from: u, reason: from kotlin metadata and from toString */
    public final float predictionDashIntervalEnd;

    /* renamed from: v, reason: from kotlin metadata and from toString */
    public final float shadeAreaAlpha;

    public /* synthetic */ GraphParameters(float f14, float f15, float f16, float f17, long j14, float f18, long j15, long j16, long j17, long j18, float f19, float f24, TimeSeriesGraphMarker timeSeriesGraphMarker, float f25, float f26, float f27, float f28, float f29, float f34, float f35, float f36, float f37, DefaultConstructorMarker defaultConstructorMarker) {
        this(f14, f15, f16, f17, j14, f18, j15, j16, j17, j18, f19, f24, timeSeriesGraphMarker, f25, f26, f27, f28, f29, f34, f35, f36, f37);
    }

    /* renamed from: a, reason: from getter */
    public final long getAverageLegendLineColor() {
        return this.averageLegendLineColor;
    }

    /* renamed from: b, reason: from getter */
    public final float getAverageLineHeight() {
        return this.averageLineHeight;
    }

    /* renamed from: c, reason: from getter */
    public final long getAverageShadeColor() {
        return this.averageShadeColor;
    }

    /* renamed from: d, reason: from getter */
    public final float getGraphBoxHeightDp() {
        return this.graphBoxHeightDp;
    }

    /* renamed from: e, reason: from getter */
    public final float getGraphHeight() {
        return this.graphHeight;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GraphParameters)) {
            return false;
        }
        GraphParameters graphParameters = (GraphParameters) other;
        return Float.compare(this.tierHeight, graphParameters.tierHeight) == 0 && Float.compare(this.graphHeight, graphParameters.graphHeight) == 0 && C42759h.m134764r(this.tierMarginTopBottomDp, graphParameters.tierMarginTopBottomDp) && C42759h.m134764r(this.graphBoxHeightDp, graphParameters.graphBoxHeightDp) && Color.m13122p(this.graphLineColor, graphParameters.graphLineColor) && Float.compare(this.graphLineWidth, graphParameters.graphLineWidth) == 0 && Color.m13122p(this.markerLineColor, graphParameters.markerLineColor) && Color.m13122p(this.verticalLegendLineColor, graphParameters.verticalLegendLineColor) && Color.m13122p(this.averageLegendLineColor, graphParameters.averageLegendLineColor) && Color.m13122p(this.averageShadeColor, graphParameters.averageShadeColor) && Float.compare(this.legendLineHeight, graphParameters.legendLineHeight) == 0 && Float.compare(this.averageLineHeight, graphParameters.averageLineHeight) == 0 && Intrinsics.m123810e(this.marker, graphParameters.marker) && Float.compare(this.avgLabelFontSize, graphParameters.avgLabelFontSize) == 0 && Float.compare(this.bubbleCorner, graphParameters.bubbleCorner) == 0 && Float.compare(this.pinX, graphParameters.pinX) == 0 && Float.compare(this.graphStartX, graphParameters.graphStartX) == 0 && Float.compare(this.horizontalRatio, graphParameters.horizontalRatio) == 0 && Float.compare(this.graphViewWidth, graphParameters.graphViewWidth) == 0 && Float.compare(this.predictionDashIntervalStart, graphParameters.predictionDashIntervalStart) == 0 && Float.compare(this.predictionDashIntervalEnd, graphParameters.predictionDashIntervalEnd) == 0 && Float.compare(this.shadeAreaAlpha, graphParameters.shadeAreaAlpha) == 0;
    }

    /* renamed from: f, reason: from getter */
    public final long getGraphLineColor() {
        return this.graphLineColor;
    }

    /* renamed from: g, reason: from getter */
    public final float getGraphLineWidth() {
        return this.graphLineWidth;
    }

    /* renamed from: h, reason: from getter */
    public final float getGraphStartX() {
        return this.graphStartX;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((Float.hashCode(this.tierHeight) * 31) + Float.hashCode(this.graphHeight)) * 31) + C42759h.m134765t(this.tierMarginTopBottomDp)) * 31) + C42759h.m134765t(this.graphBoxHeightDp)) * 31) + Color.m13128v(this.graphLineColor)) * 31) + Float.hashCode(this.graphLineWidth)) * 31) + Color.m13128v(this.markerLineColor)) * 31) + Color.m13128v(this.verticalLegendLineColor)) * 31) + Color.m13128v(this.averageLegendLineColor)) * 31) + Color.m13128v(this.averageShadeColor)) * 31) + Float.hashCode(this.legendLineHeight)) * 31) + Float.hashCode(this.averageLineHeight)) * 31) + this.marker.hashCode()) * 31) + Float.hashCode(this.avgLabelFontSize)) * 31) + Float.hashCode(this.bubbleCorner)) * 31) + Float.hashCode(this.pinX)) * 31) + Float.hashCode(this.graphStartX)) * 31) + Float.hashCode(this.horizontalRatio)) * 31) + Float.hashCode(this.graphViewWidth)) * 31) + Float.hashCode(this.predictionDashIntervalStart)) * 31) + Float.hashCode(this.predictionDashIntervalEnd)) * 31) + Float.hashCode(this.shadeAreaAlpha);
    }

    /* renamed from: i, reason: from getter */
    public final float getGraphViewWidth() {
        return this.graphViewWidth;
    }

    /* renamed from: j, reason: from getter */
    public final float getHorizontalRatio() {
        return this.horizontalRatio;
    }

    /* renamed from: k, reason: from getter */
    public final float getLegendLineHeight() {
        return this.legendLineHeight;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final TimeSeriesGraphMarker getMarker() {
        return this.marker;
    }

    /* renamed from: m, reason: from getter */
    public final long getMarkerLineColor() {
        return this.markerLineColor;
    }

    /* renamed from: n, reason: from getter */
    public final float getPinX() {
        return this.pinX;
    }

    /* renamed from: o, reason: from getter */
    public final float getPredictionDashIntervalEnd() {
        return this.predictionDashIntervalEnd;
    }

    /* renamed from: p, reason: from getter */
    public final float getPredictionDashIntervalStart() {
        return this.predictionDashIntervalStart;
    }

    /* renamed from: q, reason: from getter */
    public final float getShadeAreaAlpha() {
        return this.shadeAreaAlpha;
    }

    /* renamed from: r, reason: from getter */
    public final float getTierHeight() {
        return this.tierHeight;
    }

    /* renamed from: s, reason: from getter */
    public final float getTierMarginTopBottomDp() {
        return this.tierMarginTopBottomDp;
    }

    /* renamed from: t, reason: from getter */
    public final long getVerticalLegendLineColor() {
        return this.verticalLegendLineColor;
    }

    @NotNull
    public String toString() {
        return "GraphParameters(tierHeight=" + this.tierHeight + ", graphHeight=" + this.graphHeight + ", tierMarginTopBottomDp=" + C42759h.m134766u(this.tierMarginTopBottomDp) + ", graphBoxHeightDp=" + C42759h.m134766u(this.graphBoxHeightDp) + ", graphLineColor=" + Color.m13129w(this.graphLineColor) + ", graphLineWidth=" + this.graphLineWidth + ", markerLineColor=" + Color.m13129w(this.markerLineColor) + ", verticalLegendLineColor=" + Color.m13129w(this.verticalLegendLineColor) + ", averageLegendLineColor=" + Color.m13129w(this.averageLegendLineColor) + ", averageShadeColor=" + Color.m13129w(this.averageShadeColor) + ", legendLineHeight=" + this.legendLineHeight + ", averageLineHeight=" + this.averageLineHeight + ", marker=" + this.marker + ", avgLabelFontSize=" + this.avgLabelFontSize + ", bubbleCorner=" + this.bubbleCorner + ", pinX=" + this.pinX + ", graphStartX=" + this.graphStartX + ", horizontalRatio=" + this.horizontalRatio + ", graphViewWidth=" + this.graphViewWidth + ", predictionDashIntervalStart=" + this.predictionDashIntervalStart + ", predictionDashIntervalEnd=" + this.predictionDashIntervalEnd + ", shadeAreaAlpha=" + this.shadeAreaAlpha + ")";
    }

    /* renamed from: u */
    public final void m261092u(float f14) {
        this.graphViewWidth = f14;
    }

    /* renamed from: v */
    public final void m261093v(float f14) {
        this.horizontalRatio = f14;
    }

    public GraphParameters(float f14, float f15, float f16, float f17, long j14, float f18, long j15, long j16, long j17, long j18, float f19, float f24, TimeSeriesGraphMarker marker, float f25, float f26, float f27, float f28, float f29, float f34, float f35, float f36, float f37) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        this.tierHeight = f14;
        this.graphHeight = f15;
        this.tierMarginTopBottomDp = f16;
        this.graphBoxHeightDp = f17;
        this.graphLineColor = j14;
        this.graphLineWidth = f18;
        this.markerLineColor = j15;
        this.verticalLegendLineColor = j16;
        this.averageLegendLineColor = j17;
        this.averageShadeColor = j18;
        this.legendLineHeight = f19;
        this.averageLineHeight = f24;
        this.marker = marker;
        this.avgLabelFontSize = f25;
        this.bubbleCorner = f26;
        this.pinX = f27;
        this.graphStartX = f28;
        this.horizontalRatio = f29;
        this.graphViewWidth = f34;
        this.predictionDashIntervalStart = f35;
        this.predictionDashIntervalEnd = f36;
        this.shadeAreaAlpha = f37;
    }

    public /* synthetic */ GraphParameters(float f14, float f15, float f16, float f17, long j14, float f18, long j15, long j16, long j17, long j18, float f19, float f24, TimeSeriesGraphMarker timeSeriesGraphMarker, float f25, float f26, float f27, float f28, float f29, float f34, float f35, float f36, float f37, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(f14, f15, f16, f17, j14, f18, j15, j16, j17, j18, f19, f24, timeSeriesGraphMarker, f25, f26, (i14 & 32768) != 0 ? 0.0f : f27, (i14 & 65536) != 0 ? 0.0f : f28, (i14 & 131072) != 0 ? 0.0f : f29, (i14 & 262144) != 0 ? 0.0f : f34, (i14 & 524288) != 0 ? 1.0f : f35, (i14 & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? 12.0f : f36, (i14 & 2097152) != 0 ? 0.2f : f37, null);
    }
}
