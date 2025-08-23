package com.expedia.android.maps.api;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.Route;
import com.expedia.android.maps.api.configuration.EGMapRoutesConfiguration;
import com.expedia.android.maps.common.ExtensionsAndHelpersKt;
import com.expedia.bookings.data.SuggestionResultType;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Route.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010B\u001f\b\u0010\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u000f\u0010\u0016J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003J\t\u0010(\u001a\u00020\tHÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\t\u0010*\u001a\u00020\tHÆ\u0003J\t\u0010+\u001a\u00020\u000eHÆ\u0003JY\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010-\u001a\u00020\u000e2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\u0007HÖ\u0001J\t\u00100\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u00061"}, m122960d2 = {"Lcom/expedia/android/maps/api/PolylineConfiguration;", "", "lineStyle", "Lcom/expedia/android/maps/api/Route$LineStyle;", "lineType", "Lcom/expedia/android/maps/api/Route$LineType;", "color", "", OTUXParamsKeys.OT_UX_WIDTH, "", "dashLength", "gapLength", "zIndex", "show", "", "<init>", "(Lcom/expedia/android/maps/api/Route$LineStyle;Lcom/expedia/android/maps/api/Route$LineType;IFFFFZ)V", "qualifiers", "", "", "referenceConfiguration", "Lcom/expedia/android/maps/api/configuration/EGMapRoutesConfiguration;", "(Ljava/util/Set;Lcom/expedia/android/maps/api/configuration/EGMapRoutesConfiguration;)V", "getLineStyle", "()Lcom/expedia/android/maps/api/Route$LineStyle;", "getLineType", "()Lcom/expedia/android/maps/api/Route$LineType;", "getColor", "()I", "getWidth", "()F", "getDashLength", "getGapLength", "getZIndex", "getShow", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PolylineConfiguration {
    public static final int $stable = 0;
    private final int color;
    private final float dashLength;
    private final float gapLength;

    @NotNull
    private final Route.LineStyle lineStyle;

    @NotNull
    private final Route.LineType lineType;
    private final boolean show;
    private final float width;
    private final float zIndex;

    public PolylineConfiguration() {
        this(null, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, false, SuggestionResultType.REGION, null);
    }

    public static /* synthetic */ PolylineConfiguration copy$default(PolylineConfiguration polylineConfiguration, Route.LineStyle lineStyle, Route.LineType lineType, int i14, float f14, float f15, float f16, float f17, boolean z14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            lineStyle = polylineConfiguration.lineStyle;
        }
        if ((i15 & 2) != 0) {
            lineType = polylineConfiguration.lineType;
        }
        if ((i15 & 4) != 0) {
            i14 = polylineConfiguration.color;
        }
        if ((i15 & 8) != 0) {
            f14 = polylineConfiguration.width;
        }
        if ((i15 & 16) != 0) {
            f15 = polylineConfiguration.dashLength;
        }
        if ((i15 & 32) != 0) {
            f16 = polylineConfiguration.gapLength;
        }
        if ((i15 & 64) != 0) {
            f17 = polylineConfiguration.zIndex;
        }
        if ((i15 & 128) != 0) {
            z14 = polylineConfiguration.show;
        }
        float f18 = f17;
        boolean z15 = z14;
        float f19 = f15;
        float f24 = f16;
        return polylineConfiguration.copy(lineStyle, lineType, i14, f14, f19, f24, f18, z15);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Route.LineStyle getLineStyle() {
        return this.lineStyle;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Route.LineType getLineType() {
        return this.lineType;
    }

    /* renamed from: component3, reason: from getter */
    public final int getColor() {
        return this.color;
    }

    /* renamed from: component4, reason: from getter */
    public final float getWidth() {
        return this.width;
    }

    /* renamed from: component5, reason: from getter */
    public final float getDashLength() {
        return this.dashLength;
    }

    /* renamed from: component6, reason: from getter */
    public final float getGapLength() {
        return this.gapLength;
    }

    /* renamed from: component7, reason: from getter */
    public final float getZIndex() {
        return this.zIndex;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getShow() {
        return this.show;
    }

    @NotNull
    public final PolylineConfiguration copy(@NotNull Route.LineStyle lineStyle, @NotNull Route.LineType lineType, int color, float width, float dashLength, float gapLength, float zIndex, boolean show) {
        Intrinsics.checkNotNullParameter(lineStyle, "lineStyle");
        Intrinsics.checkNotNullParameter(lineType, "lineType");
        return new PolylineConfiguration(lineStyle, lineType, color, width, dashLength, gapLength, zIndex, show);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PolylineConfiguration)) {
            return false;
        }
        PolylineConfiguration polylineConfiguration = (PolylineConfiguration) other;
        return this.lineStyle == polylineConfiguration.lineStyle && this.lineType == polylineConfiguration.lineType && this.color == polylineConfiguration.color && Float.compare(this.width, polylineConfiguration.width) == 0 && Float.compare(this.dashLength, polylineConfiguration.dashLength) == 0 && Float.compare(this.gapLength, polylineConfiguration.gapLength) == 0 && Float.compare(this.zIndex, polylineConfiguration.zIndex) == 0 && this.show == polylineConfiguration.show;
    }

    public final int getColor() {
        return this.color;
    }

    public final float getDashLength() {
        return this.dashLength;
    }

    public final float getGapLength() {
        return this.gapLength;
    }

    @NotNull
    public final Route.LineStyle getLineStyle() {
        return this.lineStyle;
    }

    @NotNull
    public final Route.LineType getLineType() {
        return this.lineType;
    }

    public final boolean getShow() {
        return this.show;
    }

    public final float getWidth() {
        return this.width;
    }

    public final float getZIndex() {
        return this.zIndex;
    }

    public int hashCode() {
        return (((((((((((((this.lineStyle.hashCode() * 31) + this.lineType.hashCode()) * 31) + Integer.hashCode(this.color)) * 31) + Float.hashCode(this.width)) * 31) + Float.hashCode(this.dashLength)) * 31) + Float.hashCode(this.gapLength)) * 31) + Float.hashCode(this.zIndex)) * 31) + Boolean.hashCode(this.show);
    }

    @NotNull
    public String toString() {
        return "PolylineConfiguration(lineStyle=" + this.lineStyle + ", lineType=" + this.lineType + ", color=" + this.color + ", width=" + this.width + ", dashLength=" + this.dashLength + ", gapLength=" + this.gapLength + ", zIndex=" + this.zIndex + ", show=" + this.show + ")";
    }

    public PolylineConfiguration(@NotNull Route.LineStyle lineStyle, @NotNull Route.LineType lineType, int i14, float f14, float f15, float f16, float f17, boolean z14) {
        Intrinsics.checkNotNullParameter(lineStyle, "lineStyle");
        Intrinsics.checkNotNullParameter(lineType, "lineType");
        this.lineStyle = lineStyle;
        this.lineType = lineType;
        this.color = i14;
        this.width = f14;
        this.dashLength = f15;
        this.gapLength = f16;
        this.zIndex = f17;
        this.show = z14;
    }

    public /* synthetic */ PolylineConfiguration(Route.LineStyle lineStyle, Route.LineType lineType, int i14, float f14, float f15, float f16, float f17, boolean z14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? DefaultPolylineConfiguration.INSTANCE.getLineStyle() : lineStyle, (i15 & 2) != 0 ? DefaultPolylineConfiguration.INSTANCE.getLineType() : lineType, (i15 & 4) != 0 ? DefaultPolylineConfiguration.color : i14, (i15 & 8) != 0 ? 15.0f : f14, (i15 & 16) != 0 ? 30.0f : f15, (i15 & 32) != 0 ? 20.0f : f16, (i15 & 64) != 0 ? 0.0f : f17, (i15 & 128) != 0 ? true : z14);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PolylineConfiguration(@NotNull Set<String> qualifiers, @NotNull EGMapRoutesConfiguration referenceConfiguration) {
        Intrinsics.checkNotNullParameter(qualifiers, "qualifiers");
        Intrinsics.checkNotNullParameter(referenceConfiguration, "referenceConfiguration");
        List<Pair<Set<String>, Route.LineStyle>> lineStyle = referenceConfiguration.getInternalConfiguration$com_expedia_android_maps().getLineStyle();
        DefaultPolylineConfiguration defaultPolylineConfiguration = DefaultPolylineConfiguration.INSTANCE;
        this((Route.LineStyle) ExtensionsAndHelpersKt.getMostMatchingConfiguration(qualifiers, lineStyle, defaultPolylineConfiguration.getLineStyle()), (Route.LineType) ExtensionsAndHelpersKt.getMostMatchingConfiguration(qualifiers, referenceConfiguration.getInternalConfiguration$com_expedia_android_maps().getLineType(), defaultPolylineConfiguration.getLineType()), ((Number) ExtensionsAndHelpersKt.getMostMatchingConfiguration(qualifiers, referenceConfiguration.getInternalConfiguration$com_expedia_android_maps().getColor(), Integer.valueOf(DefaultPolylineConfiguration.color))).intValue(), ((Number) ExtensionsAndHelpersKt.getMostMatchingConfiguration(qualifiers, referenceConfiguration.getInternalConfiguration$com_expedia_android_maps().getWidth(), Float.valueOf(15.0f))).floatValue(), ((Number) ExtensionsAndHelpersKt.getMostMatchingConfiguration(qualifiers, referenceConfiguration.getInternalConfiguration$com_expedia_android_maps().getDashLength(), Float.valueOf(30.0f))).floatValue(), ((Number) ExtensionsAndHelpersKt.getMostMatchingConfiguration(qualifiers, referenceConfiguration.getInternalConfiguration$com_expedia_android_maps().getGapLength(), Float.valueOf(20.0f))).floatValue(), ((Number) ExtensionsAndHelpersKt.getMostMatchingConfiguration(qualifiers, referenceConfiguration.getInternalConfiguration$com_expedia_android_maps().getZIndex(), Float.valueOf(0.0f))).floatValue(), ((Boolean) ExtensionsAndHelpersKt.getMostMatchingConfiguration(qualifiers, referenceConfiguration.getInternalConfiguration$com_expedia_android_maps().getShow(), Boolean.TRUE)).booleanValue());
    }
}
