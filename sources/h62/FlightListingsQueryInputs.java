package h62;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.ContextInput;
import md0.FlightsJourneyCriteriaInput;
import md0.FlightsSearchComponentCriteriaInput;
import md0.FlightsSearchContextInput;
import md0.FlightsToastContextInput;
import md0.FlightsTravelerDetailsInput;
import md0.InsuranceCriteriaInput;
import md0.ShoppingContextInput;
import md0.ShoppingSearchCriteriaInput;
import md0.n61;
import org.jetbrains.annotations.NotNull;
import tr.LoadingListingResultFragment;

/* compiled from: FlightListingsQueryInputs.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b#\b\u0087\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b-\u0010*\u001a\u0004\b.\u0010,R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b/\u00101R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b+\u00106\u001a\u0004\b7\u00108R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b2\u0010;R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b7\u0010<\u001a\u0004\b)\u0010=R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b4\u0010>\u001a\u0004\b?\u0010@R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b?\u0010A\u001a\u0004\b-\u0010BR\u001f\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b.\u0010*\u001a\u0004\bC\u0010,R\u0017\u0010\u001a\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\b9\u0010!¨\u0006F"}, m122960d2 = {"Lh62/c;", "", "Lmd0/u40;", "contextInput", "", "Lmd0/j51;", "journeyCriteria", "Lmd0/qd1;", "travelerDetails", "Lmd0/o91;", "flightsSearchContext", "Lmd0/ge3;", "shoppingSearchCriteria", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/hq1;", "insuranceCriteria", "Lmd0/n61;", "flightsListingsViewType", "Lmd0/md1;", "toastContext", "Lmd0/m91;", "flightsSearchComponentCriteriaInput", "Ltr/k$c;", "paginationConfig", "", FlightsConstants.LEG_NUMBER, "<init>", "(Lmd0/u40;Ljava/util/List;Ljava/util/List;Lmd0/o91;Lmd0/ge3;Lmd0/db3;Lmd0/hq1;Lmd0/n61;Lmd0/md1;Lmd0/m91;Ljava/util/List;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/util/List;", PhoneLaunchActivity.TAG, "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "k", "d", "Lmd0/o91;", "()Lmd0/o91;", "e", "Lmd0/ge3;", "i", "()Lmd0/ge3;", "Lmd0/db3;", "h", "()Lmd0/db3;", "g", "Lmd0/hq1;", "()Lmd0/hq1;", "Lmd0/n61;", "()Lmd0/n61;", "Lmd0/md1;", "j", "()Lmd0/md1;", "Lmd0/m91;", "()Lmd0/m91;", "getPaginationConfig", "l", "I", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h62.c, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightListingsQueryInputs {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput contextInput;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightsJourneyCriteriaInput> journeyCriteria;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightsTravelerDetailsInput> travelerDetails;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsSearchContextInput flightsSearchContext;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ShoppingSearchCriteriaInput shoppingSearchCriteria;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ShoppingContextInput shoppingContext;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final InsuranceCriteriaInput insuranceCriteria;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final n61 flightsListingsViewType;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final FlightsToastContextInput toastContext;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final FlightsSearchComponentCriteriaInput flightsSearchComponentCriteriaInput;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final List<LoadingListingResultFragment.PaginationConfig> paginationConfig;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final int legNumber;

    public FlightListingsQueryInputs(@NotNull ContextInput contextInput, @NotNull List<FlightsJourneyCriteriaInput> journeyCriteria, @NotNull List<FlightsTravelerDetailsInput> travelerDetails, @NotNull FlightsSearchContextInput flightsSearchContext, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, ShoppingContextInput shoppingContextInput, InsuranceCriteriaInput insuranceCriteriaInput, n61 n61Var, FlightsToastContextInput flightsToastContextInput, FlightsSearchComponentCriteriaInput flightsSearchComponentCriteriaInput, List<LoadingListingResultFragment.PaginationConfig> list, int i14) {
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(journeyCriteria, "journeyCriteria");
        Intrinsics.checkNotNullParameter(travelerDetails, "travelerDetails");
        Intrinsics.checkNotNullParameter(flightsSearchContext, "flightsSearchContext");
        this.contextInput = contextInput;
        this.journeyCriteria = journeyCriteria;
        this.travelerDetails = travelerDetails;
        this.flightsSearchContext = flightsSearchContext;
        this.shoppingSearchCriteria = shoppingSearchCriteriaInput;
        this.shoppingContext = shoppingContextInput;
        this.insuranceCriteria = insuranceCriteriaInput;
        this.flightsListingsViewType = n61Var;
        this.toastContext = flightsToastContextInput;
        this.flightsSearchComponentCriteriaInput = flightsSearchComponentCriteriaInput;
        this.paginationConfig = list;
        this.legNumber = i14;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContextInput() {
        return this.contextInput;
    }

    /* renamed from: b, reason: from getter */
    public final n61 getFlightsListingsViewType() {
        return this.flightsListingsViewType;
    }

    /* renamed from: c, reason: from getter */
    public final FlightsSearchComponentCriteriaInput getFlightsSearchComponentCriteriaInput() {
        return this.flightsSearchComponentCriteriaInput;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final FlightsSearchContextInput getFlightsSearchContext() {
        return this.flightsSearchContext;
    }

    /* renamed from: e, reason: from getter */
    public final InsuranceCriteriaInput getInsuranceCriteria() {
        return this.insuranceCriteria;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightListingsQueryInputs)) {
            return false;
        }
        FlightListingsQueryInputs flightListingsQueryInputs = (FlightListingsQueryInputs) other;
        return Intrinsics.m123810e(this.contextInput, flightListingsQueryInputs.contextInput) && Intrinsics.m123810e(this.journeyCriteria, flightListingsQueryInputs.journeyCriteria) && Intrinsics.m123810e(this.travelerDetails, flightListingsQueryInputs.travelerDetails) && Intrinsics.m123810e(this.flightsSearchContext, flightListingsQueryInputs.flightsSearchContext) && Intrinsics.m123810e(this.shoppingSearchCriteria, flightListingsQueryInputs.shoppingSearchCriteria) && Intrinsics.m123810e(this.shoppingContext, flightListingsQueryInputs.shoppingContext) && Intrinsics.m123810e(this.insuranceCriteria, flightListingsQueryInputs.insuranceCriteria) && this.flightsListingsViewType == flightListingsQueryInputs.flightsListingsViewType && Intrinsics.m123810e(this.toastContext, flightListingsQueryInputs.toastContext) && Intrinsics.m123810e(this.flightsSearchComponentCriteriaInput, flightListingsQueryInputs.flightsSearchComponentCriteriaInput) && Intrinsics.m123810e(this.paginationConfig, flightListingsQueryInputs.paginationConfig) && this.legNumber == flightListingsQueryInputs.legNumber;
    }

    @NotNull
    /* renamed from: f */
    public final List<FlightsJourneyCriteriaInput> m93612f() {
        return this.journeyCriteria;
    }

    /* renamed from: g, reason: from getter */
    public final int getLegNumber() {
        return this.legNumber;
    }

    /* renamed from: h, reason: from getter */
    public final ShoppingContextInput getShoppingContext() {
        return this.shoppingContext;
    }

    public int hashCode() {
        int iHashCode = ((((((this.contextInput.hashCode() * 31) + this.journeyCriteria.hashCode()) * 31) + this.travelerDetails.hashCode()) * 31) + this.flightsSearchContext.hashCode()) * 31;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = this.shoppingSearchCriteria;
        int iHashCode2 = (iHashCode + (shoppingSearchCriteriaInput == null ? 0 : shoppingSearchCriteriaInput.hashCode())) * 31;
        ShoppingContextInput shoppingContextInput = this.shoppingContext;
        int iHashCode3 = (iHashCode2 + (shoppingContextInput == null ? 0 : shoppingContextInput.hashCode())) * 31;
        InsuranceCriteriaInput insuranceCriteriaInput = this.insuranceCriteria;
        int iHashCode4 = (iHashCode3 + (insuranceCriteriaInput == null ? 0 : insuranceCriteriaInput.hashCode())) * 31;
        n61 n61Var = this.flightsListingsViewType;
        int iHashCode5 = (iHashCode4 + (n61Var == null ? 0 : n61Var.hashCode())) * 31;
        FlightsToastContextInput flightsToastContextInput = this.toastContext;
        int iHashCode6 = (iHashCode5 + (flightsToastContextInput == null ? 0 : flightsToastContextInput.hashCode())) * 31;
        FlightsSearchComponentCriteriaInput flightsSearchComponentCriteriaInput = this.flightsSearchComponentCriteriaInput;
        int iHashCode7 = (iHashCode6 + (flightsSearchComponentCriteriaInput == null ? 0 : flightsSearchComponentCriteriaInput.hashCode())) * 31;
        List<LoadingListingResultFragment.PaginationConfig> list = this.paginationConfig;
        return ((iHashCode7 + (list != null ? list.hashCode() : 0)) * 31) + Integer.hashCode(this.legNumber);
    }

    /* renamed from: i, reason: from getter */
    public final ShoppingSearchCriteriaInput getShoppingSearchCriteria() {
        return this.shoppingSearchCriteria;
    }

    /* renamed from: j, reason: from getter */
    public final FlightsToastContextInput getToastContext() {
        return this.toastContext;
    }

    @NotNull
    /* renamed from: k */
    public final List<FlightsTravelerDetailsInput> m93617k() {
        return this.travelerDetails;
    }

    @NotNull
    public String toString() {
        return "FlightListingsQueryInputs(contextInput=" + this.contextInput + ", journeyCriteria=" + this.journeyCriteria + ", travelerDetails=" + this.travelerDetails + ", flightsSearchContext=" + this.flightsSearchContext + ", shoppingSearchCriteria=" + this.shoppingSearchCriteria + ", shoppingContext=" + this.shoppingContext + ", insuranceCriteria=" + this.insuranceCriteria + ", flightsListingsViewType=" + this.flightsListingsViewType + ", toastContext=" + this.toastContext + ", flightsSearchComponentCriteriaInput=" + this.flightsSearchComponentCriteriaInput + ", paginationConfig=" + this.paginationConfig + ", legNumber=" + this.legNumber + ")";
    }

    public /* synthetic */ FlightListingsQueryInputs(ContextInput contextInput, List list, List list2, FlightsSearchContextInput flightsSearchContextInput, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, ShoppingContextInput shoppingContextInput, InsuranceCriteriaInput insuranceCriteriaInput, n61 n61Var, FlightsToastContextInput flightsToastContextInput, FlightsSearchComponentCriteriaInput flightsSearchComponentCriteriaInput, List list3, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, list, list2, flightsSearchContextInput, shoppingSearchCriteriaInput, shoppingContextInput, (i15 & 64) != 0 ? null : insuranceCriteriaInput, (i15 & 128) != 0 ? null : n61Var, (i15 & 256) != 0 ? null : flightsToastContextInput, (i15 & 512) != 0 ? null : flightsSearchComponentCriteriaInput, (i15 & 1024) != 0 ? null : list3, (i15 & 2048) != 0 ? 0 : i14);
    }
}
