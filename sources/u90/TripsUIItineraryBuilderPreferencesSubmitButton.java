package u90;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import t50.TripsUIPrimaryButton;
import t50.TripsUIToast;

/* compiled from: TripsUIItineraryBuilderPreferencesSubmitButton.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0017\u001b\u001fB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lu90/p2;", "Lma/m0;", "Lu90/p2$a;", "button", "Lu90/p2$c;", "primer", "Lu90/p2$b;", "errorToast", "<init>", "(Lu90/p2$a;Lu90/p2$c;Lu90/p2$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lu90/p2$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lu90/p2$a;", "e", "Lu90/p2$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lu90/p2$c;", PhoneLaunchActivity.TAG, "Lu90/p2$b;", "b", "()Lu90/p2$b;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u90.p2, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIItineraryBuilderPreferencesSubmitButton implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Button button;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Primer primer;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final ErrorToast errorToast;

    /* compiled from: TripsUIItineraryBuilderPreferencesSubmitButton.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lu90/p2$a;", "", "", "__typename", "Lt50/c4;", "tripsUIPrimaryButton", "<init>", "(Ljava/lang/String;Lt50/c4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/c4;", "()Lt50/c4;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u90.p2$a, reason: from toString */
    public static final /* data */ class Button {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIPrimaryButton tripsUIPrimaryButton;

        public Button(@NotNull String __typename, @NotNull TripsUIPrimaryButton tripsUIPrimaryButton) {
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
            if (!(other instanceof Button)) {
                return false;
            }
            Button button = (Button) other;
            return Intrinsics.m123810e(this.__typename, button.__typename) && Intrinsics.m123810e(this.tripsUIPrimaryButton, button.tripsUIPrimaryButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIPrimaryButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "Button(__typename=" + this.__typename + ", tripsUIPrimaryButton=" + this.tripsUIPrimaryButton + ")";
        }
    }

    /* compiled from: TripsUIItineraryBuilderPreferencesSubmitButton.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lu90/p2$b;", "", "", "__typename", "Lt50/r4;", "tripsUIToast", "<init>", "(Ljava/lang/String;Lt50/r4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/r4;", "()Lt50/r4;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u90.p2$b, reason: from toString */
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

    /* compiled from: TripsUIItineraryBuilderPreferencesSubmitButton.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lu90/p2$c;", "", "", "__typename", "Lu90/d0;", "tripsUICreateTripItineraryTemplatePrimer", "<init>", "(Ljava/lang/String;Lu90/d0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lu90/d0;", "()Lu90/d0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u90.p2$c, reason: from toString */
    public static final /* data */ class Primer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUICreateTripItineraryTemplatePrimer tripsUICreateTripItineraryTemplatePrimer;

        public Primer(@NotNull String __typename, @NotNull TripsUICreateTripItineraryTemplatePrimer tripsUICreateTripItineraryTemplatePrimer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUICreateTripItineraryTemplatePrimer, "tripsUICreateTripItineraryTemplatePrimer");
            this.__typename = __typename;
            this.tripsUICreateTripItineraryTemplatePrimer = tripsUICreateTripItineraryTemplatePrimer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUICreateTripItineraryTemplatePrimer getTripsUICreateTripItineraryTemplatePrimer() {
            return this.tripsUICreateTripItineraryTemplatePrimer;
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
            return Intrinsics.m123810e(this.__typename, primer.__typename) && Intrinsics.m123810e(this.tripsUICreateTripItineraryTemplatePrimer, primer.tripsUICreateTripItineraryTemplatePrimer);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUICreateTripItineraryTemplatePrimer.hashCode();
        }

        @NotNull
        public String toString() {
            return "Primer(__typename=" + this.__typename + ", tripsUICreateTripItineraryTemplatePrimer=" + this.tripsUICreateTripItineraryTemplatePrimer + ")";
        }
    }

    public TripsUIItineraryBuilderPreferencesSubmitButton(@NotNull Button button, @NotNull Primer primer, @NotNull ErrorToast errorToast) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(primer, "primer");
        Intrinsics.checkNotNullParameter(errorToast, "errorToast");
        this.button = button;
        this.primer = primer;
        this.errorToast = errorToast;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Button getButton() {
        return this.button;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ErrorToast getErrorToast() {
        return this.errorToast;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Primer getPrimer() {
        return this.primer;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIItineraryBuilderPreferencesSubmitButton)) {
            return false;
        }
        TripsUIItineraryBuilderPreferencesSubmitButton tripsUIItineraryBuilderPreferencesSubmitButton = (TripsUIItineraryBuilderPreferencesSubmitButton) other;
        return Intrinsics.m123810e(this.button, tripsUIItineraryBuilderPreferencesSubmitButton.button) && Intrinsics.m123810e(this.primer, tripsUIItineraryBuilderPreferencesSubmitButton.primer) && Intrinsics.m123810e(this.errorToast, tripsUIItineraryBuilderPreferencesSubmitButton.errorToast);
    }

    public int hashCode() {
        return (((this.button.hashCode() * 31) + this.primer.hashCode()) * 31) + this.errorToast.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsUIItineraryBuilderPreferencesSubmitButton(button=" + this.button + ", primer=" + this.primer + ", errorToast=" + this.errorToast + ")";
    }
}
