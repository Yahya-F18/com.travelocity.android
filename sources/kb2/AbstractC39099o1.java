package kb2;

import cb2.TripsRoomData;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import za2.DateData;
import za2.DateRangeData;

/* compiled from: TripsSaveItemAttributesData.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, m122960d2 = {"Lkb2/o1;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lkb2/o1$a;", "Lkb2/o1$b;", "Lkb2/o1$c;", "Lkb2/o1$d;", "Lkb2/o1$e;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.o1 */
/* loaded from: classes19.dex */
public abstract class AbstractC39099o1 {

    /* compiled from: TripsSaveItemAttributesData.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\t¨\u0006\u0017"}, m122960d2 = {"Lkb2/o1$a;", "Lkb2/o1;", "Lza2/h;", "dateRange", "", "regionId", "<init>", "(Lza2/h;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lza2/h;", "()Lza2/h;", "b", "Ljava/lang/String;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kb2.o1$a, reason: from toString */
    public static final /* data */ class ActivityAttributes extends AbstractC39099o1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final DateRangeData dateRange;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String regionId;

        public ActivityAttributes(DateRangeData dateRangeData, String str) {
            super(null);
            this.dateRange = dateRangeData;
            this.regionId = str;
        }

        /* renamed from: a, reason: from getter */
        public final DateRangeData getDateRange() {
            return this.dateRange;
        }

        /* renamed from: b, reason: from getter */
        public final String getRegionId() {
            return this.regionId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActivityAttributes)) {
                return false;
            }
            ActivityAttributes activityAttributes = (ActivityAttributes) other;
            return Intrinsics.m123810e(this.dateRange, activityAttributes.dateRange) && Intrinsics.m123810e(this.regionId, activityAttributes.regionId);
        }

        public int hashCode() {
            DateRangeData dateRangeData = this.dateRange;
            int iHashCode = (dateRangeData == null ? 0 : dateRangeData.hashCode()) * 31;
            String str = this.regionId;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ActivityAttributes(dateRange=" + this.dateRange + ", regionId=" + this.regionId + ")";
        }
    }

    /* compiled from: TripsSaveItemAttributesData.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lkb2/o1$b;", "Lkb2/o1;", "Lkb2/n;", "searchCriteria", "<init>", "(Lkb2/n;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkb2/n;", "()Lkb2/n;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kb2.o1$b, reason: from toString */
    public static final /* data */ class FlightSearchAttributes extends AbstractC39099o1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightSearchCriteriaData searchCriteria;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FlightSearchAttributes(@NotNull FlightSearchCriteriaData searchCriteria) {
            super(null);
            Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
            this.searchCriteria = searchCriteria;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightSearchCriteriaData getSearchCriteria() {
            return this.searchCriteria;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FlightSearchAttributes) && Intrinsics.m123810e(this.searchCriteria, ((FlightSearchAttributes) other).searchCriteria);
        }

        public int hashCode() {
            return this.searchCriteria.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightSearchAttributes(searchCriteria=" + this.searchCriteria + ")";
        }
    }

    /* compiled from: TripsSaveItemAttributesData.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001a\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001e\u0010\u000eR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b\u001f\u0010\u000eR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0018\u001a\u0004\b \u0010\u000e¨\u0006!"}, m122960d2 = {"Lkb2/o1$c;", "Lkb2/o1;", "", "categoryCode", "fuelAcCode", "offerToken", "Lkb2/d;", "searchCriteria", "transmissionDriveCode", "typeCode", "vendorCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkb2/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lkb2/d;", "()Lkb2/d;", "e", PhoneLaunchActivity.TAG, "g", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kb2.o1$c, reason: from toString */
    public static final /* data */ class SaveCarOfferAttributes extends AbstractC39099o1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String categoryCode;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String fuelAcCode;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String offerToken;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarsSearchCriteria searchCriteria;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String transmissionDriveCode;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final String typeCode;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final String vendorCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SaveCarOfferAttributes(@NotNull String categoryCode, @NotNull String fuelAcCode, @NotNull String offerToken, @NotNull CarsSearchCriteria searchCriteria, @NotNull String transmissionDriveCode, @NotNull String typeCode, @NotNull String vendorCode) {
            super(null);
            Intrinsics.checkNotNullParameter(categoryCode, "categoryCode");
            Intrinsics.checkNotNullParameter(fuelAcCode, "fuelAcCode");
            Intrinsics.checkNotNullParameter(offerToken, "offerToken");
            Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
            Intrinsics.checkNotNullParameter(transmissionDriveCode, "transmissionDriveCode");
            Intrinsics.checkNotNullParameter(typeCode, "typeCode");
            Intrinsics.checkNotNullParameter(vendorCode, "vendorCode");
            this.categoryCode = categoryCode;
            this.fuelAcCode = fuelAcCode;
            this.offerToken = offerToken;
            this.searchCriteria = searchCriteria;
            this.transmissionDriveCode = transmissionDriveCode;
            this.typeCode = typeCode;
            this.vendorCode = vendorCode;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getCategoryCode() {
            return this.categoryCode;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getFuelAcCode() {
            return this.fuelAcCode;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getOfferToken() {
            return this.offerToken;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final CarsSearchCriteria getSearchCriteria() {
            return this.searchCriteria;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getTransmissionDriveCode() {
            return this.transmissionDriveCode;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SaveCarOfferAttributes)) {
                return false;
            }
            SaveCarOfferAttributes saveCarOfferAttributes = (SaveCarOfferAttributes) other;
            return Intrinsics.m123810e(this.categoryCode, saveCarOfferAttributes.categoryCode) && Intrinsics.m123810e(this.fuelAcCode, saveCarOfferAttributes.fuelAcCode) && Intrinsics.m123810e(this.offerToken, saveCarOfferAttributes.offerToken) && Intrinsics.m123810e(this.searchCriteria, saveCarOfferAttributes.searchCriteria) && Intrinsics.m123810e(this.transmissionDriveCode, saveCarOfferAttributes.transmissionDriveCode) && Intrinsics.m123810e(this.typeCode, saveCarOfferAttributes.typeCode) && Intrinsics.m123810e(this.vendorCode, saveCarOfferAttributes.vendorCode);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String getTypeCode() {
            return this.typeCode;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String getVendorCode() {
            return this.vendorCode;
        }

        public int hashCode() {
            return (((((((((((this.categoryCode.hashCode() * 31) + this.fuelAcCode.hashCode()) * 31) + this.offerToken.hashCode()) * 31) + this.searchCriteria.hashCode()) * 31) + this.transmissionDriveCode.hashCode()) * 31) + this.typeCode.hashCode()) * 31) + this.vendorCode.hashCode();
        }

        @NotNull
        public String toString() {
            return "SaveCarOfferAttributes(categoryCode=" + this.categoryCode + ", fuelAcCode=" + this.fuelAcCode + ", offerToken=" + this.offerToken + ", searchCriteria=" + this.searchCriteria + ", transmissionDriveCode=" + this.transmissionDriveCode + ", typeCode=" + this.typeCode + ", vendorCode=" + this.vendorCode + ")";
        }
    }

    /* compiled from: TripsSaveItemAttributesData.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\b¨\u0006\u0014"}, m122960d2 = {"Lkb2/o1$d;", "Lkb2/o1;", "", "packageOfferId", "sessionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kb2.o1$d, reason: from toString */
    public static final /* data */ class SavePackageAttributes extends AbstractC39099o1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String packageOfferId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String sessionId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SavePackageAttributes(String str, @NotNull String sessionId) {
            super(null);
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            this.packageOfferId = str;
            this.sessionId = sessionId;
        }

        /* renamed from: a, reason: from getter */
        public final String getPackageOfferId() {
            return this.packageOfferId;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SavePackageAttributes)) {
                return false;
            }
            SavePackageAttributes savePackageAttributes = (SavePackageAttributes) other;
            return Intrinsics.m123810e(this.packageOfferId, savePackageAttributes.packageOfferId) && Intrinsics.m123810e(this.sessionId, savePackageAttributes.sessionId);
        }

        public int hashCode() {
            String str = this.packageOfferId;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.sessionId.hashCode();
        }

        @NotNull
        public String toString() {
            return "SavePackageAttributes(packageOfferId=" + this.packageOfferId + ", sessionId=" + this.sessionId + ")";
        }
    }

    /* compiled from: TripsSaveItemAttributesData.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0019\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\rR\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lkb2/o1$e;", "Lkb2/o1;", "Lza2/f;", "checkInDate", "checkoutDate", "", "regionId", "", "Lcb2/a;", "roomConfiguration", "<init>", "(Lza2/f;Lza2/f;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lza2/f;", "()Lza2/f;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "d", "Ljava/util/List;", "()Ljava/util/List;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kb2.o1$e, reason: from toString */
    public static final /* data */ class StayAttributes extends AbstractC39099o1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final DateData checkInDate;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final DateData checkoutDate;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String regionId;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final List<TripsRoomData> roomConfiguration;

        public StayAttributes(DateData dateData, DateData dateData2, String str, List<TripsRoomData> list) {
            super(null);
            this.checkInDate = dateData;
            this.checkoutDate = dateData2;
            this.regionId = str;
            this.roomConfiguration = list;
        }

        /* renamed from: a, reason: from getter */
        public final DateData getCheckInDate() {
            return this.checkInDate;
        }

        /* renamed from: b, reason: from getter */
        public final DateData getCheckoutDate() {
            return this.checkoutDate;
        }

        /* renamed from: c, reason: from getter */
        public final String getRegionId() {
            return this.regionId;
        }

        /* renamed from: d */
        public final List<TripsRoomData> m116798d() {
            return this.roomConfiguration;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StayAttributes)) {
                return false;
            }
            StayAttributes stayAttributes = (StayAttributes) other;
            return Intrinsics.m123810e(this.checkInDate, stayAttributes.checkInDate) && Intrinsics.m123810e(this.checkoutDate, stayAttributes.checkoutDate) && Intrinsics.m123810e(this.regionId, stayAttributes.regionId) && Intrinsics.m123810e(this.roomConfiguration, stayAttributes.roomConfiguration);
        }

        public int hashCode() {
            DateData dateData = this.checkInDate;
            int iHashCode = (dateData == null ? 0 : dateData.hashCode()) * 31;
            DateData dateData2 = this.checkoutDate;
            int iHashCode2 = (iHashCode + (dateData2 == null ? 0 : dateData2.hashCode())) * 31;
            String str = this.regionId;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            List<TripsRoomData> list = this.roomConfiguration;
            return iHashCode3 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "StayAttributes(checkInDate=" + this.checkInDate + ", checkoutDate=" + this.checkoutDate + ", regionId=" + this.regionId + ", roomConfiguration=" + this.roomConfiguration + ")";
        }
    }

    public /* synthetic */ AbstractC39099o1(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC39099o1() {
    }
}
