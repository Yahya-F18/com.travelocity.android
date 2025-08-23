package com.expedia.android.maps.api.configuration;

import android.graphics.Color;
import com.expedia.android.maps.BuildConfig;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: EGMapPolygonConfiguration.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R)\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR)\u0010\r\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\f0\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000bR)\u0010\u000f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\f0\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u0010\u0010\u000bR)\u0010\u0012\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00110\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0013\u0010\u000bR)\u0010\u0014\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00110\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\t\u001a\u0004\b\u0015\u0010\u000bR)\u0010\u0016\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00110\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\t\u001a\u0004\b\u0017\u0010\u000bR)\u0010\u0019\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00180\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\t\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/android/maps/api/configuration/DefaultEGMapPolygonConfiguration;", "", "<init>", "()V", "", "", "", "Ll2/h;", "lineWidth", "Ljava/util/Map;", "getLineWidth", "()Ljava/util/Map;", "Landroid/graphics/Color;", "lineColor", "getLineColor", "fillColor", "getFillColor", "", "show", "getShow", "clickable", "getClickable", "geodesic", "getGeodesic", "", "zIndex", "getZIndex", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class DefaultEGMapPolygonConfiguration {

    @NotNull
    public static final DefaultEGMapPolygonConfiguration INSTANCE = new DefaultEGMapPolygonConfiguration();

    @NotNull
    private static final Map<Set<String>, C42759h> lineWidth = C41077t.m123590j();

    @NotNull
    private static final Map<Set<String>, Color> lineColor = C41077t.m123590j();

    @NotNull
    private static final Map<Set<String>, Color> fillColor = C41077t.m123590j();

    @NotNull
    private static final Map<Set<String>, Boolean> show = C41077t.m123590j();

    @NotNull
    private static final Map<Set<String>, Boolean> clickable = C41077t.m123590j();

    @NotNull
    private static final Map<Set<String>, Boolean> geodesic = C41077t.m123590j();

    @NotNull
    private static final Map<Set<String>, Float> zIndex = C41077t.m123590j();
    public static final int $stable = 8;

    private DefaultEGMapPolygonConfiguration() {
    }

    @NotNull
    public final Map<Set<String>, Boolean> getClickable() {
        return clickable;
    }

    @NotNull
    public final Map<Set<String>, Color> getFillColor() {
        return fillColor;
    }

    @NotNull
    public final Map<Set<String>, Boolean> getGeodesic() {
        return geodesic;
    }

    @NotNull
    public final Map<Set<String>, Color> getLineColor() {
        return lineColor;
    }

    @NotNull
    public final Map<Set<String>, C42759h> getLineWidth() {
        return lineWidth;
    }

    @NotNull
    public final Map<Set<String>, Boolean> getShow() {
        return show;
    }

    @NotNull
    public final Map<Set<String>, Float> getZIndex() {
        return zIndex;
    }
}
