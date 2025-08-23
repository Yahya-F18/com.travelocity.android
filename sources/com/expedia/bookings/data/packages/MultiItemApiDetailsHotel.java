package com.expedia.bookings.data.packages;

import com.expedia.bookings.growth.utils.ShareLogConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: MultiItemDetailsBodyModels.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010)\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\t\u0010*\u001a\u00020\u000eHÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u0010,\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0096\u0001\u0010-\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010.J\u0013\u0010/\u001a\u00020\u000e2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001dR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010 \u001a\u0004\b!\u0010\u001f¨\u00064"}, m122960d2 = {"Lcom/expedia/bookings/data/packages/MultiItemApiDetailsHotel;", "", "hotelId", "", "roomTypeCode", "ratePlanCode", "inventoryType", "checkInDate", "checkOutDate", "originTLA", ShareLogConstants.ROOMS, "", "Lcom/expedia/bookings/data/packages/MultiItemApiDetailsRoom;", "isPackage", "", "attachRate", "noCreditCard", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLjava/lang/Boolean;Ljava/lang/Boolean;)V", "getHotelId", "()Ljava/lang/String;", "getRoomTypeCode", "getRatePlanCode", "getInventoryType", "getCheckInDate", "getCheckOutDate", "getOriginTLA", "getRooms", "()Ljava/util/List;", "()Z", "getAttachRate", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getNoCreditCard", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLjava/lang/Boolean;Ljava/lang/Boolean;)Lcom/expedia/bookings/data/packages/MultiItemApiDetailsHotel;", "equals", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class MultiItemApiDetailsHotel {
    private final Boolean attachRate;
    private final String checkInDate;
    private final String checkOutDate;
    private final String hotelId;
    private final String inventoryType;

    @InterfaceC55851c("package")
    private final boolean isPackage;
    private final Boolean noCreditCard;
    private final String originTLA;
    private final String ratePlanCode;
    private final String roomTypeCode;
    private final List<MultiItemApiDetailsRoom> rooms;

    public MultiItemApiDetailsHotel(String str, String str2, String str3, String str4, String str5, String str6, String str7, List<MultiItemApiDetailsRoom> list, boolean z14, Boolean bool, Boolean bool2) {
        this.hotelId = str;
        this.roomTypeCode = str2;
        this.ratePlanCode = str3;
        this.inventoryType = str4;
        this.checkInDate = str5;
        this.checkOutDate = str6;
        this.originTLA = str7;
        this.rooms = list;
        this.isPackage = z14;
        this.attachRate = bool;
        this.noCreditCard = bool2;
    }

    public static /* synthetic */ MultiItemApiDetailsHotel copy$default(MultiItemApiDetailsHotel multiItemApiDetailsHotel, String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, boolean z14, Boolean bool, Boolean bool2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = multiItemApiDetailsHotel.hotelId;
        }
        if ((i14 & 2) != 0) {
            str2 = multiItemApiDetailsHotel.roomTypeCode;
        }
        if ((i14 & 4) != 0) {
            str3 = multiItemApiDetailsHotel.ratePlanCode;
        }
        if ((i14 & 8) != 0) {
            str4 = multiItemApiDetailsHotel.inventoryType;
        }
        if ((i14 & 16) != 0) {
            str5 = multiItemApiDetailsHotel.checkInDate;
        }
        if ((i14 & 32) != 0) {
            str6 = multiItemApiDetailsHotel.checkOutDate;
        }
        if ((i14 & 64) != 0) {
            str7 = multiItemApiDetailsHotel.originTLA;
        }
        if ((i14 & 128) != 0) {
            list = multiItemApiDetailsHotel.rooms;
        }
        if ((i14 & 256) != 0) {
            z14 = multiItemApiDetailsHotel.isPackage;
        }
        if ((i14 & 512) != 0) {
            bool = multiItemApiDetailsHotel.attachRate;
        }
        if ((i14 & 1024) != 0) {
            bool2 = multiItemApiDetailsHotel.noCreditCard;
        }
        Boolean bool3 = bool;
        Boolean bool4 = bool2;
        List list2 = list;
        boolean z15 = z14;
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return multiItemApiDetailsHotel.copy(str, str2, str11, str4, str10, str8, str9, list2, z15, bool3, bool4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getHotelId() {
        return this.hotelId;
    }

    /* renamed from: component10, reason: from getter */
    public final Boolean getAttachRate() {
        return this.attachRate;
    }

    /* renamed from: component11, reason: from getter */
    public final Boolean getNoCreditCard() {
        return this.noCreditCard;
    }

    /* renamed from: component2, reason: from getter */
    public final String getRoomTypeCode() {
        return this.roomTypeCode;
    }

    /* renamed from: component3, reason: from getter */
    public final String getRatePlanCode() {
        return this.ratePlanCode;
    }

    /* renamed from: component4, reason: from getter */
    public final String getInventoryType() {
        return this.inventoryType;
    }

    /* renamed from: component5, reason: from getter */
    public final String getCheckInDate() {
        return this.checkInDate;
    }

    /* renamed from: component6, reason: from getter */
    public final String getCheckOutDate() {
        return this.checkOutDate;
    }

    /* renamed from: component7, reason: from getter */
    public final String getOriginTLA() {
        return this.originTLA;
    }

    public final List<MultiItemApiDetailsRoom> component8() {
        return this.rooms;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getIsPackage() {
        return this.isPackage;
    }

    @NotNull
    public final MultiItemApiDetailsHotel copy(String hotelId, String roomTypeCode, String ratePlanCode, String inventoryType, String checkInDate, String checkOutDate, String originTLA, List<MultiItemApiDetailsRoom> rooms, boolean isPackage, Boolean attachRate, Boolean noCreditCard) {
        return new MultiItemApiDetailsHotel(hotelId, roomTypeCode, ratePlanCode, inventoryType, checkInDate, checkOutDate, originTLA, rooms, isPackage, attachRate, noCreditCard);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiItemApiDetailsHotel)) {
            return false;
        }
        MultiItemApiDetailsHotel multiItemApiDetailsHotel = (MultiItemApiDetailsHotel) other;
        return Intrinsics.m123810e(this.hotelId, multiItemApiDetailsHotel.hotelId) && Intrinsics.m123810e(this.roomTypeCode, multiItemApiDetailsHotel.roomTypeCode) && Intrinsics.m123810e(this.ratePlanCode, multiItemApiDetailsHotel.ratePlanCode) && Intrinsics.m123810e(this.inventoryType, multiItemApiDetailsHotel.inventoryType) && Intrinsics.m123810e(this.checkInDate, multiItemApiDetailsHotel.checkInDate) && Intrinsics.m123810e(this.checkOutDate, multiItemApiDetailsHotel.checkOutDate) && Intrinsics.m123810e(this.originTLA, multiItemApiDetailsHotel.originTLA) && Intrinsics.m123810e(this.rooms, multiItemApiDetailsHotel.rooms) && this.isPackage == multiItemApiDetailsHotel.isPackage && Intrinsics.m123810e(this.attachRate, multiItemApiDetailsHotel.attachRate) && Intrinsics.m123810e(this.noCreditCard, multiItemApiDetailsHotel.noCreditCard);
    }

    public final Boolean getAttachRate() {
        return this.attachRate;
    }

    public final String getCheckInDate() {
        return this.checkInDate;
    }

    public final String getCheckOutDate() {
        return this.checkOutDate;
    }

    public final String getHotelId() {
        return this.hotelId;
    }

    public final String getInventoryType() {
        return this.inventoryType;
    }

    public final Boolean getNoCreditCard() {
        return this.noCreditCard;
    }

    public final String getOriginTLA() {
        return this.originTLA;
    }

    public final String getRatePlanCode() {
        return this.ratePlanCode;
    }

    public final String getRoomTypeCode() {
        return this.roomTypeCode;
    }

    public final List<MultiItemApiDetailsRoom> getRooms() {
        return this.rooms;
    }

    public int hashCode() {
        String str = this.hotelId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.roomTypeCode;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ratePlanCode;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.inventoryType;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.checkInDate;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.checkOutDate;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.originTLA;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        List<MultiItemApiDetailsRoom> list = this.rooms;
        int iHashCode8 = (((iHashCode7 + (list == null ? 0 : list.hashCode())) * 31) + Boolean.hashCode(this.isPackage)) * 31;
        Boolean bool = this.attachRate;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.noCreditCard;
        return iHashCode9 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final boolean isPackage() {
        return this.isPackage;
    }

    @NotNull
    public String toString() {
        return "MultiItemApiDetailsHotel(hotelId=" + this.hotelId + ", roomTypeCode=" + this.roomTypeCode + ", ratePlanCode=" + this.ratePlanCode + ", inventoryType=" + this.inventoryType + ", checkInDate=" + this.checkInDate + ", checkOutDate=" + this.checkOutDate + ", originTLA=" + this.originTLA + ", rooms=" + this.rooms + ", isPackage=" + this.isPackage + ", attachRate=" + this.attachRate + ", noCreditCard=" + this.noCreditCard + ")";
    }

    public /* synthetic */ MultiItemApiDetailsHotel(String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, boolean z14, Boolean bool, Boolean bool2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, list, (i14 & 256) != 0 ? true : z14, (i14 & 512) != 0 ? Boolean.FALSE : bool, (i14 & 1024) != 0 ? Boolean.FALSE : bool2);
    }
}
