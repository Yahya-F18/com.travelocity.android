package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import com.expedia.bookings.launch.template.TemplateOrderingUseCase;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.DiscoveryPersonalizedModuleListContextInput;
import md0.nh0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DestinationRecommendationItem.kt */
@NoTestCoverageGenerated
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002BC\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0010\u0010\u0017\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018JP\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0014J\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\u000b2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b$\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b&\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b(\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b)\u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b*\u0010\u0014R\u001a\u0010\f\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010+\u001a\u0004\b\f\u0010\u0018R\u001a\u0010-\u001a\u00020,8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00061"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/DestinationRecommendationItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/TemplateComponentItem;", "Lmd0/nh0;", "cardContentSize", "Lmd0/mi0;", "personalizedContext", "", "id", "templateComponentId", TemplateOrderingUseCase.CONFIG_PAYLOAD_ID, "", "isLoading", "<init>", "(Lmd0/nh0;Lmd0/mi0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "component1", "()Lmd0/nh0;", "component2", "()Lmd0/mi0;", "component3", "()Ljava/lang/String;", "component4", "component5", "component6", "()Z", "copy", "(Lmd0/nh0;Lmd0/mi0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/expedia/bookings/androidcommon/uilistitem/DestinationRecommendationItem;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lmd0/nh0;", "getCardContentSize", "Lmd0/mi0;", "getPersonalizedContext", "Ljava/lang/String;", "getId", "getTemplateComponentId", "getPayloadId", "Z", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "blockViewType", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "getBlockViewType", "()Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class DestinationRecommendationItem extends TemplateComponentItem implements StorefrontItem {
    public static final int $stable = 0;

    @NotNull
    private final BlockViewType blockViewType;

    @NotNull
    private final nh0 cardContentSize;

    @NotNull
    private final String id;
    private final boolean isLoading;
    private final String payloadId;

    @NotNull
    private final DiscoveryPersonalizedModuleListContextInput personalizedContext;
    private final String templateComponentId;

    public /* synthetic */ DestinationRecommendationItem(nh0 nh0Var, DiscoveryPersonalizedModuleListContextInput discoveryPersonalizedModuleListContextInput, String str, String str2, String str3, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(nh0Var, discoveryPersonalizedModuleListContextInput, (i14 & 4) != 0 ? UIListItemIds.DESTINATION_RECOMMENDATIONS_CAROUSEL : str, (i14 & 8) != 0 ? null : str2, (i14 & 16) != 0 ? null : str3, (i14 & 32) != 0 ? false : z14);
    }

    public static /* synthetic */ DestinationRecommendationItem copy$default(DestinationRecommendationItem destinationRecommendationItem, nh0 nh0Var, DiscoveryPersonalizedModuleListContextInput discoveryPersonalizedModuleListContextInput, String str, String str2, String str3, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            nh0Var = destinationRecommendationItem.cardContentSize;
        }
        if ((i14 & 2) != 0) {
            discoveryPersonalizedModuleListContextInput = destinationRecommendationItem.personalizedContext;
        }
        if ((i14 & 4) != 0) {
            str = destinationRecommendationItem.id;
        }
        if ((i14 & 8) != 0) {
            str2 = destinationRecommendationItem.templateComponentId;
        }
        if ((i14 & 16) != 0) {
            str3 = destinationRecommendationItem.payloadId;
        }
        if ((i14 & 32) != 0) {
            z14 = destinationRecommendationItem.isLoading;
        }
        String str4 = str3;
        boolean z15 = z14;
        return destinationRecommendationItem.copy(nh0Var, discoveryPersonalizedModuleListContextInput, str, str2, str4, z15);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final nh0 getCardContentSize() {
        return this.cardContentSize;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final DiscoveryPersonalizedModuleListContextInput getPersonalizedContext() {
        return this.personalizedContext;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTemplateComponentId() {
        return this.templateComponentId;
    }

    /* renamed from: component5, reason: from getter */
    public final String getPayloadId() {
        return this.payloadId;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    @NotNull
    public final DestinationRecommendationItem copy(@NotNull nh0 cardContentSize, @NotNull DiscoveryPersonalizedModuleListContextInput personalizedContext, @NotNull String id4, String templateComponentId, String payloadId, boolean isLoading) {
        Intrinsics.checkNotNullParameter(cardContentSize, "cardContentSize");
        Intrinsics.checkNotNullParameter(personalizedContext, "personalizedContext");
        Intrinsics.checkNotNullParameter(id4, "id");
        return new DestinationRecommendationItem(cardContentSize, personalizedContext, id4, templateComponentId, payloadId, isLoading);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DestinationRecommendationItem)) {
            return false;
        }
        DestinationRecommendationItem destinationRecommendationItem = (DestinationRecommendationItem) other;
        return this.cardContentSize == destinationRecommendationItem.cardContentSize && Intrinsics.m123810e(this.personalizedContext, destinationRecommendationItem.personalizedContext) && Intrinsics.m123810e(this.id, destinationRecommendationItem.id) && Intrinsics.m123810e(this.templateComponentId, destinationRecommendationItem.templateComponentId) && Intrinsics.m123810e(this.payloadId, destinationRecommendationItem.payloadId) && this.isLoading == destinationRecommendationItem.isLoading;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public BlockViewType getBlockViewType() {
        return this.blockViewType;
    }

    @NotNull
    public final nh0 getCardContentSize() {
        return this.cardContentSize;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public String getId() {
        return this.id;
    }

    @Override // com.expedia.bookings.androidcommon.uilistitem.TemplateComponentItem
    public String getPayloadId() {
        return this.payloadId;
    }

    @NotNull
    public final DiscoveryPersonalizedModuleListContextInput getPersonalizedContext() {
        return this.personalizedContext;
    }

    @Override // com.expedia.bookings.androidcommon.uilistitem.TemplateComponentItem
    public String getTemplateComponentId() {
        return this.templateComponentId;
    }

    public int hashCode() {
        int iHashCode = ((((this.cardContentSize.hashCode() * 31) + this.personalizedContext.hashCode()) * 31) + this.id.hashCode()) * 31;
        String str = this.templateComponentId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.payloadId;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isLoading);
    }

    @Override // com.expedia.bookings.androidcommon.uilistitem.TemplateComponentItem
    /* renamed from: isLoading */
    public boolean getIsLoading() {
        return this.isLoading;
    }

    @NotNull
    public String toString() {
        return "DestinationRecommendationItem(cardContentSize=" + this.cardContentSize + ", personalizedContext=" + this.personalizedContext + ", id=" + this.id + ", templateComponentId=" + this.templateComponentId + ", payloadId=" + this.payloadId + ", isLoading=" + this.isLoading + ")";
    }

    public DestinationRecommendationItem(@NotNull nh0 cardContentSize, @NotNull DiscoveryPersonalizedModuleListContextInput personalizedContext, @NotNull String id4, String str, String str2, boolean z14) {
        Intrinsics.checkNotNullParameter(cardContentSize, "cardContentSize");
        Intrinsics.checkNotNullParameter(personalizedContext, "personalizedContext");
        Intrinsics.checkNotNullParameter(id4, "id");
        this.cardContentSize = cardContentSize;
        this.personalizedContext = personalizedContext;
        this.id = id4;
        this.templateComponentId = str;
        this.payloadId = str2;
        this.isLoading = z14;
        this.blockViewType = BlockViewType.DESTINATION_RECOMMENDATIONS;
    }
}
