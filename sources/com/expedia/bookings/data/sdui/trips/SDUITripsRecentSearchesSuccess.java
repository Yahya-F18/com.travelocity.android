package com.expedia.bookings.data.sdui.trips;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUITripsRecentSearches.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearchesSuccess;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearches;", "heading", "", "elements", "", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionList;", "cards", "Lcom/expedia/bookings/data/sdui/trips/SDUISlimCard;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getHeading", "()Ljava/lang/String;", "getElements", "()Ljava/util/List;", "getCards", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsRecentSearchesSuccess implements SDUITripsRecentSearches {

    @NotNull
    private final List<SDUISlimCard> cards;

    @NotNull
    private final List<SDUITripsActionList> elements;

    @NotNull
    private final String heading;

    public SDUITripsRecentSearchesSuccess(@NotNull String heading, @NotNull List<SDUITripsActionList> elements, @NotNull List<SDUISlimCard> cards) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(cards, "cards");
        this.heading = heading;
        this.elements = elements;
        this.cards = cards;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SDUITripsRecentSearchesSuccess copy$default(SDUITripsRecentSearchesSuccess sDUITripsRecentSearchesSuccess, String str, List list, List list2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUITripsRecentSearchesSuccess.heading;
        }
        if ((i14 & 2) != 0) {
            list = sDUITripsRecentSearchesSuccess.elements;
        }
        if ((i14 & 4) != 0) {
            list2 = sDUITripsRecentSearchesSuccess.cards;
        }
        return sDUITripsRecentSearchesSuccess.copy(str, list, list2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    public final List<SDUITripsActionList> component2() {
        return this.elements;
    }

    @NotNull
    public final List<SDUISlimCard> component3() {
        return this.cards;
    }

    @NotNull
    public final SDUITripsRecentSearchesSuccess copy(@NotNull String heading, @NotNull List<SDUITripsActionList> elements, @NotNull List<SDUISlimCard> cards) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(cards, "cards");
        return new SDUITripsRecentSearchesSuccess(heading, elements, cards);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripsRecentSearchesSuccess)) {
            return false;
        }
        SDUITripsRecentSearchesSuccess sDUITripsRecentSearchesSuccess = (SDUITripsRecentSearchesSuccess) other;
        return Intrinsics.m123810e(this.heading, sDUITripsRecentSearchesSuccess.heading) && Intrinsics.m123810e(this.elements, sDUITripsRecentSearchesSuccess.elements) && Intrinsics.m123810e(this.cards, sDUITripsRecentSearchesSuccess.cards);
    }

    @NotNull
    public final List<SDUISlimCard> getCards() {
        return this.cards;
    }

    @NotNull
    public final List<SDUITripsActionList> getElements() {
        return this.elements;
    }

    @NotNull
    public final String getHeading() {
        return this.heading;
    }

    public int hashCode() {
        return (((this.heading.hashCode() * 31) + this.elements.hashCode()) * 31) + this.cards.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUITripsRecentSearchesSuccess(heading=" + this.heading + ", elements=" + this.elements + ", cards=" + this.cards + ")";
    }

    public /* synthetic */ SDUITripsRecentSearchesSuccess(String str, List list, List list2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i14 & 4) != 0 ? C41063f.m123527n() : list2);
    }
}
