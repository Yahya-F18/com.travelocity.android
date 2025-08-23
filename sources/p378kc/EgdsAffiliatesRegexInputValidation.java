package p378kc;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgdsAffiliatesRegexInputValidation.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lkc/gz;", "Lma/m0;", "", "__typename", "Lkc/vy;", "egdsAffiliateMaxLengthInputValidation", "Lkc/xy;", "egdsAffiliateMinLengthInputValidation", "Lkc/zy;", "egdsAffiliateRequiredInputValidation", "<init>", "(Ljava/lang/String;Lkc/vy;Lkc/xy;Lkc/zy;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lkc/vy;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkc/vy;", PhoneLaunchActivity.TAG, "Lkc/xy;", "b", "()Lkc/xy;", "g", "Lkc/zy;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkc/zy;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.gz, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class EgdsAffiliatesRegexInputValidation implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final EgdsAffiliateMaxLengthInputValidation egdsAffiliateMaxLengthInputValidation;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final EgdsAffiliateMinLengthInputValidation egdsAffiliateMinLengthInputValidation;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final EgdsAffiliateRequiredInputValidation egdsAffiliateRequiredInputValidation;

    public EgdsAffiliatesRegexInputValidation(@NotNull String __typename, EgdsAffiliateMaxLengthInputValidation egdsAffiliateMaxLengthInputValidation, EgdsAffiliateMinLengthInputValidation egdsAffiliateMinLengthInputValidation, EgdsAffiliateRequiredInputValidation egdsAffiliateRequiredInputValidation) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.egdsAffiliateMaxLengthInputValidation = egdsAffiliateMaxLengthInputValidation;
        this.egdsAffiliateMinLengthInputValidation = egdsAffiliateMinLengthInputValidation;
        this.egdsAffiliateRequiredInputValidation = egdsAffiliateRequiredInputValidation;
    }

    /* renamed from: a, reason: from getter */
    public final EgdsAffiliateMaxLengthInputValidation getEgdsAffiliateMaxLengthInputValidation() {
        return this.egdsAffiliateMaxLengthInputValidation;
    }

    /* renamed from: b, reason: from getter */
    public final EgdsAffiliateMinLengthInputValidation getEgdsAffiliateMinLengthInputValidation() {
        return this.egdsAffiliateMinLengthInputValidation;
    }

    /* renamed from: c, reason: from getter */
    public final EgdsAffiliateRequiredInputValidation getEgdsAffiliateRequiredInputValidation() {
        return this.egdsAffiliateRequiredInputValidation;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EgdsAffiliatesRegexInputValidation)) {
            return false;
        }
        EgdsAffiliatesRegexInputValidation egdsAffiliatesRegexInputValidation = (EgdsAffiliatesRegexInputValidation) other;
        return Intrinsics.m123810e(this.__typename, egdsAffiliatesRegexInputValidation.__typename) && Intrinsics.m123810e(this.egdsAffiliateMaxLengthInputValidation, egdsAffiliatesRegexInputValidation.egdsAffiliateMaxLengthInputValidation) && Intrinsics.m123810e(this.egdsAffiliateMinLengthInputValidation, egdsAffiliatesRegexInputValidation.egdsAffiliateMinLengthInputValidation) && Intrinsics.m123810e(this.egdsAffiliateRequiredInputValidation, egdsAffiliatesRegexInputValidation.egdsAffiliateRequiredInputValidation);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        EgdsAffiliateMaxLengthInputValidation egdsAffiliateMaxLengthInputValidation = this.egdsAffiliateMaxLengthInputValidation;
        int iHashCode2 = (iHashCode + (egdsAffiliateMaxLengthInputValidation == null ? 0 : egdsAffiliateMaxLengthInputValidation.hashCode())) * 31;
        EgdsAffiliateMinLengthInputValidation egdsAffiliateMinLengthInputValidation = this.egdsAffiliateMinLengthInputValidation;
        int iHashCode3 = (iHashCode2 + (egdsAffiliateMinLengthInputValidation == null ? 0 : egdsAffiliateMinLengthInputValidation.hashCode())) * 31;
        EgdsAffiliateRequiredInputValidation egdsAffiliateRequiredInputValidation = this.egdsAffiliateRequiredInputValidation;
        return iHashCode3 + (egdsAffiliateRequiredInputValidation != null ? egdsAffiliateRequiredInputValidation.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EgdsAffiliatesRegexInputValidation(__typename=" + this.__typename + ", egdsAffiliateMaxLengthInputValidation=" + this.egdsAffiliateMaxLengthInputValidation + ", egdsAffiliateMinLengthInputValidation=" + this.egdsAffiliateMinLengthInputValidation + ", egdsAffiliateRequiredInputValidation=" + this.egdsAffiliateRequiredInputValidation + ")";
    }
}
