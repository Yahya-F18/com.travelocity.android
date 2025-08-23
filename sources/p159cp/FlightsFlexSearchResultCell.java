package p159cp;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.l41;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAnalytics;

/* compiled from: FlightsFlexSearchResultCell.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001:\u0003 &\u001bB=\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b \u0010\u0010R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001d\u0010#R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R \u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010)\u0012\u0004\b+\u0010,\u001a\u0004\b\u0019\u0010*¨\u0006-"}, m122960d2 = {"Lcp/a;", "Lma/m0;", "Lcp/a$b;", "nextSearchCriteria", "", "valueText", "labelText", "Lmd0/l41;", "theme", "Lcp/a$a;", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lcp/a$c;", "selectAnalytics", "<init>", "(Lcp/a$b;Ljava/lang/String;Ljava/lang/String;Lmd0/l41;Lcp/a$a;Lcp/a$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lcp/a$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lcp/a$b;", "e", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", "g", "Lmd0/l41;", "()Lmd0/l41;", "h", "Lcp/a$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcp/a$a;", "i", "Lcp/a$c;", "()Lcp/a$c;", "getSelectAnalytics$annotations", "()V", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cp.a, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsFlexSearchResultCell implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final NextSearchCriteria nextSearchCriteria;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String valueText;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String labelText;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final l41 theme;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final Accessibility accessibility;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final SelectAnalytics selectAnalytics;

    /* compiled from: FlightsFlexSearchResultCell.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcp/a$a;", "", "", "highlightDescription", "selectionDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cp.a$a, reason: from toString */
    public static final /* data */ class Accessibility {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String highlightDescription;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String selectionDescription;

        public Accessibility(String str, String str2) {
            this.highlightDescription = str;
            this.selectionDescription = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getHighlightDescription() {
            return this.highlightDescription;
        }

        /* renamed from: b, reason: from getter */
        public final String getSelectionDescription() {
            return this.selectionDescription;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Accessibility)) {
                return false;
            }
            Accessibility accessibility = (Accessibility) other;
            return Intrinsics.m123810e(this.highlightDescription, accessibility.highlightDescription) && Intrinsics.m123810e(this.selectionDescription, accessibility.selectionDescription);
        }

        public int hashCode() {
            String str = this.highlightDescription;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.selectionDescription;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Accessibility(highlightDescription=" + this.highlightDescription + ", selectionDescription=" + this.selectionDescription + ")";
        }
    }

    /* compiled from: FlightsFlexSearchResultCell.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcp/a$b;", "", "", "__typename", "Lcp/f;", "flightsNextJourneyCriteria", "<init>", "(Ljava/lang/String;Lcp/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcp/f;", "()Lcp/f;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cp.a$b, reason: from toString */
    public static final /* data */ class NextSearchCriteria {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final FlightsNextJourneyCriteria flightsNextJourneyCriteria;

        public NextSearchCriteria(@NotNull String __typename, FlightsNextJourneyCriteria flightsNextJourneyCriteria) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.flightsNextJourneyCriteria = flightsNextJourneyCriteria;
        }

        /* renamed from: a, reason: from getter */
        public final FlightsNextJourneyCriteria getFlightsNextJourneyCriteria() {
            return this.flightsNextJourneyCriteria;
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
            if (!(other instanceof NextSearchCriteria)) {
                return false;
            }
            NextSearchCriteria nextSearchCriteria = (NextSearchCriteria) other;
            return Intrinsics.m123810e(this.__typename, nextSearchCriteria.__typename) && Intrinsics.m123810e(this.flightsNextJourneyCriteria, nextSearchCriteria.flightsNextJourneyCriteria);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            FlightsNextJourneyCriteria flightsNextJourneyCriteria = this.flightsNextJourneyCriteria;
            return iHashCode + (flightsNextJourneyCriteria == null ? 0 : flightsNextJourneyCriteria.hashCode());
        }

        @NotNull
        public String toString() {
            return "NextSearchCriteria(__typename=" + this.__typename + ", flightsNextJourneyCriteria=" + this.flightsNextJourneyCriteria + ")";
        }
    }

    /* compiled from: FlightsFlexSearchResultCell.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcp/a$c;", "", "", "__typename", "Llq/q2;", "flightsAnalytics", "<init>", "(Ljava/lang/String;Llq/q2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/q2;", "()Llq/q2;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cp.a$c, reason: from toString */
    public static final /* data */ class SelectAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsAnalytics flightsAnalytics;

        public SelectAnalytics(@NotNull String __typename, @NotNull FlightsAnalytics flightsAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsAnalytics, "flightsAnalytics");
            this.__typename = __typename;
            this.flightsAnalytics = flightsAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsAnalytics getFlightsAnalytics() {
            return this.flightsAnalytics;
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
            if (!(other instanceof SelectAnalytics)) {
                return false;
            }
            SelectAnalytics selectAnalytics = (SelectAnalytics) other;
            return Intrinsics.m123810e(this.__typename, selectAnalytics.__typename) && Intrinsics.m123810e(this.flightsAnalytics, selectAnalytics.flightsAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectAnalytics(__typename=" + this.__typename + ", flightsAnalytics=" + this.flightsAnalytics + ")";
        }
    }

    public FlightsFlexSearchResultCell(NextSearchCriteria nextSearchCriteria, String str, String str2, @NotNull l41 theme, @NotNull Accessibility accessibility, @NotNull SelectAnalytics selectAnalytics) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        Intrinsics.checkNotNullParameter(selectAnalytics, "selectAnalytics");
        this.nextSearchCriteria = nextSearchCriteria;
        this.valueText = str;
        this.labelText = str2;
        this.theme = theme;
        this.accessibility = accessibility;
        this.selectAnalytics = selectAnalytics;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Accessibility getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b, reason: from getter */
    public final String getLabelText() {
        return this.labelText;
    }

    /* renamed from: c, reason: from getter */
    public final NextSearchCriteria getNextSearchCriteria() {
        return this.nextSearchCriteria;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final SelectAnalytics getSelectAnalytics() {
        return this.selectAnalytics;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final l41 getTheme() {
        return this.theme;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsFlexSearchResultCell)) {
            return false;
        }
        FlightsFlexSearchResultCell flightsFlexSearchResultCell = (FlightsFlexSearchResultCell) other;
        return Intrinsics.m123810e(this.nextSearchCriteria, flightsFlexSearchResultCell.nextSearchCriteria) && Intrinsics.m123810e(this.valueText, flightsFlexSearchResultCell.valueText) && Intrinsics.m123810e(this.labelText, flightsFlexSearchResultCell.labelText) && this.theme == flightsFlexSearchResultCell.theme && Intrinsics.m123810e(this.accessibility, flightsFlexSearchResultCell.accessibility) && Intrinsics.m123810e(this.selectAnalytics, flightsFlexSearchResultCell.selectAnalytics);
    }

    /* renamed from: f, reason: from getter */
    public final String getValueText() {
        return this.valueText;
    }

    public int hashCode() {
        NextSearchCriteria nextSearchCriteria = this.nextSearchCriteria;
        int iHashCode = (nextSearchCriteria == null ? 0 : nextSearchCriteria.hashCode()) * 31;
        String str = this.valueText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.labelText;
        return ((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.theme.hashCode()) * 31) + this.accessibility.hashCode()) * 31) + this.selectAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsFlexSearchResultCell(nextSearchCriteria=" + this.nextSearchCriteria + ", valueText=" + this.valueText + ", labelText=" + this.labelText + ", theme=" + this.theme + ", accessibility=" + this.accessibility + ", selectAnalytics=" + this.selectAnalytics + ")";
    }
}
