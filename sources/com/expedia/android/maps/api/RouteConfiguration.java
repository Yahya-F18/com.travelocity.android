package com.expedia.android.maps.api;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.MapIdentifiable;
import com.expedia.android.maps.api.configuration.EGMapRoutesConfiguration;
import com.expedia.android.maps.common.ExtensionsAndHelpersKt;
import com.expedia.bookings.data.SuggestionResultType;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Route.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fB\u001f\b\u0010\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u000b\u0010\u0012J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003JC\u0010\u001d\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u000fHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006%"}, m122960d2 = {"Lcom/expedia/android/maps/api/RouteConfiguration;", "Lcom/expedia/android/maps/api/MapIdentifiable$MapIdentifiableConfiguration;", "actionOnClick", "", "Lcom/expedia/android/maps/api/MapIdentifiable$ActionOnClick;", "actionOnSelect", "Lcom/expedia/android/maps/api/MapIdentifiable$ActionOnSelect;", "actionOnDeselect", "Lcom/expedia/android/maps/api/MapIdentifiable$ActionOnDeselect;", "polylineConfiguration", "Lcom/expedia/android/maps/api/PolylineConfiguration;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/expedia/android/maps/api/PolylineConfiguration;)V", "qualifiers", "", "", "referenceConfiguration", "Lcom/expedia/android/maps/api/configuration/EGMapRoutesConfiguration;", "(Ljava/util/Set;Lcom/expedia/android/maps/api/configuration/EGMapRoutesConfiguration;)V", "getActionOnClick", "()Ljava/util/List;", "getActionOnSelect", "getActionOnDeselect", "getPolylineConfiguration", "()Lcom/expedia/android/maps/api/PolylineConfiguration;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class RouteConfiguration implements MapIdentifiable.MapIdentifiableConfiguration {
    public static final int $stable = 8;

    @NotNull
    private final List<MapIdentifiable.ActionOnClick> actionOnClick;

    @NotNull
    private final List<MapIdentifiable.ActionOnDeselect> actionOnDeselect;

    @NotNull
    private final List<MapIdentifiable.ActionOnSelect> actionOnSelect;

    @NotNull
    private final PolylineConfiguration polylineConfiguration;

    public RouteConfiguration() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RouteConfiguration copy$default(RouteConfiguration routeConfiguration, List list, List list2, List list3, PolylineConfiguration polylineConfiguration, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = routeConfiguration.actionOnClick;
        }
        if ((i14 & 2) != 0) {
            list2 = routeConfiguration.actionOnSelect;
        }
        if ((i14 & 4) != 0) {
            list3 = routeConfiguration.actionOnDeselect;
        }
        if ((i14 & 8) != 0) {
            polylineConfiguration = routeConfiguration.polylineConfiguration;
        }
        return routeConfiguration.copy(list, list2, list3, polylineConfiguration);
    }

    @NotNull
    public final List<MapIdentifiable.ActionOnClick> component1() {
        return this.actionOnClick;
    }

    @NotNull
    public final List<MapIdentifiable.ActionOnSelect> component2() {
        return this.actionOnSelect;
    }

    @NotNull
    public final List<MapIdentifiable.ActionOnDeselect> component3() {
        return this.actionOnDeselect;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final PolylineConfiguration getPolylineConfiguration() {
        return this.polylineConfiguration;
    }

    @NotNull
    public final RouteConfiguration copy(@NotNull List<? extends MapIdentifiable.ActionOnClick> actionOnClick, @NotNull List<? extends MapIdentifiable.ActionOnSelect> actionOnSelect, @NotNull List<? extends MapIdentifiable.ActionOnDeselect> actionOnDeselect, @NotNull PolylineConfiguration polylineConfiguration) {
        Intrinsics.checkNotNullParameter(actionOnClick, "actionOnClick");
        Intrinsics.checkNotNullParameter(actionOnSelect, "actionOnSelect");
        Intrinsics.checkNotNullParameter(actionOnDeselect, "actionOnDeselect");
        Intrinsics.checkNotNullParameter(polylineConfiguration, "polylineConfiguration");
        return new RouteConfiguration(actionOnClick, actionOnSelect, actionOnDeselect, polylineConfiguration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteConfiguration)) {
            return false;
        }
        RouteConfiguration routeConfiguration = (RouteConfiguration) other;
        return Intrinsics.m123810e(this.actionOnClick, routeConfiguration.actionOnClick) && Intrinsics.m123810e(this.actionOnSelect, routeConfiguration.actionOnSelect) && Intrinsics.m123810e(this.actionOnDeselect, routeConfiguration.actionOnDeselect) && Intrinsics.m123810e(this.polylineConfiguration, routeConfiguration.polylineConfiguration);
    }

    @NotNull
    public final List<MapIdentifiable.ActionOnClick> getActionOnClick() {
        return this.actionOnClick;
    }

    @NotNull
    public final List<MapIdentifiable.ActionOnDeselect> getActionOnDeselect() {
        return this.actionOnDeselect;
    }

    @NotNull
    public final List<MapIdentifiable.ActionOnSelect> getActionOnSelect() {
        return this.actionOnSelect;
    }

    @NotNull
    public final PolylineConfiguration getPolylineConfiguration() {
        return this.polylineConfiguration;
    }

    public int hashCode() {
        return (((((this.actionOnClick.hashCode() * 31) + this.actionOnSelect.hashCode()) * 31) + this.actionOnDeselect.hashCode()) * 31) + this.polylineConfiguration.hashCode();
    }

    @NotNull
    public String toString() {
        return "RouteConfiguration(actionOnClick=" + this.actionOnClick + ", actionOnSelect=" + this.actionOnSelect + ", actionOnDeselect=" + this.actionOnDeselect + ", polylineConfiguration=" + this.polylineConfiguration + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RouteConfiguration(@NotNull List<? extends MapIdentifiable.ActionOnClick> actionOnClick, @NotNull List<? extends MapIdentifiable.ActionOnSelect> actionOnSelect, @NotNull List<? extends MapIdentifiable.ActionOnDeselect> actionOnDeselect, @NotNull PolylineConfiguration polylineConfiguration) {
        Intrinsics.checkNotNullParameter(actionOnClick, "actionOnClick");
        Intrinsics.checkNotNullParameter(actionOnSelect, "actionOnSelect");
        Intrinsics.checkNotNullParameter(actionOnDeselect, "actionOnDeselect");
        Intrinsics.checkNotNullParameter(polylineConfiguration, "polylineConfiguration");
        this.actionOnClick = actionOnClick;
        this.actionOnSelect = actionOnSelect;
        this.actionOnDeselect = actionOnDeselect;
        this.polylineConfiguration = polylineConfiguration;
    }

    public /* synthetic */ RouteConfiguration(List list, List list2, List list3, PolylineConfiguration polylineConfiguration, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? DefaultRouteConfiguration.INSTANCE.getActionOnClick() : list, (i14 & 2) != 0 ? DefaultRouteConfiguration.INSTANCE.getActionOnFeatureSelect() : list2, (i14 & 4) != 0 ? DefaultRouteConfiguration.INSTANCE.getActionOnFeatureDeselect() : list3, (i14 & 8) != 0 ? new PolylineConfiguration(null, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, false, SuggestionResultType.REGION, null) : polylineConfiguration);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RouteConfiguration(@NotNull Set<String> qualifiers, @NotNull EGMapRoutesConfiguration referenceConfiguration) {
        Intrinsics.checkNotNullParameter(qualifiers, "qualifiers");
        Intrinsics.checkNotNullParameter(referenceConfiguration, "referenceConfiguration");
        List<Pair<Set<String>, List<MapIdentifiable.ActionOnClick>>> actionOnClick = referenceConfiguration.getInternalConfiguration$com_expedia_android_maps().getActionOnClick();
        DefaultRouteConfiguration defaultRouteConfiguration = DefaultRouteConfiguration.INSTANCE;
        this((List) ExtensionsAndHelpersKt.getMostMatchingConfiguration(qualifiers, actionOnClick, defaultRouteConfiguration.getActionOnClick()), (List) ExtensionsAndHelpersKt.getMostMatchingConfiguration(qualifiers, referenceConfiguration.getInternalConfiguration$com_expedia_android_maps().getActionOnFeatureSelect(), defaultRouteConfiguration.getActionOnFeatureSelect()), (List) ExtensionsAndHelpersKt.getMostMatchingConfiguration(qualifiers, referenceConfiguration.getInternalConfiguration$com_expedia_android_maps().getActionOnFeatureDeselect(), defaultRouteConfiguration.getActionOnFeatureDeselect()), new PolylineConfiguration(qualifiers, referenceConfiguration));
    }
}
