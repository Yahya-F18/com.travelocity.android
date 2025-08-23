package g60;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsTextInputFieldFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import t50.TripsUISheetToolbar;

/* compiled from: TripsUICreateTripFormSheet.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u001a\u001d!B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u0018\u0010%R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001b\u0010(¨\u0006)"}, m122960d2 = {"Lg60/g;", "Lma/m0;", "", "primary", "", "secondaries", "Lg60/g$a;", "submitButton", "Lg60/g$b;", "toolbar", "Lg60/g$c;", "tripNameInput", "<init>", "(Ljava/lang/String;Ljava/util/List;Lg60/g$a;Lg60/g$b;Lg60/g$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Ljava/util/List;", "b", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Lg60/g$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lg60/g$a;", "g", "Lg60/g$b;", "()Lg60/g$b;", "h", "Lg60/g$c;", "()Lg60/g$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: g60.g, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUICreateTripFormSheet implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String primary;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<String> secondaries;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final SubmitButton submitButton;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Toolbar toolbar;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripNameInput tripNameInput;

    /* compiled from: TripsUICreateTripFormSheet.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lg60/g$a;", "", "", "__typename", "Lg60/l;", "tripsUICreateTripFormSheetSaveButton", "<init>", "(Ljava/lang/String;Lg60/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lg60/l;", "()Lg60/l;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: g60.g$a, reason: from toString */
    public static final /* data */ class SubmitButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUICreateTripFormSheetSaveButton tripsUICreateTripFormSheetSaveButton;

        public SubmitButton(@NotNull String __typename, @NotNull TripsUICreateTripFormSheetSaveButton tripsUICreateTripFormSheetSaveButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUICreateTripFormSheetSaveButton, "tripsUICreateTripFormSheetSaveButton");
            this.__typename = __typename;
            this.tripsUICreateTripFormSheetSaveButton = tripsUICreateTripFormSheetSaveButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUICreateTripFormSheetSaveButton getTripsUICreateTripFormSheetSaveButton() {
            return this.tripsUICreateTripFormSheetSaveButton;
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
            return Intrinsics.m123810e(this.__typename, submitButton.__typename) && Intrinsics.m123810e(this.tripsUICreateTripFormSheetSaveButton, submitButton.tripsUICreateTripFormSheetSaveButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUICreateTripFormSheetSaveButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "SubmitButton(__typename=" + this.__typename + ", tripsUICreateTripFormSheetSaveButton=" + this.tripsUICreateTripFormSheetSaveButton + ")";
        }
    }

    /* compiled from: TripsUICreateTripFormSheet.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lg60/g$b;", "", "", "__typename", "Lt50/g4;", "tripsUISheetToolbar", "<init>", "(Ljava/lang/String;Lt50/g4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/g4;", "()Lt50/g4;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: g60.g$b, reason: from toString */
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

    /* compiled from: TripsUICreateTripFormSheet.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lg60/g$c;", "", "", "__typename", "Lge/ca;", "egdsTextInputFieldFragment", "<init>", "(Ljava/lang/String;Lge/ca;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/ca;", "()Lge/ca;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: g60.g$c, reason: from toString */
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

    public TripsUICreateTripFormSheet(@NotNull String primary, List<String> list, @NotNull SubmitButton submitButton, @NotNull Toolbar toolbar, @NotNull TripNameInput tripNameInput) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(submitButton, "submitButton");
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(tripNameInput, "tripNameInput");
        this.primary = primary;
        this.secondaries = list;
        this.submitButton = submitButton;
        this.toolbar = toolbar;
        this.tripNameInput = tripNameInput;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    /* renamed from: b */
    public final List<String> m86185b() {
        return this.secondaries;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final SubmitButton getSubmitButton() {
        return this.submitButton;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Toolbar getToolbar() {
        return this.toolbar;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final TripNameInput getTripNameInput() {
        return this.tripNameInput;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUICreateTripFormSheet)) {
            return false;
        }
        TripsUICreateTripFormSheet tripsUICreateTripFormSheet = (TripsUICreateTripFormSheet) other;
        return Intrinsics.m123810e(this.primary, tripsUICreateTripFormSheet.primary) && Intrinsics.m123810e(this.secondaries, tripsUICreateTripFormSheet.secondaries) && Intrinsics.m123810e(this.submitButton, tripsUICreateTripFormSheet.submitButton) && Intrinsics.m123810e(this.toolbar, tripsUICreateTripFormSheet.toolbar) && Intrinsics.m123810e(this.tripNameInput, tripsUICreateTripFormSheet.tripNameInput);
    }

    public int hashCode() {
        int iHashCode = this.primary.hashCode() * 31;
        List<String> list = this.secondaries;
        return ((((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.submitButton.hashCode()) * 31) + this.toolbar.hashCode()) * 31) + this.tripNameInput.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsUICreateTripFormSheet(primary=" + this.primary + ", secondaries=" + this.secondaries + ", submitButton=" + this.submitButton + ", toolbar=" + this.toolbar + ", tripNameInput=" + this.tripNameInput + ")";
    }
}
