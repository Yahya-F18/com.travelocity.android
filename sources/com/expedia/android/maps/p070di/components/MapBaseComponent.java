package com.expedia.android.maps.p070di.components;

import android.content.Context;
import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.p070di.scopes.MapBaseSingletonScope;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapBaseComponent.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m122960d2 = {"Lcom/expedia/android/maps/di/components/MapBaseComponent;", "", "Builder", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@MapBaseSingletonScope
/* loaded from: classes3.dex */
public interface MapBaseComponent {

    /* compiled from: MapBaseComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004H'J\b\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/android/maps/di/components/MapBaseComponent$Builder;", "", "bindContext", "context", "Landroid/content/Context;", "build", "Lcom/expedia/android/maps/di/components/MapBaseComponent;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Builder {
        @NotNull
        Builder bindContext(@NotNull Context context);

        @NotNull
        MapBaseComponent build();
    }
}
