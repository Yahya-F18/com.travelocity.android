package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import com.expedia.bookings.androidcommon.uilistitem.StorefrontItem;
import im1.MerchTileVO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MerchItem.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/MerchItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "", "id", "Lim1/c;", "tile", "<init>", "(Ljava/lang/String;Lim1/c;)V", "component1", "()Ljava/lang/String;", "component2", "()Lim1/c;", "copy", "(Ljava/lang/String;Lim1/c;)Lcom/expedia/bookings/androidcommon/uilistitem/MerchItem;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "Lim1/c;", "getTile", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class MerchItem implements StorefrontItem {
    public static final int $stable = 0;

    @NotNull
    private final String id;

    @NotNull
    private final MerchTileVO tile;

    public MerchItem(@NotNull String id4, @NotNull MerchTileVO tile) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(tile, "tile");
        this.id = id4;
        this.tile = tile;
    }

    public static /* synthetic */ MerchItem copy$default(MerchItem merchItem, String str, MerchTileVO merchTileVO, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = merchItem.id;
        }
        if ((i14 & 2) != 0) {
            merchTileVO = merchItem.tile;
        }
        return merchItem.copy(str, merchTileVO);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final MerchTileVO getTile() {
        return this.tile;
    }

    @NotNull
    public final MerchItem copy(@NotNull String id4, @NotNull MerchTileVO tile) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(tile, "tile");
        return new MerchItem(id4, tile);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MerchItem)) {
            return false;
        }
        MerchItem merchItem = (MerchItem) other;
        return Intrinsics.m123810e(this.id, merchItem.id) && Intrinsics.m123810e(this.tile, merchItem.tile);
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    public BlockViewType getBlockViewType() {
        return StorefrontItem.DefaultImpls.getBlockViewType(this);
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public String getId() {
        return this.id;
    }

    @NotNull
    public final MerchTileVO getTile() {
        return this.tile;
    }

    public int hashCode() {
        return (this.id.hashCode() * 31) + this.tile.hashCode();
    }

    @NotNull
    public String toString() {
        return "MerchItem(id=" + this.id + ", tile=" + this.tile + ")";
    }
}
