package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.s73;
import org.jetbrains.annotations.NotNull;

/* compiled from: PickUpWhereYouLeftOffHeaderItem.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000fR\u001a\u0010!\u001a\u00020 8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/PickUpWhereYouLeftOffHeaderItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "", "id", "Lmd0/s73;", "lob", "", "shouldDisplay", "<init>", "(Ljava/lang/String;Lmd0/s73;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Lmd0/s73;", "component3", "()Z", "copy", "(Ljava/lang/String;Lmd0/s73;Z)Lcom/expedia/bookings/androidcommon/uilistitem/PickUpWhereYouLeftOffHeaderItem;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "Lmd0/s73;", "getLob", "Z", "getShouldDisplay", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "blockViewType", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "getBlockViewType", "()Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PickUpWhereYouLeftOffHeaderItem implements StorefrontItem {
    public static final int $stable = 0;

    @NotNull
    private final BlockViewType blockViewType;

    @NotNull
    private final String id;

    @NotNull
    private final s73 lob;
    private final boolean shouldDisplay;

    public PickUpWhereYouLeftOffHeaderItem(@NotNull String id4, @NotNull s73 lob, boolean z14) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(lob, "lob");
        this.id = id4;
        this.lob = lob;
        this.shouldDisplay = z14;
        this.blockViewType = BlockViewType.PUWYLO_HEADER;
    }

    public static /* synthetic */ PickUpWhereYouLeftOffHeaderItem copy$default(PickUpWhereYouLeftOffHeaderItem pickUpWhereYouLeftOffHeaderItem, String str, s73 s73Var, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = pickUpWhereYouLeftOffHeaderItem.id;
        }
        if ((i14 & 2) != 0) {
            s73Var = pickUpWhereYouLeftOffHeaderItem.lob;
        }
        if ((i14 & 4) != 0) {
            z14 = pickUpWhereYouLeftOffHeaderItem.shouldDisplay;
        }
        return pickUpWhereYouLeftOffHeaderItem.copy(str, s73Var, z14);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final s73 getLob() {
        return this.lob;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getShouldDisplay() {
        return this.shouldDisplay;
    }

    @NotNull
    public final PickUpWhereYouLeftOffHeaderItem copy(@NotNull String id4, @NotNull s73 lob, boolean shouldDisplay) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(lob, "lob");
        return new PickUpWhereYouLeftOffHeaderItem(id4, lob, shouldDisplay);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PickUpWhereYouLeftOffHeaderItem)) {
            return false;
        }
        PickUpWhereYouLeftOffHeaderItem pickUpWhereYouLeftOffHeaderItem = (PickUpWhereYouLeftOffHeaderItem) other;
        return Intrinsics.m123810e(this.id, pickUpWhereYouLeftOffHeaderItem.id) && this.lob == pickUpWhereYouLeftOffHeaderItem.lob && this.shouldDisplay == pickUpWhereYouLeftOffHeaderItem.shouldDisplay;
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
    public final s73 getLob() {
        return this.lob;
    }

    public final boolean getShouldDisplay() {
        return this.shouldDisplay;
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.lob.hashCode()) * 31) + Boolean.hashCode(this.shouldDisplay);
    }

    @NotNull
    public String toString() {
        return "PickUpWhereYouLeftOffHeaderItem(id=" + this.id + ", lob=" + this.lob + ", shouldDisplay=" + this.shouldDisplay + ")";
    }

    public /* synthetic */ PickUpWhereYouLeftOffHeaderItem(String str, s73 s73Var, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? UIListItemIds.PUWYLO_HEADER : str, s73Var, z14);
    }
}
