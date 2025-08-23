package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import com.expedia.bookings.data.sdui.trips.SDUITripsRecentSearches;
import com.expedia.bookings.launch.template.TemplateOrderingUseCase;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecentSearchCarouselItem.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B;\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003JA\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/RecentSearchCarouselItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/TemplateComponentItem;", "data", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearches;", "id", "", "templateComponentId", TemplateOrderingUseCase.CONFIG_PAYLOAD_ID, "isLoading", "", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearches;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getData", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearches;", "getId", "()Ljava/lang/String;", "getTemplateComponentId", "getPayloadId", "()Z", "blockViewType", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "getBlockViewType", "()Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class RecentSearchCarouselItem extends TemplateComponentItem implements StorefrontItem {
    public static final int $stable = 0;

    @NotNull
    private final BlockViewType blockViewType;
    private final SDUITripsRecentSearches data;

    @NotNull
    private final String id;
    private final boolean isLoading;
    private final String payloadId;
    private final String templateComponentId;

    public /* synthetic */ RecentSearchCarouselItem(SDUITripsRecentSearches sDUITripsRecentSearches, String str, String str2, String str3, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(sDUITripsRecentSearches, (i14 & 2) != 0 ? UIListItemIds.RECENT_SEARCHES_CAROUSEL : str, (i14 & 4) != 0 ? null : str2, (i14 & 8) != 0 ? null : str3, z14);
    }

    public static /* synthetic */ RecentSearchCarouselItem copy$default(RecentSearchCarouselItem recentSearchCarouselItem, SDUITripsRecentSearches sDUITripsRecentSearches, String str, String str2, String str3, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUITripsRecentSearches = recentSearchCarouselItem.data;
        }
        if ((i14 & 2) != 0) {
            str = recentSearchCarouselItem.id;
        }
        if ((i14 & 4) != 0) {
            str2 = recentSearchCarouselItem.templateComponentId;
        }
        if ((i14 & 8) != 0) {
            str3 = recentSearchCarouselItem.payloadId;
        }
        if ((i14 & 16) != 0) {
            z14 = recentSearchCarouselItem.isLoading;
        }
        boolean z15 = z14;
        String str4 = str2;
        return recentSearchCarouselItem.copy(sDUITripsRecentSearches, str, str4, str3, z15);
    }

    /* renamed from: component1, reason: from getter */
    public final SDUITripsRecentSearches getData() {
        return this.data;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTemplateComponentId() {
        return this.templateComponentId;
    }

    /* renamed from: component4, reason: from getter */
    public final String getPayloadId() {
        return this.payloadId;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    @NotNull
    public final RecentSearchCarouselItem copy(SDUITripsRecentSearches data, @NotNull String id4, String templateComponentId, String payloadId, boolean isLoading) {
        Intrinsics.checkNotNullParameter(id4, "id");
        return new RecentSearchCarouselItem(data, id4, templateComponentId, payloadId, isLoading);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecentSearchCarouselItem)) {
            return false;
        }
        RecentSearchCarouselItem recentSearchCarouselItem = (RecentSearchCarouselItem) other;
        return Intrinsics.m123810e(this.data, recentSearchCarouselItem.data) && Intrinsics.m123810e(this.id, recentSearchCarouselItem.id) && Intrinsics.m123810e(this.templateComponentId, recentSearchCarouselItem.templateComponentId) && Intrinsics.m123810e(this.payloadId, recentSearchCarouselItem.payloadId) && this.isLoading == recentSearchCarouselItem.isLoading;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public BlockViewType getBlockViewType() {
        return this.blockViewType;
    }

    public final SDUITripsRecentSearches getData() {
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
        SDUITripsRecentSearches sDUITripsRecentSearches = this.data;
        int iHashCode = (((sDUITripsRecentSearches == null ? 0 : sDUITripsRecentSearches.hashCode()) * 31) + this.id.hashCode()) * 31;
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
        return "RecentSearchCarouselItem(data=" + this.data + ", id=" + this.id + ", templateComponentId=" + this.templateComponentId + ", payloadId=" + this.payloadId + ", isLoading=" + this.isLoading + ")";
    }

    public RecentSearchCarouselItem(SDUITripsRecentSearches sDUITripsRecentSearches, @NotNull String id4, String str, String str2, boolean z14) {
        Intrinsics.checkNotNullParameter(id4, "id");
        this.data = sDUITripsRecentSearches;
        this.id = id4;
        this.templateComponentId = str;
        this.payloadId = str2;
        this.isLoading = z14;
        this.blockViewType = BlockViewType.RECENT_CAROUSEL_SEARCHES;
    }
}
