package tl;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarRentalLocationDetail.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u001f\"&\u001a\u001dB=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b\u001a\u0010*R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b\u001d\u0010-¨\u0006."}, m122960d2 = {"Ltl/w6;", "Lma/m0;", "", "title", "Ltl/w6$b;", "dateTime", "Ltl/w6$a;", PlaceTypes.ADDRESS, "Ltl/w6$c;", "hoursOfOperation", "Ltl/w6$d;", "instruction", "Ltl/w6$e;", "mapData", "<init>", "(Ljava/lang/String;Ltl/w6$b;Ltl/w6$a;Ltl/w6$c;Ltl/w6$d;Ltl/w6$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "e", "Ltl/w6$b;", "b", "()Ltl/w6$b;", "Ltl/w6$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ltl/w6$a;", "g", "Ltl/w6$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ltl/w6$c;", "h", "Ltl/w6$d;", "()Ltl/w6$d;", "i", "Ltl/w6$e;", "()Ltl/w6$e;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tl.w6, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class CarRentalLocationDetail implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final DateTime dateTime;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Address address;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final HoursOfOperation hoursOfOperation;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Instruction instruction;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final MapData mapData;

    /* compiled from: CarRentalLocationDetail.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w6$a;", "", "", "__typename", "Ltl/m7;", "carVendorLocationInfo", "<init>", "(Ljava/lang/String;Ltl/m7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/m7;", "()Ltl/m7;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w6$a, reason: from toString */
    public static final /* data */ class Address {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarVendorLocationInfo carVendorLocationInfo;

        public Address(@NotNull String __typename, @NotNull CarVendorLocationInfo carVendorLocationInfo) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carVendorLocationInfo, "carVendorLocationInfo");
            this.__typename = __typename;
            this.carVendorLocationInfo = carVendorLocationInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarVendorLocationInfo getCarVendorLocationInfo() {
            return this.carVendorLocationInfo;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Address)) {
                return false;
            }
            Address address = (Address) other;
            return Intrinsics.m123810e(this.__typename, address.__typename) && Intrinsics.m123810e(this.carVendorLocationInfo, address.carVendorLocationInfo);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carVendorLocationInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "Address(__typename=" + this.__typename + ", carVendorLocationInfo=" + this.carVendorLocationInfo + ")";
        }
    }

    /* compiled from: CarRentalLocationDetail.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w6$b;", "", "", "__typename", "Ltl/m7;", "carVendorLocationInfo", "<init>", "(Ljava/lang/String;Ltl/m7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/m7;", "()Ltl/m7;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w6$b, reason: from toString */
    public static final /* data */ class DateTime {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarVendorLocationInfo carVendorLocationInfo;

        public DateTime(@NotNull String __typename, @NotNull CarVendorLocationInfo carVendorLocationInfo) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carVendorLocationInfo, "carVendorLocationInfo");
            this.__typename = __typename;
            this.carVendorLocationInfo = carVendorLocationInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarVendorLocationInfo getCarVendorLocationInfo() {
            return this.carVendorLocationInfo;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DateTime)) {
                return false;
            }
            DateTime dateTime = (DateTime) other;
            return Intrinsics.m123810e(this.__typename, dateTime.__typename) && Intrinsics.m123810e(this.carVendorLocationInfo, dateTime.carVendorLocationInfo);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carVendorLocationInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "DateTime(__typename=" + this.__typename + ", carVendorLocationInfo=" + this.carVendorLocationInfo + ")";
        }
    }

    /* compiled from: CarRentalLocationDetail.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w6$c;", "", "", "__typename", "Ltl/m7;", "carVendorLocationInfo", "<init>", "(Ljava/lang/String;Ltl/m7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/m7;", "()Ltl/m7;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w6$c, reason: from toString */
    public static final /* data */ class HoursOfOperation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarVendorLocationInfo carVendorLocationInfo;

        public HoursOfOperation(@NotNull String __typename, @NotNull CarVendorLocationInfo carVendorLocationInfo) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carVendorLocationInfo, "carVendorLocationInfo");
            this.__typename = __typename;
            this.carVendorLocationInfo = carVendorLocationInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarVendorLocationInfo getCarVendorLocationInfo() {
            return this.carVendorLocationInfo;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HoursOfOperation)) {
                return false;
            }
            HoursOfOperation hoursOfOperation = (HoursOfOperation) other;
            return Intrinsics.m123810e(this.__typename, hoursOfOperation.__typename) && Intrinsics.m123810e(this.carVendorLocationInfo, hoursOfOperation.carVendorLocationInfo);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carVendorLocationInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "HoursOfOperation(__typename=" + this.__typename + ", carVendorLocationInfo=" + this.carVendorLocationInfo + ")";
        }
    }

    /* compiled from: CarRentalLocationDetail.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w6$d;", "", "", "__typename", "Ltl/m7;", "carVendorLocationInfo", "<init>", "(Ljava/lang/String;Ltl/m7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/m7;", "()Ltl/m7;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w6$d, reason: from toString */
    public static final /* data */ class Instruction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarVendorLocationInfo carVendorLocationInfo;

        public Instruction(@NotNull String __typename, @NotNull CarVendorLocationInfo carVendorLocationInfo) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carVendorLocationInfo, "carVendorLocationInfo");
            this.__typename = __typename;
            this.carVendorLocationInfo = carVendorLocationInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarVendorLocationInfo getCarVendorLocationInfo() {
            return this.carVendorLocationInfo;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Instruction)) {
                return false;
            }
            Instruction instruction = (Instruction) other;
            return Intrinsics.m123810e(this.__typename, instruction.__typename) && Intrinsics.m123810e(this.carVendorLocationInfo, instruction.carVendorLocationInfo);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carVendorLocationInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "Instruction(__typename=" + this.__typename + ", carVendorLocationInfo=" + this.carVendorLocationInfo + ")";
        }
    }

    /* compiled from: CarRentalLocationDetail.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/w6$e;", "", "", "__typename", "Ltl/o0;", "carDetailsMap", "<init>", "(Ljava/lang/String;Ltl/o0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/o0;", "()Ltl/o0;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.w6$e, reason: from toString */
    public static final /* data */ class MapData {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarDetailsMap carDetailsMap;

        public MapData(@NotNull String __typename, @NotNull CarDetailsMap carDetailsMap) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carDetailsMap, "carDetailsMap");
            this.__typename = __typename;
            this.carDetailsMap = carDetailsMap;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarDetailsMap getCarDetailsMap() {
            return this.carDetailsMap;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MapData)) {
                return false;
            }
            MapData mapData = (MapData) other;
            return Intrinsics.m123810e(this.__typename, mapData.__typename) && Intrinsics.m123810e(this.carDetailsMap, mapData.carDetailsMap);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carDetailsMap.hashCode();
        }

        @NotNull
        public String toString() {
            return "MapData(__typename=" + this.__typename + ", carDetailsMap=" + this.carDetailsMap + ")";
        }
    }

    public CarRentalLocationDetail(@NotNull String title, @NotNull DateTime dateTime, @NotNull Address address, HoursOfOperation hoursOfOperation, Instruction instruction, MapData mapData) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        Intrinsics.checkNotNullParameter(address, "address");
        this.title = title;
        this.dateTime = dateTime;
        this.address = address;
        this.hoursOfOperation = hoursOfOperation;
        this.instruction = instruction;
        this.mapData = mapData;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Address getAddress() {
        return this.address;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final DateTime getDateTime() {
        return this.dateTime;
    }

    /* renamed from: c, reason: from getter */
    public final HoursOfOperation getHoursOfOperation() {
        return this.hoursOfOperation;
    }

    /* renamed from: d, reason: from getter */
    public final Instruction getInstruction() {
        return this.instruction;
    }

    /* renamed from: e, reason: from getter */
    public final MapData getMapData() {
        return this.mapData;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarRentalLocationDetail)) {
            return false;
        }
        CarRentalLocationDetail carRentalLocationDetail = (CarRentalLocationDetail) other;
        return Intrinsics.m123810e(this.title, carRentalLocationDetail.title) && Intrinsics.m123810e(this.dateTime, carRentalLocationDetail.dateTime) && Intrinsics.m123810e(this.address, carRentalLocationDetail.address) && Intrinsics.m123810e(this.hoursOfOperation, carRentalLocationDetail.hoursOfOperation) && Intrinsics.m123810e(this.instruction, carRentalLocationDetail.instruction) && Intrinsics.m123810e(this.mapData, carRentalLocationDetail.mapData);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((((this.title.hashCode() * 31) + this.dateTime.hashCode()) * 31) + this.address.hashCode()) * 31;
        HoursOfOperation hoursOfOperation = this.hoursOfOperation;
        int iHashCode2 = (iHashCode + (hoursOfOperation == null ? 0 : hoursOfOperation.hashCode())) * 31;
        Instruction instruction = this.instruction;
        int iHashCode3 = (iHashCode2 + (instruction == null ? 0 : instruction.hashCode())) * 31;
        MapData mapData = this.mapData;
        return iHashCode3 + (mapData != null ? mapData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CarRentalLocationDetail(title=" + this.title + ", dateTime=" + this.dateTime + ", address=" + this.address + ", hoursOfOperation=" + this.hoursOfOperation + ", instruction=" + this.instruction + ", mapData=" + this.mapData + ")";
    }
}
