package com.expedia.android.maps.p070di.components;

import android.app.Application;
import com.expedia.android.maps.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapBaseComponentHolder.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\r"}, m122960d2 = {"Lcom/expedia/android/maps/di/components/MapBaseComponentHolder;", "", "<init>", "()V", "mapBaseComponent", "Lcom/expedia/android/maps/di/components/MapBaseComponent;", "getMapBaseComponent", "()Lcom/expedia/android/maps/di/components/MapBaseComponent;", "setMapBaseComponent", "(Lcom/expedia/android/maps/di/components/MapBaseComponent;)V", "provide", "application", "Landroid/app/Application;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class MapBaseComponentHolder {
    public static MapBaseComponent mapBaseComponent;

    @NotNull
    public static final MapBaseComponentHolder INSTANCE = new MapBaseComponentHolder();
    public static final int $stable = 8;

    private MapBaseComponentHolder() {
    }

    @NotNull
    public final MapBaseComponent getMapBaseComponent() {
        MapBaseComponent mapBaseComponent2 = mapBaseComponent;
        if (mapBaseComponent2 != null) {
            return mapBaseComponent2;
        }
        Intrinsics.m123828w("mapBaseComponent");
        return null;
    }

    @NotNull
    public final MapBaseComponent provide(@NotNull Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        if (mapBaseComponent == null) {
            setMapBaseComponent(DaggerMapBaseComponent.builder().bindContext(application).build());
        }
        return getMapBaseComponent();
    }

    public final void setMapBaseComponent(@NotNull MapBaseComponent mapBaseComponent2) {
        Intrinsics.checkNotNullParameter(mapBaseComponent2, "<set-?>");
        mapBaseComponent = mapBaseComponent2;
    }
}
