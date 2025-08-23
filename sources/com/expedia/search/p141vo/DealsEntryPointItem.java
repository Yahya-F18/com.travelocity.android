package com.expedia.search.p141vo;

import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import com.expedia.bookings.androidcommon.uilistitem.UIListItemIds;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vw1.DealsEntryCardData;

/* compiled from: DealsEntryPointItem.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007R\u001a\u0010\u0017\u001a\u00020\n8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\fR\u001a\u0010\u001b\u001a\u00020\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/search/vo/DealsEntryPointItem;", "Lcom/expedia/bookings/androidcommon/template/block/Block;", "Lvw1/a;", "card", "<init>", "(Lvw1/a;)V", "component1", "()Lvw1/a;", "copy", "(Lvw1/a;)Lcom/expedia/search/vo/DealsEntryPointItem;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lvw1/a;", "getCard", "id", "Ljava/lang/String;", "getId", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "blockViewType", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "getBlockViewType", "()Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class DealsEntryPointItem implements Block {
    public static final int $stable = 0;

    @NotNull
    private final BlockViewType blockViewType;

    @NotNull
    private final DealsEntryCardData card;

    @NotNull
    private final String id;

    public DealsEntryPointItem(@NotNull DealsEntryCardData card) {
        Intrinsics.checkNotNullParameter(card, "card");
        this.card = card;
        this.id = UIListItemIds.DEALS_ENTRY_CARD;
        this.blockViewType = BlockViewType.DEALS_ENTRY_CARD;
    }

    public static /* synthetic */ DealsEntryPointItem copy$default(DealsEntryPointItem dealsEntryPointItem, DealsEntryCardData dealsEntryCardData, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            dealsEntryCardData = dealsEntryPointItem.card;
        }
        return dealsEntryPointItem.copy(dealsEntryCardData);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final DealsEntryCardData getCard() {
        return this.card;
    }

    @NotNull
    public final DealsEntryPointItem copy(@NotNull DealsEntryCardData card) {
        Intrinsics.checkNotNullParameter(card, "card");
        return new DealsEntryPointItem(card);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DealsEntryPointItem) && Intrinsics.m123810e(this.card, ((DealsEntryPointItem) other).card);
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public BlockViewType getBlockViewType() {
        return this.blockViewType;
    }

    @NotNull
    public final DealsEntryCardData getCard() {
        return this.card;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public String getId() {
        return this.id;
    }

    public int hashCode() {
        return this.card.hashCode();
    }

    @NotNull
    public String toString() {
        return "DealsEntryPointItem(card=" + this.card + ")";
    }
}
