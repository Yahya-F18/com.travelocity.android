package com.p063eg.shareduicomponents.lodging.dynamicOffer.data;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyNaturalKey.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0006\u0010\u0014\u001a\u00020\u0003J\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006 "}, m122960d2 = {"Lcom/eg/shareduicomponents/lodging/dynamicOffer/data/PropertyRoom;", "Landroid/os/Parcelable;", "numberOfAdults", "", "childAges", "", "pets", "", "<init>", "(ILjava/util/List;Z)V", "getNumberOfAdults", "()I", "getChildAges", "()Ljava/util/List;", "getPets", "()Z", "component1", "component2", "component3", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes19.dex */
public final /* data */ class PropertyRoom implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<PropertyRoom> CREATOR = new Creator();

    @NotNull
    private final List<Integer> childAges;
    private final int numberOfAdults;
    private final boolean pets;

    /* compiled from: PropertyNaturalKey.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<PropertyRoom> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PropertyRoom createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i14 = parcel.readInt();
            int i15 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i15);
            for (int i16 = 0; i16 != i15; i16++) {
                arrayList.add(Integer.valueOf(parcel.readInt()));
            }
            return new PropertyRoom(i14, arrayList, parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PropertyRoom[] newArray(int i14) {
            return new PropertyRoom[i14];
        }
    }

    public PropertyRoom(int i14, @NotNull List<Integer> childAges, boolean z14) {
        Intrinsics.checkNotNullParameter(childAges, "childAges");
        this.numberOfAdults = i14;
        this.childAges = childAges;
        this.pets = z14;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PropertyRoom copy$default(PropertyRoom propertyRoom, int i14, List list, boolean z14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = propertyRoom.numberOfAdults;
        }
        if ((i15 & 2) != 0) {
            list = propertyRoom.childAges;
        }
        if ((i15 & 4) != 0) {
            z14 = propertyRoom.pets;
        }
        return propertyRoom.copy(i14, list, z14);
    }

    /* renamed from: component1, reason: from getter */
    public final int getNumberOfAdults() {
        return this.numberOfAdults;
    }

    @NotNull
    public final List<Integer> component2() {
        return this.childAges;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getPets() {
        return this.pets;
    }

    @NotNull
    public final PropertyRoom copy(int numberOfAdults, @NotNull List<Integer> childAges, boolean pets) {
        Intrinsics.checkNotNullParameter(childAges, "childAges");
        return new PropertyRoom(numberOfAdults, childAges, pets);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyRoom)) {
            return false;
        }
        PropertyRoom propertyRoom = (PropertyRoom) other;
        return this.numberOfAdults == propertyRoom.numberOfAdults && Intrinsics.m123810e(this.childAges, propertyRoom.childAges) && this.pets == propertyRoom.pets;
    }

    @NotNull
    public final List<Integer> getChildAges() {
        return this.childAges;
    }

    public final int getNumberOfAdults() {
        return this.numberOfAdults;
    }

    public final boolean getPets() {
        return this.pets;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.numberOfAdults) * 31) + this.childAges.hashCode()) * 31) + Boolean.hashCode(this.pets);
    }

    @NotNull
    public String toString() {
        return "PropertyRoom(numberOfAdults=" + this.numberOfAdults + ", childAges=" + this.childAges + ", pets=" + this.pets + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.numberOfAdults);
        List<Integer> list = this.childAges;
        dest.writeInt(list.size());
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            dest.writeInt(it.next().intValue());
        }
        dest.writeInt(this.pets ? 1 : 0);
    }

    public /* synthetic */ PropertyRoom(int i14, List list, boolean z14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, (i15 & 2) != 0 ? C41063f.m123527n() : list, (i15 & 4) != 0 ? false : z14);
    }
}
