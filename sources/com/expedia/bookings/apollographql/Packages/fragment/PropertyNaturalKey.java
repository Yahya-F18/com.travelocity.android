package com.expedia.bookings.apollographql.Packages.fragment;

import com.expedia.bookings.apollographql.fragment.DateFields;
import com.expedia.bookings.apollographql.type.InventoryType;
import com.expedia.bookings.apollographql.type.ShoppingPathType;
import com.expedia.bookings.growth.utils.ShareLogConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyNaturalKey.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001:\u0003BCDBc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b \u0010\u001bJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b!\u0010\u001bJ\u0010\u0010\"\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\"\u0010\u001bJ\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0080\u0001\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00062\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b)\u0010\u001bJ\u0010\u0010+\u001a\u00020*HÖ\u0001¢\u0006\u0004\b+\u0010,J\u001a\u0010/\u001a\u00020\n2\b\u0010.\u001a\u0004\u0018\u00010-HÖ\u0003¢\u0006\u0004\b/\u00100R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00101\u001a\u0004\b2\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00103\u001a\u0004\b4\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00105\u001a\u0004\b6\u0010\u001bR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u00107\u001a\u0004\b8\u0010\u001dR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00109\u001a\u0004\b:\u0010\u001fR\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u00105\u001a\u0004\b;\u0010\u001bR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\r\u00105\u001a\u0004\b<\u0010\u001bR\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u00105\u001a\u0004\b=\u0010\u001bR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010>\u001a\u0004\b?\u0010$R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010@\u001a\u0004\bA\u0010&¨\u0006E"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Packages/fragment/PropertyNaturalKey;", "Lma/m0;", "Lcom/expedia/bookings/apollographql/Packages/fragment/PropertyNaturalKey$CheckIn;", "checkIn", "Lcom/expedia/bookings/apollographql/Packages/fragment/PropertyNaturalKey$CheckOut;", "checkOut", "", "id", "Lcom/expedia/bookings/apollographql/type/InventoryType;", "inventoryType", "", "noCreditCard", "ratePlanId", "ratePlanType", "roomTypeId", "", "Lcom/expedia/bookings/apollographql/Packages/fragment/PropertyNaturalKey$Room;", ShareLogConstants.ROOMS, "Lcom/expedia/bookings/apollographql/type/ShoppingPathType;", "shoppingPath", "<init>", "(Lcom/expedia/bookings/apollographql/Packages/fragment/PropertyNaturalKey$CheckIn;Lcom/expedia/bookings/apollographql/Packages/fragment/PropertyNaturalKey$CheckOut;Ljava/lang/String;Lcom/expedia/bookings/apollographql/type/InventoryType;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/apollographql/type/ShoppingPathType;)V", "component1", "()Lcom/expedia/bookings/apollographql/Packages/fragment/PropertyNaturalKey$CheckIn;", "component2", "()Lcom/expedia/bookings/apollographql/Packages/fragment/PropertyNaturalKey$CheckOut;", "component3", "()Ljava/lang/String;", "component4", "()Lcom/expedia/bookings/apollographql/type/InventoryType;", "component5", "()Ljava/lang/Boolean;", "component6", "component7", "component8", "component9", "()Ljava/util/List;", "component10", "()Lcom/expedia/bookings/apollographql/type/ShoppingPathType;", "copy", "(Lcom/expedia/bookings/apollographql/Packages/fragment/PropertyNaturalKey$CheckIn;Lcom/expedia/bookings/apollographql/Packages/fragment/PropertyNaturalKey$CheckOut;Ljava/lang/String;Lcom/expedia/bookings/apollographql/type/InventoryType;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/apollographql/type/ShoppingPathType;)Lcom/expedia/bookings/apollographql/Packages/fragment/PropertyNaturalKey;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/Packages/fragment/PropertyNaturalKey$CheckIn;", "getCheckIn", "Lcom/expedia/bookings/apollographql/Packages/fragment/PropertyNaturalKey$CheckOut;", "getCheckOut", "Ljava/lang/String;", "getId", "Lcom/expedia/bookings/apollographql/type/InventoryType;", "getInventoryType", "Ljava/lang/Boolean;", "getNoCreditCard", "getRatePlanId", "getRatePlanType", "getRoomTypeId", "Ljava/util/List;", "getRooms", "Lcom/expedia/bookings/apollographql/type/ShoppingPathType;", "getShoppingPath", "CheckIn", "CheckOut", "Room", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PropertyNaturalKey implements InterfaceC46486m0 {

    @NotNull
    private final CheckIn checkIn;

    @NotNull
    private final CheckOut checkOut;

    @NotNull
    private final String id;

    @NotNull
    private final InventoryType inventoryType;
    private final Boolean noCreditCard;

    @NotNull
    private final String ratePlanId;
    private final String ratePlanType;

    @NotNull
    private final String roomTypeId;

    @NotNull
    private final List<Room> rooms;
    private final ShoppingPathType shoppingPath;

    /* compiled from: PropertyNaturalKey.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Packages/fragment/PropertyNaturalKey$CheckIn;", "", "__typename", "", "dateFields", "Lcom/expedia/bookings/apollographql/fragment/DateFields;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/DateFields;)V", "get__typename", "()Ljava/lang/String;", "getDateFields", "()Lcom/expedia/bookings/apollographql/fragment/DateFields;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class CheckIn {

        @NotNull
        private final String __typename;

        @NotNull
        private final DateFields dateFields;

        public CheckIn(@NotNull String __typename, @NotNull DateFields dateFields) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dateFields, "dateFields");
            this.__typename = __typename;
            this.dateFields = dateFields;
        }

        public static /* synthetic */ CheckIn copy$default(CheckIn checkIn, String str, DateFields dateFields, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = checkIn.__typename;
            }
            if ((i14 & 2) != 0) {
                dateFields = checkIn.dateFields;
            }
            return checkIn.copy(str, dateFields);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final DateFields getDateFields() {
            return this.dateFields;
        }

        @NotNull
        public final CheckIn copy(@NotNull String __typename, @NotNull DateFields dateFields) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dateFields, "dateFields");
            return new CheckIn(__typename, dateFields);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckIn)) {
                return false;
            }
            CheckIn checkIn = (CheckIn) other;
            return Intrinsics.m123810e(this.__typename, checkIn.__typename) && Intrinsics.m123810e(this.dateFields, checkIn.dateFields);
        }

        @NotNull
        public final DateFields getDateFields() {
            return this.dateFields;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.dateFields.hashCode();
        }

        @NotNull
        public String toString() {
            return "CheckIn(__typename=" + this.__typename + ", dateFields=" + this.dateFields + ")";
        }
    }

    /* compiled from: PropertyNaturalKey.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Packages/fragment/PropertyNaturalKey$CheckOut;", "", "__typename", "", "dateFields", "Lcom/expedia/bookings/apollographql/fragment/DateFields;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/DateFields;)V", "get__typename", "()Ljava/lang/String;", "getDateFields", "()Lcom/expedia/bookings/apollographql/fragment/DateFields;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class CheckOut {

        @NotNull
        private final String __typename;

        @NotNull
        private final DateFields dateFields;

        public CheckOut(@NotNull String __typename, @NotNull DateFields dateFields) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dateFields, "dateFields");
            this.__typename = __typename;
            this.dateFields = dateFields;
        }

        public static /* synthetic */ CheckOut copy$default(CheckOut checkOut, String str, DateFields dateFields, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = checkOut.__typename;
            }
            if ((i14 & 2) != 0) {
                dateFields = checkOut.dateFields;
            }
            return checkOut.copy(str, dateFields);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final DateFields getDateFields() {
            return this.dateFields;
        }

        @NotNull
        public final CheckOut copy(@NotNull String __typename, @NotNull DateFields dateFields) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dateFields, "dateFields");
            return new CheckOut(__typename, dateFields);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckOut)) {
                return false;
            }
            CheckOut checkOut = (CheckOut) other;
            return Intrinsics.m123810e(this.__typename, checkOut.__typename) && Intrinsics.m123810e(this.dateFields, checkOut.dateFields);
        }

        @NotNull
        public final DateFields getDateFields() {
            return this.dateFields;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.dateFields.hashCode();
        }

        @NotNull
        public String toString() {
            return "CheckOut(__typename=" + this.__typename + ", dateFields=" + this.dateFields + ")";
        }
    }

    /* compiled from: PropertyNaturalKey.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0004HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Packages/fragment/PropertyNaturalKey$Room;", "", "childAges", "", "", "numberOfAdults", "<init>", "(Ljava/util/List;I)V", "getChildAges", "()Ljava/util/List;", "getNumberOfAdults", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Room {

        @NotNull
        private final List<Integer> childAges;
        private final int numberOfAdults;

        public Room(@NotNull List<Integer> childAges, int i14) {
            Intrinsics.checkNotNullParameter(childAges, "childAges");
            this.childAges = childAges;
            this.numberOfAdults = i14;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Room copy$default(Room room, List list, int i14, int i15, Object obj) {
            if ((i15 & 1) != 0) {
                list = room.childAges;
            }
            if ((i15 & 2) != 0) {
                i14 = room.numberOfAdults;
            }
            return room.copy(list, i14);
        }

        @NotNull
        public final List<Integer> component1() {
            return this.childAges;
        }

        /* renamed from: component2, reason: from getter */
        public final int getNumberOfAdults() {
            return this.numberOfAdults;
        }

        @NotNull
        public final Room copy(@NotNull List<Integer> childAges, int numberOfAdults) {
            Intrinsics.checkNotNullParameter(childAges, "childAges");
            return new Room(childAges, numberOfAdults);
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

        @NotNull
        public final List<Integer> getChildAges() {
            return this.childAges;
        }

        public final int getNumberOfAdults() {
            return this.numberOfAdults;
        }

        public int hashCode() {
            return (this.childAges.hashCode() * 31) + Integer.hashCode(this.numberOfAdults);
        }

        @NotNull
        public String toString() {
            return "Room(childAges=" + this.childAges + ", numberOfAdults=" + this.numberOfAdults + ")";
        }
    }

    public PropertyNaturalKey(@NotNull CheckIn checkIn, @NotNull CheckOut checkOut, @NotNull String id4, @NotNull InventoryType inventoryType, Boolean bool, @NotNull String ratePlanId, String str, @NotNull String roomTypeId, @NotNull List<Room> rooms, ShoppingPathType shoppingPathType) {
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
        this.shoppingPath = shoppingPathType;
    }

    public static /* synthetic */ PropertyNaturalKey copy$default(PropertyNaturalKey propertyNaturalKey, CheckIn checkIn, CheckOut checkOut, String str, InventoryType inventoryType, Boolean bool, String str2, String str3, String str4, List list, ShoppingPathType shoppingPathType, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            checkIn = propertyNaturalKey.checkIn;
        }
        if ((i14 & 2) != 0) {
            checkOut = propertyNaturalKey.checkOut;
        }
        if ((i14 & 4) != 0) {
            str = propertyNaturalKey.id;
        }
        if ((i14 & 8) != 0) {
            inventoryType = propertyNaturalKey.inventoryType;
        }
        if ((i14 & 16) != 0) {
            bool = propertyNaturalKey.noCreditCard;
        }
        if ((i14 & 32) != 0) {
            str2 = propertyNaturalKey.ratePlanId;
        }
        if ((i14 & 64) != 0) {
            str3 = propertyNaturalKey.ratePlanType;
        }
        if ((i14 & 128) != 0) {
            str4 = propertyNaturalKey.roomTypeId;
        }
        if ((i14 & 256) != 0) {
            list = propertyNaturalKey.rooms;
        }
        if ((i14 & 512) != 0) {
            shoppingPathType = propertyNaturalKey.shoppingPath;
        }
        List list2 = list;
        ShoppingPathType shoppingPathType2 = shoppingPathType;
        String str5 = str3;
        String str6 = str4;
        Boolean bool2 = bool;
        String str7 = str2;
        return propertyNaturalKey.copy(checkIn, checkOut, str, inventoryType, bool2, str7, str5, str6, list2, shoppingPathType2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final CheckIn getCheckIn() {
        return this.checkIn;
    }

    /* renamed from: component10, reason: from getter */
    public final ShoppingPathType getShoppingPath() {
        return this.shoppingPath;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final CheckOut getCheckOut() {
        return this.checkOut;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final InventoryType getInventoryType() {
        return this.inventoryType;
    }

    /* renamed from: component5, reason: from getter */
    public final Boolean getNoCreditCard() {
        return this.noCreditCard;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getRatePlanId() {
        return this.ratePlanId;
    }

    /* renamed from: component7, reason: from getter */
    public final String getRatePlanType() {
        return this.ratePlanType;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getRoomTypeId() {
        return this.roomTypeId;
    }

    @NotNull
    public final List<Room> component9() {
        return this.rooms;
    }

    @NotNull
    public final PropertyNaturalKey copy(@NotNull CheckIn checkIn, @NotNull CheckOut checkOut, @NotNull String id4, @NotNull InventoryType inventoryType, Boolean noCreditCard, @NotNull String ratePlanId, String ratePlanType, @NotNull String roomTypeId, @NotNull List<Room> rooms, ShoppingPathType shoppingPath) {
        Intrinsics.checkNotNullParameter(checkIn, "checkIn");
        Intrinsics.checkNotNullParameter(checkOut, "checkOut");
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(inventoryType, "inventoryType");
        Intrinsics.checkNotNullParameter(ratePlanId, "ratePlanId");
        Intrinsics.checkNotNullParameter(roomTypeId, "roomTypeId");
        Intrinsics.checkNotNullParameter(rooms, "rooms");
        return new PropertyNaturalKey(checkIn, checkOut, id4, inventoryType, noCreditCard, ratePlanId, ratePlanType, roomTypeId, rooms, shoppingPath);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyNaturalKey)) {
            return false;
        }
        PropertyNaturalKey propertyNaturalKey = (PropertyNaturalKey) other;
        return Intrinsics.m123810e(this.checkIn, propertyNaturalKey.checkIn) && Intrinsics.m123810e(this.checkOut, propertyNaturalKey.checkOut) && Intrinsics.m123810e(this.id, propertyNaturalKey.id) && this.inventoryType == propertyNaturalKey.inventoryType && Intrinsics.m123810e(this.noCreditCard, propertyNaturalKey.noCreditCard) && Intrinsics.m123810e(this.ratePlanId, propertyNaturalKey.ratePlanId) && Intrinsics.m123810e(this.ratePlanType, propertyNaturalKey.ratePlanType) && Intrinsics.m123810e(this.roomTypeId, propertyNaturalKey.roomTypeId) && Intrinsics.m123810e(this.rooms, propertyNaturalKey.rooms) && this.shoppingPath == propertyNaturalKey.shoppingPath;
    }

    @NotNull
    public final CheckIn getCheckIn() {
        return this.checkIn;
    }

    @NotNull
    public final CheckOut getCheckOut() {
        return this.checkOut;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final InventoryType getInventoryType() {
        return this.inventoryType;
    }

    public final Boolean getNoCreditCard() {
        return this.noCreditCard;
    }

    @NotNull
    public final String getRatePlanId() {
        return this.ratePlanId;
    }

    public final String getRatePlanType() {
        return this.ratePlanType;
    }

    @NotNull
    public final String getRoomTypeId() {
        return this.roomTypeId;
    }

    @NotNull
    public final List<Room> getRooms() {
        return this.rooms;
    }

    public final ShoppingPathType getShoppingPath() {
        return this.shoppingPath;
    }

    public int hashCode() {
        int iHashCode = ((((((this.checkIn.hashCode() * 31) + this.checkOut.hashCode()) * 31) + this.id.hashCode()) * 31) + this.inventoryType.hashCode()) * 31;
        Boolean bool = this.noCreditCard;
        int iHashCode2 = (((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + this.ratePlanId.hashCode()) * 31;
        String str = this.ratePlanType;
        int iHashCode3 = (((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.roomTypeId.hashCode()) * 31) + this.rooms.hashCode()) * 31;
        ShoppingPathType shoppingPathType = this.shoppingPath;
        return iHashCode3 + (shoppingPathType != null ? shoppingPathType.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PropertyNaturalKey(checkIn=" + this.checkIn + ", checkOut=" + this.checkOut + ", id=" + this.id + ", inventoryType=" + this.inventoryType + ", noCreditCard=" + this.noCreditCard + ", ratePlanId=" + this.ratePlanId + ", ratePlanType=" + this.ratePlanType + ", roomTypeId=" + this.roomTypeId + ", rooms=" + this.rooms + ", shoppingPath=" + this.shoppingPath + ")";
    }
}
