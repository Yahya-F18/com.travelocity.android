package com.expedia.hotels.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;

/* compiled from: HotelListItemMetadata.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\f¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/hotels/data/HotelListItemMetadata;", "", "", "hotelId", "Lvt3/a;", "", "hotelSoldOut", "<init>", "(Ljava/lang/String;Lvt3/a;)V", "component1", "()Ljava/lang/String;", "component2", "()Lvt3/a;", "copy", "(Ljava/lang/String;Lvt3/a;)Lcom/expedia/hotels/data/HotelListItemMetadata;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getHotelId", "Lvt3/a;", "getHotelSoldOut", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class HotelListItemMetadata {
    public static final int $stable = 8;

    @NotNull
    private final String hotelId;

    @NotNull
    private final C78331a<Boolean> hotelSoldOut;

    public HotelListItemMetadata(@NotNull String hotelId, @NotNull C78331a<Boolean> hotelSoldOut) {
        Intrinsics.checkNotNullParameter(hotelId, "hotelId");
        Intrinsics.checkNotNullParameter(hotelSoldOut, "hotelSoldOut");
        this.hotelId = hotelId;
        this.hotelSoldOut = hotelSoldOut;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HotelListItemMetadata copy$default(HotelListItemMetadata hotelListItemMetadata, String str, C78331a c78331a, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = hotelListItemMetadata.hotelId;
        }
        if ((i14 & 2) != 0) {
            c78331a = hotelListItemMetadata.hotelSoldOut;
        }
        return hotelListItemMetadata.copy(str, c78331a);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getHotelId() {
        return this.hotelId;
    }

    @NotNull
    public final C78331a<Boolean> component2() {
        return this.hotelSoldOut;
    }

    @NotNull
    public final HotelListItemMetadata copy(@NotNull String hotelId, @NotNull C78331a<Boolean> hotelSoldOut) {
        Intrinsics.checkNotNullParameter(hotelId, "hotelId");
        Intrinsics.checkNotNullParameter(hotelSoldOut, "hotelSoldOut");
        return new HotelListItemMetadata(hotelId, hotelSoldOut);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HotelListItemMetadata)) {
            return false;
        }
        HotelListItemMetadata hotelListItemMetadata = (HotelListItemMetadata) other;
        return Intrinsics.m123810e(this.hotelId, hotelListItemMetadata.hotelId) && Intrinsics.m123810e(this.hotelSoldOut, hotelListItemMetadata.hotelSoldOut);
    }

    @NotNull
    public final String getHotelId() {
        return this.hotelId;
    }

    @NotNull
    public final C78331a<Boolean> getHotelSoldOut() {
        return this.hotelSoldOut;
    }

    public int hashCode() {
        return (this.hotelId.hashCode() * 31) + this.hotelSoldOut.hashCode();
    }

    @NotNull
    public String toString() {
        return "HotelListItemMetadata(hotelId=" + this.hotelId + ", hotelSoldOut=" + this.hotelSoldOut + ")";
    }
}
