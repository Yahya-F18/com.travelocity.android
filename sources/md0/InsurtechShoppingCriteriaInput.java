package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsurtechShoppingCriteriaInput.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001c\u0010\u001bR\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001d\u0010\u001b¨\u0006\u001e"}, m122960d2 = {"Lmd0/iv1;", "", "Lmd0/jv1;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Lma/w0;", "", "insuranceContinuationToken", "Lmd0/lu1;", "productType", "Lmd0/l53;", "residencyDetails", "<init>", "(Lmd0/jv1;Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/jv1;", "()Lmd0/jv1;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.iv1, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class InsurtechShoppingCriteriaInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final InsurtechShoppingIdentifierInput identifier;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> insuranceContinuationToken;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<lu1> productType;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ResidencyDetailsInput> residencyDetails;

    /* JADX WARN: Multi-variable type inference failed */
    public InsurtechShoppingCriteriaInput(@NotNull InsurtechShoppingIdentifierInput identifier, @NotNull AbstractC46506w0<String> insuranceContinuationToken, @NotNull AbstractC46506w0<? extends lu1> productType, @NotNull AbstractC46506w0<ResidencyDetailsInput> residencyDetails) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(insuranceContinuationToken, "insuranceContinuationToken");
        Intrinsics.checkNotNullParameter(productType, "productType");
        Intrinsics.checkNotNullParameter(residencyDetails, "residencyDetails");
        this.identifier = identifier;
        this.insuranceContinuationToken = insuranceContinuationToken;
        this.productType = productType;
        this.residencyDetails = residencyDetails;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final InsurtechShoppingIdentifierInput getIdentifier() {
        return this.identifier;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m151812b() {
        return this.insuranceContinuationToken;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<lu1> m151813c() {
        return this.productType;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<ResidencyDetailsInput> m151814d() {
        return this.residencyDetails;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsurtechShoppingCriteriaInput)) {
            return false;
        }
        InsurtechShoppingCriteriaInput insurtechShoppingCriteriaInput = (InsurtechShoppingCriteriaInput) other;
        return Intrinsics.m123810e(this.identifier, insurtechShoppingCriteriaInput.identifier) && Intrinsics.m123810e(this.insuranceContinuationToken, insurtechShoppingCriteriaInput.insuranceContinuationToken) && Intrinsics.m123810e(this.productType, insurtechShoppingCriteriaInput.productType) && Intrinsics.m123810e(this.residencyDetails, insurtechShoppingCriteriaInput.residencyDetails);
    }

    public int hashCode() {
        return (((((this.identifier.hashCode() * 31) + this.insuranceContinuationToken.hashCode()) * 31) + this.productType.hashCode()) * 31) + this.residencyDetails.hashCode();
    }

    @NotNull
    public String toString() {
        return "InsurtechShoppingCriteriaInput(identifier=" + this.identifier + ", insuranceContinuationToken=" + this.insuranceContinuationToken + ", productType=" + this.productType + ", residencyDetails=" + this.residencyDetails + ")";
    }

    public /* synthetic */ InsurtechShoppingCriteriaInput(InsurtechShoppingIdentifierInput insurtechShoppingIdentifierInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(insurtechShoppingIdentifierInput, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03);
    }
}
