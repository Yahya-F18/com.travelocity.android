package com.expedia.bookings.itin.tripstore.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Amenities.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/AmenityList;", "", "udsToken", "", "title", "items", "", "Lcom/expedia/bookings/itin/tripstore/data/Amenity;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getUdsToken", "()Ljava/lang/String;", "getTitle", "getItems", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class AmenityList {

    @NotNull
    private final List<Amenity> items;

    @NotNull
    private final String title;

    @NotNull
    private final String udsToken;

    public AmenityList(@NotNull String udsToken, @NotNull String title, @NotNull List<Amenity> items) {
        Intrinsics.checkNotNullParameter(udsToken, "udsToken");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(items, "items");
        this.udsToken = udsToken;
        this.title = title;
        this.items = items;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AmenityList copy$default(AmenityList amenityList, String str, String str2, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = amenityList.udsToken;
        }
        if ((i14 & 2) != 0) {
            str2 = amenityList.title;
        }
        if ((i14 & 4) != 0) {
            list = amenityList.items;
        }
        return amenityList.copy(str, str2, list);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getUdsToken() {
        return this.udsToken;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final List<Amenity> component3() {
        return this.items;
    }

    @NotNull
    public final AmenityList copy(@NotNull String udsToken, @NotNull String title, @NotNull List<Amenity> items) {
        Intrinsics.checkNotNullParameter(udsToken, "udsToken");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(items, "items");
        return new AmenityList(udsToken, title, items);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AmenityList)) {
            return false;
        }
        AmenityList amenityList = (AmenityList) other;
        return Intrinsics.m123810e(this.udsToken, amenityList.udsToken) && Intrinsics.m123810e(this.title, amenityList.title) && Intrinsics.m123810e(this.items, amenityList.items);
    }

    @NotNull
    public final List<Amenity> getItems() {
        return this.items;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getUdsToken() {
        return this.udsToken;
    }

    public int hashCode() {
        return (((this.udsToken.hashCode() * 31) + this.title.hashCode()) * 31) + this.items.hashCode();
    }

    @NotNull
    public String toString() {
        return "AmenityList(udsToken=" + this.udsToken + ", title=" + this.title + ", items=" + this.items + ")";
    }
}
