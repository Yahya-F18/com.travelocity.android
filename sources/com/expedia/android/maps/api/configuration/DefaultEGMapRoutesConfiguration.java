package com.expedia.android.maps.api.configuration;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.MapIdentifiable;
import com.expedia.android.maps.api.Route;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGMapRoutesConfiguration.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R2\u0010\u0004\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR2\u0010\u000e\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\b0\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR2\u0010\u0012\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\b0\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\rR#\u0010\u0016\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\u00170\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000bR#\u0010\u0019\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\u001a0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u000bR#\u0010\u001c\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\u001d0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u000bR#\u0010\u001f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020 0\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u000bR#\u0010\"\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020 0\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u000bR#\u0010$\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020 0\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u000bR#\u0010&\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020 0\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u000bR#\u0010(\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020)0\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u000b¨\u0006+"}, m122960d2 = {"Lcom/expedia/android/maps/api/configuration/DefaultEGMapRoutesConfiguration;", "", "<init>", "()V", "actionOnClick", "", "", "", "", "Lcom/expedia/android/maps/api/MapIdentifiable$ActionOnClick;", "getActionOnClick", "()Ljava/util/Map;", "setActionOnClick", "(Ljava/util/Map;)V", "actionOnFeatureSelect", "Lcom/expedia/android/maps/api/MapIdentifiable$ActionOnSelect;", "getActionOnFeatureSelect", "setActionOnFeatureSelect", "actionOnFeatureDeselect", "Lcom/expedia/android/maps/api/MapIdentifiable$ActionOnDeselect;", "getActionOnFeatureDeselect", "setActionOnFeatureDeselect", "lineStyle", "Lcom/expedia/android/maps/api/Route$LineStyle;", "getLineStyle", "lineType", "Lcom/expedia/android/maps/api/Route$LineType;", "getLineType", "color", "", "getColor", OTUXParamsKeys.OT_UX_WIDTH, "", "getWidth", "dashLength", "getDashLength", "gapLength", "getGapLength", "zIndex", "getZIndex", "show", "", "getShow", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class DefaultEGMapRoutesConfiguration {

    @NotNull
    public static final DefaultEGMapRoutesConfiguration INSTANCE = new DefaultEGMapRoutesConfiguration();

    @NotNull
    private static Map<Set<String>, ? extends List<? extends MapIdentifiable.ActionOnClick>> actionOnClick = C41077t.m123590j();

    @NotNull
    private static Map<Set<String>, ? extends List<? extends MapIdentifiable.ActionOnSelect>> actionOnFeatureSelect = C41077t.m123590j();

    @NotNull
    private static Map<Set<String>, ? extends List<? extends MapIdentifiable.ActionOnDeselect>> actionOnFeatureDeselect = C41077t.m123590j();

    @NotNull
    private static final Map<Set<String>, Route.LineStyle> lineStyle = C41077t.m123590j();

    @NotNull
    private static final Map<Set<String>, Route.LineType> lineType = C41077t.m123590j();

    @NotNull
    private static final Map<Set<String>, Integer> color = C41077t.m123590j();

    @NotNull
    private static final Map<Set<String>, Float> width = C41077t.m123590j();

    @NotNull
    private static final Map<Set<String>, Float> dashLength = C41077t.m123590j();

    @NotNull
    private static final Map<Set<String>, Float> gapLength = C41077t.m123590j();

    @NotNull
    private static final Map<Set<String>, Float> zIndex = C41077t.m123590j();

    @NotNull
    private static final Map<Set<String>, Boolean> show = C41077t.m123590j();
    public static final int $stable = 8;

    private DefaultEGMapRoutesConfiguration() {
    }

    @NotNull
    public final Map<Set<String>, List<MapIdentifiable.ActionOnClick>> getActionOnClick() {
        return actionOnClick;
    }

    @NotNull
    public final Map<Set<String>, List<MapIdentifiable.ActionOnDeselect>> getActionOnFeatureDeselect() {
        return actionOnFeatureDeselect;
    }

    @NotNull
    public final Map<Set<String>, List<MapIdentifiable.ActionOnSelect>> getActionOnFeatureSelect() {
        return actionOnFeatureSelect;
    }

    @NotNull
    public final Map<Set<String>, Integer> getColor() {
        return color;
    }

    @NotNull
    public final Map<Set<String>, Float> getDashLength() {
        return dashLength;
    }

    @NotNull
    public final Map<Set<String>, Float> getGapLength() {
        return gapLength;
    }

    @NotNull
    public final Map<Set<String>, Route.LineStyle> getLineStyle() {
        return lineStyle;
    }

    @NotNull
    public final Map<Set<String>, Route.LineType> getLineType() {
        return lineType;
    }

    @NotNull
    public final Map<Set<String>, Boolean> getShow() {
        return show;
    }

    @NotNull
    public final Map<Set<String>, Float> getWidth() {
        return width;
    }

    @NotNull
    public final Map<Set<String>, Float> getZIndex() {
        return zIndex;
    }

    public final void setActionOnClick(@NotNull Map<Set<String>, ? extends List<? extends MapIdentifiable.ActionOnClick>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        actionOnClick = map;
    }

    public final void setActionOnFeatureDeselect(@NotNull Map<Set<String>, ? extends List<? extends MapIdentifiable.ActionOnDeselect>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        actionOnFeatureDeselect = map;
    }

    public final void setActionOnFeatureSelect(@NotNull Map<Set<String>, ? extends List<? extends MapIdentifiable.ActionOnSelect>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        actionOnFeatureSelect = map;
    }
}
