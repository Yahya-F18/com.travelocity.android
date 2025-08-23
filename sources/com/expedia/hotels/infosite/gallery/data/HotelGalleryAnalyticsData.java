package com.expedia.hotels.infosite.gallery.data;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelGalleryAnalyticsData.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0014J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003JB\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0006\u0010\u001e\u001a\u00020\tJ\u0013\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\tHÖ\u0001J\t\u0010#\u001a\u00020\u0007HÖ\u0001J\u0016\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010¨\u0006)"}, m122960d2 = {"Lcom/expedia/hotels/infosite/gallery/data/HotelGalleryAnalyticsData;", "Landroid/os/Parcelable;", "creationTime", "", "fromPackages", "", "hotelId", "", "galleryScrollDepth", "", "fromRoomDetails", "<init>", "(JZLjava/lang/String;Ljava/lang/Integer;Z)V", "getCreationTime", "()J", "getFromPackages", "()Z", "getHotelId", "()Ljava/lang/String;", "getGalleryScrollDepth", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFromRoomDetails", "component1", "component2", "component3", "component4", "component5", "copy", "(JZLjava/lang/String;Ljava/lang/Integer;Z)Lcom/expedia/hotels/infosite/gallery/data/HotelGalleryAnalyticsData;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class HotelGalleryAnalyticsData implements Parcelable {
    public static final int $stable = 0;

    @NotNull
    public static final Parcelable.Creator<HotelGalleryAnalyticsData> CREATOR = new Creator();
    private final long creationTime;
    private final boolean fromPackages;
    private final boolean fromRoomDetails;
    private final Integer galleryScrollDepth;

    @NotNull
    private final String hotelId;

    /* compiled from: HotelGalleryAnalyticsData.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<HotelGalleryAnalyticsData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final HotelGalleryAnalyticsData createFromParcel(Parcel parcel) {
            boolean z14;
            boolean z15;
            Integer num;
            boolean z16;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            long j14 = parcel.readLong();
            boolean z17 = false;
            if (parcel.readInt() != 0) {
                z14 = false;
                z17 = true;
                z15 = true;
            } else {
                z14 = false;
                z15 = true;
            }
            String string = parcel.readString();
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() != 0) {
                Integer num2 = numValueOf;
                z16 = z15;
                num = num2;
            } else {
                num = numValueOf;
                z16 = z14;
            }
            return new HotelGalleryAnalyticsData(j14, z17, string, num, z16);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final HotelGalleryAnalyticsData[] newArray(int i14) {
            return new HotelGalleryAnalyticsData[i14];
        }
    }

    public HotelGalleryAnalyticsData(long j14, boolean z14, @NotNull String hotelId, Integer num, boolean z15) {
        Intrinsics.checkNotNullParameter(hotelId, "hotelId");
        this.creationTime = j14;
        this.fromPackages = z14;
        this.hotelId = hotelId;
        this.galleryScrollDepth = num;
        this.fromRoomDetails = z15;
    }

    public static /* synthetic */ HotelGalleryAnalyticsData copy$default(HotelGalleryAnalyticsData hotelGalleryAnalyticsData, long j14, boolean z14, String str, Integer num, boolean z15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            j14 = hotelGalleryAnalyticsData.creationTime;
        }
        long j15 = j14;
        if ((i14 & 2) != 0) {
            z14 = hotelGalleryAnalyticsData.fromPackages;
        }
        boolean z16 = z14;
        if ((i14 & 4) != 0) {
            str = hotelGalleryAnalyticsData.hotelId;
        }
        String str2 = str;
        if ((i14 & 8) != 0) {
            num = hotelGalleryAnalyticsData.galleryScrollDepth;
        }
        Integer num2 = num;
        if ((i14 & 16) != 0) {
            z15 = hotelGalleryAnalyticsData.fromRoomDetails;
        }
        return hotelGalleryAnalyticsData.copy(j15, z16, str2, num2, z15);
    }

    /* renamed from: component1, reason: from getter */
    public final long getCreationTime() {
        return this.creationTime;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getFromPackages() {
        return this.fromPackages;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getHotelId() {
        return this.hotelId;
    }

    /* renamed from: component4, reason: from getter */
    public final Integer getGalleryScrollDepth() {
        return this.galleryScrollDepth;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getFromRoomDetails() {
        return this.fromRoomDetails;
    }

    @NotNull
    public final HotelGalleryAnalyticsData copy(long creationTime, boolean fromPackages, @NotNull String hotelId, Integer galleryScrollDepth, boolean fromRoomDetails) {
        Intrinsics.checkNotNullParameter(hotelId, "hotelId");
        return new HotelGalleryAnalyticsData(creationTime, fromPackages, hotelId, galleryScrollDepth, fromRoomDetails);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HotelGalleryAnalyticsData)) {
            return false;
        }
        HotelGalleryAnalyticsData hotelGalleryAnalyticsData = (HotelGalleryAnalyticsData) other;
        return this.creationTime == hotelGalleryAnalyticsData.creationTime && this.fromPackages == hotelGalleryAnalyticsData.fromPackages && Intrinsics.m123810e(this.hotelId, hotelGalleryAnalyticsData.hotelId) && Intrinsics.m123810e(this.galleryScrollDepth, hotelGalleryAnalyticsData.galleryScrollDepth) && this.fromRoomDetails == hotelGalleryAnalyticsData.fromRoomDetails;
    }

    public final long getCreationTime() {
        return this.creationTime;
    }

    public final boolean getFromPackages() {
        return this.fromPackages;
    }

    public final boolean getFromRoomDetails() {
        return this.fromRoomDetails;
    }

    public final Integer getGalleryScrollDepth() {
        return this.galleryScrollDepth;
    }

    @NotNull
    public final String getHotelId() {
        return this.hotelId;
    }

    public int hashCode() {
        int iHashCode = ((((Long.hashCode(this.creationTime) * 31) + Boolean.hashCode(this.fromPackages)) * 31) + this.hotelId.hashCode()) * 31;
        Integer num = this.galleryScrollDepth;
        return ((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Boolean.hashCode(this.fromRoomDetails);
    }

    @NotNull
    public String toString() {
        return "HotelGalleryAnalyticsData(creationTime=" + this.creationTime + ", fromPackages=" + this.fromPackages + ", hotelId=" + this.hotelId + ", galleryScrollDepth=" + this.galleryScrollDepth + ", fromRoomDetails=" + this.fromRoomDetails + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.creationTime);
        dest.writeInt(this.fromPackages ? 1 : 0);
        dest.writeString(this.hotelId);
        Integer num = this.galleryScrollDepth;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
        dest.writeInt(this.fromRoomDetails ? 1 : 0);
    }
}
