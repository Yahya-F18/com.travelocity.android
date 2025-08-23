package com.expedia.android.maps.api.configuration;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.clustering.ActionOnClusterClick;
import com.expedia.android.maps.clustering.ClusterAlgorithm;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGMapClusteringConfiguration.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b#\b\u0087\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\f\b\u0002\u0010\u0007\u001a\u00060\bj\u0002`\t\u0012\f\b\u0002\u0010\n\u001a\u00060\bj\u0002`\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b\u0012\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\f\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0006HÆ\u0003J\r\u0010+\u001a\u00060\bj\u0002`\tHÆ\u0003J\r\u0010,\u001a\u00060\bj\u0002`\tHÆ\u0003J\t\u0010-\u001a\u00020\fHÆ\u0003J\t\u0010.\u001a\u00020\u000eHÆ\u0003J\t\u0010/\u001a\u00020\bHÆ\u0003J\u0015\u00100\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0011HÆ\u0003J\t\u00101\u001a\u00020\fHÆ\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014HÆ\u0003J\u008d\u0001\u00103\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\f\b\u0002\u0010\u0007\u001a\u00060\bj\u0002`\t2\f\b\u0002\u0010\n\u001a\u00060\bj\u0002`\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\b2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00112\b\b\u0002\u0010\u0012\u001a\u00020\f2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014HÆ\u0001J\u0013\u00104\u001a\u00020\u000e2\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u00020\fHÖ\u0001J\t\u00107\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\u0007\u001a\u00060\bj\u0002`\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\n\u001a\u00060\bj\u0002`\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u001d\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0011¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0012\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010 R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(¨\u00068"}, m122960d2 = {"Lcom/expedia/android/maps/api/configuration/EGMapClusteringConfiguration;", "", "actionOnClick", "", "Lcom/expedia/android/maps/clustering/ActionOnClusterClick;", "algorithm", "Lcom/expedia/android/maps/clustering/ClusterAlgorithm;", "minZoomLevel", "", "Lcom/expedia/android/maps/api/ZoomLevel;", "maxZoomLevel", "minClusterPoints", "", DialogElement.JSON_PROPERTY_ANIMATION, "", "zIndex", "markerAnchor", "Lkotlin/Pair;", "maxMarkerDistance", "excludedQualifiers", "", "", "<init>", "(Ljava/util/List;Lcom/expedia/android/maps/clustering/ClusterAlgorithm;FFIZFLkotlin/Pair;ILjava/util/Set;)V", "getActionOnClick", "()Ljava/util/List;", "getAlgorithm", "()Lcom/expedia/android/maps/clustering/ClusterAlgorithm;", "getMinZoomLevel", "()F", "getMaxZoomLevel", "getMinClusterPoints", "()I", "getAnimation", "()Z", "getZIndex", "getMarkerAnchor", "()Lkotlin/Pair;", "getMaxMarkerDistance", "getExcludedQualifiers", "()Ljava/util/Set;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class EGMapClusteringConfiguration {
    public static final int $stable = 8;

    @NotNull
    private final List<ActionOnClusterClick> actionOnClick;

    @NotNull
    private final ClusterAlgorithm algorithm;
    private final boolean animation;

    @NotNull
    private final Set<String> excludedQualifiers;

    @NotNull
    private final Pair<Float, Float> markerAnchor;
    private final int maxMarkerDistance;
    private final float maxZoomLevel;
    private final int minClusterPoints;
    private final float minZoomLevel;
    private final float zIndex;

    public EGMapClusteringConfiguration() {
        this(null, null, 0.0f, 0.0f, 0, false, 0.0f, null, 0, null, 1023, null);
    }

    public static /* synthetic */ EGMapClusteringConfiguration copy$default(EGMapClusteringConfiguration eGMapClusteringConfiguration, List list, ClusterAlgorithm clusterAlgorithm, float f14, float f15, int i14, boolean z14, float f16, Pair pair, int i15, Set set, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            list = eGMapClusteringConfiguration.actionOnClick;
        }
        if ((i16 & 2) != 0) {
            clusterAlgorithm = eGMapClusteringConfiguration.algorithm;
        }
        if ((i16 & 4) != 0) {
            f14 = eGMapClusteringConfiguration.minZoomLevel;
        }
        if ((i16 & 8) != 0) {
            f15 = eGMapClusteringConfiguration.maxZoomLevel;
        }
        if ((i16 & 16) != 0) {
            i14 = eGMapClusteringConfiguration.minClusterPoints;
        }
        if ((i16 & 32) != 0) {
            z14 = eGMapClusteringConfiguration.animation;
        }
        if ((i16 & 64) != 0) {
            f16 = eGMapClusteringConfiguration.zIndex;
        }
        if ((i16 & 128) != 0) {
            pair = eGMapClusteringConfiguration.markerAnchor;
        }
        if ((i16 & 256) != 0) {
            i15 = eGMapClusteringConfiguration.maxMarkerDistance;
        }
        if ((i16 & 512) != 0) {
            set = eGMapClusteringConfiguration.excludedQualifiers;
        }
        int i17 = i15;
        Set set2 = set;
        float f17 = f16;
        Pair pair2 = pair;
        int i18 = i14;
        boolean z15 = z14;
        return eGMapClusteringConfiguration.copy(list, clusterAlgorithm, f14, f15, i18, z15, f17, pair2, i17, set2);
    }

    @NotNull
    public final List<ActionOnClusterClick> component1() {
        return this.actionOnClick;
    }

    @NotNull
    public final Set<String> component10() {
        return this.excludedQualifiers;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final ClusterAlgorithm getAlgorithm() {
        return this.algorithm;
    }

    /* renamed from: component3, reason: from getter */
    public final float getMinZoomLevel() {
        return this.minZoomLevel;
    }

    /* renamed from: component4, reason: from getter */
    public final float getMaxZoomLevel() {
        return this.maxZoomLevel;
    }

    /* renamed from: component5, reason: from getter */
    public final int getMinClusterPoints() {
        return this.minClusterPoints;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getAnimation() {
        return this.animation;
    }

    /* renamed from: component7, reason: from getter */
    public final float getZIndex() {
        return this.zIndex;
    }

    @NotNull
    public final Pair<Float, Float> component8() {
        return this.markerAnchor;
    }

    /* renamed from: component9, reason: from getter */
    public final int getMaxMarkerDistance() {
        return this.maxMarkerDistance;
    }

    @NotNull
    public final EGMapClusteringConfiguration copy(@NotNull List<? extends ActionOnClusterClick> actionOnClick, @NotNull ClusterAlgorithm algorithm, float minZoomLevel, float maxZoomLevel, int minClusterPoints, boolean animation, float zIndex, @NotNull Pair<Float, Float> markerAnchor, int maxMarkerDistance, @NotNull Set<String> excludedQualifiers) {
        Intrinsics.checkNotNullParameter(actionOnClick, "actionOnClick");
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        Intrinsics.checkNotNullParameter(markerAnchor, "markerAnchor");
        Intrinsics.checkNotNullParameter(excludedQualifiers, "excludedQualifiers");
        return new EGMapClusteringConfiguration(actionOnClick, algorithm, minZoomLevel, maxZoomLevel, minClusterPoints, animation, zIndex, markerAnchor, maxMarkerDistance, excludedQualifiers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGMapClusteringConfiguration)) {
            return false;
        }
        EGMapClusteringConfiguration eGMapClusteringConfiguration = (EGMapClusteringConfiguration) other;
        return Intrinsics.m123810e(this.actionOnClick, eGMapClusteringConfiguration.actionOnClick) && this.algorithm == eGMapClusteringConfiguration.algorithm && Float.compare(this.minZoomLevel, eGMapClusteringConfiguration.minZoomLevel) == 0 && Float.compare(this.maxZoomLevel, eGMapClusteringConfiguration.maxZoomLevel) == 0 && this.minClusterPoints == eGMapClusteringConfiguration.minClusterPoints && this.animation == eGMapClusteringConfiguration.animation && Float.compare(this.zIndex, eGMapClusteringConfiguration.zIndex) == 0 && Intrinsics.m123810e(this.markerAnchor, eGMapClusteringConfiguration.markerAnchor) && this.maxMarkerDistance == eGMapClusteringConfiguration.maxMarkerDistance && Intrinsics.m123810e(this.excludedQualifiers, eGMapClusteringConfiguration.excludedQualifiers);
    }

    @NotNull
    public final List<ActionOnClusterClick> getActionOnClick() {
        return this.actionOnClick;
    }

    @NotNull
    public final ClusterAlgorithm getAlgorithm() {
        return this.algorithm;
    }

    public final boolean getAnimation() {
        return this.animation;
    }

    @NotNull
    public final Set<String> getExcludedQualifiers() {
        return this.excludedQualifiers;
    }

    @NotNull
    public final Pair<Float, Float> getMarkerAnchor() {
        return this.markerAnchor;
    }

    public final int getMaxMarkerDistance() {
        return this.maxMarkerDistance;
    }

    public final float getMaxZoomLevel() {
        return this.maxZoomLevel;
    }

    public final int getMinClusterPoints() {
        return this.minClusterPoints;
    }

    public final float getMinZoomLevel() {
        return this.minZoomLevel;
    }

    public final float getZIndex() {
        return this.zIndex;
    }

    public int hashCode() {
        return (((((((((((((((((this.actionOnClick.hashCode() * 31) + this.algorithm.hashCode()) * 31) + Float.hashCode(this.minZoomLevel)) * 31) + Float.hashCode(this.maxZoomLevel)) * 31) + Integer.hashCode(this.minClusterPoints)) * 31) + Boolean.hashCode(this.animation)) * 31) + Float.hashCode(this.zIndex)) * 31) + this.markerAnchor.hashCode()) * 31) + Integer.hashCode(this.maxMarkerDistance)) * 31) + this.excludedQualifiers.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGMapClusteringConfiguration(actionOnClick=" + this.actionOnClick + ", algorithm=" + this.algorithm + ", minZoomLevel=" + this.minZoomLevel + ", maxZoomLevel=" + this.maxZoomLevel + ", minClusterPoints=" + this.minClusterPoints + ", animation=" + this.animation + ", zIndex=" + this.zIndex + ", markerAnchor=" + this.markerAnchor + ", maxMarkerDistance=" + this.maxMarkerDistance + ", excludedQualifiers=" + this.excludedQualifiers + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EGMapClusteringConfiguration(@NotNull List<? extends ActionOnClusterClick> actionOnClick, @NotNull ClusterAlgorithm algorithm, float f14, float f15, int i14, boolean z14, float f16, @NotNull Pair<Float, Float> markerAnchor, int i15, @NotNull Set<String> excludedQualifiers) {
        Intrinsics.checkNotNullParameter(actionOnClick, "actionOnClick");
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        Intrinsics.checkNotNullParameter(markerAnchor, "markerAnchor");
        Intrinsics.checkNotNullParameter(excludedQualifiers, "excludedQualifiers");
        this.actionOnClick = actionOnClick;
        this.algorithm = algorithm;
        this.minZoomLevel = f14;
        this.maxZoomLevel = f15;
        this.minClusterPoints = i14;
        this.animation = z14;
        this.zIndex = f16;
        this.markerAnchor = markerAnchor;
        this.maxMarkerDistance = i15;
        this.excludedQualifiers = excludedQualifiers;
    }

    public /* synthetic */ EGMapClusteringConfiguration(List list, ClusterAlgorithm clusterAlgorithm, float f14, float f15, int i14, boolean z14, float f16, Pair pair, int i15, Set set, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this((i16 & 1) != 0 ? DefaultEGMapClusteringConfiguration.INSTANCE.getActionOnClick() : list, (i16 & 2) != 0 ? DefaultEGMapClusteringConfiguration.INSTANCE.getAlgorithm() : clusterAlgorithm, (i16 & 4) != 0 ? 0.0f : f14, (i16 & 8) != 0 ? 15.0f : f15, (i16 & 16) != 0 ? 5 : i14, (i16 & 32) != 0 ? false : z14, (i16 & 64) != 0 ? 0.0f : f16, (i16 & 128) != 0 ? DefaultEGMapClusteringConfiguration.INSTANCE.getMarkerAnchor() : pair, (i16 & 256) != 0 ? 50 : i15, (i16 & 512) != 0 ? DefaultEGMapClusteringConfiguration.INSTANCE.getExcludedQualifiers() : set);
    }
}
