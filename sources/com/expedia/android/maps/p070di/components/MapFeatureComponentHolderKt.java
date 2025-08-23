package com.expedia.android.maps.p070di.components;

import android.app.Application;
import com.expedia.android.maps.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapFeatureComponentHolder.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, m122960d2 = {"mapFeatureComponent", "Lcom/expedia/android/maps/di/components/MapFeatureComponent;", "Landroid/app/Application;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class MapFeatureComponentHolderKt {
    @NotNull
    public static final MapFeatureComponent mapFeatureComponent(@NotNull Application application) {
        Intrinsics.checkNotNullParameter(application, "<this>");
        return MapFeatureComponentHolder.INSTANCE.provide(MapBaseComponentHolderKt.mapBaseComponent(application));
    }
}
