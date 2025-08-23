package com.expedia.bookings.androidcommon.uilistitem;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p709wm.GeoLocationQuery;

/* compiled from: LocationInfoItem.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/LocationInfoItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/LocationItem;", "Lwm/n$c;", "data", "<init>", "(Lwm/n$c;)V", "component1", "()Lwm/n$c;", "copy", "(Lwm/n$c;)Lcom/expedia/bookings/androidcommon/uilistitem/LocationInfoItem;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lwm/n$c;", "getData", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class LocationInfoItem implements LocationItem {
    public static final int $stable = 8;
    private final GeoLocationQuery.Data data;

    /* JADX WARN: Multi-variable type inference failed */
    public LocationInfoItem() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ LocationInfoItem copy$default(LocationInfoItem locationInfoItem, GeoLocationQuery.Data data, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            data = locationInfoItem.data;
        }
        return locationInfoItem.copy(data);
    }

    /* renamed from: component1, reason: from getter */
    public final GeoLocationQuery.Data getData() {
        return this.data;
    }

    @NotNull
    public final LocationInfoItem copy(GeoLocationQuery.Data data) {
        return new LocationInfoItem(data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LocationInfoItem) && Intrinsics.m123810e(this.data, ((LocationInfoItem) other).data);
    }

    public final GeoLocationQuery.Data getData() {
        return this.data;
    }

    public int hashCode() {
        GeoLocationQuery.Data data = this.data;
        if (data == null) {
            return 0;
        }
        return data.hashCode();
    }

    @NotNull
    public String toString() {
        return "LocationInfoItem(data=" + this.data + ")";
    }

    public LocationInfoItem(GeoLocationQuery.Data data) {
        this.data = data;
    }

    public /* synthetic */ LocationInfoItem(GeoLocationQuery.Data data, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : data);
    }
}
