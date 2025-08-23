package com.expedia.flights.rateDetails.messagingcard.ckoreassurance;

import com.expedia.flights.rateDetails.template.Block;
import com.expedia.flights.rateDetails.template.BlockViewType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CkoMessagingCardItem.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/messagingcard/ckoreassurance/CkoMessagingCardItem;", "Lcom/expedia/flights/rateDetails/template/Block;", "id", "", "model", "Lcom/expedia/flights/rateDetails/messagingcard/ckoreassurance/CkoReassuranceModel;", "<init>", "(Ljava/lang/String;Lcom/expedia/flights/rateDetails/messagingcard/ckoreassurance/CkoReassuranceModel;)V", "getId", "()Ljava/lang/String;", "getModel", "()Lcom/expedia/flights/rateDetails/messagingcard/ckoreassurance/CkoReassuranceModel;", "blockViewType", "Lcom/expedia/flights/rateDetails/template/BlockViewType;", "getBlockViewType", "()Lcom/expedia/flights/rateDetails/template/BlockViewType;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class CkoMessagingCardItem implements Block {
    public static final int $stable = 0;

    /* renamed from: ID */
    @NotNull
    public static final String f52093ID = "CKOReassuranceMessagingCard";

    @NotNull
    private final BlockViewType blockViewType;

    @NotNull
    private final String id;

    @NotNull
    private final CkoReassuranceModel model;

    public CkoMessagingCardItem(@NotNull String id4, @NotNull CkoReassuranceModel model) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(model, "model");
        this.id = id4;
        this.model = model;
        this.blockViewType = BlockViewType.CKOREASSURANCE;
    }

    public static /* synthetic */ CkoMessagingCardItem copy$default(CkoMessagingCardItem ckoMessagingCardItem, String str, CkoReassuranceModel ckoReassuranceModel, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = ckoMessagingCardItem.id;
        }
        if ((i14 & 2) != 0) {
            ckoReassuranceModel = ckoMessagingCardItem.model;
        }
        return ckoMessagingCardItem.copy(str, ckoReassuranceModel);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final CkoReassuranceModel getModel() {
        return this.model;
    }

    @NotNull
    public final CkoMessagingCardItem copy(@NotNull String id4, @NotNull CkoReassuranceModel model) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(model, "model");
        return new CkoMessagingCardItem(id4, model);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CkoMessagingCardItem)) {
            return false;
        }
        CkoMessagingCardItem ckoMessagingCardItem = (CkoMessagingCardItem) other;
        return Intrinsics.m123810e(this.id, ckoMessagingCardItem.id) && Intrinsics.m123810e(this.model, ckoMessagingCardItem.model);
    }

    @Override // com.expedia.flights.rateDetails.template.Block
    @NotNull
    public BlockViewType getBlockViewType() {
        return this.blockViewType;
    }

    @Override // com.expedia.flights.rateDetails.template.Block
    @NotNull
    public String getId() {
        return this.id;
    }

    @NotNull
    public final CkoReassuranceModel getModel() {
        return this.model;
    }

    public int hashCode() {
        return (this.id.hashCode() * 31) + this.model.hashCode();
    }

    @NotNull
    public String toString() {
        return "CkoMessagingCardItem(id=" + this.id + ", model=" + this.model + ")";
    }

    public /* synthetic */ CkoMessagingCardItem(String str, CkoReassuranceModel ckoReassuranceModel, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? f52093ID : str, ckoReassuranceModel);
    }
}
