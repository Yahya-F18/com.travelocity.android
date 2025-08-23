package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ie.EgdsMaxLengthInputValidation;
import ie.EgdsMinLengthInputValidation;
import ie.EgdsRegexInputValidationFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgdsCreditCardInputValidation.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u0012R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001b\u0010(R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b\u001e\u0010/¨\u00060"}, m122960d2 = {"Lre/lt;", "Lma/m0;", "", "__typename", "errorMessage", "Lie/k;", "egdsMinLengthInputValidation", "Lie/i;", "egdsMaxLengthInputValidation", "Lie/p;", "egdsRegexInputValidationFragment", "Lre/st;", "egdsRangeInputValidationFragment", "Lre/xt;", "egdsRequiredInputValidationFragment", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lie/k;Lie/i;Lie/p;Lre/st;Lre/xt;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "g", "e", PhoneLaunchActivity.TAG, "Lie/k;", "b", "()Lie/k;", "Lie/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lie/i;", "h", "Lie/p;", "()Lie/p;", "i", "Lre/st;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lre/st;", "j", "Lre/xt;", "()Lre/xt;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.lt, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class EgdsCreditCardInputValidation implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String errorMessage;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final EgdsMinLengthInputValidation egdsMinLengthInputValidation;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final EgdsMaxLengthInputValidation egdsMaxLengthInputValidation;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final EgdsRegexInputValidationFragment egdsRegexInputValidationFragment;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final EgdsRangeInputValidationFragment egdsRangeInputValidationFragment;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final EgdsRequiredInputValidationFragment egdsRequiredInputValidationFragment;

    public EgdsCreditCardInputValidation(@NotNull String __typename, @NotNull String errorMessage, EgdsMinLengthInputValidation egdsMinLengthInputValidation, EgdsMaxLengthInputValidation egdsMaxLengthInputValidation, EgdsRegexInputValidationFragment egdsRegexInputValidationFragment, EgdsRangeInputValidationFragment egdsRangeInputValidationFragment, EgdsRequiredInputValidationFragment egdsRequiredInputValidationFragment) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.__typename = __typename;
        this.errorMessage = errorMessage;
        this.egdsMinLengthInputValidation = egdsMinLengthInputValidation;
        this.egdsMaxLengthInputValidation = egdsMaxLengthInputValidation;
        this.egdsRegexInputValidationFragment = egdsRegexInputValidationFragment;
        this.egdsRangeInputValidationFragment = egdsRangeInputValidationFragment;
        this.egdsRequiredInputValidationFragment = egdsRequiredInputValidationFragment;
    }

    /* renamed from: a, reason: from getter */
    public final EgdsMaxLengthInputValidation getEgdsMaxLengthInputValidation() {
        return this.egdsMaxLengthInputValidation;
    }

    /* renamed from: b, reason: from getter */
    public final EgdsMinLengthInputValidation getEgdsMinLengthInputValidation() {
        return this.egdsMinLengthInputValidation;
    }

    /* renamed from: c, reason: from getter */
    public final EgdsRangeInputValidationFragment getEgdsRangeInputValidationFragment() {
        return this.egdsRangeInputValidationFragment;
    }

    /* renamed from: d, reason: from getter */
    public final EgdsRegexInputValidationFragment getEgdsRegexInputValidationFragment() {
        return this.egdsRegexInputValidationFragment;
    }

    /* renamed from: e, reason: from getter */
    public final EgdsRequiredInputValidationFragment getEgdsRequiredInputValidationFragment() {
        return this.egdsRequiredInputValidationFragment;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EgdsCreditCardInputValidation)) {
            return false;
        }
        EgdsCreditCardInputValidation egdsCreditCardInputValidation = (EgdsCreditCardInputValidation) other;
        return Intrinsics.m123810e(this.__typename, egdsCreditCardInputValidation.__typename) && Intrinsics.m123810e(this.errorMessage, egdsCreditCardInputValidation.errorMessage) && Intrinsics.m123810e(this.egdsMinLengthInputValidation, egdsCreditCardInputValidation.egdsMinLengthInputValidation) && Intrinsics.m123810e(this.egdsMaxLengthInputValidation, egdsCreditCardInputValidation.egdsMaxLengthInputValidation) && Intrinsics.m123810e(this.egdsRegexInputValidationFragment, egdsCreditCardInputValidation.egdsRegexInputValidationFragment) && Intrinsics.m123810e(this.egdsRangeInputValidationFragment, egdsCreditCardInputValidation.egdsRangeInputValidationFragment) && Intrinsics.m123810e(this.egdsRequiredInputValidationFragment, egdsCreditCardInputValidation.egdsRequiredInputValidationFragment);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = ((this.__typename.hashCode() * 31) + this.errorMessage.hashCode()) * 31;
        EgdsMinLengthInputValidation egdsMinLengthInputValidation = this.egdsMinLengthInputValidation;
        int iHashCode2 = (iHashCode + (egdsMinLengthInputValidation == null ? 0 : egdsMinLengthInputValidation.hashCode())) * 31;
        EgdsMaxLengthInputValidation egdsMaxLengthInputValidation = this.egdsMaxLengthInputValidation;
        int iHashCode3 = (iHashCode2 + (egdsMaxLengthInputValidation == null ? 0 : egdsMaxLengthInputValidation.hashCode())) * 31;
        EgdsRegexInputValidationFragment egdsRegexInputValidationFragment = this.egdsRegexInputValidationFragment;
        int iHashCode4 = (iHashCode3 + (egdsRegexInputValidationFragment == null ? 0 : egdsRegexInputValidationFragment.hashCode())) * 31;
        EgdsRangeInputValidationFragment egdsRangeInputValidationFragment = this.egdsRangeInputValidationFragment;
        int iHashCode5 = (iHashCode4 + (egdsRangeInputValidationFragment == null ? 0 : egdsRangeInputValidationFragment.hashCode())) * 31;
        EgdsRequiredInputValidationFragment egdsRequiredInputValidationFragment = this.egdsRequiredInputValidationFragment;
        return iHashCode5 + (egdsRequiredInputValidationFragment != null ? egdsRequiredInputValidationFragment.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EgdsCreditCardInputValidation(__typename=" + this.__typename + ", errorMessage=" + this.errorMessage + ", egdsMinLengthInputValidation=" + this.egdsMinLengthInputValidation + ", egdsMaxLengthInputValidation=" + this.egdsMaxLengthInputValidation + ", egdsRegexInputValidationFragment=" + this.egdsRegexInputValidationFragment + ", egdsRangeInputValidationFragment=" + this.egdsRangeInputValidationFragment + ", egdsRequiredInputValidationFragment=" + this.egdsRequiredInputValidationFragment + ")";
    }
}
