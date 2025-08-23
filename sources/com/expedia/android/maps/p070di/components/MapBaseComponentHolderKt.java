package com.expedia.android.maps.p070di.components;

import android.app.Application;
import com.expedia.android.maps.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapBaseComponentHolder.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, m122960d2 = {"mapBaseComponent", "Lcom/expedia/android/maps/di/components/MapBaseComponent;", "Landroid/app/Application;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class MapBaseComponentHolderKt {
    @NotNull
    public static final MapBaseComponent mapBaseComponent(@NotNull Application application) {
        Intrinsics.checkNotNullParameter(application, "<this>");
        return MapBaseComponentHolder.INSTANCE.provide(application);
    }
}
