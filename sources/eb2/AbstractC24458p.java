package eb2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import kb2.TripItem;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.yu3;
import org.jetbrains.annotations.NotNull;
import za2.AbstractC86996p;
import za2.ClientSideAnalytics;

/* compiled from: TripsAction.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\b\u000e\u000f\n\u0010\u0011\u0012B\u001d\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r\u0082\u0001\r\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f¨\u0006 "}, m122960d2 = {"Leb2/p;", "", "Lza2/a;", "analytics", "", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "<init>", "(Lza2/a;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lza2/a;", "b", "()Lza2/a;", "Ljava/lang/String;", "()Ljava/lang/String;", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "d", PhoneLaunchActivity.TAG, "Leb2/a;", "Leb2/b;", "Leb2/e;", "Leb2/g;", "Leb2/i;", "Leb2/l;", "Leb2/p$a;", "Leb2/p$b;", "Leb2/p$c;", "Leb2/p$d;", "Leb2/p$e;", "Leb2/p$f;", "Leb2/p$g;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eb2.p */
/* loaded from: classes19.dex */
public abstract class AbstractC24458p {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ClientSideAnalytics analytics;

    /* renamed from: b, reason: from kotlin metadata */
    public final String accessibilityLabel;

    /* compiled from: TripsAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Leb2/p$a;", "Leb2/p;", "Lza2/a;", "analytics", "<init>", "(Lza2/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lza2/a;", "b", "()Lza2/a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eb2.p$a, reason: from toString */
    public static final /* data */ class DismissDrawerAction extends AbstractC24458p {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics analytics;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public DismissDrawerAction(@NotNull ClientSideAnalytics analytics) {
            super(analytics, null, 2, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.analytics = analytics;
        }

        @Override // eb2.AbstractC24458p
        @NotNull
        /* renamed from: b, reason: from getter */
        public ClientSideAnalytics getAnalytics() {
            return this.analytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DismissDrawerAction) && Intrinsics.m123810e(this.analytics, ((DismissDrawerAction) other).analytics);
        }

        public int hashCode() {
            return this.analytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "DismissDrawerAction(analytics=" + this.analytics + ")";
        }
    }

    /* compiled from: TripsAction.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0015\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Leb2/p$b;", "Leb2/p;", "Lza2/a;", "analytics", "Lza2/p;", "uri", "Leb2/j0;", "target", "<init>", "(Lza2/a;Lza2/p;Leb2/j0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lza2/a;", "b", "()Lza2/a;", "d", "Lza2/p;", "()Lza2/p;", "e", "Leb2/j0;", "()Leb2/j0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eb2.p$b, reason: from toString */
    public static final /* data */ class LinkAction extends AbstractC24458p {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics analytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC86996p uri;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC24448j0 target;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LinkAction(@NotNull ClientSideAnalytics analytics, @NotNull AbstractC86996p uri, @NotNull EnumC24448j0 target) {
            super(analytics, null, 2, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(target, "target");
            this.analytics = analytics;
            this.uri = uri;
            this.target = target;
        }

        @Override // eb2.AbstractC24458p
        @NotNull
        /* renamed from: b, reason: from getter */
        public ClientSideAnalytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final EnumC24448j0 getTarget() {
            return this.target;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final AbstractC86996p getUri() {
            return this.uri;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LinkAction)) {
                return false;
            }
            LinkAction linkAction = (LinkAction) other;
            return Intrinsics.m123810e(this.analytics, linkAction.analytics) && Intrinsics.m123810e(this.uri, linkAction.uri) && this.target == linkAction.target;
        }

        public int hashCode() {
            return (((this.analytics.hashCode() * 31) + this.uri.hashCode()) * 31) + this.target.hashCode();
        }

        @NotNull
        public String toString() {
            return "LinkAction(analytics=" + this.analytics + ", uri=" + this.uri + ", target=" + this.target + ")";
        }
    }

    /* compiled from: TripsAction.kt */
    @Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0014R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b(\u0010&\u001a\u0004\b)\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b*\u0010&\u001a\u0004\b+\u0010\u0014R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b!\u00102R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b3\u0010&\u001a\u0004\b%\u0010\u0014R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b\u001d\u00106¨\u00067"}, m122960d2 = {"Leb2/p$c;", "Leb2/p;", "Lza2/a;", "analytics", "Leb2/d;", "essentialInfoItem", "", "inviteId", "tripItemId", "tripViewId", "Leb2/m0;", "viewFilter", "Leb2/n0;", "viewType", "viewUrl", "Lmd0/yu3;", "displayMode", "<init>", "(Lza2/a;Leb2/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Leb2/m0;Leb2/n0;Ljava/lang/String;Lmd0/yu3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lza2/a;", "b", "()Lza2/a;", "d", "Leb2/d;", "getEssentialInfoItem", "()Leb2/d;", "e", "Ljava/lang/String;", "getInviteId", PhoneLaunchActivity.TAG, "getTripItemId", "g", "getTripViewId", "h", "Leb2/m0;", "getViewFilter", "()Leb2/m0;", "i", "Leb2/n0;", "()Leb2/n0;", "j", "k", "Lmd0/yu3;", "()Lmd0/yu3;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eb2.p$c, reason: from toString */
    public static final /* data */ class NavigateToViewAction extends AbstractC24458p {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics analytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final EssentialInfoItemData essentialInfoItem;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String inviteId;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final String tripItemId;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final String tripViewId;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final TripsViewFilterData viewFilter;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC24456n0 viewType;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final String viewUrl;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        @NotNull
        public final yu3 displayMode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public NavigateToViewAction(@NotNull ClientSideAnalytics analytics, EssentialInfoItemData essentialInfoItemData, String str, String str2, String str3, TripsViewFilterData tripsViewFilterData, @NotNull EnumC24456n0 viewType, String str4, @NotNull yu3 displayMode) {
            super(analytics, null, 2, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            Intrinsics.checkNotNullParameter(viewType, "viewType");
            Intrinsics.checkNotNullParameter(displayMode, "displayMode");
            this.analytics = analytics;
            this.essentialInfoItem = essentialInfoItemData;
            this.inviteId = str;
            this.tripItemId = str2;
            this.tripViewId = str3;
            this.viewFilter = tripsViewFilterData;
            this.viewType = viewType;
            this.viewUrl = str4;
            this.displayMode = displayMode;
        }

        @Override // eb2.AbstractC24458p
        @NotNull
        /* renamed from: b, reason: from getter */
        public ClientSideAnalytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final yu3 getDisplayMode() {
            return this.displayMode;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final EnumC24456n0 getViewType() {
            return this.viewType;
        }

        /* renamed from: e, reason: from getter */
        public final String getViewUrl() {
            return this.viewUrl;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavigateToViewAction)) {
                return false;
            }
            NavigateToViewAction navigateToViewAction = (NavigateToViewAction) other;
            return Intrinsics.m123810e(this.analytics, navigateToViewAction.analytics) && Intrinsics.m123810e(this.essentialInfoItem, navigateToViewAction.essentialInfoItem) && Intrinsics.m123810e(this.inviteId, navigateToViewAction.inviteId) && Intrinsics.m123810e(this.tripItemId, navigateToViewAction.tripItemId) && Intrinsics.m123810e(this.tripViewId, navigateToViewAction.tripViewId) && Intrinsics.m123810e(this.viewFilter, navigateToViewAction.viewFilter) && this.viewType == navigateToViewAction.viewType && Intrinsics.m123810e(this.viewUrl, navigateToViewAction.viewUrl) && this.displayMode == navigateToViewAction.displayMode;
        }

        public int hashCode() {
            int iHashCode = this.analytics.hashCode() * 31;
            EssentialInfoItemData essentialInfoItemData = this.essentialInfoItem;
            int iHashCode2 = (iHashCode + (essentialInfoItemData == null ? 0 : essentialInfoItemData.hashCode())) * 31;
            String str = this.inviteId;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.tripItemId;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.tripViewId;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            TripsViewFilterData tripsViewFilterData = this.viewFilter;
            int iHashCode6 = (((iHashCode5 + (tripsViewFilterData == null ? 0 : tripsViewFilterData.hashCode())) * 31) + this.viewType.hashCode()) * 31;
            String str4 = this.viewUrl;
            return ((iHashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.displayMode.hashCode();
        }

        @NotNull
        public String toString() {
            return "NavigateToViewAction(analytics=" + this.analytics + ", essentialInfoItem=" + this.essentialInfoItem + ", inviteId=" + this.inviteId + ", tripItemId=" + this.tripItemId + ", tripViewId=" + this.tripViewId + ", viewFilter=" + this.viewFilter + ", viewType=" + this.viewType + ", viewUrl=" + this.viewUrl + ", displayMode=" + this.displayMode + ")";
        }
    }

    /* compiled from: TripsAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Leb2/p$d;", "Leb2/p;", "Lza2/a;", "analytics", "<init>", "(Lza2/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lza2/a;", "b", "()Lza2/a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eb2.p$d, reason: from toString */
    public static final /* data */ class RequestSystemNotificationAction extends AbstractC24458p {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics analytics;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RequestSystemNotificationAction(@NotNull ClientSideAnalytics analytics) {
            super(analytics, null, 2, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.analytics = analytics;
        }

        @Override // eb2.AbstractC24458p
        @NotNull
        /* renamed from: b, reason: from getter */
        public ClientSideAnalytics getAnalytics() {
            return this.analytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RequestSystemNotificationAction) && Intrinsics.m123810e(this.analytics, ((RequestSystemNotificationAction) other).analytics);
        }

        public int hashCode() {
            return this.analytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "RequestSystemNotificationAction(analytics=" + this.analytics + ")";
        }
    }

    /* compiled from: TripsAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Leb2/p$e;", "Leb2/p;", "Lza2/a;", "analytics", "<init>", "(Lza2/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lza2/a;", "b", "()Lza2/a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eb2.p$e, reason: from toString */
    public static final /* data */ class TripsDismissAction extends AbstractC24458p {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics analytics;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public TripsDismissAction(@NotNull ClientSideAnalytics analytics) {
            super(analytics, null, 2, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.analytics = analytics;
        }

        @Override // eb2.AbstractC24458p
        @NotNull
        /* renamed from: b, reason: from getter */
        public ClientSideAnalytics getAnalytics() {
            return this.analytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TripsDismissAction) && Intrinsics.m123810e(this.analytics, ((TripsDismissAction) other).analytics);
        }

        public int hashCode() {
            return this.analytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripsDismissAction(analytics=" + this.analytics + ")";
        }
    }

    /* compiled from: TripsAction.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Leb2/p$f;", "Leb2/p;", "Lza2/a;", "analytics", "", "enabledForOfflineView", "", "tripId", "Leb2/k;", "pageId", "<init>", "(Lza2/a;ZLjava/lang/String;Leb2/k;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lza2/a;", "b", "()Lza2/a;", "d", "Z", "getEnabledForOfflineView", "()Z", "e", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "Leb2/k;", "getPageId", "()Leb2/k;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eb2.p$f, reason: from toString */
    public static final /* data */ class TripsShareTripAction extends AbstractC24458p {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics analytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean enabledForOfflineView;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String tripId;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC24449k pageId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public TripsShareTripAction(@NotNull ClientSideAnalytics analytics, boolean z14, @NotNull String tripId, @NotNull EnumC24449k pageId) {
            super(analytics, null, 2, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            Intrinsics.checkNotNullParameter(tripId, "tripId");
            Intrinsics.checkNotNullParameter(pageId, "pageId");
            this.analytics = analytics;
            this.enabledForOfflineView = z14;
            this.tripId = tripId;
            this.pageId = pageId;
        }

        @Override // eb2.AbstractC24458p
        @NotNull
        /* renamed from: b, reason: from getter */
        public ClientSideAnalytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getTripId() {
            return this.tripId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TripsShareTripAction)) {
                return false;
            }
            TripsShareTripAction tripsShareTripAction = (TripsShareTripAction) other;
            return Intrinsics.m123810e(this.analytics, tripsShareTripAction.analytics) && this.enabledForOfflineView == tripsShareTripAction.enabledForOfflineView && Intrinsics.m123810e(this.tripId, tripsShareTripAction.tripId) && this.pageId == tripsShareTripAction.pageId;
        }

        public int hashCode() {
            return (((((this.analytics.hashCode() * 31) + Boolean.hashCode(this.enabledForOfflineView)) * 31) + this.tripId.hashCode()) * 31) + this.pageId.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripsShareTripAction(analytics=" + this.analytics + ", enabledForOfflineView=" + this.enabledForOfflineView + ", tripId=" + this.tripId + ", pageId=" + this.pageId + ")";
        }
    }

    /* compiled from: TripsAction.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0016\u0010\"¨\u0006#"}, m122960d2 = {"Leb2/p$g;", "Leb2/p;", "Lza2/a;", "analytics", "", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "Lkb2/h0;", "tripItem", "Leb2/o;", "tripEntity", "<init>", "(Lza2/a;Ljava/lang/String;Lkb2/h0;Leb2/o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lza2/a;", "b", "()Lza2/a;", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Lkb2/h0;", "()Lkb2/h0;", PhoneLaunchActivity.TAG, "Leb2/o;", "()Leb2/o;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eb2.p$g, reason: from toString */
    public static final /* data */ class UnsaveItemFromTripAction extends AbstractC24458p {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics analytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String accessibilityLabel;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripItem tripItem;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC24457o tripEntity;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnsaveItemFromTripAction(@NotNull ClientSideAnalytics analytics, String str, @NotNull TripItem tripItem, @NotNull EnumC24457o tripEntity) {
            super(analytics, str, null);
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            Intrinsics.checkNotNullParameter(tripItem, "tripItem");
            Intrinsics.checkNotNullParameter(tripEntity, "tripEntity");
            this.analytics = analytics;
            this.accessibilityLabel = str;
            this.tripItem = tripItem;
            this.tripEntity = tripEntity;
        }

        @Override // eb2.AbstractC24458p
        /* renamed from: a, reason: from getter */
        public String getAccessibilityLabel() {
            return this.accessibilityLabel;
        }

        @Override // eb2.AbstractC24458p
        @NotNull
        /* renamed from: b, reason: from getter */
        public ClientSideAnalytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final EnumC24457o getTripEntity() {
            return this.tripEntity;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final TripItem getTripItem() {
            return this.tripItem;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UnsaveItemFromTripAction)) {
                return false;
            }
            UnsaveItemFromTripAction unsaveItemFromTripAction = (UnsaveItemFromTripAction) other;
            return Intrinsics.m123810e(this.analytics, unsaveItemFromTripAction.analytics) && Intrinsics.m123810e(this.accessibilityLabel, unsaveItemFromTripAction.accessibilityLabel) && Intrinsics.m123810e(this.tripItem, unsaveItemFromTripAction.tripItem) && this.tripEntity == unsaveItemFromTripAction.tripEntity;
        }

        public int hashCode() {
            int iHashCode = this.analytics.hashCode() * 31;
            String str = this.accessibilityLabel;
            return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.tripItem.hashCode()) * 31) + this.tripEntity.hashCode();
        }

        @NotNull
        public String toString() {
            return "UnsaveItemFromTripAction(analytics=" + this.analytics + ", accessibilityLabel=" + this.accessibilityLabel + ", tripItem=" + this.tripItem + ", tripEntity=" + this.tripEntity + ")";
        }
    }

    public /* synthetic */ AbstractC24458p(ClientSideAnalytics clientSideAnalytics, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(clientSideAnalytics, str);
    }

    /* renamed from: a, reason: from getter */
    public String getAccessibilityLabel() {
        return this.accessibilityLabel;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public ClientSideAnalytics getAnalytics() {
        return this.analytics;
    }

    public AbstractC24458p(ClientSideAnalytics clientSideAnalytics, String str) {
        this.analytics = clientSideAnalytics;
        this.accessibilityLabel = str;
    }

    public /* synthetic */ AbstractC24458p(ClientSideAnalytics clientSideAnalytics, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(clientSideAnalytics, (i14 & 2) != 0 ? null : str, null);
    }
}
