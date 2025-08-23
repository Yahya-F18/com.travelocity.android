package com.expedia.flights.details.oneClickFareUpgrade;

import com.expedia.flights.rateDetails.template.Block;
import com.expedia.flights.rateDetails.template.BlockViewType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import l62.OneClickFareUpgradeDataHelper;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsOneClickFareUpgradeCardItem.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0019\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u0014\u0010\u001e\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006 "}, m122960d2 = {"Lcom/expedia/flights/details/oneClickFareUpgrade/FlightsOneClickFareUpgradeCardItem;", "Lcom/expedia/flights/rateDetails/template/Block;", "", "id", "Ll62/w;", "model", "<init>", "(Ljava/lang/String;Ll62/w;)V", "component1", "()Ljava/lang/String;", "component2", "()Ll62/w;", "copy", "(Ljava/lang/String;Ll62/w;)Lcom/expedia/flights/details/oneClickFareUpgrade/FlightsOneClickFareUpgradeCardItem;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "Ll62/w;", "getModel", "Lcom/expedia/flights/rateDetails/template/BlockViewType;", "getBlockViewType", "()Lcom/expedia/flights/rateDetails/template/BlockViewType;", "blockViewType", "Companion", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FlightsOneClickFareUpgradeCardItem implements Block {
    public static final int $stable = 0;

    /* renamed from: ID */
    @NotNull
    public static final String f51820ID = "FlightsOneClickFareUpgradeCard";

    @NotNull
    private final String id;

    @NotNull
    private final OneClickFareUpgradeDataHelper model;

    public FlightsOneClickFareUpgradeCardItem(@NotNull String id4, @NotNull OneClickFareUpgradeDataHelper model) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(model, "model");
        this.id = id4;
        this.model = model;
    }

    public static /* synthetic */ FlightsOneClickFareUpgradeCardItem copy$default(FlightsOneClickFareUpgradeCardItem flightsOneClickFareUpgradeCardItem, String str, OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = flightsOneClickFareUpgradeCardItem.id;
        }
        if ((i14 & 2) != 0) {
            oneClickFareUpgradeDataHelper = flightsOneClickFareUpgradeCardItem.model;
        }
        return flightsOneClickFareUpgradeCardItem.copy(str, oneClickFareUpgradeDataHelper);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final OneClickFareUpgradeDataHelper getModel() {
        return this.model;
    }

    @NotNull
    public final FlightsOneClickFareUpgradeCardItem copy(@NotNull String id4, @NotNull OneClickFareUpgradeDataHelper model) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(model, "model");
        return new FlightsOneClickFareUpgradeCardItem(id4, model);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsOneClickFareUpgradeCardItem)) {
            return false;
        }
        FlightsOneClickFareUpgradeCardItem flightsOneClickFareUpgradeCardItem = (FlightsOneClickFareUpgradeCardItem) other;
        return Intrinsics.m123810e(this.id, flightsOneClickFareUpgradeCardItem.id) && Intrinsics.m123810e(this.model, flightsOneClickFareUpgradeCardItem.model);
    }

    @Override // com.expedia.flights.rateDetails.template.Block
    @NotNull
    public BlockViewType getBlockViewType() {
        return BlockViewType.ONECLICKFAREUPGRADE;
    }

    @Override // com.expedia.flights.rateDetails.template.Block
    @NotNull
    public String getId() {
        return this.id;
    }

    @NotNull
    public final OneClickFareUpgradeDataHelper getModel() {
        return this.model;
    }

    public int hashCode() {
        return (this.id.hashCode() * 31) + this.model.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsOneClickFareUpgradeCardItem(id=" + this.id + ", model=" + this.model + ")";
    }

    public /* synthetic */ FlightsOneClickFareUpgradeCardItem(String str, OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? f51820ID : str, oneClickFareUpgradeDataHelper);
    }
}
