package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceInsightItem.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0012JL\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\b\u0010\u0012R\u0015\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u0016X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/PriceInsightItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "heading", "", "cardData", "", "Lcom/expedia/bookings/androidcommon/uilistitem/InsightCardContentItem;", "id", "isFnFVersion", "", "shouldAddBottomPadding", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getHeading", "()Ljava/lang/String;", "getCardData", "()Ljava/util/List;", "getId", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getShouldAddBottomPadding", "blockViewType", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "getBlockViewType", "()Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/expedia/bookings/androidcommon/uilistitem/PriceInsightItem;", "equals", "other", "", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PriceInsightItem implements StorefrontItem {
    public static final int $stable = 0;

    @NotNull
    private final BlockViewType blockViewType;

    @NotNull
    private final List<InsightCardContentItem> cardData;
    private final String heading;

    @NotNull
    private final String id;
    private final Boolean isFnFVersion;
    private final Boolean shouldAddBottomPadding;

    public PriceInsightItem(String str, @NotNull List<InsightCardContentItem> cardData, @NotNull String id4, Boolean bool, Boolean bool2) {
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        Intrinsics.checkNotNullParameter(id4, "id");
        this.heading = str;
        this.cardData = cardData;
        this.id = id4;
        this.isFnFVersion = bool;
        this.shouldAddBottomPadding = bool2;
        this.blockViewType = BlockViewType.AIR_PRICE_ALERT;
    }

    public static /* synthetic */ PriceInsightItem copy$default(PriceInsightItem priceInsightItem, String str, List list, String str2, Boolean bool, Boolean bool2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = priceInsightItem.heading;
        }
        if ((i14 & 2) != 0) {
            list = priceInsightItem.cardData;
        }
        if ((i14 & 4) != 0) {
            str2 = priceInsightItem.id;
        }
        if ((i14 & 8) != 0) {
            bool = priceInsightItem.isFnFVersion;
        }
        if ((i14 & 16) != 0) {
            bool2 = priceInsightItem.shouldAddBottomPadding;
        }
        Boolean bool3 = bool2;
        String str3 = str2;
        return priceInsightItem.copy(str, list, str3, bool, bool3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    public final List<InsightCardContentItem> component2() {
        return this.cardData;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component4, reason: from getter */
    public final Boolean getIsFnFVersion() {
        return this.isFnFVersion;
    }

    /* renamed from: component5, reason: from getter */
    public final Boolean getShouldAddBottomPadding() {
        return this.shouldAddBottomPadding;
    }

    @NotNull
    public final PriceInsightItem copy(String heading, @NotNull List<InsightCardContentItem> cardData, @NotNull String id4, Boolean isFnFVersion, Boolean shouldAddBottomPadding) {
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        Intrinsics.checkNotNullParameter(id4, "id");
        return new PriceInsightItem(heading, cardData, id4, isFnFVersion, shouldAddBottomPadding);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceInsightItem)) {
            return false;
        }
        PriceInsightItem priceInsightItem = (PriceInsightItem) other;
        return Intrinsics.m123810e(this.heading, priceInsightItem.heading) && Intrinsics.m123810e(this.cardData, priceInsightItem.cardData) && Intrinsics.m123810e(this.id, priceInsightItem.id) && Intrinsics.m123810e(this.isFnFVersion, priceInsightItem.isFnFVersion) && Intrinsics.m123810e(this.shouldAddBottomPadding, priceInsightItem.shouldAddBottomPadding);
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public BlockViewType getBlockViewType() {
        return this.blockViewType;
    }

    @NotNull
    public final List<InsightCardContentItem> getCardData() {
        return this.cardData;
    }

    public final String getHeading() {
        return this.heading;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public String getId() {
        return this.id;
    }

    public final Boolean getShouldAddBottomPadding() {
        return this.shouldAddBottomPadding;
    }

    public int hashCode() {
        String str = this.heading;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.cardData.hashCode()) * 31) + this.id.hashCode()) * 31;
        Boolean bool = this.isFnFVersion;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.shouldAddBottomPadding;
        return iHashCode2 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final Boolean isFnFVersion() {
        return this.isFnFVersion;
    }

    @NotNull
    public String toString() {
        return "PriceInsightItem(heading=" + this.heading + ", cardData=" + this.cardData + ", id=" + this.id + ", isFnFVersion=" + this.isFnFVersion + ", shouldAddBottomPadding=" + this.shouldAddBottomPadding + ")";
    }

    public /* synthetic */ PriceInsightItem(String str, List list, String str2, Boolean bool, Boolean bool2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i14 & 4) != 0 ? UIListItemIds.AIR_PRICE_ALERT : str2, (i14 & 8) != 0 ? null : bool, (i14 & 16) != 0 ? null : bool2);
    }
}
