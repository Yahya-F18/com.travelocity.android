package ma2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PostPurchaseSignals.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0004HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lma2/h;", "Lma2/u;", "", "moduleName", "", "payload", "<init>", "(Ljava/lang/String;Ljava/lang/Object;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "getModuleName", "d", "Ljava/lang/Object;", "getPayload", "()Ljava/lang/Object;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ma2.h, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PaymentTokenizationSignal extends AbstractC46536u {

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String moduleName;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Object payload;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentTokenizationSignal(@NotNull String moduleName, Object obj) {
        super(moduleName, obj, null);
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        this.moduleName = moduleName;
        this.payload = obj;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentTokenizationSignal)) {
            return false;
        }
        PaymentTokenizationSignal paymentTokenizationSignal = (PaymentTokenizationSignal) other;
        return Intrinsics.m123810e(this.moduleName, paymentTokenizationSignal.moduleName) && Intrinsics.m123810e(this.payload, paymentTokenizationSignal.payload);
    }

    @Override // vj0.InterfaceC77834c
    public Object getPayload() {
        return this.payload;
    }

    public int hashCode() {
        int iHashCode = this.moduleName.hashCode() * 31;
        Object obj = this.payload;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    @NotNull
    public String toString() {
        return "PaymentTokenizationSignal(moduleName=" + this.moduleName + ", payload=" + this.payload + ")";
    }
}
