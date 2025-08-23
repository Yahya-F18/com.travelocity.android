package com.expedia.android.maps.api;

import android.graphics.Color;
import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.configuration.EGMapFeatureConfiguration;
import com.expedia.android.maps.common.ExtensionsAndHelpersKt;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: MapFeature.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\b\u0010\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bBM\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0007\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0010\u0010\u001a\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0019J\u0010\u0010\u001c\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001dJV\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0010HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010)\u001a\u00020\u00102\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b,\u0010\u0016R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b-\u0010\u0016R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010.\u001a\u0004\b/\u0010\u0019R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010.\u001a\u0004\b0\u0010\u0019R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u00101\u001a\u0004\b2\u0010\u001dR\u0017\u0010\u0012\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u00101\u001a\u0004\b3\u0010\u001dR\u0017\u0010\u0013\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0013\u00101\u001a\u0004\b4\u0010\u001d¨\u00065"}, m122960d2 = {"Lcom/expedia/android/maps/api/PolygonConfiguration;", "", "", "", "qualifiers", "Lcom/expedia/android/maps/api/configuration/EGMapFeatureConfiguration;", "featureConfiguration", "<init>", "(Ljava/util/Set;Lcom/expedia/android/maps/api/configuration/EGMapFeatureConfiguration;)V", "Landroid/graphics/Color;", "fillColor", "lineColor", "Ll2/h;", "lineWidth", "", "zIndex", "", "show", "clickable", "geodesic", "(Landroid/graphics/Color;Landroid/graphics/Color;FFZZZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1", "()Landroid/graphics/Color;", "component2", "component3-D9Ej5fM", "()F", "component3", "component4", "component5", "()Z", "component6", "component7", "copy-942rkJo", "(Landroid/graphics/Color;Landroid/graphics/Color;FFZZZ)Lcom/expedia/android/maps/api/PolygonConfiguration;", "copy", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Landroid/graphics/Color;", "getFillColor", "getLineColor", "F", "getLineWidth-D9Ej5fM", "getZIndex", "Z", "getShow", "getClickable", "getGeodesic", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PolygonConfiguration {
    public static final int $stable = 8;
    private final boolean clickable;

    @NotNull
    private final Color fillColor;
    private final boolean geodesic;

    @NotNull
    private final Color lineColor;
    private final float lineWidth;
    private final boolean show;
    private final float zIndex;

    public /* synthetic */ PolygonConfiguration(Color color, Color color2, float f14, float f15, boolean z14, boolean z15, boolean z16, DefaultConstructorMarker defaultConstructorMarker) {
        this(color, color2, f14, f15, z14, z15, z16);
    }

    /* renamed from: copy-942rkJo$default, reason: not valid java name */
    public static /* synthetic */ PolygonConfiguration m279843copy942rkJo$default(PolygonConfiguration polygonConfiguration, Color color, Color color2, float f14, float f15, boolean z14, boolean z15, boolean z16, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            color = polygonConfiguration.fillColor;
        }
        if ((i14 & 2) != 0) {
            color2 = polygonConfiguration.lineColor;
        }
        if ((i14 & 4) != 0) {
            f14 = polygonConfiguration.lineWidth;
        }
        if ((i14 & 8) != 0) {
            f15 = polygonConfiguration.zIndex;
        }
        if ((i14 & 16) != 0) {
            z14 = polygonConfiguration.show;
        }
        if ((i14 & 32) != 0) {
            z15 = polygonConfiguration.clickable;
        }
        if ((i14 & 64) != 0) {
            z16 = polygonConfiguration.geodesic;
        }
        boolean z17 = z15;
        boolean z18 = z16;
        boolean z19 = z14;
        float f16 = f14;
        return polygonConfiguration.m279845copy942rkJo(color, color2, f16, f15, z19, z17, z18);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Color getFillColor() {
        return this.fillColor;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Color getLineColor() {
        return this.lineColor;
    }

    /* renamed from: component3-D9Ej5fM, reason: not valid java name and from getter */
    public final float getLineWidth() {
        return this.lineWidth;
    }

    /* renamed from: component4, reason: from getter */
    public final float getZIndex() {
        return this.zIndex;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getShow() {
        return this.show;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getClickable() {
        return this.clickable;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getGeodesic() {
        return this.geodesic;
    }

    @NotNull
    /* renamed from: copy-942rkJo, reason: not valid java name */
    public final PolygonConfiguration m279845copy942rkJo(@NotNull Color fillColor, @NotNull Color lineColor, float lineWidth, float zIndex, boolean show, boolean clickable, boolean geodesic) {
        Intrinsics.checkNotNullParameter(fillColor, "fillColor");
        Intrinsics.checkNotNullParameter(lineColor, "lineColor");
        return new PolygonConfiguration(fillColor, lineColor, lineWidth, zIndex, show, clickable, geodesic, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PolygonConfiguration)) {
            return false;
        }
        PolygonConfiguration polygonConfiguration = (PolygonConfiguration) other;
        return Intrinsics.m123810e(this.fillColor, polygonConfiguration.fillColor) && Intrinsics.m123810e(this.lineColor, polygonConfiguration.lineColor) && C42759h.m134764r(this.lineWidth, polygonConfiguration.lineWidth) && Float.compare(this.zIndex, polygonConfiguration.zIndex) == 0 && this.show == polygonConfiguration.show && this.clickable == polygonConfiguration.clickable && this.geodesic == polygonConfiguration.geodesic;
    }

    public final boolean getClickable() {
        return this.clickable;
    }

    @NotNull
    public final Color getFillColor() {
        return this.fillColor;
    }

    public final boolean getGeodesic() {
        return this.geodesic;
    }

    @NotNull
    public final Color getLineColor() {
        return this.lineColor;
    }

    /* renamed from: getLineWidth-D9Ej5fM, reason: not valid java name */
    public final float m279846getLineWidthD9Ej5fM() {
        return this.lineWidth;
    }

    public final boolean getShow() {
        return this.show;
    }

    public final float getZIndex() {
        return this.zIndex;
    }

    public int hashCode() {
        return (((((((((((this.fillColor.hashCode() * 31) + this.lineColor.hashCode()) * 31) + C42759h.m134765t(this.lineWidth)) * 31) + Float.hashCode(this.zIndex)) * 31) + Boolean.hashCode(this.show)) * 31) + Boolean.hashCode(this.clickable)) * 31) + Boolean.hashCode(this.geodesic);
    }

    @NotNull
    public String toString() {
        return "PolygonConfiguration(fillColor=" + this.fillColor + ", lineColor=" + this.lineColor + ", lineWidth=" + C42759h.m134766u(this.lineWidth) + ", zIndex=" + this.zIndex + ", show=" + this.show + ", clickable=" + this.clickable + ", geodesic=" + this.geodesic + ")";
    }

    private PolygonConfiguration(Color fillColor, Color lineColor, float f14, float f15, boolean z14, boolean z15, boolean z16) {
        Intrinsics.checkNotNullParameter(fillColor, "fillColor");
        Intrinsics.checkNotNullParameter(lineColor, "lineColor");
        this.fillColor = fillColor;
        this.lineColor = lineColor;
        this.lineWidth = f14;
        this.zIndex = f15;
        this.show = z14;
        this.clickable = z15;
        this.geodesic = z16;
    }

    public /* synthetic */ PolygonConfiguration(Color color, Color color2, float f14, float f15, boolean z14, boolean z15, boolean z16, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? DefaultPolygonConfiguration.INSTANCE.getFillColor() : color, (i14 & 2) != 0 ? DefaultPolygonConfiguration.INSTANCE.getLineColor() : color2, (i14 & 4) != 0 ? DefaultPolygonConfiguration.INSTANCE.m279834getLineWidthD9Ej5fM() : f14, (i14 & 8) != 0 ? 0.0f : f15, (i14 & 16) != 0 ? false : z14, (i14 & 32) != 0 ? true : z15, (i14 & 64) == 0 ? z16 : true, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PolygonConfiguration(@NotNull Set<String> qualifiers, @NotNull EGMapFeatureConfiguration featureConfiguration) {
        Intrinsics.checkNotNullParameter(qualifiers, "qualifiers");
        Intrinsics.checkNotNullParameter(featureConfiguration, "featureConfiguration");
        List<Pair<Set<String>, Color>> fillColor = featureConfiguration.getPolygonConfiguration().getInternalConfig$com_expedia_android_maps().getFillColor();
        DefaultPolygonConfiguration defaultPolygonConfiguration = DefaultPolygonConfiguration.INSTANCE;
        Color color = (Color) ExtensionsAndHelpersKt.getMostMatchingConfiguration(qualifiers, fillColor, defaultPolygonConfiguration.getFillColor());
        Color color2 = (Color) ExtensionsAndHelpersKt.getMostMatchingConfiguration(qualifiers, featureConfiguration.getPolygonConfiguration().getInternalConfig$com_expedia_android_maps().getLineColor(), defaultPolygonConfiguration.getLineColor());
        float fM134769v = ((C42759h) ExtensionsAndHelpersKt.getMostMatchingConfiguration(qualifiers, featureConfiguration.getPolygonConfiguration().getInternalConfig$com_expedia_android_maps().getLineWidth(), C42759h.m134760k(defaultPolygonConfiguration.m279834getLineWidthD9Ej5fM()))).m134769v();
        float fFloatValue = ((Number) ExtensionsAndHelpersKt.getMostMatchingConfiguration(qualifiers, featureConfiguration.getPolygonConfiguration().getInternalConfig$com_expedia_android_maps().getZIndex(), Float.valueOf(0.0f))).floatValue();
        boolean zBooleanValue = ((Boolean) ExtensionsAndHelpersKt.getMostMatchingConfiguration(qualifiers, featureConfiguration.getPolygonConfiguration().getInternalConfig$com_expedia_android_maps().getShow(), Boolean.FALSE)).booleanValue();
        List<Pair<Set<String>, Boolean>> clickable = featureConfiguration.getPolygonConfiguration().getInternalConfig$com_expedia_android_maps().getClickable();
        Boolean bool = Boolean.TRUE;
        this(color, color2, fM134769v, fFloatValue, zBooleanValue, ((Boolean) ExtensionsAndHelpersKt.getMostMatchingConfiguration(qualifiers, clickable, bool)).booleanValue(), ((Boolean) ExtensionsAndHelpersKt.getMostMatchingConfiguration(qualifiers, featureConfiguration.getPolygonConfiguration().getInternalConfig$com_expedia_android_maps().getGeodesic(), bool)).booleanValue(), null);
    }
}
