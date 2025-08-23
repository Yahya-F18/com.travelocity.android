package q42;

import as.FlightsExperienceActionButtonFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAction;
import p415lq.FlightsDialogFragment;
import p813zj.FlightsPriceDisplayFragment;

/* compiled from: PriceSummaryFooterModel.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0017\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b!\u0010#\u001a\u0004\b\u001d\u0010$¨\u0006%"}, m122960d2 = {"Lq42/c;", "", "", "priceSummaryTripTotal", "Lzj/o0;", "priceDisplay", "Las/x0;", "priceSummaryButton", "Llq/a5;", "stepperDialog", "Llq/p1;", "priceSummaryDetailsLink", "<init>", "(Ljava/lang/String;Lzj/o0;Las/x0;Llq/a5;Llq/p1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lzj/o0;", "()Lzj/o0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Las/x0;", "()Las/x0;", "Llq/a5;", "e", "()Llq/a5;", "Llq/p1;", "()Llq/p1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q42.c, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PriceSummaryFooterModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String priceSummaryTripTotal;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final FlightsPriceDisplayFragment priceDisplay;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsExperienceActionButtonFragment priceSummaryButton;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final FlightsDialogFragment stepperDialog;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsAction priceSummaryDetailsLink;

    public PriceSummaryFooterModel(@NotNull String priceSummaryTripTotal, FlightsPriceDisplayFragment flightsPriceDisplayFragment, @NotNull FlightsExperienceActionButtonFragment priceSummaryButton, FlightsDialogFragment flightsDialogFragment, @NotNull FlightsAction priceSummaryDetailsLink) {
        Intrinsics.checkNotNullParameter(priceSummaryTripTotal, "priceSummaryTripTotal");
        Intrinsics.checkNotNullParameter(priceSummaryButton, "priceSummaryButton");
        Intrinsics.checkNotNullParameter(priceSummaryDetailsLink, "priceSummaryDetailsLink");
        this.priceSummaryTripTotal = priceSummaryTripTotal;
        this.priceDisplay = flightsPriceDisplayFragment;
        this.priceSummaryButton = priceSummaryButton;
        this.stepperDialog = flightsDialogFragment;
        this.priceSummaryDetailsLink = priceSummaryDetailsLink;
    }

    /* renamed from: a, reason: from getter */
    public final FlightsPriceDisplayFragment getPriceDisplay() {
        return this.priceDisplay;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final FlightsExperienceActionButtonFragment getPriceSummaryButton() {
        return this.priceSummaryButton;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final FlightsAction getPriceSummaryDetailsLink() {
        return this.priceSummaryDetailsLink;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getPriceSummaryTripTotal() {
        return this.priceSummaryTripTotal;
    }

    /* renamed from: e, reason: from getter */
    public final FlightsDialogFragment getStepperDialog() {
        return this.stepperDialog;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceSummaryFooterModel)) {
            return false;
        }
        PriceSummaryFooterModel priceSummaryFooterModel = (PriceSummaryFooterModel) other;
        return Intrinsics.m123810e(this.priceSummaryTripTotal, priceSummaryFooterModel.priceSummaryTripTotal) && Intrinsics.m123810e(this.priceDisplay, priceSummaryFooterModel.priceDisplay) && Intrinsics.m123810e(this.priceSummaryButton, priceSummaryFooterModel.priceSummaryButton) && Intrinsics.m123810e(this.stepperDialog, priceSummaryFooterModel.stepperDialog) && Intrinsics.m123810e(this.priceSummaryDetailsLink, priceSummaryFooterModel.priceSummaryDetailsLink);
    }

    public int hashCode() {
        int iHashCode = this.priceSummaryTripTotal.hashCode() * 31;
        FlightsPriceDisplayFragment flightsPriceDisplayFragment = this.priceDisplay;
        int iHashCode2 = (((iHashCode + (flightsPriceDisplayFragment == null ? 0 : flightsPriceDisplayFragment.hashCode())) * 31) + this.priceSummaryButton.hashCode()) * 31;
        FlightsDialogFragment flightsDialogFragment = this.stepperDialog;
        return ((iHashCode2 + (flightsDialogFragment != null ? flightsDialogFragment.hashCode() : 0)) * 31) + this.priceSummaryDetailsLink.hashCode();
    }

    @NotNull
    public String toString() {
        return "PriceSummaryFooterModel(priceSummaryTripTotal=" + this.priceSummaryTripTotal + ", priceDisplay=" + this.priceDisplay + ", priceSummaryButton=" + this.priceSummaryButton + ", stepperDialog=" + this.stepperDialog + ", priceSummaryDetailsLink=" + this.priceSummaryDetailsLink + ")";
    }
}
