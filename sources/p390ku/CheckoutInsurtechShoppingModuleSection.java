package p390ku;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutInsurtechShoppingModuleSection.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u0018\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Lku/a;", "Lma/m0;", "", "__typename", "Lku/u0;", "insurtechBenefitSection", "Lku/t7;", "insurtechSelectionButtonSection", "Lku/wa;", "insurtechTextWrapper", "Lku/a8;", "insurtechSelectionSection", "<init>", "(Ljava/lang/String;Lku/u0;Lku/t7;Lku/wa;Lku/a8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lku/u0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lku/u0;", PhoneLaunchActivity.TAG, "Lku/t7;", "b", "()Lku/t7;", "g", "Lku/wa;", "()Lku/wa;", "h", "Lku/a8;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lku/a8;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ku.a, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class CheckoutInsurtechShoppingModuleSection implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final InsurtechBenefitSection insurtechBenefitSection;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final InsurtechSelectionButtonSection insurtechSelectionButtonSection;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final InsurtechTextWrapper insurtechTextWrapper;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final InsurtechSelectionSection insurtechSelectionSection;

    public CheckoutInsurtechShoppingModuleSection(@NotNull String __typename, InsurtechBenefitSection insurtechBenefitSection, InsurtechSelectionButtonSection insurtechSelectionButtonSection, InsurtechTextWrapper insurtechTextWrapper, InsurtechSelectionSection insurtechSelectionSection) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.insurtechBenefitSection = insurtechBenefitSection;
        this.insurtechSelectionButtonSection = insurtechSelectionButtonSection;
        this.insurtechTextWrapper = insurtechTextWrapper;
        this.insurtechSelectionSection = insurtechSelectionSection;
    }

    /* renamed from: a, reason: from getter */
    public final InsurtechBenefitSection getInsurtechBenefitSection() {
        return this.insurtechBenefitSection;
    }

    /* renamed from: b, reason: from getter */
    public final InsurtechSelectionButtonSection getInsurtechSelectionButtonSection() {
        return this.insurtechSelectionButtonSection;
    }

    /* renamed from: c, reason: from getter */
    public final InsurtechSelectionSection getInsurtechSelectionSection() {
        return this.insurtechSelectionSection;
    }

    /* renamed from: d, reason: from getter */
    public final InsurtechTextWrapper getInsurtechTextWrapper() {
        return this.insurtechTextWrapper;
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
        if (!(other instanceof CheckoutInsurtechShoppingModuleSection)) {
            return false;
        }
        CheckoutInsurtechShoppingModuleSection checkoutInsurtechShoppingModuleSection = (CheckoutInsurtechShoppingModuleSection) other;
        return Intrinsics.m123810e(this.__typename, checkoutInsurtechShoppingModuleSection.__typename) && Intrinsics.m123810e(this.insurtechBenefitSection, checkoutInsurtechShoppingModuleSection.insurtechBenefitSection) && Intrinsics.m123810e(this.insurtechSelectionButtonSection, checkoutInsurtechShoppingModuleSection.insurtechSelectionButtonSection) && Intrinsics.m123810e(this.insurtechTextWrapper, checkoutInsurtechShoppingModuleSection.insurtechTextWrapper) && Intrinsics.m123810e(this.insurtechSelectionSection, checkoutInsurtechShoppingModuleSection.insurtechSelectionSection);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        InsurtechBenefitSection insurtechBenefitSection = this.insurtechBenefitSection;
        int iHashCode2 = (iHashCode + (insurtechBenefitSection == null ? 0 : insurtechBenefitSection.hashCode())) * 31;
        InsurtechSelectionButtonSection insurtechSelectionButtonSection = this.insurtechSelectionButtonSection;
        int iHashCode3 = (iHashCode2 + (insurtechSelectionButtonSection == null ? 0 : insurtechSelectionButtonSection.hashCode())) * 31;
        InsurtechTextWrapper insurtechTextWrapper = this.insurtechTextWrapper;
        int iHashCode4 = (iHashCode3 + (insurtechTextWrapper == null ? 0 : insurtechTextWrapper.hashCode())) * 31;
        InsurtechSelectionSection insurtechSelectionSection = this.insurtechSelectionSection;
        return iHashCode4 + (insurtechSelectionSection != null ? insurtechSelectionSection.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CheckoutInsurtechShoppingModuleSection(__typename=" + this.__typename + ", insurtechBenefitSection=" + this.insurtechBenefitSection + ", insurtechSelectionButtonSection=" + this.insurtechSelectionButtonSection + ", insurtechTextWrapper=" + this.insurtechTextWrapper + ", insurtechSelectionSection=" + this.insurtechSelectionSection + ")";
    }
}
