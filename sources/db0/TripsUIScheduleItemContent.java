package db0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p60.TripsUISelect;

/* compiled from: TripsUIScheduleItemContent.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u001c $\u001a\u001eB7\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001a\u0010(R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u001e\u0010+¨\u0006,"}, m122960d2 = {"Ldb0/l0;", "Lma/m0;", "", "Ldb0/l0$a;", OTUXParamsKeys.OT_UX_BUTTONS, "Ldb0/l0$b;", "card", "Ldb0/l0$c;", "date", "Ldb0/l0$d;", "endTime", "Ldb0/l0$e;", "startTime", "<init>", "(Ljava/util/List;Ldb0/l0$b;Ldb0/l0$c;Ldb0/l0$d;Ldb0/l0$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Ldb0/l0$b;", "b", "()Ldb0/l0$b;", PhoneLaunchActivity.TAG, "Ldb0/l0$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ldb0/l0$c;", "g", "Ldb0/l0$d;", "()Ldb0/l0$d;", "h", "Ldb0/l0$e;", "()Ldb0/l0$e;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: db0.l0, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIScheduleItemContent implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Button> buttons;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Card card;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Date date;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final EndTime endTime;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final StartTime startTime;

    /* compiled from: TripsUIScheduleItemContent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldb0/l0$a;", "", "", "__typename", "Ldb0/m0;", "tripsUIScheduleItemContentButton", "<init>", "(Ljava/lang/String;Ldb0/m0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldb0/m0;", "()Ldb0/m0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: db0.l0$a, reason: from toString */
    public static final /* data */ class Button {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIScheduleItemContentButton tripsUIScheduleItemContentButton;

        public Button(@NotNull String __typename, @NotNull TripsUIScheduleItemContentButton tripsUIScheduleItemContentButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIScheduleItemContentButton, "tripsUIScheduleItemContentButton");
            this.__typename = __typename;
            this.tripsUIScheduleItemContentButton = tripsUIScheduleItemContentButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIScheduleItemContentButton getTripsUIScheduleItemContentButton() {
            return this.tripsUIScheduleItemContentButton;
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
            return Intrinsics.m123810e(this.__typename, button.__typename) && Intrinsics.m123810e(this.tripsUIScheduleItemContentButton, button.tripsUIScheduleItemContentButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIScheduleItemContentButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "Button(__typename=" + this.__typename + ", tripsUIScheduleItemContentButton=" + this.tripsUIScheduleItemContentButton + ")";
        }
    }

    /* compiled from: TripsUIScheduleItemContent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldb0/l0$b;", "", "", "__typename", "Ldb0/d1;", "tripsUIScheduleItemReplayCard", "<init>", "(Ljava/lang/String;Ldb0/d1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldb0/d1;", "()Ldb0/d1;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: db0.l0$b, reason: from toString */
    public static final /* data */ class Card {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIScheduleItemReplayCard tripsUIScheduleItemReplayCard;

        public Card(@NotNull String __typename, @NotNull TripsUIScheduleItemReplayCard tripsUIScheduleItemReplayCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIScheduleItemReplayCard, "tripsUIScheduleItemReplayCard");
            this.__typename = __typename;
            this.tripsUIScheduleItemReplayCard = tripsUIScheduleItemReplayCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIScheduleItemReplayCard getTripsUIScheduleItemReplayCard() {
            return this.tripsUIScheduleItemReplayCard;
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
            return Intrinsics.m123810e(this.__typename, card.__typename) && Intrinsics.m123810e(this.tripsUIScheduleItemReplayCard, card.tripsUIScheduleItemReplayCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIScheduleItemReplayCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "Card(__typename=" + this.__typename + ", tripsUIScheduleItemReplayCard=" + this.tripsUIScheduleItemReplayCard + ")";
        }
    }

    /* compiled from: TripsUIScheduleItemContent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldb0/l0$c;", "", "", "__typename", "Ldb0/e;", "tripsUIDateSelector", "<init>", "(Ljava/lang/String;Ldb0/e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldb0/e;", "()Ldb0/e;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: db0.l0$c, reason: from toString */
    public static final /* data */ class Date {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIDateSelector tripsUIDateSelector;

        public Date(@NotNull String __typename, @NotNull TripsUIDateSelector tripsUIDateSelector) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIDateSelector, "tripsUIDateSelector");
            this.__typename = __typename;
            this.tripsUIDateSelector = tripsUIDateSelector;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIDateSelector getTripsUIDateSelector() {
            return this.tripsUIDateSelector;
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
            return Intrinsics.m123810e(this.__typename, date.__typename) && Intrinsics.m123810e(this.tripsUIDateSelector, date.tripsUIDateSelector);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIDateSelector.hashCode();
        }

        @NotNull
        public String toString() {
            return "Date(__typename=" + this.__typename + ", tripsUIDateSelector=" + this.tripsUIDateSelector + ")";
        }
    }

    /* compiled from: TripsUIScheduleItemContent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldb0/l0$d;", "", "", "__typename", "Lp60/a3;", "tripsUISelect", "<init>", "(Ljava/lang/String;Lp60/a3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lp60/a3;", "()Lp60/a3;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: db0.l0$d, reason: from toString */
    public static final /* data */ class EndTime {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUISelect tripsUISelect;

        public EndTime(@NotNull String __typename, @NotNull TripsUISelect tripsUISelect) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUISelect, "tripsUISelect");
            this.__typename = __typename;
            this.tripsUISelect = tripsUISelect;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUISelect getTripsUISelect() {
            return this.tripsUISelect;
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
            if (!(other instanceof EndTime)) {
                return false;
            }
            EndTime endTime = (EndTime) other;
            return Intrinsics.m123810e(this.__typename, endTime.__typename) && Intrinsics.m123810e(this.tripsUISelect, endTime.tripsUISelect);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUISelect.hashCode();
        }

        @NotNull
        public String toString() {
            return "EndTime(__typename=" + this.__typename + ", tripsUISelect=" + this.tripsUISelect + ")";
        }
    }

    /* compiled from: TripsUIScheduleItemContent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldb0/l0$e;", "", "", "__typename", "Lp60/a3;", "tripsUISelect", "<init>", "(Ljava/lang/String;Lp60/a3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lp60/a3;", "()Lp60/a3;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: db0.l0$e, reason: from toString */
    public static final /* data */ class StartTime {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUISelect tripsUISelect;

        public StartTime(@NotNull String __typename, @NotNull TripsUISelect tripsUISelect) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUISelect, "tripsUISelect");
            this.__typename = __typename;
            this.tripsUISelect = tripsUISelect;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUISelect getTripsUISelect() {
            return this.tripsUISelect;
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
            if (!(other instanceof StartTime)) {
                return false;
            }
            StartTime startTime = (StartTime) other;
            return Intrinsics.m123810e(this.__typename, startTime.__typename) && Intrinsics.m123810e(this.tripsUISelect, startTime.tripsUISelect);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUISelect.hashCode();
        }

        @NotNull
        public String toString() {
            return "StartTime(__typename=" + this.__typename + ", tripsUISelect=" + this.tripsUISelect + ")";
        }
    }

    public TripsUIScheduleItemContent(@NotNull List<Button> buttons, @NotNull Card card, @NotNull Date date, EndTime endTime, @NotNull StartTime startTime) {
        Intrinsics.checkNotNullParameter(buttons, "buttons");
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        this.buttons = buttons;
        this.card = card;
        this.date = date;
        this.endTime = endTime;
        this.startTime = startTime;
    }

    @NotNull
    /* renamed from: a */
    public final List<Button> m63114a() {
        return this.buttons;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Card getCard() {
        return this.card;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Date getDate() {
        return this.date;
    }

    /* renamed from: d, reason: from getter */
    public final EndTime getEndTime() {
        return this.endTime;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final StartTime getStartTime() {
        return this.startTime;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIScheduleItemContent)) {
            return false;
        }
        TripsUIScheduleItemContent tripsUIScheduleItemContent = (TripsUIScheduleItemContent) other;
        return Intrinsics.m123810e(this.buttons, tripsUIScheduleItemContent.buttons) && Intrinsics.m123810e(this.card, tripsUIScheduleItemContent.card) && Intrinsics.m123810e(this.date, tripsUIScheduleItemContent.date) && Intrinsics.m123810e(this.endTime, tripsUIScheduleItemContent.endTime) && Intrinsics.m123810e(this.startTime, tripsUIScheduleItemContent.startTime);
    }

    public int hashCode() {
        int iHashCode = ((((this.buttons.hashCode() * 31) + this.card.hashCode()) * 31) + this.date.hashCode()) * 31;
        EndTime endTime = this.endTime;
        return ((iHashCode + (endTime == null ? 0 : endTime.hashCode())) * 31) + this.startTime.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsUIScheduleItemContent(buttons=" + this.buttons + ", card=" + this.card + ", date=" + this.date + ", endTime=" + this.endTime + ", startTime=" + this.startTime + ")";
    }
}
