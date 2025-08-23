package s00;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.salesforce.marketingcloud.storage.p158db.C20311h;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchLocationBasicItemFragment.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001:\u0005/&#!$B\u0083\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\"\u001a\u0004\b!\u0010\u0018R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b$\u0010+R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010\"\u001a\u0004\b)\u0010\u0018R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b(\u00103R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b4\u0010\"\u001a\u0004\b-\u0010\u0018R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b5\u0010\"\u001a\u0004\b1\u0010\u0018R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b6\u0010\"\u001a\u0004\b4\u0010\u0018R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b7\u0010\"\u001a\u0004\b,\u0010\u0018R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b8\u0010\"\u001a\u0004\b6\u0010\u0018R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b5\u0010;¨\u0006<"}, m122960d2 = {"Ls00/l;", "Lma/m0;", "", "airportCode", "Ls00/l$b;", "coordinates", "geoType", "Ls00/l$c;", "graphic", "itemAccessibilityText", "Ls00/l$a;", "analyticsInfo", "Ls00/l$d;", "impressionAnalytics", "primaryText", "propertyId", "regionId", "locationFullName", "secondaryText", "Ls00/l$e;", "remove", "<init>", "(Ljava/lang/String;Ls00/l$b;Ljava/lang/String;Ls00/l$c;Ljava/lang/String;Ls00/l$a;Ls00/l$d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ls00/l$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Ls00/l$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ls00/l$b;", PhoneLaunchActivity.TAG, "g", "Ls00/l$c;", "()Ls00/l$c;", "h", "i", "Ls00/l$a;", "b", "()Ls00/l$a;", "j", "Ls00/l$d;", "()Ls00/l$d;", "k", "l", "m", "n", "o", "p", "Ls00/l$e;", "()Ls00/l$e;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s00.l, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class SearchLocationBasicItemFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String airportCode;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Coordinates coordinates;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String geoType;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Graphic graphic;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String itemAccessibilityText;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final AnalyticsInfo analyticsInfo;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final ImpressionAnalytics impressionAnalytics;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final String primaryText;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final String propertyId;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final String regionId;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final String locationFullName;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final String secondaryText;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final Remove remove;

    /* compiled from: SearchLocationBasicItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Ls00/l$a;", "", "", "category", "relation", "sourceName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s00.l$a, reason: from toString */
    public static final /* data */ class AnalyticsInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String category;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String relation;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String sourceName;

        public AnalyticsInfo(String str, String str2, String str3) {
            this.category = str;
            this.relation = str2;
            this.sourceName = str3;
        }

        /* renamed from: a, reason: from getter */
        public final String getCategory() {
            return this.category;
        }

        /* renamed from: b, reason: from getter */
        public final String getRelation() {
            return this.relation;
        }

        /* renamed from: c, reason: from getter */
        public final String getSourceName() {
            return this.sourceName;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AnalyticsInfo)) {
                return false;
            }
            AnalyticsInfo analyticsInfo = (AnalyticsInfo) other;
            return Intrinsics.m123810e(this.category, analyticsInfo.category) && Intrinsics.m123810e(this.relation, analyticsInfo.relation) && Intrinsics.m123810e(this.sourceName, analyticsInfo.sourceName);
        }

        public int hashCode() {
            String str = this.category;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.relation;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.sourceName;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AnalyticsInfo(category=" + this.category + ", relation=" + this.relation + ", sourceName=" + this.sourceName + ")";
        }
    }

    /* compiled from: SearchLocationBasicItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Ls00/l$b;", "", "", C20311h.a.f69492b, C20311h.a.f69493c, "<init>", "(DD)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "D", "()D", "b", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s00.l$b, reason: from toString */
    public static final /* data */ class Coordinates {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final double latitude;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final double longitude;

        public Coordinates(double d14, double d15) {
            this.latitude = d14;
            this.longitude = d15;
        }

        /* renamed from: a, reason: from getter */
        public final double getLatitude() {
            return this.latitude;
        }

        /* renamed from: b, reason: from getter */
        public final double getLongitude() {
            return this.longitude;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Coordinates)) {
                return false;
            }
            Coordinates coordinates = (Coordinates) other;
            return Double.compare(this.latitude, coordinates.latitude) == 0 && Double.compare(this.longitude, coordinates.longitude) == 0;
        }

        public int hashCode() {
            return (Double.hashCode(this.latitude) * 31) + Double.hashCode(this.longitude);
        }

        @NotNull
        public String toString() {
            return "Coordinates(latitude=" + this.latitude + ", longitude=" + this.longitude + ")";
        }
    }

    /* compiled from: SearchLocationBasicItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls00/l$c;", "", "", "__typename", "Ls00/x;", "searchLocationGraphicFragment", "<init>", "(Ljava/lang/String;Ls00/x;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls00/x;", "()Ls00/x;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s00.l$c, reason: from toString */
    public static final /* data */ class Graphic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SearchLocationGraphicFragment searchLocationGraphicFragment;

        public Graphic(@NotNull String __typename, @NotNull SearchLocationGraphicFragment searchLocationGraphicFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(searchLocationGraphicFragment, "searchLocationGraphicFragment");
            this.__typename = __typename;
            this.searchLocationGraphicFragment = searchLocationGraphicFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SearchLocationGraphicFragment getSearchLocationGraphicFragment() {
            return this.searchLocationGraphicFragment;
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
            if (!(other instanceof Graphic)) {
                return false;
            }
            Graphic graphic = (Graphic) other;
            return Intrinsics.m123810e(this.__typename, graphic.__typename) && Intrinsics.m123810e(this.searchLocationGraphicFragment, graphic.searchLocationGraphicFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.searchLocationGraphicFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Graphic(__typename=" + this.__typename + ", searchLocationGraphicFragment=" + this.searchLocationGraphicFragment + ")";
        }
    }

    /* compiled from: SearchLocationBasicItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Ls00/l$d;", "", "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s00.l$d, reason: from toString */
    public static final /* data */ class ImpressionAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String referrerId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String linkName;

        public ImpressionAnalytics(@NotNull String referrerId, @NotNull String linkName) {
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            Intrinsics.checkNotNullParameter(linkName, "linkName");
            this.referrerId = referrerId;
            this.linkName = linkName;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getLinkName() {
            return this.linkName;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImpressionAnalytics)) {
                return false;
            }
            ImpressionAnalytics impressionAnalytics = (ImpressionAnalytics) other;
            return Intrinsics.m123810e(this.referrerId, impressionAnalytics.referrerId) && Intrinsics.m123810e(this.linkName, impressionAnalytics.linkName);
        }

        public int hashCode() {
            return (this.referrerId.hashCode() * 31) + this.linkName.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytics(referrerId=" + this.referrerId + ", linkName=" + this.linkName + ")";
        }
    }

    /* compiled from: SearchLocationBasicItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls00/l$e;", "", "", "__typename", "Ls00/u;", "searchLocationButtonFragment", "<init>", "(Ljava/lang/String;Ls00/u;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls00/u;", "()Ls00/u;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s00.l$e, reason: from toString */
    public static final /* data */ class Remove {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SearchLocationButtonFragment searchLocationButtonFragment;

        public Remove(@NotNull String __typename, @NotNull SearchLocationButtonFragment searchLocationButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(searchLocationButtonFragment, "searchLocationButtonFragment");
            this.__typename = __typename;
            this.searchLocationButtonFragment = searchLocationButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SearchLocationButtonFragment getSearchLocationButtonFragment() {
            return this.searchLocationButtonFragment;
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
            if (!(other instanceof Remove)) {
                return false;
            }
            Remove remove = (Remove) other;
            return Intrinsics.m123810e(this.__typename, remove.__typename) && Intrinsics.m123810e(this.searchLocationButtonFragment, remove.searchLocationButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.searchLocationButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Remove(__typename=" + this.__typename + ", searchLocationButtonFragment=" + this.searchLocationButtonFragment + ")";
        }
    }

    public SearchLocationBasicItemFragment(String str, Coordinates coordinates, String str2, Graphic graphic, @NotNull String itemAccessibilityText, AnalyticsInfo analyticsInfo, ImpressionAnalytics impressionAnalytics, @NotNull String primaryText, String str3, String str4, @NotNull String locationFullName, String str5, Remove remove) {
        Intrinsics.checkNotNullParameter(itemAccessibilityText, "itemAccessibilityText");
        Intrinsics.checkNotNullParameter(primaryText, "primaryText");
        Intrinsics.checkNotNullParameter(locationFullName, "locationFullName");
        this.airportCode = str;
        this.coordinates = coordinates;
        this.geoType = str2;
        this.graphic = graphic;
        this.itemAccessibilityText = itemAccessibilityText;
        this.analyticsInfo = analyticsInfo;
        this.impressionAnalytics = impressionAnalytics;
        this.primaryText = primaryText;
        this.propertyId = str3;
        this.regionId = str4;
        this.locationFullName = locationFullName;
        this.secondaryText = str5;
        this.remove = remove;
    }

    /* renamed from: a, reason: from getter */
    public final String getAirportCode() {
        return this.airportCode;
    }

    /* renamed from: b, reason: from getter */
    public final AnalyticsInfo getAnalyticsInfo() {
        return this.analyticsInfo;
    }

    /* renamed from: c, reason: from getter */
    public final Coordinates getCoordinates() {
        return this.coordinates;
    }

    /* renamed from: d, reason: from getter */
    public final String getGeoType() {
        return this.geoType;
    }

    /* renamed from: e, reason: from getter */
    public final Graphic getGraphic() {
        return this.graphic;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchLocationBasicItemFragment)) {
            return false;
        }
        SearchLocationBasicItemFragment searchLocationBasicItemFragment = (SearchLocationBasicItemFragment) other;
        return Intrinsics.m123810e(this.airportCode, searchLocationBasicItemFragment.airportCode) && Intrinsics.m123810e(this.coordinates, searchLocationBasicItemFragment.coordinates) && Intrinsics.m123810e(this.geoType, searchLocationBasicItemFragment.geoType) && Intrinsics.m123810e(this.graphic, searchLocationBasicItemFragment.graphic) && Intrinsics.m123810e(this.itemAccessibilityText, searchLocationBasicItemFragment.itemAccessibilityText) && Intrinsics.m123810e(this.analyticsInfo, searchLocationBasicItemFragment.analyticsInfo) && Intrinsics.m123810e(this.impressionAnalytics, searchLocationBasicItemFragment.impressionAnalytics) && Intrinsics.m123810e(this.primaryText, searchLocationBasicItemFragment.primaryText) && Intrinsics.m123810e(this.propertyId, searchLocationBasicItemFragment.propertyId) && Intrinsics.m123810e(this.regionId, searchLocationBasicItemFragment.regionId) && Intrinsics.m123810e(this.locationFullName, searchLocationBasicItemFragment.locationFullName) && Intrinsics.m123810e(this.secondaryText, searchLocationBasicItemFragment.secondaryText) && Intrinsics.m123810e(this.remove, searchLocationBasicItemFragment.remove);
    }

    /* renamed from: f, reason: from getter */
    public final ImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getItemAccessibilityText() {
        return this.itemAccessibilityText;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getLocationFullName() {
        return this.locationFullName;
    }

    public int hashCode() {
        String str = this.airportCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Coordinates coordinates = this.coordinates;
        int iHashCode2 = (iHashCode + (coordinates == null ? 0 : coordinates.hashCode())) * 31;
        String str2 = this.geoType;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Graphic graphic = this.graphic;
        int iHashCode4 = (((iHashCode3 + (graphic == null ? 0 : graphic.hashCode())) * 31) + this.itemAccessibilityText.hashCode()) * 31;
        AnalyticsInfo analyticsInfo = this.analyticsInfo;
        int iHashCode5 = (iHashCode4 + (analyticsInfo == null ? 0 : analyticsInfo.hashCode())) * 31;
        ImpressionAnalytics impressionAnalytics = this.impressionAnalytics;
        int iHashCode6 = (((iHashCode5 + (impressionAnalytics == null ? 0 : impressionAnalytics.hashCode())) * 31) + this.primaryText.hashCode()) * 31;
        String str3 = this.propertyId;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.regionId;
        int iHashCode8 = (((iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.locationFullName.hashCode()) * 31;
        String str5 = this.secondaryText;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Remove remove = this.remove;
        return iHashCode9 + (remove != null ? remove.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getPrimaryText() {
        return this.primaryText;
    }

    /* renamed from: j, reason: from getter */
    public final String getPropertyId() {
        return this.propertyId;
    }

    /* renamed from: k, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    /* renamed from: l, reason: from getter */
    public final Remove getRemove() {
        return this.remove;
    }

    /* renamed from: m, reason: from getter */
    public final String getSecondaryText() {
        return this.secondaryText;
    }

    @NotNull
    public String toString() {
        return "SearchLocationBasicItemFragment(airportCode=" + this.airportCode + ", coordinates=" + this.coordinates + ", geoType=" + this.geoType + ", graphic=" + this.graphic + ", itemAccessibilityText=" + this.itemAccessibilityText + ", analyticsInfo=" + this.analyticsInfo + ", impressionAnalytics=" + this.impressionAnalytics + ", primaryText=" + this.primaryText + ", propertyId=" + this.propertyId + ", regionId=" + this.regionId + ", locationFullName=" + this.locationFullName + ", secondaryText=" + this.secondaryText + ", remove=" + this.remove + ")";
    }
}
