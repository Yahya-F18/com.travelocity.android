package e20;

import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j10.EgdsSearchFormDatePickerField;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l10.EGDSErrorSummaryFragment;
import l10.EGDSSearchFormButtonFragment;
import l10.EGDSSearchFormLocationsFieldFragment;
import l10.EGDSSearchPlaybackFragment;
import l10.EgdsSearchFormInputField;
import ma.InterfaceC46486m0;
import n10.EgdsSearchFormLocationField;
import n10.SearchLocationFragment;
import org.jetbrains.annotations.NotNull;
import q10.EgdsSearchFormTravelersField;

/* compiled from: PackagesSearchFormFragment.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001:\u0007 $&\".)\u001eBQ\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\"\u0010+R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b)\u00102R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b\u001e\u00105¨\u00066"}, m122960d2 = {"Le20/a;", "Lma/m0;", "Le20/a$c;", "packageSelection", "", "Le20/a$a;", "elements", "Le20/a$f;", ClickstreamConstants.SEARCH_CATEGORY, "Le20/a$e;", "playback", "Le20/a$b;", "errorSummary", "Le20/a$g;", "searchLocation", "Le20/a$d;", "partialStay", "<init>", "(Le20/a$c;Ljava/util/List;Le20/a$f;Le20/a$e;Le20/a$b;Le20/a$g;Le20/a$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Le20/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Le20/a$c;", "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Le20/a$f;", "()Le20/a$f;", "g", "Le20/a$e;", "()Le20/a$e;", "h", "Le20/a$b;", "b", "()Le20/a$b;", "i", "Le20/a$g;", "()Le20/a$g;", "j", "Le20/a$d;", "()Le20/a$d;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e20.a, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class PackagesSearchFormFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final PackageSelection packageSelection;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Element> elements;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Search search;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Playback playback;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final ErrorSummary errorSummary;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final SearchLocation searchLocation;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final PartialStay partialStay;

    /* compiled from: PackagesSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0019\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010#\u001a\u0004\b\u001c\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u001b\u0010(\u001a\u0004\b \u0010)¨\u0006*"}, m122960d2 = {"Le20/a$a;", "", "", "__typename", "Ln10/a;", "egdsSearchFormLocationField", "Ll10/j0;", "eGDSSearchFormLocationsFieldFragment", "Lj10/f0;", "egdsSearchFormDatePickerField", "Lq10/k1;", "egdsSearchFormTravelersField", "Ll10/q1;", "egdsSearchFormInputField", "<init>", "(Ljava/lang/String;Ln10/a;Ll10/j0;Lj10/f0;Lq10/k1;Ll10/q1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", "Ln10/a;", "d", "()Ln10/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ll10/j0;", "()Ll10/j0;", "Lj10/f0;", "()Lj10/f0;", "e", "Lq10/k1;", "()Lq10/k1;", "Ll10/q1;", "()Ll10/q1;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e20.a$a, reason: from toString */
    public static final /* data */ class Element {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsSearchFormLocationField egdsSearchFormLocationField;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final EGDSSearchFormLocationsFieldFragment eGDSSearchFormLocationsFieldFragment;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final EgdsSearchFormDatePickerField egdsSearchFormDatePickerField;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final EgdsSearchFormTravelersField egdsSearchFormTravelersField;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final EgdsSearchFormInputField egdsSearchFormInputField;

        public Element(@NotNull String __typename, EgdsSearchFormLocationField egdsSearchFormLocationField, EGDSSearchFormLocationsFieldFragment eGDSSearchFormLocationsFieldFragment, EgdsSearchFormDatePickerField egdsSearchFormDatePickerField, EgdsSearchFormTravelersField egdsSearchFormTravelersField, EgdsSearchFormInputField egdsSearchFormInputField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsSearchFormLocationField = egdsSearchFormLocationField;
            this.eGDSSearchFormLocationsFieldFragment = eGDSSearchFormLocationsFieldFragment;
            this.egdsSearchFormDatePickerField = egdsSearchFormDatePickerField;
            this.egdsSearchFormTravelersField = egdsSearchFormTravelersField;
            this.egdsSearchFormInputField = egdsSearchFormInputField;
        }

        /* renamed from: a, reason: from getter */
        public final EGDSSearchFormLocationsFieldFragment getEGDSSearchFormLocationsFieldFragment() {
            return this.eGDSSearchFormLocationsFieldFragment;
        }

        /* renamed from: b, reason: from getter */
        public final EgdsSearchFormDatePickerField getEgdsSearchFormDatePickerField() {
            return this.egdsSearchFormDatePickerField;
        }

        /* renamed from: c, reason: from getter */
        public final EgdsSearchFormInputField getEgdsSearchFormInputField() {
            return this.egdsSearchFormInputField;
        }

        /* renamed from: d, reason: from getter */
        public final EgdsSearchFormLocationField getEgdsSearchFormLocationField() {
            return this.egdsSearchFormLocationField;
        }

        /* renamed from: e, reason: from getter */
        public final EgdsSearchFormTravelersField getEgdsSearchFormTravelersField() {
            return this.egdsSearchFormTravelersField;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Element)) {
                return false;
            }
            Element element = (Element) other;
            return Intrinsics.m123810e(this.__typename, element.__typename) && Intrinsics.m123810e(this.egdsSearchFormLocationField, element.egdsSearchFormLocationField) && Intrinsics.m123810e(this.eGDSSearchFormLocationsFieldFragment, element.eGDSSearchFormLocationsFieldFragment) && Intrinsics.m123810e(this.egdsSearchFormDatePickerField, element.egdsSearchFormDatePickerField) && Intrinsics.m123810e(this.egdsSearchFormTravelersField, element.egdsSearchFormTravelersField) && Intrinsics.m123810e(this.egdsSearchFormInputField, element.egdsSearchFormInputField);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsSearchFormLocationField egdsSearchFormLocationField = this.egdsSearchFormLocationField;
            int iHashCode2 = (iHashCode + (egdsSearchFormLocationField == null ? 0 : egdsSearchFormLocationField.hashCode())) * 31;
            EGDSSearchFormLocationsFieldFragment eGDSSearchFormLocationsFieldFragment = this.eGDSSearchFormLocationsFieldFragment;
            int iHashCode3 = (iHashCode2 + (eGDSSearchFormLocationsFieldFragment == null ? 0 : eGDSSearchFormLocationsFieldFragment.hashCode())) * 31;
            EgdsSearchFormDatePickerField egdsSearchFormDatePickerField = this.egdsSearchFormDatePickerField;
            int iHashCode4 = (iHashCode3 + (egdsSearchFormDatePickerField == null ? 0 : egdsSearchFormDatePickerField.hashCode())) * 31;
            EgdsSearchFormTravelersField egdsSearchFormTravelersField = this.egdsSearchFormTravelersField;
            int iHashCode5 = (iHashCode4 + (egdsSearchFormTravelersField == null ? 0 : egdsSearchFormTravelersField.hashCode())) * 31;
            EgdsSearchFormInputField egdsSearchFormInputField = this.egdsSearchFormInputField;
            return iHashCode5 + (egdsSearchFormInputField != null ? egdsSearchFormInputField.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Element(__typename=" + this.__typename + ", egdsSearchFormLocationField=" + this.egdsSearchFormLocationField + ", eGDSSearchFormLocationsFieldFragment=" + this.eGDSSearchFormLocationsFieldFragment + ", egdsSearchFormDatePickerField=" + this.egdsSearchFormDatePickerField + ", egdsSearchFormTravelersField=" + this.egdsSearchFormTravelersField + ", egdsSearchFormInputField=" + this.egdsSearchFormInputField + ")";
        }
    }

    /* compiled from: PackagesSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le20/a$b;", "", "", "__typename", "Ll10/j;", "eGDSErrorSummaryFragment", "<init>", "(Ljava/lang/String;Ll10/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll10/j;", "()Ll10/j;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e20.a$b, reason: from toString */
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

    /* compiled from: PackagesSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le20/a$c;", "", "", "__typename", "Le20/j;", "packagesSearchFormSelectionFragment", "<init>", "(Ljava/lang/String;Le20/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Le20/j;", "()Le20/j;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e20.a$c, reason: from toString */
    public static final /* data */ class PackageSelection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PackagesSearchFormSelectionFragment packagesSearchFormSelectionFragment;

        public PackageSelection(@NotNull String __typename, @NotNull PackagesSearchFormSelectionFragment packagesSearchFormSelectionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(packagesSearchFormSelectionFragment, "packagesSearchFormSelectionFragment");
            this.__typename = __typename;
            this.packagesSearchFormSelectionFragment = packagesSearchFormSelectionFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PackagesSearchFormSelectionFragment getPackagesSearchFormSelectionFragment() {
            return this.packagesSearchFormSelectionFragment;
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
            if (!(other instanceof PackageSelection)) {
                return false;
            }
            PackageSelection packageSelection = (PackageSelection) other;
            return Intrinsics.m123810e(this.__typename, packageSelection.__typename) && Intrinsics.m123810e(this.packagesSearchFormSelectionFragment, packageSelection.packagesSearchFormSelectionFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.packagesSearchFormSelectionFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "PackageSelection(__typename=" + this.__typename + ", packagesSearchFormSelectionFragment=" + this.packagesSearchFormSelectionFragment + ")";
        }
    }

    /* compiled from: PackagesSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le20/a$d;", "", "", "__typename", "Le20/u;", "searchFormPartialStayFragment", "<init>", "(Ljava/lang/String;Le20/u;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Le20/u;", "()Le20/u;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e20.a$d, reason: from toString */
    public static final /* data */ class PartialStay {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SearchFormPartialStayFragment searchFormPartialStayFragment;

        public PartialStay(@NotNull String __typename, @NotNull SearchFormPartialStayFragment searchFormPartialStayFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(searchFormPartialStayFragment, "searchFormPartialStayFragment");
            this.__typename = __typename;
            this.searchFormPartialStayFragment = searchFormPartialStayFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SearchFormPartialStayFragment getSearchFormPartialStayFragment() {
            return this.searchFormPartialStayFragment;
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
            if (!(other instanceof PartialStay)) {
                return false;
            }
            PartialStay partialStay = (PartialStay) other;
            return Intrinsics.m123810e(this.__typename, partialStay.__typename) && Intrinsics.m123810e(this.searchFormPartialStayFragment, partialStay.searchFormPartialStayFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.searchFormPartialStayFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "PartialStay(__typename=" + this.__typename + ", searchFormPartialStayFragment=" + this.searchFormPartialStayFragment + ")";
        }
    }

    /* compiled from: PackagesSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le20/a$e;", "", "", "__typename", "Ll10/v0;", "eGDSSearchPlaybackFragment", "<init>", "(Ljava/lang/String;Ll10/v0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll10/v0;", "()Ll10/v0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e20.a$e, reason: from toString */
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

    /* compiled from: PackagesSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le20/a$f;", "", "", "__typename", "Ll10/c0;", "eGDSSearchFormButtonFragment", "<init>", "(Ljava/lang/String;Ll10/c0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll10/c0;", "()Ll10/c0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e20.a$f, reason: from toString */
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

    /* compiled from: PackagesSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le20/a$g;", "", "", "__typename", "Ln10/a0;", "searchLocationFragment", "<init>", "(Ljava/lang/String;Ln10/a0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ln10/a0;", "()Ln10/a0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e20.a$g, reason: from toString */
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

    public PackagesSearchFormFragment(PackageSelection packageSelection, @NotNull List<Element> elements, Search search, Playback playback, ErrorSummary errorSummary, SearchLocation searchLocation, PartialStay partialStay) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.packageSelection = packageSelection;
        this.elements = elements;
        this.search = search;
        this.playback = playback;
        this.errorSummary = errorSummary;
        this.searchLocation = searchLocation;
        this.partialStay = partialStay;
    }

    @NotNull
    /* renamed from: a */
    public final List<Element> m70129a() {
        return this.elements;
    }

    /* renamed from: b, reason: from getter */
    public final ErrorSummary getErrorSummary() {
        return this.errorSummary;
    }

    /* renamed from: c, reason: from getter */
    public final PackageSelection getPackageSelection() {
        return this.packageSelection;
    }

    /* renamed from: d, reason: from getter */
    public final PartialStay getPartialStay() {
        return this.partialStay;
    }

    /* renamed from: e, reason: from getter */
    public final Playback getPlayback() {
        return this.playback;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackagesSearchFormFragment)) {
            return false;
        }
        PackagesSearchFormFragment packagesSearchFormFragment = (PackagesSearchFormFragment) other;
        return Intrinsics.m123810e(this.packageSelection, packagesSearchFormFragment.packageSelection) && Intrinsics.m123810e(this.elements, packagesSearchFormFragment.elements) && Intrinsics.m123810e(this.search, packagesSearchFormFragment.search) && Intrinsics.m123810e(this.playback, packagesSearchFormFragment.playback) && Intrinsics.m123810e(this.errorSummary, packagesSearchFormFragment.errorSummary) && Intrinsics.m123810e(this.searchLocation, packagesSearchFormFragment.searchLocation) && Intrinsics.m123810e(this.partialStay, packagesSearchFormFragment.partialStay);
    }

    /* renamed from: f, reason: from getter */
    public final Search getSearch() {
        return this.search;
    }

    /* renamed from: g, reason: from getter */
    public final SearchLocation getSearchLocation() {
        return this.searchLocation;
    }

    public int hashCode() {
        PackageSelection packageSelection = this.packageSelection;
        int iHashCode = (((packageSelection == null ? 0 : packageSelection.hashCode()) * 31) + this.elements.hashCode()) * 31;
        Search search = this.search;
        int iHashCode2 = (iHashCode + (search == null ? 0 : search.hashCode())) * 31;
        Playback playback = this.playback;
        int iHashCode3 = (iHashCode2 + (playback == null ? 0 : playback.hashCode())) * 31;
        ErrorSummary errorSummary = this.errorSummary;
        int iHashCode4 = (iHashCode3 + (errorSummary == null ? 0 : errorSummary.hashCode())) * 31;
        SearchLocation searchLocation = this.searchLocation;
        int iHashCode5 = (iHashCode4 + (searchLocation == null ? 0 : searchLocation.hashCode())) * 31;
        PartialStay partialStay = this.partialStay;
        return iHashCode5 + (partialStay != null ? partialStay.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PackagesSearchFormFragment(packageSelection=" + this.packageSelection + ", elements=" + this.elements + ", search=" + this.search + ", playback=" + this.playback + ", errorSummary=" + this.errorSummary + ", searchLocation=" + this.searchLocation + ", partialStay=" + this.partialStay + ")";
    }
}
