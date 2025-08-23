package k31;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: Destination.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0001\u0014BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0015\u001a\u0004\b\u001e\u0010\u0017\"\u0004\b\u001f\u0010\u0019R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u0015\u001a\u0004\b!\u0010\u0017\"\u0004\b\"\u0010\u0019R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\r\"\u0004\b&\u0010'R$\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010$\u001a\u0004\b)\u0010\r\"\u0004\b*\u0010'¨\u0006,"}, m122960d2 = {"Lk31/b;", "", "", "placesOfInterestCount", "restaurantCount", "groceryCount", "transportationCount", "", "destinationGeoId", "destinationType", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Integer;", "getPlacesOfInterestCount", "()Ljava/lang/Integer;", "setPlacesOfInterestCount", "(Ljava/lang/Integer;)V", "b", "getRestaurantCount", "setRestaurantCount", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getGroceryCount", "setGroceryCount", "d", "getTransportationCount", "setTransportationCount", "e", "Ljava/lang/String;", "getDestinationGeoId", "setDestinationGeoId", "(Ljava/lang/String;)V", PhoneLaunchActivity.TAG, "getDestinationType", "setDestinationType", "g", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k31.b, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class Destination {

    /* renamed from: h */
    public static final int f149479h = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("places_of_interest_count")
    public Integer placesOfInterestCount;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("restaurant_count")
    public Integer restaurantCount;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("grocery_count")
    public Integer groceryCount;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("transportation_count")
    public Integer transportationCount;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("destination_geo_id")
    public String destinationGeoId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("destination_type")
    public String destinationType;

    public Destination() {
        this(null, null, null, null, null, null, 63, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Destination)) {
            return false;
        }
        Destination destination = (Destination) other;
        return Intrinsics.m123810e(this.placesOfInterestCount, destination.placesOfInterestCount) && Intrinsics.m123810e(this.restaurantCount, destination.restaurantCount) && Intrinsics.m123810e(this.groceryCount, destination.groceryCount) && Intrinsics.m123810e(this.transportationCount, destination.transportationCount) && Intrinsics.m123810e(this.destinationGeoId, destination.destinationGeoId) && Intrinsics.m123810e(this.destinationType, destination.destinationType);
    }

    public int hashCode() {
        Integer num = this.placesOfInterestCount;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.restaurantCount;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.groceryCount;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.transportationCount;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str = this.destinationGeoId;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.destinationType;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Destination(placesOfInterestCount=" + this.placesOfInterestCount + ", restaurantCount=" + this.restaurantCount + ", groceryCount=" + this.groceryCount + ", transportationCount=" + this.transportationCount + ", destinationGeoId=" + this.destinationGeoId + ", destinationType=" + this.destinationType + ")";
    }

    public Destination(Integer num, Integer num2, Integer num3, Integer num4, String str, String str2) {
        this.placesOfInterestCount = num;
        this.restaurantCount = num2;
        this.groceryCount = num3;
        this.transportationCount = num4;
        this.destinationGeoId = str;
        this.destinationType = str2;
    }

    public /* synthetic */ Destination(Integer num, Integer num2, Integer num3, Integer num4, String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : num, (i14 & 2) != 0 ? null : num2, (i14 & 4) != 0 ? null : num3, (i14 & 8) != 0 ? null : num4, (i14 & 16) != 0 ? null : str, (i14 & 32) != 0 ? null : str2);
    }
}
