package h40;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import t50.TripsUIDialog;

/* compiled from: TripsUIAcceptRequestToJoinTripDialog.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u001a\u001e\"B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u0018\u0010\u000fR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001c\u0010(¨\u0006)"}, m122960d2 = {"Lh40/e;", "Lma/m0;", "Lh40/e$a;", "acceptButton", "Lh40/e$b;", "declineButton", "Lh40/e$c;", "dialog", "", "primary", "", "secondaries", "<init>", "(Lh40/e$a;Lh40/e$b;Lh40/e$c;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lh40/e$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lh40/e$a;", "e", "Lh40/e$b;", "b", "()Lh40/e$b;", PhoneLaunchActivity.TAG, "Lh40/e$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lh40/e$c;", "g", "Ljava/lang/String;", "h", "Ljava/util/List;", "()Ljava/util/List;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h40.e, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIAcceptRequestToJoinTripDialog implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AcceptButton acceptButton;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final DeclineButton declineButton;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Dialog dialog;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String primary;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> secondaries;

    /* compiled from: TripsUIAcceptRequestToJoinTripDialog.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lh40/e$a;", "", "", "__typename", "Lh40/a;", "tripsUIAcceptRequestToJoinTripButton", "<init>", "(Ljava/lang/String;Lh40/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lh40/a;", "()Lh40/a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: h40.e$a, reason: from toString */
    public static final /* data */ class AcceptButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIAcceptRequestToJoinTripButton tripsUIAcceptRequestToJoinTripButton;

        public AcceptButton(@NotNull String __typename, @NotNull TripsUIAcceptRequestToJoinTripButton tripsUIAcceptRequestToJoinTripButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIAcceptRequestToJoinTripButton, "tripsUIAcceptRequestToJoinTripButton");
            this.__typename = __typename;
            this.tripsUIAcceptRequestToJoinTripButton = tripsUIAcceptRequestToJoinTripButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIAcceptRequestToJoinTripButton getTripsUIAcceptRequestToJoinTripButton() {
            return this.tripsUIAcceptRequestToJoinTripButton;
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
            if (!(other instanceof AcceptButton)) {
                return false;
            }
            AcceptButton acceptButton = (AcceptButton) other;
            return Intrinsics.m123810e(this.__typename, acceptButton.__typename) && Intrinsics.m123810e(this.tripsUIAcceptRequestToJoinTripButton, acceptButton.tripsUIAcceptRequestToJoinTripButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIAcceptRequestToJoinTripButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "AcceptButton(__typename=" + this.__typename + ", tripsUIAcceptRequestToJoinTripButton=" + this.tripsUIAcceptRequestToJoinTripButton + ")";
        }
    }

    /* compiled from: TripsUIAcceptRequestToJoinTripDialog.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lh40/e$b;", "", "", "__typename", "Lh40/q;", "tripsUIDeclineRequestToJoinTripButton", "<init>", "(Ljava/lang/String;Lh40/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lh40/q;", "()Lh40/q;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: h40.e$b, reason: from toString */
    public static final /* data */ class DeclineButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIDeclineRequestToJoinTripButton tripsUIDeclineRequestToJoinTripButton;

        public DeclineButton(@NotNull String __typename, @NotNull TripsUIDeclineRequestToJoinTripButton tripsUIDeclineRequestToJoinTripButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIDeclineRequestToJoinTripButton, "tripsUIDeclineRequestToJoinTripButton");
            this.__typename = __typename;
            this.tripsUIDeclineRequestToJoinTripButton = tripsUIDeclineRequestToJoinTripButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIDeclineRequestToJoinTripButton getTripsUIDeclineRequestToJoinTripButton() {
            return this.tripsUIDeclineRequestToJoinTripButton;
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
            if (!(other instanceof DeclineButton)) {
                return false;
            }
            DeclineButton declineButton = (DeclineButton) other;
            return Intrinsics.m123810e(this.__typename, declineButton.__typename) && Intrinsics.m123810e(this.tripsUIDeclineRequestToJoinTripButton, declineButton.tripsUIDeclineRequestToJoinTripButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIDeclineRequestToJoinTripButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "DeclineButton(__typename=" + this.__typename + ", tripsUIDeclineRequestToJoinTripButton=" + this.tripsUIDeclineRequestToJoinTripButton + ")";
        }
    }

    /* compiled from: TripsUIAcceptRequestToJoinTripDialog.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lh40/e$c;", "", "", "__typename", "Lt50/j2;", "tripsUIDialog", "<init>", "(Ljava/lang/String;Lt50/j2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/j2;", "()Lt50/j2;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: h40.e$c, reason: from toString */
    public static final /* data */ class Dialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIDialog tripsUIDialog;

        public Dialog(@NotNull String __typename, @NotNull TripsUIDialog tripsUIDialog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIDialog, "tripsUIDialog");
            this.__typename = __typename;
            this.tripsUIDialog = tripsUIDialog;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIDialog getTripsUIDialog() {
            return this.tripsUIDialog;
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
            return Intrinsics.m123810e(this.__typename, dialog.__typename) && Intrinsics.m123810e(this.tripsUIDialog, dialog.tripsUIDialog);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIDialog.hashCode();
        }

        @NotNull
        public String toString() {
            return "Dialog(__typename=" + this.__typename + ", tripsUIDialog=" + this.tripsUIDialog + ")";
        }
    }

    public TripsUIAcceptRequestToJoinTripDialog(@NotNull AcceptButton acceptButton, @NotNull DeclineButton declineButton, @NotNull Dialog dialog, @NotNull String primary, @NotNull List<String> secondaries) {
        Intrinsics.checkNotNullParameter(acceptButton, "acceptButton");
        Intrinsics.checkNotNullParameter(declineButton, "declineButton");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(secondaries, "secondaries");
        this.acceptButton = acceptButton;
        this.declineButton = declineButton;
        this.dialog = dialog;
        this.primary = primary;
        this.secondaries = secondaries;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AcceptButton getAcceptButton() {
        return this.acceptButton;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final DeclineButton getDeclineButton() {
        return this.declineButton;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Dialog getDialog() {
        return this.dialog;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    @NotNull
    /* renamed from: e */
    public final List<String> m93359e() {
        return this.secondaries;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIAcceptRequestToJoinTripDialog)) {
            return false;
        }
        TripsUIAcceptRequestToJoinTripDialog tripsUIAcceptRequestToJoinTripDialog = (TripsUIAcceptRequestToJoinTripDialog) other;
        return Intrinsics.m123810e(this.acceptButton, tripsUIAcceptRequestToJoinTripDialog.acceptButton) && Intrinsics.m123810e(this.declineButton, tripsUIAcceptRequestToJoinTripDialog.declineButton) && Intrinsics.m123810e(this.dialog, tripsUIAcceptRequestToJoinTripDialog.dialog) && Intrinsics.m123810e(this.primary, tripsUIAcceptRequestToJoinTripDialog.primary) && Intrinsics.m123810e(this.secondaries, tripsUIAcceptRequestToJoinTripDialog.secondaries);
    }

    public int hashCode() {
        return (((((((this.acceptButton.hashCode() * 31) + this.declineButton.hashCode()) * 31) + this.dialog.hashCode()) * 31) + this.primary.hashCode()) * 31) + this.secondaries.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsUIAcceptRequestToJoinTripDialog(acceptButton=" + this.acceptButton + ", declineButton=" + this.declineButton + ", dialog=" + this.dialog + ", primary=" + this.primary + ", secondaries=" + this.secondaries + ")";
    }
}
