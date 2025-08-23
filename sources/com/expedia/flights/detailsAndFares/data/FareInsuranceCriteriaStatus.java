package com.expedia.flights.detailsAndFares.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.InsuranceCriteriaFragment;

/* compiled from: FareInsuranceCriteriaStatus.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ2\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u000f¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/flights/detailsAndFares/data/FareInsuranceCriteriaStatus;", "", "Llq/bg$a;", "criteria", "", "enabled", "", "jcidWithoutInsurance", "<init>", "(Llq/bg$a;ZLjava/lang/String;)V", "component1", "()Llq/bg$a;", "component2", "()Z", "component3", "()Ljava/lang/String;", "copy", "(Llq/bg$a;ZLjava/lang/String;)Lcom/expedia/flights/detailsAndFares/data/FareInsuranceCriteriaStatus;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Llq/bg$a;", "getCriteria", "Z", "getEnabled", "Ljava/lang/String;", "getJcidWithoutInsurance", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FareInsuranceCriteriaStatus {
    public static final int $stable = 8;
    private final InsuranceCriteriaFragment.InsuranceCriteria criteria;
    private final boolean enabled;
    private final String jcidWithoutInsurance;

    public FareInsuranceCriteriaStatus(InsuranceCriteriaFragment.InsuranceCriteria insuranceCriteria, boolean z14, String str) {
        this.criteria = insuranceCriteria;
        this.enabled = z14;
        this.jcidWithoutInsurance = str;
    }

    public static /* synthetic */ FareInsuranceCriteriaStatus copy$default(FareInsuranceCriteriaStatus fareInsuranceCriteriaStatus, InsuranceCriteriaFragment.InsuranceCriteria insuranceCriteria, boolean z14, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            insuranceCriteria = fareInsuranceCriteriaStatus.criteria;
        }
        if ((i14 & 2) != 0) {
            z14 = fareInsuranceCriteriaStatus.enabled;
        }
        if ((i14 & 4) != 0) {
            str = fareInsuranceCriteriaStatus.jcidWithoutInsurance;
        }
        return fareInsuranceCriteriaStatus.copy(insuranceCriteria, z14, str);
    }

    /* renamed from: component1, reason: from getter */
    public final InsuranceCriteriaFragment.InsuranceCriteria getCriteria() {
        return this.criteria;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* renamed from: component3, reason: from getter */
    public final String getJcidWithoutInsurance() {
        return this.jcidWithoutInsurance;
    }

    @NotNull
    public final FareInsuranceCriteriaStatus copy(InsuranceCriteriaFragment.InsuranceCriteria criteria, boolean enabled, String jcidWithoutInsurance) {
        return new FareInsuranceCriteriaStatus(criteria, enabled, jcidWithoutInsurance);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FareInsuranceCriteriaStatus)) {
            return false;
        }
        FareInsuranceCriteriaStatus fareInsuranceCriteriaStatus = (FareInsuranceCriteriaStatus) other;
        return Intrinsics.m123810e(this.criteria, fareInsuranceCriteriaStatus.criteria) && this.enabled == fareInsuranceCriteriaStatus.enabled && Intrinsics.m123810e(this.jcidWithoutInsurance, fareInsuranceCriteriaStatus.jcidWithoutInsurance);
    }

    public final InsuranceCriteriaFragment.InsuranceCriteria getCriteria() {
        return this.criteria;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final String getJcidWithoutInsurance() {
        return this.jcidWithoutInsurance;
    }

    public int hashCode() {
        InsuranceCriteriaFragment.InsuranceCriteria insuranceCriteria = this.criteria;
        int iHashCode = (((insuranceCriteria == null ? 0 : insuranceCriteria.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31;
        String str = this.jcidWithoutInsurance;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FareInsuranceCriteriaStatus(criteria=" + this.criteria + ", enabled=" + this.enabled + ", jcidWithoutInsurance=" + this.jcidWithoutInsurance + ")";
    }
}
