package sk;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import java.util.List;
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
import md0.ActivitySearchFiltersInput;
import md0.ContextInput;
import md0.EnumC48730k0;
import md0.EnumC49377n4;
import md0.EnumC50008q4;
import md0.EnumC50603t1;
import md0.EnumC50810u1;
import md0.EnumC51026v4;
import md0.PaginationInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityAssortedTile;
import p707wk.ActivityMessageTile;
import p779yk.C85652d;
import qa.InterfaceC62145g;
import tk.C72842w;
import tk.C72850y;

/* compiled from: ActivityNewSearchResultsQuery.kt */
@Metadata(m122959d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0087\b\u0018\u0000 E2\b\u0012\u0004\u0012\u00020\u00020\u0001:\bA?;9C.=DB¹\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0007\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0007\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00100\u0007\u0012\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00100\u0007\u0012\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00100\u0007\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ'\u0010&\u001a\u00020%2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0017H\u0016¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00020(H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-JÆ\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00072\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00072\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00072\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00100\u00072\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00100\u00072\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00100\u00072\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0007HÆ\u0001¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b0\u0010\u001dJ\u0010\u00102\u001a\u000201HÖ\u0001¢\u0006\u0004\b2\u00103J\u001a\u00106\u001a\u00020\u00172\b\u00105\u001a\u0004\u0018\u000104HÖ\u0003¢\u0006\u0004\b6\u00107R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b.\u00108\u001a\u0004\b9\u0010:R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00078\u0006¢\u0006\f\n\u0004\b9\u0010@\u001a\u0004\bC\u0010BR\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00078\u0006¢\u0006\f\n\u0004\b=\u0010@\u001a\u0004\bD\u0010BR\u001f\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00078\u0006¢\u0006\f\n\u0004\bD\u0010@\u001a\u0004\bE\u0010BR%\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00100\u00078\u0006¢\u0006\f\n\u0004\bA\u0010@\u001a\u0004\bF\u0010BR%\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00100\u00078\u0006¢\u0006\f\n\u0004\bC\u0010@\u001a\u0004\b?\u0010BR%\u0010\u0016\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00100\u00078\u0006¢\u0006\f\n\u0004\bF\u0010@\u001a\u0004\bG\u0010BR\u001f\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00078\u0006¢\u0006\f\n\u0004\bG\u0010@\u001a\u0004\bH\u0010B¨\u0006I"}, m122960d2 = {"Lsk/d;", "Lma/y0;", "Lsk/d$g;", "Lmd0/u40;", "context", "Lmd0/d1;", "dateRange", "Lma/w0;", "Lmd0/m4;", "filters", "Lmd0/fm2;", "pagination", "Lmd0/e1;", "destination", "Lmd0/v4;", Constants.HOTEL_FILTER_SORT_KEY, "", "Lmd0/n4;", "searchOptions", "Lmd0/t1;", "activityGroupTypes", "Lmd0/q4;", "searchViewOptions", "", "isPaginationQuery", "<init>", "(Lmd0/u40;Lmd0/d1;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/u40;Lmd0/d1;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)Lsk/d;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lmd0/u40;", "d", "()Lmd0/u40;", "b", "Lmd0/d1;", "e", "()Lmd0/d1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "g", "()Lma/w0;", "h", PhoneLaunchActivity.TAG, "k", "i", "j", "l", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sk.d, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class ActivityNewSearchResultsQuery implements InterfaceC46510y0<Data> {

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: l */
    public static final int f276097l = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ActivityDateRangeInput dateRange;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ActivitySearchFiltersInput> filters;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PaginationInput> pagination;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ActivityDestinationInput> destination;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<EnumC51026v4> sort;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<EnumC49377n4>> searchOptions;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<EnumC50603t1>> activityGroupTypes;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<EnumC50008q4>> searchViewOptions;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> isPaginationQuery;

    /* compiled from: ActivityNewSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lsk/d$a;", "", "", "Lsk/d$e;", "banners", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk.d$a, reason: from toString */
    public static final /* data */ class AboveTheFold {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Banner> banners;

        public AboveTheFold(List<Banner> list) {
            this.banners = list;
        }

        /* renamed from: a */
        public final List<Banner> m215378a() {
            return this.banners;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AboveTheFold) && Intrinsics.m123810e(this.banners, ((AboveTheFold) other).banners);
        }

        public int hashCode() {
            List<Banner> list = this.banners;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        @NotNull
        public String toString() {
            return "AboveTheFold(banners=" + this.banners + ")";
        }
    }

    /* compiled from: ActivityNewSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lsk/d$b;", "", "Lmd0/u1;", "viewType", "", "Lsk/d$d;", "activityTiles", "<init>", "(Lmd0/u1;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u1;", "b", "()Lmd0/u1;", "Ljava/util/List;", "()Ljava/util/List;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk.d$b, reason: from toString */
    public static final /* data */ class ActivityGroup {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC50810u1 viewType;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ActivityTile> activityTiles;

        public ActivityGroup(@NotNull EnumC50810u1 viewType, @NotNull List<ActivityTile> activityTiles) {
            Intrinsics.checkNotNullParameter(viewType, "viewType");
            Intrinsics.checkNotNullParameter(activityTiles, "activityTiles");
            this.viewType = viewType;
            this.activityTiles = activityTiles;
        }

        @NotNull
        /* renamed from: a */
        public final List<ActivityTile> m215379a() {
            return this.activityTiles;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final EnumC50810u1 getViewType() {
            return this.viewType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActivityGroup)) {
                return false;
            }
            ActivityGroup activityGroup = (ActivityGroup) other;
            return this.viewType == activityGroup.viewType && Intrinsics.m123810e(this.activityTiles, activityGroup.activityTiles);
        }

        public int hashCode() {
            return (this.viewType.hashCode() * 31) + this.activityTiles.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActivityGroup(viewType=" + this.viewType + ", activityTiles=" + this.activityTiles + ")";
        }
    }

    /* compiled from: ActivityNewSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lsk/d$c;", "", "", "Lsk/d$b;", "activityGroups", "Lsk/d$h;", "searchSummary", "<init>", "(Ljava/util/List;Lsk/d$h;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Lsk/d$h;", "()Lsk/d$h;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk.d$c, reason: from toString */
    public static final /* data */ class ActivitySearch {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ActivityGroup> activityGroups;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SearchSummary searchSummary;

        public ActivitySearch(@NotNull List<ActivityGroup> activityGroups, @NotNull SearchSummary searchSummary) {
            Intrinsics.checkNotNullParameter(activityGroups, "activityGroups");
            Intrinsics.checkNotNullParameter(searchSummary, "searchSummary");
            this.activityGroups = activityGroups;
            this.searchSummary = searchSummary;
        }

        @NotNull
        /* renamed from: a */
        public final List<ActivityGroup> m215381a() {
            return this.activityGroups;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final SearchSummary getSearchSummary() {
            return this.searchSummary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActivitySearch)) {
                return false;
            }
            ActivitySearch activitySearch = (ActivitySearch) other;
            return Intrinsics.m123810e(this.activityGroups, activitySearch.activityGroups) && Intrinsics.m123810e(this.searchSummary, activitySearch.searchSummary);
        }

        public int hashCode() {
            return (this.activityGroups.hashCode() * 31) + this.searchSummary.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActivitySearch(activityGroups=" + this.activityGroups + ", searchSummary=" + this.searchSummary + ")";
        }
    }

    /* compiled from: ActivityNewSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u0015\u0010\u001f¨\u0006 "}, m122960d2 = {"Lsk/d$d;", "", "", "__typename", "Lwk/s4;", "activityMessageTile", "Lwk/p8;", "activityTile", "Lwk/p;", "activityAssortedTile", "<init>", "(Ljava/lang/String;Lwk/s4;Lwk/p8;Lwk/p;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lwk/s4;", "()Lwk/s4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwk/p8;", "()Lwk/p8;", "Lwk/p;", "()Lwk/p;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk.d$d, reason: from toString */
    public static final /* data */ class ActivityTile {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ActivityMessageTile activityMessageTile;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final p707wk.ActivityTile activityTile;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final ActivityAssortedTile activityAssortedTile;

        public ActivityTile(@NotNull String __typename, ActivityMessageTile activityMessageTile, p707wk.ActivityTile c79811p8, ActivityAssortedTile activityAssortedTile) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.activityMessageTile = activityMessageTile;
            this.activityTile = c79811p8;
            this.activityAssortedTile = activityAssortedTile;
        }

        /* renamed from: a, reason: from getter */
        public final ActivityAssortedTile getActivityAssortedTile() {
            return this.activityAssortedTile;
        }

        /* renamed from: b, reason: from getter */
        public final ActivityMessageTile getActivityMessageTile() {
            return this.activityMessageTile;
        }

        /* renamed from: c, reason: from getter */
        public final p707wk.ActivityTile getActivityTile() {
            return this.activityTile;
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
            if (!(other instanceof ActivityTile)) {
                return false;
            }
            ActivityTile activityTile = (ActivityTile) other;
            return Intrinsics.m123810e(this.__typename, activityTile.__typename) && Intrinsics.m123810e(this.activityMessageTile, activityTile.activityMessageTile) && Intrinsics.m123810e(this.activityTile, activityTile.activityTile) && Intrinsics.m123810e(this.activityAssortedTile, activityTile.activityAssortedTile);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            ActivityMessageTile activityMessageTile = this.activityMessageTile;
            int iHashCode2 = (iHashCode + (activityMessageTile == null ? 0 : activityMessageTile.hashCode())) * 31;
            p707wk.ActivityTile c79811p8 = this.activityTile;
            int iHashCode3 = (iHashCode2 + (c79811p8 == null ? 0 : c79811p8.hashCode())) * 31;
            ActivityAssortedTile activityAssortedTile = this.activityAssortedTile;
            return iHashCode3 + (activityAssortedTile != null ? activityAssortedTile.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ActivityTile(__typename=" + this.__typename + ", activityMessageTile=" + this.activityMessageTile + ", activityTile=" + this.activityTile + ", activityAssortedTile=" + this.activityAssortedTile + ")";
        }
    }

    /* compiled from: ActivityNewSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lsk/d$e;", "", "", NotificationMessage.NOTIF_KEY_SUB_TITLE, "title", "Lmd0/k0;", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/k0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/k0;", "()Lmd0/k0;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk.d$e, reason: from toString */
    public static final /* data */ class Banner {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String subtitle;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String title;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC48730k0 type;

        public Banner(String str, String str2, @NotNull EnumC48730k0 type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.subtitle = str;
            this.title = str2;
            this.type = type;
        }

        /* renamed from: a, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        /* renamed from: b, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final EnumC48730k0 getType() {
            return this.type;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Banner)) {
                return false;
            }
            Banner banner = (Banner) other;
            return Intrinsics.m123810e(this.subtitle, banner.subtitle) && Intrinsics.m123810e(this.title, banner.title) && this.type == banner.type;
        }

        public int hashCode() {
            String str = this.subtitle;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.title;
            return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.type.hashCode();
        }

        @NotNull
        public String toString() {
            return "Banner(subtitle=" + this.subtitle + ", title=" + this.title + ", type=" + this.type + ")";
        }
    }

    /* compiled from: ActivityNewSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lsk/d$f;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk.d$f, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m215390a() {
            return "query ActivityNewSearchResults($context: ContextInput!, $dateRange: ActivityDateRangeInput!, $filters: ActivitySearchFiltersInput, $pagination: PaginationInput, $destination: ActivityDestinationInput, $sort: ActivitySort, $searchOptions: [ActivitySearchOptions!], $activityGroupTypes: [ActivityGroupType!], $searchViewOptions: [ActivitySearchViewOptions!], $isPaginationQuery: Boolean = false ) { activitySearch(context: $context, dateRange: $dateRange, filters: $filters, pagination: $pagination, destination: $destination, sort: $sort, searchOptions: $searchOptions, searchViewOptions: $searchViewOptions) { activityGroups(types: $activityGroupTypes) { viewType activityTiles { __typename ...activityMessageTile ...activityTile ...activityAssortedTile @include(if: $isPaginationQuery) } } searchSummary { activitySize aboveTheFold { banners { subtitle title type } } } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment activityPopupClickAction on ActivityPopupClickAction { text title messages }  fragment activitySelectionClickAction on ActivitySelectionClickAction { selectionList { id value } }  fragment activityAnalytics on ActivityAnalytics { linkName referrerId }  fragment activityMessageTile on ActivityMessageTile { icon { __typename ...icon } mark { __typename ...mark } title { text } subtitle { text } action { first { clickAction { __typename ...activityPopupClickAction ...activitySelectionClickAction analytics { __typename ...activityAnalytics } } text } } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment egdsLoyaltyBadge on EGDSLoyaltyBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } }  fragment egdsBadge on EGDSBadge { __typename ...egdsStandardBadge ...egdsLoyaltyBadge }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsText on EGDSText { text }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment egdsParagraph on EGDSParagraph { text style }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment egdsActionDialog on EGDSActionDialog { closeAnalytics { __typename ...clientSideAnalytics } footer { buttons { __typename ...egdsButton } } }  fragment activityLinkDialogTrigger on ActivityLinkDialogTrigger { accessibility analytics { __typename ...clientSideAnalytics } linkGraphic: graphic { __typename ...icon } label }  fragment activityGraphicDialogTrigger on ActivityGraphicDialogTrigger { accessibility analytics { __typename ...clientSideAnalytics } graphic { __typename ...icon } }  fragment activityDisclaimerDialogObject on ActivityDisclaimerDialog { contents { __typename ...egdsHeading ...egdsParagraph ...egdsPlainText } dialog { __typename ...egdsActionDialog } trigger { __typename ...activityLinkDialogTrigger ...activityGraphicDialogTrigger } dialogActions { __typename ... on ActivityLinkClickAction { linkTagUrl } } }  fragment egdsPriceLockup on EGDSPriceLockup { leadingCaption lockupPrice lockupFormattedPoints strikeThroughPrice accessibilityPrice accessibilityStrikeThroughDialogTrigger priceSubtextFirst priceSubtextBold priceSubtextStandard isPointsFirst isStrikeThroughFirst }  fragment date on Date { day month year }  fragment dateRange on DateRange { end { __typename ...date } start { __typename ...date } }  fragment tripsSaveActivityAttributes on TripsSaveActivityAttributes { dateRange { __typename ...dateRange } regionId }  fragment propertyRoom on PropertyRoom { childAges numberOfAdults }  fragment tripsSaveStayAttributes on TripsSaveStayAttributes { checkInDate { __typename ...date } checkoutDate { __typename ...date } regionId roomConfiguration { __typename ...propertyRoom } }  fragment flightsJourneyCriteria on FlightsJourneyCriteria { arrivalDate { day month year } departureDate { day month year } destination destinationAirportLocationType origin originAirportLocationType }  fragment flightsSearchPreferences on FlightsSearchPreferences { advancedFilters airline cabinClass }  fragment primaryFlightCriteria on PrimaryFlightCriteria { journeyCriterias { __typename ...flightsJourneyCriteria } searchPreferences { __typename ...flightsSearchPreferences } travelers { age type } tripType }  fragment BooleanValueFragment on BooleanValue { id value }  fragment NumberValueFragment on NumberValue { id value }  fragment DateValueFragment on DateValue { id value { __typename ...date } }  fragment RangeValueFragment on RangeValue { id min max }  fragment SelectedValueFragment on SelectedValue { id value }  fragment ShoppingSearchCriteriaFragment on ShoppingSearchCriteria { booleans { __typename ...BooleanValueFragment } counts { __typename ...NumberValueFragment } dates { __typename ...DateValueFragment } ranges { __typename ...RangeValueFragment } selections { __typename ...SelectedValueFragment } }  fragment flightSearchCriteria on FlightSearchCriteria { primary { __typename ...primaryFlightCriteria } secondary { __typename ...ShoppingSearchCriteriaFragment } }  fragment tripsSaveFlightSearchAttributes on TripsSaveFlightSearchAttributes { searchCriteria { __typename ...flightSearchCriteria } }  fragment dateTimeFragment on DateTime { day hour minute month second year }  fragment carCoordinatesFragment on Coordinates { latitude longitude }  fragment carRentalLocationFragment on CarRentalLocation { airportCode coordinates { __typename ...carCoordinatesFragment } isExactLocationSearch regionId searchTerm }  fragment tripsSaveCarOfferAttributes on TripsSaveCarOfferAttributes { categoryCode fuelAcCode offerToken searchCriteria { dropOffDateTime { __typename ...dateTimeFragment } dropOffLocation { __typename ...carRentalLocationFragment } pickUpDateTime { __typename ...dateTimeFragment } pickUpLocation { __typename ...carRentalLocationFragment } } transmissionDriveCode typeCode vendorCode }  fragment tripsSavePackageAttributes on TripsSavePackageAttributes { packageOfferId sessionId }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment tripsSaveItemProperties on TripsSaveItemProperties { accessibility analytics { __typename ...uisPrimeClientSideAnalytics } }  fragment tripsSaveItemHeartView on TripSaveItemHeartView { heartOutlineType }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment uiSecondaryButton on UISecondaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment tripsSaveItemButtonView on TripSaveItemButtonView { button { __typename ...uiPrimaryButton ...uiSecondaryButton } }  fragment TripsCoachmark on TripsCoachmark { body button { __typename ...uiPrimaryButton } dismissEventAnalytics { __typename ...clientSideAnalytics } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } title }  fragment tripsSaveItem on TripsSaveItem { attributes { __typename ...tripsSaveActivityAttributes ...tripsSaveStayAttributes ...tripsSaveFlightSearchAttributes ...tripsSaveCarOfferAttributes ...tripsSavePackageAttributes } initialChecked itemId remove { __typename ...tripsSaveItemProperties } save { __typename ...tripsSaveItemProperties } source subscriptionAttributes { anchorPrice } viewType { __typename ...tripsSaveItemHeartView ...tripsSaveItemButtonView } coachmark { __typename ...TripsCoachmark } }  fragment egdsStylizedTextFragment on EGDSStylizedText { size text theme weight accessibility decorative }  fragment activityTile on Activity { cardBadges { primary { __typename ...egdsBadge } secondary { __typename ...egdsBadge } } gallery { featuredMedia { __typename ...image } } id primary { __typename ...egdsHeading } activityDuration { __typename ...egdsIconText } reviewSummary { averageScore { __typename ...egdsText } averageScorePhraseParts { __typename ...egdsStylizedText } total reviewCountMessage disclaimer { __typename ...activityDisclaimerDialogObject } reviewRatingBadge { __typename ...egdsBadge } reviewSuperlative { __typename ...egdsStylizedText } } leadTicketPrice { priceLockup { __typename ...egdsPriceLockup } disclaimer { __typename ...activityDisclaimerDialogObject } } saveItem { __typename ...tripsSaveItem } features { freeCancellationFeature { __typename ...egdsStylizedTextFragment } travelDistance { label } } }  fragment activityAssortedTile on ActivityAssortedComponentsTile { sortDisclaimer { text clickAction { __typename ... on ActivityLinkClickAction { anchorTagUrl analytics { __typename ...activityAnalytics } } } } }";
        }

        public Companion() {
        }
    }

    /* compiled from: ActivityNewSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lsk/d$g;", "Lma/y0$a;", "Lsk/d$c;", "activitySearch", "<init>", "(Lsk/d$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lsk/d$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lsk/d$c;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk.d$g, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final ActivitySearch activitySearch;

        public Data(@NotNull ActivitySearch activitySearch) {
            Intrinsics.checkNotNullParameter(activitySearch, "activitySearch");
            this.activitySearch = activitySearch;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ActivitySearch getActivitySearch() {
            return this.activitySearch;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.activitySearch, ((Data) other).activitySearch);
        }

        public int hashCode() {
            return this.activitySearch.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(activitySearch=" + this.activitySearch + ")";
        }
    }

    /* compiled from: ActivityNewSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsk/d$h;", "", "", "activitySize", "Lsk/d$a;", "aboveTheFold", "<init>", "(ILsk/d$a;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "Lsk/d$a;", "()Lsk/d$a;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk.d$h, reason: from toString */
    public static final /* data */ class SearchSummary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int activitySize;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final AboveTheFold aboveTheFold;

        public SearchSummary(int i14, AboveTheFold aboveTheFold) {
            this.activitySize = i14;
            this.aboveTheFold = aboveTheFold;
        }

        /* renamed from: a, reason: from getter */
        public final AboveTheFold getAboveTheFold() {
            return this.aboveTheFold;
        }

        /* renamed from: b, reason: from getter */
        public final int getActivitySize() {
            return this.activitySize;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SearchSummary)) {
                return false;
            }
            SearchSummary searchSummary = (SearchSummary) other;
            return this.activitySize == searchSummary.activitySize && Intrinsics.m123810e(this.aboveTheFold, searchSummary.aboveTheFold);
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.activitySize) * 31;
            AboveTheFold aboveTheFold = this.aboveTheFold;
            return iHashCode + (aboveTheFold == null ? 0 : aboveTheFold.hashCode());
        }

        @NotNull
        public String toString() {
            return "SearchSummary(activitySize=" + this.activitySize + ", aboveTheFold=" + this.aboveTheFold + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ActivityNewSearchResultsQuery(@NotNull ContextInput context, @NotNull ActivityDateRangeInput dateRange, @NotNull AbstractC46506w0<ActivitySearchFiltersInput> filters, @NotNull AbstractC46506w0<PaginationInput> pagination, @NotNull AbstractC46506w0<ActivityDestinationInput> destination, @NotNull AbstractC46506w0<? extends EnumC51026v4> sort, @NotNull AbstractC46506w0<? extends List<? extends EnumC49377n4>> searchOptions, @NotNull AbstractC46506w0<? extends List<? extends EnumC50603t1>> activityGroupTypes, @NotNull AbstractC46506w0<? extends List<? extends EnumC50008q4>> searchViewOptions, @NotNull AbstractC46506w0<Boolean> isPaginationQuery) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dateRange, "dateRange");
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(pagination, "pagination");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(sort, "sort");
        Intrinsics.checkNotNullParameter(searchOptions, "searchOptions");
        Intrinsics.checkNotNullParameter(activityGroupTypes, "activityGroupTypes");
        Intrinsics.checkNotNullParameter(searchViewOptions, "searchViewOptions");
        Intrinsics.checkNotNullParameter(isPaginationQuery, "isPaginationQuery");
        this.context = context;
        this.dateRange = dateRange;
        this.filters = filters;
        this.pagination = pagination;
        this.destination = destination;
        this.sort = sort;
        this.searchOptions = searchOptions;
        this.activityGroupTypes = activityGroupTypes;
        this.searchViewOptions = searchViewOptions;
        this.isPaginationQuery = isPaginationQuery;
    }

    /* renamed from: b */
    public static /* synthetic */ ActivityNewSearchResultsQuery m215366b(ActivityNewSearchResultsQuery activityNewSearchResultsQuery, ContextInput contextInput, ActivityDateRangeInput activityDateRangeInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            contextInput = activityNewSearchResultsQuery.context;
        }
        if ((i14 & 2) != 0) {
            activityDateRangeInput = activityNewSearchResultsQuery.dateRange;
        }
        if ((i14 & 4) != 0) {
            abstractC46506w0 = activityNewSearchResultsQuery.filters;
        }
        if ((i14 & 8) != 0) {
            abstractC46506w02 = activityNewSearchResultsQuery.pagination;
        }
        if ((i14 & 16) != 0) {
            abstractC46506w03 = activityNewSearchResultsQuery.destination;
        }
        if ((i14 & 32) != 0) {
            abstractC46506w04 = activityNewSearchResultsQuery.sort;
        }
        if ((i14 & 64) != 0) {
            abstractC46506w05 = activityNewSearchResultsQuery.searchOptions;
        }
        if ((i14 & 128) != 0) {
            abstractC46506w06 = activityNewSearchResultsQuery.activityGroupTypes;
        }
        if ((i14 & 256) != 0) {
            abstractC46506w07 = activityNewSearchResultsQuery.searchViewOptions;
        }
        if ((i14 & 512) != 0) {
            abstractC46506w08 = activityNewSearchResultsQuery.isPaginationQuery;
        }
        AbstractC46506w0 abstractC46506w09 = abstractC46506w07;
        AbstractC46506w0 abstractC46506w010 = abstractC46506w08;
        AbstractC46506w0 abstractC46506w011 = abstractC46506w05;
        AbstractC46506w0 abstractC46506w012 = abstractC46506w06;
        AbstractC46506w0 abstractC46506w013 = abstractC46506w03;
        AbstractC46506w0 abstractC46506w014 = abstractC46506w04;
        return activityNewSearchResultsQuery.m215367a(contextInput, activityDateRangeInput, abstractC46506w0, abstractC46506w02, abstractC46506w013, abstractC46506w014, abstractC46506w011, abstractC46506w012, abstractC46506w09, abstractC46506w010);
    }

    @NotNull
    /* renamed from: a */
    public final ActivityNewSearchResultsQuery m215367a(@NotNull ContextInput context, @NotNull ActivityDateRangeInput dateRange, @NotNull AbstractC46506w0<ActivitySearchFiltersInput> filters, @NotNull AbstractC46506w0<PaginationInput> pagination, @NotNull AbstractC46506w0<ActivityDestinationInput> destination, @NotNull AbstractC46506w0<? extends EnumC51026v4> sort, @NotNull AbstractC46506w0<? extends List<? extends EnumC49377n4>> searchOptions, @NotNull AbstractC46506w0<? extends List<? extends EnumC50603t1>> activityGroupTypes, @NotNull AbstractC46506w0<? extends List<? extends EnumC50008q4>> searchViewOptions, @NotNull AbstractC46506w0<Boolean> isPaginationQuery) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dateRange, "dateRange");
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(pagination, "pagination");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(sort, "sort");
        Intrinsics.checkNotNullParameter(searchOptions, "searchOptions");
        Intrinsics.checkNotNullParameter(activityGroupTypes, "activityGroupTypes");
        Intrinsics.checkNotNullParameter(searchViewOptions, "searchViewOptions");
        Intrinsics.checkNotNullParameter(isPaginationQuery, "isPaginationQuery");
        return new ActivityNewSearchResultsQuery(context, dateRange, filters, pagination, destination, sort, searchOptions, activityGroupTypes, searchViewOptions, isPaginationQuery);
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C72842w.f293900a, false, 1, null);
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<List<EnumC50603t1>> m215368c() {
        return this.activityGroupTypes;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m215390a();
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final ActivityDateRangeInput getDateRange() {
        return this.dateRange;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityNewSearchResultsQuery)) {
            return false;
        }
        ActivityNewSearchResultsQuery activityNewSearchResultsQuery = (ActivityNewSearchResultsQuery) other;
        return Intrinsics.m123810e(this.context, activityNewSearchResultsQuery.context) && Intrinsics.m123810e(this.dateRange, activityNewSearchResultsQuery.dateRange) && Intrinsics.m123810e(this.filters, activityNewSearchResultsQuery.filters) && Intrinsics.m123810e(this.pagination, activityNewSearchResultsQuery.pagination) && Intrinsics.m123810e(this.destination, activityNewSearchResultsQuery.destination) && Intrinsics.m123810e(this.sort, activityNewSearchResultsQuery.sort) && Intrinsics.m123810e(this.searchOptions, activityNewSearchResultsQuery.searchOptions) && Intrinsics.m123810e(this.activityGroupTypes, activityNewSearchResultsQuery.activityGroupTypes) && Intrinsics.m123810e(this.searchViewOptions, activityNewSearchResultsQuery.searchViewOptions) && Intrinsics.m123810e(this.isPaginationQuery, activityNewSearchResultsQuery.isPaginationQuery);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<ActivityDestinationInput> m215371f() {
        return this.destination;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<ActivitySearchFiltersInput> m215372g() {
        return this.filters;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<PaginationInput> m215373h() {
        return this.pagination;
    }

    public int hashCode() {
        return (((((((((((((((((this.context.hashCode() * 31) + this.dateRange.hashCode()) * 31) + this.filters.hashCode()) * 31) + this.pagination.hashCode()) * 31) + this.destination.hashCode()) * 31) + this.sort.hashCode()) * 31) + this.searchOptions.hashCode()) * 31) + this.activityGroupTypes.hashCode()) * 31) + this.searchViewOptions.hashCode()) * 31) + this.isPaginationQuery.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC46506w0<List<EnumC49377n4>> m215374i() {
        return this.searchOptions;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "eacb602784bddd837c0780d32cdc3c185d59fd15144a5cd02d41626a6a2c9bdc";
    }

    @NotNull
    /* renamed from: j */
    public final AbstractC46506w0<List<EnumC50008q4>> m215375j() {
        return this.searchViewOptions;
    }

    @NotNull
    /* renamed from: k */
    public final AbstractC46506w0<EnumC51026v4> m215376k() {
        return this.sort;
    }

    @NotNull
    /* renamed from: l */
    public final AbstractC46506w0<Boolean> m215377l() {
        return this.isPaginationQuery;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "ActivityNewSearchResults";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C85652d.f353288a.m269075a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C72850y.f293918a.m229335a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "ActivityNewSearchResultsQuery(context=" + this.context + ", dateRange=" + this.dateRange + ", filters=" + this.filters + ", pagination=" + this.pagination + ", destination=" + this.destination + ", sort=" + this.sort + ", searchOptions=" + this.searchOptions + ", activityGroupTypes=" + this.activityGroupTypes + ", searchViewOptions=" + this.searchViewOptions + ", isPaginationQuery=" + this.isPaginationQuery + ")";
    }

    public /* synthetic */ ActivityNewSearchResultsQuery(ContextInput contextInput, ActivityDateRangeInput activityDateRangeInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, activityDateRangeInput, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 128) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, (i14 & 256) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w07, (i14 & 512) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w08);
    }
}
