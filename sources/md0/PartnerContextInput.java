package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PartnerContextInput.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001f\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0004R\u001f\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\f8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u0016\u0010\u0010¨\u0006\u0018"}, m122960d2 = {"Lmd0/jm2;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lma/w0;", "Lmd0/ro3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "detailsSiteConfiguration", "b", "Ljava/lang/String;", "partnerAccountId", "Lmd0/so3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "searchSiteConfiguration", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.jm2, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class PartnerContextInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<TravelStoreV1CarDetailsInput> detailsSiteConfiguration;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String partnerAccountId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<TravelStoreV1CarSearchInput> searchSiteConfiguration;

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<TravelStoreV1CarDetailsInput> m152229a() {
        return this.detailsSiteConfiguration;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getPartnerAccountId() {
        return this.partnerAccountId;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<TravelStoreV1CarSearchInput> m152231c() {
        return this.searchSiteConfiguration;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartnerContextInput)) {
            return false;
        }
        PartnerContextInput partnerContextInput = (PartnerContextInput) other;
        return Intrinsics.m123810e(this.detailsSiteConfiguration, partnerContextInput.detailsSiteConfiguration) && Intrinsics.m123810e(this.partnerAccountId, partnerContextInput.partnerAccountId) && Intrinsics.m123810e(this.searchSiteConfiguration, partnerContextInput.searchSiteConfiguration);
    }

    public int hashCode() {
        return (((this.detailsSiteConfiguration.hashCode() * 31) + this.partnerAccountId.hashCode()) * 31) + this.searchSiteConfiguration.hashCode();
    }

    @NotNull
    public String toString() {
        return "PartnerContextInput(detailsSiteConfiguration=" + this.detailsSiteConfiguration + ", partnerAccountId=" + this.partnerAccountId + ", searchSiteConfiguration=" + this.searchSiteConfiguration + ")";
    }
}
