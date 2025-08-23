package com.expedia.flights.data;

import com.expedia.bookings.utils.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: JourneySearchCriteria.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0007HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/flights/data/TravelerDetails;", "", "ages", "", "", "count", Constants.HOTEL_FILTER_TRAVELER_TYPE, "", "<init>", "(Ljava/util/List;ILjava/lang/String;)V", "getAges", "()Ljava/util/List;", "getCount", "()I", "getTravelerType", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class TravelerDetails {
    public static final int $stable = 8;

    @NotNull
    private final List<Integer> ages;
    private final int count;

    @NotNull
    private final String travelerType;

    public TravelerDetails(@NotNull List<Integer> ages, int i14, @NotNull String travelerType) {
        Intrinsics.checkNotNullParameter(ages, "ages");
        Intrinsics.checkNotNullParameter(travelerType, "travelerType");
        this.ages = ages;
        this.count = i14;
        this.travelerType = travelerType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TravelerDetails copy$default(TravelerDetails travelerDetails, List list, int i14, String str, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            list = travelerDetails.ages;
        }
        if ((i15 & 2) != 0) {
            i14 = travelerDetails.count;
        }
        if ((i15 & 4) != 0) {
            str = travelerDetails.travelerType;
        }
        return travelerDetails.copy(list, i14, str);
    }

    @NotNull
    public final List<Integer> component1() {
        return this.ages;
    }

    /* renamed from: component2, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getTravelerType() {
        return this.travelerType;
    }

    @NotNull
    public final TravelerDetails copy(@NotNull List<Integer> ages, int count, @NotNull String travelerType) {
        Intrinsics.checkNotNullParameter(ages, "ages");
        Intrinsics.checkNotNullParameter(travelerType, "travelerType");
        return new TravelerDetails(ages, count, travelerType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelerDetails)) {
            return false;
        }
        TravelerDetails travelerDetails = (TravelerDetails) other;
        return Intrinsics.m123810e(this.ages, travelerDetails.ages) && this.count == travelerDetails.count && Intrinsics.m123810e(this.travelerType, travelerDetails.travelerType);
    }

    @NotNull
    public final List<Integer> getAges() {
        return this.ages;
    }

    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final String getTravelerType() {
        return this.travelerType;
    }

    public int hashCode() {
        return (((this.ages.hashCode() * 31) + Integer.hashCode(this.count)) * 31) + this.travelerType.hashCode();
    }

    @NotNull
    public String toString() {
        return "TravelerDetails(ages=" + this.ages + ", count=" + this.count + ", travelerType=" + this.travelerType + ")";
    }
}
