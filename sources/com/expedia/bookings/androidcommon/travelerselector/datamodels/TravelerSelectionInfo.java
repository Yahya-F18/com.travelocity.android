package com.expedia.bookings.androidcommon.travelerselector.datamodels;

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

/* compiled from: TravelerSelectorInfo.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J/\u0010\u0016\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0006\u0010\u0017\u001a\u00020\u0018J\u0013\u0010\u0019\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0018HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0018R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectionInfo;", "Landroid/os/Parcelable;", ShareLogConstants.ROOMS, "", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/Room;", "isInfantInSeat", "", "pets", "<init>", "(Ljava/util/List;ZZ)V", "getRooms", "()Ljava/util/List;", "setRooms", "(Ljava/util/List;)V", "()Z", "setInfantInSeat", "(Z)V", "getPets", "setPets", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TravelerSelectionInfo implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<TravelerSelectionInfo> CREATOR = new Creator();
    private boolean isInfantInSeat;
    private boolean pets;
    private List<Room> rooms;

    /* compiled from: TravelerSelectorInfo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<TravelerSelectionInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TravelerSelectionInfo createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i14 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i14);
                for (int i15 = 0; i15 != i14; i15++) {
                    arrayList2.add(Room.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new TravelerSelectionInfo(arrayList, parcel.readInt() != 0, parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TravelerSelectionInfo[] newArray(int i14) {
            return new TravelerSelectionInfo[i14];
        }
    }

    public TravelerSelectionInfo() {
        this(null, false, false, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TravelerSelectionInfo copy$default(TravelerSelectionInfo travelerSelectionInfo, List list, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = travelerSelectionInfo.rooms;
        }
        if ((i14 & 2) != 0) {
            z14 = travelerSelectionInfo.isInfantInSeat;
        }
        if ((i14 & 4) != 0) {
            z15 = travelerSelectionInfo.pets;
        }
        return travelerSelectionInfo.copy(list, z14, z15);
    }

    public final List<Room> component1() {
        return this.rooms;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsInfantInSeat() {
        return this.isInfantInSeat;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getPets() {
        return this.pets;
    }

    @NotNull
    public final TravelerSelectionInfo copy(List<Room> rooms, boolean isInfantInSeat, boolean pets) {
        return new TravelerSelectionInfo(rooms, isInfantInSeat, pets);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelerSelectionInfo)) {
            return false;
        }
        TravelerSelectionInfo travelerSelectionInfo = (TravelerSelectionInfo) other;
        return Intrinsics.m123810e(this.rooms, travelerSelectionInfo.rooms) && this.isInfantInSeat == travelerSelectionInfo.isInfantInSeat && this.pets == travelerSelectionInfo.pets;
    }

    public final boolean getPets() {
        return this.pets;
    }

    public final List<Room> getRooms() {
        return this.rooms;
    }

    public int hashCode() {
        List<Room> list = this.rooms;
        return ((((list == null ? 0 : list.hashCode()) * 31) + Boolean.hashCode(this.isInfantInSeat)) * 31) + Boolean.hashCode(this.pets);
    }

    public final boolean isInfantInSeat() {
        return this.isInfantInSeat;
    }

    public final void setInfantInSeat(boolean z14) {
        this.isInfantInSeat = z14;
    }

    public final void setPets(boolean z14) {
        this.pets = z14;
    }

    public final void setRooms(List<Room> list) {
        this.rooms = list;
    }

    @NotNull
    public String toString() {
        return "TravelerSelectionInfo(rooms=" + this.rooms + ", isInfantInSeat=" + this.isInfantInSeat + ", pets=" + this.pets + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<Room> list = this.rooms;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<Room> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        dest.writeInt(this.isInfantInSeat ? 1 : 0);
        dest.writeInt(this.pets ? 1 : 0);
    }

    public TravelerSelectionInfo(List<Room> list, boolean z14, boolean z15) {
        this.rooms = list;
        this.isInfantInSeat = z14;
        this.pets = z15;
    }

    public /* synthetic */ TravelerSelectionInfo(List list, boolean z14, boolean z15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : list, (i14 & 2) != 0 ? false : z14, (i14 & 4) != 0 ? false : z15);
    }
}
