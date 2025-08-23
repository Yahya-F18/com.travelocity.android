package p237fc;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.EnumC47762fb;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesTravelShopDestinationData.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0017\u0010\u000fR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u001b\u0010\u0011¨\u0006&"}, m122960d2 = {"Lfc/p1;", "Lma/m0;", "", "", "collectionIds", "curatedTripIds", "gaiaId", "videoIds", "Lmd0/fb;", "destinationType", "", "referenceCount", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lmd0/fb;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "b", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "g", "h", "Lmd0/fb;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/fb;", "i", "I", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fc.p1, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AffiliatesTravelShopDestinationData implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> collectionIds;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> curatedTripIds;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String gaiaId;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> videoIds;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC47762fb destinationType;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final int referenceCount;

    public AffiliatesTravelShopDestinationData(@NotNull List<String> collectionIds, @NotNull List<String> curatedTripIds, @NotNull String gaiaId, @NotNull List<String> videoIds, @NotNull EnumC47762fb destinationType, int i14) {
        Intrinsics.checkNotNullParameter(collectionIds, "collectionIds");
        Intrinsics.checkNotNullParameter(curatedTripIds, "curatedTripIds");
        Intrinsics.checkNotNullParameter(gaiaId, "gaiaId");
        Intrinsics.checkNotNullParameter(videoIds, "videoIds");
        Intrinsics.checkNotNullParameter(destinationType, "destinationType");
        this.collectionIds = collectionIds;
        this.curatedTripIds = curatedTripIds;
        this.gaiaId = gaiaId;
        this.videoIds = videoIds;
        this.destinationType = destinationType;
        this.referenceCount = i14;
    }

    @NotNull
    /* renamed from: a */
    public final List<String> m79738a() {
        return this.collectionIds;
    }

    @NotNull
    /* renamed from: b */
    public final List<String> m79739b() {
        return this.curatedTripIds;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC47762fb getDestinationType() {
        return this.destinationType;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getGaiaId() {
        return this.gaiaId;
    }

    /* renamed from: e, reason: from getter */
    public final int getReferenceCount() {
        return this.referenceCount;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesTravelShopDestinationData)) {
            return false;
        }
        AffiliatesTravelShopDestinationData affiliatesTravelShopDestinationData = (AffiliatesTravelShopDestinationData) other;
        return Intrinsics.m123810e(this.collectionIds, affiliatesTravelShopDestinationData.collectionIds) && Intrinsics.m123810e(this.curatedTripIds, affiliatesTravelShopDestinationData.curatedTripIds) && Intrinsics.m123810e(this.gaiaId, affiliatesTravelShopDestinationData.gaiaId) && Intrinsics.m123810e(this.videoIds, affiliatesTravelShopDestinationData.videoIds) && this.destinationType == affiliatesTravelShopDestinationData.destinationType && this.referenceCount == affiliatesTravelShopDestinationData.referenceCount;
    }

    @NotNull
    /* renamed from: f */
    public final List<String> m79743f() {
        return this.videoIds;
    }

    public int hashCode() {
        return (((((((((this.collectionIds.hashCode() * 31) + this.curatedTripIds.hashCode()) * 31) + this.gaiaId.hashCode()) * 31) + this.videoIds.hashCode()) * 31) + this.destinationType.hashCode()) * 31) + Integer.hashCode(this.referenceCount);
    }

    @NotNull
    public String toString() {
        return "AffiliatesTravelShopDestinationData(collectionIds=" + this.collectionIds + ", curatedTripIds=" + this.curatedTripIds + ", gaiaId=" + this.gaiaId + ", videoIds=" + this.videoIds + ", destinationType=" + this.destinationType + ", referenceCount=" + this.referenceCount + ")";
    }
}
