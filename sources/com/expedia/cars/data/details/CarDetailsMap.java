package com.expedia.cars.data.details;

import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tl.CarAnalytics;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B{\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b#\u0010 J\u0012\u0010$\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b&\u0010%J\u0012\u0010'\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b'\u0010%J\u0094\u0001\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b*\u0010\u0017J\u0010\u0010+\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b+\u0010,J\u001a\u0010/\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b/\u00100R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00101\u001a\u0004\b2\u0010\u0017R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00101\u001a\u0004\b3\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00104\u001a\u0004\b5\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u00106\u001a\u0004\b7\u0010\u001cR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u00108\u001a\u0004\b9\u0010\u001eR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010:\u001a\u0004\b;\u0010 R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010<\u001a\u0004\b=\u0010\"R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u000f\u0010:\u001a\u0004\b>\u0010 R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010?\u001a\u0004\b@\u0010%R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u0010?\u001a\u0004\bA\u0010%R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0013\u0010?\u001a\u0004\bB\u0010%¨\u0006C"}, m122960d2 = {"Lcom/expedia/cars/data/details/CarDetailsMap;", "", "", "title", "dialogAccessibility", "", "zoomLevel", "Lcom/expedia/cars/data/details/CarDetailsMapBounds;", "bounds", "Lcom/expedia/cars/data/details/Coordinates;", "center", "Lcom/expedia/cars/data/details/CarActionableItem;", OTUXParamsKeys.OT_UX_CLOSE_BUTTON, "Lcom/expedia/cars/data/details/CarDetailsCardMapMarker;", "marker", "viewInMapButton", "Ltl/j;", "zoomInAnalytics", "zoomOutAnalytics", "mapDragAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/expedia/cars/data/details/CarDetailsMapBounds;Lcom/expedia/cars/data/details/Coordinates;Lcom/expedia/cars/data/details/CarActionableItem;Lcom/expedia/cars/data/details/CarDetailsCardMapMarker;Lcom/expedia/cars/data/details/CarActionableItem;Ltl/j;Ltl/j;Ltl/j;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Integer;", "component4", "()Lcom/expedia/cars/data/details/CarDetailsMapBounds;", "component5", "()Lcom/expedia/cars/data/details/Coordinates;", "component6", "()Lcom/expedia/cars/data/details/CarActionableItem;", "component7", "()Lcom/expedia/cars/data/details/CarDetailsCardMapMarker;", "component8", "component9", "()Ltl/j;", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/expedia/cars/data/details/CarDetailsMapBounds;Lcom/expedia/cars/data/details/Coordinates;Lcom/expedia/cars/data/details/CarActionableItem;Lcom/expedia/cars/data/details/CarDetailsCardMapMarker;Lcom/expedia/cars/data/details/CarActionableItem;Ltl/j;Ltl/j;Ltl/j;)Lcom/expedia/cars/data/details/CarDetailsMap;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getDialogAccessibility", "Ljava/lang/Integer;", "getZoomLevel", "Lcom/expedia/cars/data/details/CarDetailsMapBounds;", "getBounds", "Lcom/expedia/cars/data/details/Coordinates;", "getCenter", "Lcom/expedia/cars/data/details/CarActionableItem;", "getCloseButton", "Lcom/expedia/cars/data/details/CarDetailsCardMapMarker;", "getMarker", "getViewInMapButton", "Ltl/j;", "getZoomInAnalytics", "getZoomOutAnalytics", "getMapDragAnalytics", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class CarDetailsMap {
    public static final int $stable = 8;
    private final CarDetailsMapBounds bounds;
    private final Coordinates center;
    private final CarActionableItem closeButton;
    private final String dialogAccessibility;
    private final CarAnalytics mapDragAnalytics;
    private final CarDetailsCardMapMarker marker;
    private final String title;
    private final CarActionableItem viewInMapButton;
    private final CarAnalytics zoomInAnalytics;
    private final Integer zoomLevel;
    private final CarAnalytics zoomOutAnalytics;

    public CarDetailsMap(String str, String str2, Integer num, CarDetailsMapBounds carDetailsMapBounds, Coordinates coordinates, CarActionableItem carActionableItem, CarDetailsCardMapMarker carDetailsCardMapMarker, CarActionableItem carActionableItem2, CarAnalytics carAnalytics, CarAnalytics carAnalytics2, CarAnalytics carAnalytics3) {
        this.title = str;
        this.dialogAccessibility = str2;
        this.zoomLevel = num;
        this.bounds = carDetailsMapBounds;
        this.center = coordinates;
        this.closeButton = carActionableItem;
        this.marker = carDetailsCardMapMarker;
        this.viewInMapButton = carActionableItem2;
        this.zoomInAnalytics = carAnalytics;
        this.zoomOutAnalytics = carAnalytics2;
        this.mapDragAnalytics = carAnalytics3;
    }

    public static /* synthetic */ CarDetailsMap copy$default(CarDetailsMap carDetailsMap, String str, String str2, Integer num, CarDetailsMapBounds carDetailsMapBounds, Coordinates coordinates, CarActionableItem carActionableItem, CarDetailsCardMapMarker carDetailsCardMapMarker, CarActionableItem carActionableItem2, CarAnalytics carAnalytics, CarAnalytics carAnalytics2, CarAnalytics carAnalytics3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = carDetailsMap.title;
        }
        if ((i14 & 2) != 0) {
            str2 = carDetailsMap.dialogAccessibility;
        }
        if ((i14 & 4) != 0) {
            num = carDetailsMap.zoomLevel;
        }
        if ((i14 & 8) != 0) {
            carDetailsMapBounds = carDetailsMap.bounds;
        }
        if ((i14 & 16) != 0) {
            coordinates = carDetailsMap.center;
        }
        if ((i14 & 32) != 0) {
            carActionableItem = carDetailsMap.closeButton;
        }
        if ((i14 & 64) != 0) {
            carDetailsCardMapMarker = carDetailsMap.marker;
        }
        if ((i14 & 128) != 0) {
            carActionableItem2 = carDetailsMap.viewInMapButton;
        }
        if ((i14 & 256) != 0) {
            carAnalytics = carDetailsMap.zoomInAnalytics;
        }
        if ((i14 & 512) != 0) {
            carAnalytics2 = carDetailsMap.zoomOutAnalytics;
        }
        if ((i14 & 1024) != 0) {
            carAnalytics3 = carDetailsMap.mapDragAnalytics;
        }
        CarAnalytics carAnalytics4 = carAnalytics2;
        CarAnalytics carAnalytics5 = carAnalytics3;
        CarActionableItem carActionableItem3 = carActionableItem2;
        CarAnalytics carAnalytics6 = carAnalytics;
        CarActionableItem carActionableItem4 = carActionableItem;
        CarDetailsCardMapMarker carDetailsCardMapMarker2 = carDetailsCardMapMarker;
        Coordinates coordinates2 = coordinates;
        Integer num2 = num;
        return carDetailsMap.copy(str, str2, num2, carDetailsMapBounds, coordinates2, carActionableItem4, carDetailsCardMapMarker2, carActionableItem3, carAnalytics6, carAnalytics4, carAnalytics5);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component10, reason: from getter */
    public final CarAnalytics getZoomOutAnalytics() {
        return this.zoomOutAnalytics;
    }

    /* renamed from: component11, reason: from getter */
    public final CarAnalytics getMapDragAnalytics() {
        return this.mapDragAnalytics;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDialogAccessibility() {
        return this.dialogAccessibility;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getZoomLevel() {
        return this.zoomLevel;
    }

    /* renamed from: component4, reason: from getter */
    public final CarDetailsMapBounds getBounds() {
        return this.bounds;
    }

    /* renamed from: component5, reason: from getter */
    public final Coordinates getCenter() {
        return this.center;
    }

    /* renamed from: component6, reason: from getter */
    public final CarActionableItem getCloseButton() {
        return this.closeButton;
    }

    /* renamed from: component7, reason: from getter */
    public final CarDetailsCardMapMarker getMarker() {
        return this.marker;
    }

    /* renamed from: component8, reason: from getter */
    public final CarActionableItem getViewInMapButton() {
        return this.viewInMapButton;
    }

    /* renamed from: component9, reason: from getter */
    public final CarAnalytics getZoomInAnalytics() {
        return this.zoomInAnalytics;
    }

    @NotNull
    public final CarDetailsMap copy(String title, String dialogAccessibility, Integer zoomLevel, CarDetailsMapBounds bounds, Coordinates center, CarActionableItem closeButton, CarDetailsCardMapMarker marker, CarActionableItem viewInMapButton, CarAnalytics zoomInAnalytics, CarAnalytics zoomOutAnalytics, CarAnalytics mapDragAnalytics) {
        return new CarDetailsMap(title, dialogAccessibility, zoomLevel, bounds, center, closeButton, marker, viewInMapButton, zoomInAnalytics, zoomOutAnalytics, mapDragAnalytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarDetailsMap)) {
            return false;
        }
        CarDetailsMap carDetailsMap = (CarDetailsMap) other;
        return Intrinsics.m123810e(this.title, carDetailsMap.title) && Intrinsics.m123810e(this.dialogAccessibility, carDetailsMap.dialogAccessibility) && Intrinsics.m123810e(this.zoomLevel, carDetailsMap.zoomLevel) && Intrinsics.m123810e(this.bounds, carDetailsMap.bounds) && Intrinsics.m123810e(this.center, carDetailsMap.center) && Intrinsics.m123810e(this.closeButton, carDetailsMap.closeButton) && Intrinsics.m123810e(this.marker, carDetailsMap.marker) && Intrinsics.m123810e(this.viewInMapButton, carDetailsMap.viewInMapButton) && Intrinsics.m123810e(this.zoomInAnalytics, carDetailsMap.zoomInAnalytics) && Intrinsics.m123810e(this.zoomOutAnalytics, carDetailsMap.zoomOutAnalytics) && Intrinsics.m123810e(this.mapDragAnalytics, carDetailsMap.mapDragAnalytics);
    }

    public final CarDetailsMapBounds getBounds() {
        return this.bounds;
    }

    public final Coordinates getCenter() {
        return this.center;
    }

    public final CarActionableItem getCloseButton() {
        return this.closeButton;
    }

    public final String getDialogAccessibility() {
        return this.dialogAccessibility;
    }

    public final CarAnalytics getMapDragAnalytics() {
        return this.mapDragAnalytics;
    }

    public final CarDetailsCardMapMarker getMarker() {
        return this.marker;
    }

    public final String getTitle() {
        return this.title;
    }

    public final CarActionableItem getViewInMapButton() {
        return this.viewInMapButton;
    }

    public final CarAnalytics getZoomInAnalytics() {
        return this.zoomInAnalytics;
    }

    public final Integer getZoomLevel() {
        return this.zoomLevel;
    }

    public final CarAnalytics getZoomOutAnalytics() {
        return this.zoomOutAnalytics;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.dialogAccessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.zoomLevel;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        CarDetailsMapBounds carDetailsMapBounds = this.bounds;
        int iHashCode4 = (iHashCode3 + (carDetailsMapBounds == null ? 0 : carDetailsMapBounds.hashCode())) * 31;
        Coordinates coordinates = this.center;
        int iHashCode5 = (iHashCode4 + (coordinates == null ? 0 : coordinates.hashCode())) * 31;
        CarActionableItem carActionableItem = this.closeButton;
        int iHashCode6 = (iHashCode5 + (carActionableItem == null ? 0 : carActionableItem.hashCode())) * 31;
        CarDetailsCardMapMarker carDetailsCardMapMarker = this.marker;
        int iHashCode7 = (iHashCode6 + (carDetailsCardMapMarker == null ? 0 : carDetailsCardMapMarker.hashCode())) * 31;
        CarActionableItem carActionableItem2 = this.viewInMapButton;
        int iHashCode8 = (iHashCode7 + (carActionableItem2 == null ? 0 : carActionableItem2.hashCode())) * 31;
        CarAnalytics carAnalytics = this.zoomInAnalytics;
        int iHashCode9 = (iHashCode8 + (carAnalytics == null ? 0 : carAnalytics.hashCode())) * 31;
        CarAnalytics carAnalytics2 = this.zoomOutAnalytics;
        int iHashCode10 = (iHashCode9 + (carAnalytics2 == null ? 0 : carAnalytics2.hashCode())) * 31;
        CarAnalytics carAnalytics3 = this.mapDragAnalytics;
        return iHashCode10 + (carAnalytics3 != null ? carAnalytics3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CarDetailsMap(title=" + this.title + ", dialogAccessibility=" + this.dialogAccessibility + ", zoomLevel=" + this.zoomLevel + ", bounds=" + this.bounds + ", center=" + this.center + ", closeButton=" + this.closeButton + ", marker=" + this.marker + ", viewInMapButton=" + this.viewInMapButton + ", zoomInAnalytics=" + this.zoomInAnalytics + ", zoomOutAnalytics=" + this.zoomOutAnalytics + ", mapDragAnalytics=" + this.mapDragAnalytics + ")";
    }

    public /* synthetic */ CarDetailsMap(String str, String str2, Integer num, CarDetailsMapBounds carDetailsMapBounds, Coordinates coordinates, CarActionableItem carActionableItem, CarDetailsCardMapMarker carDetailsCardMapMarker, CarActionableItem carActionableItem2, CarAnalytics carAnalytics, CarAnalytics carAnalytics2, CarAnalytics carAnalytics3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, num, carDetailsMapBounds, coordinates, carActionableItem, carDetailsCardMapMarker, carActionableItem2, (i14 & 256) != 0 ? null : carAnalytics, (i14 & 512) != 0 ? null : carAnalytics2, (i14 & 1024) != 0 ? null : carAnalytics3);
    }
}
