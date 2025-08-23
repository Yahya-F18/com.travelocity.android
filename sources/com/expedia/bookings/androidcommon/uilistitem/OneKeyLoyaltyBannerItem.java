package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p604sw.AndroidOneKeyLoyaltyBannerQuery;
import uz2.AbstractC76863d;

/* compiled from: OneKeyLoyaltyBannerItem.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u001a\u0010\u001d\u001a\u00020\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/OneKeyLoyaltyBannerItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "", "id", "Luz2/d;", "Lsw/a$b;", "tile", "<init>", "(Ljava/lang/String;Luz2/d;)V", "component1", "()Ljava/lang/String;", "component2", "()Luz2/d;", "copy", "(Ljava/lang/String;Luz2/d;)Lcom/expedia/bookings/androidcommon/uilistitem/OneKeyLoyaltyBannerItem;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "Luz2/d;", "getTile", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "blockViewType", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "getBlockViewType", "()Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class OneKeyLoyaltyBannerItem implements StorefrontItem {
    public static final int $stable = 0;

    @NotNull
    private final BlockViewType blockViewType;

    @NotNull
    private final String id;

    @NotNull
    private final AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data> tile;

    public OneKeyLoyaltyBannerItem(@NotNull String id4, @NotNull AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data> tile) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(tile, "tile");
        this.id = id4;
        this.tile = tile;
        this.blockViewType = BlockViewType.ONE_KEY_LOYALTY_BANNER;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OneKeyLoyaltyBannerItem copy$default(OneKeyLoyaltyBannerItem oneKeyLoyaltyBannerItem, String str, AbstractC76863d abstractC76863d, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = oneKeyLoyaltyBannerItem.id;
        }
        if ((i14 & 2) != 0) {
            abstractC76863d = oneKeyLoyaltyBannerItem.tile;
        }
        return oneKeyLoyaltyBannerItem.copy(str, abstractC76863d);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data> component2() {
        return this.tile;
    }

    @NotNull
    public final OneKeyLoyaltyBannerItem copy(@NotNull String id4, @NotNull AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data> tile) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(tile, "tile");
        return new OneKeyLoyaltyBannerItem(id4, tile);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneKeyLoyaltyBannerItem)) {
            return false;
        }
        OneKeyLoyaltyBannerItem oneKeyLoyaltyBannerItem = (OneKeyLoyaltyBannerItem) other;
        return Intrinsics.m123810e(this.id, oneKeyLoyaltyBannerItem.id) && Intrinsics.m123810e(this.tile, oneKeyLoyaltyBannerItem.tile);
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public BlockViewType getBlockViewType() {
        return this.blockViewType;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public String getId() {
        return this.id;
    }

    @NotNull
    public final AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data> getTile() {
        return this.tile;
    }

    public int hashCode() {
        return (this.id.hashCode() * 31) + this.tile.hashCode();
    }

    @NotNull
    public String toString() {
        return "OneKeyLoyaltyBannerItem(id=" + this.id + ", tile=" + this.tile + ")";
    }

    public /* synthetic */ OneKeyLoyaltyBannerItem(String str, AbstractC76863d abstractC76863d, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? UIListItemIds.ONE_KEY_LOYALTY_BANNER : str, abstractC76863d);
    }
}
