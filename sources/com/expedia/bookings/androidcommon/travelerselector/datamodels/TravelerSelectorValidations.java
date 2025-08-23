package com.expedia.bookings.androidcommon.travelerselector.datamodels;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelerSelectorConfig.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0013\u001a\u00020\u0003J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectorValidations;", "Landroid/os/Parcelable;", "maxRooms", "", "maxGuests", "youthAgeLowerLimit", "youthAgeUpperLimit", "<init>", "(IIII)V", "getMaxRooms", "()I", "getMaxGuests", "getYouthAgeLowerLimit", "getYouthAgeUpperLimit", "component1", "component2", "component3", "component4", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TravelerSelectorValidations implements Parcelable {
    public static final int $stable = 0;

    @NotNull
    public static final Parcelable.Creator<TravelerSelectorValidations> CREATOR = new Creator();
    private final int maxGuests;
    private final int maxRooms;
    private final int youthAgeLowerLimit;
    private final int youthAgeUpperLimit;

    /* compiled from: TravelerSelectorConfig.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<TravelerSelectorValidations> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TravelerSelectorValidations createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TravelerSelectorValidations(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TravelerSelectorValidations[] newArray(int i14) {
            return new TravelerSelectorValidations[i14];
        }
    }

    public TravelerSelectorValidations() {
        this(0, 0, 0, 0, 15, null);
    }

    public static /* synthetic */ TravelerSelectorValidations copy$default(TravelerSelectorValidations travelerSelectorValidations, int i14, int i15, int i16, int i17, int i18, Object obj) {
        if ((i18 & 1) != 0) {
            i14 = travelerSelectorValidations.maxRooms;
        }
        if ((i18 & 2) != 0) {
            i15 = travelerSelectorValidations.maxGuests;
        }
        if ((i18 & 4) != 0) {
            i16 = travelerSelectorValidations.youthAgeLowerLimit;
        }
        if ((i18 & 8) != 0) {
            i17 = travelerSelectorValidations.youthAgeUpperLimit;
        }
        return travelerSelectorValidations.copy(i14, i15, i16, i17);
    }

    /* renamed from: component1, reason: from getter */
    public final int getMaxRooms() {
        return this.maxRooms;
    }

    /* renamed from: component2, reason: from getter */
    public final int getMaxGuests() {
        return this.maxGuests;
    }

    /* renamed from: component3, reason: from getter */
    public final int getYouthAgeLowerLimit() {
        return this.youthAgeLowerLimit;
    }

    /* renamed from: component4, reason: from getter */
    public final int getYouthAgeUpperLimit() {
        return this.youthAgeUpperLimit;
    }

    @NotNull
    public final TravelerSelectorValidations copy(int maxRooms, int maxGuests, int youthAgeLowerLimit, int youthAgeUpperLimit) {
        return new TravelerSelectorValidations(maxRooms, maxGuests, youthAgeLowerLimit, youthAgeUpperLimit);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelerSelectorValidations)) {
            return false;
        }
        TravelerSelectorValidations travelerSelectorValidations = (TravelerSelectorValidations) other;
        return this.maxRooms == travelerSelectorValidations.maxRooms && this.maxGuests == travelerSelectorValidations.maxGuests && this.youthAgeLowerLimit == travelerSelectorValidations.youthAgeLowerLimit && this.youthAgeUpperLimit == travelerSelectorValidations.youthAgeUpperLimit;
    }

    public final int getMaxGuests() {
        return this.maxGuests;
    }

    public final int getMaxRooms() {
        return this.maxRooms;
    }

    public final int getYouthAgeLowerLimit() {
        return this.youthAgeLowerLimit;
    }

    public final int getYouthAgeUpperLimit() {
        return this.youthAgeUpperLimit;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.maxRooms) * 31) + Integer.hashCode(this.maxGuests)) * 31) + Integer.hashCode(this.youthAgeLowerLimit)) * 31) + Integer.hashCode(this.youthAgeUpperLimit);
    }

    @NotNull
    public String toString() {
        return "TravelerSelectorValidations(maxRooms=" + this.maxRooms + ", maxGuests=" + this.maxGuests + ", youthAgeLowerLimit=" + this.youthAgeLowerLimit + ", youthAgeUpperLimit=" + this.youthAgeUpperLimit + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.maxRooms);
        dest.writeInt(this.maxGuests);
        dest.writeInt(this.youthAgeLowerLimit);
        dest.writeInt(this.youthAgeUpperLimit);
    }

    public TravelerSelectorValidations(int i14, int i15, int i16, int i17) {
        this.maxRooms = i14;
        this.maxGuests = i15;
        this.youthAgeLowerLimit = i16;
        this.youthAgeUpperLimit = i17;
    }

    public /* synthetic */ TravelerSelectorValidations(int i14, int i15, int i16, int i17, int i18, DefaultConstructorMarker defaultConstructorMarker) {
        this((i18 & 1) != 0 ? 1 : i14, (i18 & 2) != 0 ? Integer.MAX_VALUE : i15, (i18 & 4) != 0 ? Integer.MAX_VALUE : i16, (i18 & 8) != 0 ? Integer.MAX_VALUE : i17);
    }
}
