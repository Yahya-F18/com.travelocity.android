package yg2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingPropertyOffers.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014\"\u0004\b\u0017\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016¨\u0006\u001a"}, m122960d2 = {"Lyg2/d;", "", "", "isPropertyHighlightMultiSectionCard", "isInstallmentPlanEnabled", "isVipPerksEnabled", "<init>", "(ZZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "b", "()Z", "setPropertyHighlightMultiSectionCard", "(Z)V", "setInstallmentPlanEnabled", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "setVipPerksEnabled", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yg2.d, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class LodgingPropertyOffersConfig {

    /* renamed from: d */
    public static final int f352371d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public boolean isPropertyHighlightMultiSectionCard;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public boolean isInstallmentPlanEnabled;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public boolean isVipPerksEnabled;

    public LodgingPropertyOffersConfig() {
        this(false, false, false, 7, null);
    }

    /* renamed from: a, reason: from getter */
    public final boolean getIsInstallmentPlanEnabled() {
        return this.isInstallmentPlanEnabled;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getIsPropertyHighlightMultiSectionCard() {
        return this.isPropertyHighlightMultiSectionCard;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIsVipPerksEnabled() {
        return this.isVipPerksEnabled;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingPropertyOffersConfig)) {
            return false;
        }
        LodgingPropertyOffersConfig lodgingPropertyOffersConfig = (LodgingPropertyOffersConfig) other;
        return this.isPropertyHighlightMultiSectionCard == lodgingPropertyOffersConfig.isPropertyHighlightMultiSectionCard && this.isInstallmentPlanEnabled == lodgingPropertyOffersConfig.isInstallmentPlanEnabled && this.isVipPerksEnabled == lodgingPropertyOffersConfig.isVipPerksEnabled;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.isPropertyHighlightMultiSectionCard) * 31) + Boolean.hashCode(this.isInstallmentPlanEnabled)) * 31) + Boolean.hashCode(this.isVipPerksEnabled);
    }

    @NotNull
    public String toString() {
        return "LodgingPropertyOffersConfig(isPropertyHighlightMultiSectionCard=" + this.isPropertyHighlightMultiSectionCard + ", isInstallmentPlanEnabled=" + this.isInstallmentPlanEnabled + ", isVipPerksEnabled=" + this.isVipPerksEnabled + ")";
    }

    public LodgingPropertyOffersConfig(boolean z14, boolean z15, boolean z16) {
        this.isPropertyHighlightMultiSectionCard = z14;
        this.isInstallmentPlanEnabled = z15;
        this.isVipPerksEnabled = z16;
    }

    public /* synthetic */ LodgingPropertyOffersConfig(boolean z14, boolean z15, boolean z16, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? false : z15, (i14 & 4) != 0 ? true : z16);
    }
}
