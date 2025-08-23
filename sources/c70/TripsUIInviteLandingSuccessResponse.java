package c70;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import t50.TripsUIPrimaryButton;
import t50.TripsUIToolbar;

/* compiled from: TripsUIInviteLandingSuccessResponse.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001:\u0007\u001c$\u001a\u001e \"&B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001a\u0010(R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u001e\u0010\u0011R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\f8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b\"\u0010-¨\u0006."}, m122960d2 = {"Lc70/o;", "Lma/m0;", "Lc70/o$a;", "acceptInviteButton", "Lc70/o$c;", "card", "Lc70/o$d;", "impressionAnalytics", "Lc70/o$e;", "navToolbar", "", "primary", "", "secondaries", "<init>", "(Lc70/o$a;Lc70/o$c;Lc70/o$d;Lc70/o$e;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lc70/o$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lc70/o$a;", "e", "Lc70/o$c;", "b", "()Lc70/o$c;", PhoneLaunchActivity.TAG, "Lc70/o$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lc70/o$d;", "g", "Lc70/o$e;", "()Lc70/o$e;", "h", "Ljava/lang/String;", "i", "Ljava/util/List;", "()Ljava/util/List;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c70.o, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIInviteLandingSuccessResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AcceptInviteButton acceptInviteButton;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Card card;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final ImpressionAnalytics impressionAnalytics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final NavToolbar navToolbar;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String primary;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> secondaries;

    /* compiled from: TripsUIInviteLandingSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lc70/o$a;", "", "Lc70/o$b;", "button", "Lc70/o$f;", "primer", "<init>", "(Lc70/o$b;Lc70/o$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lc70/o$b;", "()Lc70/o$b;", "b", "Lc70/o$f;", "()Lc70/o$f;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c70.o$a, reason: from toString */
    public static final /* data */ class AcceptInviteButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Button button;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Primer primer;

        public AcceptInviteButton(@NotNull Button button, @NotNull Primer primer) {
            Intrinsics.checkNotNullParameter(button, "button");
            Intrinsics.checkNotNullParameter(primer, "primer");
            this.button = button;
            this.primer = primer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Button getButton() {
            return this.button;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Primer getPrimer() {
            return this.primer;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AcceptInviteButton)) {
                return false;
            }
            AcceptInviteButton acceptInviteButton = (AcceptInviteButton) other;
            return Intrinsics.m123810e(this.button, acceptInviteButton.button) && Intrinsics.m123810e(this.primer, acceptInviteButton.primer);
        }

        public int hashCode() {
            return (this.button.hashCode() * 31) + this.primer.hashCode();
        }

        @NotNull
        public String toString() {
            return "AcceptInviteButton(button=" + this.button + ", primer=" + this.primer + ")";
        }
    }

    /* compiled from: TripsUIInviteLandingSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lc70/o$b;", "", "", "__typename", "Lt50/c4;", "tripsUIPrimaryButton", "<init>", "(Ljava/lang/String;Lt50/c4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/c4;", "()Lt50/c4;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c70.o$b, reason: from toString */
    public static final /* data */ class Button {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final TripsUIPrimaryButton tripsUIPrimaryButton;

        public Button(@NotNull String __typename, TripsUIPrimaryButton tripsUIPrimaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.tripsUIPrimaryButton = tripsUIPrimaryButton;
        }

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
            int iHashCode = this.__typename.hashCode() * 31;
            TripsUIPrimaryButton tripsUIPrimaryButton = this.tripsUIPrimaryButton;
            return iHashCode + (tripsUIPrimaryButton == null ? 0 : tripsUIPrimaryButton.hashCode());
        }

        @NotNull
        public String toString() {
            return "Button(__typename=" + this.__typename + ", tripsUIPrimaryButton=" + this.tripsUIPrimaryButton + ")";
        }
    }

    /* compiled from: TripsUIInviteLandingSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lc70/o$c;", "", "", "__typename", "Lc70/x;", "tripsUIInviteLandingTripCard", "<init>", "(Ljava/lang/String;Lc70/x;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lc70/x;", "()Lc70/x;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c70.o$c, reason: from toString */
    public static final /* data */ class Card {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIInviteLandingTripCard tripsUIInviteLandingTripCard;

        public Card(@NotNull String __typename, @NotNull TripsUIInviteLandingTripCard tripsUIInviteLandingTripCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIInviteLandingTripCard, "tripsUIInviteLandingTripCard");
            this.__typename = __typename;
            this.tripsUIInviteLandingTripCard = tripsUIInviteLandingTripCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIInviteLandingTripCard getTripsUIInviteLandingTripCard() {
            return this.tripsUIInviteLandingTripCard;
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
            if (!(other instanceof Card)) {
                return false;
            }
            Card card = (Card) other;
            return Intrinsics.m123810e(this.__typename, card.__typename) && Intrinsics.m123810e(this.tripsUIInviteLandingTripCard, card.tripsUIInviteLandingTripCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIInviteLandingTripCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "Card(__typename=" + this.__typename + ", tripsUIInviteLandingTripCard=" + this.tripsUIInviteLandingTripCard + ")";
        }
    }

    /* compiled from: TripsUIInviteLandingSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lc70/o$d;", "", "", "__typename", "Lke/n;", "clientSideImpressionEventAnalytics", "<init>", "(Ljava/lang/String;Lke/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/n;", "()Lke/n;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c70.o$d, reason: from toString */
    public static final /* data */ class ImpressionAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics;

        public ImpressionAnalytics(@NotNull String __typename, @NotNull ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideImpressionEventAnalytics, "clientSideImpressionEventAnalytics");
            this.__typename = __typename;
            this.clientSideImpressionEventAnalytics = clientSideImpressionEventAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideImpressionEventAnalytics getClientSideImpressionEventAnalytics() {
            return this.clientSideImpressionEventAnalytics;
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
            if (!(other instanceof ImpressionAnalytics)) {
                return false;
            }
            ImpressionAnalytics impressionAnalytics = (ImpressionAnalytics) other;
            return Intrinsics.m123810e(this.__typename, impressionAnalytics.__typename) && Intrinsics.m123810e(this.clientSideImpressionEventAnalytics, impressionAnalytics.clientSideImpressionEventAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideImpressionEventAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytics(__typename=" + this.__typename + ", clientSideImpressionEventAnalytics=" + this.clientSideImpressionEventAnalytics + ")";
        }
    }

    /* compiled from: TripsUIInviteLandingSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lc70/o$e;", "", "Lc70/o$g;", "toolbar", "<init>", "(Lc70/o$g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lc70/o$g;", "()Lc70/o$g;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c70.o$e, reason: from toString */
    public static final /* data */ class NavToolbar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Toolbar toolbar;

        public NavToolbar(@NotNull Toolbar toolbar) {
            Intrinsics.checkNotNullParameter(toolbar, "toolbar");
            this.toolbar = toolbar;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Toolbar getToolbar() {
            return this.toolbar;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NavToolbar) && Intrinsics.m123810e(this.toolbar, ((NavToolbar) other).toolbar);
        }

        public int hashCode() {
            return this.toolbar.hashCode();
        }

        @NotNull
        public String toString() {
            return "NavToolbar(toolbar=" + this.toolbar + ")";
        }
    }

    /* compiled from: TripsUIInviteLandingSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lc70/o$f;", "", "", "__typename", "Lc70/a;", "tripsUIAcceptInvitePrimer", "<init>", "(Ljava/lang/String;Lc70/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lc70/a;", "()Lc70/a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c70.o$f, reason: from toString */
    public static final /* data */ class Primer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIAcceptInvitePrimer tripsUIAcceptInvitePrimer;

        public Primer(@NotNull String __typename, @NotNull TripsUIAcceptInvitePrimer tripsUIAcceptInvitePrimer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIAcceptInvitePrimer, "tripsUIAcceptInvitePrimer");
            this.__typename = __typename;
            this.tripsUIAcceptInvitePrimer = tripsUIAcceptInvitePrimer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIAcceptInvitePrimer getTripsUIAcceptInvitePrimer() {
            return this.tripsUIAcceptInvitePrimer;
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
            return Intrinsics.m123810e(this.__typename, primer.__typename) && Intrinsics.m123810e(this.tripsUIAcceptInvitePrimer, primer.tripsUIAcceptInvitePrimer);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIAcceptInvitePrimer.hashCode();
        }

        @NotNull
        public String toString() {
            return "Primer(__typename=" + this.__typename + ", tripsUIAcceptInvitePrimer=" + this.tripsUIAcceptInvitePrimer + ")";
        }
    }

    /* compiled from: TripsUIInviteLandingSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lc70/o$g;", "", "", "__typename", "Lt50/w4;", "tripsUIToolbar", "<init>", "(Ljava/lang/String;Lt50/w4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/w4;", "()Lt50/w4;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c70.o$g, reason: from toString */
    public static final /* data */ class Toolbar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIToolbar tripsUIToolbar;

        public Toolbar(@NotNull String __typename, @NotNull TripsUIToolbar tripsUIToolbar) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIToolbar, "tripsUIToolbar");
            this.__typename = __typename;
            this.tripsUIToolbar = tripsUIToolbar;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIToolbar getTripsUIToolbar() {
            return this.tripsUIToolbar;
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
            return Intrinsics.m123810e(this.__typename, toolbar.__typename) && Intrinsics.m123810e(this.tripsUIToolbar, toolbar.tripsUIToolbar);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIToolbar.hashCode();
        }

        @NotNull
        public String toString() {
            return "Toolbar(__typename=" + this.__typename + ", tripsUIToolbar=" + this.tripsUIToolbar + ")";
        }
    }

    public TripsUIInviteLandingSuccessResponse(@NotNull AcceptInviteButton acceptInviteButton, Card card, @NotNull ImpressionAnalytics impressionAnalytics, @NotNull NavToolbar navToolbar, @NotNull String primary, @NotNull List<String> secondaries) {
        Intrinsics.checkNotNullParameter(acceptInviteButton, "acceptInviteButton");
        Intrinsics.checkNotNullParameter(impressionAnalytics, "impressionAnalytics");
        Intrinsics.checkNotNullParameter(navToolbar, "navToolbar");
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(secondaries, "secondaries");
        this.acceptInviteButton = acceptInviteButton;
        this.card = card;
        this.impressionAnalytics = impressionAnalytics;
        this.navToolbar = navToolbar;
        this.primary = primary;
        this.secondaries = secondaries;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AcceptInviteButton getAcceptInviteButton() {
        return this.acceptInviteButton;
    }

    /* renamed from: b, reason: from getter */
    public final Card getCard() {
        return this.card;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final NavToolbar getNavToolbar() {
        return this.navToolbar;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIInviteLandingSuccessResponse)) {
            return false;
        }
        TripsUIInviteLandingSuccessResponse tripsUIInviteLandingSuccessResponse = (TripsUIInviteLandingSuccessResponse) other;
        return Intrinsics.m123810e(this.acceptInviteButton, tripsUIInviteLandingSuccessResponse.acceptInviteButton) && Intrinsics.m123810e(this.card, tripsUIInviteLandingSuccessResponse.card) && Intrinsics.m123810e(this.impressionAnalytics, tripsUIInviteLandingSuccessResponse.impressionAnalytics) && Intrinsics.m123810e(this.navToolbar, tripsUIInviteLandingSuccessResponse.navToolbar) && Intrinsics.m123810e(this.primary, tripsUIInviteLandingSuccessResponse.primary) && Intrinsics.m123810e(this.secondaries, tripsUIInviteLandingSuccessResponse.secondaries);
    }

    @NotNull
    /* renamed from: f */
    public final List<String> m31652f() {
        return this.secondaries;
    }

    public int hashCode() {
        int iHashCode = this.acceptInviteButton.hashCode() * 31;
        Card card = this.card;
        return ((((((((iHashCode + (card == null ? 0 : card.hashCode())) * 31) + this.impressionAnalytics.hashCode()) * 31) + this.navToolbar.hashCode()) * 31) + this.primary.hashCode()) * 31) + this.secondaries.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsUIInviteLandingSuccessResponse(acceptInviteButton=" + this.acceptInviteButton + ", card=" + this.card + ", impressionAnalytics=" + this.impressionAnalytics + ", navToolbar=" + this.navToolbar + ", primary=" + this.primary + ", secondaries=" + this.secondaries + ")";
    }
}
