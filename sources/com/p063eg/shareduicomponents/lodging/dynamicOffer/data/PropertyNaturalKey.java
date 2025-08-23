package com.p063eg.shareduicomponents.lodging.dynamicOffer.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.bookings.growth.utils.ShareLogConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyNaturalKey.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010*\u001a\u00020\nHÆ\u0003J\t\u0010+\u001a\u00020\nHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u009b\u0001\u00101\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u00102\u001a\u000203J\u0013\u00104\u001a\u00020\n2\b\u00105\u001a\u0004\u0018\u000106HÖ\u0003J\t\u00107\u001a\u000203HÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001J\u0016\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u000203R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016¨\u0006>"}, m122960d2 = {"Lcom/eg/shareduicomponents/lodging/dynamicOffer/data/PropertyNaturalKey;", "Landroid/os/Parcelable;", "businessModelType", "", "checkIn", "Lcom/eg/shareduicomponents/lodging/dynamicOffer/data/PropertyDate;", "checkOut", "id", "inventoryType", "noCreditCard", "", "petsIncluded", "ratePlanId", "ratePlanType", ShareLogConstants.ROOMS, "", "Lcom/eg/shareduicomponents/lodging/dynamicOffer/data/PropertyRoom;", "roomTypeId", "shoppingPath", "<init>", "(Ljava/lang/String;Lcom/eg/shareduicomponents/lodging/dynamicOffer/data/PropertyDate;Lcom/eg/shareduicomponents/lodging/dynamicOffer/data/PropertyDate;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getBusinessModelType", "()Ljava/lang/String;", "getCheckIn", "()Lcom/eg/shareduicomponents/lodging/dynamicOffer/data/PropertyDate;", "getCheckOut", "getId", "getInventoryType", "getNoCreditCard", "()Z", "getPetsIncluded", "getRatePlanId", "getRatePlanType", "getRooms", "()Ljava/util/List;", "getRoomTypeId", "getShoppingPath", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes19.dex */
public final /* data */ class PropertyNaturalKey implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<PropertyNaturalKey> CREATOR = new Creator();
    private final String businessModelType;
    private final PropertyDate checkIn;
    private final PropertyDate checkOut;
    private final String id;
    private final String inventoryType;
    private final boolean noCreditCard;
    private final boolean petsIncluded;
    private final String ratePlanId;
    private final String ratePlanType;
    private final String roomTypeId;
    private final List<PropertyRoom> rooms;
    private final String shoppingPath;

    /* compiled from: PropertyNaturalKey.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<PropertyNaturalKey> {
        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Parcelable.Creator
        public final PropertyNaturalKey createFromParcel(Parcel parcel) {
            int i14;
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            PropertyDate propertyDateCreateFromParcel = parcel.readInt() == 0 ? null : PropertyDate.CREATOR.createFromParcel(parcel);
            PropertyDate propertyDateCreateFromParcel2 = parcel.readInt() == 0 ? null : PropertyDate.CREATOR.createFromParcel(parcel);
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            boolean z14 = false;
            if (parcel.readInt() != 0) {
                i14 = 0;
                z14 = true;
            } else {
                i14 = 0;
            }
            boolean z15 = parcel.readInt() == 0 ? i14 : 1;
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i15 = parcel.readInt();
                arrayList = new ArrayList(i15);
                while (i14 != i15) {
                    arrayList.add(PropertyRoom.CREATOR.createFromParcel(parcel));
                    i14++;
                }
            }
            return new PropertyNaturalKey(string, propertyDateCreateFromParcel, propertyDateCreateFromParcel2, string2, string3, z14, z15, string4, string5, arrayList, parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PropertyNaturalKey[] newArray(int i14) {
            return new PropertyNaturalKey[i14];
        }
    }

    public PropertyNaturalKey(String str, PropertyDate propertyDate, PropertyDate propertyDate2, String str2, String str3, boolean z14, boolean z15, String str4, String str5, List<PropertyRoom> list, String str6, String str7) {
        this.businessModelType = str;
        this.checkIn = propertyDate;
        this.checkOut = propertyDate2;
        this.id = str2;
        this.inventoryType = str3;
        this.noCreditCard = z14;
        this.petsIncluded = z15;
        this.ratePlanId = str4;
        this.ratePlanType = str5;
        this.rooms = list;
        this.roomTypeId = str6;
        this.shoppingPath = str7;
    }

    public static /* synthetic */ PropertyNaturalKey copy$default(PropertyNaturalKey propertyNaturalKey, String str, PropertyDate propertyDate, PropertyDate propertyDate2, String str2, String str3, boolean z14, boolean z15, String str4, String str5, List list, String str6, String str7, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = propertyNaturalKey.businessModelType;
        }
        if ((i14 & 2) != 0) {
            propertyDate = propertyNaturalKey.checkIn;
        }
        if ((i14 & 4) != 0) {
            propertyDate2 = propertyNaturalKey.checkOut;
        }
        if ((i14 & 8) != 0) {
            str2 = propertyNaturalKey.id;
        }
        if ((i14 & 16) != 0) {
            str3 = propertyNaturalKey.inventoryType;
        }
        if ((i14 & 32) != 0) {
            z14 = propertyNaturalKey.noCreditCard;
        }
        if ((i14 & 64) != 0) {
            z15 = propertyNaturalKey.petsIncluded;
        }
        if ((i14 & 128) != 0) {
            str4 = propertyNaturalKey.ratePlanId;
        }
        if ((i14 & 256) != 0) {
            str5 = propertyNaturalKey.ratePlanType;
        }
        if ((i14 & 512) != 0) {
            list = propertyNaturalKey.rooms;
        }
        if ((i14 & 1024) != 0) {
            str6 = propertyNaturalKey.roomTypeId;
        }
        if ((i14 & 2048) != 0) {
            str7 = propertyNaturalKey.shoppingPath;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        List list2 = list;
        boolean z16 = z15;
        String str11 = str4;
        String str12 = str3;
        boolean z17 = z14;
        return propertyNaturalKey.copy(str, propertyDate, propertyDate2, str2, str12, z17, z16, str11, str10, list2, str8, str9);
    }

    /* renamed from: component1, reason: from getter */
    public final String getBusinessModelType() {
        return this.businessModelType;
    }

    public final List<PropertyRoom> component10() {
        return this.rooms;
    }

    /* renamed from: component11, reason: from getter */
    public final String getRoomTypeId() {
        return this.roomTypeId;
    }

    /* renamed from: component12, reason: from getter */
    public final String getShoppingPath() {
        return this.shoppingPath;
    }

    /* renamed from: component2, reason: from getter */
    public final PropertyDate getCheckIn() {
        return this.checkIn;
    }

    /* renamed from: component3, reason: from getter */
    public final PropertyDate getCheckOut() {
        return this.checkOut;
    }

    /* renamed from: component4, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component5, reason: from getter */
    public final String getInventoryType() {
        return this.inventoryType;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getNoCreditCard() {
        return this.noCreditCard;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getPetsIncluded() {
        return this.petsIncluded;
    }

    /* renamed from: component8, reason: from getter */
    public final String getRatePlanId() {
        return this.ratePlanId;
    }

    /* renamed from: component9, reason: from getter */
    public final String getRatePlanType() {
        return this.ratePlanType;
    }

    @NotNull
    public final PropertyNaturalKey copy(String businessModelType, PropertyDate checkIn, PropertyDate checkOut, String id4, String inventoryType, boolean noCreditCard, boolean petsIncluded, String ratePlanId, String ratePlanType, List<PropertyRoom> rooms, String roomTypeId, String shoppingPath) {
        return new PropertyNaturalKey(businessModelType, checkIn, checkOut, id4, inventoryType, noCreditCard, petsIncluded, ratePlanId, ratePlanType, rooms, roomTypeId, shoppingPath);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyNaturalKey)) {
            return false;
        }
        PropertyNaturalKey propertyNaturalKey = (PropertyNaturalKey) other;
        return Intrinsics.m123810e(this.businessModelType, propertyNaturalKey.businessModelType) && Intrinsics.m123810e(this.checkIn, propertyNaturalKey.checkIn) && Intrinsics.m123810e(this.checkOut, propertyNaturalKey.checkOut) && Intrinsics.m123810e(this.id, propertyNaturalKey.id) && Intrinsics.m123810e(this.inventoryType, propertyNaturalKey.inventoryType) && this.noCreditCard == propertyNaturalKey.noCreditCard && this.petsIncluded == propertyNaturalKey.petsIncluded && Intrinsics.m123810e(this.ratePlanId, propertyNaturalKey.ratePlanId) && Intrinsics.m123810e(this.ratePlanType, propertyNaturalKey.ratePlanType) && Intrinsics.m123810e(this.rooms, propertyNaturalKey.rooms) && Intrinsics.m123810e(this.roomTypeId, propertyNaturalKey.roomTypeId) && Intrinsics.m123810e(this.shoppingPath, propertyNaturalKey.shoppingPath);
    }

    public final String getBusinessModelType() {
        return this.businessModelType;
    }

    public final PropertyDate getCheckIn() {
        return this.checkIn;
    }

    public final PropertyDate getCheckOut() {
        return this.checkOut;
    }

    public final String getId() {
        return this.id;
    }

    public final String getInventoryType() {
        return this.inventoryType;
    }

    public final boolean getNoCreditCard() {
        return this.noCreditCard;
    }

    public final boolean getPetsIncluded() {
        return this.petsIncluded;
    }

    public final String getRatePlanId() {
        return this.ratePlanId;
    }

    public final String getRatePlanType() {
        return this.ratePlanType;
    }

    public final String getRoomTypeId() {
        return this.roomTypeId;
    }

    public final List<PropertyRoom> getRooms() {
        return this.rooms;
    }

    public final String getShoppingPath() {
        return this.shoppingPath;
    }

    public int hashCode() {
        String str = this.businessModelType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        PropertyDate propertyDate = this.checkIn;
        int iHashCode2 = (iHashCode + (propertyDate == null ? 0 : propertyDate.hashCode())) * 31;
        PropertyDate propertyDate2 = this.checkOut;
        int iHashCode3 = (iHashCode2 + (propertyDate2 == null ? 0 : propertyDate2.hashCode())) * 31;
        String str2 = this.id;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.inventoryType;
        int iHashCode5 = (((((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + Boolean.hashCode(this.noCreditCard)) * 31) + Boolean.hashCode(this.petsIncluded)) * 31;
        String str4 = this.ratePlanId;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.ratePlanType;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<PropertyRoom> list = this.rooms;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        String str6 = this.roomTypeId;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.shoppingPath;
        return iHashCode9 + (str7 != null ? str7.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PropertyNaturalKey(businessModelType=" + this.businessModelType + ", checkIn=" + this.checkIn + ", checkOut=" + this.checkOut + ", id=" + this.id + ", inventoryType=" + this.inventoryType + ", noCreditCard=" + this.noCreditCard + ", petsIncluded=" + this.petsIncluded + ", ratePlanId=" + this.ratePlanId + ", ratePlanType=" + this.ratePlanType + ", rooms=" + this.rooms + ", roomTypeId=" + this.roomTypeId + ", shoppingPath=" + this.shoppingPath + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.businessModelType);
        PropertyDate propertyDate = this.checkIn;
        if (propertyDate == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            propertyDate.writeToParcel(dest, flags);
        }
        PropertyDate propertyDate2 = this.checkOut;
        if (propertyDate2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            propertyDate2.writeToParcel(dest, flags);
        }
        dest.writeString(this.id);
        dest.writeString(this.inventoryType);
        dest.writeInt(this.noCreditCard ? 1 : 0);
        dest.writeInt(this.petsIncluded ? 1 : 0);
        dest.writeString(this.ratePlanId);
        dest.writeString(this.ratePlanType);
        List<PropertyRoom> list = this.rooms;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<PropertyRoom> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.roomTypeId);
        dest.writeString(this.shoppingPath);
    }

    public /* synthetic */ PropertyNaturalKey(String str, PropertyDate propertyDate, PropertyDate propertyDate2, String str2, String str3, boolean z14, boolean z15, String str4, String str5, List list, String str6, String str7, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, propertyDate, propertyDate2, str2, str3, (i14 & 32) != 0 ? false : z14, (i14 & 64) != 0 ? false : z15, str4, str5, list, str6, str7);
    }
}
