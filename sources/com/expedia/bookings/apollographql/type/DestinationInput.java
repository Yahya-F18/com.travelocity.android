package com.expedia.bookings.apollographql.type;

import com.expedia.packages.psr.sortAndFilter.p133vm.PSRSortAndFilterViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DestinationInput.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0002\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u001e\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00050\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0018\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u001e\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010J\u0018\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0010J\u0018\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0010J \u0001\u0010\u0017\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00022\u0016\b\u0002\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00050\u00022\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00022\u0016\b\u0002\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00022\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b#\u0010\u0010R%\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b$\u0010\u0010R%\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b%\u0010\u0010R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b&\u0010\u0010R%\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\b'\u0010\u0010R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\"\u001a\u0004\b(\u0010\u0010R\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\"\u001a\u0004\b)\u0010\u0010¨\u0006*"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/DestinationInput;", "", "Lma/w0;", "Lcom/expedia/bookings/apollographql/type/CoordinatesInput;", "coordinates", "", "", "excludedPropertyIds", "mapBounds", PSRSortAndFilterViewModel.PSRFilterConstants.HOTEL_ID_FILTER, "propertyIds", "regionId", "regionName", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "component1", "()Lma/w0;", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)Lcom/expedia/bookings/apollographql/type/DestinationInput;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lma/w0;", "getCoordinates", "getExcludedPropertyIds", "getMapBounds", "getPinnedPropertyId", "getPropertyIds", "getRegionId", "getRegionName", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class DestinationInput {

    @NotNull
    private final AbstractC46506w0<CoordinatesInput> coordinates;

    @NotNull
    private final AbstractC46506w0<List<String>> excludedPropertyIds;

    @NotNull
    private final AbstractC46506w0<List<CoordinatesInput>> mapBounds;

    @NotNull
    private final AbstractC46506w0<String> pinnedPropertyId;

    @NotNull
    private final AbstractC46506w0<List<String>> propertyIds;

    @NotNull
    private final AbstractC46506w0<String> regionId;

    @NotNull
    private final AbstractC46506w0<String> regionName;

    public DestinationInput() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ DestinationInput copy$default(DestinationInput destinationInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC46506w0 = destinationInput.coordinates;
        }
        if ((i14 & 2) != 0) {
            abstractC46506w02 = destinationInput.excludedPropertyIds;
        }
        if ((i14 & 4) != 0) {
            abstractC46506w03 = destinationInput.mapBounds;
        }
        if ((i14 & 8) != 0) {
            abstractC46506w04 = destinationInput.pinnedPropertyId;
        }
        if ((i14 & 16) != 0) {
            abstractC46506w05 = destinationInput.propertyIds;
        }
        if ((i14 & 32) != 0) {
            abstractC46506w06 = destinationInput.regionId;
        }
        if ((i14 & 64) != 0) {
            abstractC46506w07 = destinationInput.regionName;
        }
        AbstractC46506w0 abstractC46506w08 = abstractC46506w06;
        AbstractC46506w0 abstractC46506w09 = abstractC46506w07;
        AbstractC46506w0 abstractC46506w010 = abstractC46506w05;
        AbstractC46506w0 abstractC46506w011 = abstractC46506w03;
        return destinationInput.copy(abstractC46506w0, abstractC46506w02, abstractC46506w011, abstractC46506w04, abstractC46506w010, abstractC46506w08, abstractC46506w09);
    }

    @NotNull
    public final AbstractC46506w0<CoordinatesInput> component1() {
        return this.coordinates;
    }

    @NotNull
    public final AbstractC46506w0<List<String>> component2() {
        return this.excludedPropertyIds;
    }

    @NotNull
    public final AbstractC46506w0<List<CoordinatesInput>> component3() {
        return this.mapBounds;
    }

    @NotNull
    public final AbstractC46506w0<String> component4() {
        return this.pinnedPropertyId;
    }

    @NotNull
    public final AbstractC46506w0<List<String>> component5() {
        return this.propertyIds;
    }

    @NotNull
    public final AbstractC46506w0<String> component6() {
        return this.regionId;
    }

    @NotNull
    public final AbstractC46506w0<String> component7() {
        return this.regionName;
    }

    @NotNull
    public final DestinationInput copy(@NotNull AbstractC46506w0<CoordinatesInput> coordinates, @NotNull AbstractC46506w0<? extends List<String>> excludedPropertyIds, @NotNull AbstractC46506w0<? extends List<CoordinatesInput>> mapBounds, @NotNull AbstractC46506w0<String> pinnedPropertyId, @NotNull AbstractC46506w0<? extends List<String>> propertyIds, @NotNull AbstractC46506w0<String> regionId, @NotNull AbstractC46506w0<String> regionName) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        Intrinsics.checkNotNullParameter(excludedPropertyIds, "excludedPropertyIds");
        Intrinsics.checkNotNullParameter(mapBounds, "mapBounds");
        Intrinsics.checkNotNullParameter(pinnedPropertyId, "pinnedPropertyId");
        Intrinsics.checkNotNullParameter(propertyIds, "propertyIds");
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(regionName, "regionName");
        return new DestinationInput(coordinates, excludedPropertyIds, mapBounds, pinnedPropertyId, propertyIds, regionId, regionName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DestinationInput)) {
            return false;
        }
        DestinationInput destinationInput = (DestinationInput) other;
        return Intrinsics.m123810e(this.coordinates, destinationInput.coordinates) && Intrinsics.m123810e(this.excludedPropertyIds, destinationInput.excludedPropertyIds) && Intrinsics.m123810e(this.mapBounds, destinationInput.mapBounds) && Intrinsics.m123810e(this.pinnedPropertyId, destinationInput.pinnedPropertyId) && Intrinsics.m123810e(this.propertyIds, destinationInput.propertyIds) && Intrinsics.m123810e(this.regionId, destinationInput.regionId) && Intrinsics.m123810e(this.regionName, destinationInput.regionName);
    }

    @NotNull
    public final AbstractC46506w0<CoordinatesInput> getCoordinates() {
        return this.coordinates;
    }

    @NotNull
    public final AbstractC46506w0<List<String>> getExcludedPropertyIds() {
        return this.excludedPropertyIds;
    }

    @NotNull
    public final AbstractC46506w0<List<CoordinatesInput>> getMapBounds() {
        return this.mapBounds;
    }

    @NotNull
    public final AbstractC46506w0<String> getPinnedPropertyId() {
        return this.pinnedPropertyId;
    }

    @NotNull
    public final AbstractC46506w0<List<String>> getPropertyIds() {
        return this.propertyIds;
    }

    @NotNull
    public final AbstractC46506w0<String> getRegionId() {
        return this.regionId;
    }

    @NotNull
    public final AbstractC46506w0<String> getRegionName() {
        return this.regionName;
    }

    public int hashCode() {
        return (((((((((((this.coordinates.hashCode() * 31) + this.excludedPropertyIds.hashCode()) * 31) + this.mapBounds.hashCode()) * 31) + this.pinnedPropertyId.hashCode()) * 31) + this.propertyIds.hashCode()) * 31) + this.regionId.hashCode()) * 31) + this.regionName.hashCode();
    }

    @NotNull
    public String toString() {
        return "DestinationInput(coordinates=" + this.coordinates + ", excludedPropertyIds=" + this.excludedPropertyIds + ", mapBounds=" + this.mapBounds + ", pinnedPropertyId=" + this.pinnedPropertyId + ", propertyIds=" + this.propertyIds + ", regionId=" + this.regionId + ", regionName=" + this.regionName + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DestinationInput(@NotNull AbstractC46506w0<CoordinatesInput> coordinates, @NotNull AbstractC46506w0<? extends List<String>> excludedPropertyIds, @NotNull AbstractC46506w0<? extends List<CoordinatesInput>> mapBounds, @NotNull AbstractC46506w0<String> pinnedPropertyId, @NotNull AbstractC46506w0<? extends List<String>> propertyIds, @NotNull AbstractC46506w0<String> regionId, @NotNull AbstractC46506w0<String> regionName) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        Intrinsics.checkNotNullParameter(excludedPropertyIds, "excludedPropertyIds");
        Intrinsics.checkNotNullParameter(mapBounds, "mapBounds");
        Intrinsics.checkNotNullParameter(pinnedPropertyId, "pinnedPropertyId");
        Intrinsics.checkNotNullParameter(propertyIds, "propertyIds");
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(regionName, "regionName");
        this.coordinates = coordinates;
        this.excludedPropertyIds = excludedPropertyIds;
        this.mapBounds = mapBounds;
        this.pinnedPropertyId = pinnedPropertyId;
        this.propertyIds = propertyIds;
        this.regionId = regionId;
        this.regionName = regionName;
    }

    public /* synthetic */ DestinationInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w07);
    }
}
