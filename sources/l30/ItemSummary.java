package l30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClickStreamEventFragment;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItemSummary.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001:\u0004\u001f\u0016\u0018\u001cB3\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b\u0016\u0010\r¨\u0006\""}, m122960d2 = {"Ll30/v;", "Lma/m0;", "Ll30/v$c;", "impressionAnalytics", "", "itemHeader", "", "Ll30/v$d;", "reviewItems", "__typename", "<init>", "(Ll30/v$c;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ll30/v$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ll30/v$c;", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "g", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l30.v, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class ItemSummary implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ImpressionAnalytics impressionAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String itemHeader;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<ReviewItem> reviewItems;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* compiled from: ItemSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ll30/v$a;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l30.v$a, reason: from toString */
    public static final /* data */ class ClickAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public ClickAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClickAnalytics)) {
                return false;
            }
            ClickAnalytics clickAnalytics = (ClickAnalytics) other;
            return Intrinsics.m123810e(this.__typename, clickAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, clickAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClickAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: ItemSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ll30/v$b;", "", "", "__typename", "Lke/a;", "clickStreamEventFragment", "<init>", "(Ljava/lang/String;Lke/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/a;", "()Lke/a;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l30.v$b, reason: from toString */
    public static final /* data */ class ClickEvent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClickStreamEventFragment clickStreamEventFragment;

        public ClickEvent(@NotNull String __typename, @NotNull ClickStreamEventFragment clickStreamEventFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clickStreamEventFragment, "clickStreamEventFragment");
            this.__typename = __typename;
            this.clickStreamEventFragment = clickStreamEventFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClickStreamEventFragment getClickStreamEventFragment() {
            return this.clickStreamEventFragment;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClickEvent)) {
                return false;
            }
            ClickEvent clickEvent = (ClickEvent) other;
            return Intrinsics.m123810e(this.__typename, clickEvent.__typename) && Intrinsics.m123810e(this.clickStreamEventFragment, clickEvent.clickStreamEventFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clickStreamEventFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClickEvent(__typename=" + this.__typename + ", clickStreamEventFragment=" + this.clickStreamEventFragment + ")";
        }
    }

    /* compiled from: ItemSummary.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001b"}, m122960d2 = {"Ll30/v$c;", "", "Ll30/v$a;", "clickAnalytics", "Ll30/v$b;", "clickEvent", "", "__typename", "<init>", "(Ll30/v$a;Ll30/v$b;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ll30/v$a;", "()Ll30/v$a;", "b", "Ll30/v$b;", "()Ll30/v$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l30.v$c, reason: from toString */
    public static final /* data */ class ImpressionAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final ClickAnalytics clickAnalytics;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ClickEvent clickEvent;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public ImpressionAnalytics(ClickAnalytics clickAnalytics, ClickEvent clickEvent, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.clickAnalytics = clickAnalytics;
            this.clickEvent = clickEvent;
            this.__typename = __typename;
        }

        /* renamed from: a, reason: from getter */
        public final ClickAnalytics getClickAnalytics() {
            return this.clickAnalytics;
        }

        /* renamed from: b, reason: from getter */
        public final ClickEvent getClickEvent() {
            return this.clickEvent;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImpressionAnalytics)) {
                return false;
            }
            ImpressionAnalytics impressionAnalytics = (ImpressionAnalytics) other;
            return Intrinsics.m123810e(this.clickAnalytics, impressionAnalytics.clickAnalytics) && Intrinsics.m123810e(this.clickEvent, impressionAnalytics.clickEvent) && Intrinsics.m123810e(this.__typename, impressionAnalytics.__typename);
        }

        public int hashCode() {
            ClickAnalytics clickAnalytics = this.clickAnalytics;
            int iHashCode = (clickAnalytics == null ? 0 : clickAnalytics.hashCode()) * 31;
            ClickEvent clickEvent = this.clickEvent;
            return ((iHashCode + (clickEvent != null ? clickEvent.hashCode() : 0)) * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytics(clickAnalytics=" + this.clickAnalytics + ", clickEvent=" + this.clickEvent + ", __typename=" + this.__typename + ")";
        }
    }

    /* compiled from: ItemSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ll30/v$d;", "", "", "__typename", "Ll30/k0;", "reviewSummaryItems", "<init>", "(Ljava/lang/String;Ll30/k0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll30/k0;", "()Ll30/k0;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l30.v$d, reason: from toString */
    public static final /* data */ class ReviewItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ReviewSummaryItems reviewSummaryItems;

        public ReviewItem(@NotNull String __typename, @NotNull ReviewSummaryItems reviewSummaryItems) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(reviewSummaryItems, "reviewSummaryItems");
            this.__typename = __typename;
            this.reviewSummaryItems = reviewSummaryItems;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ReviewSummaryItems getReviewSummaryItems() {
            return this.reviewSummaryItems;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReviewItem)) {
                return false;
            }
            ReviewItem reviewItem = (ReviewItem) other;
            return Intrinsics.m123810e(this.__typename, reviewItem.__typename) && Intrinsics.m123810e(this.reviewSummaryItems, reviewItem.reviewSummaryItems);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.reviewSummaryItems.hashCode();
        }

        @NotNull
        public String toString() {
            return "ReviewItem(__typename=" + this.__typename + ", reviewSummaryItems=" + this.reviewSummaryItems + ")";
        }
    }

    public ItemSummary(ImpressionAnalytics impressionAnalytics, String str, List<ReviewItem> list, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.impressionAnalytics = impressionAnalytics;
        this.itemHeader = str;
        this.reviewItems = list;
        this.__typename = __typename;
    }

    /* renamed from: a, reason: from getter */
    public final ImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    /* renamed from: b, reason: from getter */
    public final String getItemHeader() {
        return this.itemHeader;
    }

    /* renamed from: c */
    public final List<ReviewItem> m135365c() {
        return this.reviewItems;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemSummary)) {
            return false;
        }
        ItemSummary itemSummary = (ItemSummary) other;
        return Intrinsics.m123810e(this.impressionAnalytics, itemSummary.impressionAnalytics) && Intrinsics.m123810e(this.itemHeader, itemSummary.itemHeader) && Intrinsics.m123810e(this.reviewItems, itemSummary.reviewItems) && Intrinsics.m123810e(this.__typename, itemSummary.__typename);
    }

    public int hashCode() {
        ImpressionAnalytics impressionAnalytics = this.impressionAnalytics;
        int iHashCode = (impressionAnalytics == null ? 0 : impressionAnalytics.hashCode()) * 31;
        String str = this.itemHeader;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<ReviewItem> list = this.reviewItems;
        return ((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + this.__typename.hashCode();
    }

    @NotNull
    public String toString() {
        return "ItemSummary(impressionAnalytics=" + this.impressionAnalytics + ", itemHeader=" + this.itemHeader + ", reviewItems=" + this.reviewItems + ", __typename=" + this.__typename + ")";
    }
}
