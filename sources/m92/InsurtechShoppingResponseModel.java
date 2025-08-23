package m92;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ResidencyDetailsInput;
import md0.jt1;
import org.jetbrains.annotations.NotNull;
import p390ku.InsurtechBanner;

/* compiled from: InsurtechShoppingResponseModel.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u0016\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u001a\u0010\u001eR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Lm92/e0;", "", "Lmd0/jt1;", "status", "", "responseId", "insuranceContinuationtoken", "Lmd0/l53;", "residencyDetailsInput", "Lku/u;", "egdsBanner", "<init>", "(Lmd0/jt1;Ljava/lang/String;Ljava/lang/String;Lmd0/l53;Lku/u;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/jt1;", "d", "()Lmd0/jt1;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/l53;", "()Lmd0/l53;", "e", "Lku/u;", "getEgdsBanner", "()Lku/u;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m92.e0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class InsurtechShoppingResponseModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final jt1 status;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String responseId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String insuranceContinuationtoken;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ResidencyDetailsInput residencyDetailsInput;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final InsurtechBanner egdsBanner;

    public InsurtechShoppingResponseModel(@NotNull jt1 status, @NotNull String responseId, String str, ResidencyDetailsInput residencyDetailsInput, InsurtechBanner insurtechBanner) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(responseId, "responseId");
        this.status = status;
        this.responseId = responseId;
        this.insuranceContinuationtoken = str;
        this.residencyDetailsInput = residencyDetailsInput;
        this.egdsBanner = insurtechBanner;
    }

    /* renamed from: a, reason: from getter */
    public final String getInsuranceContinuationtoken() {
        return this.insuranceContinuationtoken;
    }

    /* renamed from: b, reason: from getter */
    public final ResidencyDetailsInput getResidencyDetailsInput() {
        return this.residencyDetailsInput;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getResponseId() {
        return this.responseId;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final jt1 getStatus() {
        return this.status;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsurtechShoppingResponseModel)) {
            return false;
        }
        InsurtechShoppingResponseModel insurtechShoppingResponseModel = (InsurtechShoppingResponseModel) other;
        return this.status == insurtechShoppingResponseModel.status && Intrinsics.m123810e(this.responseId, insurtechShoppingResponseModel.responseId) && Intrinsics.m123810e(this.insuranceContinuationtoken, insurtechShoppingResponseModel.insuranceContinuationtoken) && Intrinsics.m123810e(this.residencyDetailsInput, insurtechShoppingResponseModel.residencyDetailsInput) && Intrinsics.m123810e(this.egdsBanner, insurtechShoppingResponseModel.egdsBanner);
    }

    public int hashCode() {
        int iHashCode = ((this.status.hashCode() * 31) + this.responseId.hashCode()) * 31;
        String str = this.insuranceContinuationtoken;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ResidencyDetailsInput residencyDetailsInput = this.residencyDetailsInput;
        int iHashCode3 = (iHashCode2 + (residencyDetailsInput == null ? 0 : residencyDetailsInput.hashCode())) * 31;
        InsurtechBanner insurtechBanner = this.egdsBanner;
        return iHashCode3 + (insurtechBanner != null ? insurtechBanner.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "InsurtechShoppingResponseModel(status=" + this.status + ", responseId=" + this.responseId + ", insuranceContinuationtoken=" + this.insuranceContinuationtoken + ", residencyDetailsInput=" + this.residencyDetailsInput + ", egdsBanner=" + this.egdsBanner + ")";
    }
}
