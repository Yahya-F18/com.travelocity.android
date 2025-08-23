package com.expedia.android.maps.api;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.MapIdentifiable;
import com.expedia.android.maps.api.configuration.EGMapFeatureConfiguration;
import com.expedia.android.maps.common.ExtensionsAndHelpersKt;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.p125lx.common.MapConstants;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapFeature.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015B\u001f\b\u0010\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\u0017\u001a\u00020\u0018¢\u0006\u0004\b\u0014\u0010\u0019J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J\u0011\u0010+\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\t\u0010,\u001a\u00020\rHÆ\u0003J\t\u0010-\u001a\u00020\u000fHÆ\u0003J\t\u0010.\u001a\u00020\u0011HÆ\u0003J\t\u0010/\u001a\u00020\u0013HÆ\u0003Js\u00100\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013HÆ\u0001J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u000104HÖ\u0003J\t\u00105\u001a\u00020\rHÖ\u0001J\t\u00106\u001a\u00020\u000bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u00067"}, m122960d2 = {"Lcom/expedia/android/maps/api/MapFeatureConfiguration;", "Lcom/expedia/android/maps/api/MapIdentifiable$MapIdentifiableConfiguration;", "actionOnClick", "", "Lcom/expedia/android/maps/api/MapIdentifiable$ActionOnClick;", "actionOnFeatureSelect", "Lcom/expedia/android/maps/api/MapIdentifiable$ActionOnSelect;", "actionOnFeatureDeselect", "Lcom/expedia/android/maps/api/MapIdentifiable$ActionOnDeselect;", "thresholdGroup", "", "", "threshold", "", "popupPosition", "Lcom/expedia/android/maps/api/MapIdentifiable$PopupPosition;", "markerConfiguration", "Lcom/expedia/android/maps/api/MarkerConfiguration;", "polygonConfiguration", "Lcom/expedia/android/maps/api/PolygonConfiguration;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/Set;ILcom/expedia/android/maps/api/MapIdentifiable$PopupPosition;Lcom/expedia/android/maps/api/MarkerConfiguration;Lcom/expedia/android/maps/api/PolygonConfiguration;)V", "qualifiers", "featureConfiguration", "Lcom/expedia/android/maps/api/configuration/EGMapFeatureConfiguration;", "(Ljava/util/Set;Lcom/expedia/android/maps/api/configuration/EGMapFeatureConfiguration;)V", "getActionOnClick", "()Ljava/util/List;", "getActionOnFeatureSelect", "getActionOnFeatureDeselect", "getThresholdGroup", "()Ljava/util/Set;", "getThreshold", "()I", "getPopupPosition", "()Lcom/expedia/android/maps/api/MapIdentifiable$PopupPosition;", "getMarkerConfiguration", "()Lcom/expedia/android/maps/api/MarkerConfiguration;", "getPolygonConfiguration", "()Lcom/expedia/android/maps/api/PolygonConfiguration;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "toString", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class MapFeatureConfiguration implements MapIdentifiable.MapIdentifiableConfiguration {
    public static final int $stable = 8;

    @NotNull
    private final List<MapIdentifiable.ActionOnClick> actionOnClick;

    @NotNull
    private final List<MapIdentifiable.ActionOnDeselect> actionOnFeatureDeselect;

    @NotNull
    private final List<MapIdentifiable.ActionOnSelect> actionOnFeatureSelect;

    @NotNull
    private final MarkerConfiguration markerConfiguration;

    @NotNull
    private final PolygonConfiguration polygonConfiguration;

    @NotNull
    private final MapIdentifiable.PopupPosition popupPosition;
    private final int threshold;
    private final Set<String> thresholdGroup;

    public MapFeatureConfiguration() {
        this(null, null, null, null, 0, null, null, null, SuggestionResultType.REGION, null);
    }

    public static /* synthetic */ MapFeatureConfiguration copy$default(MapFeatureConfiguration mapFeatureConfiguration, List list, List list2, List list3, Set set, int i14, MapIdentifiable.PopupPosition popupPosition, MarkerConfiguration markerConfiguration, PolygonConfiguration polygonConfiguration, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            list = mapFeatureConfiguration.actionOnClick;
        }
        if ((i15 & 2) != 0) {
            list2 = mapFeatureConfiguration.actionOnFeatureSelect;
        }
        if ((i15 & 4) != 0) {
            list3 = mapFeatureConfiguration.actionOnFeatureDeselect;
        }
        if ((i15 & 8) != 0) {
            set = mapFeatureConfiguration.thresholdGroup;
        }
        if ((i15 & 16) != 0) {
            i14 = mapFeatureConfiguration.threshold;
        }
        if ((i15 & 32) != 0) {
            popupPosition = mapFeatureConfiguration.popupPosition;
        }
        if ((i15 & 64) != 0) {
            markerConfiguration = mapFeatureConfiguration.markerConfiguration;
        }
        if ((i15 & 128) != 0) {
            polygonConfiguration = mapFeatureConfiguration.polygonConfiguration;
        }
        MarkerConfiguration markerConfiguration2 = markerConfiguration;
        PolygonConfiguration polygonConfiguration2 = polygonConfiguration;
        int i16 = i14;
        MapIdentifiable.PopupPosition popupPosition2 = popupPosition;
        return mapFeatureConfiguration.copy(list, list2, list3, set, i16, popupPosition2, markerConfiguration2, polygonConfiguration2);
    }

    @NotNull
    public final List<MapIdentifiable.ActionOnClick> component1() {
        return this.actionOnClick;
    }

    @NotNull
    public final List<MapIdentifiable.ActionOnSelect> component2() {
        return this.actionOnFeatureSelect;
    }

    @NotNull
    public final List<MapIdentifiable.ActionOnDeselect> component3() {
        return this.actionOnFeatureDeselect;
    }

    public final Set<String> component4() {
        return this.thresholdGroup;
    }

    /* renamed from: component5, reason: from getter */
    public final int getThreshold() {
        return this.threshold;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final MapIdentifiable.PopupPosition getPopupPosition() {
        return this.popupPosition;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final MarkerConfiguration getMarkerConfiguration() {
        return this.markerConfiguration;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final PolygonConfiguration getPolygonConfiguration() {
        return this.polygonConfiguration;
    }

    @NotNull
    public final MapFeatureConfiguration copy(@NotNull List<? extends MapIdentifiable.ActionOnClick> actionOnClick, @NotNull List<? extends MapIdentifiable.ActionOnSelect> actionOnFeatureSelect, @NotNull List<? extends MapIdentifiable.ActionOnDeselect> actionOnFeatureDeselect, Set<String> thresholdGroup, int threshold, @NotNull MapIdentifiable.PopupPosition popupPosition, @NotNull MarkerConfiguration markerConfiguration, @NotNull PolygonConfiguration polygonConfiguration) {
        Intrinsics.checkNotNullParameter(actionOnClick, "actionOnClick");
        Intrinsics.checkNotNullParameter(actionOnFeatureSelect, "actionOnFeatureSelect");
        Intrinsics.checkNotNullParameter(actionOnFeatureDeselect, "actionOnFeatureDeselect");
        Intrinsics.checkNotNullParameter(popupPosition, "popupPosition");
        Intrinsics.checkNotNullParameter(markerConfiguration, "markerConfiguration");
        Intrinsics.checkNotNullParameter(polygonConfiguration, "polygonConfiguration");
        return new MapFeatureConfiguration(actionOnClick, actionOnFeatureSelect, actionOnFeatureDeselect, thresholdGroup, threshold, popupPosition, markerConfiguration, polygonConfiguration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapFeatureConfiguration)) {
            return false;
        }
        MapFeatureConfiguration mapFeatureConfiguration = (MapFeatureConfiguration) other;
        return Intrinsics.m123810e(this.actionOnClick, mapFeatureConfiguration.actionOnClick) && Intrinsics.m123810e(this.actionOnFeatureSelect, mapFeatureConfiguration.actionOnFeatureSelect) && Intrinsics.m123810e(this.actionOnFeatureDeselect, mapFeatureConfiguration.actionOnFeatureDeselect) && Intrinsics.m123810e(this.thresholdGroup, mapFeatureConfiguration.thresholdGroup) && this.threshold == mapFeatureConfiguration.threshold && this.popupPosition == mapFeatureConfiguration.popupPosition && Intrinsics.m123810e(this.markerConfiguration, mapFeatureConfiguration.markerConfiguration) && Intrinsics.m123810e(this.polygonConfiguration, mapFeatureConfiguration.polygonConfiguration);
    }

    @NotNull
    public final List<MapIdentifiable.ActionOnClick> getActionOnClick() {
        return this.actionOnClick;
    }

    @NotNull
    public final List<MapIdentifiable.ActionOnDeselect> getActionOnFeatureDeselect() {
        return this.actionOnFeatureDeselect;
    }

    @NotNull
    public final List<MapIdentifiable.ActionOnSelect> getActionOnFeatureSelect() {
        return this.actionOnFeatureSelect;
    }

    @NotNull
    public final MarkerConfiguration getMarkerConfiguration() {
        return this.markerConfiguration;
    }

    @NotNull
    public final PolygonConfiguration getPolygonConfiguration() {
        return this.polygonConfiguration;
    }

    @NotNull
    public final MapIdentifiable.PopupPosition getPopupPosition() {
        return this.popupPosition;
    }

    public final int getThreshold() {
        return this.threshold;
    }

    public final Set<String> getThresholdGroup() {
        return this.thresholdGroup;
    }

    public int hashCode() {
        int iHashCode = ((((this.actionOnClick.hashCode() * 31) + this.actionOnFeatureSelect.hashCode()) * 31) + this.actionOnFeatureDeselect.hashCode()) * 31;
        Set<String> set = this.thresholdGroup;
        return ((((((((iHashCode + (set == null ? 0 : set.hashCode())) * 31) + Integer.hashCode(this.threshold)) * 31) + this.popupPosition.hashCode()) * 31) + this.markerConfiguration.hashCode()) * 31) + this.polygonConfiguration.hashCode();
    }

    @NotNull
    public String toString() {
        return "MapFeatureConfiguration(actionOnClick=" + this.actionOnClick + ", actionOnFeatureSelect=" + this.actionOnFeatureSelect + ", actionOnFeatureDeselect=" + this.actionOnFeatureDeselect + ", thresholdGroup=" + this.thresholdGroup + ", threshold=" + this.threshold + ", popupPosition=" + this.popupPosition + ", markerConfiguration=" + this.markerConfiguration + ", polygonConfiguration=" + this.polygonConfiguration + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MapFeatureConfiguration(@NotNull List<? extends MapIdentifiable.ActionOnClick> actionOnClick, @NotNull List<? extends MapIdentifiable.ActionOnSelect> actionOnFeatureSelect, @NotNull List<? extends MapIdentifiable.ActionOnDeselect> actionOnFeatureDeselect, Set<String> set, int i14, @NotNull MapIdentifiable.PopupPosition popupPosition, @NotNull MarkerConfiguration markerConfiguration, @NotNull PolygonConfiguration polygonConfiguration) {
        Intrinsics.checkNotNullParameter(actionOnClick, "actionOnClick");
        Intrinsics.checkNotNullParameter(actionOnFeatureSelect, "actionOnFeatureSelect");
        Intrinsics.checkNotNullParameter(actionOnFeatureDeselect, "actionOnFeatureDeselect");
        Intrinsics.checkNotNullParameter(popupPosition, "popupPosition");
        Intrinsics.checkNotNullParameter(markerConfiguration, "markerConfiguration");
        Intrinsics.checkNotNullParameter(polygonConfiguration, "polygonConfiguration");
        this.actionOnClick = actionOnClick;
        this.actionOnFeatureSelect = actionOnFeatureSelect;
        this.actionOnFeatureDeselect = actionOnFeatureDeselect;
        this.thresholdGroup = set;
        this.threshold = i14;
        this.popupPosition = popupPosition;
        this.markerConfiguration = markerConfiguration;
        this.polygonConfiguration = polygonConfiguration;
    }

    public /* synthetic */ MapFeatureConfiguration(List list, List list2, List list3, Set set, int i14, MapIdentifiable.PopupPosition popupPosition, MarkerConfiguration markerConfiguration, PolygonConfiguration polygonConfiguration, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? DefaultMapFeatureConfiguration.INSTANCE.getActionOnClick() : list, (i15 & 2) != 0 ? DefaultMapFeatureConfiguration.INSTANCE.getActionOnFeatureSelect() : list2, (i15 & 4) != 0 ? DefaultMapFeatureConfiguration.INSTANCE.getActionOnFeatureDeselect() : list3, (i15 & 8) != 0 ? DefaultMapFeatureConfiguration.INSTANCE.getThresholdGroup() : set, (i15 & 16) != 0 ? Integer.MAX_VALUE : i14, (i15 & 32) != 0 ? DefaultMapFeatureConfiguration.INSTANCE.getPopupPosition() : popupPosition, (i15 & 64) != 0 ? new MarkerConfiguration(null, false, 0.0f, null, 0, MapConstants.DEFAULT_COORDINATE, 0, 0.0f, null, false, 1023, null) : markerConfiguration, (i15 & 128) != 0 ? new PolygonConfiguration(null, null, 0.0f, 0.0f, false, false, false, 127, null) : polygonConfiguration);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MapFeatureConfiguration(@NotNull Set<String> qualifiers, @NotNull EGMapFeatureConfiguration featureConfiguration) {
        Intrinsics.checkNotNullParameter(qualifiers, "qualifiers");
        Intrinsics.checkNotNullParameter(featureConfiguration, "featureConfiguration");
        List<Pair<Set<String>, List<MapIdentifiable.ActionOnClick>>> actionOnClick = featureConfiguration.getInternalConfig$com_expedia_android_maps().getActionOnClick();
        DefaultMapFeatureConfiguration defaultMapFeatureConfiguration = DefaultMapFeatureConfiguration.INSTANCE;
        this((List) ExtensionsAndHelpersKt.getMostMatchingConfiguration(qualifiers, actionOnClick, defaultMapFeatureConfiguration.getActionOnClick()), (List) ExtensionsAndHelpersKt.getMostMatchingConfiguration(qualifiers, featureConfiguration.getInternalConfig$com_expedia_android_maps().getActionOnFeatureSelect(), defaultMapFeatureConfiguration.getActionOnFeatureSelect()), (List) ExtensionsAndHelpersKt.getMostMatchingConfiguration(qualifiers, featureConfiguration.getInternalConfig$com_expedia_android_maps().getActionOnFeatureDeselect(), defaultMapFeatureConfiguration.getActionOnFeatureDeselect()), ExtensionsAndHelpersKt.getMostMatchingConfigurationKey(qualifiers, featureConfiguration.getInternalConfig$com_expedia_android_maps().getThreshold()), ((Number) ExtensionsAndHelpersKt.getMostMatchingConfiguration(qualifiers, featureConfiguration.getInternalConfig$com_expedia_android_maps().getThreshold(), Integer.MAX_VALUE)).intValue(), (MapIdentifiable.PopupPosition) ExtensionsAndHelpersKt.getMostMatchingConfiguration(qualifiers, featureConfiguration.getInternalConfig$com_expedia_android_maps().getPopupPosition(), defaultMapFeatureConfiguration.getPopupPosition()), new MarkerConfiguration(qualifiers, featureConfiguration), new PolygonConfiguration(qualifiers, featureConfiguration));
    }
}
