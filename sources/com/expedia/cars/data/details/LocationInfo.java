package com.expedia.cars.data.details;

import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J/\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/cars/data/details/LocationInfo;", "", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/cars/data/details/Icon;", "locationSubInfo", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Lcom/expedia/cars/data/details/Icon;Ljava/util/List;Ljava/lang/String;)V", "getIcon", "()Lcom/expedia/cars/data/details/Icon;", "getLocationSubInfo", "()Ljava/util/List;", "getText", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class LocationInfo {
    public static final int $stable = 8;

    @NotNull
    private final Icon icon;
    private final List<String> locationSubInfo;

    @NotNull
    private final String text;

    public LocationInfo(@NotNull Icon icon, List<String> list, @NotNull String text) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(text, "text");
        this.icon = icon;
        this.locationSubInfo = list;
        this.text = text;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LocationInfo copy$default(LocationInfo locationInfo, Icon icon, List list, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            icon = locationInfo.icon;
        }
        if ((i14 & 2) != 0) {
            list = locationInfo.locationSubInfo;
        }
        if ((i14 & 4) != 0) {
            str = locationInfo.text;
        }
        return locationInfo.copy(icon, list, str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    public final List<String> component2() {
        return this.locationSubInfo;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final LocationInfo copy(@NotNull Icon icon, List<String> locationSubInfo, @NotNull String text) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(text, "text");
        return new LocationInfo(icon, locationSubInfo, text);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationInfo)) {
            return false;
        }
        LocationInfo locationInfo = (LocationInfo) other;
        return Intrinsics.m123810e(this.icon, locationInfo.icon) && Intrinsics.m123810e(this.locationSubInfo, locationInfo.locationSubInfo) && Intrinsics.m123810e(this.text, locationInfo.text);
    }

    @NotNull
    public final Icon getIcon() {
        return this.icon;
    }

    public final List<String> getLocationSubInfo() {
        return this.locationSubInfo;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = this.icon.hashCode() * 31;
        List<String> list = this.locationSubInfo;
        return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.text.hashCode();
    }

    @NotNull
    public String toString() {
        return "LocationInfo(icon=" + this.icon + ", locationSubInfo=" + this.locationSubInfo + ", text=" + this.text + ")";
    }
}
