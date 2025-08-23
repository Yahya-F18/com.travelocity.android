package com.expedia.p125lx.searchresults;

import com.expedia.bookings.data.p075lx.LXDistanceInfo;
import com.expedia.bookings.data.p075lx.SearchType;
import com.expedia.p125lx.searchresults.header.SortDisclaimer;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import kb2.TripsSaveItemVM;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.EnumC50200r2;
import org.jetbrains.annotations.NotNull;
import p475of.Activity;
import p475of.ActivityMessagingCard;

/* compiled from: LXAdapterItem.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u000e2\u00020\u0001:\u0007\b\t\n\u000b\f\r\u000eB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0006\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/lx/searchresults/LXAdapterItem;", "", Element.JSON_PROPERTY_KEY, "", "<init>", "(I)V", "getKey", "()I", "Header", "ActivityItemBEX", "Loading", "MessagingCard", "NoResultHeadingCard", "OneKey", "Companion", "Lcom/expedia/lx/searchresults/LXAdapterItem$ActivityItemBEX;", "Lcom/expedia/lx/searchresults/LXAdapterItem$Header;", "Lcom/expedia/lx/searchresults/LXAdapterItem$Loading;", "Lcom/expedia/lx/searchresults/LXAdapterItem$MessagingCard;", "Lcom/expedia/lx/searchresults/LXAdapterItem$NoResultHeadingCard;", "Lcom/expedia/lx/searchresults/LXAdapterItem$OneKey;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class LXAdapterItem {
    public static final int $stable = 0;
    public static final int ACTIVITY_ITEM_KEY = 1;
    public static final int HEADER_KEY = 0;
    public static final int LOADING_KEY = 3;
    public static final int MESSAGING_CARD_KEY = 2;
    public static final int NO_RESULT_HEADING_KEY = 5;
    public static final int ONEKEY_KEY = 4;
    private final int key;

    /* compiled from: LXAdapterItem.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ2\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010\u000f¨\u0006#"}, m122960d2 = {"Lcom/expedia/lx/searchresults/LXAdapterItem$ActivityItemBEX;", "Lcom/expedia/lx/searchresults/LXAdapterItem;", "Lof/a;", "activityInfo", "Lcom/expedia/bookings/data/lx/LXDistanceInfo;", "distanceInfo", "Lkb2/s1;", "tripsSaveItem", "<init>", "(Lof/a;Lcom/expedia/bookings/data/lx/LXDistanceInfo;Lkb2/s1;)V", "component1", "()Lof/a;", "component2", "()Lcom/expedia/bookings/data/lx/LXDistanceInfo;", "component3", "()Lkb2/s1;", "copy", "(Lof/a;Lcom/expedia/bookings/data/lx/LXDistanceInfo;Lkb2/s1;)Lcom/expedia/lx/searchresults/LXAdapterItem$ActivityItemBEX;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lof/a;", "getActivityInfo", "Lcom/expedia/bookings/data/lx/LXDistanceInfo;", "getDistanceInfo", "Lkb2/s1;", "getTripsSaveItem", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ActivityItemBEX extends LXAdapterItem {
        public static final int $stable = 8;

        @NotNull
        private final Activity activityInfo;
        private final LXDistanceInfo distanceInfo;
        private final TripsSaveItemVM tripsSaveItem;

        public /* synthetic */ ActivityItemBEX(Activity activity, LXDistanceInfo lXDistanceInfo, TripsSaveItemVM tripsSaveItemVM, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(activity, (i14 & 2) != 0 ? null : lXDistanceInfo, (i14 & 4) != 0 ? null : tripsSaveItemVM);
        }

        public static /* synthetic */ ActivityItemBEX copy$default(ActivityItemBEX activityItemBEX, Activity activity, LXDistanceInfo lXDistanceInfo, TripsSaveItemVM tripsSaveItemVM, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                activity = activityItemBEX.activityInfo;
            }
            if ((i14 & 2) != 0) {
                lXDistanceInfo = activityItemBEX.distanceInfo;
            }
            if ((i14 & 4) != 0) {
                tripsSaveItemVM = activityItemBEX.tripsSaveItem;
            }
            return activityItemBEX.copy(activity, lXDistanceInfo, tripsSaveItemVM);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final Activity getActivityInfo() {
            return this.activityInfo;
        }

        /* renamed from: component2, reason: from getter */
        public final LXDistanceInfo getDistanceInfo() {
            return this.distanceInfo;
        }

        /* renamed from: component3, reason: from getter */
        public final TripsSaveItemVM getTripsSaveItem() {
            return this.tripsSaveItem;
        }

        @NotNull
        public final ActivityItemBEX copy(@NotNull Activity activityInfo, LXDistanceInfo distanceInfo, TripsSaveItemVM tripsSaveItem) {
            Intrinsics.checkNotNullParameter(activityInfo, "activityInfo");
            return new ActivityItemBEX(activityInfo, distanceInfo, tripsSaveItem);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActivityItemBEX)) {
                return false;
            }
            ActivityItemBEX activityItemBEX = (ActivityItemBEX) other;
            return Intrinsics.m123810e(this.activityInfo, activityItemBEX.activityInfo) && Intrinsics.m123810e(this.distanceInfo, activityItemBEX.distanceInfo) && Intrinsics.m123810e(this.tripsSaveItem, activityItemBEX.tripsSaveItem);
        }

        @NotNull
        public final Activity getActivityInfo() {
            return this.activityInfo;
        }

        public final LXDistanceInfo getDistanceInfo() {
            return this.distanceInfo;
        }

        public final TripsSaveItemVM getTripsSaveItem() {
            return this.tripsSaveItem;
        }

        public int hashCode() {
            int iHashCode = this.activityInfo.hashCode() * 31;
            LXDistanceInfo lXDistanceInfo = this.distanceInfo;
            int iHashCode2 = (iHashCode + (lXDistanceInfo == null ? 0 : lXDistanceInfo.hashCode())) * 31;
            TripsSaveItemVM tripsSaveItemVM = this.tripsSaveItem;
            return iHashCode2 + (tripsSaveItemVM != null ? tripsSaveItemVM.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ActivityItemBEX(activityInfo=" + this.activityInfo + ", distanceInfo=" + this.distanceInfo + ", tripsSaveItem=" + this.tripsSaveItem + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ActivityItemBEX(@NotNull Activity activityInfo, LXDistanceInfo lXDistanceInfo, TripsSaveItemVM tripsSaveItemVM) {
            super(1, null);
            Intrinsics.checkNotNullParameter(activityInfo, "activityInfo");
            this.activityInfo = activityInfo;
            this.distanceInfo = lXDistanceInfo;
            this.tripsSaveItem = tripsSaveItemVM;
        }
    }

    /* compiled from: LXAdapterItem.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\fHÆ\u0003JT\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020\u0005HÖ\u0001J\t\u0010'\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006("}, m122960d2 = {"Lcom/expedia/lx/searchresults/LXAdapterItem$Header;", "Lcom/expedia/lx/searchresults/LXAdapterItem;", "searchType", "Lcom/expedia/bookings/data/lx/SearchType;", "activitiesCount", "", "swpPrimaryText", "", "swpSecondaryText", "hasResultsLoaded", "", "sortDisclaimer", "Lcom/expedia/lx/searchresults/header/SortDisclaimer;", "<init>", "(Lcom/expedia/bookings/data/lx/SearchType;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ZLcom/expedia/lx/searchresults/header/SortDisclaimer;)V", "getSearchType", "()Lcom/expedia/bookings/data/lx/SearchType;", "getActivitiesCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSwpPrimaryText", "()Ljava/lang/String;", "getSwpSecondaryText", "getHasResultsLoaded", "()Z", "getSortDisclaimer", "()Lcom/expedia/lx/searchresults/header/SortDisclaimer;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Lcom/expedia/bookings/data/lx/SearchType;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ZLcom/expedia/lx/searchresults/header/SortDisclaimer;)Lcom/expedia/lx/searchresults/LXAdapterItem$Header;", "equals", "other", "", "hashCode", "toString", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Header extends LXAdapterItem {
        public static final int $stable = 0;
        private final Integer activitiesCount;
        private final boolean hasResultsLoaded;
        private final SearchType searchType;
        private final SortDisclaimer sortDisclaimer;
        private final String swpPrimaryText;
        private final String swpSecondaryText;

        public /* synthetic */ Header(SearchType searchType, Integer num, String str, String str2, boolean z14, SortDisclaimer sortDisclaimer, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(searchType, num, str, str2, (i14 & 16) != 0 ? false : z14, sortDisclaimer);
        }

        public static /* synthetic */ Header copy$default(Header header, SearchType searchType, Integer num, String str, String str2, boolean z14, SortDisclaimer sortDisclaimer, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                searchType = header.searchType;
            }
            if ((i14 & 2) != 0) {
                num = header.activitiesCount;
            }
            if ((i14 & 4) != 0) {
                str = header.swpPrimaryText;
            }
            if ((i14 & 8) != 0) {
                str2 = header.swpSecondaryText;
            }
            if ((i14 & 16) != 0) {
                z14 = header.hasResultsLoaded;
            }
            if ((i14 & 32) != 0) {
                sortDisclaimer = header.sortDisclaimer;
            }
            boolean z15 = z14;
            SortDisclaimer sortDisclaimer2 = sortDisclaimer;
            return header.copy(searchType, num, str, str2, z15, sortDisclaimer2);
        }

        /* renamed from: component1, reason: from getter */
        public final SearchType getSearchType() {
            return this.searchType;
        }

        /* renamed from: component2, reason: from getter */
        public final Integer getActivitiesCount() {
            return this.activitiesCount;
        }

        /* renamed from: component3, reason: from getter */
        public final String getSwpPrimaryText() {
            return this.swpPrimaryText;
        }

        /* renamed from: component4, reason: from getter */
        public final String getSwpSecondaryText() {
            return this.swpSecondaryText;
        }

        /* renamed from: component5, reason: from getter */
        public final boolean getHasResultsLoaded() {
            return this.hasResultsLoaded;
        }

        /* renamed from: component6, reason: from getter */
        public final SortDisclaimer getSortDisclaimer() {
            return this.sortDisclaimer;
        }

        @NotNull
        public final Header copy(SearchType searchType, Integer activitiesCount, String swpPrimaryText, String swpSecondaryText, boolean hasResultsLoaded, SortDisclaimer sortDisclaimer) {
            return new Header(searchType, activitiesCount, swpPrimaryText, swpSecondaryText, hasResultsLoaded, sortDisclaimer);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Header)) {
                return false;
            }
            Header header = (Header) other;
            return this.searchType == header.searchType && Intrinsics.m123810e(this.activitiesCount, header.activitiesCount) && Intrinsics.m123810e(this.swpPrimaryText, header.swpPrimaryText) && Intrinsics.m123810e(this.swpSecondaryText, header.swpSecondaryText) && this.hasResultsLoaded == header.hasResultsLoaded && Intrinsics.m123810e(this.sortDisclaimer, header.sortDisclaimer);
        }

        public final Integer getActivitiesCount() {
            return this.activitiesCount;
        }

        public final boolean getHasResultsLoaded() {
            return this.hasResultsLoaded;
        }

        public final SearchType getSearchType() {
            return this.searchType;
        }

        public final SortDisclaimer getSortDisclaimer() {
            return this.sortDisclaimer;
        }

        public final String getSwpPrimaryText() {
            return this.swpPrimaryText;
        }

        public final String getSwpSecondaryText() {
            return this.swpSecondaryText;
        }

        public int hashCode() {
            SearchType searchType = this.searchType;
            int iHashCode = (searchType == null ? 0 : searchType.hashCode()) * 31;
            Integer num = this.activitiesCount;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            String str = this.swpPrimaryText;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.swpSecondaryText;
            int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.hasResultsLoaded)) * 31;
            SortDisclaimer sortDisclaimer = this.sortDisclaimer;
            return iHashCode4 + (sortDisclaimer != null ? sortDisclaimer.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Header(searchType=" + this.searchType + ", activitiesCount=" + this.activitiesCount + ", swpPrimaryText=" + this.swpPrimaryText + ", swpSecondaryText=" + this.swpSecondaryText + ", hasResultsLoaded=" + this.hasResultsLoaded + ", sortDisclaimer=" + this.sortDisclaimer + ")";
        }

        public Header(SearchType searchType, Integer num, String str, String str2, boolean z14, SortDisclaimer sortDisclaimer) {
            super(0, null);
            this.searchType = searchType;
            this.activitiesCount = num;
            this.swpPrimaryText = str;
            this.swpSecondaryText = str2;
            this.hasResultsLoaded = z14;
            this.sortDisclaimer = sortDisclaimer;
        }
    }

    /* compiled from: LXAdapterItem.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/lx/searchresults/LXAdapterItem$Loading;", "Lcom/expedia/lx/searchresults/LXAdapterItem;", "<init>", "()V", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Loading extends LXAdapterItem {
        public static final int $stable = 0;

        public Loading() {
            super(3, null);
        }
    }

    /* compiled from: LXAdapterItem.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019Jd\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0010J\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0010R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b'\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b(\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b)\u0010\u0010R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b+\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010,\u001a\u0004\b-\u0010\u0017R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010.\u001a\u0004\b/\u0010\u0019¨\u00060"}, m122960d2 = {"Lcom/expedia/lx/searchresults/LXAdapterItem$MessagingCard;", "Lcom/expedia/lx/searchresults/LXAdapterItem;", "", IconElement.JSON_PROPERTY_ICON, "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "primaryButtonText", "Lof/f0$d;", "primaryButtonAction", "Lmd0/r2;", "type", "Lof/f0$b;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lof/f0$d;Lmd0/r2;Lof/f0$b;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lof/f0$d;", "component6", "()Lmd0/r2;", "component7", "()Lof/f0$b;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lof/f0$d;Lmd0/r2;Lof/f0$b;)Lcom/expedia/lx/searchresults/LXAdapterItem$MessagingCard;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getIcon", "getTitle", "getSubtitle", "getPrimaryButtonText", "Lof/f0$d;", "getPrimaryButtonAction", "Lmd0/r2;", "getType", "Lof/f0$b;", "getAnalytics", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class MessagingCard extends LXAdapterItem {
        public static final int $stable = 8;
        private final ActivityMessagingCard.Analytics1 analytics;
        private final String icon;
        private final ActivityMessagingCard.ClickAction primaryButtonAction;
        private final String primaryButtonText;
        private final String subtitle;
        private final String title;
        private final EnumC50200r2 type;

        public /* synthetic */ MessagingCard(String str, String str2, String str3, String str4, ActivityMessagingCard.ClickAction clickAction, EnumC50200r2 enumC50200r2, ActivityMessagingCard.Analytics1 analytics1, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, (i14 & 8) != 0 ? null : str4, (i14 & 16) != 0 ? null : clickAction, (i14 & 32) != 0 ? null : enumC50200r2, (i14 & 64) != 0 ? null : analytics1);
        }

        public static /* synthetic */ MessagingCard copy$default(MessagingCard messagingCard, String str, String str2, String str3, String str4, ActivityMessagingCard.ClickAction clickAction, EnumC50200r2 enumC50200r2, ActivityMessagingCard.Analytics1 analytics1, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = messagingCard.icon;
            }
            if ((i14 & 2) != 0) {
                str2 = messagingCard.title;
            }
            if ((i14 & 4) != 0) {
                str3 = messagingCard.subtitle;
            }
            if ((i14 & 8) != 0) {
                str4 = messagingCard.primaryButtonText;
            }
            if ((i14 & 16) != 0) {
                clickAction = messagingCard.primaryButtonAction;
            }
            if ((i14 & 32) != 0) {
                enumC50200r2 = messagingCard.type;
            }
            if ((i14 & 64) != 0) {
                analytics1 = messagingCard.analytics;
            }
            EnumC50200r2 enumC50200r22 = enumC50200r2;
            ActivityMessagingCard.Analytics1 analytics12 = analytics1;
            ActivityMessagingCard.ClickAction clickAction2 = clickAction;
            String str5 = str3;
            return messagingCard.copy(str, str2, str5, str4, clickAction2, enumC50200r22, analytics12);
        }

        /* renamed from: component1, reason: from getter */
        public final String getIcon() {
            return this.icon;
        }

        /* renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component3, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        /* renamed from: component4, reason: from getter */
        public final String getPrimaryButtonText() {
            return this.primaryButtonText;
        }

        /* renamed from: component5, reason: from getter */
        public final ActivityMessagingCard.ClickAction getPrimaryButtonAction() {
            return this.primaryButtonAction;
        }

        /* renamed from: component6, reason: from getter */
        public final EnumC50200r2 getType() {
            return this.type;
        }

        /* renamed from: component7, reason: from getter */
        public final ActivityMessagingCard.Analytics1 getAnalytics() {
            return this.analytics;
        }

        @NotNull
        public final MessagingCard copy(String icon, String title, String subtitle, String primaryButtonText, ActivityMessagingCard.ClickAction primaryButtonAction, EnumC50200r2 type, ActivityMessagingCard.Analytics1 analytics) {
            return new MessagingCard(icon, title, subtitle, primaryButtonText, primaryButtonAction, type, analytics);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MessagingCard)) {
                return false;
            }
            MessagingCard messagingCard = (MessagingCard) other;
            return Intrinsics.m123810e(this.icon, messagingCard.icon) && Intrinsics.m123810e(this.title, messagingCard.title) && Intrinsics.m123810e(this.subtitle, messagingCard.subtitle) && Intrinsics.m123810e(this.primaryButtonText, messagingCard.primaryButtonText) && Intrinsics.m123810e(this.primaryButtonAction, messagingCard.primaryButtonAction) && this.type == messagingCard.type && Intrinsics.m123810e(this.analytics, messagingCard.analytics);
        }

        public final ActivityMessagingCard.Analytics1 getAnalytics() {
            return this.analytics;
        }

        public final String getIcon() {
            return this.icon;
        }

        public final ActivityMessagingCard.ClickAction getPrimaryButtonAction() {
            return this.primaryButtonAction;
        }

        public final String getPrimaryButtonText() {
            return this.primaryButtonText;
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final String getTitle() {
            return this.title;
        }

        public final EnumC50200r2 getType() {
            return this.type;
        }

        public int hashCode() {
            String str = this.icon;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.title;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.subtitle;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.primaryButtonText;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            ActivityMessagingCard.ClickAction clickAction = this.primaryButtonAction;
            int iHashCode5 = (iHashCode4 + (clickAction == null ? 0 : clickAction.hashCode())) * 31;
            EnumC50200r2 enumC50200r2 = this.type;
            int iHashCode6 = (iHashCode5 + (enumC50200r2 == null ? 0 : enumC50200r2.hashCode())) * 31;
            ActivityMessagingCard.Analytics1 analytics1 = this.analytics;
            return iHashCode6 + (analytics1 != null ? analytics1.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MessagingCard(icon=" + this.icon + ", title=" + this.title + ", subtitle=" + this.subtitle + ", primaryButtonText=" + this.primaryButtonText + ", primaryButtonAction=" + this.primaryButtonAction + ", type=" + this.type + ", analytics=" + this.analytics + ")";
        }

        public MessagingCard(String str, String str2, String str3, String str4, ActivityMessagingCard.ClickAction clickAction, EnumC50200r2 enumC50200r2, ActivityMessagingCard.Analytics1 analytics1) {
            super(2, null);
            this.icon = str;
            this.title = str2;
            this.subtitle = str3;
            this.primaryButtonText = str4;
            this.primaryButtonAction = clickAction;
            this.type = enumC50200r2;
            this.analytics = analytics1;
        }
    }

    /* compiled from: LXAdapterItem.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/lx/searchresults/LXAdapterItem$NoResultHeadingCard;", "Lcom/expedia/lx/searchresults/LXAdapterItem;", "title", "", "<init>", "(Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class NoResultHeadingCard extends LXAdapterItem {
        public static final int $stable = 0;

        @NotNull
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NoResultHeadingCard(@NotNull String title) {
            super(5, null);
            Intrinsics.checkNotNullParameter(title, "title");
            this.title = title;
        }

        public static /* synthetic */ NoResultHeadingCard copy$default(NoResultHeadingCard noResultHeadingCard, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = noResultHeadingCard.title;
            }
            return noResultHeadingCard.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final NoResultHeadingCard copy(@NotNull String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            return new NoResultHeadingCard(title);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NoResultHeadingCard) && Intrinsics.m123810e(this.title, ((NoResultHeadingCard) other).title);
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return this.title.hashCode();
        }

        @NotNull
        public String toString() {
            return "NoResultHeadingCard(title=" + this.title + ")";
        }
    }

    /* compiled from: LXAdapterItem.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/lx/searchresults/LXAdapterItem$OneKey;", "Lcom/expedia/lx/searchresults/LXAdapterItem;", "<init>", "()V", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class OneKey extends LXAdapterItem {
        public static final int $stable = 0;

        @NotNull
        public static final OneKey INSTANCE = new OneKey();

        private OneKey() {
            super(4, null);
        }
    }

    public /* synthetic */ LXAdapterItem(int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14);
    }

    public final int getKey() {
        return this.key;
    }

    private LXAdapterItem(int i14) {
        this.key = i14;
    }
}
