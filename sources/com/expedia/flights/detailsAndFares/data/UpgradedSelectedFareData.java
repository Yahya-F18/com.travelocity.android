package com.expedia.flights.detailsAndFares.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.FlightsOneClickFareLastSelectedTokensInput;
import md0.InsuranceCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: UpgradedSelectedFareData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J>\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b \u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010\u0011¨\u0006#"}, m122960d2 = {"Lcom/expedia/flights/detailsAndFares/data/UpgradedSelectedFareData;", "", "", "upsellToken", "Lmd0/hq1;", "insuranceCriteria", "jcidWithoutInsurance", "Lmd0/c81;", "lastSelectedOfferToken", "<init>", "(Ljava/lang/String;Lmd0/hq1;Ljava/lang/String;Lmd0/c81;)V", "component1", "()Ljava/lang/String;", "component2", "()Lmd0/hq1;", "component3", "component4", "()Lmd0/c81;", "copy", "(Ljava/lang/String;Lmd0/hq1;Ljava/lang/String;Lmd0/c81;)Lcom/expedia/flights/detailsAndFares/data/UpgradedSelectedFareData;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUpsellToken", "Lmd0/hq1;", "getInsuranceCriteria", "getJcidWithoutInsurance", "Lmd0/c81;", "getLastSelectedOfferToken", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class UpgradedSelectedFareData {
    public static final int $stable = 8;
    private final InsuranceCriteriaInput insuranceCriteria;
    private final String jcidWithoutInsurance;
    private final FlightsOneClickFareLastSelectedTokensInput lastSelectedOfferToken;

    @NotNull
    private final String upsellToken;

    public UpgradedSelectedFareData(@NotNull String upsellToken, InsuranceCriteriaInput insuranceCriteriaInput, String str, FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInput) {
        Intrinsics.checkNotNullParameter(upsellToken, "upsellToken");
        this.upsellToken = upsellToken;
        this.insuranceCriteria = insuranceCriteriaInput;
        this.jcidWithoutInsurance = str;
        this.lastSelectedOfferToken = flightsOneClickFareLastSelectedTokensInput;
    }

    public static /* synthetic */ UpgradedSelectedFareData copy$default(UpgradedSelectedFareData upgradedSelectedFareData, String str, InsuranceCriteriaInput insuranceCriteriaInput, String str2, FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInput, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = upgradedSelectedFareData.upsellToken;
        }
        if ((i14 & 2) != 0) {
            insuranceCriteriaInput = upgradedSelectedFareData.insuranceCriteria;
        }
        if ((i14 & 4) != 0) {
            str2 = upgradedSelectedFareData.jcidWithoutInsurance;
        }
        if ((i14 & 8) != 0) {
            flightsOneClickFareLastSelectedTokensInput = upgradedSelectedFareData.lastSelectedOfferToken;
        }
        return upgradedSelectedFareData.copy(str, insuranceCriteriaInput, str2, flightsOneClickFareLastSelectedTokensInput);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getUpsellToken() {
        return this.upsellToken;
    }

    /* renamed from: component2, reason: from getter */
    public final InsuranceCriteriaInput getInsuranceCriteria() {
        return this.insuranceCriteria;
    }

    /* renamed from: component3, reason: from getter */
    public final String getJcidWithoutInsurance() {
        return this.jcidWithoutInsurance;
    }

    /* renamed from: component4, reason: from getter */
    public final FlightsOneClickFareLastSelectedTokensInput getLastSelectedOfferToken() {
        return this.lastSelectedOfferToken;
    }

    @NotNull
    public final UpgradedSelectedFareData copy(@NotNull String upsellToken, InsuranceCriteriaInput insuranceCriteria, String jcidWithoutInsurance, FlightsOneClickFareLastSelectedTokensInput lastSelectedOfferToken) {
        Intrinsics.checkNotNullParameter(upsellToken, "upsellToken");
        return new UpgradedSelectedFareData(upsellToken, insuranceCriteria, jcidWithoutInsurance, lastSelectedOfferToken);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpgradedSelectedFareData)) {
            return false;
        }
        UpgradedSelectedFareData upgradedSelectedFareData = (UpgradedSelectedFareData) other;
        return Intrinsics.m123810e(this.upsellToken, upgradedSelectedFareData.upsellToken) && Intrinsics.m123810e(this.insuranceCriteria, upgradedSelectedFareData.insuranceCriteria) && Intrinsics.m123810e(this.jcidWithoutInsurance, upgradedSelectedFareData.jcidWithoutInsurance) && Intrinsics.m123810e(this.lastSelectedOfferToken, upgradedSelectedFareData.lastSelectedOfferToken);
    }

    public final InsuranceCriteriaInput getInsuranceCriteria() {
        return this.insuranceCriteria;
    }

    public final String getJcidWithoutInsurance() {
        return this.jcidWithoutInsurance;
    }

    public final FlightsOneClickFareLastSelectedTokensInput getLastSelectedOfferToken() {
        return this.lastSelectedOfferToken;
    }

    @NotNull
    public final String getUpsellToken() {
        return this.upsellToken;
    }

    public int hashCode() {
        int iHashCode = this.upsellToken.hashCode() * 31;
        InsuranceCriteriaInput insuranceCriteriaInput = this.insuranceCriteria;
        int iHashCode2 = (iHashCode + (insuranceCriteriaInput == null ? 0 : insuranceCriteriaInput.hashCode())) * 31;
        String str = this.jcidWithoutInsurance;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInput = this.lastSelectedOfferToken;
        return iHashCode3 + (flightsOneClickFareLastSelectedTokensInput != null ? flightsOneClickFareLastSelectedTokensInput.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UpgradedSelectedFareData(upsellToken=" + this.upsellToken + ", insuranceCriteria=" + this.insuranceCriteria + ", jcidWithoutInsurance=" + this.jcidWithoutInsurance + ", lastSelectedOfferToken=" + this.lastSelectedOfferToken + ")";
    }

    public /* synthetic */ UpgradedSelectedFareData(String str, InsuranceCriteriaInput insuranceCriteriaInput, String str2, FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInput, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, insuranceCriteriaInput, str2, (i14 & 8) != 0 ? null : flightsOneClickFareLastSelectedTokensInput);
    }
}
