package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.utils.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUITripsActionList.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionList;", "", "heading", "", "items", "", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionListItem;", Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getHeading", "()Ljava/lang/String;", "getItems", "()Ljava/util/List;", "getAccessibility", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsActionList {
    private final String accessibility;
    private final String heading;

    @NotNull
    private final List<SDUITripsActionListItem> items;

    public SDUITripsActionList(String str, @NotNull List<SDUITripsActionListItem> items, String str2) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.heading = str;
        this.items = items;
        this.accessibility = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SDUITripsActionList copy$default(SDUITripsActionList sDUITripsActionList, String str, List list, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUITripsActionList.heading;
        }
        if ((i14 & 2) != 0) {
            list = sDUITripsActionList.items;
        }
        if ((i14 & 4) != 0) {
            str2 = sDUITripsActionList.accessibility;
        }
        return sDUITripsActionList.copy(str, list, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    public final List<SDUITripsActionListItem> component2() {
        return this.items;
    }

    /* renamed from: component3, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final SDUITripsActionList copy(String heading, @NotNull List<SDUITripsActionListItem> items, String accessibility) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new SDUITripsActionList(heading, items, accessibility);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripsActionList)) {
            return false;
        }
        SDUITripsActionList sDUITripsActionList = (SDUITripsActionList) other;
        return Intrinsics.m123810e(this.heading, sDUITripsActionList.heading) && Intrinsics.m123810e(this.items, sDUITripsActionList.items) && Intrinsics.m123810e(this.accessibility, sDUITripsActionList.accessibility);
    }

    public final String getAccessibility() {
        return this.accessibility;
    }

    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    public final List<SDUITripsActionListItem> getItems() {
        return this.items;
    }

    public int hashCode() {
        String str = this.heading;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.items.hashCode()) * 31;
        String str2 = this.accessibility;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUITripsActionList(heading=" + this.heading + ", items=" + this.items + ", accessibility=" + this.accessibility + ")";
    }

    public /* synthetic */ SDUITripsActionList(String str, List list, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i14 & 4) != 0 ? null : str2);
    }
}
