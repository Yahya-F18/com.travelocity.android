package p755xw;

import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.ax1;
import md0.jc3;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyNaturalKey.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001f\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\"&*Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u0018R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b \u0010-R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b$\u00100R\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b1\u0010)\u001a\u0004\b+\u0010\u0018R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b2\u0010)\u001a\u0004\b.\u0010\u0018R\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b3\u0010)\u001a\u0004\b1\u0010\u0018R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b2\u00106R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b7\u0010/\u001a\u0004\b(\u00100R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b3\u0010:¨\u0006;"}, m122960d2 = {"Lxw/y2;", "Lma/m0;", "Lxw/y2$a;", "checkIn", "Lxw/y2$b;", "checkOut", "", "id", "Lmd0/ax1;", "inventoryType", "", "noCreditCard", "ratePlanId", "ratePlanType", "roomTypeId", "", "Lxw/y2$c;", ShareLogConstants.ROOMS, "petsIncluded", "Lmd0/jc3;", "shoppingPath", "<init>", "(Lxw/y2$a;Lxw/y2$b;Ljava/lang/String;Lmd0/ax1;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Lmd0/jc3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Lxw/y2$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lxw/y2$a;", "e", "Lxw/y2$b;", "b", "()Lxw/y2$b;", PhoneLaunchActivity.TAG, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "Lmd0/ax1;", "()Lmd0/ax1;", "h", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "i", "j", "k", "l", "Ljava/util/List;", "()Ljava/util/List;", "m", "n", "Lmd0/jc3;", "()Lmd0/jc3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xw.y2, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class PropertyNaturalKey implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final CheckIn checkIn;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final CheckOut checkOut;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final ax1 inventoryType;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Boolean noCreditCard;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String ratePlanId;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String ratePlanType;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final String roomTypeId;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Room> rooms;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final Boolean petsIncluded;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final jc3 shoppingPath;

    /* compiled from: PropertyNaturalKey.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxw/y2$a;", "", "", "__typename", "Lke/z;", "date", "<init>", "(Ljava/lang/String;Lke/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/z;", "()Lke/z;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xw.y2$a, reason: from toString */
    public static final /* data */ class CheckIn {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Date date;

        public CheckIn(@NotNull String __typename, @NotNull Date date) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(date, "date");
            this.__typename = __typename;
            this.date = date;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Date getDate() {
            return this.date;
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
            if (!(other instanceof CheckIn)) {
                return false;
            }
            CheckIn checkIn = (CheckIn) other;
            return Intrinsics.m123810e(this.__typename, checkIn.__typename) && Intrinsics.m123810e(this.date, checkIn.date);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.date.hashCode();
        }

        @NotNull
        public String toString() {
            return "CheckIn(__typename=" + this.__typename + ", date=" + this.date + ")";
        }
    }

    /* compiled from: PropertyNaturalKey.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxw/y2$b;", "", "", "__typename", "Lke/z;", "date", "<init>", "(Ljava/lang/String;Lke/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/z;", "()Lke/z;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xw.y2$b, reason: from toString */
    public static final /* data */ class CheckOut {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Date date;

        public CheckOut(@NotNull String __typename, @NotNull Date date) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(date, "date");
            this.__typename = __typename;
            this.date = date;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Date getDate() {
            return this.date;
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
            if (!(other instanceof CheckOut)) {
                return false;
            }
            CheckOut checkOut = (CheckOut) other;
            return Intrinsics.m123810e(this.__typename, checkOut.__typename) && Intrinsics.m123810e(this.date, checkOut.date);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.date.hashCode();
        }

        @NotNull
        public String toString() {
            return "CheckOut(__typename=" + this.__typename + ", date=" + this.date + ")";
        }
    }

    /* compiled from: PropertyNaturalKey.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\f¨\u0006\u0016"}, m122960d2 = {"Lxw/y2$c;", "", "", "", "childAges", "numberOfAdults", "<init>", "(Ljava/util/List;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "I", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xw.y2$c, reason: from toString */
    public static final /* data */ class Room {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Integer> childAges;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int numberOfAdults;

        public Room(@NotNull List<Integer> childAges, int i14) {
            Intrinsics.checkNotNullParameter(childAges, "childAges");
            this.childAges = childAges;
            this.numberOfAdults = i14;
        }

        @NotNull
        /* renamed from: a */
        public final List<Integer> m265132a() {
            return this.childAges;
        }

        /* renamed from: b, reason: from getter */
        public final int getNumberOfAdults() {
            return this.numberOfAdults;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Room)) {
                return false;
            }
            Room room = (Room) other;
            return Intrinsics.m123810e(this.childAges, room.childAges) && this.numberOfAdults == room.numberOfAdults;
        }

        public int hashCode() {
            return (this.childAges.hashCode() * 31) + Integer.hashCode(this.numberOfAdults);
        }

        @NotNull
        public String toString() {
            return "Room(childAges=" + this.childAges + ", numberOfAdults=" + this.numberOfAdults + ")";
        }
    }

    public PropertyNaturalKey(@NotNull CheckIn checkIn, @NotNull CheckOut checkOut, @NotNull String id4, @NotNull ax1 inventoryType, Boolean bool, @NotNull String ratePlanId, String str, @NotNull String roomTypeId, @NotNull List<Room> rooms, Boolean bool2, jc3 jc3Var) {
        Intrinsics.checkNotNullParameter(checkIn, "checkIn");
        Intrinsics.checkNotNullParameter(checkOut, "checkOut");
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(inventoryType, "inventoryType");
        Intrinsics.checkNotNullParameter(ratePlanId, "ratePlanId");
        Intrinsics.checkNotNullParameter(roomTypeId, "roomTypeId");
        Intrinsics.checkNotNullParameter(rooms, "rooms");
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.id = id4;
        this.inventoryType = inventoryType;
        this.noCreditCard = bool;
        this.ratePlanId = ratePlanId;
        this.ratePlanType = str;
        this.roomTypeId = roomTypeId;
        this.rooms = rooms;
        this.petsIncluded = bool2;
        this.shoppingPath = jc3Var;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final CheckIn getCheckIn() {
        return this.checkIn;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final CheckOut getCheckOut() {
        return this.checkOut;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final ax1 getInventoryType() {
        return this.inventoryType;
    }

    /* renamed from: e, reason: from getter */
    public final Boolean getNoCreditCard() {
        return this.noCreditCard;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyNaturalKey)) {
            return false;
        }
        PropertyNaturalKey propertyNaturalKey = (PropertyNaturalKey) other;
        return Intrinsics.m123810e(this.checkIn, propertyNaturalKey.checkIn) && Intrinsics.m123810e(this.checkOut, propertyNaturalKey.checkOut) && Intrinsics.m123810e(this.id, propertyNaturalKey.id) && this.inventoryType == propertyNaturalKey.inventoryType && Intrinsics.m123810e(this.noCreditCard, propertyNaturalKey.noCreditCard) && Intrinsics.m123810e(this.ratePlanId, propertyNaturalKey.ratePlanId) && Intrinsics.m123810e(this.ratePlanType, propertyNaturalKey.ratePlanType) && Intrinsics.m123810e(this.roomTypeId, propertyNaturalKey.roomTypeId) && Intrinsics.m123810e(this.rooms, propertyNaturalKey.rooms) && Intrinsics.m123810e(this.petsIncluded, propertyNaturalKey.petsIncluded) && this.shoppingPath == propertyNaturalKey.shoppingPath;
    }

    /* renamed from: f, reason: from getter */
    public final Boolean getPetsIncluded() {
        return this.petsIncluded;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getRatePlanId() {
        return this.ratePlanId;
    }

    /* renamed from: h, reason: from getter */
    public final String getRatePlanType() {
        return this.ratePlanType;
    }

    public int hashCode() {
        int iHashCode = ((((((this.checkIn.hashCode() * 31) + this.checkOut.hashCode()) * 31) + this.id.hashCode()) * 31) + this.inventoryType.hashCode()) * 31;
        Boolean bool = this.noCreditCard;
        int iHashCode2 = (((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + this.ratePlanId.hashCode()) * 31;
        String str = this.ratePlanType;
        int iHashCode3 = (((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.roomTypeId.hashCode()) * 31) + this.rooms.hashCode()) * 31;
        Boolean bool2 = this.petsIncluded;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        jc3 jc3Var = this.shoppingPath;
        return iHashCode4 + (jc3Var != null ? jc3Var.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRoomTypeId() {
        return this.roomTypeId;
    }

    @NotNull
    /* renamed from: j */
    public final List<Room> m265126j() {
        return this.rooms;
    }

    /* renamed from: k, reason: from getter */
    public final jc3 getShoppingPath() {
        return this.shoppingPath;
    }

    @NotNull
    public String toString() {
        return "PropertyNaturalKey(checkIn=" + this.checkIn + ", checkOut=" + this.checkOut + ", id=" + this.id + ", inventoryType=" + this.inventoryType + ", noCreditCard=" + this.noCreditCard + ", ratePlanId=" + this.ratePlanId + ", ratePlanType=" + this.ratePlanType + ", roomTypeId=" + this.roomTypeId + ", rooms=" + this.rooms + ", petsIncluded=" + this.petsIncluded + ", shoppingPath=" + this.shoppingPath + ")";
    }
}
