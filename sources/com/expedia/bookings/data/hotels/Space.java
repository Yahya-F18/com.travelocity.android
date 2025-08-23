package com.expedia.bookings.data.hotels;

import com.expedia.bookings.data.hotels.HotelOffersResponse;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SpaceDetails.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/Space;", "", "name", "", "description", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/bookings/data/hotels/HotelOffersResponse$Icon;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/hotels/HotelOffersResponse$Icon;)V", "getName", "()Ljava/lang/String;", "getDescription", "getIcon", "()Lcom/expedia/bookings/data/hotels/HotelOffersResponse$Icon;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Space {
    private final String description;
    private final HotelOffersResponse.Icon icon;

    @NotNull
    private final String name;

    public Space(@NotNull String name, String str, HotelOffersResponse.Icon icon) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.description = str;
        this.icon = icon;
    }

    public static /* synthetic */ Space copy$default(Space space, String str, String str2, HotelOffersResponse.Icon icon, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = space.name;
        }
        if ((i14 & 2) != 0) {
            str2 = space.description;
        }
        if ((i14 & 4) != 0) {
            icon = space.icon;
        }
        return space.copy(str, str2, icon);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component3, reason: from getter */
    public final HotelOffersResponse.Icon getIcon() {
        return this.icon;
    }

    @NotNull
    public final Space copy(@NotNull String name, String description, HotelOffersResponse.Icon icon) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new Space(name, description, icon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Space)) {
            return false;
        }
        Space space = (Space) other;
        return Intrinsics.m123810e(this.name, space.name) && Intrinsics.m123810e(this.description, space.description) && Intrinsics.m123810e(this.icon, space.icon);
    }

    public final String getDescription() {
        return this.description;
    }

    public final HotelOffersResponse.Icon getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        String str = this.description;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        HotelOffersResponse.Icon icon = this.icon;
        return iHashCode2 + (icon != null ? icon.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Space(name=" + this.name + ", description=" + this.description + ", icon=" + this.icon + ")";
    }
}
