package com.expedia.bookings.androidcommon.merch;

import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import com.expedia.bookings.androidcommon.uilistitem.MerchItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MerchCampaignsBlock.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J/\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/merch/MerchCampaignsBlock;", "Lcom/expedia/bookings/androidcommon/template/block/Block;", "id", "", "title", "tiles", "", "Lcom/expedia/bookings/androidcommon/uilistitem/MerchItem;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getTitle", "getTiles", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class MerchCampaignsBlock implements Block {
    public static final int $stable = 0;

    @NotNull
    private final String id;

    @NotNull
    private final List<MerchItem> tiles;
    private final String title;

    public MerchCampaignsBlock(@NotNull String id4, String str, @NotNull List<MerchItem> tiles) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(tiles, "tiles");
        this.id = id4;
        this.title = str;
        this.tiles = tiles;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MerchCampaignsBlock copy$default(MerchCampaignsBlock merchCampaignsBlock, String str, String str2, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = merchCampaignsBlock.id;
        }
        if ((i14 & 2) != 0) {
            str2 = merchCampaignsBlock.title;
        }
        if ((i14 & 4) != 0) {
            list = merchCampaignsBlock.tiles;
        }
        return merchCampaignsBlock.copy(str, str2, list);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final List<MerchItem> component3() {
        return this.tiles;
    }

    @NotNull
    public final MerchCampaignsBlock copy(@NotNull String id4, String title, @NotNull List<MerchItem> tiles) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(tiles, "tiles");
        return new MerchCampaignsBlock(id4, title, tiles);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MerchCampaignsBlock)) {
            return false;
        }
        MerchCampaignsBlock merchCampaignsBlock = (MerchCampaignsBlock) other;
        return Intrinsics.m123810e(this.id, merchCampaignsBlock.id) && Intrinsics.m123810e(this.title, merchCampaignsBlock.title) && Intrinsics.m123810e(this.tiles, merchCampaignsBlock.tiles);
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    public BlockViewType getBlockViewType() {
        return Block.DefaultImpls.getBlockViewType(this);
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public String getId() {
        return this.id;
    }

    @NotNull
    public final List<MerchItem> getTiles() {
        return this.tiles;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.title;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.tiles.hashCode();
    }

    @NotNull
    public String toString() {
        return "MerchCampaignsBlock(id=" + this.id + ", title=" + this.title + ", tiles=" + this.tiles + ")";
    }
}
