package ww0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: Incentive.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0001\u0012B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\u0016R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001e\u0010\n\"\u0004\b\u001f\u0010\u0016¨\u0006!"}, m122960d2 = {"Lww0/f;", "", "", "collectionId", "Lww0/b;", "collectionType", "incentiveTrackingId", "<init>", "(Ljava/lang/String;Lww0/b;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getCollectionId", "setCollectionId", "(Ljava/lang/String;)V", "b", "Lww0/b;", "getCollectionType", "()Lww0/b;", "setCollectionType", "(Lww0/b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getIncentiveTrackingId", "setIncentiveTrackingId", "d", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ww0.f, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class Incentive {

    /* renamed from: e */
    public static final int f334599e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("collection_id")
    public String collectionId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("collection_type")
    public EnumC80992b collectionType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("incentive_tracking_id")
    public String incentiveTrackingId;

    public Incentive() {
        this(null, null, null, 7, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Incentive)) {
            return false;
        }
        Incentive incentive = (Incentive) other;
        return Intrinsics.m123810e(this.collectionId, incentive.collectionId) && this.collectionType == incentive.collectionType && Intrinsics.m123810e(this.incentiveTrackingId, incentive.incentiveTrackingId);
    }

    public int hashCode() {
        String str = this.collectionId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        EnumC80992b enumC80992b = this.collectionType;
        int iHashCode2 = (iHashCode + (enumC80992b == null ? 0 : enumC80992b.hashCode())) * 31;
        String str2 = this.incentiveTrackingId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Incentive(collectionId=" + this.collectionId + ", collectionType=" + this.collectionType + ", incentiveTrackingId=" + this.incentiveTrackingId + ")";
    }

    public Incentive(String str, EnumC80992b enumC80992b, String str2) {
        this.collectionId = str;
        this.collectionType = enumC80992b;
        this.incentiveTrackingId = str2;
    }

    public /* synthetic */ Incentive(String str, EnumC80992b enumC80992b, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : enumC80992b, (i14 & 4) != 0 ? null : str2);
    }
}
