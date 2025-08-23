package com.expedia.destination.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.DiscoveryRecommendationContextInput;
import md0.ki0;
import md0.nh0;
import md0.si0;
import md0.ti0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyRecommendationsQueryParams.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0019J\\\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b!\u0010\u0019J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u0013R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b,\u0010\u0015R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b.\u0010\u0017R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010/\u001a\u0004\b0\u0010\u0019R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u00101\u001a\u0004\b2\u0010\u001bR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u00103\u001a\u0004\b4\u0010\u001dR\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010/\u001a\u0004\b5\u0010\u0019¨\u00066"}, m122960d2 = {"Lcom/expedia/destination/model/PropertyRecommendationsQueryParams;", "", "Lmd0/nh0;", "contentSize", "", "Lmd0/si0;", "inputContext", "Lmd0/ki0;", "offeringType", "", "placementId", "Lmd0/ri0;", "recommendationContext", "Lmd0/ti0;", "strategy", "configurationIdentifier", "<init>", "(Lmd0/nh0;Ljava/util/List;Lmd0/ki0;Ljava/lang/String;Lmd0/ri0;Lmd0/ti0;Ljava/lang/String;)V", "component1", "()Lmd0/nh0;", "component2", "()Ljava/util/List;", "component3", "()Lmd0/ki0;", "component4", "()Ljava/lang/String;", "component5", "()Lmd0/ri0;", "component6", "()Lmd0/ti0;", "component7", "copy", "(Lmd0/nh0;Ljava/util/List;Lmd0/ki0;Ljava/lang/String;Lmd0/ri0;Lmd0/ti0;Ljava/lang/String;)Lcom/expedia/destination/model/PropertyRecommendationsQueryParams;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/nh0;", "getContentSize", "Ljava/util/List;", "getInputContext", "Lmd0/ki0;", "getOfferingType", "Ljava/lang/String;", "getPlacementId", "Lmd0/ri0;", "getRecommendationContext", "Lmd0/ti0;", "getStrategy", "getConfigurationIdentifier", "destination_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PropertyRecommendationsQueryParams {
    public static final int $stable = 8;

    @NotNull
    private final String configurationIdentifier;

    @NotNull
    private final nh0 contentSize;

    @NotNull
    private final List<si0> inputContext;

    @NotNull
    private final ki0 offeringType;

    @NotNull
    private final String placementId;

    @NotNull
    private final DiscoveryRecommendationContextInput recommendationContext;

    @NotNull
    private final ti0 strategy;

    /* JADX WARN: Multi-variable type inference failed */
    public PropertyRecommendationsQueryParams(@NotNull nh0 contentSize, @NotNull List<? extends si0> inputContext, @NotNull ki0 offeringType, @NotNull String placementId, @NotNull DiscoveryRecommendationContextInput recommendationContext, @NotNull ti0 strategy, @NotNull String configurationIdentifier) {
        Intrinsics.checkNotNullParameter(contentSize, "contentSize");
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(offeringType, "offeringType");
        Intrinsics.checkNotNullParameter(placementId, "placementId");
        Intrinsics.checkNotNullParameter(recommendationContext, "recommendationContext");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(configurationIdentifier, "configurationIdentifier");
        this.contentSize = contentSize;
        this.inputContext = inputContext;
        this.offeringType = offeringType;
        this.placementId = placementId;
        this.recommendationContext = recommendationContext;
        this.strategy = strategy;
        this.configurationIdentifier = configurationIdentifier;
    }

    public static /* synthetic */ PropertyRecommendationsQueryParams copy$default(PropertyRecommendationsQueryParams propertyRecommendationsQueryParams, nh0 nh0Var, List list, ki0 ki0Var, String str, DiscoveryRecommendationContextInput discoveryRecommendationContextInput, ti0 ti0Var, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            nh0Var = propertyRecommendationsQueryParams.contentSize;
        }
        if ((i14 & 2) != 0) {
            list = propertyRecommendationsQueryParams.inputContext;
        }
        if ((i14 & 4) != 0) {
            ki0Var = propertyRecommendationsQueryParams.offeringType;
        }
        if ((i14 & 8) != 0) {
            str = propertyRecommendationsQueryParams.placementId;
        }
        if ((i14 & 16) != 0) {
            discoveryRecommendationContextInput = propertyRecommendationsQueryParams.recommendationContext;
        }
        if ((i14 & 32) != 0) {
            ti0Var = propertyRecommendationsQueryParams.strategy;
        }
        if ((i14 & 64) != 0) {
            str2 = propertyRecommendationsQueryParams.configurationIdentifier;
        }
        ti0 ti0Var2 = ti0Var;
        String str3 = str2;
        DiscoveryRecommendationContextInput discoveryRecommendationContextInput2 = discoveryRecommendationContextInput;
        ki0 ki0Var2 = ki0Var;
        return propertyRecommendationsQueryParams.copy(nh0Var, list, ki0Var2, str, discoveryRecommendationContextInput2, ti0Var2, str3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final nh0 getContentSize() {
        return this.contentSize;
    }

    @NotNull
    public final List<si0> component2() {
        return this.inputContext;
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
    public final String getConfigurationIdentifier() {
        return this.configurationIdentifier;
    }

    @NotNull
    public final PropertyRecommendationsQueryParams copy(@NotNull nh0 contentSize, @NotNull List<? extends si0> inputContext, @NotNull ki0 offeringType, @NotNull String placementId, @NotNull DiscoveryRecommendationContextInput recommendationContext, @NotNull ti0 strategy, @NotNull String configurationIdentifier) {
        Intrinsics.checkNotNullParameter(contentSize, "contentSize");
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(offeringType, "offeringType");
        Intrinsics.checkNotNullParameter(placementId, "placementId");
        Intrinsics.checkNotNullParameter(recommendationContext, "recommendationContext");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(configurationIdentifier, "configurationIdentifier");
        return new PropertyRecommendationsQueryParams(contentSize, inputContext, offeringType, placementId, recommendationContext, strategy, configurationIdentifier);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyRecommendationsQueryParams)) {
            return false;
        }
        PropertyRecommendationsQueryParams propertyRecommendationsQueryParams = (PropertyRecommendationsQueryParams) other;
        return this.contentSize == propertyRecommendationsQueryParams.contentSize && Intrinsics.m123810e(this.inputContext, propertyRecommendationsQueryParams.inputContext) && this.offeringType == propertyRecommendationsQueryParams.offeringType && Intrinsics.m123810e(this.placementId, propertyRecommendationsQueryParams.placementId) && Intrinsics.m123810e(this.recommendationContext, propertyRecommendationsQueryParams.recommendationContext) && this.strategy == propertyRecommendationsQueryParams.strategy && Intrinsics.m123810e(this.configurationIdentifier, propertyRecommendationsQueryParams.configurationIdentifier);
    }

    @NotNull
    public final String getConfigurationIdentifier() {
        return this.configurationIdentifier;
    }

    @NotNull
    public final nh0 getContentSize() {
        return this.contentSize;
    }

    @NotNull
    public final List<si0> getInputContext() {
        return this.inputContext;
    }

    @NotNull
    public final ki0 getOfferingType() {
        return this.offeringType;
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
        return (((((((((((this.contentSize.hashCode() * 31) + this.inputContext.hashCode()) * 31) + this.offeringType.hashCode()) * 31) + this.placementId.hashCode()) * 31) + this.recommendationContext.hashCode()) * 31) + this.strategy.hashCode()) * 31) + this.configurationIdentifier.hashCode();
    }

    @NotNull
    public String toString() {
        return "PropertyRecommendationsQueryParams(contentSize=" + this.contentSize + ", inputContext=" + this.inputContext + ", offeringType=" + this.offeringType + ", placementId=" + this.placementId + ", recommendationContext=" + this.recommendationContext + ", strategy=" + this.strategy + ", configurationIdentifier=" + this.configurationIdentifier + ")";
    }
}
