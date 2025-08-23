package l62;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneClickFareUpgradeLoadedDataHelper.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Ll62/e;", "", "", "maxSelectedFareSection", "maxUpgradeFareSection", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "b", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l62.e, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsOneClickFareUpgradeMaxFareSection {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Integer maxSelectedFareSection;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Integer maxUpgradeFareSection;

    public FlightsOneClickFareUpgradeMaxFareSection(Integer num, Integer num2) {
        this.maxSelectedFareSection = num;
        this.maxUpgradeFareSection = num2;
    }

    /* renamed from: a, reason: from getter */
    public final Integer getMaxSelectedFareSection() {
        return this.maxSelectedFareSection;
    }

    /* renamed from: b, reason: from getter */
    public final Integer getMaxUpgradeFareSection() {
        return this.maxUpgradeFareSection;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsOneClickFareUpgradeMaxFareSection)) {
            return false;
        }
        FlightsOneClickFareUpgradeMaxFareSection flightsOneClickFareUpgradeMaxFareSection = (FlightsOneClickFareUpgradeMaxFareSection) other;
        return Intrinsics.m123810e(this.maxSelectedFareSection, flightsOneClickFareUpgradeMaxFareSection.maxSelectedFareSection) && Intrinsics.m123810e(this.maxUpgradeFareSection, flightsOneClickFareUpgradeMaxFareSection.maxUpgradeFareSection);
    }

    public int hashCode() {
        Integer num = this.maxSelectedFareSection;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.maxUpgradeFareSection;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsOneClickFareUpgradeMaxFareSection(maxSelectedFareSection=" + this.maxSelectedFareSection + ", maxUpgradeFareSection=" + this.maxUpgradeFareSection + ")";
    }
}
