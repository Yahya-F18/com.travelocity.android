package p650uq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.j31;
import org.jetbrains.annotations.NotNull;
import p714wr.EGDSHeadingFragment;
import p714wr.FlightsClientSideAnalyticsFragment;

/* compiled from: SplitTicketSheetFragment.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u001c#\u001f\u001a'B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u001a\u0010+¨\u0006,"}, m122960d2 = {"Luq/r1;", "Lma/m0;", "Luq/r1$e;", "title", "", "Luq/r1$c;", "displayAnalytics", "Lmd0/j31;", "id", "Luq/r1$b;", "content", "Luq/r1$d;", "sheet", "<init>", "(Luq/r1$e;Ljava/util/List;Lmd0/j31;Luq/r1$b;Luq/r1$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Luq/r1$e;", "e", "()Luq/r1$e;", "Ljava/util/List;", "b", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Lmd0/j31;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/j31;", "g", "Luq/r1$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Luq/r1$b;", "h", "Luq/r1$d;", "()Luq/r1$d;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uq.r1, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class SplitTicketSheetFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Title title;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<DisplayAnalytic> displayAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final j31 id;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Content content;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final Sheet sheet;

    /* compiled from: SplitTicketSheetFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luq/r1$a;", "", "", "__typename", "Lwr/m5;", "flightsClientSideAnalyticsFragment", "<init>", "(Ljava/lang/String;Lwr/m5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/m5;", "()Lwr/m5;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uq.r1$a, reason: from toString */
    public static final /* data */ class CloseAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsClientSideAnalyticsFragment flightsClientSideAnalyticsFragment;

        public CloseAnalytics(@NotNull String __typename, @NotNull FlightsClientSideAnalyticsFragment flightsClientSideAnalyticsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsClientSideAnalyticsFragment, "flightsClientSideAnalyticsFragment");
            this.__typename = __typename;
            this.flightsClientSideAnalyticsFragment = flightsClientSideAnalyticsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsClientSideAnalyticsFragment getFlightsClientSideAnalyticsFragment() {
            return this.flightsClientSideAnalyticsFragment;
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
            if (!(other instanceof CloseAnalytics)) {
                return false;
            }
            CloseAnalytics closeAnalytics = (CloseAnalytics) other;
            return Intrinsics.m123810e(this.__typename, closeAnalytics.__typename) && Intrinsics.m123810e(this.flightsClientSideAnalyticsFragment, closeAnalytics.flightsClientSideAnalyticsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsClientSideAnalyticsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "CloseAnalytics(__typename=" + this.__typename + ", flightsClientSideAnalyticsFragment=" + this.flightsClientSideAnalyticsFragment + ")";
        }
    }

    /* compiled from: SplitTicketSheetFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luq/r1$b;", "", "", "__typename", "Luq/l1;", "splitTicketSheetActionContent", "<init>", "(Ljava/lang/String;Luq/l1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luq/l1;", "()Luq/l1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uq.r1$b, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final SplitTicketSheetActionContent splitTicketSheetActionContent;

        public Content(@NotNull String __typename, SplitTicketSheetActionContent splitTicketSheetActionContent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.splitTicketSheetActionContent = splitTicketSheetActionContent;
        }

        /* renamed from: a, reason: from getter */
        public final SplitTicketSheetActionContent getSplitTicketSheetActionContent() {
            return this.splitTicketSheetActionContent;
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
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.splitTicketSheetActionContent, content.splitTicketSheetActionContent);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            SplitTicketSheetActionContent splitTicketSheetActionContent = this.splitTicketSheetActionContent;
            return iHashCode + (splitTicketSheetActionContent == null ? 0 : splitTicketSheetActionContent.hashCode());
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", splitTicketSheetActionContent=" + this.splitTicketSheetActionContent + ")";
        }
    }

    /* compiled from: SplitTicketSheetFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luq/r1$c;", "", "", "__typename", "Lwr/m5;", "flightsClientSideAnalyticsFragment", "<init>", "(Ljava/lang/String;Lwr/m5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/m5;", "()Lwr/m5;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uq.r1$c, reason: from toString */
    public static final /* data */ class DisplayAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsClientSideAnalyticsFragment flightsClientSideAnalyticsFragment;

        public DisplayAnalytic(@NotNull String __typename, @NotNull FlightsClientSideAnalyticsFragment flightsClientSideAnalyticsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsClientSideAnalyticsFragment, "flightsClientSideAnalyticsFragment");
            this.__typename = __typename;
            this.flightsClientSideAnalyticsFragment = flightsClientSideAnalyticsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsClientSideAnalyticsFragment getFlightsClientSideAnalyticsFragment() {
            return this.flightsClientSideAnalyticsFragment;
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
            if (!(other instanceof DisplayAnalytic)) {
                return false;
            }
            DisplayAnalytic displayAnalytic = (DisplayAnalytic) other;
            return Intrinsics.m123810e(this.__typename, displayAnalytic.__typename) && Intrinsics.m123810e(this.flightsClientSideAnalyticsFragment, displayAnalytic.flightsClientSideAnalyticsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsClientSideAnalyticsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisplayAnalytic(__typename=" + this.__typename + ", flightsClientSideAnalyticsFragment=" + this.flightsClientSideAnalyticsFragment + ")";
        }
    }

    /* compiled from: SplitTicketSheetFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luq/r1$d;", "", "", "closeAccessibility", "Luq/r1$a;", "closeAnalytics", "<init>", "(Ljava/lang/String;Luq/r1$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luq/r1$a;", "()Luq/r1$a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uq.r1$d, reason: from toString */
    public static final /* data */ class Sheet {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String closeAccessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CloseAnalytics closeAnalytics;

        public Sheet(String str, @NotNull CloseAnalytics closeAnalytics) {
            Intrinsics.checkNotNullParameter(closeAnalytics, "closeAnalytics");
            this.closeAccessibility = str;
            this.closeAnalytics = closeAnalytics;
        }

        /* renamed from: a, reason: from getter */
        public final String getCloseAccessibility() {
            return this.closeAccessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final CloseAnalytics getCloseAnalytics() {
            return this.closeAnalytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Sheet)) {
                return false;
            }
            Sheet sheet = (Sheet) other;
            return Intrinsics.m123810e(this.closeAccessibility, sheet.closeAccessibility) && Intrinsics.m123810e(this.closeAnalytics, sheet.closeAnalytics);
        }

        public int hashCode() {
            String str = this.closeAccessibility;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.closeAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Sheet(closeAccessibility=" + this.closeAccessibility + ", closeAnalytics=" + this.closeAnalytics + ")";
        }
    }

    /* compiled from: SplitTicketSheetFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luq/r1$e;", "", "", "__typename", "Lwr/z;", "eGDSHeadingFragment", "<init>", "(Ljava/lang/String;Lwr/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/z;", "()Lwr/z;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uq.r1$e, reason: from toString */
    public static final /* data */ class Title {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSHeadingFragment eGDSHeadingFragment;

        public Title(@NotNull String __typename, @NotNull EGDSHeadingFragment eGDSHeadingFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSHeadingFragment, "eGDSHeadingFragment");
            this.__typename = __typename;
            this.eGDSHeadingFragment = eGDSHeadingFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSHeadingFragment getEGDSHeadingFragment() {
            return this.eGDSHeadingFragment;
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
            if (!(other instanceof Title)) {
                return false;
            }
            Title title = (Title) other;
            return Intrinsics.m123810e(this.__typename, title.__typename) && Intrinsics.m123810e(this.eGDSHeadingFragment, title.eGDSHeadingFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSHeadingFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Title(__typename=" + this.__typename + ", eGDSHeadingFragment=" + this.eGDSHeadingFragment + ")";
        }
    }

    public SplitTicketSheetFragment(Title title, List<DisplayAnalytic> list, @NotNull j31 id4, @NotNull Content content, @NotNull Sheet sheet) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(sheet, "sheet");
        this.title = title;
        this.displayAnalytics = list;
        this.id = id4;
        this.content = content;
        this.sheet = sheet;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Content getContent() {
        return this.content;
    }

    /* renamed from: b */
    public final List<DisplayAnalytic> m238663b() {
        return this.displayAnalytics;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final j31 getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Sheet getSheet() {
        return this.sheet;
    }

    /* renamed from: e, reason: from getter */
    public final Title getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SplitTicketSheetFragment)) {
            return false;
        }
        SplitTicketSheetFragment splitTicketSheetFragment = (SplitTicketSheetFragment) other;
        return Intrinsics.m123810e(this.title, splitTicketSheetFragment.title) && Intrinsics.m123810e(this.displayAnalytics, splitTicketSheetFragment.displayAnalytics) && this.id == splitTicketSheetFragment.id && Intrinsics.m123810e(this.content, splitTicketSheetFragment.content) && Intrinsics.m123810e(this.sheet, splitTicketSheetFragment.sheet);
    }

    public int hashCode() {
        Title title = this.title;
        int iHashCode = (title == null ? 0 : title.hashCode()) * 31;
        List<DisplayAnalytic> list = this.displayAnalytics;
        return ((((((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + this.id.hashCode()) * 31) + this.content.hashCode()) * 31) + this.sheet.hashCode();
    }

    @NotNull
    public String toString() {
        return "SplitTicketSheetFragment(title=" + this.title + ", displayAnalytics=" + this.displayAnalytics + ", id=" + this.id + ", content=" + this.content + ", sheet=" + this.sheet + ")";
    }
}
