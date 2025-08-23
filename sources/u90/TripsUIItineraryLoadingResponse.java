package u90;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUIItineraryLoadingResponse.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0017\u001fB'\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f¨\u0006 "}, m122960d2 = {"Lu90/h5;", "Lma/m0;", "Lu90/h5$a;", "card", "", "Lu90/h5$b;", "sections", "", "pollingInterval", "<init>", "(Lu90/h5$a;Ljava/util/List;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lu90/h5$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lu90/h5$a;", "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", PhoneLaunchActivity.TAG, "I", "b", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u90.h5, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIItineraryLoadingResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Card card;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Section> sections;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int pollingInterval;

    /* compiled from: TripsUIItineraryLoadingResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lu90/h5$a;", "", "", "__typename", "Lu90/h1;", "tripsUIItineraryBuilderHeadingCard", "<init>", "(Ljava/lang/String;Lu90/h1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lu90/h1;", "()Lu90/h1;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u90.h5$a, reason: from toString */
    public static final /* data */ class Card {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIItineraryBuilderHeadingCard tripsUIItineraryBuilderHeadingCard;

        public Card(@NotNull String __typename, @NotNull TripsUIItineraryBuilderHeadingCard tripsUIItineraryBuilderHeadingCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIItineraryBuilderHeadingCard, "tripsUIItineraryBuilderHeadingCard");
            this.__typename = __typename;
            this.tripsUIItineraryBuilderHeadingCard = tripsUIItineraryBuilderHeadingCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIItineraryBuilderHeadingCard getTripsUIItineraryBuilderHeadingCard() {
            return this.tripsUIItineraryBuilderHeadingCard;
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
            return Intrinsics.m123810e(this.__typename, card.__typename) && Intrinsics.m123810e(this.tripsUIItineraryBuilderHeadingCard, card.tripsUIItineraryBuilderHeadingCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIItineraryBuilderHeadingCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "Card(__typename=" + this.__typename + ", tripsUIItineraryBuilderHeadingCard=" + this.tripsUIItineraryBuilderHeadingCard + ")";
        }
    }

    /* compiled from: TripsUIItineraryLoadingResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lu90/h5$b;", "", "", "__typename", "Lu90/x5;", "tripsUIItinerarySection", "<init>", "(Ljava/lang/String;Lu90/x5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lu90/x5;", "()Lu90/x5;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u90.h5$b, reason: from toString */
    public static final /* data */ class Section {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIItinerarySection tripsUIItinerarySection;

        public Section(@NotNull String __typename, @NotNull TripsUIItinerarySection tripsUIItinerarySection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIItinerarySection, "tripsUIItinerarySection");
            this.__typename = __typename;
            this.tripsUIItinerarySection = tripsUIItinerarySection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIItinerarySection getTripsUIItinerarySection() {
            return this.tripsUIItinerarySection;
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
            if (!(other instanceof Section)) {
                return false;
            }
            Section section = (Section) other;
            return Intrinsics.m123810e(this.__typename, section.__typename) && Intrinsics.m123810e(this.tripsUIItinerarySection, section.tripsUIItinerarySection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIItinerarySection.hashCode();
        }

        @NotNull
        public String toString() {
            return "Section(__typename=" + this.__typename + ", tripsUIItinerarySection=" + this.tripsUIItinerarySection + ")";
        }
    }

    public TripsUIItineraryLoadingResponse(Card card, @NotNull List<Section> sections, int i14) {
        Intrinsics.checkNotNullParameter(sections, "sections");
        this.card = card;
        this.sections = sections;
        this.pollingInterval = i14;
    }

    /* renamed from: a, reason: from getter */
    public final Card getCard() {
        return this.card;
    }

    /* renamed from: b, reason: from getter */
    public final int getPollingInterval() {
        return this.pollingInterval;
    }

    @NotNull
    /* renamed from: c */
    public final List<Section> m235590c() {
        return this.sections;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIItineraryLoadingResponse)) {
            return false;
        }
        TripsUIItineraryLoadingResponse tripsUIItineraryLoadingResponse = (TripsUIItineraryLoadingResponse) other;
        return Intrinsics.m123810e(this.card, tripsUIItineraryLoadingResponse.card) && Intrinsics.m123810e(this.sections, tripsUIItineraryLoadingResponse.sections) && this.pollingInterval == tripsUIItineraryLoadingResponse.pollingInterval;
    }

    public int hashCode() {
        Card card = this.card;
        return ((((card == null ? 0 : card.hashCode()) * 31) + this.sections.hashCode()) * 31) + Integer.hashCode(this.pollingInterval);
    }

    @NotNull
    public String toString() {
        return "TripsUIItineraryLoadingResponse(card=" + this.card + ", sections=" + this.sections + ", pollingInterval=" + this.pollingInterval + ")";
    }
}
