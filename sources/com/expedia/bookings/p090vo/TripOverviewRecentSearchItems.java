package com.expedia.bookings.p090vo;

import com.expedia.bookings.p090vo.RecentSearchSection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripOverviewRecentSearchItems.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0001!B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0014\u001a\u00020\u0015J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003J9\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00152\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookings/vo/TripOverviewRecentSearchItems;", "", "propertySection", "Lcom/expedia/bookings/vo/RecentSearchSection$Property;", "lxSection", "Lcom/expedia/bookings/vo/RecentSearchSection$LX;", "carSection", "Lcom/expedia/bookings/vo/RecentSearchSection$Car;", "flightSection", "Lcom/expedia/bookings/vo/RecentSearchSection$Flight;", "<init>", "(Lcom/expedia/bookings/vo/RecentSearchSection$Property;Lcom/expedia/bookings/vo/RecentSearchSection$LX;Lcom/expedia/bookings/vo/RecentSearchSection$Car;Lcom/expedia/bookings/vo/RecentSearchSection$Flight;)V", "getPropertySection", "()Lcom/expedia/bookings/vo/RecentSearchSection$Property;", "getLxSection", "()Lcom/expedia/bookings/vo/RecentSearchSection$LX;", "getCarSection", "()Lcom/expedia/bookings/vo/RecentSearchSection$Car;", "getFlightSection", "()Lcom/expedia/bookings/vo/RecentSearchSection$Flight;", "hasItems", "", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class TripOverviewRecentSearchItems {
    private final RecentSearchSection.Car carSection;
    private final RecentSearchSection.Flight flightSection;
    private final RecentSearchSection.LX lxSection;
    private final RecentSearchSection.Property propertySection;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static final TripOverviewRecentSearchItems EMPTY = new TripOverviewRecentSearchItems(null, null, null, null);

    /* compiled from: TripOverviewRecentSearchItems.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/vo/TripOverviewRecentSearchItems$Companion;", "", "<init>", "()V", "EMPTY", "Lcom/expedia/bookings/vo/TripOverviewRecentSearchItems;", "getEMPTY", "()Lcom/expedia/bookings/vo/TripOverviewRecentSearchItems;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final TripOverviewRecentSearchItems getEMPTY() {
            return TripOverviewRecentSearchItems.EMPTY;
        }

        private Companion() {
        }
    }

    public TripOverviewRecentSearchItems(RecentSearchSection.Property property, RecentSearchSection.LX lx4, RecentSearchSection.Car car, RecentSearchSection.Flight flight) {
        this.propertySection = property;
        this.lxSection = lx4;
        this.carSection = car;
        this.flightSection = flight;
    }

    public static /* synthetic */ TripOverviewRecentSearchItems copy$default(TripOverviewRecentSearchItems tripOverviewRecentSearchItems, RecentSearchSection.Property property, RecentSearchSection.LX lx4, RecentSearchSection.Car car, RecentSearchSection.Flight flight, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            property = tripOverviewRecentSearchItems.propertySection;
        }
        if ((i14 & 2) != 0) {
            lx4 = tripOverviewRecentSearchItems.lxSection;
        }
        if ((i14 & 4) != 0) {
            car = tripOverviewRecentSearchItems.carSection;
        }
        if ((i14 & 8) != 0) {
            flight = tripOverviewRecentSearchItems.flightSection;
        }
        return tripOverviewRecentSearchItems.copy(property, lx4, car, flight);
    }

    /* renamed from: component1, reason: from getter */
    public final RecentSearchSection.Property getPropertySection() {
        return this.propertySection;
    }

    /* renamed from: component2, reason: from getter */
    public final RecentSearchSection.LX getLxSection() {
        return this.lxSection;
    }

    /* renamed from: component3, reason: from getter */
    public final RecentSearchSection.Car getCarSection() {
        return this.carSection;
    }

    /* renamed from: component4, reason: from getter */
    public final RecentSearchSection.Flight getFlightSection() {
        return this.flightSection;
    }

    @NotNull
    public final TripOverviewRecentSearchItems copy(RecentSearchSection.Property propertySection, RecentSearchSection.LX lxSection, RecentSearchSection.Car carSection, RecentSearchSection.Flight flightSection) {
        return new TripOverviewRecentSearchItems(propertySection, lxSection, carSection, flightSection);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripOverviewRecentSearchItems)) {
            return false;
        }
        TripOverviewRecentSearchItems tripOverviewRecentSearchItems = (TripOverviewRecentSearchItems) other;
        return Intrinsics.m123810e(this.propertySection, tripOverviewRecentSearchItems.propertySection) && Intrinsics.m123810e(this.lxSection, tripOverviewRecentSearchItems.lxSection) && Intrinsics.m123810e(this.carSection, tripOverviewRecentSearchItems.carSection) && Intrinsics.m123810e(this.flightSection, tripOverviewRecentSearchItems.flightSection);
    }

    public final RecentSearchSection.Car getCarSection() {
        return this.carSection;
    }

    public final RecentSearchSection.Flight getFlightSection() {
        return this.flightSection;
    }

    public final RecentSearchSection.LX getLxSection() {
        return this.lxSection;
    }

    public final RecentSearchSection.Property getPropertySection() {
        return this.propertySection;
    }

    public final boolean hasItems() {
        return (this.propertySection == null && this.lxSection == null && this.carSection == null && this.flightSection == null) ? false : true;
    }

    public int hashCode() {
        RecentSearchSection.Property property = this.propertySection;
        int iHashCode = (property == null ? 0 : property.hashCode()) * 31;
        RecentSearchSection.LX lx4 = this.lxSection;
        int iHashCode2 = (iHashCode + (lx4 == null ? 0 : lx4.hashCode())) * 31;
        RecentSearchSection.Car car = this.carSection;
        int iHashCode3 = (iHashCode2 + (car == null ? 0 : car.hashCode())) * 31;
        RecentSearchSection.Flight flight = this.flightSection;
        return iHashCode3 + (flight != null ? flight.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripOverviewRecentSearchItems(propertySection=" + this.propertySection + ", lxSection=" + this.lxSection + ", carSection=" + this.carSection + ", flightSection=" + this.flightSection + ")";
    }
}
