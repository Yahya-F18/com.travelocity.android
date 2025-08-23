package com.expedia.packages.shared.data;

import com.expedia.bookings.growth.utils.ShareLogConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ax1;
import md0.jc3;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingPathPrimers.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0019J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0019J\u0010\u0010 \u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b \u0010\u0019J\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0080\u0001\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b'\u0010\u0019J\u0010\u0010)\u001a\u00020(HÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010,\u001a\u00020\t2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b,\u0010-R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010.\u001a\u0004\b/\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010.\u001a\u0004\b0\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00101\u001a\u0004\b2\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u00103\u001a\u0004\b4\u0010\u001bR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u00105\u001a\u0004\b6\u0010\u001dR\u0017\u0010\u000b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u00101\u001a\u0004\b7\u0010\u0019R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\f\u00101\u001a\u0004\b8\u0010\u0019R\u0017\u0010\r\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u00101\u001a\u0004\b9\u0010\u0019R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u0010:\u001a\u0004\b;\u0010\"R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010<\u001a\u0004\b=\u0010$¨\u0006>"}, m122960d2 = {"Lcom/expedia/packages/shared/data/PropertyProduct;", "", "Lcom/expedia/packages/shared/data/Date;", "checkIn", "checkOut", "", "id", "Lmd0/ax1;", "inventoryType", "", "noCreditCard", "ratePlanId", "ratePlanType", "roomTypeId", "", "Lcom/expedia/packages/shared/data/PropertyRoom;", ShareLogConstants.ROOMS, "Lmd0/jc3;", "shoppingPath", "<init>", "(Lcom/expedia/packages/shared/data/Date;Lcom/expedia/packages/shared/data/Date;Ljava/lang/String;Lmd0/ax1;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lmd0/jc3;)V", "component1", "()Lcom/expedia/packages/shared/data/Date;", "component2", "component3", "()Ljava/lang/String;", "component4", "()Lmd0/ax1;", "component5", "()Ljava/lang/Boolean;", "component6", "component7", "component8", "component9", "()Ljava/util/List;", "component10", "()Lmd0/jc3;", "copy", "(Lcom/expedia/packages/shared/data/Date;Lcom/expedia/packages/shared/data/Date;Ljava/lang/String;Lmd0/ax1;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lmd0/jc3;)Lcom/expedia/packages/shared/data/PropertyProduct;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/packages/shared/data/Date;", "getCheckIn", "getCheckOut", "Ljava/lang/String;", "getId", "Lmd0/ax1;", "getInventoryType", "Ljava/lang/Boolean;", "getNoCreditCard", "getRatePlanId", "getRatePlanType", "getRoomTypeId", "Ljava/util/List;", "getRooms", "Lmd0/jc3;", "getShoppingPath", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class PropertyProduct {
    public static final int $stable = 8;

    @NotNull
    private final Date checkIn;

    @NotNull
    private final Date checkOut;

    @NotNull
    private final String id;

    @NotNull
    private final ax1 inventoryType;
    private final Boolean noCreditCard;

    @NotNull
    private final String ratePlanId;
    private final String ratePlanType;

    @NotNull
    private final String roomTypeId;

    @NotNull
    private final List<PropertyRoom> rooms;
    private final jc3 shoppingPath;

    public PropertyProduct(@NotNull Date checkIn, @NotNull Date checkOut, @NotNull String id4, @NotNull ax1 inventoryType, Boolean bool, @NotNull String ratePlanId, String str, @NotNull String roomTypeId, @NotNull List<PropertyRoom> rooms, jc3 jc3Var) {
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
        this.shoppingPath = jc3Var;
    }

    public static /* synthetic */ PropertyProduct copy$default(PropertyProduct propertyProduct, Date date, Date date2, String str, ax1 ax1Var, Boolean bool, String str2, String str3, String str4, List list, jc3 jc3Var, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            date = propertyProduct.checkIn;
        }
        if ((i14 & 2) != 0) {
            date2 = propertyProduct.checkOut;
        }
        if ((i14 & 4) != 0) {
            str = propertyProduct.id;
        }
        if ((i14 & 8) != 0) {
            ax1Var = propertyProduct.inventoryType;
        }
        if ((i14 & 16) != 0) {
            bool = propertyProduct.noCreditCard;
        }
        if ((i14 & 32) != 0) {
            str2 = propertyProduct.ratePlanId;
        }
        if ((i14 & 64) != 0) {
            str3 = propertyProduct.ratePlanType;
        }
        if ((i14 & 128) != 0) {
            str4 = propertyProduct.roomTypeId;
        }
        if ((i14 & 256) != 0) {
            list = propertyProduct.rooms;
        }
        if ((i14 & 512) != 0) {
            jc3Var = propertyProduct.shoppingPath;
        }
        List list2 = list;
        jc3 jc3Var2 = jc3Var;
        String str5 = str3;
        String str6 = str4;
        Boolean bool2 = bool;
        String str7 = str2;
        return propertyProduct.copy(date, date2, str, ax1Var, bool2, str7, str5, str6, list2, jc3Var2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Date getCheckIn() {
        return this.checkIn;
    }

    /* renamed from: component10, reason: from getter */
    public final jc3 getShoppingPath() {
        return this.shoppingPath;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Date getCheckOut() {
        return this.checkOut;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final ax1 getInventoryType() {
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
    public final List<PropertyRoom> component9() {
        return this.rooms;
    }

    @NotNull
    public final PropertyProduct copy(@NotNull Date checkIn, @NotNull Date checkOut, @NotNull String id4, @NotNull ax1 inventoryType, Boolean noCreditCard, @NotNull String ratePlanId, String ratePlanType, @NotNull String roomTypeId, @NotNull List<PropertyRoom> rooms, jc3 shoppingPath) {
        Intrinsics.checkNotNullParameter(checkIn, "checkIn");
        Intrinsics.checkNotNullParameter(checkOut, "checkOut");
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(inventoryType, "inventoryType");
        Intrinsics.checkNotNullParameter(ratePlanId, "ratePlanId");
        Intrinsics.checkNotNullParameter(roomTypeId, "roomTypeId");
        Intrinsics.checkNotNullParameter(rooms, "rooms");
        return new PropertyProduct(checkIn, checkOut, id4, inventoryType, noCreditCard, ratePlanId, ratePlanType, roomTypeId, rooms, shoppingPath);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyProduct)) {
            return false;
        }
        PropertyProduct propertyProduct = (PropertyProduct) other;
        return Intrinsics.m123810e(this.checkIn, propertyProduct.checkIn) && Intrinsics.m123810e(this.checkOut, propertyProduct.checkOut) && Intrinsics.m123810e(this.id, propertyProduct.id) && this.inventoryType == propertyProduct.inventoryType && Intrinsics.m123810e(this.noCreditCard, propertyProduct.noCreditCard) && Intrinsics.m123810e(this.ratePlanId, propertyProduct.ratePlanId) && Intrinsics.m123810e(this.ratePlanType, propertyProduct.ratePlanType) && Intrinsics.m123810e(this.roomTypeId, propertyProduct.roomTypeId) && Intrinsics.m123810e(this.rooms, propertyProduct.rooms) && this.shoppingPath == propertyProduct.shoppingPath;
    }

    @NotNull
    public final Date getCheckIn() {
        return this.checkIn;
    }

    @NotNull
    public final Date getCheckOut() {
        return this.checkOut;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final ax1 getInventoryType() {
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
    public final List<PropertyRoom> getRooms() {
        return this.rooms;
    }

    public final jc3 getShoppingPath() {
        return this.shoppingPath;
    }

    public int hashCode() {
        int iHashCode = ((((((this.checkIn.hashCode() * 31) + this.checkOut.hashCode()) * 31) + this.id.hashCode()) * 31) + this.inventoryType.hashCode()) * 31;
        Boolean bool = this.noCreditCard;
        int iHashCode2 = (((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + this.ratePlanId.hashCode()) * 31;
        String str = this.ratePlanType;
        int iHashCode3 = (((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.roomTypeId.hashCode()) * 31) + this.rooms.hashCode()) * 31;
        jc3 jc3Var = this.shoppingPath;
        return iHashCode3 + (jc3Var != null ? jc3Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PropertyProduct(checkIn=" + this.checkIn + ", checkOut=" + this.checkOut + ", id=" + this.id + ", inventoryType=" + this.inventoryType + ", noCreditCard=" + this.noCreditCard + ", ratePlanId=" + this.ratePlanId + ", ratePlanType=" + this.ratePlanType + ", roomTypeId=" + this.roomTypeId + ", rooms=" + this.rooms + ", shoppingPath=" + this.shoppingPath + ")";
    }
}
