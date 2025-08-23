package c10;

import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBasicLocalizedText;
import ge.EgdsButton;
import j10.EgdsSearchFormDatePickerField;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l10.EGDSErrorSummaryFragment;
import l10.EGDSSearchFormButtonFragment;
import l10.EGDSSearchFormLocationsFieldFragment;
import l10.EGDSSearchPlaybackFragment;
import l10.EgdsSearchFormInputField;
import ma.InterfaceC46486m0;
import n10.SearchLocationFragment;
import org.jetbrains.annotations.NotNull;
import q10.EgdsSearchFormTravelersField;
import q10.FlightSearchFormTravelersCompositionFragment;
import z10.SoftPackagesFragment;

/* compiled from: FlightSearchFormFragment.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b2\b\u0087\b\u0018\u00002\u00020\u0001:\u001031.D2@95JBN7M4F0B·\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\f\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b,\u0010-R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u0010&R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010/\u001a\u0004\b2\u0010&R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b3\u0010/\u001a\u0004\b4\u0010&R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b3\u0010;R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b4\u0010<\u001a\u0004\b1\u0010=R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b7\u0010>\u001a\u0004\b.\u0010?R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\bB\u0010H\u001a\u0004\bD\u0010IR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\b5\u0010LR\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\f8\u0006¢\u0006\f\n\u0004\bM\u0010>\u001a\u0004\b9\u0010?R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bM\u0010PR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bJ\u0010SR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bQ\u0010VR\u0019\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\b@\u0010YR\u0019\u0010\"\u001a\u0004\u0018\u00010!8\u0006¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\bN\u0010\\¨\u0006]"}, m122960d2 = {"Lc10/a;", "Lma/m0;", "", "egdsElementId", "actionURL", "localDateFormat", "", "maxAllowedLegs", "Lc10/a$f;", "flightTypeSelector", "Lc10/a$e;", "errorSummary", "", "Lc10/a$d;", "elements", "Lc10/a$l;", ClickstreamConstants.SEARCH_CATEGORY, "Lc10/a$a;", "addLeg", "Lc10/a$k;", "removeLeg", "Lc10/a$h;", "legHeading", "Lc10/a$g;", "legs", "Lc10/a$n;", "searchLocation", "Lc10/a$m;", "searchFormAnalytics", "Lc10/a$p;", "travelersComposition", "Lc10/a$j;", "playback", "Lc10/a$o;", "softPackages", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lc10/a$f;Lc10/a$e;Ljava/util/List;Lc10/a$l;Lc10/a$a;Lc10/a$k;Lc10/a$h;Ljava/util/List;Lc10/a$n;Lc10/a$m;Lc10/a$p;Lc10/a$j;Lc10/a$o;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "i", "g", "Ljava/lang/Integer;", "j", "()Ljava/lang/Integer;", "h", "Lc10/a$f;", "()Lc10/a$f;", "Lc10/a$e;", "()Lc10/a$e;", "Ljava/util/List;", "()Ljava/util/List;", "k", "Lc10/a$l;", "m", "()Lc10/a$l;", "l", "Lc10/a$a;", "b", "()Lc10/a$a;", "Lc10/a$k;", "()Lc10/a$k;", "n", "Lc10/a$h;", "()Lc10/a$h;", "o", "p", "Lc10/a$n;", "()Lc10/a$n;", "q", "Lc10/a$m;", "()Lc10/a$m;", "r", "Lc10/a$p;", "()Lc10/a$p;", "s", "Lc10/a$j;", "()Lc10/a$j;", "t", "Lc10/a$o;", "()Lc10/a$o;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c10.a, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class FlightSearchFormFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String egdsElementId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String actionURL;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String localDateFormat;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Integer maxAllowedLegs;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final FlightTypeSelector flightTypeSelector;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final ErrorSummary errorSummary;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Element> elements;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final Search search;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final AddLeg addLeg;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final RemoveLeg removeLeg;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final LegHeading legHeading;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Leg> legs;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final SearchLocation searchLocation;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final SearchFormAnalytics searchFormAnalytics;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    public final TravelersComposition travelersComposition;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    public final Playback playback;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    public final SoftPackages softPackages;

    /* compiled from: FlightSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lc10/a$a;", "", "", "__typename", "Lge/m1;", "egdsButton", "<init>", "(Ljava/lang/String;Lge/m1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/m1;", "()Lge/m1;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c10.a$a, reason: from toString */
    public static final /* data */ class AddLeg {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsButton egdsButton;

        public AddLeg(@NotNull String __typename, @NotNull EgdsButton egdsButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsButton, "egdsButton");
            this.__typename = __typename;
            this.egdsButton = egdsButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsButton getEgdsButton() {
            return this.egdsButton;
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
            if (!(other instanceof AddLeg)) {
                return false;
            }
            AddLeg addLeg = (AddLeg) other;
            return Intrinsics.m123810e(this.__typename, addLeg.__typename) && Intrinsics.m123810e(this.egdsButton, addLeg.egdsButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "AddLeg(__typename=" + this.__typename + ", egdsButton=" + this.egdsButton + ")";
        }
    }

    /* compiled from: FlightSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lc10/a$b;", "", "", "__typename", "Lj10/f0;", "egdsSearchFormDatePickerField", "<init>", "(Ljava/lang/String;Lj10/f0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lj10/f0;", "()Lj10/f0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c10.a$b, reason: from toString */
    public static final /* data */ class Date {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsSearchFormDatePickerField egdsSearchFormDatePickerField;

        public Date(@NotNull String __typename, @NotNull EgdsSearchFormDatePickerField egdsSearchFormDatePickerField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsSearchFormDatePickerField, "egdsSearchFormDatePickerField");
            this.__typename = __typename;
            this.egdsSearchFormDatePickerField = egdsSearchFormDatePickerField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsSearchFormDatePickerField getEgdsSearchFormDatePickerField() {
            return this.egdsSearchFormDatePickerField;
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
            if (!(other instanceof Date)) {
                return false;
            }
            Date date = (Date) other;
            return Intrinsics.m123810e(this.__typename, date.__typename) && Intrinsics.m123810e(this.egdsSearchFormDatePickerField, date.egdsSearchFormDatePickerField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsSearchFormDatePickerField.hashCode();
        }

        @NotNull
        public String toString() {
            return "Date(__typename=" + this.__typename + ", egdsSearchFormDatePickerField=" + this.egdsSearchFormDatePickerField + ")";
        }
    }

    /* compiled from: FlightSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lc10/a$c;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c10.a$c, reason: from toString */
    public static final /* data */ class DatePrefillImpression {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public DatePrefillImpression(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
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
            if (!(other instanceof DatePrefillImpression)) {
                return false;
            }
            DatePrefillImpression datePrefillImpression = (DatePrefillImpression) other;
            return Intrinsics.m123810e(this.__typename, datePrefillImpression.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, datePrefillImpression.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "DatePrefillImpression(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: FlightSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lc10/a$d;", "", "", "__typename", "Lq10/k1;", "egdsSearchFormTravelersField", "Ll10/q1;", "egdsSearchFormInputField", "<init>", "(Ljava/lang/String;Lq10/k1;Ll10/q1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lq10/k1;", "()Lq10/k1;", "Ll10/q1;", "()Ll10/q1;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c10.a$d, reason: from toString */
    public static final /* data */ class Element {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsSearchFormTravelersField egdsSearchFormTravelersField;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final EgdsSearchFormInputField egdsSearchFormInputField;

        public Element(@NotNull String __typename, EgdsSearchFormTravelersField egdsSearchFormTravelersField, EgdsSearchFormInputField egdsSearchFormInputField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsSearchFormTravelersField = egdsSearchFormTravelersField;
            this.egdsSearchFormInputField = egdsSearchFormInputField;
        }

        /* renamed from: a, reason: from getter */
        public final EgdsSearchFormInputField getEgdsSearchFormInputField() {
            return this.egdsSearchFormInputField;
        }

        /* renamed from: b, reason: from getter */
        public final EgdsSearchFormTravelersField getEgdsSearchFormTravelersField() {
            return this.egdsSearchFormTravelersField;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Element)) {
                return false;
            }
            Element element = (Element) other;
            return Intrinsics.m123810e(this.__typename, element.__typename) && Intrinsics.m123810e(this.egdsSearchFormTravelersField, element.egdsSearchFormTravelersField) && Intrinsics.m123810e(this.egdsSearchFormInputField, element.egdsSearchFormInputField);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsSearchFormTravelersField egdsSearchFormTravelersField = this.egdsSearchFormTravelersField;
            int iHashCode2 = (iHashCode + (egdsSearchFormTravelersField == null ? 0 : egdsSearchFormTravelersField.hashCode())) * 31;
            EgdsSearchFormInputField egdsSearchFormInputField = this.egdsSearchFormInputField;
            return iHashCode2 + (egdsSearchFormInputField != null ? egdsSearchFormInputField.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Element(__typename=" + this.__typename + ", egdsSearchFormTravelersField=" + this.egdsSearchFormTravelersField + ", egdsSearchFormInputField=" + this.egdsSearchFormInputField + ")";
        }
    }

    /* compiled from: FlightSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lc10/a$e;", "", "", "__typename", "Ll10/j;", "eGDSErrorSummaryFragment", "<init>", "(Ljava/lang/String;Ll10/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll10/j;", "()Ll10/j;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c10.a$e, reason: from toString */
    public static final /* data */ class ErrorSummary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSErrorSummaryFragment eGDSErrorSummaryFragment;

        public ErrorSummary(@NotNull String __typename, @NotNull EGDSErrorSummaryFragment eGDSErrorSummaryFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSErrorSummaryFragment, "eGDSErrorSummaryFragment");
            this.__typename = __typename;
            this.eGDSErrorSummaryFragment = eGDSErrorSummaryFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSErrorSummaryFragment getEGDSErrorSummaryFragment() {
            return this.eGDSErrorSummaryFragment;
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
            if (!(other instanceof ErrorSummary)) {
                return false;
            }
            ErrorSummary errorSummary = (ErrorSummary) other;
            return Intrinsics.m123810e(this.__typename, errorSummary.__typename) && Intrinsics.m123810e(this.eGDSErrorSummaryFragment, errorSummary.eGDSErrorSummaryFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSErrorSummaryFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorSummary(__typename=" + this.__typename + ", eGDSErrorSummaryFragment=" + this.eGDSErrorSummaryFragment + ")";
        }
    }

    /* compiled from: FlightSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lc10/a$f;", "", "", "__typename", "Ll10/q1;", "egdsSearchFormInputField", "<init>", "(Ljava/lang/String;Ll10/q1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll10/q1;", "()Ll10/q1;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c10.a$f, reason: from toString */
    public static final /* data */ class FlightTypeSelector {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsSearchFormInputField egdsSearchFormInputField;

        public FlightTypeSelector(@NotNull String __typename, @NotNull EgdsSearchFormInputField egdsSearchFormInputField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsSearchFormInputField, "egdsSearchFormInputField");
            this.__typename = __typename;
            this.egdsSearchFormInputField = egdsSearchFormInputField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsSearchFormInputField getEgdsSearchFormInputField() {
            return this.egdsSearchFormInputField;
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
            if (!(other instanceof FlightTypeSelector)) {
                return false;
            }
            FlightTypeSelector flightTypeSelector = (FlightTypeSelector) other;
            return Intrinsics.m123810e(this.__typename, flightTypeSelector.__typename) && Intrinsics.m123810e(this.egdsSearchFormInputField, flightTypeSelector.egdsSearchFormInputField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsSearchFormInputField.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightTypeSelector(__typename=" + this.__typename + ", egdsSearchFormInputField=" + this.egdsSearchFormInputField + ")";
        }
    }

    /* compiled from: FlightSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ.\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lc10/a$g;", "", "", "id", "Lc10/a$i;", "locations", "Lc10/a$b;", "date", "<init>", "(Ljava/lang/String;Lc10/a$i;Lc10/a$b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lc10/a$i;Lc10/a$b;)Lc10/a$g;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Lc10/a$i;", "e", "()Lc10/a$i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lc10/a$b;", "()Lc10/a$b;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c10.a$g, reason: from toString */
    public static final /* data */ class Leg {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Locations locations;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Date date;

        public Leg(@NotNull String id4, @NotNull Locations locations, @NotNull Date date) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(locations, "locations");
            Intrinsics.checkNotNullParameter(date, "date");
            this.id = id4;
            this.locations = locations;
            this.date = date;
        }

        /* renamed from: b */
        public static /* synthetic */ Leg m30938b(Leg leg, String str, Locations locations, Date date, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = leg.id;
            }
            if ((i14 & 2) != 0) {
                locations = leg.locations;
            }
            if ((i14 & 4) != 0) {
                date = leg.date;
            }
            return leg.m30939a(str, locations, date);
        }

        @NotNull
        /* renamed from: a */
        public final Leg m30939a(@NotNull String id4, @NotNull Locations locations, @NotNull Date date) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(locations, "locations");
            Intrinsics.checkNotNullParameter(date, "date");
            return new Leg(id4, locations, date);
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Date getDate() {
            return this.date;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final Locations getLocations() {
            return this.locations;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Leg)) {
                return false;
            }
            Leg leg = (Leg) other;
            return Intrinsics.m123810e(this.id, leg.id) && Intrinsics.m123810e(this.locations, leg.locations) && Intrinsics.m123810e(this.date, leg.date);
        }

        public int hashCode() {
            return (((this.id.hashCode() * 31) + this.locations.hashCode()) * 31) + this.date.hashCode();
        }

        @NotNull
        public String toString() {
            return "Leg(id=" + this.id + ", locations=" + this.locations + ", date=" + this.date + ")";
        }
    }

    /* compiled from: FlightSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lc10/a$h;", "", "", "__typename", "Lge/z;", "egdsBasicLocalizedText", "<init>", "(Ljava/lang/String;Lge/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/z;", "()Lge/z;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c10.a$h, reason: from toString */
    public static final /* data */ class LegHeading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsBasicLocalizedText egdsBasicLocalizedText;

        public LegHeading(@NotNull String __typename, EgdsBasicLocalizedText egdsBasicLocalizedText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsBasicLocalizedText = egdsBasicLocalizedText;
        }

        /* renamed from: a, reason: from getter */
        public final EgdsBasicLocalizedText getEgdsBasicLocalizedText() {
            return this.egdsBasicLocalizedText;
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
            if (!(other instanceof LegHeading)) {
                return false;
            }
            LegHeading legHeading = (LegHeading) other;
            return Intrinsics.m123810e(this.__typename, legHeading.__typename) && Intrinsics.m123810e(this.egdsBasicLocalizedText, legHeading.egdsBasicLocalizedText);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsBasicLocalizedText egdsBasicLocalizedText = this.egdsBasicLocalizedText;
            return iHashCode + (egdsBasicLocalizedText == null ? 0 : egdsBasicLocalizedText.hashCode());
        }

        @NotNull
        public String toString() {
            return "LegHeading(__typename=" + this.__typename + ", egdsBasicLocalizedText=" + this.egdsBasicLocalizedText + ")";
        }
    }

    /* compiled from: FlightSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lc10/a$i;", "", "", "__typename", "Ll10/j0;", "eGDSSearchFormLocationsFieldFragment", "<init>", "(Ljava/lang/String;Ll10/j0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ll10/j0;)Lc10/a$i;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Ll10/j0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ll10/j0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c10.a$i, reason: from toString */
    public static final /* data */ class Locations {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSSearchFormLocationsFieldFragment eGDSSearchFormLocationsFieldFragment;

        public Locations(@NotNull String __typename, @NotNull EGDSSearchFormLocationsFieldFragment eGDSSearchFormLocationsFieldFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSSearchFormLocationsFieldFragment, "eGDSSearchFormLocationsFieldFragment");
            this.__typename = __typename;
            this.eGDSSearchFormLocationsFieldFragment = eGDSSearchFormLocationsFieldFragment;
        }

        /* renamed from: b */
        public static /* synthetic */ Locations m30945b(Locations locations, String str, EGDSSearchFormLocationsFieldFragment eGDSSearchFormLocationsFieldFragment, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = locations.__typename;
            }
            if ((i14 & 2) != 0) {
                eGDSSearchFormLocationsFieldFragment = locations.eGDSSearchFormLocationsFieldFragment;
            }
            return locations.m30946a(str, eGDSSearchFormLocationsFieldFragment);
        }

        @NotNull
        /* renamed from: a */
        public final Locations m30946a(@NotNull String __typename, @NotNull EGDSSearchFormLocationsFieldFragment eGDSSearchFormLocationsFieldFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSSearchFormLocationsFieldFragment, "eGDSSearchFormLocationsFieldFragment");
            return new Locations(__typename, eGDSSearchFormLocationsFieldFragment);
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final EGDSSearchFormLocationsFieldFragment getEGDSSearchFormLocationsFieldFragment() {
            return this.eGDSSearchFormLocationsFieldFragment;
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
            if (!(other instanceof Locations)) {
                return false;
            }
            Locations locations = (Locations) other;
            return Intrinsics.m123810e(this.__typename, locations.__typename) && Intrinsics.m123810e(this.eGDSSearchFormLocationsFieldFragment, locations.eGDSSearchFormLocationsFieldFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSSearchFormLocationsFieldFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Locations(__typename=" + this.__typename + ", eGDSSearchFormLocationsFieldFragment=" + this.eGDSSearchFormLocationsFieldFragment + ")";
        }
    }

    /* compiled from: FlightSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lc10/a$j;", "", "", "__typename", "Ll10/v0;", "eGDSSearchPlaybackFragment", "<init>", "(Ljava/lang/String;Ll10/v0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll10/v0;", "()Ll10/v0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c10.a$j, reason: from toString */
    public static final /* data */ class Playback {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSSearchPlaybackFragment eGDSSearchPlaybackFragment;

        public Playback(@NotNull String __typename, @NotNull EGDSSearchPlaybackFragment eGDSSearchPlaybackFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSSearchPlaybackFragment, "eGDSSearchPlaybackFragment");
            this.__typename = __typename;
            this.eGDSSearchPlaybackFragment = eGDSSearchPlaybackFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSSearchPlaybackFragment getEGDSSearchPlaybackFragment() {
            return this.eGDSSearchPlaybackFragment;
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
            if (!(other instanceof Playback)) {
                return false;
            }
            Playback playback = (Playback) other;
            return Intrinsics.m123810e(this.__typename, playback.__typename) && Intrinsics.m123810e(this.eGDSSearchPlaybackFragment, playback.eGDSSearchPlaybackFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSSearchPlaybackFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Playback(__typename=" + this.__typename + ", eGDSSearchPlaybackFragment=" + this.eGDSSearchPlaybackFragment + ")";
        }
    }

    /* compiled from: FlightSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lc10/a$k;", "", "", "__typename", "Lge/m1;", "egdsButton", "<init>", "(Ljava/lang/String;Lge/m1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/m1;", "()Lge/m1;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c10.a$k, reason: from toString */
    public static final /* data */ class RemoveLeg {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsButton egdsButton;

        public RemoveLeg(@NotNull String __typename, @NotNull EgdsButton egdsButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsButton, "egdsButton");
            this.__typename = __typename;
            this.egdsButton = egdsButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsButton getEgdsButton() {
            return this.egdsButton;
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
            if (!(other instanceof RemoveLeg)) {
                return false;
            }
            RemoveLeg removeLeg = (RemoveLeg) other;
            return Intrinsics.m123810e(this.__typename, removeLeg.__typename) && Intrinsics.m123810e(this.egdsButton, removeLeg.egdsButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "RemoveLeg(__typename=" + this.__typename + ", egdsButton=" + this.egdsButton + ")";
        }
    }

    /* compiled from: FlightSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lc10/a$l;", "", "", "__typename", "Ll10/c0;", "eGDSSearchFormButtonFragment", "<init>", "(Ljava/lang/String;Ll10/c0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll10/c0;", "()Ll10/c0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c10.a$l, reason: from toString */
    public static final /* data */ class Search {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EGDSSearchFormButtonFragment eGDSSearchFormButtonFragment;

        public Search(@NotNull String __typename, EGDSSearchFormButtonFragment eGDSSearchFormButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.eGDSSearchFormButtonFragment = eGDSSearchFormButtonFragment;
        }

        /* renamed from: a, reason: from getter */
        public final EGDSSearchFormButtonFragment getEGDSSearchFormButtonFragment() {
            return this.eGDSSearchFormButtonFragment;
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
            if (!(other instanceof Search)) {
                return false;
            }
            Search search = (Search) other;
            return Intrinsics.m123810e(this.__typename, search.__typename) && Intrinsics.m123810e(this.eGDSSearchFormButtonFragment, search.eGDSSearchFormButtonFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EGDSSearchFormButtonFragment eGDSSearchFormButtonFragment = this.eGDSSearchFormButtonFragment;
            return iHashCode + (eGDSSearchFormButtonFragment == null ? 0 : eGDSSearchFormButtonFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "Search(__typename=" + this.__typename + ", eGDSSearchFormButtonFragment=" + this.eGDSSearchFormButtonFragment + ")";
        }
    }

    /* compiled from: FlightSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lc10/a$m;", "", "", "__typename", "Lc10/a$c;", "datePrefillImpression", "<init>", "(Ljava/lang/String;Lc10/a$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lc10/a$c;", "()Lc10/a$c;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c10.a$m, reason: from toString */
    public static final /* data */ class SearchFormAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final DatePrefillImpression datePrefillImpression;

        public SearchFormAnalytics(@NotNull String __typename, DatePrefillImpression datePrefillImpression) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.datePrefillImpression = datePrefillImpression;
        }

        /* renamed from: a, reason: from getter */
        public final DatePrefillImpression getDatePrefillImpression() {
            return this.datePrefillImpression;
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
            if (!(other instanceof SearchFormAnalytics)) {
                return false;
            }
            SearchFormAnalytics searchFormAnalytics = (SearchFormAnalytics) other;
            return Intrinsics.m123810e(this.__typename, searchFormAnalytics.__typename) && Intrinsics.m123810e(this.datePrefillImpression, searchFormAnalytics.datePrefillImpression);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            DatePrefillImpression datePrefillImpression = this.datePrefillImpression;
            return iHashCode + (datePrefillImpression == null ? 0 : datePrefillImpression.hashCode());
        }

        @NotNull
        public String toString() {
            return "SearchFormAnalytics(__typename=" + this.__typename + ", datePrefillImpression=" + this.datePrefillImpression + ")";
        }
    }

    /* compiled from: FlightSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lc10/a$n;", "", "", "__typename", "Ln10/a0;", "searchLocationFragment", "<init>", "(Ljava/lang/String;Ln10/a0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ln10/a0;", "()Ln10/a0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c10.a$n, reason: from toString */
    public static final /* data */ class SearchLocation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SearchLocationFragment searchLocationFragment;

        public SearchLocation(@NotNull String __typename, @NotNull SearchLocationFragment searchLocationFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(searchLocationFragment, "searchLocationFragment");
            this.__typename = __typename;
            this.searchLocationFragment = searchLocationFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SearchLocationFragment getSearchLocationFragment() {
            return this.searchLocationFragment;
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
            if (!(other instanceof SearchLocation)) {
                return false;
            }
            SearchLocation searchLocation = (SearchLocation) other;
            return Intrinsics.m123810e(this.__typename, searchLocation.__typename) && Intrinsics.m123810e(this.searchLocationFragment, searchLocation.searchLocationFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.searchLocationFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SearchLocation(__typename=" + this.__typename + ", searchLocationFragment=" + this.searchLocationFragment + ")";
        }
    }

    /* compiled from: FlightSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lc10/a$o;", "", "", "__typename", "Lz10/p0;", "softPackagesFragment", "<init>", "(Ljava/lang/String;Lz10/p0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lz10/p0;", "()Lz10/p0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c10.a$o, reason: from toString */
    public static final /* data */ class SoftPackages {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SoftPackagesFragment softPackagesFragment;

        public SoftPackages(@NotNull String __typename, @NotNull SoftPackagesFragment softPackagesFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(softPackagesFragment, "softPackagesFragment");
            this.__typename = __typename;
            this.softPackagesFragment = softPackagesFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SoftPackagesFragment getSoftPackagesFragment() {
            return this.softPackagesFragment;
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
            if (!(other instanceof SoftPackages)) {
                return false;
            }
            SoftPackages softPackages = (SoftPackages) other;
            return Intrinsics.m123810e(this.__typename, softPackages.__typename) && Intrinsics.m123810e(this.softPackagesFragment, softPackages.softPackagesFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.softPackagesFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SoftPackages(__typename=" + this.__typename + ", softPackagesFragment=" + this.softPackagesFragment + ")";
        }
    }

    /* compiled from: FlightSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lc10/a$p;", "", "", "__typename", "Lq10/r1;", "flightSearchFormTravelersCompositionFragment", "<init>", "(Ljava/lang/String;Lq10/r1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lq10/r1;", "()Lq10/r1;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c10.a$p, reason: from toString */
    public static final /* data */ class TravelersComposition {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightSearchFormTravelersCompositionFragment flightSearchFormTravelersCompositionFragment;

        public TravelersComposition(@NotNull String __typename, @NotNull FlightSearchFormTravelersCompositionFragment flightSearchFormTravelersCompositionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightSearchFormTravelersCompositionFragment, "flightSearchFormTravelersCompositionFragment");
            this.__typename = __typename;
            this.flightSearchFormTravelersCompositionFragment = flightSearchFormTravelersCompositionFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightSearchFormTravelersCompositionFragment getFlightSearchFormTravelersCompositionFragment() {
            return this.flightSearchFormTravelersCompositionFragment;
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
            if (!(other instanceof TravelersComposition)) {
                return false;
            }
            TravelersComposition travelersComposition = (TravelersComposition) other;
            return Intrinsics.m123810e(this.__typename, travelersComposition.__typename) && Intrinsics.m123810e(this.flightSearchFormTravelersCompositionFragment, travelersComposition.flightSearchFormTravelersCompositionFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightSearchFormTravelersCompositionFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "TravelersComposition(__typename=" + this.__typename + ", flightSearchFormTravelersCompositionFragment=" + this.flightSearchFormTravelersCompositionFragment + ")";
        }
    }

    public FlightSearchFormFragment(String str, @NotNull String actionURL, String str2, Integer num, FlightTypeSelector flightTypeSelector, ErrorSummary errorSummary, @NotNull List<Element> elements, Search search, AddLeg addLeg, RemoveLeg removeLeg, LegHeading legHeading, @NotNull List<Leg> legs, SearchLocation searchLocation, SearchFormAnalytics searchFormAnalytics, TravelersComposition travelersComposition, Playback playback, SoftPackages softPackages) {
        Intrinsics.checkNotNullParameter(actionURL, "actionURL");
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(legs, "legs");
        this.egdsElementId = str;
        this.actionURL = actionURL;
        this.localDateFormat = str2;
        this.maxAllowedLegs = num;
        this.flightTypeSelector = flightTypeSelector;
        this.errorSummary = errorSummary;
        this.elements = elements;
        this.search = search;
        this.addLeg = addLeg;
        this.removeLeg = removeLeg;
        this.legHeading = legHeading;
        this.legs = legs;
        this.searchLocation = searchLocation;
        this.searchFormAnalytics = searchFormAnalytics;
        this.travelersComposition = travelersComposition;
        this.playback = playback;
        this.softPackages = softPackages;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getActionURL() {
        return this.actionURL;
    }

    /* renamed from: b, reason: from getter */
    public final AddLeg getAddLeg() {
        return this.addLeg;
    }

    /* renamed from: c, reason: from getter */
    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    @NotNull
    /* renamed from: d */
    public final List<Element> m30911d() {
        return this.elements;
    }

    /* renamed from: e, reason: from getter */
    public final ErrorSummary getErrorSummary() {
        return this.errorSummary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightSearchFormFragment)) {
            return false;
        }
        FlightSearchFormFragment flightSearchFormFragment = (FlightSearchFormFragment) other;
        return Intrinsics.m123810e(this.egdsElementId, flightSearchFormFragment.egdsElementId) && Intrinsics.m123810e(this.actionURL, flightSearchFormFragment.actionURL) && Intrinsics.m123810e(this.localDateFormat, flightSearchFormFragment.localDateFormat) && Intrinsics.m123810e(this.maxAllowedLegs, flightSearchFormFragment.maxAllowedLegs) && Intrinsics.m123810e(this.flightTypeSelector, flightSearchFormFragment.flightTypeSelector) && Intrinsics.m123810e(this.errorSummary, flightSearchFormFragment.errorSummary) && Intrinsics.m123810e(this.elements, flightSearchFormFragment.elements) && Intrinsics.m123810e(this.search, flightSearchFormFragment.search) && Intrinsics.m123810e(this.addLeg, flightSearchFormFragment.addLeg) && Intrinsics.m123810e(this.removeLeg, flightSearchFormFragment.removeLeg) && Intrinsics.m123810e(this.legHeading, flightSearchFormFragment.legHeading) && Intrinsics.m123810e(this.legs, flightSearchFormFragment.legs) && Intrinsics.m123810e(this.searchLocation, flightSearchFormFragment.searchLocation) && Intrinsics.m123810e(this.searchFormAnalytics, flightSearchFormFragment.searchFormAnalytics) && Intrinsics.m123810e(this.travelersComposition, flightSearchFormFragment.travelersComposition) && Intrinsics.m123810e(this.playback, flightSearchFormFragment.playback) && Intrinsics.m123810e(this.softPackages, flightSearchFormFragment.softPackages);
    }

    /* renamed from: f, reason: from getter */
    public final FlightTypeSelector getFlightTypeSelector() {
        return this.flightTypeSelector;
    }

    /* renamed from: g, reason: from getter */
    public final LegHeading getLegHeading() {
        return this.legHeading;
    }

    @NotNull
    /* renamed from: h */
    public final List<Leg> m30915h() {
        return this.legs;
    }

    public int hashCode() {
        String str = this.egdsElementId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.actionURL.hashCode()) * 31;
        String str2 = this.localDateFormat;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.maxAllowedLegs;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        FlightTypeSelector flightTypeSelector = this.flightTypeSelector;
        int iHashCode4 = (iHashCode3 + (flightTypeSelector == null ? 0 : flightTypeSelector.hashCode())) * 31;
        ErrorSummary errorSummary = this.errorSummary;
        int iHashCode5 = (((iHashCode4 + (errorSummary == null ? 0 : errorSummary.hashCode())) * 31) + this.elements.hashCode()) * 31;
        Search search = this.search;
        int iHashCode6 = (iHashCode5 + (search == null ? 0 : search.hashCode())) * 31;
        AddLeg addLeg = this.addLeg;
        int iHashCode7 = (iHashCode6 + (addLeg == null ? 0 : addLeg.hashCode())) * 31;
        RemoveLeg removeLeg = this.removeLeg;
        int iHashCode8 = (iHashCode7 + (removeLeg == null ? 0 : removeLeg.hashCode())) * 31;
        LegHeading legHeading = this.legHeading;
        int iHashCode9 = (((iHashCode8 + (legHeading == null ? 0 : legHeading.hashCode())) * 31) + this.legs.hashCode()) * 31;
        SearchLocation searchLocation = this.searchLocation;
        int iHashCode10 = (iHashCode9 + (searchLocation == null ? 0 : searchLocation.hashCode())) * 31;
        SearchFormAnalytics searchFormAnalytics = this.searchFormAnalytics;
        int iHashCode11 = (iHashCode10 + (searchFormAnalytics == null ? 0 : searchFormAnalytics.hashCode())) * 31;
        TravelersComposition travelersComposition = this.travelersComposition;
        int iHashCode12 = (iHashCode11 + (travelersComposition == null ? 0 : travelersComposition.hashCode())) * 31;
        Playback playback = this.playback;
        int iHashCode13 = (iHashCode12 + (playback == null ? 0 : playback.hashCode())) * 31;
        SoftPackages softPackages = this.softPackages;
        return iHashCode13 + (softPackages != null ? softPackages.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final String getLocalDateFormat() {
        return this.localDateFormat;
    }

    /* renamed from: j, reason: from getter */
    public final Integer getMaxAllowedLegs() {
        return this.maxAllowedLegs;
    }

    /* renamed from: k, reason: from getter */
    public final Playback getPlayback() {
        return this.playback;
    }

    /* renamed from: l, reason: from getter */
    public final RemoveLeg getRemoveLeg() {
        return this.removeLeg;
    }

    /* renamed from: m, reason: from getter */
    public final Search getSearch() {
        return this.search;
    }

    /* renamed from: n, reason: from getter */
    public final SearchFormAnalytics getSearchFormAnalytics() {
        return this.searchFormAnalytics;
    }

    /* renamed from: o, reason: from getter */
    public final SearchLocation getSearchLocation() {
        return this.searchLocation;
    }

    /* renamed from: p, reason: from getter */
    public final SoftPackages getSoftPackages() {
        return this.softPackages;
    }

    /* renamed from: q, reason: from getter */
    public final TravelersComposition getTravelersComposition() {
        return this.travelersComposition;
    }

    @NotNull
    public String toString() {
        return "FlightSearchFormFragment(egdsElementId=" + this.egdsElementId + ", actionURL=" + this.actionURL + ", localDateFormat=" + this.localDateFormat + ", maxAllowedLegs=" + this.maxAllowedLegs + ", flightTypeSelector=" + this.flightTypeSelector + ", errorSummary=" + this.errorSummary + ", elements=" + this.elements + ", search=" + this.search + ", addLeg=" + this.addLeg + ", removeLeg=" + this.removeLeg + ", legHeading=" + this.legHeading + ", legs=" + this.legs + ", searchLocation=" + this.searchLocation + ", searchFormAnalytics=" + this.searchFormAnalytics + ", travelersComposition=" + this.travelersComposition + ", playback=" + this.playback + ", softPackages=" + this.softPackages + ")";
    }
}
