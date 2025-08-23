package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReferFriendCardItem.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J1\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/ReferFriendCardItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "tile", "Lcom/expedia/bookings/androidcommon/uilistitem/ReferAFriendTileItem;", "showBackgroundAccent50", "", "shouldUseShareUIBanner", "id", "", "<init>", "(Lcom/expedia/bookings/androidcommon/uilistitem/ReferAFriendTileItem;ZZLjava/lang/String;)V", "getTile", "()Lcom/expedia/bookings/androidcommon/uilistitem/ReferAFriendTileItem;", "getShowBackgroundAccent50", "()Z", "getShouldUseShareUIBanner", "getId", "()Ljava/lang/String;", "blockViewType", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "getBlockViewType", "()Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ReferFriendCardItem implements StorefrontItem {
    public static final int $stable = 0;

    @NotNull
    private final BlockViewType blockViewType;

    @NotNull
    private final String id;
    private final boolean shouldUseShareUIBanner;
    private final boolean showBackgroundAccent50;

    @NotNull
    private final ReferAFriendTileItem tile;

    public ReferFriendCardItem(@NotNull ReferAFriendTileItem tile, boolean z14, boolean z15, @NotNull String id4) {
        Intrinsics.checkNotNullParameter(tile, "tile");
        Intrinsics.checkNotNullParameter(id4, "id");
        this.tile = tile;
        this.showBackgroundAccent50 = z14;
        this.shouldUseShareUIBanner = z15;
        this.id = id4;
        this.blockViewType = BlockViewType.REFER_A_FRIEND;
    }

    public static /* synthetic */ ReferFriendCardItem copy$default(ReferFriendCardItem referFriendCardItem, ReferAFriendTileItem referAFriendTileItem, boolean z14, boolean z15, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            referAFriendTileItem = referFriendCardItem.tile;
        }
        if ((i14 & 2) != 0) {
            z14 = referFriendCardItem.showBackgroundAccent50;
        }
        if ((i14 & 4) != 0) {
            z15 = referFriendCardItem.shouldUseShareUIBanner;
        }
        if ((i14 & 8) != 0) {
            str = referFriendCardItem.id;
        }
        return referFriendCardItem.copy(referAFriendTileItem, z14, z15, str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final ReferAFriendTileItem getTile() {
        return this.tile;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getShowBackgroundAccent50() {
        return this.showBackgroundAccent50;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getShouldUseShareUIBanner() {
        return this.shouldUseShareUIBanner;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final ReferFriendCardItem copy(@NotNull ReferAFriendTileItem tile, boolean showBackgroundAccent50, boolean shouldUseShareUIBanner, @NotNull String id4) {
        Intrinsics.checkNotNullParameter(tile, "tile");
        Intrinsics.checkNotNullParameter(id4, "id");
        return new ReferFriendCardItem(tile, showBackgroundAccent50, shouldUseShareUIBanner, id4);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReferFriendCardItem)) {
            return false;
        }
        ReferFriendCardItem referFriendCardItem = (ReferFriendCardItem) other;
        return Intrinsics.m123810e(this.tile, referFriendCardItem.tile) && this.showBackgroundAccent50 == referFriendCardItem.showBackgroundAccent50 && this.shouldUseShareUIBanner == referFriendCardItem.shouldUseShareUIBanner && Intrinsics.m123810e(this.id, referFriendCardItem.id);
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

    public final boolean getShouldUseShareUIBanner() {
        return this.shouldUseShareUIBanner;
    }

    public final boolean getShowBackgroundAccent50() {
        return this.showBackgroundAccent50;
    }

    @NotNull
    public final ReferAFriendTileItem getTile() {
        return this.tile;
    }

    public int hashCode() {
        return (((((this.tile.hashCode() * 31) + Boolean.hashCode(this.showBackgroundAccent50)) * 31) + Boolean.hashCode(this.shouldUseShareUIBanner)) * 31) + this.id.hashCode();
    }

    @NotNull
    public String toString() {
        return "ReferFriendCardItem(tile=" + this.tile + ", showBackgroundAccent50=" + this.showBackgroundAccent50 + ", shouldUseShareUIBanner=" + this.shouldUseShareUIBanner + ", id=" + this.id + ")";
    }

    public /* synthetic */ ReferFriendCardItem(ReferAFriendTileItem referAFriendTileItem, boolean z14, boolean z15, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(referAFriendTileItem, (i14 & 2) != 0 ? false : z14, (i14 & 4) != 0 ? false : z15, (i14 & 8) != 0 ? "refer_friend" : str);
    }
}
