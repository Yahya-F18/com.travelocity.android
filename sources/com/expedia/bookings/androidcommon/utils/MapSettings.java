package com.expedia.bookings.androidcommon.utils;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelSettingsProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/MapSettings;", "", "isClusteringEnabled", "", "isCameraMovesAnimated", "<init>", "(ZZ)V", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class MapSettings {
    public static final int $stable = 0;
    private final boolean isCameraMovesAnimated;
    private final boolean isClusteringEnabled;

    public MapSettings(boolean z14, boolean z15) {
        this.isClusteringEnabled = z14;
        this.isCameraMovesAnimated = z15;
    }

    public static /* synthetic */ MapSettings copy$default(MapSettings mapSettings, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = mapSettings.isClusteringEnabled;
        }
        if ((i14 & 2) != 0) {
            z15 = mapSettings.isCameraMovesAnimated;
        }
        return mapSettings.copy(z14, z15);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsClusteringEnabled() {
        return this.isClusteringEnabled;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsCameraMovesAnimated() {
        return this.isCameraMovesAnimated;
    }

    @NotNull
    public final MapSettings copy(boolean isClusteringEnabled, boolean isCameraMovesAnimated) {
        return new MapSettings(isClusteringEnabled, isCameraMovesAnimated);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapSettings)) {
            return false;
        }
        MapSettings mapSettings = (MapSettings) other;
        return this.isClusteringEnabled == mapSettings.isClusteringEnabled && this.isCameraMovesAnimated == mapSettings.isCameraMovesAnimated;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.isClusteringEnabled) * 31) + Boolean.hashCode(this.isCameraMovesAnimated);
    }

    public final boolean isCameraMovesAnimated() {
        return this.isCameraMovesAnimated;
    }

    public final boolean isClusteringEnabled() {
        return this.isClusteringEnabled;
    }

    @NotNull
    public String toString() {
        return "MapSettings(isClusteringEnabled=" + this.isClusteringEnabled + ", isCameraMovesAnimated=" + this.isCameraMovesAnimated + ")";
    }
}
