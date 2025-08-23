package com.expedia.bookings.data.flights;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: RichContentFlightTravelerDetail.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/RichContentFlightTravelerDetail;", "", "travelerCategoryList", "", "Lcom/expedia/bookings/data/flights/RichContentFlightTravelerCategory;", "<init>", "(Ljava/util/List;)V", "getTravelerCategoryList", "()Ljava/util/List;", "setTravelerCategoryList", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class RichContentFlightTravelerDetail {

    @InterfaceC55851c("airTravelerCategory")
    @NotNull
    private List<RichContentFlightTravelerCategory> travelerCategoryList;

    /* JADX WARN: Multi-variable type inference failed */
    public RichContentFlightTravelerDetail() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @NotNull
    public final List<RichContentFlightTravelerCategory> getTravelerCategoryList() {
        return this.travelerCategoryList;
    }

    public final void setTravelerCategoryList(@NotNull List<RichContentFlightTravelerCategory> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.travelerCategoryList = list;
    }

    public RichContentFlightTravelerDetail(@NotNull List<RichContentFlightTravelerCategory> travelerCategoryList) {
        Intrinsics.checkNotNullParameter(travelerCategoryList, "travelerCategoryList");
        this.travelerCategoryList = travelerCategoryList;
    }

    public /* synthetic */ RichContentFlightTravelerDetail(List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? C41063f.m123527n() : list);
    }
}
