package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsurtechUpdateProductSelectionRequestInput.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\rR\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001d\u0010\r¨\u0006\u001e"}, m122960d2 = {"Lmd0/rw1;", "", "Lmd0/qw1;", "operationType", "", "productId", "Lma/w0;", "Lmd0/lu1;", "productType", "responseId", "<init>", "(Lmd0/qw1;Ljava/lang/String;Lma/w0;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/qw1;", "()Lmd0/qw1;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "()Lma/w0;", "d", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.rw1, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class InsurtechUpdateProductSelectionRequestInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final qw1 operationType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String productId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<lu1> productType;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String responseId;

    /* JADX WARN: Multi-variable type inference failed */
    public InsurtechUpdateProductSelectionRequestInput(@NotNull qw1 operationType, @NotNull String productId, @NotNull AbstractC46506w0<? extends lu1> productType, @NotNull String responseId) {
        Intrinsics.checkNotNullParameter(operationType, "operationType");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(productType, "productType");
        Intrinsics.checkNotNullParameter(responseId, "responseId");
        this.operationType = operationType;
        this.productId = productId;
        this.productType = productType;
        this.responseId = responseId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final qw1 getOperationType() {
        return this.operationType;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<lu1> m157003c() {
        return this.productType;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getResponseId() {
        return this.responseId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsurtechUpdateProductSelectionRequestInput)) {
            return false;
        }
        InsurtechUpdateProductSelectionRequestInput insurtechUpdateProductSelectionRequestInput = (InsurtechUpdateProductSelectionRequestInput) other;
        return this.operationType == insurtechUpdateProductSelectionRequestInput.operationType && Intrinsics.m123810e(this.productId, insurtechUpdateProductSelectionRequestInput.productId) && Intrinsics.m123810e(this.productType, insurtechUpdateProductSelectionRequestInput.productType) && Intrinsics.m123810e(this.responseId, insurtechUpdateProductSelectionRequestInput.responseId);
    }

    public int hashCode() {
        return (((((this.operationType.hashCode() * 31) + this.productId.hashCode()) * 31) + this.productType.hashCode()) * 31) + this.responseId.hashCode();
    }

    @NotNull
    public String toString() {
        return "InsurtechUpdateProductSelectionRequestInput(operationType=" + this.operationType + ", productId=" + this.productId + ", productType=" + this.productType + ", responseId=" + this.responseId + ")";
    }

    public /* synthetic */ InsurtechUpdateProductSelectionRequestInput(qw1 qw1Var, String str, AbstractC46506w0 abstractC46506w0, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(qw1Var, str, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, str2);
    }
}
