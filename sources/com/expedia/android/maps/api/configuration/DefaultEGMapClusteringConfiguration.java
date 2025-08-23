package com.expedia.android.maps.api.configuration;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.clustering.ActionOnClusterClick;
import com.expedia.android.maps.clustering.ClusterAlgorithm;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41063f;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGMapClusteringConfiguration.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00060\u0006j\u0002`\u0013X\u0086T¢\u0006\u0002\n\u0000R\u0012\u0010\u0014\u001a\u00060\u0006j\u0002`\u0013X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0016X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lcom/expedia/android/maps/api/configuration/DefaultEGMapClusteringConfiguration;", "", "<init>", "()V", "markerAnchor", "Lkotlin/Pair;", "", "getMarkerAnchor", "()Lkotlin/Pair;", "actionOnClick", "", "Lcom/expedia/android/maps/clustering/ActionOnClusterClick;", "getActionOnClick", "()Ljava/util/List;", "algorithm", "Lcom/expedia/android/maps/clustering/ClusterAlgorithm;", "getAlgorithm", "()Lcom/expedia/android/maps/clustering/ClusterAlgorithm;", "minZoomLevel", "Lcom/expedia/android/maps/api/ZoomLevel;", "maxZoomLevel", "minClusterPoints", "", DialogElement.JSON_PROPERTY_ANIMATION, "", "zIndex", "maxMarkerDistance", "excludedQualifiers", "", "", "getExcludedQualifiers", "()Ljava/util/Set;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class DefaultEGMapClusteringConfiguration {
    public static final int $stable;

    @NotNull
    public static final DefaultEGMapClusteringConfiguration INSTANCE = new DefaultEGMapClusteringConfiguration();

    @NotNull
    private static final List<ActionOnClusterClick> actionOnClick;

    @NotNull
    private static final ClusterAlgorithm algorithm;
    public static final boolean animation = false;

    @NotNull
    private static final Set<String> excludedQualifiers;

    @NotNull
    private static final Pair<Float, Float> markerAnchor;
    public static final int maxMarkerDistance = 50;
    public static final float maxZoomLevel = 15.0f;
    public static final int minClusterPoints = 5;
    public static final float minZoomLevel = 0.0f;
    public static final float zIndex = 0.0f;

    static {
        Float fValueOf = Float.valueOf(0.5f);
        markerAnchor = new Pair<>(fValueOf, fValueOf);
        actionOnClick = C41063f.m123527n();
        algorithm = ClusterAlgorithm.NONE;
        excludedQualifiers = new LinkedHashSet();
        $stable = 8;
    }

    private DefaultEGMapClusteringConfiguration() {
    }

    @NotNull
    public final List<ActionOnClusterClick> getActionOnClick() {
        return actionOnClick;
    }

    @NotNull
    public final ClusterAlgorithm getAlgorithm() {
        return algorithm;
    }

    @NotNull
    public final Set<String> getExcludedQualifiers() {
        return excludedQualifiers;
    }

    @NotNull
    public final Pair<Float, Float> getMarkerAnchor() {
        return markerAnchor;
    }
}
