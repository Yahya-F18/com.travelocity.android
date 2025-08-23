package ec0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsTextAreaInputField;
import ge.EgdsTextInputFieldFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import t50.TripsUIPrimaryButton;
import t50.TripsUISheetToolbar;
import t50.TripsUIToast;

/* compiled from: TripsUIEditTripFormSheet.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001:\u0006\u001e \"62$BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0015R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0006¢\u0006\f\n\u0004\b \u0010%\u001a\u0004\b\u001e\u0010&R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b)\u0010+\u001a\u0004\b'\u0010,R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b\"\u0010/R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107¨\u00068"}, m122960d2 = {"Lec0/i0;", "Lma/m0;", "Lec0/i0$d;", "toolbar", "", "primary", "", "secondaries", "Lec0/i0$f;", "tripNameInput", "Lec0/i0$e;", "tripDescriptionInput", "Lec0/i0$c;", "submitButton", "Lec0/i0$a;", "errorToast", "Lec0/i0$b;", "primer", "<init>", "(Lec0/i0$d;Ljava/lang/String;Ljava/util/List;Lec0/i0$f;Lec0/i0$e;Lec0/i0$c;Lec0/i0$a;Lec0/i0$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lec0/i0$d;", PhoneLaunchActivity.TAG, "()Lec0/i0$d;", "e", "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", "g", "Lec0/i0$f;", "h", "()Lec0/i0$f;", "Lec0/i0$e;", "()Lec0/i0$e;", "i", "Lec0/i0$c;", "()Lec0/i0$c;", "j", "Lec0/i0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lec0/i0$a;", "k", "Lec0/i0$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lec0/i0$b;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ec0.i0, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIEditTripFormSheet implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Toolbar toolbar;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String primary;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> secondaries;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripNameInput tripNameInput;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripDescriptionInput tripDescriptionInput;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final SubmitButton submitButton;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final ErrorToast errorToast;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final Primer primer;

    /* compiled from: TripsUIEditTripFormSheet.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lec0/i0$a;", "", "", "__typename", "Lt50/r4;", "tripsUIToast", "<init>", "(Ljava/lang/String;Lt50/r4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/r4;", "()Lt50/r4;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ec0.i0$a, reason: from toString */
    public static final /* data */ class ErrorToast {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIToast tripsUIToast;

        public ErrorToast(@NotNull String __typename, @NotNull TripsUIToast tripsUIToast) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIToast, "tripsUIToast");
            this.__typename = __typename;
            this.tripsUIToast = tripsUIToast;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIToast getTripsUIToast() {
            return this.tripsUIToast;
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
            if (!(other instanceof ErrorToast)) {
                return false;
            }
            ErrorToast errorToast = (ErrorToast) other;
            return Intrinsics.m123810e(this.__typename, errorToast.__typename) && Intrinsics.m123810e(this.tripsUIToast, errorToast.tripsUIToast);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIToast.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorToast(__typename=" + this.__typename + ", tripsUIToast=" + this.tripsUIToast + ")";
        }
    }

    /* compiled from: TripsUIEditTripFormSheet.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lec0/i0$b;", "", "", "__typename", "Lec0/q0;", "tripsUIEditTripPrimer", "<init>", "(Ljava/lang/String;Lec0/q0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lec0/q0;", "()Lec0/q0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ec0.i0$b, reason: from toString */
    public static final /* data */ class Primer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIEditTripPrimer tripsUIEditTripPrimer;

        public Primer(@NotNull String __typename, @NotNull TripsUIEditTripPrimer tripsUIEditTripPrimer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIEditTripPrimer, "tripsUIEditTripPrimer");
            this.__typename = __typename;
            this.tripsUIEditTripPrimer = tripsUIEditTripPrimer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIEditTripPrimer getTripsUIEditTripPrimer() {
            return this.tripsUIEditTripPrimer;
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
            if (!(other instanceof Primer)) {
                return false;
            }
            Primer primer = (Primer) other;
            return Intrinsics.m123810e(this.__typename, primer.__typename) && Intrinsics.m123810e(this.tripsUIEditTripPrimer, primer.tripsUIEditTripPrimer);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIEditTripPrimer.hashCode();
        }

        @NotNull
        public String toString() {
            return "Primer(__typename=" + this.__typename + ", tripsUIEditTripPrimer=" + this.tripsUIEditTripPrimer + ")";
        }
    }

    /* compiled from: TripsUIEditTripFormSheet.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lec0/i0$c;", "", "", "__typename", "Lt50/c4;", "tripsUIPrimaryButton", "<init>", "(Ljava/lang/String;Lt50/c4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/c4;", "()Lt50/c4;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ec0.i0$c, reason: from toString */
    public static final /* data */ class SubmitButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIPrimaryButton tripsUIPrimaryButton;

        public SubmitButton(@NotNull String __typename, @NotNull TripsUIPrimaryButton tripsUIPrimaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIPrimaryButton, "tripsUIPrimaryButton");
            this.__typename = __typename;
            this.tripsUIPrimaryButton = tripsUIPrimaryButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIPrimaryButton getTripsUIPrimaryButton() {
            return this.tripsUIPrimaryButton;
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
            if (!(other instanceof SubmitButton)) {
                return false;
            }
            SubmitButton submitButton = (SubmitButton) other;
            return Intrinsics.m123810e(this.__typename, submitButton.__typename) && Intrinsics.m123810e(this.tripsUIPrimaryButton, submitButton.tripsUIPrimaryButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIPrimaryButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "SubmitButton(__typename=" + this.__typename + ", tripsUIPrimaryButton=" + this.tripsUIPrimaryButton + ")";
        }
    }

    /* compiled from: TripsUIEditTripFormSheet.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lec0/i0$d;", "", "", "__typename", "Lt50/g4;", "tripsUISheetToolbar", "<init>", "(Ljava/lang/String;Lt50/g4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/g4;", "()Lt50/g4;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ec0.i0$d, reason: from toString */
    public static final /* data */ class Toolbar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUISheetToolbar tripsUISheetToolbar;

        public Toolbar(@NotNull String __typename, @NotNull TripsUISheetToolbar tripsUISheetToolbar) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUISheetToolbar, "tripsUISheetToolbar");
            this.__typename = __typename;
            this.tripsUISheetToolbar = tripsUISheetToolbar;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUISheetToolbar getTripsUISheetToolbar() {
            return this.tripsUISheetToolbar;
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
            if (!(other instanceof Toolbar)) {
                return false;
            }
            Toolbar toolbar = (Toolbar) other;
            return Intrinsics.m123810e(this.__typename, toolbar.__typename) && Intrinsics.m123810e(this.tripsUISheetToolbar, toolbar.tripsUISheetToolbar);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUISheetToolbar.hashCode();
        }

        @NotNull
        public String toString() {
            return "Toolbar(__typename=" + this.__typename + ", tripsUISheetToolbar=" + this.tripsUISheetToolbar + ")";
        }
    }

    /* compiled from: TripsUIEditTripFormSheet.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lec0/i0$e;", "", "", "__typename", "Lge/f9;", "egdsTextAreaInputField", "<init>", "(Ljava/lang/String;Lge/f9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/f9;", "()Lge/f9;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ec0.i0$e, reason: from toString */
    public static final /* data */ class TripDescriptionInput {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsTextAreaInputField egdsTextAreaInputField;

        public TripDescriptionInput(@NotNull String __typename, @NotNull EgdsTextAreaInputField egdsTextAreaInputField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsTextAreaInputField, "egdsTextAreaInputField");
            this.__typename = __typename;
            this.egdsTextAreaInputField = egdsTextAreaInputField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsTextAreaInputField getEgdsTextAreaInputField() {
            return this.egdsTextAreaInputField;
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
            if (!(other instanceof TripDescriptionInput)) {
                return false;
            }
            TripDescriptionInput tripDescriptionInput = (TripDescriptionInput) other;
            return Intrinsics.m123810e(this.__typename, tripDescriptionInput.__typename) && Intrinsics.m123810e(this.egdsTextAreaInputField, tripDescriptionInput.egdsTextAreaInputField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsTextAreaInputField.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripDescriptionInput(__typename=" + this.__typename + ", egdsTextAreaInputField=" + this.egdsTextAreaInputField + ")";
        }
    }

    /* compiled from: TripsUIEditTripFormSheet.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lec0/i0$f;", "", "", "__typename", "Lge/ca;", "egdsTextInputFieldFragment", "<init>", "(Ljava/lang/String;Lge/ca;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/ca;", "()Lge/ca;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ec0.i0$f, reason: from toString */
    public static final /* data */ class TripNameInput {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsTextInputFieldFragment egdsTextInputFieldFragment;

        public TripNameInput(@NotNull String __typename, @NotNull EgdsTextInputFieldFragment egdsTextInputFieldFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsTextInputFieldFragment, "egdsTextInputFieldFragment");
            this.__typename = __typename;
            this.egdsTextInputFieldFragment = egdsTextInputFieldFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsTextInputFieldFragment getEgdsTextInputFieldFragment() {
            return this.egdsTextInputFieldFragment;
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
            if (!(other instanceof TripNameInput)) {
                return false;
            }
            TripNameInput tripNameInput = (TripNameInput) other;
            return Intrinsics.m123810e(this.__typename, tripNameInput.__typename) && Intrinsics.m123810e(this.egdsTextInputFieldFragment, tripNameInput.egdsTextInputFieldFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsTextInputFieldFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripNameInput(__typename=" + this.__typename + ", egdsTextInputFieldFragment=" + this.egdsTextInputFieldFragment + ")";
        }
    }

    public TripsUIEditTripFormSheet(@NotNull Toolbar toolbar, @NotNull String primary, @NotNull List<String> secondaries, @NotNull TripNameInput tripNameInput, @NotNull TripDescriptionInput tripDescriptionInput, @NotNull SubmitButton submitButton, @NotNull ErrorToast errorToast, @NotNull Primer primer) {
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(secondaries, "secondaries");
        Intrinsics.checkNotNullParameter(tripNameInput, "tripNameInput");
        Intrinsics.checkNotNullParameter(tripDescriptionInput, "tripDescriptionInput");
        Intrinsics.checkNotNullParameter(submitButton, "submitButton");
        Intrinsics.checkNotNullParameter(errorToast, "errorToast");
        Intrinsics.checkNotNullParameter(primer, "primer");
        this.toolbar = toolbar;
        this.primary = primary;
        this.secondaries = secondaries;
        this.tripNameInput = tripNameInput;
        this.tripDescriptionInput = tripDescriptionInput;
        this.submitButton = submitButton;
        this.errorToast = errorToast;
        this.primer = primer;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ErrorToast getErrorToast() {
        return this.errorToast;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Primer getPrimer() {
        return this.primer;
    }

    @NotNull
    /* renamed from: d */
    public final List<String> m72421d() {
        return this.secondaries;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final SubmitButton getSubmitButton() {
        return this.submitButton;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIEditTripFormSheet)) {
            return false;
        }
        TripsUIEditTripFormSheet tripsUIEditTripFormSheet = (TripsUIEditTripFormSheet) other;
        return Intrinsics.m123810e(this.toolbar, tripsUIEditTripFormSheet.toolbar) && Intrinsics.m123810e(this.primary, tripsUIEditTripFormSheet.primary) && Intrinsics.m123810e(this.secondaries, tripsUIEditTripFormSheet.secondaries) && Intrinsics.m123810e(this.tripNameInput, tripsUIEditTripFormSheet.tripNameInput) && Intrinsics.m123810e(this.tripDescriptionInput, tripsUIEditTripFormSheet.tripDescriptionInput) && Intrinsics.m123810e(this.submitButton, tripsUIEditTripFormSheet.submitButton) && Intrinsics.m123810e(this.errorToast, tripsUIEditTripFormSheet.errorToast) && Intrinsics.m123810e(this.primer, tripsUIEditTripFormSheet.primer);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final Toolbar getToolbar() {
        return this.toolbar;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final TripDescriptionInput getTripDescriptionInput() {
        return this.tripDescriptionInput;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final TripNameInput getTripNameInput() {
        return this.tripNameInput;
    }

    public int hashCode() {
        return (((((((((((((this.toolbar.hashCode() * 31) + this.primary.hashCode()) * 31) + this.secondaries.hashCode()) * 31) + this.tripNameInput.hashCode()) * 31) + this.tripDescriptionInput.hashCode()) * 31) + this.submitButton.hashCode()) * 31) + this.errorToast.hashCode()) * 31) + this.primer.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsUIEditTripFormSheet(toolbar=" + this.toolbar + ", primary=" + this.primary + ", secondaries=" + this.secondaries + ", tripNameInput=" + this.tripNameInput + ", tripDescriptionInput=" + this.tripDescriptionInput + ", submitButton=" + this.submitButton + ", errorToast=" + this.errorToast + ", primer=" + this.primer + ")";
    }
}
