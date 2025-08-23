package p513pi;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentModuleMetaData.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lpi/g4;", "Lma/m0;", "", "countryCode", "Lpi/g4$a;", "paymentParameters", "<init>", "(Ljava/lang/String;Lpi/g4$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Lpi/g4$a;", "b", "()Lpi/g4$a;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pi.g4, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class PaymentModuleMetaData implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String countryCode;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final PaymentParameters paymentParameters;

    /* compiled from: PaymentModuleMetaData.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpi/g4$a;", "", "", "__typename", "Lpi/e4;", "paymentMetaInfoParameters", "<init>", "(Ljava/lang/String;Lpi/e4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpi/e4;", "()Lpi/e4;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pi.g4$a, reason: from toString */
    public static final /* data */ class PaymentParameters {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PaymentMetaInfoParameters paymentMetaInfoParameters;

        public PaymentParameters(@NotNull String __typename, @NotNull PaymentMetaInfoParameters paymentMetaInfoParameters) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(paymentMetaInfoParameters, "paymentMetaInfoParameters");
            this.__typename = __typename;
            this.paymentMetaInfoParameters = paymentMetaInfoParameters;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PaymentMetaInfoParameters getPaymentMetaInfoParameters() {
            return this.paymentMetaInfoParameters;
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
            if (!(other instanceof PaymentParameters)) {
                return false;
            }
            PaymentParameters paymentParameters = (PaymentParameters) other;
            return Intrinsics.m123810e(this.__typename, paymentParameters.__typename) && Intrinsics.m123810e(this.paymentMetaInfoParameters, paymentParameters.paymentMetaInfoParameters);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.paymentMetaInfoParameters.hashCode();
        }

        @NotNull
        public String toString() {
            return "PaymentParameters(__typename=" + this.__typename + ", paymentMetaInfoParameters=" + this.paymentMetaInfoParameters + ")";
        }
    }

    public PaymentModuleMetaData(@NotNull String countryCode, @NotNull PaymentParameters paymentParameters) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(paymentParameters, "paymentParameters");
        this.countryCode = countryCode;
        this.paymentParameters = paymentParameters;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final PaymentParameters getPaymentParameters() {
        return this.paymentParameters;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentModuleMetaData)) {
            return false;
        }
        PaymentModuleMetaData paymentModuleMetaData = (PaymentModuleMetaData) other;
        return Intrinsics.m123810e(this.countryCode, paymentModuleMetaData.countryCode) && Intrinsics.m123810e(this.paymentParameters, paymentModuleMetaData.paymentParameters);
    }

    public int hashCode() {
        return (this.countryCode.hashCode() * 31) + this.paymentParameters.hashCode();
    }

    @NotNull
    public String toString() {
        return "PaymentModuleMetaData(countryCode=" + this.countryCode + ", paymentParameters=" + this.paymentParameters + ")";
    }
}
