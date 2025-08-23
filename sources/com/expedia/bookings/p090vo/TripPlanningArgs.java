package com.expedia.bookings.p090vo;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripPlanningArgs.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J=\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u0016\u001a\u00020\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0017HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/vo/TripPlanningArgs;", "Landroid/os/Parcelable;", "gaiaId", "", "startDate", "endDate", "tripName", "regionType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGaiaId", "()Ljava/lang/String;", "getStartDate", "getEndDate", "getTripName", "getRegionType", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class TripPlanningArgs implements Parcelable {
    public static final int $stable = 0;

    @NotNull
    public static final Parcelable.Creator<TripPlanningArgs> CREATOR = new Creator();

    @NotNull
    private final String endDate;

    @NotNull
    private final String gaiaId;
    private final String regionType;

    @NotNull
    private final String startDate;

    @NotNull
    private final String tripName;

    /* compiled from: TripPlanningArgs.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<TripPlanningArgs> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TripPlanningArgs createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TripPlanningArgs(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TripPlanningArgs[] newArray(int i14) {
            return new TripPlanningArgs[i14];
        }
    }

    public TripPlanningArgs(@NotNull String gaiaId, @NotNull String startDate, @NotNull String endDate, @NotNull String tripName, String str) {
        Intrinsics.checkNotNullParameter(gaiaId, "gaiaId");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(tripName, "tripName");
        this.gaiaId = gaiaId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.tripName = tripName;
        this.regionType = str;
    }

    public static /* synthetic */ TripPlanningArgs copy$default(TripPlanningArgs tripPlanningArgs, String str, String str2, String str3, String str4, String str5, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = tripPlanningArgs.gaiaId;
        }
        if ((i14 & 2) != 0) {
            str2 = tripPlanningArgs.startDate;
        }
        if ((i14 & 4) != 0) {
            str3 = tripPlanningArgs.endDate;
        }
        if ((i14 & 8) != 0) {
            str4 = tripPlanningArgs.tripName;
        }
        if ((i14 & 16) != 0) {
            str5 = tripPlanningArgs.regionType;
        }
        String str6 = str5;
        String str7 = str3;
        return tripPlanningArgs.copy(str, str2, str7, str4, str6);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getGaiaId() {
        return this.gaiaId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getStartDate() {
        return this.startDate;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getEndDate() {
        return this.endDate;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getTripName() {
        return this.tripName;
    }

    /* renamed from: component5, reason: from getter */
    public final String getRegionType() {
        return this.regionType;
    }

    @NotNull
    public final TripPlanningArgs copy(@NotNull String gaiaId, @NotNull String startDate, @NotNull String endDate, @NotNull String tripName, String regionType) {
        Intrinsics.checkNotNullParameter(gaiaId, "gaiaId");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(tripName, "tripName");
        return new TripPlanningArgs(gaiaId, startDate, endDate, tripName, regionType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripPlanningArgs)) {
            return false;
        }
        TripPlanningArgs tripPlanningArgs = (TripPlanningArgs) other;
        return Intrinsics.m123810e(this.gaiaId, tripPlanningArgs.gaiaId) && Intrinsics.m123810e(this.startDate, tripPlanningArgs.startDate) && Intrinsics.m123810e(this.endDate, tripPlanningArgs.endDate) && Intrinsics.m123810e(this.tripName, tripPlanningArgs.tripName) && Intrinsics.m123810e(this.regionType, tripPlanningArgs.regionType);
    }

    @NotNull
    public final String getEndDate() {
        return this.endDate;
    }

    @NotNull
    public final String getGaiaId() {
        return this.gaiaId;
    }

    public final String getRegionType() {
        return this.regionType;
    }

    @NotNull
    public final String getStartDate() {
        return this.startDate;
    }

    @NotNull
    public final String getTripName() {
        return this.tripName;
    }

    public int hashCode() {
        int iHashCode = ((((((this.gaiaId.hashCode() * 31) + this.startDate.hashCode()) * 31) + this.endDate.hashCode()) * 31) + this.tripName.hashCode()) * 31;
        String str = this.regionType;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "TripPlanningArgs(gaiaId=" + this.gaiaId + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ", tripName=" + this.tripName + ", regionType=" + this.regionType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.gaiaId);
        dest.writeString(this.startDate);
        dest.writeString(this.endDate);
        dest.writeString(this.tripName);
        dest.writeString(this.regionType);
    }
}
