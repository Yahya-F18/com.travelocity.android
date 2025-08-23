package p513pi;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.lq2;
import md0.mp2;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardPaymentFop.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u001e%BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b!\u0010+\u001a\u0004\b\u001f\u0010,R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b#\u0010/R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b'\u00102R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b\u001c\u00105¨\u00066"}, m122960d2 = {"Lpi/i;", "Lma/m0;", "", "id", "Lmd0/lq2;", "state", "Lpi/i$a;", "paymentAmount", "Lmd0/mp2;", "paymentMethod", "", "paymentSubMethods", "", "rank", "", "splittable", "Lpi/i$b;", "paymentMethodAttribute", "<init>", "(Ljava/lang/String;Lmd0/lq2;Lpi/i$a;Lmd0/mp2;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Boolean;Lpi/i$b;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Lmd0/lq2;", "h", "()Lmd0/lq2;", PhoneLaunchActivity.TAG, "Lpi/i$a;", "b", "()Lpi/i$a;", "g", "Lmd0/mp2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/mp2;", "Ljava/util/List;", "()Ljava/util/List;", "i", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "j", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "k", "Lpi/i$b;", "()Lpi/i$b;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pi.i, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class CreditCardPaymentFop implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final lq2 state;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final PaymentAmount paymentAmount;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final mp2 paymentMethod;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<String> paymentSubMethods;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Integer rank;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final Boolean splittable;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final PaymentMethodAttribute paymentMethodAttribute;

    /* compiled from: CreditCardPaymentFop.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpi/i$a;", "", "", "__typename", "Lpi/w4;", "paymentPriceDetails", "<init>", "(Ljava/lang/String;Lpi/w4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpi/w4;", "()Lpi/w4;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pi.i$a, reason: from toString */
    public static final /* data */ class PaymentAmount {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PaymentPriceDetails paymentPriceDetails;

        public PaymentAmount(@NotNull String __typename, @NotNull PaymentPriceDetails paymentPriceDetails) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(paymentPriceDetails, "paymentPriceDetails");
            this.__typename = __typename;
            this.paymentPriceDetails = paymentPriceDetails;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PaymentPriceDetails getPaymentPriceDetails() {
            return this.paymentPriceDetails;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaymentAmount)) {
                return false;
            }
            PaymentAmount paymentAmount = (PaymentAmount) other;
            return Intrinsics.m123810e(this.__typename, paymentAmount.__typename) && Intrinsics.m123810e(this.paymentPriceDetails, paymentAmount.paymentPriceDetails);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.paymentPriceDetails.hashCode();
        }

        @NotNull
        public String toString() {
            return "PaymentAmount(__typename=" + this.__typename + ", paymentPriceDetails=" + this.paymentPriceDetails + ")";
        }
    }

    /* compiled from: CreditCardPaymentFop.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpi/i$b;", "", "", "__typename", "Lpi/m;", "creditCardPaymentMethodAttribute", "<init>", "(Ljava/lang/String;Lpi/m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpi/m;", "()Lpi/m;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pi.i$b, reason: from toString */
    public static final /* data */ class PaymentMethodAttribute {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final CreditCardPaymentMethodAttribute creditCardPaymentMethodAttribute;

        public PaymentMethodAttribute(@NotNull String __typename, CreditCardPaymentMethodAttribute creditCardPaymentMethodAttribute) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.creditCardPaymentMethodAttribute = creditCardPaymentMethodAttribute;
        }

        /* renamed from: a, reason: from getter */
        public final CreditCardPaymentMethodAttribute getCreditCardPaymentMethodAttribute() {
            return this.creditCardPaymentMethodAttribute;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaymentMethodAttribute)) {
                return false;
            }
            PaymentMethodAttribute paymentMethodAttribute = (PaymentMethodAttribute) other;
            return Intrinsics.m123810e(this.__typename, paymentMethodAttribute.__typename) && Intrinsics.m123810e(this.creditCardPaymentMethodAttribute, paymentMethodAttribute.creditCardPaymentMethodAttribute);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            CreditCardPaymentMethodAttribute creditCardPaymentMethodAttribute = this.creditCardPaymentMethodAttribute;
            return iHashCode + (creditCardPaymentMethodAttribute == null ? 0 : creditCardPaymentMethodAttribute.hashCode());
        }

        @NotNull
        public String toString() {
            return "PaymentMethodAttribute(__typename=" + this.__typename + ", creditCardPaymentMethodAttribute=" + this.creditCardPaymentMethodAttribute + ")";
        }
    }

    public CreditCardPaymentFop(@NotNull String id4, @NotNull lq2 state, PaymentAmount paymentAmount, @NotNull mp2 paymentMethod, List<String> list, Integer num, Boolean bool, @NotNull PaymentMethodAttribute paymentMethodAttribute) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(paymentMethod, "paymentMethod");
        Intrinsics.checkNotNullParameter(paymentMethodAttribute, "paymentMethodAttribute");
        this.id = id4;
        this.state = state;
        this.paymentAmount = paymentAmount;
        this.paymentMethod = paymentMethod;
        this.paymentSubMethods = list;
        this.rank = num;
        this.splittable = bool;
        this.paymentMethodAttribute = paymentMethodAttribute;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: b, reason: from getter */
    public final PaymentAmount getPaymentAmount() {
        return this.paymentAmount;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final mp2 getPaymentMethod() {
        return this.paymentMethod;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final PaymentMethodAttribute getPaymentMethodAttribute() {
        return this.paymentMethodAttribute;
    }

    /* renamed from: e */
    public final List<String> m187807e() {
        return this.paymentSubMethods;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreditCardPaymentFop)) {
            return false;
        }
        CreditCardPaymentFop creditCardPaymentFop = (CreditCardPaymentFop) other;
        return Intrinsics.m123810e(this.id, creditCardPaymentFop.id) && this.state == creditCardPaymentFop.state && Intrinsics.m123810e(this.paymentAmount, creditCardPaymentFop.paymentAmount) && this.paymentMethod == creditCardPaymentFop.paymentMethod && Intrinsics.m123810e(this.paymentSubMethods, creditCardPaymentFop.paymentSubMethods) && Intrinsics.m123810e(this.rank, creditCardPaymentFop.rank) && Intrinsics.m123810e(this.splittable, creditCardPaymentFop.splittable) && Intrinsics.m123810e(this.paymentMethodAttribute, creditCardPaymentFop.paymentMethodAttribute);
    }

    /* renamed from: f, reason: from getter */
    public final Integer getRank() {
        return this.rank;
    }

    /* renamed from: g, reason: from getter */
    public final Boolean getSplittable() {
        return this.splittable;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final lq2 getState() {
        return this.state;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.state.hashCode()) * 31;
        PaymentAmount paymentAmount = this.paymentAmount;
        int iHashCode2 = (((iHashCode + (paymentAmount == null ? 0 : paymentAmount.hashCode())) * 31) + this.paymentMethod.hashCode()) * 31;
        List<String> list = this.paymentSubMethods;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.rank;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.splittable;
        return ((iHashCode4 + (bool != null ? bool.hashCode() : 0)) * 31) + this.paymentMethodAttribute.hashCode();
    }

    @NotNull
    public String toString() {
        return "CreditCardPaymentFop(id=" + this.id + ", state=" + this.state + ", paymentAmount=" + this.paymentAmount + ", paymentMethod=" + this.paymentMethod + ", paymentSubMethods=" + this.paymentSubMethods + ", rank=" + this.rank + ", splittable=" + this.splittable + ", paymentMethodAttribute=" + this.paymentMethodAttribute + ")";
    }
}
