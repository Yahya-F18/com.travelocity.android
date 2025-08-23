package t03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ULLoyaltyMembershipInfo.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lt03/n;", "", "", "hotelNights", "", "tierName", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "b", "Ljava/lang/String;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: t03.n, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class ULLoyaltyTierCreditsInfo {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Integer hotelNights;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String tierName;

    /* JADX WARN: Multi-variable type inference failed */
    public ULLoyaltyTierCreditsInfo() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: a, reason: from getter */
    public final Integer getHotelNights() {
        return this.hotelNights;
    }

    /* renamed from: b, reason: from getter */
    public final String getTierName() {
        return this.tierName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ULLoyaltyTierCreditsInfo)) {
            return false;
        }
        ULLoyaltyTierCreditsInfo uLLoyaltyTierCreditsInfo = (ULLoyaltyTierCreditsInfo) other;
        return Intrinsics.m123810e(this.hotelNights, uLLoyaltyTierCreditsInfo.hotelNights) && Intrinsics.m123810e(this.tierName, uLLoyaltyTierCreditsInfo.tierName);
    }

    public int hashCode() {
        Integer num = this.hotelNights;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.tierName;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ULLoyaltyTierCreditsInfo(hotelNights=" + this.hotelNights + ", tierName=" + this.tierName + ")";
    }

    public ULLoyaltyTierCreditsInfo(Integer num, String str) {
        this.hotelNights = num;
        this.tierName = str;
    }

    public /* synthetic */ ULLoyaltyTierCreditsInfo(Integer num, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : num, (i14 & 2) != 0 ? null : str);
    }
}
