package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import com.expedia.bookings.androidcommon.util.ScreenSizeBorderRatioByPage;
import com.expedia.bookings.launch.template.TemplateOrderingUseCase;
import fo.DiscoveryRecentActivityModuleQuery;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.nh0;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import zz1.DiscoveryCardsProperties;

/* compiled from: RecentlyViewedPropertiesV2Item.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002BU\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0012J\u0018\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0015Jb\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0012J\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b'\u0010\u0012R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b(\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b\u0007\u0010\u0015R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b*\u0010\u0012R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b,\u0010\u0018R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010-\u001a\u0004\b.\u0010\u001aR\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010)\u001a\u0004\b\u000e\u0010\u0015R\u001a\u00100\u001a\u00020/8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103¨\u00064"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/RecentlyViewedPropertiesV2Item;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/TemplateComponentItem;", "", "id", "templateComponentId", "", "isLoading", TemplateOrderingUseCase.CONFIG_PAYLOAD_ID, "Luz2/d;", "Lfo/c$b;", "data", "Lzz1/w;", "cardProperties", "isFnFVersion", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Luz2/d;Lzz1/w;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "component4", "component5", "()Luz2/d;", "component6", "()Lzz1/w;", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Luz2/d;Lzz1/w;Z)Lcom/expedia/bookings/androidcommon/uilistitem/RecentlyViewedPropertiesV2Item;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getTemplateComponentId", "Z", "getPayloadId", "Luz2/d;", "getData", "Lzz1/w;", "getCardProperties", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "blockViewType", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "getBlockViewType", "()Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class RecentlyViewedPropertiesV2Item extends TemplateComponentItem implements StorefrontItem {
    public static final int $stable = 0;

    @NotNull
    private final BlockViewType blockViewType;

    @NotNull
    private final DiscoveryCardsProperties cardProperties;

    @NotNull
    private final AbstractC76863d<DiscoveryRecentActivityModuleQuery.Data> data;

    @NotNull
    private final String id;
    private final boolean isFnFVersion;
    private final boolean isLoading;
    private final String payloadId;
    private final String templateComponentId;

    public /* synthetic */ RecentlyViewedPropertiesV2Item(String str, String str2, boolean z14, String str3, AbstractC76863d abstractC76863d, DiscoveryCardsProperties c89012w, boolean z15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? UIListItemIds.RECENTLY_VIEWED_V2_CARD : str, (i14 & 2) != 0 ? null : str2, z14, (i14 & 8) != 0 ? null : str3, abstractC76863d, (i14 & 32) != 0 ? new DiscoveryCardsProperties(nh0.f196383q, null, null, null, null, false, ScreenSizeBorderRatioByPage.HOME.getBorderRatio(), false, null, false, null, null, null, false, 16318, null) : c89012w, (i14 & 64) != 0 ? false : z15);
    }

    public static /* synthetic */ RecentlyViewedPropertiesV2Item copy$default(RecentlyViewedPropertiesV2Item recentlyViewedPropertiesV2Item, String str, String str2, boolean z14, String str3, AbstractC76863d abstractC76863d, DiscoveryCardsProperties c89012w, boolean z15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = recentlyViewedPropertiesV2Item.id;
        }
        if ((i14 & 2) != 0) {
            str2 = recentlyViewedPropertiesV2Item.templateComponentId;
        }
        if ((i14 & 4) != 0) {
            z14 = recentlyViewedPropertiesV2Item.isLoading;
        }
        if ((i14 & 8) != 0) {
            str3 = recentlyViewedPropertiesV2Item.payloadId;
        }
        if ((i14 & 16) != 0) {
            abstractC76863d = recentlyViewedPropertiesV2Item.data;
        }
        if ((i14 & 32) != 0) {
            c89012w = recentlyViewedPropertiesV2Item.cardProperties;
        }
        if ((i14 & 64) != 0) {
            z15 = recentlyViewedPropertiesV2Item.isFnFVersion;
        }
        DiscoveryCardsProperties c89012w2 = c89012w;
        boolean z16 = z15;
        AbstractC76863d abstractC76863d2 = abstractC76863d;
        boolean z17 = z14;
        return recentlyViewedPropertiesV2Item.copy(str, str2, z17, str3, abstractC76863d2, c89012w2, z16);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTemplateComponentId() {
        return this.templateComponentId;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* renamed from: component4, reason: from getter */
    public final String getPayloadId() {
        return this.payloadId;
    }

    @NotNull
    public final AbstractC76863d<DiscoveryRecentActivityModuleQuery.Data> component5() {
        return this.data;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final DiscoveryCardsProperties getCardProperties() {
        return this.cardProperties;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getIsFnFVersion() {
        return this.isFnFVersion;
    }

    @NotNull
    public final RecentlyViewedPropertiesV2Item copy(@NotNull String id4, String templateComponentId, boolean isLoading, String payloadId, @NotNull AbstractC76863d<DiscoveryRecentActivityModuleQuery.Data> data, @NotNull DiscoveryCardsProperties cardProperties, boolean isFnFVersion) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(cardProperties, "cardProperties");
        return new RecentlyViewedPropertiesV2Item(id4, templateComponentId, isLoading, payloadId, data, cardProperties, isFnFVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecentlyViewedPropertiesV2Item)) {
            return false;
        }
        RecentlyViewedPropertiesV2Item recentlyViewedPropertiesV2Item = (RecentlyViewedPropertiesV2Item) other;
        return Intrinsics.m123810e(this.id, recentlyViewedPropertiesV2Item.id) && Intrinsics.m123810e(this.templateComponentId, recentlyViewedPropertiesV2Item.templateComponentId) && this.isLoading == recentlyViewedPropertiesV2Item.isLoading && Intrinsics.m123810e(this.payloadId, recentlyViewedPropertiesV2Item.payloadId) && Intrinsics.m123810e(this.data, recentlyViewedPropertiesV2Item.data) && Intrinsics.m123810e(this.cardProperties, recentlyViewedPropertiesV2Item.cardProperties) && this.isFnFVersion == recentlyViewedPropertiesV2Item.isFnFVersion;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public BlockViewType getBlockViewType() {
        return this.blockViewType;
    }

    @NotNull
    public final DiscoveryCardsProperties getCardProperties() {
        return this.cardProperties;
    }

    @NotNull
    public final AbstractC76863d<DiscoveryRecentActivityModuleQuery.Data> getData() {
        return this.data;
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

    @Override // com.expedia.bookings.androidcommon.uilistitem.TemplateComponentItem
    public String getTemplateComponentId() {
        return this.templateComponentId;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.templateComponentId;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isLoading)) * 31;
        String str2 = this.payloadId;
        return ((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.data.hashCode()) * 31) + this.cardProperties.hashCode()) * 31) + Boolean.hashCode(this.isFnFVersion);
    }

    public final boolean isFnFVersion() {
        return this.isFnFVersion;
    }

    @Override // com.expedia.bookings.androidcommon.uilistitem.TemplateComponentItem
    /* renamed from: isLoading */
    public boolean getIsLoading() {
        return this.isLoading;
    }

    @NotNull
    public String toString() {
        return "RecentlyViewedPropertiesV2Item(id=" + this.id + ", templateComponentId=" + this.templateComponentId + ", isLoading=" + this.isLoading + ", payloadId=" + this.payloadId + ", data=" + this.data + ", cardProperties=" + this.cardProperties + ", isFnFVersion=" + this.isFnFVersion + ")";
    }

    public RecentlyViewedPropertiesV2Item(@NotNull String id4, String str, boolean z14, String str2, @NotNull AbstractC76863d<DiscoveryRecentActivityModuleQuery.Data> data, @NotNull DiscoveryCardsProperties cardProperties, boolean z15) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(cardProperties, "cardProperties");
        this.id = id4;
        this.templateComponentId = str;
        this.isLoading = z14;
        this.payloadId = str2;
        this.data = data;
        this.cardProperties = cardProperties;
        this.isFnFVersion = z15;
        this.blockViewType = BlockViewType.RECENTLY_VIEWED_PROPERTIES;
    }
}
