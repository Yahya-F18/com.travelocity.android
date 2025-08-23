package com.expedia.bookings.data.flights;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: RichContentFlightTravelerCategory.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/RichContentFlightTravelerCategory;", "", "<init>", "()V", "travelerCode", "", "getTravelerCode", "()Ljava/lang/String;", "setTravelerCode", "(Ljava/lang/String;)V", AppsFlyerConstants.TRAVELER_COUNT, "", "getTravelerCount", "()I", "setTravelerCount", "(I)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class RichContentFlightTravelerCategory {

    @InterfaceC55851c("airTravelerCategoryCode")
    @NotNull
    private String travelerCode = "";

    @InterfaceC55851c("airTravelerCategoryCount")
    private int travelerCount;

    @NotNull
    public final String getTravelerCode() {
        return this.travelerCode;
    }

    public final int getTravelerCount() {
        return this.travelerCount;
    }

    public final void setTravelerCode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.travelerCode = str;
    }

    public final void setTravelerCount(int i14) {
        this.travelerCount = i14;
    }
}
