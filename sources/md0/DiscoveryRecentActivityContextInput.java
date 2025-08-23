package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DiscoveryRecentActivityContextInput.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001c\u0010\u0017¨\u0006\u001d"}, m122960d2 = {"Lmd0/qi0;", "", "Lma/w0;", "Lmd0/fi0;", "lodging", "", "marketingChannelTypeCode", "Lmd0/xx1;", "outputLineOfBusiness", "", "pageId", "<init>", "(Lma/w0;Lma/w0;Lmd0/xx1;Lma/w0;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/xx1;", "()Lmd0/xx1;", "d", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.qi0, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class DiscoveryRecentActivityContextInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<DiscoveryLodgingContextInput> lodging;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Integer> marketingChannelTypeCode;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final xx1 outputLineOfBusiness;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> pageId;

    public DiscoveryRecentActivityContextInput(@NotNull AbstractC46506w0<DiscoveryLodgingContextInput> lodging, @NotNull AbstractC46506w0<Integer> marketingChannelTypeCode, @NotNull xx1 outputLineOfBusiness, @NotNull AbstractC46506w0<String> pageId) {
        Intrinsics.checkNotNullParameter(lodging, "lodging");
        Intrinsics.checkNotNullParameter(marketingChannelTypeCode, "marketingChannelTypeCode");
        Intrinsics.checkNotNullParameter(outputLineOfBusiness, "outputLineOfBusiness");
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        this.lodging = lodging;
        this.marketingChannelTypeCode = marketingChannelTypeCode;
        this.outputLineOfBusiness = outputLineOfBusiness;
        this.pageId = pageId;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<DiscoveryLodgingContextInput> m156213a() {
        return this.lodging;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<Integer> m156214b() {
        return this.marketingChannelTypeCode;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final xx1 getOutputLineOfBusiness() {
        return this.outputLineOfBusiness;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m156216d() {
        return this.pageId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiscoveryRecentActivityContextInput)) {
            return false;
        }
        DiscoveryRecentActivityContextInput discoveryRecentActivityContextInput = (DiscoveryRecentActivityContextInput) other;
        return Intrinsics.m123810e(this.lodging, discoveryRecentActivityContextInput.lodging) && Intrinsics.m123810e(this.marketingChannelTypeCode, discoveryRecentActivityContextInput.marketingChannelTypeCode) && this.outputLineOfBusiness == discoveryRecentActivityContextInput.outputLineOfBusiness && Intrinsics.m123810e(this.pageId, discoveryRecentActivityContextInput.pageId);
    }

    public int hashCode() {
        return (((((this.lodging.hashCode() * 31) + this.marketingChannelTypeCode.hashCode()) * 31) + this.outputLineOfBusiness.hashCode()) * 31) + this.pageId.hashCode();
    }

    @NotNull
    public String toString() {
        return "DiscoveryRecentActivityContextInput(lodging=" + this.lodging + ", marketingChannelTypeCode=" + this.marketingChannelTypeCode + ", outputLineOfBusiness=" + this.outputLineOfBusiness + ", pageId=" + this.pageId + ")";
    }

    public /* synthetic */ DiscoveryRecentActivityContextInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, xx1 xx1Var, AbstractC46506w0 abstractC46506w03, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, xx1Var, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03);
    }
}
