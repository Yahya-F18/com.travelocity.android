package com.expedia.bookings.data.packages;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66228i;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: MultiItemSearchContext.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0019\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002,+B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tBC\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0019J@\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0019J\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010$\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010(\u001a\u0004\b\u0005\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b)\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b*\u0010\u0019¨\u0006-"}, m122960d2 = {"Lcom/expedia/bookings/data/packages/CarRentalLocation;", "", "", "airportCode", "", "isExactLocationSearch", "regionId", "searchTerm", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/packages/CarRentalLocation;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Boolean;", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/data/packages/CarRentalLocation;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAirportCode", "Ljava/lang/Boolean;", "getRegionId", "getSearchTerm", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class CarRentalLocation {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final String airportCode;
    private final Boolean isExactLocationSearch;
    private final String regionId;
    private final String searchTerm;

    /* compiled from: MultiItemSearchContext.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/packages/CarRentalLocation$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/packages/CarRentalLocation;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<CarRentalLocation> serializer() {
            return CarRentalLocation$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ CarRentalLocation(int i14, String str, Boolean bool, String str2, String str3, C66281s2 c66281s2) {
        if (15 != (i14 & 15)) {
            C66206d2.m207664a(i14, 15, CarRentalLocation$$serializer.INSTANCE.getDescriptor());
        }
        this.airportCode = str;
        this.isExactLocationSearch = bool;
        this.regionId = str2;
        this.searchTerm = str3;
    }

    public static /* synthetic */ CarRentalLocation copy$default(CarRentalLocation carRentalLocation, String str, Boolean bool, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = carRentalLocation.airportCode;
        }
        if ((i14 & 2) != 0) {
            bool = carRentalLocation.isExactLocationSearch;
        }
        if ((i14 & 4) != 0) {
            str2 = carRentalLocation.regionId;
        }
        if ((i14 & 8) != 0) {
            str3 = carRentalLocation.searchTerm;
        }
        return carRentalLocation.copy(str, bool, str2, str3);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(CarRentalLocation self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        C66302x2 c66302x2 = C66302x2.f265857a;
        output.mo196987z(serialDesc, 0, c66302x2, self.airportCode);
        output.mo196987z(serialDesc, 1, C66228i.f265743a, self.isExactLocationSearch);
        output.mo196987z(serialDesc, 2, c66302x2, self.regionId);
        output.mo196987z(serialDesc, 3, c66302x2, self.searchTerm);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAirportCode() {
        return this.airportCode;
    }

    /* renamed from: component2, reason: from getter */
    public final Boolean getIsExactLocationSearch() {
        return this.isExactLocationSearch;
    }

    /* renamed from: component3, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    /* renamed from: component4, reason: from getter */
    public final String getSearchTerm() {
        return this.searchTerm;
    }

    @NotNull
    public final CarRentalLocation copy(String airportCode, Boolean isExactLocationSearch, String regionId, String searchTerm) {
        return new CarRentalLocation(airportCode, isExactLocationSearch, regionId, searchTerm);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarRentalLocation)) {
            return false;
        }
        CarRentalLocation carRentalLocation = (CarRentalLocation) other;
        return Intrinsics.m123810e(this.airportCode, carRentalLocation.airportCode) && Intrinsics.m123810e(this.isExactLocationSearch, carRentalLocation.isExactLocationSearch) && Intrinsics.m123810e(this.regionId, carRentalLocation.regionId) && Intrinsics.m123810e(this.searchTerm, carRentalLocation.searchTerm);
    }

    public final String getAirportCode() {
        return this.airportCode;
    }

    public final String getRegionId() {
        return this.regionId;
    }

    public final String getSearchTerm() {
        return this.searchTerm;
    }

    public int hashCode() {
        String str = this.airportCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.isExactLocationSearch;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.regionId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.searchTerm;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final Boolean isExactLocationSearch() {
        return this.isExactLocationSearch;
    }

    @NotNull
    public String toString() {
        return "CarRentalLocation(airportCode=" + this.airportCode + ", isExactLocationSearch=" + this.isExactLocationSearch + ", regionId=" + this.regionId + ", searchTerm=" + this.searchTerm + ")";
    }

    public CarRentalLocation(String str, Boolean bool, String str2, String str3) {
        this.airportCode = str;
        this.isExactLocationSearch = bool;
        this.regionId = str2;
        this.searchTerm = str3;
    }
}
