package com.expedia.android.maps.api;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.MapIdentifiable;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapFeature.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/android/maps/api/DefaultMapFeatureConfiguration;", "", "<init>", "()V", "actionOnClick", "", "Lcom/expedia/android/maps/api/MapIdentifiable$ActionOnClick;", "getActionOnClick", "()Ljava/util/List;", "actionOnFeatureSelect", "Lcom/expedia/android/maps/api/MapIdentifiable$ActionOnSelect;", "getActionOnFeatureSelect", "actionOnFeatureDeselect", "Lcom/expedia/android/maps/api/MapIdentifiable$ActionOnDeselect;", "getActionOnFeatureDeselect", "thresholdGroup", "", "", "getThresholdGroup", "()Ljava/util/Set;", "threshold", "", "popupPosition", "Lcom/expedia/android/maps/api/MapIdentifiable$PopupPosition;", "getPopupPosition", "()Lcom/expedia/android/maps/api/MapIdentifiable$PopupPosition;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class DefaultMapFeatureConfiguration {
    public static final int threshold = Integer.MAX_VALUE;
    private static final Set<String> thresholdGroup = null;

    @NotNull
    public static final DefaultMapFeatureConfiguration INSTANCE = new DefaultMapFeatureConfiguration();

    @NotNull
    private static final List<MapIdentifiable.ActionOnClick> actionOnClick = C41062e.m123518e(MapIdentifiable.ActionOnClick.SELECT);

    @NotNull
    private static final List<MapIdentifiable.ActionOnSelect> actionOnFeatureSelect = C41062e.m123518e(MapIdentifiable.ActionOnSelect.HIGHLIGHT);

    @NotNull
    private static final List<MapIdentifiable.ActionOnDeselect> actionOnFeatureDeselect = C41062e.m123518e(MapIdentifiable.ActionOnDeselect.DEHIGHLIGHT);

    @NotNull
    private static final MapIdentifiable.PopupPosition popupPosition = MapIdentifiable.PopupPosition.ABOVE;
    public static final int $stable = 8;

    private DefaultMapFeatureConfiguration() {
    }

    @NotNull
    public final List<MapIdentifiable.ActionOnClick> getActionOnClick() {
        return actionOnClick;
    }

    @NotNull
    public final List<MapIdentifiable.ActionOnDeselect> getActionOnFeatureDeselect() {
        return actionOnFeatureDeselect;
    }

    @NotNull
    public final List<MapIdentifiable.ActionOnSelect> getActionOnFeatureSelect() {
        return actionOnFeatureSelect;
    }

    @NotNull
    public final MapIdentifiable.PopupPosition getPopupPosition() {
        return popupPosition;
    }

    public final Set<String> getThresholdGroup() {
        return thresholdGroup;
    }
}
