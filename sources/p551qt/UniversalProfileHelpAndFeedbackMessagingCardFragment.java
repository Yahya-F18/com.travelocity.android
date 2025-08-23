package p551qt;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.yf1;
import org.jetbrains.annotations.NotNull;
import tm.ProfileStandardMessagingCard;
import tm.UniversalProfileRedirectAction;

/* compiled from: UniversalProfileHelpAndFeedbackMessagingCardFragment.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0019 $B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Lqt/t;", "Lma/m0;", "Lqt/t$b;", "card", "Lmd0/yf1;", "type", "Lqt/t$a;", "action", "Lqt/t$c;", "sheet", "<init>", "(Lqt/t$b;Lmd0/yf1;Lqt/t$a;Lqt/t$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lqt/t$b;", "b", "()Lqt/t$b;", "e", "Lmd0/yf1;", "()Lmd0/yf1;", PhoneLaunchActivity.TAG, "Lqt/t$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lqt/t$a;", "g", "Lqt/t$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lqt/t$c;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qt.t, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class UniversalProfileHelpAndFeedbackMessagingCardFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Card card;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final yf1 type;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Action action;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Sheet sheet;

    /* compiled from: UniversalProfileHelpAndFeedbackMessagingCardFragment.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u0015\u0010\u001f¨\u0006 "}, m122960d2 = {"Lqt/t$a;", "", "", "__typename", "Ltm/tb;", "universalProfileRedirectAction", "Lqt/h0;", "universalProfileShowSheetActionFragment", "Lqt/f;", "universalProfileCallPhoneNumberActionFragment", "<init>", "(Ljava/lang/String;Ltm/tb;Lqt/h0;Lqt/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Ltm/tb;", "()Ltm/tb;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lqt/h0;", "()Lqt/h0;", "Lqt/f;", "()Lqt/f;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qt.t$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UniversalProfileRedirectAction universalProfileRedirectAction;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final UniversalProfileShowSheetActionFragment universalProfileShowSheetActionFragment;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final UniversalProfileCallPhoneNumberActionFragment universalProfileCallPhoneNumberActionFragment;

        public Action(@NotNull String __typename, UniversalProfileRedirectAction universalProfileRedirectAction, UniversalProfileShowSheetActionFragment universalProfileShowSheetActionFragment, UniversalProfileCallPhoneNumberActionFragment universalProfileCallPhoneNumberActionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.universalProfileRedirectAction = universalProfileRedirectAction;
            this.universalProfileShowSheetActionFragment = universalProfileShowSheetActionFragment;
            this.universalProfileCallPhoneNumberActionFragment = universalProfileCallPhoneNumberActionFragment;
        }

        /* renamed from: a, reason: from getter */
        public final UniversalProfileCallPhoneNumberActionFragment getUniversalProfileCallPhoneNumberActionFragment() {
            return this.universalProfileCallPhoneNumberActionFragment;
        }

        /* renamed from: b, reason: from getter */
        public final UniversalProfileRedirectAction getUniversalProfileRedirectAction() {
            return this.universalProfileRedirectAction;
        }

        /* renamed from: c, reason: from getter */
        public final UniversalProfileShowSheetActionFragment getUniversalProfileShowSheetActionFragment() {
            return this.universalProfileShowSheetActionFragment;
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
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.universalProfileRedirectAction, action.universalProfileRedirectAction) && Intrinsics.m123810e(this.universalProfileShowSheetActionFragment, action.universalProfileShowSheetActionFragment) && Intrinsics.m123810e(this.universalProfileCallPhoneNumberActionFragment, action.universalProfileCallPhoneNumberActionFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            UniversalProfileRedirectAction universalProfileRedirectAction = this.universalProfileRedirectAction;
            int iHashCode2 = (iHashCode + (universalProfileRedirectAction == null ? 0 : universalProfileRedirectAction.hashCode())) * 31;
            UniversalProfileShowSheetActionFragment universalProfileShowSheetActionFragment = this.universalProfileShowSheetActionFragment;
            int iHashCode3 = (iHashCode2 + (universalProfileShowSheetActionFragment == null ? 0 : universalProfileShowSheetActionFragment.hashCode())) * 31;
            UniversalProfileCallPhoneNumberActionFragment universalProfileCallPhoneNumberActionFragment = this.universalProfileCallPhoneNumberActionFragment;
            return iHashCode3 + (universalProfileCallPhoneNumberActionFragment != null ? universalProfileCallPhoneNumberActionFragment.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", universalProfileRedirectAction=" + this.universalProfileRedirectAction + ", universalProfileShowSheetActionFragment=" + this.universalProfileShowSheetActionFragment + ", universalProfileCallPhoneNumberActionFragment=" + this.universalProfileCallPhoneNumberActionFragment + ")";
        }
    }

    /* compiled from: UniversalProfileHelpAndFeedbackMessagingCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lqt/t$b;", "", "", "__typename", "Ltm/n;", "profileStandardMessagingCard", "<init>", "(Ljava/lang/String;Ltm/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/n;", "()Ltm/n;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qt.t$b, reason: from toString */
    public static final /* data */ class Card {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ProfileStandardMessagingCard profileStandardMessagingCard;

        public Card(@NotNull String __typename, @NotNull ProfileStandardMessagingCard profileStandardMessagingCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(profileStandardMessagingCard, "profileStandardMessagingCard");
            this.__typename = __typename;
            this.profileStandardMessagingCard = profileStandardMessagingCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ProfileStandardMessagingCard getProfileStandardMessagingCard() {
            return this.profileStandardMessagingCard;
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
            return Intrinsics.m123810e(this.__typename, card.__typename) && Intrinsics.m123810e(this.profileStandardMessagingCard, card.profileStandardMessagingCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.profileStandardMessagingCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "Card(__typename=" + this.__typename + ", profileStandardMessagingCard=" + this.profileStandardMessagingCard + ")";
        }
    }

    /* compiled from: UniversalProfileHelpAndFeedbackMessagingCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lqt/t$c;", "", "", "__typename", "Lqt/a;", "universalProfileCallLinksSheetFragment", "<init>", "(Ljava/lang/String;Lqt/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lqt/a;", "()Lqt/a;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qt.t$c, reason: from toString */
    public static final /* data */ class Sheet {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UniversalProfileCallLinksSheetFragment universalProfileCallLinksSheetFragment;

        public Sheet(@NotNull String __typename, UniversalProfileCallLinksSheetFragment universalProfileCallLinksSheetFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.universalProfileCallLinksSheetFragment = universalProfileCallLinksSheetFragment;
        }

        /* renamed from: a, reason: from getter */
        public final UniversalProfileCallLinksSheetFragment getUniversalProfileCallLinksSheetFragment() {
            return this.universalProfileCallLinksSheetFragment;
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
            if (!(other instanceof Sheet)) {
                return false;
            }
            Sheet sheet = (Sheet) other;
            return Intrinsics.m123810e(this.__typename, sheet.__typename) && Intrinsics.m123810e(this.universalProfileCallLinksSheetFragment, sheet.universalProfileCallLinksSheetFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            UniversalProfileCallLinksSheetFragment universalProfileCallLinksSheetFragment = this.universalProfileCallLinksSheetFragment;
            return iHashCode + (universalProfileCallLinksSheetFragment == null ? 0 : universalProfileCallLinksSheetFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "Sheet(__typename=" + this.__typename + ", universalProfileCallLinksSheetFragment=" + this.universalProfileCallLinksSheetFragment + ")";
        }
    }

    public UniversalProfileHelpAndFeedbackMessagingCardFragment(@NotNull Card card, @NotNull yf1 type, @NotNull Action action, Sheet sheet) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(action, "action");
        this.card = card;
        this.type = type;
        this.action = action;
        this.sheet = sheet;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Card getCard() {
        return this.card;
    }

    /* renamed from: c, reason: from getter */
    public final Sheet getSheet() {
        return this.sheet;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final yf1 getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalProfileHelpAndFeedbackMessagingCardFragment)) {
            return false;
        }
        UniversalProfileHelpAndFeedbackMessagingCardFragment universalProfileHelpAndFeedbackMessagingCardFragment = (UniversalProfileHelpAndFeedbackMessagingCardFragment) other;
        return Intrinsics.m123810e(this.card, universalProfileHelpAndFeedbackMessagingCardFragment.card) && this.type == universalProfileHelpAndFeedbackMessagingCardFragment.type && Intrinsics.m123810e(this.action, universalProfileHelpAndFeedbackMessagingCardFragment.action) && Intrinsics.m123810e(this.sheet, universalProfileHelpAndFeedbackMessagingCardFragment.sheet);
    }

    public int hashCode() {
        int iHashCode = ((((this.card.hashCode() * 31) + this.type.hashCode()) * 31) + this.action.hashCode()) * 31;
        Sheet sheet = this.sheet;
        return iHashCode + (sheet == null ? 0 : sheet.hashCode());
    }

    @NotNull
    public String toString() {
        return "UniversalProfileHelpAndFeedbackMessagingCardFragment(card=" + this.card + ", type=" + this.type + ", action=" + this.action + ", sheet=" + this.sheet + ")";
    }
}
