package p183dn;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EstimatorSheetFragment.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001:\u0006\u001d\u001f$\u0017\u001c\u0019B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b\u0017\u0010\u000eR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Ldn/x5;", "Lma/m0;", "Ldn/x5$f;", "toolbar", "", "sheetCloseAnalyticsPayload", "Ldn/x5$a;", "monthsToggleButtonGroup", "stayDurationLabel", "Ldn/x5$c;", "sheetDoneButton", "<init>", "(Ldn/x5$f;Ljava/lang/String;Ldn/x5$a;Ljava/lang/String;Ldn/x5$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ldn/x5$f;", "e", "()Ldn/x5$f;", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, "Ldn/x5$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ldn/x5$a;", "g", "h", "Ldn/x5$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ldn/x5$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dn.x5, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class EstimatorSheetFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Toolbar toolbar;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String sheetCloseAnalyticsPayload;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final MonthsToggleButtonGroup monthsToggleButtonGroup;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String stayDurationLabel;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final SheetDoneButton sheetDoneButton;

    /* compiled from: EstimatorSheetFragment.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Ldn/x5$a;", "", "", "monthSelectionTitle", "", "Ldn/x5$b;", UrlParamsAndKeys.optionsParam, "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dn.x5$a, reason: from toString */
    public static final /* data */ class MonthsToggleButtonGroup {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String monthSelectionTitle;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Option> options;

        public MonthsToggleButtonGroup(String str, @NotNull List<Option> options) {
            Intrinsics.checkNotNullParameter(options, "options");
            this.monthSelectionTitle = str;
            this.options = options;
        }

        /* renamed from: a, reason: from getter */
        public final String getMonthSelectionTitle() {
            return this.monthSelectionTitle;
        }

        @NotNull
        /* renamed from: b */
        public final List<Option> m66648b() {
            return this.options;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MonthsToggleButtonGroup)) {
                return false;
            }
            MonthsToggleButtonGroup monthsToggleButtonGroup = (MonthsToggleButtonGroup) other;
            return Intrinsics.m123810e(this.monthSelectionTitle, monthsToggleButtonGroup.monthSelectionTitle) && Intrinsics.m123810e(this.options, monthsToggleButtonGroup.options);
        }

        public int hashCode() {
            String str = this.monthSelectionTitle;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.options.hashCode();
        }

        @NotNull
        public String toString() {
            return "MonthsToggleButtonGroup(monthSelectionTitle=" + this.monthSelectionTitle + ", options=" + this.options + ")";
        }
    }

    /* compiled from: EstimatorSheetFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, m122960d2 = {"Ldn/x5$b;", "", "Ldn/x5$e;", "toggleButton", "", "selectedAnalytics", "unSelectedAnalytics", "<init>", "(Ldn/x5$e;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ldn/x5$e;", "b", "()Ldn/x5$e;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dn.x5$b, reason: from toString */
    public static final /* data */ class Option {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ToggleButton toggleButton;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String selectedAnalytics;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String unSelectedAnalytics;

        public Option(@NotNull ToggleButton toggleButton, String str, String str2) {
            Intrinsics.checkNotNullParameter(toggleButton, "toggleButton");
            this.toggleButton = toggleButton;
            this.selectedAnalytics = str;
            this.unSelectedAnalytics = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getSelectedAnalytics() {
            return this.selectedAnalytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final ToggleButton getToggleButton() {
            return this.toggleButton;
        }

        /* renamed from: c, reason: from getter */
        public final String getUnSelectedAnalytics() {
            return this.unSelectedAnalytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Option)) {
                return false;
            }
            Option option = (Option) other;
            return Intrinsics.m123810e(this.toggleButton, option.toggleButton) && Intrinsics.m123810e(this.selectedAnalytics, option.selectedAnalytics) && Intrinsics.m123810e(this.unSelectedAnalytics, option.unSelectedAnalytics);
        }

        public int hashCode() {
            int iHashCode = this.toggleButton.hashCode() * 31;
            String str = this.selectedAnalytics;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.unSelectedAnalytics;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Option(toggleButton=" + this.toggleButton + ", selectedAnalytics=" + this.selectedAnalytics + ", unSelectedAnalytics=" + this.unSelectedAnalytics + ")";
        }
    }

    /* compiled from: EstimatorSheetFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldn/x5$c;", "", "", "__typename", "Ldn/k6;", "exploreEstimatorButtonFragment", "<init>", "(Ljava/lang/String;Ldn/k6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldn/k6;", "()Ldn/k6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dn.x5$c, reason: from toString */
    public static final /* data */ class SheetDoneButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ExploreEstimatorButtonFragment exploreEstimatorButtonFragment;

        public SheetDoneButton(@NotNull String __typename, @NotNull ExploreEstimatorButtonFragment exploreEstimatorButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(exploreEstimatorButtonFragment, "exploreEstimatorButtonFragment");
            this.__typename = __typename;
            this.exploreEstimatorButtonFragment = exploreEstimatorButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ExploreEstimatorButtonFragment getExploreEstimatorButtonFragment() {
            return this.exploreEstimatorButtonFragment;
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
            if (!(other instanceof SheetDoneButton)) {
                return false;
            }
            SheetDoneButton sheetDoneButton = (SheetDoneButton) other;
            return Intrinsics.m123810e(this.__typename, sheetDoneButton.__typename) && Intrinsics.m123810e(this.exploreEstimatorButtonFragment, sheetDoneButton.exploreEstimatorButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.exploreEstimatorButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SheetDoneButton(__typename=" + this.__typename + ", exploreEstimatorButtonFragment=" + this.exploreEstimatorButtonFragment + ")";
        }
    }

    /* compiled from: EstimatorSheetFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Ldn/x5$d;", "", "", "primary", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dn.x5$d, reason: from toString */
    public static final /* data */ class Title {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String primary;

        public Title(@NotNull String primary) {
            Intrinsics.checkNotNullParameter(primary, "primary");
            this.primary = primary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getPrimary() {
            return this.primary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Title) && Intrinsics.m123810e(this.primary, ((Title) other).primary);
        }

        public int hashCode() {
            return this.primary.hashCode();
        }

        @NotNull
        public String toString() {
            return "Title(primary=" + this.primary + ")";
        }
    }

    /* compiled from: EstimatorSheetFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldn/x5$e;", "", "", "__typename", "Ldn/a9;", "tripCostEstimatorToggleButton", "<init>", "(Ljava/lang/String;Ldn/a9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldn/a9;", "()Ldn/a9;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dn.x5$e, reason: from toString */
    public static final /* data */ class ToggleButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripCostEstimatorToggleButton tripCostEstimatorToggleButton;

        public ToggleButton(@NotNull String __typename, @NotNull TripCostEstimatorToggleButton tripCostEstimatorToggleButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripCostEstimatorToggleButton, "tripCostEstimatorToggleButton");
            this.__typename = __typename;
            this.tripCostEstimatorToggleButton = tripCostEstimatorToggleButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripCostEstimatorToggleButton getTripCostEstimatorToggleButton() {
            return this.tripCostEstimatorToggleButton;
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
            if (!(other instanceof ToggleButton)) {
                return false;
            }
            ToggleButton toggleButton = (ToggleButton) other;
            return Intrinsics.m123810e(this.__typename, toggleButton.__typename) && Intrinsics.m123810e(this.tripCostEstimatorToggleButton, toggleButton.tripCostEstimatorToggleButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripCostEstimatorToggleButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "ToggleButton(__typename=" + this.__typename + ", tripCostEstimatorToggleButton=" + this.tripCostEstimatorToggleButton + ")";
        }
    }

    /* compiled from: EstimatorSheetFragment.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ldn/x5$f;", "", "Ldn/x5$d;", "title", "<init>", "(Ldn/x5$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ldn/x5$d;", "()Ldn/x5$d;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dn.x5$f, reason: from toString */
    public static final /* data */ class Toolbar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Title title;

        public Toolbar(Title title) {
            this.title = title;
        }

        /* renamed from: a, reason: from getter */
        public final Title getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Toolbar) && Intrinsics.m123810e(this.title, ((Toolbar) other).title);
        }

        public int hashCode() {
            Title title = this.title;
            if (title == null) {
                return 0;
            }
            return title.hashCode();
        }

        @NotNull
        public String toString() {
            return "Toolbar(title=" + this.title + ")";
        }
    }

    public EstimatorSheetFragment(Toolbar toolbar, String str, MonthsToggleButtonGroup monthsToggleButtonGroup, String str2, SheetDoneButton sheetDoneButton) {
        this.toolbar = toolbar;
        this.sheetCloseAnalyticsPayload = str;
        this.monthsToggleButtonGroup = monthsToggleButtonGroup;
        this.stayDurationLabel = str2;
        this.sheetDoneButton = sheetDoneButton;
    }

    /* renamed from: a, reason: from getter */
    public final MonthsToggleButtonGroup getMonthsToggleButtonGroup() {
        return this.monthsToggleButtonGroup;
    }

    /* renamed from: b, reason: from getter */
    public final String getSheetCloseAnalyticsPayload() {
        return this.sheetCloseAnalyticsPayload;
    }

    /* renamed from: c, reason: from getter */
    public final SheetDoneButton getSheetDoneButton() {
        return this.sheetDoneButton;
    }

    /* renamed from: d, reason: from getter */
    public final String getStayDurationLabel() {
        return this.stayDurationLabel;
    }

    /* renamed from: e, reason: from getter */
    public final Toolbar getToolbar() {
        return this.toolbar;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EstimatorSheetFragment)) {
            return false;
        }
        EstimatorSheetFragment estimatorSheetFragment = (EstimatorSheetFragment) other;
        return Intrinsics.m123810e(this.toolbar, estimatorSheetFragment.toolbar) && Intrinsics.m123810e(this.sheetCloseAnalyticsPayload, estimatorSheetFragment.sheetCloseAnalyticsPayload) && Intrinsics.m123810e(this.monthsToggleButtonGroup, estimatorSheetFragment.monthsToggleButtonGroup) && Intrinsics.m123810e(this.stayDurationLabel, estimatorSheetFragment.stayDurationLabel) && Intrinsics.m123810e(this.sheetDoneButton, estimatorSheetFragment.sheetDoneButton);
    }

    public int hashCode() {
        Toolbar toolbar = this.toolbar;
        int iHashCode = (toolbar == null ? 0 : toolbar.hashCode()) * 31;
        String str = this.sheetCloseAnalyticsPayload;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        MonthsToggleButtonGroup monthsToggleButtonGroup = this.monthsToggleButtonGroup;
        int iHashCode3 = (iHashCode2 + (monthsToggleButtonGroup == null ? 0 : monthsToggleButtonGroup.hashCode())) * 31;
        String str2 = this.stayDurationLabel;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        SheetDoneButton sheetDoneButton = this.sheetDoneButton;
        return iHashCode4 + (sheetDoneButton != null ? sheetDoneButton.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EstimatorSheetFragment(toolbar=" + this.toolbar + ", sheetCloseAnalyticsPayload=" + this.sheetCloseAnalyticsPayload + ", monthsToggleButtonGroup=" + this.monthsToggleButtonGroup + ", stayDurationLabel=" + this.stayDurationLabel + ", sheetDoneButton=" + this.sheetDoneButton + ")";
    }
}
