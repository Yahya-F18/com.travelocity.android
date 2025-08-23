package com.expedia.flights.rateDetails.brandPolicies;

import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BrandPoliciesData.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006HÆ\u0003J3\u0010\u000f\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001R\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/brandPolicies/BrandPoliciesData;", "", "policyExpandCollapseString", "Lkotlin/Pair;", "", "policies", "", "<init>", "(Lkotlin/Pair;Ljava/util/List;)V", "getPolicyExpandCollapseString", "()Lkotlin/Pair;", "getPolicies", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class BrandPoliciesData {
    public static final int $stable = 8;
    private final List<String> policies;
    private final Pair<String, String> policyExpandCollapseString;

    public BrandPoliciesData(Pair<String, String> pair, List<String> list) {
        this.policyExpandCollapseString = pair;
        this.policies = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BrandPoliciesData copy$default(BrandPoliciesData brandPoliciesData, Pair pair, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            pair = brandPoliciesData.policyExpandCollapseString;
        }
        if ((i14 & 2) != 0) {
            list = brandPoliciesData.policies;
        }
        return brandPoliciesData.copy(pair, list);
    }

    public final Pair<String, String> component1() {
        return this.policyExpandCollapseString;
    }

    public final List<String> component2() {
        return this.policies;
    }

    @NotNull
    public final BrandPoliciesData copy(Pair<String, String> policyExpandCollapseString, List<String> policies) {
        return new BrandPoliciesData(policyExpandCollapseString, policies);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BrandPoliciesData)) {
            return false;
        }
        BrandPoliciesData brandPoliciesData = (BrandPoliciesData) other;
        return Intrinsics.m123810e(this.policyExpandCollapseString, brandPoliciesData.policyExpandCollapseString) && Intrinsics.m123810e(this.policies, brandPoliciesData.policies);
    }

    public final List<String> getPolicies() {
        return this.policies;
    }

    public final Pair<String, String> getPolicyExpandCollapseString() {
        return this.policyExpandCollapseString;
    }

    public int hashCode() {
        Pair<String, String> pair = this.policyExpandCollapseString;
        int iHashCode = (pair == null ? 0 : pair.hashCode()) * 31;
        List<String> list = this.policies;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BrandPoliciesData(policyExpandCollapseString=" + this.policyExpandCollapseString + ", policies=" + this.policies + ")";
    }
}
