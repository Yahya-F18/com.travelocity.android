package q42;

import as.FlightsExperienceActionButtonFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsDialogFragment;

/* compiled from: PriceSummaryFooterStackedModel.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lq42/d;", "", "Lq42/f;", "priceSummaryStackedFooterAncillaryModel", "Las/x0;", "priceSummaryStackedFooterSkipToCkoButton", "Llq/a5;", "skipToCkoDialog", "<init>", "(Lq42/f;Las/x0;Llq/a5;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lq42/f;", "()Lq42/f;", "b", "Las/x0;", "()Las/x0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Llq/a5;", "()Llq/a5;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q42.d, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PriceSummaryFooterStackedModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final PriceSummaryStackedFooterAncillaryModel priceSummaryStackedFooterAncillaryModel;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final FlightsExperienceActionButtonFragment priceSummaryStackedFooterSkipToCkoButton;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final FlightsDialogFragment skipToCkoDialog;

    public PriceSummaryFooterStackedModel(PriceSummaryStackedFooterAncillaryModel priceSummaryStackedFooterAncillaryModel, FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment, FlightsDialogFragment flightsDialogFragment) {
        this.priceSummaryStackedFooterAncillaryModel = priceSummaryStackedFooterAncillaryModel;
        this.priceSummaryStackedFooterSkipToCkoButton = flightsExperienceActionButtonFragment;
        this.skipToCkoDialog = flightsDialogFragment;
    }

    /* renamed from: a, reason: from getter */
    public final PriceSummaryStackedFooterAncillaryModel getPriceSummaryStackedFooterAncillaryModel() {
        return this.priceSummaryStackedFooterAncillaryModel;
    }

    /* renamed from: b, reason: from getter */
    public final FlightsExperienceActionButtonFragment getPriceSummaryStackedFooterSkipToCkoButton() {
        return this.priceSummaryStackedFooterSkipToCkoButton;
    }

    /* renamed from: c, reason: from getter */
    public final FlightsDialogFragment getSkipToCkoDialog() {
        return this.skipToCkoDialog;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceSummaryFooterStackedModel)) {
            return false;
        }
        PriceSummaryFooterStackedModel priceSummaryFooterStackedModel = (PriceSummaryFooterStackedModel) other;
        return Intrinsics.m123810e(this.priceSummaryStackedFooterAncillaryModel, priceSummaryFooterStackedModel.priceSummaryStackedFooterAncillaryModel) && Intrinsics.m123810e(this.priceSummaryStackedFooterSkipToCkoButton, priceSummaryFooterStackedModel.priceSummaryStackedFooterSkipToCkoButton) && Intrinsics.m123810e(this.skipToCkoDialog, priceSummaryFooterStackedModel.skipToCkoDialog);
    }

    public int hashCode() {
        PriceSummaryStackedFooterAncillaryModel priceSummaryStackedFooterAncillaryModel = this.priceSummaryStackedFooterAncillaryModel;
        int iHashCode = (priceSummaryStackedFooterAncillaryModel == null ? 0 : priceSummaryStackedFooterAncillaryModel.hashCode()) * 31;
        FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment = this.priceSummaryStackedFooterSkipToCkoButton;
        int iHashCode2 = (iHashCode + (flightsExperienceActionButtonFragment == null ? 0 : flightsExperienceActionButtonFragment.hashCode())) * 31;
        FlightsDialogFragment flightsDialogFragment = this.skipToCkoDialog;
        return iHashCode2 + (flightsDialogFragment != null ? flightsDialogFragment.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PriceSummaryFooterStackedModel(priceSummaryStackedFooterAncillaryModel=" + this.priceSummaryStackedFooterAncillaryModel + ", priceSummaryStackedFooterSkipToCkoButton=" + this.priceSummaryStackedFooterSkipToCkoButton + ", skipToCkoDialog=" + this.skipToCkoDialog + ")";
    }
}
