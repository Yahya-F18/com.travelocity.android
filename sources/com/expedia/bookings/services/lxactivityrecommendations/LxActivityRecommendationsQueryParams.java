package com.expedia.bookings.services.lxactivityrecommendations;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.DiscoveryRecommendationContextInput;
import md0.ki0;
import md0.nh0;
import md0.si0;
import md0.ti0;
import org.jetbrains.annotations.NotNull;

/* compiled from: LxActivityRecommendationsRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\t\u0012\u0006\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001aJ\u0010\u0010 \u001a\u00020\tHÆ\u0003¢\u0006\u0004\b \u0010\u001aJf\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b#\u0010\u001aJ\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u0014R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010-\u001a\u0004\b.\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010/\u001a\u0004\b0\u0010\u0018R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u00101\u001a\u0004\b2\u0010\u001aR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u00103\u001a\u0004\b4\u0010\u001cR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u00105\u001a\u0004\b6\u0010\u001eR\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000f\u00101\u001a\u0004\b7\u0010\u001aR\u0017\u0010\u0010\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0010\u00101\u001a\u0004\b8\u0010\u001a¨\u00069"}, m122960d2 = {"Lcom/expedia/bookings/services/lxactivityrecommendations/LxActivityRecommendationsQueryParams;", "", "Lmd0/nh0;", "cardContentSize", "", "Lmd0/si0;", "input", "Lmd0/ki0;", "offeringType", "", "placementId", "Lmd0/ri0;", "recommendationContext", "Lmd0/ti0;", "strategy", "pageId", "configurationIdentifier", "<init>", "(Lmd0/nh0;Ljava/util/List;Lmd0/ki0;Ljava/lang/String;Lmd0/ri0;Lmd0/ti0;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Lmd0/nh0;", "component2", "()Ljava/util/List;", "component3", "()Lmd0/ki0;", "component4", "()Ljava/lang/String;", "component5", "()Lmd0/ri0;", "component6", "()Lmd0/ti0;", "component7", "component8", "copy", "(Lmd0/nh0;Ljava/util/List;Lmd0/ki0;Ljava/lang/String;Lmd0/ri0;Lmd0/ti0;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/services/lxactivityrecommendations/LxActivityRecommendationsQueryParams;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/nh0;", "getCardContentSize", "Ljava/util/List;", "getInput", "Lmd0/ki0;", "getOfferingType", "Ljava/lang/String;", "getPlacementId", "Lmd0/ri0;", "getRecommendationContext", "Lmd0/ti0;", "getStrategy", "getPageId", "getConfigurationIdentifier", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class LxActivityRecommendationsQueryParams {

    @NotNull
    private final nh0 cardContentSize;

    @NotNull
    private final String configurationIdentifier;

    @NotNull
    private final List<si0> input;

    @NotNull
    private final ki0 offeringType;

    @NotNull
    private final String pageId;

    @NotNull
    private final String placementId;

    @NotNull
    private final DiscoveryRecommendationContextInput recommendationContext;

    @NotNull
    private final ti0 strategy;

    /* JADX WARN: Multi-variable type inference failed */
    public LxActivityRecommendationsQueryParams(@NotNull nh0 cardContentSize, @NotNull List<? extends si0> input, @NotNull ki0 offeringType, @NotNull String placementId, @NotNull DiscoveryRecommendationContextInput recommendationContext, @NotNull ti0 strategy, @NotNull String pageId, @NotNull String configurationIdentifier) {
        Intrinsics.checkNotNullParameter(cardContentSize, "cardContentSize");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(offeringType, "offeringType");
        Intrinsics.checkNotNullParameter(placementId, "placementId");
        Intrinsics.checkNotNullParameter(recommendationContext, "recommendationContext");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        Intrinsics.checkNotNullParameter(configurationIdentifier, "configurationIdentifier");
        this.cardContentSize = cardContentSize;
        this.input = input;
        this.offeringType = offeringType;
        this.placementId = placementId;
        this.recommendationContext = recommendationContext;
        this.strategy = strategy;
        this.pageId = pageId;
        this.configurationIdentifier = configurationIdentifier;
    }

    public static /* synthetic */ LxActivityRecommendationsQueryParams copy$default(LxActivityRecommendationsQueryParams lxActivityRecommendationsQueryParams, nh0 nh0Var, List list, ki0 ki0Var, String str, DiscoveryRecommendationContextInput discoveryRecommendationContextInput, ti0 ti0Var, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            nh0Var = lxActivityRecommendationsQueryParams.cardContentSize;
        }
        if ((i14 & 2) != 0) {
            list = lxActivityRecommendationsQueryParams.input;
        }
        if ((i14 & 4) != 0) {
            ki0Var = lxActivityRecommendationsQueryParams.offeringType;
        }
        if ((i14 & 8) != 0) {
            str = lxActivityRecommendationsQueryParams.placementId;
        }
        if ((i14 & 16) != 0) {
            discoveryRecommendationContextInput = lxActivityRecommendationsQueryParams.recommendationContext;
        }
        if ((i14 & 32) != 0) {
            ti0Var = lxActivityRecommendationsQueryParams.strategy;
        }
        if ((i14 & 64) != 0) {
            str2 = lxActivityRecommendationsQueryParams.pageId;
        }
        if ((i14 & 128) != 0) {
            str3 = lxActivityRecommendationsQueryParams.configurationIdentifier;
        }
        String str4 = str2;
        String str5 = str3;
        DiscoveryRecommendationContextInput discoveryRecommendationContextInput2 = discoveryRecommendationContextInput;
        ti0 ti0Var2 = ti0Var;
        return lxActivityRecommendationsQueryParams.copy(nh0Var, list, ki0Var, str, discoveryRecommendationContextInput2, ti0Var2, str4, str5);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final nh0 getCardContentSize() {
        return this.cardContentSize;
    }

    @NotNull
    public final List<si0> component2() {
        return this.input;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final ki0 getOfferingType() {
        return this.offeringType;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getPlacementId() {
        return this.placementId;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final DiscoveryRecommendationContextInput getRecommendationContext() {
        return this.recommendationContext;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final ti0 getStrategy() {
        return this.strategy;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getPageId() {
        return this.pageId;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getConfigurationIdentifier() {
        return this.configurationIdentifier;
    }

    @NotNull
    public final LxActivityRecommendationsQueryParams copy(@NotNull nh0 cardContentSize, @NotNull List<? extends si0> input, @NotNull ki0 offeringType, @NotNull String placementId, @NotNull DiscoveryRecommendationContextInput recommendationContext, @NotNull ti0 strategy, @NotNull String pageId, @NotNull String configurationIdentifier) {
        Intrinsics.checkNotNullParameter(cardContentSize, "cardContentSize");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(offeringType, "offeringType");
        Intrinsics.checkNotNullParameter(placementId, "placementId");
        Intrinsics.checkNotNullParameter(recommendationContext, "recommendationContext");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        Intrinsics.checkNotNullParameter(configurationIdentifier, "configurationIdentifier");
        return new LxActivityRecommendationsQueryParams(cardContentSize, input, offeringType, placementId, recommendationContext, strategy, pageId, configurationIdentifier);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LxActivityRecommendationsQueryParams)) {
            return false;
        }
        LxActivityRecommendationsQueryParams lxActivityRecommendationsQueryParams = (LxActivityRecommendationsQueryParams) other;
        return this.cardContentSize == lxActivityRecommendationsQueryParams.cardContentSize && Intrinsics.m123810e(this.input, lxActivityRecommendationsQueryParams.input) && this.offeringType == lxActivityRecommendationsQueryParams.offeringType && Intrinsics.m123810e(this.placementId, lxActivityRecommendationsQueryParams.placementId) && Intrinsics.m123810e(this.recommendationContext, lxActivityRecommendationsQueryParams.recommendationContext) && this.strategy == lxActivityRecommendationsQueryParams.strategy && Intrinsics.m123810e(this.pageId, lxActivityRecommendationsQueryParams.pageId) && Intrinsics.m123810e(this.configurationIdentifier, lxActivityRecommendationsQueryParams.configurationIdentifier);
    }

    @NotNull
    public final nh0 getCardContentSize() {
        return this.cardContentSize;
    }

    @NotNull
    public final String getConfigurationIdentifier() {
        return this.configurationIdentifier;
    }

    @NotNull
    public final List<si0> getInput() {
        return this.input;
    }

    @NotNull
    public final ki0 getOfferingType() {
        return this.offeringType;
    }

    @NotNull
    public final String getPageId() {
        return this.pageId;
    }

    @NotNull
    public final String getPlacementId() {
        return this.placementId;
    }

    @NotNull
    public final DiscoveryRecommendationContextInput getRecommendationContext() {
        return this.recommendationContext;
    }

    @NotNull
    public final ti0 getStrategy() {
        return this.strategy;
    }

    public int hashCode() {
        return (((((((((((((this.cardContentSize.hashCode() * 31) + this.input.hashCode()) * 31) + this.offeringType.hashCode()) * 31) + this.placementId.hashCode()) * 31) + this.recommendationContext.hashCode()) * 31) + this.strategy.hashCode()) * 31) + this.pageId.hashCode()) * 31) + this.configurationIdentifier.hashCode();
    }

    @NotNull
    public String toString() {
        return "LxActivityRecommendationsQueryParams(cardContentSize=" + this.cardContentSize + ", input=" + this.input + ", offeringType=" + this.offeringType + ", placementId=" + this.placementId + ", recommendationContext=" + this.recommendationContext + ", strategy=" + this.strategy + ", pageId=" + this.pageId + ", configurationIdentifier=" + this.configurationIdentifier + ")";
    }
}
