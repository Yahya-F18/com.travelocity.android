package re;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgdsCreditCardApplicationEmailInputField.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u0014\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\f\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lre/xs;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "get__typename", "__typename", "Lre/lt;", "b", "Lre/lt;", "()Lre/lt;", "egdsCreditCardInputValidation", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.xs, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class Validation {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EgdsCreditCardInputValidation egdsCreditCardInputValidation;

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EgdsCreditCardInputValidation getEgdsCreditCardInputValidation() {
        return this.egdsCreditCardInputValidation;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Validation)) {
            return false;
        }
        Validation validation = (Validation) other;
        return Intrinsics.m123810e(this.__typename, validation.__typename) && Intrinsics.m123810e(this.egdsCreditCardInputValidation, validation.egdsCreditCardInputValidation);
    }

    public int hashCode() {
        return (this.__typename.hashCode() * 31) + this.egdsCreditCardInputValidation.hashCode();
    }

    @NotNull
    public String toString() {
        return "Validation(__typename=" + this.__typename + ", egdsCreditCardInputValidation=" + this.egdsCreditCardInputValidation + ")";
    }
}
