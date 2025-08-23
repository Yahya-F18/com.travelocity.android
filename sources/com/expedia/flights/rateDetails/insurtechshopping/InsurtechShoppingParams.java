package com.expedia.flights.rateDetails.insurtechshopping;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ContextInput;
import md0.InsurtechShoppingCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsurtechShoppingParams.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u000f¨\u0006\""}, m122960d2 = {"Lcom/expedia/flights/rateDetails/insurtechshopping/InsurtechShoppingParams;", "", "", "journeyContinuationId", "Lmd0/iv1;", "insurtechShoppingCriteriaInput", "Lmd0/u40;", "insuretechContextInput", "<init>", "(Ljava/lang/String;Lmd0/iv1;Lmd0/u40;)V", "component1", "()Ljava/lang/String;", "component2", "()Lmd0/iv1;", "component3", "()Lmd0/u40;", "copy", "(Ljava/lang/String;Lmd0/iv1;Lmd0/u40;)Lcom/expedia/flights/rateDetails/insurtechshopping/InsurtechShoppingParams;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getJourneyContinuationId", "Lmd0/iv1;", "getInsurtechShoppingCriteriaInput", "setInsurtechShoppingCriteriaInput", "(Lmd0/iv1;)V", "Lmd0/u40;", "getInsuretechContextInput", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class InsurtechShoppingParams {
    public static final int $stable = 8;

    @NotNull
    private final ContextInput insuretechContextInput;

    @NotNull
    private InsurtechShoppingCriteriaInput insurtechShoppingCriteriaInput;

    @NotNull
    private final String journeyContinuationId;

    public InsurtechShoppingParams(@NotNull String journeyContinuationId, @NotNull InsurtechShoppingCriteriaInput insurtechShoppingCriteriaInput, @NotNull ContextInput insuretechContextInput) {
        Intrinsics.checkNotNullParameter(journeyContinuationId, "journeyContinuationId");
        Intrinsics.checkNotNullParameter(insurtechShoppingCriteriaInput, "insurtechShoppingCriteriaInput");
        Intrinsics.checkNotNullParameter(insuretechContextInput, "insuretechContextInput");
        this.journeyContinuationId = journeyContinuationId;
        this.insurtechShoppingCriteriaInput = insurtechShoppingCriteriaInput;
        this.insuretechContextInput = insuretechContextInput;
    }

    public static /* synthetic */ InsurtechShoppingParams copy$default(InsurtechShoppingParams insurtechShoppingParams, String str, InsurtechShoppingCriteriaInput insurtechShoppingCriteriaInput, ContextInput contextInput, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = insurtechShoppingParams.journeyContinuationId;
        }
        if ((i14 & 2) != 0) {
            insurtechShoppingCriteriaInput = insurtechShoppingParams.insurtechShoppingCriteriaInput;
        }
        if ((i14 & 4) != 0) {
            contextInput = insurtechShoppingParams.insuretechContextInput;
        }
        return insurtechShoppingParams.copy(str, insurtechShoppingCriteriaInput, contextInput);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getJourneyContinuationId() {
        return this.journeyContinuationId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final InsurtechShoppingCriteriaInput getInsurtechShoppingCriteriaInput() {
        return this.insurtechShoppingCriteriaInput;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final ContextInput getInsuretechContextInput() {
        return this.insuretechContextInput;
    }

    @NotNull
    public final InsurtechShoppingParams copy(@NotNull String journeyContinuationId, @NotNull InsurtechShoppingCriteriaInput insurtechShoppingCriteriaInput, @NotNull ContextInput insuretechContextInput) {
        Intrinsics.checkNotNullParameter(journeyContinuationId, "journeyContinuationId");
        Intrinsics.checkNotNullParameter(insurtechShoppingCriteriaInput, "insurtechShoppingCriteriaInput");
        Intrinsics.checkNotNullParameter(insuretechContextInput, "insuretechContextInput");
        return new InsurtechShoppingParams(journeyContinuationId, insurtechShoppingCriteriaInput, insuretechContextInput);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsurtechShoppingParams)) {
            return false;
        }
        InsurtechShoppingParams insurtechShoppingParams = (InsurtechShoppingParams) other;
        return Intrinsics.m123810e(this.journeyContinuationId, insurtechShoppingParams.journeyContinuationId) && Intrinsics.m123810e(this.insurtechShoppingCriteriaInput, insurtechShoppingParams.insurtechShoppingCriteriaInput) && Intrinsics.m123810e(this.insuretechContextInput, insurtechShoppingParams.insuretechContextInput);
    }

    @NotNull
    public final ContextInput getInsuretechContextInput() {
        return this.insuretechContextInput;
    }

    @NotNull
    public final InsurtechShoppingCriteriaInput getInsurtechShoppingCriteriaInput() {
        return this.insurtechShoppingCriteriaInput;
    }

    @NotNull
    public final String getJourneyContinuationId() {
        return this.journeyContinuationId;
    }

    public int hashCode() {
        return (((this.journeyContinuationId.hashCode() * 31) + this.insurtechShoppingCriteriaInput.hashCode()) * 31) + this.insuretechContextInput.hashCode();
    }

    public final void setInsurtechShoppingCriteriaInput(@NotNull InsurtechShoppingCriteriaInput insurtechShoppingCriteriaInput) {
        Intrinsics.checkNotNullParameter(insurtechShoppingCriteriaInput, "<set-?>");
        this.insurtechShoppingCriteriaInput = insurtechShoppingCriteriaInput;
    }

    @NotNull
    public String toString() {
        return "InsurtechShoppingParams(journeyContinuationId=" + this.journeyContinuationId + ", insurtechShoppingCriteriaInput=" + this.insurtechShoppingCriteriaInput + ", insuretechContextInput=" + this.insuretechContextInput + ")";
    }
}
