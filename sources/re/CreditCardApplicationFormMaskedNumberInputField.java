package re;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardApplicationFormMaskedNumberInputField.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\t¨\u0006\u0019"}, m122960d2 = {"Lre/ml;", "Lma/m0;", "Lre/ml$a;", "input", "", "masking", "<init>", "(Lre/ml$a;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lre/ml$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lre/ml$a;", "e", "Ljava/lang/String;", "b", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.ml, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class CreditCardApplicationFormMaskedNumberInputField implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Input input;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String masking;

    /* compiled from: CreditCardApplicationFormMaskedNumberInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/ml$a;", "", "", "__typename", "Lre/ys;", "egdsCreditCardApplicationNumberInputField", "<init>", "(Ljava/lang/String;Lre/ys;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/ys;", "()Lre/ys;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.ml$a, reason: from toString */
    public static final /* data */ class Input {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsCreditCardApplicationNumberInputField egdsCreditCardApplicationNumberInputField;

        public Input(@NotNull String __typename, @NotNull EgdsCreditCardApplicationNumberInputField egdsCreditCardApplicationNumberInputField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsCreditCardApplicationNumberInputField, "egdsCreditCardApplicationNumberInputField");
            this.__typename = __typename;
            this.egdsCreditCardApplicationNumberInputField = egdsCreditCardApplicationNumberInputField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsCreditCardApplicationNumberInputField getEgdsCreditCardApplicationNumberInputField() {
            return this.egdsCreditCardApplicationNumberInputField;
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
            if (!(other instanceof Input)) {
                return false;
            }
            Input input = (Input) other;
            return Intrinsics.m123810e(this.__typename, input.__typename) && Intrinsics.m123810e(this.egdsCreditCardApplicationNumberInputField, input.egdsCreditCardApplicationNumberInputField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsCreditCardApplicationNumberInputField.hashCode();
        }

        @NotNull
        public String toString() {
            return "Input(__typename=" + this.__typename + ", egdsCreditCardApplicationNumberInputField=" + this.egdsCreditCardApplicationNumberInputField + ")";
        }
    }

    public CreditCardApplicationFormMaskedNumberInputField(@NotNull Input input, @NotNull String masking) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(masking, "masking");
        this.input = input;
        this.masking = masking;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Input getInput() {
        return this.input;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getMasking() {
        return this.masking;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreditCardApplicationFormMaskedNumberInputField)) {
            return false;
        }
        CreditCardApplicationFormMaskedNumberInputField creditCardApplicationFormMaskedNumberInputField = (CreditCardApplicationFormMaskedNumberInputField) other;
        return Intrinsics.m123810e(this.input, creditCardApplicationFormMaskedNumberInputField.input) && Intrinsics.m123810e(this.masking, creditCardApplicationFormMaskedNumberInputField.masking);
    }

    public int hashCode() {
        return (this.input.hashCode() * 31) + this.masking.hashCode();
    }

    @NotNull
    public String toString() {
        return "CreditCardApplicationFormMaskedNumberInputField(input=" + this.input + ", masking=" + this.masking + ")";
    }
}
