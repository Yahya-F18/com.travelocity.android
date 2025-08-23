package com.expedia.android.maps.routes;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.Route;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGPolyline.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, m122960d2 = {"toEGPolyline", "Lcom/expedia/android/maps/routes/EGPolyline;", "Lcom/expedia/android/maps/api/Route;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class EGPolylineKt {
    @NotNull
    public static final EGPolyline toEGPolyline(@NotNull Route route) {
        Intrinsics.checkNotNullParameter(route, "<this>");
        return new EGPolyline(route.getId(), route.getPoints(), route.getConfiguration$com_expedia_android_maps().getPolylineConfiguration().getLineStyle(), route.getConfiguration$com_expedia_android_maps().getPolylineConfiguration().getLineType(), route.getConfiguration$com_expedia_android_maps().getPolylineConfiguration().getColor(), route.getConfiguration$com_expedia_android_maps().getPolylineConfiguration().getWidth(), route.getConfiguration$com_expedia_android_maps().getPolylineConfiguration().getDashLength(), route.getConfiguration$com_expedia_android_maps().getPolylineConfiguration().getGapLength(), route.getConfiguration$com_expedia_android_maps().getPolylineConfiguration().getZIndex());
    }
}
