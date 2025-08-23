package o03;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TierMaintenanceAndProgressCriteria.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u001a\u0010\n¨\u0006\u001b"}, m122960d2 = {"Lo03/aa;", "Lma/m0;", "", "__typename", "", "hotelNights", "tierName", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Ljava/lang/Integer;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Integer;", PhoneLaunchActivity.TAG, "b", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.aa, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class TierMaintenanceAndProgressCriteria implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Integer hotelNights;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String tierName;

    public TierMaintenanceAndProgressCriteria(@NotNull String __typename, Integer num, String str) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.hotelNights = num;
        this.tierName = str;
    }

    /* renamed from: a, reason: from getter */
    public final Integer getHotelNights() {
        return this.hotelNights;
    }

    /* renamed from: b, reason: from getter */
    public final String getTierName() {
        return this.tierName;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TierMaintenanceAndProgressCriteria)) {
            return false;
        }
        TierMaintenanceAndProgressCriteria tierMaintenanceAndProgressCriteria = (TierMaintenanceAndProgressCriteria) other;
        return Intrinsics.m123810e(this.__typename, tierMaintenanceAndProgressCriteria.__typename) && Intrinsics.m123810e(this.hotelNights, tierMaintenanceAndProgressCriteria.hotelNights) && Intrinsics.m123810e(this.tierName, tierMaintenanceAndProgressCriteria.tierName);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        Integer num = this.hotelNights;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.tierName;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TierMaintenanceAndProgressCriteria(__typename=" + this.__typename + ", hotelNights=" + this.hotelNights + ", tierName=" + this.tierName + ")";
    }
}
