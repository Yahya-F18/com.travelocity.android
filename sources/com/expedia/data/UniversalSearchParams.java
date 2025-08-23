package com.expedia.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: UniversalSearchParams.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001:\u0001%Bm\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u001f\u001a\u00020\nH\u0016J\u0018\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\nH\u0016R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006&"}, m122960d2 = {"Lcom/expedia/data/UniversalSearchParams;", "Landroid/os/Parcelable;", "destination", "", "", "destinationDisplayNames", "startDate", "Lorg/joda/time/LocalDate;", "endDate", "adults", "", "children", ShoppingDeeplinkValues.PARAMS_SHOP_WITH_POINTS, "", "filterParams", "Lcom/expedia/data/UniversalFilterParams;", "<init>", "(Ljava/util/List;Ljava/util/List;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;ILjava/util/List;ZLcom/expedia/data/UniversalFilterParams;)V", "getDestination", "()Ljava/util/List;", "getDestinationDisplayNames", "getStartDate", "()Lorg/joda/time/LocalDate;", "getEndDate", "getAdults", "()I", "getChildren", "getShopWithPoints", "()Z", "getFilterParams", "()Lcom/expedia/data/UniversalFilterParams;", "describeContents", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Builder", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public class UniversalSearchParams implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<UniversalSearchParams> CREATOR = new Creator();
    private final transient int adults;

    @NotNull
    private final transient List<Integer> children;

    @NotNull
    private final transient List<String> destination;

    @NotNull
    private final transient List<String> destinationDisplayNames;
    private final transient LocalDate endDate;

    @NotNull
    private final transient UniversalFilterParams filterParams;
    private final transient boolean shopWithPoints;
    private final transient LocalDate startDate;

    /* compiled from: UniversalSearchParams.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\r\u001a\u00020\u000eH\u0016R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/data/UniversalSearchParams$Builder;", "", "startDate", "Lorg/joda/time/LocalDate;", "endDate", "<init>", "(Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;)V", "getStartDate", "()Lorg/joda/time/LocalDate;", "setStartDate", "(Lorg/joda/time/LocalDate;)V", "getEndDate", "setEndDate", "build", "Lcom/expedia/data/UniversalSearchParams;", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static class Builder {
        public static final int $stable = 8;
        private LocalDate endDate;
        private LocalDate startDate;

        public Builder(LocalDate localDate, LocalDate localDate2) {
            this.startDate = localDate;
            this.endDate = localDate2;
        }

        @NotNull
        public UniversalSearchParams build() {
            return new UniversalSearchParams(null, null, this.startDate, this.endDate, 0, null, false, null, 243, null);
        }

        public final LocalDate getEndDate() {
            return this.endDate;
        }

        public final LocalDate getStartDate() {
            return this.startDate;
        }

        public final void setEndDate(LocalDate localDate) {
            this.endDate = localDate;
        }

        public final void setStartDate(LocalDate localDate) {
            this.startDate = localDate;
        }
    }

    /* compiled from: UniversalSearchParams.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<UniversalSearchParams> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UniversalSearchParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            LocalDate localDate = (LocalDate) parcel.readSerializable();
            LocalDate localDate2 = (LocalDate) parcel.readSerializable();
            int i14 = parcel.readInt();
            int i15 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i15);
            for (int i16 = 0; i16 != i15; i16++) {
                arrayList.add(Integer.valueOf(parcel.readInt()));
            }
            return new UniversalSearchParams(arrayListCreateStringArrayList, arrayListCreateStringArrayList2, localDate, localDate2, i14, arrayList, parcel.readInt() != 0, UniversalFilterParams.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UniversalSearchParams[] newArray(int i14) {
            return new UniversalSearchParams[i14];
        }
    }

    public UniversalSearchParams() {
        this(null, null, null, null, 0, null, false, null, SuggestionResultType.REGION, null);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAdults() {
        return this.adults;
    }

    @NotNull
    public List<Integer> getChildren() {
        return this.children;
    }

    @NotNull
    public List<String> getDestination() {
        return this.destination;
    }

    @NotNull
    public List<String> getDestinationDisplayNames() {
        return this.destinationDisplayNames;
    }

    public LocalDate getEndDate() {
        return this.endDate;
    }

    @NotNull
    public UniversalFilterParams getFilterParams() {
        return this.filterParams;
    }

    public boolean getShopWithPoints() {
        return this.shopWithPoints;
    }

    public LocalDate getStartDate() {
        return this.startDate;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeStringList(this.destination);
        dest.writeStringList(this.destinationDisplayNames);
        dest.writeSerializable(this.startDate);
        dest.writeSerializable(this.endDate);
        dest.writeInt(this.adults);
        List<Integer> list = this.children;
        dest.writeInt(list.size());
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            dest.writeInt(it.next().intValue());
        }
        dest.writeInt(this.shopWithPoints ? 1 : 0);
        this.filterParams.writeToParcel(dest, flags);
    }

    public UniversalSearchParams(@NotNull List<String> destination, @NotNull List<String> destinationDisplayNames, LocalDate localDate, LocalDate localDate2, int i14, @NotNull List<Integer> children, boolean z14, @NotNull UniversalFilterParams filterParams) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(destinationDisplayNames, "destinationDisplayNames");
        Intrinsics.checkNotNullParameter(children, "children");
        Intrinsics.checkNotNullParameter(filterParams, "filterParams");
        this.destination = destination;
        this.destinationDisplayNames = destinationDisplayNames;
        this.startDate = localDate;
        this.endDate = localDate2;
        this.adults = i14;
        this.children = children;
        this.shopWithPoints = z14;
        this.filterParams = filterParams;
    }

    public /* synthetic */ UniversalSearchParams(List list, List list2, LocalDate localDate, LocalDate localDate2, int i14, List list3, boolean z14, UniversalFilterParams universalFilterParams, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? C41063f.m123527n() : list, (i15 & 2) != 0 ? C41063f.m123527n() : list2, (i15 & 4) != 0 ? null : localDate, (i15 & 8) == 0 ? localDate2 : null, (i15 & 16) != 0 ? 2 : i14, (i15 & 32) != 0 ? C41063f.m123527n() : list3, (i15 & 64) != 0 ? false : z14, (i15 & 128) != 0 ? new UniversalFilterParams(null, null, null, null, 15, null) : universalFilterParams);
    }
}
