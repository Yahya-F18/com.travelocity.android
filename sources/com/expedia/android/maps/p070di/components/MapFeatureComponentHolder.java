package com.expedia.android.maps.p070di.components;

import com.expedia.android.maps.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapFeatureComponentHolder.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\r"}, m122960d2 = {"Lcom/expedia/android/maps/di/components/MapFeatureComponentHolder;", "", "<init>", "()V", "mapFeatureComponent", "Lcom/expedia/android/maps/di/components/MapFeatureComponent;", "getMapFeatureComponent", "()Lcom/expedia/android/maps/di/components/MapFeatureComponent;", "setMapFeatureComponent", "(Lcom/expedia/android/maps/di/components/MapFeatureComponent;)V", "provide", "mapBaseComponent", "Lcom/expedia/android/maps/di/components/MapBaseComponent;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class MapFeatureComponentHolder {
    public static MapFeatureComponent mapFeatureComponent;

    @NotNull
    public static final MapFeatureComponentHolder INSTANCE = new MapFeatureComponentHolder();
    public static final int $stable = 8;

    private MapFeatureComponentHolder() {
    }

    @NotNull
    public final MapFeatureComponent getMapFeatureComponent() {
        MapFeatureComponent mapFeatureComponent2 = mapFeatureComponent;
        if (mapFeatureComponent2 != null) {
            return mapFeatureComponent2;
        }
        Intrinsics.m123828w("mapFeatureComponent");
        return null;
    }

    @NotNull
    public final MapFeatureComponent provide(@NotNull MapBaseComponent mapBaseComponent) {
        Intrinsics.checkNotNullParameter(mapBaseComponent, "mapBaseComponent");
        if (mapFeatureComponent == null) {
            setMapFeatureComponent(DaggerMapFeatureComponent.builder().mapBaseComponent(mapBaseComponent).build());
        }
        return getMapFeatureComponent();
    }

    public final void setMapFeatureComponent(@NotNull MapFeatureComponent mapFeatureComponent2) {
        Intrinsics.checkNotNullParameter(mapFeatureComponent2, "<set-?>");
        mapFeatureComponent = mapFeatureComponent2;
    }
}
