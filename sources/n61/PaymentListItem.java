package n61;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentListItem.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u0011B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u0015R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\t\"\u0004\b\u0018\u0010\u0015R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\t\"\u0004\b\u001b\u0010\u0015¨\u0006\u001d"}, m122960d2 = {"Ln61/e;", "", "", "paymentMethod", "paymentMethodClass", "paymentMethodSubclass", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getPaymentMethod", "setPaymentMethod", "(Ljava/lang/String;)V", "b", "getPaymentMethodClass", "setPaymentMethodClass", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getPaymentMethodSubclass", "setPaymentMethodSubclass", "d", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n61.e, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class PaymentListItem {

    /* renamed from: e */
    public static final int f215254e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("payment_method")
    public String paymentMethod;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("payment_method_class")
    public String paymentMethodClass;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("payment_method_subclass")
    public String paymentMethodSubclass;

    public PaymentListItem() {
        this(null, null, null, 7, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentListItem)) {
            return false;
        }
        PaymentListItem paymentListItem = (PaymentListItem) other;
        return Intrinsics.m123810e(this.paymentMethod, paymentListItem.paymentMethod) && Intrinsics.m123810e(this.paymentMethodClass, paymentListItem.paymentMethodClass) && Intrinsics.m123810e(this.paymentMethodSubclass, paymentListItem.paymentMethodSubclass);
    }

    public int hashCode() {
        String str = this.paymentMethod;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.paymentMethodClass;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.paymentMethodSubclass;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PaymentListItem(paymentMethod=" + this.paymentMethod + ", paymentMethodClass=" + this.paymentMethodClass + ", paymentMethodSubclass=" + this.paymentMethodSubclass + ")";
    }

    public PaymentListItem(String str, String str2, String str3) {
        this.paymentMethod = str;
        this.paymentMethodClass = str2;
        this.paymentMethodSubclass = str3;
    }

    public /* synthetic */ PaymentListItem(String str, String str2, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3);
    }
}
