package com.expedia.cars.utils;

import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarConstants.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u001d\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\r¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/cars/utils/MapFilterPill;", "", "<init>", "()V", "ICON_MAP", "", "ICON_MENU", "ICON_FILTER", "CAR_MARKER", "PLACE_MARKER", "FILTER_ANALYTICS", "Lkotlin/Pair;", "getFILTER_ANALYTICS", "()Lkotlin/Pair;", "ZOOM_IN_ANALYTICS", "getZOOM_IN_ANALYTICS", "ZOOM_OUT_ANALYTICS", "getZOOM_OUT_ANALYTICS", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class MapFilterPill {
    public static final int $stable = 0;

    @NotNull
    public static final String CAR_MARKER = "Car Map Marker";

    @NotNull
    public static final String ICON_FILTER = "icon__tune";

    @NotNull
    public static final String ICON_MAP = "icon__map";

    @NotNull
    public static final String ICON_MENU = "icon__menu";

    @NotNull
    public static final String PLACE_MARKER = "Place Map Marker";

    @NotNull
    public static final MapFilterPill INSTANCE = new MapFilterPill();

    @NotNull
    private static final Pair<String, String> FILTER_ANALYTICS = new Pair<>("click-SR-Map-filterButtonSelected", "CAR.SR.Map.Filters");

    @NotNull
    private static final Pair<String, String> ZOOM_IN_ANALYTICS = new Pair<>("click-SR-Map-zoomIn", "Cars.SR.Maps.ZoomIn");

    @NotNull
    private static final Pair<String, String> ZOOM_OUT_ANALYTICS = new Pair<>("click-SR-Map-zoomOut", "Cars.SR.Maps.ZoomOut");

    private MapFilterPill() {
    }

    @NotNull
    public final Pair<String, String> getFILTER_ANALYTICS() {
        return FILTER_ANALYTICS;
    }

    @NotNull
    public final Pair<String, String> getZOOM_IN_ANALYTICS() {
        return ZOOM_IN_ANALYTICS;
    }

    @NotNull
    public final Pair<String, String> getZOOM_OUT_ANALYTICS() {
        return ZOOM_OUT_ANALYTICS;
    }
}
