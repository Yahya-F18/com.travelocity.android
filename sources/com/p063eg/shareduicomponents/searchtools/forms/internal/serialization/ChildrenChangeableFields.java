package com.p063eg.shareduicomponents.searchtools.forms.internal.serialization;

import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ChildrenChangeableFields.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0081\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0012J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0012R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Lcom/eg/shareduicomponents/searchtools/forms/internal/serialization/ChildrenChangeableFields;", "Landroid/os/Parcelable;", "", "min", "max", "countValue", "", "Lcom/eg/shareduicomponents/searchtools/forms/internal/serialization/Age;", "ages", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;ILjava/util/List;)V", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "I", "b", "g", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class ChildrenChangeableFields implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ChildrenChangeableFields> CREATOR = new C9462a();

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Integer min;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Integer max;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int countValue;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Age> ages;

    /* compiled from: ChildrenChangeableFields.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.searchtools.forms.internal.serialization.ChildrenChangeableFields$a */
    public static final class C9462a implements Parcelable.Creator<ChildrenChangeableFields> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ChildrenChangeableFields createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Integer numValueOf2 = parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null;
            int i14 = parcel.readInt();
            int i15 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i15);
            for (int i16 = 0; i16 != i15; i16++) {
                arrayList.add(Age.CREATOR.createFromParcel(parcel));
            }
            return new ChildrenChangeableFields(numValueOf, numValueOf2, i14, arrayList);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ChildrenChangeableFields[] newArray(int i14) {
            return new ChildrenChangeableFields[i14];
        }
    }

    public ChildrenChangeableFields(Integer num, Integer num2, int i14, @NotNull List<Age> ages) {
        Intrinsics.checkNotNullParameter(ages, "ages");
        this.min = num;
        this.max = num2;
        this.countValue = i14;
        this.ages = ages;
    }

    @NotNull
    /* renamed from: a */
    public final List<Age> m36966a() {
        return this.ages;
    }

    /* renamed from: b, reason: from getter */
    public final int getCountValue() {
        return this.countValue;
    }

    /* renamed from: c, reason: from getter */
    public final Integer getMax() {
        return this.max;
    }

    /* renamed from: d, reason: from getter */
    public final Integer getMin() {
        return this.min;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChildrenChangeableFields)) {
            return false;
        }
        ChildrenChangeableFields childrenChangeableFields = (ChildrenChangeableFields) other;
        return Intrinsics.m123810e(this.min, childrenChangeableFields.min) && Intrinsics.m123810e(this.max, childrenChangeableFields.max) && this.countValue == childrenChangeableFields.countValue && Intrinsics.m123810e(this.ages, childrenChangeableFields.ages);
    }

    public int hashCode() {
        Integer num = this.min;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.max;
        return ((((iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31) + Integer.hashCode(this.countValue)) * 31) + this.ages.hashCode();
    }

    @NotNull
    public String toString() {
        return "ChildrenChangeableFields(min=" + this.min + ", max=" + this.max + ", countValue=" + this.countValue + ", ages=" + this.ages + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Integer num = this.min;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.max;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeInt(this.countValue);
        List<Age> list = this.ages;
        dest.writeInt(list.size());
        Iterator<Age> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }
}
