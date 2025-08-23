package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p412ln.TravelShopCollectionsQuery;
import uz2.AbstractC76863d;

/* compiled from: DestinationTravelShopItem.kt */
@NoTestCoverageGenerated
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J4\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010\u0010\"\u0004\b!\u0010\"R\u001a\u0010$\u001a\u00020#8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/DestinationTravelShopItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "", "id", "Luz2/d;", "Lln/a$h;", "data", "", "canShowLink", "<init>", "(Ljava/lang/String;Luz2/d;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Luz2/d;", "component3", "()Z", "copy", "(Ljava/lang/String;Luz2/d;Z)Lcom/expedia/bookings/androidcommon/uilistitem/DestinationTravelShopItem;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "Luz2/d;", "getData", "Z", "getCanShowLink", "setCanShowLink", "(Z)V", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "blockViewType", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "getBlockViewType", "()Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class DestinationTravelShopItem implements StorefrontItem {
    public static final int $stable = 0;

    @NotNull
    private final BlockViewType blockViewType;
    private boolean canShowLink;

    @NotNull
    private final AbstractC76863d<TravelShopCollectionsQuery.Data> data;

    @NotNull
    private final String id;

    public DestinationTravelShopItem(@NotNull String id4, @NotNull AbstractC76863d<TravelShopCollectionsQuery.Data> data, boolean z14) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(data, "data");
        this.id = id4;
        this.data = data;
        this.canShowLink = z14;
        this.blockViewType = BlockViewType.TRAVEL_SHOPS;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DestinationTravelShopItem copy$default(DestinationTravelShopItem destinationTravelShopItem, String str, AbstractC76863d abstractC76863d, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = destinationTravelShopItem.id;
        }
        if ((i14 & 2) != 0) {
            abstractC76863d = destinationTravelShopItem.data;
        }
        if ((i14 & 4) != 0) {
            z14 = destinationTravelShopItem.canShowLink;
        }
        return destinationTravelShopItem.copy(str, abstractC76863d, z14);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final AbstractC76863d<TravelShopCollectionsQuery.Data> component2() {
        return this.data;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getCanShowLink() {
        return this.canShowLink;
    }

    @NotNull
    public final DestinationTravelShopItem copy(@NotNull String id4, @NotNull AbstractC76863d<TravelShopCollectionsQuery.Data> data, boolean canShowLink) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(data, "data");
        return new DestinationTravelShopItem(id4, data, canShowLink);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DestinationTravelShopItem)) {
            return false;
        }
        DestinationTravelShopItem destinationTravelShopItem = (DestinationTravelShopItem) other;
        return Intrinsics.m123810e(this.id, destinationTravelShopItem.id) && Intrinsics.m123810e(this.data, destinationTravelShopItem.data) && this.canShowLink == destinationTravelShopItem.canShowLink;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public BlockViewType getBlockViewType() {
        return this.blockViewType;
    }

    public final boolean getCanShowLink() {
        return this.canShowLink;
    }

    @NotNull
    public final AbstractC76863d<TravelShopCollectionsQuery.Data> getData() {
        return this.data;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public String getId() {
        return this.id;
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.data.hashCode()) * 31) + Boolean.hashCode(this.canShowLink);
    }

    public final void setCanShowLink(boolean z14) {
        this.canShowLink = z14;
    }

    @NotNull
    public String toString() {
        return "DestinationTravelShopItem(id=" + this.id + ", data=" + this.data + ", canShowLink=" + this.canShowLink + ")";
    }

    public /* synthetic */ DestinationTravelShopItem(String str, AbstractC76863d abstractC76863d, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? UIListItemIds.TRAVEL_SHOP : str, abstractC76863d, (i14 & 4) != 0 ? false : z14);
    }
}
