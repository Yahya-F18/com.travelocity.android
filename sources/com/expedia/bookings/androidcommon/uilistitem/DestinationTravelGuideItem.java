package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p709wm.DestinationTravelGuideRecommendationQuery;

/* compiled from: DestinationTravelGuideItem.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001a\u0010\u001c\u001a\u00020\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/DestinationTravelGuideItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "Lwm/i$p;", "data", "", "id", "<init>", "(Lwm/i$p;Ljava/lang/String;)V", "component1", "()Lwm/i$p;", "component2", "()Ljava/lang/String;", "copy", "(Lwm/i$p;Ljava/lang/String;)Lcom/expedia/bookings/androidcommon/uilistitem/DestinationTravelGuideItem;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lwm/i$p;", "getData", "Ljava/lang/String;", "getId", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "blockViewType", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "getBlockViewType", "()Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class DestinationTravelGuideItem implements StorefrontItem {
    public static final int $stable = 0;

    @NotNull
    private final BlockViewType blockViewType;

    @NotNull
    private final DestinationTravelGuideRecommendationQuery.TravelGuideRecommendation data;

    @NotNull
    private final String id;

    public DestinationTravelGuideItem(@NotNull DestinationTravelGuideRecommendationQuery.TravelGuideRecommendation data, @NotNull String id4) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(id4, "id");
        this.data = data;
        this.id = id4;
        this.blockViewType = BlockViewType.TRAVEL_GUIDE;
    }

    public static /* synthetic */ DestinationTravelGuideItem copy$default(DestinationTravelGuideItem destinationTravelGuideItem, DestinationTravelGuideRecommendationQuery.TravelGuideRecommendation travelGuideRecommendation, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            travelGuideRecommendation = destinationTravelGuideItem.data;
        }
        if ((i14 & 2) != 0) {
            str = destinationTravelGuideItem.id;
        }
        return destinationTravelGuideItem.copy(travelGuideRecommendation, str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final DestinationTravelGuideRecommendationQuery.TravelGuideRecommendation getData() {
        return this.data;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final DestinationTravelGuideItem copy(@NotNull DestinationTravelGuideRecommendationQuery.TravelGuideRecommendation data, @NotNull String id4) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(id4, "id");
        return new DestinationTravelGuideItem(data, id4);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DestinationTravelGuideItem)) {
            return false;
        }
        DestinationTravelGuideItem destinationTravelGuideItem = (DestinationTravelGuideItem) other;
        return Intrinsics.m123810e(this.data, destinationTravelGuideItem.data) && Intrinsics.m123810e(this.id, destinationTravelGuideItem.id);
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public BlockViewType getBlockViewType() {
        return this.blockViewType;
    }

    @NotNull
    public final DestinationTravelGuideRecommendationQuery.TravelGuideRecommendation getData() {
        return this.data;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public String getId() {
        return this.id;
    }

    public int hashCode() {
        return (this.data.hashCode() * 31) + this.id.hashCode();
    }

    @NotNull
    public String toString() {
        return "DestinationTravelGuideItem(data=" + this.data + ", id=" + this.id + ")";
    }

    public /* synthetic */ DestinationTravelGuideItem(DestinationTravelGuideRecommendationQuery.TravelGuideRecommendation travelGuideRecommendation, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(travelGuideRecommendation, (i14 & 2) != 0 ? UIListItemIds.TRAVEL_GUIDE : str);
    }
}
