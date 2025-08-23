package yy0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: DestinationListItem.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u0010B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\t\"\u0004\b\u0013\u0010\u0014R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lyy0/c;", "", "", "destinationGeoId", "", "destinationPosition", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getDestinationGeoId", "setDestinationGeoId", "(Ljava/lang/String;)V", "b", "Ljava/lang/Integer;", "getDestinationPosition", "()Ljava/lang/Integer;", "setDestinationPosition", "(Ljava/lang/Integer;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yy0.c, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class DestinationListItem {

    /* renamed from: d */
    public static final int f356364d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("destination_geo_id")
    @NotNull
    public String destinationGeoId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("destination_position")
    public Integer destinationPosition;

    public DestinationListItem(@NotNull String destinationGeoId, Integer num) {
        Intrinsics.checkNotNullParameter(destinationGeoId, "destinationGeoId");
        this.destinationGeoId = destinationGeoId;
        this.destinationPosition = num;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DestinationListItem)) {
            return false;
        }
        DestinationListItem destinationListItem = (DestinationListItem) other;
        return Intrinsics.m123810e(this.destinationGeoId, destinationListItem.destinationGeoId) && Intrinsics.m123810e(this.destinationPosition, destinationListItem.destinationPosition);
    }

    public int hashCode() {
        int iHashCode = this.destinationGeoId.hashCode() * 31;
        Integer num = this.destinationPosition;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    @NotNull
    public String toString() {
        return "DestinationListItem(destinationGeoId=" + this.destinationGeoId + ", destinationPosition=" + this.destinationPosition + ")";
    }
}
