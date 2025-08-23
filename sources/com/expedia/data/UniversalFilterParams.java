package com.expedia.data;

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

/* compiled from: UniversalFilterParams.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u0003HÆ\u0003JI\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003HÆ\u0001J\u0006\u0010\u0017\u001a\u00020\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0018HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0018R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006%"}, m122960d2 = {"Lcom/expedia/data/UniversalFilterParams;", "Landroid/os/Parcelable;", "booleans", "", "Lcom/expedia/data/BooleanValue;", "dates", "Lcom/expedia/data/DateValue;", "ranges", "Lcom/expedia/data/RangeValue;", "selections", "Lcom/expedia/data/SelectedValue;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getBooleans", "()Ljava/util/List;", "getDates", "getRanges", "getSelections", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class UniversalFilterParams implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<UniversalFilterParams> CREATOR = new Creator();

    @NotNull
    private final List<BooleanValue> booleans;

    @NotNull
    private final List<DateValue> dates;

    @NotNull
    private final List<RangeValue> ranges;

    @NotNull
    private final List<SelectedValue> selections;

    /* compiled from: UniversalFilterParams.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<UniversalFilterParams> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UniversalFilterParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i14 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i14);
            for (int i15 = 0; i15 != i14; i15++) {
                arrayList.add(BooleanValue.CREATOR.createFromParcel(parcel));
            }
            int i16 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i16);
            for (int i17 = 0; i17 != i16; i17++) {
                arrayList2.add(DateValue.CREATOR.createFromParcel(parcel));
            }
            int i18 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i18);
            for (int i19 = 0; i19 != i18; i19++) {
                arrayList3.add(RangeValue.CREATOR.createFromParcel(parcel));
            }
            int i24 = parcel.readInt();
            ArrayList arrayList4 = new ArrayList(i24);
            for (int i25 = 0; i25 != i24; i25++) {
                arrayList4.add(SelectedValue.CREATOR.createFromParcel(parcel));
            }
            return new UniversalFilterParams(arrayList, arrayList2, arrayList3, arrayList4);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UniversalFilterParams[] newArray(int i14) {
            return new UniversalFilterParams[i14];
        }
    }

    public UniversalFilterParams() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UniversalFilterParams copy$default(UniversalFilterParams universalFilterParams, List list, List list2, List list3, List list4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = universalFilterParams.booleans;
        }
        if ((i14 & 2) != 0) {
            list2 = universalFilterParams.dates;
        }
        if ((i14 & 4) != 0) {
            list3 = universalFilterParams.ranges;
        }
        if ((i14 & 8) != 0) {
            list4 = universalFilterParams.selections;
        }
        return universalFilterParams.copy(list, list2, list3, list4);
    }

    @NotNull
    public final List<BooleanValue> component1() {
        return this.booleans;
    }

    @NotNull
    public final List<DateValue> component2() {
        return this.dates;
    }

    @NotNull
    public final List<RangeValue> component3() {
        return this.ranges;
    }

    @NotNull
    public final List<SelectedValue> component4() {
        return this.selections;
    }

    @NotNull
    public final UniversalFilterParams copy(@NotNull List<BooleanValue> booleans, @NotNull List<DateValue> dates, @NotNull List<RangeValue> ranges, @NotNull List<SelectedValue> selections) {
        Intrinsics.checkNotNullParameter(booleans, "booleans");
        Intrinsics.checkNotNullParameter(dates, "dates");
        Intrinsics.checkNotNullParameter(ranges, "ranges");
        Intrinsics.checkNotNullParameter(selections, "selections");
        return new UniversalFilterParams(booleans, dates, ranges, selections);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalFilterParams)) {
            return false;
        }
        UniversalFilterParams universalFilterParams = (UniversalFilterParams) other;
        return Intrinsics.m123810e(this.booleans, universalFilterParams.booleans) && Intrinsics.m123810e(this.dates, universalFilterParams.dates) && Intrinsics.m123810e(this.ranges, universalFilterParams.ranges) && Intrinsics.m123810e(this.selections, universalFilterParams.selections);
    }

    @NotNull
    public final List<BooleanValue> getBooleans() {
        return this.booleans;
    }

    @NotNull
    public final List<DateValue> getDates() {
        return this.dates;
    }

    @NotNull
    public final List<RangeValue> getRanges() {
        return this.ranges;
    }

    @NotNull
    public final List<SelectedValue> getSelections() {
        return this.selections;
    }

    public int hashCode() {
        return (((((this.booleans.hashCode() * 31) + this.dates.hashCode()) * 31) + this.ranges.hashCode()) * 31) + this.selections.hashCode();
    }

    @NotNull
    public String toString() {
        return "UniversalFilterParams(booleans=" + this.booleans + ", dates=" + this.dates + ", ranges=" + this.ranges + ", selections=" + this.selections + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<BooleanValue> list = this.booleans;
        dest.writeInt(list.size());
        Iterator<BooleanValue> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        List<DateValue> list2 = this.dates;
        dest.writeInt(list2.size());
        Iterator<DateValue> it4 = list2.iterator();
        while (it4.hasNext()) {
            it4.next().writeToParcel(dest, flags);
        }
        List<RangeValue> list3 = this.ranges;
        dest.writeInt(list3.size());
        Iterator<RangeValue> it5 = list3.iterator();
        while (it5.hasNext()) {
            it5.next().writeToParcel(dest, flags);
        }
        List<SelectedValue> list4 = this.selections;
        dest.writeInt(list4.size());
        Iterator<SelectedValue> it6 = list4.iterator();
        while (it6.hasNext()) {
            it6.next().writeToParcel(dest, flags);
        }
    }

    public UniversalFilterParams(@NotNull List<BooleanValue> booleans, @NotNull List<DateValue> dates, @NotNull List<RangeValue> ranges, @NotNull List<SelectedValue> selections) {
        Intrinsics.checkNotNullParameter(booleans, "booleans");
        Intrinsics.checkNotNullParameter(dates, "dates");
        Intrinsics.checkNotNullParameter(ranges, "ranges");
        Intrinsics.checkNotNullParameter(selections, "selections");
        this.booleans = booleans;
        this.dates = dates;
        this.ranges = ranges;
        this.selections = selections;
    }

    public /* synthetic */ UniversalFilterParams(List list, List list2, List list3, List list4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? C41063f.m123527n() : list, (i14 & 2) != 0 ? C41063f.m123527n() : list2, (i14 & 4) != 0 ? C41063f.m123527n() : list3, (i14 & 8) != 0 ? C41063f.m123527n() : list4);
    }
}
