package com.expedia.android.maps.api;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.MapFeature;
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
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b0\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\b\u0010\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB}\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u000b¢\u0006\u0004\b\u0007\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u001c\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u000fHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0013HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b'\u0010$J\u0010\u0010)\u001a\u00020\u0016HÆ\u0003¢\u0006\u0004\b(\u0010 J\u0016\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b,\u0010\u001eJ\u0086\u0001\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00112\b\b\u0002\u0010\u0017\u001a\u00020\u00162\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0019\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b-\u0010.J\u0010\u00100\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b2\u0010$J\u001a\u00104\u001a\u00020\u000b2\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b4\u00105R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u00106\u001a\u0004\b7\u0010\u001cR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u00108\u001a\u0004\b9\u0010\u001eR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010:\u001a\u0004\b;\u0010 R#\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010<\u001a\u0004\b=\u0010\"R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010>\u001a\u0004\b?\u0010$R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010@\u001a\u0004\bA\u0010&R\u0017\u0010\u0015\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0015\u0010>\u001a\u0004\bB\u0010$R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010:\u001a\u0004\bC\u0010 R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010D\u001a\u0004\bE\u0010+R\u0017\u0010\u0019\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0019\u00108\u001a\u0004\b\u0019\u0010\u001e¨\u0006F"}, m122960d2 = {"Lcom/expedia/android/maps/api/MarkerConfiguration;", "", "", "", "qualifiers", "Lcom/expedia/android/maps/api/configuration/EGMapFeatureConfiguration;", "featureConfiguration", "<init>", "(Ljava/util/Set;Lcom/expedia/android/maps/api/configuration/EGMapFeatureConfiguration;)V", "Lcom/expedia/android/maps/api/MapFeature$MarkerType;", "markerType", "", "show", "", "zIndex", "Lkotlin/Pair;", "markerAnchor", "", "obfuscateMarkerColor", "", "obfuscateMarkerRadius", "obfuscateMarkerBorderColor", "Ll2/h;", "obfuscateMarkerBorderWidth", "clusterID", "isClusteringEnabled", "(Lcom/expedia/android/maps/api/MapFeature$MarkerType;ZFLkotlin/Pair;IDIFLjava/util/Set;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1", "()Lcom/expedia/android/maps/api/MapFeature$MarkerType;", "component2", "()Z", "component3", "()F", "component4", "()Lkotlin/Pair;", "component5", "()I", "component6", "()D", "component7", "component8-D9Ej5fM", "component8", "component9", "()Ljava/util/Set;", "component10", "copy-1sJa4KU", "(Lcom/expedia/android/maps/api/MapFeature$MarkerType;ZFLkotlin/Pair;IDIFLjava/util/Set;Z)Lcom/expedia/android/maps/api/MarkerConfiguration;", "copy", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/android/maps/api/MapFeature$MarkerType;", "getMarkerType", "Z", "getShow", "F", "getZIndex", "Lkotlin/Pair;", "getMarkerAnchor", "I", "getObfuscateMarkerColor", "D", "getObfuscateMarkerRadius", "getObfuscateMarkerBorderColor", "getObfuscateMarkerBorderWidth-D9Ej5fM", "Ljava/util/Set;", "getClusterID", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class MarkerConfiguration {
    public static final int $stable = 8;

    @NotNull
    private final Set<String> clusterID;
    private final boolean isClusteringEnabled;

    @NotNull
    private final Pair<Float, Float> markerAnchor;

    @NotNull
    private final MapFeature.MarkerType markerType;
    private final int obfuscateMarkerBorderColor;
    private final float obfuscateMarkerBorderWidth;
    private final int obfuscateMarkerColor;
    private final double obfuscateMarkerRadius;
    private final boolean show;
    private final float zIndex;

    public /* synthetic */ MarkerConfiguration(MapFeature.MarkerType markerType, boolean z14, float f14, Pair pair, int i14, double d14, int i15, float f15, Set set, boolean z15, DefaultConstructorMarker defaultConstructorMarker) {
        this(markerType, z14, f14, pair, i14, d14, i15, f15, set, z15);
    }

    /* renamed from: copy-1sJa4KU$default, reason: not valid java name */
    public static /* synthetic */ MarkerConfiguration m279839copy1sJa4KU$default(MarkerConfiguration markerConfiguration, MapFeature.MarkerType markerType, boolean z14, float f14, Pair pair, int i14, double d14, int i15, float f15, Set set, boolean z15, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            markerType = markerConfiguration.markerType;
        }
        if ((i16 & 2) != 0) {
            z14 = markerConfiguration.show;
        }
        if ((i16 & 4) != 0) {
            f14 = markerConfiguration.zIndex;
        }
        if ((i16 & 8) != 0) {
            pair = markerConfiguration.markerAnchor;
        }
        if ((i16 & 16) != 0) {
            i14 = markerConfiguration.obfuscateMarkerColor;
        }
        if ((i16 & 32) != 0) {
            d14 = markerConfiguration.obfuscateMarkerRadius;
        }
        if ((i16 & 64) != 0) {
            i15 = markerConfiguration.obfuscateMarkerBorderColor;
        }
        if ((i16 & 128) != 0) {
            f15 = markerConfiguration.obfuscateMarkerBorderWidth;
        }
        if ((i16 & 256) != 0) {
            set = markerConfiguration.clusterID;
        }
        if ((i16 & 512) != 0) {
            z15 = markerConfiguration.isClusteringEnabled;
        }
        double d15 = d14;
        Pair pair2 = pair;
        int i17 = i14;
        float f16 = f14;
        return markerConfiguration.m279841copy1sJa4KU(markerType, z14, f16, pair2, i17, d15, i15, f15, set, z15);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final MapFeature.MarkerType getMarkerType() {
        return this.markerType;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getIsClusteringEnabled() {
        return this.isClusteringEnabled;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getShow() {
        return this.show;
    }

    /* renamed from: component3, reason: from getter */
    public final float getZIndex() {
        return this.zIndex;
    }

    @NotNull
    public final Pair<Float, Float> component4() {
        return this.markerAnchor;
    }

    /* renamed from: component5, reason: from getter */
    public final int getObfuscateMarkerColor() {
        return this.obfuscateMarkerColor;
    }

    /* renamed from: component6, reason: from getter */
    public final double getObfuscateMarkerRadius() {
        return this.obfuscateMarkerRadius;
    }

    /* renamed from: component7, reason: from getter */
    public final int getObfuscateMarkerBorderColor() {
        return this.obfuscateMarkerBorderColor;
    }

    /* renamed from: component8-D9Ej5fM, reason: not valid java name and from getter */
    public final float getObfuscateMarkerBorderWidth() {
        return this.obfuscateMarkerBorderWidth;
    }

    @NotNull
    public final Set<String> component9() {
        return this.clusterID;
    }

    @NotNull
    /* renamed from: copy-1sJa4KU, reason: not valid java name */
    public final MarkerConfiguration m279841copy1sJa4KU(@NotNull MapFeature.MarkerType markerType, boolean show, float zIndex, @NotNull Pair<Float, Float> markerAnchor, int obfuscateMarkerColor, double obfuscateMarkerRadius, int obfuscateMarkerBorderColor, float obfuscateMarkerBorderWidth, @NotNull Set<String> clusterID, boolean isClusteringEnabled) {
        Intrinsics.checkNotNullParameter(markerType, "markerType");
        Intrinsics.checkNotNullParameter(markerAnchor, "markerAnchor");
        Intrinsics.checkNotNullParameter(clusterID, "clusterID");
        return new MarkerConfiguration(markerType, show, zIndex, markerAnchor, obfuscateMarkerColor, obfuscateMarkerRadius, obfuscateMarkerBorderColor, obfuscateMarkerBorderWidth, clusterID, isClusteringEnabled, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MarkerConfiguration)) {
            return false;
        }
        MarkerConfiguration markerConfiguration = (MarkerConfiguration) other;
        return this.markerType == markerConfiguration.markerType && this.show == markerConfiguration.show && Float.compare(this.zIndex, markerConfiguration.zIndex) == 0 && Intrinsics.m123810e(this.markerAnchor, markerConfiguration.markerAnchor) && this.obfuscateMarkerColor == markerConfiguration.obfuscateMarkerColor && Double.compare(this.obfuscateMarkerRadius, markerConfiguration.obfuscateMarkerRadius) == 0 && this.obfuscateMarkerBorderColor == markerConfiguration.obfuscateMarkerBorderColor && C42759h.m134764r(this.obfuscateMarkerBorderWidth, markerConfiguration.obfuscateMarkerBorderWidth) && Intrinsics.m123810e(this.clusterID, markerConfiguration.clusterID) && this.isClusteringEnabled == markerConfiguration.isClusteringEnabled;
    }

    @NotNull
    public final Set<String> getClusterID() {
        return this.clusterID;
    }

    @NotNull
    public final Pair<Float, Float> getMarkerAnchor() {
        return this.markerAnchor;
    }

    @NotNull
    public final MapFeature.MarkerType getMarkerType() {
        return this.markerType;
    }

    public final int getObfuscateMarkerBorderColor() {
        return this.obfuscateMarkerBorderColor;
    }

    /* renamed from: getObfuscateMarkerBorderWidth-D9Ej5fM, reason: not valid java name */
    public final float m279842getObfuscateMarkerBorderWidthD9Ej5fM() {
        return this.obfuscateMarkerBorderWidth;
    }

    public final int getObfuscateMarkerColor() {
        return this.obfuscateMarkerColor;
    }

    public final double getObfuscateMarkerRadius() {
        return this.obfuscateMarkerRadius;
    }

    public final boolean getShow() {
        return this.show;
    }

    public final float getZIndex() {
        return this.zIndex;
    }

    public int hashCode() {
        return (((((((((((((((((this.markerType.hashCode() * 31) + Boolean.hashCode(this.show)) * 31) + Float.hashCode(this.zIndex)) * 31) + this.markerAnchor.hashCode()) * 31) + Integer.hashCode(this.obfuscateMarkerColor)) * 31) + Double.hashCode(this.obfuscateMarkerRadius)) * 31) + Integer.hashCode(this.obfuscateMarkerBorderColor)) * 31) + C42759h.m134765t(this.obfuscateMarkerBorderWidth)) * 31) + this.clusterID.hashCode()) * 31) + Boolean.hashCode(this.isClusteringEnabled);
    }

    public final boolean isClusteringEnabled() {
        return this.isClusteringEnabled;
    }

    @NotNull
    public String toString() {
        return "MarkerConfiguration(markerType=" + this.markerType + ", show=" + this.show + ", zIndex=" + this.zIndex + ", markerAnchor=" + this.markerAnchor + ", obfuscateMarkerColor=" + this.obfuscateMarkerColor + ", obfuscateMarkerRadius=" + this.obfuscateMarkerRadius + ", obfuscateMarkerBorderColor=" + this.obfuscateMarkerBorderColor + ", obfuscateMarkerBorderWidth=" + C42759h.m134766u(this.obfuscateMarkerBorderWidth) + ", clusterID=" + this.clusterID + ", isClusteringEnabled=" + this.isClusteringEnabled + ")";
    }

    private MarkerConfiguration(MapFeature.MarkerType markerType, boolean z14, float f14, Pair<Float, Float> markerAnchor, int i14, double d14, int i15, float f15, Set<String> clusterID, boolean z15) {
        Intrinsics.checkNotNullParameter(markerType, "markerType");
        Intrinsics.checkNotNullParameter(markerAnchor, "markerAnchor");
        Intrinsics.checkNotNullParameter(clusterID, "clusterID");
        this.markerType = markerType;
        this.show = z14;
        this.zIndex = f14;
        this.markerAnchor = markerAnchor;
        this.obfuscateMarkerColor = i14;
        this.obfuscateMarkerRadius = d14;
        this.obfuscateMarkerBorderColor = i15;
        this.obfuscateMarkerBorderWidth = f15;
        this.clusterID = clusterID;
        this.isClusteringEnabled = z15;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MarkerConfiguration(MapFeature.MarkerType markerType, boolean z14, float f14, Pair pair, int i14, double d14, int i15, float f15, Set set, boolean z15, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        MapFeature.MarkerType markerType2 = (i16 & 1) != 0 ? DefaultMarkerConfiguration.INSTANCE.getMarkerType() : markerType;
        boolean z16 = (i16 & 2) != 0 ? true : z14;
        float f16 = (i16 & 4) != 0 ? 0.0f : f14;
        Pair markerAnchor = (i16 & 8) != 0 ? DefaultMarkerConfiguration.INSTANCE.getMarkerAnchor() : pair;
        int obfuscateMarkerColor = (i16 & 16) != 0 ? DefaultMarkerConfiguration.INSTANCE.getObfuscateMarkerColor() : i14;
        double d15 = (i16 & 32) != 0 ? 500.0d : d14;
        int obfuscateMarkerBorderColor = (i16 & 64) != 0 ? DefaultMarkerConfiguration.INSTANCE.getObfuscateMarkerBorderColor() : i15;
        float fM279833getObfuscateMarkerBorderWidthD9Ej5fM = (i16 & 128) != 0 ? DefaultMarkerConfiguration.INSTANCE.m279833getObfuscateMarkerBorderWidthD9Ej5fM() : f15;
        Set clusterID = (i16 & 256) != 0 ? DefaultMarkerConfiguration.INSTANCE.getClusterID() : set;
        this(markerType2, z16, f16, markerAnchor, obfuscateMarkerColor, d15, obfuscateMarkerBorderColor, fM279833getObfuscateMarkerBorderWidthD9Ej5fM, clusterID, (i16 & 512) != 0 ? false : z15, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MarkerConfiguration(@NotNull Set<String> qualifiers, @NotNull EGMapFeatureConfiguration featureConfiguration) {
        Intrinsics.checkNotNullParameter(qualifiers, "qualifiers");
        Intrinsics.checkNotNullParameter(featureConfiguration, "featureConfiguration");
        List<Pair<Set<String>, MapFeature.MarkerType>> markerType = featureConfiguration.getInternalConfig$com_expedia_android_maps().getMarkerType();
        DefaultMarkerConfiguration defaultMarkerConfiguration = DefaultMarkerConfiguration.INSTANCE;
        MapFeature.MarkerType markerType2 = (MapFeature.MarkerType) ExtensionsAndHelpersKt.getMostMatchingConfiguration(qualifiers, markerType, defaultMarkerConfiguration.getMarkerType());
        boolean zBooleanValue = ((Boolean) ExtensionsAndHelpersKt.getMostMatchingConfiguration(qualifiers, featureConfiguration.getInternalConfig$com_expedia_android_maps().getShow(), Boolean.TRUE)).booleanValue();
        float fFloatValue = ((Number) ExtensionsAndHelpersKt.getMostMatchingConfiguration(qualifiers, featureConfiguration.getInternalConfig$com_expedia_android_maps().getZIndex(), Float.valueOf(0.0f))).floatValue();
        Pair pair = (Pair) ExtensionsAndHelpersKt.getMostMatchingConfiguration(qualifiers, featureConfiguration.getInternalConfig$com_expedia_android_maps().getMarkerAnchor(), defaultMarkerConfiguration.getMarkerAnchor());
        Set<String> mostMatchingConfigurationKey = ExtensionsAndHelpersKt.getMostMatchingConfigurationKey(qualifiers, featureConfiguration.getInternalConfig$com_expedia_android_maps().getClusteringConfiguration());
        Set<String> clusterID = mostMatchingConfigurationKey == null ? defaultMarkerConfiguration.getClusterID() : mostMatchingConfigurationKey;
        Set<String> mostMatchingConfigurationKey2 = ExtensionsAndHelpersKt.getMostMatchingConfigurationKey(qualifiers, featureConfiguration.getInternalConfig$com_expedia_android_maps().getClusteringConfiguration());
        this(markerType2, zBooleanValue, fFloatValue, pair, ((Number) ExtensionsAndHelpersKt.getMostMatchingConfiguration(qualifiers, featureConfiguration.getInternalConfig$com_expedia_android_maps().getObfuscateMarkerColor(), Integer.valueOf(defaultMarkerConfiguration.getObfuscateMarkerColor()))).intValue(), ((Number) ExtensionsAndHelpersKt.getMostMatchingConfiguration(qualifiers, featureConfiguration.getInternalConfig$com_expedia_android_maps().getObfuscateMarkerRadius(), Double.valueOf(500.0d))).doubleValue(), ((Number) ExtensionsAndHelpersKt.getMostMatchingConfiguration(qualifiers, featureConfiguration.getInternalConfig$com_expedia_android_maps().getObfuscateMarkerBorderColor(), Integer.valueOf(defaultMarkerConfiguration.getObfuscateMarkerBorderColor()))).intValue(), ((C42759h) ExtensionsAndHelpersKt.getMostMatchingConfiguration(qualifiers, featureConfiguration.getInternalConfig$com_expedia_android_maps().getObfuscateMarkerBorderWidth(), C42759h.m134760k(defaultMarkerConfiguration.m279833getObfuscateMarkerBorderWidthD9Ej5fM()))).m134769v(), clusterID, MapFeatureKt.isClusteringEnabled(featureConfiguration, mostMatchingConfigurationKey2 == null ? defaultMarkerConfiguration.getClusterID() : mostMatchingConfigurationKey2, qualifiers), null);
    }
}
