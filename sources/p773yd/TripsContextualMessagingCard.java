package p773yd;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import t50.TripsMessagingCard;
import y40.TripsBabyQuipConsentSheetAction;
import y40.TripsUITextLinkAction;
import y40.TripsUITextNavigationAction;
import y40.TripsVAInitAction;

/* compiled from: TripsContextualMessagingCard.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001:\u0006\u0016\u001a\u0014\u001c\u001d\u0018B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, m122960d2 = {"Lyd/i;", "Lma/m0;", "Lyd/i$b;", "card", "", "Lyd/i$a;", "actions", "<init>", "(Lyd/i$b;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lyd/i$b;", "b", "()Lyd/i$b;", "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yd.i, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class TripsContextualMessagingCard implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Card card;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<Action> actions;

    /* compiled from: TripsContextualMessagingCard.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\u0017\u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0019\u0010#\u001a\u0004\b\u001d\u0010$¨\u0006%"}, m122960d2 = {"Lyd/i$a;", "", "", "__typename", "Lyd/i$d;", "onTripsUITextLinkAction", "Lyd/i$f;", "onTripsVAInitAction", "Lyd/i$c;", "onTripsBabyQuipConsentSheetAction", "Lyd/i$e;", "onTripsUITextNavigationAction", "<init>", "(Ljava/lang/String;Lyd/i$d;Lyd/i$f;Lyd/i$c;Lyd/i$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "Lyd/i$d;", "()Lyd/i$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lyd/i$f;", "d", "()Lyd/i$f;", "Lyd/i$c;", "()Lyd/i$c;", "Lyd/i$e;", "()Lyd/i$e;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yd.i$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnTripsUITextLinkAction onTripsUITextLinkAction;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnTripsVAInitAction onTripsVAInitAction;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final OnTripsBabyQuipConsentSheetAction onTripsBabyQuipConsentSheetAction;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final OnTripsUITextNavigationAction onTripsUITextNavigationAction;

        public Action(@NotNull String __typename, OnTripsUITextLinkAction onTripsUITextLinkAction, OnTripsVAInitAction onTripsVAInitAction, OnTripsBabyQuipConsentSheetAction onTripsBabyQuipConsentSheetAction, OnTripsUITextNavigationAction onTripsUITextNavigationAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onTripsUITextLinkAction = onTripsUITextLinkAction;
            this.onTripsVAInitAction = onTripsVAInitAction;
            this.onTripsBabyQuipConsentSheetAction = onTripsBabyQuipConsentSheetAction;
            this.onTripsUITextNavigationAction = onTripsUITextNavigationAction;
        }

        /* renamed from: a, reason: from getter */
        public final OnTripsBabyQuipConsentSheetAction getOnTripsBabyQuipConsentSheetAction() {
            return this.onTripsBabyQuipConsentSheetAction;
        }

        /* renamed from: b, reason: from getter */
        public final OnTripsUITextLinkAction getOnTripsUITextLinkAction() {
            return this.onTripsUITextLinkAction;
        }

        /* renamed from: c, reason: from getter */
        public final OnTripsUITextNavigationAction getOnTripsUITextNavigationAction() {
            return this.onTripsUITextNavigationAction;
        }

        /* renamed from: d, reason: from getter */
        public final OnTripsVAInitAction getOnTripsVAInitAction() {
            return this.onTripsVAInitAction;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.onTripsUITextLinkAction, action.onTripsUITextLinkAction) && Intrinsics.m123810e(this.onTripsVAInitAction, action.onTripsVAInitAction) && Intrinsics.m123810e(this.onTripsBabyQuipConsentSheetAction, action.onTripsBabyQuipConsentSheetAction) && Intrinsics.m123810e(this.onTripsUITextNavigationAction, action.onTripsUITextNavigationAction);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnTripsUITextLinkAction onTripsUITextLinkAction = this.onTripsUITextLinkAction;
            int iHashCode2 = (iHashCode + (onTripsUITextLinkAction == null ? 0 : onTripsUITextLinkAction.hashCode())) * 31;
            OnTripsVAInitAction onTripsVAInitAction = this.onTripsVAInitAction;
            int iHashCode3 = (iHashCode2 + (onTripsVAInitAction == null ? 0 : onTripsVAInitAction.hashCode())) * 31;
            OnTripsBabyQuipConsentSheetAction onTripsBabyQuipConsentSheetAction = this.onTripsBabyQuipConsentSheetAction;
            int iHashCode4 = (iHashCode3 + (onTripsBabyQuipConsentSheetAction == null ? 0 : onTripsBabyQuipConsentSheetAction.hashCode())) * 31;
            OnTripsUITextNavigationAction onTripsUITextNavigationAction = this.onTripsUITextNavigationAction;
            return iHashCode4 + (onTripsUITextNavigationAction != null ? onTripsUITextNavigationAction.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", onTripsUITextLinkAction=" + this.onTripsUITextLinkAction + ", onTripsVAInitAction=" + this.onTripsVAInitAction + ", onTripsBabyQuipConsentSheetAction=" + this.onTripsBabyQuipConsentSheetAction + ", onTripsUITextNavigationAction=" + this.onTripsUITextNavigationAction + ")";
        }
    }

    /* compiled from: TripsContextualMessagingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lyd/i$b;", "", "", "__typename", "Lt50/b0;", "tripsMessagingCard", "<init>", "(Ljava/lang/String;Lt50/b0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/b0;", "()Lt50/b0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yd.i$b, reason: from toString */
    public static final /* data */ class Card {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsMessagingCard tripsMessagingCard;

        public Card(@NotNull String __typename, @NotNull TripsMessagingCard tripsMessagingCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsMessagingCard, "tripsMessagingCard");
            this.__typename = __typename;
            this.tripsMessagingCard = tripsMessagingCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsMessagingCard getTripsMessagingCard() {
            return this.tripsMessagingCard;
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
            return Intrinsics.m123810e(this.__typename, card.__typename) && Intrinsics.m123810e(this.tripsMessagingCard, card.tripsMessagingCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsMessagingCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "Card(__typename=" + this.__typename + ", tripsMessagingCard=" + this.tripsMessagingCard + ")";
        }
    }

    /* compiled from: TripsContextualMessagingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lyd/i$c;", "", "", "__typename", "Ly40/c;", "tripsBabyQuipConsentSheetAction", "<init>", "(Ljava/lang/String;Ly40/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ly40/c;", "()Ly40/c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yd.i$c, reason: from toString */
    public static final /* data */ class OnTripsBabyQuipConsentSheetAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsBabyQuipConsentSheetAction tripsBabyQuipConsentSheetAction;

        public OnTripsBabyQuipConsentSheetAction(@NotNull String __typename, @NotNull TripsBabyQuipConsentSheetAction tripsBabyQuipConsentSheetAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsBabyQuipConsentSheetAction, "tripsBabyQuipConsentSheetAction");
            this.__typename = __typename;
            this.tripsBabyQuipConsentSheetAction = tripsBabyQuipConsentSheetAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsBabyQuipConsentSheetAction getTripsBabyQuipConsentSheetAction() {
            return this.tripsBabyQuipConsentSheetAction;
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
            if (!(other instanceof OnTripsBabyQuipConsentSheetAction)) {
                return false;
            }
            OnTripsBabyQuipConsentSheetAction onTripsBabyQuipConsentSheetAction = (OnTripsBabyQuipConsentSheetAction) other;
            return Intrinsics.m123810e(this.__typename, onTripsBabyQuipConsentSheetAction.__typename) && Intrinsics.m123810e(this.tripsBabyQuipConsentSheetAction, onTripsBabyQuipConsentSheetAction.tripsBabyQuipConsentSheetAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsBabyQuipConsentSheetAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnTripsBabyQuipConsentSheetAction(__typename=" + this.__typename + ", tripsBabyQuipConsentSheetAction=" + this.tripsBabyQuipConsentSheetAction + ")";
        }
    }

    /* compiled from: TripsContextualMessagingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lyd/i$d;", "", "", "__typename", "Ly40/d0;", "tripsUITextLinkAction", "<init>", "(Ljava/lang/String;Ly40/d0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ly40/d0;", "()Ly40/d0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yd.i$d, reason: from toString */
    public static final /* data */ class OnTripsUITextLinkAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUITextLinkAction tripsUITextLinkAction;

        public OnTripsUITextLinkAction(@NotNull String __typename, @NotNull TripsUITextLinkAction tripsUITextLinkAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUITextLinkAction, "tripsUITextLinkAction");
            this.__typename = __typename;
            this.tripsUITextLinkAction = tripsUITextLinkAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUITextLinkAction getTripsUITextLinkAction() {
            return this.tripsUITextLinkAction;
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
            if (!(other instanceof OnTripsUITextLinkAction)) {
                return false;
            }
            OnTripsUITextLinkAction onTripsUITextLinkAction = (OnTripsUITextLinkAction) other;
            return Intrinsics.m123810e(this.__typename, onTripsUITextLinkAction.__typename) && Intrinsics.m123810e(this.tripsUITextLinkAction, onTripsUITextLinkAction.tripsUITextLinkAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUITextLinkAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnTripsUITextLinkAction(__typename=" + this.__typename + ", tripsUITextLinkAction=" + this.tripsUITextLinkAction + ")";
        }
    }

    /* compiled from: TripsContextualMessagingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lyd/i$e;", "", "", "__typename", "Ly40/h0;", "tripsUITextNavigationAction", "<init>", "(Ljava/lang/String;Ly40/h0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ly40/h0;", "()Ly40/h0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yd.i$e, reason: from toString */
    public static final /* data */ class OnTripsUITextNavigationAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUITextNavigationAction tripsUITextNavigationAction;

        public OnTripsUITextNavigationAction(@NotNull String __typename, @NotNull TripsUITextNavigationAction tripsUITextNavigationAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUITextNavigationAction, "tripsUITextNavigationAction");
            this.__typename = __typename;
            this.tripsUITextNavigationAction = tripsUITextNavigationAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUITextNavigationAction getTripsUITextNavigationAction() {
            return this.tripsUITextNavigationAction;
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
            if (!(other instanceof OnTripsUITextNavigationAction)) {
                return false;
            }
            OnTripsUITextNavigationAction onTripsUITextNavigationAction = (OnTripsUITextNavigationAction) other;
            return Intrinsics.m123810e(this.__typename, onTripsUITextNavigationAction.__typename) && Intrinsics.m123810e(this.tripsUITextNavigationAction, onTripsUITextNavigationAction.tripsUITextNavigationAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUITextNavigationAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnTripsUITextNavigationAction(__typename=" + this.__typename + ", tripsUITextNavigationAction=" + this.tripsUITextNavigationAction + ")";
        }
    }

    /* compiled from: TripsContextualMessagingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lyd/i$f;", "", "", "__typename", "Ly40/k0;", "tripsVAInitAction", "<init>", "(Ljava/lang/String;Ly40/k0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ly40/k0;", "()Ly40/k0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yd.i$f, reason: from toString */
    public static final /* data */ class OnTripsVAInitAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsVAInitAction tripsVAInitAction;

        public OnTripsVAInitAction(@NotNull String __typename, @NotNull TripsVAInitAction tripsVAInitAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsVAInitAction, "tripsVAInitAction");
            this.__typename = __typename;
            this.tripsVAInitAction = tripsVAInitAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsVAInitAction getTripsVAInitAction() {
            return this.tripsVAInitAction;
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
            if (!(other instanceof OnTripsVAInitAction)) {
                return false;
            }
            OnTripsVAInitAction onTripsVAInitAction = (OnTripsVAInitAction) other;
            return Intrinsics.m123810e(this.__typename, onTripsVAInitAction.__typename) && Intrinsics.m123810e(this.tripsVAInitAction, onTripsVAInitAction.tripsVAInitAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsVAInitAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnTripsVAInitAction(__typename=" + this.__typename + ", tripsVAInitAction=" + this.tripsVAInitAction + ")";
        }
    }

    public TripsContextualMessagingCard(@NotNull Card card, List<Action> list) {
        Intrinsics.checkNotNullParameter(card, "card");
        this.card = card;
        this.actions = list;
    }

    /* renamed from: a */
    public final List<Action> m267898a() {
        return this.actions;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Card getCard() {
        return this.card;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsContextualMessagingCard)) {
            return false;
        }
        TripsContextualMessagingCard tripsContextualMessagingCard = (TripsContextualMessagingCard) other;
        return Intrinsics.m123810e(this.card, tripsContextualMessagingCard.card) && Intrinsics.m123810e(this.actions, tripsContextualMessagingCard.actions);
    }

    public int hashCode() {
        int iHashCode = this.card.hashCode() * 31;
        List<Action> list = this.actions;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "TripsContextualMessagingCard(card=" + this.card + ", actions=" + this.actions + ")";
    }
}
