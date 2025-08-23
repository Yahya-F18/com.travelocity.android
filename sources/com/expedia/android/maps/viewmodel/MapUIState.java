package com.expedia.android.maps.viewmodel;

import androidx.compose.foundation.layout.InterfaceC2006f1;
import com.expedia.android.maps.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapUIState.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0012\b\u0081\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0019JV\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0011J\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b*\u0010\u0015R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b,\u0010\u0017R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010-\u001a\u0004\b.\u0010\u0019R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\f\u0010-\u001a\u0004\b/\u0010\u0019R\u0017\u0010\r\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\r\u0010-\u001a\u0004\b0\u0010\u0019¨\u00061"}, m122960d2 = {"Lcom/expedia/android/maps/viewmodel/MapUIState;", "", "", "styleId", "Landroidx/compose/foundation/layout/f1;", "contentPadding", "Lcom/expedia/android/maps/viewmodel/GestureState;", "gestureState", "Lcom/expedia/android/maps/viewmodel/MapElementsState;", "mapElementsState", "", "mergeDescendants", "updateCameraOnPaddingUpdate", "useAdvancedMarkers", "<init>", "(Ljava/lang/String;Landroidx/compose/foundation/layout/f1;Lcom/expedia/android/maps/viewmodel/GestureState;Lcom/expedia/android/maps/viewmodel/MapElementsState;ZZZ)V", "component1", "()Ljava/lang/String;", "component2", "()Landroidx/compose/foundation/layout/f1;", "component3", "()Lcom/expedia/android/maps/viewmodel/GestureState;", "component4", "()Lcom/expedia/android/maps/viewmodel/MapElementsState;", "component5", "()Z", "component6", "component7", "copy", "(Ljava/lang/String;Landroidx/compose/foundation/layout/f1;Lcom/expedia/android/maps/viewmodel/GestureState;Lcom/expedia/android/maps/viewmodel/MapElementsState;ZZZ)Lcom/expedia/android/maps/viewmodel/MapUIState;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getStyleId", "Landroidx/compose/foundation/layout/f1;", "getContentPadding", "Lcom/expedia/android/maps/viewmodel/GestureState;", "getGestureState", "Lcom/expedia/android/maps/viewmodel/MapElementsState;", "getMapElementsState", "Z", "getMergeDescendants", "getUpdateCameraOnPaddingUpdate", "getUseAdvancedMarkers", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class MapUIState {
    public static final int $stable = 0;

    @NotNull
    private final InterfaceC2006f1 contentPadding;

    @NotNull
    private final GestureState gestureState;

    @NotNull
    private final MapElementsState mapElementsState;
    private final boolean mergeDescendants;

    @NotNull
    private final String styleId;
    private final boolean updateCameraOnPaddingUpdate;
    private final boolean useAdvancedMarkers;

    public MapUIState(@NotNull String styleId, @NotNull InterfaceC2006f1 contentPadding, @NotNull GestureState gestureState, @NotNull MapElementsState mapElementsState, boolean z14, boolean z15, boolean z16) {
        Intrinsics.checkNotNullParameter(styleId, "styleId");
        Intrinsics.checkNotNullParameter(contentPadding, "contentPadding");
        Intrinsics.checkNotNullParameter(gestureState, "gestureState");
        Intrinsics.checkNotNullParameter(mapElementsState, "mapElementsState");
        this.styleId = styleId;
        this.contentPadding = contentPadding;
        this.gestureState = gestureState;
        this.mapElementsState = mapElementsState;
        this.mergeDescendants = z14;
        this.updateCameraOnPaddingUpdate = z15;
        this.useAdvancedMarkers = z16;
    }

    public static /* synthetic */ MapUIState copy$default(MapUIState mapUIState, String str, InterfaceC2006f1 interfaceC2006f1, GestureState gestureState, MapElementsState mapElementsState, boolean z14, boolean z15, boolean z16, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = mapUIState.styleId;
        }
        if ((i14 & 2) != 0) {
            interfaceC2006f1 = mapUIState.contentPadding;
        }
        if ((i14 & 4) != 0) {
            gestureState = mapUIState.gestureState;
        }
        if ((i14 & 8) != 0) {
            mapElementsState = mapUIState.mapElementsState;
        }
        if ((i14 & 16) != 0) {
            z14 = mapUIState.mergeDescendants;
        }
        if ((i14 & 32) != 0) {
            z15 = mapUIState.updateCameraOnPaddingUpdate;
        }
        if ((i14 & 64) != 0) {
            z16 = mapUIState.useAdvancedMarkers;
        }
        boolean z17 = z15;
        boolean z18 = z16;
        boolean z19 = z14;
        GestureState gestureState2 = gestureState;
        return mapUIState.copy(str, interfaceC2006f1, gestureState2, mapElementsState, z19, z17, z18);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getStyleId() {
        return this.styleId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final InterfaceC2006f1 getContentPadding() {
        return this.contentPadding;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final GestureState getGestureState() {
        return this.gestureState;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final MapElementsState getMapElementsState() {
        return this.mapElementsState;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getMergeDescendants() {
        return this.mergeDescendants;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getUpdateCameraOnPaddingUpdate() {
        return this.updateCameraOnPaddingUpdate;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getUseAdvancedMarkers() {
        return this.useAdvancedMarkers;
    }

    @NotNull
    public final MapUIState copy(@NotNull String styleId, @NotNull InterfaceC2006f1 contentPadding, @NotNull GestureState gestureState, @NotNull MapElementsState mapElementsState, boolean mergeDescendants, boolean updateCameraOnPaddingUpdate, boolean useAdvancedMarkers) {
        Intrinsics.checkNotNullParameter(styleId, "styleId");
        Intrinsics.checkNotNullParameter(contentPadding, "contentPadding");
        Intrinsics.checkNotNullParameter(gestureState, "gestureState");
        Intrinsics.checkNotNullParameter(mapElementsState, "mapElementsState");
        return new MapUIState(styleId, contentPadding, gestureState, mapElementsState, mergeDescendants, updateCameraOnPaddingUpdate, useAdvancedMarkers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapUIState)) {
            return false;
        }
        MapUIState mapUIState = (MapUIState) other;
        return Intrinsics.m123810e(this.styleId, mapUIState.styleId) && Intrinsics.m123810e(this.contentPadding, mapUIState.contentPadding) && Intrinsics.m123810e(this.gestureState, mapUIState.gestureState) && Intrinsics.m123810e(this.mapElementsState, mapUIState.mapElementsState) && this.mergeDescendants == mapUIState.mergeDescendants && this.updateCameraOnPaddingUpdate == mapUIState.updateCameraOnPaddingUpdate && this.useAdvancedMarkers == mapUIState.useAdvancedMarkers;
    }

    @NotNull
    public final InterfaceC2006f1 getContentPadding() {
        return this.contentPadding;
    }

    @NotNull
    public final GestureState getGestureState() {
        return this.gestureState;
    }

    @NotNull
    public final MapElementsState getMapElementsState() {
        return this.mapElementsState;
    }

    public final boolean getMergeDescendants() {
        return this.mergeDescendants;
    }

    @NotNull
    public final String getStyleId() {
        return this.styleId;
    }

    public final boolean getUpdateCameraOnPaddingUpdate() {
        return this.updateCameraOnPaddingUpdate;
    }

    public final boolean getUseAdvancedMarkers() {
        return this.useAdvancedMarkers;
    }

    public int hashCode() {
        return (((((((((((this.styleId.hashCode() * 31) + this.contentPadding.hashCode()) * 31) + this.gestureState.hashCode()) * 31) + this.mapElementsState.hashCode()) * 31) + Boolean.hashCode(this.mergeDescendants)) * 31) + Boolean.hashCode(this.updateCameraOnPaddingUpdate)) * 31) + Boolean.hashCode(this.useAdvancedMarkers);
    }

    @NotNull
    public String toString() {
        return "MapUIState(styleId=" + this.styleId + ", contentPadding=" + this.contentPadding + ", gestureState=" + this.gestureState + ", mapElementsState=" + this.mapElementsState + ", mergeDescendants=" + this.mergeDescendants + ", updateCameraOnPaddingUpdate=" + this.updateCameraOnPaddingUpdate + ", useAdvancedMarkers=" + this.useAdvancedMarkers + ")";
    }

    public /* synthetic */ MapUIState(String str, InterfaceC2006f1 interfaceC2006f1, GestureState gestureState, MapElementsState mapElementsState, boolean z14, boolean z15, boolean z16, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, interfaceC2006f1, gestureState, mapElementsState, (i14 & 16) != 0 ? false : z14, (i14 & 32) != 0 ? true : z15, z16);
    }
}
