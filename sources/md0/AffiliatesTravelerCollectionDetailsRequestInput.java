package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesTravelerCollectionDetailsRequestInput.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lmd0/vh;", "", "", "collectionHandle", "creatorHandle", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.vh, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class AffiliatesTravelerCollectionDetailsRequestInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String collectionHandle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String creatorHandle;

    public AffiliatesTravelerCollectionDetailsRequestInput(@NotNull String collectionHandle, @NotNull String creatorHandle) {
        Intrinsics.checkNotNullParameter(collectionHandle, "collectionHandle");
        Intrinsics.checkNotNullParameter(creatorHandle, "creatorHandle");
        this.collectionHandle = collectionHandle;
        this.creatorHandle = creatorHandle;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCollectionHandle() {
        return this.collectionHandle;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getCreatorHandle() {
        return this.creatorHandle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesTravelerCollectionDetailsRequestInput)) {
            return false;
        }
        AffiliatesTravelerCollectionDetailsRequestInput affiliatesTravelerCollectionDetailsRequestInput = (AffiliatesTravelerCollectionDetailsRequestInput) other;
        return Intrinsics.m123810e(this.collectionHandle, affiliatesTravelerCollectionDetailsRequestInput.collectionHandle) && Intrinsics.m123810e(this.creatorHandle, affiliatesTravelerCollectionDetailsRequestInput.creatorHandle);
    }

    public int hashCode() {
        return (this.collectionHandle.hashCode() * 31) + this.creatorHandle.hashCode();
    }

    @NotNull
    public String toString() {
        return "AffiliatesTravelerCollectionDetailsRequestInput(collectionHandle=" + this.collectionHandle + ", creatorHandle=" + this.creatorHandle + ")";
    }
}
