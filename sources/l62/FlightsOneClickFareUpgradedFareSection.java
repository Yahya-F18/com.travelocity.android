package l62;

import as.FlightsExperienceActionButtonFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.v11;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsDetailsAndFaresPresentation;

/* compiled from: OneClickFareUpgradeLoadedDataHelper.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0081\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0018\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b#\u0010%\u001a\u0004\b\u001c\u0010&¨\u0006'"}, m122960d2 = {"Ll62/h;", "", "Ll62/g;", "flightsOneClickFareUpgradeSelectedFareSection", "Lmd0/v11;", "cardTheme", "Las/x0;", "flightsActionButton", "Ll62/m1;", "upgradeFarePrice", "Lwr/k6;", "detailsAndFaresPresentation", "<init>", "(Ll62/g;Lmd0/v11;Las/x0;Ll62/m1;Lwr/k6;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ll62/g;", "d", "()Ll62/g;", "b", "Lmd0/v11;", "()Lmd0/v11;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Las/x0;", "()Las/x0;", "Ll62/m1;", "e", "()Ll62/m1;", "Lwr/k6;", "()Lwr/k6;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l62.h, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsOneClickFareUpgradedFareSection {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsOneClickFareUpgradeSelectedFareSection flightsOneClickFareUpgradeSelectedFareSection;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final v11 cardTheme;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final FlightsExperienceActionButtonFragment flightsActionButton;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final UpgradeFarePriceData upgradeFarePrice;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final FlightsDetailsAndFaresPresentation detailsAndFaresPresentation;

    public FlightsOneClickFareUpgradedFareSection(@NotNull FlightsOneClickFareUpgradeSelectedFareSection flightsOneClickFareUpgradeSelectedFareSection, v11 v11Var, FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment, @NotNull UpgradeFarePriceData upgradeFarePrice, FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation) {
        Intrinsics.checkNotNullParameter(flightsOneClickFareUpgradeSelectedFareSection, "flightsOneClickFareUpgradeSelectedFareSection");
        Intrinsics.checkNotNullParameter(upgradeFarePrice, "upgradeFarePrice");
        this.flightsOneClickFareUpgradeSelectedFareSection = flightsOneClickFareUpgradeSelectedFareSection;
        this.cardTheme = v11Var;
        this.flightsActionButton = flightsExperienceActionButtonFragment;
        this.upgradeFarePrice = upgradeFarePrice;
        this.detailsAndFaresPresentation = flightsDetailsAndFaresPresentation;
    }

    /* renamed from: a, reason: from getter */
    public final v11 getCardTheme() {
        return this.cardTheme;
    }

    /* renamed from: b, reason: from getter */
    public final FlightsDetailsAndFaresPresentation getDetailsAndFaresPresentation() {
        return this.detailsAndFaresPresentation;
    }

    /* renamed from: c, reason: from getter */
    public final FlightsExperienceActionButtonFragment getFlightsActionButton() {
        return this.flightsActionButton;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final FlightsOneClickFareUpgradeSelectedFareSection getFlightsOneClickFareUpgradeSelectedFareSection() {
        return this.flightsOneClickFareUpgradeSelectedFareSection;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final UpgradeFarePriceData getUpgradeFarePrice() {
        return this.upgradeFarePrice;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsOneClickFareUpgradedFareSection)) {
            return false;
        }
        FlightsOneClickFareUpgradedFareSection flightsOneClickFareUpgradedFareSection = (FlightsOneClickFareUpgradedFareSection) other;
        return Intrinsics.m123810e(this.flightsOneClickFareUpgradeSelectedFareSection, flightsOneClickFareUpgradedFareSection.flightsOneClickFareUpgradeSelectedFareSection) && this.cardTheme == flightsOneClickFareUpgradedFareSection.cardTheme && Intrinsics.m123810e(this.flightsActionButton, flightsOneClickFareUpgradedFareSection.flightsActionButton) && Intrinsics.m123810e(this.upgradeFarePrice, flightsOneClickFareUpgradedFareSection.upgradeFarePrice) && Intrinsics.m123810e(this.detailsAndFaresPresentation, flightsOneClickFareUpgradedFareSection.detailsAndFaresPresentation);
    }

    public int hashCode() {
        int iHashCode = this.flightsOneClickFareUpgradeSelectedFareSection.hashCode() * 31;
        v11 v11Var = this.cardTheme;
        int iHashCode2 = (iHashCode + (v11Var == null ? 0 : v11Var.hashCode())) * 31;
        FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment = this.flightsActionButton;
        int iHashCode3 = (((iHashCode2 + (flightsExperienceActionButtonFragment == null ? 0 : flightsExperienceActionButtonFragment.hashCode())) * 31) + this.upgradeFarePrice.hashCode()) * 31;
        FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation = this.detailsAndFaresPresentation;
        return iHashCode3 + (flightsDetailsAndFaresPresentation != null ? flightsDetailsAndFaresPresentation.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsOneClickFareUpgradedFareSection(flightsOneClickFareUpgradeSelectedFareSection=" + this.flightsOneClickFareUpgradeSelectedFareSection + ", cardTheme=" + this.cardTheme + ", flightsActionButton=" + this.flightsActionButton + ", upgradeFarePrice=" + this.upgradeFarePrice + ", detailsAndFaresPresentation=" + this.detailsAndFaresPresentation + ")";
    }
}
