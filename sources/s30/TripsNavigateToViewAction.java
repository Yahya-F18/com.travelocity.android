package s30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.vp4;
import md0.yu3;
import md0.zy4;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsNavigateToViewAction.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001:\u00033!7Bg\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001f\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b%\u0010$\u001a\u0004\b#\u0010\u0016R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b%\u0010\u0016R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b-\u0010$\u001a\u0004\b-\u0010\u0016R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b&\u00100R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108¨\u00069"}, m122960d2 = {"Ls30/zf;", "Lma/m0;", "Ls30/zf$b;", "essentialInfoItem", "", "inviteId", "tripItemId", "tripViewId", "Ls30/zf$c;", "viewFilter", "Lmd0/vp4;", "viewType", "viewUrl", "Lmd0/zy4;", "updateHistory", "Lmd0/yu3;", "displayMode", "Ls30/zf$a;", "clickstreamAnalytics", "<init>", "(Ls30/zf$b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ls30/zf$c;Lmd0/vp4;Ljava/lang/String;Lmd0/zy4;Lmd0/yu3;Ls30/zf$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ls30/zf$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ls30/zf$b;", "e", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "g", "h", "Ls30/zf$c;", "()Ls30/zf$c;", "i", "Lmd0/vp4;", "()Lmd0/vp4;", "j", "k", "Lmd0/zy4;", "()Lmd0/zy4;", "l", "Lmd0/yu3;", "b", "()Lmd0/yu3;", "m", "Ls30/zf$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ls30/zf$a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.zf, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsNavigateToViewAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final EssentialInfoItem essentialInfoItem;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String inviteId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String tripItemId;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String tripViewId;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final ViewFilter viewFilter;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final vp4 viewType;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String viewUrl;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final zy4 updateHistory;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final yu3 displayMode;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final ClickstreamAnalytics clickstreamAnalytics;

    /* compiled from: TripsNavigateToViewAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/zf$a;", "", "", "__typename", "Lke/c;", "clickstreamAnalytics", "<init>", "(Ljava/lang/String;Lke/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c;", "()Lke/c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.zf$a, reason: from toString */
    public static final /* data */ class ClickstreamAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ke.ClickstreamAnalytics clickstreamAnalytics;

        public ClickstreamAnalytics(@NotNull String __typename, @NotNull ke.ClickstreamAnalytics clickstreamAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clickstreamAnalytics, "clickstreamAnalytics");
            this.__typename = __typename;
            this.clickstreamAnalytics = clickstreamAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ke.ClickstreamAnalytics getClickstreamAnalytics() {
            return this.clickstreamAnalytics;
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
            if (!(other instanceof ClickstreamAnalytics)) {
                return false;
            }
            ClickstreamAnalytics clickstreamAnalytics = (ClickstreamAnalytics) other;
            return Intrinsics.m123810e(this.__typename, clickstreamAnalytics.__typename) && Intrinsics.m123810e(this.clickstreamAnalytics, clickstreamAnalytics.clickstreamAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clickstreamAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClickstreamAnalytics(__typename=" + this.__typename + ", clickstreamAnalytics=" + this.clickstreamAnalytics + ")";
        }
    }

    /* compiled from: TripsNavigateToViewAction.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Ls30/zf$b;", "", "", "itemId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.zf$b, reason: from toString */
    public static final /* data */ class EssentialInfoItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String itemId;

        public EssentialInfoItem(@NotNull String itemId) {
            Intrinsics.checkNotNullParameter(itemId, "itemId");
            this.itemId = itemId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getItemId() {
            return this.itemId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EssentialInfoItem) && Intrinsics.m123810e(this.itemId, ((EssentialInfoItem) other).itemId);
        }

        public int hashCode() {
            return this.itemId.hashCode();
        }

        @NotNull
        public String toString() {
            return "EssentialInfoItem(itemId=" + this.itemId + ")";
        }
    }

    /* compiled from: TripsNavigateToViewAction.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Ls30/zf$c;", "", "", "filter", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.zf$c, reason: from toString */
    public static final /* data */ class ViewFilter {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String filter;

        public ViewFilter(@NotNull String filter) {
            Intrinsics.checkNotNullParameter(filter, "filter");
            this.filter = filter;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getFilter() {
            return this.filter;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ViewFilter) && Intrinsics.m123810e(this.filter, ((ViewFilter) other).filter);
        }

        public int hashCode() {
            return this.filter.hashCode();
        }

        @NotNull
        public String toString() {
            return "ViewFilter(filter=" + this.filter + ")";
        }
    }

    public TripsNavigateToViewAction(EssentialInfoItem essentialInfoItem, String str, String str2, String str3, ViewFilter viewFilter, @NotNull vp4 viewType, String str4, zy4 zy4Var, @NotNull yu3 displayMode, ClickstreamAnalytics clickstreamAnalytics) {
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Intrinsics.checkNotNullParameter(displayMode, "displayMode");
        this.essentialInfoItem = essentialInfoItem;
        this.inviteId = str;
        this.tripItemId = str2;
        this.tripViewId = str3;
        this.viewFilter = viewFilter;
        this.viewType = viewType;
        this.viewUrl = str4;
        this.updateHistory = zy4Var;
        this.displayMode = displayMode;
        this.clickstreamAnalytics = clickstreamAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final ClickstreamAnalytics getClickstreamAnalytics() {
        return this.clickstreamAnalytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final yu3 getDisplayMode() {
        return this.displayMode;
    }

    /* renamed from: c, reason: from getter */
    public final EssentialInfoItem getEssentialInfoItem() {
        return this.essentialInfoItem;
    }

    /* renamed from: d, reason: from getter */
    public final String getInviteId() {
        return this.inviteId;
    }

    /* renamed from: e, reason: from getter */
    public final String getTripItemId() {
        return this.tripItemId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsNavigateToViewAction)) {
            return false;
        }
        TripsNavigateToViewAction tripsNavigateToViewAction = (TripsNavigateToViewAction) other;
        return Intrinsics.m123810e(this.essentialInfoItem, tripsNavigateToViewAction.essentialInfoItem) && Intrinsics.m123810e(this.inviteId, tripsNavigateToViewAction.inviteId) && Intrinsics.m123810e(this.tripItemId, tripsNavigateToViewAction.tripItemId) && Intrinsics.m123810e(this.tripViewId, tripsNavigateToViewAction.tripViewId) && Intrinsics.m123810e(this.viewFilter, tripsNavigateToViewAction.viewFilter) && this.viewType == tripsNavigateToViewAction.viewType && Intrinsics.m123810e(this.viewUrl, tripsNavigateToViewAction.viewUrl) && this.updateHistory == tripsNavigateToViewAction.updateHistory && this.displayMode == tripsNavigateToViewAction.displayMode && Intrinsics.m123810e(this.clickstreamAnalytics, tripsNavigateToViewAction.clickstreamAnalytics);
    }

    /* renamed from: f, reason: from getter */
    public final String getTripViewId() {
        return this.tripViewId;
    }

    /* renamed from: g, reason: from getter */
    public final zy4 getUpdateHistory() {
        return this.updateHistory;
    }

    /* renamed from: h, reason: from getter */
    public final ViewFilter getViewFilter() {
        return this.viewFilter;
    }

    public int hashCode() {
        EssentialInfoItem essentialInfoItem = this.essentialInfoItem;
        int iHashCode = (essentialInfoItem == null ? 0 : essentialInfoItem.hashCode()) * 31;
        String str = this.inviteId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.tripItemId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.tripViewId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ViewFilter viewFilter = this.viewFilter;
        int iHashCode5 = (((iHashCode4 + (viewFilter == null ? 0 : viewFilter.hashCode())) * 31) + this.viewType.hashCode()) * 31;
        String str4 = this.viewUrl;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        zy4 zy4Var = this.updateHistory;
        int iHashCode7 = (((iHashCode6 + (zy4Var == null ? 0 : zy4Var.hashCode())) * 31) + this.displayMode.hashCode()) * 31;
        ClickstreamAnalytics clickstreamAnalytics = this.clickstreamAnalytics;
        return iHashCode7 + (clickstreamAnalytics != null ? clickstreamAnalytics.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final vp4 getViewType() {
        return this.viewType;
    }

    /* renamed from: j, reason: from getter */
    public final String getViewUrl() {
        return this.viewUrl;
    }

    @NotNull
    public String toString() {
        return "TripsNavigateToViewAction(essentialInfoItem=" + this.essentialInfoItem + ", inviteId=" + this.inviteId + ", tripItemId=" + this.tripItemId + ", tripViewId=" + this.tripViewId + ", viewFilter=" + this.viewFilter + ", viewType=" + this.viewType + ", viewUrl=" + this.viewUrl + ", updateHistory=" + this.updateHistory + ", displayMode=" + this.displayMode + ", clickstreamAnalytics=" + this.clickstreamAnalytics + ")";
    }
}
