package com.expedia.bookings.androidcommon.travelerselector.datamodels;

import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.utils.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelerSelectorInfo.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J-\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0001J\u0006\u0010\u0018\u001a\u00020\u0005J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/StepData;", "Landroid/os/Parcelable;", Constants.HOTEL_FILTER_TRAVELER_TYPE, "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerType;", AppsFlyerConstants.TRAVELER_COUNT, "", "travelerAges", "", "<init>", "(Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerType;ILjava/util/List;)V", "getTravelerType", "()Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerType;", "getTravelerCount", "()I", "setTravelerCount", "(I)V", "getTravelerAges", "()Ljava/util/List;", "setTravelerAges", "(Ljava/util/List;)V", "component1", "component2", "component3", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class StepData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<StepData> CREATOR = new Creator();

    @NotNull
    private List<Integer> travelerAges;
    private int travelerCount;

    @NotNull
    private final TravelerType travelerType;

    /* compiled from: TravelerSelectorInfo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<StepData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StepData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            TravelerType travelerTypeValueOf = TravelerType.valueOf(parcel.readString());
            int i14 = parcel.readInt();
            int i15 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i15);
            for (int i16 = 0; i16 != i15; i16++) {
                arrayList.add(Integer.valueOf(parcel.readInt()));
            }
            return new StepData(travelerTypeValueOf, i14, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StepData[] newArray(int i14) {
            return new StepData[i14];
        }
    }

    public StepData(@NotNull TravelerType travelerType, int i14, @NotNull List<Integer> travelerAges) {
        Intrinsics.checkNotNullParameter(travelerType, "travelerType");
        Intrinsics.checkNotNullParameter(travelerAges, "travelerAges");
        this.travelerType = travelerType;
        this.travelerCount = i14;
        this.travelerAges = travelerAges;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StepData copy$default(StepData stepData, TravelerType travelerType, int i14, List list, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            travelerType = stepData.travelerType;
        }
        if ((i15 & 2) != 0) {
            i14 = stepData.travelerCount;
        }
        if ((i15 & 4) != 0) {
            list = stepData.travelerAges;
        }
        return stepData.copy(travelerType, i14, list);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final TravelerType getTravelerType() {
        return this.travelerType;
    }

    /* renamed from: component2, reason: from getter */
    public final int getTravelerCount() {
        return this.travelerCount;
    }

    @NotNull
    public final List<Integer> component3() {
        return this.travelerAges;
    }

    @NotNull
    public final StepData copy(@NotNull TravelerType travelerType, int travelerCount, @NotNull List<Integer> travelerAges) {
        Intrinsics.checkNotNullParameter(travelerType, "travelerType");
        Intrinsics.checkNotNullParameter(travelerAges, "travelerAges");
        return new StepData(travelerType, travelerCount, travelerAges);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StepData)) {
            return false;
        }
        StepData stepData = (StepData) other;
        return this.travelerType == stepData.travelerType && this.travelerCount == stepData.travelerCount && Intrinsics.m123810e(this.travelerAges, stepData.travelerAges);
    }

    @NotNull
    public final List<Integer> getTravelerAges() {
        return this.travelerAges;
    }

    public final int getTravelerCount() {
        return this.travelerCount;
    }

    @NotNull
    public final TravelerType getTravelerType() {
        return this.travelerType;
    }

    public int hashCode() {
        return (((this.travelerType.hashCode() * 31) + Integer.hashCode(this.travelerCount)) * 31) + this.travelerAges.hashCode();
    }

    public final void setTravelerAges(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.travelerAges = list;
    }

    public final void setTravelerCount(int i14) {
        this.travelerCount = i14;
    }

    @NotNull
    public String toString() {
        return "StepData(travelerType=" + this.travelerType + ", travelerCount=" + this.travelerCount + ", travelerAges=" + this.travelerAges + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.travelerType.name());
        dest.writeInt(this.travelerCount);
        List<Integer> list = this.travelerAges;
        dest.writeInt(list.size());
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            dest.writeInt(it.next().intValue());
        }
    }

    public /* synthetic */ StepData(TravelerType travelerType, int i14, List list, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(travelerType, (i15 & 2) != 0 ? 0 : i14, (i15 & 4) != 0 ? new ArrayList() : list);
    }
}
