package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p353jl.TravelStoryCarouselQuery;

/* compiled from: TravelStoryCarouselItem.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007R\u001a\u0010\u0017\u001a\u00020\n8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\fR\u001a\u0010\u001b\u001a\u00020\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/TravelStoryCarouselItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "Ljl/f$d;", "data", "<init>", "(Ljl/f$d;)V", "component1", "()Ljl/f$d;", "copy", "(Ljl/f$d;)Lcom/expedia/bookings/androidcommon/uilistitem/TravelStoryCarouselItem;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljl/f$d;", "getData", "id", "Ljava/lang/String;", "getId", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "blockViewType", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "getBlockViewType", "()Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TravelStoryCarouselItem implements StorefrontItem {
    public static final int $stable = 0;

    @NotNull
    private final BlockViewType blockViewType;

    @NotNull
    private final TravelStoryCarouselQuery.Data data;

    @NotNull
    private final String id;

    public TravelStoryCarouselItem(@NotNull TravelStoryCarouselQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        this.id = UIListItemIds.TRAVEL_STORY_CAROUSEL;
        this.blockViewType = BlockViewType.TRAVEL_STORY_CAROUSEL;
    }

    public static /* synthetic */ TravelStoryCarouselItem copy$default(TravelStoryCarouselItem travelStoryCarouselItem, TravelStoryCarouselQuery.Data data, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            data = travelStoryCarouselItem.data;
        }
        return travelStoryCarouselItem.copy(data);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final TravelStoryCarouselQuery.Data getData() {
        return this.data;
    }

    @NotNull
    public final TravelStoryCarouselItem copy(@NotNull TravelStoryCarouselQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new TravelStoryCarouselItem(data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TravelStoryCarouselItem) && Intrinsics.m123810e(this.data, ((TravelStoryCarouselItem) other).data);
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public BlockViewType getBlockViewType() {
        return this.blockViewType;
    }

    @NotNull
    public final TravelStoryCarouselQuery.Data getData() {
        return this.data;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public String getId() {
        return this.id;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "TravelStoryCarouselItem(data=" + this.data + ")";
    }
}
