package hk1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C36723b4;
import kotlin.C36771f4;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.AffiliatesClientContextInput;
import md0.AffiliatesJourneyContextInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: ToolboxInputParams.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0019\u0010 ¨\u0006!"}, m122960d2 = {"Lhk1/s;", "", "Lmd0/s7;", "affiliateContext", "Lma/w0;", "Lmd0/md;", "affiliatesJourneyContextInput", "", "hotelId", "Ljj1/b4;", "affiliateViewModel", "<init>", "(Lmd0/s7;Lma/w0;Ljava/lang/String;Ljj1/b4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/s7;", "()Lmd0/s7;", "b", "Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lma/w0;", "Ljava/lang/String;", "d", "Ljj1/b4;", "()Ljj1/b4;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hk1.s, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ToolboxInputParams {

    /* renamed from: e */
    public static final int f121548e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AffiliatesClientContextInput affiliateContext;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<AffiliatesJourneyContextInput> affiliatesJourneyContextInput;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String hotelId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final C36723b4 affiliateViewModel;

    public ToolboxInputParams(@NotNull AffiliatesClientContextInput affiliateContext, @NotNull AbstractC46506w0<AffiliatesJourneyContextInput> affiliatesJourneyContextInput, @NotNull String hotelId, @NotNull C36723b4 affiliateViewModel) {
        Intrinsics.checkNotNullParameter(affiliateContext, "affiliateContext");
        Intrinsics.checkNotNullParameter(affiliatesJourneyContextInput, "affiliatesJourneyContextInput");
        Intrinsics.checkNotNullParameter(hotelId, "hotelId");
        Intrinsics.checkNotNullParameter(affiliateViewModel, "affiliateViewModel");
        this.affiliateContext = affiliateContext;
        this.affiliatesJourneyContextInput = affiliatesJourneyContextInput;
        this.hotelId = hotelId;
        this.affiliateViewModel = affiliateViewModel;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AffiliatesClientContextInput getAffiliateContext() {
        return this.affiliateContext;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final C36723b4 getAffiliateViewModel() {
        return this.affiliateViewModel;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<AffiliatesJourneyContextInput> m95695c() {
        return this.affiliatesJourneyContextInput;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getHotelId() {
        return this.hotelId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ToolboxInputParams)) {
            return false;
        }
        ToolboxInputParams toolboxInputParams = (ToolboxInputParams) other;
        return Intrinsics.m123810e(this.affiliateContext, toolboxInputParams.affiliateContext) && Intrinsics.m123810e(this.affiliatesJourneyContextInput, toolboxInputParams.affiliatesJourneyContextInput) && Intrinsics.m123810e(this.hotelId, toolboxInputParams.hotelId) && Intrinsics.m123810e(this.affiliateViewModel, toolboxInputParams.affiliateViewModel);
    }

    public int hashCode() {
        return (((((this.affiliateContext.hashCode() * 31) + this.affiliatesJourneyContextInput.hashCode()) * 31) + this.hotelId.hashCode()) * 31) + this.affiliateViewModel.hashCode();
    }

    @NotNull
    public String toString() {
        return "ToolboxInputParams(affiliateContext=" + this.affiliateContext + ", affiliatesJourneyContextInput=" + this.affiliatesJourneyContextInput + ", hotelId=" + this.hotelId + ", affiliateViewModel=" + this.affiliateViewModel + ")";
    }

    public /* synthetic */ ToolboxInputParams(AffiliatesClientContextInput affiliatesClientContextInput, AbstractC46506w0 abstractC46506w0, String str, C36723b4 c36723b4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? C36771f4.f141304a.m110173d() : affiliatesClientContextInput, abstractC46506w0, str, c36723b4);
    }
}
