package cd2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qr1.C62959d;
import sq1.FeaturedBadgeData;

/* compiled from: LodgingPropertyListingData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcd2/m;", "", "Lcd2/n;", "featuredMessage", "Lsq1/a;", "featuredBadge", "<init>", "(Lcd2/n;Lsq1/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcd2/n;", "b", "()Lcd2/n;", "Lsq1/a;", "()Lsq1/a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cd2.m, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class LodgingFeaturedElementsData {

    /* renamed from: c */
    public static final int f40715c = FeaturedBadgeData.f278783d | C62959d.f251130g;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final LodgingFeaturedMessageData featuredMessage;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final FeaturedBadgeData featuredBadge;

    public LodgingFeaturedElementsData(LodgingFeaturedMessageData lodgingFeaturedMessageData, FeaturedBadgeData featuredBadgeData) {
        this.featuredMessage = lodgingFeaturedMessageData;
        this.featuredBadge = featuredBadgeData;
    }

    /* renamed from: a, reason: from getter */
    public final FeaturedBadgeData getFeaturedBadge() {
        return this.featuredBadge;
    }

    /* renamed from: b, reason: from getter */
    public final LodgingFeaturedMessageData getFeaturedMessage() {
        return this.featuredMessage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingFeaturedElementsData)) {
            return false;
        }
        LodgingFeaturedElementsData lodgingFeaturedElementsData = (LodgingFeaturedElementsData) other;
        return Intrinsics.m123810e(this.featuredMessage, lodgingFeaturedElementsData.featuredMessage) && Intrinsics.m123810e(this.featuredBadge, lodgingFeaturedElementsData.featuredBadge);
    }

    public int hashCode() {
        LodgingFeaturedMessageData lodgingFeaturedMessageData = this.featuredMessage;
        int iHashCode = (lodgingFeaturedMessageData == null ? 0 : lodgingFeaturedMessageData.hashCode()) * 31;
        FeaturedBadgeData featuredBadgeData = this.featuredBadge;
        return iHashCode + (featuredBadgeData != null ? featuredBadgeData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LodgingFeaturedElementsData(featuredMessage=" + this.featuredMessage + ", featuredBadge=" + this.featuredBadge + ")";
    }
}
