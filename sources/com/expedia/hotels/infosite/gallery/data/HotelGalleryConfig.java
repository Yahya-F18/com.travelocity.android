package com.expedia.hotels.infosite.gallery.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelGalleryConfig.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0006\u0010\u001c\u001a\u00020\bJ\u0013\u0010\u001d\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\bHÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006'"}, m122960d2 = {"Lcom/expedia/hotels/infosite/gallery/data/HotelGalleryConfig;", "Landroid/os/Parcelable;", Constants.HOTEL_FILTER_HOTEL_NAME, "", "hotelStarRating", "", "roomCode", "startIndex", "", "limitToOverviewImages", "", "<init>", "(Ljava/lang/String;FLjava/lang/String;IZ)V", "getHotelName", "()Ljava/lang/String;", "getHotelStarRating", "()F", "getRoomCode", "getStartIndex", "()I", "getLimitToOverviewImages", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class HotelGalleryConfig implements Parcelable {
    public static final int $stable = 0;

    @NotNull
    public static final Parcelable.Creator<HotelGalleryConfig> CREATOR = new Creator();

    @NotNull
    private final String hotelName;
    private final float hotelStarRating;
    private final boolean limitToOverviewImages;

    @NotNull
    private final String roomCode;
    private final int startIndex;

    /* compiled from: HotelGalleryConfig.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<HotelGalleryConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final HotelGalleryConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new HotelGalleryConfig(parcel.readString(), parcel.readFloat(), parcel.readString(), parcel.readInt(), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final HotelGalleryConfig[] newArray(int i14) {
            return new HotelGalleryConfig[i14];
        }
    }

    public HotelGalleryConfig(@NotNull String hotelName, float f14, @NotNull String roomCode, int i14, boolean z14) {
        Intrinsics.checkNotNullParameter(hotelName, "hotelName");
        Intrinsics.checkNotNullParameter(roomCode, "roomCode");
        this.hotelName = hotelName;
        this.hotelStarRating = f14;
        this.roomCode = roomCode;
        this.startIndex = i14;
        this.limitToOverviewImages = z14;
    }

    public static /* synthetic */ HotelGalleryConfig copy$default(HotelGalleryConfig hotelGalleryConfig, String str, float f14, String str2, int i14, boolean z14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = hotelGalleryConfig.hotelName;
        }
        if ((i15 & 2) != 0) {
            f14 = hotelGalleryConfig.hotelStarRating;
        }
        if ((i15 & 4) != 0) {
            str2 = hotelGalleryConfig.roomCode;
        }
        if ((i15 & 8) != 0) {
            i14 = hotelGalleryConfig.startIndex;
        }
        if ((i15 & 16) != 0) {
            z14 = hotelGalleryConfig.limitToOverviewImages;
        }
        boolean z15 = z14;
        String str3 = str2;
        return hotelGalleryConfig.copy(str, f14, str3, i14, z15);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getHotelName() {
        return this.hotelName;
    }

    /* renamed from: component2, reason: from getter */
    public final float getHotelStarRating() {
        return this.hotelStarRating;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getRoomCode() {
        return this.roomCode;
    }

    /* renamed from: component4, reason: from getter */
    public final int getStartIndex() {
        return this.startIndex;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getLimitToOverviewImages() {
        return this.limitToOverviewImages;
    }

    @NotNull
    public final HotelGalleryConfig copy(@NotNull String hotelName, float hotelStarRating, @NotNull String roomCode, int startIndex, boolean limitToOverviewImages) {
        Intrinsics.checkNotNullParameter(hotelName, "hotelName");
        Intrinsics.checkNotNullParameter(roomCode, "roomCode");
        return new HotelGalleryConfig(hotelName, hotelStarRating, roomCode, startIndex, limitToOverviewImages);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HotelGalleryConfig)) {
            return false;
        }
        HotelGalleryConfig hotelGalleryConfig = (HotelGalleryConfig) other;
        return Intrinsics.m123810e(this.hotelName, hotelGalleryConfig.hotelName) && Float.compare(this.hotelStarRating, hotelGalleryConfig.hotelStarRating) == 0 && Intrinsics.m123810e(this.roomCode, hotelGalleryConfig.roomCode) && this.startIndex == hotelGalleryConfig.startIndex && this.limitToOverviewImages == hotelGalleryConfig.limitToOverviewImages;
    }

    @NotNull
    public final String getHotelName() {
        return this.hotelName;
    }

    public final float getHotelStarRating() {
        return this.hotelStarRating;
    }

    public final boolean getLimitToOverviewImages() {
        return this.limitToOverviewImages;
    }

    @NotNull
    public final String getRoomCode() {
        return this.roomCode;
    }

    public final int getStartIndex() {
        return this.startIndex;
    }

    public int hashCode() {
        return (((((((this.hotelName.hashCode() * 31) + Float.hashCode(this.hotelStarRating)) * 31) + this.roomCode.hashCode()) * 31) + Integer.hashCode(this.startIndex)) * 31) + Boolean.hashCode(this.limitToOverviewImages);
    }

    @NotNull
    public String toString() {
        return "HotelGalleryConfig(hotelName=" + this.hotelName + ", hotelStarRating=" + this.hotelStarRating + ", roomCode=" + this.roomCode + ", startIndex=" + this.startIndex + ", limitToOverviewImages=" + this.limitToOverviewImages + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.hotelName);
        dest.writeFloat(this.hotelStarRating);
        dest.writeString(this.roomCode);
        dest.writeInt(this.startIndex);
        dest.writeInt(this.limitToOverviewImages ? 1 : 0);
    }

    public /* synthetic */ HotelGalleryConfig(String str, float f14, String str2, int i14, boolean z14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, f14, str2, i14, (i15 & 16) != 0 ? true : z14);
    }
}
