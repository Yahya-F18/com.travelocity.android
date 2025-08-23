package p183dn;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BestTimeToGoMonthlyHistoricalForecast.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001:\u0004\u0017\u001e\u0015\u001bB%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Ldn/q;", "Lma/m0;", "Ldn/q$c;", "monthsForecast", "", "description", "", "Ldn/q$a;", "actions", "<init>", "(Ldn/q$c;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ldn/q$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ldn/q$c;", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dn.q, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class BestTimeToGoMonthlyHistoricalForecast implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final MonthsForecast monthsForecast;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String description;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Action> actions;

    /* compiled from: BestTimeToGoMonthlyHistoricalForecast.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldn/q$a;", "", "", "__typename", "Ldn/a;", "bestTimeToGoMessagingCard", "<init>", "(Ljava/lang/String;Ldn/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldn/a;", "()Ldn/a;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dn.q$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BestTimeToGoMessagingCard bestTimeToGoMessagingCard;

        public Action(@NotNull String __typename, @NotNull BestTimeToGoMessagingCard bestTimeToGoMessagingCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bestTimeToGoMessagingCard, "bestTimeToGoMessagingCard");
            this.__typename = __typename;
            this.bestTimeToGoMessagingCard = bestTimeToGoMessagingCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BestTimeToGoMessagingCard getBestTimeToGoMessagingCard() {
            return this.bestTimeToGoMessagingCard;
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
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.bestTimeToGoMessagingCard, action.bestTimeToGoMessagingCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bestTimeToGoMessagingCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", bestTimeToGoMessagingCard=" + this.bestTimeToGoMessagingCard + ")";
        }
    }

    /* compiled from: BestTimeToGoMonthlyHistoricalForecast.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldn/q$b;", "", "", "__typename", "Ldn/w;", "bestTimeToGoMonthlyHotelPricingCard", "<init>", "(Ljava/lang/String;Ldn/w;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldn/w;", "()Ldn/w;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dn.q$b, reason: from toString */
    public static final /* data */ class MonthlyHotelCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BestTimeToGoMonthlyHotelPricingCard bestTimeToGoMonthlyHotelPricingCard;

        public MonthlyHotelCard(@NotNull String __typename, @NotNull BestTimeToGoMonthlyHotelPricingCard bestTimeToGoMonthlyHotelPricingCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bestTimeToGoMonthlyHotelPricingCard, "bestTimeToGoMonthlyHotelPricingCard");
            this.__typename = __typename;
            this.bestTimeToGoMonthlyHotelPricingCard = bestTimeToGoMonthlyHotelPricingCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BestTimeToGoMonthlyHotelPricingCard getBestTimeToGoMonthlyHotelPricingCard() {
            return this.bestTimeToGoMonthlyHotelPricingCard;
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
            if (!(other instanceof MonthlyHotelCard)) {
                return false;
            }
            MonthlyHotelCard monthlyHotelCard = (MonthlyHotelCard) other;
            return Intrinsics.m123810e(this.__typename, monthlyHotelCard.__typename) && Intrinsics.m123810e(this.bestTimeToGoMonthlyHotelPricingCard, monthlyHotelCard.bestTimeToGoMonthlyHotelPricingCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bestTimeToGoMonthlyHotelPricingCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "MonthlyHotelCard(__typename=" + this.__typename + ", bestTimeToGoMonthlyHotelPricingCard=" + this.bestTimeToGoMonthlyHotelPricingCard + ")";
        }
    }

    /* compiled from: BestTimeToGoMonthlyHistoricalForecast.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0011R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001d\u001a\u0004\b\u001b\u0010\u001eR\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0018\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Ldn/q$c;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "", "overallMaxTemperature", "overallMinTemperature", "", "Ldn/q$d;", "monthsTabs", "Ldn/q$b;", "monthlyHotelCards", "<init>", "(Ljava/lang/String;IILjava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "I", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Ljava/util/List;", "()Ljava/util/List;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dn.q$c, reason: from toString */
    public static final /* data */ class MonthsForecast {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int overallMaxTemperature;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int overallMinTemperature;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<MonthsTab> monthsTabs;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final List<MonthlyHotelCard> monthlyHotelCards;

        public MonthsForecast(String str, int i14, int i15, @NotNull List<MonthsTab> monthsTabs, List<MonthlyHotelCard> list) {
            Intrinsics.checkNotNullParameter(monthsTabs, "monthsTabs");
            this.accessibility = str;
            this.overallMaxTemperature = i14;
            this.overallMinTemperature = i15;
            this.monthsTabs = monthsTabs;
            this.monthlyHotelCards = list;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        /* renamed from: b */
        public final List<MonthlyHotelCard> m66358b() {
            return this.monthlyHotelCards;
        }

        @NotNull
        /* renamed from: c */
        public final List<MonthsTab> m66359c() {
            return this.monthsTabs;
        }

        /* renamed from: d, reason: from getter */
        public final int getOverallMaxTemperature() {
            return this.overallMaxTemperature;
        }

        /* renamed from: e, reason: from getter */
        public final int getOverallMinTemperature() {
            return this.overallMinTemperature;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MonthsForecast)) {
                return false;
            }
            MonthsForecast monthsForecast = (MonthsForecast) other;
            return Intrinsics.m123810e(this.accessibility, monthsForecast.accessibility) && this.overallMaxTemperature == monthsForecast.overallMaxTemperature && this.overallMinTemperature == monthsForecast.overallMinTemperature && Intrinsics.m123810e(this.monthsTabs, monthsForecast.monthsTabs) && Intrinsics.m123810e(this.monthlyHotelCards, monthsForecast.monthlyHotelCards);
        }

        public int hashCode() {
            String str = this.accessibility;
            int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.overallMaxTemperature)) * 31) + Integer.hashCode(this.overallMinTemperature)) * 31) + this.monthsTabs.hashCode()) * 31;
            List<MonthlyHotelCard> list = this.monthlyHotelCards;
            return iHashCode + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MonthsForecast(accessibility=" + this.accessibility + ", overallMaxTemperature=" + this.overallMaxTemperature + ", overallMinTemperature=" + this.overallMinTemperature + ", monthsTabs=" + this.monthsTabs + ", monthlyHotelCards=" + this.monthlyHotelCards + ")";
        }
    }

    /* compiled from: BestTimeToGoMonthlyHistoricalForecast.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldn/q$d;", "", "", "__typename", "Ldn/i;", "bestTimeToGoMonthForecastTab", "<init>", "(Ljava/lang/String;Ldn/i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldn/i;", "()Ldn/i;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dn.q$d, reason: from toString */
    public static final /* data */ class MonthsTab {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BestTimeToGoMonthForecastTab bestTimeToGoMonthForecastTab;

        public MonthsTab(@NotNull String __typename, @NotNull BestTimeToGoMonthForecastTab bestTimeToGoMonthForecastTab) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bestTimeToGoMonthForecastTab, "bestTimeToGoMonthForecastTab");
            this.__typename = __typename;
            this.bestTimeToGoMonthForecastTab = bestTimeToGoMonthForecastTab;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BestTimeToGoMonthForecastTab getBestTimeToGoMonthForecastTab() {
            return this.bestTimeToGoMonthForecastTab;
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
            if (!(other instanceof MonthsTab)) {
                return false;
            }
            MonthsTab monthsTab = (MonthsTab) other;
            return Intrinsics.m123810e(this.__typename, monthsTab.__typename) && Intrinsics.m123810e(this.bestTimeToGoMonthForecastTab, monthsTab.bestTimeToGoMonthForecastTab);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bestTimeToGoMonthForecastTab.hashCode();
        }

        @NotNull
        public String toString() {
            return "MonthsTab(__typename=" + this.__typename + ", bestTimeToGoMonthForecastTab=" + this.bestTimeToGoMonthForecastTab + ")";
        }
    }

    public BestTimeToGoMonthlyHistoricalForecast(@NotNull MonthsForecast monthsForecast, @NotNull String description, @NotNull List<Action> actions) {
        Intrinsics.checkNotNullParameter(monthsForecast, "monthsForecast");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(actions, "actions");
        this.monthsForecast = monthsForecast;
        this.description = description;
        this.actions = actions;
    }

    @NotNull
    /* renamed from: a */
    public final List<Action> m66350a() {
        return this.actions;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final MonthsForecast getMonthsForecast() {
        return this.monthsForecast;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BestTimeToGoMonthlyHistoricalForecast)) {
            return false;
        }
        BestTimeToGoMonthlyHistoricalForecast bestTimeToGoMonthlyHistoricalForecast = (BestTimeToGoMonthlyHistoricalForecast) other;
        return Intrinsics.m123810e(this.monthsForecast, bestTimeToGoMonthlyHistoricalForecast.monthsForecast) && Intrinsics.m123810e(this.description, bestTimeToGoMonthlyHistoricalForecast.description) && Intrinsics.m123810e(this.actions, bestTimeToGoMonthlyHistoricalForecast.actions);
    }

    public int hashCode() {
        return (((this.monthsForecast.hashCode() * 31) + this.description.hashCode()) * 31) + this.actions.hashCode();
    }

    @NotNull
    public String toString() {
        return "BestTimeToGoMonthlyHistoricalForecast(monthsForecast=" + this.monthsForecast + ", description=" + this.description + ", actions=" + this.actions + ")";
    }
}
