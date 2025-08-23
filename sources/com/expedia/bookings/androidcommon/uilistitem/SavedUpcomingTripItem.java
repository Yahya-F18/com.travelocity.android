package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import java.util.List;
import kb2.TripsHomeCardVM;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SavedUpcomingTripItem.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0013J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0013J\u0010\u0010\u0018\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0013J`\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0013J\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u000f2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0013R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b)\u0010\u0015R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b*\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b+\u0010\u0013R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010,\u001a\u0004\b-\u0010\u0019R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010,\u001a\u0004\b.\u0010\u0019R\u001a\u0010\f\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010&\u001a\u0004\b/\u0010\u0013R\u001a\u00101\u001a\u0002008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104¨\u00065"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/SavedUpcomingTripItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "", "heading", "", "Lkb2/v0;", "itemList", "moreInfoText", "moreInfoLink", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "seeAllTripClickAnalytics", "servedAnalytics", "id", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Ljava/lang/String;)V", "", "hasOnlyOneTrip", "()Z", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "component4", "component5", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Ljava/lang/String;)Lcom/expedia/bookings/androidcommon/uilistitem/SavedUpcomingTripItem;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getHeading", "Ljava/util/List;", "getItemList", "getMoreInfoText", "getMoreInfoLink", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "getSeeAllTripClickAnalytics", "getServedAnalytics", "getId", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "blockViewType", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "getBlockViewType", "()Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class SavedUpcomingTripItem implements StorefrontItem {
    public static final int $stable = 0;

    @NotNull
    private final BlockViewType blockViewType;

    @NotNull
    private final String heading;

    @NotNull
    private final String id;

    @NotNull
    private final List<TripsHomeCardVM> itemList;
    private final String moreInfoLink;
    private final String moreInfoText;

    @NotNull
    private final SDUIAnalytics seeAllTripClickAnalytics;

    @NotNull
    private final SDUIAnalytics servedAnalytics;

    public SavedUpcomingTripItem(@NotNull String heading, @NotNull List<TripsHomeCardVM> itemList, String str, String str2, @NotNull SDUIAnalytics seeAllTripClickAnalytics, @NotNull SDUIAnalytics servedAnalytics, @NotNull String id4) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        Intrinsics.checkNotNullParameter(seeAllTripClickAnalytics, "seeAllTripClickAnalytics");
        Intrinsics.checkNotNullParameter(servedAnalytics, "servedAnalytics");
        Intrinsics.checkNotNullParameter(id4, "id");
        this.heading = heading;
        this.itemList = itemList;
        this.moreInfoText = str;
        this.moreInfoLink = str2;
        this.seeAllTripClickAnalytics = seeAllTripClickAnalytics;
        this.servedAnalytics = servedAnalytics;
        this.id = id4;
        this.blockViewType = BlockViewType.SAVED_UPCOMING_TRIP;
    }

    public static /* synthetic */ SavedUpcomingTripItem copy$default(SavedUpcomingTripItem savedUpcomingTripItem, String str, List list, String str2, String str3, SDUIAnalytics sDUIAnalytics, SDUIAnalytics sDUIAnalytics2, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = savedUpcomingTripItem.heading;
        }
        if ((i14 & 2) != 0) {
            list = savedUpcomingTripItem.itemList;
        }
        if ((i14 & 4) != 0) {
            str2 = savedUpcomingTripItem.moreInfoText;
        }
        if ((i14 & 8) != 0) {
            str3 = savedUpcomingTripItem.moreInfoLink;
        }
        if ((i14 & 16) != 0) {
            sDUIAnalytics = savedUpcomingTripItem.seeAllTripClickAnalytics;
        }
        if ((i14 & 32) != 0) {
            sDUIAnalytics2 = savedUpcomingTripItem.servedAnalytics;
        }
        if ((i14 & 64) != 0) {
            str4 = savedUpcomingTripItem.id;
        }
        SDUIAnalytics sDUIAnalytics3 = sDUIAnalytics2;
        String str5 = str4;
        SDUIAnalytics sDUIAnalytics4 = sDUIAnalytics;
        String str6 = str2;
        return savedUpcomingTripItem.copy(str, list, str6, str3, sDUIAnalytics4, sDUIAnalytics3, str5);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    public final List<TripsHomeCardVM> component2() {
        return this.itemList;
    }

    /* renamed from: component3, reason: from getter */
    public final String getMoreInfoText() {
        return this.moreInfoText;
    }

    /* renamed from: component4, reason: from getter */
    public final String getMoreInfoLink() {
        return this.moreInfoLink;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final SDUIAnalytics getSeeAllTripClickAnalytics() {
        return this.seeAllTripClickAnalytics;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final SDUIAnalytics getServedAnalytics() {
        return this.servedAnalytics;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final SavedUpcomingTripItem copy(@NotNull String heading, @NotNull List<TripsHomeCardVM> itemList, String moreInfoText, String moreInfoLink, @NotNull SDUIAnalytics seeAllTripClickAnalytics, @NotNull SDUIAnalytics servedAnalytics, @NotNull String id4) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        Intrinsics.checkNotNullParameter(seeAllTripClickAnalytics, "seeAllTripClickAnalytics");
        Intrinsics.checkNotNullParameter(servedAnalytics, "servedAnalytics");
        Intrinsics.checkNotNullParameter(id4, "id");
        return new SavedUpcomingTripItem(heading, itemList, moreInfoText, moreInfoLink, seeAllTripClickAnalytics, servedAnalytics, id4);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SavedUpcomingTripItem)) {
            return false;
        }
        SavedUpcomingTripItem savedUpcomingTripItem = (SavedUpcomingTripItem) other;
        return Intrinsics.m123810e(this.heading, savedUpcomingTripItem.heading) && Intrinsics.m123810e(this.itemList, savedUpcomingTripItem.itemList) && Intrinsics.m123810e(this.moreInfoText, savedUpcomingTripItem.moreInfoText) && Intrinsics.m123810e(this.moreInfoLink, savedUpcomingTripItem.moreInfoLink) && Intrinsics.m123810e(this.seeAllTripClickAnalytics, savedUpcomingTripItem.seeAllTripClickAnalytics) && Intrinsics.m123810e(this.servedAnalytics, savedUpcomingTripItem.servedAnalytics) && Intrinsics.m123810e(this.id, savedUpcomingTripItem.id);
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public BlockViewType getBlockViewType() {
        return this.blockViewType;
    }

    @NotNull
    public final String getHeading() {
        return this.heading;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public String getId() {
        return this.id;
    }

    @NotNull
    public final List<TripsHomeCardVM> getItemList() {
        return this.itemList;
    }

    public final String getMoreInfoLink() {
        return this.moreInfoLink;
    }

    public final String getMoreInfoText() {
        return this.moreInfoText;
    }

    @NotNull
    public final SDUIAnalytics getSeeAllTripClickAnalytics() {
        return this.seeAllTripClickAnalytics;
    }

    @NotNull
    public final SDUIAnalytics getServedAnalytics() {
        return this.servedAnalytics;
    }

    public final boolean hasOnlyOneTrip() {
        return this.itemList.size() == 1;
    }

    public int hashCode() {
        int iHashCode = ((this.heading.hashCode() * 31) + this.itemList.hashCode()) * 31;
        String str = this.moreInfoText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.moreInfoLink;
        return ((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.seeAllTripClickAnalytics.hashCode()) * 31) + this.servedAnalytics.hashCode()) * 31) + this.id.hashCode();
    }

    @NotNull
    public String toString() {
        return "SavedUpcomingTripItem(heading=" + this.heading + ", itemList=" + this.itemList + ", moreInfoText=" + this.moreInfoText + ", moreInfoLink=" + this.moreInfoLink + ", seeAllTripClickAnalytics=" + this.seeAllTripClickAnalytics + ", servedAnalytics=" + this.servedAnalytics + ", id=" + this.id + ")";
    }

    public /* synthetic */ SavedUpcomingTripItem(String str, List list, String str2, String str3, SDUIAnalytics sDUIAnalytics, SDUIAnalytics sDUIAnalytics2, String str4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i14 & 4) != 0 ? null : str2, (i14 & 8) != 0 ? null : str3, sDUIAnalytics, sDUIAnalytics2, (i14 & 64) != 0 ? UIListItemIds.SAVED_UPCOMING_TRIP : str4);
    }
}
