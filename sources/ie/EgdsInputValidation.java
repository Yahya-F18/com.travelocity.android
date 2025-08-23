package ie;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgdsInputValidation.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u0017\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Lie/g;", "Lma/m0;", "", "__typename", "errorMessage", "Lie/k;", "egdsMinLengthInputValidation", "Lie/i;", "egdsMaxLengthInputValidation", "Lie/p;", "egdsRegexInputValidationFragment", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lie/k;Lie/i;Lie/p;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "Lie/k;", "b", "()Lie/k;", "g", "Lie/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lie/i;", "h", "Lie/p;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lie/p;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ie.g, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class EgdsInputValidation implements InterfaceC46486m0 {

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

    public EgdsInputValidation(@NotNull String __typename, @NotNull String errorMessage, EgdsMinLengthInputValidation egdsMinLengthInputValidation, EgdsMaxLengthInputValidation egdsMaxLengthInputValidation, EgdsRegexInputValidationFragment egdsRegexInputValidationFragment) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.__typename = __typename;
        this.errorMessage = errorMessage;
        this.egdsMinLengthInputValidation = egdsMinLengthInputValidation;
        this.egdsMaxLengthInputValidation = egdsMaxLengthInputValidation;
        this.egdsRegexInputValidationFragment = egdsRegexInputValidationFragment;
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

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EgdsInputValidation)) {
            return false;
        }
        EgdsInputValidation egdsInputValidation = (EgdsInputValidation) other;
        return Intrinsics.m123810e(this.__typename, egdsInputValidation.__typename) && Intrinsics.m123810e(this.errorMessage, egdsInputValidation.errorMessage) && Intrinsics.m123810e(this.egdsMinLengthInputValidation, egdsInputValidation.egdsMinLengthInputValidation) && Intrinsics.m123810e(this.egdsMaxLengthInputValidation, egdsInputValidation.egdsMaxLengthInputValidation) && Intrinsics.m123810e(this.egdsRegexInputValidationFragment, egdsInputValidation.egdsRegexInputValidationFragment);
    }

    public int hashCode() {
        int iHashCode = ((this.__typename.hashCode() * 31) + this.errorMessage.hashCode()) * 31;
        EgdsMinLengthInputValidation egdsMinLengthInputValidation = this.egdsMinLengthInputValidation;
        int iHashCode2 = (iHashCode + (egdsMinLengthInputValidation == null ? 0 : egdsMinLengthInputValidation.hashCode())) * 31;
        EgdsMaxLengthInputValidation egdsMaxLengthInputValidation = this.egdsMaxLengthInputValidation;
        int iHashCode3 = (iHashCode2 + (egdsMaxLengthInputValidation == null ? 0 : egdsMaxLengthInputValidation.hashCode())) * 31;
        EgdsRegexInputValidationFragment egdsRegexInputValidationFragment = this.egdsRegexInputValidationFragment;
        return iHashCode3 + (egdsRegexInputValidationFragment != null ? egdsRegexInputValidationFragment.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EgdsInputValidation(__typename=" + this.__typename + ", errorMessage=" + this.errorMessage + ", egdsMinLengthInputValidation=" + this.egdsMinLengthInputValidation + ", egdsMaxLengthInputValidation=" + this.egdsMaxLengthInputValidation + ", egdsRegexInputValidationFragment=" + this.egdsRegexInputValidationFragment + ")";
    }
}
