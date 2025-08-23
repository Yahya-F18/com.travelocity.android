package ma2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PostPurchaseSignals.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0081\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004R\u001a\u0010\u0016\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lma2/g;", "Lma2/u;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "getModuleName", "moduleName", "Lma2/f;", "d", "Lma2/f;", "b", "()Lma2/f;", "payload", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ma2.g, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PaymentTokenizationResultSignal extends AbstractC46536u {

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String moduleName;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final C46521f payload;

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: b, reason: from getter */
    public C46521f getPayload() {
        return this.payload;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentTokenizationResultSignal)) {
            return false;
        }
        PaymentTokenizationResultSignal paymentTokenizationResultSignal = (PaymentTokenizationResultSignal) other;
        return Intrinsics.m123810e(this.moduleName, paymentTokenizationResultSignal.moduleName) && Intrinsics.m123810e(this.payload, paymentTokenizationResultSignal.payload);
    }

    public int hashCode() {
        return (this.moduleName.hashCode() * 31) + this.payload.hashCode();
    }

    @NotNull
    public String toString() {
        return "PaymentTokenizationResultSignal(moduleName=" + this.moduleName + ", payload=" + this.payload + ")";
    }
}
