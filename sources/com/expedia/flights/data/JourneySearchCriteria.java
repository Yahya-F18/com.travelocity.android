package com.expedia.flights.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: JourneySearchCriteria.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\f¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/flights/data/JourneySearchCriteria;", "", "journeyCriteria", "", "Lcom/expedia/flights/data/JourneyCriteria;", "searchPreferences", "Lcom/expedia/flights/data/SearchPreferences;", "travelerDetails", "Lcom/expedia/flights/data/TravelerDetails;", "<init>", "(Ljava/util/List;Lcom/expedia/flights/data/SearchPreferences;Ljava/util/List;)V", "getJourneyCriteria", "()Ljava/util/List;", "getSearchPreferences", "()Lcom/expedia/flights/data/SearchPreferences;", "getTravelerDetails", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class JourneySearchCriteria {
    public static final int $stable = 8;

    @NotNull
    private final List<JourneyCriteria> journeyCriteria;

    @NotNull
    private final SearchPreferences searchPreferences;

    @NotNull
    private final List<TravelerDetails> travelerDetails;

    public JourneySearchCriteria(@NotNull List<JourneyCriteria> journeyCriteria, @NotNull SearchPreferences searchPreferences, @NotNull List<TravelerDetails> travelerDetails) {
        Intrinsics.checkNotNullParameter(journeyCriteria, "journeyCriteria");
        Intrinsics.checkNotNullParameter(searchPreferences, "searchPreferences");
        Intrinsics.checkNotNullParameter(travelerDetails, "travelerDetails");
        this.journeyCriteria = journeyCriteria;
        this.searchPreferences = searchPreferences;
        this.travelerDetails = travelerDetails;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ JourneySearchCriteria copy$default(JourneySearchCriteria journeySearchCriteria, List list, SearchPreferences searchPreferences, List list2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = journeySearchCriteria.journeyCriteria;
        }
        if ((i14 & 2) != 0) {
            searchPreferences = journeySearchCriteria.searchPreferences;
        }
        if ((i14 & 4) != 0) {
            list2 = journeySearchCriteria.travelerDetails;
        }
        return journeySearchCriteria.copy(list, searchPreferences, list2);
    }

    @NotNull
    public final List<JourneyCriteria> component1() {
        return this.journeyCriteria;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final SearchPreferences getSearchPreferences() {
        return this.searchPreferences;
    }

    @NotNull
    public final List<TravelerDetails> component3() {
        return this.travelerDetails;
    }

    @NotNull
    public final JourneySearchCriteria copy(@NotNull List<JourneyCriteria> journeyCriteria, @NotNull SearchPreferences searchPreferences, @NotNull List<TravelerDetails> travelerDetails) {
        Intrinsics.checkNotNullParameter(journeyCriteria, "journeyCriteria");
        Intrinsics.checkNotNullParameter(searchPreferences, "searchPreferences");
        Intrinsics.checkNotNullParameter(travelerDetails, "travelerDetails");
        return new JourneySearchCriteria(journeyCriteria, searchPreferences, travelerDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JourneySearchCriteria)) {
            return false;
        }
        JourneySearchCriteria journeySearchCriteria = (JourneySearchCriteria) other;
        return Intrinsics.m123810e(this.journeyCriteria, journeySearchCriteria.journeyCriteria) && Intrinsics.m123810e(this.searchPreferences, journeySearchCriteria.searchPreferences) && Intrinsics.m123810e(this.travelerDetails, journeySearchCriteria.travelerDetails);
    }

    @NotNull
    public final List<JourneyCriteria> getJourneyCriteria() {
        return this.journeyCriteria;
    }

    @NotNull
    public final SearchPreferences getSearchPreferences() {
        return this.searchPreferences;
    }

    @NotNull
    public final List<TravelerDetails> getTravelerDetails() {
        return this.travelerDetails;
    }

    public int hashCode() {
        return (((this.journeyCriteria.hashCode() * 31) + this.searchPreferences.hashCode()) * 31) + this.travelerDetails.hashCode();
    }

    @NotNull
    public String toString() {
        return "JourneySearchCriteria(journeyCriteria=" + this.journeyCriteria + ", searchPreferences=" + this.searchPreferences + ", travelerDetails=" + this.travelerDetails + ")";
    }
}
