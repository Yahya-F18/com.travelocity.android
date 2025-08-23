package sk;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import ge.EgdsHeading;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ActivityDateRangeInput;
import md0.ActivityDestinationInput;
import md0.ActivityOfferNaturalKeyInput;
import md0.ActivitySearchFiltersInput;
import md0.ActivityXsellTravelerInfoInput;
import md0.ContextInput;
import md0.jc3;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityTileFragment;
import p779yk.C85649a;
import qa.InterfaceC62145g;
import tk.C72755d;
import tk.C72770g;

/* compiled from: ActivityCrossSellQuery.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u0000 >2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0007:2;<589B\u0099\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0005\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u0005\u0012\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f0\u0005\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0005\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0005¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u0018J'\u0010\"\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b*\u0010\u0018J\u0010\u0010,\u001a\u00020+HÖ\u0001¢\u0006\u0004\b,\u0010-J\u001a\u00100\u001a\u00020\u001f2\b\u0010/\u001a\u0004\u0018\u00010.HÖ\u0003¢\u0006\u0004\b0\u00101R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b2\u00104R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b5\u00107R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00058\u0006¢\u0006\f\n\u0004\b8\u00106\u001a\u0004\b8\u00107R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00058\u0006¢\u0006\f\n\u0004\b9\u00106\u001a\u0004\b9\u00107R%\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u00058\u0006¢\u0006\f\n\u0004\b:\u00106\u001a\u0004\b:\u00107R%\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f0\u00058\u0006¢\u0006\f\n\u0004\b;\u00106\u001a\u0004\b;\u00107R\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00058\u0006¢\u0006\f\n\u0004\b<\u00106\u001a\u0004\b<\u00107R\u001f\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00058\u0006¢\u0006\f\n\u0004\b=\u00106\u001a\u0004\b=\u00107¨\u0006?"}, m122960d2 = {"Lsk/a;", "Lma/y0;", "Lsk/a$e;", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/d1;", "dateRange", "Lmd0/e1;", "destination", "Lmd0/m4;", "filters", "", "", "pinnedActivityIds", "Lmd0/d3;", "selectedOffers", "Lmd0/jc3;", "shoppingPath", "Lmd0/m5;", "travelers", "<init>", "(Lmd0/u40;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sk.a, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class ActivityCrossSellQuery implements InterfaceC46510y0<Data> {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: j */
    public static final int f276055j = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ActivityDateRangeInput> dateRange;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ActivityDestinationInput> destination;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ActivitySearchFiltersInput> filters;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<String>> pinnedActivityIds;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<ActivityOfferNaturalKeyInput>> selectedOffers;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<jc3> shoppingPath;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ActivityXsellTravelerInfoInput> travelers;

    /* compiled from: ActivityCrossSellQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lsk/a$a;", "", "Lsk/a$f;", "group", "<init>", "(Lsk/a$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsk/a$f;", "()Lsk/a$f;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk.a$a, reason: from toString */
    public static final /* data */ class ActivityCrossSellSearch {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Group group;

        public ActivityCrossSellSearch(@NotNull Group group) {
            Intrinsics.checkNotNullParameter(group, "group");
            this.group = group;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Group getGroup() {
            return this.group;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ActivityCrossSellSearch) && Intrinsics.m123810e(this.group, ((ActivityCrossSellSearch) other).group);
        }

        public int hashCode() {
            return this.group.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActivityCrossSellSearch(group=" + this.group + ")";
        }
    }

    /* compiled from: ActivityCrossSellQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsk/a$b;", "", "", "__typename", "Lwk/q8;", "activityTileFragment", "<init>", "(Ljava/lang/String;Lwk/q8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwk/q8;", "()Lwk/q8;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk.a$b, reason: from toString */
    public static final /* data */ class ActivityTile {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ActivityTileFragment activityTileFragment;

        public ActivityTile(@NotNull String __typename, ActivityTileFragment activityTileFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.activityTileFragment = activityTileFragment;
        }

        /* renamed from: a, reason: from getter */
        public final ActivityTileFragment getActivityTileFragment() {
            return this.activityTileFragment;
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
            if (!(other instanceof ActivityTile)) {
                return false;
            }
            ActivityTile activityTile = (ActivityTile) other;
            return Intrinsics.m123810e(this.__typename, activityTile.__typename) && Intrinsics.m123810e(this.activityTileFragment, activityTile.activityTileFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            ActivityTileFragment activityTileFragment = this.activityTileFragment;
            return iHashCode + (activityTileFragment == null ? 0 : activityTileFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "ActivityTile(__typename=" + this.__typename + ", activityTileFragment=" + this.activityTileFragment + ")";
        }
    }

    /* compiled from: ActivityCrossSellQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsk/a$c;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk.a$c, reason: from toString */
    public static final /* data */ class AnalyticsList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public AnalyticsList(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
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
            if (!(other instanceof AnalyticsList)) {
                return false;
            }
            AnalyticsList analyticsList = (AnalyticsList) other;
            return Intrinsics.m123810e(this.__typename, analyticsList.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, analyticsList.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "AnalyticsList(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: ActivityCrossSellQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lsk/a$d;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk.a$d, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m215340a() {
            return "query ActivityCrossSellQuery($context: ContextInput!, $dateRange: ActivityDateRangeInput, $destination: ActivityDestinationInput, $filters: ActivitySearchFiltersInput, $pinnedActivityIds: [String!], $selectedOffers: [ActivityOfferNaturalKeyInput!], $shoppingPath: ShoppingPathType, $travelers: ActivityXsellTravelerInfoInput) { activityCrossSellSearch(context: $context, dateRange: $dateRange, destination: $destination, filters: $filters, pinnedActivityIds: $pinnedActivityIds, selectedOffers: $selectedOffers, shoppingPath: $shoppingPath, travelers: $travelers) { group { heading { __typename ...egdsHeading } activityTiles { __typename ...ActivityTileFragment } analyticsList { __typename ...clientSideAnalytics } } } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment propertyDetailPOI on EGDSImageCard { __typename description id image { __typename aspectRatio url description } subTitle title }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment egdsDismissAction on EGDSDismissAction { accessibility analytics { __typename ...clientSideAnalytics } label }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment illustration on Illustration { url id description egdsElementId }  fragment egdsStandardMessagingCard on EGDSStandardMessagingCard { message heading dismiss { __typename ...egdsDismissAction } graphic { __typename ... on Icon { __typename ...icon } ... on Mark { id description token markUrl: url { __typename ...httpURI } } ... on Illustration { __typename ...illustration } } rightIcon { __typename ...icon } links { text disabled size action { target resource { value } } } buttons { __typename ... on UIPrimaryButton { buttonAction: action { __typename ... on UILinkAction { target buttonLinkResource: resource { value } analytics { __typename ...clientSideAnalytics } } } primary accessibility } } background impressionTracking { __typename ...clientSideAnalytics } themes }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsImageLink on EGDSImageLink { image { __typename ...image } egdsElementId action { __typename ...uiLinkAction } }  fragment egdsImageLinkCard on EGDSImageLinkCard { description egdsElementId subTitle title link { __typename ...egdsImageLink } }  fragment egdsImageCard on EGDSImageCard { description id image { __typename ...image } subTitle title }  fragment egdsCardCarouselItem on EGDSCardCarouselItem { id card { __typename ...propertyDetailPOI ...egdsStandardMessagingCard ...egdsImageLinkCard ...egdsImageCard } }  fragment egdsMediaCarouselItem on EGDSMediaCarouselItem { id media { media { __typename ... on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } } } } }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment uiSecondaryButton on UISecondaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment uiButton on UIButton { __typename ...uiPrimaryButton ...uiSecondaryButton }  fragment carouselButton on CarouselButton { button { __typename ...uiButton } action { __typename ...uiLinkAction } }  fragment discoverMoreItem on DiscoverMoreItem { card { __typename ...egdsImageLinkCard } icon { __typename ...icon } id }  fragment egdsNestedLevelOneStandardListItem on EGDSNestedLevelOneStandardListItem { text style }  fragment egdsNestedLevelOneIconListItem on EGDSNestedLevelOneIconListItem { text style icon { __typename ...icon } }  fragment egdsNestedLevelOneList on EGDSNestedLevelOneList { size type items { __typename ...egdsNestedLevelOneStandardListItem ...egdsNestedLevelOneIconListItem } }  fragment egdsTextStandardListItem on EGDSTextStandardListItem { text subText style nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment homeTextLinkListItem on HomeTextLinkListItem { text subText action { __typename ...uiLinkAction } }  fragment egdsTextIconListItem on EGDSTextIconListItem { text style icon { __typename ...icon } nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment egdsTextIconLinkListItem on EGDSTextIconLinkListItem { action { accessibility analytics { __typename ...clientSideAnalytics } resource { __typename ...uri } target } icon { __typename ...icon } text }  fragment egdsUnorderedList on EGDSUnorderedList { size listItems { __typename ...egdsTextStandardListItem ...homeTextLinkListItem ...egdsTextIconListItem ...egdsTextIconLinkListItem } __typename }  fragment egdsInlineDialogFooter on EGDSInlineDialogFooter { buttons { primary } }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsBasicSectionHeading on EGDSBasicSectionHeading { heading { __typename ...egdsHeading } subheading graphic { __typename ...UIGraphicFragment } }  fragment valuePropositionBannerDisclosurePopover on ValuePropositionBannerDisclosurePopover { closeAnalytics { __typename ...clientSideAnalytics } details { __typename ...egdsUnorderedList } footer { __typename ...egdsInlineDialogFooter } header { __typename ...egdsBasicSectionHeading } }  fragment valuePropositionBannerDisclosure on ValuePropositionBannerDisclosure { content { __typename ...valuePropositionBannerDisclosurePopover } icon { __typename ...icon } openAnalytics { __typename ...clientSideAnalytics } }  fragment valuePropBannerCardItem on ValuePropBannerCardItem { card { __typename ...egdsStandardMessagingCard } disclosure { __typename ...valuePropositionBannerDisclosure } }  fragment propertyTypesOffersAction on PropertyTypesOffersAction { accessibility propertyTypesContext analytics { __typename ...clientSideAnalytics } view }  fragment homeCarouselItem on HomeCarouselItem { id egdsCard: card { __typename ...propertyDetailPOI ...egdsStandardMessagingCard ...egdsImageLinkCard ...egdsImageCard } homeAction { __typename ...propertyTypesOffersAction } }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment egdsCarousel on EGDSCarousel { carouselId items { __typename ...egdsCardCarouselItem ...egdsMediaCarouselItem ...carouselButton ...discoverMoreItem ...valuePropBannerCardItem ...homeCarouselItem } previousButton { __typename ...egdsButton } nextButton { __typename ...egdsButton } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment egdsLoyaltyBadge on EGDSLoyaltyBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } }  fragment egdsBadge on EGDSBadge { __typename ...egdsStandardBadge ...egdsLoyaltyBadge }  fragment ActivityCardBadgesFragment on ActivityCardBadges { primary { __typename ...egdsBadge } secondary { __typename ...egdsBadge } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsParagraph on EGDSParagraph { text style }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment egdsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsInlineLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedText } text }  fragment egdsTextWrapper on EGDSText { __typename ...egdsHeading ...egdsGraphicText ...egdsPlainText ...egdsStylizedText ...egdsIconText ...egdsParagraph ...egdsStandardLink ...egdsSpannableText ...egdsInlineLink }  fragment egdsActionDialog on EGDSActionDialog { closeAnalytics { __typename ...clientSideAnalytics } footer { buttons { __typename ...egdsButton } } }  fragment activityLinkDialogTrigger on ActivityLinkDialogTrigger { accessibility analytics { __typename ...clientSideAnalytics } linkGraphic: graphic { __typename ...icon } label }  fragment activityGraphicDialogTrigger on ActivityGraphicDialogTrigger { accessibility analytics { __typename ...clientSideAnalytics } graphic { __typename ...icon } }  fragment activityDisclaimerDialogObject on ActivityDisclaimerDialog { contents { __typename ...egdsHeading ...egdsParagraph ...egdsPlainText } dialog { __typename ...egdsActionDialog } trigger { __typename ...activityLinkDialogTrigger ...activityGraphicDialogTrigger } dialogActions { __typename ... on ActivityLinkClickAction { linkTagUrl } } }  fragment egdsText on EGDSText { text }  fragment date on Date { day month year }  fragment ActivityDateRangeFragment on ActivityDateRange { startDate { __typename ...date } endDate { __typename ...date } }  fragment EGDSDialogToolbarFragment on EGDSDialogToolbar { closeText title subTitle { __typename ...egdsPlainText } }  fragment ActivityEGDSFullScreenDialog on EGDSFullScreenDialog { closeAnalytics { __typename ...clientSideAnalytics } toolbar { __typename ...EGDSDialogToolbarFragment } }  fragment ActivityOpenDetailsModalClickAction on ActivityOpenDetailsModalClickAction { activityId dateRange { __typename ...ActivityDateRangeFragment } dialog { __typename ...ActivityEGDSFullScreenDialog } }  fragment ActivityAnchoredMessageFragment on ActivityAnchoredMessage { accessibilityText clickAction { __typename accessibilityText clientSideAnalytics { __typename ...clientSideAnalytics } ...ActivityOpenDetailsModalClickAction } icon { __typename ...icon } text }  fragment egdsPriceLockup on EGDSPriceLockup { leadingCaption lockupPrice lockupFormattedPoints strikeThroughPrice accessibilityPrice accessibilityStrikeThroughDialogTrigger priceSubtextFirst priceSubtextBold priceSubtextStandard isPointsFirst isStrikeThroughFirst }  fragment ActivityPriceDisplayFragment on ActivityPriceDisplay { disclaimer { __typename ...activityDisclaimerDialogObject } priceLockup { __typename ...egdsPriceLockup } header { __typename ...egdsTextWrapper } }  fragment TripUpdateButtonsFragment on ActivityTripUpdateButtons { addToTrip { __typename ...egdsButton } updateTrip { __typename ...egdsButton } }  fragment ActivityOpenXsellOffersModalAction on ActivityOpenXsellOffersModalAction { activityId dateRange { __typename ...ActivityDateRangeFragment } offerDetailsView { __typename ...ActivityEGDSFullScreenDialog } clientSideAnalytics { __typename ...clientSideAnalytics } travelers { age count } }  fragment ActivityTileFragment on Activity { id primary { __typename ...egdsHeading } imageCarousel { __typename ...egdsCarousel } cardBadges { __typename ...ActivityCardBadgesFragment } activityDuration { __typename ...egdsTextWrapper } reviewSummary { averageScorePhraseParts { __typename ...egdsStylizedText } disclaimer { __typename ...activityDisclaimerDialogObject } reviewRatingBadge { __typename ...egdsStandardBadge } reviewSuperlative { __typename ...egdsStylizedText } reviewCountMessage } features { selectedOfferDetails { __typename ...egdsIconText } enhancedCleaningFeature { __typename ...egdsText } freeCancellationFeature { __typename ...egdsTextWrapper } pinnedTopBottom { tileTop { __typename ...icon } } } detailsLink { __typename ...ActivityAnchoredMessageFragment } leadTicketPrice { __typename ...ActivityPriceDisplayFragment } tripUpdateButtons { __typename ...TripUpdateButtonsFragment } tripUpdateButtonsAction { __typename ...ActivityOpenXsellOffersModalAction } clientSideAnalytics { __typename ...clientSideAnalytics } }";
        }

        public Companion() {
        }
    }

    /* compiled from: ActivityCrossSellQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lsk/a$e;", "Lma/y0$a;", "Lsk/a$a;", "activityCrossSellSearch", "<init>", "(Lsk/a$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lsk/a$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lsk/a$a;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk.a$e, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final ActivityCrossSellSearch activityCrossSellSearch;

        public Data(@NotNull ActivityCrossSellSearch activityCrossSellSearch) {
            Intrinsics.checkNotNullParameter(activityCrossSellSearch, "activityCrossSellSearch");
            this.activityCrossSellSearch = activityCrossSellSearch;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ActivityCrossSellSearch getActivityCrossSellSearch() {
            return this.activityCrossSellSearch;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.activityCrossSellSearch, ((Data) other).activityCrossSellSearch);
        }

        public int hashCode() {
            return this.activityCrossSellSearch.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(activityCrossSellSearch=" + this.activityCrossSellSearch + ")";
        }
    }

    /* compiled from: ActivityCrossSellQuery.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u001bR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lsk/a$f;", "", "Lsk/a$g;", "heading", "", "Lsk/a$b;", "activityTiles", "Lsk/a$c;", "analyticsList", "<init>", "(Lsk/a$g;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsk/a$g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lsk/a$g;", "b", "Ljava/util/List;", "()Ljava/util/List;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk.a$f, reason: from toString */
    public static final /* data */ class Group {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Heading heading;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ActivityTile> activityTiles;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<AnalyticsList> analyticsList;

        public Group(Heading heading, @NotNull List<ActivityTile> activityTiles, @NotNull List<AnalyticsList> analyticsList) {
            Intrinsics.checkNotNullParameter(activityTiles, "activityTiles");
            Intrinsics.checkNotNullParameter(analyticsList, "analyticsList");
            this.heading = heading;
            this.activityTiles = activityTiles;
            this.analyticsList = analyticsList;
        }

        @NotNull
        /* renamed from: a */
        public final List<ActivityTile> m215342a() {
            return this.activityTiles;
        }

        @NotNull
        /* renamed from: b */
        public final List<AnalyticsList> m215343b() {
            return this.analyticsList;
        }

        /* renamed from: c, reason: from getter */
        public final Heading getHeading() {
            return this.heading;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Group)) {
                return false;
            }
            Group group = (Group) other;
            return Intrinsics.m123810e(this.heading, group.heading) && Intrinsics.m123810e(this.activityTiles, group.activityTiles) && Intrinsics.m123810e(this.analyticsList, group.analyticsList);
        }

        public int hashCode() {
            Heading heading = this.heading;
            return ((((heading == null ? 0 : heading.hashCode()) * 31) + this.activityTiles.hashCode()) * 31) + this.analyticsList.hashCode();
        }

        @NotNull
        public String toString() {
            return "Group(heading=" + this.heading + ", activityTiles=" + this.activityTiles + ", analyticsList=" + this.analyticsList + ")";
        }
    }

    /* compiled from: ActivityCrossSellQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsk/a$g;", "", "", "__typename", "Lge/g4;", "egdsHeading", "<init>", "(Ljava/lang/String;Lge/g4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/g4;", "()Lge/g4;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk.a$g, reason: from toString */
    public static final /* data */ class Heading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsHeading egdsHeading;

        public Heading(@NotNull String __typename, EgdsHeading egdsHeading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsHeading = egdsHeading;
        }

        /* renamed from: a, reason: from getter */
        public final EgdsHeading getEgdsHeading() {
            return this.egdsHeading;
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
            if (!(other instanceof Heading)) {
                return false;
            }
            Heading heading = (Heading) other;
            return Intrinsics.m123810e(this.__typename, heading.__typename) && Intrinsics.m123810e(this.egdsHeading, heading.egdsHeading);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsHeading egdsHeading = this.egdsHeading;
            return iHashCode + (egdsHeading == null ? 0 : egdsHeading.hashCode());
        }

        @NotNull
        public String toString() {
            return "Heading(__typename=" + this.__typename + ", egdsHeading=" + this.egdsHeading + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ActivityCrossSellQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<ActivityDateRangeInput> dateRange, @NotNull AbstractC46506w0<ActivityDestinationInput> destination, @NotNull AbstractC46506w0<ActivitySearchFiltersInput> filters, @NotNull AbstractC46506w0<? extends List<String>> pinnedActivityIds, @NotNull AbstractC46506w0<? extends List<ActivityOfferNaturalKeyInput>> selectedOffers, @NotNull AbstractC46506w0<? extends jc3> shoppingPath, @NotNull AbstractC46506w0<ActivityXsellTravelerInfoInput> travelers) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dateRange, "dateRange");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(pinnedActivityIds, "pinnedActivityIds");
        Intrinsics.checkNotNullParameter(selectedOffers, "selectedOffers");
        Intrinsics.checkNotNullParameter(shoppingPath, "shoppingPath");
        Intrinsics.checkNotNullParameter(travelers, "travelers");
        this.context = context;
        this.dateRange = dateRange;
        this.destination = destination;
        this.filters = filters;
        this.pinnedActivityIds = pinnedActivityIds;
        this.selectedOffers = selectedOffers;
        this.shoppingPath = shoppingPath;
        this.travelers = travelers;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C72755d.f293698a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<ActivityDateRangeInput> m215328b() {
        return this.dateRange;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<ActivityDestinationInput> m215329c() {
        return this.destination;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<ActivitySearchFiltersInput> m215330d() {
        return this.filters;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m215340a();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<List<String>> m215331e() {
        return this.pinnedActivityIds;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityCrossSellQuery)) {
            return false;
        }
        ActivityCrossSellQuery activityCrossSellQuery = (ActivityCrossSellQuery) other;
        return Intrinsics.m123810e(this.context, activityCrossSellQuery.context) && Intrinsics.m123810e(this.dateRange, activityCrossSellQuery.dateRange) && Intrinsics.m123810e(this.destination, activityCrossSellQuery.destination) && Intrinsics.m123810e(this.filters, activityCrossSellQuery.filters) && Intrinsics.m123810e(this.pinnedActivityIds, activityCrossSellQuery.pinnedActivityIds) && Intrinsics.m123810e(this.selectedOffers, activityCrossSellQuery.selectedOffers) && Intrinsics.m123810e(this.shoppingPath, activityCrossSellQuery.shoppingPath) && Intrinsics.m123810e(this.travelers, activityCrossSellQuery.travelers);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<List<ActivityOfferNaturalKeyInput>> m215332f() {
        return this.selectedOffers;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<jc3> m215333g() {
        return this.shoppingPath;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<ActivityXsellTravelerInfoInput> m215334h() {
        return this.travelers;
    }

    public int hashCode() {
        return (((((((((((((this.context.hashCode() * 31) + this.dateRange.hashCode()) * 31) + this.destination.hashCode()) * 31) + this.filters.hashCode()) * 31) + this.pinnedActivityIds.hashCode()) * 31) + this.selectedOffers.hashCode()) * 31) + this.shoppingPath.hashCode()) * 31) + this.travelers.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "4c4dc3d29f60157f94f2da1e9f6c095eed0d7a4873b68a2309ddf01b32618d50";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "ActivityCrossSellQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C85649a.f353268a.m269072a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C72770g.f293733a.m229183a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "ActivityCrossSellQuery(context=" + this.context + ", dateRange=" + this.dateRange + ", destination=" + this.destination + ", filters=" + this.filters + ", pinnedActivityIds=" + this.pinnedActivityIds + ", selectedOffers=" + this.selectedOffers + ", shoppingPath=" + this.shoppingPath + ", travelers=" + this.travelers + ")";
    }

    public /* synthetic */ ActivityCrossSellQuery(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, (i14 & 128) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w07);
    }
}
