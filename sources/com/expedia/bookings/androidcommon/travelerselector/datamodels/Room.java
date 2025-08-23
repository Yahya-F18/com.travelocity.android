package com.expedia.bookings.androidcommon.travelerselector.datamodels;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelerSelectorInfo.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u0015\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0006\u0010\u0016\u001a\u00020\u000bJ\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u000bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u000bR \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006R\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00038F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00038F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\b¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/Room;", "Landroid/os/Parcelable;", "travelersInfo", "", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/StepData;", "<init>", "(Ljava/util/List;)V", "getTravelersInfo", "()Ljava/util/List;", "setTravelersInfo", "totalTravelersInRoom", "", "getTotalTravelersInRoom", "()I", "adultsCount", "getAdultsCount", "childrenAges", "getChildrenAges", "infantAges", "getInfantAges", "component1", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final /* data */ class Room implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<Room> CREATOR = new Creator();

    @NotNull
    private List<StepData> travelersInfo;

    /* compiled from: TravelerSelectorInfo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<Room> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Room createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i14 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i14);
            for (int i15 = 0; i15 != i14; i15++) {
                arrayList.add(StepData.CREATOR.createFromParcel(parcel));
            }
            return new Room(arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Room[] newArray(int i14) {
            return new Room[i14];
        }
    }

    public Room(@NotNull List<StepData> travelersInfo) {
        Intrinsics.checkNotNullParameter(travelersInfo, "travelersInfo");
        this.travelersInfo = travelersInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Room copy$default(Room room, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = room.travelersInfo;
        }
        return room.copy(list);
    }

    @NotNull
    public final List<StepData> component1() {
        return this.travelersInfo;
    }

    @NotNull
    public final Room copy(@NotNull List<StepData> travelersInfo) {
        Intrinsics.checkNotNullParameter(travelersInfo, "travelersInfo");
        return new Room(travelersInfo);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Room) && Intrinsics.m123810e(this.travelersInfo, ((Room) other).travelersInfo);
    }

    public final int getAdultsCount() {
        Object next;
        Iterator<T> it = this.travelersInfo.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((StepData) next).getTravelerType() == TravelerType.ADULT) {
                break;
            }
        }
        StepData stepData = (StepData) next;
        if (stepData != null) {
            return stepData.getTravelerCount();
        }
        return 0;
    }

    @NotNull
    public final List<Integer> getChildrenAges() {
        Object next;
        List<Integer> travelerAges;
        Iterator<T> it = this.travelersInfo.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((StepData) next).getTravelerType() == TravelerType.CHILD) {
                break;
            }
        }
        StepData stepData = (StepData) next;
        return (stepData == null || (travelerAges = stepData.getTravelerAges()) == null) ? C41063f.m123527n() : travelerAges;
    }

    @NotNull
    public final List<Integer> getInfantAges() {
        Object next;
        List<Integer> travelerAges;
        Iterator<T> it = this.travelersInfo.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((StepData) next).getTravelerType() == TravelerType.INFANT) {
                break;
            }
        }
        StepData stepData = (StepData) next;
        return (stepData == null || (travelerAges = stepData.getTravelerAges()) == null) ? C41063f.m123527n() : travelerAges;
    }

    public final int getTotalTravelersInRoom() {
        Iterator<T> it = this.travelersInfo.iterator();
        int travelerCount = 0;
        while (it.hasNext()) {
            travelerCount += ((StepData) it.next()).getTravelerCount();
        }
        return travelerCount;
    }

    @NotNull
    public final List<StepData> getTravelersInfo() {
        return this.travelersInfo;
    }

    public int hashCode() {
        return this.travelersInfo.hashCode();
    }

    public final void setTravelersInfo(@NotNull List<StepData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.travelersInfo = list;
    }

    @NotNull
    public String toString() {
        return "Room(travelersInfo=" + this.travelersInfo + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<StepData> list = this.travelersInfo;
        dest.writeInt(list.size());
        Iterator<StepData> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }
}
