package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsJourneyDetails;
import p714wr.FareDetailsFragment;
import p714wr.FlightDetailsDialogFragment;
import p714wr.FlightsExperienceDialogTriggerFragment;
import p714wr.FlightsToggle;

/* compiled from: FlightsJourneyDetailsFragment.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001:\u0006\u001b\u0017\u0015\u0013\u001c\u0019B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, m122960d2 = {"Lre/tv;", "Lma/m0;", "Lre/tv$c;", "fareDetails", "Lre/tv$e;", "flightsJourneyInformation", "<init>", "(Lre/tv$c;Lre/tv$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lre/tv$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lre/tv$c;", "e", "Lre/tv$e;", "b", "()Lre/tv$e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.tv, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class FlightsJourneyDetailsFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final FareDetails fareDetails;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final FlightsJourneyInformation flightsJourneyInformation;

    /* compiled from: FlightsJourneyDetailsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/tv$a;", "", "", "__typename", "Lwr/pg;", "flightsToggle", "<init>", "(Ljava/lang/String;Lwr/pg;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/pg;", "()Lwr/pg;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.tv$a, reason: from toString */
    public static final /* data */ class Details {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsToggle flightsToggle;

        public Details(@NotNull String __typename, @NotNull FlightsToggle flightsToggle) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsToggle, "flightsToggle");
            this.__typename = __typename;
            this.flightsToggle = flightsToggle;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsToggle getFlightsToggle() {
            return this.flightsToggle;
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
            if (!(other instanceof Details)) {
                return false;
            }
            Details details = (Details) other;
            return Intrinsics.m123810e(this.__typename, details.__typename) && Intrinsics.m123810e(this.flightsToggle, details.flightsToggle);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsToggle.hashCode();
        }

        @NotNull
        public String toString() {
            return "Details(__typename=" + this.__typename + ", flightsToggle=" + this.flightsToggle + ")";
        }
    }

    /* compiled from: FlightsJourneyDetailsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/tv$b;", "", "", "__typename", "Lwr/i2;", "flightDetailsDialogFragment", "<init>", "(Ljava/lang/String;Lwr/i2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/i2;", "()Lwr/i2;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.tv$b, reason: from toString */
    public static final /* data */ class Dialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightDetailsDialogFragment flightDetailsDialogFragment;

        public Dialog(@NotNull String __typename, @NotNull FlightDetailsDialogFragment flightDetailsDialogFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightDetailsDialogFragment, "flightDetailsDialogFragment");
            this.__typename = __typename;
            this.flightDetailsDialogFragment = flightDetailsDialogFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightDetailsDialogFragment getFlightDetailsDialogFragment() {
            return this.flightDetailsDialogFragment;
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
            if (!(other instanceof Dialog)) {
                return false;
            }
            Dialog dialog = (Dialog) other;
            return Intrinsics.m123810e(this.__typename, dialog.__typename) && Intrinsics.m123810e(this.flightDetailsDialogFragment, dialog.flightDetailsDialogFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightDetailsDialogFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Dialog(__typename=" + this.__typename + ", flightDetailsDialogFragment=" + this.flightDetailsDialogFragment + ")";
        }
    }

    /* compiled from: FlightsJourneyDetailsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/tv$c;", "", "", "__typename", "Lwr/j1;", "fareDetailsFragment", "<init>", "(Ljava/lang/String;Lwr/j1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/j1;", "()Lwr/j1;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.tv$c, reason: from toString */
    public static final /* data */ class FareDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FareDetailsFragment fareDetailsFragment;

        public FareDetails(@NotNull String __typename, @NotNull FareDetailsFragment fareDetailsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(fareDetailsFragment, "fareDetailsFragment");
            this.__typename = __typename;
            this.fareDetailsFragment = fareDetailsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FareDetailsFragment getFareDetailsFragment() {
            return this.fareDetailsFragment;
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
            if (!(other instanceof FareDetails)) {
                return false;
            }
            FareDetails fareDetails = (FareDetails) other;
            return Intrinsics.m123810e(this.__typename, fareDetails.__typename) && Intrinsics.m123810e(this.fareDetailsFragment, fareDetails.fareDetailsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.fareDetailsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "FareDetails(__typename=" + this.__typename + ", fareDetailsFragment=" + this.fareDetailsFragment + ")";
        }
    }

    /* compiled from: FlightsJourneyDetailsFragment.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u001c\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0015\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010 \u001a\u0004\b\u0018\u0010!¨\u0006\""}, m122960d2 = {"Lre/tv$d;", "", "", "__typename", "Lre/tv$f;", "trigger", "Lre/tv$b;", "dialog", "Llq/r8;", "flightsJourneyDetails", "<init>", "(Ljava/lang/String;Lre/tv$f;Lre/tv$b;Llq/r8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lre/tv$f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lre/tv$f;", "Lre/tv$b;", "()Lre/tv$b;", "getDialog$annotations", "()V", "Llq/r8;", "()Llq/r8;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.tv$d, reason: from toString */
    public static final /* data */ class FlightJourneyDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Trigger trigger;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Dialog dialog;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final FlightsJourneyDetails flightsJourneyDetails;

        public FlightJourneyDetails(@NotNull String __typename, Trigger trigger, Dialog dialog, FlightsJourneyDetails flightsJourneyDetails) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.trigger = trigger;
            this.dialog = dialog;
            this.flightsJourneyDetails = flightsJourneyDetails;
        }

        /* renamed from: a, reason: from getter */
        public final Dialog getDialog() {
            return this.dialog;
        }

        /* renamed from: b, reason: from getter */
        public final FlightsJourneyDetails getFlightsJourneyDetails() {
            return this.flightsJourneyDetails;
        }

        /* renamed from: c, reason: from getter */
        public final Trigger getTrigger() {
            return this.trigger;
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
            if (!(other instanceof FlightJourneyDetails)) {
                return false;
            }
            FlightJourneyDetails flightJourneyDetails = (FlightJourneyDetails) other;
            return Intrinsics.m123810e(this.__typename, flightJourneyDetails.__typename) && Intrinsics.m123810e(this.trigger, flightJourneyDetails.trigger) && Intrinsics.m123810e(this.dialog, flightJourneyDetails.dialog) && Intrinsics.m123810e(this.flightsJourneyDetails, flightJourneyDetails.flightsJourneyDetails);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            Trigger trigger = this.trigger;
            int iHashCode2 = (iHashCode + (trigger == null ? 0 : trigger.hashCode())) * 31;
            Dialog dialog = this.dialog;
            int iHashCode3 = (iHashCode2 + (dialog == null ? 0 : dialog.hashCode())) * 31;
            FlightsJourneyDetails flightsJourneyDetails = this.flightsJourneyDetails;
            return iHashCode3 + (flightsJourneyDetails != null ? flightsJourneyDetails.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FlightJourneyDetails(__typename=" + this.__typename + ", trigger=" + this.trigger + ", dialog=" + this.dialog + ", flightsJourneyDetails=" + this.flightsJourneyDetails + ")";
        }
    }

    /* compiled from: FlightsJourneyDetailsFragment.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lre/tv$e;", "", "Lre/tv$a;", "details", "Lre/tv$d;", "flightJourneyDetails", "<init>", "(Lre/tv$a;Lre/tv$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lre/tv$a;", "()Lre/tv$a;", "b", "Lre/tv$d;", "()Lre/tv$d;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.tv$e, reason: from toString */
    public static final /* data */ class FlightsJourneyInformation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Details details;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightJourneyDetails flightJourneyDetails;

        public FlightsJourneyInformation(Details details, @NotNull FlightJourneyDetails flightJourneyDetails) {
            Intrinsics.checkNotNullParameter(flightJourneyDetails, "flightJourneyDetails");
            this.details = details;
            this.flightJourneyDetails = flightJourneyDetails;
        }

        /* renamed from: a, reason: from getter */
        public final Details getDetails() {
            return this.details;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final FlightJourneyDetails getFlightJourneyDetails() {
            return this.flightJourneyDetails;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightsJourneyInformation)) {
                return false;
            }
            FlightsJourneyInformation flightsJourneyInformation = (FlightsJourneyInformation) other;
            return Intrinsics.m123810e(this.details, flightsJourneyInformation.details) && Intrinsics.m123810e(this.flightJourneyDetails, flightsJourneyInformation.flightJourneyDetails);
        }

        public int hashCode() {
            Details details = this.details;
            return ((details == null ? 0 : details.hashCode()) * 31) + this.flightJourneyDetails.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsJourneyInformation(details=" + this.details + ", flightJourneyDetails=" + this.flightJourneyDetails + ")";
        }
    }

    /* compiled from: FlightsJourneyDetailsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/tv$f;", "", "", "__typename", "Lwr/i7;", "flightsExperienceDialogTriggerFragment", "<init>", "(Ljava/lang/String;Lwr/i7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/i7;", "()Lwr/i7;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.tv$f, reason: from toString */
    public static final /* data */ class Trigger {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsExperienceDialogTriggerFragment flightsExperienceDialogTriggerFragment;

        public Trigger(@NotNull String __typename, @NotNull FlightsExperienceDialogTriggerFragment flightsExperienceDialogTriggerFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsExperienceDialogTriggerFragment, "flightsExperienceDialogTriggerFragment");
            this.__typename = __typename;
            this.flightsExperienceDialogTriggerFragment = flightsExperienceDialogTriggerFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsExperienceDialogTriggerFragment getFlightsExperienceDialogTriggerFragment() {
            return this.flightsExperienceDialogTriggerFragment;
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
            if (!(other instanceof Trigger)) {
                return false;
            }
            Trigger trigger = (Trigger) other;
            return Intrinsics.m123810e(this.__typename, trigger.__typename) && Intrinsics.m123810e(this.flightsExperienceDialogTriggerFragment, trigger.flightsExperienceDialogTriggerFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsExperienceDialogTriggerFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Trigger(__typename=" + this.__typename + ", flightsExperienceDialogTriggerFragment=" + this.flightsExperienceDialogTriggerFragment + ")";
        }
    }

    public FlightsJourneyDetailsFragment(@NotNull FareDetails fareDetails, FlightsJourneyInformation flightsJourneyInformation) {
        Intrinsics.checkNotNullParameter(fareDetails, "fareDetails");
        this.fareDetails = fareDetails;
        this.flightsJourneyInformation = flightsJourneyInformation;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final FareDetails getFareDetails() {
        return this.fareDetails;
    }

    /* renamed from: b, reason: from getter */
    public final FlightsJourneyInformation getFlightsJourneyInformation() {
        return this.flightsJourneyInformation;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsJourneyDetailsFragment)) {
            return false;
        }
        FlightsJourneyDetailsFragment flightsJourneyDetailsFragment = (FlightsJourneyDetailsFragment) other;
        return Intrinsics.m123810e(this.fareDetails, flightsJourneyDetailsFragment.fareDetails) && Intrinsics.m123810e(this.flightsJourneyInformation, flightsJourneyDetailsFragment.flightsJourneyInformation);
    }

    public int hashCode() {
        int iHashCode = this.fareDetails.hashCode() * 31;
        FlightsJourneyInformation flightsJourneyInformation = this.flightsJourneyInformation;
        return iHashCode + (flightsJourneyInformation == null ? 0 : flightsJourneyInformation.hashCode());
    }

    @NotNull
    public String toString() {
        return "FlightsJourneyDetailsFragment(fareDetails=" + this.fareDetails + ", flightsJourneyInformation=" + this.flightsJourneyInformation + ")";
    }
}
