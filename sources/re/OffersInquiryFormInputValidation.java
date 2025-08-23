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

/* compiled from: OffersInquiryFormInputValidation.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001c\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b\u0019\u0010*¨\u0006+"}, m122960d2 = {"Lre/l40;", "Lma/m0;", "", "__typename", "errorMessage", "Lie/k;", "egdsMinLengthInputValidation", "Lie/i;", "egdsMaxLengthInputValidation", "Lie/p;", "egdsRegexInputValidationFragment", "Lre/wt;", "egdsRequiredInputValidation", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lie/k;Lie/i;Lie/p;Lre/wt;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "e", "Lie/k;", "b", "()Lie/k;", "g", "Lie/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lie/i;", "h", "Lie/p;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lie/p;", "i", "Lre/wt;", "()Lre/wt;", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.l40, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class OffersInquiryFormInputValidation implements InterfaceC46486m0 {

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
    public final EgdsRequiredInputValidation egdsRequiredInputValidation;

    public OffersInquiryFormInputValidation(@NotNull String __typename, @NotNull String errorMessage, EgdsMinLengthInputValidation egdsMinLengthInputValidation, EgdsMaxLengthInputValidation egdsMaxLengthInputValidation, EgdsRegexInputValidationFragment egdsRegexInputValidationFragment, EgdsRequiredInputValidation egdsRequiredInputValidation) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.__typename = __typename;
        this.errorMessage = errorMessage;
        this.egdsMinLengthInputValidation = egdsMinLengthInputValidation;
        this.egdsMaxLengthInputValidation = egdsMaxLengthInputValidation;
        this.egdsRegexInputValidationFragment = egdsRegexInputValidationFragment;
        this.egdsRequiredInputValidation = egdsRequiredInputValidation;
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
    public final EgdsRegexInputValidationFragment getEgdsRegexInputValidationFragment() {
        return this.egdsRegexInputValidationFragment;
    }

    /* renamed from: d, reason: from getter */
    public final EgdsRequiredInputValidation getEgdsRequiredInputValidation() {
        return this.egdsRequiredInputValidation;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OffersInquiryFormInputValidation)) {
            return false;
        }
        OffersInquiryFormInputValidation offersInquiryFormInputValidation = (OffersInquiryFormInputValidation) other;
        return Intrinsics.m123810e(this.__typename, offersInquiryFormInputValidation.__typename) && Intrinsics.m123810e(this.errorMessage, offersInquiryFormInputValidation.errorMessage) && Intrinsics.m123810e(this.egdsMinLengthInputValidation, offersInquiryFormInputValidation.egdsMinLengthInputValidation) && Intrinsics.m123810e(this.egdsMaxLengthInputValidation, offersInquiryFormInputValidation.egdsMaxLengthInputValidation) && Intrinsics.m123810e(this.egdsRegexInputValidationFragment, offersInquiryFormInputValidation.egdsRegexInputValidationFragment) && Intrinsics.m123810e(this.egdsRequiredInputValidation, offersInquiryFormInputValidation.egdsRequiredInputValidation);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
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
        EgdsRequiredInputValidation egdsRequiredInputValidation = this.egdsRequiredInputValidation;
        return iHashCode4 + (egdsRequiredInputValidation != null ? egdsRequiredInputValidation.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OffersInquiryFormInputValidation(__typename=" + this.__typename + ", errorMessage=" + this.errorMessage + ", egdsMinLengthInputValidation=" + this.egdsMinLengthInputValidation + ", egdsMaxLengthInputValidation=" + this.egdsMaxLengthInputValidation + ", egdsRegexInputValidationFragment=" + this.egdsRegexInputValidationFragment + ", egdsRequiredInputValidation=" + this.egdsRequiredInputValidation + ")";
    }
}
