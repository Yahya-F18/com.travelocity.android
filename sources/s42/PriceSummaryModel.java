package s42;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.p01;
import org.jetbrains.annotations.NotNull;
import q42.PriceSummaryFooterModel;
import q42.PriceSummaryFooterStackedModel;

/* compiled from: PriceSummaryModel.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u0019\u0010%R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b#\u0010(¨\u0006)"}, m122960d2 = {"Ls42/b;", "", "Lq42/c;", "priceSummaryFooterModel", "Lq42/d;", "priceSummaryFooterStackedModel", "", "Lmd0/p01;", "flightStepSelected", "Ls42/a;", "pricePresentationData", "", "supplyOverhead", "<init>", "(Lq42/c;Lq42/d;Ljava/util/List;Ls42/a;Ljava/lang/Long;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lq42/c;", "b", "()Lq42/c;", "Lq42/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lq42/d;", "Ljava/util/List;", "getFlightStepSelected", "()Ljava/util/List;", "d", "Ls42/a;", "()Ls42/a;", "e", "Ljava/lang/Long;", "()Ljava/lang/Long;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s42.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PriceSummaryModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final PriceSummaryFooterModel priceSummaryFooterModel;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final PriceSummaryFooterStackedModel priceSummaryFooterStackedModel;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<p01> flightStepSelected;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final PricePresentationDialogModel pricePresentationData;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Long supplyOverhead;

    /* JADX WARN: Multi-variable type inference failed */
    public PriceSummaryModel(@NotNull PriceSummaryFooterModel priceSummaryFooterModel, PriceSummaryFooterStackedModel priceSummaryFooterStackedModel, @NotNull List<? extends p01> flightStepSelected, PricePresentationDialogModel pricePresentationDialogModel, Long l14) {
        Intrinsics.checkNotNullParameter(priceSummaryFooterModel, "priceSummaryFooterModel");
        Intrinsics.checkNotNullParameter(flightStepSelected, "flightStepSelected");
        this.priceSummaryFooterModel = priceSummaryFooterModel;
        this.priceSummaryFooterStackedModel = priceSummaryFooterStackedModel;
        this.flightStepSelected = flightStepSelected;
        this.pricePresentationData = pricePresentationDialogModel;
        this.supplyOverhead = l14;
    }

    /* renamed from: a, reason: from getter */
    public final PricePresentationDialogModel getPricePresentationData() {
        return this.pricePresentationData;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final PriceSummaryFooterModel getPriceSummaryFooterModel() {
        return this.priceSummaryFooterModel;
    }

    /* renamed from: c, reason: from getter */
    public final PriceSummaryFooterStackedModel getPriceSummaryFooterStackedModel() {
        return this.priceSummaryFooterStackedModel;
    }

    /* renamed from: d, reason: from getter */
    public final Long getSupplyOverhead() {
        return this.supplyOverhead;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceSummaryModel)) {
            return false;
        }
        PriceSummaryModel priceSummaryModel = (PriceSummaryModel) other;
        return Intrinsics.m123810e(this.priceSummaryFooterModel, priceSummaryModel.priceSummaryFooterModel) && Intrinsics.m123810e(this.priceSummaryFooterStackedModel, priceSummaryModel.priceSummaryFooterStackedModel) && Intrinsics.m123810e(this.flightStepSelected, priceSummaryModel.flightStepSelected) && Intrinsics.m123810e(this.pricePresentationData, priceSummaryModel.pricePresentationData) && Intrinsics.m123810e(this.supplyOverhead, priceSummaryModel.supplyOverhead);
    }

    public int hashCode() {
        int iHashCode = this.priceSummaryFooterModel.hashCode() * 31;
        PriceSummaryFooterStackedModel priceSummaryFooterStackedModel = this.priceSummaryFooterStackedModel;
        int iHashCode2 = (((iHashCode + (priceSummaryFooterStackedModel == null ? 0 : priceSummaryFooterStackedModel.hashCode())) * 31) + this.flightStepSelected.hashCode()) * 31;
        PricePresentationDialogModel pricePresentationDialogModel = this.pricePresentationData;
        int iHashCode3 = (iHashCode2 + (pricePresentationDialogModel == null ? 0 : pricePresentationDialogModel.hashCode())) * 31;
        Long l14 = this.supplyOverhead;
        return iHashCode3 + (l14 != null ? l14.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PriceSummaryModel(priceSummaryFooterModel=" + this.priceSummaryFooterModel + ", priceSummaryFooterStackedModel=" + this.priceSummaryFooterStackedModel + ", flightStepSelected=" + this.flightStepSelected + ", pricePresentationData=" + this.pricePresentationData + ", supplyOverhead=" + this.supplyOverhead + ")";
    }
}
