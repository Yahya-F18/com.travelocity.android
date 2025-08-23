package p579rl;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.UiPrimaryButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46510y0;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingSortAndFilters;
import tl.CarAnalytics;
import tl.CarDisclaimerDialog;
import tl.CarMap;
import tl.CarPhrase;
import tl.CarSearchLocations;
import tl.CarShareFeedbackAction;

/* compiled from: CarsSearchQuery.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u001b\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d¨\u0006\u001e"}, m122960d2 = {"Lrl/f;", "Lma/y0;", "Lrl/f$m;", "m", "h", PhoneLaunchActivity.TAG, "i", "w", "r", "k", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "l", "b", "q", "t", "x", "u", "a0", "n", "e", "p", "g", "z", "y", "s", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "o", Defaults.ABLY_VERSION_PARAM, "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rl.f */
/* loaded from: classes14.dex */
public final /* data */ class C65668f implements InterfaceC46510y0<Data> {

    /* compiled from: CarsSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lrl/f$a;", "", "", "__typename", "Ltl/j;", "carAnalytics", "<init>", "(Ljava/lang/String;Ltl/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "get__typename", "b", "Ltl/j;", "()Ltl/j;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.f$a, reason: from toString */
    public static final /* data */ class Analytics1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarAnalytics carAnalytics;

        public Analytics1(@NotNull String __typename, @NotNull CarAnalytics carAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carAnalytics, "carAnalytics");
            this.__typename = __typename;
            this.carAnalytics = carAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarAnalytics getCarAnalytics() {
            return this.carAnalytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Analytics1)) {
                return false;
            }
            Analytics1 analytics1 = (Analytics1) other;
            return Intrinsics.m123810e(this.__typename, analytics1.__typename) && Intrinsics.m123810e(this.carAnalytics, analytics1.carAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics1(__typename=" + this.__typename + ", carAnalytics=" + this.carAnalytics + ")";
        }
    }

    /* compiled from: CarsSearchQuery.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0004\u0012\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR#\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R!\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lrl/f$a0;", "", "", "pageTitle", "", "Lrl/f$n;", "dynamicTitle", "Lrl/f$e;", "carRecommendations", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getPageTitle", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.f$a0, reason: from toString */
    public static final /* data */ class Summary {

        /* renamed from: d */
        public static final int f263362d = 8;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String pageTitle;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<List<DynamicTitle>> dynamicTitle;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<CarRecommendation> carRecommendations;

        /* JADX WARN: Multi-variable type inference failed */
        public Summary(@NotNull String pageTitle, @NotNull List<? extends List<DynamicTitle>> dynamicTitle, List<CarRecommendation> list) {
            Intrinsics.checkNotNullParameter(pageTitle, "pageTitle");
            Intrinsics.checkNotNullParameter(dynamicTitle, "dynamicTitle");
            this.pageTitle = pageTitle;
            this.dynamicTitle = dynamicTitle;
            this.carRecommendations = list;
        }

        /* renamed from: a */
        public final List<CarRecommendation> m205706a() {
            return this.carRecommendations;
        }

        @NotNull
        /* renamed from: b */
        public final List<List<DynamicTitle>> m205707b() {
            return this.dynamicTitle;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Summary)) {
                return false;
            }
            Summary summary = (Summary) other;
            return Intrinsics.m123810e(this.pageTitle, summary.pageTitle) && Intrinsics.m123810e(this.dynamicTitle, summary.dynamicTitle) && Intrinsics.m123810e(this.carRecommendations, summary.carRecommendations);
        }

        public int hashCode() {
            int iHashCode = ((this.pageTitle.hashCode() * 31) + this.dynamicTitle.hashCode()) * 31;
            List<CarRecommendation> list = this.carRecommendations;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        @NotNull
        public String toString() {
            return "Summary(pageTitle=" + this.pageTitle + ", dynamicTitle=" + this.dynamicTitle + ", carRecommendations=" + this.carRecommendations + ")";
        }
    }

    /* compiled from: CarsSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lrl/f$b;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "get__typename", "b", "Lke/l;", "()Lke/l;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.f$b, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public Analytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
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

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, analytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: CarsSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\u001c\u0010\rR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b\u001e\u0010\r¨\u0006 "}, m122960d2 = {"Lrl/f$c;", "", "Lrl/f$l;", "crossIcon", "Lrl/f$b;", "analytics", "", "id", TextNodeElement.JSON_PROPERTY_TEXT, "value", "<init>", "(Lrl/f$l;Lrl/f$b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrl/f$l;", "getCrossIcon", "()Lrl/f$l;", "b", "Lrl/f$b;", "()Lrl/f$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "d", "e", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.f$c, reason: from toString */
    public static final /* data */ class AppliedSortAndFilter {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final CrossIcon crossIcon;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Analytics analytics;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        public AppliedSortAndFilter(@NotNull CrossIcon crossIcon, @NotNull Analytics analytics, @NotNull String id4, @NotNull String text, @NotNull String value) {
            Intrinsics.checkNotNullParameter(crossIcon, "crossIcon");
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(value, "value");
            this.crossIcon = crossIcon;
            this.analytics = analytics;
            this.id = id4;
            this.text = text;
            this.value = value;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Analytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AppliedSortAndFilter)) {
                return false;
            }
            AppliedSortAndFilter appliedSortAndFilter = (AppliedSortAndFilter) other;
            return Intrinsics.m123810e(this.crossIcon, appliedSortAndFilter.crossIcon) && Intrinsics.m123810e(this.analytics, appliedSortAndFilter.analytics) && Intrinsics.m123810e(this.id, appliedSortAndFilter.id) && Intrinsics.m123810e(this.text, appliedSortAndFilter.text) && Intrinsics.m123810e(this.value, appliedSortAndFilter.value);
        }

        public int hashCode() {
            return (((((((this.crossIcon.hashCode() * 31) + this.analytics.hashCode()) * 31) + this.id.hashCode()) * 31) + this.text.hashCode()) * 31) + this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "AppliedSortAndFilter(crossIcon=" + this.crossIcon + ", analytics=" + this.analytics + ", id=" + this.id + ", text=" + this.text + ", value=" + this.value + ")";
        }
    }

    /* compiled from: CarsSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lrl/f$d;", "", "", "Lrl/f$c;", "appliedSortAndFilters", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.f$d, reason: from toString */
    public static final /* data */ class CarAppliedSortAndFilters {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<AppliedSortAndFilter> appliedSortAndFilters;

        public CarAppliedSortAndFilters(@NotNull List<AppliedSortAndFilter> appliedSortAndFilters) {
            Intrinsics.checkNotNullParameter(appliedSortAndFilters, "appliedSortAndFilters");
            this.appliedSortAndFilters = appliedSortAndFilters;
        }

        @NotNull
        /* renamed from: a */
        public final List<AppliedSortAndFilter> m205713a() {
            return this.appliedSortAndFilters;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CarAppliedSortAndFilters) && Intrinsics.m123810e(this.appliedSortAndFilters, ((CarAppliedSortAndFilters) other).appliedSortAndFilters);
        }

        public int hashCode() {
            return this.appliedSortAndFilters.hashCode();
        }

        @NotNull
        public String toString() {
            return "CarAppliedSortAndFilters(appliedSortAndFilters=" + this.appliedSortAndFilters + ")";
        }
    }

    /* compiled from: CarsSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lrl/f$e;", "", "", "__typename", "Ltl/v4;", "carRecommendation", "<init>", "(Ljava/lang/String;Ltl/v4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "get__typename", "b", "Ltl/v4;", "()Ltl/v4;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.f$e, reason: from toString */
    public static final /* data */ class CarRecommendation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final tl.CarRecommendation carRecommendation;

        public CarRecommendation(@NotNull String __typename, @NotNull tl.CarRecommendation carRecommendation) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carRecommendation, "carRecommendation");
            this.__typename = __typename;
            this.carRecommendation = carRecommendation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final tl.CarRecommendation getCarRecommendation() {
            return this.carRecommendation;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CarRecommendation)) {
                return false;
            }
            CarRecommendation carRecommendation = (CarRecommendation) other;
            return Intrinsics.m123810e(this.__typename, carRecommendation.__typename) && Intrinsics.m123810e(this.carRecommendation, carRecommendation.carRecommendation);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carRecommendation.hashCode();
        }

        @NotNull
        public String toString() {
            return "CarRecommendation(__typename=" + this.__typename + ", carRecommendation=" + this.carRecommendation + ")";
        }
    }

    /* compiled from: CarsSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lrl/f$f;", "", "", "__typename", "Ltl/v4;", "carRecommendation", "<init>", "(Ljava/lang/String;Ltl/v4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "get__typename", "b", "Ltl/v4;", "()Ltl/v4;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.f$f, reason: from toString */
    public static final /* data */ class CarRecommendationContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final tl.CarRecommendation carRecommendation;

        public CarRecommendationContent(@NotNull String __typename, @NotNull tl.CarRecommendation carRecommendation) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carRecommendation, "carRecommendation");
            this.__typename = __typename;
            this.carRecommendation = carRecommendation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final tl.CarRecommendation getCarRecommendation() {
            return this.carRecommendation;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CarRecommendationContent)) {
                return false;
            }
            CarRecommendationContent carRecommendationContent = (CarRecommendationContent) other;
            return Intrinsics.m123810e(this.__typename, carRecommendationContent.__typename) && Intrinsics.m123810e(this.carRecommendation, carRecommendationContent.carRecommendation);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carRecommendation.hashCode();
        }

        @NotNull
        public String toString() {
            return "CarRecommendationContent(__typename=" + this.__typename + ", carRecommendation=" + this.carRecommendation + ")";
        }
    }

    /* compiled from: CarsSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lrl/f$g;", "", "", "__typename", "Ltl/f7;", "carSearchLocations", "<init>", "(Ljava/lang/String;Ltl/f7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "get__typename", "b", "Ltl/f7;", "()Ltl/f7;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.f$g, reason: from toString */
    public static final /* data */ class CarRentalLocations {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarSearchLocations carSearchLocations;

        public CarRentalLocations(@NotNull String __typename, @NotNull CarSearchLocations carSearchLocations) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carSearchLocations, "carSearchLocations");
            this.__typename = __typename;
            this.carSearchLocations = carSearchLocations;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarSearchLocations getCarSearchLocations() {
            return this.carSearchLocations;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CarRentalLocations)) {
                return false;
            }
            CarRentalLocations carRentalLocations = (CarRentalLocations) other;
            return Intrinsics.m123810e(this.__typename, carRentalLocations.__typename) && Intrinsics.m123810e(this.carSearchLocations, carRentalLocations.carSearchLocations);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carSearchLocations.hashCode();
        }

        @NotNull
        public String toString() {
            return "CarRentalLocations(__typename=" + this.__typename + ", carSearchLocations=" + this.carSearchLocations + ")";
        }
    }

    /* compiled from: CarsSearchQuery.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lrl/f$h;", "", "", "Lrl/f$f;", "carRecommendationContent", "Lrl/f$i;", "carSearchResults", "Lrl/f$j;", "carsErrorContent", "<init>", "(Ljava/util/List;Lrl/f$i;Lrl/f$j;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Lrl/f$i;", "()Lrl/f$i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lrl/f$j;", "()Lrl/f$j;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.f$h, reason: from toString */
    public static final /* data */ class CarSearchOrRecommendations {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<CarRecommendationContent> carRecommendationContent;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final CarSearchResults carSearchResults;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final CarsErrorContent carsErrorContent;

        public CarSearchOrRecommendations(List<CarRecommendationContent> list, CarSearchResults carSearchResults, CarsErrorContent carsErrorContent) {
            this.carRecommendationContent = list;
            this.carSearchResults = carSearchResults;
            this.carsErrorContent = carsErrorContent;
        }

        /* renamed from: a */
        public final List<CarRecommendationContent> m205717a() {
            return this.carRecommendationContent;
        }

        /* renamed from: b, reason: from getter */
        public final CarSearchResults getCarSearchResults() {
            return this.carSearchResults;
        }

        /* renamed from: c, reason: from getter */
        public final CarsErrorContent getCarsErrorContent() {
            return this.carsErrorContent;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CarSearchOrRecommendations)) {
                return false;
            }
            CarSearchOrRecommendations carSearchOrRecommendations = (CarSearchOrRecommendations) other;
            return Intrinsics.m123810e(this.carRecommendationContent, carSearchOrRecommendations.carRecommendationContent) && Intrinsics.m123810e(this.carSearchResults, carSearchOrRecommendations.carSearchResults) && Intrinsics.m123810e(this.carsErrorContent, carSearchOrRecommendations.carsErrorContent);
        }

        public int hashCode() {
            List<CarRecommendationContent> list = this.carRecommendationContent;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            CarSearchResults carSearchResults = this.carSearchResults;
            int iHashCode2 = (iHashCode + (carSearchResults == null ? 0 : carSearchResults.hashCode())) * 31;
            CarsErrorContent carsErrorContent = this.carsErrorContent;
            return iHashCode2 + (carsErrorContent != null ? carsErrorContent.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CarSearchOrRecommendations(carRecommendationContent=" + this.carRecommendationContent + ", carSearchResults=" + this.carSearchResults + ", carsErrorContent=" + this.carsErrorContent + ")";
        }
    }

    /* compiled from: CarsSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b:\b\u0087\b\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010(\u001a\u00020'HÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010+\u001a\u00020\u00042\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010&R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b:\u0010<\u001a\u0004\b4\u0010=R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b-\u0010@R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b6\u0010A\u001a\u0004\bB\u0010CR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\b>\u0010NR\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b2\u0010O\u001a\u0004\bL\u0010PR\u001f\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\b8\u0010SR\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\b0\u0010VR\u0017\u0010\u001e\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bH\u0010YR\u0019\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\bD\u0010\\R\u0019\u0010\"\u001a\u0004\u0018\u00010!8\u0006¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`¨\u0006a"}, m122960d2 = {"Lrl/f$i;", "", "", "__typename", "", "isCaliforniaUser", "Lrl/f$w;", "saleBannerInfo", "Lrl/f$r;", "map", "Lrl/f$k;", "carsShoppingContext", "Lrl/f$d;", "carAppliedSortAndFilters", "Lrl/f$q;", "makeModelDisclaimer", "Lrl/f$t;", "recommendedSortDisclaimer", "Lrl/f$x;", "shareFeedbackAction", "Lrl/f$u;", "recommendedSortExplanation", "Lrl/f$a0;", OTUXParamsKeys.OT_UX_SUMMARY, "", "Lrl/f$p;", "loyaltyInfo", "Lrl/f$g;", "carRentalLocations", "Lrl/f$z;", "sortAndFilter", "Lrl/f$y;", FlightsConstants.SHOPPING_CONTEXT, "Lrl/f$s;", "multiItemPickUpDropOffMessage", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Lrl/f$w;Lrl/f$r;Lrl/f$k;Lrl/f$d;Lrl/f$q;Lrl/f$t;Lrl/f$x;Lrl/f$u;Lrl/f$a0;Ljava/util/List;Lrl/f$g;Lrl/f$z;Lrl/f$y;Lrl/f$s;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "get__typename", "b", "Ljava/lang/Boolean;", "k", "()Ljava/lang/Boolean;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lrl/f$w;", "g", "()Lrl/f$w;", "d", "Lrl/f$r;", "e", "()Lrl/f$r;", "Lrl/f$k;", "()Lrl/f$k;", PhoneLaunchActivity.TAG, "Lrl/f$d;", "()Lrl/f$d;", "Lrl/f$q;", "getMakeModelDisclaimer", "()Lrl/f$q;", "h", "Lrl/f$t;", "getRecommendedSortDisclaimer", "()Lrl/f$t;", "i", "Lrl/f$x;", "getShareFeedbackAction", "()Lrl/f$x;", "j", "Lrl/f$u;", "()Lrl/f$u;", "Lrl/f$a0;", "()Lrl/f$a0;", "l", "Ljava/util/List;", "()Ljava/util/List;", "m", "Lrl/f$g;", "()Lrl/f$g;", "n", "Lrl/f$z;", "()Lrl/f$z;", "o", "Lrl/f$y;", "()Lrl/f$y;", "p", "Lrl/f$s;", "getMultiItemPickUpDropOffMessage", "()Lrl/f$s;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.f$i, reason: from toString */
    public static final /* data */ class CarSearchResults {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Boolean isCaliforniaUser;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final SaleBannerInfo saleBannerInfo;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Map map;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarsShoppingContext carsShoppingContext;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarAppliedSortAndFilters carAppliedSortAndFilters;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final MakeModelDisclaimer makeModelDisclaimer;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final RecommendedSortDisclaimer recommendedSortDisclaimer;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final ShareFeedbackAction shareFeedbackAction;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        @NotNull
        public final RecommendedSortExplanation recommendedSortExplanation;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        @NotNull
        public final Summary summary;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        public final List<LoyaltyInfo> loyaltyInfo;

        /* renamed from: m, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarRentalLocations carRentalLocations;

        /* renamed from: n, reason: from kotlin metadata and from toString */
        @NotNull
        public final SortAndFilter sortAndFilter;

        /* renamed from: o, reason: from kotlin metadata and from toString */
        public final ShoppingContext shoppingContext;

        /* renamed from: p, reason: from kotlin metadata and from toString */
        public final MultiItemPickUpDropOffMessage multiItemPickUpDropOffMessage;

        public CarSearchResults(@NotNull String __typename, Boolean bool, @NotNull SaleBannerInfo saleBannerInfo, Map map, @NotNull CarsShoppingContext carsShoppingContext, @NotNull CarAppliedSortAndFilters carAppliedSortAndFilters, @NotNull MakeModelDisclaimer makeModelDisclaimer, RecommendedSortDisclaimer recommendedSortDisclaimer, ShareFeedbackAction shareFeedbackAction, @NotNull RecommendedSortExplanation recommendedSortExplanation, @NotNull Summary summary, List<LoyaltyInfo> list, @NotNull CarRentalLocations carRentalLocations, @NotNull SortAndFilter sortAndFilter, ShoppingContext shoppingContext, MultiItemPickUpDropOffMessage multiItemPickUpDropOffMessage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(saleBannerInfo, "saleBannerInfo");
            Intrinsics.checkNotNullParameter(carsShoppingContext, "carsShoppingContext");
            Intrinsics.checkNotNullParameter(carAppliedSortAndFilters, "carAppliedSortAndFilters");
            Intrinsics.checkNotNullParameter(makeModelDisclaimer, "makeModelDisclaimer");
            Intrinsics.checkNotNullParameter(recommendedSortExplanation, "recommendedSortExplanation");
            Intrinsics.checkNotNullParameter(summary, "summary");
            Intrinsics.checkNotNullParameter(carRentalLocations, "carRentalLocations");
            Intrinsics.checkNotNullParameter(sortAndFilter, "sortAndFilter");
            this.__typename = __typename;
            this.isCaliforniaUser = bool;
            this.saleBannerInfo = saleBannerInfo;
            this.map = map;
            this.carsShoppingContext = carsShoppingContext;
            this.carAppliedSortAndFilters = carAppliedSortAndFilters;
            this.makeModelDisclaimer = makeModelDisclaimer;
            this.recommendedSortDisclaimer = recommendedSortDisclaimer;
            this.shareFeedbackAction = shareFeedbackAction;
            this.recommendedSortExplanation = recommendedSortExplanation;
            this.summary = summary;
            this.loyaltyInfo = list;
            this.carRentalLocations = carRentalLocations;
            this.sortAndFilter = sortAndFilter;
            this.shoppingContext = shoppingContext;
            this.multiItemPickUpDropOffMessage = multiItemPickUpDropOffMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarAppliedSortAndFilters getCarAppliedSortAndFilters() {
            return this.carAppliedSortAndFilters;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final CarRentalLocations getCarRentalLocations() {
            return this.carRentalLocations;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final CarsShoppingContext getCarsShoppingContext() {
            return this.carsShoppingContext;
        }

        /* renamed from: d */
        public final List<LoyaltyInfo> m205723d() {
            return this.loyaltyInfo;
        }

        /* renamed from: e, reason: from getter */
        public final Map getMap() {
            return this.map;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CarSearchResults)) {
                return false;
            }
            CarSearchResults carSearchResults = (CarSearchResults) other;
            return Intrinsics.m123810e(this.__typename, carSearchResults.__typename) && Intrinsics.m123810e(this.isCaliforniaUser, carSearchResults.isCaliforniaUser) && Intrinsics.m123810e(this.saleBannerInfo, carSearchResults.saleBannerInfo) && Intrinsics.m123810e(this.map, carSearchResults.map) && Intrinsics.m123810e(this.carsShoppingContext, carSearchResults.carsShoppingContext) && Intrinsics.m123810e(this.carAppliedSortAndFilters, carSearchResults.carAppliedSortAndFilters) && Intrinsics.m123810e(this.makeModelDisclaimer, carSearchResults.makeModelDisclaimer) && Intrinsics.m123810e(this.recommendedSortDisclaimer, carSearchResults.recommendedSortDisclaimer) && Intrinsics.m123810e(this.shareFeedbackAction, carSearchResults.shareFeedbackAction) && Intrinsics.m123810e(this.recommendedSortExplanation, carSearchResults.recommendedSortExplanation) && Intrinsics.m123810e(this.summary, carSearchResults.summary) && Intrinsics.m123810e(this.loyaltyInfo, carSearchResults.loyaltyInfo) && Intrinsics.m123810e(this.carRentalLocations, carSearchResults.carRentalLocations) && Intrinsics.m123810e(this.sortAndFilter, carSearchResults.sortAndFilter) && Intrinsics.m123810e(this.shoppingContext, carSearchResults.shoppingContext) && Intrinsics.m123810e(this.multiItemPickUpDropOffMessage, carSearchResults.multiItemPickUpDropOffMessage);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final RecommendedSortExplanation getRecommendedSortExplanation() {
            return this.recommendedSortExplanation;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final SaleBannerInfo getSaleBannerInfo() {
            return this.saleBannerInfo;
        }

        /* renamed from: h, reason: from getter */
        public final ShoppingContext getShoppingContext() {
            return this.shoppingContext;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            Boolean bool = this.isCaliforniaUser;
            int iHashCode2 = (((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + this.saleBannerInfo.hashCode()) * 31;
            Map map = this.map;
            int iHashCode3 = (((((((iHashCode2 + (map == null ? 0 : map.hashCode())) * 31) + this.carsShoppingContext.hashCode()) * 31) + this.carAppliedSortAndFilters.hashCode()) * 31) + this.makeModelDisclaimer.hashCode()) * 31;
            RecommendedSortDisclaimer recommendedSortDisclaimer = this.recommendedSortDisclaimer;
            int iHashCode4 = (iHashCode3 + (recommendedSortDisclaimer == null ? 0 : recommendedSortDisclaimer.hashCode())) * 31;
            ShareFeedbackAction shareFeedbackAction = this.shareFeedbackAction;
            int iHashCode5 = (((((iHashCode4 + (shareFeedbackAction == null ? 0 : shareFeedbackAction.hashCode())) * 31) + this.recommendedSortExplanation.hashCode()) * 31) + this.summary.hashCode()) * 31;
            List<LoyaltyInfo> list = this.loyaltyInfo;
            int iHashCode6 = (((((iHashCode5 + (list == null ? 0 : list.hashCode())) * 31) + this.carRentalLocations.hashCode()) * 31) + this.sortAndFilter.hashCode()) * 31;
            ShoppingContext shoppingContext = this.shoppingContext;
            int iHashCode7 = (iHashCode6 + (shoppingContext == null ? 0 : shoppingContext.hashCode())) * 31;
            MultiItemPickUpDropOffMessage multiItemPickUpDropOffMessage = this.multiItemPickUpDropOffMessage;
            return iHashCode7 + (multiItemPickUpDropOffMessage != null ? multiItemPickUpDropOffMessage.hashCode() : 0);
        }

        @NotNull
        /* renamed from: i, reason: from getter */
        public final SortAndFilter getSortAndFilter() {
            return this.sortAndFilter;
        }

        @NotNull
        /* renamed from: j, reason: from getter */
        public final Summary getSummary() {
            return this.summary;
        }

        /* renamed from: k, reason: from getter */
        public final Boolean getIsCaliforniaUser() {
            return this.isCaliforniaUser;
        }

        @NotNull
        public String toString() {
            return "CarSearchResults(__typename=" + this.__typename + ", isCaliforniaUser=" + this.isCaliforniaUser + ", saleBannerInfo=" + this.saleBannerInfo + ", map=" + this.map + ", carsShoppingContext=" + this.carsShoppingContext + ", carAppliedSortAndFilters=" + this.carAppliedSortAndFilters + ", makeModelDisclaimer=" + this.makeModelDisclaimer + ", recommendedSortDisclaimer=" + this.recommendedSortDisclaimer + ", shareFeedbackAction=" + this.shareFeedbackAction + ", recommendedSortExplanation=" + this.recommendedSortExplanation + ", summary=" + this.summary + ", loyaltyInfo=" + this.loyaltyInfo + ", carRentalLocations=" + this.carRentalLocations + ", sortAndFilter=" + this.sortAndFilter + ", shoppingContext=" + this.shoppingContext + ", multiItemPickUpDropOffMessage=" + this.multiItemPickUpDropOffMessage + ")";
        }
    }

    /* compiled from: CarsSearchQuery.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u001c\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\u000fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010!R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\"\u001a\u0004\b\u001f\u0010#¨\u0006$"}, m122960d2 = {"Lrl/f$j;", "", "Lrl/f$a;", "analytics", "", "errorEventName", "heading", "subText", "Lrl/f$o;", IconElement.JSON_PROPERTY_ICON, "Lrl/f$v;", "resetButtonAction", "<init>", "(Lrl/f$a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lrl/f$o;Lrl/f$v;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrl/f$a;", "()Lrl/f$a;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", PhoneLaunchActivity.TAG, "e", "Lrl/f$o;", "()Lrl/f$o;", "Lrl/f$v;", "()Lrl/f$v;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.f$j, reason: from toString */
    public static final /* data */ class CarsErrorContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Analytics1 analytics;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String errorEventName;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String heading;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String subText;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final Icon icon;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final ResetButtonAction resetButtonAction;

        public CarsErrorContent(@NotNull Analytics1 analytics, String str, @NotNull String heading, @NotNull String subText, Icon icon, ResetButtonAction resetButtonAction) {
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            Intrinsics.checkNotNullParameter(heading, "heading");
            Intrinsics.checkNotNullParameter(subText, "subText");
            this.analytics = analytics;
            this.errorEventName = str;
            this.heading = heading;
            this.subText = subText;
            this.icon = icon;
            this.resetButtonAction = resetButtonAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Analytics1 getAnalytics() {
            return this.analytics;
        }

        /* renamed from: b, reason: from getter */
        public final String getErrorEventName() {
            return this.errorEventName;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        /* renamed from: d, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        /* renamed from: e, reason: from getter */
        public final ResetButtonAction getResetButtonAction() {
            return this.resetButtonAction;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CarsErrorContent)) {
                return false;
            }
            CarsErrorContent carsErrorContent = (CarsErrorContent) other;
            return Intrinsics.m123810e(this.analytics, carsErrorContent.analytics) && Intrinsics.m123810e(this.errorEventName, carsErrorContent.errorEventName) && Intrinsics.m123810e(this.heading, carsErrorContent.heading) && Intrinsics.m123810e(this.subText, carsErrorContent.subText) && Intrinsics.m123810e(this.icon, carsErrorContent.icon) && Intrinsics.m123810e(this.resetButtonAction, carsErrorContent.resetButtonAction);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String getSubText() {
            return this.subText;
        }

        public int hashCode() {
            int iHashCode = this.analytics.hashCode() * 31;
            String str = this.errorEventName;
            int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.heading.hashCode()) * 31) + this.subText.hashCode()) * 31;
            Icon icon = this.icon;
            int iHashCode3 = (iHashCode2 + (icon == null ? 0 : icon.hashCode())) * 31;
            ResetButtonAction resetButtonAction = this.resetButtonAction;
            return iHashCode3 + (resetButtonAction != null ? resetButtonAction.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CarsErrorContent(analytics=" + this.analytics + ", errorEventName=" + this.errorEventName + ", heading=" + this.heading + ", subText=" + this.subText + ", icon=" + this.icon + ", resetButtonAction=" + this.resetButtonAction + ")";
        }
    }

    /* compiled from: CarsSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lrl/f$k;", "", "", "searchId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.f$k, reason: from toString */
    public static final /* data */ class CarsShoppingContext {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String searchId;

        public CarsShoppingContext(String str) {
            this.searchId = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getSearchId() {
            return this.searchId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CarsShoppingContext) && Intrinsics.m123810e(this.searchId, ((CarsShoppingContext) other).searchId);
        }

        public int hashCode() {
            String str = this.searchId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "CarsShoppingContext(searchId=" + this.searchId + ")";
        }
    }

    /* compiled from: CarsSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lrl/f$l;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "get__typename", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "getIcon", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.f$l, reason: from toString */
    public static final /* data */ class CrossIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public CrossIcon(@NotNull String __typename, @NotNull com.bex.graphqlmodels.egds.fragment.Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CrossIcon)) {
                return false;
            }
            CrossIcon crossIcon = (CrossIcon) other;
            return Intrinsics.m123810e(this.__typename, crossIcon.__typename) && Intrinsics.m123810e(this.icon, crossIcon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "CrossIcon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: CarsSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lrl/f$m;", "Lma/y0$a;", "Lrl/f$h;", "carSearchOrRecommendations", "<init>", "(Lrl/f$h;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lrl/f$h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lrl/f$h;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.f$m, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarSearchOrRecommendations carSearchOrRecommendations;

        public Data(@NotNull CarSearchOrRecommendations carSearchOrRecommendations) {
            Intrinsics.checkNotNullParameter(carSearchOrRecommendations, "carSearchOrRecommendations");
            this.carSearchOrRecommendations = carSearchOrRecommendations;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarSearchOrRecommendations getCarSearchOrRecommendations() {
            return this.carSearchOrRecommendations;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.carSearchOrRecommendations, ((Data) other).carSearchOrRecommendations);
        }

        public int hashCode() {
            return this.carSearchOrRecommendations.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(carSearchOrRecommendations=" + this.carSearchOrRecommendations + ")";
        }
    }

    /* compiled from: CarsSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lrl/f$n;", "", "", "__typename", "Ltl/y3;", "carPhrase", "<init>", "(Ljava/lang/String;Ltl/y3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "get__typename", "b", "Ltl/y3;", "()Ltl/y3;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.f$n, reason: from toString */
    public static final /* data */ class DynamicTitle {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarPhrase carPhrase;

        public DynamicTitle(@NotNull String __typename, @NotNull CarPhrase carPhrase) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carPhrase, "carPhrase");
            this.__typename = __typename;
            this.carPhrase = carPhrase;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarPhrase getCarPhrase() {
            return this.carPhrase;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DynamicTitle)) {
                return false;
            }
            DynamicTitle dynamicTitle = (DynamicTitle) other;
            return Intrinsics.m123810e(this.__typename, dynamicTitle.__typename) && Intrinsics.m123810e(this.carPhrase, dynamicTitle.carPhrase);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carPhrase.hashCode();
        }

        @NotNull
        public String toString() {
            return "DynamicTitle(__typename=" + this.__typename + ", carPhrase=" + this.carPhrase + ")";
        }
    }

    /* compiled from: CarsSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lrl/f$o;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "get__typename", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.f$o, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public Icon(@NotNull String __typename, @NotNull com.bex.graphqlmodels.egds.fragment.Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final com.bex.graphqlmodels.egds.fragment.Icon getIcon() {
            return this.icon;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.m123810e(this.__typename, icon.__typename) && Intrinsics.m123810e(this.icon, icon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: CarsSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lrl/f$p;", "", "", "__typename", "Ltl/y3;", "carPhrase", "<init>", "(Ljava/lang/String;Ltl/y3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "get__typename", "b", "Ltl/y3;", "()Ltl/y3;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.f$p, reason: from toString */
    public static final /* data */ class LoyaltyInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarPhrase carPhrase;

        public LoyaltyInfo(@NotNull String __typename, @NotNull CarPhrase carPhrase) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carPhrase, "carPhrase");
            this.__typename = __typename;
            this.carPhrase = carPhrase;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarPhrase getCarPhrase() {
            return this.carPhrase;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoyaltyInfo)) {
                return false;
            }
            LoyaltyInfo loyaltyInfo = (LoyaltyInfo) other;
            return Intrinsics.m123810e(this.__typename, loyaltyInfo.__typename) && Intrinsics.m123810e(this.carPhrase, loyaltyInfo.carPhrase);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carPhrase.hashCode();
        }

        @NotNull
        public String toString() {
            return "LoyaltyInfo(__typename=" + this.__typename + ", carPhrase=" + this.carPhrase + ")";
        }
    }

    /* compiled from: CarsSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lrl/f$q;", "", "", "__typename", "Ltl/y3;", "carPhrase", "<init>", "(Ljava/lang/String;Ltl/y3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "get__typename", "b", "Ltl/y3;", "getCarPhrase", "()Ltl/y3;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.f$q, reason: from toString */
    public static final /* data */ class MakeModelDisclaimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarPhrase carPhrase;

        public MakeModelDisclaimer(@NotNull String __typename, @NotNull CarPhrase carPhrase) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carPhrase, "carPhrase");
            this.__typename = __typename;
            this.carPhrase = carPhrase;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MakeModelDisclaimer)) {
                return false;
            }
            MakeModelDisclaimer makeModelDisclaimer = (MakeModelDisclaimer) other;
            return Intrinsics.m123810e(this.__typename, makeModelDisclaimer.__typename) && Intrinsics.m123810e(this.carPhrase, makeModelDisclaimer.carPhrase);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carPhrase.hashCode();
        }

        @NotNull
        public String toString() {
            return "MakeModelDisclaimer(__typename=" + this.__typename + ", carPhrase=" + this.carPhrase + ")";
        }
    }

    /* compiled from: CarsSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lrl/f$r;", "", "", "__typename", "Ltl/n1;", "carMap", "<init>", "(Ljava/lang/String;Ltl/n1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "get__typename", "b", "Ltl/n1;", "()Ltl/n1;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.f$r, reason: from toString */
    public static final /* data */ class Map {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarMap carMap;

        public Map(@NotNull String __typename, @NotNull CarMap carMap) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carMap, "carMap");
            this.__typename = __typename;
            this.carMap = carMap;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarMap getCarMap() {
            return this.carMap;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Map)) {
                return false;
            }
            Map map = (Map) other;
            return Intrinsics.m123810e(this.__typename, map.__typename) && Intrinsics.m123810e(this.carMap, map.carMap);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carMap.hashCode();
        }

        @NotNull
        public String toString() {
            return "Map(__typename=" + this.__typename + ", carMap=" + this.carMap + ")";
        }
    }

    /* compiled from: CarsSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lrl/f$s;", "", "", "__typename", "Ltl/z8;", "multiItemPickUpDropOffMessage", "<init>", "(Ljava/lang/String;Ltl/z8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "get__typename", "b", "Ltl/z8;", "getMultiItemPickUpDropOffMessage", "()Ltl/z8;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.f$s, reason: from toString */
    public static final /* data */ class MultiItemPickUpDropOffMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final tl.MultiItemPickUpDropOffMessage multiItemPickUpDropOffMessage;

        public MultiItemPickUpDropOffMessage(@NotNull String __typename, @NotNull tl.MultiItemPickUpDropOffMessage multiItemPickUpDropOffMessage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(multiItemPickUpDropOffMessage, "multiItemPickUpDropOffMessage");
            this.__typename = __typename;
            this.multiItemPickUpDropOffMessage = multiItemPickUpDropOffMessage;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MultiItemPickUpDropOffMessage)) {
                return false;
            }
            MultiItemPickUpDropOffMessage multiItemPickUpDropOffMessage = (MultiItemPickUpDropOffMessage) other;
            return Intrinsics.m123810e(this.__typename, multiItemPickUpDropOffMessage.__typename) && Intrinsics.m123810e(this.multiItemPickUpDropOffMessage, multiItemPickUpDropOffMessage.multiItemPickUpDropOffMessage);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.multiItemPickUpDropOffMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "MultiItemPickUpDropOffMessage(__typename=" + this.__typename + ", multiItemPickUpDropOffMessage=" + this.multiItemPickUpDropOffMessage + ")";
        }
    }

    /* compiled from: CarsSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lrl/f$t;", "", "", "__typename", "Ltl/y3;", "carPhrase", "<init>", "(Ljava/lang/String;Ltl/y3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "get__typename", "b", "Ltl/y3;", "()Ltl/y3;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.f$t, reason: from toString */
    public static final /* data */ class RecommendedSortDisclaimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarPhrase carPhrase;

        public RecommendedSortDisclaimer(@NotNull String __typename, @NotNull CarPhrase carPhrase) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carPhrase, "carPhrase");
            this.__typename = __typename;
            this.carPhrase = carPhrase;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarPhrase getCarPhrase() {
            return this.carPhrase;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RecommendedSortDisclaimer)) {
                return false;
            }
            RecommendedSortDisclaimer recommendedSortDisclaimer = (RecommendedSortDisclaimer) other;
            return Intrinsics.m123810e(this.__typename, recommendedSortDisclaimer.__typename) && Intrinsics.m123810e(this.carPhrase, recommendedSortDisclaimer.carPhrase);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carPhrase.hashCode();
        }

        @NotNull
        public String toString() {
            return "RecommendedSortDisclaimer(__typename=" + this.__typename + ", carPhrase=" + this.carPhrase + ")";
        }
    }

    /* compiled from: CarsSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lrl/f$u;", "", "", "__typename", "Ltl/j1;", "carDisclaimerDialog", "<init>", "(Ljava/lang/String;Ltl/j1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "get__typename", "b", "Ltl/j1;", "()Ltl/j1;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.f$u, reason: from toString */
    public static final /* data */ class RecommendedSortExplanation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarDisclaimerDialog carDisclaimerDialog;

        public RecommendedSortExplanation(@NotNull String __typename, @NotNull CarDisclaimerDialog carDisclaimerDialog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carDisclaimerDialog, "carDisclaimerDialog");
            this.__typename = __typename;
            this.carDisclaimerDialog = carDisclaimerDialog;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarDisclaimerDialog getCarDisclaimerDialog() {
            return this.carDisclaimerDialog;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RecommendedSortExplanation)) {
                return false;
            }
            RecommendedSortExplanation recommendedSortExplanation = (RecommendedSortExplanation) other;
            return Intrinsics.m123810e(this.__typename, recommendedSortExplanation.__typename) && Intrinsics.m123810e(this.carDisclaimerDialog, recommendedSortExplanation.carDisclaimerDialog);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carDisclaimerDialog.hashCode();
        }

        @NotNull
        public String toString() {
            return "RecommendedSortExplanation(__typename=" + this.__typename + ", carDisclaimerDialog=" + this.carDisclaimerDialog + ")";
        }
    }

    /* compiled from: CarsSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lrl/f$v;", "", "", "__typename", "Lke/w3;", "uiPrimaryButton", "<init>", "(Ljava/lang/String;Lke/w3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "get__typename", "b", "Lke/w3;", "()Lke/w3;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.f$v, reason: from toString */
    public static final /* data */ class ResetButtonAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UiPrimaryButton uiPrimaryButton;

        public ResetButtonAction(@NotNull String __typename, @NotNull UiPrimaryButton uiPrimaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uiPrimaryButton, "uiPrimaryButton");
            this.__typename = __typename;
            this.uiPrimaryButton = uiPrimaryButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UiPrimaryButton getUiPrimaryButton() {
            return this.uiPrimaryButton;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ResetButtonAction)) {
                return false;
            }
            ResetButtonAction resetButtonAction = (ResetButtonAction) other;
            return Intrinsics.m123810e(this.__typename, resetButtonAction.__typename) && Intrinsics.m123810e(this.uiPrimaryButton, resetButtonAction.uiPrimaryButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uiPrimaryButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "ResetButtonAction(__typename=" + this.__typename + ", uiPrimaryButton=" + this.uiPrimaryButton + ")";
        }
    }

    /* compiled from: CarsSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lrl/f$w;", "", "", "isSaleBannerApplicableForGuestUser", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.f$w, reason: from toString */
    public static final /* data */ class SaleBannerInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean isSaleBannerApplicableForGuestUser;

        public SaleBannerInfo(boolean z14) {
            this.isSaleBannerApplicableForGuestUser = z14;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getIsSaleBannerApplicableForGuestUser() {
            return this.isSaleBannerApplicableForGuestUser;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SaleBannerInfo) && this.isSaleBannerApplicableForGuestUser == ((SaleBannerInfo) other).isSaleBannerApplicableForGuestUser;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isSaleBannerApplicableForGuestUser);
        }

        @NotNull
        public String toString() {
            return "SaleBannerInfo(isSaleBannerApplicableForGuestUser=" + this.isSaleBannerApplicableForGuestUser + ")";
        }
    }

    /* compiled from: CarsSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lrl/f$x;", "", "", "__typename", "Ltl/j7;", "carShareFeedbackAction", "<init>", "(Ljava/lang/String;Ltl/j7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "get__typename", "b", "Ltl/j7;", "()Ltl/j7;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.f$x, reason: from toString */
    public static final /* data */ class ShareFeedbackAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarShareFeedbackAction carShareFeedbackAction;

        public ShareFeedbackAction(@NotNull String __typename, @NotNull CarShareFeedbackAction carShareFeedbackAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carShareFeedbackAction, "carShareFeedbackAction");
            this.__typename = __typename;
            this.carShareFeedbackAction = carShareFeedbackAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarShareFeedbackAction getCarShareFeedbackAction() {
            return this.carShareFeedbackAction;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShareFeedbackAction)) {
                return false;
            }
            ShareFeedbackAction shareFeedbackAction = (ShareFeedbackAction) other;
            return Intrinsics.m123810e(this.__typename, shareFeedbackAction.__typename) && Intrinsics.m123810e(this.carShareFeedbackAction, shareFeedbackAction.carShareFeedbackAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carShareFeedbackAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShareFeedbackAction(__typename=" + this.__typename + ", carShareFeedbackAction=" + this.carShareFeedbackAction + ")";
        }
    }

    /* compiled from: CarsSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lrl/f$y;", "", "", "__typename", "Lzj/w4;", FlightsConstants.SHOPPING_CONTEXT, "<init>", "(Ljava/lang/String;Lzj/w4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "get__typename", "b", "Lzj/w4;", "()Lzj/w4;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.f$y, reason: from toString */
    public static final /* data */ class ShoppingContext {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p813zj.ShoppingContext shoppingContext;

        public ShoppingContext(@NotNull String __typename, @NotNull p813zj.ShoppingContext shoppingContext) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
            this.__typename = __typename;
            this.shoppingContext = shoppingContext;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p813zj.ShoppingContext getShoppingContext() {
            return this.shoppingContext;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShoppingContext)) {
                return false;
            }
            ShoppingContext shoppingContext = (ShoppingContext) other;
            return Intrinsics.m123810e(this.__typename, shoppingContext.__typename) && Intrinsics.m123810e(this.shoppingContext, shoppingContext.shoppingContext);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingContext.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShoppingContext(__typename=" + this.__typename + ", shoppingContext=" + this.shoppingContext + ")";
        }
    }

    /* compiled from: CarsSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lrl/f$z;", "", "", "__typename", "Lzj/cb;", "shoppingSortAndFilters", "<init>", "(Ljava/lang/String;Lzj/cb;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "get__typename", "b", "Lzj/cb;", "()Lzj/cb;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.f$z, reason: from toString */
    public static final /* data */ class SortAndFilter {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingSortAndFilters shoppingSortAndFilters;

        public SortAndFilter(@NotNull String __typename, @NotNull ShoppingSortAndFilters shoppingSortAndFilters) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingSortAndFilters, "shoppingSortAndFilters");
            this.__typename = __typename;
            this.shoppingSortAndFilters = shoppingSortAndFilters;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingSortAndFilters getShoppingSortAndFilters() {
            return this.shoppingSortAndFilters;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SortAndFilter)) {
                return false;
            }
            SortAndFilter sortAndFilter = (SortAndFilter) other;
            return Intrinsics.m123810e(this.__typename, sortAndFilter.__typename) && Intrinsics.m123810e(this.shoppingSortAndFilters, sortAndFilter.shoppingSortAndFilters);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingSortAndFilters.hashCode();
        }

        @NotNull
        public String toString() {
            return "SortAndFilter(__typename=" + this.__typename + ", shoppingSortAndFilters=" + this.shoppingSortAndFilters + ")";
        }
    }
}
