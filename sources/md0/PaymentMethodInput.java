package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentMethodInput.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R%\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lmd0/lp2;", "", "Lma/w0;", "", "Lmd0/jp2;", "data", "Lmd0/mp2;", "paymentMethodType", "<init>", "(Lma/w0;Lmd0/mp2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", "Lmd0/mp2;", "()Lmd0/mp2;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.lp2, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class PaymentMethodInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<PaymentMethodAttributeInput>> data;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final mp2 paymentMethodType;

    /* JADX WARN: Multi-variable type inference failed */
    public PaymentMethodInput(@NotNull AbstractC46506w0<? extends List<PaymentMethodAttributeInput>> data, @NotNull mp2 paymentMethodType) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(paymentMethodType, "paymentMethodType");
        this.data = data;
        this.paymentMethodType = paymentMethodType;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<List<PaymentMethodAttributeInput>> m153393a() {
        return this.data;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final mp2 getPaymentMethodType() {
        return this.paymentMethodType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentMethodInput)) {
            return false;
        }
        PaymentMethodInput paymentMethodInput = (PaymentMethodInput) other;
        return Intrinsics.m123810e(this.data, paymentMethodInput.data) && this.paymentMethodType == paymentMethodInput.paymentMethodType;
    }

    public int hashCode() {
        return (this.data.hashCode() * 31) + this.paymentMethodType.hashCode();
    }

    @NotNull
    public String toString() {
        return "PaymentMethodInput(data=" + this.data + ", paymentMethodType=" + this.paymentMethodType + ")";
    }

    public /* synthetic */ PaymentMethodInput(AbstractC46506w0 abstractC46506w0, mp2 mp2Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, mp2Var);
    }
}
